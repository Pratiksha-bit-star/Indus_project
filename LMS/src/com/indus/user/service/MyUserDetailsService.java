package com.indus.user.service;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.indus.security.CRMUser;
import com.indus.user.dao.UserDao;
@Service
public class MyUserDetailsService implements UserDetailsService {
	static final Logger logger = Logger.getLogger("MyUserDetailsService.class");
    @Autowired
	private UserDao userDao;
	@Transactional
	public UserDetails loadUserByUsername(String username)
			throws UsernameNotFoundException {
		logger.info("Services " + username);
		com.indus.user.model.User user = null;
		List<GrantedAuthority> authorities = null;
		try {
			user = userDao.findByUserName(username);
				if(user==null) {
					return null;
				}
			authorities = buildUserAuthority(user.getUsername());
		} catch (Exception e) {

			e.printStackTrace();
		}
		logger.info("check get user :" + user.getUsername());
		return buildUserForAuthentication(user, authorities);
	}
	private CRMUser buildUserForAuthentication(com.indus.user.model.User user, List<GrantedAuthority> authorities) {
		return new CRMUser(user.getUserChildNames(),user.getUsername(), user.getPassword(), user.isEnabled(), true, true, true, authorities,user.getEmp_firstname(), user.getDepartment(), user.getDesignation());
	}
			private List<GrantedAuthority> buildUserAuthority(String username) {
			    List<String> userGroups= new ArrayList<String>(); 
				Set<GrantedAuthority> setAuths = new HashSet<GrantedAuthority>();
				userGroups=userDao.popluateUserGroups(username);
				logger.info("userGroups" + userGroups);
				if( userGroups!= null )
				{
			       for(int i=0;i<userGroups.size();i++)
			       {
			    	   setAuths.add(new SimpleGrantedAuthority(userGroups.get(i))); 	
			       }
				}
		List<GrantedAuthority> Result = new ArrayList<GrantedAuthority>(setAuths);
		return Result;
	}
	public UserDao getUserDao() {
		return userDao;
	}
	public void setUserDao(UserDao userDao) {
		this.userDao = userDao;
	}
}