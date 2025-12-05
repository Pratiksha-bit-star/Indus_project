package com.indus.user.model;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import com.google.gson.annotations.Expose;
public class User {
	@Expose
	private int record_id;
	@Expose
	private String emp_firstname;
	private String emp_middle;
	private String emp_lastname;
	@Expose
	private String designation;
	@Expose
	private String department;
	@Expose
	private String mobno;
	@Expose
	private String phno;
	@Expose
	private String emailid;
	@Expose
	private String dob;
	@Expose
	private String doj;
	@Expose
	private String username;
	@Expose
	private String password;
	@Expose
	private boolean enabled = true;
	private boolean status = true;
	@Expose
	private String parentid;
	@Expose
     private String empid;
	private Date creationDate = new Date();
	private Date modifiedDate = new Date();
	private  List<String> userChildNames = null;
	private Set<String> userGroupList = new HashSet<String>(0);
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) 
	{
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) 
	{
		this.password = password;
	}
	public boolean isEnabled() {
		return enabled;
	}
	public void setEnabled(boolean enabled) 
	{
		this.enabled = enabled;
	}
	public int getRecord_id() 
	{
		return record_id;
	}
	public void setRecord_id(int record_id) 
	{
		this.record_id = record_id;
	}
	public String getEmp_firstname() 
	{
		return emp_firstname;
	}
	public void setEmp_firstname(String emp_firstname) 
	{
		this.emp_firstname = emp_firstname;
	}
	public String getEmp_middle() 
	{
		return emp_middle;
	}
	public void setEmp_middle(String emp_middle)
	{
		this.emp_middle = emp_middle;
	}
	public String getEmp_lastname() 
	{
		return emp_lastname;
	}
	public void setEmp_lastname(String emp_lastname) 
	{
		this.emp_lastname = emp_lastname;
	}
	public String getDesignation() 
	{
		return designation;
	}
	public void setDesignation(String designation) 
	{
		this.designation = designation;
	}
	public String getDepartment() 
	{
		return department;
	}
	public void setDepartment(String department) 
	{
		this.department = department;
	}
	public String getMobno() 
	{
		return mobno;
	}
	public void setMobno(String mobno) 
	{
		this.mobno = mobno;
	}
	public String getPhno() 
	{
		return phno;
	}
	public void setPhno(String phno) 
	{
		this.phno = phno;
	}
	public String getEmailid() 
	{
		return emailid;
	}
	public void setEmailid(String emailid) 
	{
		this.emailid = emailid;
	}
	public String getDob() 
	{
		return dob;
	}
	public void setDob(String dob) 
	{
		this.dob = dob;
	}
	public String getDoj() 
	{
		return doj;
	}
	public void setDoj(String doj) 
	{
		this.doj = doj;
	}
	public boolean isStatus() 
	{
		return status;
	}
	public void setStatus(boolean status) 
	{
		this.status = status;
	}
	public Date getCreationDate() 
	{
		return creationDate;
	}
	public void setCreationDate(Date creationDate) 
	{
		this.creationDate = creationDate;
	}
	public Date getModifiedDate() 
	{
		return modifiedDate;
	}
	public void setModifiedDate(Date modifiedDate) 
	{
		this.modifiedDate = modifiedDate;
	}
   public Set<String> getUserGroupList()
	{
		return userGroupList;
	}
	public void setUserGroupList(Set<String> userGroupList)
	{
		this.userGroupList = userGroupList;
	}
   public String getParentid()
   {
      return parentid;
   }
   public void setParentid(String parentid)
   {
      this.parentid = parentid;
   }
   @Override
   public String toString()
   {
      return "User [record_id=" + record_id + ", emp_firstname="
            + emp_firstname + ", emp_middle=" + emp_middle + ", emp_lastname="
            + emp_lastname + ", designation=" + designation + ", department="
            + department + ", mobno=" + mobno + ", phno=" + phno + ", emailid="
            + emailid + ", dob=" + dob + ", doj=" + doj + ", username="
            + username + ", password=" + password + ", enabled=" + enabled
            + ", status=" + status + ", parentid=" + parentid
            + ", creationDate=" + creationDate + ", modifiedDate="
            + modifiedDate + ", userGroupList=" + userGroupList + ",empid=" + empid + "]";
   }
  public String getEmpid() {
	return empid;
  }
  public void setEmpid(String empid) {
	this.empid = empid;
  }
	public  List<String> getUserChildNames() {
		return userChildNames;
	}
	public  void setUserChildNames(List<String> userChildNames) {
		this.userChildNames = userChildNames;
	}
}
