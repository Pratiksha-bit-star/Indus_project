package com.indus.source.export;
import java.sql.Clob;
import java.sql.Timestamp;
public class AllSourceExport {
	private int feedbackid;
	private int recordid;
	private String status;
	private String substatus;
	private String sourth;
	private String area;
	private Clob closerremark;
	private Timestamp followdate;
	private String openclosed;
	private String validinvalid;
	private String updatedBy;
	private Timestamp currentdate;
	private String validinreason;
	public int getFeedbackid() {
		return feedbackid;
	}
	public void setFeedbackid(int feedbackid) {
		this.feedbackid = feedbackid;
	}
	public int getRecordid() {
		return recordid;
	}
	public void setRecordid(int recordid) {
		this.recordid = recordid;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getSubstatus() {
		return substatus;
	}
	public void setSubstatus(String substatus) {
		this.substatus = substatus;
	}
	public String getSourth() {
		return sourth;
	}
	public void setSourth(String sourth) {
		this.sourth = sourth;
	}
	public String getArea() {
		return area;
	}
	public void setArea(String area) {
		this.area = area;
	}	
	
	public String getOpenclosed() {
		return openclosed;
	}
	public void setOpenclosed(String openclosed) {
		this.openclosed = openclosed;
	}
	public String getValidinvalid() {
		return validinvalid;
	}
	public void setValidinvalid(String validinvalid) {
		this.validinvalid = validinvalid;
	}
	public Timestamp getFollowdate() {
		return followdate;
	}
	public void setFollowdate(Timestamp followdate) {
		this.followdate = followdate;
	}
	public Timestamp getCurrentdate() {
		return currentdate;
	}
	public void setCurrentdate(Timestamp currentdate) {
		this.currentdate = currentdate;
	}
	public String getUpdatedBy()
	{
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy)
	{
		this.updatedBy = updatedBy;
	}
	public Clob getCloserremark() {
		return closerremark;
	}
	public void setCloserremark(Clob closerremark) {
		this.closerremark = closerremark;
	}
	public String getValidinreason() {
		return validinreason;
	}
	public void setValidinreason(String validinreason) {
		this.validinreason = validinreason;
	}
}
