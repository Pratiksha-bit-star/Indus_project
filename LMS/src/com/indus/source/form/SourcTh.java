package com.indus.source.form;

import java.util.Date;
public class SourcTh {
	
	private int recordid;
	private String sourceth;
	private Date creationDate;
	private Date modifiedDate = new Date();
	private boolean enabled;
	private String department;
	
	public int getRecordid() {
		return recordid;
	}
	public void setRecordid(int recordid) {
		this.recordid = recordid;
	}
	public String getSourceth() {
		return sourceth;
	}
	public void setSourceth(String sourceth) {
		this.sourceth = sourceth;
	}
	public Date getCreationDate()
	{
		return creationDate;
	}
	public void setCreationDate(Date creationDate)
	{
		this.creationDate = creationDate;
	}
	public boolean isEnabled()
	{
		return enabled;
	}
	public void setEnabled(boolean enabled)
	{
		this.enabled = enabled;
	}
	
	public Date getModifiedDate()
	{
		return modifiedDate;
	}

	public void setModifiedDate(Date modifiedDate)
	{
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
		return "SourcTh [recordid=" + recordid + ", sourceth=" + sourceth
				+ ", creationDate=" + creationDate + ", enabled=" + enabled + "]";
	}
}
