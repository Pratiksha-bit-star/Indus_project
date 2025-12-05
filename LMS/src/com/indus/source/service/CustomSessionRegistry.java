package com.indus.source.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import javax.servlet.http.HttpSessionEvent;

import org.springframework.security.core.session.SessionInformation;
import org.springframework.security.core.session.SessionRegistry;


import com.indus.listener.CustomHttpSessionEventPublisher;

public class CustomSessionRegistry {
	private SessionRegistry sessionRegistry;
	Long idelTime = 0l;
	
	
	public SessionRegistry getSessionRegistry() {
		return sessionRegistry;
	}

	public void setSessionRegistry(SessionRegistry sessionRegistry) {
		this.sessionRegistry = sessionRegistry;
	}

	public List<Object> getUsers() {		
		System.out.println("sessionRegistry" +sessionRegistry);
    	List<Object> principals = sessionRegistry.getAllPrincipals();
    	System.out.println("principals"+principals);
		List<Object> finalList = new ArrayList<Object> ();
		for (Object object : principals) {
			System.out.println("object"+object);
            List<SessionInformation> sessions = sessionRegistry.getAllSessions(object, false);
    
            Map<String,HttpSessionEvent> sessionManagement = CustomHttpSessionEventPublisher.getSessionManagement();
            System.out.println("sessionManagement"+ sessionManagement);
            Map<String, Object> userMap =new HashMap<String, Object>();
            Long currentTimeInLong = new Date().getTime();
            for (SessionInformation session : sessions) {  
            	System.out.println("prin"+ session.getPrincipal());
            	System.out.println("sess"+ session.getSessionId());
            	System.out.println("req"+ session.getLastRequest());
            	HttpSessionEvent obj = sessionManagement.get(session.getSessionId());
            	sessionManagement.forEach((Stringval,HttpSessionEventval)->{
            		System.out.println("Item : " + Stringval + " Count : " + HttpSessionEventval);
            		if(session.getSessionId().equalsIgnoreCase(Stringval)){
            			System.out.println("goog luck");
            		}else {
            			System.out.println("Hello "+Stringval);
            			System.out.println("Hello "+HttpSessionEventval.getSession().getLastAccessedTime());
            			System.out.println("Hello "+HttpSessionEventval.getSession().getLastAccessedTime());
            		}
            	});
            	System.out.println("obj"+ obj);
            	System.out.println("why"+ sessionManagement.get(0).getSession().getLastAccessedTime());
	            if(obj != null) {
            		userMap.put("prin", session.getPrincipal());
	            	userMap.put("sess", session.getSessionId());
	            	
	            	Date lAccess = new Date(obj.getSession().getLastAccessedTime());
	            	Date creationTime = new Date(obj.getSession().getCreationTime());
	            	userMap.put("creationTime",creationTime );
	            	userMap.put("lAccess", lAccess);
	            	if(idelTime != 0) {
	            		Long inact = currentTimeInLong - idelTime;
	            		userMap.put("inactiveTime",timeFormater(ConvertToHours(inact),ConvertToMinutes(inact),ConvertToSecond(inact)));
	            	} else {
	            		userMap.put("inactiveTime","00:00:00");
	            	}
	            	userMap.put("ttl", timeFormater(ConvertToHours(currentTimeInLong - creationTime.getTime()),ConvertToMinutes(currentTimeInLong - creationTime.getTime()),ConvertToSecond(currentTimeInLong - creationTime.getTime())));
	            	Long diff = lAccess.getTime() - creationTime.getTime();
	            	userMap.put("usedTime",timeFormater(ConvertToHours(diff),ConvertToMinutes(diff),ConvertToSecond(diff)));
	            }
            	finalList.add(userMap);
            	idelTime = new Date(obj.getSession().getLastAccessedTime()).getTime();
            }
          }
		        					
		return finalList;
	}
	
	Long ConvertToMilis(Long time){
		return TimeUnit.SECONDS.toMillis(time);
	}
	
	Long ConvertToSecond(Long time){
		
		return TimeUnit.MILLISECONDS.toSeconds(time);
	}
	
	Long ConvertToMinutes(Long time){
		return TimeUnit.MILLISECONDS.toMinutes(time);
	}
	
	Long ConvertToHours(Long time){
		return TimeUnit.MILLISECONDS.toHours(time);
	}
	
	String timeFormater(Long diffInHours, Long diffInMinutes, Long diffInSeconds) {
		return ""+ (diffInHours == 0 ? "00" : diffInHours) +":" 
					+ (diffInMinutes == 0 ? "00" : diffInMinutes)+":" +
						(diffInSeconds == 0 ? "00" : diffInSeconds <= 9  ? "0" + 
									diffInSeconds : diffInSeconds >= 99 ? diffInSeconds.toString().substring(0, 2)
												: diffInSeconds );
	}
	
	
	public void logoutUsers(String sess) {
		
		if(sess != null) {		
			List<Object> principals = sessionRegistry.getAllPrincipals();
			
			for (Object object : principals) {
	            List<SessionInformation> sessions = sessionRegistry.getAllSessions(object, false);
	            
	            for (SessionInformation session : sessions) {
	      
	            	if(session.getSessionId().trim().equals(sess)) {
	            		System.out.println("finaly i expire "+ sess);
	            		
	            		session.expireNow();
	            		sessionRegistry.removeSessionInformation(session.getSessionId());
	            	}  
	            	 
	            }           
	        }
		}
	}
	
}
