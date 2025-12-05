package com.indus.security;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.FilterInvocation;
import org.springframework.security.web.access.expression.WebSecurityExpressionRoot;
public class CustomWebSecurityExpressionRoot extends WebSecurityExpressionRoot {
	@Autowired
	private Cache cache;
	public CustomWebSecurityExpressionRoot(Authentication a,FilterInvocation fi,Cache cache) {
		super(a,fi);
		this.cache = cache;
	}
	public boolean hasCustomPermission(String...args) {
		Map<String, Set<String>> urlUserGroupMap = null;
		urlUserGroupMap = cache.getUrlUserGroupMap();
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if(user.getUsername().equals("admin")) {
	   		return true;
	   	} else {
			for (String string : args) {
				if(urlUserGroupMap.containsKey(string.replace(".htm",""))) {
					Set<String> str = urlUserGroupMap.get(string.replace(".htm",""));
					for(String localRole : str) { 
						Collection<GrantedAuthority> auth = user.getAuthorities();
						for(GrantedAuthority grantedAuthority : auth ) {
							if(grantedAuthority.getAuthority().equals(localRole)) { 
								return true;
							}
						}
					}
			    }
			}
			return false;
	   	}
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
