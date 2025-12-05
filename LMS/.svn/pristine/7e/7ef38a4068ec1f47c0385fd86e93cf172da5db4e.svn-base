package com.indus.source.dao;
import java.util.Date;
import java.util.List;
import com.indus.phc.process.Activity;
import com.indus.phc.process.PhcFollowupsMaster;
import com.indus.phc.process.PhcLead;
import com.indus.phc.process.RegistrationPhc;
import com.indus.source.form.PhcForm;
import com.indus.source.form.PhcTarget;
public interface PhcDao {

	public void addleadphc(PhcForm phclead);

	public PhcForm loadPhc(String username);
	
	public PhcTarget loadPhctarget(String username);

	public void addtargetphc(PhcTarget phctarget);

	public List<RegistrationPhc> viewregisterPhc(Date startDateObject, Date endDateObject, String status, String username);
	
	public RegistrationPhc getRegistrationPhcObject(Integer id);

	
	public boolean addPhc(RegistrationPhc addphc);

	
	public void updatePhc(RegistrationPhc updatephc);

	public List<Activity> viewActivityList(String startdate,
			String enddate);

	public void addPhcActivity(Activity addactivity);
	
	public String groupLocationName(String userName);

	public List getActivityByType(String activitytype, String userName);
	
	public PhcLead getPhcLead(Integer phcLeadId);

	public List<PhcLead> fetchPHCleads(Date startdate, Date enddate,
			String status, String username);

	public boolean addPHCLead(PhcLead phclead);

	public void addLeadFeed(PhcLead phclead);

	public List<PhcFollowupsMaster> listFollowupStatus();

	public List<String> phcgrouplocationsMaster();

	public List<String> listPhcSalesTypeMaster();

	public List<String> listIHPProductMaster();

	public List<String> phcactivitymaster();

	public List<Object> getAllactivatedPHC();
	
	public Activity getactivityPhcObject(Integer id);
	
	public List checkActivityStatus(String activityid);
	
	public List<PhcLead> PhcUserDetails(Integer id);

	public Integer getPhcStatusCount(Integer id);
	
	public String findCurrentUserChild(String userName);

	public List<PhcLead> getphcLeads(String startdate, String enddate, String usersList);

	public List<PhcLead> getLeads(String startdate, String enddate, String usersList);

	public RegistrationPhc getlistUserData(String fname, String lname,
			String phno);

	public PhcLead getPhcLeadData(String leadName, String mobile);

	public Integer getEmployeeId(String updatedBy);

	public List<PhcLead> GetphcRecipetDateReciptNo(String memid);

	public Integer getFollowupCount(Integer id,String followuptype);

	public List<String> listPhcName();

	public List<PhcLead> getReportLeads(String startDate, String endDate, String phcName);

	public String[] getphcdata(Integer id);

	public String getMemberIdd(String receiptNo);
}
