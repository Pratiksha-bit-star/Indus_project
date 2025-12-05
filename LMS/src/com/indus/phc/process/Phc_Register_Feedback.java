package com.indus.phc.process;
import java.util.Date;
public class Phc_Register_Feedback {
	private Integer feedback_id;
	private String lead_status;	
	private String activity_source;
	private String closerremark;
	private String fdate;
	private Date followdate;
	private String fdatetime;	
	private Date currentdate;
	private String followup_type;	
	private String activityid;
	private String created_by;
	private RegistrationPhc registrationPhc;
	private String attendedDate;
	private String attendedTime;
	private Date attendedDATETIME;
	private String next_followup_type;
	private String attachment;
	public Phc_Register_Feedback(){}
	public RegistrationPhc getRegistrationPhc() {
		return registrationPhc;
	}
	public void setRegistrationPhc(RegistrationPhc registrationPhc) {
		this.registrationPhc = registrationPhc;
	}
	public String getLead_status() {
		return lead_status;
	}
	public void setLead_status(String lead_status) {
		this.lead_status = lead_status;
	}
	public String getActivity_source() {
		return activity_source;
	}
	public void setActivity_source(String activity_source) {
		this.activity_source = activity_source;
	}
	public String getFollowup_type() {
		return followup_type;
	}
	public void setFollowup_type(String followup_type) {
		this.followup_type = followup_type;
	}
	public String getFdate() {
		return fdate;
	}
	public void setFdate(String fdate) {
		this.fdate = fdate;
	}
	public String getFdatetime() {
		return fdatetime;
	}
	public void setFdatetime(String fdatetime) {
		this.fdatetime = fdatetime;
	}
	public String getCloserremark() {
		return closerremark;
	}
	public void setCloserremark(String closerremark) {
		this.closerremark = closerremark;
	}
	public Integer getFeedback_id() {
		return feedback_id;
	}
	public void setFeedback_id(Integer feedback_id) {
		this.feedback_id = feedback_id;
	}
	public String getActivityid() {
		return activityid;
	}
	public void setActivityid(String activityid) {
		this.activityid = activityid;
	}
	public Date getFollowdate() {
		return followdate;
	}
	public void setFollowdate(Date followdate) {
		this.followdate = followdate;
	}
	public Date getCurrentdate() {
		return currentdate;
	}
	public void setCurrentdate(Date currentdate) {
		this.currentdate = currentdate;
	}
   public String getCreated_by()
   {
      return created_by;
   }
   public void setCreated_by(String created_by)
   {
      this.created_by = created_by;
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
}
