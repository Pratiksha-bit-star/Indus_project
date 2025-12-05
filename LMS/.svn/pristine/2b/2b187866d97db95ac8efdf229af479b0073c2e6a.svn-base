package com.indus.source.service;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.indus.constant.UtilityClass;
import com.indus.phc.process.Activity;
import com.indus.phc.process.PHCLeadsFollowups;
import com.indus.phc.process.PhcFollowupsMaster;
import com.indus.phc.process.PhcLead;
import com.indus.phc.process.Phc_Register_Feedback;
import com.indus.phc.process.RegistrationPhc;
import com.indus.source.beans.PhcAchievement;
import com.indus.source.dao.PhcDao;
import com.indus.source.form.PhcForm;
import com.indus.source.form.PhcTarget;

@Service
public class PhcServicesImpl implements Phcservices {

static final Logger logger = Logger.getLogger(PhcServicesImpl.class);

	@Autowired
	private PhcDao phcDAO; 
	
	@Transactional	
	public void addleadphc(PhcForm phcform) {
		phcDAO.addleadphc(phcform);
		
	}
	

	@Override
	public PhcForm loadPhc(String username) {
		return phcDAO.loadPhc(username);		
	}


	@Override
	public void addtargetphc(PhcTarget phctarget) {
		phcDAO.addtargetphc(phctarget);
		
	}
	
	@Override
	public PhcTarget loadPhctarget(String username) {
		return phcDAO.loadPhctarget(username);		
	}
	
   public PhcAchievement phcCalculatePercent(PhcForm phcForm, PhcTarget phcTarget) 
   {
      PhcAchievement phcach = new PhcAchievement();
      
      phcach.setPresentations(UtilityClass.calculatePercent(phcForm.getPresentations(),phcTarget.getPresentations()));
      phcach.setClinicalcamps(UtilityClass.calculatePercent(phcForm.getClinicalcamps(),phcTarget.getClinicalcamps()));
      phcach.setSeminars(UtilityClass.calculatePercent(phcForm.getSeminars(),phcTarget.getSeminars()));
      phcach.setNaturalmarket(UtilityClass.calculatePercent(phcForm.getNaturalmarket(),phcTarget.getNaturalmarket()));
      phcach.setSeminarattendee(UtilityClass.calculatePercent(phcForm.getSeminarattendee(),phcTarget.getSeminarattendee()));
      phcach.setColdcall(UtilityClass.calculatePercent(phcForm.getColdcall(),phcTarget.getColdcall()));
      phcach.setCoveringphc(UtilityClass.calculatePercent(phcForm.getCoveringphc(),phcTarget.getCoveringphc()));
      phcach.setTraineeattendance(UtilityClass.calculatePercent(phcForm.getTraineeattendance(),phcTarget.getTraineeattendance()));
      phcach.setStarperformer(UtilityClass.calculatePercent(phcForm.getStarperformer(),phcTarget.getStarperformer()));
      
      return phcach;
      
   }


   @Override
   public List<RegistrationPhc> viewregisterPhc(String startdate, String enddate, String status, String username) 
   {				
       logger.info("getMswipeTransactionReport  : "+startdate + enddate);
       Date startDateObject = UtilityClass.parseStringToDate(startdate, null); 
       Date endDateObject = UtilityClass.parseStringToDate(enddate, null); 
       endDateObject = UtilityClass.addDaysToDate(endDateObject, 1);  
       if(UtilityClass.checkIfNull(startdate, enddate, status))
       {
           return new ArrayList<RegistrationPhc>();
       }

	   return phcDAO.viewregisterPhc(startDateObject, endDateObject, status, username);						
	}
		
		
		@Override
		public Boolean addPhc(RegistrationPhc addphc,String userName,int empId) {	


			logger.info("addPhc  : "+userName);		
					
		    Phc_Register_Feedback register_Feedback = new Phc_Register_Feedback();
			
			Date date = new Date();
			
			addphc.setCreationDate(date);
			addphc.setCreatedby(userName);
			addphc.setAssignedTo(userName);
			addphc.setUpdatedBy(userName);
			addphc.setModifiedDate(date);
			addphc.setEmployeeId(empId);
			addphc.setStatus("pending");
			SimpleDateFormat dateFolFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm");
			 String datetimeappend = addphc.getFollowupDate() +" "+ addphc.getFollowupTime();  
	    
			Set<Phc_Register_Feedback> registerf = new HashSet<Phc_Register_Feedback>();		
			
			register_Feedback.setCloserremark("PHC registered for activity "+ addphc.getActivityid() +" On "+addphc.getCreationDate());
			register_Feedback.setFollowup_type("first");
			register_Feedback.setCreated_by(userName);
			register_Feedback.setLead_status("pending");			
			register_Feedback.setCurrentdate(date);
			register_Feedback.setActivity_source(addphc.getActivityType());
			register_Feedback.setActivityid(addphc.getActivityid());
			register_Feedback.setRegistrationPhc(addphc);	
			
         Date convDate = UtilityClass.parseStringToDate(datetimeappend, dateFolFormat);
		 register_Feedback.setFollowdate(convDate);
			
	    String attendDatetime = addphc.getAttendedDate() +" "+ addphc.getAttendedTime();
	    Date attendDateConvt = UtilityClass.parseStringToDate(attendDatetime, dateFolFormat);
	    register_Feedback.setAttendedDATETIME(attendDateConvt);
	    
	    addphc.setNext_followup_date(register_Feedback.getFollowdate());
			addphc.setCloserremark(register_Feedback.getCloserremark());
			addphc.setNext_followup_type(register_Feedback.getFollowup_type());
			registerf.add(register_Feedback);
			addphc.setRegister_Feedbacks(registerf);			
				
			return phcDAO.addPhc(addphc);
			
		}
		
		
		@Override
		public RegistrationPhc listFeedbacksForRecordID(Integer id) {
			
			RegistrationPhc registrationPhc = phcDAO.getRegistrationPhcObject(id);
			
			return registrationPhc;
		}
		
		
		@Override
		public Activity listUpdateFeedbacksForRecordID(Integer id) {
			 Activity activityPhc = phcDAO.getactivityPhcObject(id);
			 return activityPhc;
		}
		
		@Override
		public void updatePhcFeedback(Phc_Register_Feedback updatephc,Integer id,String userName, String addinfo[]) {	
			
			RegistrationPhc registrationPhc = phcDAO.getRegistrationPhcObject(id);

			logger.info("updatephcfeedback  : ");				
			
			Date date = new Date();
			Timestamp sqlLdate = new Timestamp(date.getTime());
			
			logger.info("updatephcfeedback object value :"+updatephc);		
			
			String fdate = updatephc.getFdate();
			String folltime = updatephc.getFdatetime();
			String attendeddate = updatephc.getAttendedDate();
			String attendedtime = updatephc.getAttendedTime();
			SimpleDateFormat dateFolFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm");
			SimpleDateFormat datetimeformat = new SimpleDateFormat("dd-MM-yyyy HH:mm");
			String datetimeappend = fdate+" "+folltime;	
			String datetimeconcat = attendeddate+" "+attendedtime;	
			
			Date convDate = UtilityClass.parseStringToDate(datetimeappend, dateFolFormat);
			Date AttendDatetime = UtilityClass.parseStringToDate(datetimeconcat, datetimeformat);		
			if(registrationPhc != null){				
				
				Set<Phc_Register_Feedback> followuplist = registrationPhc.getRegister_Feedbacks();
				
				updatephc.setCurrentdate(sqlLdate);
				updatephc.setFollowdate(convDate);
				updatephc.setAttendedDATETIME(AttendDatetime);
			   updatephc.setCreated_by(userName);
			   updatephc.setRegistrationPhc(registrationPhc);
				logger.info("updatephcfeedback  : "+id);	
				
				followuplist.add(updatephc);
				
				registrationPhc.setStatus(updatephc.getLead_status());
				registrationPhc.setModifiedDate(date);
				registrationPhc.setUpdatedBy(userName);
				registrationPhc.setFirst_name(addinfo[5]==null?"":addinfo[5]);
				registrationPhc.setLast_name(addinfo[6]==null?"":addinfo[6]);
				registrationPhc.setMobile(addinfo[7]==null?"":addinfo[7]);
				registrationPhc.setEmail(addinfo[8]==null?"":addinfo[8]);
				registrationPhc.setGroup_location(addinfo[9]==null?"":addinfo[9]);
				registrationPhc.setCloserremark(updatephc.getCloserremark());
				registrationPhc.setNext_followup_date(updatephc.getFollowdate());
				registrationPhc.setNext_followup_type(updatephc.getNext_followup_type());
				
				if(updatephc.getLead_status().equals("activated"))
				{
				   registrationPhc.setNameofbusiness(addinfo[0]==null?"":addinfo[0]);
				   registrationPhc.setPanno(addinfo[1]==null?"":addinfo[1]);
				   registrationPhc.setLocation(addinfo[2]==null?"":addinfo[2]);
				   registrationPhc.setPackages(addinfo[3]==null?"":addinfo[3]);
				   registrationPhc.setIdproof(addinfo[4]==null?"":addinfo[4]);
				   registrationPhc.setPhcid(addinfo[10]==null?"":addinfo[10]);
				   registrationPhc.setCloserremark(updatephc.getCloserremark());
				   registrationPhc.setNext_followup_date(updatephc.getFollowdate());
				   registrationPhc.setNext_followup_type(updatephc.getNext_followup_type());
				}				
						
				phcDAO.updatePhc(registrationPhc);
			}		
		}
		
		
		@Override
		public List<Activity> viewActivityList(String startdate, String enddate) {
			return phcDAO.viewActivityList(startdate,enddate);
		}
		
		
		@Override
		public void addPhcActivity(Activity addactivity,String userName,String location){			
			logger.info("addphcactivity  : ");		
			Date date = new Date();
			Timestamp sqlLdate = new Timestamp(date.getTime());
			String actid = UtilityClass.createActivityId(addactivity.getActivity_name(),addactivity.getActivitytype(),addactivity.getActivity_date());
			String dateStr = addactivity.getActivity_date().toString();
			DateFormat formatter = new SimpleDateFormat("E MMM dd HH:mm:ss Z yyyy");
			SimpleDateFormat sTo =  new SimpleDateFormat("dd/MM/yyyy HH:mm");
			Date date1 = null;
			try {
				date1 = (Date)formatter.parse(dateStr);
			} catch (ParseException e) {
				e.printStackTrace();
			}
			Calendar cal = Calendar.getInstance();  
			cal.setTime(date1);
			String selectedDate = (""+cal.get(Calendar.DATE)).length() == 1 ? "0"+ cal.get(Calendar.DATE) : ""+cal.get(Calendar.DATE);
			String selectdMonth = cal.get(Calendar.MONTH) + 1+"";
			String fMonth = (String) (selectdMonth.length() == 1 ? "0"+selectdMonth : selectdMonth);
			String selectedYear = ""+cal.get(Calendar.YEAR);
			String amPm ="AM";
			if(Integer.parseInt((""+addactivity.getActivity_time()).substring(0, 2)) >= 12){
				amPm = "PM";
			}
			String formatedDate = selectedDate + "/" + fMonth +"/"+ selectedYear;
		
			try {
				addactivity.setActivity_date(sTo.parse(formatedDate.trim() + " " +addactivity.getActivity_time().trim()));
			} catch (ParseException e) {
				e.printStackTrace();
			}
			
			addactivity.setCreation_datetime(sqlLdate);
			addactivity.setCreated_by(userName);
			addactivity.setAssignedTo(userName);
			addactivity.setModifiedDate(new Date());
			addactivity.setActivityid(actid);
			addactivity.setGroup_location(location);
			

		 	phcDAO.addPhcActivity(addactivity);			
		}
		
		
		@Override
		public List getActivityByType(String activitytype, String userName) {
			return phcDAO.getActivityByType(activitytype, userName);			
		}

		@Override
		public String listFeedbacksofLead(Integer id) {

			 PhcLead phclead=phcDAO.getPhcLead(id);
			 String leadfollowups="";
			 if((phclead!=null))
			 {
				 Set<PHCLeadsFollowups> folls=phclead.getPhcLeadFollowups();
				 Gson gson=new GsonBuilder().setExclusionStrategies(new ExclusionStrategy(){
				 public boolean shouldSkipField(FieldAttributes field){
				
				 return field.getName().equals("phclead");
				
				 }
				 public boolean shouldSkipClass(Class<?> arg0){
				
				 return false;
				
				 }
				
				 }).create();
				 
				 leadfollowups=gson.toJson(folls); 
			 }
			    
			    return leadfollowups;	 
		}
		
		@Override
		public List<PhcLead> fetchPHCleads(String startdate, String enddate, String status,String username)
		{				
		    Date startDateObject = UtilityClass.parseStringToDate(startdate, null); 
		    Date endDateObject = UtilityClass.parseStringToDate(enddate, null); 
		    endDateObject = UtilityClass.addDaysToDate(endDateObject, 1); 

			logger.info("UserName : " + username + "");
						
			return phcDAO.fetchPHCleads(startDateObject,endDateObject,status,username);
		}
		
		@Override
		public boolean addPHCLead(PhcLead phclead,Map<String, String> allRequestParams,String location,Integer empid)
		{
			 logger.info("Add PHc Lead :"); 		 
		 
			 phclead.setCreationDate(new Date());
			 
			 PHCLeadsFollowups followup=new PHCLeadsFollowups();		
			 followup.setComments("Lead registered for activity "+ phclead.getActivityId() +" On "+phclead.getCreationDate());
			 followup.setCreatedBy(phclead.getCreatedBy());
			 followup.setCreationDate(phclead.getCreationDate());
			 followup.setFollowupType("first"); 
			 followup.setLeadstatus("open");
			 followup.setActivityId(phclead.getActivityId());;
			 followup.setActivityType(phclead.getActivityType());
			 followup.setGroup_location(phclead.getGroupLocation());
			 
	       SimpleDateFormat dateFolFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm");
	       String datetimeappend = allRequestParams.get("followupDate")+" "+ allRequestParams.get("followupTime");  
	       Date convDate = UtilityClass.parseStringToDate(datetimeappend, dateFolFormat);
	       followup.setFollowupDate(convDate);
	       
	       String attendDatetime = allRequestParams.get("followupDate")+" "+ allRequestParams.get("followupTime");  
	       Date attendConvDate = UtilityClass.parseStringToDate(attendDatetime, dateFolFormat);
	       followup.setAttendedDATETIME(attendConvDate);
			
			 followup.setPhclead(phclead);
			 
			 Set<PHCLeadsFollowups> followups=new HashSet<PHCLeadsFollowups>();
			 followups.add(followup);
			 phclead.setPackagetaken("-");
			 phclead.setPackageamount(0);
			 phclead.setModifieddate(new Date());
			 phclead.setPhcLeadFollowups(followups);;
			 phclead.setNooffolowups(1);
			 phclead.setUpdatedBy(phclead.getCreatedBy());
			 phclead.setAssignedTo(phclead.getCreatedBy());
			 phclead.setCurrentleadstatus( followup.getLeadstatus());
			 phclead.setGroupLocation(location);	
			 phclead.setEmployeeId(empid);
			 phclead.setNext_followup_date(followup.getFollowupDate());
			 phclead.setNext_followup_type(followup.getFollowupType());
			return phcDAO.addPHCLead(phclead);
		}
		@Override
		public void addLeadFeed(PHCLeadsFollowups followup,Map<String,String> allRequestParams,String location,Integer empid)
		{			
			logger.info("Updating  PHc feedback :"); 	
			java.util.Date date= new java.util.Date();		 
	
		    followup.setCreationDate(date);			
			logger.info("update Lead feedback object value :"+followup);		
			
			String fdate = allRequestParams.get("FollowupDate");
			String folltime = followup.getFdatetime();
			String attenddate= followup.getAttendedDate();
			String attendtime = followup.getAttendedTime();
			SimpleDateFormat dateFolFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm");
			String datetimeappend = fdate+" "+folltime;			
			String datetimeconcat = attenddate+" "+attendtime;		
			
			Date convDate = UtilityClass.parseStringToDate(datetimeappend, dateFolFormat);
			Date convDatetime = UtilityClass.parseStringToDate(datetimeconcat, dateFolFormat);
			followup.setFollowupDate(convDate);
			followup.setAttendedDATETIME(convDatetime);
						
			String packagename=allRequestParams.get("packagename");
			Integer price=0;
			if(packagename !=null && !packagename.isEmpty())
			{			
				if(packagename.equals("indus_essentia"))
					price=3980;			
				else if(packagename.equals("indus_superia"))
					price=7676;
				else if(packagename.equals("indus_optima"))	
					price=16950;
				else if(packagename.equals("starcouple"))	
					price=22999;
				else if(packagename.equals("diamondcouple"))	
					price=30999;
				else if(packagename.equals("familypackage"))	
					price=37999;
				else if(packagename.equals("youngcouple"))	
					price=11099;
				else if(packagename.equals("indus_prima"))	
					price=0;
				else if(packagename.equals("DC_Prima"))	
					price=0;
				else if(packagename.equals("DC_Optima"))	
					price=8450;
				else if(packagename.equals("DC_Superia"))	
					price=0;
				else if(packagename.equals("DC_Essentia"))	
					price=2000;	
			}		
			
			 PhcLead phclead=phcDAO.getPhcLead(Integer.parseInt(allRequestParams.get("leadId")));	
			
			 if((phclead!=null))
			 {
				 Set<PHCLeadsFollowups> followuplist=phclead.getPhcLeadFollowups();
				
				 followuplist.add(followup);
				 phclead.setNooffolowups(phclead.getNooffolowups()+1);
				 phclead.setCurrentleadstatus( followup.getLeadstatus());
				 phclead.setModifieddate(date);
				 phclead.setUpdatedBy(followup.getCreatedBy());
				 phclead.setLead_name(allRequestParams.get("lead_name"));
				 phclead.setEmail(allRequestParams.get("email"));
				 phclead.setMobile(allRequestParams.get("mobile"));
				 phclead.setGroupLocation(location);
				 phclead.setEmployeeId(empid);
				 phclead.setMember_id(allRequestParams.get("member_id"));
				 phclead.setComments(followup.getComments());
				 phclead.setNext_followup_date(followup.getFollowupDate());
				 phclead.setNext_followup_type(followup.getFollowupType());
				 if(followup.getLeadstatus().equals("converted"))
				 {				
				 phclead.setStatus("PROCESSING");
				 phclead.setPackagetaken(allRequestParams.get("packagename"));
				 phclead.setPackageamount(price);
				 phclead.setComments(followup.getComments());
				 phclead.setNext_followup_date(followup.getFollowupDate());
				 phclead.setNext_followup_type(followup.getFollowupType());
			     }
				 followup.setPhclead(phclead);
			    phcDAO.addLeadFeed(phclead);	
		      
			  }
		}


		@Override
		public List<PhcFollowupsMaster> listFollowupStatus() {
			return phcDAO.listFollowupStatus();
		}


		@Override
		public List<String> phcgrouplocationsMaster() {
			return phcDAO.phcgrouplocationsMaster();
		}


		@Override
		public List<String> listPhcSalesTypeMaster() {
			return phcDAO.listPhcSalesTypeMaster();
		}


		@Override
		public List<String> listIHPProductMaster() {
			return phcDAO.listIHPProductMaster();
		}


		@Override
		public List<String> phcactivitymaster() {
			return phcDAO.phcactivitymaster();
		}
		
		@Override
		public List<Object> getAllactivatedPHC()
		{
			return phcDAO.getAllactivatedPHC();
		}


		@Override
		public List checkActivityStatus(String activityid) {
			return phcDAO.checkActivityStatus(activityid);
		}
		
		@Override
		public List<PhcLead> PhcUserDetails(Integer id) {
			return phcDAO.PhcUserDetails(id);
		}
		
		@Override
		public Integer getPhcStatusCount(Integer id) {
			return phcDAO.getPhcStatusCount(id);
		}
		
		@Override
		public String groupLocationName(String userName) {
			return phcDAO.groupLocationName(userName);
		}
		
		@Override
		public String findCurrentUserChild(String userName) {
			return phcDAO.findCurrentUserChild(userName);
		}


		@Override
		public List<PhcLead> getphcLeads(String startdate, String enddate, String usersList) {
			return phcDAO.getphcLeads(startdate,enddate,usersList);
		}


		@Override
		public List<PhcLead> getLeads(String startdate, String enddate, String usersList) {
			return phcDAO.getLeads(startdate,enddate,usersList);
		}
		
		@Override
		public RegistrationPhc listUserData(String fname, String lname, String phno) {
			
			RegistrationPhc registrationPhc = phcDAO.getlistUserData(fname, lname, phno);
			
			return registrationPhc;
		}
		
		@Override
		public PhcLead listPhcLeadData(String leadName, String mobile) {
			return phcDAO.getPhcLeadData(leadName,mobile);
		}


		@Override
		public Integer getEmployeeId(String updatedBy) {
			return phcDAO.getEmployeeId(updatedBy);
		}


		@Override
		public List<PhcLead> GetphcRecipetDateReciptNo(String memid) {
			return phcDAO.GetphcRecipetDateReciptNo(memid);
		}

		@Override
		public Integer getFollowupCount(Integer id, String followuptype ) {
			return phcDAO.getFollowupCount(id,followuptype );
		}


		@Override
		public List<String> listPhcName() {
			return phcDAO.listPhcName();
		}


		@Override
		public List<PhcLead> getReportLeads(String startDate, String endDate,
				String phcName) {
			return phcDAO.getReportLeads(startDate,endDate,phcName);
		}


		@Override
		public String[] checkLeadphcStatus(Integer id) {
			return phcDAO.getphcdata(id);
		}


		@Override
		public String getMemberIdd(String receiptNo) {
			return phcDAO.getMemberIdd(receiptNo);
		}

}
