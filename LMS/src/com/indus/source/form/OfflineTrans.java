package com.indus.source.form;

import java.util.Date;

public class OfflineTrans {
	private int RECORD_ID;
	private String NAME;
	private String AMOUNT;
	private String PAYMENT_MODE;
	private String USER_REF;
	private String MERCHANT_ID;
	private Date TXN_DATETIME;
	private String CARD_NO;
	private String REF_NO;
	private String CHARGE_SLIP;
	private String TERMINAL_ID;
	private String RECEIPT_NO;
	private String INSERTDATETIME;
	private String CUSTOMER_CONTACT;
	private String AUTH_CODE;
	private String STATUS;
	private String TRAN_ID;
	
	public int getRECORD_ID() {
		return RECORD_ID;
	}
	public void setRECORD_ID(int rECORD_ID) {
		RECORD_ID = rECORD_ID;
	}
	public String getNAME() {
		return NAME;
	}
	public void setNAME(String nAME) {
		NAME = nAME;
	}
	public String getAMOUNT() {
		return AMOUNT;
	}
	public void setAMOUNT(String aMOUNT) {
		AMOUNT = aMOUNT;
	}
	public String getPAYMENT_MODE() {
		return PAYMENT_MODE;
	}
	public void setPAYMENT_MODE(String pAYMENT_MODE) {
		PAYMENT_MODE = pAYMENT_MODE;
	}
	public String getUSER_REF() {
		return USER_REF;
	}
	public void setUSER_REF(String uSER_REF) {
		USER_REF = uSER_REF;
	}
	public String getMERCHANT_ID() {
		return MERCHANT_ID;
	}
	public void setMERCHANT_ID(String mERCHANT_ID) {
		MERCHANT_ID = mERCHANT_ID;
	}
	public Date getTXN_DATETIME() {
		return TXN_DATETIME;
	}
	public void setTXN_DATETIME(Date tXN_DATETIME) {
		TXN_DATETIME = tXN_DATETIME;
	}
	public String getCARD_NO() {
		return CARD_NO;
	}
	public void setCARD_NO(String cARD_NO) {
		CARD_NO = cARD_NO;
	}
	public String getREF_NO() {
		return REF_NO;
	}
	public void setREF_NO(String rEF_NO) {
		REF_NO = rEF_NO;
	}
	public String getCHARGE_SLIP() {
		return CHARGE_SLIP;
	}
	public void setCHARGE_SLIP(String cHARGE_SLIP) {
		CHARGE_SLIP = cHARGE_SLIP;
	}
	public String getTERMINAL_ID() {
		return TERMINAL_ID;
	}
	public void setTERMINAL_ID(String tERMINAL_ID) {
		TERMINAL_ID = tERMINAL_ID;
	}
	public String getRECEIPT_NO() {
		return RECEIPT_NO;
	}
	public void setRECEIPT_NO(String rECEIPT_NO) {
		RECEIPT_NO = rECEIPT_NO;
	}
	public String getINSERTDATETIME() {
		return INSERTDATETIME;
	}
	public void setINSERTDATETIME(String iNSERTDATETIME) {
		INSERTDATETIME = iNSERTDATETIME;
	}
	public String getCUSTOMER_CONTACT() {
		return CUSTOMER_CONTACT;
	}
	public void setCUSTOMER_CONTACT(String cUSTOMER_CONTACT) {
		CUSTOMER_CONTACT = cUSTOMER_CONTACT;
	}
	public String getAUTH_CODE() {
		return AUTH_CODE;
	}
	public void setAUTH_CODE(String aUTH_CODE) {
		AUTH_CODE = aUTH_CODE;
	}
	public String getSTATUS() {
		return STATUS;
	}
	public void setSTATUS(String sTATUS) {
		STATUS = sTATUS;
	}
	public String getTRAN_ID() {
		return TRAN_ID;
	}
	public void setTRAN_ID(String tRAN_ID) {
		TRAN_ID = tRAN_ID;
	}
	@Override
	public String toString() {
		return "OfflineTrans [RECORD_ID=" + RECORD_ID + ", NAME=" + NAME
				+ ", AMOUNT=" + AMOUNT + ", PAYMENT_MODE=" + PAYMENT_MODE
				+ ", USER_REF=" + USER_REF + ", MERCHANT_ID=" + MERCHANT_ID
				+ ", TXN_DATETIME=" + TXN_DATETIME + ", CARD_NO=" + CARD_NO
				+ ", REF_NO=" + REF_NO + ", CHARGE_SLIP=" + CHARGE_SLIP
				+ ", TERMINAL_ID=" + TERMINAL_ID + ", RECEIPT_NO=" + RECEIPT_NO
				+ ", INSERTDATETIME=" + INSERTDATETIME + ", CUSTOMER_CONTACT="
				+ CUSTOMER_CONTACT + ", AUTH_CODE=" + AUTH_CODE + ", STATUS="
				+ STATUS + ", TRAN_ID=" + TRAN_ID + "]";
	}
		
}