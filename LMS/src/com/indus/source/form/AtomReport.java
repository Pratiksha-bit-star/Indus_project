package com.indus.source.form;
import java.util.Date;
public class AtomReport {
	@Override
	public String toString() {
		return "AtomReport [REC_ID=" + REC_ID + ", TXN_ID=" + TXN_ID
				+ ", ATOM_TXN_ID=" + ATOM_TXN_ID + ", RESERVATION_ID="
				+ RESERVATION_ID + ", HOTEL_ID=" + HOTEL_ID + ", CALLER_ID="
				+ CALLER_ID + ", CALL_TYPE=" + CALL_TYPE + ", PAYMENT_TYPE="
				+ PAYMENT_TYPE + ", CARD_NUMBER=" + CARD_NUMBER + ", AMOUNT="
				+ AMOUNT + ", TXN_DATETIME=" + TXN_DATETIME + ", TXN_STATUS="
				+ TXN_STATUS + ", REASON=" + REASON + ", CHANNEL_TYPE="
				+ CHANNEL_TYPE + ", PG_TXN_ID=" + PG_TXN_ID + ", AUTH_CODE="
				+ AUTH_CODE + ", INSERTDATETIME=" + INSERTDATETIME + "]";
	}
	private int REC_ID;
	private String TXN_ID;
	private String ATOM_TXN_ID;
	private String RESERVATION_ID;
	private String HOTEL_ID;
	private String CALLER_ID;
	private String CALL_TYPE;
	private String PAYMENT_TYPE;
	private String CARD_NUMBER;
	private String AMOUNT;
	private Date TXN_DATETIME;
	private String TXN_STATUS;
	private String REASON;
	private String CHANNEL_TYPE;
	private String PG_TXN_ID;
	private String AUTH_CODE;
	private String INSERTDATETIME;
	public int getREC_ID() {
		return REC_ID;
	}
	public String getTXN_ID() {
		return TXN_ID;
	}
	public String getATOM_TXN_ID() {
		return ATOM_TXN_ID;
	}
	public String getRESERVATION_ID() {
		return RESERVATION_ID;
	}
	public String getHOTEL_ID() {
		return HOTEL_ID;
	}
	public String getCALLER_ID() {
		return CALLER_ID;
	}
	public String getCALL_TYPE() {
		return CALL_TYPE;
	}
	public String getPAYMENT_TYPE() {
		return PAYMENT_TYPE;
	}
	public String getCARD_NUMBER() {
		return CARD_NUMBER;
	}
	public String getAMOUNT() {
		return AMOUNT;
	}
	public Date getTXN_DATETIME() {
		return TXN_DATETIME;
	}
	public String getTXN_STATUS() {
		return TXN_STATUS;
	}
	public String getREASON() {
		return REASON;
	}
	public String getCHANNEL_TYPE() {
		return CHANNEL_TYPE;
	}
	public String getPG_TXN_ID() {
		return PG_TXN_ID;
	}
	public String getAUTH_CODE() {
		return AUTH_CODE;
	}
	public String getINSERTDATETIME() {
		return INSERTDATETIME;
	}
	public void setREC_ID(int rEC_ID) {
		REC_ID = rEC_ID;
	}
	public void setTXN_ID(String tXN_ID) {
		TXN_ID = tXN_ID;
	}
	public void setATOM_TXN_ID(String aTOM_TXN_ID) {
		ATOM_TXN_ID = aTOM_TXN_ID;
	}
	public void setRESERVATION_ID(String rESERVATION_ID) {
		RESERVATION_ID = rESERVATION_ID;
	}
	public void setHOTEL_ID(String hOTEL_ID) {
		HOTEL_ID = hOTEL_ID;
	}
	public void setCALLER_ID(String cALLER_ID) {
		CALLER_ID = cALLER_ID;
	}
	public void setCALL_TYPE(String cALL_TYPE) {
		CALL_TYPE = cALL_TYPE;
	}
	public void setPAYMENT_TYPE(String pAYMENT_TYPE) {
		PAYMENT_TYPE = pAYMENT_TYPE;
	}
	public void setCARD_NUMBER(String cARD_NUMBER) {
		CARD_NUMBER = cARD_NUMBER;
	}
	public void setAMOUNT(String aMOUNT) {
		AMOUNT = aMOUNT;
	}
	public void setTXN_DATETIME(Date tXN_DATETIME) {
		TXN_DATETIME = tXN_DATETIME;
	}
	public void setTXN_STATUS(String tXN_STATUS) {
		TXN_STATUS = tXN_STATUS;
	}
	public void setREASON(String rEASON) {
		REASON = rEASON;
	}
	public void setCHANNEL_TYPE(String cHANNEL_TYPE) {
		CHANNEL_TYPE = cHANNEL_TYPE;
	}
	public void setPG_TXN_ID(String pG_TXN_ID) {
		PG_TXN_ID = pG_TXN_ID;
	}
	public void setAUTH_CODE(String aUTH_CODE) {
		AUTH_CODE = aUTH_CODE;
	}
	public void setINSERTDATETIME(String iNSERTDATETIME) {
		INSERTDATETIME = iNSERTDATETIME;
	}
}
