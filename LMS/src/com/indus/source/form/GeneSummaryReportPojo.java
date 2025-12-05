package com.indus.source.form;

import java.sql.Date;

import org.hibernate.Hibernate;

/**
 * @author alaknanda.gawade
 *
 */
public class GeneSummaryReportPojo {
    private String barcode;
	private String beneficary_id;
	private String name;
	private Integer age=0;
	private String gender;
	private String nutrition_and_fitness;
	String addtional_remarks;
	private String significant_clinical_history;
	private String associated_risk_factors;
	private String survelliance_strategey;
	private String risk_level;
	private String Diseaselist;
	private Integer age_of_relative=0;
	private String Relation;
	private String disease;
	private String ehr_id;
	private String visit_id;
	private String sum_report_status;
	private String physician_comment;
	private Date  physician_comment_date;
	private Date  date_of_file_send_status;
	private String  summary_report_send_status;
	private Date  date_approvedreject_reason;
	private String  physician_status;
	private String  report_approvedreject_reason;
	private String  send_to_physician_status;
	private Date  date_of_send_to_physician;
	private String  created_by;
	private String  examine_by;
	private String record_id;
	private String member_id;
	private String report_version;
	private String nutrition_and_fitness_add;
	private String  report_path;
	private String  eng_report_loc;
	private String  email_id;
	private String  contact_no;
	public String getBarcode() {
		return barcode;
	}
	public void setBarcode(String barcode) {
		this.barcode = barcode;
	}
	public String getBeneficary_id() {
		return beneficary_id;
	}
	public void setBeneficary_id(String beneficary_id) {
		this.beneficary_id = beneficary_id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Integer getAge() {
		return age;
	}
	public void setAge(Integer age) {
		this.age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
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
	public String getSignificant_clinical_history() {
		return significant_clinical_history;
	}
	public void setSignificant_clinical_history(String significant_clinical_history) {
		this.significant_clinical_history = significant_clinical_history;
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
	public String getRisk_level() {
		return risk_level;
	}
	public void setRisk_level(String risk_level) {
		this.risk_level = risk_level;
	}
	public String getDiseaselist() {
		return Diseaselist;
	}
	public void setDiseaselist(String diseaselist) {
		Diseaselist = diseaselist;
	}
	public Integer getAge_of_relative() {
		return age_of_relative;
	}
	public void setAge_of_relative(Integer age_of_relative) {
		this.age_of_relative = age_of_relative;
	}
	public String getRelation() {
		return Relation;
	}
	public void setRelation(String relation) {
		Relation = relation;
	}
	public String getDisease() {
		return disease;
	}
	public void setDisease(String disease) {
		this.disease = disease;
	}
	public String getEhr_id() {
		return ehr_id;
	}
	public void setEhr_id(String ehr_id) {
		this.ehr_id = ehr_id;
	}
	public String getVisit_id() {
		return visit_id;
	}
	public void setVisit_id(String visit_id) {
		this.visit_id = visit_id;
	}
	public String getSum_report_status() {
		return sum_report_status;
	}
	public void setSum_report_status(String sum_report_status) {
		this.sum_report_status = sum_report_status;
	}
	public String getPhysician_comment() {
		return physician_comment;
	}
	public void setPhysician_comment(String physician_comment) {
		this.physician_comment = physician_comment;
	}
	public Date getPhysician_comment_date() {
		return physician_comment_date;
	}
	public void setPhysician_comment_date(Date physician_comment_date) {
		this.physician_comment_date = physician_comment_date;
	}
	public Date getDate_of_file_send_status() {
		return date_of_file_send_status;
	}
	public void setDate_of_file_send_status(Date date_of_file_send_status) {
		this.date_of_file_send_status = date_of_file_send_status;
	}
	public String getSummary_report_send_status() {
		return summary_report_send_status;
	}
	public void setSummary_report_send_status(String summary_report_send_status) {
		this.summary_report_send_status = summary_report_send_status;
	}
	public Date getDate_approvedreject_reason() {
		return date_approvedreject_reason;
	}
	public void setDate_approvedreject_reason(Date date_approvedreject_reason) {
		this.date_approvedreject_reason = date_approvedreject_reason;
	}
	public String getPhysician_status() {
		return physician_status;
	}
	public void setPhysician_status(String physician_status) {
		this.physician_status = physician_status;
	}
	public String getReport_approvedreject_reason() {
		return report_approvedreject_reason;
	}
	public void setReport_approvedreject_reason(String report_approvedreject_reason) {
		this.report_approvedreject_reason = report_approvedreject_reason;
	}
	public String getSend_to_physician_status() {
		return send_to_physician_status;
	}
	public void setSend_to_physician_status(String send_to_physician_status) {
		this.send_to_physician_status = send_to_physician_status;
	}
	public Date getDate_of_send_to_physician() {
		return date_of_send_to_physician;
	}
	public void setDate_of_send_to_physician(Date date_of_send_to_physician) {
		this.date_of_send_to_physician = date_of_send_to_physician;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public String getExamine_by() {
		return examine_by;
	}
	public void setExamine_by(String examine_by) {
		this.examine_by = examine_by;
	}
	public String getRecord_id() {
		return record_id;
	}
	public void setRecord_id(String record_id) {
		this.record_id = record_id;
	}
	public String getMember_id() {
		return member_id;
	}
	public void setMember_id(String member_id) {
		this.member_id = member_id;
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
	public String getReport_path() {
		return report_path;
	}
	public void setReport_path(String report_path) {
		this.report_path = report_path;
	}
	public String getEng_report_loc() {
		return eng_report_loc;
	}
	public void setEng_report_loc(String eng_report_loc) {
		this.eng_report_loc = eng_report_loc;
	}
	public String getEmail_id() {
		return email_id;
	}
	public void setEmail_id(String email_id) {
		this.email_id = email_id;
	}
	public String getContact_no() {
		return contact_no;
	}
	public void setContact_no(String contact_no) {
		this.contact_no = contact_no;
	}
	
	
}
