package com.indus.source.service;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.indus.phc.process.Activity;
import com.indus.phc.process.PHCLeadsFollowups;
import com.indus.phc.process.PhcFollowupsMaster;
import com.indus.phc.process.PhcLead;
import com.indus.phc.process.Phc_Register_Feedback;
import com.indus.phc.process.RegistrationPhc;
import com.indus.source.beans.PhcAchievement;
import com.indus.source.form.PhcForm;
import com.indus.source.form.PhcTarget;

public interface Phcservices 
{

	void addleadphc(PhcForm phcform);
	public PhcForm loadPhc(String username);
	public void addtargetphc(PhcTarget phctarget);
	public PhcTarget loadPhctarget(String username);
	public PhcAchievement phcCalculatePercent(PhcForm phcForm, PhcTarget phcTarget);
	public List<RegistrationPhc> viewregisterPhc(String startdate, String enddate, String status, String userName);
	public Boolean addPhc(RegistrationPhc addphc, String userName,int empId);
	public RegistrationPhc listFeedbacksForRecordID(Integer id);
	public Activity listUpdateFeedbacksForRecordID(Integer id);
	public void updatePhcFeedback(Phc_Register_Feedback updatephc, Integer id, String userName, String[] arr);
	public List<Activity> viewActivityList(String startdate, String enddate);
	void addPhcActivity(Activity addactivity, String userName,String location);
	public List getActivityByType(String activitytype, String userName);
	public String listFeedbacksofLead(Integer id);
	public List<PhcLead> fetchPHCleads(String startDate, String endDate, String status,
			String userName);
	public boolean addPHCLead(PhcLead phclead, Map<String, String> allRequestParams,String location,Integer empid);
	public void addLeadFeed(PHCLeadsFollowups followup, Map<String,String> allRequestParams,String location, Integer empId);
	public List<PhcFollowupsMaster> listFollowupStatus();
	public List<String> phcgrouplocationsMaster();
	public List<String> listPhcSalesTypeMaster();
	public List<String> listIHPProductMaster();
	public List<String> phcactivitymaster();
	public List<Object> getAllactivatedPHC();
	public List checkActivityStatus(String activityid);
	public List<PhcLead> PhcUserDetails(Integer id);
	public Integer getPhcStatusCount(Integer id);
	public String groupLocationName(String userName);
	public String findCurrentUserChild(String userName);
	List<PhcLead> getphcLeads(String startdate, String enddate, String usersList);
	List<PhcLead> getLeads(String startdate, String enddate, String usersList);
	public RegistrationPhc listUserData(String fname, String lname, String phno);
	public PhcLead listPhcLeadData(String leadName, String mobile);
	public Integer getEmployeeId(String userName);
	public  List<PhcLead> GetphcRecipetDateReciptNo(String member_id);
	
	public Integer getFollowupCount(Integer id,String followuptype);
	public List<String> listPhcName();
	public List<PhcLead> getReportLeads(String startDate, String endDate,
			String phcName);
	String[] checkLeadphcStatus(Integer id);
	public String getMemberIdd(String receiptNo);
	
}
