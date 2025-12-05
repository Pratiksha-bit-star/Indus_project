package com.indus.source.form;

import java.util.Date;

public class EmployeeUserMappingTab {
	private Integer recordID;
	public Integer getRecordID() {
		return recordID;
	}
	public void setRecordID(Integer recordID) {
		this.recordID = recordID;
	}
	private String DEPARTMENT;
	private String SUB_DEPARTMENT;
	private String USERNAME;
	private String DEPTCOMBINATION;
	private boolean ENABLE;	private Date CREATION_DATE;
	private Date MODIFIED_DATE = new Date();
	private String UPDATED_BY;
	public Date getCREATION_DATE() {
		return CREATION_DATE;
	}
	public void setCREATION_DATE(Date cREATION_DATE) {
		CREATION_DATE = cREATION_DATE;
	}
	public Date getMODIFIED_DATE() {
		return MODIFIED_DATE;
	}
	public void setMODIFIED_DATE(Date mODIFIED_DATE) {
		MODIFIED_DATE = mODIFIED_DATE;
	}
	public String getUPDATED_BY() {
		return UPDATED_BY;
	}
	public void setUPDATED_BY(String uPDATED_BY) {
		UPDATED_BY = uPDATED_BY;
	}
	
	public String getDEPARTMENT() {
		return DEPARTMENT;
	}
	public void setDEPARTMENT(String dEPARTMENT) {
		DEPARTMENT = dEPARTMENT;
	}
	public String getSUB_DEPARTMENT() {
		return SUB_DEPARTMENT;
	}
	public void setSUB_DEPARTMENT(String sUB_DEPARTMENT) {
		SUB_DEPARTMENT = sUB_DEPARTMENT;
	}
	public String getUSERNAME() {
		return USERNAME;
	}
	public void setUSERNAME(String uSERNAME) {
		USERNAME = uSERNAME;
	}
	public String getDEPTCOMBINATION() {
		return DEPTCOMBINATION;
	}
	public void setDEPTCOMBINATION(String dEPTCOMBINATION) {
		DEPTCOMBINATION = dEPTCOMBINATION;
	}
	public boolean isENABLE() {
		return ENABLE;
	}
	public void setENABLE(boolean eNABLE) {
		ENABLE = eNABLE;
	}
}