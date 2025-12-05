package com.indus.source.form;

import java.util.Date;

public class IhpGeneMicronutrientHistory {
	private Long record_id;
	private String beneficary_id;
	private String micronutrient;
	private int current_value1;
	private int current_value2;
	private int suggested_value1;
	private int suggested_value2;
	private String version_type;
	private String created_by;
	private Date creation_date;
	private Date modified_date;
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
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
	public String getVersion_type() {
		return version_type;
	}
	public void setVersion_type(String version_type) {
		this.version_type = version_type;
	}
	public Long getRecord_id() {
		return record_id;
	}
	public void setRecord_id(Long record_id) {
		this.record_id = record_id;
	}
	public String getBeneficary_id() {
		return beneficary_id;
	}
	public void setBeneficary_id(String beneficary_id) {
		this.beneficary_id = beneficary_id;
	}
	public String getMicronutrient() {
		return micronutrient;
	}
	public void setMicronutrient(String micronutrient) {
		this.micronutrient = micronutrient;
	}
	public int getCurrent_value1() {
		return current_value1;
	}
	public void setCurrent_value1(int current_value1) {
		this.current_value1 = current_value1;
	}
	public int getCurrent_value2() {
		return current_value2;
	}
	public void setCurrent_value2(int current_value2) {
		this.current_value2 = current_value2;
	}
	public int getSuggested_value1() {
		return suggested_value1;
	}
	public void setSuggested_value1(int suggested_value1) {
		this.suggested_value1 = suggested_value1;
	}
	public int getSuggested_value2() {
		return suggested_value2;
	}
	public void setSuggested_value2(int suggested_value2) {
		this.suggested_value2 = suggested_value2;
	}
	
	
}
