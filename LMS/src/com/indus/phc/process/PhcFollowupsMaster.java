package com.indus.phc.process;
import java.util.Date;
public class PhcFollowupsMaster {
   private Integer recordid; 
   private String followup_desc;
   private String created_by;
   private String followup_code;
   private String related_to;
   private Boolean enable = true;   
   private Date modifiedDate; 
   private Date creationDate;
   private String updated_by;
   private String next_followup_type;
   private String attachment;
   
   public Integer getRecordid() {
      return recordid;
   }
   public String getFollowup_desc() {
      return followup_desc;
   }
   public String getCreated_by() {
      return created_by;
   }
   public String getFollowup_code() {
      return followup_code;
   }
   public String getRelated_to() {
      return related_to;
   }
   public boolean isEnable() {
      return enable;
   }
   public Date getModifiedDate() {
      return modifiedDate;
   }
   public Date getCreationDate() {
      return creationDate;
   }
  
   public void setRecordid(Integer recordid) {
      this.recordid = recordid;
   }
   public void setFollowup_desc(String followup_desc) {
      this.followup_desc = followup_desc;
   }
   public void setCreated_by(String created_by) {
      this.created_by = created_by;
   }
   public void setFollowup_code(String followup_code) {
      this.followup_code = followup_code;
   }
   public void setRelated_to(String related_to) {
      this.related_to = related_to;
   }
   public void setEnable(boolean enable) {
      this.enable = enable;
   }
   public void setModifiedDate(Date modifiedDate) {
      this.modifiedDate = modifiedDate;
   }
   public void setCreationDate(Date creationDate) {
      this.creationDate = creationDate;
   }

   @Override
   public String toString() {
      return "PhcFollowupsMaster [recordid=" + recordid + ", followup_desc="
            + followup_desc + ", created_by=" + created_by
            + ", followup_code=" + followup_code + ", related_to="
            + related_to + ", enable=" + enable + ", modifiedDate="
            + modifiedDate + ", creationDate=" + creationDate + ", next_followup_type=" 
            + next_followup_type + ", attachment=" + attachment + "]";
   }
   public String getUpdated_by()
   {
      return updated_by;
   }
   public void setUpdated_by(String updated_by)
   {
      this.updated_by = updated_by;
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