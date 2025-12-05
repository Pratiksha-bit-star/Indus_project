package com.indus.source.form;
import java.util.Date;
import com.indus.constant.UtilityClass;
public class IhpInfomail {
    private int record_id;
	private Date currentDate;
	private Date mailDate;
	private String ccmessage;
	private String subjectmessage;
	private String emailmessage;
	private boolean enabled;
	private String frommessage;
	private String tomessage;
	private String receviedfrom;
	private String source;
	private String mailType;
	public String getSubjectmessage() {
		return subjectmessage;
	}
	public void setSubjectmessage(String subjectmessage) {
		this.subjectmessage = subjectmessage;
	}
	
	public boolean isEnabled() {
		return enabled;
	}
	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}
	public Date getCurrentDate() {
		return currentDate;
	}
	public void setCurrentDate(Date currentDate) {
		this.currentDate = currentDate;
	}
	public Date getMailDate() {
		return mailDate;
	}
	public void setMailDate(Date mailDate) {
		this.mailDate = mailDate;
	}	
	public String getFrommessage() {
		return frommessage;
	}
	public void setFrommessage(String frommessage) {
		this.frommessage = UtilityClass.replaceAngularTags(frommessage);
	}
	public String getEmailmessage() {
		return emailmessage;
	}
	public void setEmailmessage(String emailmessage) {
		this.emailmessage = emailmessage;
	}
	public String getTomessage() {
		return tomessage;
	}
	public void setTomessage(String tomessage) {
		this.tomessage = UtilityClass.replaceAngularTags(tomessage);
	}
	public String getCcmessage() {
		return ccmessage;
	}
	public void setCcmessage(String ccmessage) {
		this.ccmessage = UtilityClass.replaceAngularTags(ccmessage);
	}
	public int getRecord_id() {
		return record_id;
	}
	public void setRecord_id(int record_id) {
		this.record_id = record_id;
	}
	public String getReceviedfrom() {
		return receviedfrom;
	}
	public void setReceviedfrom(String receviedfrom) {
		this.receviedfrom = receviedfrom;
	}
	public String getSource()
	{
		return source;
	}
	public void setSource(String source)
	{
		this.source = source;
	}	
	public String getMailType()
	{
		return mailType;
	}
	public void setMailType(String mailType)
	{
		this.mailType = mailType;
	}
}
