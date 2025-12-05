package com.indus.source.dao;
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
public interface CorporateLeadDAO
{
   public List<CorporateLead> listCorporateLeads(Date startdate, Date enddate, String callername);
   public int addCorporateLead(Source corporateLead);
   public String getcorporateuser();
   public String getuaecorporateAdmin();
   public int getLeadprocessiduser(int record_id);
   public void updateprocessQuid(AllFeedback contact, Leadprocess contact1, int quid);
   public void updateInquirytype(int quid, String comp, String empno,String type,String corporate_email);
   public String validinvalid(String id);
   public String[] checkLeadStatus(String id);
   public String listFeedbacksForRecordID(String recordID);
   public String getInquiry_type(String Id);
   public User getCallername(String username);
   public void assignLeadsToAnotherUser(String retval, String userName,String loginUser);
   public boolean addTRFeedback(TRFeedback trFeedback, Test_hdfc test_hdfc);
   public List<String> listSub( String department );
   public List<CorporateLead> listcorporateleadFollowUp(Date startdate, Date enddate,String callername);
   public List<String> EnquiryStatusData();
   public List<FollowupTypeMaster> listFollowupTypes();
   public List listCorpoMailIds();
   public Integer getEquiryStatus(String enquiryStatus);
   public List<String>  getIndependdatalist(String id);
   public List<String> getdependdatalist(String id);
   public String getempanelmentuser();
   public List<CorporateLead> listEmpanelmentLeads(Date startdate, Date enddate, String callername,String deptUsersList,String distrName);
   public List<CorporateLead> listMVTLeads(Date startdate, Date enddate, String callername,String deptUsersList,String distrName);
   public TreeMap<String, String> listEmpUname(String department);
   public Integer getFollowUpCount(int id);
   public List<CorporateLead> listuaecorporatelead(Date startdate, Date enddate,String callername, String deptUsersList, String distrName);
   public List<CorporateLead> getlistUaecorporateleadFollowUp(Date startdate,Date enddate, String callername);
   public TreeMap<String, String> getEmpanelmentEmpList();
   public List<CorporateLead> getlistEmpanelmentleadFollowUp(Date startdate, Date enddate, String callername);
   public List<ClobAllLead> getCorporateHistory(String emailid, String mobileno, String recordId, String clientname);
   public List<String> getIndiaCorporateEnquiryStatusData(String corporate_lead_type);
   public void saveEmpanelmentLead(String patientName, String MiddleName,String LastName,String treatmentRequirement,String EDD, String country,String state, String city, String leadDate, String insuranceName, String approximate_Cost);
   public List<HctCreateLead> getHtcLeadData(Date startdate, Date enddate,String status);
   public HctCreateLead getDataById(String id);
   public String listFeedbacksForRecordIDHct(String Id);
   public List<HctCreateLead> listEmpanelmentLeadsHtc(Date startdate, Date enddate,String status);
   public List<String> getStates(String id);
   public List<String> getCities(String id);
   public List<String> getCountries();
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
   void deleteInquirytype(int quid);
   void deleteInquirytypeFromFinal(int record_id);
   public void deleteInquirytypeFromAllLead(int record_id);
   public void deleteInquirytypeFormAllFeedback(int record_id);
   public List<Source> retrieveRecordsByRecordId(int record_id);
   public int addCorpLead(Source source);
String listFeedbacksForRecordIDCorp(String recordID);
public List<CorporateLead> listmarketingleadFollowUp(Date startdate, Date enddate);
public String getMarketinguser();
public List<IhpInvalidReason> getValidReasonList(String v_NVCHECK);
public List<SubStatus> getSubStatusList();
public List<CorporateLead> listB2BleadFollowUp(Date startDate, Date endDate, String callerName);
public String getB2Bguser();
public List<String> getEnquiryStatusList();
public String listB2BFeedbacksForRecordID(String recordID);
public void updateB2BInquirytype(int id, String empno, String type, String corporate_email);
public void saveBannerDetails(Long clientId, List<MultipartFile> bannerImages, List<String> bannerUrls);
public void saveProductDetails(Long clientId, List<String> productNames, List<MultipartFile> productImages);
public void saveBurgerDetails(Long clientId, List<String> burgerMenus, List<MultipartFile> burgerIcons);
public void saveClientDetails(Long clientId, MultipartFile companyLogo, String companyName, MultipartFile appLogo,
		String appName, MultipartFile splashScreen, MultipartFile clientsLogo, String customerCareDetails,
		MultipartFile termsAndConditionsIcon, MultipartFile aboutUsIcon, String dashboardMenu, String copyRightYear, MultipartFile appBgImage,
		MultipartFile helpCenterIcon, String aboutUs, String termsAndConditions);
public List<CorporateLead> listMVTleadFollowUp(Date startdate, Date enddate, String callername);
public String getMVTuser();
public List<String> getEnquiryStatus();
public Integer getMVTFollowUpCount(int id);
public List<String> getB2BCities(String id);
public List<CorporateLead> listfoodhandlerleadFollowUp(Date startdate, Date enddate, String callername);


public void updateHCTLead(String recordid);
public void saveHCTLead(String clname, String middleName, String lastName, String treatmentRequirement, String edd,
		String country, String state, String state2, String city, String leadDate, String insuranceName,
		String approximateCost, String orgnizationName, String email, String query, String contact_no);
void saveFollowUpFrom(String record_Id, String hospitalName, String status, String subStatus, String followupDate,
		String patient, String insurance, String hospital, String admissionDate, String reason, String Admission_Count,
		BigDecimal Approximate_Cost, String Probability, int no_of_followups, String Contact_No);
public List<CorporateCustomerFeedback> getCorporateFeedback(Date startdate, Date enddate);
public List<HctCreateLead> getHTCLeadsByFollowUp(Date startdate, Date enddate, String status);
public List<HctCreateLead> listEmpanelmentLeadsHtcByFollowUp(Date startdate, Date enddate, String status);


}
