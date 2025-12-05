package com.indus.source.form;

import java.util.Date;

public class GeneSummaryAutoMasterDataPojo {
	private int record_id;
	private String traits;
	private String outcome;
	private String result;
	private String combination_code;
	private String comb_code_details;
	private String bmi_normal;
	private String bmi_overweight;
	private String bmi_obese;
	private String bmi_underweight;
	private String children_group;
	private String teenagers;
	private Date creation_date;
	private Date modified_date;
	private String created_by;
	private String updated_by;
	private int priority;
	private String recommendation;
	private String report_version;
	
	
	
	public int getRecord_id() {
		return record_id;
	}
	public void setRecord_id(int record_id) {
		this.record_id = record_id;
	}
	public String getTraits() {
		return traits;
	}
	public void setTraits(String traits) {
		this.traits = traits;
	}
	public String getOutcome() {
		return outcome;
	}
	public void setOutcome(String outcome) {
		this.outcome = outcome;
	}
	public String getResult() {
		return result;
	}
	public void setResult(String result) {
		this.result = result;
	}
	public String getCombination_code() {
		return combination_code;
	}
	public void setCombination_code(String combination_code) {
		this.combination_code = combination_code;
	}
	public String getComb_code_details() {
		return comb_code_details;
	}
	public void setComb_code_details(String comb_code_details) {
		this.comb_code_details = comb_code_details;
	}
	public String getBmi_normal() {
		return bmi_normal;
	}
	public void setBmi_normal(String bmi_normal) {
		this.bmi_normal = bmi_normal;
	}
	public String getBmi_overweight() {
		return bmi_overweight;
	}
	public void setBmi_overweight(String bmi_overweight) {
		this.bmi_overweight = bmi_overweight;
	}
	public String getBmi_obese() {
		return bmi_obese;
	}
	public void setBmi_obese(String bmi_obese) {
		this.bmi_obese = bmi_obese;
	}
	public String getBmi_underweight() {
		return bmi_underweight;
	}
	public void setBmi_underweight(String bmi_underweight) {
		this.bmi_underweight = bmi_underweight;
	}
	public String getChildren_group() {
		return children_group;
	}
	public void setChildren_group(String children_group) {
		this.children_group = children_group;
	}
	public String getTeenagers() {
		return teenagers;
	}
	public void setTeenagers(String teenagers) {
		this.teenagers = teenagers;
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
	public int getPriority() {
		return priority;
	}
	public void setPriority(int priority) {
		this.priority = priority;
	}
	public String getRecommendation() {
		return recommendation;
	}
	public void setRecommendation(String recommendation) {
		this.recommendation = recommendation;
	}
	public String getReport_version() {
		return report_version;
	}
	public void setReport_version(String report_version) {
		this.report_version = report_version;
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + priority;
		return result;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		GeneSummaryAutoMasterDataPojo other = (GeneSummaryAutoMasterDataPojo) obj;
		if (priority != other.priority)
			return false;
		return true;
	}
	
	

}
