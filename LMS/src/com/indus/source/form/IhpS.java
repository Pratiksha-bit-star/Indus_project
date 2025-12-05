package com.indus.source.form;
import java.util.Date;
public class IhpS {
	private int recordid;
	private String sources;
	private String uniquename;
	private Date creationDate;
	private Date modifiedDate = new Date();
	private boolean enable;
	private String department;
	public int getRecordid() {
		return recordid;
	}
	public void setRecordid(int record_id) {
		this.recordid = record_id;
	}
	public String getSources() {
		return sources;
	}
	public void setSources(String sources) {
		this.sources = sources;
	}
	public String getUniquename() {
		return uniquename;
	}
	public void setUniquename(String uniquename) {
		this.uniquename = uniquename;
	}
	public boolean getEnable() {
		return enable;
	}
	public void setEnable(boolean enable) {
		this.enable = enable;
	}
	public Date getCreationDate() {
		return creationDate;
	}
	public Date getModifiedDate() {
		return modifiedDate;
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
	public String toString()
	{
		return "SourcTh [recordid=" + recordid + ", sourceth=" + sources
				+ ", creationDate=" + creationDate + ", enabled=" + enable + "]";
	}
}
