package com.indus.listener;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;
import javax.transaction.Synchronization;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.ConnectionReleaseMode;
import org.hibernate.HibernateException;
import org.hibernate.SessionFactory;
import org.hibernate.classic.Session;
import org.hibernate.context.CurrentSessionContext;
import org.hibernate.engine.SessionFactoryImplementor;

public class CustomSpringSessionContext implements CurrentSessionContext {
   private static final Log log = LogFactory.getLog( CustomSpringSessionContext.class );
   private static final Class[] SESS_PROXY_INTERFACES = new Class[] {
         org.hibernate.classic.Session.class,
           org.hibernate.engine.SessionImplementor.class,
           org.hibernate.jdbc.JDBCContext.Context.class,
           org.hibernate.event.EventSource.class
   };
   private static final ThreadLocal context = new ThreadLocal();

   protected final SessionFactoryImplementor factory;

   public CustomSpringSessionContext(SessionFactoryImplementor factory) {
      this.factory = factory;
   }

   public final Session currentSession() throws HibernateException {
      Session current = existingSession( factory );
      if (current == null) {
         current = buildOrObtainSession();
         if ( needsWrapping( current ) ) {
            current = wrap( current );
         }
         doBind( current, factory );
      }
      return current;
   }

   private boolean needsWrapping(Session session) {
      return session != null
             && ! Proxy.isProxyClass( session.getClass() )
             || ( Proxy.getInvocationHandler( session ) != null
             && ! ( Proxy.getInvocationHandler( session ) instanceof TransactionProtectionWrapper ) );
   }

   protected SessionFactoryImplementor getFactory() {
      return factory;
   }
   protected Session buildOrObtainSession() {
      return factory.openSession(
            null,
              isAutoFlushEnabled(),
              isAutoCloseEnabled(),
              getConnectionReleaseMode()
         );
   }

   protected CleanupSynch buildCleanupSynch() {
      return new CleanupSynch( factory );
   }
   protected boolean isAutoCloseEnabled() {
      return false;
   }
   protected boolean isAutoFlushEnabled() {
      return true;
   }
   protected ConnectionReleaseMode getConnectionReleaseMode() {
      return factory.getSettings().getConnectionReleaseMode();
   }
   protected Session wrap(Session session) {
      TransactionProtectionWrapper wrapper = new TransactionProtectionWrapper( session );
      Session wrapped = ( Session ) Proxy.newProxyInstance(
            Session.class.getClassLoader(),
              SESS_PROXY_INTERFACES,
              wrapper
         );
      wrapper.setWrapped( wrapped );
      return wrapped;
   }
   public static void bind(org.hibernate.Session session) {
      SessionFactory factory = session.getSessionFactory();
      cleanupAnyOrphanedSession( factory );
      doBind( session, factory );
   }

   private static void cleanupAnyOrphanedSession(SessionFactory factory) {
      Session orphan = doUnbind( factory, false );
      if ( orphan != null ) {
         log.warn( "Already session bound on call to bind(); make sure you clean up your sessions!" );
         try {
            if ( orphan.getTransaction() != null && orphan.getTransaction().isActive() ) {
               try {
                  orphan.getTransaction().rollback();
               }
               catch( Throwable t ) {
                  log.debug( "Unable to rollback transaction for orphaned session", t );
               }
            }
            orphan.close();
         }
         catch( Throwable t ) {
            log.debug( "Unable to close orphaned session", t );
         }
      }
   }
   public static Session unbind(SessionFactory factory) {
      return doUnbind( factory, true );
   }

   private static Session existingSession(SessionFactory factory) {
      Map sessionMap = sessionMap();
      if ( sessionMap == null ) {
         return null;
      }
      else {
         return ( Session ) sessionMap.get( factory );
      }
   }

   protected static Map sessionMap() {
      return ( Map ) context.get();
   }

   private static void doBind(org.hibernate.Session session, SessionFactory factory) {
      Map sessionMap = sessionMap();
      if ( sessionMap == null ) {
         sessionMap = new HashMap();
         context.set( sessionMap );
      }
      sessionMap.put( factory, session );
   }

   private static Session doUnbind(SessionFactory factory, boolean releaseMapIfEmpty) {
      Map sessionMap = sessionMap();
      Session session = null;
      if ( sessionMap != null ) {
         session = ( Session ) sessionMap.remove( factory );
         if ( releaseMapIfEmpty && sessionMap.isEmpty() ) {
            context.set( null );
         }
      }
      return session;
   }
   protected static class CleanupSynch implements Synchronization, Serializable {
      protected final SessionFactory factory;

      public CleanupSynch(SessionFactory factory) {
         this.factory = factory;
      }

      public void beforeCompletion() {
      }

      public void afterCompletion(int i) {
         unbind( factory );
      }
   }

   private class TransactionProtectionWrapper implements InvocationHandler, Serializable {
      private final Session realSession;
      private Session wrappedSession;

      public TransactionProtectionWrapper(Session realSession) {
         this.realSession = realSession;
      }

      public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
         try {
            if ( "close".equals( method.getName()) ) {
               unbind( realSession.getSessionFactory() );
            }
            else if ( "toString".equals( method.getName() )
                    || "equals".equals( method.getName() )
                    || "hashCode".equals( method.getName() )
                     || "getStatistics".equals( method.getName() )
                    || "isOpen".equals( method.getName() ) ) {
            }
            else if ( !realSession.isOpen() ) {
            }
            else if ( !realSession.getTransaction().isActive() ) {
               if ( "beginTransaction".equals( method.getName() )
                    || "getTransaction".equals( method.getName() )
                    || "isTransactionInProgress".equals( method.getName() )
                    || "setFlushMode".equals( method.getName() )
                    || "getSessionFactory".equals( method.getName() ) ) {
                  log.trace( "allowing method [" + method.getName() + "] in non-transacted context" );
               }
               else if ( "reconnect".equals( method.getName() )
                         || "disconnect".equals( method.getName() ) ) {
               }
               else {
                  throw new HibernateException( method.getName() + " is not valid without active transaction" );
               }
            }
            log.trace( "allowing proxied method [" + method.getName() + "] to proceed to real session" );
            return method.invoke( realSession, args );
         }
         catch ( InvocationTargetException e ) {
            if ( e.getTargetException() instanceof RuntimeException ) {
               throw ( RuntimeException ) e.getTargetException();
            }
            else {
               throw e;
            }
         }
      }

      public void setWrapped(Session wrapped) {
         this.wrappedSession = wrapped;
      }
      // serialization ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

      private void writeObject(ObjectOutputStream oos) throws IOException {
         oos.defaultWriteObject();
         if ( existingSession( factory ) == wrappedSession ) {
            unbind( factory );
         }
      }
      private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
         ois.defaultReadObject();
         realSession.getTransaction().registerSynchronization( buildCleanupSynch() );
         doBind( wrappedSession, factory );
      }
   }
}
