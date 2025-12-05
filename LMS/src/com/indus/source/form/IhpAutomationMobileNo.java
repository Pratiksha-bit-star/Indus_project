package com.indus.source.form;

import java.util.Date;

public class IhpAutomationMobileNo {
	private int recordid;
	private String contactno;
	private boolean enable;
	private Date creationDate;
	private Date modifiedDate = new Date();

	public boolean isEnable() {
		return enable;
	}

	public void setEnable(boolean enable) {
		this.enable = enable;
	}

	public int getRecordid() {
		return recordid;
	}

	public void setRecordid(int recordid) {
		this.recordid = recordid;
	}

	public String getContactno() {
		return contactno;
	}

	public void setContactno(String contactno) {
		this.contactno = contactno;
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

	@Override
	public String toString() {
		return "IhpAutomationMobileNo [recordid=" + recordid + ", contactno=" + contactno + ", enable=" + enable
				+ ", creationDate=" + creationDate + ", modifiedDate=" + modifiedDate + "]";
	}

}