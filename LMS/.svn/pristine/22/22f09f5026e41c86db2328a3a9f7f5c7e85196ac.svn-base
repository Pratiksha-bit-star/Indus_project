package com.indus.source.form;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TVT {
	
	private int record_id;
	private String agent_name;
	private String agent_id;
	private String date_time;
	private String call_duration;
	private String call_status;
	private String cus_disposition;
	private String remarks;
	private String customer_no;
	
	
	public int getRecord_id() {
		return record_id;
	}
	public void setRecord_id(int record_id) {
		this.record_id = record_id;
	}
	public String getAgent_name() {
		
		
		return agent_name;
	}
	public void setAgent_name(String agent_name) {
		this.agent_name = agent_name;
	}
	public String getAgent_id() {
		return agent_id;
	}
	public void setAgent_id(String agent_id) {
		this.agent_id = agent_id;
	}
	public String getDate_time() {
		return date_time;
	}
	public void setDate_time(String date_time) {
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");		
		Date date = null;
		try {
			date = dateFormat.parse(date_time.replace(".0", ""));
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
	
		String validdate = dateFormat.format(date);
		
		this.date_time = validdate;
	}
	public String getCall_duration() {
		return call_duration;
	}
	public void setCall_duration(String call_duration) {
		this.call_duration = call_duration;
	}
	public String getCall_status() {
		return call_status;
	}
	public void setCall_status(String call_status) {
		this.call_status = call_status;
	}
	public String getCus_disposition() {
		return cus_disposition;
	}
	public void setCus_disposition(String cus_disposition) {
		this.cus_disposition = cus_disposition;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getCustomer_no() {
		return customer_no;
	}
	public void setCustomer_no(String customer_no) {
		this.customer_no = customer_no;
	}
	

}
