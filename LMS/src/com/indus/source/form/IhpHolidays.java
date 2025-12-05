package com.indus.source.form;
import java.util.Date;
public class IhpHolidays {
	private int recordid;
	private Date holiday;
	private String category;
	private String type;
	private Date creationDate;
	private Date modifiedDate = new Date();
	private Boolean enable;
	private String department;
	private String holiday_occasion;
	public int getRecordid() {
		return recordid;
	}
	public void setRecordid(int record_id) {
		this.recordid = record_id;
	}
	public Date getCreationDate() {
		return creationDate;
	}
	public Date getModifiedDate() {
		return modifiedDate;
	}
	public void setCreationDate(Date creationDate) {
		this.creationDate = creationDate;
	}
	public void setModifiedDate(Date modifiedDate) {
		this.modifiedDate = modifiedDate;
	}
	public Boolean getEnable() {
		return enable;
	}
	public void setEnable(Boolean enable) {
		this.enable = enable;
	}
	public String getDepartment()
	{
		return department;
	}
	public void setDepartment(String department)
	{
		this.department = department;
	}
	public Date getHoliday() {
		return holiday;
	}
	public void setHoliday(Date holiday) {
		this.holiday = holiday;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getHoliday_occasion() {
		return holiday_occasion;
	}
	public void setHoliday_occasion(String holiday_occasion) {
		this.holiday_occasion = holiday_occasion;
	}
	@Override
	public String toString()
	{
		return "SourcTh [recordid=" + recordid + ", sourceth=" + holiday
				+ ", creationDate=" + creationDate + ", enabled=" + enable + "]";
	}
}
