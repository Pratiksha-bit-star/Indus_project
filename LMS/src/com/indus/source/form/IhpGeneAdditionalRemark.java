package com.indus.source.form;

import java.util.Date;

public class IhpGeneAdditionalRemark {
	private Long record_id;
	private String beneficary_id;
	private String version_type;
	private String created_by;
	private Date creation_date;
	private Date modified_date;
	private String additional_remark;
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
	public String getAdditional_remark() {
		return additional_remark;
	}
	public void setAdditional_remark(String additional_remark) {
		this.additional_remark = additional_remark;
	}
	
}
