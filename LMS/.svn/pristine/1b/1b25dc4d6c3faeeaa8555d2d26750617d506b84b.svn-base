package com.indus.source.controller;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.MalformedURLException;
import java.security.Principal;
import java.sql.Clob;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import jcifs.smb.NtlmPasswordAuthentication;
import jcifs.smb.SmbFile;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.text.WordUtils;
import org.apache.log4j.Logger;
import org.hibernate.Hibernate;
import org.hibernate.Query;
import org.hibernate.ScrollableResults;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.context.ApplicationContext;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.reflect.TypeToken;
import com.indus.constant.UtilityClass;
import com.indus.phc.process.PHCActivityMaster;
import com.indus.phc.process.PhcFollowupsMaster;
import com.indus.phc.process.PhcGroupLocations;
import com.indus.security.CRMUser;
import com.indus.source.beans.FileUploadBean;
import com.indus.source.beans.Test_HdfcviewBean;
import com.indus.source.export.ExportData;
import com.indus.source.form.BilldeskEMI;
import com.indus.source.form.CorporateProducts;
import com.indus.source.form.FollowupTypeMaster;
import com.indus.source.form.GeneHealthCurationcDataPojo;
import com.indus.source.form.GeneNutriPanelStaticDataPojo;
import com.indus.source.form.GeneReportDataPojo;
import com.indus.source.form.GeneHealthPanelStaticDataPojo;
import com.indus.source.form.GeneNutriCurationcDataPojo;
import com.indus.source.form.IHP_OFFER_MAILER;
import com.indus.source.form.IhpCity;
import com.indus.source.form.IhpEnquiryType;
import com.indus.source.form.IhpFollowup;
import com.indus.source.form.IhpHolidays;
import com.indus.source.form.IhpInvalidReason;
import com.indus.source.form.IhpMtCostProcedure;
import com.indus.source.form.IhpS;
import com.indus.source.form.JoiningType;
import com.indus.source.form.LeadPriorityPojo;
import com.indus.source.form.MEDNAwiseSumaryReportPojo;
import com.indus.source.form.MetaTag;
import com.indus.source.form.Mvt_Cost;
import com.indus.source.form.Mvt_Doctor;
import com.indus.source.form.Mvt_Hospital;
import com.indus.source.form.NewsForMarcom;
import com.indus.source.form.ProcessLead;
import com.indus.source.form.ProductEventPromo;
import com.indus.source.form.PromocodeDetails;
import com.indus.source.form.PromocodeEvents;
import com.indus.source.form.Relation;
import com.indus.source.form.SourcTh;
import com.indus.source.form.Source;
import com.indus.source.form.GeneReportDataPojoComparatoer;
import com.indus.source.form.StatusEnquiry;
import com.indus.source.form.SubStatus;
import com.indus.source.form.TEMPLATE_MAILER;
import com.indus.source.form.TVT;
import com.indus.source.form.Test_hdfc;
import com.indus.source.model.LMSReport;
import com.indus.source.model.LeadDetailsOnRecoedId;
import com.indus.source.process.AllFeedback;
import com.indus.source.process.AllLead;
import com.indus.source.process.ClobAllLead;
import com.indus.source.process.Leadprocess;
import com.indus.source.process.TRFeedback;
import com.indus.source.service.AccountService;
import com.indus.source.service.CorporateService;
import com.indus.source.service.CustomSessionRegistry;
import com.indus.source.service.GraphHistoryService;
import com.indus.source.service.HIMSService;
import com.indus.source.service.HistorySourceService;
import com.indus.source.service.MIDCreationService;
import com.indus.source.service.MasterService;
import com.indus.source.service.Phcservices;
import com.indus.source.service.SourceService;
import com.indus.source.utils.ImportExcelData;
import com.indus.source.utils.ImportHIMSIHPExcelData;
import com.indus.source.utils.ImportMVTExcelData;
import com.indus.source.utils.PopupTracker;
import com.indus.user.dao.UserDao;
import com.indus.user.model.Department;
import com.indus.user.model.Designation;
import com.indus.user.model.ProductMaster;
import com.indus.user.model.RegisterEmployee;
import com.indus.user.model.URLGroupHome;
import com.indus.user.model.UrlGroup;
import com.indus.user.model.User;
import com.indus.user.model.UserGrpUrlsMapping;
import com.indus.user.model.UserProcessGroup;
import com.indus.user.service.RegisterServies;
import com.indus.source.form.IhpAutomationMobileNo;
@Controller
public class SourceController {
	@Autowired
	private SessionFactory sessionFactory;
	@Autowired
	private SourceService contactService;
	@Autowired
	private MasterService masterService;
	@Autowired
	private RegisterServies registerServies;
	@Autowired
	private HistorySourceService historySourceService;
	@Autowired
	private GraphHistoryService graphHistoryService;
	@Autowired
	private MIDCreationService midService;
	@Autowired
	private ApplicationContext applicationContext;
	@Autowired
	private UserDao userDao;
	@Autowired
	private CustomSessionRegistry customSessionRegistry;
	@Autowired
	private AccountService accountService;
	@Autowired
	private Phcservices phcservices;
    @Autowired
    private CorporateService corporateService;
    @Autowired
	private HIMSService HIMSService;
	static final Logger logger = Logger.getLogger("SourceController.class");

	@PreAuthorize("isFullyAuthenticated()")
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping(value = { "/getData", "/getDataByFollowUp" }, method = RequestMethod.GET)
	@ResponseBody
	public String listContacts(
			@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate,
			@RequestParam("status") String status,
			@RequestParam("caller_name") String callerName,
			@RequestParam("lead_status") String leadStatus,
			@RequestParam("sources") String source,
			@RequestParam("listsustatus") String subStatus,
			@RequestParam(value = "timesearchparam", required = false) String time,
			HttpServletRequest request) {
		logger.info("callerName : " + callerName);
		logger.info("leadStatus : " + leadStatus);
		logger.info("source : " + source);
		logger.info("sub status : " + subStatus);
		logger.info(status);
		logger.info("get end date :" + enddate);
		List<AllLead> alldata = new ArrayList<AllLead>();
		String path = request.getServletPath();
		logger.info("status : " + status);
		logger.info(" startdate : " + startdate);
		logger.info(" enddate : " + startdate);
		String report = "CreationTimeReport" ;
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String Dept = user.getDepartment();
		if (status == null || status.trim().isEmpty()) {
			logger.info("Inside If");
			if (path.contains("getDataByFollowUp")) {
				logger.info("getDataByFollowUp");
				report = "FollowUpReport";
				alldata = contactService.listByFollowUpDate(startdate, enddate, callerName, leadStatus, source, subStatus, time,Dept);
				List<AllFeedback> getCorporateLeadStatus = contactService.getCorporateLeadStatus(startdate, enddate,report);
				for (AllFeedback Feedback : getCorporateLeadStatus) {
					for (AllLead Leaddata : alldata) {
	   				  if((Leaddata.getRecord_id()) == (Feedback.getRecordid())){
	   					Leaddata.setOpenclosed("Closed- Lost");
	   					break;
	   				  }		
	   				}
				}
			} else {
				logger.info("listAllLead");
				List<AllFeedback> getCorporateLeadStatus = contactService.getCorporateLeadStatus(startdate, enddate,report);
				alldata = contactService.listAllLead(startdate, enddate, callerName, leadStatus, source, subStatus,Dept);
				report = "CreationTimeReport";
				for (AllFeedback Feedback : getCorporateLeadStatus) {
					for (AllLead Leaddata : alldata) {
	   				  if((Leaddata.getRecord_id()) == (Feedback.getRecordid())){
	   					Leaddata.setOpenclosed("Closed- Lost");
	   						break;
	   				  }		
	   				}
				}
			}
		} else if (status.equals("pending")) {
			alldata = (ArrayList) contactService.listPending(startdate, enddate);
		} else if (status.equals("followup")) {
			alldata = contactService.listProccessing(startdate, enddate);
		}
		String aaData = UtilityClass.convertorJson(alldata);
		return aaData;
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/getlistEditLead" }, method = RequestMethod.GET)
	@ResponseBody
	public String listEditLead(@RequestParam("email") String emailid,
			@RequestParam("mobno") String mobileno,
			@RequestParam("recordId") String recordId) {
		String clientname = "NA";
		if ((emailid == null || emailid.trim().isEmpty()) && (mobileno == null || mobileno.trim().isEmpty()) && (recordId == null || recordId.trim().isEmpty())) {
			return "";
		}
		List<ClobAllLead> aaData = historySourceService.getHistory(emailid, mobileno, recordId,clientname);
		for (ClobAllLead clobAllLead : aaData) {
			int record_id = clobAllLead.getRecord_id();
			List<AllFeedback> LeadStatus = contactService.getLeadStatus(record_id);
		for (AllFeedback allFeedback : LeadStatus) {
			if("Closed- Lost".equalsIgnoreCase(allFeedback.getEnquiryStatus())){
				clobAllLead.setOpenclosed("Closed- Lost");
			}
		}
		}
		String historyString = UtilityClass.convertorJson(aaData);
		return historyString;
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/isUserExstingORNew" }, method = RequestMethod.GET)
	@ResponseBody
	public String isUserExstingORNew(@RequestParam(value = "mobileNo", required = false) String mobileNo,
			@RequestParam("leadDate") String leadDate, HttpServletRequest request) {
		String date = null;
		 SimpleDateFormat ft = new SimpleDateFormat("MMM dd, yyyy hh:mm:ss a", Locale.US);
		 java.util.Date t;
		try {
			t = ft.parse(leadDate);
			 ft.applyPattern("dd-MM-yyyy");
			 date = ft.format(t);
		} catch (ParseException e) {
			e.printStackTrace();
		}	
		List<String> flag =  contactService.isUserExstingORNew(mobileNo,date);
		String status = UtilityClass.convertorJson(flag);
		return status;
	}
    @PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/getcorporateAdmin" }, method = RequestMethod.GET)
	@ResponseBody
	public String getcorporateAdmin(HttpServletRequest request) {
		  String corporateAdmin =  corporateService.getcorporateuser();
		  String corporAdmin = UtilityClass.convertorJson(corporateAdmin);
         return corporAdmin;
	}
    @PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/getuaecorporateAdmin" }, method = RequestMethod.GET)
	@ResponseBody
	public String getuaecorporateAdmin(HttpServletRequest request) {
		  String corporateAdmin =  corporateService.getuaecorporateAdmin();
		  String corporAdmin = UtilityClass.convertorJson(corporateAdmin);
         return corporAdmin;
	}
    @PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/getempanelmentAdmin" }, method = RequestMethod.GET)
	@ResponseBody
	public String getempanelmentAdmin(HttpServletRequest request) {
		  String empanelmentAdmin =  corporateService.getempanelmentuser();
		  String corporAdmin = UtilityClass.convertorJson(empanelmentAdmin);
         return corporAdmin;
	}
    @RequestMapping(value = "/add", method = RequestMethod.GET)
	@ResponseBody
	public void addContact(@RequestParam(value="flag",required=false) String flag,
	      @ModelAttribute("processlead") ProcessLead processlead, BindingResult result) 
	{
		 try {
		logger.info("Lead date : " + processlead.getLdate());
		if (processlead.getGender() == null || processlead.getGender().equalsIgnoreCase("-")) 
		{
            processlead.setGender("");
        }
        if ("0".equals(processlead.getAge())) 
        {
            processlead.setAge("");
        }
        CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        AllLead allLead = new AllLead();
        Leadprocess leadproc = new Leadprocess();
        AllFeedback allFeedback = new AllFeedback();
        Timestamp sqlProdate = new Timestamp(new Date().getTime());
		Clob clob = Hibernate.createClob(processlead.getClrname());
		
	
		allFeedback.setSourth(processlead.getListSourth());
		allFeedback.setArea(processlead.getAreaname());
		allFeedback.setPincode(processlead.getPincode());
		allFeedback.setCloserremark(clob);
		allFeedback.setStatus(processlead.getStatus());
		allFeedback.setSubstatus(processlead.getListsustatus());
		allFeedback.setValidinvalid(processlead.getValidinvalid());
		allFeedback.setOpenclosed(processlead.getOpenclose());
		allFeedback.setCurrentdate(sqlProdate);
		allFeedback.setUpdatedBy(processlead.getCallerlist());
		allFeedback.setValidinreason(processlead.getValidinreason());
		allFeedback.setPkg_pitched(processlead.getPkg_pitched());
		allFeedback.setS_100_ML(processlead.getS_100_ML());
		allFeedback.setS_200_ML(processlead.getS_200_ML());
		allFeedback.setS_500_ML(processlead.getS_500_ML());
		allFeedback.setS_1_LTS(processlead.getS_1_LTS());
		allFeedback.setS_5_LTS(processlead.getS_5_LTS());
		allFeedback.setS_10_LTS(processlead.getS_10_LTS());
		allFeedback.setTotal_box_qty(processlead.getS_100_ML()+processlead.getS_200_ML()+processlead.getS_500_ML()+processlead.getS_1_LTS()+processlead.getS_5_LTS()+processlead.getS_10_LTS());
		allFeedback.setRateCust(processlead.getRateCust());
		allFeedback.setCovid_19_result(processlead.getCovid_19_result());
		if(!("Assign To Corporate Sales".equalsIgnoreCase(processlead.getListsustatus()))&&!("Assign To Marketing".equalsIgnoreCase(processlead.getListsustatus())) && !("Assign To Empanelment".equalsIgnoreCase(processlead.getListsustatus())) && !("Assign To Insurance".equalsIgnoreCase(processlead.getListsustatus())) && !("Assign To UaeCorporate".equalsIgnoreCase(processlead.getListsustatus())))
	    {
		   allLead.setPkg_pitched_status(processlead.getPkg_pitched_status());
		   if("Yes".equalsIgnoreCase(processlead.getPkg_pitched_status()))
		   {
			 allLead.setPkg_pitched_count(processlead.getPkg_pitched_count());
		   } 
	    }
		allFeedback.setDepartment(user.getDepartment());
		allFeedback.setCreationdate(new Timestamp(new Date().getTime()));
		String folldate = processlead.getFdatename();
		String folltime = processlead.getFdatetime();
		// -------Format followUp date ----------------
		DateFormat dateFolFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date date = null;
		Timestamp sqlfolodate = null;
		if (folldate != null && !folldate.isEmpty()) {
			try {
				date = dateFolFormat.parse(folldate + " " + folltime.trim());
			} catch (ParseException e) {
				e.printStackTrace();
			}
			sqlfolodate = new Timestamp(date.getTime());
		}
		// -------Format followUp date -----------------
		if (!processlead.getOpenclose().trim().equalsIgnoreCase("close")) {
			allFeedback.setFollowdate(sqlfolodate);
		}
		String lvaliddate = processlead.getLdate();
		date = null;
		try 
		{
			date = dateFormat.parse(lvaliddate);
		} 
		catch (ParseException e)
		{
			e.printStackTrace();
		}
		Timestamp sqlLdate = new Timestamp(date.getTime());
		Timestamp sqlAsdate = new Timestamp(new Date().getTime());
		logger.info("hello mobile : " + processlead.getContact() + " Email : " + processlead.getEmail() + " : " + processlead.getCity());
		allLead.setLdate(sqlLdate);
		allLead.setAssigndate(sqlAsdate);
		allLead.setSource(processlead.getSource());
		allLead.setClientname(processlead.getClname());
		allLead.setMember_id(processlead.getMember_id());//member id added newly for RE create lead
		allLead.setContno(processlead.getContact().trim());
		allLead.setCallername(processlead.getCallerlist());
		allLead.setCity(processlead.getCity());
		allLead.setPincode(processlead.getPincode());
		allLead.setEmail(processlead.getEmail());
		allLead.setQuery(processlead.getQuery());
		allLead.setDistruby(processlead.getDislistemp());
		allLead.setSourth(processlead.getListSourth());
		allLead.setStatus(processlead.getStatus());
		allLead.setSubstatus(processlead.getListsustatus());
		clob = Hibernate.createClob(processlead.getClrname());
		allLead.setCloserremark(clob);
		allLead.setFollowdate(sqlfolodate);
		allLead.setOpenclosed(processlead.getOpenclose());
		allLead.setValidinvalid(processlead.getValidinvalid());
		allLead.setAlternateno(processlead.getAlternateno());
		allLead.setGender(processlead.getGender());
		allLead.setAge(processlead.getAge());
	
	    allLead.setPkg_pitched(processlead.getPkg_pitched());
		allLead.setS_100_ML(processlead.getS_100_ML());
		allLead.setS_200_ML(processlead.getS_200_ML());
		allLead.setS_500_ML(processlead.getS_500_ML());
		allLead.setS_1_LTS(processlead.getS_1_LTS());
		allLead.setS_5_LTS(processlead.getS_5_LTS());
		allLead.setS_10_LTS(processlead.getS_10_LTS());
		allLead.setTotal_box_qty(processlead.getS_100_ML()+processlead.getS_200_ML()+processlead.getS_500_ML()+processlead.getS_1_LTS()+processlead.getS_5_LTS()+processlead.getS_10_LTS());
	    allLead.setLeadpriority(processlead.getLeadpriority());
	    allLead.setUpdatedBy_list(processlead.getCallerlist());
	    allLead.setRateCust(processlead.getRateCust());
	    allLead.setCorporate_email(processlead.getCorporate_email());
	    allLead.setCovid_19_result(processlead.getCovid_19_result());
	    allFeedback.setUpdatedBy_list(allLead.getUpdatedBy_list());
	    allFeedback.setCompanyname(processlead.getCompanyname());
	    allFeedback.setCorporate_email(processlead.getCorporate_email());
	    
	   leadproc.setLeadtype(getLeadtype(processlead.getPageName())
	            + processlead.getListSourth());
	   
	    String substatus = processlead.getListsustatus();
	 
		String Mailsubtype=processlead.getMail_sub_type();
		String subMailType=substatus.trim()+'|'+Mailsubtype;
		if((Mailsubtype!= "") && (Mailsubtype.length() > 0)&&(!Mailsubtype.isEmpty())) {
			Boolean mailsent=UtilityClass.callToSendEmail("TemplateMail",null,processlead.getEmail(),"www.indushealthplus.com","TEMPLATE_MAIL",subMailType);		
			if(mailsent) {
			   logger.info("TemplateMail sent successfully to the User " + processlead.getEmail());	  
			} else {
			   logger.info("TemplateMail not sent successfully to the User " + processlead.getEmail());
			}
		}
      if("Assign To Corporate Sales".equalsIgnoreCase(processlead.getListsustatus())  || "Assign To Empanelment".equalsIgnoreCase(processlead.getListsustatus()) || "Assign To Insurance".equalsIgnoreCase(processlead.getListsustatus()) || "Assign To UaeCorporate".equalsIgnoreCase(processlead.getListsustatus()) || "MVT".equalsIgnoreCase(processlead.getListsustatus()))
      {
          allLead.setAssignto(corporateService.getcorporateuser());
          allLead.setCompanyname(processlead.getCompanyname());
          allFeedback.setCorporate_email(processlead.getCorporate_email());
          allLead.setEmpno(processlead.getEmpno());
          allLead.setDesignation(processlead.getDesignation());
          allLead.setNo_of_followups(1);
          leadproc.setLeadtype(getLeadtype("QuickLeads")
                + processlead.getListSourth());
      }
      else if( "Assign To Marketing".equalsIgnoreCase(processlead.getListsustatus()))
      {
          allLead.setAssignto(corporateService.getMarketinguser());
          allLead.setCompanyname(processlead.getCompanyname());
          allFeedback.setCorporate_email(processlead.getCorporate_email());
          allLead.setEmpno(processlead.getEmpno());
          allLead.setDesignation(processlead.getDesignation());
          allLead.setNo_of_followups(1);
          leadproc.setLeadtype(getLeadtype("QuickLeads")
                + processlead.getListSourth());
      }
      
		leadproc.setQue_id(processlead.getId());
		leadproc.setProccesdate(sqlProdate);
		leadproc.setStatus(processlead.getStatus());
		Integer CountOfStatusofsaledone=contactService.GetSalesCount(processlead.getId());
		if("Sale done".equalsIgnoreCase(processlead.getValidinreason()) && CountOfStatusofsaledone == 0)
		{
		allLead.setSale_done_amount(processlead.getSale_done_amount());
		} 
		leadproc.setAllLead(allLead);
		allFeedback.setAllLead(allLead);

			if (("Assign To Corporate Sales".equalsIgnoreCase(processlead.getListsustatus())
					|| "Assign To Empanelment".equalsIgnoreCase(processlead.getListsustatus())
					|| "Assign To Insurance".equalsIgnoreCase(processlead.getListsustatus())
					|| "Assign To UaeCorporate".equalsIgnoreCase(processlead.getListsustatus())
					|| "MVT".equalsIgnoreCase(processlead.getListsustatus())) && "createlead".equalsIgnoreCase(flag)) {
				corporateService.addCorporateContact(allFeedback, leadproc);
				/*if (("Assign To  Corporate Sales".equalsIgnoreCase(processlead.getListsustatus()))) {
					String emailto = processlead.getEmail();
					String userInfo = processlead.getClname() + '|' + processlead.getCompanyname() + '|'
							+ processlead.getDesignation();
					if (emailto != null && !emailto.isEmpty()) {
						Boolean mail = UtilityClass.callToSendEmail("CorporateIntroductionMail",
								processlead.getClname(), emailto, "www.indushealthplus.com",
								"CORPORATE_INTRODUCTION_MAIL", userInfo);
						if (mail) {
							logger.info("CorporateIntroductionMail sent successfully.");
						} else {
							logger.info("CorporateIntroductionMail not sent successfully.");
						}
					}
				}*/
				return;

			} else if ("Assign To Marketing".equalsIgnoreCase(processlead.getListsustatus()) && "createlead".equalsIgnoreCase(flag)) {
				corporateService.addMarketingContact(allFeedback, leadproc);
				/*if (("Assign To  Corporate Sales".equalsIgnoreCase(processlead.getListsustatus()))) {
					String emailto = processlead.getEmail();
					String userInfo = processlead.getClname() + '|' + processlead.getCompanyname() + '|'
							+ processlead.getDesignation();
					if (emailto != null && !emailto.isEmpty()) {
						Boolean mail = UtilityClass.callToSendEmail("CorporateIntroductionMail",
								processlead.getClname(), emailto, "www.indushealthplus.com",
								"CORPORATE_INTRODUCTION_MAIL", userInfo);
						if (mail) {
							logger.info("CorporateIntroductionMail sent successfully.");
						} else {
							logger.info("CorporateIntroductionMail not sent successfully.");
						}
					}
				}*/
				return;
			}
			contactService.addContact(allFeedback, leadproc);
			if ("Assign To Marketing".equalsIgnoreCase(processlead.getListsustatus())) {
		        corporateService.updateInquirytype(processlead.getId(), processlead.getCompanyname(),
		                processlead.getEmpno(), "MARKETING", processlead.getCorporate_email());
		    }
		     else if ("Assign To Corporate Sales".equalsIgnoreCase(processlead.getListsustatus())) {
			        corporateService.updateInquirytype(processlead.getId(), processlead.getCompanyname(),
			                processlead.getEmpno(), "CORPORATE", processlead.getCorporate_email());
			    }

			PopupTracker tracker = (PopupTracker) applicationContext.getBean("popuptracker");
			tracker.getTrackedLeads().remove(processlead.getId());
		 }

	 catch (Exception e) 
	 {
		 logger.error("An error occurred: " + e.getMessage(), e);
		 // Handle the error or provide a meaningful response
	  }
	}
	@RequestMapping(value = "/Edit", method = RequestMethod.GET)
	@ResponseBody
	public void EditLead(@ModelAttribute("processlead") ProcessLead processlead, BindingResult result, Principal principal) {
		logger.info("Lead date : " + processlead.getLdate());
		CRMUser user = (CRMUser) SecurityContextHolder.getContext()
	             .getAuthentication().getPrincipal();
		AllFeedback allFeedback = new AllFeedback();
		Timestamp sqlProdate = new Timestamp(new Date().getTime());
		Clob clob = Hibernate.createClob(processlead.getClrname());
		User getcall = contactService.getCallername(principal.getName());
		allFeedback.setRecordid(processlead.getRecord_id());
		allFeedback.setSourth(processlead.getListSourth());
		allFeedback.setArea(processlead.getAreaname());
		allFeedback.setCloserremark(clob);
		allFeedback.setStatus(processlead.getStatus());
		allFeedback.setSubstatus(processlead.getListsustatus());
		allFeedback.setValidinvalid(processlead.getValidinvalid());
		allFeedback.setOpenclosed(processlead.getOpenclose());
		allFeedback.setCurrentdate(sqlProdate);
		allFeedback.setUpdatedBy(getcall.getEmp_firstname());
		allFeedback.setValidinreason(processlead.getValidinreason());
		allFeedback.setDepartment(user.getDepartment());
		String folldate = processlead.getFdatename();
		String folltime = processlead.getFdatetime();
		allFeedback.setCreationdate(new Timestamp(new Date().getTime()));
		// -------Format followUp date ----------------
		DateFormat dateFolFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
		Date date = null;
		Timestamp sqlfolodate = null;
		if (folldate != null && !folldate.isEmpty()) {
			try {
				date = dateFolFormat.parse(folldate + " " + folltime.trim());
			} catch (ParseException e) {
				e.printStackTrace();
			}
			sqlfolodate = new Timestamp(date.getTime());
		}
		// -------Format followUp date -----------------
		if (!processlead.getOpenclose().trim().equalsIgnoreCase("close")) {
			allFeedback.setFollowdate(sqlfolodate);
		}
		Session session = sessionFactory.openSession();
		AllLead allLead = (AllLead) session.load(AllLead.class, processlead.getRecord_id());
		Integer CountOfStatusofsaledone=contactService.GetSalesCount(processlead.getId());
		if (processlead.getValidinreason().equalsIgnoreCase("Sale done") && CountOfStatusofsaledone == 0){
		allLead.setSale_done_amount(processlead.getSale_done_amount());
		}
		allLead.setSource(processlead.getSource());
		allLead.setClientname(processlead.getClname());
		allLead.setContno(processlead.getContact().trim());
		allLead.setCallername(processlead.getCallerlist());
		allLead.setCity(processlead.getCity());
		allLead.setEmail(processlead.getEmail());
		allLead.setQuery(processlead.getQuery());
		allLead.setDistruby(processlead.getDislistemp());
		allLead.setSourth(processlead.getListSourth());
		allLead.setStatus(processlead.getStatus());
		allLead.setSubstatus(processlead.getListsustatus());
		clob = Hibernate.createClob(processlead.getClrname());
		allLead.setCloserremark(clob);
		allLead.setFollowdate(sqlfolodate);
		allLead.setOpenclosed(processlead.getOpenclose());
		allLead.setValidinvalid(processlead.getValidinvalid());
		allLead.setEnable(processlead.getDisableid());
		allLead.setPkg_pitched(processlead.getPkg_pitched());
		allLead.setRateCust(processlead.getRateCust());
		if((processlead.getListsustatus().equals("Assign To Corporate Sales") || processlead.getListsustatus().equals("Assign To Insurance") || processlead.getListsustatus().equals("Assign To UaeCorporate")))
		{
			allLead.setCompanyname(processlead.getCompanyname());
			allLead.setEmpno(processlead.getEmpno());
			allLead.setAssignto(processlead.getAssignto());
			allLead.setCorporate_email(processlead.getCorporate_email());
		} else {
			allLead.setAssignto(null);   
		}
		allFeedback.setAllLead(allLead);
		logger.info("Get Disable id : " + processlead.getDisableid());
		contactService.EditLead(allFeedback);
	    if(processlead.getListsustatus().equals("Assign To Corporate Sales")||processlead.getListsustatus().equals("Assign To UaeCorporate")) {
	    	String leadsatus= processlead.getListsustatus();
	    	  Integer CountOfStatus=contactService.AssignToCorporateSalesCount(processlead.getRecord_id(),leadsatus);
	           if (CountOfStatus == 1) { 
	    		 Boolean mail=UtilityClass.callToSendEmail("Corporate",""+allLead.getRecord_id(),"email","www.indushealthplus.com","CORPORATE_INQUIRY",null);		
					if(mail) { 
					   	 logger.info("CorporateMail sent successfully for " + allLead.getRecord_id());
					 } else {
					   		    logger.info("CorporateMail not sent successfully for " + allLead.getRecord_id());
					     }
	         }else{
	   		         logger.info("Already send mail");
	   			   }
		}
		session.close();
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/delete/{contactId}")
	public String deleteContact(@PathVariable("contactId") Integer contactId) {
		contactService.removeContact(contactId);
		return "redirect:/index";
	}
	public String getLeadtype(String pagename) {
		if (pagename.equals("QuickLeads")) {
			return "Online-LF-";
		}
		return "Offline-LF-";
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/masters/getsrcgraphdata")
	@ResponseBody
	public String getsrcgraphdata(@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate,
			@RequestParam("graphfor") String graphfor,
			@RequestParam("city") String cityName) {
		String jsondata = new String();
		jsondata = graphHistoryService.getSourceThroughDataCount(startdate, enddate, graphfor, cityName);
		return jsondata;
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/masters/getTrgraphdata")
	@ResponseBody
	public String getTrgraphdata(
			@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate,
			@RequestParam(value = "status", required = false) String status,
			@RequestParam(value = "payOption", required = false) String payOption,
			@RequestParam(value = "sourceSite", required = false) String sourceSite,
			@RequestParam(value = "salestype", required = false) String salestype,
			@RequestParam(value = "leadtype", required = false) String leadFrom) {
		String jsondata = new String();
		jsondata = graphHistoryService.getTrDataCount(startdate, enddate, status, payOption, sourceSite, salestype, leadFrom);
		return jsondata;
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("masters/getSourceThrough")
	@ResponseBody
	public String getSourceThrough() {
		List<SourcTh> listSourth = masterService.listSourceThroughObjects();
		String aaData = UtilityClass.convertorJson(listSourth);
		return aaData;
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("masters/getDepartments")
	@ResponseBody
	public String getDepartments() 
	{
		List<Department> listDepartments = registerServies.getAllDept();
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(listDepartments);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("masters/getPromocodeEvents")
	@ResponseBody
	public String getPromocodeEvents() 
	{
		List<PromocodeEvents> listPromocodeEvents = masterService.listPromocodeEvents();	
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(listPromocodeEvents);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "masters/importFacebookExcelFile", method = RequestMethod.POST)
	@ResponseBody
	public String importFacebookExcelFile(
			@RequestParam("excelFile") MultipartFile mFile,
			@RequestParam Map map) {
		try {
			List<String> repeteadData = null;
				List<Source> fileContent = ImportHIMSIHPExcelData
						.readFacebookExcelFileContents(mFile.getInputStream());
				repeteadData = HIMSService.saveFacebookExcelData(fileContent);
				if (repeteadData == null || repeteadData.size() == 0)
				{
					return "Records Inserted Sucessfully";
				}
				else if(repeteadData.size() > 0){
					return "Following Contact Number(s) are already exist in Database please check <br>"+ repeteadData;
						
				} else {
					return "Error occured while importing excel, please check excel format";
				}
		} catch (Exception e) {
			e.printStackTrace();
			return "Error occured while importing excel, please check excel format:- "+ e.getMessage();
		}
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("masters/getPromocodeDetails")
	@ResponseBody
	public String getPromocodeDetails() 
	{
		List<PromocodeDetails> listPromocodeDetails = masterService.listPromocodeDetails();
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(listPromocodeDetails);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("masters/getProductMasters")
	@ResponseBody
	public String getProductMasters(Model model) 
	{
		List<com.indus.source.form.ProductMasters> getProductMaster = masterService.getProductMaster();
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(getProductMaster);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("masters/GetLeadPriorityMaster")
	@ResponseBody
	public String GetLeadPriorityMaster(Model model) 
	{
		List<LeadPriorityPojo> ListOfKeywords = masterService.getListOfKeywords();
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ListOfKeywords);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("masters/getProductEventPromo")
	@ResponseBody
	public String getProductEventPromo() 
	{
		List<ProductEventPromo> listProductEventPromo = masterService.listProductEventPromo();		
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(listProductEventPromo);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("security/getUserUrlMaps")
	@ResponseBody
	public String getUserUrlMaps() 
	{
		List<UserGrpUrlsMapping> listSourth = contactService.listUserUrlMaps();		
		String aaData = UtilityClass.convertorJson(listSourth);
		return aaData;
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("security/getHomeUrlMaps")
	@ResponseBody
	public String getHomeUrlMaps() 
	{
		List<URLGroupHome> listSourth = masterService.getHomeUrlMaps();		
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(listSourth);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("masters/getSource")
	@ResponseBody
	public String getSource() {
		List<IhpS> listSource = masterService.listSourceObjects();
		String aaData = UtilityClass.convertorJson(listSource);
		return aaData;
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("security/getUserProcessGroups")
	@ResponseBody
	public String getUserProcessGroups() 
	{
		List<UserProcessGroup> listSource = contactService.listUserProcessGroupObjects();	
		String aaData =UtilityClass.convertorJson(listSource);
		return aaData;
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("masters/getSubStatus")
	@ResponseBody
	public String getSubStatus() {
		List<SubStatus> listSubStatus = masterService.listSubStatusObjects();
		String aaData = UtilityClass.convertorJson(listSubStatus);
		return aaData;
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("masters/getAutoMailer")
	@ResponseBody
	public String getAutoMailer() {
		List<TEMPLATE_MAILER> listAutoMailer = masterService.listAutoMailerObjects();	
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(listAutoMailer);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("masters/getNewsUpdate")
	@ResponseBody
	public String getNewsUpdate() {
		List<NewsForMarcom> newsForMarcom = masterService.listNewsForMarcomObjects();	
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(newsForMarcom);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("masters/getCostMastersUpdate")
	@ResponseBody
	public String getCostMastersUpdate() {
		List<IhpMtCostProcedure> getCostMastersUpdate = masterService.listCostProceduresObjects();	
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(getCostMastersUpdate);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("masters/getMetaTag")
	@ResponseBody
	public String getMetaTag() {
		List<MetaTag> listMetaTag = masterService.listOfMetaTag();
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(listMetaTag);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("masters/getBilldeskEmi")
	@ResponseBody
	public String getBilldeskEmi() {
		List<BilldeskEMI> listBilldeskEmi = masterService.listOfBilldeskEmi();
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(listBilldeskEmi);		
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("masters/getStatusEnquiry")
	@ResponseBody
	public String getStatusEnquiry() {
		List<StatusEnquiry> statusEnquiry = masterService.listOfStatusEnquiry();	
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(statusEnquiry);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "masters/newsUpdateForMarcom",headers = "Accept=image/jpeg, image/jpg, image/png, image/gif,application/pdf,text/html", method = RequestMethod.POST)
	@ResponseBody
	public void newsUpdateForMarcom(@RequestParam("PDF_URL") MultipartFile[] pdfFile,
			@RequestParam("PAGE_IMAGE") MultipartFile[] pageImage,@RequestParam("SLIDER_IMAGE") MultipartFile sliderFile,@RequestParam("SLIDER_THUMB") MultipartFile thumbImage) throws IOException  {
		logger.info("newsForMarcom controller called ");
		String newFolderPath = "C:\\";
		String newFolderName = "TOCMAT6\\webapps\\images\\media";
		String pageImageFolder= "TOCMAT6\\webapps\\images\\news\\publisher";
		String thumbImageFolder= "TOCMAT6\\webapps\\images\\news";
		String sliderImageFolder= "TOCMAT6\\webapps\\images\\news";
		String pageImageFolderName= newFolderPath + pageImageFolder;
		String thumbImageFolderName= newFolderPath + thumbImageFolder;
		String sliderImageFolderName= newFolderPath + sliderImageFolder;
		String spoonFeeding = newFolderPath + newFolderName ;
		File pdffileToSave = new File(spoonFeeding);
		pdffileToSave.mkdirs();
		File PageImagefileToSave = new File(pageImageFolderName);
		PageImagefileToSave.mkdirs();
		File ThumbImagefileToSave = new File(thumbImageFolderName);
		ThumbImagefileToSave.mkdirs();
		File SliderImagefileToSave = new File(sliderImageFolderName);
		SliderImagefileToSave.mkdirs();
		if (pdfFile != null && pdfFile.length > 0) {
            for (MultipartFile pdfile : pdfFile) {
                if (!pdfile.getOriginalFilename().equals("")) {
                    try {
                    	File convFile = new File(pdffileToSave,pdfile.getOriginalFilename());
                	    convFile.createNewFile(); 
                	    FileOutputStream fos = new FileOutputStream(convFile); 
                	    fos.write(pdfile.getBytes());
                	    fos.close(); 
                    } catch (IllegalStateException e) {
                        e.printStackTrace();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
		if (pageImage != null && pageImage.length > 0) {
            for (MultipartFile pimage : pageImage) {
                if (!pimage.getOriginalFilename().equals("")) {
                    try {
                    	File convFile = new File(PageImagefileToSave,pimage.getOriginalFilename());
                	    convFile.createNewFile(); 
                	    FileOutputStream fos = new FileOutputStream(convFile); 
                	    fos.write(pimage.getBytes());
                	    fos.close(); 
                    } catch (IllegalStateException e) {
                        e.printStackTrace();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
		if (thumbImage.getSize() != 0) {
	    File conThumbImageFile = new File(ThumbImagefileToSave,thumbImage.getOriginalFilename());
	    conThumbImageFile.createNewFile(); 
	    FileOutputStream fosThumbImage = new FileOutputStream(conThumbImageFile); 
	    fosThumbImage.write(thumbImage.getBytes());
	    fosThumbImage.close();
		}
		if (sliderFile.getSize() != 0) {
	    File conSliderImageFile = new File(SliderImagefileToSave,sliderFile.getOriginalFilename());
	    conSliderImageFile.createNewFile(); 
	    FileOutputStream fosSliderImage = new FileOutputStream(conSliderImageFile); 
	    fosSliderImage.write(sliderFile.getBytes());
	    fosSliderImage.close();
		}
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("security/getUrlGroups")
	@ResponseBody
	public String getUrlGroups() {
		List<UrlGroup> listSubStatus = contactService.listUrlGroupsObjects();
		String aaData = UtilityClass.convertorJson(listSubStatus);
		return aaData;		
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("masters/getCity")
	@ResponseBody
	public String getCity() {
		List<IhpCity> listCity = masterService.listCityObjects();
		String aaData = UtilityClass.convertorJson(listCity);
		return aaData;
	}
   @PreAuthorize("isFullyAuthenticated()")
   @RequestMapping("phc/getPhcFollowupsMaster")
   @ResponseBody
   public String getPhcFollowupsMaster() {
      List<PhcFollowupsMaster> listPhcFollowupsMaster = masterService.listPhcFollowupsMaster();
      String aaData = UtilityClass.convertorJson(listPhcFollowupsMaster);
      return aaData;
   } 
   @PreAuthorize("isFullyAuthenticated()")
   @RequestMapping("masters/getCorpoFollowupsType")
   @ResponseBody
   public String getCorpoFollowupsType() {
      List<FollowupTypeMaster> listPhcFollowupsMaster = masterService.listFollowupTypeMaster();
      String aaData = UtilityClass.convertorJson(listPhcFollowupsMaster);
      return aaData;
   } 
	@PreAuthorize("isFullyAuthenticated()")
    @RequestMapping("phc/getPhcGroupLocationMaster")
    @ResponseBody
    public String getPhcGroupLocationMaster() {
       List<PhcGroupLocations> listOfPhcGroupLocations = masterService.getPhcGroupLocationMaster();
       return UtilityClass.convertorJson(listOfPhcGroupLocations);
    }
	@PreAuthorize("isFullyAuthenticated()")
    @RequestMapping("phc/getPhcGroupLocationPhcUsers")
    @ResponseBody
    public String getPhcGroupLocationPhcUsers() {
       List<String> listOfPhcGroupLocations = masterService.getPHCUserNamesList();
       return UtilityClass.convertorJson(listOfPhcGroupLocations);
    } 
	@PreAuthorize("isFullyAuthenticated()")
    @RequestMapping("/phc/getPhcActivityMaster")
    @ResponseBody
    public String getPhcActivityMaster() {
       List<PHCActivityMaster> listOfPhcActivityMasters = masterService.getPhcActivityMaster();
       return UtilityClass.convertorJson(listOfPhcActivityMasters);
    } 
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("masters/getFollowUp")
	@ResponseBody
	public String getFollowUp() 
	{
		List<IhpFollowup> followuplist = masterService.listFollowupobjects();
		String aaData = UtilityClass.convertToJsonSerializeNulls(followuplist);
		return aaData;
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("masters/getHolidays")
	@ResponseBody
	public String getHolidays() {
		List<IhpHolidays> listHolidays = masterService.listHolidayObjects();
		String aaData = UtilityClass.convertToJsonSerializeNulls(listHolidays);
		return aaData;
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("masters/getReasons")
	@ResponseBody
	public String getReasons() {
		List<IhpInvalidReason> listCity = masterService.listReasonObjects();
		String aaData = UtilityClass.convertorJson(listCity);
		return aaData;
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("masters/getJoiningTypes")
	@ResponseBody
	public String getJoiningTypes() {
		List<JoiningType> listjoiningtypes = contactService.listJoiningTypeObjects();
		String aaData = UtilityClass.convertorJson(listjoiningtypes);
		return aaData;
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("**/getGroupIdsFromDB")
	@ResponseBody
	public String getGroupIdsFromDB(Model model) {
		List<Integer> listCity = masterService.getGroupIdsFromDB();
        JSONObject status = new JSONObject();
		if(!listCity.equals("") && !listCity.equals(null)) {
			try {
				 status.put("data",listCity);
			} catch (JSONException e) {
				e.printStackTrace();
			}
		     return status.toString();	
		} else {
			try {
				 status.put("data",listCity);
			} catch (JSONException e) {
				e.printStackTrace();
			}
		    return status.toString();
		}
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("masters/getCorporateProductsList")
	@ResponseBody
	public String getCorporateProductsList() {
		List<CorporateProducts> listcorporateproductlist = masterService.listCorporateProducts();
		String aaData = UtilityClass.convertorJson(listcorporateproductlist);
		return aaData;
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "excel/MailerExcelFormat" , method = RequestMethod.GET)
	@ResponseBody
    public ModelAndView exportMailerReports(HttpServletRequest request ){
		List<String> mailInfo = new ArrayList<String>();
		return new ModelAndView("exportMailerReports", "dataExportAutoMailer", mailInfo);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "**/exportMailerReports" , method = RequestMethod.POST)
	@ResponseBody
    public ModelAndView exportMailerReports(@RequestParam("dataorgraph") String type,@RequestParam("MAIL_TYPE") String MAIL_TYPE,@RequestParam("MAIL_SUB_TYPE") String MAIL_SUB_TYPE,
    @RequestParam("START_DATE") String START_DATE,@RequestParam("END_DATE") String END_DATE,@RequestParam("MAIL_SUBJECT") String mailSubject,
	@RequestParam("ENABLED") String ENABLED,@RequestParam("mailId") String groupId,@RequestParam("MAIL_CONTENT") String mailContent,@RequestParam("recordID") String recordID,
	               HttpServletRequest request ){
		 Random random = new Random();
		 int randomInteger = 0;
		 randomInteger = random.nextInt(9) + 1;
		 MAIL_TYPE = "Promo"+"-"+randomInteger;
		 Map<String, String> params = new HashMap<String, String>();
		 params.put("MAIL_TYPE", "Promotional Mail");
	     params.put("MAIL_SUB_TYPE", MAIL_TYPE);
	     params.put("START_DATE", START_DATE);
	     params.put("END_DATE", END_DATE);
	     params.put("MAIL_SUBJECT", mailSubject);
	     params.put("ENABLED", "1");
	     params.put("MAIL_CONTENT", mailContent);
	     params.put("tableName", "TEMPLATE_MAILER");
		List listMailIds = masterService.listGroupMailIds(groupId);
		String emailto = listMailIds.toString();
		emailto = emailto.replace("[", "").replace("]", "");
		String subMailType = mailSubject+'|'+MAIL_TYPE;
		if(masterService.addMaster(params))
		{	
			Boolean mailsent=UtilityClass.callToSendEmail("TemplateOfferMail",null,emailto,"www.indushealthplus.com","TEMPLATE_MAIL",subMailType);		
			if(mailsent) {
				 logger.info("TemplateMail sent successfully to the User " + emailto);  	  
			} else {
				 logger.info("TemplateMail not sent successfully to the User " + emailto);
			}
		} 
		List<String> mailInfo = new ArrayList<String>();
		mailInfo.add(emailto);
		mailInfo.add(mailSubject);
		return new ModelAndView("exportMailerReports", "dataExportAutoMailer", mailInfo);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "**/importMailExcelFile", method = RequestMethod.POST)
	@ResponseBody
	public String importExcelFile(@RequestParam("importFile") MultipartFile mFile) {
	try {
		List<String> repeteadData = null;
		List<IHP_OFFER_MAILER> fileContent = ImportHIMSIHPExcelData.readMailerExcelFileContents(mFile.getInputStream());
	    repeteadData = HIMSService.saveMailerExcelData(fileContent);
	    if (repeteadData == null || repeteadData.size() == 0)
	    {
		   return "Records Inserted Sucessfully";
	    }
	    else
	    {
		   return "Error occured while importing excel, please check excel format";
	    }
	} catch (Exception e) {
		e.printStackTrace();
		return "Error occured while importing excel, please check excel format:- "+ e.getMessage();
	}
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "**/updateMaster", method = RequestMethod.POST)
	@ResponseBody
	public String updateMaster(@RequestParam Map<String, String> params) 
	{
		logger.info("Parameters insert :-------" + params);
		CRMUser user = 
			(CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if((params.get("department") == null || params.get("department").isEmpty()) && user != null )
		{
			params.put("department", user.getDepartment());
		}
		String action = params.get("action");
		if (action != null) {
			if (action.equalsIgnoreCase("insert")) {
				
				if(params.get("tableName")!=null && params.get("tableName").trim().equals("User")){
					String returnString = contactService.checkUsername(params.get("username"));
					if(returnString != null){
						return returnString;
					}
				}
				if (masterService.addMaster(params)) {	
					 if("User".equals(params.get("tableName")))
					 {
						 String emailto = params.get("email");
						 String name = params.get("firstname");
						 String department = params.get("department");
						 String username = params.get("username");
						 String password = params.get("password");
						 String subMailType = department+'|'+ username+'|'+ password;
						 Boolean mailsent=UtilityClass.callToSendEmail("AutoEmpMail",name,emailto,"www.indushealthplus.com","INDUS_EMP_MAIL",subMailType);		
							if(mailsent) {
								 logger.info("AutoEmpMail sent successfully to the Employee " + emailto);  	  
							} else {
								 logger.info("AutoEmpMail not sent successfully to the Employee " + emailto);
							}	 
					 }
					return "Record inserted!";
				} else {
					return "Record already exists";
				}
			} else if (action.equalsIgnoreCase("update")) {
				if (masterService.updateMaster(params)) {
					return "Record successfully updated!";
				}

				else {
					return "Record Already exists";
				}
			}
			else if (action.equalsIgnoreCase("delete")) {
				if (masterService.deleteMaster(params)) {
					return "Record successfully deleted!";
				}
				else {
					return "Please select less than 1 hrs";
				}
			}
		}
		return "No action performed, please try again";
	}
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value ="/home")
	public String HomeController()
	{
		org.springframework.security.core.userdetails.User user = 
			(org.springframework.security.core.userdetails.User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	   if( user != null )
		{
	   	if( user.getUsername().equals("admin"))
	   	{
	   		return "redirect:LeadsReports.htm";
	   	}
			Collection<GrantedAuthority> authorities = user.getAuthorities();
			logger.info("User : authorities" + authorities);
		   String homeURL = contactService.getHomeURLForUserGroups(authorities);
		   logger.info("User : homeURL" + homeURL);
		   if( homeURL != null && !homeURL.isEmpty() )
		   {
		   	if( !homeURL.endsWith(".htm") )
		   	{
		   		return "redirect:" + homeURL + ".htm";
		   	}
		   	logger.info("User : homeURL if" + homeURL);		   	
		   	return "redirect:" + homeURL;
		   }
		}
		return "home";
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/New_Form", "/showgraph", 
			"/LeadsReports", "/History", "/SearchByFollowUp", "/updateForm",
			"/TransactionReports", "/OfflineTransReports", "/QuickLeads", "/EditLeads",
			"/SearchDisabledLeads", "/OfflineLeads", "/security/showUserUrlGroup.htm", 
			"/security/showUserProcessGroup", "/security/showUrlGroup","security/UserRegister",
			"/AtomReport","/InfoMail","/security/URLGroupHome","/LMSReport", 
			"/dashboard","/deliverypartner/DeliveryPartnersReports","/agencyleads/AgencyLeadReports",
			"/agencyleads/ViewStatus","/ViewStatus","/phc/phc","/phc/phctarget","/TransactioinReportMaster","/createNewleadform","/PaymentLinkGeneration"}, method = RequestMethod.GET)
	public String newForm(Model model, @RequestParam(value = "Id", required = false) String Id, HttpServletRequest request) 
	{
	  	String userName = "";
		Principal principal = request.getUserPrincipal();
		if (principal != null) {
			userName = principal.getName();
		}
		logger.info("UserName : " + userName + ", Ip Address : " + request.getRemoteAddr());
		List<String> listsour = contactService.listNewSources();
		model.addAttribute("listsour", listsour);
		Map<String, String> listjointype = contactService.listjointype();
		model.addAttribute("listjointype", listjointype);
		List<String> listSustatus = contactService.listSubs();
		model.addAttribute("listsustatus", listSustatus);
		Map<String,String> listValid=new HashMap<String,String>();  
		CRMUser indusUser = (CRMUser) SecurityContextHolder.getContext()
	             .getAuthentication().getPrincipal();
		String Dept= indusUser.getDepartment();
		if(Dept.equalsIgnoreCase("CORPORATE")){
			listValid.put("valid","Valid"); 
		}
		else{
			listValid.put("blank","Blank"); 
			listValid.put("valid","Valid"); 
			listValid.put("invalid","Invalid"); 
		}
		model.addAttribute("validinvalid", listValid);
		List<IhpEnquiryType> listEnquiryType = contactService.listEnquiryType();
		model.addAttribute("listEnquiryType", listEnquiryType);
		User getcall = contactService.getCallername(userName);
		List<String> listEmp = contactService.listEmp();
		List<String> listEmp1 = new ArrayList<String>();
		for (Object o : listEmp) {
			if (o != null && o.equals("All")) {
				continue;
			}
			listEmp1.add((String) o);
		}
		model.addAttribute("distby", listEmp1);
		model.addAttribute("listEmp", listEmp);
		model.addAttribute("assignTo", corporateService.getcorporateuser());
		model.addAttribute("loginuser", getcall.getEmp_firstname());
		model.addAttribute("getProductMaster" , masterService.getProductMaster());
		List<String> listSourth = contactService.listSourTh();
		model.addAttribute("listSourth", listSourth);
		List<String> cityList = contactService.cityLisy();
		model.addAttribute("CityList", cityList);
		List<IhpInvalidReason> validinvalid = contactService.ValidInvalidReson();
		String getResonjason = UtilityClass.convertorJson(validinvalid);
		model.addAttribute("getResonjason", getResonjason);
		String path = request.getServletPath();
		if (path.contains("New_Form")) {
			return "New_Form";
		}
		else if (path.contains("LeadsReports")) {
			if (request.isUserInRole("ROLE_REPORT")) {
				return "TransactionReports";
			}
			return "LeadsReports";
		} else if (path.contains("EditLeads")) {
			return "EditLeads";
		} else if (path.contains("TransactionReports")) {
			return "TransactionReports";
		} else if (path.contains("OfflineTransReports")) {
			return "/OffTransactionReports";
		} else if (path.contains("AtomReport")) {
			return "AtomReport";
		} else if (path.contains("LMSReport")) {
			return "/LMSReport";
		} else if (path.contains("dashboard")) {
			return "/dashboard";			
		} else if (path.contains("QuickLeads")) {
			return "QuickLeads";
		}
		else if (path.contains("/PaymentLinkGeneration")) {
			return "/PaymentLinkGeneration";
		}
		else if(path.contains("OfflineLeads"))
		{
			return "OfflineLeads";
		}		
		else if (path.contains("History")) 
		{
			return "History";
		} 
      else if (path.contains("SearchByFollowUp")) {
			return "SearchByFollowUp";
		} 
		else if (path.contains("showgraph")) {
			return "AllLeadsGraph";
		}
		else if (path.contains("updateForm")) {
			String getValidinvalid = contactService.validinvalid(Id);
			if (contactService.validinvalid(Id) != null) {
				getValidinvalid = getValidinvalid.toLowerCase();
			}
			model.addAttribute("Validity", getValidinvalid);
			String subStatus = null;
			String openclose = null;
			String status = null;
			String city = null;
			String age = null;
			String email = null;
			String name = null;
			String alternateno = null;
			String gender = null;
			String area = null;
			String pk_pitched=null;
			String company=null;
			String empno=null;
			String designation = null;
			String distrubutedemp = null;
			int s_100_ML = 0; 
			int s_200_ML= 0; 
			int s_500_ML= 0; 
			int s_1_LTS= 0;
			int s_5_LTS= 0;
			int s_10_LTS= 0;			
			 			 
			String getSubStatus[] = contactService.checkLeadStatus(Id);
			if (getSubStatus != null) {
				subStatus = getSubStatus[0] != null ? getSubStatus[0].toLowerCase() : "";
				openclose = getSubStatus[1] != null ? getSubStatus[1].toLowerCase() : "";
				status = getSubStatus[2] != null ? getSubStatus[2].toLowerCase() : "";
				city = getSubStatus[3] != null ? getSubStatus[3] : "";
				age = getSubStatus[4] != null ? getSubStatus[4] : "";
				email = getSubStatus[5] != null ? getSubStatus[5] : "";
				name = getSubStatus[6] != null ? getSubStatus[6] : "";
				alternateno = getSubStatus[7] != null ? getSubStatus[7] : "";
				gender = getSubStatus[8] != null ? getSubStatus[8] : "";
				area = getSubStatus[9] != null ? getSubStatus[9] : "";
				pk_pitched=getSubStatus[10] != null ? getSubStatus[10] : "";
				company=getSubStatus[11] != null ? getSubStatus[11] : "";
				empno=getSubStatus[12] != null ? getSubStatus[12] : "";
				designation = getSubStatus[13] != null ? getSubStatus[13] : "";
				distrubutedemp = getSubStatus[14] != null ? getSubStatus[14] : "";
			
				if(getSubStatus[15] == "null") {
					s_100_ML=0;
				}else {
					s_100_ML=Integer.valueOf(getSubStatus[15]);	
				}
				if(getSubStatus[16] == "null") {
					s_200_ML=0;
			    }else {
			    	s_200_ML=Integer.valueOf(getSubStatus[16]);	
			    }
				if(getSubStatus[17] == "null") {
					s_500_ML=0;
	        	}else {
	        		s_500_ML=Integer.valueOf(getSubStatus[17]);	
	        	}
				if(getSubStatus[18] == "null") {
					s_1_LTS=0;
	            }else {
	            	s_1_LTS=Integer.valueOf(getSubStatus[18]);	
	            }
				if(getSubStatus[19] == "null") {
				   s_5_LTS=0;
				}else {
					s_5_LTS=Integer.valueOf(getSubStatus[19]);
				}
				if(getSubStatus[20] == "null") {
					s_10_LTS=0;				 
			    }else {
			    	s_10_LTS=Integer.valueOf(getSubStatus[20]);
			    }
			}
			model.addAttribute("SubStatus", subStatus);
			model.addAttribute("openclose", openclose);
			model.addAttribute("status", status);
			model.addAttribute("fcity", city);
			model.addAttribute("fage", age);			
			model.addAttribute("s_100_ML", s_100_ML);
		    model.addAttribute("s_200_ML", s_200_ML);
			model.addAttribute("s_500_ML", s_500_ML);
			model.addAttribute("s_1_LTS", s_1_LTS);
		    model.addAttribute("s_5_LTS", s_5_LTS);
			model.addAttribute("s_10_LTS", s_10_LTS);
		    model.addAttribute("total_box_qty",s_100_ML+s_200_ML+s_500_ML+s_1_LTS+s_5_LTS+s_10_LTS);
			 
			model.addAttribute("femail", email);
			model.addAttribute("fname", name);
			model.addAttribute("falternateno", alternateno);
			model.addAttribute("fgender", gender);
			model.addAttribute("area", area);
			model.addAttribute("pkg_pitched", pk_pitched);
			model.addAttribute("companyname", company);
			model.addAttribute("empno", empno);
			model.addAttribute("designation", designation);
			model.addAttribute("dislistemp", distrubutedemp);
			String getmodeldata = contactService.listFeedbacksForRecordID(Id);
			model.addAttribute("getmodeldata", getmodeldata);
         String inquirytypelist = contactService.getInquiry_type(Id);
         model.addAttribute("inquirytypelist", inquirytypelist);
			return "UpdateForm";
		} 
		else if (path.contains("/SearchDisabledLeads")) 
		{
			return "/SearchDisabledLeads";
		}
		else if (path.contains("/InfoMail")) 
		{
			return "/InfoMail";
		}
		else if (path.contains("/security/UserRegister")) 
		{
			logger.info("Register call ");
			List<Designation> getDesign = registerServies.getDesignation();
			List<Department> getDept = registerServies.getDept();
			List<String> users =  contactService.getUserNamesList();
			model.addAttribute("getDesign", getDesign);
			model.addAttribute("getDept", getDept);
			model.addAttribute("users", users);
			return "/security/User";
		}
		else if(path.contains("/security/showUserProcessGroup"))
		{
			List<String> users=	contactService.getUserNamesList();	
			model.addAttribute("users",users);
			return "/security/UserProcessGroup";
		}
		else if(path.contains("/security/showUrlGroup"))
		{
			List<String> urls =	masterService.getURLList();
             Collections.sort(urls);
			 model.addAttribute("urls", urls);
			 return "/security/UrlGroup";
	   	}
		else if(path.contains("/security/showUserUrlGroup"))
		{
			List<String> userGroups =	masterService.getUserGroupList();
			Collections.sort(userGroups);
			model.addAttribute("userGroups", userGroups);
			List<String> urlGroups =	masterService.getURLGroupList();
			Collections.sort(urlGroups);
			model.addAttribute("urlGroups", urlGroups);
			return "/security/UserUrlGroupMap";
		}
		else if(path.contains("URLGroupHome"))
		{
			List<String> urlGroups =	masterService.getURLGroupList();
			Collections.sort(urlGroups);
			model.addAttribute("urlGroups", urlGroups);
			List<String> urls =	masterService.getURLList();
			Collections.sort(urls);
			model.addAttribute("urls", urls);
			return "/security/URLGroupHome";
		}
      else if(path.contains("/deliverypartner/DeliveryPartnersReports"))
      {	
			return "/deliverypartner/DeliveryPartnersReports";
		}
      else if(path.contains("/agencyleads/AgencyLeadReports"))
      {    	      	  
    	  List<String> allcities = contactService.getAllCities();
    	  model.addAttribute("AllCities", allcities);
	      return "/agencyleads/AgencyLeadReports";
      }
      else if (path.contains("/agencyleads/ViewStatus")) 
      {
         String feedbackList = contactService.listFeedbacksForRecordID(Id);
         model.addAttribute("feedbackList", feedbackList);
         return "/agencyleads/ViewStatus";
      }		
      else if (path.contains("/ViewStatus")) 
      {
         String feedbackList = contactService.listFeedbacksForRecordID(Id);
         model.addAttribute("feedbackList", feedbackList);
         return "/ViewStatus";
      }
      else if (path.contains("/phc/phctarget")) 
      {
    	  List<User> userlist = registerServies.listUser();
    	  model.addAttribute("userlist", userlist);
         return "/phc/phctarget";
      }		
      else if (path.contains("/phc/phc")) 
      {
    	  CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    	  model.addAttribute("phcload", phcservices.loadPhc(user.getUsername()));
    	  model.addAttribute("phctarget", phcservices.loadPhctarget(user.getUsername()));
    	  model.addAttribute("phcachievement", phcservices.phcCalculatePercent(phcservices.loadPhc(user.getUsername()),phcservices.loadPhctarget(user.getUsername())));
         return "/phc/phc";
      }	   
      else if (path.contains("/TransactioinReportMaster")) 
      {
         return "/TransactioinReportMaster";
      }
      else if (path.contains("/createNewleadform")) 
      {
         return "/createNewleadform";
      }
		return "LeadsReports";
	}

   @PreAuthorize("isFullyAuthenticated()")
   @RequestMapping(value = {"/masters/SourceThrough", "/masters/Source", "/masters/City", "/masters/FollowUp", 
         "/masters/Holidays", "/masters/SubStatus", "/masters/Department", "/masters/PromocodeEvents","/masters/ProductMaster",
         "/masters/PromocodeDetails","/masters/ProductEventPromo", "/masters/importExcel","/phc/PhcFollowupsMaster","/phc/PhcGroupLocationMaster","/masters/corporateFollowupType",         
         "/masters/showReason", "/masters/loggedInUsers", "/masters/showJoiningType","/masters/AutoMailer","/masters/MetaTag","/masters/BilldeskEmi","/masters/NewsUpdate","/masters/ActiveUserReports",
         "/masters/StatusEnquiry","/masters/CorporateProducts","/masters/CorporateFollowupReports","/masters/AllLeadsFollowupReports","/masters/UploadFacebookLeads","/masters/UploadMVTData","/masters/LeadPriorityMaster","/masters/RelationMaster","/masters/Automation_Mobile_No"}, method = RequestMethod.GET)
	public String masters(Model model, @RequestParam(value = "Id", required = false) String Id, HttpServletRequest request) 
	{
	   String path = request.getServletPath();
	   if (path.contains("/masters/SourceThrough")) 
      {
         List<Department> getDept = registerServies.getDept();
         model.addAttribute("getDept", getDept);
         return "/masters/SourceThrough";
      } 
      else if (path.contains("/masters/Source")) 
      {
         List<Department> getDept = registerServies.getDept();
         model.addAttribute("getDept", getDept);
         return "/masters/Source";
      } 
      else if (path.contains("/masters/City")) 
      {
         List<Department> getDept = registerServies.getDept();
         model.addAttribute("getDept", getDept);
         List<String> listState = masterService.getState();
         listState.add("OTHER");  
         model.addAttribute("state", listState);  
         List<String> listCountry = masterService.getCountry();
         listCountry.add("OTHER");   
         model.addAttribute("country", listCountry); 
         return "/masters/City";
      } 
      // followup
      else if (path.contains("/masters/FollowUp")) 
      {
         return "/masters/FollowUp";
      }
      else if (path.contains("/masters/Holidays")) 
      {
         List<Department> getDept = registerServies.getDept();
         model.addAttribute("getDept", getDept);
         return "/masters/Holidays";
      } 
      else if (path.contains("/masters/SubStatus"))
      {
         List<Department> getDept = registerServies.getDept();
         model.addAttribute("getDept", getDept);
         return "/masters/SubStatus";
      } 
      else if (path.contains("/masters/Department"))
      {
         return "/masters/Department";
      }
      else if (path.contains("/masters/PromocodeEvents"))
      {
         return "/masters/PromocodeEvents";
      }
      else if (path.contains("/masters/PromocodeDetails"))
      {
         List<PromocodeEvents> getPromoEvents = masterService.listPromocodeEvents();
         model.addAttribute("getPromoEvents", getPromoEvents);
         return "/masters/PromocodeDetails";
      }
      else if (path.contains("/masters/ProductEventPromo"))
      {
         List<ProductMaster> getProducts = masterService.listProducts();
         model.addAttribute("getProducts", getProducts);
         List<PromocodeEvents> getPromoEvents = masterService.listPromocodeEvents();
         model.addAttribute("getPromoEvents", getPromoEvents);
         return "/masters/ProductEventPromo";
      }
      else if (path.contains("/masters/importExcel")) 
      {
         return "/masters/UploadExcel";
      }
      else if (path.contains("/masters/showReason")) 
      {
         List<Department> getDept = registerServies.getDept();
         model.addAttribute("getDept", getDept);
         return "/masters/Reasons";
      } 
      else if (path.contains("/masters/loggedInUsers")) 
      {
         return "/masters/LoggedUsers";
      }
      else if (path.contains("/masters/showJoiningType")) 
      {
         return "/masters/JoiningTypes";
      }
 	  else if (path.contains("/masters/ProductMaster"))
	  {
		model.addAttribute("getProductMaster" , masterService.getProductMaster());
		return "/masters/ProductMaster";
	  }else if (path.contains("/masters/UploadFacebookLeads")) 
      {
	     return "/masters/UploadFacebookLeads";
	  }else if (path.contains("/masters/UploadMVTData")) 
      {
	     return "/masters/UploadMVTData";
	  }
      else if (path.contains("/phc/PhcFollowupsMaster")) 
      {
         return "/phc/PhcFollowupsMaster";
      } 
      else if (path.contains("/phc/PhcGroupLocationMaster")) 
	  {
	    	return "/phc/PhcGroupLocationMaster";
	  }
      else if (path.contains("/masters/corporateFollowupType")) 
	  {
	    	return "/masters/FollowupTypeMaster";
	  }
      else if (path.contains("/masters/AutoMailer"))
      {
         return "/masters/AutoMailer";
      }
      else if (path.contains("/masters/MetaTag"))
      {
    	  List<String> listMetaTag = masterService.getPageType();
          model.addAttribute("page_type", listMetaTag);
          listMetaTag.add("OTHER");
    	return "/masters/MetaTag";
      }
      else if (path.contains("/masters/BilldeskEmi"))
      {
    	return "/masters/BilldeskEmi";
      }
      else if (path.contains("/masters/NewsUpdate"))
      {
    	return "/masters/NewsUpdate";
      }
      else if (path.contains("/masters/StatusEnquiry"))
      {
    	  List<Department> getDept = registerServies.getDept();
    	  model.addAttribute("getDept", getDept);
    	return "/masters/StatusEnquiry";
      }
	   else if (path.contains("/masters/CorporateProducts"))
      {
         return "/masters/CorporateProducts";
      }
	  
      else if (path.contains("/masters/ActiveUserReports"))
      {
    	  List<Department> getDept = registerServies.getDept();
    	  List<String> getUserList = registerServies.getUserList();
          model.addAttribute("getDept", getDept);
          model.addAttribute("usernameList", getUserList);
    	return "/masters/ActiveUserReports";
      } 
      else if(path.contains("/masters/CorporateFollowupReports"))
      {
        return "/masters/CorporateFollowupReports";
      } 
      else if(path.contains("/masters/AllLeadsFollowupReports"))
      {
          return "/masters/AllLeadsFollowupReports";
      }
      else if (path.contains("/masters/LeadPriorityMaster"))
      {
         return "/masters/LeadPriorityMaster";
      }else if (path.contains("/masters/RelationMaster")) {
			List<Department> getDept = registerServies.getDept();
			model.addAttribute("getDept", getDept);
			return "/masters/RelationMaster";
		}
	  else if (path.contains("/masters/Automation_Mobile_No"))
	  {
	     return "/masters/Automation_Mobile_No";
	  }
	   return "LeadsReports";
	}
   
   @PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("masters/getRelation")
	@ResponseBody
	public String getRelation() {
		List<Relation> listRelation = masterService.listRelationObjects();

		String RelationData = UtilityClass.convertorJson(listRelation);
		return RelationData;
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/Form.jsp", method = RequestMethod.GET)
	public String getForm(@RequestParam("ID") Integer id,
			@RequestParam("Sour") String Sour,
			@RequestParam("Mobno") String Mobno, Model model) {
		logger.info(id);
		List<Source> liconform = contactService.listForm(id);
		model.addAttribute("liconform", liconform);
		List<IhpS> listsour = contactService.listSources(Sour);
		model.addAttribute("listsour", listsour);
		List<TVT> listtvt = contactService.listtvt(Mobno);
		model.addAttribute("listtvt", listtvt);
		List<String> listSustatus = contactService.listSubs();
		model.addAttribute("listsustatus", listSustatus);
		List<String> listSourth = contactService.listSourTh();
		model.addAttribute("listSourth", listSourth);
		List<String> listEmp = contactService.listEmp();
		model.addAttribute("listEmp", listEmp);
		return "LMS_Form";
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/getTransaction", method = RequestMethod.GET)
	@ResponseBody
	public String getTransaction(
			@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate,
			@RequestParam(value = "status", required = false) String status,
			@RequestParam(value = "product", required = false) String product,
			@RequestParam(value = "payOption", required = false) String payOption,
			@RequestParam(value = "sourceSite", required = false) String sourceSite,
			@RequestParam(value = "salestype", required = false) String salestype,
			@RequestParam(value = "leadtype", required = false) String leadtype,
		    @RequestParam(value = "transaction", required = false) String viewtype) {
		    return contactService.getTransactions(status, product, payOption, sourceSite, startdate, enddate, salestype, leadtype, viewtype);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/getCorpoTransaction", method = RequestMethod.GET)
	@ResponseBody
	public String getCorpoTransactions(
			@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate,
			@RequestParam(value = "status", required = false) String status,
			@RequestParam(value = "product", required = false) String product,
			@RequestParam(value = "payOption", required = false) String payOption,
			@RequestParam(value = "sourceSite", required = false) String sourceSite,
			@RequestParam(value = "salestype", required = false) String salestype,
			@RequestParam(value = "leadtype", required = false) String leadtype) {
		return contactService.getCorpoTransactions(status, product, payOption, sourceSite, startdate, enddate, salestype, leadtype);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/getUAETransactionReport", method = RequestMethod.GET)
	@ResponseBody
	public String getUAETransactionReport(
			@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate,
			@RequestParam(value = "status", required = false) String status,
			@RequestParam(value = "product", required = false) String product,
			@RequestParam(value = "payOption", required = false) String payOption,
			@RequestParam(value = "sourceSite", required = false) String sourceSite,
			@RequestParam(value = "salestype", required = false) String salestype,
			@RequestParam(value = "leadtype", required = false) String leadtype,
			@RequestParam(value = "transaction", required = false) String viewtype) {
			return contactService.getTransactions(status, product, payOption, sourceSite, startdate, enddate, salestype, leadtype, viewtype);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/getAutomailerSubStatus", method = RequestMethod.GET)
	@ResponseBody
	public String getAutomailerSubStatus(Model model,@RequestParam(value = "Subsvalue", required = false) String Subsvalue) {
		List<String>  automailerlist = contactService.getAutomailerSubStatus(Subsvalue);
		return  UtilityClass.convertorJson(automailerlist);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/getQuickLeads", method = RequestMethod.GET)
	@ResponseBody
	public String getQuickLeads(@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate,
			@RequestParam("status") String status,
			@RequestParam("listEnquiryType") String listEnquiryType,
			Model model) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext()
	             .getAuthentication().getPrincipal();
		String Dept= user.getDepartment();
		List<LeadPriorityPojo> ListOfKeywords = masterService.getListOfActiveKeywords();
		if (status.equals("processing")) {
			/*if (startdate.equalsIgnoreCase(enddate)) {
				List<Source> checkDuplicateLeads = contactService.checkDuplicateLeads(startdate, enddate);
				}*/
			List<Source> pprocessingData = contactService.getProcessingQuickLead(startdate, enddate, listEnquiryType,Dept);
			for (Source sourceobject : pprocessingData) {
				String enquirytype = sourceobject.getInquiryType();
				if(enquirytype.equals("MVT")){
					String countrycode = sourceobject.getCountryCode();
					if(countrycode != null && !countrycode.isEmpty()){
						String finalcontactno = countrycode.trim()+sourceobject.getCONTACT_NO().trim();
						sourceobject.setCONTACT_NO(finalcontactno);
					}
				}
				}
			String quickprocess = UtilityClass.convertorJson(pprocessingData);
			return quickprocess;
		}
		String listEmp = corporateService.getcorporateuser();
		model.addAttribute("listEmp", listEmp);
		List<Source> PendingData = contactService.getQuickleads(startdate, enddate, listEnquiryType, Dept);
		String Keyword;
		for (Source sourceobject : PendingData) {
			String enquirytype = sourceobject.getInquiryType();
			if(enquirytype.equals("MVT")){
				String countrycode = sourceobject.getCountryCode();
				if(countrycode != null && !countrycode.isEmpty()){
					String finalcontactno = countrycode.trim()+sourceobject.getCONTACT_NO().trim();
					sourceobject.setCONTACT_NO(finalcontactno);
				}
			}		
			Keyword = sourceobject.getUtm_term();
			if(Keyword !=null && sourceobject.getSourceThrough().contains(("Quick Assistance_Google_Ads"))){
			for (LeadPriorityPojo ListOfKeywordsoject : ListOfKeywords) {
			if((sourceobject.getUtm_term().replaceAll("\\s","")).equalsIgnoreCase(ListOfKeywordsoject.getKeyworddetails().replaceAll("\\s",""))){
					sourceobject.setPagePriority(ListOfKeywordsoject.getKeywordpriority());
					break;
			}
			}
			} else if((sourceobject.getSourceThrough()!=null) && sourceobject.getSOURCE_LANDINGPAGE()!=null && (sourceobject.getSourceThrough().contains(("Quick Assistance_SEO"))) && (sourceobject.getSOURCE_LANDINGPAGE().contains("fitness-checkup-package-essentia.html") ||sourceobject.getSOURCE_LANDINGPAGE().contains("heart-checkup-package-superia.html")
						||sourceobject.getSOURCE_LANDINGPAGE().equalsIgnoreCase("master-health-checkup-package-prima.html")||sourceobject.getSOURCE_LANDINGPAGE().contains("full-body-checkup-package-optima.html")
						||sourceobject.getSOURCE_LANDINGPAGE().contains("health-checkup-package-young-couple.html")||sourceobject.getSOURCE_LANDINGPAGE().contains("health-checkup-package-star-couple.html")
						|| sourceobject.getSOURCE_LANDINGPAGE().equalsIgnoreCase("health-checkup-package-diamond-couple.html") || sourceobject.getSOURCE_LANDINGPAGE().contains("health-checkup-package-gold-couple.html")
						||sourceobject.getSOURCE_LANDINGPAGE().contains("family-health-checkup-package.html") ||sourceobject.getSOURCE_LANDINGPAGE().contains("family-health-checkup-package.html")||
						sourceobject.getQUERY().contains("Full body check") || sourceobject.getQUERY().contains("Whole body checkup")|| sourceobject.getQUERY().contains("Complete Body Checkup") || sourceobject.getQUERY().contains("Prima Health Checkup") || sourceobject.getQUERY().contains("Master Health Checkup") 
 	        		   || sourceobject.getQUERY().contains("Essential Heart Checkup") || sourceobject.getQUERY().contains("Heart Check") || sourceobject.getQUERY().contains("Fitness Checkup"))){
					sourceobject.setPagePriority(1);
				}else{
					sourceobject.setPagePriority(4);
				}
			if(sourceobject.getPagePriority()==(0)){
				sourceobject.setPagePriority(4);
			}
			}
				String aaData = UtilityClass.convertToJsonSerializeNulls(PendingData);
		 return aaData;
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/exportQuickLeadsProcessing" }, method = RequestMethod.GET)
	protected ModelAndView handleRequest(
			@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate,
			@RequestParam("status") String status,
			@RequestParam("listEnquiryType") String listEnquiryType, HttpServletRequest request)
			throws Exception {
		String path = request.getServletPath();
		List dataexport = new ArrayList();
		CRMUser user = (CRMUser) SecurityContextHolder.getContext()
	             .getAuthentication().getPrincipal();
		String Dept= user.getDepartment();
		if (path.contains("exportQuickLeadsProcessing")) {
			dataexport = contactService.getProcessingQuickLead(startdate, enddate, listEnquiryType,Dept);
			return new ModelAndView("excelQckLdPrcsg", "dataExportQuickLead", dataexport);
		}
		return new ModelAndView("excelView", "dataexport", dataexport);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/getOfflineLeads", method = RequestMethod.GET)
	@ResponseBody
	public String getOfflineLeads(@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate,
			@RequestParam("status") String status) {

		if (status.equals("processing")) {
			return contactService.getProcessingOfflineLeads(startdate, enddate);
		}
		return contactService.getPendingOfflineLeads(startdate, enddate);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/getLeadData", method = RequestMethod.GET)
	@ResponseBody
	public String getLeadData(@RequestParam("Id") String id) {
		logger.info(id);
		List<Source> getleadlist = contactService.getDatalead(id);
		return UtilityClass.convertorJson(getleadlist);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/getEditLeadData", method = RequestMethod.GET)
	@ResponseBody
	public String getEditLeadData(@RequestParam("Id") String id,Model model) {
		logger.info(id);
		List getleadlist1 = contactService.getEditDatalead(id);
		JsonObject jsonObject = new JsonObject();
		jsonObject.addProperty("area", getleadlist1.get(0) == null ? "" : getleadlist1.get(0).toString());
		jsonObject.addProperty("valiinvalid", getleadlist1.get(1) == null ? "" : getleadlist1.get(1).toString());
		jsonObject.addProperty("validinreason", getleadlist1.get(2) == null ? "" : getleadlist1.get(2).toString());
		jsonObject.addProperty("packagepitched", getleadlist1.get(3) == null ? "" : getleadlist1.get(3).toString());
		jsonObject.addProperty("company", getleadlist1.get(4) == null ? "" : getleadlist1.get(4).toString());
		jsonObject.addProperty("noofemp", getleadlist1.get(5) == null ? "" : getleadlist1.get(5).toString());
		jsonObject.addProperty("assignTo",getleadlist1.get(6) == null ? corporateService.getcorporateuser() : getleadlist1.get(6).toString());
		model.addAttribute("assignTo",getleadlist1.get(6) == null ? corporateService.getcorporateuser() : getleadlist1.get(6).toString());
		return jsonObject.toString();
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/getHistory", method = RequestMethod.GET)
	@ResponseBody
	public String getHistoryCustomer(@RequestParam("email") String emailid,
			@RequestParam("mobno") String mobileno,
			@RequestParam("recordId") String recordId, @RequestParam("clientname") String clientname) {
		if ((emailid == null || emailid.trim().isEmpty()) && (mobileno == null || mobileno.trim().isEmpty()) && (recordId == null || recordId.trim().isEmpty()) && (clientname == null || clientname.trim().isEmpty())) {
			return "";
		}
		List<ClobAllLead> aaData = historySourceService.getHistory(emailid, mobileno, recordId, clientname);
		for (ClobAllLead clobAllLead : aaData) {
			int record_id = clobAllLead.getRecord_id();
			List<AllFeedback> LeadStatus = contactService.getLeadStatus(record_id);
		for (AllFeedback allFeedback : LeadStatus) {
			if("Closed- Lost".equalsIgnoreCase(allFeedback.getEnquiryStatus())){
				clobAllLead.setOpenclosed("Closed- Lost");
			}
		}	
		}
		String historyString = UtilityClass.convertorJson(aaData);
		return historyString;
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/getDisabledLeads", method = RequestMethod.GET)
	@ResponseBody
	public String getDisabledLeads(@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate) {

		return UtilityClass.convertorJson(contactService.getDisabledLeads(startdate, enddate));
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/exporthistory", "/exportfollowuphistory", "/exportTransaction", "/exportDisbaledLeads" }, method = RequestMethod.GET)
	protected ModelAndView handleRequestInternal(
			@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate,
			@RequestParam(value = "status", required = false) String status,
			@RequestParam(value = "caller_name", required = false) String callerName,
			@RequestParam(value = "lead_status", required = false) String leadStatus,
			@RequestParam(value = "sources", required = false) String source,
			@RequestParam(value = "product", required = false) String product,
			@RequestParam(value = "payOption", required = false) String payOption,
			@RequestParam(value = "sourceSite", required = false) String sourceSite,
			@RequestParam(value = "salestype", required = false) String salestype,
			@RequestParam(value = "leadtype", required = false) String leadtype,
			@RequestParam(value = "transaction", required = false) String viewtype,
			HttpServletRequest request) throws Exception {
		String path = request.getServletPath();
		logger.info("Path : " + path);
		List<ExportData> dataexport = new ArrayList<ExportData>();
		String report= null;
		List  dataexport1 = new ArrayList();
		if (path.contains("exporthistory")) {
			 report = "CreationTimeReport";
			dataexport = historySourceService.getExport(startdate, enddate, callerName, leadStatus, source);
			List<AllFeedback> getCorporateLeadStatus = contactService.getCorporateLeadStatus(startdate, enddate,report);
			for (AllFeedback Feedback : getCorporateLeadStatus) {
				for (ExportData Data : dataexport) {
   				  if((Data.getRecord_id()) == (Feedback.getRecordid())){
   					Data.setOpenclosed("Closed- Lost");
   					break;
   				  }		
   				}
			}
		} else if (path.contains("exportfollowuphistory")) {
			report = "CreationTimeReport";
			dataexport = historySourceService.getFollowUpExport(startdate, enddate, callerName, leadStatus, source);
			List<AllFeedback> getCorporateLeadStatus = contactService.getCorporateLeadStatus(startdate, enddate,report);
			for (AllFeedback Feedback : getCorporateLeadStatus) {
				for (ExportData Data : dataexport) {
   				  if((Data.getRecord_id()) == (Feedback.getRecordid())){
   					Data.setOpenclosed("Closed- Lost");
   					break;
   				  }		
   				}
			}
		} else if (path.contains("exportTransaction")) {
			String dataExport = contactService.getTransactions(status, product, payOption, sourceSite, startdate, enddate, salestype, leadtype, viewtype);
			TypeToken<List<Test_hdfc>> token = new TypeToken<List<Test_hdfc>>(){};
			Gson gson = new GsonBuilder().serializeNulls().create();
			List<Test_hdfc> personList = gson.fromJson(dataExport, token.getType());
			return new ModelAndView("excelViewTr", "dataexport", personList);
		} else if (path.contains("exportDisbaledLeads")) {
			dataexport1 = contactService.getDisabledLeads(startdate, enddate);
			return new ModelAndView("disabledleadsexcel", "dataexport", dataexport1);
		}
		return new ModelAndView("excelView", "dataexport", dataexport);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/exportAllLeadsGraph" }, method = RequestMethod.GET)
	protected ModelAndView exportGrpahData(
			@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate,
			@RequestParam(value = "graphfor", required = false) String source,
			@RequestParam("listEnquiryType") String query,
			HttpServletRequest request) throws Exception {
		String path = request.getServletPath();
		logger.info("Path : " + path);
		List dataexport = new ArrayList();
		dataexport = graphHistoryService.getExport(startdate, enddate, query);
		return new ModelAndView("excelgraph", "dataexport", dataexport);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/updateFeedback", method = RequestMethod.GET)
	@ResponseBody
	public String updateFeddback(@ModelAttribute("updateLead") ProcessLead updateLead, BindingResult result,Model model) {
		logger.info("Record_Id : " + updateLead.getId());
		if(updateLead.getGender().equalsIgnoreCase("-")){
			updateLead.setGender("");
		}
		if(updateLead.getAge().equalsIgnoreCase("0")){
			updateLead.setAge("");
		}
		 CRMUser user = (CRMUser) SecurityContextHolder.getContext()
             .getAuthentication().getPrincipal();
		Session session = sessionFactory.openSession();
		String status = updateLead.getOpenclose();
		logger.info("getLeadstatus " + status);
		// -------Format followUp date ----------------
		DateFormat dateFolFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
		Date date = null;
		Timestamp sqlfolodate = null;
		if (updateLead.getFdatename() != null && !updateLead.getFdatename().isEmpty()) {
			try {
				date = dateFolFormat.parse(updateLead.getFdatename() + " " + updateLead.getFdatetime());
			} catch (ParseException e) {
				e.printStackTrace();
			}
			sqlfolodate = new Timestamp(date.getTime());
		}
		// -------Format followUp date -----------------
		DateFormat dateFolFormat1 = new SimpleDateFormat("yyyy-MM-dd HH:mm");
		Date Quodate = null;
		Timestamp sqlQuodate = null;
		if (updateLead.getQdatename() != null && !updateLead.getQdatename().isEmpty()) {
			try {
				date = dateFolFormat1.parse(updateLead.getQdatename() + " " + updateLead.getQdatetime());
			} catch (ParseException e) {
				e.printStackTrace();
			}
			sqlQuodate = new Timestamp(date.getTime());
		}
/*
	Date QuoDate = null;
	Timestamp sqlQuodate=null;
	try
	{
		QuoDate=dateFolFormat.parse(updateLead.getQdatename()+" "+updateLead.getQdatetime());
	}
	catch(ParseException e )
	{
		e.printStackTrace();
	}
*/
	
		// ---------------- setup AllLead ---------------
		AllLead leadData = (AllLead) session.load(AllLead.class, updateLead.getId());
		logger.info("Before Update : " + leadData);
		leadData.setSubstatus(updateLead.getListsustatus());
		if (!updateLead.getOpenclose().trim().equalsIgnoreCase("close")) {
			leadData.setFollowdate(sqlfolodate);
		} else {
			leadData.setFollowdate(null);
		} 
		leadData.setQuote_send_date(sqlQuodate);
		Integer CountOfStatusofsaledone=contactService.GetSalesCount(updateLead.getId());
		if (updateLead.getValidinreason().equalsIgnoreCase("Sale done")&& CountOfStatusofsaledone == 0){			
			leadData.setSale_done_amount(updateLead.getSale_done_amount());
			
		}
	    leadData.setReceipt_no(updateLead.getReceipt_no());
        leadData.setOld_member_id(updateLead.getOld_member_id());
        leadData.setNew_member_id(updateLead.getNew_member_id());
        leadData.setPackage_type(updateLead.getPackage_type());
        leadData.setTotal_price(updateLead.getTotal_price());
        leadData.setAdditional_test_price(updateLead.getAdditional_test_price());
        leadData.setDiscounted_non_discounted(updateLead.getDiscounted_non_discounted());
        leadData.setCollect_by(updateLead.getCollect_by());
        leadData.setPay_mode(updateLead.getPay_mode());
        leadData.setBank_offer(updateLead.getBank_offer());
        leadData.setFresh_callable(updateLead.getFresh_callable());
        leadData.setDm_regular(updateLead.getDm_regular());
        
		leadData.setStatus(updateLead.getStatus());
		leadData.setOpenclosed(updateLead.getOpenclose());
		leadData.setValidinvalid(updateLead.getValidinvalid());
		leadData.setCity(updateLead.getCity());
		leadData.setClientname(updateLead.getClname());
		leadData.setAlternateno(updateLead.getAlternateno());
		leadData.setEmail(updateLead.getEmail());
		leadData.setPkg_pitched(updateLead.getPkg_pitched());
		leadData.setDistruby(updateLead.getDislistemp());
		leadData.setAge(updateLead.getAge());
		leadData.setGender(updateLead.getGender());
		leadData.setPkg_pitched(updateLead.getPkg_pitched());
		leadData.setS_100_ML(updateLead.getS_100_ML());
		leadData.setS_200_ML(updateLead.getS_200_ML());
		leadData.setS_500_ML(updateLead.getS_500_ML());
		leadData.setS_1_LTS(updateLead.getS_1_LTS());
		leadData.setS_5_LTS(updateLead.getS_5_LTS());
		leadData.setS_10_LTS(updateLead.getS_10_LTS());
		leadData.setTotal_box_qty(updateLead.getS_100_ML()+updateLead.getS_200_ML()+updateLead.getS_500_ML()+updateLead.getS_1_LTS()+updateLead.getS_5_LTS()+updateLead.getS_10_LTS());
		leadData.setRateCust(updateLead.getRateCust());
		leadData.setCovid_19_result(updateLead.getCovid_19_result());
	
		Clob clob = Hibernate.createClob(updateLead.getClrname());
		leadData.setCloserremark(clob);
		String substatus = updateLead.getListsustatus();
		//auto mailer		
		String Mailsubtype=updateLead.getMail_sub_type();		
		if((Mailsubtype!= "") && (Mailsubtype.length() > 0) && (!Mailsubtype.isEmpty()))
		{
			String subMailType=substatus.trim()+'|'+Mailsubtype;
			Boolean mailsent=UtilityClass.callToSendEmail("TemplateMail",null,updateLead.getEmail(),"www.indushealthplus.com","TEMPLATE_MAIL",subMailType);		
			if(mailsent) {
			   logger.info("TemplateMail sent successfully to the User " + updateLead.getEmail());
			  
			} else {
			   logger.info("TemplateMail not sent successfully to the User " + updateLead.getEmail());
			}	
		}
			
	// ---------------- setup Feedback ------------------
      AllFeedback allFeedback = new AllFeedback();
      if (!updateLead.getOpenclose().trim().equalsIgnoreCase("close")) {
         allFeedback.setFollowdate(sqlfolodate);
      } else {
         leadData.setFollowdate(null);
      }
      allFeedback.setQuote_send_date(sqlQuodate);
      allFeedback.setSourth(leadData.getSourth());
      clob = Hibernate.createClob(updateLead.getClrname());
      allFeedback.setCloserremark(clob);
      allFeedback.setStatus(updateLead.getStatus());
      allFeedback.setSubstatus(updateLead.getListsustatus());
      allFeedback.setValidinvalid(updateLead.getValidinvalid());
      allFeedback.setOpenclosed(updateLead.getOpenclose());
      allFeedback.setCurrentdate(new Timestamp(new Date().getTime()));
      allFeedback.setAllLead(leadData);
      allFeedback.setUpdatedBy(updateLead.getCallerlist());
      allFeedback.setValidinreason(updateLead.getValidinreason());
      allFeedback.setArea(updateLead.getAreaname());
      allFeedback.setPkg_pitched(updateLead.getPkg_pitched());
      allFeedback.setS_100_ML(updateLead.getS_100_ML());
      allFeedback.setS_200_ML(updateLead.getS_200_ML());
      allFeedback.setS_500_ML(updateLead.getS_500_ML());
      allFeedback.setS_1_LTS(updateLead.getS_1_LTS());
      allFeedback.setS_5_LTS(updateLead.getS_5_LTS());
      allFeedback.setS_10_LTS(updateLead.getS_10_LTS());
      allFeedback.setTotal_box_qty(updateLead.getS_100_ML()+updateLead.getS_200_ML()+updateLead.getS_500_ML()+updateLead.getS_1_LTS()+updateLead.getS_5_LTS()+updateLead.getS_10_LTS());
      allFeedback.setRateCust(updateLead.getRateCust());
      allFeedback.setDepartment(user.getDepartment());
      allFeedback.setCreationdate(new Timestamp(new Date().getTime()));
      allFeedback.setCovid_19_result(updateLead.getCovid_19_result());
      allFeedback.setReceipt_no(updateLead.getReceipt_no());
      allFeedback.setOld_member_id(updateLead.getOld_member_id());
      allFeedback.setOld_member_id(updateLead.getOld_member_id());
      allFeedback.setNew_member_id(updateLead.getNew_member_id());
      allFeedback.setPackage_type(updateLead.getPackage_type());
      allFeedback.setTotal_price(updateLead.getTotal_price());
      allFeedback.setAdditional_test_price(updateLead.getAdditional_test_price());
      allFeedback.setDiscounted_non_discounted(updateLead.getDiscounted_non_discounted());
      allFeedback.setCollect_by(updateLead.getCollect_by());
      allFeedback.setPay_mode(updateLead.getPay_mode());
      allFeedback.setBank_offer(updateLead.getBank_offer());
      allFeedback.setFresh_callable(updateLead.getFresh_callable());
      allFeedback.setDm_regular(updateLead.getDm_regular());
      // ---------------- setup Feedback Ends ------------------		
      String hql = "select leadProcess from Leadprocess leadProcess where leadProcess.AllLead.record_id = :recordid";
      Leadprocess leadProcess = (Leadprocess) session.createQuery(hql).setParameter("recordid", updateLead.getId()).uniqueResult();
    if(("Assign To Corporate Sales".equalsIgnoreCase(updateLead.getListsustatus()) || "Assign To Insurance".equalsIgnoreCase(updateLead.getListsustatus())|| "Assign To UaeCorporate".equalsIgnoreCase(updateLead.getListsustatus())))
    {
    	leadData.setCreatedby(user.getUsername());   
    	String corpoAdmin = corporateService.getcorporateuser();
        model.addAttribute("dislistemp", corpoAdmin);
        leadData.setAssignto(corporateService.getcorporateuser());
        leadData.setSubstatus(updateLead.getListsustatus());
        leadData.setCompanyname(updateLead.getCompanyname());
        leadData.setEmpno(updateLead.getEmpno());
        leadData.setDesignation(updateLead.getDesignation());
        leadProcess.setLeadtype(getLeadtype("QuickLeads")
              + leadData.getSourth());
        allFeedback.setAllLead(leadData);
        Integer CountOfStatus=contactService.AssignToCorporateSalesCount(updateLead.getId(),updateLead.getListsustatus());
        corporateService.updateCorporateContact(allFeedback, leadProcess);
        if (CountOfStatus == 0) {
    	   Boolean mail=UtilityClass.callToSendEmail("Corporate",""+updateLead.getId(),"email","www.indushealthplus.com","CORPORATE_INQUIRY",null);		
   		      if(mail) { 
   		    	logger.info("CorporateMail sent successfully for " + updateLead.getId());
   		      } else {
   		    	logger.info("CorporateMail not sent successfully for " + updateLead.getId());
   		       }
		} else {
			logger.info("Already send mail");
		 }
       return "";
 		}
		// ---------------- setup AllLead Ends ---------------
		
		// -----------------setup TR Feedback starts--------------		
		if (substatus != null && substatus.equals("Payment Received")) {
			TRFeedback trFeedback = new TRFeedback();
			String orderId = "select testHdfc.record_id from Test_hdfc testHdfc where testHdfc.trackid= :trOrderId and testHdfc.result= 'CAPTURED'";
			Integer trOrderId = (Integer) session.createQuery(orderId).setParameter("trOrderId", updateLead.getTrRecordID()).uniqueResult();
			logger.info("order id 123 : " + trOrderId);
			if (trOrderId == null) {
				return "Enter only Captured order id!";
			} else {
				trFeedback.setTrRecordID(trOrderId);
				trFeedback.setFeedback(updateLead.getClrname());
				trFeedback.setTxtCurrentStatus("Captured");
				trFeedback.setCurrent_date(new Timestamp(new Date().getTime()));
				trFeedback.setCaller_name(updateLead.getCallerlist());
				trFeedback.setForwardedTo("NA");
				trFeedback.setSale_type(updateLead.getSale_type());
				trFeedback.setOpenclose(updateLead.getOpenclose());
				Query query = session.createQuery("select alllead.city, alllead.source from AllLead alllead where alllead.record_id = :recordid").setParameter("recordid", updateLead.getId());
				ScrollableResults queryResult = query.scroll();
				String trCity = null, trSource = null;
				if (queryResult.first()) {
					trCity = (String) queryResult.get(0);
					trSource = (String) queryResult.get(1);
				}
				Test_hdfc test_hdfc = (Test_hdfc) session.load(Test_hdfc.class, trOrderId);
				test_hdfc.setSalestype(updateLead.getSale_type());
				test_hdfc.setLead_from(trSource);
				trFeedback.setCity(trCity);
				logger.info(trFeedback);
				contactService.addTRFeedback(trFeedback, test_hdfc);
			}
		}
		// -----------------setup TR Feedback ends--------------
		// ---------------- setup Lead Process -------------------
		
		if (leadProcess == null) {
			logger.info("order id : " + updateLead.getTrRecordID());
			logger.info("member id : " + updateLead.getTrMemberID());
			leadProcess = new Leadprocess();
			leadProcess.setRecordid(updateLead.getId());
			leadProcess.setProccesdate(new Timestamp(new Date().getTime()));
			leadProcess.setLeadtype("Offline-LF-" + leadData.getSourth());
			leadProcess.setStatus(status);
			if (substatus != null && substatus.equals("Payment Received") && updateLead.getTrRecordID() != null && !updateLead.getTrRecordID().trim().isEmpty()) {
				leadProcess.setOrderId(updateLead.getTrRecordID());
			}
			if (substatus != null && substatus.equals("Sale Done") && updateLead.getTrMemberID() != null && !updateLead.getTrMemberID().trim().isEmpty()) {
				leadProcess.setMemberId(updateLead.getTrMemberID());
			}
			leadProcess.setAllLead(leadData);
			contactService.addContact(allFeedback, leadProcess);
			logger.info("updated");
		} else {
			logger.info("else order id : " + updateLead.getTrRecordID());
			logger.info("else member id : " + updateLead.getTrMemberID());
			leadProcess.setStatus(status);
			if (substatus != null && substatus.equals("Payment Received") && updateLead.getTrRecordID() != null && !updateLead.getTrRecordID().trim().isEmpty()) {
				leadProcess.setOrderId(updateLead.getTrRecordID());
			}
			if (substatus != null && substatus.equals("Sale Done") && updateLead.getTrMemberID() != null && !updateLead.getTrMemberID().trim().isEmpty()) {
				leadProcess.setMemberId(updateLead.getTrMemberID());
			}
			contactService.updateContact(allFeedback, leadProcess);
			logger.info("updated");
		}
		session.close();
		return "";
	}
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/assignLeadsToAnother", method = RequestMethod.GET)
	@ResponseBody
	public String assignLeadsToAnother(@RequestParam("Id") String id,
			@RequestParam("dislistemp") String userName) {
		Integer resp=0;
		if (userName != null && !userName.equals(" ") && !userName.trim().isEmpty() && !userName.equals("default")) {
			org.springframework.security.core.userdetails.User user = (org.springframework.security.core.userdetails.User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			logger.info("assignLeadsToAnother records : " + id);
			logger.info("assignLeadsToAnother userName : " + userName);
			User getcall = contactService.getCallername(user.getUsername());
			String loginUser = getcall.getEmp_firstname();
			logger.info("assignLeadsToAnother loginUser : " + loginUser);
			CRMUser sessionuser = (CRMUser) SecurityContextHolder.getContext()
		             .getAuthentication().getPrincipal();
			String deptname =sessionuser.getDepartment();
			if(deptname.equalsIgnoreCase("Telesales")){
				resp=	contactService.assignLeadsToAnotherUser(id, userName, loginUser);
			}else{
				resp=0;
			}
		}
		return resp.toString();
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "security/getCheck", method = RequestMethod.POST)
	@ResponseBody
	public String getcheckUsername(@ModelAttribute("employee") RegisterEmployee employee, BindingResult result) {
		logger.info("get username :" + employee.getUsername());
		String returnString = contactService.checkUsername(employee.getUsername());
		JsonObject jsonObject = new JsonObject();
		jsonObject.addProperty("returnString", returnString);
		String data = jsonObject.toString();
		return data;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/TrFeedbackForm" }, method = RequestMethod.GET)
	public String TrFeebackForm(Model model, @RequestParam(value = "Id", required = false) String Id, HttpServletRequest request) 
	{
		String datalist = contactService.getTrFeedback(Id);
		String apptDetail = midService.getBeneficiaryDetailsByTrackId(Id);
		model.addAttribute("getmodeldata", datalist);
		model.addAttribute("apptDetail", apptDetail);
		return "TrFeedbackForm";
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/TrCorpoFeedbackForm" }, method = RequestMethod.GET)
	public String TrCorpoFeebackForm(Model model, @RequestParam(value = "Id", required = false) String Id, HttpServletRequest request) 
	{
		String datalist = contactService.getTrCorpoFeedback(Id);
		String apptDetail = midService.getCorpoBeneficiaryDetailsByTrackId(Id);
		model.addAttribute("getmodeldata", datalist);
		model.addAttribute("apptDetail", apptDetail);
		return "TrCorpoFeedbackForm";
	}
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "masters/importExcelFile", method = RequestMethod.POST)
	@ResponseBody
	public String importExcelFile(@RequestParam("excelFile") MultipartFile mFile, @RequestParam Map map) {
		try {
			List<Source> fileContent = ImportExcelData .readExcelFileContents(mFile.getInputStream());
			ImportExcelData.addParameters(fileContent, map);
			if ((fileContent != null) && !(fileContent.isEmpty())) {
				contactService.saveExcelData(fileContent);
				ArrayList<Integer> errorRows = ImportExcelData.countInvalitRow(fileContent);
				if (errorRows.size() > 0) {
					return "Data imported with following row(s)in error : "
							+ errorRows
							+ ". Please check Phone No. and Email Id fields on these rows in Excel";
				}
				{
					return "Records Inserted Sucessfully";
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "Error occured while importing excel, please check excel format";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "**/NotificationPending" }, method = RequestMethod.GET)
	@ResponseBody
	public String notificationPending(@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate) {
		String count = contactService.getNotificount(startdate, enddate);
		   JsonObject jsonObject = new JsonObject();	
		   org.springframework.security.core.userdetails.User user = null;
		   if(!(SecurityContextHolder.getContext().getAuthentication().getPrincipal() instanceof String))
		   {
		       user = (org.springframework.security.core.userdetails.User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		   }
		   else
		   {
			   jsonObject.addProperty("count", count);
			   jsonObject.add("userGroup", new JsonArray());
			   return jsonObject.toString(); 
		   }
		   User userObjectDB = userDao.findByUserName(user.getUsername());
		   logger.info("userObjectDB : " + userObjectDB);
		   logger.info("userObjectDB  getUserGroupList : " + userObjectDB.getUserGroupList());
		   logger.info("user : " + user);
		   JsonArray jsonList = new JsonArray();
		   Set<String> userGroupList = userObjectDB.getUserGroupList();
		   if( userGroupList != null )
		   {
		      for(String s : userGroupList)
		      {
		   	   jsonList.add(new JsonPrimitive(s));
		      }
		   }
		   
		   jsonObject.addProperty("count", count);
		   jsonObject.add("userGroup", jsonList);
		   return jsonObject.toString();     	
		}
   @PreAuthorize("isFullyAuthenticated()")
   @RequestMapping(value={"/checkIfNotOpen.htm"},method=RequestMethod.GET)
   @ResponseBody
   public String recordTracker(@RequestParam("recordId") Integer recordId,@RequestParam(value="purpose",required=false) String purpose, Principal principal)
   {
       return contactService.checkIfNotOpen( recordId, purpose, principal);
   }
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("security/getUser")
	@ResponseBody
	public String getUser() {
		List<User> listSourth = registerServies.listUser();
		Gson gson = new GsonBuilder().excludeFieldsWithoutExposeAnnotation().serializeNulls().create();
		String aaData = gson.toJson(listSourth);
		logger.info("aaData " + aaData);
		return aaData;
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("security/getUserListData")
	@ResponseBody
	public String getUserListData() {
		List<String> usersdata =  contactService.getUserNamesList();
		String JsonUserData = new Gson().toJson(usersdata );
		return JsonUserData;
	}
	@PreAuthorize("isFullyAuthenticated()")
    @RequestMapping(value = "/pancardsep.htm", method = RequestMethod.GET)
    public ModelAndView fileUpload (HttpServletRequest request, HttpServletResponse response){
        ModelAndView mav = new ModelAndView("PanCardSeparator");
        mav.addObject("file", new FileUploadBean());
        mav.addObject("panerror","");
        return mav;         
    }
	 @PreAuthorize("isFullyAuthenticated()")
    @RequestMapping(value = "/pansepsubmit", method = RequestMethod.POST)
    @ResponseBody
    public String submitFileUpload (HttpServletRequest request, HttpServletResponse response, FileUploadBean file) 
    {
    	return accountService.separatePans(request,file);
    }
	@PreAuthorize("isFullyAuthenticated()") 
 	@RequestMapping("masters/getLoggedUsers")
	@ResponseBody
	public String getLoggedUsers(@RequestParam Map<String, String> params) {
		String action = params.get("action");
		if (action != null) {
			if (action.equalsIgnoreCase("expire")) {
				String str = "Session expired successfully!";
				if(!params.get("sess").isEmpty()) {
					System.out.println("i am going to logout"+ params.get("sess"));
					customSessionRegistry.logoutUsers(params.get("sess"));
					str =  "Session expired successfully!";
				} else {
					str =  "Please select Record to invalidate";
				}
				return str;
			}
		}	
	
		List<Object> listLoggedUsers = customSessionRegistry.getUsers();		
		String aaData = UtilityClass.convertorJson(listLoggedUsers);
		return aaData;
	}
   @InitBinder
   public void initBinder(WebDataBinder binder) {
      SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
      dateFormat.setLenient(true);
      binder.registerCustomEditor(Date.class, new CustomDateEditor(dateFormat, true));
   }
   @PreAuthorize("isFullyAuthenticated()") 
	@RequestMapping("masters/getActiveuserData")
	@ResponseBody
	public String getActiveuserData(@RequestParam("START_DATE") String startDate,
            @RequestParam("END_DATE") String endDate,
            @RequestParam("department") String department,  
            @RequestParam("updatedBy") String userName,
            @RequestParam("adminId") String loginUserName,
            @RequestParam("report_types") String report,
            @RequestParam("work_status") String work_status,
                  HttpServletRequest request) {
	 String aaData =  "";
	 aaData= UtilityClass.convertorJson(contactService.getUserDataList(startDate,endDate,department,userName,loginUserName,report,work_status));   
		return aaData;
	}
   @SuppressWarnings({ "unchecked", "rawtypes" })
   @PreAuthorize("isFullyAuthenticated()")
   @RequestMapping(value = { "**/exportActiveUserReports" }, method = RequestMethod.GET)
   public ModelAndView exportActiveUserReports(@RequestParam("START_DATE") String startDate,
           @RequestParam("END_DATE") String endDate,
           @RequestParam("department") String department,  
           @RequestParam("updatedBy") String userName,
           @RequestParam("adminId") String loginUserName,
           @RequestParam("report_types") String report,
           @RequestParam("work_status") String work_status,
                 HttpServletRequest request)
   {
	   List queryData = new ArrayList();
	   List Data = new ArrayList();
	   List finalData = new ArrayList();
	   queryData= contactService.getUserDataList(startDate,endDate,department,userName,loginUserName,report,work_status);   
	   Data.add(department);
	   Data.add(report);
	   Data.add(work_status);
	   finalData.add(Data);
	   finalData.add(queryData);
      return new ModelAndView("exportActiveUserReports", "dataExportUser", finalData);  
   }	
   @PreAuthorize("isFullyAuthenticated()") 
  	@RequestMapping("masters/getCorporateFollowupData")
  	@ResponseBody
  	public String getCorporateFollowupData(@RequestParam("START_DATE") String startDate,
             @RequestParam("END_DATE") String endDate,
            @RequestParam("recordId") String recordId,
            @RequestParam("searchBy") String searchBy,
                   HttpServletRequest request) throws JSONException {
  	   List<AllFeedback> listFollowupData = contactService.getCorporateFollowUpData(startDate,endDate,recordId,searchBy);
  			 Gson gson = new GsonBuilder().serializeNulls().create();
  			   return gson.toJson(listFollowupData);
  	   /*Gson gson = new GsonBuilder()
  		.setExclusionStrategies(new ExclusionStrategy() {
  			@Override
  			public boolean shouldSkipField(FieldAttributes f) {
  				if (f.getName().equalsIgnoreCase("AllLead")) {
  					return true;
  				} else {
  					return false;
  				}
  			}
  			@Override
  			public boolean shouldSkipClass(Class<?> clazz) {
  				return false;
  			}
  		}).serializeNulls().create();*/
  	      
  		 /*  JSONArray jRootArray = new JSONArray();
  	      for (int i = 0; i < listFollowupData.size(); i++) {
  			   AllFeedback user = (AllFeedback) listFollowupData.get(i);
  			   JSONArray arr = new JSONArray(aaData);
  			   JSONObject obj = arr.getJSONObject(i);
  			   StringBuffer sb = new StringBuffer();
  				String strng;
  				try
  				{   if(user.getCloserremark()!=null){
  				    BufferedReader bufferRead = new BufferedReader(user.getCloserremark().getCharacterStream());
  					 while ((strng=bufferRead .readLine())!=null)
  						sb.append(strng);
  					    obj.remove("closerremark");
  					    obj.put("closerremark", sb.toString());
  					    obj.put("recordid", user.getAllLead().getRecord_id());
  				    } else {
  				    	obj.remove("closerremark");
   					    obj.put("closerremark", "N/A");
   					    obj.put("recordid", user.getAllLead().getRecord_id());
  				    }
  				} 
  				catch (SQLException e)
  				{
  					e.printStackTrace();
  				}
  				catch (IOException e)
  				{
  					e.printStackTrace();
  				}
  			    jRootArray.put(obj);
  			  }
  		return jRootArray.toString();*/
  	}
  @PreAuthorize("isFullyAuthenticated()")
    @RequestMapping(value = { "**/exportCorporateFollowupReports" }, method = RequestMethod.GET)
    public ModelAndView exportCorporateFollowupReports(@RequestParam("START_DATE") String startDate,
            @RequestParam("END_DATE") String endDate,
            @RequestParam("recordId") String recordId,
            @RequestParam("searchBy") String searchBy,
            HttpServletRequest request) throws JSONException {
	  List<AllFeedback> listFollowupData = contactService.getCorporateFollowUpData(startDate,endDate,recordId,searchBy);
       return new ModelAndView("exportCorpoFollowupReports", "dataExportList", listFollowupData);  
    }
  @PreAuthorize("isFullyAuthenticated()") 
	@RequestMapping("masters/getIndusFollowupData")
	@ResponseBody
	public String getIndusFollowupData(@RequestParam("START_DATE") String startDate,
           @RequestParam("END_DATE") String endDate,
          @RequestParam("searchBy") String searchBy,
          @RequestParam("recordId") String recordId,
                 HttpServletRequest request) throws JSONException {
	   List<AllFeedback> listFollowupData = contactService.getIndusFollowUpData(startDate,endDate,searchBy,recordId);
		Gson gson = new GsonBuilder().serializeNulls().create();
		long total=Runtime.getRuntime().totalMemory();
		long heapMaxSize = Runtime.getRuntime().maxMemory();
		logger.info("total"+ total);
		logger.info("heapMaxSize"+ heapMaxSize);
		return gson.toJson(listFollowupData);
	   			
	} 
  @PreAuthorize("isFullyAuthenticated()")
  @RequestMapping(value = { "**/exportAllLeadsFollowupReports" }, method = RequestMethod.GET)
  public ModelAndView exportAllLeadsFollowupReports(@RequestParam("START_DATE") String startDate,
          @RequestParam("END_DATE") String endDate,
          @RequestParam("searchBy") String searchBy,
          @RequestParam("recordId") String recordId,
          HttpServletRequest request) throws JSONException {
	  List<AllFeedback> listFollowupData = contactService.getIndusFollowUpData(startDate,endDate,searchBy,recordId);
     return new ModelAndView("exportIndFollowupReports", "dataExportList", listFollowupData);  
  }
  @RequestMapping(value = "masters/DeleteNewsRecord", method = RequestMethod.POST)
  @ResponseBody
  public void DeleteNewsRecord(@RequestParam("recordId") String recordId){
	  contactService.deleteNewsRecord(recordId);
  }
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/TransactionReportmaster", method = RequestMethod.GET)
	@ResponseBody
	public String TransactionReportmaster(
			@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate,
			@RequestParam(value = "type", required = false) String type) {
		List<Test_HdfcviewBean> getProductMaster = contactService.getTransactionsReport(startdate, enddate, type);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(getProductMaster);
	}
	   @PreAuthorize("isFullyAuthenticated()")
	   @RequestMapping(value = { "**/exportTransactionReport" }, method = RequestMethod.GET)
	   public ModelAndView exportTransactionReportmaster(@RequestParam("startdate") String startdate,
				@RequestParam("enddate") String enddate,
				@RequestParam(value = "type", required = false) String type,
	                 HttpServletRequest request)
	   {
			List<Test_HdfcviewBean> getProductMaster = contactService.getTransactionsReport(startdate, enddate, type);
	      return new ModelAndView("exportTransactionReport", "dataTransReport", getProductMaster);  
	   }
		@PreAuthorize("isFullyAuthenticated()")
		@RequestMapping(value = "masters/importMvtData", method = RequestMethod.POST)
		@ResponseBody
		public String importExcelFilee(@RequestParam("excelFilee") MultipartFile mFile,
				@RequestParam("sourcee") String source) {
			try {
				if(source.equals("MvtDoctor")){
					List<String> repeteadData = null;
					List<Mvt_Doctor> fileContent = ImportMVTExcelData.readMvtExcelFileContents(mFile.getInputStream());
					repeteadData = contactService.saveMVTExcelData(fileContent);
					if (repeteadData == null || repeteadData.size() == 0)
					{
						return "Records Inserted Sucessfully";
					}
					else if(repeteadData.size() > 0){
						return "Following Doctors are already exist in Database please check <br>"+ repeteadData;
							
					} else {
						return "Error occured while importing excel, please check excel format";
					}
				}else if(source.equals("MvtHospital")){
					List<String> repeteadData = null;
					List<Mvt_Hospital> fileContent = ImportMVTExcelData.readHospiatlExcelFileContents(mFile.getInputStream());
					repeteadData = contactService.saveHospitalMVTExcelData(fileContent);
					if (repeteadData == null || repeteadData.size() == 0)
					{
						return "Records Inserted Sucessfully";
					}
					else if(repeteadData.size() > 0){
						return "Following Doctors are already exist in Database please check <br>"+ repeteadData;
							
					} else {
						return "Error occured while importing excel, please check excel format";
					}
				}else if(source.equals("MvtCost")){
					List<String> repeteadData = null;
					List<Mvt_Cost> fileContent = ImportMVTExcelData.readCostExcelFileContents(mFile.getInputStream());
					repeteadData = contactService.saveCostMVTExcelData(fileContent);
					if (repeteadData == null || repeteadData.size() == 0)
					{
						return "Records Inserted Sucessfully";
					}
					else if(repeteadData.size() > 0){
						return "Following Doctors are already exist in Database please check <br>"+ repeteadData;
					} else {
						return "Error occured while importing excel, please check excel format";
					}
				}
				else{
					return "Error occured while importing excel, please check excel format";
				}
			} catch (Exception e) {
				e.printStackTrace();
				return "Error occured while importing excel, please check excel format:- "+ e.getMessage();
			}
		}
	  @PreAuthorize("isFullyAuthenticated()")
		@RequestMapping(value = "**/getCostProcedure", method = RequestMethod.POST)
		@ResponseBody
		public String getCostProcedure(@RequestParam Map<String, String> params) 
		{
		String action = params.get("action");
		if(action.equals("update")){
			String recordid=params.get("RECORD_ID");
			if(recordid !=""){
				if (masterService.updateCostMaster(params)) {
					return "Record successfully updated!";
				}
			}
			else {
				return "Record Already exists";
			}
		}else if(action.equals("insert")){
			if (masterService.addMaster(params)) {
				return "Record inserted!";
			}
			else {
				return "Record Already exists";
			}
		}
		  return null;
		}
		@PreAuthorize("isFullyAuthenticated()")
		@RequestMapping("/getLeadStatusData.htm")
		@ResponseBody
		public String getListOfActiveKeywords() {
			List<LeadPriorityPojo> ListOfKeywords = masterService.getListOfActiveKeywords();
			Gson gson = new GsonBuilder().serializeNulls().create();
			return gson.toJson(ListOfKeywords);
		}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = {"/Genetics/GeneHealthCurationMaster",
			"/Genetics/GeneNutriCurationMaster", "/Genetics/GeneFoodSourcesDataMaster",
			"/Genetics/GeneHindiRef","/Genetics/GeneGlossaryMaster"}, method = RequestMethod.GET)
	public String GetGeneticeReport(Model model, HttpServletRequest request) {
		String path = request.getServletPath();
		if (path.contains("/Genetics/GeneticsReports")) {
			return "/Genetics/GeneticsReports";
		} else if (path.contains("/Genetics/GeneHealthPanelDataMaster")) {
			return "/Genetics/GeneHealthPanelDataMaster";
		} else if (path.contains("/Genetics/GeneNutriPanelDataMaster")) {
			return "/Genetics/GeneNutriPanelDataMaster";
		}
		 else if (path.contains("/Genetics/GeneHealthCurationMaster")) {
			return "/Genetics/GeneHealthCurationMaster";
		}
		 else if (path.contains("/Genetics/GeneNutriCurationMaster")) {
			return "/Genetics/GeneNutriCurationMaster";
		}
		 else if (path.contains("/Genetics/GeneFoodSourcesDataMaster")) {
				return "/Genetics/GeneFoodSourcesDataMaster";
			}
			else if (path.contains("/Genetics/GeneHindiRef")) {
				return "/Genetics/GeneHindiRef";

			}
			else if (path.contains("/Genetics/GeneGlossaryMaster")) {
				return "/Genetics/GeneGlossaryMaster";

			}
		return "/Genetics/GeneticsReports";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("Genetics/GeneHealthCurationcData")
	@ResponseBody
	public String GeneHealthCurationcData(Model model) {
		List<GeneHealthCurationcDataPojo> ListOfGenData = masterService
				.getGeneHealthCurationcData();
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ListOfGenData);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("Genetics/GeneNutriCurationcData")
	@ResponseBody
	public String GeneNutriCurationcData(Model model) {
		List<GeneNutriCurationcDataPojo> ListOfGenData = masterService
				.getGeneNutriCurationcData();
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ListOfGenData);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/getsaledonecount")
	@ResponseBody
	public String getsaledonecount(@RequestParam("record_id") Integer record_id) {
		String jsondata = new String();
		Integer CountOfStatusofsaledone=contactService.GetSalesCount(record_id);
		jsondata=CountOfStatusofsaledone.toString();
		return jsondata;
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/Addtransactionform", method = RequestMethod.POST)
	@ResponseBody
	public void Addtransactionform(@ModelAttribute Test_hdfc test_hdfc,
			HttpServletRequest request) {
	   logger.info("newtransactionform  : ");
       contactService.Addtransactionform(test_hdfc);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/DashboardGoogleReport" }, method = RequestMethod.GET)
	public String GetformData(Model model,
			@RequestParam(value = "Id", required = false) String Id,
			HttpServletRequest request) {
		List<String> listSourth = contactService.listSourTh();
		model.addAttribute("listSourth", listSourth);
		String path = request.getServletPath();
		if (path.contains("DashboardGoogleReport")) {
			return "/DashboardGoogleReport";
		}
		return path;
	}
	

@PreAuthorize("isFullyAuthenticated()")
		@RequestMapping(value = { "/getChatbotDetails" }, method = RequestMethod.GET)
		@ResponseBody
		public String getChatbotData(@RequestParam("ID") String ID) {
		   List<String> springList = contactService.getChatbotData(ID);
		 return UtilityClass.convertorJson(springList);
		}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("masters/getAutomationMobileNo")
	@ResponseBody
	public String getAutomationMobileNo() {
		
		List<IhpAutomationMobileNo> contactNo = masterService.getAutomationMobileNo();
		String aaData = UtilityClass.convertorJson(contactNo);
	    return aaData;		 
	}
	
	/*@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/getDataForContactNo")
	@ResponseBody
	public String getDataOnMobileNo(@RequestParam("record_id") String record_id) {
		List<LeadDataForPGLink> alldata = contactService.getDataOnMobileNo(record_id);
		return UtilityClass.convertorJson(alldata);
 	}*/
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/getDataForContactNo")
	@ResponseBody
	public String getDetailsOnRecordId(@RequestParam("record_id") String record_id,
			HttpServletRequest request) {
		List<LeadDetailsOnRecoedId> LeadDetailsOnRecoedId = contactService.getDataOnMobileNo(record_id);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(LeadDetailsOnRecoedId);
	}
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/SaveDetailsForPG" }, method = RequestMethod.POST)
	@ResponseBody
	public String SaveDetailsForPG(@RequestParam("recordId") String recordId,
			@RequestParam("fullname") String firstName, @RequestParam("contactNo") String contactNo,
			@RequestParam("email") String email, @RequestParam("gender") String gender, @RequestParam("age") String age,
			@RequestParam("city") String city, @RequestParam("packageName") String packageName,
			@RequestParam("bookingAmt") String bookingAmt, @RequestParam("currency") String currency, HttpServletRequest request) {

		boolean status = contactService.SaveDetailsForPG(recordId, firstName, age, gender, city,
				contactNo, email, packageName, bookingAmt,currency);
		if (status) {
			// boolean smsStatus =
			// contactService.sendSMSForPGLink(contactNo,firstName,recordId);
			// boolean emailStatus =
			// contactService.sendEmailForPGLink(email,firstName,recordId);
			/*
			 * if(smsStatus) { System.out.println("smsStatus");
			 * contactService.updateSmsDetailsForPG(recordId); }
			 */
			/*
			 * if(emailStatus) { System.out.println("emailStatus");
			 * contactService.updateEmailDetailsForPG(recordId); }
			 */
			Gson gson = new GsonBuilder().serializeNulls().create();
			return gson.toJson("SUCCESS");
		} else {
			Gson gson = new GsonBuilder().serializeNulls().create();
			return gson.toJson("FAILURE");
		}

	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/SendSMSPaymentLink")
	@ResponseBody
	public String sendSMSLink(@RequestParam("contactNo") String contactNo,@RequestParam("recordId") String recordId,@RequestParam("firstName") String firstName,@RequestParam("bookingAmt") String bookingAmt,
			HttpServletRequest request) {
		boolean smsStatus = contactService.sendSMSForPGLink(contactNo,firstName,recordId,bookingAmt);
		if (smsStatus==true) {
			//Gson gson = new GsonBuilder().serializeNulls().create();
			//return gson.toJson("SUCCESS");
			return "SUCCESS";
		} else {
			//Gson gson = new GsonBuilder().serializeNulls().create();
			//return gson.toJson("FAILURE");
			return "FAILURE";
		}
	}
		
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/SendEmailPaymentLink")
	@ResponseBody
	public String sendEmailLink(@RequestParam("email") String email,@RequestParam("recordId") String recordId,@RequestParam("firstName") String firstName,@RequestParam("bookingAmt") String bookingAmt,
			HttpServletRequest request) {
		boolean emailStatus = contactService.sendEmailForPGLink(email,firstName,recordId,bookingAmt);
		if (emailStatus == true) {
			//Gson gson = new GsonBuilder().serializeNulls().create();
			//return gson.toJson("SUCCESS");
			return "SUCCESS";
		} else {
			//Gson gson = new GsonBuilder().serializeNulls().create();
			//return gson.toJson("FAILURE");
			return "FAILURE";
		}
		
	}
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/SendWhatsAppPaymentLink")
	@ResponseBody
	public String sendWhatsAppLink(@RequestParam("contactNo") String contactNo,@RequestParam("recordId") String recordId,@RequestParam("firstName") String firstName,@RequestParam("bookingAmt") String bookingAmt,
			HttpServletRequest request) {
		boolean smsStatus = contactService.sendWhatsAppForPGLink(contactNo,firstName,recordId,bookingAmt);
		if (smsStatus == true) {
			return "SUCCESS";
		} else {
			return "FAILURE";
		}
	}
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/checkRecordIdExist")
	@ResponseBody
	public String checkRecordIdExist(@RequestParam("recordId") String recordId,
			HttpServletRequest request) {
		Object recordIdExist = contactService.checkRecordIdExist(recordId);
		if(recordIdExist == null) {
			return "";
		}
		else {
			return recordIdExist.toString();
		}
		//return recordIdExist;
		
	}
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/RE-CreateLead" }, method = RequestMethod.GET)
	public String B2BCreateLead(Model model) {
		return "/RE-CreateLead";
	}
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/submitRELead")
	@ResponseBody
	public String submitRELead(@RequestParam("clientname") String clientname,
	                           @RequestParam("contact") String contact,
	                           @RequestParam("alternate") String alternate,
	                           @RequestParam("query") String query,
	                           @RequestParam("status") String status,
	                           @RequestParam("id") String memberId,
	                           HttpServletRequest request) {

	    boolean isSaved = contactService.saveREForm(clientname, contact, alternate, query, status, memberId);

	    if (isSaved) {
	        return "Lead submitted successfully";
	    } else {
	        return "Failed to submit lead";
	    }
	}

	
	
}
