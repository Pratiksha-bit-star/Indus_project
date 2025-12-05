package com.indus.source.form;

public class MedGeneExportPojo {
	
	private String BENEFICIARY_ID;
	private String BENEFICIARY_NAME;
	private String BARCODE_ID,GENE;
	private String MEMBER_ID;
	private String CATOGERY;
	private String SEX;
	private String DRUG_NAME;
	private String DRUG_RESPONSE;
	private String SYMBOL;
	private String PHENOTYPE;
	private String RECOMENDATION;
	private String AGE;
	
	public String getBENEFICIARY_ID() {
		return BENEFICIARY_ID;
	}
	public void setBENEFICIARY_ID(String bENEFICIARY_ID) {
		BENEFICIARY_ID = bENEFICIARY_ID;
	}
	public String getBENEFICIARY_NAME() {
		return BENEFICIARY_NAME;
	}
	public void setBENEFICIARY_NAME(String bENEFICIARY_NAME) {
		BENEFICIARY_NAME = bENEFICIARY_NAME;
	}
	public String getBARCODE_ID() {
		return BARCODE_ID;
	}
	public void setBARCODE_ID(String bARCODE_ID) {
		BARCODE_ID = bARCODE_ID;
	}
	public String getGENE() {
		return GENE;
	}
	public void setGENE(String gENE) {
		GENE = gENE;
	}
	public String getMEMBER_ID() {
		return MEMBER_ID;
	}
	public void setMEMBER_ID(String mEMBER_ID) {
		MEMBER_ID = mEMBER_ID;
	}
	public String getCATOGERY() {
		return CATOGERY;
	}
	public void setCATOGERY(String cATOGERY) {
		CATOGERY = cATOGERY;
	}
	public String getSEX() {
		return SEX;
	}
	public void setSEX(String sEX) {
		SEX = sEX;
	}
	public String getDRUG_NAME() {
		return DRUG_NAME;
	}
	public void setDRUG_NAME(String dRUG_NAME) {
		DRUG_NAME = dRUG_NAME;
	}
	public String getSYMBOL() {
		return SYMBOL;
	}
	public void setSYMBOL(String sYMBOL) {
		SYMBOL = sYMBOL;
	}
	public String getPHENOTYPE() {
		return PHENOTYPE;
	}
	public void setPHENOTYPE(String pHENOTYPE) {
		PHENOTYPE = pHENOTYPE;
	}
	public String getRECOMENDATION() {
		return RECOMENDATION;
	}
	public void setRECOMENDATION(String rECOMENDATION) {
		RECOMENDATION = rECOMENDATION;
	}
	public String getDRUG_RESPONSE() {
		return DRUG_RESPONSE;
	}
	public void setDRUG_RESPONSE(String dRUG_RESPONSE) {
		DRUG_RESPONSE = dRUG_RESPONSE;
	}
	public String getAGE() {
		return AGE;
	}
	public void setAGE(String aGE) {
		AGE = aGE;
	}
	@Override
	public String toString() {
		return "MedGeneExportPojo [BENEFICIARY_ID=" + BENEFICIARY_ID + ", BENEFICIARY_NAME=" + BENEFICIARY_NAME
				+ ", BARCODE_ID=" + BARCODE_ID + ", GENE=" + GENE + ", MEMBER_ID=" + MEMBER_ID + ", CATOGERY="
				+ CATOGERY + ", SEX=" + SEX + ", DRUG_NAME=" + DRUG_NAME + ", DRUG_RESPONSE=" + DRUG_RESPONSE
				+ ", SYMBOL=" + SYMBOL + ", PHENOTYPE=" + PHENOTYPE + ", RECOMENDATION=" + RECOMENDATION + ", AGE="
				+ AGE + "]";
	}
	
	
}
