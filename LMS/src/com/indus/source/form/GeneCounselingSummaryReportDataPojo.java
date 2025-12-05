package com.indus.source.form;

import java.util.Date;

public class GeneCounselingSummaryReportDataPojo {

	private int record_id;
	private String beneficary_id;
	private String significant_clinical_history;
	private String nutrition_and_fitness;
	private String addtional_remarks;
	private Date creation_date;
	private Date modified_date;
	private String created_by;
	private String updated_by;
	private String report_version;
	private String nutrition_and_fitness_add;
	public int getRecord_id() {
		return record_id;
	}
	public void setRecord_id(int record_id) {
		this.record_id = record_id;
	}
	
	public String getBeneficary_id() {
		return beneficary_id;
	}
	public void setBeneficary_id(String beneficary_id) {
		this.beneficary_id = beneficary_id;
	}
	public String getSignificant_clinical_history() {
		return significant_clinical_history;
	}
	public void setSignificant_clinical_history(String significant_clinical_history) {
		this.significant_clinical_history = significant_clinical_history;
	}
	public String getNutrition_and_fitness() {
		return nutrition_and_fitness;
	}
	public void setNutrition_and_fitness(String nutrition_and_fitness) {
		this.nutrition_and_fitness = nutrition_and_fitness;
	}
	public String getAddtional_remarks() {
		return addtional_remarks;
	}
	public void setAddtional_remarks(String addtional_remarks) {
		this.addtional_remarks = addtional_remarks;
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
	public String getReport_version() {
		return report_version;
	}
	public void setReport_version(String report_version) {
		this.report_version = report_version;
	}
	public String getNutrition_and_fitness_add() {
		return nutrition_and_fitness_add;
	}
	public void setNutrition_and_fitness_add(String nutrition_and_fitness_add) {
		this.nutrition_and_fitness_add = nutrition_and_fitness_add;
	}
}
