package com.indus.source.controller;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.MalformedURLException;
import java.net.URL;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.mail.EmailException;
import org.apache.log4j.Logger;
import org.json.JSONException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.format.annotation.DateTimeFormat;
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
import org.springframework.web.servlet.ModelAndView;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.indus.constant.UtilityClass;
import com.indus.security.CRMUser;
import com.indus.source.form.EmployeeSprintMaster;
import com.indus.source.form.IhpInfomail;
import com.indus.source.form.MetaTag;
import com.indus.source.form.PhcForm;
import com.indus.source.form.PhcTarget;
import com.indus.source.form.Source;
import com.indus.source.model.AgencyLead;
import com.indus.source.model.IHPMemberAppt;
import com.indus.source.model.LMSReport;
import com.indus.source.process.AllLead;
import com.indus.source.process.DeliveryPartner;
import com.indus.source.service.GraphHistoryService;
import com.indus.source.service.MIDCreationService;
import com.indus.source.service.Phcservices;
import com.indus.source.service.QueueDataFetchingService;
import com.indus.source.service.SourceService;
import com.indus.user.service.RegisterServies;
@Controller
public class NavigationController {
	@Autowired
	private SourceService contactService;
	@Autowired
	private QueueDataFetchingService queueDataFetchingService; 
	@Autowired
	private GraphHistoryService graphHistoryService;
	@Autowired
	private MIDCreationService midService;
	@Autowired
	private Phcservices phcservices;
	@Autowired
   private RegisterServies registerServies;
	static final Logger logger = Logger.getLogger("NavigationController.class");
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/getAtomReport", method = RequestMethod.GET)	
    @ResponseBody
	public String getAtomReport(@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate,
			@RequestParam(value = "status", required = false) String status)
	{
		logger.info("inside atom  : "+startdate + enddate + status);
		return contactService.getAtomReport(startdate , enddate , status);			
	}
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/getOffTxnReport", method = RequestMethod.GET)	
   @ResponseBody
	public String getOffTxnReport(@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate,
			@RequestParam(value = "status", required = false) String status, @RequestParam(value = "paymode", required = false) String paymode)
	{
		logger.info("inside offline  : "+startdate + enddate);
		String atomJson = UtilityClass.convertorJson(contactService.getExportOffline(startdate, enddate, status, paymode));
		return atomJson;
	}
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = {"/exportAtomReport"}, method = RequestMethod.GET)	  
	protected ModelAndView handleRequestInternal(@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate,
			@RequestParam(value = "status",required = false) String status,	HttpServletRequest request) throws Exception 
	{
		String path = request.getServletPath();
		logger.info("Path : " + path);
		List dataexport = new ArrayList();
      if(path.contains("exportAtomReport"))
      {   	 
      	  dataexport = contactService.getExportAtom(status , startdate, enddate);
      	  return new ModelAndView("excelAtom", "dataExportAtom", dataexport);
      }
		return new ModelAndView("excelView", "dataexport", dataexport);
	}
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = {"/exportOfflineReport"}, method = RequestMethod.GET)	  
	protected ModelAndView handleRequest(@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate,
			@RequestParam(value = "status",required = false) String status, @RequestParam(value = "paymode",required = false) String paymode, 
			HttpServletRequest request) throws Exception 
	{
		String path = request.getServletPath();
		logger.info("handleRequest Path : " + path);
		List dataexport = new ArrayList();
      if(path.contains("exportOfflineReport"))
      {    	 
      	  dataexport = contactService.getExportOffline(startdate, enddate, status, paymode);
      	  return new ModelAndView("excelOffline", "dataExportOffline", dataexport);
      }
		return new ModelAndView("excelView", "dataexport", dataexport);
	}
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value={"/SendAlertMail"},method=RequestMethod.GET)
	@ResponseBody
	public String SendMailAlert(@RequestParam("Id") int Id, @RequestParam("Joining_type") String Joining_type, @RequestParam("emailto") String emailto) throws EmailException{
	  		
	  boolean isEmailSent= contactService.getCaptureTr(Id,Joining_type,emailto);	
	  if(isEmailSent == true){
		  return UtilityClass.convertorJson("success");    	
	  } else {
		  return UtilityClass.convertorJson("failure");    	
	  }	  	 
	}
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value={"/paymentConfirmation"},method=RequestMethod.GET)
	@ResponseBody
	public String paymentConfirmation(@RequestParam("Id") int Id, @RequestParam("Joining_type") String Joining_type,
			@RequestParam("emailtoPayment") String emailto,
			@RequestParam("mailType") String mailType) throws EmailException {
		HashMap<String,Boolean> result = new HashMap<String,Boolean>();
		result.put("result",contactService.getPaymentConfirmationMail(Id,Joining_type,emailto,mailType));	
		return UtilityClass.convertToJsonSerializeNulls(result);
	}
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value={"/getMailInfo"},method=RequestMethod.GET)
	@ResponseBody
	public String getInfoMail(@RequestParam("startdate") @DateTimeFormat(pattern="dd-MM-yyyy") Date startdate, @RequestParam("enddate") @DateTimeFormat(pattern="dd-MM-yyyy") Date enddate,
			@RequestParam(value="source",required=false) String source, @RequestParam(value="mailType",required=false) String mailType )
	{	
	     List<IhpInfomail> maildata = queueDataFetchingService.getMailData(startdate,enddate,source,mailType);
	     String mailjson = new GsonBuilder().disableHtmlEscaping().create().toJson(maildata);  
	     return mailjson;		
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/getLMSReport", method = RequestMethod.GET)	
   @ResponseBody
	public String getLMSReport(Model model,@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate, @RequestParam(value = "sourcethro",required = false) String[] sourcethrough) {
		     
		logger.info("Collecting All LMSReport Data From DB");
		List<String> listSourth = contactService.listSourTh();
		model.addAttribute("listSourth", listSourth);
		List<String> listsour = contactService.listNewSources();
        List<MetaTag> getpageType = contactService.pageType();
        if(Arrays.asList(sourcethrough).contains("all"))
		{
		   List<String> sourceThList = contactService.listSourTh();
		   sourcethrough = (String[])sourceThList.toArray(new String[0]);
		}  
        List<LMSReport> alldata = contactService.getLMSReport(startdate, enddate, listsour, sourcethrough);
		for (LMSReport lmsReport : alldata) {
			String dateStart = lmsReport.getLeadDate();
			String dateStop = lmsReport.getAssignDate();
			SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			Date d1 = null;
			Date d2 = null;
			try {
				d1 = format.parse(dateStart);
				d2 = format.parse(dateStop);
				long diff = d2.getTime() - d1.getTime();
				long diffSeconds = diff / 1000 % 60;
				long diffMinutes = diff / (60 * 1000) % 60;
				long diffHours = diff / (60 * 60 * 1000) % 24;
				long diffDays = diff / (24 * 60 * 60 * 1000);
				String diffDaysVal = null;
				String diffHoursVal = null;
				String diffMinutesVal = null;
				String diffSecondsVal = null;
				if(diffDays != 0){
					diffDaysVal = diffDays+ "day(s), ";
				} else {
					diffDaysVal = "";
				}
				if(diffHours != 0){
					diffHoursVal = diffHours+ "hr(s) ";
				} else {
					diffHoursVal = "";
				}
				if(diffMinutes != 0){
					diffMinutesVal = diffMinutes+ "min ";
				} else {
					diffMinutesVal = "";
				}
				if(diffSeconds != 0){
					diffSecondsVal = diffSeconds+ "sec ";
				} else {
					diffSecondsVal = "";
				}
				lmsReport.setFollowCreDate(diffDaysVal+diffHoursVal+diffMinutesVal+diffSecondsVal);
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			
			if("Quick Assistance_SEO".equalsIgnoreCase(lmsReport.getSourceThrough())) {
				String refererUrl = lmsReport.getReferer();
			  if (refererUrl != null && refererUrl.contains("?")) {

					URL url;
					try {
						url = new URL(lmsReport.getReferer());
						String query = url.getQuery();
						String[] split = query.split("=");
						String queryValue;
						if ("q".equalsIgnoreCase(split[0])
								|| "wd".equalsIgnoreCase(split[0])) {
							queryValue = split[1];
							lmsReport.setUtm_term(queryValue);
						} else if ("utm_source".equalsIgnoreCase(split[0])) {
							queryValue = split[1];
							lmsReport.setUtm_source(queryValue);
						}
					} catch (MalformedURLException e) {
						e.printStackTrace();
					}

			     }
			   }
			
	    	   if( lmsReport.getSourceSite()!=null && lmsReport.getSourceSite().contains("/")) {
	    		   URL url;
	    		   String  sourceSitePage;
	    		   String sourecesite;
	    		  //get data 
	   			try {
	   				sourecesite = lmsReport.getSourceSite();
	   				if(sourecesite.contains("https://www-indushealthplus-com.cdn.ampproject.org/v/s/") ||sourecesite.contains("https://www-indushealthplus-com.cdn.ampproject.org/c/s/")){
	   					if(sourecesite.contains("https://www-indushealthplus-com.cdn.ampproject.org/v/s/")){
	   					sourecesite=sourecesite.replace("https://www-indushealthplus-com.cdn.ampproject.org/v/s/","https://");
	   					}else{
	   						sourecesite=sourecesite.replace("https://www-indushealthplus-com.cdn.ampproject.org/c/s/","https://");
	   					}
	   					}
	   				  if(sourecesite.contains("amp/")){
	   					sourecesite=sourecesite.replace("amp/","");
	   				}
	   				url = new URL(sourecesite);
	   				sourceSitePage = url.getPath();
	   				sourceSitePage = sourceSitePage.replaceFirst("/" ,"");
	   				String host = url.getHost();
	   				if(!host.endsWith("com") && !host.endsWith("ae")) {
	   					lmsReport.setPage_type("Localhost");
	   				}
	   				
	   				if(!sourceSitePage.isEmpty()) {
		   				for (MetaTag metaTag : getpageType) {
		   				  if(metaTag.getPage_url().equalsIgnoreCase(sourceSitePage)){
		   					lmsReport.setPage_type(metaTag.getPage_type());
			   						break;
			   			}	
		   				}
	   				} else{
	   					lmsReport.setPage_type("HOME");
	   				}
	   		    } catch (MalformedURLException e) {
	   				e.printStackTrace();
	   			}
	    	   }
	    	}
		String aaData = UtilityClass.convertToJsonSerializeNulls(alldata);
		return aaData;		
	}
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/getDashboardReport", method = RequestMethod.GET)	
   @ResponseBody
	public String getDashboardReport(@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate, 
			@RequestParam("groupBy") String groupByField,@RequestParam("assignOrRequestedDate") String dateWiseSelection, @RequestParam(value = "sourcethr",required = false) String[] sourcethrough,@RequestParam("sourcesite") String sourcesite) {
		logger.info("inside Dashboard  : "+startdate + enddate);
		List<LMSReport> data = contactService.getDashboardReport(startdate, enddate, sourcethrough, groupByField,dateWiseSelection,sourcesite);
		 if(data.size() > 0) {
			 BigDecimal blank_count=new BigDecimal(0);
			 BigDecimal invalid_count=new BigDecimal(0);
			 BigDecimal valid_count=new BigDecimal(0);
			 BigDecimal total_count=new BigDecimal(0);
			 BigDecimal Sale_count=new BigDecimal(0);
			 LMSReport newData= new LMSReport();
			 for(LMSReport json_obj : data) 
		   	 {
				 blank_count=blank_count.add(json_obj.getBlank());	
				 invalid_count= invalid_count.add(json_obj.getInvalid());
				 valid_count= valid_count.add(json_obj.getValid());
				 total_count=total_count.add(json_obj.getTotal());
				 Sale_count=Sale_count.add(json_obj.getConversion());
			}
			 BigDecimal blank_per = new BigDecimal(0);
			 BigDecimal Invalid_Per =  new BigDecimal(0);
			 BigDecimal Valid_Per = new BigDecimal(0);
			 BigDecimal SaleDone_Per = new BigDecimal(0);
			 if(total_count!= null && total_count != new BigDecimal(0)){
				 blank_per =( blank_count.divide(total_count,4, RoundingMode.HALF_UP)).multiply(new BigDecimal(100));
				 Invalid_Per = (invalid_count.divide(total_count,4, RoundingMode.HALF_UP)).multiply(new BigDecimal(100));
				 Valid_Per = (valid_count.divide(total_count,4, RoundingMode.HALF_UP)).multiply(new BigDecimal(100));
			 }
			
			 if( !valid_count.equals(new BigDecimal(0))){
				 SaleDone_Per = (Sale_count.divide(valid_count,4, RoundingMode.HALF_UP)).multiply(new BigDecimal(100));
			 }
			 newData.setBlank(blank_count);              
			 newData.setInvalid(invalid_count);
			 newData.setValid(valid_count);
			 newData.setTotal(total_count);
			 newData.setBlank_Percent( blank_per);
			 newData.setValid_Percent(Valid_Per);
			 newData.setInvalid_Percent(Invalid_Per);
			 newData.setConversion(Sale_count);
			 newData.setSaleDone_Percent(SaleDone_Per);
			 newData.setSourth("Z-Total"); 
			 data.add(newData);
		 }
		return UtilityClass.convertorJson(data);
	}
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/exportLMSReport" }, method = RequestMethod.GET)
	protected ModelAndView exportRequest(@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate,@RequestParam(value = "sourcethro",required = false) String[] sourcethrough, HttpServletRequest request) throws Exception {
		String path = request.getServletPath();
		logger.info("handleRequest Path : " + path);
		List<LMSReport> dataexport = new ArrayList<LMSReport>();
		if (path.contains("exportLMSReport")) {
			List<String> listsour = contactService.listNewSources();
		    List<MetaTag> getpageType = contactService.pageType();
		    if(Arrays.asList(sourcethrough).contains("all"))
			{
			   List<String> sourceThList = contactService.listSourTh();
			   sourcethrough = (String[])sourceThList.toArray(new String[0]);
			}
			dataexport = contactService.getLMSReport(startdate, enddate, listsour, sourcethrough);
			for (LMSReport lmsReport : dataexport) {
				String dateStart = lmsReport.getLeadDate();
				String dateStop = lmsReport.getAssignDate();
				SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				Date d1 = null;
				Date d2 = null;
				try {
					d1 = format.parse(dateStart);
					d2 = format.parse(dateStop);
					long diff = d2.getTime() - d1.getTime();
					long diffSeconds = diff / 1000 % 60;
					long diffMinutes = diff / (60 * 1000) % 60;
					long diffHours = diff / (60 * 60 * 1000) % 24;
					long diffDays = diff / (24 * 60 * 60 * 1000);
					String diffDaysVal = null;
					String diffHoursVal = null;
					String diffMinutesVal = null;
					String diffSecondsVal = null;
					if(diffDays != 0){
						diffDaysVal = diffDays+ "day(s), ";
					} else {
						diffDaysVal = "";
					}
					if(diffHours != 0){
						diffHoursVal = diffHours+ "hr(s) ";
					} else {
						diffHoursVal = "";
					}
					if(diffMinutes != 0){
						diffMinutesVal = diffMinutes+ "min ";
					} else {
						diffMinutesVal = "";
					}
					if(diffSeconds != 0){
						diffSecondsVal = diffSeconds+ "sec ";
					} else {
						diffSecondsVal = "";
					}
					lmsReport.setFollowCreDate(diffDaysVal+diffHoursVal+diffMinutesVal+diffSecondsVal);
				} catch (Exception e) {
					e.printStackTrace();
				}
				if("Quick Assistance_SEO".equalsIgnoreCase(lmsReport.getSourceThrough())) {
					String refererUrl = lmsReport.getReferer();
					  if (refererUrl != null && refererUrl.contains("?")) {

							URL url;
							try {
								url = new URL(lmsReport.getReferer());
								String query = url.getQuery();
								String[] split = query.split("=");
								String queryValue;
								if ("q".equalsIgnoreCase(split[0])
										|| "wd".equalsIgnoreCase(split[0])) {
									queryValue = split[1];
									lmsReport.setUtm_term(queryValue);
								} else if ("utm_source".equalsIgnoreCase(split[0])) {
									queryValue = split[1];
									lmsReport.setUtm_source(queryValue);
								}
							} catch (MalformedURLException e) {
								e.printStackTrace();
							}

					     }
					   }
		    	   if( lmsReport.getSourceSite()!=null && lmsReport.getSourceSite().contains("/")) {
		    		   URL url;
		    		   String  sourceSitePage;
		    		   String  sourecesite;
		   			try {
		   				sourecesite = lmsReport.getSourceSite();
		   				if(sourecesite.contains("https://www-indushealthplus-com.cdn.ampproject.org/v/s/") ||sourecesite.contains("https://www-indushealthplus-com.cdn.ampproject.org/c/s/")){
		   					if(sourecesite.contains("https://www-indushealthplus-com.cdn.ampproject.org/v/s/")){
		   					sourecesite=sourecesite.replace("https://www-indushealthplus-com.cdn.ampproject.org/v/s/","https://");
		   					}else{
		   						sourecesite=sourecesite.replace("https://www-indushealthplus-com.cdn.ampproject.org/c/s/","https://");
		   					}
		   					}
		   				  if(sourecesite.contains("amp/")){
		   					sourecesite=sourecesite.replace("amp/","");
		   				}
		   				url = new URL(sourecesite);
		   				sourceSitePage = url.getPath();
		   				sourceSitePage = sourceSitePage.replaceFirst("/" ,"");
		   				String host = url.getHost();
		   				if(!host.endsWith("com") && !host.endsWith("ae")) {
		   					lmsReport.setPage_type("Localhost");
		   				}
		   				if(!sourceSitePage.isEmpty()) {
			   				for (MetaTag metaTag : getpageType) {
			   				  if(metaTag.getPage_url().equalsIgnoreCase(sourceSitePage)){
			   					lmsReport.setPage_type(metaTag.getPage_type());
				   						break;
				   			}	
			   				}
		   				} else{
		   					lmsReport.setPage_type("HOME");
		   				}
		   		    } catch (MalformedURLException e) {
		   				e.printStackTrace();
		   			}
		    	   }
		    	}
			return new ModelAndView("excelLMS", "dataExportLMS",dataexport);
		}		
		return new ModelAndView("excelView", "dataexport", dataexport);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/masters/getLMSBarGraphData")
	@ResponseBody
	public String getLMSBarGraphData(@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate,
			@RequestParam("checkBarvalue") Integer checkBarvalue) {
		String jsondata = new String();
		jsondata = graphHistoryService.getLMSBarGraphData(startdate, enddate,checkBarvalue);
		return jsondata;
	}
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/masters/getLMSPieGraphData")
	@ResponseBody
	public String getLMSPieGraphData(@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate) {
		String jsondata = new String();
		jsondata = graphHistoryService.getLMSPieGraphData(startdate, enddate);
		return jsondata;
	}
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/deliverypartner/addDeliveryPartner", method = RequestMethod.POST)
	@ResponseBody
	public void addDeliveryPartner(@ModelAttribute("addpartner") DeliveryPartner addpartner, BindingResult result) {

		logger.info("Add Partner : ");
			
		Date date = new Date();		
		
		Timestamp sqlLdate = new Timestamp(date.getTime());
	
		addpartner.setModifiedDate(sqlLdate);					

		contactService.addPartner(addpartner);
	}	
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/deliverypartner/getDataPartner" }, method = RequestMethod.GET)
	@ResponseBody
	public String listAllPartner(HttpServletRequest request) {

		logger.info("call ListAllPartner");
		List<DeliveryPartner> alldata = new ArrayList<DeliveryPartner>();
		alldata = contactService.listPartner();
		
		String aaData = UtilityClass.convertorJson(alldata);
		
		logger.info("call ListAllPartner"+aaData);

		return aaData;
	}	
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/deliverypartner/editPartner", method = RequestMethod.POST)
	@ResponseBody
	public void EditPartner(@ModelAttribute("editdata") DeliveryPartner editdata) {
		
		logger.info("call Edit Partner");
		
        Date date = new Date();		
		
		Timestamp sqlLdate = new Timestamp(date.getTime());
	
		editdata.setModifiedDate(sqlLdate);
		editdata.setModUsername(editdata.getUsername());
	
		contactService.EditPartner(editdata);
		
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = {"/deliverypartner/exportDeliveryPartnerReport"}, method = RequestMethod.POST)	  
	protected ModelAndView handleRequestExport(HttpServletRequest request) throws Exception 
	{	
		logger.info("handleRequest Delivery Partner Export  ");

		List dataexport = new ArrayList();	
         	 
        dataexport = contactService.getExportDeliveryPartner();      

		return new ModelAndView("excelDP", "dataExportDeliveryPartner", dataexport);
	}
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/agencyleads/addAgencyLead.htm", method = RequestMethod.POST)
	@ResponseBody
	public void addAgencyLeads(
			@ModelAttribute("newagencylead") Source agencyLead,
			BindingResult result, HttpServletRequest req) {

		logger.info("Add Agency Lead : ");

		CRMUser user = (CRMUser) SecurityContextHolder.getContext()
				.getAuthentication().getPrincipal();

		agencyLead.setCreatedBy(user.getUsername());
		agencyLead.setInquiryType("NORMAL");
		contactService.addAgencyLead(agencyLead);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/agencyleads/getAgencyLeads" }, method = RequestMethod.GET)
	@ResponseBody
	public String listAllAgencyLeads(
			@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate) {

		logger.info("Collecting All Agency Leads From DB");
		List<AgencyLead> alldata = new ArrayList<AgencyLead>();
		CRMUser user = (CRMUser) SecurityContextHolder.getContext()
				.getAuthentication().getPrincipal();
		String source = contactService.getFirstSourceByDepartment(user
				.getDepartment());
		List<String> listsour = contactService.listNewSources();
		List<String> listSourceTh = contactService.listSourTh();
	    alldata = contactService.listAgencyLeads(startdate, enddate, listsour, listSourceTh);
		String aaData = UtilityClass.convertToJsonSerializeNulls(alldata);
		return aaData;
	}
	
   @PreAuthorize("isFullyAuthenticated()")
   @RequestMapping(value = { "/agencyleads/exportAgencyLeads" }, method = RequestMethod.POST)
   public ModelAndView exportAgencyLeads(@RequestParam("startdate") String startdate,
         @RequestParam("enddate") String enddate)
   {
      logger.info("Collecting All Agency Leads From DB");
	  List<AgencyLead> alldata = new ArrayList<AgencyLead>();
      CRMUser user = (CRMUser) SecurityContextHolder.getContext()
            .getAuthentication().getPrincipal();
      String source = contactService.getFirstSourceByDepartment(user
            .getDepartment());
      List<String> listsour = contactService.listNewSources();
      List<String> listSourceTh = contactService.listSourTh();
      alldata = contactService.listAgencyLeads(startdate, enddate, listsour,listSourceTh);
      return new ModelAndView("excelAgencyLeads", "dataExportAgency", alldata);
   }

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = {"/validateTransaction"}, method = RequestMethod.POST)
	@ResponseBody
	public String getTrackidmmid(@RequestParam("recordid") int recordid) throws Exception 
	{	
		logger.info("handleRequest getTrackidmmid ");		
		
		
		logger.info("id :"+ recordid );
		
		Map<String, Object> returnValues = midService.validateTransaction(recordid);
		
	
	    return UtilityClass.convertToJsonSerializeNulls(returnValues);	  
	}
		
    @PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/SetAppointmentDetails", method = RequestMethod.POST)
	@ResponseBody
	public String SetAppointmentDetails(
			@ModelAttribute("addapptdetails") IHPMemberAppt addapptdetails,
			BindingResult result, HttpServletRequest request) throws Exception {

		logger.info("handleRequest SetAppointmentDetails : ");

		return UtilityClass.convertorJson(midService.processApptDetails(addapptdetails));
	}
    
    
    @InitBinder
	public void initBinder(WebDataBinder binder) {
		SimpleDateFormat dateFormat = new SimpleDateFormat(
				"dd-MM-yyyy");
		SimpleDateFormat dateFormat1 = new SimpleDateFormat(
				"yyyy-MM-dd");
	    SimpleDateFormat dateFormat2 = new SimpleDateFormat(
	            "yyyy-MM-dd HH:mm:ss");
		dateFormat.setLenient(true);
		binder.registerCustomEditor(Date.class, "appt_date",new CustomDateEditor(
				dateFormat, true));
		binder.registerCustomEditor(Date.class, "dateOfBirth", new CustomDateEditor(
				dateFormat1, true));
	    binder.registerCustomEditor(Date.class, "REQUESTDATETIME", new CustomDateEditor(
	          dateFormat2, true));
	}
    
    @PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/phc/addPhclead", method = RequestMethod.POST)
	@ResponseBody
	public void phc(@ModelAttribute("phcform") PhcForm phcform, BindingResult result) {
    	
    	CRMUser user = 
    			(CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    		

		logger.info("Add phc : ");
			
		Date date = new Date();		
		
		Timestamp sqlLdate = new Timestamp(date.getTime());
		
		phcform.setUsername(user.getUsername());
	
		phcform.setCurrent_date(sqlLdate);					

		phcservices.addleadphc(phcform);		
	}
    
    @PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/phc/loadPhclead", method = RequestMethod.GET)
	@ResponseBody
	public String loadPhc(@ModelAttribute("phcform") PhcForm phcform, BindingResult result) {

		logger.info("phcform : ");
			
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		Map<String, Object> mapphc = new HashMap<String, Object>();
		
		mapphc.put("phcload", phcservices.loadPhc(user.getUsername()));
		
		mapphc.put("phctarget", phcservices.loadPhctarget(user.getUsername()));	
    				
		
		return UtilityClass.convertorJson(mapphc);
	}
    
    @PreAuthorize("isFullyAuthenticated()")
   	@RequestMapping(value = "/phc/addPhctarget", method = RequestMethod.POST)
   	@ResponseBody
   	public void phcTarget(@ModelAttribute("PhcTarget") PhcTarget phctarget, BindingResult result) {
       	
       	CRMUser user = 
       			(CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
       		

   		logger.info("Add phcTarget : ");
   			
   		Date date = new Date();		
   		
   		Timestamp sqlLdate = new Timestamp(date.getTime());
   	
   		phctarget.setCurrent_date(sqlLdate);					

   		phcservices.addtargetphc(phctarget);		
   	}
    
    @PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/phc/loadPhctarget", method = RequestMethod.GET)
	@ResponseBody
	public String loadPhctarget(@ModelAttribute("phcform") PhcForm phcform, BindingResult result,HttpServletRequest req) {

		logger.info("loadPhctarget : ");
			
		
		String user = req.getParameter("caller_name");
		
		return UtilityClass.convertorJson(phcservices.loadPhctarget(user));
	}
    
    AtomicInteger notificationCount = new AtomicInteger(-1); 
    @RequestMapping(value = "/updateNotification", method = RequestMethod.GET)
    @ResponseBody
    public void updateNotification() 
    {   
       SimpleDateFormat smf = new SimpleDateFormat("dd-MM-yyyy");
       Date currentDate = new Date();
       String startDate = smf.format(UtilityClass.addDaysToDate(currentDate, -0));        
       String endDate = smf.format(currentDate); 
       String count = contactService.getNotificount(startDate, endDate);
      
       //logger.debug(" updateNotification : Count - " + count);
       if(count != null && !count.isEmpty())
       {
          notificationCount.set(Integer.parseInt(count));
       }
    } 

    @PreAuthorize("isFullyAuthenticated()")
    @RequestMapping(value = "/receiveNotification", method = RequestMethod.GET)
    @ResponseBody
    public String receiveNotification(HttpServletRequest request, HttpServletResponse response) throws Exception
    {   
       if(notificationCount.get() == -1)
       {
          updateNotification();
       }
       
       Set<String> userGroups = registerServies.getUserGroupSetByUserName(registerServies.getCurrentLoggedInUserName());
       JsonArray jsonList = UtilityClass.convertStringSetToJsonArray(userGroups);                   
       JsonObject jsonObject = new JsonObject();
       jsonObject.add("userGroup", jsonList);
       final int count = notificationCount.get();
      // logger.debug(" receiveNotification" + count);
       jsonObject.addProperty("count", count);
       return jsonObject.toString(); 
    }
    
    
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/getDashboardGoogleReport", method = RequestMethod.GET)
	@ResponseBody
	public String getDashboardGoogleReport(
			@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate,
			@RequestParam("groupBy") String groupByField,
			@RequestParam("assignOrRequestedDate") String dateWiseSelection,
			@RequestParam(value = "sourcethr", required = false) String[] sourcethrough,
			@RequestParam("sourcesite") String sourcesite,
			@RequestParam("subgroupBy") String subgroupBy) {
		List<LMSReport> data = contactService.getDashboardGoogleReport(
				startdate, enddate, sourcethrough, groupByField,
				dateWiseSelection, sourcesite, subgroupBy);
		List<LMSReport> google_data = null;
		if (groupByField.equalsIgnoreCase("UTM_CAMPAIGN")
				|| groupByField.equalsIgnoreCase("UTM_GROUP")
				|| groupByField.equalsIgnoreCase("UTM_TERM")
				|| groupByField.equalsIgnoreCase("")) {
			google_data = contactService.getGoogleReport(startdate, enddate,
					sourcethrough, groupByField, dateWiseSelection, sourcesite,
					subgroupBy);
			if (data.size() > 0 && google_data.size() > 0) {
				for (LMSReport json_obj : data) {
					for (LMSReport google_obj : google_data) {
						if (google_obj.getSourceThrough() != null
								&& json_obj.getSourth() != null
								&& google_obj.getGroupBy() != null
								&& json_obj.getGroupBy() != null
								&& google_obj.getUtm_group() != null
								&& json_obj.getUtm_group() != null) {
							if (google_obj.getSourceThrough().equalsIgnoreCase(
									json_obj.getSourth())
									&& google_obj.getGroupBy()
											.equalsIgnoreCase(
													json_obj.getGroupBy())
									&& google_obj.getUtm_group()
											.equalsIgnoreCase(
													json_obj.getUtm_group())) {
								json_obj.setClicks(google_obj.getClicks());
								json_obj.setCost(google_obj.getCost());
							}

						} else if (google_obj.getSourceThrough() != null
								&& json_obj.getSourth() != null
								&& google_obj.getGroupBy() != null
								&& json_obj.getGroupBy() != null
								&& google_obj.getUtm_group() == null
								&& json_obj.getUtm_group() == null) {
							if (google_obj.getSourceThrough().equalsIgnoreCase(
									json_obj.getSourth())
									&& google_obj.getGroupBy()
											.equalsIgnoreCase(
													json_obj.getGroupBy())) {
								json_obj.setClicks(google_obj.getClicks());
								json_obj.setCost(google_obj.getCost());
							}
						} else if (google_obj.getSourceThrough() != null
								&& json_obj.getSourth() != null
								&& google_obj.getGroupBy() == null
								&& json_obj.getGroupBy() == null
								&& google_obj.getUtm_group() == null
								&& json_obj.getUtm_group() == null) {
							if (google_obj.getSourceThrough().equalsIgnoreCase(
									json_obj.getSourth())) {
								json_obj.setClicks(google_obj.getClicks());
								json_obj.setCost(google_obj.getCost());
							}
						}

					}

				}
			}
		}

		Map<String, String> LMSmap = new HashMap<String, String>();
		Map<String, String> Googlemap = new HashMap<String, String>();

		if (google_data != null) {
			if (data.size() > 0 && google_data.size() > 0) {
				for (LMSReport json_obj : data) {
					if (json_obj.getSourth() != null
							&& json_obj.getGroupBy() != null
							&& json_obj.getUtm_group() != null
							&& !(json_obj.getSourth().equals("undefined")
									|| json_obj.getGroupBy()
											.equals("undefined") || json_obj
									.getUtm_group().equals("undefined"))) {
						LMSmap.put(
								json_obj.getSourth().toLowerCase() + ":"
										+ json_obj.getGroupBy().toLowerCase()
										+ ":"
										+ json_obj.getUtm_group().toLowerCase(),
								json_obj.getSourth() + ":"
										+ json_obj.getGroupBy() + ":"
										+ json_obj.getUtm_group());
					} else if (json_obj.getSourth() != null
							&& json_obj.getGroupBy() != null
							&& !(json_obj.getSourth().equals("undefined") || json_obj
									.getGroupBy().equals("undefined"))) {
						LMSmap.put(
								json_obj.getSourth().toLowerCase() + ":"
										+ json_obj.getGroupBy().toLowerCase(),
								json_obj.getSourth() + ":"
										+ json_obj.getGroupBy());
					} else {
						logger.info("someting is missed");
					}
				}
				for (LMSReport google_obj : google_data) {
					if (google_obj.getSourceThrough() != null
							&& google_obj.getGroupBy() != null
							&& google_obj.getUtm_group() != null) {
						Googlemap.put(google_obj.getSourceThrough()
								.toLowerCase()
								+ ":"
								+ google_obj.getGroupBy().toLowerCase()
								+ ":"
								+ google_obj.getUtm_group().toLowerCase(),
								google_obj.getSourceThrough() + ":"
										+ google_obj.getGroupBy() + ":"
										+ google_obj.getUtm_group());
					} else if (google_obj.getSourceThrough() != null
							&& google_obj.getGroupBy() != null) {
						Googlemap.put(google_obj.getSourceThrough()
								.toLowerCase()
								+ ":"
								+ google_obj.getGroupBy().toLowerCase(),
								google_obj.getSourceThrough() + ":"
										+ google_obj.getGroupBy());
					} else {
						logger.info("i think something is missing");
					}
				}

			}
		}
		HashSet<String> unionKeys = new HashSet<String>(LMSmap.keySet());
		unionKeys.addAll(Googlemap.keySet());
		unionKeys.removeAll(LMSmap.keySet());
		for (String value : unionKeys) {

			if (value != null) {
				String[] parts = value.split(":");
				int coloncount = StringUtils.countMatches(value, ":");
				String st = parts[0]; // 004
				String cp = parts[1];
				String ug = null;
				if (coloncount == 2) {
					ug = parts[2];

				}
				for (LMSReport google_obj : google_data) {
					LMSReport google_uncommon_obj = new LMSReport();
					if (ug != null) {
						if (google_obj.getSourceThrough().toLowerCase()
								.equalsIgnoreCase(st)
								&& google_obj.getGroupBy().toLowerCase()
										.equalsIgnoreCase(cp)
								&& google_obj.getUtm_group().toLowerCase()
										.equalsIgnoreCase(ug)) {
							google_uncommon_obj.setSourth(google_obj
									.getSourceThrough());
							google_uncommon_obj.setGroupBy(google_obj
									.getGroupBy());
							google_uncommon_obj.setGroupBy(google_obj
									.getUtm_group());
							google_uncommon_obj.setClicks(google_obj
									.getClicks());
							google_uncommon_obj.setCost(google_obj.getCost());
							google_uncommon_obj.setBlank(new BigDecimal(0));
							google_uncommon_obj.setInvalid(new BigDecimal(0));
							google_uncommon_obj.setValid(new BigDecimal(0));
							google_uncommon_obj.setTotal(new BigDecimal(0));
							google_uncommon_obj
									.setConversion(new BigDecimal(0));
							data.add(google_uncommon_obj);
						}
					} else {
						if (google_obj.getSourceThrough().toLowerCase()
								.equalsIgnoreCase(st)
								&& google_obj.getGroupBy().toLowerCase()
										.equalsIgnoreCase(cp)) {
							google_uncommon_obj.setSourth(google_obj
									.getSourceThrough());
							google_uncommon_obj.setGroupBy(google_obj
									.getGroupBy());
							google_uncommon_obj.setClicks(google_obj
									.getClicks());
							google_uncommon_obj.setCost(google_obj.getCost());
							google_uncommon_obj.setBlank(new BigDecimal(0));
							google_uncommon_obj.setInvalid(new BigDecimal(0));
							google_uncommon_obj.setValid(new BigDecimal(0));
							google_uncommon_obj.setTotal(new BigDecimal(0));
							google_uncommon_obj
									.setConversion(new BigDecimal(0));
							data.add(google_uncommon_obj);
						}
					}

				}
			}
		}

		if (data.size() > 0) {
			BigDecimal blank_count = new BigDecimal(0);
			BigDecimal invalid_count = new BigDecimal(0);
			BigDecimal valid_count = new BigDecimal(0);
			BigDecimal total_count = new BigDecimal(0);
			BigDecimal Sale_count = new BigDecimal(0);
			BigDecimal clicks_count = new BigDecimal(0);
			BigDecimal cost_count = new BigDecimal(0);
			LMSReport newData = new LMSReport();
			for (LMSReport json_obj : data) {
				blank_count = blank_count.add(json_obj.getBlank());
				invalid_count = invalid_count.add(json_obj.getInvalid());
				valid_count = valid_count.add(json_obj.getValid());
				total_count = total_count.add(json_obj.getTotal());
				Sale_count = Sale_count.add(json_obj.getConversion());
				if (json_obj.getClicks() != null) {
					clicks_count = clicks_count.add(json_obj.getClicks());
				}
				if (json_obj.getCost() != null) {
					cost_count = cost_count.add(json_obj.getCost());
				}

			}
			BigDecimal blank_per = new BigDecimal(0);
			BigDecimal Invalid_Per = new BigDecimal(0);
			BigDecimal Valid_Per = new BigDecimal(0);
			BigDecimal SaleDone_Per = new BigDecimal(0);
			if (total_count != null && total_count != new BigDecimal(0)) {
				blank_per = (blank_count.divide(total_count, 4,
						RoundingMode.HALF_UP)).multiply(new BigDecimal(100));
				Invalid_Per = (invalid_count.divide(total_count, 4,
						RoundingMode.HALF_UP)).multiply(new BigDecimal(100));
				Valid_Per = (valid_count.divide(total_count, 4,
						RoundingMode.HALF_UP)).multiply(new BigDecimal(100));
			}

			if (!valid_count.equals(new BigDecimal(0))) {
				SaleDone_Per = (Sale_count.divide(valid_count, 4,
						RoundingMode.HALF_UP)).multiply(new BigDecimal(100));
			}
			newData.setBlank(blank_count);
			newData.setInvalid(invalid_count);
			newData.setValid(valid_count);
			newData.setTotal(total_count);
			newData.setBlank_Percent(blank_per);
			newData.setValid_Percent(Valid_Per);
			newData.setInvalid_Percent(Invalid_Per);
			newData.setConversion(Sale_count);
			newData.setSaleDone_Percent(SaleDone_Per);
			newData.setClicks(clicks_count);
			newData.setCost(cost_count);
			newData.setSourth("Z-Total");
			data.add(newData);
		}
		return UtilityClass.convertorJson(data);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/exportGoogleDashboardReport" }, method = RequestMethod.GET)
	public ModelAndView exportGoogleDashboardReport(
				@RequestParam("startdate") String startdate,
				@RequestParam("enddate") String enddate,
				@RequestParam("groupBy") String groupByField,
				@RequestParam("assignOrRequestedDate") String dateWiseSelection,
				@RequestParam(value = "sourcethr", required = false) String[] sourcethrough,
				@RequestParam("sourcesite") String sourcesite,
				@RequestParam("subgroupBy") String subgroupBy) {
			List<LMSReport> data = contactService.getDashboardGoogleReport(
					startdate, enddate, sourcethrough, groupByField,
					dateWiseSelection, sourcesite, subgroupBy);
			List<LMSReport> google_data = null;
			if (groupByField.equalsIgnoreCase("UTM_CAMPAIGN")
					|| groupByField.equalsIgnoreCase("UTM_GROUP")
					|| groupByField.equalsIgnoreCase("UTM_TERM")
					|| groupByField.equalsIgnoreCase("")) {
				google_data = contactService.getGoogleReport(startdate, enddate,
						sourcethrough, groupByField, dateWiseSelection, sourcesite,
						subgroupBy);
				if (data.size() > 0 && google_data.size() > 0) {
					for (LMSReport json_obj : data) {
						for (LMSReport google_obj : google_data) {
							if (google_obj.getSourceThrough() != null
									&& json_obj.getSourth() != null
									&& google_obj.getGroupBy() != null
									&& json_obj.getGroupBy() != null
									&& google_obj.getUtm_group() != null
									&& json_obj.getUtm_group() != null) {
								if (google_obj.getSourceThrough().equalsIgnoreCase(
										json_obj.getSourth())
										&& google_obj.getGroupBy()
												.equalsIgnoreCase(
														json_obj.getGroupBy())
										&& google_obj.getUtm_group()
												.equalsIgnoreCase(
														json_obj.getUtm_group())) {
									json_obj.setClicks(google_obj.getClicks());
									json_obj.setCost(google_obj.getCost());
								}

							} else if (google_obj.getSourceThrough() != null
									&& json_obj.getSourth() != null
									&& google_obj.getGroupBy() != null
									&& json_obj.getGroupBy() != null
									&& google_obj.getUtm_group() == null
									&& json_obj.getUtm_group() == null) {
								if (google_obj.getSourceThrough().equalsIgnoreCase(
										json_obj.getSourth())
										&& google_obj.getGroupBy()
												.equalsIgnoreCase(
														json_obj.getGroupBy())) {
									json_obj.setClicks(google_obj.getClicks());
									json_obj.setCost(google_obj.getCost());
								}
							} else if (google_obj.getSourceThrough() != null
									&& json_obj.getSourth() != null
									&& google_obj.getGroupBy() == null
									&& json_obj.getGroupBy() == null
									&& google_obj.getUtm_group() == null
									&& json_obj.getUtm_group() == null) {
								if (google_obj.getSourceThrough().equalsIgnoreCase(
										json_obj.getSourth())) {
									json_obj.setClicks(google_obj.getClicks());
									json_obj.setCost(google_obj.getCost());
								}
							}

						}

					}
				}
			}

			Map<String, String> LMSmap = new HashMap<String, String>();
			Map<String, String> Googlemap = new HashMap<String, String>();

			if (google_data != null) {
				if (data.size() > 0 && google_data.size() > 0) {
					for (LMSReport json_obj : data) {
						if (json_obj.getSourth() != null
								&& json_obj.getGroupBy() != null
								&& json_obj.getUtm_group() != null
								&& !(json_obj.getSourth().equals("undefined")
										|| json_obj.getGroupBy()
												.equals("undefined") || json_obj
										.getUtm_group().equals("undefined"))) {
							LMSmap.put(
									json_obj.getSourth().toLowerCase() + ":"
											+ json_obj.getGroupBy().toLowerCase()
											+ ":"
											+ json_obj.getUtm_group().toLowerCase(),
									json_obj.getSourth() + ":"
											+ json_obj.getGroupBy() + ":"
											+ json_obj.getUtm_group());
						} else if (json_obj.getSourth() != null
								&& json_obj.getGroupBy() != null
								&& !(json_obj.getSourth().equals("undefined") || json_obj
										.getGroupBy().equals("undefined"))) {
							LMSmap.put(
									json_obj.getSourth().toLowerCase() + ":"
											+ json_obj.getGroupBy().toLowerCase(),
									json_obj.getSourth() + ":"
											+ json_obj.getGroupBy());
						} else {
							logger.info("someting is missed");
						}
					}
					for (LMSReport google_obj : google_data) {
						if (google_obj.getSourceThrough() != null
								&& google_obj.getGroupBy() != null
								&& google_obj.getUtm_group() != null) {
							Googlemap.put(google_obj.getSourceThrough()
									.toLowerCase()
									+ ":"
									+ google_obj.getGroupBy().toLowerCase()
									+ ":"
									+ google_obj.getUtm_group().toLowerCase(),
									google_obj.getSourceThrough() + ":"
											+ google_obj.getGroupBy() + ":"
											+ google_obj.getUtm_group());
						} else if (google_obj.getSourceThrough() != null
								&& google_obj.getGroupBy() != null) {
							Googlemap.put(google_obj.getSourceThrough()
									.toLowerCase()
									+ ":"
									+ google_obj.getGroupBy().toLowerCase(),
									google_obj.getSourceThrough() + ":"
											+ google_obj.getGroupBy());
						} else {
							logger.info("i think something is missing");
						}
					}

				}
			}
			HashSet<String> unionKeys = new HashSet<String>(LMSmap.keySet());
			unionKeys.addAll(Googlemap.keySet());
			unionKeys.removeAll(LMSmap.keySet());
			for (String value : unionKeys) {

				if (value != null) {
					String[] parts = value.split(":");
					int coloncount = StringUtils.countMatches(value, ":");
					String st = parts[0]; // 004
					String cp = parts[1];
					String ug = null;
					if (coloncount == 2) {
						ug = parts[2];

					}
					for (LMSReport google_obj : google_data) {
						LMSReport google_uncommon_obj = new LMSReport();
						if (ug != null) {
							if (google_obj.getSourceThrough().toLowerCase()
									.equalsIgnoreCase(st)
									&& google_obj.getGroupBy().toLowerCase()
											.equalsIgnoreCase(cp)
									&& google_obj.getUtm_group().toLowerCase()
											.equalsIgnoreCase(ug)) {
								google_uncommon_obj.setSourth(google_obj
										.getSourceThrough());
								google_uncommon_obj.setGroupBy(google_obj
										.getGroupBy());
								google_uncommon_obj.setGroupBy(google_obj
										.getUtm_group());
								google_uncommon_obj.setClicks(google_obj
										.getClicks());
								google_uncommon_obj.setCost(google_obj.getCost());
								google_uncommon_obj.setBlank(new BigDecimal(0));
								google_uncommon_obj.setInvalid(new BigDecimal(0));
								google_uncommon_obj.setValid(new BigDecimal(0));
								google_uncommon_obj.setTotal(new BigDecimal(0));
								google_uncommon_obj
										.setConversion(new BigDecimal(0));
								data.add(google_uncommon_obj);
							}
						} else {
							if (google_obj.getSourceThrough().toLowerCase()
									.equalsIgnoreCase(st)
									&& google_obj.getGroupBy().toLowerCase()
											.equalsIgnoreCase(cp)) {
								google_uncommon_obj.setSourth(google_obj
										.getSourceThrough());
								google_uncommon_obj.setGroupBy(google_obj
										.getGroupBy());
								google_uncommon_obj.setClicks(google_obj
										.getClicks());
								google_uncommon_obj.setCost(google_obj.getCost());
								google_uncommon_obj.setBlank(new BigDecimal(0));
								google_uncommon_obj.setInvalid(new BigDecimal(0));
								google_uncommon_obj.setValid(new BigDecimal(0));
								google_uncommon_obj.setTotal(new BigDecimal(0));
								google_uncommon_obj
										.setConversion(new BigDecimal(0));
								data.add(google_uncommon_obj);
							}
						}

					}
				}
			}

			if (data.size() > 0) {
				BigDecimal blank_count = new BigDecimal(0);
				BigDecimal invalid_count = new BigDecimal(0);
				BigDecimal valid_count = new BigDecimal(0);
				BigDecimal total_count = new BigDecimal(0);
				BigDecimal Sale_count = new BigDecimal(0);
				BigDecimal clicks_count = new BigDecimal(0);
				BigDecimal cost_count = new BigDecimal(0);
				LMSReport newData = new LMSReport();
				for (LMSReport json_obj : data) {
					blank_count = blank_count.add(json_obj.getBlank());
					invalid_count = invalid_count.add(json_obj.getInvalid());
					valid_count = valid_count.add(json_obj.getValid());
					total_count = total_count.add(json_obj.getTotal());
					Sale_count = Sale_count.add(json_obj.getConversion());
					if (json_obj.getClicks() != null) {
						clicks_count = clicks_count.add(json_obj.getClicks());
					}
					if (json_obj.getCost() != null) {
						cost_count = cost_count.add(json_obj.getCost());
					}

				}
				BigDecimal blank_per = new BigDecimal(0);
				BigDecimal Invalid_Per = new BigDecimal(0);
				BigDecimal Valid_Per = new BigDecimal(0);
				BigDecimal SaleDone_Per = new BigDecimal(0);
				if (total_count != null && total_count != new BigDecimal(0)) {
					blank_per = (blank_count.divide(total_count, 4,
							RoundingMode.HALF_UP)).multiply(new BigDecimal(100));
					Invalid_Per = (invalid_count.divide(total_count, 4,
							RoundingMode.HALF_UP)).multiply(new BigDecimal(100));
					Valid_Per = (valid_count.divide(total_count, 4,
							RoundingMode.HALF_UP)).multiply(new BigDecimal(100));
				}

				if (!valid_count.equals(new BigDecimal(0))) {
					SaleDone_Per = (Sale_count.divide(valid_count, 4,
							RoundingMode.HALF_UP)).multiply(new BigDecimal(100));
				}
				newData.setBlank(blank_count);
				newData.setInvalid(invalid_count);
				newData.setValid(valid_count);
				newData.setTotal(total_count);
				newData.setBlank_Percent(blank_per);
				newData.setValid_Percent(Valid_Per);
				newData.setInvalid_Percent(Invalid_Per);
				newData.setConversion(Sale_count);
				newData.setSaleDone_Percent(SaleDone_Per);
				newData.setClicks(clicks_count);
				newData.setCost(cost_count);
				newData.setSourth("Z-Total");
				data.add(newData);
			}
			return new ModelAndView("exportGoogleDashboardReport", "DashboardDataExport", data);
	}
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/receiveReminder", method = RequestMethod.GET)
	@ResponseBody
	public String receiveReminder(HttpServletRequest request, HttpServletResponse response) throws Exception {
		SimpleDateFormat smf = new SimpleDateFormat("dd-MM-yyyy hh:mm:ss aa");
		SimpleDateFormat smf2 = new SimpleDateFormat("dd-MM-yyyy");
		Date currentDate = new Date();
		String startDate1 = smf2.format(new Date()).toString();
		String endDate1 = smf.format(UtilityClass.addHrsToDay(currentDate, +1));
		//logger.info("Reminder count start date time  :"+ startDate1 +" End time "+endDate1 );
		String count = contactService.getReminder(startDate1, endDate1);
		//logger.info("Reminder count :"+ count );
		return count;
		
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/receiveReminderData", method = RequestMethod.GET)
	@ResponseBody
	public String receiveReminderData(HttpServletRequest request, HttpServletResponse response) throws Exception {
		SimpleDateFormat smf = new SimpleDateFormat("dd-MM-yyyy hh:mm:ss aa");
		SimpleDateFormat smf2 = new SimpleDateFormat("dd-MM-yyyy");
		Date currentDate = new Date();
		String startDate1 = smf2.format(new Date()).toString();
		String endDate1 = smf.format(UtilityClass.addHrsToDay(currentDate, +1));
		List<AllLead> dsrReportData = new ArrayList<AllLead>();
		//logger.info("Reminder data start date time  :"+ startDate1 +" End time "+endDate1 );
		dsrReportData = contactService.getReminderData(startDate1, endDate1);
		String aaData = UtilityClass.convertorJson(dsrReportData);
		//logger.info("Reminder data :"+ aaData );
		return aaData;
	}
}