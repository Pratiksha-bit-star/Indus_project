package com.indus.source.service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.TreeMap;

import org.springframework.web.multipart.MultipartFile;

import com.indus.source.form.HctCreateLead;
import com.indus.source.form.CorporateCustomerFeedback;
import com.indus.source.form.FollowupTypeMaster;
import com.indus.source.form.IhpInvalidReason;
import com.indus.source.form.Source;
import com.indus.source.form.SubStatus;
import com.indus.source.form.Test_hdfc;
import com.indus.source.model.CorporateLead;
import com.indus.source.process.AllFeedback;
import com.indus.source.process.ClobAllLead;
import com.indus.source.process.Leadprocess;
import com.indus.source.process.TRFeedback;
import com.indus.user.model.User;


public interface CorporateService
{
   public List<CorporateLead> listCorporateLeads(Date startdate, Date enddate,String callername);
   public int addCorporateLead(Source corporateLead);
   public String getcorporateuser();
   public String getuaecorporateAdmin();
   public String getempanelmentuser();
   public void addCorporateContact(AllFeedback contact, Leadprocess link);
   public void addMarketingContact(AllFeedback contact, Leadprocess link);
   public void updateCorporateContact(AllFeedback allFeedback,
         Leadprocess leadproc);
   public String validinvalid(String id);
   public String[] checkLeadStatus(String id);
   public String listFeedbacksForRecordID(String recordID);
   public String getInquiry_type(String Id);
   public User getCallername(String username);
   public void assignLeadsToAnotherUser(String retval, String userName,String loginUser);
   public boolean addTRFeedback(TRFeedback trFeedback, Test_hdfc test_hdfc);
   public List<String> listSubs();
   public void updateInquirytype(int id,String comp,String empno,String type,String corporate_email);
   public List<CorporateLead> listcorporateleadFollowUp(Date startdate, Date enddate,String callername);
   public List<String> EnquiryStatusData();
   public List<FollowupTypeMaster> listFollowupTypes();
   public List listCorpoMailIds();
   public List<HctCreateLead> listEmpanelmentLeadsHtcByFollowUp(Date startdate, Date enddate,String status);
   public Integer getEquiryStatus(String enquiryStatus);
   public List<String> getIndependdatalist(String id);
   public List<String> getdependdatalist(String id);
   public List<CorporateLead> listEmpanelmentLeads(Date startdate, Date enddate,String callername,String deptUsersList,String distrName);
   public List<CorporateLead> listMVTLeads(Date startdate, Date enddate,String callername,String deptUsersList,String distrName);
   public TreeMap<String, String> listEmpUname();
   public void addEmpanelmentContact(AllFeedback contact, Leadprocess link);
   public List<CorporateLead> getlistEmpanelmentleadFollowUp(Date startdate,Date enddate, String callername);
   public Integer getFollowUpCount(int id);
   public TreeMap<String, String> listEmpUnameUaeCorpo();
   public List<CorporateLead> listuaecorporatelead(Date startdate, Date enddate,String callername,String deptUsersList,String distrName);
   public void addUaeLeadContact(AllFeedback allFeedback, Leadprocess leadproc);
   public List<CorporateLead> getlistUaecorporateleadFollowUp(Date startdate,Date enddate, String callername);
   public TreeMap<String, String> getEmpanelmentEmpList();
   public List<ClobAllLead> getCorporateHistory(String emailid, String mobileno, String recordId ,String clientname);
   public List<String> getIndiaCorporateEnquiryStatusData(String string);
   //public void saveEmpanelmentLead(String patientName, String MiddleName,String LastName,String treatmentRequirement,String EDD, String country, String state, String city, String leadDate, String insuranceName);
   public List<HctCreateLead> getHtcLeadData(Date startdate, Date enddate,String status);
   public HctCreateLead getDataById(String id);
   public String listFeedbacksForRecordIDHct(String Id);
   public List<HctCreateLead> listEmpanelmentLeadsHtc(Date startdate, Date enddate,String status);
   public List<String> getStates(String id);
   public List<String> getCities(String id);
   public List<String> getCountries();
   public void saveFollowUpFrom(String record_Id, String hospitalName, String status, String subStatus,
		String followupDate, String patient, String insurance, String hospital,
		String admissionDate, String reason,String Admission_Count,BigDecimal approximate_Cost, String probability, int no_of_followups,String Contact_No);
    public List<String> getInsuranceName();
	public void updateInsurance(String insuranceName);
	public void updateState(String state, String country);
	public void updateCity(String city, String state);
	public void updateCountry(String country);
	public void updatetreatment(String treatmentRequirement, String specialty);
	public List<String> getSpecialty();
	public void updatecreateleadform(String Record_Id,String country, String state_Name, String city,String TreatmentRequirement);
	public List<String> getTreatment(String id);
	public List<String> getCity();
	public String getTelesalesuser();
	public void updateCorpContact(Source source, AllFeedback allFeedback, Leadprocess leadProcess);
	public String listFeedbacksForRecordIDCorp(String id);
	public List<CorporateLead> listmarketingleadFollowUp(Date startdate, Date enddate);
	public String getMarketinguser();
	public void updateMarketingContact(AllFeedback allFeedback, Leadprocess leadProcess);
	public List<IhpInvalidReason> getValidReasonList(String v_NVCHECK);
	public List<SubStatus> getSubStatusList();
	public List<CorporateLead> listB2BleadFollowUp(Date startDate, Date endDate, String callerName);
	public String getB2Buser();
	public void addB2BContact(AllFeedback allFeedback, Leadprocess leadproc);
	public List<String> getEnquiryStatusList();
	public String listB2BFeedbacksForRecordID(String id);
	public void updateB2BInquirytype(int id, String empno, String string, String string2);
	public void updateB2BContact(AllFeedback allFeedback, Leadprocess leadProcess);
	void saveEmpanelmentLead(String patientName, String MiddleName, String LastName, String treatmentRequirement,
			String EDD, String country, String state, String city, String leadDate, String insuranceName,
			String approximate_Cost);
	
	public void saveBannerDetails(Long clientId, List<MultipartFile> bannerImages, List<String> bannerUrls);
	public void saveProductDetails(Long clientId, List<String> productNames, List<MultipartFile> productImages);
	public void saveBurgerDetails(Long clientId, List<String> burgerMenus, List<MultipartFile> burgerIcons);
	public void saveClientDetails(Long clientId, MultipartFile companyLogo, String companyName, MultipartFile appLogo,
			String appName, MultipartFile splashScreen, MultipartFile clientsLogo, String customerCareDetails,
			MultipartFile termsAndConditionsIcon , MultipartFile aboutUsIcon , String dashboardMenu, String copyRightYear,
			MultipartFile appBgImage, MultipartFile helpCenterIcon, String aboutUs, String termsAndConditions);
	public void addB2BLeadContact(AllFeedback allFeedback, Leadprocess leadproc);
	public List<CorporateLead> listMVTleadFollowUp(Date startdate, Date enddate, String callername);
	public String getMVTuser();
	public List<String> getEnquiryStatus();
	public void updateMVTContact(AllFeedback allFeedback, Leadprocess leadProcess);
	public List<String> getB2BCities(String id);
	public List<CorporateLead> listfoodhandlerleadFollowUp(Date startdate, Date enddate, String callername);
	
	
	public void updateHCTLead(String recordid);
	public void saveHCTLead(String clname, String middleName, String lastName, String treatmentRequirement, String edd,
			String country, String state, String city, String leadDate, String insuranceName, String approximateCost,
			String companyname, String email, String query, String contact_no);

	public List<CorporateCustomerFeedback> getCorporateFeedback(Date startdate, Date enddate);
	public List<HctCreateLead> getHTCLeadsByFollowUp(Date startdate, Date enddate, String status);
	


	
	
}
