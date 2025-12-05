package com.indus.security;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

public class CRMUser extends User
{
	private static final long serialVersionUID = 1L;
	
	private String department;
	private String firstName;
	private List<String> currentUserChildList;
	private String designation;

	public CRMUser(List<String> currentUserChildList,String username, String password, boolean enabled, boolean accountNonExpired,
			boolean credentialsNonExpired, boolean accountNonLocked, Collection<GrantedAuthority> authorities, String firstName, String department, String designation) 
	{
       super( username, password, enabled, accountNonExpired, credentialsNonExpired, accountNonLocked, authorities);
       this.department = department;
       this.firstName = firstName;
       this.currentUserChildList = currentUserChildList;
       this.designation= designation;
	}

	public String getDepartment()
	{
		return department;
	}

	public void setDepartment(String department)
	{
		this.department = department;
	}
	
	public String getFirstName()
	{
		return firstName;
	}

	public void setFirstName(String firstName)
	{
		this.firstName = firstName;
	}
	
	public String toString() 
	{
      return super.toString() + "; Department" + department;
	}

	public List<String> getCurrentUserChildList() {
		return currentUserChildList;
	}

	public void setCurrentUserChildList(List<String> currentUserChildList) {
		this.currentUserChildList = currentUserChildList;
	}
	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	

}
