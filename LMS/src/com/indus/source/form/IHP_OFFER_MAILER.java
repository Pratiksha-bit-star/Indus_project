package com.indus.source.form;
public class IHP_OFFER_MAILER {
	private Integer RECORD_ID;
	private Integer GROUP_ID;
	private Boolean ENABLED;
	private String EMAIL_ID;
	private String CREATED_BY;
	private String UPDATED_BY;
	public Integer getGROUP_ID() {
		return GROUP_ID;
	}
	public void setGROUP_ID(Integer gROUP_ID) {
		GROUP_ID = gROUP_ID;
	}
	public Integer getRECORD_ID() {
		return RECORD_ID;
	}
	public void setRECORD_ID(Integer rECORD_ID) {
		RECORD_ID = rECORD_ID;
	}
	public Boolean getENABLED() {
		return ENABLED;
	}
	public void setENABLED(Boolean eNABLED) {
		ENABLED = eNABLED;
	}
	public String getEMAIL_ID() {
		return EMAIL_ID;
	}
	public void setEMAIL_ID(String eMAIL_ID) {
		EMAIL_ID = eMAIL_ID;
	}
	public String getCREATED_BY() {
		return CREATED_BY;
	}
	public void setCREATED_BY(String cREATED_BY) {
		CREATED_BY = cREATED_BY;
	}
	public String getUPDATED_BY() {
		return UPDATED_BY;
	}
	public void setUPDATED_BY(String uPDATED_BY) {
		UPDATED_BY = uPDATED_BY;
	}
}
