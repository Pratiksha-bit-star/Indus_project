package com.indus.source.form;

import java.util.Date;

public class MswipeFollowupMaster {
	
	private Integer record_id;
	private Date creation_date;
	private String tamplate_code;
	private String description;
	private boolean enable;
	private String sms_template;
	
	
	public Integer getRecord_id() {
		return record_id;
	}
	public void setRecord_id(Integer record_id) {
		this.record_id = record_id;
	}
	public Date getCreation_date() {
		return creation_date;
	}
	public void setCreation_date(Date creation_date) {
		this.creation_date = creation_date;
	}
	public String getTamplate_code() {
		return tamplate_code;
	}
	public void setTamplate_code(String tamplate_code) {
		this.tamplate_code = tamplate_code;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public boolean isEnable() {
		return enable;
	}
	public void setEnable(boolean enable) {
		this.enable = enable;
	}
	public String getSms_template() {
		return sms_template;
	}
	public void setSms_template(String sms_template) {
		this.sms_template = sms_template;
	}

}
