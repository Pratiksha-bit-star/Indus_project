package com.indus.listener;

import javax.servlet.http.HttpServletRequest;

import org.springframework.security.web.util.matcher.RequestMatcher;

public class CsrfDisableFilter implements RequestMatcher
{
	 @Override
	 public boolean matches(HttpServletRequest request) 
	 {
		 return false;
	 }
}
