package com.indus.user.model;
public class UserRole {
	private Integer userRoleId;
	private User user;
	private int recordId;
	private String role;
	private String user_name;
	public void updateObject(UserRole userRole) {
		this.user = userRole.user;
		this.role = userRole.role;
		this.user_name = userRole.user_name;
	}
	public int getRecordId() {
		return recordId;
	}
	public void setRecordId(int recordId) {
		this.recordId = recordId;
	}
	public Integer getUserRoleId() {
		return userRoleId;
	}
	public void setUserRoleId(Integer userRoleId) {
		this.userRoleId = userRoleId;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getUser_name() {
		return user_name;
	}
	public void setUser_name(String user_name) {
		this.user_name = user_name;
	}
}
