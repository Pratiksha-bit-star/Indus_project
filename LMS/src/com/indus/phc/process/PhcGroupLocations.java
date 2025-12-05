package com.indus.phc.process;
import java.util.Date;
public class PhcGroupLocations {
	private Integer record_id;
	private String group_location_name;
	private String created_by;
	private Boolean enable;
	private Date creationDate;
	private Date modifiedDate;
	private String updated_by;
	private String phcUserName;
	public Integer getRecord_id() {
		return record_id;
	}

	public void setRecord_id(Integer record_id) {
		this.record_id = record_id;
	}

	public String getGroup_location_name() {
		return group_location_name;
	}

	public void setGroup_location_name(String group_location_name) {
		this.group_location_name = group_location_name;
	}

	public String getCreated_by() {
		return created_by;
	}

	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	public Boolean getEnable() {
		return enable;
	}

	public void setEnable(Boolean enable) {
		this.enable = enable;
	}

	public Date getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(Date creationDate) {
		this.creationDate = creationDate;
	}

	public Date getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(Date modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getUpdated_by() {
		return updated_by;
	}

	public void setUpdated_by(String updated_by) {
		this.updated_by = updated_by;
	}
	public String getPhcUserName() {
		return phcUserName;
	}

	public void setPhcUserName(String phcUserName) {
		this.phcUserName = phcUserName;
	}

	@Override
	public String toString() {
		return "PhcGroupLocations [record_id=" + record_id
				+ ", group_location_name=" + group_location_name
				+ ", created_by=" + created_by + ", enable=" + enable
				+ ", creationDate=" + creationDate + ", modifiedDate="
				+ modifiedDate + ", updated_by=" + updated_by + ", phcUserName=" + phcUserName + "]";
	}
}