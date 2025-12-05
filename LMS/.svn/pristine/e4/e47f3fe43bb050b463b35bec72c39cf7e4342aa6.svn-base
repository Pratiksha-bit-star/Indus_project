package com.indus.security;

import org.springframework.security.access.expression.SecurityExpressionOperations;
import org.springframework.security.access.expression.SecurityExpressionRoot;
import org.springframework.security.authentication.AuthenticationTrustResolverImpl;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.FilterInvocation;
import org.springframework.security.web.access.expression.DefaultWebSecurityExpressionHandler;

public class CustomExpressionHandler extends DefaultWebSecurityExpressionHandler {
   private Cache cache;
	@Override
    protected SecurityExpressionOperations createSecurityExpressionRoot(Authentication authentication, FilterInvocation fi) {
        SecurityExpressionRoot root = new CustomWebSecurityExpressionRoot(authentication, fi,cache);
        root.setPermissionEvaluator(this.getPermissionEvaluator());
        root.setTrustResolver(new AuthenticationTrustResolverImpl());
        root.setRoleHierarchy(this.getRoleHierarchy());
        return root;
    }
   public Cache getCache()
   {
      return cache;
   }
   public void setCache(Cache cache)
   {
      this.cache = cache;
   }

}
