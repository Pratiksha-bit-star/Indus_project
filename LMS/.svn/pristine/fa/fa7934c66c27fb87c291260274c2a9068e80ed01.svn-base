package com.indus.listener;

import java.util.List;
import java.util.concurrent.ConcurrentMap;

import org.apache.log4j.Logger;
import org.springframework.context.ApplicationListener;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.session.SessionDestroyedEvent;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Component;
import com.indus.source.utils.PopupTracker;

@Component
public class SessionTimeoutListener implements ApplicationListener<SessionDestroyedEvent> 
{
	private PopupTracker popuptracker;
	static final Logger logger = Logger.getLogger("SourceController.class");
	
	@Override
   public void onApplicationEvent(SessionDestroyedEvent event)
   {
      logger.info("SESSION DESTROY CALLED");
      try
      {
         List<SecurityContext> lstSecurityContext = event.getSecurityContexts();
         User ud;
         for (SecurityContext securityContext : lstSecurityContext)
         {
      	   logger.info("traker : " + popuptracker.getTrackedLeads());
            ud = (User) securityContext.getAuthentication().getPrincipal();
            logger.info("User  :  " + ud );
          
            ConcurrentMap<Integer, String> map = popuptracker.getTrackedLeads();
            if( ud != null )
            {
               String logoutUser = ud.getUsername();
         	   logger.info("User  :  " + logoutUser );
               if(map.containsValue(logoutUser))
               {
         	      for(Integer key : map.keySet())
         	      {
         	         if( map.get(key) != null && map.get(key).equals(logoutUser))
         		      {
         		         logger.info("removed key " + key );
         			      map.remove(key);
         		      }
         	      }
               }
            }
         }
      }
      catch(Exception e)
      {
      	e.printStackTrace();
      }
   }
	
	public PopupTracker getPopuptracker()
	{
		return popuptracker;
	}

	public void setPopuptracker(PopupTracker popuptracker)
	{
		this.popuptracker = popuptracker;
	}
}
