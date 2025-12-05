package com.indus.user.service;
import java.util.List;
import java.util.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.indus.source.form.Relation;
import com.indus.user.dao.RegisterDao;
import com.indus.user.dao.UserDao;
import com.indus.user.model.Department;
import com.indus.user.model.Designation;
import com.indus.user.model.User;
@Service
public class RegisterServiesImpl implements RegisterServies {
	@Autowired
	private RegisterDao registerDao;
	@Autowired
	private UserDao userDao;
	@Transactional
	public List<Designation> getDesignation() {
		return registerDao.getDesignation();
	}
	@Transactional
	public List<Department> getDept() {
		return registerDao.getDept( 1 );
	}
	@Transactional
	public List<Department> getAllDept() {
		return registerDao.getDept( 0 );
	}
	@Transactional
	public List<User> listUser() {
		return registerDao.listUser();
	}
	@Transactional
	public Set<String> getUserGroupSetByUserName(String userName)
	{
	   if(userName != null)
	   {
	      User userObjectDB = userDao.findByUserName(userName);
	      return userObjectDB.getUserGroupList();
	   }
	   return null;
	}
	@Transactional
	public String getCurrentLoggedInUserName()
	{
	   String userName = "";
      if(!(SecurityContextHolder.getContext().getAuthentication().getPrincipal() instanceof String))
      {
          org.springframework.security.core.userdetails.User user = (org.springframework.security.core.userdetails.User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
          userName = user.getUsername();
      }
      return userName;
   } 	
	@Override
	public List<String> getUserList() {
		return registerDao.getUserList();
	}

	@Override
	public List<Relation> getRelation() {
		return registerDao.getRelation( 1 );
	} 
	@Override
	public List<Relation> getAllRelation() {
		// TODO Auto-generated method stub
		return registerDao.getAllRelation();
	} 
}
