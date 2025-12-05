package com.indus.source.controller;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.security.Principal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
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
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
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
import com.indus.security.CRMUser;
import com.indus.source.service.MasterService;
import com.indus.source.service.Phcservices;
import com.indus.source.service.SourceService;
import com.indus.user.model.User;
import com.indus.user.service.RegisterServies;
@Controller
public class PhcController {
	static final Logger logger = Logger.getLogger("PhcController.class");
	@Autowired
	private Phcservices phcservices;
	@Autowired
	private MasterService masterService;
	@Autowired
	private RegisterServies registerServies;
	@Autowired
	private SourceService contactService;
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/phc/showphcleads", "phc/LeadFeedback",
			"/phc/feedbackform", "/phc/updateactivityform", "/phc/register",
			"/phc/activity", "/phc/PhcActivityMaster","/phc/PhcFollowUpDataReports","/phc/UserInfo","/phc/phcReports" }, method = RequestMethod.GET)
	public String pageUrlForm(Model model,
			@RequestParam(value = "Id", required = false) Integer Id,
			@RequestParam(value = "PhcDetails", required = false) String UserInfo,
			@RequestParam(value = "LeadDetails", required = false) String LeadInfo,
			HttpServletRequest request) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String fistNameOfUser = user.getFirstName();
		String loginUserName = user.getUsername();
        List<String> phcgrouplocationsMaster = phcservices.phcgrouplocationsMaster();
		List<PhcFollowupsMaster> getFollowupStatus = phcservices.listFollowupStatus();
		List<String> phcactivitymaster = phcservices.phcactivitymaster();
		String path = request.getServletPath();
		if (path.contains("/phc/feedbackform")) {
			RegistrationPhc getmodeldata = phcservices.listFeedbacksForRecordID(Id);
			model.addAttribute("firstName", getmodeldata.getFirst_name());
			model.addAttribute("lastName", getmodeldata.getLast_name());
			model.addAttribute("mobno", getmodeldata.getMobile());
			model.addAttribute("email", getmodeldata.getEmail());
			model.addAttribute("phcId", getmodeldata.getPhcid());
			model.addAttribute("groupLocation",getmodeldata.getGroup_location());
			model.addAttribute("phcgroupmaster", phcgrouplocationsMaster);
			model.addAttribute("phcRecordId", getmodeldata.getRecord_id());
			model.addAttribute("empId", getmodeldata.getEmployeeId());
			Gson gson = new GsonBuilder()
					.setExclusionStrategies(new ExclusionStrategy() {
						@Override
						public boolean shouldSkipField(FieldAttributes f) {
							if (f.getName().equalsIgnoreCase("registrationPhc")) {
								return true;
							} else {
								return false;
							}
						}
						@Override
						public boolean shouldSkipClass(Class<?> clazz) {
							return false;
						}
					}).serializeNulls().create();
			String aaData = gson.toJson(getmodeldata.getRegister_Feedbacks());
			model.addAttribute("loginuser", fistNameOfUser);
			model.addAttribute("getmodeldata", aaData);
			model.addAttribute("getphcdata", getmodeldata);
			model.addAttribute("getfollowupstatus", getFollowupStatus);
			model.addAttribute("phcactivitymaster", phcactivitymaster);
			String nameofbusiness = null;
			String panno = null;
			String location = null;
			String packages = null;
			String idproof = null;
			String closerremark = null;
			String phcdata[] = phcservices.checkLeadphcStatus(Id);
			if (phcdata != null) {
				nameofbusiness = phcdata[0] != null ? phcdata[0].toLowerCase()
						: "";
				panno = phcdata[1] != null ? phcdata[1].toLowerCase()
						: "";
				location = phcdata[2] != null ? phcdata[2].toLowerCase()
						: "";
				packages = phcdata[3] != null ? phcdata[3].toLowerCase()
						: "";
				idproof = phcdata[4] != null ? phcdata[4].toLowerCase()
						: "";
				closerremark = phcdata[5] != null ? phcdata[5].toLowerCase()
						: "";
			}
			model.addAttribute("namofbusiness", nameofbusiness);
			model.addAttribute("panno", panno.toUpperCase());
			model.addAttribute("location", location);
			model.addAttribute("packages", packages.toUpperCase());
			model.addAttribute("idprooff", idproof);
			model.addAttribute("closerremark", closerremark);
			return "phc/feedbackform";
		}
		if (path.contains("/phc/updateactivityform")) {
			model.addAttribute("record_id", Id);
			Activity getmodeldata = phcservices.listUpdateFeedbacksForRecordID(Id);
			model.addAttribute("activityName", getmodeldata.getActivity_name());
			SimpleDateFormat datevalue = new SimpleDateFormat("yyyy-MM-dd");
			String activitydate = datevalue.format(getmodeldata.getActivity_date());
			SimpleDateFormat timevalue = new SimpleDateFormat("HH:mm");
			String activitytime = timevalue.format(getmodeldata.getActivity_date());
			model.addAttribute("activityDate", activitydate);
			model.addAttribute("activityTime", activitytime);
			model.addAttribute("location", getmodeldata.getLocation());
			model.addAttribute("groupLocation",getmodeldata.getGroup_location());
			model.addAttribute("city", getmodeldata.getCityname());
			model.addAttribute("guestcount", getmodeldata.getGuestscount());
			model.addAttribute("activitytype", getmodeldata.getActivitytype());
			model.addAttribute("phcgroupmaster", phcgrouplocationsMaster);
			List<String> cityList = contactService.cityLisy();
			model.addAttribute("CityList", cityList);
			model.addAttribute("phcactivitymaster", phcactivitymaster);
			model.addAttribute("loginuser", fistNameOfUser);
			return "phc/updateactivityform";
		} else if (path.contains("/phc/register")) {
			List<User> userlist = registerServies.listUser();
            model.addAttribute("userlist", userlist);
            model.addAttribute("loginuser", fistNameOfUser);
            List<String> cityList = contactService.cityLisy();
			model.addAttribute("CityList", cityList);
			model.addAttribute("phcgroupmaster", phcgrouplocationsMaster);
			model.addAttribute("phcactivitymaster", phcactivitymaster);
			return "/phc/register";
		} else if (path.contains("/phc/activity")) {
			List<User> userlist = registerServies.listUser();
            model.addAttribute("userlist", userlist);
            model.addAttribute("loginuser", fistNameOfUser);
            List<String> cityList = contactService.cityLisy();
			model.addAttribute("CityList", cityList);
			model.addAttribute("phcgroupmaster", phcgrouplocationsMaster);
			CRMUser userInfo = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			 String location = phcservices.groupLocationName(userInfo.getUsername());
			model.addAttribute("phcactivitymaster", phcactivitymaster);
			model.addAttribute("location", location);
            return "/phc/activity";
		}
		else if (path.contains("/phc/PhcActivityMaster")) {
			return "/phc/PhcActivityMaster";
		}
		else if (path.contains("phc/PhcFollowUpDataReports")) {
			return "/phc/PhcFollowUpDataReports";
		}
		else if (path.contains("/phc/LeadFeedback")) {
			if (Id != null) {
				String feedbackList = phcservices.listFeedbacksofLead(Id);
				model.addAttribute("feedbackList", feedbackList);
				List<PhcLead> UserDeatail = phcservices.PhcUserDetails(Id);
				for (PhcLead phcLead : UserDeatail)  {
					model.addAttribute("lead_name", phcLead.getLead_name());
					model.addAttribute("mobile", phcLead.getMobile());
					model.addAttribute("email", phcLead.getEmail());
				}
			}
			model.addAttribute("loginuser", loginUserName);
			model.addAttribute("LeadId", Id);
			List<String> listihpProductmaster = phcservices.listIHPProductMaster();
			model.addAttribute("listihpProduct", listihpProductmaster);
			model.addAttribute("phcactivitymaster", phcactivitymaster);
			model.addAttribute("getfollowupstatus", getFollowupStatus);
			return "/phc/LeadFeedback";
		} else if (path.contains("/phc/showphcleads")) {
			List<String> cityList = contactService.cityLisy();
			model.addAttribute("loginuser", loginUserName);
			model.addAttribute("CityList", cityList);
			List<String> listPhcSalesMaster = phcservices.listPhcSalesTypeMaster();
			model.addAttribute("listphcsalesmaster", listPhcSalesMaster);
			model.addAttribute("phcactivitymaster", phcactivitymaster);
			model.addAttribute("phcgroupmaster", phcgrouplocationsMaster);
			model.addAttribute("getfollowupstatus", getFollowupStatus);
			List<Object> activatedphcs = phcservices.getAllactivatedPHC();
			model.addAttribute("listofphcusers", activatedphcs);
			return "/phc/LeadsofPHC";
		} else if (path.contains("/phc/UserInfo")) {
			 JSONObject UserDetails = new JSONObject();
			 if (LeadInfo != null) {
				 String[] result = LeadInfo.split("\\|");
				 String leadName = result[0];
				 String mobile = result[1];
				 PhcLead getPHCLeadsData = phcservices.listPhcLeadData(leadName, mobile);
				 try {
					 UserDetails.put("record_id", getPHCLeadsData.getRecord_id());
					 UserDetails.put("lead_name", getPHCLeadsData.getLead_name());
					 UserDetails.put("mobile", getPHCLeadsData.getMobile());
					 UserDetails.put("email", getPHCLeadsData.getEmail());
					 UserDetails.put("groupLocation", getPHCLeadsData.getGroupLocation());
					 UserDetails.put("activityId", getPHCLeadsData.getActivityId());
					 UserDetails.put("cityName", getPHCLeadsData.getCityName());
					 UserDetails.put("country", getPHCLeadsData.getCountry());
					 UserDetails.put("currentleadstatus", getPHCLeadsData.getCurrentleadstatus());
					 UserDetails.put("saletype", getPHCLeadsData.getSaletype());
					 UserDetails.put("packageamount", getPHCLeadsData.getPackageamount());
					 UserDetails.put("organiserphc", getPHCLeadsData.getOrganiserphc());
					 UserDetails.put("packagetaken", getPHCLeadsData.getPackagetaken());
					 UserDetails.put("nooffolowups", getPHCLeadsData.getNooffolowups());
					 UserDetails.put("creationDate", getPHCLeadsData.getCreationDate());
					 UserDetails.put("createdBy", getPHCLeadsData.getCreatedBy());
					 UserDetails.put("updatedBy", getPHCLeadsData.getUpdatedBy());
					 UserDetails.put("member_id", getPHCLeadsData.getMember_id());
					} catch (JSONException e) {
						e.printStackTrace();
					}
					String resultData =  "["+UserDetails+"]";
				    model.addAttribute("getmodeldata",resultData);
					return "phc/UserInfo"; 
			 } else if (UserInfo != null){
				 String[] result = UserInfo.split("\\|");
				 String fname = result[0];
				 String lname = result[1];
				 String phno = result[2];
				 RegistrationPhc getUserdata = phcservices.listUserData(fname, lname, phno); 
				 try {
					UserDetails.put("record_id", getUserdata.getRecord_id());
					UserDetails.put("first_name", getUserdata.getFirst_name());
					UserDetails.put("last_name", getUserdata.getLast_name());
					UserDetails.put("mobile", getUserdata.getMobile());
					UserDetails.put("email", getUserdata.getEmail());
					UserDetails.put("city", getUserdata.getCity());
					UserDetails.put("state", getUserdata.getState());
					UserDetails.put("occupation", getUserdata.getOccupation());
					UserDetails.put("activityid", getUserdata.getActivityid());
					UserDetails.put("group_location", getUserdata.getGroup_location());
					UserDetails.put("status", getUserdata.getStatus());
					UserDetails.put("creationDate", getUserdata.getCreationDate());
					UserDetails.put("createdby", getUserdata.getCreatedby()); 
					UserDetails.put("updatedBy", getUserdata.getUpdatedBy()); 
					UserDetails.put("EmployeeId", getUserdata.getEmployeeId());
				} catch (JSONException e) {
					e.printStackTrace();
				}
				String resultData =  "["+UserDetails+"]";
			    model.addAttribute("getmodeldata",resultData);
				return "phc/UserInfo"; 
			 }
		}else if(path.contains("/phc/phcReports")){
			List<String> phcName = phcservices.listPhcName(); 
			   model.addAttribute("names",phcName);
			return "phc/phcReports";
		}
		return "";
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/phc/addphc", method = RequestMethod.POST)
	@ResponseBody
	public String addPhc(@ModelAttribute("addphc") RegistrationPhc addphc,HttpServletRequest request) {
		logger.info("addPhc  : ");
		JSONObject status = new JSONObject();
        Principal principal = request.getUserPrincipal();
        String userName = principal.getName();
        Integer empId = phcservices.getEmployeeId(userName);
        if (phcservices.addPhc(addphc, userName, empId)) {
			try {
				status.put("result", "sucess");
			} catch (JSONException e) {
				e.printStackTrace();
			}
			return status.toString();
		} else {
			try {
				status.put("result", "failure");
			} catch (JSONException e) {
				e.printStackTrace();
			}
			return status.toString();
		}
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/phc/getPhcRegisterList", method = RequestMethod.GET)
	@ResponseBody
	public String getListPhcRegister(
			@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate,
			@RequestParam(value = "phcstatus", required = false) String status,
			HttpServletRequest request) {
		logger.info("getMswipeTransactionReport  : " + startdate + enddate);
        Principal principal = request.getUserPrincipal();
        String userName = principal.getName();
        logger.info("ss" + userName + "" + startdate + enddate + status);
        List<RegistrationPhc> obj = null;
        String statusvalue = null;
		if(status.contains("activated")){
		 statusvalue= "activated";
		}else{
		statusvalue= "pending";
		}
		obj = phcservices.viewregisterPhc(startdate, enddate, statusvalue, userName);
        logger.info("getMswipeTransactionReport Data  : " + obj);
        Gson gson = new GsonBuilder().setExclusionStrategies(
				new ExclusionStrategy() {
					@Override
					public boolean shouldSkipField(FieldAttributes f) {
						if (f.getName().equalsIgnoreCase("register_Feedbacks")) {
							return true;
						} else {
							return false;
						}
					}
					@Override
					public boolean shouldSkipClass(Class<?> clazz) {
						return false;
					}
				}).create();
		String aaData = gson.toJson(obj);
		return aaData;
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "**/exportPreRegistrationProcess" }, method = RequestMethod.GET)
	public ModelAndView exportPreRegistrationProcess(
			@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate,
			@RequestParam(value = "phcstatus") String status,
			HttpServletRequest request) {
		Principal principal = request.getUserPrincipal();
		String userName = principal.getName();
		logger.info("ss" + userName + "" + startdate + enddate + status);
		List<RegistrationPhc> finalData = null;
		status = "activated".equalsIgnoreCase(status) ? "activated" : "pending";
		finalData = phcservices.viewregisterPhc(startdate, enddate, status,userName);
		logger.info("getMswipeTransactionReport Data  : " + finalData);
		return new ModelAndView("exportPreRegistrationProcess","dataExportPreRegistr", finalData);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/phc/checkActivityStatus", method = RequestMethod.GET)
	@ResponseBody
	public String checkActivityStatus(
			@RequestParam(value = "activityid", required = false) String activityid,
			HttpServletRequest request) {
		logger.info("checkActivityStatus  : ");
		@SuppressWarnings("unchecked")
		List<Integer> countValue = phcservices.checkActivityStatus(activityid);
		String count = "" + countValue.get(0);
		JSONObject status = new JSONObject();
		if (count.equalsIgnoreCase("0")) {
			try {
				status.put("result", "sucess");
			} catch (JSONException e) {
				e.printStackTrace();
			}
			return status.toString();
		} else {
			try {
				status.put("result", "failure");
			} catch (JSONException e) {
				e.printStackTrace();
			}
			return status.toString();
		}
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/phc/updatephcfeedback", method = RequestMethod.POST)
	@ResponseBody
	public void updatePhcFeedback(
			@ModelAttribute("updatephc") Phc_Register_Feedback updatephc,
			@RequestParam("id") Integer id,
			@RequestParam(value = "nameofbusiness", required = false) String nameofbusiness,
			@RequestParam(value = "panno", required = false) String panno,
			@RequestParam(value = "location", required = false) String location,
			@RequestParam(value = "packages", required = false) String packages,
			@RequestParam(value = "idproof", required = false) String idproof,
			@RequestParam(value = "first_name", required = false) String first_name,
			@RequestParam(value = "last_name", required = false) String last_name,
			@RequestParam(value = "mobile", required = false) String mobile,
			@RequestParam(value = "email", required = false) String email,
			@RequestParam(value = "group_location", required = false) String group_location, HttpServletRequest request) {
		logger.info("updatephcfeedback  : ");
		Principal principal = request.getUserPrincipal();
		String userName = principal.getName();
		String phcId = "P" + id;
		String[] arr = { nameofbusiness, panno, location, packages, idproof,first_name, last_name, mobile, email, group_location, phcId };
			  Integer PhcMailCount = phcservices.getPhcStatusCount(id);
			  String fname =  first_name.substring(0, 1).toUpperCase() + first_name.substring(1);
		      String subMailType = fname.trim(); 
		      if(PhcMailCount == 0 && "activated".equalsIgnoreCase(updatephc.getLead_status()))  
		      {
		    	 Boolean mail =UtilityClass.callToSendEmail("PHC",phcId,email,"www.indushealthplus.com","PHC_ID_CREATION_MAIL",subMailType); 
		      if(mail)
		         {
		         logger.info("PhcId Creation Mail sent successfully for " + email ); 
		         } else { 
		        	 logger.info("PhcId Creation Mail not sent successfully for " + email );
		        	 } 
		      }
		logger.info("updatephcfeedback  : " + id);
        phcservices.updatePhcFeedback(updatephc, id, userName, arr);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/phc/getActivityList", method = RequestMethod.GET)
	@ResponseBody
	public String getActivityList(@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate,
			@RequestParam(value = "phcstatus", required = false) String status) {
		logger.info("getActivityList  : " + startdate + enddate);
       List<Activity> obj = null;
       obj = phcservices.viewActivityList(startdate, enddate);
       logger.info("getActivityList Data  : " + obj);
       Gson gson = new GsonBuilder().setExclusionStrategies(
	 			new ExclusionStrategy() {
					@Override
					public boolean shouldSkipField(FieldAttributes f) {
						if (f.getName().equalsIgnoreCase("registrationPhc")) {
							return true;
						} else {
							return false;
						}
					}
					@Override
					public boolean shouldSkipClass(Class<?> clazz) {
						return false;
					}
				}).create();
		String aaData = gson.toJson(obj);
		return aaData;
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "**/exportActivityReport" }, method = RequestMethod.POST)
	@ResponseBody
	public ModelAndView exportActivityReport(
			@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate,
			@RequestParam(value = "phcstatus", required = false) String status) {
		logger.info("getActivityList  : " + startdate + enddate);
		List<Activity> obj = null;
		obj = phcservices.viewActivityList(startdate, enddate);
		logger.info("getActivityList Data  : " + obj);
		return new ModelAndView("exportActivityReport", "dataExportActivity",
				obj);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/phc/addphcactivity", method = RequestMethod.POST)
	@ResponseBody
	public void addPhcActivity(@ModelAttribute Activity addactivity,
			HttpServletRequest request) {
	   logger.info("addphcactivity  : ");
       Principal principal = request.getUserPrincipal();
       String userName = principal.getName();
       CRMUser userInfo = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		 String location = phcservices.groupLocationName(userInfo.getUsername());
        phcservices.addPhcActivity(addactivity,userName,location);
	}
	@PreAuthorize("isFullyAuthenticated()")
    @RequestMapping("phc/getPHCGroupLocationListData")
    @ResponseBody
    public String getPHCGroupLocationListData(HttpServletRequest request) {
		Principal principal = request.getUserPrincipal();
	       String userName = principal.getName();
	       String location = phcservices.groupLocationName(userName);
       return UtilityClass.convertorJson(location);
    } 
	@SuppressWarnings("unchecked")
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/phc/activitytype", method = RequestMethod.GET)
	@ResponseBody
	public String viewActivityType(
			@ModelAttribute Activity addactivity,
			HttpServletRequest request,
			@RequestParam(value = "activitytype", required = false) String activitytype) {
		logger.info("addphcactivity  : ");
        CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String loginUserName = user.getUsername();
        List<Activity> obj = null;
		obj = phcservices.getActivityByType(activitytype, loginUserName);
		return UtilityClass.convertorJson(obj);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/phc/getphcleads.htm", method = RequestMethod.GET)
	@ResponseBody
	public String getOfflineLeads(@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate,
			@RequestParam("status") String status, HttpServletRequest request) {
        String userName = "";
		Principal principal = request.getUserPrincipal();
		logger.info("Principal : " + principal);
		if (principal != null) {
			userName = principal.getName();
		}
		logger.info("userName : " + userName);
		logger.info("UserName : " + userName + ", Ip Address : " + request.getRemoteAddr());
		status = "PROCESSING".equalsIgnoreCase(status) ? "PROCESSING" : "PENDING";
		List<PhcLead> listPHCLeads = phcservices.fetchPHCleads(startdate,enddate, status, userName);
		if(status =="PROCESSING"){
			for (PhcLead phcLead : listPHCLeads)  {
				 java.util.Date date2 =null;
				 List<PhcLead> DataOfMemberID = phcservices.GetphcRecipetDateReciptNo(phcLead.getMember_id());
				 for(PhcLead obj:DataOfMemberID ){
					 if(phcLead.getMember_id()!=null){
					 phcLead.setReceiptDate(obj.getReceiptDate());
					 phcLead.setReceiptNo(obj.getReceiptNo());
					 phcLead.setMr_corp_Id(obj.getMr_corp_Id());
					 phcLead.setCd_join_Date(obj.getCd_join_Date());
				  }
			   }
			}
		}
		Gson gson = new GsonBuilder().setExclusionStrategies(
				new ExclusionStrategy() {
					public boolean shouldSkipField(FieldAttributes field) {
                            return field.getName().equals("phcLeadFollowups");
					}
                      public boolean shouldSkipClass(Class<?> arg0) {
                    	  return false;
					}
				}).create();

		String aaData = gson.toJson(listPHCLeads);
		return aaData;
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "**/exportPHCLeads" }, method = RequestMethod.POST)
	public ModelAndView exportPHCLeads(
			@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate,
			@RequestParam("status") String status, HttpServletRequest request) {
		String userName = "";
		Principal principal = request.getUserPrincipal();
		logger.info("status : " + status);
		logger.info("Principal : " + principal);
		if (principal != null) {
			userName = principal.getName();
		}
		logger.info("userName : " + userName);
		logger.info("UserName : " + userName + ", Ip Address : "+ request.getRemoteAddr());
		status = "PROCESSING".equalsIgnoreCase(status) ? "PROCESSING" : "PENDING";
		List<PhcLead> listPHCLeads = phcservices.fetchPHCleads(startdate,enddate, status, userName);
		if(status =="PROCESSING"){
			for (PhcLead phcLead : listPHCLeads)  {
				 java.util.Date date2 =null;
				 List<PhcLead> DataOfMemberID = phcservices.GetphcRecipetDateReciptNo(phcLead.getMember_id());
				 for(PhcLead obj:DataOfMemberID ){
					 if(phcLead.getMember_id()!=null){
					 phcLead.setReceiptDate(obj.getReceiptDate());
					 phcLead.setReceiptNo(obj.getReceiptNo());
					 phcLead.setMr_corp_Id(obj.getMr_corp_Id());
					 phcLead.setCd_join_Date(obj.getCd_join_Date());
					 }
			     }
			}
		 }
		return new ModelAndView("exportPHCLeads", "dataExportPHCLeads",listPHCLeads);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/phc/addPHCLead.htm", method = RequestMethod.POST)
	@ResponseBody
	public String addPHCLeads(@ModelAttribute PhcLead phclead,
			HttpServletRequest request,
			@RequestParam Map<String, String> allRequestParams) {
        logger.info("Add PHc Lead :");
        JSONObject status = new JSONObject();
        CRMUser userInfo = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
 		 String location = phcservices.groupLocationName(userInfo.getUsername());
 		Integer empId = phcservices.getEmployeeId(userInfo.getUsername());
 	   if (phcservices.addPHCLead(phclead, allRequestParams,location,empId)) {
			try {
				status.put("result", "sucess");
			} catch (JSONException e) {
				e.printStackTrace();
			}
			return status.toString();
		} else {
			try {
				status.put("result", "failure");
			} catch (JSONException e) {
				e.printStackTrace();
			}
			return status.toString();
		}
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/phc/UpdateLeadfeedback.htm", method = RequestMethod.POST)
	@ResponseBody
	public void UpdateFeed(@ModelAttribute PHCLeadsFollowups followup,
			BindingResult result, HttpServletRequest req,
			@RequestParam Map<String, String> allRequestParams) {
		 CRMUser userInfo = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
 		 String location = phcservices.groupLocationName(userInfo.getUsername());
 		Integer empId = phcservices.getEmployeeId(userInfo.getUsername());
 		phcservices.addLeadFeed(followup, allRequestParams,location,empId);
	}
	@InitBinder
	public void initBinder(WebDataBinder binder) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
		dateFormat.setLenient(true);
		binder.registerCustomEditor(Date.class, "activity_date",new CustomDateEditor(dateFormat, true));
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/phc/ChildNames.htm", method = RequestMethod.POST)
	@ResponseBody
	public String ChildNames( HttpServletRequest req) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String childList = phcservices.findCurrentUserChild(user.getUsername());
		JSONObject status = new JSONObject();
		if (childList.length()!=0) {
			try {
				status.put("result", "sucess");
			} catch (JSONException e) {
				e.printStackTrace();
			}
			return status.toString();
		} else {
			try {
				status.put("result", "failure");
			} catch (JSONException e) {
				e.printStackTrace();
			}
			return status.toString();
		}
	}
    @PreAuthorize("isFullyAuthenticated()")
    @RequestMapping("/phc/getPhcFollowUpDataReports.htm")
    @ResponseBody
    public String getPhcFollowUpDataReports(@RequestParam("START_DATE") String startdate,
		   @RequestParam("END_DATE") String enddate,HttpServletRequest request) {
    	   CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    	   String childList = phcservices.findCurrentUserChild(user.getUsername());
    	   String usersList = null;
    	   if( childList.indexOf(",") != -1 )
    	   {
    		   childList = childList.replaceAll(",","','");
    	   }
	       if(childList != null && !childList.isEmpty()){
	        	usersList = "'"+user.getUsername()+"','"+childList+"'";
	       } else {
	        	usersList = "'"+user.getUsername()+"'";
	       }
           List<PhcLead>  phcleadslist = phcservices.getphcLeads(startdate,enddate,usersList);
	       List<PhcLead>  leadslist = phcservices.getLeads(startdate,enddate,usersList);
	       phcleadslist.addAll(leadslist);
	       Gson gson = new GsonBuilder().setExclusionStrategies(
					new ExclusionStrategy() {
						public boolean shouldSkipField(FieldAttributes field) {
	                            return field.getName().equals("phcLeadFollowups");
						}
	                      public boolean shouldSkipClass(Class<?> arg0) {
	                    	  return false;
						}
					}).create();

			String aaData = gson.toJson(phcleadslist);
			return aaData;
    } 
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "**/exportphcFollowUpDataReports" }, method = RequestMethod.GET)
	public ModelAndView exportphcFollowUpDataReports(
			@RequestParam("START_DATE") String startdate,
			@RequestParam("END_DATE") String enddate,HttpServletRequest request) {
		    CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		    String childList = phcservices.findCurrentUserChild(user.getUsername());
	    	String usersList = null;
	    	if( childList.indexOf(",") != -1 )
	    	{
	    	    childList = childList.replaceAll(",","','");
	    	}
		    if(childList != null && !childList.isEmpty()){
		        usersList = "'"+user.getUsername()+"','"+childList+"'";
		    } else {
		        usersList = "'"+user.getUsername()+"'";
		    }
		    List<PhcLead>  phcleadslist = phcservices.getphcLeads(startdate,enddate,usersList);
	        List<PhcLead>  leadslist = phcservices.getLeads(startdate,enddate,usersList);
	        phcleadslist.addAll(leadslist);
	    return new ModelAndView("exportphcFollowUpDataReports", "dataExportPHCLeadsMaster",phcleadslist);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/phc/storeAttachment",headers = "Accept=image/jpeg, image/jpg, image/png, image/gif,application/pdf,text/html", method = RequestMethod.POST)
	@ResponseBody
	public void storeAttachment(@RequestParam("attachment") MultipartFile[] pdfFile) throws IOException  {
		logger.info("newsForMarcom controller called ");
		String newFolderPath = "D:\\";
		String newFolderName = "phc_attachments";
		String spoonFeeding = newFolderPath + newFolderName ;
		File pdffileToSave = new File(spoonFeeding);
		pdffileToSave.mkdirs();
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
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/phc/download", method = RequestMethod.GET)
	public void download(HttpServletResponse response,
			@RequestParam("filename") String fileName) throws IOException {
		String filePath = "D:\\phc_attachments\\" + fileName;
		File file = new File(filePath);
		 if (file.exists()){
			 try {
					InputStream is = new FileInputStream(file);
					if (is != null) {
						response.setContentType("application/octet-stream");
						response.setHeader("Content-Disposition",
								"attachment; filename=\"" + file.getName() + "\"");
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
	        }
	        else {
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
    @RequestMapping(value= "phc/getphcFollowupCount",method = RequestMethod.POST)
    @ResponseBody
    public String getfollowupcount(@RequestParam(value = "phcRecordId", required = false) Integer Id,@RequestParam(value = "followuptype", required = false) String followuptype, HttpServletRequest request) {
	       Integer count = phcservices.getFollowupCount(Id,followuptype);
       return UtilityClass.convertorJson(count);
    }
	   @PreAuthorize("isFullyAuthenticated()") 
	  	@RequestMapping(value="phc/getPhcReportData",method = RequestMethod.GET)
	  	@ResponseBody
	  	public String getPHCReportData(@RequestParam("START_DATE") String startDate,
	             @RequestParam("END_DATE") String endDate,
	             @RequestParam("phcName") String phcName,
	                   HttpServletRequest request) throws JSONException{
		   List<PhcLead>  leadslist = phcservices.getReportLeads(startDate,endDate,phcName);
		   Gson gson = new GsonBuilder().setExclusionStrategies(
					new ExclusionStrategy() {
						public boolean shouldSkipField(FieldAttributes field) {
	                            return field.getName().equals("phcLeadFollowups");
						}
	                      public boolean shouldSkipClass(Class<?> arg0) {
	                    	  return false;
						}
					}).create();
			String aaData = gson.toJson(leadslist);
		return aaData;
	}
	   @PreAuthorize("isFullyAuthenticated()")
	    @RequestMapping(value = { "**/exportPhcReports" }, method = RequestMethod.GET)
	    public ModelAndView exportPhcReports(@RequestParam("START_DATE") String startDate,
	             @RequestParam("END_DATE") String endDate,
	             @RequestParam("phcName") String phcName,
	                   HttpServletRequest request) throws JSONException {
		   List<PhcLead>  leadslist = phcservices.getReportLeads(startDate,endDate,phcName);
	       return new ModelAndView("exportPhcReportsData", "PhcReportExportList", leadslist);  
	    }
	   
		@PreAuthorize("isFullyAuthenticated()")
		@RequestMapping(value = "/phc/getMemberId", method = RequestMethod.GET)
		@ResponseBody
	    public String getmemberid(@RequestParam(value = "receiptNo", required = false) String receiptNo, HttpServletRequest request) {
			System.out.println("receiptNo=="+receiptNo);
		       String receiptno = phcservices.getMemberIdd(receiptNo);
	       return UtilityClass.convertorJson(receiptno);
	    }
}
