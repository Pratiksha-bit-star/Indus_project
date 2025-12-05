package com.indus.user.dao;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.log4j.Logger;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.ScrollableResults;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.jdbc.Work;
import com.indus.security.Cache;
import com.indus.user.model.URLGroupHome;
import com.indus.user.model.User;
import com.indus.user.model.UserGrpUrlsMapping;
public class UserDaoImpl implements UserDao {
	static final Logger logger = Logger.getLogger(UserDaoImpl.class);
	private SessionFactory sessionFactory;	
	private Cache cache;
   @SuppressWarnings("unchecked")
   public User findByUserName(String username)
   {
      final Map<String, User> userMap = cache.getUserMap();
      if(!userMap.containsKey(username))
      {
         Session session = sessionFactory.openSession();
         Transaction tx = session.beginTransaction();
         logger.info("Dao impl " + username);
         List<User> users = new ArrayList<User>();
         List<String> userGroups = new ArrayList<String>();
         try
         {
            users = session.createQuery("select user from User as user where user.username= :username")
               .setParameter("username", username).list();
            if (users.size() > 0)
            {
               User user = users.get(0);
               userGroups = popluateUserGroups(username);
               if (user != null && userGroups != null)
               {
                  user.setUserGroupList(new HashSet<String>(userGroups));
               }
               	String userChildNames = findCurrentUserChild(username);
               	if(userChildNames != null && !userChildNames.isEmpty()) {
					user.setUserChildNames( Arrays.asList(userChildNames.split(",")));
				} 
               userMap.put(username, user);
               return user;
            }
            else
            {
               return null;
            }
         }
         catch (Exception e)
         {
            e.printStackTrace();
         }
         finally
         {
            tx.commit();
            session.close();
         }
      }
      else
      {
         return userMap.get(username);
      }
      return null;
   }
	public SessionFactory getSessionFactory() {
		return sessionFactory;
	}
	public void setSessionFactory(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}
	@SuppressWarnings("unchecked")
	public Set<String> getUserGroupOfUrl(String urlString)
	{
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		List<String> urlGroupList=new ArrayList<String>();
		urlGroupList.addAll(session.createQuery("select urlGroup from UrlGroup as urlgrp where urlgrp.urlString= :url and urlgrp.enabled = 1")	
		 .setParameter("url", urlString).list());
		List<String> userGroups=new ArrayList<String>();
		for (Iterator<String> iter = urlGroupList.iterator(); iter.hasNext(); )
		{
			String urlGroupName=iter.next();
			userGroups.addAll( session.createQuery("select userGroup from UserGrpUrlsMapping as urlgrp where urlgrp.urlGroup= :urlgroup and urlgrp.enabled = 1")	
			 .setParameter("urlgroup", urlGroupName).list());	
		}
		tx.commit();
  		session.close();
  		if(userGroups.size()>0)
		{
			Set<String> processgroups=new HashSet<String>(userGroups);	
			return processgroups;
		}
  		return null;
	}
	public HashMap<String, Set<String>> getUserGroupOfAllUrls()
	{
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		HashMap<String, Set<String>> urlUserGroupMap = new HashMap< String, Set<String>>();
		Query query = session.createQuery("SELECT ug.urlString, ugm.userGroup FROM UrlGroup as ug, UserGrpUrlsMapping ugm " +
				"WHERE ug.urlGroup = ugm.urlGroup and ug.enabled = 1 and ugm.enabled = 1 ORDER BY ug.urlString");
		ScrollableResults result = query.scroll();
		String url = null;
		while( result.next() )
		{
			url = (String) result.get(0);
			if( url != null && !url.isEmpty())
			{
			   if( !urlUserGroupMap.containsKey(url) )
			   {
				   Set<String> userGroups =  new HashSet<String>();
				   userGroups.add((String) result.get(1));
				   urlUserGroupMap.put(url, userGroups);
			   }
			   else
			   {
				   Set<String> userGroups = urlUserGroupMap.get(url);
				   userGroups.add((String) result.get(1));
			   }
			}
		}
		tx.commit();
  		session.close();
		return urlUserGroupMap;
	}
	
	@SuppressWarnings("unchecked")
	public List<String> popluateUserGroups(String username)
	{
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		List<String> userGroups=new ArrayList<String>();
		userGroups=session.createQuery("select userGroupDesc from UserProcessGroup as usergrp where usergrp.userName= :username and usergrp.enabled = 1")	
				.setParameter("username", username).list();	
		tx.commit();
  		session.close();
		if(userGroups.size()>0)
			return userGroups;
		return null;
	}
	@SuppressWarnings("unchecked")
	public Set<String>  populateUserBasedUrls()
	{
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		List<String> urls=new ArrayList<String>();
		urls=session.createQuery("select distinct urlString  from UrlGroup and usergrp.enabled = 1").list();	
		tx.commit();
  		session.close();
		if(urls.size()>0)
		{
			Set<String> userbasedurls=new HashSet<String>(urls);
			return userbasedurls;	
		}
		return null;
	}
	@SuppressWarnings("unchecked")
	public String getHomeURLForUserGroups( Collection<String> authorities )
	{
		String homeURL = null;
		if( authorities != null && authorities.size() > 0)
		{
		   Session session = sessionFactory.openSession();
		   Transaction tx = session.beginTransaction();
		   Criteria cr = session.createCriteria(UserGrpUrlsMapping.class);
		   cr.add(Restrictions.in("userGroup", authorities));
		   cr.add(Restrictions.eq("enabled", true));
		   cr.setProjection(Projections.distinct(Projections.property("urlGroup")));
		   List<String> urlGroups = cr.list();
		   if( urlGroups != null && urlGroups.size() > 0)
		   {
		      cr = session.createCriteria(URLGroupHome.class);
		      cr.add(Restrictions.in("urlGroup", urlGroups));
		      cr.add(Restrictions.eq("enabled", true));
		      cr.addOrder(Order.asc("preference"));
		      cr.setProjection(Projections.property("homeURL"));
		      List<String> result = cr.list();
		
		      if( result != null && result.size() > 0)
		      {
			      homeURL = result.get(0);
		      }
		   }
		   tx.commit();
  		   session.close();
		}
		return homeURL;
	}
	@SuppressWarnings("unchecked")
	public List<String> getURLsByUserGroup( String auths )
	{
		List<String> urls = null;
		if( auths != null && !auths.isEmpty())
		{
		   Session session = sessionFactory.openSession();
		   Transaction tx = session.beginTransaction();
		   urls = session.createQuery("select distinct ug.urlString  from UrlGroup as ug, UserGrpUrlsMapping as ugm " + 
		   "WHERE ug.urlGroup = ugm.urlGroup and ugm.userGroup in (" + auths + ") and ug.enabled=1 and ugm.enabled=1 and ug.urlString not like '%.tab' " +
		   "and ug.urlString not like '%.nl' ORDER BY ug.urlString").list();
		   tx.commit();
  		   session.close();
		}
		return urls;
	}
   public void setCache(Cache cache)
   {
      this.cache = cache;
   }
   @Override
   public String findCurrentUserChild(final String username) {
      final StringBuilder currentUserChildList = new StringBuilder(50);
	   Session session = sessionFactory.openSession();	
	   session.doWork(new Work() {
       	  public void execute(Connection connection) throws SQLException 
       	  {
       		  CallableStatement call = connection.prepareCall("{ ? = call FIND_ALL_CHILD(?) }");
       	     call.registerOutParameter( 1, Types.CLOB );
       	     call.setString(2, username);
       	     call.execute();
       	     String result = call.getString(1); 
       	     if(result != null && !result.isEmpty())
       	     {
       	        currentUserChildList.append(result);
       	     }
       	  call.close();
       	  }
       	
       });
	  return currentUserChildList.toString();
   }
}