package com.indus.source.dao;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import com.indus.source.beans.Test_HdfcviewBean;
import com.indus.source.form.IhpEnquiryType;
import com.indus.source.form.IhpInvalidReason;
import com.indus.source.form.IhpS;
import com.indus.source.form.JoiningType;
import com.indus.source.form.MailSettings;
import com.indus.source.form.MetaTag;
import com.indus.source.form.Mvt_Cost;
import com.indus.source.form.Mvt_Doctor;
import com.indus.source.form.Mvt_Hospital;
import com.indus.source.form.OfflineTrans;
import com.indus.source.form.SourcTh;
import com.indus.source.form.Source;
import com.indus.source.form.TVT;
import com.indus.source.form.Test_hdfc;
import com.indus.source.form.Test_hdfc_corporate;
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

public interface SourceDAO {
	
	public int addContact(AllFeedback contact,Leadprocess contact1);
	public void updateContact(AllFeedback contact,Leadprocess contact1);
	public boolean addTRFeedback(TRFeedback trFeedback, Test_hdfc test_hdfc);
	public List<AllLead> listAllLead(String startDate, String endDate, String callerName, String leadStatus, String source , String subStatus, String dept);
	public void removeContact(Integer id);
	public List<Source> listForm(Integer id);
	public List<IhpS> listSources(String sour);
	public List<TVT> listtvt(String sour);
	public List<String> listSub( String department );
	public List<String> listSubsOffer(String department);
	public List<IhpEnquiryType> listEnquiryType();
	public List<String> listSourTh( String department );
	public List<MetaTag> pageType( );
	public List<String> listEmp(String department);
	public List<Source> listPending(String startdate, String enddate);
	public List<AllLead> listProccessing(String startdate, String enddate);
	public String listFeedbacksForRecordID(String recordID);
	public List<AllLead> listByFollowUpDate(String startDate, String endDate, String callerName, String leadStatus, String source, String subStatus, String time, String dept);
	public List<String> listNewSources( String department );
	public Map <String,String> listjointype();
	public List<String> cityLisy( String department );
	public String validinvalid(String id);
	public String[] checkLeadStatus(String id);
	public User getCallername(String username);
	public String getTransactions(String status,String product, String payOption,String sourceSite,String startdate,String enddate,String salestype,String leadtype, String viewType);
	public String getAtomReport(String startdate,String enddate,String status);
	public List<Source> getQuickleads(String startdate, String enddate , String listEnquiryType,String Dept);
	public String getPendingOfflineLeads(String startdate, String enddate);
	public List getDatalead(String id);
	public List<Source> getProcessingQuickLead(String startdate, String enddate , String listEnquiryType, String dept);	
	public List<Source> getEditDatalead(String id);	
	public void EditLead(AllFeedback allFeedback);
	public List listEditLead(String id);
	public int assignLeadsToAnotherUser(String retval, String userName,String loginUser);
	public List<AllLead> getDisabledLeads(Date startdate, Date enddate);
	public String checkUsername(String username);
	public List getExportAtom(String status , String startdate,String enddate);
	public List<OfflineTrans> getExportOffline(String startdate,String enddate, String status, String paymode);
	public String saveExcelData(List<Source> fileContent);
	public String getProcessingOfflineLeads(String startdate, String enddate);
	public String getFeedback(String id);
	public String getNotificount(String startdate, String enddate);
	public List<JoiningType> listJoiningTypeObjects();	
	public List<IhpInvalidReason> ValidInvalidReson( String department );
	public Test_hdfc getCaptureTr(int id);
	public List<MailSettings> getMailInfo();
	public Source getProcessedRecordById( int id );
	public List<UrlGroup> listUrlGroupsObjects();
	public List<UserGrpUrlsMapping> listUserUrlMaps();
	public List<UserProcessGroup> listUserProcessGroupObjects();
	public List<String> getUserNamesList();
	public List<LMSReport> getLMSReport(String startdate, String enddate,String user, String sources, String[] sourceTh);
	public List<LMSReport> getDashboardReport(String startdate, String enddate, String[] sourcethrough, String groupBy,String dateWiseSelection, String sourcesite);
	public void addDeliveryPartner(DeliveryPartner allLead);
	public List<DeliveryPartner> listPartner();
	public void editPartner(DeliveryPartner processlead);
	public void addAgencyLead(Source agencyLead);
	public List<AgencyLead> listAgencyLeads(String startdate, String enddate,String user, String sources, String sourceTh);
	public List<String> getAllCities();
	public IhpS getFirstSourceByDepartment(String department);
	public SourcTh getFirstSourceThByDepartment(String department);
	public String getInquiry_type(String Id);
	public List<String> isUserExstingORNew(String mobileNo,String leadDate);
	public List<String> getAutomailerSubStatus(String flag);
	public TreeMap<String, String> listEmpUname(String department);
	public Integer AssignToCorporateSalesCount(int id, String leadsatus);
	public List<AllFeedback> getUserDataList(String startDate,String endDate,String department,String userName,String loginUserName,String report,String work_status);
	public List<AllFeedback> getCorporateFollowUpData(String startDate,String endDate, String recordId,String searchBy);
	public String getCorpoTransactions(String status, String product, String payOption, String sourceSite, String startdate, String enddate, String salestype, String leadtype);
	public String getTrCorpoFeedback(String id);
	public Test_hdfc_corporate getCorpoCaptureTr(int id);
	public int deleteRecord(String recordId);
	public int addEmpContact(AllFeedback contact, Leadprocess contact2);
	public List<AllFeedback> getCorporateLeadStatus(String startdate, String enddate, String report);
	public List<AllFeedback> getLeadStatus(int record_id);
	public List<Test_HdfcviewBean> getTransactionsReport(String startdate, String enddate,
			String type);
	public List<String> saveMVTExcelData(List<Mvt_Doctor> fileContent);
	public List<String> saveHospitalMVTExcelData(List<Mvt_Hospital> fileContent);
	public List<String> saveCostMVTExcelData(List<Mvt_Cost> fileContent);
	public Integer GetSalesCount(int id);
	public List<AllFeedback> getIndusFollowUpData(String startDate, String endDate,String searchBy,String recordId);
	public void Addtransactionform(Test_hdfc test_hdfc);
	public List<LMSReport> getGoogleReport(String startdate, String enddate,
			String[] sourcethrough, String groupByField,
			String dateWiseSelection, String sourcesite, String subgroupBy);
	public List<LMSReport> getDashboardGoogleReport(String startdate,
			String enddate, String[] sourcethrough, String groupByField,
			String dateWiseSelection, String sourcesite, String subgroupBy);
	public String getReminder(String startdate, String enddate);
	public List<AllLead> getReminderData(String startdate, String enddate);
	List<String> getChatbotData(String ID);
	public Object getSummaryProcessedRecordById(Integer recordId);
	public List<Source> checkDuplicateProcessingQuickLead(String startdate,String enddate);
	public List<LeadDetailsOnRecoedId> getDataOnMobileNo(String record_id);
	public boolean SaveDetailsForPG(String recordId, String firstName, String age,
			String gender, String city, String contactNo, String email, String packageName, String bookingAmt,String currency);
	public boolean sendSMSForPGLink(String contactNo, String firstName, String recordId,String bookingAmt);
	public boolean sendWhatsAppForPGLink(String contactNo, String firstName, String recordId,String bookingAmt);
	public boolean sendEmailForPGLink(String email, String firstName, String recordId, String bookingAmt);
	public void updateSmsDetailsForPG(String recordId);
	public void updateEmailDetailsForPG(String recordId);
	public Object checkRecordIdExist(String recordId);
	public List<Source> getCorporateQuickleads(String startdate, String enddate, String listEnquiryType, String dept);
	public List<Source> getB2BGeneticsQuickleads(String startdate, String enddate, String listEnquiryType, String dept);
	public List<Source> getCorporateProcessingQuickLead(String startdate, String enddate, String listEnquiryType,
			String dept);

	public void deleteContact(AllFeedback contact, Leadprocess leadProcess);
	public void saveContact(Source source);
	public String getMarketingInquiry_type(String id);
	public String listFeedbacksForMarketingRecordID(String recordID);
	public List<Source> getB2BQuickleads(String startdate, String enddate, String listEnquiryType, String dept);
	public List<Source> getB2BProcessingQuickLead(String startdate, String enddate, String listEnquiryType,
			String dept);
	public Integer getHctFollowupCount(String recordId, String admission_Count);
	public List<Source> getMVTQuickleads(String startdate, String enddate, String listEnquiryType, String dept);
	public boolean saveREForm(String clientname, String contact, String alternate, String query, String status,
			String memberId);
	public List<Source> getFoodHandlerProcessingQuickLead(String startdate, String enddate, String listEnquiryType,
			String dept);
	public List<Source> getFoodHandlerQuickleads(String startdate, String enddate, String listEnquiryType, String dept);
	public List<Source> getHCTProcessingQuickLead(String startdate, String enddate, String listEnquiryType,
			String dept);
	public List<Source> getHCTQuickleads(String startdate, String enddate, String listEnquiryType, String dept);

}
