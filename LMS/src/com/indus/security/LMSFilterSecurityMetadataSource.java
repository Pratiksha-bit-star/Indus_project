package com.indus.security;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.log4j.Logger;
import org.springframework.security.access.ConfigAttribute;
import org.springframework.security.web.FilterInvocation;
import org.springframework.security.web.access.intercept.FilterInvocationSecurityMetadataSource;

public class LMSFilterSecurityMetadataSource implements FilterInvocationSecurityMetadataSource 
{
	static final Logger logger = Logger.getLogger(LMSFilterSecurityMetadataSource.class);
	private Map<String, Set<String>> urlUserGroupMap;
	private Cache cache;

	public List<ConfigAttribute> getAttributes(Object object) 
   {
   	 List<ConfigAttribute> attributes = new ArrayList<ConfigAttribute>();
   	 try
   	 {
   	    logger.debug("inside LMSFilterSecurityMetadataSource..");
   	    
   	    FilterInvocation filterInvocation = (FilterInvocation) object;
   	    String url = filterInvocation.getRequestUrl();
   	    logger.debug("Request URL : " + url);

        attributes = getAttributesByURL(url);
        return attributes;
   	 }
   	 catch(Exception e)
   	 {
   	     e.printStackTrace();	 
   	 }
 
       return attributes;
   }

   public Collection<ConfigAttribute> getAllConfigAttributes() 
   {
       return null;
   }

   public boolean supports(Class<?> clazz) 
   {
   	 logger.debug("Supports : "  + FilterInvocation.class.isAssignableFrom(clazz));
       return true;
   }

   public List<ConfigAttribute> getAttributesByURL(String inputUrl)
   {
   	 logger.debug("Inside getAttributesByURL..");
   	 logger.debug("----------------- cache getAttributesByURL : " + cache);
   	 urlUserGroupMap = cache.getUrlUserGroupMap();
       List<ConfigAttribute> attributes = new ArrayList<ConfigAttribute>(); 
       inputUrl = inputUrl.replace(".htm","");
       if(!urlUserGroupMap.containsKey(inputUrl))
       {
        	 return attributes;   		  
       }
       else
       {
        	 Set<String> userProcessGroups = urlUserGroupMap.get(inputUrl); 
          if( userProcessGroups != null)
          {
             for (String userGroup : userProcessGroups) 
             {
                 CRMConfigAttribute temp = new CRMConfigAttribute(); 
                 temp.setUserGroup(userGroup);
                 attributes.add(temp);     
             }
          }	   
        } 
        return attributes;
    }
   
   public void setCache(Cache cache)
	{
		this.cache = cache;
	}
   
   public Cache getCache()
	{
		return cache;
	}
}