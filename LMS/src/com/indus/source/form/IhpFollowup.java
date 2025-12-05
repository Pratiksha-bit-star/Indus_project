package com.indus.source.form;
import java.util.Date;
public class IhpFollowup {
	private int recordid;
	private Date creationDate;
	private String templatecode;
	private String description;
	private boolean enable;
	public int getRecordid() {
		return recordid;
	}
	public Date getCreationDate() {
		return creationDate;
	}
	public String getTemplatecode() {
		return templatecode;
	}
	public String getDescription() {
		return description;
	}

	public String getSms_template() {
		return sms_template;
	}
	public void setRecordid(int recordid) {
		this.recordid = recordid;
	}
	public void setCreationDate(Date creationDate) {
		this.creationDate = creationDate;
	}
	public void setTemplatecode(String templatecode) {
		this.templatecode = templatecode;
	}
	public void setDescription(String description) {
		this.description = description;
	}

	public void setSms_template(String sms_template) {
		this.sms_template = sms_template;
	}
	public boolean isEnable() {
		return enable;
	}
	public void setEnable(boolean enable) {
		this.enable = enable;
	}
	private String sms_template;
}
