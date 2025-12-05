package com.indus.source.form;

import java.util.Date;

public class GeneCounselingSummaryStaticDataPojo {

	private int record_id;
	private String disease;
	private String priority;
	private String associated_risk_factors;
	private String survelliance_strategey;
	private Date creation_date;
	private Date modified_date;
	private String created_by;
	private String updated_by;
	private String REPORT_VERSION;
	private String GENDER;
	public int getRecord_id() {
		return record_id;
	}
	public void setRecord_id(int record_id) {
		this.record_id = record_id;
	}
	public String getDisease() {
		return disease;
	}
	public void setDisease(String disease) {
		this.disease = disease;
	}
	public String getPriority() {
		return priority;
	}
	public void setPriority(String priority) {
		this.priority = priority;
	}
	public String getAssociated_risk_factors() {
		return associated_risk_factors;
	}
	public void setAssociated_risk_factors(String associated_risk_factors) {
		this.associated_risk_factors = associated_risk_factors;
	}
	public String getSurvelliance_strategey() {
		return survelliance_strategey;
	}
	public void setSurvelliance_strategey(String survelliance_strategey) {
		this.survelliance_strategey = survelliance_strategey;
	}
	public Date getCreation_date() {
		return creation_date;
	}
	public void setCreation_date(Date creation_date) {
		this.creation_date = creation_date;
	}
	public Date getModified_date() {
		return modified_date;
	}
	public void setModified_date(Date modified_date) {
		this.modified_date = modified_date;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public String getUpdated_by() {
		return updated_by;
	}
	public void setUpdated_by(String updated_by) {
		this.updated_by = updated_by;
	}
	public String getREPORT_VERSION() {
		return REPORT_VERSION;
	}
	public void setREPORT_VERSION(String rEPORT_VERSION) {
		REPORT_VERSION = rEPORT_VERSION;
	}
	public String getGENDER() {
		return GENDER;
	}
	public void setGENDER(String gENDER) {
		GENDER = gENDER;
	}


}
