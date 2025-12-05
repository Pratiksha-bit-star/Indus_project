package com.indus.source.form;

import java.util.Date;

public class PresentMedicationsDataObjects {
	
	private int record_id;
	private String beneficary_id;
	private String trade_name;
	private String generic_name;
	private Date creation_date;
    private Date modified_date;
    private String created_by;
    private String updated_by;
    //private String report_version;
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
	public String getTrade_name() {
		return trade_name;
	}
	public void setTrade_name(String trade_name) {
		this.trade_name = trade_name;
	}
	public String getGeneric_name() {
		return generic_name;
	}
	public void setGeneric_name(String generic_name) {
		this.generic_name = generic_name;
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
	/*public String getReport_version() {
		return report_version;
	}
	public void setReport_version(String report_version) {
		this.report_version = report_version;
	}*/
	@Override
	public String toString() {
		return "PresentMedicationsDataObjects [record_id=" + record_id + ", beneficary_id=" + beneficary_id
				+ ", trade_name=" + trade_name + ", generic_name=" + generic_name + ", creation_date=" + creation_date
				+ ", modified_date=" + modified_date + ", created_by=" + created_by + ", updated_by=" + updated_by
				+ "]";
	}
	
}
