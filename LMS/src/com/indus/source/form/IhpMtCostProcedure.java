package com.indus.source.form;
public class IhpMtCostProcedure {
	private Integer RECORD_ID;
	private String TREATMENT;
	private String SHORT_PROCE_DESC;
	private String PROCEDURE_URL;
	private String PROCEDURE_DETAILS;
	private Integer PRIORITY;
	private Integer ENABLE;
	private String DEPARTMENT;
	public Integer getRECORD_ID() {
		return RECORD_ID;
	}
	public String getTREATMENT() {
		return TREATMENT;
	}
	public void setTREATMENT(String tREATMENT) {
		TREATMENT = tREATMENT;
	}
	public String getSHORT_PROCE_DESC() {
		return SHORT_PROCE_DESC;
	}
	public void setSHORT_PROCE_DESC(String sHORT_PROCE_DESC) {
		SHORT_PROCE_DESC = sHORT_PROCE_DESC;
	}
	public String getPROCEDURE_URL() {
		return PROCEDURE_URL;
	}
	public void setPROCEDURE_URL(String pROCEDURE_URL) {
		PROCEDURE_URL = pROCEDURE_URL;
	}
	public String getPROCEDURE_DETAILS() {
		return PROCEDURE_DETAILS;
	}
	public void setPROCEDURE_DETAILS(String pROCEDURE_DETAILS) {
		PROCEDURE_DETAILS = pROCEDURE_DETAILS;
	}
	public Integer getPRIORITY() {
		return PRIORITY;
	}
	public void setPRIORITY(Integer pRIORITY) {
		PRIORITY = pRIORITY;
	}
	public Integer getENABLE() {
		return ENABLE;
	}
	public void setENABLE(Integer eNABLE) {
		ENABLE = eNABLE;
	}
	public void setRECORD_ID(Integer rECORD_ID) {
		RECORD_ID = rECORD_ID;
	}
	public String getDEPARTMENT() {
		return DEPARTMENT;
	}
	public void setDEPARTMENT(String dEPARTMENT) {
		DEPARTMENT = dEPARTMENT;
	}
	@Override
	public String toString() {
		return "IhpMtCostProcedue [RECORD_ID=" + RECORD_ID + ", TREATMENT="
				+ TREATMENT + ", SHORT_PROCE_DESC=" + SHORT_PROCE_DESC
				+ ", PROCEDURE_URL=" + PROCEDURE_URL + ", PROCEDURE_DETAILS="
				+ PROCEDURE_DETAILS + ", PRIORITY=" + PRIORITY + ", ENABLE="
				+ ENABLE + ", DEPARTMENT=" + DEPARTMENT + "]";
	}
}
