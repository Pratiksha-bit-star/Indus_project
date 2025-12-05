package com.indus.phc.process;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
public class PhcLead 
{
	private Integer record_id;
	private String lead_name;
	private String mobile;
	private String alternateNo;
	private String email;
	private String cityName;
	private String groupLocation;
	private String country;
	private String pincode;
	private String activityId;
	private String activityType;
	private String status="PENDING";
	private String organiserphc;
	private String saletype;
	private String memberID;
	private Integer packageamount;
	private Integer nooffolowups ;
	private java.util.Date creationDate;
	private String createdBy;
	private Date modifieddate;
	private Boolean  enable = true;	
   private String currentleadstatus;
   private String updatedBy;
   private String assignedTo;
   private String comments;
   private String packagetaken;
   private String followuptype;
   private Integer employeeId;
   private String member_id;
   private String receiptDate;
   private String receiptNo;
   private String attendedDate;
   private String attendedTime;
   private Date next_followup_date;
   private String next_followup_type;
   private String mr_corp_Id ;
   private String cd_join_Date ;
	public String getFollowuptype() {
	return followuptype;
}
public void setFollowuptype(String followuptype) {
	this.followuptype = followuptype;
}
	public String getComments() {
	return comments;
}
public void setComments(String comments) {
	this.comments = comments;
}
	public String getAssignedTo()
   {
      return assignedTo;
   }
   public void setAssignedTo(String assignedTo)
   {
      this.assignedTo = assignedTo;
   }
   private Set<PHCLeadsFollowups> phcLeadFollowups = 
			new HashSet<PHCLeadsFollowups>(0);
	public Integer getRecord_id() {
		return record_id;
	}
	public String getMobile() {
		return mobile;
	}
	public String getEmail() {
		return email;
	}
	public String getGroupLocation() {
		return groupLocation;
	}
	public Boolean getEnable() {
		return enable;
	}
	public String getStatus() {
		return status;
	}
	public String getCityName() {
		return cityName;
	}
	public java.util.Date getCreationDate() {
		return creationDate;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public String getOrganiserphc() {
		return organiserphc;
	}
	public String getPackagetaken() {
		return packagetaken;
	}
	public Set<PHCLeadsFollowups> getPhcLeadFollowups() {
		return phcLeadFollowups;
	}
	public void setRecord_id(Integer record_id) {
		this.record_id = record_id;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public void setGroupLocation(String groupLocation) {
		this.groupLocation = groupLocation;
	}
	public void setEnable(Boolean enable) {
		this.enable = enable;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public void setCityName(String cityName) {
		this.cityName = cityName;
	}
	public void setCreationDate(java.util.Date creationDate) {
		this.creationDate = creationDate;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public void setOrganiserphc(String organiserphc) {
		this.organiserphc = organiserphc;
	}
	public void setPackagetaken(String packagetaken) {
		this.packagetaken = packagetaken;
	}
	public void setPhcLeadFollowups(Set<PHCLeadsFollowups> phcLeadFollowups) {
		this.phcLeadFollowups = phcLeadFollowups;
	}
	public String getSaletype() {
		return saletype;
	}
	public Integer getPackageamount() {
		return packageamount;
	}
	public Integer getNooffolowups() {
		return nooffolowups;
	}
	public String getMemberID() {
		return memberID;
	}
	public Date getModifieddate() {
		return modifieddate;
	}
	
	public void setSaletype(String saletype) {
		this.saletype = saletype;
	}
	public void setPackageamount(Integer packageamount) {
		this.packageamount = packageamount;
	}
	public void setNooffolowups(Integer nooffolowups) {
		this.nooffolowups = nooffolowups;
	}
	public void setMemberID(String memberID) {
		this.memberID = memberID;
	}
	public void setModifieddate(Date modifieddate) {
		this.modifieddate = modifieddate;
	}
	
	public String getCountry() {
		return country;
	}
	public String getPincode() {
		return pincode;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public void setPincode(String pincode) {
		this.pincode = pincode;
	}
	public String getLead_name() {
		return lead_name;
	}
	public void setLead_name(String lead_name) {
		this.lead_name = lead_name;
	}
	public String getCurrentleadstatus() {
		return currentleadstatus;
	}
	public void setCurrentleadstatus(String currentleadstatus) {
		this.currentleadstatus = currentleadstatus;
	}
	public String getActivityType() {
		return activityType;
	}
	public void setActivityType(String activityType) {
		this.activityType = activityType;
	}
	public void setActivityId(String activityId) {
		this.activityId = activityId;
	}
	public String getAlternateNo() {
		return alternateNo;
	}
	public void setAlternateNo(String alternateNo) {
		this.alternateNo = alternateNo;
	}
	public String getActivityId() {
		return activityId;
	}

	public Integer getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(Integer employeeId) {
		this.employeeId = employeeId;
	}

	public String getMember_id() {
		return member_id;
	}

	public void setMember_id(String member_id) {
		this.member_id = member_id;
	}

	public String getReceiptDate() {
		return receiptDate;
	}

	public void setReceiptDate(String receiptDate) {
		this.receiptDate = receiptDate;
	}

	public String getReceiptNo() {
		return receiptNo;
	}

	public void setReceiptNo(String receiptNo) {
		this.receiptNo = receiptNo;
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

	public String getMr_corp_Id() {System.out.println("getMr_corp_Id"+mr_corp_Id);
		return mr_corp_Id;
	}

	public void setMr_corp_Id(String mr_corp_Id) {
		this.mr_corp_Id = mr_corp_Id;
	}
	public String getCd_join_Date() {
		System.out.println("getCd_join_Date"+cd_join_Date);
		return cd_join_Date;
	}

	public void setCd_join_Date(String cd_join_Date) {
		this.cd_join_Date = cd_join_Date;
	}
	
	@Override
	public String toString() {
		return "PhcLead [record_id=" + record_id + ", lead_name=" + lead_name
				+ ", mobile=" + mobile + ", alternateNo=" + alternateNo + ", email="
				+ email + ", cityName=" + cityName + ", groupLocation="
				+ groupLocation + ", country=" + country + ", pincode="
				+ pincode + ", activityId=" + activityId + ", activityType="
				+ activityType + ", status=" + status + ", organiserphc="
				+ organiserphc + ", saletype=" + saletype + ", memberID="
				+ memberID + ", packageamount=" + packageamount
				+ ", nooffolowups=" + nooffolowups + ", creationDate="
				+ creationDate + ", createdBy=" + createdBy + ", modifieddate="
				+ modifieddate + ", enable=" + enable + ", currentleadstatus="
				+ currentleadstatus + ", packagetaken=" + packagetaken 
				+ ", comments=" + comments + ", employeeId=" + employeeId + ", member_id=" + member_id + "," 
				+ " receiptDate=" + receiptDate + ","+ " receiptNo=" + receiptNo + ","
				+ " attendedDate=" + attendedDate + ","+ " attendedTime=" + attendedTime + ","
				+ " next_followup_date=" + next_followup_date + ","+ " next_followup_type=" + next_followup_type + ","
			    + ", mr_corp_Id=" + mr_corp_Id + ", cd_join_Date="
				+ cd_join_Date + "]";
	}

   public String getUpdatedBy()
   {
      return updatedBy;
   }

   public void setUpdatedBy(String updatedBy)
   {
      this.updatedBy = updatedBy;
   }
}
