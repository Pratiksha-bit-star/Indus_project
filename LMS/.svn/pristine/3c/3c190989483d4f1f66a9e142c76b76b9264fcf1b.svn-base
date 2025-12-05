package com.indus.source.service;
import java.security.Principal;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentMap;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.google.gson.JsonObject;
import com.indus.constant.UtilityClass;
import com.indus.security.CRMUser;
import com.indus.source.beans.Test_HdfcviewBean;
import com.indus.source.dao.SourceDAO;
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
import com.indus.source.utils.PopupTracker;
import com.indus.source.utils.SendMail;
import com.indus.user.dao.UserDao;
import com.indus.user.model.UrlGroup;
import com.indus.user.model.User;
import com.indus.user.model.UserGrpUrlsMapping;
import com.indus.user.model.UserProcessGroup;

@Service
public class SourceServiceImpl implements SourceService {

	@Autowired
	private SourceDAO contactDAO;

	@Autowired
	private UserDao userDao;
	
	@Autowired
	private ApplicationContext applicationContext;
	
	static final Logger logger = Logger.getLogger("SourceServiceImpl.class");

	private static final String emailto = null;
	
	@Transactional
	public void addContact(AllFeedback contact, Leadprocess contact2) {
		contactDAO.addContact(contact, contact2);
	}

	@Transactional
	public void updateContact(AllFeedback contact, Leadprocess contact2) {
		contactDAO.updateContact(contact, contact2);
	}
	
	@Transactional
	public boolean addTRFeedback(TRFeedback trFeedback,  Test_hdfc test_hdfc) {
		return contactDAO.addTRFeedback(trFeedback,test_hdfc);		
	}
	
	@Transactional
	public List<AllLead> listAllLead(String startDate, String endDate, String callerName, String leadStatus, String source , String subStatus,String Dept) {

		return contactDAO.listAllLead(startDate, endDate, callerName, leadStatus, source , subStatus ,Dept);
	}
	
	// inquirytype
	
	
	@Transactional
	public String getInquiry_type(String Id)
	{
		return contactDAO.getInquiry_type(Id);
		
	}

	@Transactional
	public void removeContact(Integer id) {
		contactDAO.removeContact(id);
	}	

	@Transactional
	public List<Source> listForm(Integer id) {
		
		return contactDAO.listForm(id);
	}

	@Transactional
	public List<IhpS> listSources(String sour) 
	{	
		return contactDAO.listSources(sour);
	}

	@Transactional
	public List<TVT> listtvt(String mobno) {
		
		return contactDAO.listtvt(mobno);
	}

	@Transactional
	public List<String> listSubs() 
	{
		CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();	
		return contactDAO.listSub( user.getDepartment() );
	}
	@Transactional
	public List<String> listSubsOffer() 
	{
		CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();	
		return contactDAO.listSubsOffer( user.getDepartment() );
	}
	@Transactional
	public List<IhpEnquiryType> listEnquiryType() {
		
		return contactDAO.listEnquiryType();
	}

	@Transactional
	public List<String> listSourTh() 
	{
		CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return contactDAO.listSourTh( user.getDepartment() );
	}
	@Transactional
	public List<MetaTag> pageType() 
	{
		CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return contactDAO.pageType();
	}

	@Transactional
	public List<String> listEmp() {
		CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();	
		return contactDAO.listEmp(user.getDepartment());
	}
	
	@Transactional
	public TreeMap<String, String> listEmpUname() {
		return contactDAO.listEmpUname("CORPORATE");
	}

	@Transactional
	public List<Source> listPending(String startdate, String enddate) {
		return contactDAO.listPending(startdate, enddate);
	}

	@Transactional
	public List<AllLead> listProccessing(String startdate, String enddate) {
		return contactDAO.listProccessing(startdate, enddate);
	}


	@Transactional
	public List<String> listNewSources() 
	{
		CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return contactDAO.listNewSources( user.getDepartment() );
	}
	
	@Transactional
	public Map <String, String> listjointype() {		
		return contactDAO.listjointype();
	}

	@Transactional
	public List<String> cityLisy() 
	{
		CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return contactDAO.cityLisy( user.getDepartment() );
	}
		
	@Transactional
	public String listFeedbacksForRecordID(String recordID)
	{
		return contactDAO.listFeedbacksForRecordID(recordID);
	}
	@Transactional
	public String listFeedbacksForMarketingRecordID(String recordID)
	{
		return contactDAO.listFeedbacksForMarketingRecordID(recordID);
	}

	@Transactional
	public List<AllLead> listByFollowUpDate(String startDate, String endDate, String callerName, String leadStatus, String source , String subStatus, String time,String Dept)
	{
		return contactDAO.listByFollowUpDate(startDate, endDate, callerName, leadStatus, source ,subStatus,time,Dept);
	}

	@Transactional
	public String validinvalid(String id) {
	
		return contactDAO.validinvalid(id);
	}
	@Transactional
	public String[] checkLeadStatus(String id) {
		return contactDAO.checkLeadStatus(id);
	}
	@Transactional
	public User getCallername(String username) {
		return contactDAO.getCallername(username);
	}
	@Transactional	
	public String getTransactions(String status,String product, String payOption,String sourceSite,String startdate,String enddate,String salestype,String leadtype, String ViewType)
	{
		return contactDAO.getTransactions(status,product, payOption, sourceSite, startdate,enddate,salestype, leadtype, ViewType);
	}
	
	@Transactional	
	public String getAtomReport(String startdate,String enddate,String status)
	{
		return contactDAO.getAtomReport(startdate,enddate,status);
	}		

	@Override	
	public List<Source> getQuickleads(String startdate, String enddate , String listEnquiryType,String Dept) {
		if (startdate.equalsIgnoreCase(enddate)) {
		     contactDAO.checkDuplicateProcessingQuickLead(startdate, enddate);
		}
		return contactDAO.getQuickleads(startdate, enddate , listEnquiryType,Dept);
	}
	
	@Override	
	public String getPendingOfflineLeads(String startdate, String enddate) {
		return contactDAO.getPendingOfflineLeads(startdate, enddate);
	}


	@Override	
	public List getDatalead(String id) {
		return contactDAO.getDatalead(id);
	}

	@Override
	public List<Source> getProcessingQuickLead(String startdate, String enddate , String listEnquiryType,String Dept) {
		
		return contactDAO.getProcessingQuickLead(startdate, enddate , listEnquiryType,Dept);
	}
	
	@Override
	public String getProcessingOfflineLeads(String startdate, String enddate) {
		
		return contactDAO.getProcessingOfflineLeads(startdate, enddate);
	}


	@Override
	public List<Source> getEditDatalead(String id) {
		return contactDAO.getEditDatalead(id);
	}

	@Override
	public void EditLead(AllFeedback allFeedback) {
		contactDAO.EditLead(allFeedback);
		
	}

	@Override
	public List listEditLead(String id) {
		return contactDAO.listEditLead(id);
	}
	
		@Override
	public int assignLeadsToAnotherUser(String retval, String userName,String loginUser) 
	{
		return contactDAO.assignLeadsToAnotherUser(retval,userName,loginUser);
	}

	@Transactional
	public List<AllLead> getDisabledLeads(String startDateString, String endDateString) 
	{
		DateFormat dateFormater = new SimpleDateFormat("dd-MM-yyyy");
		Date startDate=null, endDate=null;
		try 
		{
			startDate   = dateFormater.parse(startDateString);
			endDate     = DateUtils.addDays(dateFormater.parse(endDateString), +1);
		} 
		catch (ParseException e)
		{
			e.printStackTrace();
		}
		return contactDAO.getDisabledLeads(startDate, endDate);
	}
	

	@Override
	public String checkUsername(String username) {
		return contactDAO.checkUsername(username);
	}

	@Override
	public List getExportAtom(String status , String startdate,	String enddate) {
		return contactDAO.getExportAtom(status,startdate,enddate);
	}
	
	@Override
	public List<OfflineTrans> getExportOffline(String startdate, String enddate, String status, String paymode) {
		return contactDAO.getExportOffline(startdate, enddate, status, paymode);
	}

	@Override
	public String getTrFeedback(String id) {
		
		return contactDAO.getFeedback(id);
	}		

	@Override
	public String saveExcelData(List<Source> fileContent) {
		contactDAO.saveExcelData(fileContent );
		return null;
	}

	@Override
	public String getNotificount(String startdate, String enddate) {
		return contactDAO.getNotificount(startdate, enddate);
	}	

	@Transactional
	public List<JoiningType> listJoiningTypeObjects()
	{
		return contactDAO.listJoiningTypeObjects();
	}

	@Override
	public List<IhpInvalidReason> ValidInvalidReson() 
	{
		CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return contactDAO.ValidInvalidReson( user.getDepartment() );
	}

	@Override
	public boolean getCaptureTr(int id, String Joining_type, String emailto) {
		SendMail sendMail = new SendMail();
		
		if(Joining_type.equalsIgnoreCase("Corporate_Joining")){
			Test_hdfc_corporate datatrcorp =contactDAO.getCorpoCaptureTr(id);
			List<MailSettings> mailinfo=contactDAO.getMailInfo();
			return sendMail.CorpoMailAlert(datatrcorp,emailto,mailinfo);
		} else {
			Test_hdfc datatr =contactDAO.getCaptureTr(id);
			List<MailSettings> mailinfo=contactDAO.getMailInfo();
			return sendMail.MailAlert(datatr,emailto,mailinfo);
		}
	}
	
	@Override
	public Boolean getPaymentConfirmationMail(int id, String Joining_type, String emailto,String mailType) {
		Boolean flag = false;
		if(!Joining_type.equalsIgnoreCase("Corporate_Joining")){
			Test_hdfc datatr =contactDAO.getCaptureTr(id);
			if("payment".equalsIgnoreCase(mailType)) {
				flag = UtilityClass.callToSendEmail("paymentConfirmation", datatr.getTrackid(), emailto,"www.indushealthplus.com","PAYMENT_CONFIRMATION",null);
			} else if("appointment".equalsIgnoreCase(mailType)) {
				flag = UtilityClass.callToSendEmail("AppointmentConfirmation", datatr.getTrackid(), emailto,null,null,null);
			}
		}else{
			Test_hdfc_corporate datatr =contactDAO.getCorpoCaptureTr(id);
			if("payment".equalsIgnoreCase(mailType)) {
				flag = UtilityClass.callToSendEmail("paymentConfirmation", datatr.getTrackid(), emailto,"www.indushealthplus.com","PAYMENT_CONFIRMATION","Corporate_Joining");
			} else if("appointment".equalsIgnoreCase(mailType)) {
				flag = UtilityClass.callToSendEmail("CorpoAppointmentConfirmation", datatr.getTrackid(), emailto,null,null,null);
			}
		}
		return flag;
	}
	
	@Override
	public String checkIfNotOpen( Integer recordId, String purpose, Principal principal)
	{
		 logger.info("checkIfNotOpen called.. for ID : "+ recordId + "and purpose : " + purpose);
	    PopupTracker tracker=(PopupTracker)applicationContext.getBean("popuptracker");
	    JsonObject jo = new JsonObject();
	    
	    
	    String currentUser = "";
	    
	    if( principal != null )
	    {
	       currentUser = principal.getName();
	    
          if( currentUser == null || currentUser.trim().isEmpty() )
          {
      	    jo.addProperty("returnValue", false);
      	    jo.addProperty("userName", "invaliduser");
      	    return jo.toString(); 
          }
	    
	       if( purpose != null && purpose.equals("add"))
	       {
		       if(recordId == null)
		       {
		   	    logger.info("checkIfNotOpen called.. for ID : recordId is null ");
			       jo.addProperty("returnValue", true);
		          return jo.toString();
		       } 
		       else
		       {
		      	 if( contactDAO.getProcessedRecordById(recordId) != null )
		      	 {
		      		 logger.info("checkIfNotOpen " + recordId + " already processed.. ");
				       jo.addProperty("returnValue", false);
				       jo.addProperty("userName", "processed");
			          return jo.toString();
		      	 }
		       }
		       
	   	    logger.info("checkIfNotOpen called.. for ID : " + recordId + " action - add and User : " + currentUser );
	   	    ConcurrentMap<Integer, String> trackedLeads = tracker.getTrackedLeads();
	   	    String processingUser = trackedLeads.get(recordId); 
	   	    logger.info("checkIfNotOpen : recordId - " + recordId + " is being processed by - " + processingUser);
		    
		       if( processingUser == null )
		       {
		   	    logger.info(" checkIfNotOpen No user processing record Id - " + recordId ); 
		   		 trackedLeads.put( recordId, currentUser);
		   		 logger.info(" checkIfNotOpen Added " + currentUser + " as record id " + recordId + " owner" );
  			       jo.addProperty("returnValue", true);
		       }
		       else
		       {
		   	     logger.info(" checkIfNotOpen Record already being processed by - " + processingUser );
		   	     logger.info(" checkIfNotOpen Blocked current user " + currentUser + " from opeing record id - " + recordId);
		   	     jo.addProperty("returnValue", false);

		   	     User user = userDao.findByUserName(processingUser);
		   	     if( user != null )
		   	     {
		   	   	  String firstname = user.getEmp_firstname();	 
		   	   	  if( firstname != null && !firstname.isEmpty())
		   	   	  {
		   	   		  processingUser = firstname;
		   	   	  }
		   	     }
		   	    
		   	     jo.addProperty("userName", processingUser);
		        }
		        return jo.toString();
		     }   	
	        else
	        {
	   	      if( recordId != null )
	   	      {
	               logger.info(" checkIfNotOpen Removing record id " + recordId + " from map " );
	               ConcurrentMap<Integer, String> trackedLeads = tracker.getTrackedLeads();
	               trackedLeads.remove(recordId);
	               jo.addProperty("returnValue", true);
	   	      }
	   	      else
	   	      {
	   	      	jo.addProperty("returnValue", false);
	   	      }
               return jo.toString();
	         }
	      }
	      else
	      {
     	       jo.addProperty("returnValue", false);
   	       jo.addProperty("userName", "invaliduser");
   	       return jo.toString(); 
	      }
	  }
	@Transactional
	public List<UrlGroup> listUrlGroupsObjects()
	{
		return contactDAO.listUrlGroupsObjects();
	}
	@Transactional
	public List<UserGrpUrlsMapping> listUserUrlMaps()
	{
		return contactDAO.listUserUrlMaps();
	}
	@Transactional
	public List<UserProcessGroup> listUserProcessGroupObjects()
	{
		return contactDAO.listUserProcessGroupObjects();
	}
	@Transactional
	public void addAgencyLead(Source agencyLead)
	{
		 contactDAO.addAgencyLead(agencyLead);
	}
	@Transactional
	public List<String> getUserNamesList()
	{
		return contactDAO.getUserNamesList();
	}
	
	@Transactional
	public String getHomeURLForUserGroups(Collection<GrantedAuthority> authorities)
	{
		String homeURL = null;
		List<String> asStringList = new ArrayList<String>();
		
		for ( GrantedAuthority ga : authorities )
		{
			asStringList.add(ga.getAuthority());
		}
		
		StringBuffer auths = new StringBuffer();
		for( String s : asStringList )
		{
			auths.append("'" + s + "',");  
		}
		if( !auths.toString().isEmpty() )
		{
		   auths.replace(auths.length()-1, auths.length(), "");
		}
		List<String> urls = userDao.getURLsByUserGroup( auths.toString() );
		logger.info("------------+++++++++ urls" + urls);
		if( urls != null && urls.size() > 0)
		{
			String configuredHomeURl = userDao.getHomeURLForUserGroups( asStringList );
			if(urls.contains(configuredHomeURl))
			{
				homeURL = configuredHomeURl;
			}
			else
			{
			   homeURL = (String)urls.get(0);
			}
		}
				
		logger.info(".......... ******* ...... asStringList : " + asStringList);
		logger.info(".......... ******* ...... homeURL : " + homeURL);

		return homeURL;
	}
	
	@Override
	public List<LMSReport> getLMSReport(String startdate, String enddate,List<String> sources, String[] sourceTh) 
	{
		CRMUser userobject=(CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	   Collection<GrantedAuthority> userAuthorities=userobject.getAuthorities();
		Set<String> userroles=new HashSet<String>();
		userroles=AuthorityUtils.authorityListToSet(userAuthorities);
		String username=userobject.getUsername();
		
	  if(username.equals("admin"))
	   { 
		    return contactDAO.getLMSReport(startdate, enddate,null,null,null);
	   }
	   
	   return contactDAO.getLMSReport(startdate, enddate,isLMSReport(userroles, username), 
		         UtilityClass.getListAsCommaSepValues(sources), sourceTh);
	}
	
	@Override
	public List<LMSReport> getDashboardReport(String startdate, String enddate, String[] sourcethrough, String groupByField,String dateWiseSelection, String sourcesite) 
	{
		if(Arrays.asList(sourcethrough).contains("all"))
		{
		   List<String> sourceThList = listSourTh();
		   sourcethrough = (String[])sourceThList.toArray(new String[0]);
		}
		return contactDAO.getDashboardReport(startdate, enddate, sourcethrough, groupByField,dateWiseSelection, sourcesite);
	}

	@Override
	public void addPartner(DeliveryPartner allLead) {
		contactDAO.addDeliveryPartner(allLead);
		
	}

	@Override
	public List<DeliveryPartner> listPartner() {
		return contactDAO.listPartner();
	}

	@Override
	public void EditPartner(DeliveryPartner processlead) {
		
		contactDAO.editPartner(processlead);
	}

	@Override
	public List getExportDeliveryPartner() {
		return contactDAO.listPartner();
	}
	

	@Override
	public List<AgencyLead> listAgencyLeads(String startdate, String enddate, List<String> sources, List<String> sourceTh) {
		CRMUser userobject=(CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	    Collection<GrantedAuthority> userAuthorities=userobject.getAuthorities();
		Set<String> userroles=new HashSet<String>();
		userroles=AuthorityUtils.authorityListToSet(userAuthorities);
		String username=userobject.getUsername();
		if(username.equals("admin"))
		{
			return contactDAO.listAgencyLeads(startdate, enddate,null,null,null);
		}
	   
		return contactDAO.listAgencyLeads(startdate, enddate,isAgencyAdmin(userroles, username), 
		         UtilityClass.getListAsCommaSepValues(sources), UtilityClass.getListAsCommaSepValues(sourceTh));
	}
	

	@Override
	public List<String> getAllCities()
	{
		return contactDAO.getAllCities();
	}
	
	public String getFirstSourceByDepartment(String department)
	{
	   IhpS source = contactDAO.getFirstSourceByDepartment(department);
	   if(source != null)
	   {
	      return source.getSources();
	   }
	   else
	   {
	      return department;
	   }
	}
	
	public String getFirstSourceThByDepartment(String department)
	{
      SourcTh sourceTh = contactDAO.getFirstSourceThByDepartment(department);
      if(sourceTh != null)
      {
         return sourceTh.getSourceth();
      }
      else
      {
         return department;
      }
	}
	
	 public String isAgencyAdmin(Set<String> userroles, String username) {

		for (String str : userroles) 
		{
			
		if((str.startsWith("ROLE_ACY") && str.endsWith("ADMIN")))		    
		{
			return null;
			
		}
		
		}		
		return username;
	 }	 
	 
   public String isLMSReport(Set<String> userroles, String username)
   {
      for (String str : userroles)
      {
         if ((str.startsWith("ROLE_ACY") && str.endsWith("ADMIN")))
         {
            return null;

         }
      }
      return username;
   }

	@Override
	public List<String> isUserExstingORNew(String mobileNo,String leadDate) {	
		return contactDAO.isUserExstingORNew(mobileNo,leadDate);
	}
	@Transactional	
	public List<String> getAutomailerSubStatus(String Subsvalue)
	{
		return contactDAO.getAutomailerSubStatus(Subsvalue);
	}

	@Override
	public Integer AssignToCorporateSalesCount(int id,String leadsatus ) {
		return contactDAO.AssignToCorporateSalesCount(id, leadsatus);
	}
	
	@Override
	public List<AllFeedback> getUserDataList(String startDate,String endDate,String department,String userName,String loginUserName,String report,String work_status) {
		return contactDAO.getUserDataList(startDate,endDate,department,userName,loginUserName,report,work_status);
	}
	
	@Override
	public List<AllFeedback> getCorporateFollowUpData(String startDate,String endDate,String recordId,String searchBy) {
		return contactDAO.getCorporateFollowUpData(startDate,endDate,recordId,searchBy);
	}

	
	@Transactional	
	public String getCorpoTransactions(String status,String product, String payOption,String sourceSite,String startdate,String enddate,String salestype,String leadtype)
	{
		return contactDAO.getCorpoTransactions(status,product, payOption, sourceSite, startdate,enddate,salestype, leadtype);
	}

	@Override
	public String getTrCorpoFeedback(String id) {
		return contactDAO.getTrCorpoFeedback(id);
	}

	@Override
	public int deleteNewsRecord(String recordId ) {
		return contactDAO.deleteRecord(recordId);
	}

	@Override
	public void addEmpContact(AllFeedback contact, Leadprocess contact2) {
		contactDAO.addEmpContact(contact, contact2);
	}

    @Override
    
	public List<AllFeedback> getCorporateLeadStatus(String startdate,
			String enddate,String report) {
		return contactDAO.getCorporateLeadStatus(startdate,enddate,report);
	}

	@Override
	public List<AllFeedback> getLeadStatus(int record_id) {
		return contactDAO.getLeadStatus(record_id);
	}
	
	@Override
	public List<Test_HdfcviewBean> getTransactionsReport(String startdate, String enddate,
			String type) {
		return contactDAO.getTransactionsReport(startdate, enddate, type);
	}

	@Override
	public List<String> saveMVTExcelData(List<Mvt_Doctor> fileContent) {
		return contactDAO.saveMVTExcelData(fileContent);
	}

	@Override
	public List<String> saveHospitalMVTExcelData(List<Mvt_Hospital> fileContent) {
		return contactDAO.saveHospitalMVTExcelData(fileContent);
	}

	@Override
	public List<String> saveCostMVTExcelData(List<Mvt_Cost> fileContent) {
		return contactDAO.saveCostMVTExcelData(fileContent);
	}

	@Override
	public Integer GetSalesCount(int id) {
		return contactDAO.GetSalesCount(id);
	}

	@Override
	public List<AllFeedback> getIndusFollowUpData(String startDate, String endDate, String searchBy,String recordId) {
		return contactDAO.getIndusFollowUpData(startDate,endDate,searchBy,recordId);
	}

	@Override
	public void Addtransactionform(Test_hdfc test_hdfc) {
		String sourceSite = "IPGJoining";
		Date date = new Date();
		Timestamp transactionDateTime = new Timestamp(date.getTime());
		String first_name = test_hdfc.getFirst_name();
		String middle_name = test_hdfc.getMiddle_name();
		String last_name = test_hdfc.getLast_name();
		String fullname = first_name + " " + middle_name + " " + last_name;
		fullname = fullname.trim();
		String mobile_no = test_hdfc.getUdf2();
		String email = test_hdfc.getUdf3();
		String age = test_hdfc.getUdf4();
		String pkg = test_hdfc.getUdf5();
		String gender = test_hdfc.getGender();
		String city = test_hdfc.getCity();
		int amt = test_hdfc.getAmt();
		String payment_option = test_hdfc.getPayment_option();
		String result = test_hdfc.getResult();

		RandomIdGeneration rid = new RandomIdGeneration();
		int pay_id = rid.PayidGeneration();
		String trackid = rid.trackIdGeneration();
		String tranid = rid.transactionIdGeneration();
		String sid = rid.generateSID();
		int auth= rid.AuthidGeneration();
		
		test_hdfc.setFirst_name(first_name);
		test_hdfc.setMiddle_name(middle_name);
		test_hdfc.setAmt(amt);
		test_hdfc.setCity(city);
		test_hdfc.setErrorno("01");
		test_hdfc.setResult(result);
		test_hdfc.setGender(gender);
		test_hdfc.setUdf1(fullname);
		test_hdfc.setUdf2(mobile_no);
		test_hdfc.setUdf3(email);
		test_hdfc.setUdf4(age);
		test_hdfc.setUdf5(pkg);
		test_hdfc.setPayid(pay_id);
		test_hdfc.setTranid(tranid);
		test_hdfc.setTrackid(trackid);
		test_hdfc.setSid(sid);
		test_hdfc.setAuth(auth);
		test_hdfc.setTransactionDateTime(transactionDateTime);
		test_hdfc.setBank_currency("INR");
		test_hdfc.setPaymode("AMZ_ONLINE");
		test_hdfc.setSource_site("IHPAMZJoining");
		test_hdfc.setLead_from("NA");
		test_hdfc.setSalestype("NA");

		contactDAO.Addtransactionform(test_hdfc);
		Boolean mail;
		if (sourceSite.equalsIgnoreCase("IPGJoining") && result.equalsIgnoreCase("CAPTURED")) {
			String homeURL = "www.indushealthplus.com\n\n";
			mail = UtilityClass.callToSendEmail("paymentConfirmation", trackid, email, homeURL,
					"IPG_ISPG_PAYMENT_CONFIRMATION", null);
			if (mail) {
				logger.info("Transaction Form payment confirmation for IPGJoining sent successfully.");

			} else {
				logger.info("Transaction Form payment confirmation IPGJoining not sent successfully.");
			}
			
			String mailto = "indus.suverna@gmail.com";
			SendMail sendMail = new SendMail();
			List<MailSettings> mailinfo=contactDAO.getMailInfo();
			sendMail.MailAlert(test_hdfc,mailto,mailinfo);
			return;
		}
		
	}

	@Override
	public List<LMSReport> getGoogleReport(String startdate, String enddate,
			String[] sourcethrough, String groupByField,
			String dateWiseSelection, String sourcesite, String subgroupBy) {
		return contactDAO.getGoogleReport(startdate, enddate, sourcethrough, groupByField,dateWiseSelection, sourcesite,subgroupBy);
	}

	@Override
	public List<LMSReport> getDashboardGoogleReport(String startdate,
			String enddate, String[] sourcethrough, String groupByField,
			String dateWiseSelection, String sourcesite, String subgroupBy) {
			if(Arrays.asList(sourcethrough).contains("all"))
			{
			   List<String> sourceThList = listSourTh();
			   sourcethrough = (String[])sourceThList.toArray(new String[0]);
			}
			return contactDAO.getDashboardGoogleReport(startdate, enddate, sourcethrough, groupByField,dateWiseSelection, sourcesite,subgroupBy);
		
	}
	
	@Override
	public String getReminder(String startdate, String enddate) {
		return contactDAO.getReminder(startdate, enddate);
	}

	@Override
	public List<AllLead> getReminderData(String startdate, String enddate) {
		return contactDAO.getReminderData(startdate, enddate);
	}
	@Override
	public List<String> getChatbotData(String ID) {
		return contactDAO.getChatbotData(ID);
	}
	@Override
	public String checkIfNotOpenSummay(Integer recordId, String purpose, Principal principal) {
		//logger.info("checkIfNotOpen called.. for ID : "+ recordId + "and purpose : " + purpose);
	    PopupTracker tracker=(PopupTracker)applicationContext.getBean("popuptracker");
	   // logger.info("tracker"+ tracker);
	    JsonObject jo = new JsonObject();
	    
	    
	    String currentUser = "";
	    
	    if( principal != null )
	    {
	       currentUser = principal.getName();
	       //logger.info("currentUser"+ currentUser);
          if( currentUser == null || currentUser.trim().isEmpty() )
          {
      	    jo.addProperty("returnValue", false);
      	    jo.addProperty("userName", "invaliduser");
      	    return jo.toString(); 
          }
	    
	       if( purpose != null && purpose.equals("add"))
	       {
		       if(recordId == null)
		       {
		    	  // logger.info("checkIfNotOpen called.. for ID : recordId is null ");
			       jo.addProperty("returnValue", true);
		          return jo.toString();
		       } 
		       else
		       {
		    	   //logger.info("contactDAO.getSummaryProcessedRecordById(recordId" + contactDAO.getSummaryProcessedRecordById(recordId));
		      	 if( contactDAO.getSummaryProcessedRecordById(recordId)=="True" )
		      	 {
		      		 //logger.info("checkIfNotOpen called.. for ID : recordId is null ");
				       jo.addProperty("returnValue", true);
			          return jo.toString();
		      	 }
		       }
		       
		       //logger.info("checkIfNotOpen called.. for ID : " + recordId + " action - add and User : " + currentUser );
	   	    ConcurrentMap<Integer, String> trackedLeads = tracker.getTrackedLeads();
	   	    String processingUser = trackedLeads.get(recordId); 
	   	 //logger.info ("checkIfNotOpen how this happen : recordId - " + recordId + " is being processing by - " + processingUser);
		    
		       if( processingUser == null )
		       {
		    	  // logger.info(" checkIfNotOpen No user processing record Id vvv - " + recordId ); 
		   		 trackedLeads.put( recordId, currentUser);
		   		//logger.info(" checkIfNotOpen Added " + currentUser + " as record id " + recordId + " owner" );
  			       jo.addProperty("returnValue", true);
		       }
		       else
		       {
		    	   //logger.info(" checkIfNotOpen Record already being processed by - " + processingUser );
		    	   //logger.info(" checkIfNotOpen Blocked current user " + currentUser + " from opeing record id - " + recordId);
		   	     jo.addProperty("returnValue", false);

		   	     User user = userDao.findByUserName(processingUser);
		   	     if( user != null )
		   	     {
		   	   	  String firstname = user.getEmp_firstname();	 
		   	   	  if( firstname != null && !firstname.isEmpty())
		   	   	  {
		   	   		  processingUser = firstname;
		   	   	  }
		   	     }
		   	    
		   	     jo.addProperty("userName", processingUser);
		        }
		        return jo.toString();
		     }   	
	        else
	        {
	   	      if( recordId != null )
	   	      {
	   	    	//logger.info(" checkIfNotOpen Removing record id " + recordId + " from map " );
	               ConcurrentMap<Integer, String> trackedLeads = tracker.getTrackedLeads();
	               trackedLeads.remove(recordId);
	               jo.addProperty("returnValue", true);
	   	      }
	   	      else
	   	      {
	   	      	jo.addProperty("returnValue", false);
	   	      }
               return jo.toString();
	         }
	      }
	      else
	      {
     	       jo.addProperty("returnValue", false);
   	       jo.addProperty("userName", "invaliduser");
   	       return jo.toString(); 
	      }
	}
	
	@Override
	public List<Source> checkDuplicateLeads(String startdate, String enddate) {
		
		return contactDAO.checkDuplicateProcessingQuickLead(startdate, enddate);
	}

	@Override
	public List<LeadDetailsOnRecoedId> getDataOnMobileNo(String record_id) {
		return contactDAO.getDataOnMobileNo(record_id );
	}

	@Override
	public boolean SaveDetailsForPG(String recordId, String firstName,String age,
			String gender, String city, String contactNo, String email, String packageName, String bookingAmt,String currency) {
		
		return contactDAO.SaveDetailsForPG(recordId,firstName,age,gender,city,contactNo,email,packageName,bookingAmt,currency);
	}

	@Override
	public boolean sendSMSForPGLink(String contactNo, String firstName, String recordId,String bookingAmt) {
		return contactDAO.sendSMSForPGLink(contactNo,firstName,recordId,bookingAmt);
	}
	
	@Override
	public boolean sendWhatsAppForPGLink(String contactNo, String firstName, String recordId, String bookingAmt) {
		return contactDAO.sendWhatsAppForPGLink(contactNo,firstName,recordId,bookingAmt);
	}
	
	@Override
	public boolean sendEmailForPGLink(String email, String firstName, String recordId,String bookingAmt) {
		return contactDAO.sendEmailForPGLink(email,firstName,recordId,bookingAmt);
	}

	@Override
	public void updateSmsDetailsForPG(String recordId) {
		contactDAO.updateSmsDetailsForPG(recordId);
	}

	@Override
	public void updateEmailDetailsForPG(String recordId) {
		contactDAO.updateEmailDetailsForPG(recordId);
	}

	@Override
	public Object checkRecordIdExist(String recordId) {
		return contactDAO.checkRecordIdExist(recordId);
	}

	@Override
	public List<Source> getCorporateQuickleads(String startdate, String enddate, String listEnquiryType, String dept) {
		if (startdate.equalsIgnoreCase(enddate))
		{
		     contactDAO.checkDuplicateProcessingQuickLead(startdate, enddate);
		}
		return contactDAO.getCorporateQuickleads(startdate, enddate , listEnquiryType,dept);
	}

	@Override
	public List<Source> getCorporateProcessingQuickLead(String startdate, String enddate, String listEnquiryType,
			String dept) {
		return contactDAO.getCorporateProcessingQuickLead(startdate, enddate , listEnquiryType,dept);
	}

	@Override
	public void deleteContact(AllFeedback contact, Leadprocess leadProcess) {
		// TODO Auto-generated method stub
		contactDAO.deleteContact(contact, leadProcess);
	}

	@Override
	public void saveContact(Source source) {
		// TODO Auto-generated method stub
		contactDAO.saveContact(source);
	}

	@Override
	public String getMarketingInquiry_type(String id) {
		return contactDAO.getMarketingInquiry_type(id);
	}

	@Override
	public List<Source> getB2BGeneticsQuickleads(String startdate, String enddate, String listEnquiryType,
			String dept) {
		if (startdate.equalsIgnoreCase(enddate))
		{
		     contactDAO.checkDuplicateProcessingQuickLead(startdate, enddate);
		}
		return contactDAO.getB2BGeneticsQuickleads(startdate, enddate , listEnquiryType,dept);

	}
	@Override
	public List<Source> getB2BProcessingQuickLead(String startdate, String enddate, String listEnquiryType,
			String dept) {
		return contactDAO.getB2BProcessingQuickLead(startdate, enddate , listEnquiryType,dept);
	}

	@Override
	public List<Source> getB2BQuickleads(String startdate, String enddate, String listEnquiryType, String dept) {
		if (startdate.equalsIgnoreCase(enddate))
		{
		     contactDAO.checkDuplicateProcessingQuickLead(startdate, enddate);
		}
		return contactDAO.getB2BQuickleads(startdate, enddate , listEnquiryType,dept);
	}

	@Override
	public Integer getHctFollowupCount(String recordId, String admission_Count) {
		// TODO Auto-generated method stub
		return contactDAO.getHctFollowupCount(recordId, admission_Count);
	}


	@Override
	public List<Source> getMVTQuickleads(String startdate, String enddate, String listEnquiryType, String dept) {
		if (startdate.equalsIgnoreCase(enddate))
		{
		     contactDAO.checkDuplicateProcessingQuickLead(startdate, enddate);
		}
		return contactDAO.getMVTQuickleads(startdate, enddate , listEnquiryType,dept);
	}

	@Override
	public boolean saveREForm(String clientname, String contact, String alternate, String query, String status,
			String memberId) {
		return contactDAO.saveREForm(clientname, contact, alternate, query, status, memberId);
	}

	
	@Override
	public List<Source> getFoodHandlerProcessingQuickLead(String startdate, String enddate, String listEnquiryType,
			String dept) {
		return contactDAO.getFoodHandlerProcessingQuickLead(startdate, enddate , listEnquiryType,dept);
	}

	@Override
	public List<Source> getFoodHandlerQuickleads(String startdate, String enddate, String listEnquiryType,
			String dept) {
		return contactDAO.getFoodHandlerQuickleads(startdate,enddate,listEnquiryType,dept);
	}

	@Override
	public List<Source> getHCTProcessingQuickLead(String startdate, String enddate, String listEnquiryType,
			String dept) {
		return contactDAO.getHCTProcessingQuickLead(startdate,enddate,listEnquiryType,dept);
	}

	@Override
	public List<Source> getHCTQuickleads(String startdate, String enddate, String listEnquiryType, String dept) {
		return contactDAO.getHCTQuickleads(startdate,enddate,listEnquiryType,dept);

	}
	

	

	
}