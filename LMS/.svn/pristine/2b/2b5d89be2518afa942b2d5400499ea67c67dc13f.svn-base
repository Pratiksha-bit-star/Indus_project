package com.indus.listener;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

public class CustomHttpSessionEventPublisher implements HttpSessionListener {
	
	static Map<String,HttpSessionEvent> sessionManagement = new ConcurrentHashMap<String,HttpSessionEvent>();
 
	
	@Override
	public void sessionCreated(HttpSessionEvent paramHttpSessionEvent ) {
	
		sessionManagement.put(paramHttpSessionEvent.getSession().getId(),paramHttpSessionEvent);
	}

	@Override
	public void sessionDestroyed(HttpSessionEvent paramHttpSessionEvent) {
		sessionManagement.remove(paramHttpSessionEvent.getSession().getId());
	}

	public static Map<String, HttpSessionEvent> getSessionManagement() {
		return sessionManagement;
	}
	
	public void setSessionManagement(Map<String, HttpSessionEvent> sessionManagement) {
		CustomHttpSessionEventPublisher.sessionManagement = null;
		CustomHttpSessionEventPublisher.sessionManagement = sessionManagement;
	}
}
