package com.indus.source.form;
public class Mvt_Cost {
	private Integer RECORD_ID;
	private String TREATMENT_NAME;
	private Integer TREATMENT_USD_COST;
	private Integer DAYS_IN_HOSPITAL;
	private Integer OUTSIDE_HOSPITAL;
	private Integer ENABLE;
	private String COUNTRY;
	private String STAR_3_HOTEL_USD;
	private String STAR_4_5_HOTEL_USD;
	private String REGULAR_FOOD_USD;
	private String VARIETY_FOOD_USD;
	private String DAILY_COMMUTE_USD;
	public Integer getRECORD_ID() {
		return RECORD_ID;
	}
	public void setRECORD_ID(Integer rECORD_ID) {
		RECORD_ID = rECORD_ID;
	}
	public String getTREATMENT_NAME() {
		return TREATMENT_NAME;
	}
	public void setTREATMENT_NAME(String tREATMENT_NAME) {
		TREATMENT_NAME = tREATMENT_NAME;
	}
	public Integer getTREATMENT_USD_COST() {
		return TREATMENT_USD_COST;
	}
	public void setTREATMENT_USD_COST(Integer tREATMENT_USD_COST) {
		TREATMENT_USD_COST = tREATMENT_USD_COST;
	}
	public Integer getDAYS_IN_HOSPITAL() {
		return DAYS_IN_HOSPITAL;
	}
	public void setDAYS_IN_HOSPITAL(Integer dAYS_IN_HOSPITAL) {
		DAYS_IN_HOSPITAL = dAYS_IN_HOSPITAL;
	}
	public Integer getOUTSIDE_HOSPITAL() {
		return OUTSIDE_HOSPITAL;
	}
	public void setOUTSIDE_HOSPITAL(Integer oUTSIDE_HOSPITAL) {
		OUTSIDE_HOSPITAL = oUTSIDE_HOSPITAL;
	}
	public Integer getENABLE() {
		return ENABLE;
	}
	public void setENABLE(Integer eNABLE) {
		ENABLE = eNABLE;
	}
	public String getCOUNTRY() {
		return COUNTRY;
	}
	public void setCOUNTRY(String cOUNTRY) {
		COUNTRY = cOUNTRY;
	}
	public String getSTAR_3_HOTEL_USD() {
		return STAR_3_HOTEL_USD;
	}
	public void setSTAR_3_HOTEL_USD(String sTAR_3_HOTEL_USD) {
		STAR_3_HOTEL_USD = sTAR_3_HOTEL_USD;
	}
	public String getSTAR_4_5_HOTEL_USD() {
		return STAR_4_5_HOTEL_USD;
	}
	public void setSTAR_4_5_HOTEL_USD(String sTAR_4_5_HOTEL_USD) {
		STAR_4_5_HOTEL_USD = sTAR_4_5_HOTEL_USD;
	}
	public String getREGULAR_FOOD_USD() {
		return REGULAR_FOOD_USD;
	}
	public void setREGULAR_FOOD_USD(String rEGULAR_FOOD_USD) {
		REGULAR_FOOD_USD = rEGULAR_FOOD_USD;
	}
	public String getVARIETY_FOOD_USD() {
		return VARIETY_FOOD_USD;
	}
	public void setVARIETY_FOOD_USD(String vARIETY_FOOD_USD) {
		VARIETY_FOOD_USD = vARIETY_FOOD_USD;
	}
	public String getDAILY_COMMUTE_USD() {
		return DAILY_COMMUTE_USD;
	}
	public void setDAILY_COMMUTE_USD(String dAILY_COMMUTE_USD) {
		DAILY_COMMUTE_USD = dAILY_COMMUTE_USD;
	}
	@Override
	public String toString() {
		return "Mvt_Cost [RECORD_ID=" + RECORD_ID + ", TREATMENT_NAME="
				+ TREATMENT_NAME + ", TREATMENT_USD_COST=" + TREATMENT_USD_COST
				+ ", DAYS_IN_HOSPITAL=" + DAYS_IN_HOSPITAL
				+ ", OUTSIDE_HOSPITAL=" + OUTSIDE_HOSPITAL + ", ENABLE="
				+ ENABLE + ", COUNTRY=" + COUNTRY + ", STAR_3_HOTEL_USD="
				+ STAR_3_HOTEL_USD + ", STAR_4_5_HOTEL_USD="
				+ STAR_4_5_HOTEL_USD + ", REGULAR_FOOD_USD=" + REGULAR_FOOD_USD
				+ ", VARIETY_FOOD_USD=" + VARIETY_FOOD_USD
				+ ", DAILY_COMMUTE_USD=" + DAILY_COMMUTE_USD + "]";
	}	
}
