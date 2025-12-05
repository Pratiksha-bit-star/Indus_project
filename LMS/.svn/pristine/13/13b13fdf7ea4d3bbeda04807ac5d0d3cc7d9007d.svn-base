package com.indus.source.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.Serializable;
import java.math.BigDecimal;
import java.nio.file.Paths;
import java.security.Principal;
import java.sql.Clob;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.sql.rowset.serial.SerialClob;

import org.apache.log4j.Logger;
import org.hibernate.Hibernate;
import org.hibernate.Query;
import org.hibernate.ScrollableResults;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.context.ApplicationContext;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.indus.constant.UtilityClass;
import com.indus.security.CRMUser;
import com.indus.source.form.HctCreateLead;
import com.indus.source.form.Banner;
import com.indus.source.form.Burger;
import com.indus.source.form.ClientDetails;
import com.indus.source.form.CorporateCustomerFeedback;
import com.indus.source.form.FollowupTypeMaster;
import com.indus.source.form.IhpEnquiryType;
import com.indus.source.form.IhpInvalidReason;
import com.indus.source.form.LeadPriorityPojo;
import com.indus.source.form.ProcessLead;
import com.indus.source.form.Product;
import com.indus.source.form.ProductMasters;
import com.indus.source.form.Source;
import com.indus.source.form.SubStatus;
import com.indus.source.form.Test_hdfc;
import com.indus.source.model.CorporateLead;
import com.indus.source.process.AllFeedback;
import com.indus.source.process.AllLead;
import com.indus.source.process.ClobAllLead;
import com.indus.source.process.Leadprocess;
import com.indus.source.process.TRFeedback;
import com.indus.source.service.CorporateService;
import com.indus.source.service.MasterService;
import com.indus.source.service.SourceService;
import com.indus.source.utils.PopupTracker;
import com.indus.user.model.User;
import com.itextpdf.text.log.SysoCounter;

@Controller
public class CorporateController {
	@Autowired
	private SessionFactory sessionFactory;
	@Autowired
	private ApplicationContext applicationContext;
	@Autowired
	private CorporateService corporateService;
	@Autowired
	private SourceService contactService;
	@Autowired
	private SourceService sourceService;
	@Autowired
	private MasterService masterService;
	static final Logger logger = Logger.getLogger(CorporateController.class);

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/corporate/CorporateLeadReport" }, method = RequestMethod.GET)
	public String corporateleadForm(Model model) {
		logger.info("called corporateleadForm");
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		model.addAttribute("loginuser1", user.getFirstName());
		List<String> listSustatus = corporateService.listSubs();
		model.addAttribute("listsustatus", listSustatus);
		List<String> listEmp = sourceService.listEmp();
		model.addAttribute("listEmp", listEmp);
		TreeMap<String, String> listEmpUname = sourceService.listEmpUname();
		model.addAttribute("listEmpUname", listEmpUname);
		List<String> listSourth = sourceService.listSourTh();
		model.addAttribute("listSourth", listSourth);
		List<String> allcity = sourceService.cityLisy();
		model.addAttribute("allcity", allcity);
		List<String> listsour = sourceService.listNewSources();
		model.addAttribute("listsour", listsour);
		List<String> listEmp1 = new ArrayList<String>();
		for (Object o : listEmp) {
			if (o != null && o.equals("All")) {
				continue;
			}
			listEmp1.add((String) o);
		}
		model.addAttribute("distby", listEmp1);
		return "/corporate/CorporateLeadReport";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/corporate/getIndiaCorporateEnquiryStatusData")
	@ResponseBody
	public String getIndiaCorporateEnquiryStatusData(@RequestParam("corporate_lead_type") String corporate_lead_type,
			HttpServletRequest request) {
		List<String> enquiryStatus = corporateService.getIndiaCorporateEnquiryStatusData(corporate_lead_type);
		return UtilityClass.convertorJson(enquiryStatus);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/corporate/getEnquiryStatusData")
	@ResponseBody
	public String getEnquiryStatusData(HttpServletRequest request) {
		List<String> enquiryStatus = corporateService.EnquiryStatusData();
		return UtilityClass.convertorJson(enquiryStatus);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/corporate/getCityList", method = RequestMethod.GET)
	@ResponseBody
	public String getCityListForAutocomplete(@RequestParam("City") String city) {
		List<String> listCity = masterService.getCityListForAutocomplete(city);
		String aaData = UtilityClass.convertorJson(listCity);
		return aaData;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/corporate/CorporateLeadFollowUp" }, method = RequestMethod.GET)
	public String CorporateLeadFollowUp(Model model) {
		logger.info("called Corporate Lead FollowUp");

		TreeMap<String, String> listEmpUname = sourceService.listEmpUname();
		model.addAttribute("listEmpUname", listEmpUname);

		return "/corporate/CorporateLeadFollowUp";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/corporate/getCorporateLeads" }, method = RequestMethod.GET)
	@ResponseBody
	public String listAllCorporateLeads(@RequestParam("startdate") Date startdate,
			@RequestParam("enddate") Date enddate, @RequestParam("caller_name") String callername) {
		logger.info("Collecting All Corporate Leads From DB");
		logger.info("With dates : " + startdate + "" + enddate);

		List<CorporateLead> listcorporatelead = corporateService.listCorporateLeads(startdate, enddate, callername);
		String aaData = UtilityClass.convertToJsonSerializeNulls(listcorporatelead);
		return aaData;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/corporate/getCorporateLeadFollowUp" }, method = RequestMethod.GET)
	@ResponseBody
	public String getCorporateLeadFollowUp(@RequestParam("startdate") Date startdate,
			@RequestParam("enddate") Date enddate, @RequestParam("caller_name") String callername,
			HttpServletRequest request) {

		logger.info("Collecting All Corporate Lead FollowUp From DB");
		logger.info("With dates : " + startdate + "" + enddate);
		List<CorporateLead> corporateleadFollowUp = corporateService.listcorporateleadFollowUp(startdate, enddate,
				callername);
		String aaData = UtilityClass.convertToJsonSerializeNulls(corporateleadFollowUp);
		return aaData;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/corporate/exportCorporateLeadfollowup" }, method = RequestMethod.GET)
	public ModelAndView exportCorporateLeadfollowup(@RequestParam("startdate") Date startdate,
			@RequestParam("enddate") Date enddate, @RequestParam("caller_name") String callername) {

		logger.info("Exporting All Corporate Lead Feedback From DB");
		logger.info("With dates : " + startdate + "" + enddate);

		List<CorporateLead> corporateleadFollowUp = corporateService.listcorporateleadFollowUp(startdate, enddate,
				callername);
		return new ModelAndView("exportCorporateLeadFollowUp", "dataExportFollowUp", corporateleadFollowUp);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/corporate/addCorporateLead", method = RequestMethod.POST)
	@ResponseBody
	public void addCorporateLeads(@RequestParam(value = "flag", required = false) String flag,
			@ModelAttribute("newcorporatelead") ProcessLead processlead, BindingResult result) {
		logger.info("New corporate added as : " + processlead);

		logger.info("Lead date : " + processlead.getLdate());
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		AllLead allLead = new AllLead();
		Leadprocess leadproc = new Leadprocess();
		AllFeedback allFeedback = new AllFeedback();
		Timestamp sqlProdate = new Timestamp(new Date().getTime());
		Clob clob = Hibernate.createClob(processlead.getQuery());
		allFeedback.setSourth(processlead.getListSourth());
		allFeedback.setArea(processlead.getAreaname());
		allFeedback.setCloserremark(clob);
		allFeedback.setStatus(processlead.getStatus());
		allFeedback.setSubstatus(processlead.getListsustatus());
		allFeedback.setValidinvalid(processlead.getValidinvalid());
		allFeedback.setOpenclosed(processlead.getOpenclose());
		allFeedback.setCurrentdate(sqlProdate);
		allFeedback.setUpdatedBy(user.getFirstName());
		allFeedback.setValidinreason(processlead.getValidinreason());
		allFeedback.setPkg_pitched(processlead.getPkg_pitched());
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
		try {
			date = dateFormat.parse(lvaliddate);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		Timestamp sqlLdate = new Timestamp(date.getTime());
		Timestamp sqlAsdate = new Timestamp(new Date().getTime());
		logger.info("hello mobile : " + processlead.getContact() + " Email : " + processlead.getEmail() + " : "
				+ processlead.getCity());
		allLead.setLdate(sqlLdate);
		allLead.setAssigndate(sqlAsdate);
		allLead.setSource(processlead.getSource());
		allLead.setClientname(processlead.getClname());
		allLead.setContno(processlead.getContact().trim());
		allLead.setCallername(user.getFirstName());
		allLead.setCity(processlead.getCity());
		allLead.setEmail(processlead.getEmail());
		allLead.setQuery(processlead.getQuery());
		allLead.setDistruby(corporateService.getuaecorporateAdmin());
		allLead.setSourth(processlead.getListSourth());
		allLead.setNo_of_followups(1);
		allLead.setStatus(processlead.getStatus());
		allLead.setSubstatus(processlead.getListsustatus());
		clob = Hibernate.createClob(processlead.getQuery());
		allLead.setCloserremark(clob);
		allLead.setFollowdate(sqlfolodate);
		allLead.setOpenclosed(processlead.getOpenclose());
		allLead.setValidinvalid(processlead.getValidinvalid());
		allLead.setAlternateno(processlead.getAlternateno());
		allLead.setGender(processlead.getGender());
		allLead.setAge(processlead.getAge());
		allLead.setPkg_pitched(processlead.getPkg_pitched());
		allLead.setUpdatedBy_list(user.getFirstName());
		allLead.setCreatedby(user.getFirstName());
		allLead.setCorporate_lead_type(processlead.getCorpoleadtype());
		allFeedback.setUpdatedBy_list(allLead.getUpdatedBy_list());
		allFeedback.setCompanyname(processlead.getCompanyname());
		allFeedback.setContno(processlead.getContact());
		allFeedback.setEmail(processlead.getEmail());
		leadproc.setLeadtype(getLeadtype(processlead.getPageName()) + processlead.getListSourth());
		@SuppressWarnings("unused")
		String substatus = processlead.getListsustatus();
		allLead.setAssignto(corporateService.getuaecorporateAdmin());
		allLead.setCompanyname(processlead.getCompanyname());
		allLead.setEmpno(processlead.getEmpno());
		allLead.setDesignation(processlead.getDesignation());
		leadproc.setLeadtype(getLeadtype("QuickLeads") + processlead.getListSourth());
		leadproc.setQue_id(processlead.getId());
		leadproc.setProccesdate(sqlProdate);
		leadproc.setStatus(processlead.getStatus());
		leadproc.setAllLead(allLead);
		allFeedback.setAllLead(allLead);
		logger.info("get feedback : " + allFeedback.getCloserremark());
		if ("Assign To Corporate Sales".equalsIgnoreCase(processlead.getListsustatus())) {
			String emailto = processlead.getEmail();
			String userInfo = processlead.getClname() + '|' + processlead.getCompanyname() + '|'
					+ processlead.getDesignation();

			if (emailto != null && emailto.length() > 4) {
				Boolean mail = UtilityClass.callToSendEmail("CorporateIntroductionMail", processlead.getClname(),
						emailto, "www.indushealthplus.com", "CORPORATE_INTRODUCTION_MAIL", userInfo);
				if (mail) {
					logger.info("CorporateIntroductionMail sent successfully.");
				} else {
					logger.info("CorporateIntroductionMail not sent successfully.");
				}
			}
		}
		if ("Assign To Corporate Sales".equalsIgnoreCase(processlead.getListsustatus())) {
			corporateService.updateInquirytype(processlead.getId(), processlead.getCompanyname(),
					processlead.getEmpno(), "CORPORATE", processlead.getCorporate_email());
			corporateService.addUaeLeadContact(allFeedback, leadproc);
			return;
		}
		contactService.addContact(allFeedback, leadproc);
		PopupTracker tracker = (PopupTracker) applicationContext.getBean("popuptracker");
		tracker.getTrackedLeads().remove(processlead.getId());
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/corporate/exportCorporateLeads" }, method = RequestMethod.POST)
	public ModelAndView exportAgencyLeads(@RequestParam("startdate") Date startdate,
			@RequestParam("enddate") Date enddate, @RequestParam("caller_name") String callername)

	{
		logger.info("Exporting All Corporate Leads From DB");
		logger.info("With dates : " + startdate + "" + enddate);
		List<CorporateLead> alldata = corporateService.listCorporateLeads(startdate, enddate, callername);
		return new ModelAndView("excelCorporateLeads", "dataExportCorporate", alldata);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping({ "/corporate/ViewStatus" })
	public String ViewStatus(Model model, @RequestParam(value = "Id", required = false) String Id,
			HttpServletRequest request) {
		String getValidinvalid = corporateService.validinvalid(Id);
		if (corporateService.validinvalid(Id) != null) {
			getValidinvalid = getValidinvalid.toLowerCase();
		}
		List<FollowupTypeMaster> getFollowupTypes = corporateService.listFollowupTypes();
		model.addAttribute("getfollowupTypes", getFollowupTypes);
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
		String pk_pitched = null;
		String company = null;
		String empno = null;
		String contno = null;
		String designation = null;
		String coverage_location = null;
		String product = null;
		String followup_type = null;
		String no_of_followups = null;
		String ledatypecorpo = null;
		String getSubStatus[] = corporateService.checkLeadStatus(Id);
		if (getSubStatus != null) {
			subStatus = getSubStatus[0] != null ? getSubStatus[0] : "";
			openclose = getSubStatus[1] != null ? getSubStatus[1].toLowerCase() : "";
			status = getSubStatus[2] != null ? getSubStatus[2].toLowerCase() : "";
			city = getSubStatus[3] != null ? getSubStatus[3] : "";
			age = getSubStatus[4] != null ? getSubStatus[4] : "";
			email = getSubStatus[5] != null ? getSubStatus[5] : "";
			name = getSubStatus[6] != null ? getSubStatus[6] : "";
			alternateno = getSubStatus[7] != null ? getSubStatus[7] : "";
			gender = getSubStatus[8] != null ? getSubStatus[8] : "";
			area = getSubStatus[9] != null ? getSubStatus[9] : "";
			pk_pitched = getSubStatus[10] != null ? getSubStatus[10] : "";
			company = getSubStatus[11] != null ? getSubStatus[11] : "";
			empno = getSubStatus[12] != null ? getSubStatus[12] : "";
			contno = getSubStatus[13] != null ? getSubStatus[13] : "";
			designation = getSubStatus[14] != null ? getSubStatus[14] : "";
			coverage_location = getSubStatus[15] != null ? getSubStatus[15] : "";
			product = getSubStatus[16] != null ? getSubStatus[16] : "";
			followup_type = getSubStatus[17] != null ? getSubStatus[17] : "";
			no_of_followups = getSubStatus[18] != null ? getSubStatus[18] : "";
			ledatypecorpo = getSubStatus[19] != null ? getSubStatus[19] : "NormalCorporate";
		}
		model.addAttribute("ledatypecorpo", ledatypecorpo);
		List<String> allcity = sourceService.cityLisy();
		model.addAttribute("allcity", allcity);
		model.addAttribute("SubStatus", subStatus);
		model.addAttribute("openclose", openclose);
		model.addAttribute("status", status);
		model.addAttribute("fcity", city);
		model.addAttribute("clocation", coverage_location);
		model.addAttribute("fage", age);
		model.addAttribute("femail", email);
		model.addAttribute("fname", name);
		model.addAttribute("falternateno", alternateno);
		model.addAttribute("fgender", gender);
		model.addAttribute("area", area);
		model.addAttribute("pkg_pitched", pk_pitched);
		model.addAttribute("companyname", company);
		model.addAttribute("empno", empno);
		model.addAttribute("contno", contno);
		model.addAttribute("designation", designation);
		model.addAttribute("no_of_followups", no_of_followups);

		List<String> getdependIndepend = corporateService.getIndependdatalist(Id);
		model.addAttribute("product", getdependIndepend);

		if (!product.isEmpty()) {
			model.addAttribute("productdata", product);
		} else {
			model.addAttribute("productdata", "No Product");
		}
		List<String> getdepend = corporateService.getdependdatalist(Id);
		model.addAttribute("subproduct", getdepend);
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		model.addAttribute("loginuser1", user.getFirstName());
		List<IhpInvalidReason> validinvalid = contactService.ValidInvalidReson();
		model.addAttribute("reason", UtilityClass.convertorJson(validinvalid));
		String getmodeldata = corporateService.listFeedbacksForRecordIDCorp(Id);
		model.addAttribute("getmodeldata", getmodeldata);
		List<String> listSustatus = corporateService.listSubs();
		model.addAttribute("listsustatus", listSustatus);
		String inquirytypelist = corporateService.getInquiry_type(Id);
		model.addAttribute("designation", designation);
		model.addAttribute("inquirytypelist", inquirytypelist);
		String feedbackList = sourceService.listFeedbacksForRecordID(Id);
		model.addAttribute("feedbackList", feedbackList);
		return "/corporate/ViewStatus";
	}

	public String getLeadtype(String pagename) {
		if (pagename.equals("QuickLeads")) {
			return "Online-LF-";
		}
		return "Offline-LF-";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/corporate/updateCorporateFeedback", method = RequestMethod.POST)
	@ResponseBody
	public String updateCorporateFeedback(@ModelAttribute("updateLead") ProcessLead updateLead, BindingResult result) {
		logger.info("Record_Id : " + updateLead.getId());
		logger.info("Sub Status : " + updateLead.getListsustatus());
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Session session = sessionFactory.openSession();
		String status = updateLead.getOpenclose();
		logger.info("getLeadstatus " + status);
		Integer followupCount = corporateService.getFollowUpCount(updateLead.getId());
		// -------Format followUp date ----------------
		DateFormat dateFolFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
		Date date = null;
		Timestamp sqlfolodate = null;
		if (updateLead.getFdatetime() == null) {
			updateLead.setFdatetime("00:00");
		} else {
			updateLead.setFdatetime(updateLead.getFdatetime());
		}
		if (!((updateLead.getEnquiryStatus().equalsIgnoreCase("Closed- Lost,R"))
				&& ((updateLead.getStatusreason().equalsIgnoreCase("Duplicate Lead")) || (updateLead.getStatusreason()
						.equalsIgnoreCase("Three time contacted but not interested"))))) {
			if (updateLead.getFdatename() != null && !updateLead.getFdatename().isEmpty()) {
				try {
					date = dateFolFormat.parse(updateLead.getFdatename() + " " + updateLead.getFdatetime());
				} catch (ParseException e) {
					e.printStackTrace();
				}
				sqlfolodate = new Timestamp(date.getTime());
			}
		}
		DateFormat dateRenewalFormat = new SimpleDateFormat("yyyy-MM-dd");
		Timestamp sqlrenewaldate = null;
		if (updateLead.getRenewaldate() != null) {
			try {
				date = dateRenewalFormat.parse(updateLead.getRenewaldate());
			} catch (ParseException e) {
				e.printStackTrace();
			}
			sqlrenewaldate = new Timestamp(date.getTime());
		}
		// -------Format renewal date -----------------

		// ---------------- setup AllLead ---------------
		AllLead leadData = (AllLead) session.load(AllLead.class, updateLead.getId());
		logger.info("Before Update : " + leadData);
		leadData.setNo_of_followups(followupCount + 1);
		leadData.setStatus(updateLead.getStatus());
		leadData.setContno(updateLead.getContno());
		leadData.setEmail(updateLead.getEmail());
		leadData.setValidinvalid(updateLead.getValidinvalid());
		leadData.setCity(updateLead.getCity());
		leadData.setClientname(updateLead.getClname());
		leadData.setAlternateno(updateLead.getAlternateno());
		leadData.setCompanyname(updateLead.getCompanyname());
		leadData.setEmpno(updateLead.getEmpno());
		leadData.setDesignation(updateLead.getDesignation());
		leadData.setEmail(updateLead.getEmail());
		leadData.setPkg_pitched(updateLead.getPkg_pitched());
		leadData.setMo_corporate_id(updateLead.getMo_corporate_id());
		leadData.setAge(updateLead.getAge());
		leadData.setGender(updateLead.getGender());
		leadData.setPkg_pitched(updateLead.getPkg_pitched());
		Clob clob = Hibernate.createClob(updateLead.getClrname());
		leadData.setCloserremark(clob);
		leadData.setCoverage_location(updateLead.getCoverage_location());
		leadData.setProduct(updateLead.getProduct());
		leadData.setSubproduct(updateLead.getSubproduct());
		leadData.setContract_value(updateLead.getContract_value());
		String substatus = updateLead.getListsustatus();
		String[] enquiryStatusVal = updateLead.getEnquiryStatus().split(",");
		if ("D".equalsIgnoreCase(enquiryStatusVal[1])) {
			leadData.setRenewaldate(sqlrenewaldate);
		}
		leadData.setAttachment(updateLead.getAttachment());
		AllFeedback allFeedback = new AllFeedback();
		if (leadData.getUpdatedBy_list() != null) {
			String listupdatedBy = "";
			if (!leadData.getUpdatedBy_list().contains(updateLead.getCallerlist())) {
				listupdatedBy = leadData.getUpdatedBy_list() + "," + updateLead.getCallerlist();
			} else {

				listupdatedBy = leadData.getUpdatedBy_list();
			}

			leadData.setUpdatedBy_list(listupdatedBy);
			allFeedback.setUpdatedBy_list(leadData.getUpdatedBy_list());
		} else {
			leadData.setUpdatedBy_list(updateLead.getCallerlist());
			allFeedback.setUpdatedBy_list(leadData.getUpdatedBy_list());
		}
		allFeedback.setCompanyname(leadData.getCompanyname());
		// ---------------- setup Feedback ------------------
		if ((updateLead.getEnquiryStatus().equalsIgnoreCase("Closed- Lost,R"))
				&& ((updateLead.getStatusreason().equalsIgnoreCase("Duplicate Lead")) || (updateLead.getStatusreason()
						.equalsIgnoreCase("Three time contacted but not interested")))) {
			leadData.setFollowdate(null);
			allFeedback.setFollowdate(null);
			leadData.setNext_Followup_Type("Last Followup");
			allFeedback.setNext_followup_type("Last Followup");
			allFeedback.setOpenclosed("Closed- Lost");
			leadData.setOpenclosed("Closed- Lost");
			leadData.setCoverage_location(updateLead.getCoverage_location());
		} else if ((updateLead.getEnquiryStatus().equalsIgnoreCase("Closed- Lost,R"))
				&& !((updateLead.getStatusreason().equalsIgnoreCase("Duplicate Lead")) || (updateLead.getStatusreason()
						.equalsIgnoreCase("Three time contacted but not interested")))) {
			leadData.setOpenclosed("Closed- Lost");
			allFeedback.setOpenclosed("Closed- Lost");
			leadData.setFollowdate(sqlfolodate);
			allFeedback.setFollowdate(sqlfolodate);
			allFeedback.setNext_followup_type(updateLead.getNext_followup_type());
			leadData.setNext_Followup_Type(updateLead.getNext_followup_type());
		} else {
			leadData.setFollowdate(sqlfolodate);
			allFeedback.setFollowdate(sqlfolodate);
			allFeedback.setNext_followup_type(updateLead.getNext_followup_type());
			leadData.setNext_Followup_Type(updateLead.getNext_followup_type());
			leadData.setOpenclosed(updateLead.getOpenclose());
			allFeedback.setOpenclosed(updateLead.getOpenclose());
		}

		allFeedback.setSourth(leadData.getSourth());
		clob = Hibernate.createClob(updateLead.getClrname());
		allFeedback.setCloserremark(clob);
		allFeedback.setStatus(updateLead.getStatus());
		allFeedback.setContno(updateLead.getContno());
		allFeedback.setEmail(updateLead.getEmail());
		if ("Assign To Corporate Sales".equalsIgnoreCase(updateLead.getListsustatus())) {

			leadData.setDistruby(corporateService.getcorporateuser());
		} else if ("Assign To Empanelment".equalsIgnoreCase(updateLead.getListsustatus())) {
			leadData.setDistruby(corporateService.getempanelmentuser());
			if (leadData.getEmail() != null && leadData.getEmail().length() > 4) {
				Boolean CoEmpmail = UtilityClass.callToSendEmail("CorporateAndEmpanelment",
						"" + leadData.getRecord_id(), leadData.getEmail(), "www.indushealthplus.com",
						"CORPORATE_EMPANELMENT", null);
				if (CoEmpmail) {
					logger.info("CorporateMail sent successfully for " + leadData.getEmail());
				} else {
					logger.info("CorporateMail not sent successfully for " + leadData.getEmail());
				}
			}
		} else if ("Assign To Telesales".equalsIgnoreCase(updateLead.getListsustatus())) {
			leadData.setDistruby(corporateService.getTelesalesuser());
		}
		allFeedback.setSubstatus(updateLead.getListsustatus());
		allFeedback.setValidinvalid(updateLead.getValidinvalid());
		allFeedback.setCurrentdate(new Timestamp(new Date().getTime()));
		allFeedback.setAllLead(leadData);
		allFeedback.setUpdatedBy(updateLead.getCallerlist());
		allFeedback.setDepartment(user.getDepartment());
		allFeedback.setValidinreason(updateLead.getValidinreason());
		allFeedback.setArea(updateLead.getAreaname());
		allFeedback.setPkg_pitched(updateLead.getPkg_pitched());
		allFeedback.setCreationdate(new Timestamp(new Date().getTime()));
		allFeedback.setEnquiryStatus(enquiryStatusVal[0]);
		allFeedback.setFollowup_type(updateLead.getFollowup_type());
		allFeedback.setNext_followup_type(updateLead.getNext_followup_type());
		allFeedback.setProduct(updateLead.getProduct());
		allFeedback.setSubproduct(updateLead.getSubproduct());
		allFeedback.setSendTo(updateLead.getSendTo());
		allFeedback.setCc(updateLead.getCc());
		allFeedback.setSubject(updateLead.getSubject());
		allFeedback.setBody(updateLead.getBody());
		// ---------------- setup Feedback Ends ------------------
		Integer enquiryStatus = corporateService.getEquiryStatus(updateLead.getEnquiryStatus());
		allFeedback.setCompletion_percent(enquiryStatus);
		allFeedback.setStatusreason(updateLead.getStatusreason());
		allFeedback.setAttachment(updateLead.getAttachment());
		if ("D".equalsIgnoreCase(enquiryStatusVal[1])) {
			allFeedback.setRenewaldate(sqlrenewaldate);
			allFeedback.setContract_value(updateLead.getContract_value());
		}
		// Meeting Mailer
		if (updateLead.getFollowup_type().equalsIgnoreCase("Meeting")) {
			@SuppressWarnings("rawtypes")
			List listCorpoMailIds = corporateService.listCorpoMailIds();
			String emailto = listCorpoMailIds.toString();
			emailto = emailto.replace("[", "").replace("]", "");
			emailto = "shailesh.thakare@indushealthplus.com";
			String userInfo = updateLead.getClname() + '|' + updateLead.getEmail() + '|' + updateLead.getCompanyname()
					+ '|' + updateLead.getCity() + '|' + allFeedback.getFollowdate();
			Boolean mail = UtilityClass.callToSendEmail("CorporateMeetingMail", leadData.getContno(), emailto,
					"www.indushealthplus.com", "CORPORATE_MEETING_MAIL", userInfo);
			if (mail) {
				logger.info("CorporateMail sent successfully.");
			} else {
				logger.info("CorporateMail not sent successfully.");
			}
		}
		if (updateLead.getNext_followup_type().equalsIgnoreCase("Meeting")) {
			String cc = updateLead.getCc();
			String sendTo = updateLead.getSendTo();
			String subject = updateLead.getSubject();
			String body = updateLead.getBody();
			@SuppressWarnings("rawtypes")
			List listCorpoMailIds = corporateService.listCorpoMailIds();
			String emailto = listCorpoMailIds.toString();
			emailto = emailto.replace("[", "").replace("]", "");
			emailto = sendTo + "|" + cc + "|" + subject + "|" + body;
			String userInfo = updateLead.getClname() + '|' + updateLead.getEmail() + '|' + updateLead.getCompanyname()
					+ '|' + updateLead.getCity() + '|' + allFeedback.getFollowdate();
			if (emailto != null && emailto.length() > 4) {
				Boolean negomail = UtilityClass.callToSendEmail("MeetingMailerSetting", leadData.getContno(), emailto,
						"www.indushealthplus.com", "CORPORATE_NEGOTIATION_MAIL", userInfo);
				if (negomail) {
					logger.info("CorporateMail Negotiation Mail sent successfully.");
				} else {
					logger.info("CorporateMail Negotiation Mail not sent successfully.");
				}
			}
		}
		String hql = "select leadProcess from Leadprocess leadProcess where leadProcess.AllLead.record_id = :recordid";
		Leadprocess leadProcess = (Leadprocess) session.createQuery(hql).setParameter("recordid", updateLead.getId())
				.uniqueResult();
		if ("Assign To Corporate Sales".equalsIgnoreCase(updateLead.getListsustatus())
				|| "Assign To Empanelment".equalsIgnoreCase(updateLead.getListsustatus())) {
			leadData.setSubstatus(updateLead.getListsustatus());
			leadData.setCompanyname(updateLead.getCompanyname());
			leadData.setEmpno(updateLead.getEmpno());
			leadProcess.setLeadtype(getLeadtype("QuickLeads") + leadData.getSourth());
			allFeedback.setAllLead(leadData);

			corporateService.updateCorporateContact(allFeedback, leadProcess);
			return "";
		} else if ("Assign To Telesales".equalsIgnoreCase(updateLead.getListsustatus())) {
			leadData.setSubstatus(updateLead.getListsustatus());
			leadData.setCompanyname(updateLead.getCompanyname());
			leadData.setEmpno(updateLead.getEmpno());
			leadProcess.setLeadtype(getLeadtype("CorporateQuickLeads") + leadData.getSourth());
			allFeedback.setAllLead(leadData);
			Source source = new Source();
			corporateService.updateCorpContact(source, allFeedback, leadProcess);

			return "";
		}

		// ---------------- setup AllLead Ends ---------------
		// -----------------setup TR Feedback starts--------------
		if (substatus != null && substatus.equals("Payment Received")) {
			TRFeedback trFeedback = new TRFeedback();
			String orderId = "select testHdfc.record_id from Test_hdfc testHdfc where testHdfc.trackid= :trOrderId and testHdfc.result= 'CAPTURED'";
			Integer trOrderId = (Integer) session.createQuery(orderId)
					.setParameter("trOrderId", updateLead.getTrRecordID()).uniqueResult();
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
				Query query = session.createQuery(
						"select alllead.city, alllead.source from AllLead alllead where alllead.record_id = :recordid")
						.setParameter("recordid", updateLead.getId());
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
			if (substatus != null && substatus.equals("Payment Received") && updateLead.getTrRecordID() != null
					&& !updateLead.getTrRecordID().trim().isEmpty()) {
				leadProcess.setOrderId(updateLead.getTrRecordID());
			}
			if (substatus != null && substatus.equals("Sale Done") && updateLead.getTrMemberID() != null
					&& !updateLead.getTrMemberID().trim().isEmpty()) {
				leadProcess.setMemberId(updateLead.getTrMemberID());
			}
			leadProcess.setAllLead(leadData);
			contactService.addContact(allFeedback, leadProcess);
			logger.info("updated");
		} else {
			logger.info("else order id : " + updateLead.getTrRecordID());
			logger.info("else member id : " + updateLead.getTrMemberID());

			leadProcess.setStatus(status);
			if (substatus != null && substatus.equals("Payment Received") && updateLead.getTrRecordID() != null
					&& !updateLead.getTrRecordID().trim().isEmpty()) {
				leadProcess.setOrderId(updateLead.getTrRecordID());
			}
			if (substatus != null && substatus.equals("Sale Done") && updateLead.getTrMemberID() != null
					&& !updateLead.getTrMemberID().trim().isEmpty()) {
				leadProcess.setMemberId(updateLead.getTrMemberID());
			}
			contactService.updateContact(allFeedback, leadProcess);
			logger.info("updated");
		}
		session.close();
		return "";
	}

	@InitBinder
	public void initBinder(WebDataBinder binder) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		SimpleDateFormat dateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		dateFormat.setLenient(true);
		binder.registerCustomEditor(Date.class, new CustomDateEditor(dateFormat, true));
		binder.registerCustomEditor(Date.class, "REQUESTDATETIME", new CustomDateEditor(dateFormat2, true));
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/corporate/storeAttachment", headers = "Accept=image/jpeg, image/jpg, image/png, image/gif,application/pdf,text/html", method = RequestMethod.POST)
	@ResponseBody
	public void storeAttachment(@RequestParam("attachment") MultipartFile[] pdfFile) throws IOException {
		logger.info("file attchemnet controller called ");
		String newFolderPath = "C:\\";
		String newFolderName = "TOCMAT6\\webapps\\attachments";
		String spoonFeeding = newFolderPath + newFolderName;
		File pdffileToSave = new File(spoonFeeding);
		pdffileToSave.mkdirs();
		if (pdfFile != null && pdfFile.length > 0) {
			for (MultipartFile pdfile : pdfFile) {
				if (!pdfile.getOriginalFilename().equals("")) {
					try {
						File convFile = new File(pdffileToSave, pdfile.getOriginalFilename());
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
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/corporate/download", method = RequestMethod.GET)
	public void download(HttpServletResponse response, @RequestParam("filename") String fileName) throws IOException {
		String filePath = "C:\\TOCMAT6\\webapps\\attachments\\" + fileName;
		File file = new File(filePath);
		if (file.exists()) {
			try {
				InputStream is = new FileInputStream(file);
				if (is != null) {
					response.setContentType("application/octet-stream");
					response.setHeader("Content-Disposition", "attachment; filename=\"" + file.getName() + "\"");
					OutputStream os = response.getOutputStream();
					byte[] buffer = new byte[1024];
					int len;
					while ((len = is.read(buffer)) != -1) {
						os.write(buffer, 0, len);
					}
					os.flush();
					os.close();
					is.close();
				}
			} catch (FileNotFoundException e) {
				e.printStackTrace();
			}
		} else {
			PrintWriter pw = response.getWriter();
			pw.print("<html>");
			pw.print("<body>");
			pw.print("<h1>File Not Found.</h1>");
			pw.print("</body>");
			pw.print("<html>");
			pw.close();
			return;
		}
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Empanelment/exportMVTLeadfollowup" }, method = RequestMethod.GET)
	public ModelAndView exportMVTLeadfollowup(@RequestParam("startdate") Date startDate,
			@RequestParam("enddate") Date endDate,
			@RequestParam(value = "caller_name", required = false) String callerName) {
		logger.info("Exporting All MVT  Lead Feedback From DB");
		logger.info("With dates : " + startDate + " " + endDate + " Caller name: " + callerName);
		List<CorporateLead> mvtLeadFollowUp = corporateService.listMVTleadFollowUp(startDate, endDate, callerName);
		return new ModelAndView("exportMVTLeadfollowup", "MVTFollowupDataExport", mvtLeadFollowUp);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/Empanelment/MVTstoreAttachment", headers = "Accept=image/jpeg, image/jpg, image/png, image/gif,application/pdf,text/html", method = RequestMethod.POST)
	@ResponseBody
	public void MVTstoreAttachment(@RequestParam("attachment") MultipartFile[] pdfFile) throws IOException {
		logger.info("file attchemnet controller called ");
		String newFolderPath = "C:\\";
		String newFolderName = "TOCMAT6\\webapps\\attachments";
		String spoonFeeding = newFolderPath + newFolderName;
		File pdffileToSave = new File(spoonFeeding);
		pdffileToSave.mkdirs();
		if (pdfFile != null && pdfFile.length > 0) {
			for (MultipartFile pdfile : pdfFile) {
				if (!pdfile.getOriginalFilename().equals("")) {
					try {
						File convFile = new File(pdffileToSave, pdfile.getOriginalFilename());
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
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Empanelment/MVTQuickLeads" }, method = RequestMethod.GET)
	public String MVTQuickLeads(Model model) {

		return "/Empanelment/MVTQuickLeads";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/Empanelment/getMVTQuickLeads", method = RequestMethod.GET)
	@ResponseBody
	public String getMVTQuickLeads(@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate,
			@RequestParam("status") String status, @RequestParam("listEnquiryType") String listEnquiryType,
			Model model) {
		
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String Dept = user.getDepartment();
		List<LeadPriorityPojo> ListOfKeywords = masterService.getListOfActiveKeywords();
		if (status.equals("processing")) {
			if (startdate.equalsIgnoreCase(enddate)) {
				List<Source> checkDuplicateLeads = contactService.checkDuplicateLeads(startdate, enddate);
			}
			List<Source> pprocessingData = contactService.getB2BProcessingQuickLead(startdate, enddate, listEnquiryType,
					Dept);
			for (Source sourceobject : pprocessingData) {
				String enquirytype = sourceobject.getInquiryType();
				if (enquirytype.equals("MVT")) {
					String countrycode = sourceobject.getCountryCode();
					if (countrycode != null && !countrycode.isEmpty()) {
						String finalcontactno = countrycode.trim() + sourceobject.getCONTACT_NO().trim();
						sourceobject.setCONTACT_NO(finalcontactno);
					}
				}

			}
			String quickprocess = UtilityClass.convertorJson(pprocessingData);
			return quickprocess;
		}
		String listEmp = corporateService.getcorporateuser();
		model.addAttribute("listEmp", listEmp);
		List<Source> PendingData = contactService.getMVTQuickleads(startdate, enddate, listEnquiryType, Dept);
		String Keyword;
		for (Source sourceobject : PendingData) {
			String enquirytype = sourceobject.getInquiryType();
			if (enquirytype.equals("MVT")) {
				String countrycode = sourceobject.getCountryCode();
				if (countrycode != null && !countrycode.isEmpty()) {
					String finalcontactno = countrycode.trim() + sourceobject.getCONTACT_NO().trim();
					sourceobject.setCONTACT_NO(finalcontactno);
				}
			}
			Keyword = sourceobject.getUtm_term();
			if (Keyword != null && sourceobject.getSourceThrough().contains(("Quick Assistance_Google_Ads"))) {
				for (LeadPriorityPojo ListOfKeywordsoject : ListOfKeywords) {
					if ((sourceobject.getUtm_term().replaceAll("\\s", ""))
							.equalsIgnoreCase(ListOfKeywordsoject.getKeyworddetails().replaceAll("\\s", ""))) {
						sourceobject.setPagePriority(ListOfKeywordsoject.getKeywordpriority());
						break;
					}
				}
			} else if ((sourceobject.getSourceThrough() != null) && sourceobject.getSOURCE_LANDINGPAGE() != null
					&& (sourceobject.getSourceThrough().contains(("Quick Assistance_SEO")))
					&& (sourceobject.getSOURCE_LANDINGPAGE().contains("fitness-checkup-package-essentia.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("heart-checkup-package-superia.html")
							|| sourceobject.getSOURCE_LANDINGPAGE()
									.equalsIgnoreCase("master-health-checkup-package-prima.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("full-body-checkup-package-optima.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("health-checkup-package-young-couple.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("health-checkup-package-star-couple.html")
							|| sourceobject.getSOURCE_LANDINGPAGE()
									.equalsIgnoreCase("health-checkup-package-diamond-couple.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("health-checkup-package-gold-couple.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("family-health-checkup-package.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("family-health-checkup-package.html")
							|| sourceobject.getQUERY().contains("Full body check")
							|| sourceobject.getQUERY().contains("Whole body checkup")
							|| sourceobject.getQUERY().contains("Complete Body Checkup")
							|| sourceobject.getQUERY().contains("Prima Health Checkup")
							|| sourceobject.getQUERY().contains("Master Health Checkup")
							|| sourceobject.getQUERY().contains("Essential Heart Checkup")
							|| sourceobject.getQUERY().contains("Heart Check")
							|| sourceobject.getQUERY().contains("Fitness Checkup"))) {
				sourceobject.setPagePriority(1);
			} else {
				sourceobject.setPagePriority(4);
			}
			if (sourceobject.getPagePriority() == (0)) {
				sourceobject.setPagePriority(4);
			}
		}
		String aaData = UtilityClass.convertToJsonSerializeNulls(PendingData);
		return aaData;

	}

	@RequestMapping(value = "/Empanelment/MVTUpdatefeedback", method = RequestMethod.POST)
	@ResponseBody
	public void MVTUpdatefeedback(@RequestParam(value = "flag", required = false) String flag,
			@ModelAttribute("processlead") ProcessLead processlead, BindingResult result) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		AllLead allLead = new AllLead();
		Leadprocess leadProc = new Leadprocess();
		AllFeedback allFeedback = new AllFeedback();

		// Set common values
		Timestamp sqlProdate = new Timestamp(new Date().getTime());
		allFeedback.setCurrentdate(sqlProdate);
		allFeedback.setUpdatedBy(user.getFirstName());
		allFeedback.setDepartment(user.getDepartment());
		allFeedback.setCreationdate(sqlProdate);

		Clob clob = Hibernate.createClob(processlead.getQuery());
		allFeedback.setCloserremark(clob);

		// Set other feedback values
		allFeedback.setSourth(processlead.getListSourth());
		allFeedback.setArea(processlead.getAreaname());
		allFeedback.setSubstatus(processlead.getListsustatus());
		allFeedback.setCountry(processlead.getCountry());
		allFeedback.setValidinvalid("NA");
		allFeedback.setHEALTH_CARE_TYPE(processlead.getHEALTH_CARE_TYPE());
		allFeedback.setTREATMENT_COUNTRY(processlead.getTREATMENT_COUNTRY());
		allFeedback.setCOUNTRY_OF_RESIDENCE(processlead.getCOUNTRY_OF_RESIDENCE());
		allFeedback.setQuery(processlead.getQuery());
		allFeedback.setContno(processlead.getContact());
		allFeedback.setEmail(processlead.getEmail());

		// Parse follow-up date and time
		Timestamp sqlFolodate = null;
		String folldate = processlead.getFdatename();
		String folltime = processlead.getFdatetime();
		DateFormat dateFolFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
		try {
			Date date = dateFolFormat.parse(folldate + " " + folltime.trim());
			sqlFolodate = new Timestamp(date.getTime());
		} catch (ParseException e) {
			e.printStackTrace();
		}

		// Set lead values
		Timestamp sqlLdate = new Timestamp(System.currentTimeMillis()); // Use current time if parsing fails
		String lvaliddate = processlead.getLdate();
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		try {
			Date date = dateFormat.parse(lvaliddate);
			sqlLdate = new Timestamp(date.getTime());
		} catch (ParseException e) {
			e.printStackTrace();
		}
		allLead.setLdate(sqlLdate);
		allLead.setAssigndate(sqlProdate);
		allLead.setSource(processlead.getSource());
		allLead.setClientname(processlead.getClname());
		allLead.setContno(processlead.getContact().trim());
		allLead.setCallername(user.getFirstName());
		allLead.setCity(processlead.getCity());
		allLead.setEmail(processlead.getEmail());
		allLead.setSourth(processlead.getListSourth());
		allLead.setStatus(processlead.getStatus());
		allLead.setSubstatus(processlead.getListsustatus());
		allLead.setCloserremark(clob);
		allLead.setFollowdate(sqlFolodate);
		allLead.setOpenclosed(processlead.getOpenclose());
		allLead.setValidinvalid("NA");
		allLead.setHEALTH_CARE_TYPE(processlead.getHEALTH_CARE_TYPE());
		allLead.setTREATMENT_COUNTRY(processlead.getTREATMENT_COUNTRY());
		allLead.setCOUNTRY_OF_RESIDENCE(processlead.getCOUNTRY_OF_RESIDENCE());
		// Manipulate query and company name
		String query = processlead.getQuery();

		if (query.contains(",")) {
			query = query.replace(",", "");
			allLead.setQuery(query);
			allFeedback.setQuery(query);

		}
		String Openclose = processlead.getOpenclose();
		if (Openclose.contains(",")) {
			Openclose = Openclose.replace(",", "");
			allLead.setQuery(Openclose);
			allFeedback.setQuery(Openclose);

		}
		String companyName = processlead.getCompanyname();
		if (companyName.contains(",")) {
			companyName = companyName.replace(",", "");
			allLead.setCompanyname(companyName);
			allFeedback.setCompanyname(companyName);
		}

		// Set remaining lead values
		allLead.setAlternateno(processlead.getAlternateno());
		allLead.setUpdatedBy_list(user.getFirstName());
		allLead.setCreatedby(user.getFirstName());
		allLead.setCorporate_lead_type(processlead.getCorpoleadtype());
		allLead.setCountry(processlead.getCountry());
		allFeedback.setUpdatedBy_list(allLead.getUpdatedBy_list());
		leadProc.setLeadtype(getCorpLeadtype(processlead.getPageName()) + processlead.getListSourth());
		Integer CountOfStatusofsaledone = contactService.GetSalesCount(processlead.getId());
		if ("Sale done".equalsIgnoreCase(processlead.getValidinreason()) && CountOfStatusofsaledone == 0) {
			allLead.setSale_done_amount(processlead.getSale_done_amount());
		}
		String substatus = processlead.getListsustatus();

		allLead.setEmpno(processlead.getEmpno());
		allLead.setDesignation(processlead.getDesignation());
		leadProc.setLeadtype(getCorpLeadtype("CorporateQuickLeads") + processlead.getListSourth());

		leadProc.setQue_id(processlead.getId());
		leadProc.setProccesdate(sqlProdate);
		leadProc.setStatus(processlead.getStatus());
		leadProc.setAllLead(allLead);
		allFeedback.setAllLead(allLead);

		logger.info("get feedback : " + allFeedback.getCloserremark());
		if ("Assign To Corporate Sales".equalsIgnoreCase(processlead.getListsustatus())) {
			allLead.setAssignto(corporateService.getcorporateuser());
			if ("Assign To Corporate Sales".equalsIgnoreCase(processlead.getListsustatus())) {
				String emailto = processlead.getEmail();
				String userInfo = processlead.getClname() + '|' + processlead.getCompanyname() + '|'
						+ processlead.getDesignation();

				if (emailto != null && emailto.length() > 4) {
					Boolean mail = UtilityClass.callToSendEmail("CorporateIntroductionMail", processlead.getClname(),
							emailto, "www.indushealthplus.com", "CORPORATE_INTRODUCTION_MAIL", userInfo);
					if (mail) {
						logger.info("CorporateIntroductionMail sent successfully.");
					} else {
						logger.info("CorporateIntroductionMail not sent successfully.");
					}
				}

			}
			contactService.addContact(allFeedback, leadProc);
			if ("Assign To Corporate Sales".equalsIgnoreCase(processlead.getListsustatus())) {
				corporateService.updateInquirytype(processlead.getId(), processlead.getCompanyname(),
						processlead.getEmpno(), "CORPORATE", processlead.getCorporate_email());
			}

			PopupTracker tracker = (PopupTracker) applicationContext.getBean("popuptracker");
			tracker.getTrackedLeads().remove(processlead.getId());

		} else if ("Assign To Empanelment".equalsIgnoreCase(processlead.getListsustatus())) {
			allLead.setAssignto(corporateService.getempanelmentuser());
			logger.info("get feedback : " + allFeedback.getCloserremark());
			contactService.addContact(allFeedback, leadProc);
			if ("Assign To Empanelment".equalsIgnoreCase(processlead.getListsustatus())) {
				corporateService.updateInquirytype(processlead.getId(), processlead.getCompanyname(),
						processlead.getEmpno(), "CORPORATE", "NA");
			}
			PopupTracker tracker = (PopupTracker) applicationContext.getBean("popuptracker");
			tracker.getTrackedLeads().remove(processlead.getId());

		} else if ("Assign To Telesales".equalsIgnoreCase(processlead.getListsustatus())) {
			allLead.setAssignto(corporateService.getTelesalesuser());
			logger.info("get feedback : " + allFeedback.getCloserremark());
			if ("Assign To Telesales".equalsIgnoreCase(processlead.getListsustatus())) {
				corporateService.updateInquirytype(processlead.getId(), processlead.getCompanyname(),
						processlead.getEmpno(), "NORMAL", "NA");
			}
			PopupTracker tracker = (PopupTracker) applicationContext.getBean("popuptracker");
			tracker.getTrackedLeads().remove(processlead.getId());
		} else if ("Assign To MVT".equalsIgnoreCase(processlead.getListsustatus())) {
			allLead.setAssignto(corporateService.getB2Buser());
			logger.info("get feedback : " + allFeedback.getCloserremark());
			contactService.addContact(allFeedback, leadProc);
			if ("Assign To MVT".equalsIgnoreCase(processlead.getListsustatus())) {
				corporateService.updateInquirytype(processlead.getId(), processlead.getCompanyname(),
						processlead.getEmpno(), "MVT", "NA");
			}
			PopupTracker tracker = (PopupTracker) applicationContext.getBean("popuptracker");
			tracker.getTrackedLeads().remove(processlead.getId());

		}

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/Empanelment/MVTFollowupUpdateFeedback", method = RequestMethod.POST)
	@ResponseBody
	public String MVTFollowupUpdateFeedback(@ModelAttribute("updateLead") ProcessLead updateLead, BindingResult result,
			Model model) {
		logger.info("Record_Id : " + updateLead.getId());
		logger.info("Sub Status : " + updateLead.getListsustatus());
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Session session = sessionFactory.openSession();
		String status = updateLead.getOpenclose();
		logger.info("getLeadstatus " + status);
		Integer followupCount = corporateService.getFollowUpCount(updateLead.getId());
		// -------Format followUp date ----------------
		DateFormat dateFolFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
		Date date = null;
		Timestamp sqlfolodate = null;
		if (updateLead.getFdatetime() == null) {
			updateLead.setFdatetime("00:00");
		} else {
			updateLead.setFdatetime(updateLead.getFdatetime());
		}
		if (!((updateLead.getEnquiryStatus().equalsIgnoreCase("Closed- Lost,R"))
				&& ((updateLead.getStatusreason().equalsIgnoreCase("Duplicate Lead")) || (updateLead.getStatusreason()
						.equalsIgnoreCase("Three time contacted but not interested"))))) {
			if (updateLead.getFdatename() != null && !updateLead.getFdatename().isEmpty()) {
				try {
					date = dateFolFormat.parse(updateLead.getFdatename() + " " + updateLead.getFdatetime());
				} catch (ParseException e) {
					e.printStackTrace();
				}
				sqlfolodate = new Timestamp(date.getTime());
			}
		}
		DateFormat dateRenewalFormat = new SimpleDateFormat("yyyy-MM-dd");
		Timestamp sqlrenewaldate = null;
		if (updateLead.getRenewaldate() != null) {
			try {
				date = dateRenewalFormat.parse(updateLead.getRenewaldate());
			} catch (ParseException e) {
				e.printStackTrace();
			}
			sqlrenewaldate = new Timestamp(date.getTime());
		}
		// -------Format renewal date -----------------

		// ---------------- setup AllLead ---------------
		AllLead leadData = (AllLead) session.load(AllLead.class, updateLead.getId());
		logger.info("Before Update : " + leadData);
		leadData.setNo_of_followups(followupCount + 1);
		leadData.setStatus(updateLead.getStatus());
		leadData.setContno(updateLead.getContno());
		leadData.setEmail(updateLead.getEmail());
		leadData.setValidinvalid(updateLead.getValidinvalid());
		leadData.setCity(updateLead.getCity());
		leadData.setClientname(updateLead.getClname());
		leadData.setAlternateno(updateLead.getAlternateno());
		leadData.setCompanyname(updateLead.getCompanyname());
		leadData.setEmpno(updateLead.getEmpno());
		leadData.setDesignation(updateLead.getDesignation());
		leadData.setEmail(updateLead.getEmail());
		leadData.setPkg_pitched(updateLead.getPkg_pitched());
		leadData.setMo_corporate_id(updateLead.getMo_corporate_id());
		leadData.setAge(updateLead.getAge());
		leadData.setGender(updateLead.getGender());
		leadData.setPkg_pitched(updateLead.getPkg_pitched());
		Clob clob = Hibernate.createClob(updateLead.getClrname());
		leadData.setCloserremark(clob);
		leadData.setCoverage_location(updateLead.getCoverage_location());
		leadData.setProduct(updateLead.getProduct());
		leadData.setSubproduct(updateLead.getSubproduct());
		leadData.setContract_value(updateLead.getContract_value());
		leadData.setCountry(updateLead.getCountry());
		leadData.setTREATMENT_COUNTRY(updateLead.getTREATMENT_COUNTRY());

		String[] enquiryStatusVal = updateLead.getEnquiryStatus().split(",");
		/*
		 * if ("D".equalsIgnoreCase(enquiryStatusVal[1])) {
		 * leadData.setRenewaldate(sqlrenewaldate); }
		 */
		leadData.setAttachment(updateLead.getAttachment());
		leadData.setHEALTH_CARE_TYPE(updateLead.getHEALTH_CARE_TYPE());

		leadData.setQuery(updateLead.getQuery());
		AllFeedback allFeedback = new AllFeedback();
		if (leadData.getUpdatedBy_list() != null) {
			String listupdatedBy = "";
			if (!leadData.getUpdatedBy_list().contains(updateLead.getCallerlist())) {
				listupdatedBy = leadData.getUpdatedBy_list() + "," + updateLead.getCallerlist();
			} else {

				listupdatedBy = leadData.getUpdatedBy_list();
			}

			leadData.setUpdatedBy_list(listupdatedBy);
			allFeedback.setUpdatedBy_list(leadData.getUpdatedBy_list());
		} else {
			leadData.setUpdatedBy_list(updateLead.getCallerlist());
			allFeedback.setUpdatedBy_list(leadData.getUpdatedBy_list());
		}
		allFeedback.setCompanyname(leadData.getCompanyname());
		// ---------------- setup Feedback ------------------
		if ((updateLead.getEnquiryStatus().equalsIgnoreCase("Closed- Lost,R"))
				&& ((updateLead.getStatusreason().equalsIgnoreCase("Duplicate Lead")) || (updateLead.getStatusreason()
						.equalsIgnoreCase("Three time contacted but not interested")))) {
			leadData.setFollowdate(null);
			allFeedback.setFollowdate(null);
			leadData.setNext_Followup_Type("Last Followup");
			allFeedback.setNext_followup_type("Last Followup");
			allFeedback.setOpenclosed("Closed- Lost");
			leadData.setOpenclosed("Closed- Lost");
			leadData.setCoverage_location(updateLead.getCoverage_location());
		} else if ((updateLead.getEnquiryStatus().equalsIgnoreCase("Closed- Lost,R"))
				&& !((updateLead.getStatusreason().equalsIgnoreCase("Duplicate Lead")) || (updateLead.getStatusreason()
						.equalsIgnoreCase("Three time contacted but not interested")))) {
			leadData.setOpenclosed("Closed- Lost");
			allFeedback.setOpenclosed("Closed- Lost");
			leadData.setFollowdate(sqlfolodate);
			allFeedback.setFollowdate(sqlfolodate);
			allFeedback.setNext_followup_type(updateLead.getNext_followup_type());
			leadData.setNext_Followup_Type(updateLead.getNext_followup_type());
		} else {
			leadData.setFollowdate(sqlfolodate);
			allFeedback.setFollowdate(sqlfolodate);
			allFeedback.setNext_followup_type(updateLead.getNext_followup_type());
			leadData.setNext_Followup_Type(updateLead.getNext_followup_type());
			leadData.setOpenclosed(updateLead.getOpenclose());
			allFeedback.setOpenclosed(updateLead.getOpenclose());
		}

		allFeedback.setSourth(leadData.getSourth());
		clob = Hibernate.createClob(updateLead.getClrname());
		allFeedback.setCloserremark(clob);
		// allFeedback.setStatus(updateLead.getStatus());
		allFeedback.setContno(updateLead.getContno());
		allFeedback.setEmail(updateLead.getEmail());
		if ("Assign To Corporate Sales".equalsIgnoreCase(updateLead.getListsustatus())) {

			leadData.setDistruby(corporateService.getcorporateuser());
		} else if ("Assign To Empanelment".equalsIgnoreCase(updateLead.getListsustatus())) {
			leadData.setDistruby(corporateService.getempanelmentuser());
			if (leadData.getEmail() != null && leadData.getEmail().length() > 4) {
				Boolean CoEmpmail = UtilityClass.callToSendEmail("CorporateAndEmpanelment",
						"" + leadData.getRecord_id(), leadData.getEmail(), "www.indushealthplus.com",
						"CORPORATE_EMPANELMENT", null);
				if (CoEmpmail) {
					logger.info("CorporateMail sent successfully for " + leadData.getEmail());
				} else {
					logger.info("CorporateMail not sent successfully for " + leadData.getEmail());
				}
			}
		} else if ("Assign To Telesales".equalsIgnoreCase(updateLead.getListsustatus())) {
			leadData.setDistruby(corporateService.getTelesalesuser());
		} else if ("Assign To MVT".equalsIgnoreCase(updateLead.getListsustatus())) {
			leadData.setDistruby(corporateService.getTelesalesuser());
		}

		/*
		 * String Substatus=updateLead.getListsustatus();
		 * System.out.println("Substatus="+Substatus);
		 * 
		 * 
		 * if (Substatus.contains(",")) { Substatus = Substatus.replace(",", "");
		 * 
		 * allFeedback.setSubstatus(Substatus);
		 * 
		 * }
		 */

		// Now you can use the modified substatus
		// allFeedback.setSubstatus(updateLead.getListsustatus());
		String substatus = updateLead.getListsustatus();
		Set<String> uniqueSubstatusSet = new LinkedHashSet<>(Arrays.asList(substatus.split(",")));
		substatus = String.join(",", uniqueSubstatusSet);
		allFeedback.setSubstatus(substatus);
		allFeedback.setValidinvalid(updateLead.getValidinvalid());
		allFeedback.setCurrentdate(new Timestamp(new Date().getTime()));
		allFeedback.setAllLead(leadData);
		allFeedback.setUpdatedBy(updateLead.getCallerlist());
		allFeedback.setDepartment(user.getDepartment());
		allFeedback.setValidinreason(updateLead.getValidinreason());
		allFeedback.setArea(updateLead.getAreaname());
		allFeedback.setPkg_pitched(updateLead.getPkg_pitched());
		allFeedback.setCreationdate(new Timestamp(new Date().getTime()));
		allFeedback.setEnquiryStatus(enquiryStatusVal[0]);
		allFeedback.setFollowup_type(updateLead.getFollowup_type());
		allFeedback.setNext_followup_type(updateLead.getNext_followup_type());
		allFeedback.setCountry(updateLead.getCountry());
		allFeedback.setProduct(updateLead.getProduct());
		allFeedback.setSubproduct(updateLead.getSubproduct());
		allFeedback.setSendTo(updateLead.getSendTo());
		allFeedback.setCc(updateLead.getCc());
		allFeedback.setSubject(updateLead.getSubject());
		allFeedback.setBody(updateLead.getBody());
		// ---------------- setup Feedback Ends ------------------
		Integer enquiryStatus = corporateService.getEquiryStatus(updateLead.getEnquiryStatus());
		allFeedback.setCompletion_percent(enquiryStatus);
		allFeedback.setStatusreason(updateLead.getStatusreason());
		allFeedback.setAttachment(updateLead.getAttachment());
		allFeedback.setHEALTH_CARE_TYPE(updateLead.getHEALTH_CARE_TYPE());
		allFeedback.setQuery(updateLead.getQuery());
		allFeedback.setTREATMENT_COUNTRY(updateLead.getTREATMENT_COUNTRY());
		/*
		 * if ("D".equalsIgnoreCase(enquiryStatusVal[1])) {
		 * allFeedback.setRenewaldate(sqlrenewaldate);
		 * allFeedback.setContract_value(updateLead.getContract_value()); }
		 */
		// Meeting Mailer

		String hql = "select leadProcess from Leadprocess leadProcess where leadProcess.AllLead.record_id = :recordid";
		Leadprocess leadProcess = (Leadprocess) session.createQuery(hql).setParameter("recordid", updateLead.getId())
				.uniqueResult();
		if ("Assign To Corporate Sales".equalsIgnoreCase(updateLead.getListsustatus())
				|| "Assign To Empanelment".equalsIgnoreCase(updateLead.getListsustatus())) {
			leadData.setSubstatus(updateLead.getListsustatus());
			leadData.setCompanyname(updateLead.getCompanyname());
			leadData.setEmpno(updateLead.getEmpno());
			leadProcess.setLeadtype(getLeadtype("QuickLeads") + leadData.getSourth());
			allFeedback.setAllLead(leadData);

			corporateService.updateCorporateContact(allFeedback, leadProcess);
			return "";
		} else if ("Assign To Telesales".equalsIgnoreCase(updateLead.getListsustatus())) {
			leadData.setSubstatus(updateLead.getListsustatus());
			leadData.setCompanyname(updateLead.getCompanyname());
			leadData.setEmpno(updateLead.getEmpno());
			leadProcess.setLeadtype(getLeadtype("CorporateQuickLeads") + leadData.getSourth());
			allFeedback.setAllLead(leadData);
			Source source = new Source();
			corporateService.updateCorpContact(source, allFeedback, leadProcess);

			return "";
		} else if ("Assign To MVT".equalsIgnoreCase(updateLead.getListsustatus())) {
			leadData.setSubstatus(updateLead.getListsustatus());
			leadData.setCompanyname(updateLead.getCompanyname());
			leadData.setEmpno(updateLead.getEmpno());
			leadProcess.setLeadtype(getLeadtype("MVTQuickLeads") + leadData.getSourth());
			allFeedback.setAllLead(leadData);

			corporateService.updateMVTContact(allFeedback, leadProcess);
			return "";
		}

		// ---------------- setup AllLead Ends ---------------
		// -----------------setup TR Feedback starts--------------
		if (substatus != null && substatus.equals("Payment Received")) {
			TRFeedback trFeedback = new TRFeedback();
			String orderId = "select testHdfc.record_id from Test_hdfc testHdfc where testHdfc.trackid= :trOrderId and testHdfc.result= 'CAPTURED'";
			Integer trOrderId = (Integer) session.createQuery(orderId)
					.setParameter("trOrderId", updateLead.getTrRecordID()).uniqueResult();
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
				Query query = session.createQuery(
						"select alllead.city, alllead.source from AllLead alllead where alllead.record_id = :recordid")
						.setParameter("recordid", updateLead.getId());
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
			if (substatus != null && substatus.equals("Payment Received") && updateLead.getTrRecordID() != null
					&& !updateLead.getTrRecordID().trim().isEmpty()) {
				leadProcess.setOrderId(updateLead.getTrRecordID());
			}
			if (substatus != null && substatus.equals("Sale Done") && updateLead.getTrMemberID() != null
					&& !updateLead.getTrMemberID().trim().isEmpty()) {
				leadProcess.setMemberId(updateLead.getTrMemberID());
			}
			leadProcess.setAllLead(leadData);
			contactService.addContact(allFeedback, leadProcess);
			logger.info("updated");
		} else {
			logger.info("else order id : " + updateLead.getTrRecordID());
			logger.info("else member id : " + updateLead.getTrMemberID());

			leadProcess.setStatus(status);
			if (substatus != null && substatus.equals("Payment Received") && updateLead.getTrRecordID() != null
					&& !updateLead.getTrRecordID().trim().isEmpty()) {
				leadProcess.setOrderId(updateLead.getTrRecordID());
			}
			if (substatus != null && substatus.equals("Sale Done") && updateLead.getTrMemberID() != null
					&& !updateLead.getTrMemberID().trim().isEmpty()) {
				leadProcess.setMemberId(updateLead.getTrMemberID());
			}
			contactService.updateContact(allFeedback, leadProcess);
			logger.info("updated");
		}
		session.close();
		return "";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Empanelment/MVTLeadFollowUp" }, method = RequestMethod.GET)
	public String MVTLeadFollowUp(Model model) {

		logger.info("called MVT Lead FollowUp");
		TreeMap<String, String> listEmpUname = sourceService.listEmpUname();
		model.addAttribute("listEmpUname", listEmpUname);

		return "Empanelment/MVTLeadFollowUp";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Empanelment/getMVTLeadFollowUp" }, method = RequestMethod.GET)
	@ResponseBody
	public String getMVTLeadFollowUp(@RequestParam("startdate") Date startdate, @RequestParam("enddate") Date enddate,
			@RequestParam("caller_name") String callername, HttpServletRequest request) {

		logger.info("Collecting All Corporate Lead FollowUp From DB");
		logger.info("With dates : " + startdate + "" + enddate);
		List<CorporateLead> corporateleadFollowUp = corporateService.listMVTleadFollowUp(startdate, enddate,
				callername);
		String aaData = UtilityClass.convertToJsonSerializeNulls(corporateleadFollowUp);
		return aaData;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping({ "Empanelment/MVT" })
	public String MVT(Model model, @RequestParam(value = "Id", required = false) String Id,
			HttpServletRequest request) {
		return "Empanelment/MVT";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping({ "/Empanelment/MVTFollowupUpdate" })
	public String MVTFollowupUpdate(Model model, @RequestParam(value = "Id", required = false) String Id,
			HttpServletRequest request) {
		String getValidinvalid = corporateService.validinvalid(Id);
		if (corporateService.validinvalid(Id) != null) {
			getValidinvalid = getValidinvalid.toLowerCase();
		}
		List<FollowupTypeMaster> getFollowupTypes = corporateService.listFollowupTypes();
		model.addAttribute("getfollowupTypes", getFollowupTypes);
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
		String pk_pitched = null;
		String company = null;
		String empno = null;
		String contno = null;
		String designation = null;
		String coverage_location = null;
		String product = null;
		String followup_type = null;
		String no_of_followups = null;
		String ledatypecorpo = null;
		String country = null;
		String HEALTH_CARE_TYPE = null;
		String query = null;
		String TREATMENT_COUNTRY = null;

		String getSubStatus[] = corporateService.checkLeadStatus(Id);
		if (getSubStatus != null) {
			subStatus = getSubStatus[0] != null ? getSubStatus[0] : "";
			openclose = getSubStatus[1] != null ? getSubStatus[1].toLowerCase() : "";
			status = getSubStatus[2] != null ? getSubStatus[2].toLowerCase() : "";
			city = getSubStatus[3] != null ? getSubStatus[3] : "";
			age = getSubStatus[4] != null ? getSubStatus[4] : "";
			email = getSubStatus[5] != null ? getSubStatus[5] : "";
			name = getSubStatus[6] != null ? getSubStatus[6] : "";
			alternateno = getSubStatus[7] != null ? getSubStatus[7] : "";
			gender = getSubStatus[8] != null ? getSubStatus[8] : "";
			area = getSubStatus[9] != null ? getSubStatus[9] : "";
			pk_pitched = getSubStatus[10] != null ? getSubStatus[10] : "";
			company = getSubStatus[11] != null ? getSubStatus[11] : "";
			empno = getSubStatus[12] != null ? getSubStatus[12] : "";
			contno = getSubStatus[13] != null ? getSubStatus[13] : "";
			designation = getSubStatus[14] != null ? getSubStatus[14] : "";
			coverage_location = getSubStatus[15] != null ? getSubStatus[15] : "";
			product = getSubStatus[16] != null ? getSubStatus[16] : "";
			followup_type = getSubStatus[17] != null ? getSubStatus[17] : "";
			no_of_followups = getSubStatus[18] != null ? getSubStatus[18] : "";
			ledatypecorpo = getSubStatus[19] != null ? getSubStatus[19] : "NormalCorporate";
			country = getSubStatus[20] != null ? getSubStatus[20] : "";
			HEALTH_CARE_TYPE = getSubStatus[21] != null ? getSubStatus[21] : "";
			query = getSubStatus[22] != null ? getSubStatus[22] : "";
			TREATMENT_COUNTRY = getSubStatus[23] != null ? getSubStatus[23] : "";
		}
		model.addAttribute("ledatypecorpo", ledatypecorpo);
		List<String> allcity = sourceService.cityLisy();
		model.addAttribute("allcity", allcity);
		model.addAttribute("SubStatus", subStatus);
		model.addAttribute("openclose", openclose);
		model.addAttribute("status", status);
		model.addAttribute("fcity", city);
		model.addAttribute("clocation", coverage_location);
		model.addAttribute("fage", age);
		model.addAttribute("femail", email);
		model.addAttribute("fname", name);
		model.addAttribute("falternateno", alternateno);
		model.addAttribute("fgender", gender);
		model.addAttribute("area", area);
		model.addAttribute("pkg_pitched", pk_pitched);
		model.addAttribute("companyname", company);
		model.addAttribute("empno", empno);
		model.addAttribute("contno", contno);
		model.addAttribute("designation", designation);
		model.addAttribute("no_of_followups", no_of_followups);
		model.addAttribute("country", country);
		model.addAttribute("TREATMENT_COUNTRY", TREATMENT_COUNTRY);
		

		List<String> getdependIndepend = corporateService.getIndependdatalist(Id);
		model.addAttribute("product", getdependIndepend);

		if (!product.isEmpty()) {
			model.addAttribute("productdata", product);
		} else {
			model.addAttribute("productdata", "No Product");
		}
		List<String> getdepend = corporateService.getdependdatalist(Id);
		model.addAttribute("subproduct", getdepend);
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		model.addAttribute("loginuser1", user.getFirstName());
		List<IhpInvalidReason> validinvalid = contactService.ValidInvalidReson();
		model.addAttribute("reason", UtilityClass.convertorJson(validinvalid));
		String getmodeldata = corporateService.listFeedbacksForRecordIDCorp(Id);
		model.addAttribute("getmodeldata", getmodeldata);
		List<String> listSustatus = corporateService.listSubs();
		model.addAttribute("listsustatus", listSustatus);
		String inquirytypelist = corporateService.getInquiry_type(Id);
		model.addAttribute("designation", designation);
		model.addAttribute("inquirytypelist", inquirytypelist);
		model.addAttribute("HEALTH_CARE_TYPE", HEALTH_CARE_TYPE);
		model.addAttribute("product", query);
		String feedbackList = sourceService.listFeedbacksForRecordID(Id);
		model.addAttribute("feedbackList", feedbackList);
		return "Empanelment/MVTFollowupUpdate";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Empanelment/LeadReports" }, method = RequestMethod.GET)
	public String empanelmentleadForm(Model model) {
		logger.info("called empanelmentleadForm");
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		model.addAttribute("loginuser1", user.getFirstName());
		List<String> listSustatus = corporateService.listSubs();
		model.addAttribute("listsustatus", listSustatus);
		List<String> listEmp = sourceService.listEmp();
		model.addAttribute("listEmp", listEmp);
		TreeMap<String, String> listEmpUname = new TreeMap<String, String>();
		listEmpUname = corporateService.listEmpUname();
		listEmpUname.put("All", "all");
		model.addAttribute("listEmpUname", listEmpUname);
		List<String> listSourth = sourceService.listSourTh();
		model.addAttribute("listSourth", listSourth);
		List<String> allcity = sourceService.cityLisy();
		model.addAttribute("allcity", allcity);
		List<String> listsour = sourceService.listNewSources();
		model.addAttribute("listsour", listsour);
		List<String> listEmp1 = new ArrayList<String>();
		for (Object o : listEmp) {
			if (o != null && o.equals("All")) {
				continue;
			}
			listEmp1.add((String) o);
		}
		model.addAttribute("distby", listEmp1);
		return "/Empanelment/LeadReports";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Empanelment/MVTLeadReports" }, method = RequestMethod.GET)
	public String mvtleadForm(Model model) {
		logger.info("called empanelmentleadForm");
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		model.addAttribute("loginuser1", user.getFirstName());
		List<String> listSustatus = corporateService.listSubs();
		model.addAttribute("listsustatus", listSustatus);
		List<String> listEmp = sourceService.listEmp();
		model.addAttribute("listEmp", listEmp);
		TreeMap<String, String> listEmpUname = new TreeMap<String, String>();
		listEmpUname = corporateService.listEmpUname();
		listEmpUname.put("All", "all");
		model.addAttribute("listEmpUname", listEmpUname);
		List<String> listSourth = sourceService.listSourTh();
		model.addAttribute("listSourth", listSourth);
		List<String> allcity = sourceService.cityLisy();
		model.addAttribute("allcity", allcity);
		List<String> listsour = sourceService.listNewSources();
		model.addAttribute("listsour", listsour);
		List<String> listEmp1 = new ArrayList<String>();
		for (Object o : listEmp) {
			if (o != null && o.equals("All")) {
				continue;
			}
			listEmp1.add((String) o);
		}
		model.addAttribute("distby", listEmp1);
		return "/Empanelment/MVTLeadReports";

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Empanelment /getEmpanelmentLeads" }, method = RequestMethod.GET)
	@ResponseBody
	public String getEmpanelmentLeads(@RequestParam("startdate") Date startdate, @RequestParam("enddate") Date enddate,
			@RequestParam("caller_name") String callername) {
		logger.info("Collecting All Empanelment Leads From DB");
		logger.info("With dates : " + startdate + "" + enddate);
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		TreeMap<String, String> listEmpUname = corporateService.listEmpUname();
		List<String> deptUsersList = new ArrayList<String>(listEmpUname.keySet());
		deptUsersList.remove(user.getFirstName());
		String distrName = corporateService.getempanelmentuser();
		String usersList = deptUsersList.toString().replaceAll("\\[|\\]", "");
		String splitted[] = usersList.split(",");
		StringBuffer sb = new StringBuffer();
		String retrieveData = "";
		for (int i = 0; i < splitted.length; i++) {
			retrieveData = splitted[i];
			if ((retrieveData.trim()).length() > 0) {
				if (i != 0) {
					sb.append(",");
				}
				sb.append(retrieveData.trim());
			}
		}
		if (sb.toString().indexOf(",") != -1) {
			usersList = sb.toString().replaceAll(",", "','");
		}
		List<CorporateLead> listempanelmentlead = corporateService.listEmpanelmentLeads(startdate, enddate, callername,
				usersList, distrName);
		String aaData = UtilityClass.convertToJsonSerializeNulls(listempanelmentlead);
		return aaData;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Empanelment /getMVTLeads" }, method = RequestMethod.GET)
	@ResponseBody
	public String getMVTLeads(@RequestParam("startdate") Date startdate, @RequestParam("enddate") Date enddate,
			@RequestParam("caller_name") String callername) {
		logger.info("Collecting All MVT Leads From DB");
		logger.info("With dates : " + startdate + "" + enddate);
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		TreeMap<String, String> listEmpUname = corporateService.listEmpUname();
		List<String> deptUsersList = new ArrayList<String>(listEmpUname.keySet());
		deptUsersList.remove(user.getFirstName());
		String distrName = corporateService.getempanelmentuser();
		String usersList = deptUsersList.toString().replaceAll("\\[|\\]", "");
		String splitted[] = usersList.split(",");
		StringBuffer sb = new StringBuffer();
		String retrieveData = "";
		for (int i = 0; i < splitted.length; i++) {
			retrieveData = splitted[i];
			if ((retrieveData.trim()).length() > 0) {
				if (i != 0) {
					sb.append(",");
				}
				sb.append(retrieveData.trim());
			}
		}
		if (sb.toString().indexOf(",") != -1) {
			usersList = sb.toString().replaceAll(",", "','");
		}
		List<CorporateLead> listMVTlead = corporateService.listMVTLeads(startdate, enddate, callername, usersList,
				distrName);
		String aaData = UtilityClass.convertToJsonSerializeNulls(listMVTlead);
		return aaData;
	}

	@RequestMapping(value = "/Empanelment/addEmpanelmentLead", method = RequestMethod.POST)
	@ResponseBody
	public void addEmpanelmentLead(@RequestParam(value = "flag", required = false) String flag,
			@ModelAttribute("newcorporatelead") ProcessLead processlead, BindingResult result) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		AllLead allLead = new AllLead();
		Leadprocess leadproc = new Leadprocess();
		AllFeedback allFeedback = new AllFeedback();
		Timestamp sqlProdate = new Timestamp(new Date().getTime());
		Clob clob = Hibernate.createClob(processlead.getClrname());
		allFeedback.setSourth(processlead.getListSourth());
		allFeedback.setArea(processlead.getAreaname());
		allFeedback.setCloserremark(clob);
		allFeedback.setStatus(processlead.getStatus());
		allFeedback.setSubstatus(processlead.getListsustatus());
		allFeedback.setValidinvalid(processlead.getValidinvalid());
		allFeedback.setOpenclosed(processlead.getOpenclose());
		allFeedback.setCurrentdate(sqlProdate);
		allFeedback.setUpdatedBy(user.getFirstName());// processlead.getCallerlist()
		allFeedback.setValidinreason(processlead.getValidinreason());
		allFeedback.setPkg_pitched(processlead.getPkg_pitched());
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
		try {
			date = dateFormat.parse(lvaliddate);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		Timestamp sqlLdate = new Timestamp(date.getTime());
		Timestamp sqlAsdate = new Timestamp(new Date().getTime());
		logger.info("hello mobile : " + processlead.getContact() + " Email : " + processlead.getEmail() + " : "
				+ processlead.getCity());
		allLead.setLdate(sqlLdate);
		allLead.setAssigndate(sqlAsdate);
		allLead.setSource(processlead.getSource());
		allLead.setClientname(processlead.getClname());
		allLead.setContno(processlead.getContact().trim());
		allLead.setCallername(user.getFirstName());
		allLead.setCity(processlead.getCity());
		allLead.setEmail(processlead.getEmail());
		allLead.setQuery(processlead.getQuery());
		allLead.setDistruby(corporateService.getempanelmentuser());
		allLead.setSourth(processlead.getListSourth());
		allLead.setNo_of_followups(1);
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
		allLead.setUpdatedBy_list(user.getFirstName());
		allLead.setCreatedby(user.getFirstName());
		allFeedback.setUpdatedBy_list(allLead.getUpdatedBy_list());
		allFeedback.setCompanyname(processlead.getCompanyname());
		leadproc.setLeadtype(getLeadtype(processlead.getPageName()) + processlead.getListSourth());
		String substatus = processlead.getListsustatus();
		String Mailsubtype = processlead.getMail_sub_type();
		String subMailType = substatus.trim() + '|' + Mailsubtype;
		if ("Assign To Insurance".equalsIgnoreCase(processlead.getListsustatus())) {
			allLead.setAssignto(corporateService.getempanelmentuser());
			allLead.setCompanyname(processlead.getCompanyname());
			allLead.setEmpno(processlead.getEmpno());
			allLead.setDesignation(processlead.getDesignation());
			leadproc.setLeadtype(getLeadtype("QuickLeads") + processlead.getListSourth());
		}
		leadproc.setQue_id(processlead.getId());
		leadproc.setProccesdate(sqlProdate);
		leadproc.setStatus(processlead.getStatus());
		leadproc.setAllLead(allLead);
		allFeedback.setAllLead(allLead);
		logger.info("get feedback : " + allFeedback.getCloserremark());
		if ("Assign To Insurance".equalsIgnoreCase(processlead.getListsustatus())) {
			corporateService.addEmpanelmentContact(allFeedback, leadproc);
			return;
		}
		contactService.addContact(allFeedback, leadproc);
		if ("Assign To Insurance".equalsIgnoreCase(processlead.getListsustatus())) {
			corporateService.updateInquirytype(processlead.getId(), processlead.getCompanyname(),
					processlead.getEmpno(), "CORPORATE", "NA");
		}
		PopupTracker tracker = (PopupTracker) applicationContext.getBean("popuptracker");
		tracker.getTrackedLeads().remove(processlead.getId());
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Empanelment/getEnquiryStatus")
	@ResponseBody
	public String getEnquiryStatus(HttpServletRequest request) {
		List<String> enquiryStatus = corporateService.EnquiryStatusData();
		return UtilityClass.convertorJson(enquiryStatus);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping({ "/Empanelment/UpdateFeedback" })
	public String UpdateFeedback(Model model, @RequestParam(value = "Id", required = false) String Id,
			HttpServletRequest request) {

		String getValidinvalid = corporateService.validinvalid(Id);
		if (corporateService.validinvalid(Id) != null) {
			getValidinvalid = getValidinvalid.toLowerCase();
		}
		List<FollowupTypeMaster> getFollowupTypes = corporateService.listFollowupTypes();
		model.addAttribute("getfollowupTypes", getFollowupTypes);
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
		String pk_pitched = null;
		String company = null;
		String empno = null;
		String contno = null;
		String designation = null;
		String coverage_location = null;
		String product = null;
		String followup_type = null;
		String no_of_followups = null;
		// String quote_send_date=null;
		String getSubStatus[] = corporateService.checkLeadStatus(Id);
		if (getSubStatus != null) {
			subStatus = getSubStatus[0] != null ? getSubStatus[0] : "";
			openclose = getSubStatus[1] != null ? getSubStatus[1].toLowerCase() : "";
			status = getSubStatus[2] != null ? getSubStatus[2].toLowerCase() : "";
			city = getSubStatus[3] != null ? getSubStatus[3] : "";
			age = getSubStatus[4] != null ? getSubStatus[4] : "";
			email = getSubStatus[5] != null ? getSubStatus[5] : "";
			name = getSubStatus[6] != null ? getSubStatus[6] : "";
			alternateno = getSubStatus[7] != null ? getSubStatus[7] : "";
			gender = getSubStatus[8] != null ? getSubStatus[8] : "";
			area = getSubStatus[9] != null ? getSubStatus[9] : "";
			pk_pitched = getSubStatus[10] != null ? getSubStatus[10] : "";
			company = getSubStatus[11] != null ? getSubStatus[11] : "";
			empno = getSubStatus[12] != null ? getSubStatus[12] : "";
			contno = getSubStatus[13] != null ? getSubStatus[13] : "";
			designation = getSubStatus[14] != null ? getSubStatus[14] : "";
			coverage_location = getSubStatus[15] != null ? getSubStatus[15] : "";
			product = getSubStatus[16] != null ? getSubStatus[16] : "";
			followup_type = getSubStatus[17] != null ? getSubStatus[17] : "";
			no_of_followups = getSubStatus[18] != null ? getSubStatus[18] : "";
			// quote_send_date = getSubStatus[18] != null ? getSubStatus[18] : "";
		}
		List<String> allcity = sourceService.cityLisy();
		model.addAttribute("allcity", allcity);
		model.addAttribute("SubStatus", subStatus);
		model.addAttribute("openclose", openclose);
		model.addAttribute("status", status);
		model.addAttribute("fcity", city);
		model.addAttribute("clocation", coverage_location);
		model.addAttribute("fage", age);
		model.addAttribute("femail", email);
		model.addAttribute("fname", name);
		model.addAttribute("falternateno", alternateno);
		model.addAttribute("fgender", gender);
		model.addAttribute("area", area);
		// model.addAttribute("quote_send_date", quote_send_date);
		model.addAttribute("pkg_pitched", pk_pitched);
		model.addAttribute("companyname", company);
		model.addAttribute("empno", empno);
		model.addAttribute("contno", contno);
		model.addAttribute("designation", designation);
		model.addAttribute("no_of_followups", no_of_followups);

		List<String> getdependIndepend = corporateService.getIndependdatalist(Id);
		model.addAttribute("product", getdependIndepend);
		if (!product.isEmpty()) {
			model.addAttribute("productdata", product);
		} else {
			model.addAttribute("productdata", "No Product");
		}
		List<String> getdepend = corporateService.getdependdatalist(Id);
		model.addAttribute("subproduct", getdepend);
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		model.addAttribute("loginuser1", user.getFirstName());
		List<IhpInvalidReason> validinvalid = contactService.ValidInvalidReson();
		model.addAttribute("reason", UtilityClass.convertorJson(validinvalid));
		String getmodeldata = corporateService.listFeedbacksForRecordID(Id);
		model.addAttribute("getmodeldata", getmodeldata);
		List<String> listSustatus = corporateService.listSubs();
		model.addAttribute("listsustatus", listSustatus);
		String inquirytypelist = corporateService.getInquiry_type(Id);
		model.addAttribute("designation", designation);
		model.addAttribute("inquirytypelist", inquirytypelist);
		String feedbackList = sourceService.listFeedbacksForRecordID(Id);
		model.addAttribute("feedbackList", feedbackList);
		return "/Empanelment/UpdateFeedback";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/Empanelment/EmplstoreAttachment", headers = "Accept=image/jpeg, image/jpg, image/png, image/gif,application/pdf,text/html", method = RequestMethod.POST)
	@ResponseBody
	public void EmplstoreAttachment(@RequestParam("attachment") MultipartFile[] pdfFile) throws IOException {
		logger.info("file attchemnet controller called ");
		String newFolderPath = "C:\\";
		String newFolderName = "Empanelment\\attachments\\";
		String spoonFeeding = newFolderPath + newFolderName;
		File pdffileToSave = new File(spoonFeeding);
		pdffileToSave.mkdirs();
		if (pdfFile != null && pdfFile.length > 0) {
			for (MultipartFile pdfile : pdfFile) {
				if (!pdfile.getOriginalFilename().equals("")) {
					try {
						File convFile = new File(pdffileToSave, pdfile.getOriginalFilename());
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
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/Empanelment/updateEmplFeedback", method = RequestMethod.POST)
	@ResponseBody
	public String updateEmplFeedback(@ModelAttribute("updateLead") ProcessLead updateLead, BindingResult result) {
		logger.info("Record_Id : " + updateLead.getId());
		logger.info("Sub Status : " + updateLead.getListsustatus());
		logger.info("Follow update : " + updateLead.getFdatename());
		logger.info("Status : " + updateLead.getStatus());
		logger.info("Open : " + updateLead.getOpenclose());
		logger.info("City : " + updateLead.getCitylist());
		logger.info("Area : " + updateLead.getAreaname());
		logger.info("valid : " + updateLead.getValidinvalid());
		logger.info("Remark : " + updateLead.getClrname());
		logger.info("Caller name : " + updateLead.getCallerlist());
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Session session = sessionFactory.openSession();
		String status = updateLead.getOpenclose();
		logger.info("getLeadstatus " + status);

		DateFormat dateFolFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
		DateFormat dateRenewalFormat = new SimpleDateFormat("yyyy-MM-dd");
		Date date = null;
		Timestamp sqlfolodate = null;
		Timestamp sqlrenewaldate = null;

		// ------- Format follow-up date ----------------
		/*
		 * if (updateLead.getFdatename() != null && !updateLead.getFdatename().isEmpty()
		 * && updateLead.getFdatetime() != null && !updateLead.getFdatetime().isEmpty())
		 * { try { date = dateFolFormat.parse(updateLead.getFdatename() + " " +
		 * updateLead.getFdatetime()); sqlfolodate = new Timestamp(date.getTime()); }
		 * catch (ParseException e) { e.printStackTrace(); } }
		 */
		if (updateLead.getFdatename() != null && !updateLead.getFdatename().isEmpty()
				&& updateLead.getFdatetime() != null && !updateLead.getFdatetime().isEmpty()) {
			try {
				date = dateFolFormat.parse(updateLead.getFdatename() + " " + updateLead.getFdatetime());
				sqlfolodate = new Timestamp(date.getTime());
			} catch (ParseException e) {
				e.printStackTrace();
			}
		} else {
			// Set current date and time as default
			date = new Date();
			sqlfolodate = new Timestamp(date.getTime());

		}
		// ------- Format renewal date ----------------
		if (updateLead.getRenewaldate() != null && !updateLead.getRenewaldate().isEmpty()) {
			try {
				date = dateRenewalFormat.parse(updateLead.getRenewaldate());
				sqlrenewaldate = new Timestamp(date.getTime());
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		DateFormat dateFolFormat1 = new SimpleDateFormat("yyyy-MM-dd ");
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

		// -------Format renewal date -----------------
		Integer followupCount = corporateService.getFollowUpCount(updateLead.getId());
		// ---------------- setup AllLead ---------------
		AllLead leadData = (AllLead) session.load(AllLead.class, updateLead.getId());
		logger.info("Before Update : " + leadData);
		leadData.setQuote_send_date(sqlQuodate);
		leadData.setSubstatus(updateLead.getListsustatus());
		leadData.setNo_of_followups(followupCount + 1);
		leadData.setStatus(updateLead.getStatus());
		leadData.setOpenclosed(updateLead.getOpenclose());
		leadData.setValidinvalid(updateLead.getValidinvalid());
		leadData.setCity(updateLead.getCity());
		leadData.setClientname(updateLead.getClname());
		leadData.setAlternateno(updateLead.getAlternateno());
		leadData.setCompanyname(updateLead.getCompanyname());
		leadData.setEmpno(updateLead.getEmpno());
		leadData.setDesignation(updateLead.getDesignation());
		leadData.setEmail(updateLead.getEmail());
		leadData.setPkg_pitched(updateLead.getPkg_pitched());
		leadData.setMo_corporate_id(updateLead.getMo_corporate_id());
		leadData.setAge(updateLead.getAge());
		leadData.setGender(updateLead.getGender());
		leadData.setPkg_pitched(updateLead.getPkg_pitched());
		Clob clob = Hibernate.createClob(updateLead.getClrname());
		leadData.setCloserremark(clob);
		leadData.setCoverage_location(updateLead.getCoverage_location());
		leadData.setProduct(updateLead.getProduct());
		leadData.setSubproduct(updateLead.getSubproduct());
		leadData.setContract_value(updateLead.getContract_value());
		String substatus = updateLead.getListsustatus();
		String[] enquiryStatusVal = updateLead.getEnquiryStatus().split(",");
		// String valueToShow = enquiryStatusVal[0];
		if ("D".equalsIgnoreCase(enquiryStatusVal[1])) {
			leadData.setRenewaldate(sqlrenewaldate);
		}
		leadData.setAttachment(updateLead.getAttachment());
		AllFeedback allFeedback = new AllFeedback();
		if (leadData.getUpdatedBy_list() != null) {
			String listupdatedBy = "";
			if (!leadData.getUpdatedBy_list().contains(updateLead.getCallerlist())) {
				listupdatedBy = leadData.getUpdatedBy_list() + "," + updateLead.getCallerlist();
			} else {

				listupdatedBy = leadData.getUpdatedBy_list();
			}
			leadData.setUpdatedBy_list(listupdatedBy);
			allFeedback.setUpdatedBy_list(leadData.getUpdatedBy_list());
		} else {
			leadData.setUpdatedBy_list(updateLead.getCallerlist());
			allFeedback.setUpdatedBy_list(leadData.getUpdatedBy_list());
		}
		allFeedback.setCompanyname(leadData.getCompanyname());

		if ((updateLead.getEnquiryStatus().equalsIgnoreCase("Closed- Lost,R"))
				&& ((updateLead.getStatusreason().equalsIgnoreCase("Duplicate Lead")) || (updateLead.getStatusreason()
						.equalsIgnoreCase("Three time contacted but not interested")))) {
			leadData.setFollowdate(null);
			allFeedback.setFollowdate(null);
			leadData.setNext_Followup_Type("Last Followup");
			allFeedback.setNext_followup_type("Last Followup");
		} else {
			leadData.setFollowdate(sqlfolodate);
			allFeedback.setFollowdate(sqlfolodate);
			allFeedback.setNext_followup_type(updateLead.getNext_followup_type());
			leadData.setNext_Followup_Type(updateLead.getNext_followup_type());
		}
		allFeedback.setSourth(leadData.getSourth());
		allFeedback.setQuote_send_date(sqlQuodate);
		clob = Hibernate.createClob(updateLead.getClrname());
		allFeedback.setCloserremark(clob);
		allFeedback.setStatus(updateLead.getStatus());
		allFeedback.setSubstatus(updateLead.getListsustatus());
		allFeedback.setValidinvalid(updateLead.getValidinvalid());
		allFeedback.setOpenclosed(updateLead.getOpenclose());
		allFeedback.setCurrentdate(new Timestamp(new Date().getTime()));
		allFeedback.setAllLead(leadData);
		allFeedback.setUpdatedBy(updateLead.getCallerlist());
		allFeedback.setDepartment(user.getDepartment());
		allFeedback.setValidinreason(updateLead.getValidinreason());
		allFeedback.setArea(updateLead.getAreaname());
		allFeedback.setPkg_pitched(updateLead.getPkg_pitched());
		allFeedback.setCreationdate(new Timestamp(new Date().getTime()));
		allFeedback.setEnquiryStatus(enquiryStatusVal[0]);
		allFeedback.setFollowup_type(updateLead.getFollowup_type());
		allFeedback.setProduct(updateLead.getProduct());
		allFeedback.setSubproduct(updateLead.getSubproduct());
		allFeedback.setSendTo(updateLead.getSendTo());
		allFeedback.setCc(updateLead.getCc());
		allFeedback.setSubject(updateLead.getSubject());
		allFeedback.setBody(updateLead.getBody());
		// ---------------- setup Feedback Ends ------------------
		Integer enquiryStatus = corporateService.getEquiryStatus(updateLead.getEnquiryStatus());
		allFeedback.setCompletion_percent(enquiryStatus);
		allFeedback.setStatusreason(updateLead.getStatusreason());
		allFeedback.setAttachment(updateLead.getAttachment());
		if ("D".equalsIgnoreCase(enquiryStatusVal[1])) {
			allFeedback.setRenewaldate(sqlrenewaldate);
			allFeedback.setContract_value(updateLead.getContract_value());
		}
		String hql = "select leadProcess from Leadprocess leadProcess where leadProcess.AllLead.record_id = :recordid";
		Leadprocess leadProcess = (Leadprocess) session.createQuery(hql).setParameter("recordid", updateLead.getId())
				.uniqueResult();
		String singleValue = updateLead.getListsustatus();
		String position[] = singleValue.split(",");
		String selectedValue = position[0];
		allFeedback.setSubstatus(selectedValue);
		if ("Assign To Corporate Sales".equalsIgnoreCase(updateLead.getListsustatus())) {
			leadData.setSubstatus(updateLead.getListsustatus());
			leadData.setCompanyname(updateLead.getCompanyname());
			leadData.setEmpno(updateLead.getEmpno());
			leadProcess.setLeadtype(getCorpLeadtype("CorporateQuickLeads") + leadData.getSourth());
			allFeedback.setAllLead(leadData);
			corporateService.updateCorporateContact(allFeedback, leadProcess);
			Boolean CoEmpmail = UtilityClass.callToSendEmail("CorporateAndEmpanelment", "" + leadData.getRecord_id(),
					leadData.getEmail(), "www.indushealthplus.com", "CORPORATE_EMPANELMENT", null);
			if (CoEmpmail) {
				logger.info("CorporateMail sent successfully for " + leadData.getEmail());
			} else {
				logger.info("CorporateMail not sent successfully for " + leadData.getEmail());
			}
			return "";
		} else if ("Assign To Empanelment".equalsIgnoreCase(updateLead.getListsustatus())) {
			leadData.setSubstatus(updateLead.getListsustatus());
			leadData.setCompanyname(updateLead.getCompanyname());
			leadData.setEmpno(updateLead.getEmpno());
			leadProcess.setLeadtype(getCorpLeadtype("CorporateQuickLeads") + leadData.getSourth());
			allFeedback.setAllLead(leadData);
			corporateService.updateCorporateContact(allFeedback, leadProcess);
			Boolean CoEmpmail = UtilityClass.callToSendEmail("CorporateAndEmpanelment", "" + leadData.getRecord_id(),
					leadData.getEmail(), "www.indushealthplus.com", "CORPORATE_EMPANELMENT", null);
			if (CoEmpmail) {
				logger.info("CorporateMail sent successfully for " + leadData.getEmail());
			} else {
				logger.info("CorporateMail not sent successfully for " + leadData.getEmail());
			}
			return "";
		}

		// ---------------- setup AllLead Ends ---------------
		// -----------------setup TR Feedback starts--------------
		if (substatus != null && substatus.equals("Payment Received")) {
			TRFeedback trFeedback = new TRFeedback();
			String orderId = "select testHdfc.record_id from Test_hdfc testHdfc where testHdfc.trackid= :trOrderId and testHdfc.result= 'CAPTURED'";
			Integer trOrderId = (Integer) session.createQuery(orderId)
					.setParameter("trOrderId", updateLead.getTrRecordID()).uniqueResult();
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
				Query query = session.createQuery(
						"select alllead.city, alllead.source from AllLead alllead where alllead.record_id = :recordid")
						.setParameter("recordid", updateLead.getId());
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
			if (substatus != null && substatus.equals("Payment Received") && updateLead.getTrRecordID() != null
					&& !updateLead.getTrRecordID().trim().isEmpty()) {
				leadProcess.setOrderId(updateLead.getTrRecordID());
			}
			if (substatus != null && substatus.equals("Sale Done") && updateLead.getTrMemberID() != null
					&& !updateLead.getTrMemberID().trim().isEmpty()) {
				leadProcess.setMemberId(updateLead.getTrMemberID());
			}
			leadProcess.setAllLead(leadData);
			contactService.addContact(allFeedback, leadProcess);
			logger.info("updated");
		} else {
			logger.info("else order id : " + updateLead.getTrRecordID());
			logger.info("else member id : " + updateLead.getTrMemberID());

			leadProcess.setStatus(status);
			if (substatus != null && substatus.equals("Payment Received") && updateLead.getTrRecordID() != null
					&& !updateLead.getTrRecordID().trim().isEmpty()) {
				leadProcess.setOrderId(updateLead.getTrRecordID());
			}
			if (substatus != null && substatus.equals("Sale Done") && updateLead.getTrMemberID() != null
					&& !updateLead.getTrMemberID().trim().isEmpty()) {
				leadProcess.setMemberId(updateLead.getTrMemberID());
			}
			contactService.updateContact(allFeedback, leadProcess);
			logger.info("updated");
		}
		session.close();
		return "";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Empanelment/exportEmpanelmentLeads" }, method = RequestMethod.POST)
	public ModelAndView exportEmpanelmentLeads(@RequestParam("startdate") Date startdate,
			@RequestParam("enddate") Date enddate, @RequestParam("caller_name") String callername) {
		logger.info("Exporting All Empanelment Leads From DB");
		logger.info("With dates : " + startdate + "" + enddate);
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		TreeMap<String, String> listEmpUname = corporateService.listEmpUname();
		List<String> deptUsersList = new ArrayList<String>(listEmpUname.keySet());
		deptUsersList.remove(user.getFirstName());
		String distrName = corporateService.getempanelmentuser();
		String usersList = deptUsersList.toString().replaceAll("\\[|\\]", "");
		String splitted[] = usersList.split(",");
		StringBuffer sb = new StringBuffer();
		String retrieveData = "";
		for (int i = 0; i < splitted.length; i++) {
			retrieveData = splitted[i];
			if ((retrieveData.trim()).length() > 0) {
				if (i != 0) {
					sb.append(",");
				}
				sb.append(retrieveData.trim());
			}
		}
		if (sb.toString().indexOf(",") != -1) {
			usersList = sb.toString().replaceAll(",", "','");
		}
		List<CorporateLead> listempanelmentlead = corporateService.listEmpanelmentLeads(startdate, enddate, callername,
				usersList, distrName);
		return new ModelAndView("exportEmpanelmentLeads", "dataExportEmpanelment", listempanelmentlead);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Empanelment/exportMVTLeads" }, method = RequestMethod.POST)
	public ModelAndView exportMVTLeads(@RequestParam("startdate") Date startdate, @RequestParam("enddate") Date enddate,
			@RequestParam("caller_name") String callername) {
		logger.info("Exporting All Medical Tourism Leads From DB");
		logger.info("With dates : " + startdate + "" + enddate);
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		TreeMap<String, String> listEmpUname = corporateService.listEmpUname();
		List<String> deptUsersList = new ArrayList<String>(listEmpUname.keySet());
		deptUsersList.remove(user.getFirstName());
		String distrName = corporateService.getempanelmentuser();
		String usersList = deptUsersList.toString().replaceAll("\\[|\\]", "");
		String splitted[] = usersList.split(",");
		StringBuffer sb = new StringBuffer();
		String retrieveData = "";
		for (int i = 0; i < splitted.length; i++) {
			retrieveData = splitted[i];
			if ((retrieveData.trim()).length() > 0) {
				if (i != 0) {
					sb.append(",");
				}
				sb.append(retrieveData.trim());
			}
		}
		if (sb.toString().indexOf(",") != -1) {
			usersList = sb.toString().replaceAll(",", "','");
		}
		List<CorporateLead> listMVTlead = corporateService.listMVTLeads(startdate, enddate, callername, usersList,
				distrName);
		return new ModelAndView("exportMVTLeads", "dataExportMVT", listMVTlead);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/Empanelment/Empldownload", method = RequestMethod.GET)
	public void Empldownload(HttpServletResponse response, @RequestParam("filename") String fileName)
			throws IOException {
		String filePath = "C:\\Empanelment\\attachments\\" + fileName;
		File file = new File(filePath);
		if (file.exists()) {
			try {
				InputStream is = new FileInputStream(file);
				if (is != null) {
					response.setContentType("application/octet-stream");
					response.setHeader("Content-Disposition", "attachment; filename=\"" + file.getName() + "\"");
					OutputStream os = response.getOutputStream();
					byte[] buffer = new byte[1024];
					int len;
					while ((len = is.read(buffer)) != -1) {
						os.write(buffer, 0, len);
					}
					os.flush();
					os.close();
					is.close();
				}
			} catch (FileNotFoundException e) {
				e.printStackTrace();
			}
		} else {
			PrintWriter pw = response.getWriter();
			pw.print("<html>");
			pw.print("<body>");
			pw.print("<h1>File Not Found.</h1>");
			pw.print("</body>");
			pw.print("<html>");
			pw.close();
			return;
		}
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/Empanelment/assignLeadsToAnother", method = RequestMethod.GET)
	@ResponseBody
	public String assignLeadsToAnother(@RequestParam("Id") String id, @RequestParam("dislistemp") String userName) {
		if (userName != null && !userName.equals(" ") && !userName.trim().isEmpty() && !userName.equals("default")) {
			org.springframework.security.core.userdetails.User user = (org.springframework.security.core.userdetails.User) SecurityContextHolder
					.getContext().getAuthentication().getPrincipal();
			logger.info("assignLeadsToAnother records : " + id);
			logger.info("assignLeadsToAnother userName : " + userName);

			User getcall = contactService.getCallername(user.getUsername());
			String loginUser = getcall.getEmp_firstname();
			logger.info("assignLeadsToAnother loginUser : " + loginUser);
			contactService.assignLeadsToAnotherUser(id, userName, loginUser);
		}
		return null;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Empanelment/EmpanelmentLeadFollowUp" }, method = RequestMethod.GET)
	public String EmpanelmentLeadFollowUp(Model model) {
		logger.info("called Corporate Lead FollowUp");

		TreeMap<String, String> listEmpUname = corporateService.listEmpUname();
		model.addAttribute("listEmpUname", listEmpUname);

		return "/Empanelment/EmpanelmentLeadFollowUp";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Empanelment/getEmpanelmentLeadFollowUp" }, method = RequestMethod.GET)
	@ResponseBody
	public String getEmpanelmentLeadFollowUp(@RequestParam("startdate") Date startdate,
			@RequestParam("enddate") Date enddate, @RequestParam("caller_name") String callername,
			HttpServletRequest request) {
		List<CorporateLead> corporateleadFollowUp = corporateService.getlistEmpanelmentleadFollowUp(startdate, enddate,
				callername);
		String aaData = UtilityClass.convertToJsonSerializeNulls(corporateleadFollowUp);
		return aaData;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Empanelment/exportEmpanelmentLeadfollowup" }, method = RequestMethod.GET)
	public ModelAndView exportEmpanelmentLeadfollowup(@RequestParam("startdate") Date startdate,
			@RequestParam("enddate") Date enddate, @RequestParam("caller_name") String callername) {
		logger.info("Exporting All Empanelment Corporate Lead Feedback From DB");
		logger.info("With dates : " + startdate + "" + enddate);
		List<CorporateLead> corporateleadFollowUp = corporateService.getlistEmpanelmentleadFollowUp(startdate, enddate,
				callername);
		return new ModelAndView("exportEmpanelmentLeadFollowUp", "EmpanelmentFollowupDataExport",
				corporateleadFollowUp);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/UaeCorporate/LeadReports" }, method = RequestMethod.GET)
	public String UaeCorporateleadForm(Model model) {
		logger.info("called  uae lead Form");
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		model.addAttribute("loginuser1", user.getFirstName());
		List<String> listSustatus = corporateService.listSubs();
		model.addAttribute("listsustatus", listSustatus);
		List<String> listEmp = sourceService.listEmp();
		model.addAttribute("listEmp", listEmp);
		TreeMap<String, String> listEmpUname = new TreeMap<String, String>();
		listEmpUname = corporateService.listEmpUnameUaeCorpo();
		listEmpUname.put("All", "all");
		model.addAttribute("listEmpUname", listEmpUname);
		String distrName = corporateService.getuaecorporateAdmin();
		if ("admin".equalsIgnoreCase(user.getUsername())) {
			listEmpUname.put("All", "all");
			model.addAttribute("listEmpUname", listEmpUname);
		} else if (distrName.equalsIgnoreCase(user.getFirstName())) {
			listEmpUname.put("All", "all");
			listEmpUname.put(user.getFirstName(), user.getUsername());
			model.addAttribute("listEmpUname", listEmpUname);
		} else {
			listEmpUname.put(user.getFirstName(), user.getUsername());
			model.addAttribute("listEmpUname", listEmpUname);
		}
		model.addAttribute("listEmpUname", listEmpUname);
		List<String> listSourth = sourceService.listSourTh();
		model.addAttribute("listSourth", listSourth);
		List<String> allcity = sourceService.cityLisy();
		model.addAttribute("allcity", allcity);
		List<String> listsour = sourceService.listNewSources();
		model.addAttribute("listsour", listsour);
		List<String> listEmp1 = new ArrayList<String>();
		for (Object o : listEmp) {
			if (o != null && o.equals("All")) {
				continue;
			}
			listEmp1.add((String) o);
		}
		model.addAttribute("distby", listEmp1);
		return "/UaeCorporate/LeadReports";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/UaeCorporate/getuaecorporateLeads" }, method = RequestMethod.GET)
	@ResponseBody
	public String getuaecorporateLeads(@RequestParam("startdate") Date startdate, @RequestParam("enddate") Date enddate,
			@RequestParam("caller_name") String callername) {
		logger.info(" All uae Leads From DB" + callername);
		logger.info("With dates : " + startdate + "" + enddate);
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		TreeMap<String, String> listEmpUname = corporateService.listEmpUnameUaeCorpo();
		List<String> deptUsersList = new ArrayList<String>(listEmpUname.keySet());
		deptUsersList.remove(user.getFirstName());
		String distrName = corporateService.getuaecorporateAdmin();
		String usersList = deptUsersList.toString().replaceAll("\\[|\\]", "");
		String splitted[] = usersList.split(",");
		StringBuffer sb = new StringBuffer();
		String retrieveData = "";
		for (int i = 0; i < splitted.length; i++) {
			retrieveData = splitted[i];
			if ((retrieveData.trim()).length() > 0) {
				if (i != 0) {
					sb.append(",");
				}
				sb.append(retrieveData.trim());
			}
		}
		if (sb.toString().indexOf(",") != -1) {
			usersList = sb.toString().replaceAll(",", "','");
		}
		List<CorporateLead> listuaecorporatelead = corporateService.listuaecorporatelead(startdate, enddate, callername,
				usersList, distrName);
		String aaData = UtilityClass.convertToJsonSerializeNulls(listuaecorporatelead);
		return aaData;
	}

	@RequestMapping(value = "/UaeCorporate/addUaeCorporateLead", method = RequestMethod.POST)
	@ResponseBody
	public void addUaeCorporateLead(@RequestParam(value = "flag", required = false) String flag,
			@ModelAttribute("newcorporatelead") ProcessLead processlead, BindingResult result) {
		logger.info("Lead date : " + processlead.getLdate());
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		AllLead allLead = new AllLead();
		Leadprocess leadproc = new Leadprocess();
		AllFeedback allFeedback = new AllFeedback();
		Timestamp sqlProdate = new Timestamp(new Date().getTime());
		Clob clob = Hibernate.createClob(processlead.getClrname());
		allFeedback.setSourth(processlead.getListSourth());
		allFeedback.setArea(processlead.getAreaname());
		allFeedback.setCloserremark(clob);
		allFeedback.setStatus(processlead.getStatus());
		allFeedback.setSubstatus(processlead.getListsustatus());
		allFeedback.setValidinvalid(processlead.getValidinvalid());
		allFeedback.setOpenclosed(processlead.getOpenclose());
		allFeedback.setCurrentdate(sqlProdate);
		allFeedback.setUpdatedBy(user.getFirstName());
		allFeedback.setValidinreason(processlead.getValidinreason());
		allFeedback.setPkg_pitched(processlead.getPkg_pitched());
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
		try {
			date = dateFormat.parse(lvaliddate);
		} catch (ParseException e) {
			e.printStackTrace();
		}

		Timestamp sqlLdate = new Timestamp(date.getTime());
		Timestamp sqlAsdate = new Timestamp(new Date().getTime());
		logger.info("hello mobile : " + processlead.getContact() + " Email : " + processlead.getEmail() + " : "
				+ processlead.getCity());
		allLead.setLdate(sqlLdate);
		allLead.setAssigndate(sqlAsdate);
		allLead.setSource(processlead.getSource());
		allLead.setClientname(processlead.getClname());
		allLead.setContno(processlead.getContact().trim());
		allLead.setCallername(user.getFirstName());
		allLead.setCity(processlead.getCity());
		allLead.setEmail(processlead.getEmail());
		allLead.setQuery(processlead.getQuery());
		allLead.setDistruby(corporateService.getuaecorporateAdmin());
		allLead.setSourth(processlead.getListSourth());
		allLead.setNo_of_followups(1);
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
		allLead.setUpdatedBy_list(user.getFirstName());
		allLead.setCreatedby(user.getFirstName());
		allFeedback.setUpdatedBy_list(allLead.getUpdatedBy_list());
		allFeedback.setCompanyname(processlead.getCompanyname());
		leadproc.setLeadtype(getLeadtype(processlead.getPageName()) + processlead.getListSourth());
		@SuppressWarnings("unused")
		String substatus = processlead.getListsustatus();
		if ("Assign To UaeCorporate".equalsIgnoreCase(processlead.getListsustatus())) {
			allLead.setAssignto(corporateService.getuaecorporateAdmin());
			allLead.setCompanyname(processlead.getCompanyname());
			allLead.setEmpno(processlead.getEmpno());
			allLead.setDesignation(processlead.getDesignation());
			leadproc.setLeadtype(getLeadtype("QuickLeads") + processlead.getListSourth());
		}
		leadproc.setQue_id(processlead.getId());
		leadproc.setProccesdate(sqlProdate);
		leadproc.setStatus(processlead.getStatus());
		leadproc.setAllLead(allLead);
		allFeedback.setAllLead(allLead);
		logger.info("get feedback : " + allFeedback.getCloserremark());
		if ("Assign To UaeCorporate".equalsIgnoreCase(processlead.getListsustatus())) {
			String emailto = processlead.getEmail();
			String userInfo = processlead.getClname() + '|' + processlead.getCompanyname() + '|'
					+ processlead.getDesignation();
			Boolean mail = UtilityClass.callToSendEmail("CorporateIntroductionMail", processlead.getClname(), emailto,
					"www.indushealthplus.com", "CORPORATE_INTRODUCTION_MAIL", userInfo);
			if (mail) {
				logger.info("CorporateIntroductionMail sent successfully.");
			} else {
				logger.info("CorporateIntroductionMail not sent successfully.");
			}
		}
		if ("Assign To UaeCorporate".equalsIgnoreCase(processlead.getListsustatus())) {
			corporateService.updateInquirytype(processlead.getId(), processlead.getCompanyname(),
					processlead.getEmpno(), "CORPORATE", "NA");
			corporateService.addUaeLeadContact(allFeedback, leadproc);
			return;
		}
		contactService.addContact(allFeedback, leadproc);
		PopupTracker tracker = (PopupTracker) applicationContext.getBean("popuptracker");
		tracker.getTrackedLeads().remove(processlead.getId());
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping({ "/UaeCorporate/UaeCorpoUpdateFeedback" })
	public String Uae(Model model, @RequestParam(value = "Id", required = false) String Id,
			HttpServletRequest request) {
		String getValidinvalid = corporateService.validinvalid(Id);
		if (corporateService.validinvalid(Id) != null) {
			getValidinvalid = getValidinvalid.toLowerCase();
		}
		List<FollowupTypeMaster> getFollowupTypes = corporateService.listFollowupTypes();
		model.addAttribute("getfollowupTypes", getFollowupTypes);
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
		String pk_pitched = null;
		String company = null;
		String empno = null;
		String contno = null;
		String designation = null;
		String coverage_location = null;
		String product = null;
		@SuppressWarnings("unused")
		String followup_type = null;
		String no_of_followups = null;
		String getSubStatus[] = corporateService.checkLeadStatus(Id);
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
			pk_pitched = getSubStatus[10] != null ? getSubStatus[10] : "";
			company = getSubStatus[11] != null ? getSubStatus[11] : "";
			empno = getSubStatus[12] != null ? getSubStatus[12] : "";
			contno = getSubStatus[13] != null ? getSubStatus[13] : "";
			designation = getSubStatus[14] != null ? getSubStatus[14] : "";
			coverage_location = getSubStatus[15] != null ? getSubStatus[15] : "";
			product = getSubStatus[16] != null ? getSubStatus[16] : "";
			followup_type = getSubStatus[17] != null ? getSubStatus[17] : "";
			no_of_followups = getSubStatus[18] != null ? getSubStatus[18] : "";
		}
		List<String> allcity = sourceService.cityLisy();
		model.addAttribute("allcity", allcity);
		model.addAttribute("SubStatus", subStatus);
		model.addAttribute("openclose", openclose);
		model.addAttribute("status", status);
		model.addAttribute("fcity", city);
		model.addAttribute("clocation", coverage_location);
		model.addAttribute("fage", age);
		model.addAttribute("femail", email);
		model.addAttribute("fname", name);
		model.addAttribute("falternateno", alternateno);
		model.addAttribute("fgender", gender);
		model.addAttribute("area", area);
		model.addAttribute("pkg_pitched", pk_pitched);
		model.addAttribute("companyname", company);
		model.addAttribute("empno", empno);
		model.addAttribute("contno", contno);
		model.addAttribute("designation", designation);
		model.addAttribute("no_of_followups", no_of_followups);
		List<String> getdependIndepend = corporateService.getIndependdatalist(Id);
		model.addAttribute("product", getdependIndepend);
		if (!product.isEmpty()) {
			model.addAttribute("productdata", product);
		} else {
			model.addAttribute("productdata", "No Product");
		}
		List<String> getdepend = corporateService.getdependdatalist(Id);
		model.addAttribute("subproduct", getdepend);
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		model.addAttribute("loginuser1", user.getFirstName());
		List<IhpInvalidReason> validinvalid = contactService.ValidInvalidReson();
		model.addAttribute("reason", UtilityClass.convertorJson(validinvalid));
		String getmodeldata = corporateService.listFeedbacksForRecordID(Id);
		model.addAttribute("getmodeldata", getmodeldata);
		List<String> listSustatus = corporateService.listSubs();
		model.addAttribute("listsustatus", listSustatus);
		String inquirytypelist = corporateService.getInquiry_type(Id);
		model.addAttribute("designation", designation);
		model.addAttribute("inquirytypelist", inquirytypelist);
		String feedbackList = sourceService.listFeedbacksForRecordID(Id);
		model.addAttribute("feedbackList", feedbackList);
		return "/UaeCorporate/UaeCorpoUpdateFeedback";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/UaeCorporate/getEnquiryStatus")
	@ResponseBody
	public String getUaeCorporateEnquiryStatus(HttpServletRequest request) {
		List<String> enquiryStatus = corporateService.EnquiryStatusData();
		return UtilityClass.convertorJson(enquiryStatus);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/UaeCorporate/UaeCorpoLeadUpdateFeedback", method = RequestMethod.POST)
	@ResponseBody
	public String UaeCorpoUpdateFeedback(@ModelAttribute("UaeupdateForm") ProcessLead updateLead,
			BindingResult result) {
		logger.info("Record_Id : " + updateLead.getId());
		logger.info("Sub Status : " + updateLead.getListsustatus());
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Session session = sessionFactory.openSession();
		String status = updateLead.getOpenclose();
		// -------Format followUp date ----------------
		DateFormat dateFolFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
		Date date = null;
		Timestamp sqlfolodate = null;
		// -------Format followUp date ----------------
		if (updateLead.getFdatename() != null && !updateLead.getFdatename().isEmpty()) {
			try {
				date = dateFolFormat.parse(updateLead.getFdatename() + " " + updateLead.getFdatetime());
			} catch (ParseException e) {
				e.printStackTrace();
			}
			sqlfolodate = new Timestamp(date.getTime());
		}
		// -------Format renewal date ----------------
		DateFormat dateRenewalFormat = new SimpleDateFormat("yyyy-MM-dd");
		Timestamp sqlrenewaldate = null;
		if (updateLead.getRenewaldate() != null) {
			try {
				date = dateRenewalFormat.parse(updateLead.getRenewaldate());
			} catch (ParseException e) {
				e.printStackTrace();
			}
			sqlrenewaldate = new Timestamp(date.getTime());
		}
		// -------Format renewal date -----------------
		Integer followupCount = corporateService.getFollowUpCount(updateLead.getId());
		// ---------------- setup AllLead ---------------
		AllLead leadData = (AllLead) session.load(AllLead.class, updateLead.getId());
		logger.info("Before Update : " + leadData);
		leadData.setSubstatus(updateLead.getListsustatus());
		leadData.setNo_of_followups(followupCount + 1);
		leadData.setStatus(updateLead.getStatus());
		leadData.setOpenclosed(updateLead.getOpenclose());
		leadData.setValidinvalid(updateLead.getValidinvalid());
		leadData.setCity(updateLead.getCity());
		leadData.setClientname(updateLead.getClname());
		leadData.setAlternateno(updateLead.getAlternateno());
		leadData.setCompanyname(updateLead.getCompanyname());
		leadData.setEmpno(updateLead.getEmpno());
		leadData.setDesignation(updateLead.getDesignation());
		leadData.setEmail(updateLead.getEmail());
		leadData.setPkg_pitched(updateLead.getPkg_pitched());
		leadData.setMo_corporate_id(updateLead.getMo_corporate_id());
		leadData.setAge(updateLead.getAge());
		leadData.setGender(updateLead.getGender());
		leadData.setPkg_pitched(updateLead.getPkg_pitched());
		Clob clob = Hibernate.createClob(updateLead.getClrname());
		leadData.setCloserremark(clob);
		leadData.setCoverage_location(updateLead.getCoverage_location());
		leadData.setProduct(updateLead.getProduct());
		leadData.setSubproduct(updateLead.getSubproduct());
		leadData.setContract_value(updateLead.getContract_value());
		@SuppressWarnings("unused")
		String substatus = updateLead.getListsustatus();
		String[] enquiryStatusVal = updateLead.getEnquiryStatus().split(",");
		if ("D".equalsIgnoreCase(enquiryStatusVal[1])) {
			leadData.setRenewaldate(sqlrenewaldate);
		}
		leadData.setAttachment(updateLead.getAttachment());
		AllFeedback allFeedback = new AllFeedback();
		if (leadData.getUpdatedBy_list() != null) {
			String listupdatedBy = "";
			if (!leadData.getUpdatedBy_list().contains(updateLead.getCallerlist())) {
				listupdatedBy = leadData.getUpdatedBy_list() + "," + updateLead.getCallerlist();
			} else {
				listupdatedBy = leadData.getUpdatedBy_list();
			}
			leadData.setUpdatedBy_list(listupdatedBy);
			allFeedback.setUpdatedBy_list(leadData.getUpdatedBy_list());
		} else {
			leadData.setUpdatedBy_list(updateLead.getCallerlist());
			allFeedback.setUpdatedBy_list(leadData.getUpdatedBy_list());
		}
		allFeedback.setCompanyname(leadData.getCompanyname());
		if ((updateLead.getEnquiryStatus().equalsIgnoreCase("Closed- Lost,R"))
				&& ((updateLead.getStatusreason().equalsIgnoreCase("Duplicate Lead")) || (updateLead.getStatusreason()
						.equalsIgnoreCase("Three time contacted but not interested")))) {
			leadData.setFollowdate(null);
			allFeedback.setFollowdate(null);
			leadData.setNext_Followup_Type("Last Followup");
			allFeedback.setNext_followup_type("Last Followup");
		} else {
			leadData.setFollowdate(sqlfolodate);
			allFeedback.setFollowdate(sqlfolodate);
			allFeedback.setNext_followup_type(updateLead.getNext_followup_type());
			leadData.setNext_Followup_Type(updateLead.getNext_followup_type());
		}
		if ("Assign To Insurance".equalsIgnoreCase(updateLead.getListsustatus())) {
			leadData.setDistruby(corporateService.getempanelmentuser());
		} else if ("Assign To UaeCorporate".equalsIgnoreCase(updateLead.getListsustatus())) {
			leadData.setDistruby(corporateService.getuaecorporateAdmin());
		} else if ("Assign To Corporate Sales".equalsIgnoreCase(updateLead.getListsustatus())) {
			leadData.setDistruby(corporateService.getcorporateuser());
		}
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
		allFeedback.setDepartment(user.getDepartment());
		allFeedback.setValidinreason(updateLead.getValidinreason());
		allFeedback.setArea(updateLead.getAreaname());
		allFeedback.setPkg_pitched(updateLead.getPkg_pitched());
		allFeedback.setCreationdate(new Timestamp(new Date().getTime()));
		allFeedback.setEnquiryStatus(enquiryStatusVal[0]);
		allFeedback.setFollowup_type(updateLead.getFollowup_type());
		allFeedback.setProduct(updateLead.getProduct());
		allFeedback.setSubproduct(updateLead.getSubproduct());
		allFeedback.setSendTo(updateLead.getSendTo());
		allFeedback.setCc(updateLead.getCc());
		allFeedback.setSubject(updateLead.getSubject());
		allFeedback.setBody(updateLead.getBody());
		Integer enquiryStatus = corporateService.getEquiryStatus(updateLead.getEnquiryStatus());
		allFeedback.setCompletion_percent(enquiryStatus);
		allFeedback.setStatusreason(updateLead.getStatusreason());
		allFeedback.setAttachment(updateLead.getAttachment());
		if ("D".equalsIgnoreCase(enquiryStatusVal[1])) {
			allFeedback.setRenewaldate(sqlrenewaldate);
			allFeedback.setContract_value(updateLead.getContract_value());
		}
		// Meeting Mailer
		if (updateLead.getFollowup_type().equalsIgnoreCase("Meeting")) {
			@SuppressWarnings("rawtypes")
			List listCorpoMailIds = corporateService.listCorpoMailIds();
			String emailto = listCorpoMailIds.toString();
			emailto = emailto.replace("[", "").replace("]", "");
			emailto = "shailesh.thakare@indushealthplus.com";
			String userInfo = updateLead.getClname() + '|' + updateLead.getEmail() + '|' + updateLead.getCompanyname()
					+ '|' + updateLead.getCity() + '|' + allFeedback.getFollowdate();
			Boolean mail = UtilityClass.callToSendEmail("CorporateMeetingMail", leadData.getContno(), emailto,
					"www.indushealthplus.com", "CORPORATE_MEETING_MAIL", userInfo);
			if (mail) {
				logger.info("CorporateMeetingMail sent successfully.");
			} else {
				logger.info("CorporateMeetingMail not sent successfully.");
			}
		}
		if (updateLead.getNext_followup_type().equalsIgnoreCase("Meeting")) {
			String cc = updateLead.getCc();
			String sendTo = updateLead.getSendTo();
			String subject = updateLead.getSubject();
			String body = updateLead.getBody();
			@SuppressWarnings("rawtypes")
			List listCorpoMailIds = corporateService.listCorpoMailIds();
			String emailto = listCorpoMailIds.toString();
			emailto = emailto.replace("[", "").replace("]", "");
			emailto = sendTo + "|" + cc + "|" + subject + "|" + body;
			String userInfo = updateLead.getClname() + '|' + updateLead.getEmail() + '|' + updateLead.getCompanyname()
					+ '|' + updateLead.getCity() + '|' + allFeedback.getFollowdate();
			Boolean negomail = UtilityClass.callToSendEmail("MeetingMailerSetting", leadData.getContno(), emailto,
					"www.indushealthplus.com", "CORPORATE_NEGOTIATION_MAIL", userInfo);
			if (negomail) {
				logger.info("CorporateMail Negotiation Mail sent successfully.");
			} else {
				logger.info("CorporateMail Negotiation Mail not sent successfully.");
			}
		}
		String hql = "select leadProcess from Leadprocess leadProcess where leadProcess.AllLead.record_id = :recordid";

		Leadprocess leadProcess = (Leadprocess) session.createQuery(hql).setParameter("recordid", updateLead.getId())
				.uniqueResult();
		if ("Assign To UaeCorporate".equalsIgnoreCase(updateLead.getListsustatus())) {
			leadData.setSubstatus(updateLead.getListsustatus());
			leadData.setCompanyname(updateLead.getCompanyname());
			leadData.setEmpno(updateLead.getEmpno());
			leadProcess.setLeadtype(getLeadtype("QuickLeads") + leadData.getSourth());
			allFeedback.setAllLead(leadData);
			corporateService.updateCorporateContact(allFeedback, leadProcess);

			Integer CountOfStatus = contactService.AssignToCorporateSalesCount(updateLead.getId(),
					updateLead.getListsustatus());
			if (CountOfStatus == 2) {
				Boolean mails = UtilityClass.callToSendEmail("Corporate", "" + updateLead.getId(), "email",
						"www.indushealthplus.com", "CORPORATE_INQUIRY", null);
				if (mails) {
					logger.info(
							"Indus Health Plus - Corporate Inquiry mail sent successfully for " + updateLead.getId());
				} else {
					logger.info("Indus Health Plus - Corporate Inquiry mail not sent successfully for "
							+ updateLead.getId());
				}
			} else {
				logger.info("Already send mail");
			}

			return "";
		}

		if (leadProcess == null) {
			leadProcess = new Leadprocess();
			leadProcess.setRecordid(updateLead.getId());
			leadProcess.setProccesdate(new Timestamp(new Date().getTime()));
			leadProcess.setLeadtype("Offline-LF-" + leadData.getSourth());
			leadProcess.setStatus(status);
			leadProcess.setAllLead(leadData);
			contactService.addContact(allFeedback, leadProcess);
			logger.info("updated Check");
		} else {
			contactService.updateContact(allFeedback, leadProcess);
			logger.info("updated");
		}
		session.close();
		return "";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/UaeCorporate/AssignUaeCorpoLeadsToAnother", method = RequestMethod.GET)
	@ResponseBody
	public String AssignUaeCorpoLeadsToAnother(@RequestParam("Id") String id,
			@RequestParam("dislistemp") String userName) {
		if (userName != null && !userName.equals(" ") && !userName.trim().isEmpty() && !userName.equals("default")) {
			org.springframework.security.core.userdetails.User user = (org.springframework.security.core.userdetails.User) SecurityContextHolder
					.getContext().getAuthentication().getPrincipal();
			User getcall = contactService.getCallername(user.getUsername());
			String loginUser = getcall.getEmp_firstname();
			contactService.assignLeadsToAnotherUser(id, userName, loginUser);

		}
		return null;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/UaeCorporate/uaeCorpodownload", method = RequestMethod.GET)
	public void uaeCorpodownload(HttpServletResponse response, @RequestParam("filename") String fileName)
			throws IOException {

		String filePath = "C:\\UaeCorporate\\attachments\\" + fileName;
		File file = new File(filePath);
		if (file.exists()) {
			try {
				InputStream is = new FileInputStream(file);
				if (is != null) {
					response.setContentType("application/octet-stream");
					response.setHeader("Content-Disposition", "attachment; filename=\"" + file.getName() + "\"");
					OutputStream os = response.getOutputStream();
					byte[] buffer = new byte[1024];
					int len;
					while ((len = is.read(buffer)) != -1) {
						os.write(buffer, 0, len);
					}
					os.flush();
					os.close();
					is.close();
				}

			} catch (FileNotFoundException e) {
				e.printStackTrace();
			}
		} else {
			PrintWriter pw = response.getWriter();
			pw.print("<html>");
			pw.print("<body>");
			pw.print("<h1>File Not Found.</h1>");
			pw.print("</body>");
			pw.print("<html>");
			pw.close();
			return;
		}
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/UaeCorporate/UaeCorpostoreAttachment", headers = "Accept=image/jpeg, image/jpg, image/png, image/gif,application/pdf,text/html", method = RequestMethod.POST)
	@ResponseBody
	public void UaeCorpostoreAttachment(@RequestParam("attachment") MultipartFile[] pdfFile) throws IOException {
		logger.info("file attchemnet controller called ");
		String newFolderPath = "C:\\";
		String newFolderName = "UaeCorporate\\attachments\\";
		String spoonFeeding = newFolderPath + newFolderName;
		File pdffileToSave = new File(spoonFeeding);
		pdffileToSave.mkdirs();

		if (pdfFile != null && pdfFile.length > 0) {
			for (MultipartFile pdfile : pdfFile) {
				if (!pdfile.getOriginalFilename().equals("")) {
					try {
						File convFile = new File(pdffileToSave, pdfile.getOriginalFilename());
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
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/UaeCorporate/exportUaeCorporateData" }, method = RequestMethod.POST)
	public ModelAndView exportUaeCorporateData(@RequestParam("startdate") Date startdate,
			@RequestParam("enddate") Date enddate, @RequestParam("caller_name") String callername) {
		logger.info("Exporting All Empanelment Leads From DB");
		logger.info("With dates : " + startdate + "" + enddate);
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		TreeMap<String, String> listEmpUname = corporateService.listEmpUnameUaeCorpo();
		List<String> deptUsersList = new ArrayList<String>(listEmpUname.keySet());
		deptUsersList.remove(user.getFirstName());
		String distrName = corporateService.getuaecorporateAdmin();
		String usersList = deptUsersList.toString().replaceAll("\\[|\\]", "");
		String splitted[] = usersList.split(",");
		StringBuffer sb = new StringBuffer();
		String retrieveData = "";
		for (int i = 0; i < splitted.length; i++) {
			retrieveData = splitted[i];
			if ((retrieveData.trim()).length() > 0) {
				if (i != 0) {
					sb.append(",");
				}
				sb.append(retrieveData.trim());
			}
		}
		if (sb.toString().indexOf(",") != -1) {
			usersList = sb.toString().replaceAll(",", "','");
		}
		List<CorporateLead> UaeCorporateLeadList = corporateService.listuaecorporatelead(startdate, enddate, callername,
				usersList, distrName);
		return new ModelAndView("exportUaeCorporateData", "UaeCorporateDataExport", UaeCorporateLeadList);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/corporate/AssignCorpoLeadsToAnother", method = RequestMethod.GET)
	@ResponseBody
	public String AssignCorpoLeadsToAnother(@RequestParam("Id") String id,
			@RequestParam("dislistCorpoemp") String userName) {
		Integer response = 0;
		if (userName != null && !userName.equals(" ") && !userName.trim().isEmpty() && !userName.equals("default")) {
			org.springframework.security.core.userdetails.User user = (org.springframework.security.core.userdetails.User) SecurityContextHolder
					.getContext().getAuthentication().getPrincipal();
			User getcall = contactService.getCallername(user.getUsername());
			String loginUser = getcall.getEmp_firstname();
			logger.info("id, userName, loginUser" + id + "   " + userName + "  " + loginUser);
			response = contactService.assignLeadsToAnotherUser(id, userName, loginUser);

		}
		return response.toString();
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/UaeCorporate/UaeCorporateLeadFollowUp" }, method = RequestMethod.GET)
	public String UaeCorporateLeadFollowUp(Model model) {
		logger.info("called Corporate Lead FollowUp");

		TreeMap<String, String> listEmpUname = corporateService.listEmpUnameUaeCorpo();
		model.addAttribute("listEmpUname", listEmpUname);

		return "/UaeCorporate/UaeCorporateLeadFollowUp";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/UaeCorporate/getUaeCorporateLeadFollowUp" }, method = RequestMethod.GET)
	@ResponseBody
	public String getUaeCorporateLeadFollowUp(@RequestParam("startdate") Date startdate,
			@RequestParam("enddate") Date enddate, @RequestParam("caller_name") String callername,
			HttpServletRequest request) {

		List<CorporateLead> corporateleadFollowUp = corporateService.getlistUaecorporateleadFollowUp(startdate, enddate,
				callername);
		String aaData = UtilityClass.convertToJsonSerializeNulls(corporateleadFollowUp);
		return aaData;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/UaeCorporate/exportUaeCorporateLeadfollowup" }, method = RequestMethod.GET)
	public ModelAndView exportUaeCorporateLeadfollowup(@RequestParam("startdate") Date startdate,
			@RequestParam("enddate") Date enddate, @RequestParam("caller_name") String callername) {
		logger.info("Exporting All Corporate Lead Feedback From DB");
		logger.info("With dates : " + startdate + "" + enddate);

		List<CorporateLead> corporateleadFollowUp = corporateService.getlistUaecorporateleadFollowUp(startdate, enddate,
				callername);
		return new ModelAndView("exportUaeCorporateLeadFollowUp", "UaeCorporateFollowupDataExport",
				corporateleadFollowUp);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/corporate/SearchByHistory" }, method = RequestMethod.GET)
	public String SearchByHistory(Model model) {
		logger.info("called Corporate history of lead");
		String listEmpUname = corporateService.getcorporateuser();
		model.addAttribute("listEmpUname", listEmpUname);
		List<String> listEmp = sourceService.listEmp();
		model.addAttribute("listEmp", listEmp);
		List<String> listEmp1 = new ArrayList<String>();
		for (Object o : listEmp) {
			if (o != null && o.equals("All")) {
				continue;
			}
			listEmp1.add((String) o);
		}
		model.addAttribute("distby", listEmp1);
		return "/corporate/SearchByHistory";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "corporate/getCorporateHistory", method = RequestMethod.GET)
	@ResponseBody
	public String getHistoryCustomer(@RequestParam("email") String emailid, @RequestParam("mobno") String mobileno,
			@RequestParam("recordId") String recordId, @RequestParam("clientname") String clientname) {
		if ((emailid == null || emailid.trim().isEmpty()) && (mobileno == null || mobileno.trim().isEmpty())
				&& (recordId == null || recordId.trim().isEmpty())
				&& (clientname == null || clientname.trim().isEmpty())) {
			return "";
		}
		List<ClobAllLead> aaData = corporateService.getCorporateHistory(emailid, mobileno, recordId, clientname);
		for (ClobAllLead clobAllLead : aaData) {
			int record_id = clobAllLead.getRecord_id();
			List<AllFeedback> LeadStatus = contactService.getLeadStatus(record_id);
			for (AllFeedback allFeedback : LeadStatus) {
				if ("Closed- Lost".equalsIgnoreCase(allFeedback.getEnquiryStatus())) {
					clobAllLead.setOpenclosed("Closed- Lost");
				}
			}
		}
		String historyString = UtilityClass.convertorJson(aaData);
		return historyString;
	}
	
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/CorporateFeedback" }, method = RequestMethod.GET)
	public String CorporateFeedback(Model model) {
		return "/CorporateFeedback";
	}
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/getCorporateFeedback" }, method = RequestMethod.GET)
	@ResponseBody
	public String getCorporateFeedback(@RequestParam("startdate") Date startdate, @RequestParam("enddate") Date enddate) {

		List<CorporateCustomerFeedback> leads = corporateService.getCorporateFeedback(startdate, enddate);

		String aaData = UtilityClass.convertorJson(leads);
		return aaData;

	}
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/exportFeedbackData" }, method = RequestMethod.POST)
	public ModelAndView exportFeedbackData(@RequestParam("startdate") Date startdate,
			@RequestParam("enddate") Date enddate) {
		logger.info("Exporting All FeedbackData From DB");
		logger.info("With dates : " + startdate + "" + enddate);
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		List<CorporateCustomerFeedback> leads = corporateService.getCorporateFeedback(startdate, enddate);
		return new ModelAndView("exportFeedbackData", "dataExportFeedbackData", leads);
	}
	/*-----------------------------------------------home country traetement---------------------------------*/

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/HomeCountryTreatment/createLead" }, method = RequestMethod.GET)
	public String SearchByHistoryq(Model model) {
		List<String> countries = corporateService.getCountries();
		model.addAttribute("allcountry", countries);
		logger.info("list of country:" + countries);
		List<String> names = corporateService.getInsuranceName();
		model.addAttribute("InsuranceNames", names);
		List<String> specialty = corporateService.getSpecialty();
		model.addAttribute("AllSpecialty", specialty);
		logger.info("list of AllTreatment:" + specialty);
		return "/HomeCountryTreatment/createLead";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/HomeCountryTreatment/LeadReports" }, method = RequestMethod.GET)
	public String empanelmentleadForm1(Model model) {

		return "/HomeCountryTreatment/LeadReports";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/HomeCountryTreatment/LeadData" }, method = RequestMethod.GET)
	public String empanelmentleadFormData(Model model) {

		return "/HomeCountryTreatment/LeadData";
	}
	
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/HomeCountryTreatment/exportEmpanelmentLeadsHtcbyFollowUp" }, method = RequestMethod.POST)
	public ModelAndView exportEmpanelmentLeadsHtcbyFollowUp(@RequestParam("startdate") Date startdate,
			@RequestParam("enddate") Date enddate, @RequestParam("status") String status) {
		System.out.println("exported");
		logger.info("Exporting All Home country treatement From DB");
		logger.info("With dates : " + startdate + "" + enddate);
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		List<HctCreateLead> listempanelmentleadHtc = corporateService.listEmpanelmentLeadsHtcByFollowUp(startdate, enddate,
				status);
		return new ModelAndView("exportEmpanelmentLeadsHtc", "dataExportEmpanelmentHtc", listempanelmentleadHtc);
	}
	
	// post create lead data in database of HCT
	@RequestMapping(value = "/HomeCountryTreatment/processform", method = RequestMethod.POST)
	public String HandleForm1(@RequestParam("Patient_Name") String patientName,
			@RequestParam("Middle_Name") String MiddleName, @RequestParam("Last_Name") String LastName,
			@RequestParam("Treatment_Requirement") String treatmentRequirement,
			@RequestParam("OtherTreatment") String OthertreatmentRequirement, @RequestParam("EDD") String EDD,
			@RequestParam("Country") String country, @RequestParam("OtherCountry") String OtherCountry,
			@RequestParam("State_Name") String state, @RequestParam("state_others") String state_others,
			@RequestParam("City") String city, @RequestParam("OtherCity") String otherCity,
			@RequestParam("lead_datename") String leadDate, @RequestParam("Insurance_Name") String insuranceName,
			@RequestParam("NewInsurance") String NewInsurance, @RequestParam("Specialty") String Specialty,
			@RequestParam("Approximate_Cost") String Approximate_Cost) {
		logger.info("save new lead data");
		if ("new".equals(insuranceName)) {
			insuranceName = NewInsurance;
			corporateService.updateInsurance(insuranceName);
		}
		if ("Other".equals(country)) {
			country = OtherCountry;
			corporateService.updateCountry(country);
		}
		if ("Other".equals(state)) {
			state = state_others;
			corporateService.updateState(state, country);
		}
		if ("Other".equals(city)) {
			city = otherCity;
			corporateService.updateCity(city, state);
		}
		if ("Other".equals(treatmentRequirement)) {
			treatmentRequirement = OthertreatmentRequirement;
			corporateService.updatetreatment(treatmentRequirement, Specialty);
		}
		if ("Maternity Date".equals(treatmentRequirement)) {
			treatmentRequirement = "Maternity Date";
		}
		corporateService.saveEmpanelmentLead(patientName, MiddleName, LastName, treatmentRequirement, EDD, country,
				state, city, leadDate, insuranceName, Approximate_Cost);
		return "/HomeCountryTreatment/createLead";

	}
	@RequestMapping(value = "/HomeCountryTreatment/processUpdateForm", method = RequestMethod.POST)
	public String processUpdateForm(@ModelAttribute("updateLead") Source updateLead,
			 @RequestParam("recordid") String recordid,
	        @RequestParam("clname") String clname,
	        @RequestParam(value = "Middle_Name", required = false) String middleName,
	        @RequestParam("Last_Name") String lastName,
	        @RequestParam("Treatment_Requirement") String treatmentRequirement,
	        @RequestParam(value = "OtherTreatment", required = false) String otherTreatmentRequirement,
	        @RequestParam(value = "EDD", required = false) String edd,
	        @RequestParam("Country") String country,
	        @RequestParam(value = "OtherCountry", required = false) String otherCountry,
	        @RequestParam("State_Name") String state,
	        @RequestParam(value = "state_others", required = false) String stateOthers,
	        @RequestParam("City") String city,
	        @RequestParam(value = "OtherCity", required = false) String otherCity,
	        @RequestParam("lead_datename") String leadDate,
	        @RequestParam("Insurance_Name") String insuranceName,
	        @RequestParam(value = "NewInsurance", required = false) String newInsurance,
	        @RequestParam(value = "Specialty", required = false) String specialty,
	        @RequestParam("Approximate_Cost") String approximateCost,
	        @RequestParam("companyname") String companyname,
	        @RequestParam("email") String email,
	        @RequestParam("query") String query,
	        @RequestParam("contact_no") String contact_no) {

	    // Handle new insurance
	    if ("new".equalsIgnoreCase(insuranceName) && newInsurance != null) {
	        insuranceName = newInsurance;
	        corporateService.updateInsurance(insuranceName);
	    }

	    // Handle other country
	    if ("Other".equalsIgnoreCase(country) && otherCountry != null) {
	        country = otherCountry;
	        corporateService.updateCountry(country);
	    }

	    // Handle other state
	    if ("Other".equalsIgnoreCase(state) && stateOthers != null) {
	        state = stateOthers;
	        corporateService.updateState(state, country);
	    }

	    // Handle other city
	    if ("Other".equalsIgnoreCase(city) && otherCity != null) {
	        city = otherCity;
	        corporateService.updateCity(city, state);
	    }

	    // Handle other treatment requirement
	    if ("Other".equalsIgnoreCase(treatmentRequirement) && otherTreatmentRequirement != null) {
	        treatmentRequirement = otherTreatmentRequirement;
	        corporateService.updatetreatment(treatmentRequirement, specialty);
	    }

	    // Special case for maternity date
	    if ("Maternity Date".equalsIgnoreCase(treatmentRequirement)) {
	        treatmentRequirement = "Maternity Date";
	    }

	    // Save lead data
	    corporateService.saveHCTLead(
	            clname, 
	            middleName, 
	            lastName, 
	            treatmentRequirement, 
	            edd, 
	            country, 
	            state, 
	            city, 
	            leadDate, 
	            insuranceName, 
	            approximateCost,
	            companyname,
	            email,
	            query,
	            contact_no
	            
	            );
	 
	    corporateService.updateHCTLead(recordid);
	    logger.info("New lead data saved successfully");
	    return "redirect:/HomeCountryTreatment/HCTQuickLeads";
	}

	// save folllowup data
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/HomeCountryTreatment/updateEmplFeedbackHtc", method = RequestMethod.POST)
	@ResponseBody
	public String updateEmplFeedback(@RequestParam("Record_Id") String Record_Id,
			@RequestParam("Contact_No") String Contact_No,
			@RequestParam("Hospital_Name") String hospitalName, @RequestParam("Status") String status,
			@RequestParam("Sub_Status") String subStatus, @RequestParam("reason") String reason,
			@RequestParam("Next_Followup_Date") String followupDate, @RequestParam("Patient") String patient,
			@RequestParam("Insurance") String insurance, @RequestParam("Hospital") String hospital,
			// @RequestParam("Quotation_Given_Date") String QuotationGivenDate,
			@RequestParam("Admission_Date") String AdmissionDate,
			// @RequestParam("Discharge_Date") String DischargeDate,
			@RequestParam("Country") String Country, @RequestParam("State_Name") String State_Name,
			@RequestParam("City") String City, @RequestParam("Admission_Count") String Admission_Count,
			@RequestParam("Treatment_Requirement") String TreatmentRequirement,
			@RequestParam("Approximate_Cost") BigDecimal Approximate_Cost,
			@RequestParam("Probability") String Probability, @RequestParam("no_of_followups") int no_of_followups) {

		logger.info("save follow up data");
		corporateService.saveFollowUpFrom(Record_Id, hospitalName, status, subStatus, followupDate, patient, insurance,
				hospital, AdmissionDate, reason, Admission_Count, Approximate_Cost, Probability, no_of_followups,Contact_No);
		corporateService.updatecreateleadform(Record_Id, Country, State_Name, City, TreatmentRequirement);
		return "Success";

	}

	// get data by datewise for HCT
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/HomeCountryTreatment /getEmpanelmentLeadsHtc" }, method = RequestMethod.GET)
	@ResponseBody
	public String getHTCLeads(@RequestParam("startdate") Date startdate, @RequestParam("enddate") Date enddate,
			@RequestParam("status") String status) {

		logger.info("get lead data of HTC by date:" + startdate + "" + enddate);
		List<HctCreateLead> leads = corporateService.getHtcLeadData(startdate, enddate, status);

		String aaData = UtilityClass.convertorJson(leads);
		return aaData;

	}
	
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/HomeCountryTreatment /getEmpanelmentLeadsHtcbyfollowupDate" }, method = RequestMethod.GET)
	@ResponseBody
	public String getHTCLeadsByFollowUp(@RequestParam("startdate") Date startdate, @RequestParam("enddate") Date enddate,
			@RequestParam("status") String status) {
        System.out.println("hiiii");
		logger.info("get lead data of HTC by date:" + startdate + "" + enddate);
		List<HctCreateLead> leads = corporateService.getHTCLeadsByFollowUp(startdate, enddate, status);

		String aaData = UtilityClass.convertorJson(leads);
		return aaData;

	}

	// get data by Id for home country treatment
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/HomeCountryTreatment/HctUpdateFeedback")
	public String UpdateFeedbackHct(Model model, @RequestParam(value = "Id", required = false) String Id,
			HttpServletRequest request) {
		logger.info("get feedback data by Id:" + Id);
		String getmodeldata = corporateService.listFeedbacksForRecordIDHct(Id);
		model.addAttribute("getmodeldata", getmodeldata);
		HctCreateLead empanelmentLead = corporateService.getDataById(Id);
		model.addAttribute("Record_Id", empanelmentLead.getRecord_id());
		model.addAttribute("Patient_Name", empanelmentLead.getPatient_Name());
		model.addAttribute("Middle_Name", empanelmentLead.getMiddle_Name());
		model.addAttribute("Last_Name", empanelmentLead.getLast_Name());
		model.addAttribute("Treatment_Requirement", empanelmentLead.getTreatment_Requirement());
		model.addAttribute("EDD", empanelmentLead.getEDD());
		model.addAttribute("Country", empanelmentLead.getCountry());
		model.addAttribute("State_Name", empanelmentLead.getState_Name());
		model.addAttribute("City", empanelmentLead.getCity());
		model.addAttribute("lead_datename", empanelmentLead.getLead_datename());
		model.addAttribute("Insurance_Name", empanelmentLead.getInsurance_Name());
		model.addAttribute("Approximate_Cost", empanelmentLead.getApproximate_Cost());
		model.addAttribute("Admission_Count", empanelmentLead.getAdmission_Count());
		model.addAttribute("Contact_No", empanelmentLead.getContact_No());
		return "/HomeCountryTreatment/HctUpdateFeedback";
	}

	@RequestMapping(value = { "/HomeCountryTreatment/getHctFollowupCount" }, method = RequestMethod.GET)
	@ResponseBody
	public String getHctFollowupCount(@RequestParam("Record_id") String recordId,
			@RequestParam("Admission_Count") String admissionCount) {
		Integer followupCount = contactService.getHctFollowupCount(recordId, admissionCount);

		// Convert follow-up count to JSON format
		String jsonResponse = "{ \"followupCount\": " + followupCount + " }";

		return jsonResponse;
	}

	// export excel sheet
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/HomeCountryTreatment/exportEmpanelmentLeadsHtc" }, method = RequestMethod.POST)
	public ModelAndView exportEmpanelmentLeadsHtc(@RequestParam("startdate") Date startdate,
			@RequestParam("enddate") Date enddate, @RequestParam("status") String status) {
		logger.info("Exporting All Home country treatement From DB");
		logger.info("With dates : " + startdate + "" + enddate);
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		List<HctCreateLead> listempanelmentleadHtc = corporateService.listEmpanelmentLeadsHtc(startdate, enddate,
				status);
		return new ModelAndView("exportEmpanelmentLeadsHtc", "dataExportEmpanelmentHtc", listempanelmentleadHtc);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/HomeCountryTreatment/HCTQuickLeads" }, method = RequestMethod.GET)
	public String HCTQuickLeads(Model model) {

		return "/HomeCountryTreatment/HCTQuickLeads";
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/HomeCountryTreatment/getHCTQuickLeads", method = RequestMethod.GET)
	@ResponseBody
	public String getHCTQuickLeads(@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate,
			@RequestParam("status") String status, @RequestParam("listEnquiryType") String listEnquiryType,
			Model model) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String Dept = user.getDepartment();
		List<LeadPriorityPojo> ListOfKeywords = masterService.getListOfActiveKeywords();
		if (status.equals("processing")) {
			if (startdate.equalsIgnoreCase(enddate)) {
				List<Source> checkDuplicateLeads = contactService.checkDuplicateLeads(startdate, enddate);
			}
			
			List<Source> pprocessingData = contactService.getHCTProcessingQuickLead(startdate, enddate, listEnquiryType,
					Dept);
			for (Source sourceobject : pprocessingData) {
				String enquirytype = sourceobject.getInquiryType();
				if (enquirytype.equals("MVT")) {
					String countrycode = sourceobject.getCountryCode();
					if (countrycode != null && !countrycode.isEmpty()) {
						String finalcontactno = countrycode.trim() + sourceobject.getCONTACT_NO().trim();
						sourceobject.setCONTACT_NO(finalcontactno);
					}
				}

			}
			String quickprocess = UtilityClass.convertorJson(pprocessingData);
			return quickprocess;
		}
		String listEmp = corporateService.getcorporateuser();
		model.addAttribute("listEmp", listEmp);
		List<Source> PendingData = contactService.getHCTQuickleads(startdate, enddate, listEnquiryType, Dept);
		String Keyword;
		for (Source sourceobject : PendingData) {
			String enquirytype = sourceobject.getInquiryType();
			if (enquirytype.equals("MVT")) {
				String countrycode = sourceobject.getCountryCode();
				if (countrycode != null && !countrycode.isEmpty()) {
					String finalcontactno = countrycode.trim() + sourceobject.getCONTACT_NO().trim();
					sourceobject.setCONTACT_NO(finalcontactno);
				}
			}
			Keyword = sourceobject.getUtm_term();
			if (Keyword != null && sourceobject.getSourceThrough().contains(("Quick Assistance_Google_Ads"))) {
				for (LeadPriorityPojo ListOfKeywordsoject : ListOfKeywords) {
					if ((sourceobject.getUtm_term().replaceAll("\\s", ""))
							.equalsIgnoreCase(ListOfKeywordsoject.getKeyworddetails().replaceAll("\\s", ""))) {
						sourceobject.setPagePriority(ListOfKeywordsoject.getKeywordpriority());
						break;
					}
				}
			} else if ((sourceobject.getSourceThrough() != null) && sourceobject.getSOURCE_LANDINGPAGE() != null
					&& (sourceobject.getSourceThrough().contains(("Quick Assistance_SEO")))
					&& (sourceobject.getSOURCE_LANDINGPAGE().contains("fitness-checkup-package-essentia.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("heart-checkup-package-superia.html")
							|| sourceobject.getSOURCE_LANDINGPAGE()
									.equalsIgnoreCase("master-health-checkup-package-prima.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("full-body-checkup-package-optima.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("health-checkup-package-young-couple.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("health-checkup-package-star-couple.html")
							|| sourceobject.getSOURCE_LANDINGPAGE()
									.equalsIgnoreCase("health-checkup-package-diamond-couple.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("health-checkup-package-gold-couple.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("family-health-checkup-package.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("family-health-checkup-package.html")
							|| sourceobject.getQUERY().contains("Full body check")
							|| sourceobject.getQUERY().contains("Whole body checkup")
							|| sourceobject.getQUERY().contains("Complete Body Checkup")
							|| sourceobject.getQUERY().contains("Prima Health Checkup")
							|| sourceobject.getQUERY().contains("Master Health Checkup")
							|| sourceobject.getQUERY().contains("Essential Heart Checkup")
							|| sourceobject.getQUERY().contains("Heart Check")
							|| sourceobject.getQUERY().contains("Fitness Checkup"))) {
				sourceobject.setPagePriority(1);
			} else {
				sourceobject.setPagePriority(4);
			}
			if (sourceobject.getPagePriority() == (0)) {
				sourceobject.setPagePriority(4);
			}
		}
		String aaData = UtilityClass.convertToJsonSerializeNulls(PendingData);
		return aaData;

	}
	

	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/HomeCountryTreatment /getStates" }, method = RequestMethod.GET)
	@ResponseBody
	public String getStates(Model model, @RequestParam(value = "Id", required = false) String Id,
			HttpServletRequest request) {
		List<String> allstates = corporateService.getStates(Id);
		model.addAttribute("allstates", allstates);
		logger.info("list of all states:" + allstates);
		return UtilityClass.convertorJson(allstates);

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/HomeCountryTreatment /getTreatment" }, method = RequestMethod.GET)
	@ResponseBody
	public String getTreatment(Model model, @RequestParam(value = "Id", required = false) String Id,
			HttpServletRequest request) {
		List<String> Treatment = corporateService.getTreatment(Id);
		model.addAttribute("allstates", Treatment);
		return UtilityClass.convertorJson(Treatment);

	}

	// api for all city
	@RequestMapping(value = { "/HomeCountryTreatment/getCity" }, method = RequestMethod.GET)
	@ResponseBody
	public String getcity(Model model, @RequestParam(value = "Id", required = false) String Id,
			HttpServletRequest request) {
		List<String> allcity = corporateService.getCities(Id);
		model.addAttribute("allcity", allcity);
		logger.info("list of all city:" + allcity);
		return UtilityClass.convertorJson(allcity);

	}

	// get list of insuranceName
	@RequestMapping(value = { "/HomeCountryTreatment/getInsuranceName" }, method = RequestMethod.GET)
	@ResponseBody
	public String getCountry() {
		List<String> names = corporateService.getInsuranceName();
		logger.info("List of insurance name:" + names);
		return UtilityClass.convertorJson(names);
	}

	/*-----------------------------------------------------------------------------------------------*/
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/corporate/FoodHandlerQuickLeads" }, method = RequestMethod.GET)
	public String FoodHandlerQuickLeads(Model model) {

		return "/corporate/FoodHandlerQuickLeads";
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/corporate/getFoodHandlerQuickLeads", method = RequestMethod.GET)
	@ResponseBody
	public String getFoodHandlerQuickLeads(@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate,
			@RequestParam("status") String status, @RequestParam("listEnquiryType") String listEnquiryType,
			Model model) {
	
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String Dept = user.getDepartment();
		List<LeadPriorityPojo> ListOfKeywords = masterService.getListOfActiveKeywords();
		if (status.equals("processing")) {
			if (startdate.equalsIgnoreCase(enddate)) {
				List<Source> checkDuplicateLeads = contactService.checkDuplicateLeads(startdate, enddate);
			}
			List<Source> pprocessingData = contactService.getFoodHandlerProcessingQuickLead(startdate, enddate, listEnquiryType,
					Dept);
			for (Source sourceobject : pprocessingData) {
				String enquirytype = sourceobject.getInquiryType();
				if (enquirytype.equals("MVT")) {
					String countrycode = sourceobject.getCountryCode();
					if (countrycode != null && !countrycode.isEmpty()) {
						String finalcontactno = countrycode.trim() + sourceobject.getCONTACT_NO().trim();
						sourceobject.setCONTACT_NO(finalcontactno);
					}
				}

			}
			String quickprocess = UtilityClass.convertorJson(pprocessingData);
			return quickprocess;
		}
		String listEmp = corporateService.getcorporateuser();
		model.addAttribute("listEmp", listEmp);
		List<Source> PendingData = contactService.getFoodHandlerQuickleads(startdate, enddate, listEnquiryType, Dept);
		String Keyword;
		for (Source sourceobject : PendingData) {
			String enquirytype = sourceobject.getInquiryType();
			if (enquirytype.equals("MVT")) {
				String countrycode = sourceobject.getCountryCode();
				if (countrycode != null && !countrycode.isEmpty()) {
					String finalcontactno = countrycode.trim() + sourceobject.getCONTACT_NO().trim();
					sourceobject.setCONTACT_NO(finalcontactno);
				}
			}
			Keyword = sourceobject.getUtm_term();
			if (Keyword != null && sourceobject.getSourceThrough().contains(("Quick Assistance_Google_Ads"))) {
				for (LeadPriorityPojo ListOfKeywordsoject : ListOfKeywords) {
					if ((sourceobject.getUtm_term().replaceAll("\\s", ""))
							.equalsIgnoreCase(ListOfKeywordsoject.getKeyworddetails().replaceAll("\\s", ""))) {
						sourceobject.setPagePriority(ListOfKeywordsoject.getKeywordpriority());
						break;
					}
				}
			} else if ((sourceobject.getSourceThrough() != null) && sourceobject.getSOURCE_LANDINGPAGE() != null
					&& (sourceobject.getSourceThrough().contains(("Quick Assistance_SEO")))
					&& (sourceobject.getSOURCE_LANDINGPAGE().contains("fitness-checkup-package-essentia.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("heart-checkup-package-superia.html")
							|| sourceobject.getSOURCE_LANDINGPAGE()
									.equalsIgnoreCase("master-health-checkup-package-prima.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("full-body-checkup-package-optima.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("health-checkup-package-young-couple.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("health-checkup-package-star-couple.html")
							|| sourceobject.getSOURCE_LANDINGPAGE()
									.equalsIgnoreCase("health-checkup-package-diamond-couple.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("health-checkup-package-gold-couple.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("family-health-checkup-package.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("family-health-checkup-package.html")
							|| sourceobject.getQUERY().contains("Full body check")
							|| sourceobject.getQUERY().contains("Whole body checkup")
							|| sourceobject.getQUERY().contains("Complete Body Checkup")
							|| sourceobject.getQUERY().contains("Prima Health Checkup")
							|| sourceobject.getQUERY().contains("Master Health Checkup")
							|| sourceobject.getQUERY().contains("Essential Heart Checkup")
							|| sourceobject.getQUERY().contains("Heart Check")
							|| sourceobject.getQUERY().contains("Fitness Checkup"))) {
				sourceobject.setPagePriority(1);
			} else {
				sourceobject.setPagePriority(4);
			}
			if (sourceobject.getPagePriority() == (0)) {
				sourceobject.setPagePriority(4);
			}
		}
		String aaData = UtilityClass.convertToJsonSerializeNulls(PendingData);
		return aaData;

	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping({ "/corporate/FoodHandlerUpdateForm" })
	public String FoodHandlerUpdateForm(Model model, @RequestParam(value = "Id", required = false) String Id,
			HttpServletRequest request) {
		return "/corporate/FoodHandlerUpdateForm";
	}
	 @RequestMapping(value = "/corporate/FoodHandlerUpdatefeedback", method = RequestMethod.POST)
	 @ResponseBody
	 public void FoodHandlerUpdatefeedback(@RequestParam(value = "flag", required = false) String flag,
				@ModelAttribute("processlead") ProcessLead processlead, BindingResult result) {
	    
	    System.out.println("Inside FoodHandlerUpdateFeedback");
	    CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		AllLead allLead = new AllLead();
		Leadprocess leadProc = new Leadprocess();
		AllFeedback allFeedback = new AllFeedback();

		Timestamp sqlProdate = new Timestamp(new Date().getTime());

		try {
			Clob clob = Hibernate.createClob(processlead.getQuery());
			allFeedback.setSourth(processlead.getListSourth());
			allFeedback.setArea(processlead.getAreaname());
			allFeedback.setCloserremark(clob);
			allFeedback.setStatus(processlead.getStatus());
			allFeedback.setSubstatus(processlead.getListsustatus());
			allFeedback.setValidinvalid(processlead.getValidinvalid());
			allFeedback.setOpenclosed(processlead.getOpenclose());
			allFeedback.setCurrentdate(sqlProdate);
			allFeedback.setUpdatedBy(user.getFirstName());
			allFeedback.setDepartment(user.getDepartment());
			allFeedback.setCreationdate(sqlProdate);
			allFeedback.setCheckup_type(processlead.getCheckup_type());
            
			// Parsing follow-up date and time
			String folldate = processlead.getFdatename();
			String folltime = processlead.getFdatetime();
			 Timestamp sqlFollowDate = null;
			 DateFormat dateFolFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
		        Date date = null;

		        // Parse folldate and folltime if both are provided
		        if (folldate != null && !folldate.trim().isEmpty() && folltime != null && !folltime.trim().isEmpty()) {
		            try {
		                // Concatenate folldate and folltime and parse
		                date = dateFolFormat.parse(folldate.trim() + " " + folltime.trim());
		                sqlFollowDate = new Timestamp(date.getTime());
		            } catch (ParseException e) {
		                System.err.println("Error parsing folldate and folltime: " + e.getMessage());
		                e.printStackTrace();
		            }
		        } else {
		            System.out.println("folldate or folltime is null or empty.");
		        }

		        // Output the parsed Timestamp for demonstration
		        System.out.println("Parsed follow-up Timestamp: " + sqlFollowDate);
			// Parsing lvaliddate
		        allFeedback.setFollowdate(sqlFollowDate);
			String lvaliddate = processlead.getLdate();
			Timestamp sqlLdate = null;
			if (lvaliddate != null && !lvaliddate.trim().isEmpty()) {
				try {
					DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
					 date = dateFormat.parse(lvaliddate.trim());
					sqlLdate = new Timestamp(date.getTime());
				} catch (ParseException e) {
					logger.error("Error parsing lvaliddate: " + e.getMessage());
				}
			}

			// If lvaliddate parsing failed, use the current timestamp
			if (sqlLdate == null) {
				sqlLdate = new Timestamp(new Date().getTime());
			}

			Timestamp sqlAsdate = new Timestamp(new Date().getTime());
			logger.info("Contact: " + processlead.getContact() + " Email: " + processlead.getEmail() + " City: "
					+ processlead.getCity());

			allLead.setLdate(sqlLdate);
			allLead.setAssigndate(sqlAsdate);
			allLead.setSource(processlead.getSource());
			allLead.setClientname(processlead.getClname());
			allLead.setContno(processlead.getContact().trim());
			allLead.setCallername(user.getFirstName());
			allLead.setCity(processlead.getCity());
			allLead.setEmail(processlead.getEmail());
			allLead.setQuery(processlead.getQuery());
			allLead.setSourth(processlead.getListSourth());
			allLead.setStatus(processlead.getStatus());
			allLead.setSubstatus(processlead.getListsustatus());
			allLead.setCloserremark(clob);
			allLead.setFollowdate(sqlFollowDate);
			allLead.setOpenclosed(processlead.getOpenclose());
			allLead.setValidinvalid(processlead.getValidinvalid());
			allLead.setAlternateno(processlead.getAlternateno());
			allLead.setUpdatedBy_list(user.getFirstName());
			allLead.setCreatedby(user.getFirstName());
			allLead.setCorporate_lead_type(processlead.getCorpoleadtype());
			allLead.setCheckup_type(processlead.getCheckup_type());
			allLead.setEmpno(processlead.getEmpno());
			allFeedback.setUpdatedBy_list(allLead.getUpdatedBy_list());
			allFeedback.setCompanyname(processlead.getCompanyname());
			allFeedback.setContno(processlead.getContact());
			allFeedback.setEmail(processlead.getEmail());

			leadProc.setLeadtype(getCorpLeadtype(processlead.getPageName()) + processlead.getListSourth());

			Integer countOfStatusOfSaleDone = contactService.GetSalesCount(processlead.getId());
			if ("Sale done".equalsIgnoreCase(processlead.getValidinreason()) && countOfStatusOfSaleDone == 0) {
				allLead.setSale_done_amount(processlead.getSale_done_amount());
			}

			String substatus = processlead.getListsustatus();
			allLead.setCompanyname(processlead.getCompanyname());
			allLead.setEmpno(processlead.getEmpno());
			allLead.setDesignation(processlead.getDesignation());

			leadProc.setLeadtype(getCorpLeadtype("FoodHandlerQuickLeads") + processlead.getListSourth());
			leadProc.setQue_id(processlead.getId());
			leadProc.setProccesdate(sqlProdate);
			leadProc.setStatus(processlead.getStatus());
			leadProc.setAllLead(allLead);

			allFeedback.setAllLead(allLead);

			logger.info("Feedback: " + allFeedback.getCloserremark());

			// Handling assignments based on status
			handleAssignment(processlead, allLead, allFeedback, leadProc);
		} catch (Exception e) {
			logger.error("An unexpected error occurred: " + e.getMessage());
		}
	}
		@PreAuthorize("isFullyAuthenticated()")
		@RequestMapping(value = { "/corporate/FoodHandlerLeadFollowUp" }, method = RequestMethod.GET)
		public String FoodHandlerLeadFollowUp(Model model) {
			logger.info("called Corporate Lead FollowUp");

			TreeMap<String, String> listEmpUname = sourceService.listEmpUname();
			model.addAttribute("listEmpUname", listEmpUname);

			return "/corporate/FoodHandlerLeadFollowUp";
		}
		@PreAuthorize("isFullyAuthenticated()")
		@RequestMapping(value = { "/corporate/getFoodHandlerLeadFollowUp" }, method = RequestMethod.GET)
		@ResponseBody
		public String getFoodHandlerLeadFollowUp(@RequestParam("startdate") Date startdate,
				@RequestParam("enddate") Date enddate, @RequestParam("caller_name") String callername,
				HttpServletRequest request) {

			logger.info("Collecting All Corporate Lead FollowUp From DB");
			logger.info("With dates : " + startdate + "" + enddate);
			
			List<CorporateLead> foodHandlerleadFollowUp = corporateService.listfoodhandlerleadFollowUp(startdate, enddate,
					callername);
			String aaData = UtilityClass.convertToJsonSerializeNulls(foodHandlerleadFollowUp);
			return aaData;
		}
		@PreAuthorize("isFullyAuthenticated()")
		@RequestMapping(value = "/corporate/updateFoodHandlerFeedback", method = RequestMethod.POST)
		@ResponseBody
		public String updateFoodHandlerFeedback(@ModelAttribute("updateLead") ProcessLead updateLead, BindingResult result) {
			logger.info("Record_Id : " + updateLead.getId());
			logger.info("Sub Status : " + updateLead.getListsustatus());
			CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			Session session = sessionFactory.openSession();
			String status = updateLead.getOpenclose();
			logger.info("getLeadstatus " + status);
			Integer followupCount = corporateService.getFollowUpCount(updateLead.getId());
			// -------Format followUp date ----------------
			DateFormat dateFolFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
			Date date = null;
			Timestamp sqlfolodate = null;
			if (updateLead.getFdatetime() == null) {
				updateLead.setFdatetime("00:00");
			} else {
				updateLead.setFdatetime(updateLead.getFdatetime());
			}
			if (!((updateLead.getEnquiryStatus().equalsIgnoreCase("Closed- Lost,R"))
					&& ((updateLead.getStatusreason().equalsIgnoreCase("Duplicate Lead")) || (updateLead.getStatusreason()
							.equalsIgnoreCase("Three time contacted but not interested"))))) {
				if (updateLead.getFdatename() != null && !updateLead.getFdatename().isEmpty()) {
					try {
						date = dateFolFormat.parse(updateLead.getFdatename() + " " + updateLead.getFdatetime());
					} catch (ParseException e) {
						e.printStackTrace();
					}
					sqlfolodate = new Timestamp(date.getTime());
				}
			}
			DateFormat dateRenewalFormat = new SimpleDateFormat("yyyy-MM-dd");
			Timestamp sqlrenewaldate = null;
			if (updateLead.getRenewaldate() != null) {
				try {
					date = dateRenewalFormat.parse(updateLead.getRenewaldate());
				} catch (ParseException e) {
					e.printStackTrace();
				}
				sqlrenewaldate = new Timestamp(date.getTime());
			}
			// -------Format renewal date -----------------

			// ---------------- setup AllLead ---------------
			AllLead leadData = (AllLead) session.load(AllLead.class, updateLead.getId());
			logger.info("Before Update : " + leadData);
			leadData.setNo_of_followups(followupCount + 1);
			leadData.setStatus(updateLead.getStatus());
			leadData.setContno(updateLead.getContno());
			leadData.setEmail(updateLead.getEmail());
			leadData.setValidinvalid(updateLead.getValidinvalid());
			leadData.setCity(updateLead.getCity());
			leadData.setClientname(updateLead.getClname());
			leadData.setAlternateno(updateLead.getAlternateno());
			leadData.setCompanyname(updateLead.getCompanyname());
			leadData.setEmpno(updateLead.getEmpno());
			leadData.setDesignation(updateLead.getDesignation());
			leadData.setEmail(updateLead.getEmail());
			leadData.setPkg_pitched(updateLead.getPkg_pitched());
			leadData.setMo_corporate_id(updateLead.getMo_corporate_id());
			leadData.setAge(updateLead.getAge());
			leadData.setGender(updateLead.getGender());
			leadData.setPkg_pitched(updateLead.getPkg_pitched());
			leadData.setCheckup_type(updateLead.getCheckup_type());
			Clob clob = Hibernate.createClob(updateLead.getClrname());
			leadData.setCloserremark(clob);
			leadData.setCoverage_location(updateLead.getCoverage_location());
			leadData.setProduct(updateLead.getProduct());
			leadData.setSubproduct(updateLead.getSubproduct());
			leadData.setContract_value(updateLead.getContract_value());
			leadData.setEmpno(updateLead.getEmpno());
			String substatus = updateLead.getListsustatus();
			String[] enquiryStatusVal = updateLead.getEnquiryStatus().split(",");
			if ("D".equalsIgnoreCase(enquiryStatusVal[1])) {
				leadData.setRenewaldate(sqlrenewaldate);
			}
			leadData.setAttachment(updateLead.getAttachment());
			AllFeedback allFeedback = new AllFeedback();
			if (leadData.getUpdatedBy_list() != null) {
				String listupdatedBy = "";
				if (!leadData.getUpdatedBy_list().contains(updateLead.getCallerlist())) {
					listupdatedBy = leadData.getUpdatedBy_list() + "," + updateLead.getCallerlist();
				} else {

					listupdatedBy = leadData.getUpdatedBy_list();
				}

				leadData.setUpdatedBy_list(listupdatedBy);
				allFeedback.setUpdatedBy_list(leadData.getUpdatedBy_list());
			} else {
				leadData.setUpdatedBy_list(updateLead.getCallerlist());
				allFeedback.setUpdatedBy_list(leadData.getUpdatedBy_list());
			}
			allFeedback.setCompanyname(leadData.getCompanyname());
			// ---------------- setup Feedback ------------------
			if ((updateLead.getEnquiryStatus().equalsIgnoreCase("Closed- Lost,R"))
					&& ((updateLead.getStatusreason().equalsIgnoreCase("Duplicate Lead")) || (updateLead.getStatusreason()
							.equalsIgnoreCase("Three time contacted but not interested")))) {
				leadData.setFollowdate(null);
				allFeedback.setFollowdate(null);
				leadData.setNext_Followup_Type("Last Followup");
				allFeedback.setNext_followup_type("Last Followup");
				allFeedback.setOpenclosed("Closed- Lost");
				leadData.setOpenclosed("Closed- Lost");
				leadData.setCoverage_location(updateLead.getCoverage_location());
			} else if ((updateLead.getEnquiryStatus().equalsIgnoreCase("Closed- Lost,R"))
					&& !((updateLead.getStatusreason().equalsIgnoreCase("Duplicate Lead")) || (updateLead.getStatusreason()
							.equalsIgnoreCase("Three time contacted but not interested")))) {
				leadData.setOpenclosed("Closed- Lost");
				allFeedback.setOpenclosed("Closed- Lost");
				leadData.setFollowdate(sqlfolodate);
				allFeedback.setFollowdate(sqlfolodate);
				allFeedback.setNext_followup_type(updateLead.getNext_followup_type());
				leadData.setNext_Followup_Type(updateLead.getNext_followup_type());
			} else {
				leadData.setFollowdate(sqlfolodate);
				allFeedback.setFollowdate(sqlfolodate);
				allFeedback.setNext_followup_type(updateLead.getNext_followup_type());
				leadData.setNext_Followup_Type(updateLead.getNext_followup_type());
				leadData.setOpenclosed(updateLead.getOpenclose());
				allFeedback.setOpenclosed(updateLead.getOpenclose());
			}

			allFeedback.setSourth(leadData.getSourth());
			allFeedback.setCheckup_type(leadData.getCheckup_type());
			clob = Hibernate.createClob(updateLead.getClrname());
			allFeedback.setCloserremark(clob);
			allFeedback.setStatus(updateLead.getStatus());
			allFeedback.setContno(updateLead.getContno());
			allFeedback.setEmail(updateLead.getEmail());
			if ("Assign To Corporate Sales".equalsIgnoreCase(updateLead.getListsustatus())) {

				leadData.setDistruby(corporateService.getcorporateuser());
			} else if ("Assign To Empanelment".equalsIgnoreCase(updateLead.getListsustatus())) {
				leadData.setDistruby(corporateService.getempanelmentuser());
				if (leadData.getEmail() != null && leadData.getEmail().length() > 4) {
					Boolean CoEmpmail = UtilityClass.callToSendEmail("CorporateAndEmpanelment",
							"" + leadData.getRecord_id(), leadData.getEmail(), "www.indushealthplus.com",
							"CORPORATE_EMPANELMENT", null);
					if (CoEmpmail) {
						logger.info("CorporateMail sent successfully for " + leadData.getEmail());
					} else {
						logger.info("CorporateMail not sent successfully for " + leadData.getEmail());
					}
				}
			} else if ("Assign To Telesales".equalsIgnoreCase(updateLead.getListsustatus())) {
				leadData.setDistruby(corporateService.getTelesalesuser());
			}
			allFeedback.setSubstatus(updateLead.getListsustatus());
			allFeedback.setValidinvalid(updateLead.getValidinvalid());
			allFeedback.setCurrentdate(new Timestamp(new Date().getTime()));
			allFeedback.setAllLead(leadData);
			allFeedback.setUpdatedBy(updateLead.getCallerlist());
			allFeedback.setDepartment(user.getDepartment());
			allFeedback.setValidinreason(updateLead.getValidinreason());
			allFeedback.setArea(updateLead.getAreaname());
			allFeedback.setPkg_pitched(updateLead.getPkg_pitched());
			allFeedback.setCreationdate(new Timestamp(new Date().getTime()));
			allFeedback.setEnquiryStatus(enquiryStatusVal[0]);
			allFeedback.setFollowup_type(updateLead.getFollowup_type());
			allFeedback.setNext_followup_type(updateLead.getNext_followup_type());
			allFeedback.setProduct(updateLead.getProduct());
			allFeedback.setSubproduct(updateLead.getSubproduct());
			allFeedback.setSendTo(updateLead.getSendTo());
			allFeedback.setCc(updateLead.getCc());
			allFeedback.setSubject(updateLead.getSubject());
			allFeedback.setBody(updateLead.getBody());
			// ---------------- setup Feedback Ends ------------------
			Integer enquiryStatus = corporateService.getEquiryStatus(updateLead.getEnquiryStatus());
			allFeedback.setCompletion_percent(enquiryStatus);
			allFeedback.setStatusreason(updateLead.getStatusreason());
			allFeedback.setAttachment(updateLead.getAttachment());
			if ("D".equalsIgnoreCase(enquiryStatusVal[1])) {
				allFeedback.setRenewaldate(sqlrenewaldate);
				allFeedback.setContract_value(updateLead.getContract_value());
			}
			// Meeting Mailer
			if (updateLead.getFollowup_type().equalsIgnoreCase("Meeting")) {
				@SuppressWarnings("rawtypes")
				List listCorpoMailIds = corporateService.listCorpoMailIds();
				String emailto = listCorpoMailIds.toString();
				emailto = emailto.replace("[", "").replace("]", "");
				emailto = "shailesh.thakare@indushealthplus.com";
				String userInfo = updateLead.getClname() + '|' + updateLead.getEmail() + '|' + updateLead.getCompanyname()
						+ '|' + updateLead.getCity() + '|' + allFeedback.getFollowdate();
				Boolean mail = UtilityClass.callToSendEmail("CorporateMeetingMail", leadData.getContno(), emailto,
						"www.indushealthplus.com", "CORPORATE_MEETING_MAIL", userInfo);
				if (mail) {
					logger.info("CorporateMail sent successfully.");
				} else {
					logger.info("CorporateMail not sent successfully.");
				}
			}
			if (updateLead.getNext_followup_type().equalsIgnoreCase("Meeting")) {
				String cc = updateLead.getCc();
				String sendTo = updateLead.getSendTo();
				String subject = updateLead.getSubject();
				String body = updateLead.getBody();
				@SuppressWarnings("rawtypes")
				List listCorpoMailIds = corporateService.listCorpoMailIds();
				String emailto = listCorpoMailIds.toString();
				emailto = emailto.replace("[", "").replace("]", "");
				emailto = sendTo + "|" + cc + "|" + subject + "|" + body;
				String userInfo = updateLead.getClname() + '|' + updateLead.getEmail() + '|' + updateLead.getCompanyname()
						+ '|' + updateLead.getCity() + '|' + allFeedback.getFollowdate();
				if (emailto != null && emailto.length() > 4) {
					Boolean negomail = UtilityClass.callToSendEmail("MeetingMailerSetting", leadData.getContno(), emailto,
							"www.indushealthplus.com", "CORPORATE_NEGOTIATION_MAIL", userInfo);
					if (negomail) {
						logger.info("CorporateMail Negotiation Mail sent successfully.");
					} else {
						logger.info("CorporateMail Negotiation Mail not sent successfully.");
					}
				}
			}
			String hql = "select leadProcess from Leadprocess leadProcess where leadProcess.AllLead.record_id = :recordid";
			Leadprocess leadProcess = (Leadprocess) session.createQuery(hql).setParameter("recordid", updateLead.getId())
					.uniqueResult();
			if ("Assign To Corporate Sales".equalsIgnoreCase(updateLead.getListsustatus())
					|| "Assign To Empanelment".equalsIgnoreCase(updateLead.getListsustatus())) {
				leadData.setSubstatus(updateLead.getListsustatus());
				leadData.setCompanyname(updateLead.getCompanyname());
				leadData.setEmpno(updateLead.getEmpno());
				leadProcess.setLeadtype(getLeadtype("QuickLeads") + leadData.getSourth());
				allFeedback.setAllLead(leadData);

				corporateService.updateCorporateContact(allFeedback, leadProcess);
				return "";
			} else if ("Assign To Telesales".equalsIgnoreCase(updateLead.getListsustatus())) {
				leadData.setSubstatus(updateLead.getListsustatus());
				leadData.setCompanyname(updateLead.getCompanyname());
				leadData.setEmpno(updateLead.getEmpno());
				leadProcess.setLeadtype(getLeadtype("CorporateQuickLeads") + leadData.getSourth());
				allFeedback.setAllLead(leadData);
				Source source = new Source();
				corporateService.updateCorpContact(source, allFeedback, leadProcess);

				return "";
			}

			// ---------------- setup AllLead Ends ---------------
			// -----------------setup TR Feedback starts--------------
			if (substatus != null && substatus.equals("Payment Received")) {
				TRFeedback trFeedback = new TRFeedback();
				String orderId = "select testHdfc.record_id from Test_hdfc testHdfc where testHdfc.trackid= :trOrderId and testHdfc.result= 'CAPTURED'";
				Integer trOrderId = (Integer) session.createQuery(orderId)
						.setParameter("trOrderId", updateLead.getTrRecordID()).uniqueResult();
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
					Query query = session.createQuery(
							"select alllead.city, alllead.source from AllLead alllead where alllead.record_id = :recordid")
							.setParameter("recordid", updateLead.getId());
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
				if (substatus != null && substatus.equals("Payment Received") && updateLead.getTrRecordID() != null
						&& !updateLead.getTrRecordID().trim().isEmpty()) {
					leadProcess.setOrderId(updateLead.getTrRecordID());
				}
				if (substatus != null && substatus.equals("Sale Done") && updateLead.getTrMemberID() != null
						&& !updateLead.getTrMemberID().trim().isEmpty()) {
					leadProcess.setMemberId(updateLead.getTrMemberID());
				}
				leadProcess.setAllLead(leadData);
				contactService.addContact(allFeedback, leadProcess);
				logger.info("updated");
			} else {
				logger.info("else order id : " + updateLead.getTrRecordID());
				logger.info("else member id : " + updateLead.getTrMemberID());

				leadProcess.setStatus(status);
				if (substatus != null && substatus.equals("Payment Received") && updateLead.getTrRecordID() != null
						&& !updateLead.getTrRecordID().trim().isEmpty()) {
					leadProcess.setOrderId(updateLead.getTrRecordID());
				}
				if (substatus != null && substatus.equals("Sale Done") && updateLead.getTrMemberID() != null
						&& !updateLead.getTrMemberID().trim().isEmpty()) {
					leadProcess.setMemberId(updateLead.getTrMemberID());
				}
				contactService.updateContact(allFeedback, leadProcess);
				logger.info("updated");
			}
			session.close();
			return "";
		}
		
	
		@PreAuthorize("isFullyAuthenticated()")
		@RequestMapping(value = { "/corporate/exportFoodHandlerLeadfollowup" }, method = RequestMethod.GET)
		public ModelAndView exportFoodHandlerLeadfollowup(@RequestParam("startdate") Date startDate,
				@RequestParam("enddate") Date endDate,
				@RequestParam(value = "caller_name", required = false) String callerName) {
			logger.info("Exporting All B2B Corporate Lead Feedback From DB");
			logger.info("With dates : " + startDate + " " + endDate + " Caller name: " + callerName);
			List<CorporateLead> fssaiLeadFollowUp = corporateService.listfoodhandlerleadFollowUp(startDate, endDate, callerName);
			return new ModelAndView("exportFoodHandlerLeadfollowup", "dataExportFollowUpfssai", fssaiLeadFollowUp);
		}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/corporate/CorporateQuickLeads" }, method = RequestMethod.GET)
	public String CorporateQuickLeads(Model model) {

		return "/corporate/CorporateQuickLeads";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/corporate/getCorporateQuickLeads", method = RequestMethod.GET)
	@ResponseBody
	public String getCorporateQuickLeads(@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate, @RequestParam("status") String status,
			@RequestParam("listEnquiryType") String listEnquiryType, Model model) {

		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String Dept = user.getDepartment();
		List<LeadPriorityPojo> ListOfKeywords = masterService.getListOfActiveKeywords();
		if (status.equals("processing")) {
			if (startdate.equalsIgnoreCase(enddate)) {
				List<Source> checkDuplicateLeads = contactService.checkDuplicateLeads(startdate, enddate);
			}
			List<Source> pprocessingData = contactService.getCorporateProcessingQuickLead(startdate, enddate,
					listEnquiryType, Dept);
			for (Source sourceobject : pprocessingData) {
				String enquirytype = sourceobject.getInquiryType();
				if (enquirytype.equals("MVT")) {
					String countrycode = sourceobject.getCountryCode();
					if (countrycode != null && !countrycode.isEmpty()) {
						String finalcontactno = countrycode.trim() + sourceobject.getCONTACT_NO().trim();
						sourceobject.setCONTACT_NO(finalcontactno);
					}
				}

			}
			String quickprocess = UtilityClass.convertorJson(pprocessingData);
			return quickprocess;
		}
		String listEmp = corporateService.getcorporateuser();
		model.addAttribute("listEmp", listEmp);
		List<Source> PendingData = contactService.getCorporateQuickleads(startdate, enddate, listEnquiryType, Dept);
		String Keyword;
		for (Source sourceobject : PendingData) {
			String enquirytype = sourceobject.getInquiryType();
			if (enquirytype.equals("MVT")) {
				String countrycode = sourceobject.getCountryCode();
				if (countrycode != null && !countrycode.isEmpty()) {
					String finalcontactno = countrycode.trim() + sourceobject.getCONTACT_NO().trim();
					sourceobject.setCONTACT_NO(finalcontactno);
				}
			}
			Keyword = sourceobject.getUtm_term();
			if (Keyword != null && sourceobject.getSourceThrough().contains(("Quick Assistance_Google_Ads"))) {
				for (LeadPriorityPojo ListOfKeywordsoject : ListOfKeywords) {
					if ((sourceobject.getUtm_term().replaceAll("\\s", ""))
							.equalsIgnoreCase(ListOfKeywordsoject.getKeyworddetails().replaceAll("\\s", ""))) {
						sourceobject.setPagePriority(ListOfKeywordsoject.getKeywordpriority());
						break;
					}
				}
			} else if ((sourceobject.getSourceThrough() != null) && sourceobject.getSOURCE_LANDINGPAGE() != null
					&& (sourceobject.getSourceThrough().contains(("Quick Assistance_SEO")))
					&& (sourceobject.getSOURCE_LANDINGPAGE().contains("fitness-checkup-package-essentia.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("heart-checkup-package-superia.html")
							|| sourceobject.getSOURCE_LANDINGPAGE()
									.equalsIgnoreCase("master-health-checkup-package-prima.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("full-body-checkup-package-optima.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("health-checkup-package-young-couple.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("health-checkup-package-star-couple.html")
							|| sourceobject.getSOURCE_LANDINGPAGE()
									.equalsIgnoreCase("health-checkup-package-diamond-couple.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("health-checkup-package-gold-couple.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("family-health-checkup-package.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("family-health-checkup-package.html")
							|| sourceobject.getQUERY().contains("Full body check")
							|| sourceobject.getQUERY().contains("Whole body checkup")
							|| sourceobject.getQUERY().contains("Complete Body Checkup")
							|| sourceobject.getQUERY().contains("Prima Health Checkup")
							|| sourceobject.getQUERY().contains("Master Health Checkup")
							|| sourceobject.getQUERY().contains("Essential Heart Checkup")
							|| sourceobject.getQUERY().contains("Heart Check")
							|| sourceobject.getQUERY().contains("Fitness Checkup"))) {
				sourceobject.setPagePriority(1);
			} else {
				sourceobject.setPagePriority(4);
			}
			if (sourceobject.getPagePriority() == (0)) {
				sourceobject.setPagePriority(4);
			}
		}
		String aaData = UtilityClass.convertToJsonSerializeNulls(PendingData);
		return aaData;
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping({ "/corporate/FoodHandlerLeadFollowUpUpdate" })
	public String FoodHandlerLeadFollowUpUpdate(Model model, @RequestParam(value = "Id", required = false) String Id,
			HttpServletRequest request) {
		String getValidinvalid = corporateService.validinvalid(Id);
		if (corporateService.validinvalid(Id) != null) {
			getValidinvalid = getValidinvalid.toLowerCase();
		}
		List<FollowupTypeMaster> getFollowupTypes = corporateService.listFollowupTypes();
		model.addAttribute("getfollowupTypes", getFollowupTypes);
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
		String pk_pitched = null;
		String company = null;
		String empno = null;
		String contno = null;
		String designation = null;
		String coverage_location = null;
		String product = null;
		String followup_type = null;
		String no_of_followups = null;
		String ledatypecorpo = null;
		String checkup_type=null;
		String corporate_lead_type=null;
		String getSubStatus[] = corporateService.checkLeadStatus(Id);
		if (getSubStatus != null) {
		    // Extracting values from the array and assigning default values if necessary
		   subStatus = getSubStatus[0] != null ? getSubStatus[0] : "";
		     openclose = getSubStatus[1] != null ? getSubStatus[1].toLowerCase() : "";
		     status = getSubStatus[2] != null ? getSubStatus[2].toLowerCase() : "";
		     city = getSubStatus[3] != null ? getSubStatus[3] : "";
		     age = getSubStatus[4] != null ? getSubStatus[4] : "";
		     email = getSubStatus[5] != null ? getSubStatus[5] : "";
		     name = getSubStatus[6] != null ? getSubStatus[6] : "";
		     alternateno = getSubStatus[7] != null ? getSubStatus[7] : "";
		    gender = getSubStatus[8] != null ? getSubStatus[8] : "";
		     area = getSubStatus[9] != null ? getSubStatus[9] : "";
		     pk_pitched = getSubStatus[10] != null ? getSubStatus[10] : "";
		     company = getSubStatus[11] != null ? getSubStatus[11] : "";
		     empno = getSubStatus[12] != null ? getSubStatus[12] : "";
		     contno = getSubStatus[13] != null ? getSubStatus[13] : "";
		     designation = getSubStatus[14] != null ? getSubStatus[14] : "";
		     coverage_location = getSubStatus[15] != null ? getSubStatus[15] : "";
		     checkup_type = getSubStatus[16] != null ? getSubStatus[16] : "";
		     followup_type = getSubStatus[17] != null ? getSubStatus[17] : "";
		     no_of_followups = getSubStatus[18] != null ? getSubStatus[18] : "";
		     corporate_lead_type = getSubStatus[19] != null ? getSubStatus[19] : "NormalCorporate";  // Default value if null
		    checkup_type = getSubStatus[24] != null ? getSubStatus[24] : "";  // Default value if null
		    
		    // Logging the checkup type to the console
	
		}
		model.addAttribute("ledatypecorpo", ledatypecorpo);
		List<String> allcity = sourceService.cityLisy();
		model.addAttribute("allcity", allcity);
		model.addAttribute("SubStatus", subStatus);
		model.addAttribute("openclose", openclose);
		model.addAttribute("status", status);
		model.addAttribute("fcity", city);
		model.addAttribute("clocation", coverage_location);
		model.addAttribute("fage", age);
		model.addAttribute("femail", email);
		model.addAttribute("fname", name);
		model.addAttribute("falternateno", alternateno);
		model.addAttribute("fgender", gender);
		model.addAttribute("area", area);
		model.addAttribute("pkg_pitched", pk_pitched);
		model.addAttribute("companyname", company);
		model.addAttribute("empno", empno);
		model.addAttribute("contno", contno);
		model.addAttribute("designation", designation);
		model.addAttribute("no_of_followups", no_of_followups);
		model.addAttribute("checkup_type", checkup_type);
		List<String> getdependIndepend = corporateService.getIndependdatalist(Id);
		model.addAttribute("product", getdependIndepend);

		/*if (!product.isEmpty()) {
			model.addAttribute("productdata", product);
		} else {
			model.addAttribute("productdata", "No Product");
		}*/
		List<String> getdepend = corporateService.getdependdatalist(Id);
		model.addAttribute("subproduct", getdepend);
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		model.addAttribute("loginuser1", user.getFirstName());
		List<IhpInvalidReason> validinvalid = contactService.ValidInvalidReson();
		model.addAttribute("reason", UtilityClass.convertorJson(validinvalid));
		String getmodeldata = corporateService.listFeedbacksForRecordIDCorp(Id);
		model.addAttribute("getmodeldata", getmodeldata);
		List<String> listSustatus = corporateService.listSubs();
		model.addAttribute("listsustatus", listSustatus);
		String inquirytypelist = corporateService.getInquiry_type(Id);
		model.addAttribute("designation", designation);
		model.addAttribute("inquirytypelist", inquirytypelist);
		String feedbackList = sourceService.listFeedbacksForRecordID(Id);
		model.addAttribute("feedbackList", feedbackList);
		return "/corporate/FoodHandlerLeadFollowUpUpdate";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping({ "/corporate/CorpUpdateForm" })
	public String CorpUpdateForm(Model model, @RequestParam(value = "Id", required = false) String Id,
			HttpServletRequest request) {
		return "/corporate/CorpUpdateForm";
	}

	public String getCorpLeadtype(String pagename) {
		if (pagename.equals("CorporateQuickLeads")) {
			return "Online-LF-";
		}
		return "Offline-LF-";
	}

	@RequestMapping(value = { "/getAllCity" }, method = RequestMethod.GET)
	@ResponseBody
	public String getCity() {
		List<String> city = corporateService.getCity();
		return UtilityClass.convertorJson(city);
	}

	@RequestMapping(value = { "/getEnquiryStatus" }, method = RequestMethod.GET)
	@ResponseBody
	public String getEnquiryStatus() {
		List<String> EnquiryStatus = corporateService.getEnquiryStatus();
		return UtilityClass.convertorJson(EnquiryStatus);
	}

	@RequestMapping(value = { "/getAllSource" }, method = RequestMethod.GET)
	@ResponseBody
	public String getSource() {
		List<String> listsour = contactService.listNewSources();
		return UtilityClass.convertorJson(listsour);
	}

	@RequestMapping(value = { "/getAllSourth" }, method = RequestMethod.GET)
	@ResponseBody
	public String getSourth() {
		List<String> listSourth = contactService.listSourTh();
		return UtilityClass.convertorJson(listSourth);
	}

	@RequestMapping(value = { "/getAllCountry" }, method = RequestMethod.GET)
	@ResponseBody
	public String getAllCountry() {
		List<String> city = corporateService.getCountries();
		return UtilityClass.convertorJson(city);
	}
	@RequestMapping(value = { "/getInsuranceName" }, method = RequestMethod.GET)
	@ResponseBody
	public String getInsuranceName() {
	List<String> InsuranceName = corporateService.getInsuranceName();
;
		return UtilityClass.convertorJson(InsuranceName);
	}
	@RequestMapping(value = { "/getSpecialty" }, method = RequestMethod.GET)
	@ResponseBody
	public String getSpecialty() {
		List<String> specialty = corporateService.getSpecialty();
		return UtilityClass.convertorJson(specialty);
	}

	@RequestMapping(value = { "/getAllEnquiryStatusList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getEnquiryStatusList() {
		List<String> city = corporateService.getEnquiryStatusList();
		return UtilityClass.convertorJson(city);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/corporate/createLead")
	public String createCorpLead(Model model, @RequestParam(value = "Id", required = false) String Id,
			HttpServletRequest request) {
		List<String> allcity = sourceService.cityLisy();
		model.addAttribute("allcity", allcity);

		List<String> listSourth = sourceService.listSourTh();
		model.addAttribute("listSourth", listSourth);

		List<String> listsour = sourceService.listNewSources();
		model.addAttribute("listsour", listsour);

		return "/corporate/createLead";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/corporate/addCorpNewLead", method = RequestMethod.POST)
	@ResponseBody
	public void addCorpLeads(@RequestParam(value = "flag", required = false) String flag,
			@ModelAttribute("newcorporatelead") ProcessLead processlead, BindingResult result) {

		logger.info("New corporate added as : " + processlead);
		logger.info("Lead date : " + processlead.getLdate());
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		AllLead allLead = new AllLead();
		Leadprocess leadproc = new Leadprocess();
		AllFeedback allFeedback = new AllFeedback();
		Timestamp sqlProdate = new Timestamp(new Date().getTime());
		Clob clob = Hibernate.createClob(processlead.getQuery());
		allFeedback.setSourth(processlead.getListSourth());
		allFeedback.setArea(processlead.getAreaname());
		allFeedback.setCloserremark(clob);
		allFeedback.setStatus(processlead.getStatus());
		allFeedback.setSubstatus(processlead.getListsustatus());
		allFeedback.setValidinvalid(processlead.getValidinvalid());
		allFeedback.setOpenclosed(processlead.getOpenclose());
		allFeedback.setCurrentdate(sqlProdate);
		allFeedback.setUpdatedBy(user.getFirstName());
		allFeedback.setValidinreason(processlead.getValidinreason());

		allFeedback.setDepartment(user.getDepartment());
		allFeedback.setCreationdate(new Timestamp(new Date().getTime()));

		String folldate = processlead.getFdatename();
		String folltime = processlead.getFdatetime();

		DateFormat dateFolFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date date = null;
		Timestamp sqlfolodate = null;

		if (folldate != null && !folldate.trim().isEmpty() && folltime != null && !folltime.trim().isEmpty()) {
			// Trim the date and time strings before parsing
			try {
				date = dateFolFormat.parse(folldate.trim() + " " + folltime.trim());
			} catch (ParseException e) {
				e.printStackTrace();
			}
			if (date != null) {
				sqlfolodate = new Timestamp(date.getTime());
			}
		}

		// Check for valid date string in lvaliddate
		String lvaliddate = processlead.getLdate();
		if (lvaliddate != null && !lvaliddate.trim().isEmpty()) {
			try {
				date = dateFormat.parse(lvaliddate);
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}

		// Handle the case where parsing failed for lvaliddate
		if (date == null) {
			// Handle the error or provide a default value as needed
		} else {
			// Successfully parsed lvaliddate
		}

		Timestamp sqlLdate = new Timestamp(date.getTime());
		Timestamp sqlAsdate = new Timestamp(new Date().getTime());
		logger.info("hello mobile : " + processlead.getContact() + " Email : " + processlead.getEmail() + " : "
				+ processlead.getCity());
		allLead.setLdate(sqlLdate);
		allLead.setAssigndate(sqlAsdate);
		allLead.setSource(processlead.getSource());
		allLead.setClientname(processlead.getClname());
		allLead.setContno(processlead.getContact().trim());
		allLead.setCallername(user.getFirstName());
		allLead.setCity(processlead.getCity());
		allLead.setEmail(processlead.getEmail());
		allLead.setQuery(processlead.getQuery());
		allLead.setDistruby(corporateService.getuaecorporateAdmin());
		allLead.setSourth(processlead.getListSourth());
		allLead.setNo_of_followups(1);
		allLead.setStatus(processlead.getStatus());
		allLead.setSubstatus(processlead.getListsustatus());
		clob = Hibernate.createClob(processlead.getQuery());
		allLead.setCloserremark(clob);
		allLead.setFollowdate(sqlfolodate);
		allLead.setOpenclosed(processlead.getOpenclose());
		allLead.setValidinvalid(processlead.getValidinvalid());
		allLead.setAlternateno(processlead.getAlternateno());
		allLead.setGender(processlead.getGender());
		allLead.setAge(processlead.getAge());
		allLead.setUpdatedBy_list(user.getFirstName());
		allLead.setCreatedby(user.getFirstName());
		allLead.setCorporate_lead_type(processlead.getCorpoleadtype());
		allFeedback.setUpdatedBy_list(allLead.getUpdatedBy_list());
		allFeedback.setCompanyname(processlead.getCompanyname());
		allFeedback.setContno(processlead.getContact());
		allFeedback.setEmail(processlead.getEmail());
		leadproc.setLeadtype(getLeadtype(processlead.getPageName()) + processlead.getListSourth());
		@SuppressWarnings("unused")
		String substatus = processlead.getListsustatus();
		allLead.setAssignto(corporateService.getuaecorporateAdmin());
		allLead.setCompanyname(processlead.getCompanyname());
		allLead.setEmpno(processlead.getEmpno());
		allLead.setDesignation(processlead.getDesignation());
		leadproc.setLeadtype(getCorpLeadtype("CorporateQuickLeads") + processlead.getListSourth());

		leadproc.setQue_id(processlead.getId());
		leadproc.setProccesdate(sqlProdate);
		leadproc.setStatus(processlead.getStatus());
		leadproc.setAllLead(allLead);
		allFeedback.setAllLead(allLead);
		logger.info("get feedback : " + allFeedback.getCloserremark());
		if ("Assign To Corporate Sales".equalsIgnoreCase(processlead.getListsustatus())) {
			String emailto = processlead.getEmail();
			String userInfo = processlead.getClname() + '|' + processlead.getCompanyname() + '|'
					+ processlead.getDesignation();

			if (emailto != null && emailto.length() > 4) {
				Boolean mail = UtilityClass.callToSendEmail("CorporateIntroductionMail", processlead.getClname(),
						emailto, "www.indushealthplus.com", "CORPORATE_INTRODUCTION_MAIL", userInfo);
				if (mail) {
					logger.info("CorporateIntroductionMail sent successfully.");
				} else {
					logger.info("CorporateIntroductionMail not sent successfully.");
				}
			}
		}
		if ("Assign To Corporate Sales".equalsIgnoreCase(processlead.getListsustatus())) {
			corporateService.updateInquirytype(processlead.getId(), processlead.getCompanyname(),
					processlead.getEmpno(), "CORPORATE", processlead.getCorporate_email());
			corporateService.addUaeLeadContact(allFeedback, leadproc);
			return;
		}
		contactService.addContact(allFeedback, leadproc);

		PopupTracker tracker = (PopupTracker) applicationContext.getBean("popuptracker");
		tracker.getTrackedLeads().remove(processlead.getId());
	}

	@RequestMapping(value = "/corporate/CorpUpdatefeedback", method = RequestMethod.POST)
	@ResponseBody
	public void CorpUpdatefeedback(@RequestParam(value = "flag", required = false) String flag,
			@ModelAttribute("processlead") ProcessLead processlead, BindingResult result) {

		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		AllLead allLead = new AllLead();
		Leadprocess leadProc = new Leadprocess();
		AllFeedback allFeedback = new AllFeedback();

		Timestamp sqlProdate = new Timestamp(new Date().getTime());

		try {
			Clob clob = Hibernate.createClob(processlead.getQuery());
			allFeedback.setSourth(processlead.getListSourth());
			allFeedback.setArea(processlead.getAreaname());
			allFeedback.setCloserremark(clob);
			allFeedback.setStatus(processlead.getStatus());
			allFeedback.setSubstatus(processlead.getListsustatus());
			allFeedback.setValidinvalid(processlead.getValidinvalid());
			allFeedback.setOpenclosed(processlead.getOpenclose());
			allFeedback.setCurrentdate(sqlProdate);
			allFeedback.setUpdatedBy(user.getFirstName());
			allFeedback.setDepartment(user.getDepartment());
			allFeedback.setCreationdate(sqlProdate);

			// Parsing follow-up date and time
			String folldate = processlead.getFdatename();
			String folltime = processlead.getFdatetime();
			Timestamp sqlFolodate = null;

			DateFormat dateFolFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm");
			try {
				if (folldate != null && folltime != null && !folldate.trim().isEmpty() && !folltime.trim().isEmpty()) {
					Date date = dateFolFormat.parse(folldate.trim() + " " + folltime.trim());
					sqlFolodate = new Timestamp(date.getTime());
				} else {
					System.out.println("folldate or folltime is null or empty.");
				}
			} catch (ParseException e) {
				e.printStackTrace(); // You might want to handle this exception more appropriately in a real
										// application
			}
			// Parsing lvaliddate
			String lvaliddate = processlead.getLdate();
			Timestamp sqlLdate = null;
			if (lvaliddate != null && !lvaliddate.trim().isEmpty()) {
				try {
					DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
					Date date = dateFormat.parse(lvaliddate.trim());
					sqlLdate = new Timestamp(date.getTime());
				} catch (ParseException e) {
					logger.error("Error parsing lvaliddate: " + e.getMessage());
				}
			}

			// If lvaliddate parsing failed, use the current timestamp
			if (sqlLdate == null) {
				sqlLdate = new Timestamp(new Date().getTime());
			}

			Timestamp sqlAsdate = new Timestamp(new Date().getTime());
			logger.info("Contact: " + processlead.getContact() + " Email: " + processlead.getEmail() + " City: "
					+ processlead.getCity());

			allLead.setLdate(sqlLdate);
			allLead.setAssigndate(sqlAsdate);
			allLead.setSource(processlead.getSource());
			allLead.setClientname(processlead.getClname());
			allLead.setContno(processlead.getContact().trim());
			allLead.setCallername(user.getFirstName());
			allLead.setCity(processlead.getCity());
			allLead.setEmail(processlead.getEmail());
			allLead.setQuery(processlead.getQuery());
			allLead.setSourth(processlead.getListSourth());
			allLead.setStatus(processlead.getStatus());
			allLead.setSubstatus(processlead.getListsustatus());
			allLead.setCloserremark(clob);
			allLead.setFollowdate(sqlFolodate);
			allLead.setOpenclosed(processlead.getOpenclose());
			allLead.setValidinvalid(processlead.getValidinvalid());
			allLead.setAlternateno(processlead.getAlternateno());
			allLead.setUpdatedBy_list(user.getFirstName());
			allLead.setCreatedby(user.getFirstName());
			allLead.setCorporate_lead_type(processlead.getCorpoleadtype());

			allFeedback.setUpdatedBy_list(allLead.getUpdatedBy_list());
			allFeedback.setCompanyname(processlead.getCompanyname());
			allFeedback.setContno(processlead.getContact());
			allFeedback.setEmail(processlead.getEmail());

			leadProc.setLeadtype(getCorpLeadtype(processlead.getPageName()) + processlead.getListSourth());

			Integer countOfStatusOfSaleDone = contactService.GetSalesCount(processlead.getId());
			if ("Sale done".equalsIgnoreCase(processlead.getValidinreason()) && countOfStatusOfSaleDone == 0) {
				allLead.setSale_done_amount(processlead.getSale_done_amount());
			}

			String substatus = processlead.getListsustatus();
			allLead.setCompanyname(processlead.getCompanyname());
			allLead.setEmpno(processlead.getEmpno());
			allLead.setDesignation(processlead.getDesignation());

			leadProc.setLeadtype(getCorpLeadtype("CorporateQuickLeads") + processlead.getListSourth());
			leadProc.setQue_id(processlead.getId());
			leadProc.setProccesdate(sqlProdate);
			leadProc.setStatus(processlead.getStatus());
			leadProc.setAllLead(allLead);

			allFeedback.setAllLead(allLead);

			logger.info("Feedback: " + allFeedback.getCloserremark());

			// Handling assignments based on status
			handleAssignment(processlead, allLead, allFeedback, leadProc);
		} catch (Exception e) {
			logger.error("An unexpected error occurred: " + e.getMessage());
		}
	}

	private void handleAssignment(ProcessLead processlead, AllLead allLead, AllFeedback allFeedback,
			Leadprocess leadProc) {
		if ("Assign To Corporate Sales".equalsIgnoreCase(processlead.getListsustatus())) {
			allLead.setAssignto(corporateService.getcorporateuser());

			if (processlead.getEmail() != null && processlead.getEmail().length() > 4) {
				String emailto = processlead.getEmail();
				String userInfo = processlead.getClname() + '|' + processlead.getCompanyname() + '|'
						+ processlead.getDesignation();
				Boolean mail = UtilityClass.callToSendEmail("CorporateIntroductionMail", processlead.getClname(),
						emailto, "www.indushealthplus.com", "CORPORATE_INTRODUCTION_MAIL", userInfo);
				if (mail) {
					logger.info("CorporateIntroductionMail sent successfully.");
				} else {
					logger.info("CorporateIntroductionMail not sent successfully.");
				}
			}

			contactService.addContact(allFeedback, leadProc);
			corporateService.updateInquirytype(processlead.getId(), processlead.getCompanyname(),
					processlead.getEmpno(), "CORPORATE", processlead.getCorporate_email());

			removeFromPopupTracker(processlead);
		} else if ("Assign To Empanelment".equalsIgnoreCase(processlead.getListsustatus())) {
			allLead.setAssignto(corporateService.getempanelmentuser());

			logger.info("Feedback: " + allFeedback.getCloserremark());

			contactService.addContact(allFeedback, leadProc);
			corporateService.updateInquirytype(processlead.getId(), processlead.getCompanyname(),
					processlead.getEmpno(), "CORPORATE", "NA");

			removeFromPopupTracker(processlead);
		} else if ("Assign To Telesales".equalsIgnoreCase(processlead.getListsustatus())) {
			allLead.setAssignto(corporateService.getTelesalesuser());

			logger.info("Feedback: " + allFeedback.getCloserremark());

			contactService.addContact(allFeedback, leadProc);
			corporateService.updateInquirytype(processlead.getId(), processlead.getCompanyname(),
					processlead.getEmpno(), "NORMAL", "NA");

			removeFromPopupTracker(processlead);
		}
		else if ("Assign To FSSAI".equalsIgnoreCase(processlead.getListsustatus())) {
			allLead.setAssignto(corporateService.getcorporateuser());

			logger.info("Feedback: " + allFeedback.getCloserremark());

			contactService.addContact(allFeedback, leadProc);
			corporateService.updateInquirytype(processlead.getId(), processlead.getCompanyname(),
					processlead.getEmpno(), "CORPORATE", "NA");

			removeFromPopupTracker(processlead);
		}
	}

	private void removeFromPopupTracker(ProcessLead processlead) {
		PopupTracker tracker = (PopupTracker) applicationContext.getBean("popuptracker");
		tracker.getTrackedLeads().remove(processlead.getId());
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/MarketingQuickLeads" }, method = RequestMethod.GET)
	public String MarketingQuickLeads(Model model) {

		return "MarketingQuickLeads";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/getMarketingQuickLeads", method = RequestMethod.GET)
	@ResponseBody
	public String getMarketingQuickLeads(@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate, @RequestParam("status") String status,
			@RequestParam("listEnquiryType") String listEnquiryType, Model model) {

		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String Dept = user.getDepartment();
		List<LeadPriorityPojo> ListOfKeywords = masterService.getListOfActiveKeywords();
		if (status.equals("processing")) {
			if (startdate.equalsIgnoreCase(enddate)) {
				List<Source> checkDuplicateLeads = contactService.checkDuplicateLeads(startdate, enddate);
			}
			List<Source> pprocessingData = contactService.getCorporateProcessingQuickLead(startdate, enddate,
					listEnquiryType, Dept);
			for (Source sourceobject : pprocessingData) {
				String enquirytype = sourceobject.getInquiryType();
				if (enquirytype.equals("MVT")) {
					String countrycode = sourceobject.getCountryCode();
					if (countrycode != null && !countrycode.isEmpty()) {
						String finalcontactno = countrycode.trim() + sourceobject.getCONTACT_NO().trim();
						sourceobject.setCONTACT_NO(finalcontactno);
					}
				}

			}
			String quickprocess = UtilityClass.convertorJson(pprocessingData);
			return quickprocess;
		}
		String listEmp = corporateService.getcorporateuser();
		model.addAttribute("listEmp", listEmp);
		List<Source> PendingData = contactService.getCorporateQuickleads(startdate, enddate, listEnquiryType, Dept);
		String Keyword;
		for (Source sourceobject : PendingData) {
			String enquirytype = sourceobject.getInquiryType();
			if (enquirytype.equals("MVT")) {
				String countrycode = sourceobject.getCountryCode();
				if (countrycode != null && !countrycode.isEmpty()) {
					String finalcontactno = countrycode.trim() + sourceobject.getCONTACT_NO().trim();
					sourceobject.setCONTACT_NO(finalcontactno);
				}
			}
			Keyword = sourceobject.getUtm_term();
			if (Keyword != null && sourceobject.getSourceThrough().contains(("Quick Assistance_Google_Ads"))) {
				for (LeadPriorityPojo ListOfKeywordsoject : ListOfKeywords) {
					if ((sourceobject.getUtm_term().replaceAll("\\s", ""))
							.equalsIgnoreCase(ListOfKeywordsoject.getKeyworddetails().replaceAll("\\s", ""))) {
						sourceobject.setPagePriority(ListOfKeywordsoject.getKeywordpriority());
						break;
					}
				}
			} else if ((sourceobject.getSourceThrough() != null) && sourceobject.getSOURCE_LANDINGPAGE() != null
					&& (sourceobject.getSourceThrough().contains(("Quick Assistance_SEO")))
					&& (sourceobject.getSOURCE_LANDINGPAGE().contains("fitness-checkup-package-essentia.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("heart-checkup-package-superia.html")
							|| sourceobject.getSOURCE_LANDINGPAGE()
									.equalsIgnoreCase("master-health-checkup-package-prima.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("full-body-checkup-package-optima.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("health-checkup-package-young-couple.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("health-checkup-package-star-couple.html")
							|| sourceobject.getSOURCE_LANDINGPAGE()
									.equalsIgnoreCase("health-checkup-package-diamond-couple.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("health-checkup-package-gold-couple.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("family-health-checkup-package.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("family-health-checkup-package.html")
							|| sourceobject.getQUERY().contains("Full body check")
							|| sourceobject.getQUERY().contains("Whole body checkup")
							|| sourceobject.getQUERY().contains("Complete Body Checkup")
							|| sourceobject.getQUERY().contains("Prima Health Checkup")
							|| sourceobject.getQUERY().contains("Master Health Checkup")
							|| sourceobject.getQUERY().contains("Essential Heart Checkup")
							|| sourceobject.getQUERY().contains("Heart Check")
							|| sourceobject.getQUERY().contains("Fitness Checkup"))) {
				sourceobject.setPagePriority(1);
			} else {
				sourceobject.setPagePriority(4);
			}
			if (sourceobject.getPagePriority() == (0)) {
				sourceobject.setPagePriority(4);
			}
		}
		String aaData = UtilityClass.convertToJsonSerializeNulls(PendingData);
		return aaData;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/MarketingLeadFollowUp" }, method = RequestMethod.GET)
	public String MarketingLeadFollowUp(Model model) {
		logger.info("called Corporate Lead FollowUp");

		TreeMap<String, String> listEmpUname = sourceService.listEmpUname();
		model.addAttribute("listEmpUname", listEmpUname);

		return "MarketingLeadFollowUp";
	}

	private final RestTemplate restTemplate = new RestTemplate();

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/getMarketingLeadFollowUp" }, method = RequestMethod.GET)
	@ResponseBody
	public String getMarketingLeadFollowUp(@RequestParam("startdate") Date startdate,
			@RequestParam("enddate") Date enddate, HttpServletRequest request) {

		logger.info("Collecting All Corporate Lead FollowUp From DB");
		logger.info("With dates : " + startdate + "" + enddate);

		List<CorporateLead> marketingleadFollowUp = corporateService.listmarketingleadFollowUp(startdate, enddate);
		String aaData = UtilityClass.convertToJsonSerializeNulls(marketingleadFollowUp);
		return aaData;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping({ "/MarketingUpdateForm" })
	public String MarketingUpdateForm(Model model, @RequestParam(value = "Id", required = false) String Id,
			HttpServletRequest request) {
		String getValidinvalid = corporateService.validinvalid(Id);
		if (corporateService.validinvalid(Id) != null) {
			getValidinvalid = getValidinvalid.toLowerCase();
		}

		List<ProductMasters> getProductMaster = masterService.getProductMaster();
		model.addAttribute("getProductMaster", getProductMaster);

		List<FollowupTypeMaster> getFollowupTypes = corporateService.listFollowupTypes();
		model.addAttribute("getfollowupTypes", getFollowupTypes);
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
		String pk_pitched = null;
		String Member_Id = null;
		String WhatsApp_No = null;
		String contno = null;
		String Cust_Member_Id = null;
		String Interested_In = null;
		String followup_type = null;
		String distrubutedemp = null;
		String Leader_Name = null;
		String no_of_followups = null;

		int s_500_ML = 0;
		int s_1_LTS = 0;
		int s_5_LTS = 0;
		int s_10_LTS = 0;
		String record_id = null;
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
			pk_pitched = getSubStatus[10] != null ? getSubStatus[10] : "";
			Member_Id = getSubStatus[11] != null ? getSubStatus[11] : "";
			WhatsApp_No = getSubStatus[12] != null ? getSubStatus[12] : "";
			Cust_Member_Id = getSubStatus[13] != null ? getSubStatus[13] : "";
			Interested_In = getSubStatus[14] != null ? getSubStatus[14] : "";
			Leader_Name = getSubStatus[15] != null ? getSubStatus[15] : "";
			no_of_followups = getSubStatus[16] != null ? getSubStatus[16] : "";

			if (getSubStatus[17] == "null") {
				s_500_ML = 0;
			} else {
				s_500_ML = Integer.valueOf(getSubStatus[17]);
			}
			if (getSubStatus[18] == "null") {
				s_1_LTS = 0;
			} else {
				s_1_LTS = Integer.valueOf(getSubStatus[18]);
			}
			if (getSubStatus[19] == "null") {
				s_5_LTS = 0;
			} else {
				s_5_LTS = Integer.valueOf(getSubStatus[19]);
			}
			if (getSubStatus[20] == "null") {
				s_10_LTS = 0;
			} else {
				s_10_LTS = Integer.valueOf(getSubStatus[20]);
			}

		}

		List<String> allcity = sourceService.cityLisy();
		model.addAttribute("allcity", allcity);

		model.addAttribute("SubStatus", subStatus);

		model.addAttribute("openclose", openclose);

		model.addAttribute("status", status);
		model.addAttribute("fcity", city);
		model.addAttribute("fage", age);
		model.addAttribute("falternateno", alternateno);
		model.addAttribute("fgender", gender);
		model.addAttribute("femail", email);
		model.addAttribute("fname", name);
		model.addAttribute("area", area);
		model.addAttribute("pkg_pitched", pk_pitched);
		model.addAttribute("Cust_Member_Id", Cust_Member_Id);
		model.addAttribute("Interested_In", Interested_In);
		model.addAttribute("Member_Id", Member_Id);
		model.addAttribute("WhatsApp_No", WhatsApp_No);
		model.addAttribute("Leader_Name", Leader_Name);

		List<String> getdependIndepend = corporateService.getIndependdatalist(Id);
		model.addAttribute("product", getdependIndepend);

		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		model.addAttribute("loginuser1", user.getFirstName());
		List<IhpInvalidReason> validinvalid = contactService.ValidInvalidReson();
		model.addAttribute("reason", UtilityClass.convertorJson(validinvalid));
		String getmodeldata = contactService.listFeedbacksForMarketingRecordID(Id);
		model.addAttribute("getmodeldata", getmodeldata);

		List<String> listSustatus = corporateService.listSubs();
		model.addAttribute("listsustatus", listSustatus);
		model.addAttribute("Cust_Member_Id", Cust_Member_Id);
		String inquirytypelist = contactService.getMarketingInquiry_type(Id);
		model.addAttribute("inquirytypelist", inquirytypelist);

		/*
		 * String feedbackList = sourceService.listFeedbacksForMarketingRecordID(Id);
		 * model.addAttribute("feedbackList", feedbackList);
		 */

		model.addAttribute("no_of_followups", no_of_followups);

		return "MarketingUpdateForm";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/marketingUpdateFeddback", method = RequestMethod.GET)
	@ResponseBody
	public String marketingUpdateFeddback(@ModelAttribute("updateLead") ProcessLead updateLead, BindingResult result,
			Model model) {
		logger.info("Record_Id : " + updateLead.getId());
		if (updateLead.getGender().equalsIgnoreCase("-")) {
			updateLead.setGender("");
		}
		if (updateLead.getAge().equalsIgnoreCase("0")) {
			updateLead.setAge("");
		}
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Session session = sessionFactory.openSession();
		String status = updateLead.getOpenclose();
		logger.info("getLeadstatus " + status);
		Integer followupCount = corporateService.getFollowUpCount(updateLead.getId());
		// -------Format followUp date ----------------

		DateFormat dateFolFormat = new SimpleDateFormat("yyyy-MM-dd");
		Date date = null;
		Timestamp sqlfolodate = null;

		if (updateLead.getFdatename() != null && !updateLead.getFdatename().isEmpty()) {
			try {
				// Parse the date string using the specified format
				date = dateFolFormat.parse(updateLead.getFdatename());
				sqlfolodate = new Timestamp(date.getTime());
			} catch (ParseException e) {
				e.printStackTrace();
			}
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

		// ---------------- setup AllLead ---------------
		AllLead leadData = (AllLead) session.load(AllLead.class, updateLead.getId());
		logger.info("Before Update : " + leadData);
		leadData.setNo_of_followups(followupCount + 1);
		leadData.setSubstatus("Assign To Leader");
		/*
		 * if (!updateLead.getOpenclose().trim().equalsIgnoreCase("close")) {
		 * leadData.setFollowdate(sqlfolodate); } else { leadData.setFollowdate(null); }
		 */
		leadData.setFollowdate(sqlfolodate);

		leadData.setQuote_send_date(sqlQuodate);
		Integer CountOfStatusofsaledone = contactService.GetSalesCount(updateLead.getId());
		/*
		 * if (updateLead.getValidinreason().equalsIgnoreCase("Sale done")&&
		 * CountOfStatusofsaledone == 0){
		 * leadData.setSale_done_amount(updateLead.getSale_done_amount()); }
		 */

		leadData.setStatus(updateLead.getStatus());
		leadData.setOpenclosed(updateLead.getOpenclose());
		leadData.setValidinvalid(updateLead.getValidinvalid());
		leadData.setCity(updateLead.getCity());
		leadData.setClientname(updateLead.getClname());
		leadData.setContno(updateLead.getContno());
		leadData.setEmail(updateLead.getEmail());
		leadData.setPkg_pitched(updateLead.getPkg_pitched());
		leadData.setDistruby(updateLead.getDislistemp());
		leadData.setAge(updateLead.getAge());
		leadData.setGender(updateLead.getGender());
		leadData.setPkg_pitched(updateLead.getPkg_pitched());
		leadData.setMember_id(updateLead.getMember_id());
		leadData.setWhatsApp_No(updateLead.getWhatsApp_No());
		leadData.setCust_Memeber_Id(updateLead.getCust_Member_Id());
		leadData.setInterested_In(updateLead.getInterested_In());
		leadData.setLeader_Name(updateLead.getLeader_Name());

		leadData.setS_100_ML(updateLead.getS_100_ML());
		leadData.setS_200_ML(updateLead.getS_200_ML());
		leadData.setS_500_ML(updateLead.getS_500_ML());
		leadData.setS_1_LTS(updateLead.getS_1_LTS());
		leadData.setS_5_LTS(updateLead.getS_5_LTS());
		leadData.setS_10_LTS(updateLead.getS_10_LTS());

		leadData.setTotal_box_qty(updateLead.getS_100_ML() + updateLead.getS_200_ML() + updateLead.getS_500_ML()
				+ updateLead.getS_1_LTS() + updateLead.getS_5_LTS() + updateLead.getS_10_LTS());
		leadData.setRateCust(updateLead.getRateCust());
		leadData.setCovid_19_result(updateLead.getCovid_19_result());
		Clob clob = Hibernate.createClob(updateLead.getClrname());
		leadData.setCloserremark(clob);

		String substatus = updateLead.getListsustatus();
		// auto mailer
		String Mailsubtype = updateLead.getMail_sub_type();
		if ((Mailsubtype != "") && (Mailsubtype.length() > 0) && (!Mailsubtype.isEmpty())) {
			String subMailType = substatus.trim() + '|' + Mailsubtype;
			Boolean mailsent = UtilityClass.callToSendEmail("TemplateMail", null, updateLead.getEmail(),
					"www.indushealthplus.com", "TEMPLATE_MAIL", subMailType);
			if (mailsent) {
				logger.info("TemplateMail sent successfully to the User " + updateLead.getEmail());

			} else {
				logger.info("TemplateMail not sent successfully to the User " + updateLead.getEmail());
			}
		}

		// ---------------- setup Feedback ------------------
		AllFeedback allFeedback = new AllFeedback();
		/*
		 * if (!updateLead.getOpenclose().trim().equalsIgnoreCase("close")) {
		 * allFeedback.setFollowdate(sqlfolodate); } else {
		 * leadData.setFollowdate(null); }
		 */
		allFeedback.setFollowdate(sqlfolodate);
		allFeedback.setQuote_send_date(sqlQuodate);
		allFeedback.setSourth(leadData.getSourth());
		clob = Hibernate.createClob(updateLead.getClrname());
		allFeedback.setCloserremark(clob);
		allFeedback.setContno(updateLead.getContno());
		allFeedback.setStatus(updateLead.getStatus());
		allFeedback.setSubstatus("Assign To Leader");

		allFeedback.setValidinvalid(updateLead.getValidinvalid());
		allFeedback.setOpenclosed(updateLead.getOpenclose());
		allFeedback.setCurrentdate(new Timestamp(new Date().getTime()));
		allFeedback.setAllLead(leadData);
		allFeedback.setUpdatedBy(updateLead.getCallerlist());
		allFeedback.setValidinreason(updateLead.getValidinreason());
		allFeedback.setArea(updateLead.getAreaname());
		allFeedback.setPkg_pitched(updateLead.getPkg_pitched());
		allFeedback.setMember_id(updateLead.getMember_id());
		allFeedback.setCust_Member_Id(updateLead.getCust_Member_Id());
		allFeedback.setWhatsApp_No(updateLead.getWhatsApp_No());
		allFeedback.setInterested_In(updateLead.getInterested_In());
		allFeedback.setLeader_Name(updateLead.getLeader_Name());
		allFeedback.setS_100_ML(updateLead.getS_100_ML());
		allFeedback.setS_200_ML(updateLead.getS_200_ML());
		allFeedback.setS_500_ML(updateLead.getS_500_ML());
		allFeedback.setS_1_LTS(updateLead.getS_1_LTS());
		allFeedback.setS_5_LTS(updateLead.getS_5_LTS());
		allFeedback.setS_10_LTS(updateLead.getS_10_LTS());
		allFeedback.setTotal_box_qty(updateLead.getS_100_ML() + updateLead.getS_200_ML() + updateLead.getS_500_ML()
				+ updateLead.getS_1_LTS() + updateLead.getS_5_LTS() + updateLead.getS_10_LTS());
		allFeedback.setRateCust(updateLead.getRateCust());
		allFeedback.setDepartment(user.getDepartment());
		allFeedback.setCreationdate(new Timestamp(new Date().getTime()));
		allFeedback.setCovid_19_result(updateLead.getCovid_19_result());
		// ---------------- setup Feedback Ends ------------------
		String hql = "select leadProcess from Leadprocess leadProcess where leadProcess.AllLead.record_id = :recordid";
		Leadprocess leadProcess = (Leadprocess) session.createQuery(hql).setParameter("recordid", updateLead.getId())
				.uniqueResult();
		if (("Assign To Corporate Sales".equalsIgnoreCase(updateLead.getListsustatus())
				|| "Assign To Insurance".equalsIgnoreCase(updateLead.getListsustatus())
				|| "Assign To UaeCorporate".equalsIgnoreCase(updateLead.getListsustatus()))) {
			leadData.setCreatedby(user.getUsername());
			String corpoAdmin = corporateService.getMarketinguser();
			model.addAttribute("dislistemp", corpoAdmin);
			leadData.setAssignto(corporateService.getMarketinguser());
			leadData.setSubstatus(updateLead.getListsustatus());
			leadData.setCompanyname(updateLead.getCompanyname());
			leadData.setEmpno(updateLead.getEmpno());
			leadData.setDesignation(updateLead.getDesignation());
			leadProcess.setLeadtype(getLeadtype("QuickLeads") + leadData.getSourth());
			allFeedback.setAllLead(leadData);
			Integer CountOfStatus = contactService.AssignToCorporateSalesCount(updateLead.getId(),
					updateLead.getListsustatus());
			corporateService.updateMarketingContact(allFeedback, leadProcess);
			if (CountOfStatus == 0) {
				Boolean mail = UtilityClass.callToSendEmail("Corporate", "" + updateLead.getId(), "email",
						"www.indushealthplus.com", "CORPORATE_INQUIRY", null);
				if (mail) {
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
			Integer trOrderId = (Integer) session.createQuery(orderId)
					.setParameter("trOrderId", updateLead.getTrRecordID()).uniqueResult();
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
				Query query = session.createQuery(
						"select alllead.city, alllead.source from AllLead alllead where alllead.record_id = :recordid")
						.setParameter("recordid", updateLead.getId());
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
			if (substatus != null && substatus.equals("Payment Received") && updateLead.getTrRecordID() != null
					&& !updateLead.getTrRecordID().trim().isEmpty()) {
				leadProcess.setOrderId(updateLead.getTrRecordID());
			}
			if (substatus != null && substatus.equals("Sale Done") && updateLead.getTrMemberID() != null
					&& !updateLead.getTrMemberID().trim().isEmpty()) {
				leadProcess.setMemberId(updateLead.getTrMemberID());
			}
			leadProcess.setAllLead(leadData);
			contactService.addContact(allFeedback, leadProcess);
			logger.info("updated");
		} else {
			logger.info("else order id : " + updateLead.getTrRecordID());
			logger.info("else member id : " + updateLead.getTrMemberID());
			leadProcess.setStatus(status);
			if (substatus != null && substatus.equals("Payment Received") && updateLead.getTrRecordID() != null
					&& !updateLead.getTrRecordID().trim().isEmpty()) {
				leadProcess.setOrderId(updateLead.getTrRecordID());
			}
			if (substatus != null && substatus.equals("Sale Done") && updateLead.getTrMemberID() != null
					&& !updateLead.getTrMemberID().trim().isEmpty()) {
				leadProcess.setMemberId(updateLead.getTrMemberID());
			}
			contactService.updateContact(allFeedback, leadProcess);
			logger.info("updated");
		}
		session.close();
		return "";

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/exportMarketingLeadfollowup" }, method = RequestMethod.GET)
	public ModelAndView exportMarketingLeadfollowup(@RequestParam("startdate") Date startdate,
			@RequestParam("enddate") Date enddate) {
		logger.info("Exporting All Empanelment Corporate Lead Feedback From DB");
		logger.info("With dates : " + startdate + "" + enddate);
		List<CorporateLead> corporateleadFollowUp = corporateService.listmarketingleadFollowUp(startdate, enddate);
		return new ModelAndView("exportMarketingLeadFollowUp", "MarketingFollowupDataExport", corporateleadFollowUp);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/getValidReason", method = RequestMethod.GET)
	@ResponseBody
	public String getValidReasonList(@RequestParam String V_NVCHECK) {
		List<IhpInvalidReason> invalidresonlist = corporateService.getValidReasonList(V_NVCHECK);
		String aaData = UtilityClass.convertorJson(invalidresonlist);
		return aaData;
		// return null;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/B2BGenetics/B2BCreateLead" }, method = RequestMethod.GET)
	public String B2BCreateLead(Model model) {
		List<String> countries = corporateService.getCountries();
		model.addAttribute("allcountry", countries);

		return "/B2BGenetics/B2BCreateLead";
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/B2BGenetics/getB2BCities" }, method = RequestMethod.GET)
	@ResponseBody
	public String getB2BCities(Model model, @RequestParam(value = "Id", required = false) String Id,
			HttpServletRequest request) {
		List<String> allcities = corporateService.getB2BCities(Id);
		model.addAttribute("allcities", allcities);
		logger.info("list of all states:" + allcities);
		return UtilityClass.convertorJson(allcities);

	}
	
	/*
	 * @PreAuthorize("isFullyAuthenticated()")
	 * 
	 * @RequestMapping(value = { "/B2BGenetics/processB2BForm" }, method =
	 * RequestMethod.POST) public String HandleB2BForm(
	 * 
	 * @RequestParam("full_name") String full_name,
	 * 
	 * @RequestParam("contact") String contact,
	 * 
	 * @RequestParam("companyname") String companyname,
	 * 
	 * @RequestParam("email") String email,
	 * 
	 * @RequestParam("citylist") String city,
	 * 
	 * @RequestParam("listsustatus") String status,
	 * 
	 * @RequestParam("source") String source,
	 * 
	 * @RequestParam("query") String how_can_we_help,
	 * 
	 * @RequestParam("HEALTH_CARE_TYPE") String HEALTH_CARE_TYPE,
	 * 
	 * @RequestParam("lead_datename") String lead_datename) {
	 * System.out.println("full_name="+full_name);
	 * System.out.println("contact="+contact);
	 * System.out.println("companyname"+companyname);
	 * System.out.println("city="+city); System.out.println("status="+status);
	 * System.out.println("source="+source);
	 * System.out.println("how_can_we_help="+how_can_we_help);
	 * System.out.println("lead_datename="+lead_datename); return
	 * "/B2BGenetics/B2BCreateLead"; }
	 */
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/B2BGenetics/B2BQuickLeads" }, method = RequestMethod.GET)
	public String B2BGeneticsQuickLeads(Model model) {
		return "/B2BGenetics/B2BQuickLeads";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/B2BGenetics/getB2BQuickLeads", method = RequestMethod.GET)
	@ResponseBody
	public String getB2BQuickLeads(@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate,
			@RequestParam("status") String status, @RequestParam("listEnquiryType") String listEnquiryType,
			Model model) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String Dept = user.getDepartment();
		List<LeadPriorityPojo> ListOfKeywords = masterService.getListOfActiveKeywords();
		if (status.equals("processing")) {
			if (startdate.equalsIgnoreCase(enddate)) {
				List<Source> checkDuplicateLeads = contactService.checkDuplicateLeads(startdate, enddate);
			}
			List<Source> pprocessingData = contactService.getB2BProcessingQuickLead(startdate, enddate, listEnquiryType,
					Dept);
			for (Source sourceobject : pprocessingData) {
				String enquirytype = sourceobject.getInquiryType();
				if (enquirytype.equals("MVT")) {
					String countrycode = sourceobject.getCountryCode();
					if (countrycode != null && !countrycode.isEmpty()) {
						String finalcontactno = countrycode.trim() + sourceobject.getCONTACT_NO().trim();
						sourceobject.setCONTACT_NO(finalcontactno);
					}
				}

			}
			String quickprocess = UtilityClass.convertorJson(pprocessingData);
			return quickprocess;
		}
		String listEmp = corporateService.getcorporateuser();
		model.addAttribute("listEmp", listEmp);
		List<Source> PendingData = contactService.getB2BQuickleads(startdate, enddate, listEnquiryType, Dept);
		String Keyword;
		for (Source sourceobject : PendingData) {
			String enquirytype = sourceobject.getInquiryType();
			if (enquirytype.equals("MVT")) {
				String countrycode = sourceobject.getCountryCode();
				if (countrycode != null && !countrycode.isEmpty()) {
					String finalcontactno = countrycode.trim() + sourceobject.getCONTACT_NO().trim();
					sourceobject.setCONTACT_NO(finalcontactno);
				}
			}
			Keyword = sourceobject.getUtm_term();
			if (Keyword != null && sourceobject.getSourceThrough().contains(("Quick Assistance_Google_Ads"))) {
				for (LeadPriorityPojo ListOfKeywordsoject : ListOfKeywords) {
					if ((sourceobject.getUtm_term().replaceAll("\\s", ""))
							.equalsIgnoreCase(ListOfKeywordsoject.getKeyworddetails().replaceAll("\\s", ""))) {
						sourceobject.setPagePriority(ListOfKeywordsoject.getKeywordpriority());
						break;
					}
				}
			} else if ((sourceobject.getSourceThrough() != null) && sourceobject.getSOURCE_LANDINGPAGE() != null
					&& (sourceobject.getSourceThrough().contains(("Quick Assistance_SEO")))
					&& (sourceobject.getSOURCE_LANDINGPAGE().contains("fitness-checkup-package-essentia.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("heart-checkup-package-superia.html")
							|| sourceobject.getSOURCE_LANDINGPAGE()
									.equalsIgnoreCase("master-health-checkup-package-prima.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("full-body-checkup-package-optima.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("health-checkup-package-young-couple.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("health-checkup-package-star-couple.html")
							|| sourceobject.getSOURCE_LANDINGPAGE()
									.equalsIgnoreCase("health-checkup-package-diamond-couple.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("health-checkup-package-gold-couple.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("family-health-checkup-package.html")
							|| sourceobject.getSOURCE_LANDINGPAGE().contains("family-health-checkup-package.html")
							|| sourceobject.getQUERY().contains("Full body check")
							|| sourceobject.getQUERY().contains("Whole body checkup")
							|| sourceobject.getQUERY().contains("Complete Body Checkup")
							|| sourceobject.getQUERY().contains("Prima Health Checkup")
							|| sourceobject.getQUERY().contains("Master Health Checkup")
							|| sourceobject.getQUERY().contains("Essential Heart Checkup")
							|| sourceobject.getQUERY().contains("Heart Check")
							|| sourceobject.getQUERY().contains("Fitness Checkup"))) {
				sourceobject.setPagePriority(1);
			} else {
				sourceobject.setPagePriority(4);
			}
			if (sourceobject.getPagePriority() == (0)) {
				sourceobject.setPagePriority(4);
			}
		}
		String aaData = UtilityClass.convertToJsonSerializeNulls(PendingData);
		return aaData;

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping({ "/B2BGenetics/B2BUpdateForm" })
	public String B2BUpdateForm(Model model, @RequestParam(value = "Id", required = false) String Id,
			HttpServletRequest request) {
		String userName = "";
		Principal principal = request.getUserPrincipal();
		if (principal != null) {
			userName = principal.getName();
		}
		logger.info("UserName : " + userName + ", Ip Address : " + request.getRemoteAddr());
		List<String> listsour = contactService.listNewSources();
		model.addAttribute("listsour", listsour);
		List<String> countries = corporateService.getCountries();
		model.addAttribute("allcountry", countries);
		logger.info("list of country:" + countries);
		Map<String, String> listjointype = contactService.listjointype();
		model.addAttribute("listjointype", listjointype);
		List<String> listSustatus = contactService.listSubs();
		model.addAttribute("listsustatus", listSustatus);
		Map<String, String> listValid = new HashMap<String, String>();
		CRMUser indusUser = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String Dept = indusUser.getDepartment();
		if (Dept.equalsIgnoreCase("CORPORATE")) {
			listValid.put("valid", "Valid");
		} else {
			listValid.put("blank", "Blank");
			listValid.put("valid", "Valid");
			listValid.put("invalid", "Invalid");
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
		model.addAttribute("getProductMaster", masterService.getProductMaster());
		List<String> listSourth = contactService.listSourTh();
		model.addAttribute("listSourth", listSourth);
		List<String> cityList = contactService.cityLisy();
		model.addAttribute("CityList", cityList);
		List<IhpInvalidReason> validinvalid = contactService.ValidInvalidReson();
		String getResonjason = UtilityClass.convertorJson(validinvalid);
		model.addAttribute("getResonjason", getResonjason);
		String path = request.getServletPath();

		return "B2BGenetics/B2BUpdateForm";
	}

	@RequestMapping(value = { "/getSubStatus" }, method = RequestMethod.GET)
	@ResponseBody
	public String getSubStatus(Model model) {
		try {
			List<SubStatus> substatuslist = corporateService.getSubStatusList();
			String aaData = UtilityClass.convertorJson(substatuslist);
			return aaData;
		} catch (Exception e) {
			// Log the exception
			logger.error("Error occurred while retrieving subscription status", e);
			// Return an error response
			return "An error occurred";
		}
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/B2BGenetics/B2BLeadFollowUp" }, method = RequestMethod.GET)
	public String B2BLeadFollowUp(Model model) {
		logger.info("called B2B Lead FollowUp");
		TreeMap<String, String> listEmpUname = sourceService.listEmpUname();
		model.addAttribute("listEmpUname", listEmpUname);

		return "B2BGenetics/B2BLeadFollowUp";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/B2BGenetics/getB2BLeadFollowUp" }, method = RequestMethod.GET)
	@ResponseBody
	public String getB2BLeadFollowUp(@RequestParam("startdate") Date startdate, @RequestParam("enddate") Date enddate,
			@RequestParam("caller_name") String callername, HttpServletRequest request) {

		logger.info("Collecting All Corporate Lead FollowUp From DB");
		logger.info("With dates : " + startdate + "" + enddate);
		List<CorporateLead> corporateleadFollowUp = corporateService.listB2BleadFollowUp(startdate, enddate,
				callername);
		String aaData = UtilityClass.convertToJsonSerializeNulls(corporateleadFollowUp);
		return aaData;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping({ "/B2BGenetics/View_Status" })
	public String View_Status(Model model, @RequestParam(value = "Id", required = false) String Id,
			HttpServletRequest request) {
		String getValidinvalid = corporateService.validinvalid(Id);
		if (corporateService.validinvalid(Id) != null) {
			getValidinvalid = getValidinvalid.toLowerCase();
		}
		List<FollowupTypeMaster> getFollowupTypes = corporateService.listFollowupTypes();
		model.addAttribute("getfollowupTypes", getFollowupTypes);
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
		String pk_pitched = null;
		String company = null;
		String empno = null;
		String contno = null;
		String designation = null;
		String coverage_location = null;
		String product = null;
		String followup_type = null;
		String no_of_followups = null;
		String ledatypecorpo = null;
		String country = null;
		String HEALTH_CARE_TYPE = null;
		String query = null;

		String getSubStatus[] = corporateService.checkLeadStatus(Id);
		if (getSubStatus != null) {
			subStatus = getSubStatus[0] != null ? getSubStatus[0] : "";
			openclose = getSubStatus[1] != null ? getSubStatus[1].toLowerCase() : "";
			status = getSubStatus[2] != null ? getSubStatus[2].toLowerCase() : "";
			city = getSubStatus[3] != null ? getSubStatus[3] : "";
			age = getSubStatus[4] != null ? getSubStatus[4] : "";
			email = getSubStatus[5] != null ? getSubStatus[5] : "";
			name = getSubStatus[6] != null ? getSubStatus[6] : "";
			alternateno = getSubStatus[7] != null ? getSubStatus[7] : "";
			gender = getSubStatus[8] != null ? getSubStatus[8] : "";
			area = getSubStatus[9] != null ? getSubStatus[9] : "";
			pk_pitched = getSubStatus[10] != null ? getSubStatus[10] : "";
			company = getSubStatus[11] != null ? getSubStatus[11] : "";
			empno = getSubStatus[12] != null ? getSubStatus[12] : "";
			contno = getSubStatus[13] != null ? getSubStatus[13] : "";
			designation = getSubStatus[14] != null ? getSubStatus[14] : "";
			coverage_location = getSubStatus[15] != null ? getSubStatus[15] : "";
			product = getSubStatus[16] != null ? getSubStatus[16] : "";
			followup_type = getSubStatus[17] != null ? getSubStatus[17] : "";
			no_of_followups = getSubStatus[18] != null ? getSubStatus[18] : "";
			ledatypecorpo = getSubStatus[19] != null ? getSubStatus[19] : "NormalCorporate";
			country = getSubStatus[20] != null ? getSubStatus[20] : "";
			HEALTH_CARE_TYPE = getSubStatus[21] != null ? getSubStatus[21] : "";
			query = getSubStatus[22] != null ? getSubStatus[22] : "";
			
		}
		model.addAttribute("ledatypecorpo", ledatypecorpo);
		List<String> allcity = sourceService.cityLisy();
		model.addAttribute("allcity", allcity);
		model.addAttribute("SubStatus", subStatus);
		model.addAttribute("openclose", openclose);
		model.addAttribute("status", status);
		model.addAttribute("fcity", city);
		model.addAttribute("clocation", coverage_location);
		model.addAttribute("fage", age);
		model.addAttribute("femail", email);
		model.addAttribute("fname", name);
		model.addAttribute("falternateno", alternateno);
		model.addAttribute("fgender", gender);
		model.addAttribute("area", area);
		model.addAttribute("pkg_pitched", pk_pitched);
		model.addAttribute("companyname", company);
		model.addAttribute("empno", empno);
		model.addAttribute("contno", contno);
		model.addAttribute("designation", designation);
		model.addAttribute("no_of_followups", no_of_followups);
		model.addAttribute("country", country);
		

		List<String> getdependIndepend = corporateService.getIndependdatalist(Id);
		model.addAttribute("product", getdependIndepend);

		if (!product.isEmpty()) {
			model.addAttribute("productdata", product);
		} else {
			model.addAttribute("productdata", "No Product");
		}
		List<String> getdepend = corporateService.getdependdatalist(Id);
		model.addAttribute("subproduct", getdepend);
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		model.addAttribute("loginuser1", user.getFirstName());
		List<IhpInvalidReason> validinvalid = contactService.ValidInvalidReson();
		model.addAttribute("reason", UtilityClass.convertorJson(validinvalid));
		String getmodeldata = corporateService.listFeedbacksForRecordIDCorp(Id);
		model.addAttribute("getmodeldata", getmodeldata);
		List<String> listSustatus = corporateService.listSubs();
		model.addAttribute("listsustatus", listSustatus);
		String inquirytypelist = corporateService.getInquiry_type(Id);
		model.addAttribute("designation", designation);
		model.addAttribute("inquirytypelist", inquirytypelist);
		model.addAttribute("HEALTH_CARE_TYPE", HEALTH_CARE_TYPE);
		model.addAttribute("query", query);
		String feedbackList = sourceService.listFeedbacksForRecordID(Id);
		model.addAttribute("feedbackList", feedbackList);
		return "B2BGenetics/View_Status";
	}

	@RequestMapping(value = "/B2BGenetics/B2BUpdatefeedback", method = RequestMethod.POST)
	@ResponseBody
	public void B2BUpdatefeedback(@RequestParam(value = "flag", required = false) String flag,
			@ModelAttribute("processlead") ProcessLead processlead, BindingResult result) 
	{
		
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		AllLead allLead = new AllLead();
		Leadprocess leadProc = new Leadprocess();
		AllFeedback allFeedback = new AllFeedback();
		Timestamp sqlProdate = new Timestamp(new Date().getTime());
		allFeedback.setCurrentdate(sqlProdate);
		allFeedback.setUpdatedBy(user.getFirstName());
		allFeedback.setDepartment(user.getDepartment());
		allFeedback.setCreationdate(sqlProdate);

		Clob clob = Hibernate.createClob("NA");
		allFeedback.setCloserremark(clob);
		allFeedback.setSourth(processlead.getListSourth());
		allFeedback.setArea(processlead.getAreaname());
		allFeedback.setSubstatus(processlead.getListsustatus());
		allFeedback.setCountry(processlead.getCountry());
		allFeedback.setValidinvalid("NA");
		allFeedback.setHEALTH_CARE_TYPE(processlead.getHEALTH_CARE_TYPE());
		allFeedback.setTREATMENT_COUNTRY(processlead.getTREATMENT_COUNTRY());
		allFeedback.setCOUNTRY_OF_RESIDENCE(processlead.getCOUNTRY_OF_RESIDENCE());
		allFeedback.setQuery(processlead.getQuery());
		allFeedback.setContno(processlead.getContact());
		allFeedback.setEmail(processlead.getEmail());

		// Parse follow-up date and time
		Timestamp sqlFolodate = null;
		String folldate = processlead.getFdatename();
		String folltime = processlead.getFdatetime();
		DateFormat dateFolFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
		try {
			Date date = dateFolFormat.parse(folldate + " " + folltime.trim());
			sqlFolodate = new Timestamp(date.getTime());
		} catch (ParseException e) {
			e.printStackTrace();
		}

		// Set lead values
		Timestamp sqlLdate = new Timestamp(System.currentTimeMillis()); // Use current time if parsing fails
		String lvaliddate = processlead.getLdate();
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		try {
			Date date = dateFormat.parse(lvaliddate);
			sqlLdate = new Timestamp(date.getTime());
		} catch (ParseException e) {
			e.printStackTrace();
		}
		allLead.setLdate(sqlLdate);
		allLead.setAssigndate(sqlProdate);
		allLead.setSource(processlead.getSource());
		allLead.setClientname(processlead.getClname());
		allLead.setContno(processlead.getContact().trim());
		allLead.setCallername(user.getFirstName());
		String city = processlead.getCity();
		String otherCity=processlead.getOtherCity();
		
	    if ("other".equalsIgnoreCase(city)) {
			//String city = processlead.getCity();
	    	city = otherCity; 
	    }
	    allLead.setCity(city);
		allLead.setEmail(processlead.getEmail());
		allLead.setSourth(processlead.getListSourth());
		allLead.setStatus(processlead.getStatus());
		allLead.setSubstatus(processlead.getListsustatus());
		allLead.setCloserremark(clob);
		allLead.setFollowdate(sqlFolodate);
		allLead.setOpenclosed(processlead.getOpenclose());
		allLead.setValidinvalid("NA");
		allLead.setHEALTH_CARE_TYPE(processlead.getHEALTH_CARE_TYPE());
		allLead.setTREATMENT_COUNTRY(processlead.getTREATMENT_COUNTRY());
		allLead.setCOUNTRY_OF_RESIDENCE(processlead.getCOUNTRY_OF_RESIDENCE());
		// Manipulate query and company name
		String query = processlead.getQuery();

		if (query.contains(",")) {
			query = query.replace(",", "");
			allLead.setQuery(query);
			allFeedback.setQuery(query);

		}
		String Openclose = processlead.getOpenclose();
		if (Openclose.contains(",")) {
			Openclose = Openclose.replace(",", "");
			allLead.setQuery(Openclose);
			allFeedback.setQuery(Openclose);

		}
		String companyName = processlead.getCompanyname();
		if (companyName.contains(",")) {
			companyName = companyName.replace(",", "");
			allLead.setCompanyname(companyName);
			allFeedback.setCompanyname(companyName);
		}

		// Set remaining lead values
		allLead.setAlternateno(processlead.getAlternateno());
		allLead.setUpdatedBy_list(user.getFirstName());
		allLead.setCreatedby(user.getFirstName());
		allLead.setCorporate_lead_type(processlead.getCorpoleadtype());
		allLead.setCountry(processlead.getCountry());
		allFeedback.setUpdatedBy_list(allLead.getUpdatedBy_list());
		leadProc.setLeadtype(getCorpLeadtype(processlead.getPageName()) + processlead.getListSourth());
		Integer CountOfStatusofsaledone = contactService.GetSalesCount(processlead.getId());
		if ("Sale done".equalsIgnoreCase(processlead.getValidinreason()) && CountOfStatusofsaledone == 0) {
			allLead.setSale_done_amount(processlead.getSale_done_amount());
		}
		String substatus = processlead.getListsustatus();

		allLead.setEmpno(processlead.getEmpno());
		allLead.setDesignation(processlead.getDesignation());
		leadProc.setLeadtype(getCorpLeadtype("CorporateQuickLeads") + processlead.getListSourth());

		leadProc.setQue_id(processlead.getId());
		leadProc.setProccesdate(sqlProdate);
		leadProc.setStatus(processlead.getStatus());
		leadProc.setAllLead(allLead);
		allFeedback.setAllLead(allLead);

		logger.info("get feedback : " + allFeedback.getCloserremark());
		if ("Assign To Corporate Sales".equalsIgnoreCase(processlead.getListsustatus())) {
			allLead.setAssignto(corporateService.getcorporateuser());
			if ("Assign To Corporate Sales".equalsIgnoreCase(processlead.getListsustatus())) {
				String emailto = processlead.getEmail();
				String userInfo = processlead.getClname() + '|' + processlead.getCompanyname() + '|'
						+ processlead.getDesignation();

				if (emailto != null && emailto.length() > 4) {
					Boolean mail = UtilityClass.callToSendEmail("CorporateIntroductionMail", processlead.getClname(),
							emailto, "www.indushealthplus.com", "CORPORATE_INTRODUCTION_MAIL", userInfo);
					if (mail) {
						logger.info("CorporateIntroductionMail sent successfully.");
					} else {
						logger.info("CorporateIntroductionMail not sent successfully.");
					}
				}

			}
			contactService.addContact(allFeedback, leadProc);
			if ("Assign To Corporate Sales".equalsIgnoreCase(processlead.getListsustatus())) {
				corporateService.updateInquirytype(processlead.getId(), processlead.getCompanyname(),
						processlead.getEmpno(), "CORPORATE", processlead.getCorporate_email());
			}

			PopupTracker tracker = (PopupTracker) applicationContext.getBean("popuptracker");
			tracker.getTrackedLeads().remove(processlead.getId());

		} else if ("Assign To Empanelment".equalsIgnoreCase(processlead.getListsustatus())) {
			allLead.setAssignto(corporateService.getempanelmentuser());
			logger.info("get feedback : " + allFeedback.getCloserremark());
			contactService.addContact(allFeedback, leadProc);
			if ("Assign To Empanelment".equalsIgnoreCase(processlead.getListsustatus())) {
				corporateService.updateInquirytype(processlead.getId(), processlead.getCompanyname(),
						processlead.getEmpno(), "CORPORATE", "NA");
			}
			PopupTracker tracker = (PopupTracker) applicationContext.getBean("popuptracker");
			tracker.getTrackedLeads().remove(processlead.getId());

		} else if ("Assign To Telesales".equalsIgnoreCase(processlead.getListsustatus())) {
			allLead.setAssignto(corporateService.getTelesalesuser());
			logger.info("get feedback : " + allFeedback.getCloserremark());
			if ("Assign To Telesales".equalsIgnoreCase(processlead.getListsustatus())) {
				corporateService.updateInquirytype(processlead.getId(), processlead.getCompanyname(),
						processlead.getEmpno(), "NORMAL", "NA");
			}
			PopupTracker tracker = (PopupTracker) applicationContext.getBean("popuptracker");
			tracker.getTrackedLeads().remove(processlead.getId());
		} else if ("Assign To B2B".equalsIgnoreCase(processlead.getListsustatus())) {
			allLead.setAssignto(corporateService.getB2Buser());
			logger.info("get feedback : " + allFeedback.getCloserremark());
			contactService.addContact(allFeedback, leadProc);
			if ("Assign To B2B".equalsIgnoreCase(processlead.getListsustatus())) {
				corporateService.updateInquirytype(processlead.getId(), processlead.getCompanyname(),
						processlead.getEmpno(), "NORMAL", "NA");
			}
			PopupTracker tracker = (PopupTracker) applicationContext.getBean("popuptracker");
			tracker.getTrackedLeads().remove(processlead.getId());
		}

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/B2BGenetics/updateb2bFeedback", method = RequestMethod.POST)
	@ResponseBody
	public String updateb2bFeedback(@ModelAttribute("updateLead") ProcessLead updateLead, BindingResult result,
			Model model) {
		logger.info("Record_Id : " + updateLead.getId());
		logger.info("Sub Status : " + updateLead.getListsustatus());
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Session session = sessionFactory.openSession();
		String status = updateLead.getOpenclose();
		logger.info("getLeadstatus " + status);
		Integer followupCount = corporateService.getFollowUpCount(updateLead.getId());
		// -------Format followUp date ----------------
		DateFormat dateFolFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
		Date date = null;
		Timestamp sqlfolodate = null;
		if (updateLead.getFdatetime() == null) {
			updateLead.setFdatetime("00:00");
		} else {
			updateLead.setFdatetime(updateLead.getFdatetime());
		}
		if (!((updateLead.getEnquiryStatus().equalsIgnoreCase("Closed- Lost,R"))
				&& ((updateLead.getStatusreason().equalsIgnoreCase("Duplicate Lead")) || (updateLead.getStatusreason()
						.equalsIgnoreCase("Three time contacted but not interested"))))) {
			if (updateLead.getFdatename() != null && !updateLead.getFdatename().isEmpty()) {
				try {
					date = dateFolFormat.parse(updateLead.getFdatename() + " " + updateLead.getFdatetime());
				} catch (ParseException e) {
					e.printStackTrace();
				}
				sqlfolodate = new Timestamp(date.getTime());
			}
		}
		DateFormat dateRenewalFormat = new SimpleDateFormat("yyyy-MM-dd");
		Timestamp sqlrenewaldate = null;
		if (updateLead.getRenewaldate() != null) {
			try {
				date = dateRenewalFormat.parse(updateLead.getRenewaldate());
			} catch (ParseException e) {
				e.printStackTrace();
			}
			sqlrenewaldate = new Timestamp(date.getTime());
		}
		// -------Format renewal date -----------------

		// ---------------- setup AllLead ---------------
		AllLead leadData = (AllLead) session.load(AllLead.class, updateLead.getId());
		logger.info("Before Update : " + leadData);
		leadData.setNo_of_followups(followupCount + 1);
		leadData.setCmename(updateLead.getCmename());
		leadData.setStatus(updateLead.getStatus());
		leadData.setContno(updateLead.getContno());
		leadData.setEmail(updateLead.getEmail());
		leadData.setValidinvalid(updateLead.getValidinvalid());
		leadData.setCity(updateLead.getCity());
		leadData.setClientname(updateLead.getClname());
		leadData.setAlternateno(updateLead.getAlternateno());
		leadData.setCompanyname(updateLead.getCompanyname());
		leadData.setEmpno(updateLead.getEmpno());
		leadData.setDesignation(updateLead.getDesignation());
		leadData.setEmail(updateLead.getEmail());
		leadData.setPkg_pitched(updateLead.getPkg_pitched());
		leadData.setMo_corporate_id(updateLead.getMo_corporate_id());
		leadData.setAge(updateLead.getAge());
		leadData.setGender(updateLead.getGender());
		leadData.setPkg_pitched(updateLead.getPkg_pitched());
		Clob clob = Hibernate.createClob(updateLead.getClrname());
		leadData.setCloserremark(clob);
		leadData.setCoverage_location(updateLead.getCoverage_location());
		leadData.setProduct(updateLead.getProduct());
		leadData.setSubproduct(updateLead.getSubproduct());
		leadData.setContract_value(updateLead.getContract_value());
		leadData.setCountry(updateLead.getCountry());
		String substatus = updateLead.getListsustatus();
		String[] enquiryStatusVal = updateLead.getEnquiryStatus().split(",");
		/*
		 * if ("D".equalsIgnoreCase(enquiryStatusVal[1])) {
		 * leadData.setRenewaldate(sqlrenewaldate); }
		 */
		leadData.setAttachment(updateLead.getAttachment());
		leadData.setHEALTH_CARE_TYPE(updateLead.getHEALTH_CARE_TYPE());
		leadData.setQuery(updateLead.getQuery());
		AllFeedback allFeedback = new AllFeedback();
		if (leadData.getUpdatedBy_list() != null) {
			String listupdatedBy = "";
			if (!leadData.getUpdatedBy_list().contains(updateLead.getCallerlist())) {
				listupdatedBy = leadData.getUpdatedBy_list() + "," + updateLead.getCallerlist();
			} else {

				listupdatedBy = leadData.getUpdatedBy_list();
			}

			leadData.setUpdatedBy_list(listupdatedBy);
			allFeedback.setUpdatedBy_list(leadData.getUpdatedBy_list());
		} else {
			leadData.setUpdatedBy_list(updateLead.getCallerlist());
			allFeedback.setUpdatedBy_list(leadData.getUpdatedBy_list());
		}
		allFeedback.setCompanyname(leadData.getCompanyname());
		// ---------------- setup Feedback ------------------
		if ((updateLead.getEnquiryStatus().equalsIgnoreCase("Closed- Lost,R"))
				&& ((updateLead.getStatusreason().equalsIgnoreCase("Duplicate Lead")) || (updateLead.getStatusreason()
						.equalsIgnoreCase("Three time contacted but not interested")))) {
			leadData.setFollowdate(null);
			allFeedback.setFollowdate(null);
			leadData.setNext_Followup_Type("Last Followup");
			allFeedback.setNext_followup_type("Last Followup");
			allFeedback.setOpenclosed("Closed- Lost");
			leadData.setOpenclosed("Closed- Lost");
			leadData.setCoverage_location(updateLead.getCoverage_location());
		} else if ((updateLead.getEnquiryStatus().equalsIgnoreCase("Closed- Lost,R"))
				&& !((updateLead.getStatusreason().equalsIgnoreCase("Duplicate Lead")) || (updateLead.getStatusreason()
						.equalsIgnoreCase("Three time contacted but not interested")))) {
			leadData.setOpenclosed("Closed- Lost");
			allFeedback.setOpenclosed("Closed- Lost");
			leadData.setFollowdate(sqlfolodate);
			allFeedback.setFollowdate(sqlfolodate);
			allFeedback.setNext_followup_type(updateLead.getNext_followup_type());
			leadData.setNext_Followup_Type(updateLead.getNext_followup_type());
		} else {
			leadData.setFollowdate(sqlfolodate);
			allFeedback.setFollowdate(sqlfolodate);
			allFeedback.setNext_followup_type(updateLead.getNext_followup_type());
			leadData.setNext_Followup_Type(updateLead.getNext_followup_type());
			leadData.setOpenclosed(updateLead.getOpenclose());
			allFeedback.setOpenclosed(updateLead.getOpenclose());
		}

		allFeedback.setSourth(leadData.getSourth());
		clob = Hibernate.createClob(updateLead.getClrname());
		allFeedback.setCloserremark(clob);
		allFeedback.setCmename(updateLead.getCmename());
		System.out.println("Cmename="+updateLead.getCmename());
		allFeedback.setStatus(updateLead.getStatus());
		allFeedback.setContno(updateLead.getContno());
		allFeedback.setEmail(updateLead.getEmail());
		if ("Assign To Corporate Sales".equalsIgnoreCase(updateLead.getListsustatus())) {

			leadData.setDistruby(corporateService.getcorporateuser());
		} else if ("Assign To Empanelment".equalsIgnoreCase(updateLead.getListsustatus())) {
			leadData.setDistruby(corporateService.getempanelmentuser());
			if (leadData.getEmail() != null && leadData.getEmail().length() > 4) {
				Boolean CoEmpmail = UtilityClass.callToSendEmail("CorporateAndEmpanelment",
						"" + leadData.getRecord_id(), leadData.getEmail(), "www.indushealthplus.com",
						"CORPORATE_EMPANELMENT", null);
				if (CoEmpmail) {
					logger.info("CorporateMail sent successfully for " + leadData.getEmail());
				} else {
					logger.info("CorporateMail not sent successfully for " + leadData.getEmail());
				}
			}
		} else if ("Assign To Telesales".equalsIgnoreCase(updateLead.getListsustatus())) {
			leadData.setDistruby(corporateService.getTelesalesuser());
		} else if ("Assign To B2B".equalsIgnoreCase(updateLead.getListsustatus())) {
			leadData.setDistruby(corporateService.getB2Buser());
		}
		allFeedback.setSubstatus(updateLead.getListsustatus());
		allFeedback.setValidinvalid(updateLead.getValidinvalid());
		allFeedback.setCurrentdate(new Timestamp(new Date().getTime()));
		allFeedback.setAllLead(leadData);
		allFeedback.setUpdatedBy(updateLead.getCallerlist());
		allFeedback.setDepartment(user.getDepartment());
		allFeedback.setValidinreason(updateLead.getValidinreason());
		allFeedback.setArea(updateLead.getAreaname());
		allFeedback.setPkg_pitched(updateLead.getPkg_pitched());
		allFeedback.setCreationdate(new Timestamp(new Date().getTime()));
		allFeedback.setEnquiryStatus(enquiryStatusVal[0]);
		allFeedback.setFollowup_type(updateLead.getFollowup_type());
		allFeedback.setNext_followup_type(updateLead.getNext_followup_type());
		allFeedback.setCountry(updateLead.getCountry());
		allFeedback.setProduct(updateLead.getProduct());
		allFeedback.setSubproduct(updateLead.getSubproduct());
		allFeedback.setSendTo(updateLead.getSendTo());
		allFeedback.setCc(updateLead.getCc());
		allFeedback.setSubject(updateLead.getSubject());
		allFeedback.setBody(updateLead.getBody());
		// ---------------- setup Feedback Ends ------------------
		Integer enquiryStatus = corporateService.getEquiryStatus(updateLead.getEnquiryStatus());
		allFeedback.setCompletion_percent(enquiryStatus);
		allFeedback.setStatusreason(updateLead.getStatusreason());
		allFeedback.setAttachment(updateLead.getAttachment());
		allFeedback.setHEALTH_CARE_TYPE(updateLead.getHEALTH_CARE_TYPE());
		allFeedback.setQuery(updateLead.getQuery());
		/*
		 * if ("D".equalsIgnoreCase(enquiryStatusVal[1])) {
		 * allFeedback.setRenewaldate(sqlrenewaldate);
		 * allFeedback.setContract_value(updateLead.getContract_value()); }
		 */
		// Meeting Mailer
		if (updateLead.getFollowup_type().equalsIgnoreCase("Meeting")) {
			@SuppressWarnings("rawtypes")
			List listCorpoMailIds = corporateService.listCorpoMailIds();
			String emailto = listCorpoMailIds.toString();
			emailto = emailto.replace("[", "").replace("]", "");
			emailto = "shailesh.thakare@indushealthplus.com";
			String userInfo = updateLead.getClname() + '|' + updateLead.getEmail() + '|' + updateLead.getCompanyname()
					+ '|' + updateLead.getCity() + '|' + allFeedback.getFollowdate();
			Boolean mail = UtilityClass.callToSendEmail("CorporateMeetingMail", leadData.getContno(), emailto,
					"www.indushealthplus.com", "CORPORATE_MEETING_MAIL", userInfo);
			if (mail) {
				logger.info("CorporateMail sent successfully.");
			} else {
				logger.info("CorporateMail not sent successfully.");
			}
		}
		if (updateLead.getNext_followup_type().equalsIgnoreCase("Meeting")) {
			String cc = updateLead.getCc();
			String sendTo = updateLead.getSendTo();
			String subject = updateLead.getSubject();
			String body = updateLead.getBody();
			@SuppressWarnings("rawtypes")
			List listCorpoMailIds = corporateService.listCorpoMailIds();
			String emailto = listCorpoMailIds.toString();
			emailto = emailto.replace("[", "").replace("]", "");
			emailto = sendTo + "|" + cc + "|" + subject + "|" + body;
			String userInfo = updateLead.getClname() + '|' + updateLead.getEmail() + '|' + updateLead.getCompanyname()
					+ '|' + updateLead.getCity() + '|' + allFeedback.getFollowdate();

		}
		String hql = "select leadProcess from Leadprocess leadProcess where leadProcess.AllLead.record_id = :recordid";
		Leadprocess leadProcess = (Leadprocess) session.createQuery(hql).setParameter("recordid", updateLead.getId())
				.uniqueResult();
		if ("Assign To Corporate Sales".equalsIgnoreCase(updateLead.getListsustatus())
				|| "Assign To Empanelment".equalsIgnoreCase(updateLead.getListsustatus())) {
			leadData.setSubstatus(updateLead.getListsustatus());
			leadData.setCompanyname(updateLead.getCompanyname());
			leadData.setEmpno(updateLead.getEmpno());
			leadProcess.setLeadtype(getLeadtype("QuickLeads") + leadData.getSourth());
			allFeedback.setAllLead(leadData);

			corporateService.updateCorporateContact(allFeedback, leadProcess);
			return "";
		} else if ("Assign To Telesales".equalsIgnoreCase(updateLead.getListsustatus())) {
			leadData.setSubstatus(updateLead.getListsustatus());
			leadData.setCompanyname(updateLead.getCompanyname());
			leadData.setEmpno(updateLead.getEmpno());
			leadProcess.setLeadtype(getLeadtype("CorporateQuickLeads") + leadData.getSourth());
			allFeedback.setAllLead(leadData);
			Source source = new Source();
			corporateService.updateCorpContact(source, allFeedback, leadProcess);

			return "";
		} else if ("Assign To B2B".equalsIgnoreCase(updateLead.getListsustatus())) {
			leadData.setSubstatus(updateLead.getListsustatus());
			leadData.setCompanyname(updateLead.getCompanyname());
			leadData.setEmpno(updateLead.getEmpno());
			leadProcess.setLeadtype(getLeadtype("QuickLeads") + leadData.getSourth());
			allFeedback.setAllLead(leadData);

			corporateService.updateB2BContact(allFeedback, leadProcess);
			return "";
		}

		// ---------------- setup AllLead Ends ---------------
		// -----------------setup TR Feedback starts--------------
		if (substatus != null && substatus.equals("Payment Received")) {
			TRFeedback trFeedback = new TRFeedback();
			String orderId = "select testHdfc.record_id from Test_hdfc testHdfc where testHdfc.trackid= :trOrderId and testHdfc.result= 'CAPTURED'";
			Integer trOrderId = (Integer) session.createQuery(orderId)
					.setParameter("trOrderId", updateLead.getTrRecordID()).uniqueResult();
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
				Query query = session.createQuery(
						"select alllead.city, alllead.source from AllLead alllead where alllead.record_id = :recordid")
						.setParameter("recordid", updateLead.getId());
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
			if (substatus != null && substatus.equals("Payment Received") && updateLead.getTrRecordID() != null
					&& !updateLead.getTrRecordID().trim().isEmpty()) {
				leadProcess.setOrderId(updateLead.getTrRecordID());
			}
			if (substatus != null && substatus.equals("Sale Done") && updateLead.getTrMemberID() != null
					&& !updateLead.getTrMemberID().trim().isEmpty()) {
				leadProcess.setMemberId(updateLead.getTrMemberID());
			}
			leadProcess.setAllLead(leadData);
			contactService.addContact(allFeedback, leadProcess);
			logger.info("updated");
		} else {
			logger.info("else order id : " + updateLead.getTrRecordID());
			logger.info("else member id : " + updateLead.getTrMemberID());

			leadProcess.setStatus(status);
			if (substatus != null && substatus.equals("Payment Received") && updateLead.getTrRecordID() != null
					&& !updateLead.getTrRecordID().trim().isEmpty()) {
				leadProcess.setOrderId(updateLead.getTrRecordID());
			}
			if (substatus != null && substatus.equals("Sale Done") && updateLead.getTrMemberID() != null
					&& !updateLead.getTrMemberID().trim().isEmpty()) {
				leadProcess.setMemberId(updateLead.getTrMemberID());
			}
			contactService.updateContact(allFeedback, leadProcess);
			logger.info("updated");
		}
		session.close();
		return "";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/B2BGenetics/exportB2BLeadfollowup" }, method = RequestMethod.GET)
	public ModelAndView exportB2BLeadfollowup(@RequestParam("startdate") Date startDate,
			@RequestParam("enddate") Date endDate,
			@RequestParam(value = "caller_name", required = false) String callerName) {
		logger.info("Exporting All B2B Corporate Lead Feedback From DB");
		logger.info("With dates : " + startDate + " " + endDate + " Caller name: " + callerName);
		List<CorporateLead> b2bLeadFollowUp = corporateService.listB2BleadFollowUp(startDate, endDate, callerName);
		return new ModelAndView("exportB2BLeadfollowup", "B2BFollowupDataExport", b2bLeadFollowUp);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/B2BGenetics/b2bstoreAttachment", headers = "Accept=image/jpeg, image/jpg, image/png, image/gif,application/pdf,text/html", method = RequestMethod.POST)
	@ResponseBody
	public void b2bstoreAttachment(@RequestParam("attachment") MultipartFile[] pdfFile) throws IOException {
		logger.info("file attchemnet controller called ");
		String newFolderPath = "C:\\";
		String newFolderName = "UaeCorporate\\attachments\\";
		String spoonFeeding = newFolderPath + newFolderName;
		File pdffileToSave = new File(spoonFeeding);
		pdffileToSave.mkdirs();

		if (pdfFile != null && pdfFile.length > 0) {
			for (MultipartFile pdfile : pdfFile) {
				if (!pdfile.getOriginalFilename().equals("")) {
					try {
						File convFile = new File(pdffileToSave, pdfile.getOriginalFilename());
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
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/client_details/ClientDetails" }, method = RequestMethod.GET)
	public String ClientDetails(Model model) {
		return "client_details/ClientDetails";
	}

	private static final String UPLOAD_DIR = "D:\\B2BImages";

	@RequestMapping(value = "/client_details/SaveClientDetails", method = RequestMethod.POST)
	public String saveClientDetails(@RequestParam("clientId") Long clientId,
			@RequestParam("companyName") String companyName, 
			@RequestParam("appName") String appName,
			@RequestParam("customerCareDetails") String customerCareDetails,
			@RequestParam("termsAndConditions") String termsAndConditions, 
			@RequestParam("aboutUs") String aboutUs,
			@RequestParam("dashboardMenu") String dashboardMenu, 
			@RequestParam("copyRightYear") String copyRightYear,
			@RequestParam("companyLogo") MultipartFile companyLogo, 
			@RequestParam("appLogo") MultipartFile appLogo,
			@RequestParam("splashScreen") MultipartFile splashScreen,
			@RequestParam("clientsLogo") MultipartFile clientsLogo,
			@RequestParam("helpCenterIcon") MultipartFile helpCenterIcon,
			@RequestParam("termsAndConditionsIcon") MultipartFile termsAndConditionsIcon,
			@RequestParam("aboutUsIcon") MultipartFile aboutUsIcon,
			@RequestParam("appBgImage") MultipartFile appBgImage,
			@RequestParam("bannerImages") List<MultipartFile> bannerImages,
			@RequestParam("bannerUrls") List<String> bannerUrls,
			@RequestParam("productNames") List<String> productNames,
			@RequestParam("productImages") List<MultipartFile> productImages,
			@RequestParam("burgerMenus") List<String> burgerMenus,
			@RequestParam("burgerIcons") List<MultipartFile> burgerIcons) throws IOException {

		// Save files to disk and get their paths
		String companyLogoPath = saveFile(companyLogo);
		String appLogoPath = saveFile(appLogo);
		String splashScreenPath = saveFile(splashScreen);
		String clientsLogoPath = saveFile(clientsLogo);
		String helpCenterIconPath = saveFile(helpCenterIcon);
		String termsAndConditionsIconPath = saveFile(termsAndConditionsIcon);
		String aboutUsIconPath = saveFile(aboutUsIcon); // Save aboutUsIcon MultipartFile
		String appBgImagePath = saveFile(appBgImage);

		// Save banner images to disk and get their paths
		List<String> bannerImagePaths = saveFiles(bannerImages);

		// Save product images to disk and get their paths
		List<String> productImagePaths = saveFiles(productImages);

		// Save burger icons to disk and get their paths
		List<String> burgerIconPaths = saveFiles(burgerIcons);

		// Create ClientDetails entity and set values
		ClientDetails clientDetails = new ClientDetails();
		clientDetails.setClientId(clientId);
		clientDetails.setCompanyName(companyName);
		clientDetails.setAppName(appName);
		clientDetails.setCustomerCareDetails(customerCareDetails);
		clientDetails.setTermsAndConditions(termsAndConditions);
		clientDetails.setAboutUs(aboutUs);
		clientDetails.setDashboardMenu(dashboardMenu);
		clientDetails.setCopyRightYear(copyRightYear);
		clientDetails.setCompanyLogo(companyLogoPath);
		clientDetails.setAppLogo(appLogoPath);
		clientDetails.setSplashScreen(splashScreenPath);
		clientDetails.setClientsLogo(clientsLogoPath);
		clientDetails.setHelpCenterIcon(helpCenterIconPath);
		clientDetails.setTermsAndConditionsIcon(termsAndConditionsIconPath);
		clientDetails.setAboutUsIcon(aboutUsIconPath); // Set the path for aboutUsIcon
		clientDetails.setAppBgImage(appBgImagePath);

		// Process banner images and URLs
		List<Banner> banners = new ArrayList<>();
		for (int i = 0; i < bannerImages.size(); i++) {
			String bannerImagePath = bannerImagePaths.get(i);
			String bannerImageUrl = bannerUrls.get(i);

			Banner banner = new Banner();
			banner.setClientId(clientId);
			banner.setBannerImages(bannerImagePath); // Use the correct path from bannerImagePaths
			banner.setBannerUrls(bannerImageUrl);
			banners.add(banner);
		}

		// Process product images and names
		List<Product> products = new ArrayList<>();
		for (int i = 0; i < productImages.size(); i++) {
			String productImagePath = productImagePaths.get(i);
			String productName = productNames.get(i);

			Product product = new Product();
			product.setClientId(clientId);
			product.setProductImages(productImagePath); // Use the correct path from productImagePaths
			product.setProductNames(productName);
			products.add(product);
		}

		// Process burger menus and icons
		List<Burger> burgers = new ArrayList<>();
		for (int i = 0; i < burgerIcons.size(); i++) {
			String burgerIconPath = burgerIconPaths.get(i);
			String burgerMenu = burgerMenus.get(i);

			Burger burger = new Burger();
			burger.setClientId(clientId);
			burger.setBurgerIcons(burgerIconPath); // Use the correct path from burgerIconPaths
			burger.setBurgerMenus(burgerMenu);
			burgers.add(burger);
		}

		// Save all entities using corporateService methods
		try {
			corporateService.saveClientDetails(clientId, companyLogo, companyName, appLogo, appName, splashScreen,
					clientsLogo, customerCareDetails, termsAndConditionsIcon, aboutUsIcon, dashboardMenu, copyRightYear,
					appBgImage, helpCenterIcon, aboutUs, termsAndConditions);
			corporateService.saveBannerDetails(clientId, bannerImages, bannerUrls);
			corporateService.saveProductDetails(clientId, productNames, productImages);
			corporateService.saveBurgerDetails(clientId, burgerMenus, burgerIcons);
		} catch (Exception e) {
			// Handle exceptions appropriately
			e.printStackTrace();
			return "error-page"; // Return an error page or message
		}

		return "redirect:/client_details/ClientDetails"; // Redirect to success page
	}

	// Method to save a single file and return its path
	private String saveFile(MultipartFile file) throws IOException {
		String fileName = file.getOriginalFilename();
		String filePath = Paths.get(UPLOAD_DIR, fileName).toString();
		File dest = new File(filePath);

		// Check if file already exists and rename if necessary
		int counter = 1;
		while (dest.exists()) {
			String newFileName = fileNameWithoutExtension(fileName) + "_" + counter + getFileExtension(fileName);
			filePath = Paths.get(UPLOAD_DIR, newFileName).toString();
			dest = new File(filePath);
			counter++;
		}

		file.transferTo(dest);
		return filePath;
	}

	// Method to save multiple files and return their paths
	private List<String> saveFiles(List<MultipartFile> files) throws IOException {
		List<String> filePaths = new ArrayList<>();
		for (MultipartFile file : files) {
			filePaths.add(saveFile(file));
		}
		return filePaths;
	}

	// Helper methods to get file name without extension and file extension
	private String fileNameWithoutExtension(String fileName) {
		int dotIndex = fileName.lastIndexOf('.');
		return (dotIndex == -1) ? fileName : fileName.substring(0, dotIndex);
	}

	private String getFileExtension(String fileName) {
		int dotIndex = fileName.lastIndexOf('.');
		return (dotIndex == -1) ? "" : fileName.substring(dotIndex);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/B2BGenetics/addB2BNewLead", method = RequestMethod.POST)
	@ResponseBody
	public void processB2BForm(@RequestParam(value = "flag", required = false) String flag,
			@ModelAttribute("newcorporatelead") ProcessLead processlead, BindingResult result) {

		logger.info("New B2B Lead added as : " + processlead);
		logger.info("Lead date : " + processlead.getLdate());
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		AllLead allLead = new AllLead();
		Leadprocess leadproc = new Leadprocess();
		AllFeedback allFeedback = new AllFeedback();
		Timestamp sqlProdate = new Timestamp(new Date().getTime());
		Clob clob = Hibernate.createClob("NA");
		allFeedback.setSourth(processlead.getListSourth());
		allFeedback.setArea(processlead.getAreaname());
		allFeedback.setCloserremark(clob);
		allFeedback.setStatus(processlead.getStatus());
		allFeedback.setSubstatus(processlead.getListsustatus());
		allFeedback.setValidinvalid(processlead.getValidinvalid());
		allFeedback.setOpenclosed(processlead.getOpenclose());
		allFeedback.setCurrentdate(sqlProdate);
		allFeedback.setUpdatedBy(user.getFirstName());
		allFeedback.setValidinreason(processlead.getValidinreason());
		allFeedback.setHEALTH_CARE_TYPE(processlead.getHEALTH_CARE_TYPE());
		allFeedback.setDepartment(user.getDepartment());
		allFeedback.setCreationdate(new Timestamp(new Date().getTime()));
		String Query=processlead.getQuery();
		allFeedback.setQuery(processlead.getQuery());
		
		String folldate = processlead.getFdatename();
		String folltime = processlead.getFdatetime();
		if (folltime == null || folltime.trim().isEmpty()) {
			folltime = "12:00"; // Default time set to 12 PM
		}
		DateFormat dateFolFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date date = null;
		Timestamp sqlfolodate = null;

		if (folldate != null && !folldate.trim().isEmpty() && folltime != null && !folltime.trim().isEmpty()) {
			// Trim the date and time strings before parsing
			try {
				date = dateFolFormat.parse(folldate.trim() + " " + folltime.trim());
			} catch (ParseException e) {
				e.printStackTrace();
			}
			if (date != null) {
				sqlfolodate = new Timestamp(date.getTime());
			}
		}

		// Check for valid date string in lvaliddate
		String lvaliddate = processlead.getLdate();
		if (lvaliddate != null && !lvaliddate.trim().isEmpty()) {
			try {
				date = dateFormat.parse(lvaliddate);
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}

		// Handle the case where parsing failed for lvaliddate
		if (date == null) {
			// Handle the error or provide a default value as needed
		} else {
			// Successfully parsed lvaliddate
		}

		Timestamp sqlLdate = new Timestamp(date.getTime());
		Timestamp sqlAsdate = new Timestamp(new Date().getTime());
		logger.info("hello mobile : " + processlead.getContact() + " Email : " + processlead.getEmail() + " : "
				+ processlead.getCity());
		allLead.setLdate(sqlLdate);
		allLead.setAssigndate(sqlAsdate);
		// allLead.setSource(processlead.getSource());
		allLead.setClientname(processlead.getClname());
		allLead.setSource("Quick Assistance_B2B_Genetics");
		allLead.setContno(processlead.getContact().trim());
		allLead.setCallername(user.getFirstName());
		//allLead.setCity(processlead.getCity());
		String city = processlead.getCity();
		String otherCity=processlead.getOtherCity();
		
	    if ("other".equalsIgnoreCase(city)) {
			//String city = processlead.getCity();
	    	city = otherCity; 
	    }
	    allLead.setCity(city);
		allLead.setEmail(processlead.getEmail());
		allLead.setQuery(processlead.getQuery());
		allLead.setDistruby(corporateService.getuaecorporateAdmin());
		allLead.setSourth("Quick Assistance_SEO_DNA_B2B");
		allLead.setNo_of_followups(1);
		allLead.setStatus(processlead.getStatus());
		allLead.setCountry(processlead.getCountry());
		allLead.setSubstatus(processlead.getListsustatus());
		clob = Hibernate.createClob(processlead.getQuery());
		allLead.setCloserremark(clob);
		allLead.setFollowdate(sqlfolodate);
		allLead.setOpenclosed(processlead.getOpenclose());
		allLead.setValidinvalid(processlead.getValidinvalid());
		allLead.setAlternateno(processlead.getAlternateno());
		allLead.setGender(processlead.getGender());
		allLead.setAge(processlead.getAge());
		allLead.setUpdatedBy_list(user.getFirstName());
		allLead.setCreatedby(user.getFirstName());
		allLead.setCorporate_lead_type(processlead.getCorpoleadtype());
		allLead.setHEALTH_CARE_TYPE(processlead.getHEALTH_CARE_TYPE());
		allFeedback.setUpdatedBy_list(allLead.getUpdatedBy_list());
		allFeedback.setCompanyname(processlead.getCompanyname());
		allFeedback.setContno(processlead.getContact());
		allFeedback.setEmail(processlead.getEmail());
		leadproc.setLeadtype(getLeadtype(processlead.getPageName()) + processlead.getListSourth());
		@SuppressWarnings("unused")
		String substatus = processlead.getListsustatus();
		allLead.setAssignto(corporateService.getuaecorporateAdmin());
		allLead.setCompanyname(processlead.getCompanyname());
		allLead.setEmpno(processlead.getEmpno());
		allLead.setDesignation(processlead.getDesignation());
		leadproc.setLeadtype(getCorpLeadtype("CorporateQuickLeads") + processlead.getListSourth());

		leadproc.setQue_id(processlead.getId());
		leadproc.setProccesdate(sqlProdate);
		leadproc.setStatus(processlead.getStatus());
		leadproc.setAllLead(allLead);
		allFeedback.setAllLead(allLead);
		logger.info("get feedback : " + allFeedback.getCloserremark());
		if ("Assign To B2B".equalsIgnoreCase(processlead.getListsustatus())) {
			String emailto = processlead.getEmail();
			String userInfo = processlead.getClname() + '|' + processlead.getCompanyname() + '|'
					+ processlead.getDesignation();

		}
		if ("Assign To B2B".equalsIgnoreCase(processlead.getListsustatus())) {
			corporateService.updateInquirytype(processlead.getId(), processlead.getCompanyname(),
					processlead.getEmpno(), "NORMAL", processlead.getCorporate_email());
			corporateService.addB2BLeadContact(allFeedback, leadproc);
			return;
		}
		contactService.addContact(allFeedback, leadproc);

		PopupTracker tracker = (PopupTracker) applicationContext.getBean("popuptracker");
		tracker.getTrackedLeads().remove(processlead.getId());
	}
}
