package com.indus.source.form;

import java.util.Date;

public class Mvt_Hospital {

	private Integer SR_NO;
	private String HOSPITAL_NAME;
	private String LOCATION;
	private String HOSPITAL_ADDRESS;
	private String CITY;
	private String HOSPITAL_INFORMATION;
	private String ACCREDIATIONS;
	private String DEPARTMENT;
	private String HOSPITAL_COUNTRY;
	private String TREATEMENT;	
	private Integer ENABLE;
	private String STATE;
	private String HOSPITAL_SPECIALITY;
	private String ESTABLISHED_YEAR;
	private String URL;
	private String HOSPITAL_PHOTOGRAPH;
	private String NO_OF_ICU_BEDS;
	private String HOSPITAL_LOGO;
	private String FACILITIES;
	private String HOS_CITY_PRIORITY;
	private String TERMS_AND_SPECIALITIES;
	private String HOSPITAL_PRIORITY;
	private String TOP_HOS_PRIORITY;
	
	public Integer getSR_NO() {
		return SR_NO;
	}
	public void setSR_NO(Integer sR_NO) {
		SR_NO = sR_NO;
	}
	public String getHOSPITAL_NAME() {
		return HOSPITAL_NAME;
	}
	public void setHOSPITAL_NAME(String hOSPITAL_NAME) {
		HOSPITAL_NAME = hOSPITAL_NAME;
	}
	public String getLOCATION() {
		return LOCATION;
	}
	public void setLOCATION(String lOCATION) {
		LOCATION = lOCATION;
	}
	public String getHOSPITAL_ADDRESS() {
		return HOSPITAL_ADDRESS;
	}
	public void setHOSPITAL_ADDRESS(String hOSPITAL_ADDRESS) {
		HOSPITAL_ADDRESS = hOSPITAL_ADDRESS;
	}
	public String getCITY() {
		return CITY;
	}
	public void setCITY(String cITY) {
		CITY = cITY;
	}
	public String getHOSPITAL_INFORMATION() {
		return HOSPITAL_INFORMATION;
	}
	public void setHOSPITAL_INFORMATION(String hOSPITAL_INFORMATION) {
		HOSPITAL_INFORMATION = hOSPITAL_INFORMATION;
	}
	public String getACCREDIATIONS() {
		return ACCREDIATIONS;
	}
	public void setACCREDIATIONS(String aCCREDIATIONS) {
		ACCREDIATIONS = aCCREDIATIONS;
	}
	public String getDEPARTMENT() {
		return DEPARTMENT;
	}
	public void setDEPARTMENT(String dEPARTMENT) {
		DEPARTMENT = dEPARTMENT;
	}
	public String getHOSPITAL_COUNTRY() {
		return HOSPITAL_COUNTRY;
	}
	public void setHOSPITAL_COUNTRY(String hOSPITAL_COUNTRY) {
		HOSPITAL_COUNTRY = hOSPITAL_COUNTRY;
	}
	public String getTREATEMENT() {
		return TREATEMENT;
	}
	public void setTREATEMENT(String tREATEMENT) {
		TREATEMENT = tREATEMENT;
	}
	public String getTOP_HOS_PRIORITY() {
		return TOP_HOS_PRIORITY;
	}
	public void setTOP_HOS_PRIORITY(String tOP_HOS_PRIORITY) {
		TOP_HOS_PRIORITY = tOP_HOS_PRIORITY;
	}
	public Integer getENABLE() {
		return ENABLE;
	}
	public void setENABLE(Integer eNABLE) {
		ENABLE = eNABLE;
	}
	public String getSTATE() {
		return STATE;
	}
	public void setSTATE(String sTATE) {
		STATE = sTATE;
	}
	public String getHOSPITAL_SPECIALITY() {
		return HOSPITAL_SPECIALITY;
	}
	public void setHOSPITAL_SPECIALITY(String hOSPITAL_SPECIALITY) {
		HOSPITAL_SPECIALITY = hOSPITAL_SPECIALITY;
	}
	public String getESTABLISHED_YEAR() {
		return ESTABLISHED_YEAR;
	}
	public void setESTABLISHED_YEAR(String eSTABLISHED_YEAR) {
		ESTABLISHED_YEAR = eSTABLISHED_YEAR;
	}
	public String getURL() {
		return URL;
	}
	public void setURL(String uRL) {
		URL = uRL;
	}
	public String getHOSPITAL_PHOTOGRAPH() {
		return HOSPITAL_PHOTOGRAPH;
	}
	public void setHOSPITAL_PHOTOGRAPH(String hOSPITAL_PHOTOGRAPH) {
		HOSPITAL_PHOTOGRAPH = hOSPITAL_PHOTOGRAPH;
	}
	public String getNO_OF_ICU_BEDS() {
		return NO_OF_ICU_BEDS;
	}
	public void setNO_OF_ICU_BEDS(String nO_OF_ICU_BEDS) {
		NO_OF_ICU_BEDS = nO_OF_ICU_BEDS;
	}
	public String getHOSPITAL_LOGO() {
		return HOSPITAL_LOGO;
	}
	public void setHOSPITAL_LOGO(String hOSPITAL_LOGO) {
		HOSPITAL_LOGO = hOSPITAL_LOGO;
	}
	public String getFACILITIES() {
		return FACILITIES;
	}
	public void setFACILITIES(String fACILITIES) {
		FACILITIES = fACILITIES;
	}
	public String getHOS_CITY_PRIORITY() {
		return HOS_CITY_PRIORITY;
	}
	public void setHOS_CITY_PRIORITY(String hOS_CITY_PRIORITY) {
		HOS_CITY_PRIORITY = hOS_CITY_PRIORITY;
	}
	public String getTERMS_AND_SPECIALITIES() {
		return TERMS_AND_SPECIALITIES;
	}
	public void setTERMS_AND_SPECIALITIES(String tERMS_AND_SPECIALITIES) {
		TERMS_AND_SPECIALITIES = tERMS_AND_SPECIALITIES;
	}
	public String getHOSPITAL_PRIORITY() {
		return HOSPITAL_PRIORITY;
	}
	public void setHOSPITAL_PRIORITY(String hOSPITAL_PRIORITY) {
		HOSPITAL_PRIORITY = hOSPITAL_PRIORITY;
	}
	@Override
	public String toString() {
		return "Mvt_Hospital [SR_NO=" + SR_NO + ", HOSPITAL_NAME="
				+ HOSPITAL_NAME + ", LOCATION=" + LOCATION
				+ ", HOSPITAL_ADDRESS=" + HOSPITAL_ADDRESS + ", CITY=" + CITY
				+ ", HOSPITAL_INFORMATION=" + HOSPITAL_INFORMATION
				+ ", ACCREDIATIONS=" + ACCREDIATIONS + ", DEPARTMENT="
				+ DEPARTMENT + ", HOSPITAL_COUNTRY=" + HOSPITAL_COUNTRY
				+ ", TREATEMENT=" + TREATEMENT + ", TOP_HOS_PRIORITY="
				+ TOP_HOS_PRIORITY + ", ENABLE=" + ENABLE + ", STATE=" + STATE
				+ ", HOSPITAL_SPECIALITY=" + HOSPITAL_SPECIALITY
				+ ", ESTABLISHED_YEAR=" + ESTABLISHED_YEAR + ", URL=" + URL
				+ ", HOSPITAL_PHOTOGRAPH=" + HOSPITAL_PHOTOGRAPH
				+ ", NO_OF_ICU_BEDS=" + NO_OF_ICU_BEDS + ", HOSPITAL_LOGO="
				+ HOSPITAL_LOGO + ", FACILITIES=" + FACILITIES
				+ ", HOS_CITY_PRIORITY=" + HOS_CITY_PRIORITY
				+ ", TERMS_AND_SPECIALITIES=" + TERMS_AND_SPECIALITIES
				+ ", HOSPITAL_PRIORITY=" + HOSPITAL_PRIORITY + "]";
	}


}