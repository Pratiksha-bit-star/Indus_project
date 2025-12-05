package com.indus.source.form;

import java.text.SimpleDateFormat;
import java.util.Date;

public class PromocodeDetails {

	private int recordid;
	private String eventcode;
	private String promocode;
	private String type;
	private String usedbefore;
	private String status;
	private String usagecount;
	private String specialpromo;
	private Date fromdate;
	private String fromdateStr;
	private Date todate;
	private String todateStr;
	
	public int getRecordid() {
		return recordid;
	}
	public void setRecordid(int recordid) {
		this.recordid = recordid;
	}
	public String getEventcode() {
		return eventcode;
	}
	public void setEventcode(String eventcode) {
		this.eventcode = eventcode;
	}
	public String getPromocode() {
		return promocode;
	}
	public void setPromocode(String promocode) {
		this.promocode = promocode;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getUsedbefore() {
		return usedbefore;
	}
	public void setUsedbefore(String usedbefore) {
		this.usedbefore = usedbefore;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getUsagecount() {
		return usagecount;
	}
	public void setUsagecount(String usagecount) {
		this.usagecount = usagecount;
	}
	public String getSpecialpromo() {
		return specialpromo;
	}
	public void setSpecialpromo(String specialpromo) {
		this.specialpromo = specialpromo;
	}
	public Date getFromdate() {
		return fromdate;
	}
	public void setFromdate(Date fromdate) {
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
		if(fromdate!=null) {
			String dateString = sdf.format(fromdate);
			this.fromdateStr = dateString.toString();
			this.fromdate = fromdate;
		}		
	}
	public String getFromdateStr() {
		return fromdateStr;
	}
	public void setFromdateStr(String fromdateStr) {
		this.fromdateStr = fromdateStr;
	}
	public Date getTodate() {
		return todate;
	}
	public void setTodate(Date todate) {
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
		if(todate!=null) {
			String dateString = sdf.format(todate);
			this.todateStr = dateString.toString();
			this.todate = todate;
		}
	}
	public String getTodateStr() {
		return todateStr;
	}
	public void setTodateStr(String todateStr) {
		this.todateStr = todateStr;
	}
	
}
