package com.indus.phc.process;
import java.util.Date;
public class PHCLeadsFollowups {
	private Integer record_id;
   private String followupType; 
   private String activityType;
   private String comments; 	
	private Date FollowupDate; 
	private Date creationDate;
	private String activityId;
	private String createdBy;
	private String leadstatus;
	private PhcLead phclead; 
	private String fdatetime;	
	private String group_location;	
	private String attendedDate;
	private String attendedTime;
	private Date attendedDATETIME;
	private String next_followup_type;
	private String attachment;
	private String member_id;
	public Integer getRecord_id() {
		return record_id;
	}
	public String getFollowupType() {
		return followupType;
	}
	public String getComments() {
		return comments;
	}
	
	public Date getFollowupDate() {
		return FollowupDate;
	}
	public Date getCreationDate() {
		return creationDate;
	}
	public String getActivityId() {
		return activityId;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public String getLeadstatus() {
		return leadstatus;
	}
	public void setRecord_id(Integer record_id) {
		this.record_id = record_id;
	}
	public void setFollowupType(String followupType) {
		this.followupType = followupType;
	}
	public void setComments(String comments) {
		this.comments = comments;
	}

	public void setFollowupDate(Date followupDate) {
		FollowupDate = followupDate;
	}
	public void setCreationDate(Date creationDate) {
		this.creationDate = creationDate;
	}
	public void setActivityId(String activityId) {
		this.activityId = activityId;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public void setLeadstatus(String leadstatus) {
		this.leadstatus = leadstatus;
	}
	public PhcLead getPhclead() {
		return phclead;
	}
	public void setPhclead(PhcLead phclead) {
		this.phclead = phclead;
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
	@Override
	public String toString() {
		return "PHCLeadsFollowups [record_id=" + record_id + ", followupType="
				+ followupType + ", comments=" + comments + ", FollowupDate="
				+ FollowupDate + ", creationDate=" + creationDate
				+ ", activityId=" + activityId + ", createdBy=" + createdBy
				+ ", leadstatus=" + leadstatus + ", attendedDATETIME=" + attendedDATETIME 
				+ ", next_followup_type=" + next_followup_type + "]";
	}
	
	public String getActivityType() {
		return activityType;
	}
	public void setActivityType(String activityType) {
		this.activityType = activityType;
	}
	public String getFdatetime() {
		return fdatetime;
	}
	public void setFdatetime(String fdatetime) {
		this.fdatetime = fdatetime;
	}
	public String getGroup_location() {
		return group_location;
	}
	public void setGroup_location(String group_location) {
		this.group_location = group_location;
	}
	
	public Date getAttendedDATETIME() {
		return attendedDATETIME;
	}
	public void setAttendedDATETIME(Date attendedDATETIME) {
		this.attendedDATETIME = attendedDATETIME;
	}
	public String getNext_followup_type() {
		return next_followup_type;
	}
	public void setNext_followup_type(String next_followup_type) {
		this.next_followup_type = next_followup_type;
	}
	public String getAttachment() {
		return attachment;
	}
	public void setAttachment(String attachment) {
		this.attachment = attachment;
	}
	
	public String getMember_id() {
		return member_id;
	}
	public void setMember_id(String member_id) {
		this.member_id = member_id;
	}
}
