package com.indus.source.form;
import java.util.Date;
public class JoiningType {
	private int recordid;
	private String joiningCode;
	private String joiningType;
	private Date creationDate;
	private Date modifiedDate = new Date();
	private boolean enable; 
	private String displayName;
	private String displayedCurrency;
	private int ordr;
	
	public int getRecordid() {
		return recordid;
	}
	public String getJoiningCode() {
		return joiningCode;
	}
	public String getJoiningType() {
		return joiningType;
	}
	public Date getCreationDate() {
		return creationDate;
	}
	public Date getModifiedDate() {
		return modifiedDate;
	}
	public boolean isEnable() {
		return enable;
	}
	public String getDisplayName() {
		return displayName;
	}
	public String getDisplayedCurrency() {
		return displayedCurrency;
	}
	public void setRecordid(int recordid) {
		this.recordid = recordid;
	}
	public void setJoiningCode(String joiningCode) {
		this.joiningCode = joiningCode;
	}
	public void setJoiningType(String joiningType) {
		this.joiningType = joiningType;
	}
	public void setCreationDate(Date creationDate) {
		this.creationDate = creationDate;
	}
	public void setModifiedDate(Date modifiedDate) {
		this.modifiedDate = modifiedDate;
	}
	public void setEnable(boolean enable) {
		this.enable = enable;
	}
	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}
	public void setDisplayedCurrency(String displayedCurrency) {
		this.displayedCurrency = displayedCurrency;
	}
	public int getOrdr() {
		return ordr;
	}
	public void setOrdr(int ordr) {
		this.ordr = ordr;
	}
}