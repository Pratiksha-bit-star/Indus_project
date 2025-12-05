package com.indus.security;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.security.web.access.intercept.FilterInvocationSecurityMetadataSource;
import org.springframework.security.web.access.intercept.FilterSecurityInterceptor;

public class FilterInvocationSecurityMetadataSourceBeanPostProcessor 
implements BeanPostProcessor{ 
private FilterInvocationSecurityMetadataSource metadataSource;
static final Logger logger = Logger.getLogger(FilterInvocationSecurityMetadataSourceBeanPostProcessor.class);

public void setMetadataSource(FilterInvocationSecurityMetadataSource metadataSource) 
 {
    this.metadataSource = metadataSource;
 }

public Object postProcessAfterInitialization(Object bean, String name) 
 {
	logger.debug("postProcessAfterInitialization called..");
    
	if (bean instanceof FilterSecurityInterceptor) 
	{
       ((FilterSecurityInterceptor)bean).setSecurityMetadataSource(metadataSource);
       logger.debug("postProcessAfterInitialization called and set");
    }
	return bean;
  }

public Object postProcessBeforeInitialization(Object bean, String name) 
  {
   return bean;
  }

}
