package com.indus.source.form;

import java.util.Date;

public class IhpGenePersonalDetails {
	private Long record_id;
	private String beneficary_id;
	private String version_type;
	private String created_by;
	private Date creation_date;
	private Date modified_date;
	private String name;
	private int age;
	private String gender;
	private double bmi;
	private String target_objectives;
	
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
	public String getVersion_type() {
		return version_type;
	}
	public void setVersion_type(String version_type) {
		this.version_type = version_type;
	}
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
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public double getBmi() {
		return bmi;
	}
	public void setBmi(double bmi) {
		this.bmi = bmi;
	}
	public String getTarget_objectives() {
		return target_objectives;
	}
	public void setTarget_objectives(String target_objectives) {
		this.target_objectives = target_objectives;
	}
	
}
