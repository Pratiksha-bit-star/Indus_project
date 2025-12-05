package com.indus.source.service;

import java.security.Principal;
import java.sql.Date;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.servlet.ModelAndView;

import com.indus.source.beans.Test_HdfcviewBean;
import com.indus.source.form.IhpEnquiryType;
import com.indus.source.form.IhpInvalidReason;
import com.indus.source.form.IhpS;
import com.indus.source.form.JoiningType;
import com.indus.source.form.MetaTag;
import com.indus.source.form.Mvt_Cost;
import com.indus.source.form.Mvt_Doctor;
import com.indus.source.form.Mvt_Hospital;
import com.indus.source.form.OfflineTrans;
import com.indus.source.form.Source;
import com.indus.source.form.TVT;
import com.indus.source.form.Test_hdfc;
import com.indus.source.model.AgencyLead;
import com.indus.source.model.LMSReport;
import com.indus.source.model.LeadDetailsOnRecoedId;
import com.indus.source.process.AllFeedback;
import com.indus.source.process.AllLead;
import com.indus.source.process.DeliveryPartner;
import com.indus.source.process.LeadDataForPGLink;
import com.indus.source.process.Leadprocess;
import com.indus.source.process.TRFeedback;
import com.indus.user.model.UrlGroup;
import com.indus.user.model.User;
import com.indus.user.model.UserGrpUrlsMapping;
import com.indus.user.model.UserProcessGroup;

public interface SourceService {
	
	public void addContact(AllFeedback contact, Leadprocess contact1);
	public void updateContact(AllFeedback contact, Leadprocess contact1);
	public boolean addTRFeedback(TRFeedback trFeedback, Test_hdfc test_hdfc);
	public List<AllLead> listAllLead(String startDate, String endDate, String callerName, String leadStatus, String source , String subStatus, String dept);
	public void removeContact(Integer id);
	public List<Source> listForm(Integer id);
	public List<IhpS> listSources(String sour);
	public List<TVT> listtvt(String sour);
	public List<String> listSubs();
	public List<String> listSubsOffer();
	public List<IhpEnquiryType> listEnquiryType();
	public List<String> listSourTh();
	public List<MetaTag> pageType();
	public List<String> listEmp();
	public List<Source> listPending(String startdate, String enddate);
	public List<AllLead> listProccessing(String startdate, String enddate);
	public String listFeedbacksForRecordID(String recordID);
	public List<AllLead> listByFollowUpDate(String startDate, String endDate, String callerName, String leadStatus, String source , String subStatus, String time, String dept);
	public List<String> listNewSources();
	public Map <String,String> listjointype();
	public List<String> cityLisy();
	public String validinvalid(String id);
	public String[] checkLeadStatus(String id);
	public User getCallername(String username);
	public String getTransactions(String status,String product, String payOption,String sourceSite,String startdate,String enddate,String salestype,String leadtype, String viewtype);
	public String getAtomReport(String startdate,String enddate,String status);
	public List<Source> getQuickleads(String startdate, String enddate , String listEnquiryType,String Dept);
	public String getPendingOfflineLeads(String startdate, String enddate);
	public List getDatalead(String id);
	public List<Source> getProcessingQuickLead(String startdate, String enddate , String listEnquiryType, String dept);	
	public String getProcessingOfflineLeads(String startdate, String enddate);
	public List<Source> getEditDatalead(String id);
	public void EditLead(AllFeedback allFeedback);
	public List listEditLead(String id);
	public int assignLeadsToAnotherUser(String retval, String userName,String loginUser);
	public List<AllLead> getDisabledLeads(String startDateString, String endDateString);
	public String checkUsername(String username);
	public List getExportAtom(String status , String startdate,	String enddate);
	public List<OfflineTrans> getExportOffline(String startdate,String enddate, String status, String paymode);
	public String saveExcelData(List<Source> fileContent);
	public String getTrFeedback(String id);
	public String getNotificount(String startdate, String enddate);
	public List<IhpInvalidReason> ValidInvalidReson();		
	public List<JoiningType> listJoiningTypeObjects();
	public boolean getCaptureTr(int id,String Joining_type, String emailto);
	public String checkIfNotOpen( Integer recordId, String purpose, Principal principal);
	public List<UrlGroup> listUrlGroupsObjects();
	public List<UserGrpUrlsMapping> listUserUrlMaps();
	public List<UserProcessGroup> listUserProcessGroupObjects();
	public List<String> getUserNamesList();
	public String getHomeURLForUserGroups(Collection<GrantedAuthority> authorities);
	public List<LMSReport> getLMSReport(String startdate, String enddate,List<String> sources, String[] sourceTh);
	public List<LMSReport> getDashboardReport(String startdate, String enddate, String[] sourcethrough, String groupByField,String dateWiseSelection, String sourcesite);	
	public void addPartner(DeliveryPartner processlead);
	public List<DeliveryPartner> listPartner();
	public void EditPartner(DeliveryPartner processlead);
	public List getExportDeliveryPartner();
	public void addAgencyLead(Source agencyLead);
	public List<AgencyLead> listAgencyLeads(String startdate, String enddate,List<String> sources, List<String> sourceTh);
	public List<String> getAllCities();
	public String getFirstSourceByDepartment(String department);
	public String getFirstSourceThByDepartment(String department);
	public String  getInquiry_type(String Id);
	public List<String> isUserExstingORNew(String mobileNo,String leadDate);
	public Boolean getPaymentConfirmationMail(int id, String joining_type, String emailto, String mailType);
	public List<String> getAutomailerSubStatus(String flag);
	public TreeMap<String, String> listEmpUname();
	public Integer AssignToCorporateSalesCount(int id, String leadsatus);
	public List<AllFeedback> getUserDataList(String startDate,String endDate,String department,String userName,String loginUserName, String report, String work_status);
	public List<AllFeedback> getCorporateFollowUpData(String startDate, String endDate,String recordId,String searchBy);
	public String getCorpoTransactions(String status, String product, String payOption, String sourceSite, String startdate, String enddate, String salestype, String leadtype);
	public String getTrCorpoFeedback(String id);
	public int deleteNewsRecord(String recordId);
	public void addEmpContact(AllFeedback contact, Leadprocess link);
	public List<AllFeedback> getCorporateLeadStatus(String startdate, String enddate, String report);
	public List<AllFeedback> getLeadStatus(int record_id);
	public List<Test_HdfcviewBean> getTransactionsReport(String startdate, String enddate,
			String type);
	
	public List<String> saveHospitalMVTExcelData(List<Mvt_Hospital> fileContent);
	public List<String> saveMVTExcelData(List<Mvt_Doctor> fileContent);
	public List<String> saveCostMVTExcelData(List<Mvt_Cost> fileContent);
	public Integer GetSalesCount(int id);
	public List<AllFeedback> getIndusFollowUpData(String startDate, String endDate, String searchBy,String recordId);
	public void Addtransactionform(Test_hdfc test_hdfc);
	public List<LMSReport> getGoogleReport(String startdate, String enddate,
			String[] sourcethrough, String groupByField,
			String dateWiseSelection, String sourcesite, String subgroupBy);
	public List<LMSReport> getDashboardGoogleReport(String startdate, String enddate, String[] sourcethrough, String groupByField,String dateWiseSelection, String sourcesite, String subgroupBy);		
	public String getReminder(String startdate, String enddate);
	public List<AllLead> getReminderData(String startdate, String enddate);
	List<String> getChatbotData(String ID);
  public String checkIfNotOpenSummay(Integer recordId, String purpose, Principal principal);
  
  public List<Source> checkDuplicateLeads(String startdate, String enddate);
public List<LeadDetailsOnRecoedId> getDataOnMobileNo(String record_id);
public boolean SaveDetailsForPG(String recordId, String firstName, String age,
		String gender, String city, String contactNo, String email, String packageName, String bookingAmt,String curency);
public boolean sendSMSForPGLink(String contactNo, String firstName, String recordId,String bookingAmt);
public boolean sendEmailForPGLink(String email, String firstName, String recordId, String bookingAmt);
public boolean sendWhatsAppForPGLink(String contactNo, String firstName, String recordId, String bookingAmt);
public void updateSmsDetailsForPG(String recordId);
public void updateEmailDetailsForPG(String recordId);
public Object checkRecordIdExist(String recordId);

public List<Source> getCorporateQuickleads(String startdate, String enddate, String listEnquiryType, String dept);
public List<Source> getB2BGeneticsQuickleads(String startdate, String enddate, String listEnquiryType, String dept);
public List<Source> getCorporateProcessingQuickLead(String startdate, String enddate, String listEnquiryType,
		String dept);

//public void deleteContact(AllFeedback allFeedback, Leadprocess leadProcess);
void deleteContact(AllFeedback contact, Leadprocess leadProcess);
public void saveContact(Source source);
public String getMarketingInquiry_type(String id);
public String listFeedbacksForMarketingRecordID(String id);
public List<Source> getB2BProcessingQuickLead(String startdate, String enddate, String listEnquiryType, String dept);
public List<Source> getB2BQuickleads(String startdate, String enddate, String listEnquiryType, String dept);
public Integer getHctFollowupCount(String recordId, String admission_Count);
public List<Source> getMVTQuickleads(String startdate, String enddate, String listEnquiryType, String dept);
public boolean saveREForm(String clientname, String contact, String alternate, String query, String status,
		String memberId);
public List<Source> getFoodHandlerProcessingQuickLead(String startdate, String enddate, String listEnquiryType,
		String dept);
public List<Source> getFoodHandlerQuickleads(String startdate, String enddate, String listEnquiryType, String dept);
public List<Source> getHCTProcessingQuickLead(String startdate, String enddate, String listEnquiryType, String dept);
public List<Source> getHCTQuickleads(String startdate, String enddate, String listEnquiryType, String dept);

	
}
