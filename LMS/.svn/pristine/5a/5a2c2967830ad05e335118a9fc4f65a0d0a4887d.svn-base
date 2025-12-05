package com.indus.security;

import java.util.Collection;

import org.apache.log4j.Logger;
import org.springframework.security.access.AccessDecisionVoter;
import org.springframework.security.access.ConfigAttribute;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

public class CustomAccessDecisionVoter implements AccessDecisionVoter
{
	static final Logger logger = Logger.getLogger(CustomAccessDecisionVoter.class);	
   @Override
   public int vote(Authentication authentication, Object object, Collection attributes)
   {
   	logger.debug("Custom voter called....");
   	int result = ACCESS_ABSTAIN;
   	
   	if(authentication.getName().equals("admin"))
   	{
   		return ACCESS_GRANTED;
   	}
   	Collection authorities = extractAuthorities(authentication);   	
   	for (Object attribute : attributes) 
     	{
   				result = ACCESS_DENIED;   				
   				for (Object authority : authorities) 
   				{
   					logger.debug(((GrantedAuthority)authority).getAuthority());
   					
   					if (((CRMConfigAttribute)attribute).getUserGroup().equals(((GrantedAuthority)authority).getAuthority())) 
   					{
   					   logger.debug("status="+"ACCESS_GRANTED"); 
   						
   						return ACCESS_GRANTED;
   					}
   					
   					logger.debug("status="+"ACCESS_DENIED"); 
   				}   				

   	      }
   	
   	      return result;
      }

	@Override
	public boolean supports(ConfigAttribute attribute)
	{		
    return true;
	}
	
    @Override
    public boolean supports(Class arg0)
    {
   	   return true;
    }
   
   Collection extractAuthorities(Authentication authentication) 
   {
      return authentication.getAuthorities();
   }
   
	
 }
