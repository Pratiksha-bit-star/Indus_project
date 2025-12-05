package com.indus.listener;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
import com.indus.security.CRMUser;
import com.indus.security.Cache;
public class CustomInterceptor implements HandlerInterceptor 
{
   static final Logger logger = Logger.getLogger(CustomInterceptor.class);
   private static SessionFactory sessionFactory;
   private Cache cache;
   @Override
   public void afterCompletion(HttpServletRequest arg0,
         HttpServletResponse arg1, Object arg2, Exception ex) throws Exception
   {
      Session s = sessionFactory.getCurrentSession();
      Transaction tx = s.getTransaction();
      if(tx.isActive())
      {
         tx.rollback();
      }
      if(s.isOpen())
      {
         s.close();
      }
   }
   @Override
   public void postHandle(HttpServletRequest arg0, HttpServletResponse arg1,
         Object arg2, ModelAndView arg3) throws Exception
   {
   }
@Override
   public boolean preHandle(HttpServletRequest request, HttpServletResponse responce,
         Object object) throws Exception
   {
	  Session ssession = sessionFactory.getCurrentSession();
      ssession.beginTransaction();
      Object obj = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
      CRMUser userobject  = null;
      List<String> localchildList = new ArrayList<String>();
      if(obj instanceof String) {
    	 logger.info("not yet login");
      } else {
       	 userobject = (CRMUser) obj;
       	 localchildList.add(userobject.getUsername());
       	 if(userobject.getCurrentUserChildList() != null) {
       		 localchildList.addAll(userobject.getCurrentUserChildList());
       	 }
       	 ssession.enableFilter("ASSIGNED_TO").setParameterList("assignedTo", localchildList);
    	}
      return true;
   }
   public SessionFactory getSessionFactory()
   {
      return sessionFactory;
   }
   public void setSessionFactory(SessionFactory sessionFactory)
   {
      CustomInterceptor.sessionFactory = sessionFactory;
   }
   public void setCache(Cache cache)
   {
      this.cache = cache;
   }
}
