package com.indus.source.service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.TreeMap;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.indus.security.CRMUser;
import com.indus.source.dao.CorporateLeadDAO;
import com.indus.source.form.HctCreateLead;
import com.indus.source.form.CorporateCustomerFeedback;
import com.indus.source.form.FollowupTypeMaster;
import com.indus.source.form.IhpInvalidReason;
import com.indus.source.form.Source;
import com.indus.source.form.SubStatus;
import com.indus.source.form.Test_hdfc;
import com.indus.source.model.CorporateLead;
import com.indus.source.process.AllFeedback;
import com.indus.source.process.AllLead;
import com.indus.source.process.ClobAllLead;
import com.indus.source.process.Leadprocess;
import com.indus.source.process.TRFeedback;
import com.indus.user.model.User;

@Service
public class CorporateServiceImpl implements CorporateService
{
   @Autowired
   private SourceService sourceService;
      
   @Autowired
   private CorporateLeadDAO corporateleadDAO;
   static final Logger logger = Logger.getLogger(CorporateServiceImpl.class);

   @Transactional
   public List<CorporateLead> listCorporateLeads(Date startdate, Date enddate,
         String callername)
   {
      return corporateleadDAO.listCorporateLeads(startdate, enddate,callername);
   }

   @Transactional
   public int addCorporateLead(Source corporatelead)
   {
      return corporateleadDAO.addCorporateLead(corporatelead);
   }
   
   @Override
   public String getcorporateuser()
   {
      return corporateleadDAO.getcorporateuser();
   }
   @Override
   public String getuaecorporateAdmin()
   {
      return corporateleadDAO.getuaecorporateAdmin();
   }
   
   @Override
   public String getempanelmentuser()
   {
      return corporateleadDAO.getempanelmentuser();
   }
   
   @Transactional
   public void addCorporateContact(AllFeedback contact, Leadprocess link)
   {
      Source source = new Source();
      AllLead lead = contact.getAllLead();
      source.setFULL_NAME(lead.getClientname());
      source.setEMAIL_ID(lead.getEmail());
      source.setInquiryType("CORPORATE");
      source.setREQUESTDATETIME(new Date());
      source.setCONTACT_NO(lead.getContno());
      source.setCITY(lead.getCity());
      source.setSource(lead.getSource());
      source.setSourceThrough(lead.getSourth());
      source.setCompanyname(lead.getCompanyname());
      source.setNo_emp(lead.getEmpno());
      source.setCreatedBy(lead.getCreatedby());
      source.setQUERY(lead.getQuery());
      source.setEnabled(true);
      
      int subscriberid = addCorporateLead(source);
      link.setQue_id(subscriberid);
      sourceService.addContact(contact, link);
   }
   public void addMarketingContact(AllFeedback contact, Leadprocess link)
   {
	   System.out.println("addMarketingContact");
	   
      Source source = new Source();
      AllLead lead = contact.getAllLead();
      source.setFULL_NAME(lead.getClientname());
      source.setEMAIL_ID(lead.getEmail());
      source.setInquiryType("MARKETING");
      source.setREQUESTDATETIME(new Date());
      source.setCONTACT_NO(lead.getContno());
      source.setCITY(lead.getCity());
      source.setSource(lead.getSource());
      source.setSourceThrough(lead.getSourth());
      source.setCompanyname(lead.getCompanyname());
      source.setNo_emp(lead.getEmpno());
      source.setCreatedBy(lead.getCreatedby());
      source.setQUERY(lead.getQuery());
      source.setEnabled(true);
      
      int subscriberid = addCorporateLead(source);
      link.setQue_id(subscriberid);
      System.out.println("Que_id ="+subscriberid);
      sourceService.addContact(contact, link);
   }

   @Transactional
   public void updateCorporateContact(AllFeedback contact, Leadprocess link)
   {
      Source source = new Source();
      AllLead lead = contact.getAllLead();
      int quid = corporateleadDAO.getLeadprocessiduser(lead.getRecord_id());
      logger.info("Quid :" + quid);
      if (quid == 0)
      {
    	  CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();	
         source.setEMAIL_ID(lead.getEmail());
         source.setInquiryType("CORPORATE");
         source.setREQUESTDATETIME(new Date());
         source.setCONTACT_NO(lead.getContno());
         source.setCITY(lead.getCity());
         source.setSource(lead.getSource());
         source.setSourceThrough(lead.getSourth());
         source.setCompanyname(lead.getCompanyname());
         source.setNo_emp(lead.getEmpno());
         source.setCreatedBy(lead.getCreatedby());
         source.setQUERY(lead.getQuery());
         source.setEnabled(true);
         source.setCreatedBy(user.getUsername());
         source.setFULL_NAME(lead.getClientname());
         source.setCorporate_email(lead.getCorporate_email());
         
         int subscriberid = addCorporateLead(source);
         link.setQue_id(subscriberid);

         corporateleadDAO.updateprocessQuid(contact, link, lead.getRecord_id());
      }
      else
      {
         String comp = lead.getCompanyname();
         String empno = lead.getEmpno();
         String corporate_email=lead.getCorporate_email();
        
         corporateleadDAO.updateInquirytype(quid,comp,empno,"CORPORATE",corporate_email);
         sourceService.updateContact(contact, link);
      }
   }
   @Transactional
   public void updateMarketingContact(AllFeedback contact, Leadprocess link)
   {
      Source source = new Source();
      AllLead lead = contact.getAllLead();
      int quid = corporateleadDAO.getLeadprocessiduser(lead.getRecord_id());
      logger.info("Quid :" + quid);
      if (quid == 0)
      {
    	  CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();	
         source.setEMAIL_ID(lead.getEmail());
         source.setInquiryType("MARKETING");
         source.setREQUESTDATETIME(new Date());
         source.setCONTACT_NO(lead.getContno());
         source.setCITY(lead.getCity());
         source.setSource(lead.getSource());
         source.setSourceThrough(lead.getSourth());
         source.setCompanyname(lead.getCompanyname());
         source.setNo_emp(lead.getEmpno());
         source.setCreatedBy(lead.getCreatedby());
         source.setQUERY(lead.getQuery());
         source.setEnabled(true);
         source.setCreatedBy(user.getUsername());
         source.setFULL_NAME(lead.getClientname());
         source.setCorporate_email(lead.getCorporate_email());
         source.setMember_Id(lead.getMember_id());
         
         int subscriberid = addCorporateLead(source);
         link.setQue_id(subscriberid);

         corporateleadDAO.updateprocessQuid(contact, link, lead.getRecord_id());
      }
      else
      {
         String comp = lead.getCompanyname();
         String empno = lead.getEmpno();
         String corporate_email=lead.getCorporate_email();
        
         corporateleadDAO.updateInquirytype(quid,comp,empno,"CORPORATE",corporate_email);
         sourceService.updateContact(contact, link);
      }
   }

   @Override
	public void updateInquirytype(int id,String comp,String empno, String type,String corporate_email) 
	{
	   corporateleadDAO.updateInquirytype(id,comp,empno,type,corporate_email);
	}
   
   @Transactional
	public User getCallername(String username) {
		return corporateleadDAO.getCallername(username);
	}
	@Override
	public void assignLeadsToAnotherUser(String retval, String userName,String loginUser) 
	{
		corporateleadDAO.assignLeadsToAnotherUser(retval,userName,loginUser);
	}
   @Transactional
	public String validinvalid(String id) {
	
		return corporateleadDAO.validinvalid(id);
	}
   @Transactional
	public boolean addTRFeedback(TRFeedback trFeedback,  Test_hdfc test_hdfc) {
		return corporateleadDAO.addTRFeedback(trFeedback,test_hdfc);		
	}
   @Transactional
	public String[] checkLeadStatus(String id) {
		return corporateleadDAO.checkLeadStatus(id);
	}
   @Transactional
	public List<String> listSubs() 
	{
		CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();	
		return corporateleadDAO.listSub( user.getDepartment() );
	}
   @Transactional
	public String listFeedbacksForRecordID(String recordID)
	{
		// TODO Auto-generated method stub
		return corporateleadDAO.listFeedbacksForRecordID(recordID);
	}
   @Transactional
	public String getInquiry_type(String Id)
	{
		return corporateleadDAO.getInquiry_type(Id);
		
	}
   @Transactional
   public List<CorporateLead> listcorporateleadFollowUp(Date startdate, Date enddate,
		   String callername)
   {
      return corporateleadDAO.listcorporateleadFollowUp(startdate, enddate, callername);
   }
   
   @Transactional
   public List<CorporateLead> listmarketingleadFollowUp(Date startdate, Date enddate
		  )
   {
      return corporateleadDAO.listmarketingleadFollowUp(startdate, enddate);
   }

@Override
public List<String> EnquiryStatusData() {
	return corporateleadDAO.EnquiryStatusData();
}
   
   @Override
	public List<FollowupTypeMaster> listFollowupTypes() {
		return corporateleadDAO.listFollowupTypes();
	}
   
   @Override
	public List listCorpoMailIds() {
		return corporateleadDAO.listCorpoMailIds();
	}
   
   @Transactional
	public Integer getEquiryStatus(String enquiryStatus)
	{
		return corporateleadDAO.getEquiryStatus(enquiryStatus);
		
	}

	@Override
	public List<String> getIndependdatalist(String id) {
		return corporateleadDAO.getIndependdatalist(id);
	}

	public List<String> getdependdatalist(String id) {
		return corporateleadDAO.getdependdatalist(id);
	}

	@Transactional
	public List<CorporateLead> listEmpanelmentLeads(Date startdate,
			Date enddate, String callername,String deptUsersList,String distrName) {
		enddate = DateUtils.addDays(enddate, +1);
		return corporateleadDAO.listEmpanelmentLeads(startdate, enddate,
				callername,deptUsersList,distrName);
	}
	
	@Transactional
	public List<CorporateLead> listMVTLeads(Date startdate,
			Date enddate, String callername,String deptUsersList,String distrName) {
		enddate = DateUtils.addDays(enddate, +1);
		return corporateleadDAO.listMVTLeads(startdate, enddate,
				callername,deptUsersList,distrName);
	}
	
	@Override
	public List<CorporateLead> getlistEmpanelmentleadFollowUp(Date startdate,
			Date enddate, String callername) {
		return corporateleadDAO.getlistEmpanelmentleadFollowUp(startdate, enddate, callername);
	}
	
	@Transactional
	public TreeMap<String, String> listEmpUname() {
		return corporateleadDAO.listEmpUname("EMPANELMENT");
	}
	@Transactional
	public TreeMap<String, String> listEmpUnameUaeCorpo() {
		return corporateleadDAO.listEmpUname("UAECORPORATE");
	}
	
	@Transactional
	   public void addEmpanelmentContact(AllFeedback contact, Leadprocess link)
	   {
	      Source source = new Source();
	      AllLead lead = contact.getAllLead();
	      source.setFULL_NAME(lead.getClientname());
	      source.setEMAIL_ID(lead.getEmail());
	      source.setInquiryType("CORPORATE");
	      source.setREQUESTDATETIME(new Date());
	      source.setCONTACT_NO(lead.getContno());
	      source.setCITY(lead.getCity());
	      source.setSource(lead.getSource());
	      source.setSourceThrough(lead.getSourth());
	      source.setCompanyname(lead.getCompanyname());
	      source.setNo_emp(lead.getEmpno());
	      source.setCreatedBy(lead.getCreatedby());
	      source.setQUERY(lead.getQuery());
	      source.setEnabled(true);
	      
	      int subscriberid = addCorporateLead(source);
	      link.setQue_id(subscriberid);
	      sourceService.addEmpContact(contact, link);
	   }
	
	@Override
	public Integer getFollowUpCount(int id) {
		return corporateleadDAO.getFollowUpCount(id);
	}
	@Transactional
	public List<CorporateLead> listuaecorporatelead(Date startdate,
			Date enddate, String callername,String deptUsersList,String distrName) {
		enddate = DateUtils.addDays(enddate, +1);
		return corporateleadDAO.listuaecorporatelead(startdate, enddate,
				callername,deptUsersList,distrName);
	}
	
	@Transactional
	   public void addUaeLeadContact(AllFeedback contact, Leadprocess link)
	   {
	      Source source = new Source();
	      AllLead lead = contact.getAllLead();
	      source.setFULL_NAME(lead.getClientname());
	      source.setEMAIL_ID(lead.getEmail());
	      source.setInquiryType("CORPORATE");
	      source.setREQUESTDATETIME(new Date());
	      source.setCONTACT_NO(lead.getContno());
	      source.setCITY(lead.getCity());
	      source.setSource(lead.getSource());
	      source.setSourceThrough(lead.getSourth());
	      source.setCompanyname(lead.getCompanyname());
	      source.setNo_emp(lead.getEmpno());
	      source.setCreatedBy(lead.getCreatedby());
	      source.setQUERY(lead.getQuery());
	      source.setEnabled(true);
	      
	      int subscriberid = addCorporateLead(source);
	      link.setQue_id(subscriberid);
	      sourceService.addEmpContact(contact, link);
	   }
	@Transactional
	   public void addB2BLeadContact(AllFeedback contact, Leadprocess link)
	   {
	      Source source = new Source();
	      AllLead lead = contact.getAllLead();
	      source.setFULL_NAME(lead.getClientname());
	      source.setEMAIL_ID(lead.getEmail());
	      source.setInquiryType("NORMAL");
	      source.setREQUESTDATETIME(new Date());
	      source.setCONTACT_NO(lead.getContno());
	      source.setCITY(lead.getCity());
	      source.setSource(lead.getSource());
	      source.setSourceThrough(lead.getSourth());
	      source.setCompanyname(lead.getCompanyname());
	      source.setNo_emp(lead.getEmpno());
	      source.setCreatedBy(lead.getCreatedby());
	      source.setQUERY(lead.getQuery());
	      source.setEnabled(true);
	      source.setHEALTH_CARE_TYPE(lead.getHEALTH_CARE_TYPE());
	      int subscriberid = addCorporateLead(source);
	      link.setQue_id(subscriberid);
	      sourceService.addEmpContact(contact, link);
	   }

	@Override
	public List<CorporateLead> getlistUaecorporateleadFollowUp(Date startdate,
			Date enddate, String callername) {
		return corporateleadDAO.getlistUaecorporateleadFollowUp(startdate, enddate, callername);
	}

	@Override
	public TreeMap<String, String> getEmpanelmentEmpList() {
		return corporateleadDAO.getEmpanelmentEmpList();
	}

	@Override
	public List<ClobAllLead> getCorporateHistory(String emailid, String mobileno, String recordId,String clientname) {
		return corporateleadDAO.getCorporateHistory(emailid, mobileno, recordId, clientname);
	}

	@Override
	public List<String> getIndiaCorporateEnquiryStatusData(String corporate_lead_type) {
		return corporateleadDAO.getIndiaCorporateEnquiryStatusData(corporate_lead_type);
	}

	@Override
	public void saveEmpanelmentLead(String patientName,String MiddleName,String LastName, String treatmentRequirement,String EDD, String country, String state,
			String city, String leadDate, String insuranceName, String approximate_Cost) {
		
		corporateleadDAO.saveEmpanelmentLead(patientName,MiddleName,LastName, treatmentRequirement, EDD, country, state, city, leadDate, insuranceName, approximate_Cost);
		
	}

	@Override
	public List<HctCreateLead> getHtcLeadData(Date startdate, Date enddate,String status) {
		return corporateleadDAO.getHtcLeadData(startdate,enddate,status);
	}

	@Override
	public HctCreateLead getDataById(String id) {
		return corporateleadDAO.getDataById(id);
	}

	@Override
	public void saveFollowUpFrom(String record_Id, String hospitalName, String status, String subStatus,
			String followupDate, String patient, String insurance, String hospital,
			String admissionDate, String reason, String Admission_Count,BigDecimal Approximate_Cost,String Probability,int no_of_followups,String Contact_No) {
		corporateleadDAO.saveFollowUpFrom(record_Id,hospitalName,status,subStatus,followupDate,patient,insurance,hospital,admissionDate,reason,Admission_Count,Approximate_Cost,Probability,no_of_followups,Contact_No);
		
	}

	@Override
	public String listFeedbacksForRecordIDHct(String Id) {
		return corporateleadDAO.listFeedbacksForRecordIDHct(Id);
	}

	@Override
	public List<HctCreateLead> listEmpanelmentLeadsHtc(Date startdate, Date enddate, String status) {
		enddate = DateUtils.addDays(enddate, +1);
		return corporateleadDAO.listEmpanelmentLeadsHtc(startdate,enddate,status);
	}

	@Override
	public List<String> getStates(String Id) {
		return corporateleadDAO.getStates(Id);
	}

	@Override
	public List<String> getCities(String Id) {
		return corporateleadDAO.getCities(Id);
	}

	@Override
	public List<String> getCountries() {
		return corporateleadDAO.getCountries();
	}

	@Override
	public List<String> getInsuranceName() {
		return corporateleadDAO.getInsuranceName();
	}

	@Override
	public void updateInsurance(String insuranceName) {
	  corporateleadDAO.updateInsurance(insuranceName);
	}

	@Override
	public void updateState(String state,String country) {
		 corporateleadDAO.updateState(state,country);
		
	}

	@Override
	public void updateCity(String city, String state) {
		corporateleadDAO.updateCity(city,state);		
	}

	@Override
	public void updateCountry(String country) {
		corporateleadDAO.updateCountry(country);
	}

	@Override
	public void updatetreatment(String treatmentRequirement,String Specialty) {
		corporateleadDAO.updatetreatment(treatmentRequirement,Specialty);		
	}

	@Override
	public List<String> getSpecialty() {
		return corporateleadDAO.getSpecialty();
	}

	@Override
	public void updatecreateleadform(String Record_Id,String country, String state_Name, String city,String TreatmentRequirement) {
		corporateleadDAO.updatecreateleadform(Record_Id,country,state_Name,city,TreatmentRequirement);
		
	}

	@Override
	public List<String> getTreatment(String id) {
		return corporateleadDAO.getTreatment(id);
		
	}

	@Override
	public List<String> getCity()
	{
		return corporateleadDAO.getCity() ;
	}

	@Override
	public String getTelesalesuser() {
		 return corporateleadDAO.getTelesalesuser();
		
	}
	@Transactional
	   public void updateCorpContact(Source source,AllFeedback contact, Leadprocess link)
	   {    
		 AllLead lead = contact.getAllLead();
		 int quid =corporateleadDAO. getLeadprocessiduser(lead.getRecord_id());
		 System.out.println("quid="+quid);
	     int record_id=quid;
	     List<Source> records =corporateleadDAO.retrieveRecordsByRecordId(record_id);
	     for (Source s : records)
	     {
	    	  source.setRECORDID(s.getRECORDID());
	    	  source.setFULL_NAME( s.getFULL_NAME());
	    	  source.setEMAIL_ID(s.getEMAIL_ID());
	    	  source.setCONTACT_NO(s.getCONTACT_NO());
	    	  source.setSOURCE_LANDINGPAGE(s.getSOURCE_LANDINGPAGE());
	    	  source.setCITY(s.getCITY());
	    	  source.setGender(s.getGender());
	    	  source.setQUERY(s.getQUERY());
	    	  source.setREQUESTDATETIME(s.getREQUESTDATETIME());
	    	  source.setCompanyname(s.getCompanyname());
	          source.setInquiryType("NORMAL");
	          source.setSource(s.getSource());
	          source.setSourceThrough(s.getSourceThrough());
	          source.setNo_emp(s.getNo_emp());
	          source.setCreatedBy(s.getCreatedBy());
	          source.setEnabled(true);
	          source.setOtp(s.getOtp());
              source.setIp(s.getIp());
              source.setCovid_19_result(s.getCovid_19_result());
              source.setAge(s.getAge());
	         if (quid == 0)
	         {
	    	          CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();	
	                  source.setEMAIL_ID(lead.getEmail());
	                  source.setInquiryType("NORMAL");
	                  source.setREQUESTDATETIME(new Date());
	                  source.setCONTACT_NO(lead.getContno());
	                  source.setCITY(lead.getCity());
	                  source.setSource(lead.getSource());
	                  source.setSourceThrough(lead.getSourth());
	                  source.setCompanyname(lead.getCompanyname());
	                  source.setNo_emp(lead.getEmpno());
	                  source.setCreatedBy(lead.getCreatedby());
	                  source.setQUERY(lead.getQuery());
	                  source.setEnabled(true);
	                  source.setCreatedBy(user.getUsername());
	                  source.setFULL_NAME(lead.getClientname());
	                  source.setCorporate_email(lead.getCorporate_email());
	                  int subscriberid = addCorporateLead(source);
	                  link.setQue_id(subscriberid);

	                  corporateleadDAO.updateprocessQuid(contact, link, lead.getRecord_id());
	      }
	      else
	      {
	         corporateleadDAO.deleteInquirytype(quid);
	         corporateleadDAO.deleteInquirytypeFromFinal(lead.getRecord_id());
	         corporateleadDAO.deleteInquirytypeFormAllFeedback(lead.getRecord_id());
	         corporateleadDAO.deleteInquirytypeFromAllLead(lead.getRecord_id());
	         int subscriberid=addCorpLead(source);
	         link.setQue_id(subscriberid);
	      }
	   }
	}

	private int addCorpLead(Source source) 
	{
		return corporateleadDAO.addCorpLead(source);
	}

	@Override
	public String listFeedbacksForRecordIDCorp(String id) {
		// TODO Auto-generated method stub
		return corporateleadDAO.listFeedbacksForRecordIDCorp(id);
	}


	@Override
	public String getMarketinguser() {
		return corporateleadDAO.getMarketinguser();
	}

	@Override
	public List<IhpInvalidReason> getValidReasonList(String v_NVCHECK) {
		return corporateleadDAO.getValidReasonList(v_NVCHECK);
	}

	

	@Override
	public List<SubStatus> getSubStatusList() {
		// TODO Auto-generated method stub
		return corporateleadDAO.getSubStatusList();
	}

	@Override
	public List<CorporateLead> listB2BleadFollowUp(Date startDate, Date endDate, String callerName) {
		// TODO Auto-generated method stub
		return corporateleadDAO.listB2BleadFollowUp(startDate, endDate, callerName);
	}

	@Override
	
	public String getB2Buser() {
		// TODO Auto-generated method stub
		return corporateleadDAO.getB2Bguser();
	}
	public void addB2BContact(AllFeedback contact, Leadprocess link)
	   {
		   System.out.println("addB2BContact");
		   
	      Source source = new Source();
	      AllLead lead = contact.getAllLead();
	      source.setFULL_NAME(lead.getClientname());
	      source.setEMAIL_ID(lead.getEmail());
	      source.setInquiryType("B2B_GENETICS");
	      source.setREQUESTDATETIME(new Date());
	      source.setCONTACT_NO(lead.getContno());
	      source.setCITY(lead.getCity());
	      source.setSource(lead.getSource());
	      source.setSourceThrough(lead.getSourth());
	      source.setCompanyname(lead.getCompanyname());
	      source.setNo_emp(lead.getEmpno());
	      source.setCreatedBy(lead.getCreatedby());
	      source.setQUERY(lead.getQuery());
	      source.setEnabled(true);
	      
	      int subscriberid = addCorporateLead(source);
	      link.setQue_id(subscriberid);
	      System.out.println("Que_id ="+subscriberid);
	      sourceService.addContact(contact, link);
	   }

	@Override
	public List<String> getEnquiryStatusList() {
		// TODO Auto-generated method stub
		return corporateleadDAO.getEnquiryStatusList() ;
	}
	 @Transactional
		public String listB2BFeedbacksForRecordID(String recordID)
		{
			// TODO Auto-generated method stub
			return corporateleadDAO.listB2BFeedbacksForRecordID(recordID);
		}

	@Override
	public void updateB2BInquirytype(int id, String empno, String type,String corporate_email) {
		// TODO Auto-generated method stub
		 corporateleadDAO.updateB2BInquirytype(id,empno,type,corporate_email);
	}

	 @Transactional
	   public void updateB2BContact(AllFeedback contact, Leadprocess link)
	   {
	      Source source = new Source();
	      AllLead lead = contact.getAllLead();
	      int quid = corporateleadDAO.getLeadprocessiduser(lead.getRecord_id());
	      logger.info("Quid :" + quid);
	      if (quid == 0)
	      {
	    	  CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();	
	         source.setEMAIL_ID(lead.getEmail());
	         source.setInquiryType("NORMAL");
	         source.setREQUESTDATETIME(new Date());
	         source.setCONTACT_NO(lead.getContno());
	         source.setCITY(lead.getCity());
	         source.setSource(lead.getSource());
	         source.setSourceThrough(lead.getSourth());
	         source.setCompanyname(lead.getCompanyname());
	         source.setNo_emp(lead.getEmpno());
	         source.setCreatedBy(lead.getCreatedby());
	         source.setQUERY(lead.getQuery());
	         source.setEnabled(true);
	         source.setCreatedBy(user.getUsername());
	         source.setFULL_NAME(lead.getClientname());
	         source.setCorporate_email(lead.getCorporate_email());
	         
	         int subscriberid = addCorporateLead(source);
	         link.setQue_id(subscriberid);

	         corporateleadDAO.updateprocessQuid(contact, link, lead.getRecord_id());
	      }
	      else
	      {
	         String comp = lead.getCompanyname();
	         String empno = lead.getEmpno();
	         String corporate_email=lead.getCorporate_email();
	        
	         corporateleadDAO.updateInquirytype(quid,comp,empno,"NORMAL",corporate_email);
	         sourceService.updateContact(contact, link);
	      }
	   
	}



	@Override
	public void saveBannerDetails(Long clientId, List<MultipartFile> bannerImages, List<String> bannerUrls) {
		// TODO Auto-generated method stub
		corporateleadDAO.saveBannerDetails(clientId,bannerImages,bannerUrls);
	}

	@Override
	public void saveProductDetails(Long clientId, List<String> productNames, List<MultipartFile> productImages) {
		corporateleadDAO.saveProductDetails(clientId,productNames,productImages);
		
	}

	@Override
	public void saveBurgerDetails(Long clientId, List<String> burgerMenus, List<MultipartFile> burgerIcons) {
		// TODO Auto-generated method stub
		corporateleadDAO.saveBurgerDetails(clientId,burgerMenus,burgerIcons);

	}

	@Override
	public void saveClientDetails(Long clientId, MultipartFile companyLogo, String companyName, MultipartFile appLogo,
			String appName, MultipartFile splashScreen, MultipartFile clientsLogo, String customerCareDetails,
			MultipartFile termsAndConditionsIcon, MultipartFile aboutUsIcon, String dashboardMenu, String copyRightYear,
			MultipartFile appBgImage, MultipartFile helpCenterIcon, String aboutUs, String termsAndConditions) {
		// TODO Auto-generated method stub
		corporateleadDAO.saveClientDetails(clientId,companyLogo,companyName,appLogo,appName,splashScreen,clientsLogo,customerCareDetails,
				termsAndConditionsIcon,aboutUsIcon,dashboardMenu,copyRightYear,appBgImage,helpCenterIcon,aboutUs,termsAndConditions);
	}	
	@Override
	public List<CorporateLead> listMVTleadFollowUp(Date startdate, Date enddate, String callername) {
		// TODO Auto-generated method stub
		return corporateleadDAO.listMVTleadFollowUp(startdate, enddate, callername);
	}

	@Override
	public String getMVTuser() {
		return corporateleadDAO.getMVTuser();
	}

	@Override
	public List<String> getEnquiryStatus() {
		// TODO Auto-generated method stub
		return corporateleadDAO.getEnquiryStatus();
	}

	@Transactional
	   public void updateMVTContact(AllFeedback contact, Leadprocess link)
	   {
	      Source source = new Source();
	      AllLead lead = contact.getAllLead();
	      int quid = corporateleadDAO.getLeadprocessiduser(lead.getRecord_id());
	      logger.info("Quid :" + quid);
	      if (quid == 0)
	      {
	    	  CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();	
	         source.setEMAIL_ID(lead.getEmail());
	         source.setInquiryType("MVT");
	         source.setREQUESTDATETIME(new Date());
	         source.setCONTACT_NO(lead.getContno());
	         source.setCITY(lead.getCity());
	         source.setSource(lead.getSource());
	         source.setSourceThrough(lead.getSourth());
	         source.setCompanyname(lead.getCompanyname());
	         source.setNo_emp(lead.getEmpno());
	         source.setCreatedBy(lead.getCreatedby());
	         source.setQUERY(lead.getQuery());
	         source.setEnabled(true);
	         source.setCreatedBy(user.getUsername());
	         source.setFULL_NAME(lead.getClientname());
	         source.setCorporate_email(lead.getCorporate_email());
	         
	         int subscriberid = addCorporateLead(source);
	         link.setQue_id(subscriberid);

	         corporateleadDAO.updateprocessQuid(contact, link, lead.getRecord_id());
	      }
	      else
	      {
	         String comp = lead.getCompanyname();
	         String empno = lead.getEmpno();
	         String corporate_email=lead.getCorporate_email();
	        
	         corporateleadDAO.updateInquirytype(quid,comp,empno,"MVT",corporate_email);
	         sourceService.updateContact(contact, link);
	      }
	   
	}

	@Override
	public List<String> getB2BCities(String Id) {
		// TODO Auto-generated method stub
		return corporateleadDAO.getB2BCities(Id);
	}

	@Override
	public List<CorporateLead> listfoodhandlerleadFollowUp(Date startdate, Date enddate, String callername) {
		 return corporateleadDAO.listfoodhandlerleadFollowUp(startdate, enddate, callername);
	}

	

	@Override
	public void saveHCTLead(String clname, String middleName, String lastName, String treatmentRequirement, String edd,
			String country, String state, String city, String leadDate, String insuranceName, String approximateCost,
			String orgnizationName, String email, String query,String contact_no) {
		corporateleadDAO.saveHCTLead(clname,middleName,lastName,treatmentRequirement,edd,country,state,state,city,leadDate,insuranceName,approximateCost,orgnizationName,email,query,contact_no);
		
	}

	@Override
	public void updateHCTLead(String recordid) {
		corporateleadDAO.updateHCTLead(recordid);
		
	}
	@Override
	public List<CorporateCustomerFeedback> getCorporateFeedback(Date startdate, Date enddate) {
	
		return corporateleadDAO.getCorporateFeedback(startdate,enddate);
	}
	@Override
	public List<HctCreateLead> getHTCLeadsByFollowUp(Date startdate, Date enddate,String status) {
		return corporateleadDAO.getHTCLeadsByFollowUp(startdate,enddate,status);
	}
	@Override
	public List<HctCreateLead> listEmpanelmentLeadsHtcByFollowUp(Date startdate, Date enddate, String status) {
		enddate = DateUtils.addDays(enddate, +1);
		return corporateleadDAO.listEmpanelmentLeadsHtcByFollowUp(startdate,enddate,status);
	}
}