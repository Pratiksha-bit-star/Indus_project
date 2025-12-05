package com.indus.user.dao;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

import com.indus.user.model.User;

public interface UserDao {

	User findByUserName(String username);
	public Set<String> getUserGroupOfUrl(String url);
	public List<String> popluateUserGroups(String username);
	public Set<String>  populateUserBasedUrls(); 
	public String getHomeURLForUserGroups( Collection<String> authorities );
	public HashMap<String, Set<String>> getUserGroupOfAllUrls();
	public List<String> getURLsByUserGroup( String auths );
	 public String findCurrentUserChild(String list);
}