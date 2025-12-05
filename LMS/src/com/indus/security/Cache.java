package com.indus.security;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import com.indus.user.dao.UserDao;
import com.indus.user.model.User;

public class Cache
{
	private UserDao userDao;
	private Map<String, Set<String>> urlUserGroupMap;
	private Map<String, User> userMap = new ConcurrentHashMap<String, User>();
	private List<User> userList = null;
	private Object userListLock = new Object();
	
	public void setUserDao(UserDao userDao)
	{
		this.userDao = userDao;
	}

	public Map<String, Set<String>> getUrlUserGroupMap()
	{
		return urlUserGroupMap;
	}
	
	public void updateUrlUserGroupMap()
	{
		synchronized(this)
		{
		   urlUserGroupMap = userDao.getUserGroupOfAllUrls();
		}
	}
	
	public Map<String, User> getUserMap()
	{
	   return userMap;
	}
	
	public void setUserList(List<User> userList)
	{
	   if(userList != null)
	   {
	      synchronized(userListLock)
	      {
	         this.userList = Collections.unmodifiableList(userList);
	      }
	   }
	}
	
	public List<User> getUserList()
	{
	   synchronized(userListLock)
	   {
	      return userList;
	   }
	}
	
	public void clearUserList()
	{
	   synchronized(userListLock)
	   {
	      userList = null;
	   }
	}
}
