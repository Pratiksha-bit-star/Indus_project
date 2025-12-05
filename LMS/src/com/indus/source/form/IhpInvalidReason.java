package com.indus.source.form;
import java.util.Date;
public class IhpInvalidReason {
	private int recordid;
	private String reason;
	private String validity;
	private Date creationDate;
	private Date modifiedDate = new Date();
	private boolean enable;
	private String department;
	public boolean isEnable() {
		return enable;
	}
	public void setEnable(boolean enable) {
		this.enable = enable;
	}
	
	public int getRecordid() {
		return recordid;
	}
	public String getReason() {
		return reason;
	}
	public String getValidity() {
		return validity;
	}
	public Date getCreationDate() {
		return creationDate;
	}
	public Date getModifiedDate() {
		return modifiedDate;
	}
	
	public void setRecordid(int recordid) {
		this.recordid = recordid;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}
	public void setValidity(String validity) {
		this.validity = validity;
	}
	public void setCreationDate(Date creationDate) {
		this.creationDate = creationDate;
	}
	public void setModifiedDate(Date modifiedDate) {
		this.modifiedDate = modifiedDate;
	}
	public String getDepartment()
	{
		return department;
	}
	
	public void setDepartment(String department)
	{
		this.department = department;
	}
	@Override
	public String toString() {
		return "IhpInvalidReason [recordid=" + recordid + ", reason=" + reason + ", validity=" + validity
				+ ", creationDate=" + creationDate + ", modifiedDate=" + modifiedDate + ", enable=" + enable
				+ ", department=" + department + "]";
	}
	
}
