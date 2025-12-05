package com.indus.source.form;
import java.util.Date;
public class Messenger {
	private Integer msgId;
	private Integer sendto_memberid;
	private Integer msg_createdby;
	private Date msg_createddt;
	private java.lang.String reminder_yn;
	private Date reminder_on;
	private java.lang.String msg_content;
	private java.lang.String type;
	private Boolean replied;
	private Boolean enable;
	private Integer relationalId;
	private String mm_level;
	public Integer getMsgId() {
		return msgId;
	}
	public void setMsgId(Integer msgId) {
		this.msgId = msgId;
	}
	public Integer getSendto_memberid() {
		return sendto_memberid;
	}
	public void setSendto_memberid(Integer sendto_memberid) {
		this.sendto_memberid = sendto_memberid;
	}
	public Integer getMsg_createdby() {
		return msg_createdby;
	}
	public void setMsg_createdby(Integer msg_createdby) {
		this.msg_createdby = msg_createdby;
	}
	public Date getMsg_createddt() {
		return msg_createddt;
	}
	public void setMsg_createddt(Date msg_createddt) {
		this.msg_createddt = msg_createddt;
	}
	public java.lang.String getReminder_yn() {
		return reminder_yn;
	}
	public void setReminder_yn(java.lang.String reminder_yn) {
		this.reminder_yn = reminder_yn;
	}
	public Date getReminder_on() {
		return reminder_on;
	}
	public void setReminder_on(Date reminder_on) {
		this.reminder_on = reminder_on;
	}
	public java.lang.String getMsg_content() {
		return msg_content;
	}
	public void setMsg_content(java.lang.String msg_content) {
		this.msg_content = msg_content;
	}
	public java.lang.String getType() {
		return type;
	}
	public void setType(java.lang.String type) {
		this.type = type;
	}
	public Boolean getReplied() {
		return replied;
	}
	public void setReplied(Boolean replied) {
		this.replied = replied;
	}
	public Boolean getEnable() {
		return enable;
	}
	public void setEnable(Boolean enable) {
		this.enable = enable;
	}
	public Integer getRelationalId() {
		return relationalId;
	}
	public void setRelationalId(Integer relationalId) {
		this.relationalId = relationalId;
	}
	public String getMm_level() {
		return mm_level;
	}
	public void setMm_level(String mm_level) {
		this.mm_level = mm_level;
	}
}
