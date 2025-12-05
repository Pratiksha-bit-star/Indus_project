package com.indus.phc.process;

import java.util.Date;
import java.util.Set;

public class RegistrationPhc 
{
	private Integer record_id;
	private String first_name;
	private String last_name;
	private String mobile;
	private String email;
	private String occupation;
	private Boolean enable = true;	
	private String status;
	private String city;
	private String state;
	private Date creationDate;	
	private String createdby;	
	private String group_location;	
	private String country;
	private String pin;
	private String activityid;
	private String activityType;
	private Date modifiedDate;
	private String nameofbusiness;
	private String panno;
	private String location;
	private String packages;
	private String idproof;
	private String followupDate;
	private String followupTime;
	private String assignedTo;
	private String updatedBy;
	private String phcid;
	private Integer employeeId;
	private String closerremark;
	private String attendedDate;
	private String attendedTime;
	private Date next_followup_date;
	private String next_followup_type;
	
	public String getUpdatedBy()
   {
      return updatedBy;
   }
   public void setUpdatedBy(String updatedBy)
   {
      this.updatedBy = updatedBy;
   }
   private Set<Phc_Register_Feedback> register_Feedbacks;
	
	public Integer getRecord_id() {
		return record_id;
	}
	public String getFirst_name() {
		return first_name;
	}
	public String getLast_name() {
		return last_name;
	}
	public String getMobile() {
		return mobile;
	}
	public String getEmail() {
		return email;
	}
	public String getOccupation() {
		return occupation;
	}
	public boolean isEnable() {
		return enable;
	}
	public String getStatus() {
		return status;
	}
	public void setRecord_id(Integer record_id) {
		this.record_id = record_id;
	}
	public void setFirst_name(String first_name) {
		this.first_name = first_name;
	}
	public void setLast_name(String last_name) {
		this.last_name = last_name;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public void setOccupation(String occupation) {
		this.occupation = occupation;
	}
	public void setEnable(boolean enable) {
		this.enable = enable;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Boolean getEnable() {
		return enable;
	}
	public void setEnable(Boolean enable) {
		this.enable = enable;
	}
	public Date getCreationDate() {
		return creationDate;
	}
	public void setCreationDate(Date creationDate) {
		this.creationDate = creationDate;
	}
	public Set<Phc_Register_Feedback> getRegister_Feedbacks() {
		return register_Feedbacks;
	}
	public void setRegister_Feedbacks(Set<Phc_Register_Feedback> register_Feedbacks) {
		this.register_Feedbacks = register_Feedbacks;
	}	
	public String getCreatedby() {
		return createdby;
	}
	public void setCreatedby(String createdby) {
		this.createdby = createdby;
	}
	public String getGroup_location() {
		return group_location;
	}
	public void setGroup_location(String group_location) {
		this.group_location = group_location;
	}
	
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getPin() {
		return pin;
	}
	public void setPin(String pin) {
		this.pin = pin;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getActivityid() {
		return activityid;
	}
	public void setActivityid(String activityid) {
		this.activityid = activityid;
	}
	public Date getModifiedDate() {
		return modifiedDate;
	}
	
	public void setModifiedDate(Date modifiedDate) {
		this.modifiedDate = modifiedDate;
	}
	public String getActivityType() {
		return activityType;
	}
	public void setActivityType(String activityType) {
		this.activityType = activityType;
	}
	public String getPhcid() {
		return phcid;
	}
	public void setPhcid(String phcid) {
		this.phcid = phcid;
	}
   public String getNameofbusiness()
   {
      return nameofbusiness;
   }
   public void setNameofbusiness(String nameofbusiness)
   {
      this.nameofbusiness = nameofbusiness;
   }
   public String getPanno()
   {
      return panno;
   }
   public void setPanno(String panno)
   {
      this.panno = panno;
   }
   public String getLocation()
   {
      return location;
   }
   public void setLocation(String location)
   {
      this.location = location;
   }
   public String getPackages()
   {
      return packages;
   }
   public void setPackages(String packages)
   {
      this.packages = packages;
   }
   public String getIdproof()
   {
      return idproof;
   }
   public void setIdproof(String idproof)
   {
      this.idproof = idproof;
   }
   public String getFollowupDate()
   {
      return followupDate;
   }
   public void setFollowupDate(String followupDate)
   {
      this.followupDate = followupDate;
   }
   public String getFollowupTime()
   {
      return followupTime;
   }
   public void setFollowupTime(String followupTime)
   {
      this.followupTime = followupTime;
   }
   public String getAssignedTo()
   {
      return assignedTo;
   }

	public void setAssignedTo(String assignedTo) {
		this.assignedTo = assignedTo;
	}
	public Integer getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(Integer employeeId) {
		this.employeeId = employeeId;
	}
	public String getCloserremark() {
		return closerremark;
	}
	public void setCloserremark(String closerremark) {
		this.closerremark = closerremark;
	}
	public String getAttendedDate() {
		return attendedDate;
	}
	public void setAttendedDate(String attendedDate) {
		this.attendedDate = attendedDate;
	}
	public String getAttendedTime() {
		return attendedTime;
	}
	public void setAttendedTime(String attendedTime) {
		this.attendedTime = attendedTime;
	}
	public Date getNext_followup_date() {
		return next_followup_date;
	}
	public void setNext_followup_date(Date next_followup_date) {
		this.next_followup_date = next_followup_date;
	}
	public String getNext_followup_type() {
		return next_followup_type;
	}
	public void setNext_followup_type(String next_followup_type) {
		this.next_followup_type = next_followup_type;
	}
	
}
