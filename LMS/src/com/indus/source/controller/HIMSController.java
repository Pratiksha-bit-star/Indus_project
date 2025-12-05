package com.indus.source.controller;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import com.google.gson.Gson;
import com.indus.constant.UtilityClass;
import com.indus.source.form.HIMS_ALLHIR;
import com.indus.source.form.HIMS_DLPL;
import com.indus.source.form.HIMS_IHP;
import com.indus.source.form.MetaTag;
import com.indus.source.form.PromocodeDetails;
import com.indus.source.service.HIMSService;
import com.indus.source.utils.ImportHIMSIHPExcelData;
@Controller
public class HIMSController {
	static final Logger logger = Logger.getLogger("HIMSController.class");
	@Autowired
	private HIMSService HIMSService;
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/hims/uploadHIMSExcel", "/hims/showHimsReports","/hims/dashboard" }, method = RequestMethod.GET)
	public String returnView(HttpServletRequest request, Model model) {
		String path = request.getServletPath();
		if (path.contains("/hims/uploadHIMSExcel")) {
			return "/hims/uploadHIMSExcel";
		} else if (path.contains("/hims/showHimsReports")) {
			return "/hims/HimsReports";
		} else if (path.contains("/hims/dashboard")) {
			List<HIMS_IHP> getHImsDashboardData = HIMSService
					.GetDashboardData();
			List<String> dashboardType = new ArrayList<String>();
			List<String> dashboardage_range = new ArrayList<String>();
			List<String> dashboardcity = new ArrayList<String>();
			List<String> getHImsYearData = HIMSService.GetYearlyData();
			for (HIMS_IHP hims_IHP : getHImsDashboardData) {
				if ((hims_IHP.getP_ID().equalsIgnoreCase("3"))
						&& (hims_IHP.getTYPE() != null)) {
					dashboardType.add(hims_IHP.getTYPE());
				} else if ((hims_IHP.getP_ID().equalsIgnoreCase("1"))
						&& (hims_IHP.getTYPE() != null)) {
					dashboardage_range.add(hims_IHP.getTYPE());
				} else if (hims_IHP.getP_ID().equalsIgnoreCase("2")
						&& (hims_IHP.getTYPE() != null)) {
					dashboardcity.add(hims_IHP.getTYPE());
				}
			}
			model.addAttribute("dashboardType", dashboardType);
			model.addAttribute("dashboardage_range", dashboardage_range);
			model.addAttribute("dashboardcity", dashboardcity);
			model.addAttribute("getHImsYearData", getHImsYearData);
			return "/hims/dashboard";
		} else {
			return null;
		}
	}
	 @PreAuthorize("isFullyAuthenticated()")
	   @RequestMapping(value = { "/hims/exportHimsReports" }, method = RequestMethod.POST)
	   public ModelAndView exportAgencyLeads(@RequestParam("startdate") String startdate,
            @RequestParam("enddate") String enddate,
            @RequestParam("hirtype") String hirtype,           
                  HttpServletRequest request)
	   {
       if(hirtype.equals("HIRIHP"))
       {
          List<HIMS_IHP> himsihprecords= HIMSService.getIHPHIMSRecords(startdate,enddate);   
          return new ModelAndView("excelHimsIHPReport", "dataExportHims", himsihprecords);  
       }
       else if(hirtype.equals("HIRDLPL"))
       {
          List<HIMS_DLPL> alldlplrecords=HIMSService.getHIRDLPLRecords(startdate,enddate);   
          return new ModelAndView("excelHimsDLPLReport", "dataExportHims", alldlplrecords);
       }
       else if(hirtype.equals("ALLHIR"))
       {
          List<HIMS_ALLHIR> allhimsrecords=HIMSService.getALLHIRRecords(startdate,enddate);  
          return new ModelAndView("excelHimsAllReport", "dataExportHims", allhimsrecords);
       }
       else
       {
       }
	     return null; 
	   }	
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "hims/importHIMSIHPExcelFile", method = RequestMethod.POST)
	@ResponseBody
	public String importExcelFile(
			@RequestParam("excelFile") MultipartFile mFile,
			@RequestParam("source") String source, @RequestParam Map map) {
		try {
			List<String> repeteadData = null;
			if ("DLPL".equals(source)) {
				List<HIMS_DLPL> fileContent = ImportHIMSIHPExcelData
						.readExcelFileContents(mFile.getInputStream());
				List<String> notValid = new ArrayList<String>();
				for (Iterator<HIMS_DLPL> fileContent1 = fileContent.iterator(); fileContent1
						.hasNext();) {
					HIMS_DLPL value = fileContent1.next();
					if ((value.getRANDOM_BLOOD_SUGAR() == null)
							|| (value.getCHOLESTEROL_RESULT() == null)) {
						if ((value.getLAB_NUMBER() != null)&&(value.getLAB_NUMBER()!="")) {
							notValid.add(value.getLAB_NUMBER());
						}
						fileContent1.remove();
					}
				}
				if (fileContent != null & fileContent.size() > 0) {
					repeteadData = null;
					repeteadData = HIMSService.saveExcelData(fileContent);
				} else {
					return  " Following Lab Number's have formatted issues : "
							+ notValid+"<br>"
							+ "Please check Random Blood Sugar,Chloesterol Result fields.";
				}
				String errorMsg = "";
				if (repeteadData == null | repeteadData.size() == 0) {
					if ((notValid.size()>0)) {
						
						errorMsg = " Following Lab Number's have formatted issues : "
								+ notValid
								+ "<br>"+"Please check Random Blood Sugar,Chloesterol Result fields."
								+ " And other Records Inserted Sucessfully";
					} else {
						errorMsg += "Records Inserted Sucessfully";
					}
					return errorMsg;
				} else {
					if ((notValid.size() != 0) && (fileContent.size() > 0)) {
						errorMsg = "Following Lab Number's are repeated in excel OR Already available in Database please check <br>"
								+ repeteadData
								+ "<br>"
								+ " Following Lab Number's have formatted issues : "
								+ notValid
								+ "<br>"
								+  "Please check Random Blood Sugar,Chloesterol Result fields."
								+ " And other Records Inserted Sucessfully";
					} else {
						if (fileContent.size()== repeteadData.size()) {
							errorMsg = "Following Lab Number's are repeated in excel OR Already available in Database please check <br>"
									+ repeteadData;							
						}
						else
						{
							errorMsg = "Following Lab Number's are repeated in excel OR Already available in Database please check <br>"
								+ repeteadData
								+" And other Records Inserted Sucessfully";
						}
					}
					return errorMsg;
				}
			} else if ("IHP".equals(source)) {
				List<HIMS_IHP> fileContent = ImportHIMSIHPExcelData
						.readIHPExcelFileContents(mFile.getInputStream());
				List<String> notValid = new ArrayList<String>();
				for (Iterator<HIMS_IHP> fileContent1 = fileContent.iterator(); fileContent1
						.hasNext();) {
					HIMS_IHP value = fileContent1.next();
					if (value.getP_AGE()== null || value.getP_BMI() == null
							|| (value.getP_SYSTOLIC_BP() == null)
							|| (value.getP_SYSTOLIC_BP() == null)) {
						if ((value.getP_ID() != null)&&(value.getP_ID()!="")) {
							notValid.add(value.getP_ID());
						}
						fileContent1.remove();
					}
				}
				if (fileContent != null & fileContent.size() > 0) {
					repeteadData = null;
					repeteadData = HIMSService.saveIHPExcelData(fileContent);
				} else {
					return " Following patient ID's have formatted issues : "
							+ notValid
							+ ".Please check Age ,BMI ,Systolic BP and Diastolic BP fields.";
				}
				String errorMsg = "";
				if (repeteadData == null | repeteadData.size() == 0) {
					if ((notValid.size() > 0)) {
						errorMsg = " Following patient ID's have formatted issues : "
								+ notValid
								+ ".Please check Age ,BMI ,Systolic BP and Diastolic BP fields "
								+ " And other Records Inserted Sucessfully";
					} else {
						errorMsg += "Records Inserted Sucessfully";
					}
					return errorMsg;
				} else {
					if ((notValid.size() != 0) && (fileContent.size() > 0)) {
						errorMsg = "Following patient ID's are repeated in excel OR Already available in Database please check <br>"
								+ repeteadData
								+ "<br>"
								+ " Following patient ID's have formatted issues : "
								+ notValid
								+ "<br>"
								+ ".Please check Age ,BMI ,Systolic BP and Diastolic BP."
								+ " And other Records Inserted Sucessfully";
					} else {
						if (fileContent.size()== repeteadData.size()) {
							errorMsg = "Following patient ID's are repeated in excel OR Already available in Database please check <br>"
									+ repeteadData;							
						}
						else
						{
							errorMsg = "Following patient ID's are repeated in excel OR Already available in Database please check <br>"
								+ repeteadData
								+" And other Records Inserted Sucessfully";
						}
					}
					return errorMsg;
				}
			} else if ("METATAG".equals(source)) {
				List<MetaTag> fileContent = ImportHIMSIHPExcelData
						.readMetaTagExcelFileContents(mFile.getInputStream());
				repeteadData = HIMSService.saveMetaTagExcelData(fileContent);
				if (repeteadData == null || repeteadData.size() == 0)
				{
					return "Records Inserted Sucessfully";
				}
				else
				{
					return "Error occured while importing excel, please check excel format";
				}
			}
            else if ("PROMOCODE".equals(source)) {
				
				List<PromocodeDetails> fileContent = ImportHIMSIHPExcelData
						.readPromoExcelFileContents(mFile.getInputStream());
				repeteadData = HIMSService.savePromoExcelData(fileContent);
				if (repeteadData == null || repeteadData.size() == 0)
				{
					return "Records Inserted Sucessfully";
				}
				else
				{
					return "Error occured while importing excel, please check excel format";
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			return "Error occured while importing excel, please check excel format:- "+ e.getMessage();
		}
		return "Error occured while importing excel, please check excel format";
	}
	   @PreAuthorize("isFullyAuthenticated()")
	   @RequestMapping(value = { "/hims/getHIMSReport" }, method = RequestMethod.GET)
	   @ResponseBody
	   public String ListHimsRcords(@RequestParam("startdate") String startdate,
            @RequestParam("enddate") String enddate,
            @RequestParam("hirtype") String hirtype,           
                  HttpServletRequest request) {
	     String aaData =""; 
	     if(hirtype.equals("HIRIHP"))
	     {
	        aaData= UtilityClass.convertToJsonSerializeNulls(HIMSService.getIHPHIMSRecords(startdate,enddate));   
	     }
	     else if(hirtype.equals("HIRDLPL"))
	     {
	        aaData=UtilityClass.convertToJsonSerializeNulls(HIMSService.getHIRDLPLRecords(startdate,enddate));   
	     }
	     else if(hirtype.equals("ALLHIR"))
	     {
	        aaData=UtilityClass.convertToJsonSerializeNulls(HIMSService.getALLHIRRecords(startdate,enddate));  
	     }
	     else
	     {
	     }
	      return aaData;
	   }
	   @PreAuthorize("isFullyAuthenticated()")
	   @RequestMapping(value = { "/hims/getHimsDashboard" }, method = RequestMethod.GET)
	   @ResponseBody
	  public String ListHimsDashboardReports(
			@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate,
			@RequestParam("hims_type") String hims_type,
			@RequestParam("age_range") String age_range,
			@RequestParam("dataorgraph") String dataorgraph,
			@RequestParam("year") String year,
			@RequestParam("report_types") String report_types,
			@RequestParam("city") String city, HttpServletRequest request) {
		if ("City Wise Monthly Report".equalsIgnoreCase(report_types)) {
			List<HIMS_ALLHIR> AllMonthlyData = HIMSService.displayCityReport(
					year, city);
			List<HIMS_ALLHIR> finalData = new ArrayList<HIMS_ALLHIR>();
			HIMS_ALLHIR finalMonthCount = new HIMS_ALLHIR();
			finalMonthCount.setP_CITY("Z-Grand Total");
			for (HIMS_ALLHIR hims_ALLHIR : AllMonthlyData) {
				HIMS_ALLHIR finalCityWiseCount = new HIMS_ALLHIR();
				Boolean flag = false;
				finalCityWiseCount.setP_CITY(hims_ALLHIR.getP_CITY());

				for (HIMS_ALLHIR data : finalData) {
					if (data.getP_CITY().equalsIgnoreCase(
							hims_ALLHIR.getP_CITY())) {
						if ("01".equalsIgnoreCase(hims_ALLHIR.getP_NAME())) {
							data.setJanCount(data.getJanCount()
									+ hims_ALLHIR.getCount());
							finalMonthCount.setJanCount(finalMonthCount
									.getJanCount() + hims_ALLHIR.getCount());
						} else if ("02".equalsIgnoreCase(hims_ALLHIR
								.getP_NAME())) {
							data.setFebCount(data.getFebCount()
									+ hims_ALLHIR.getCount());
							finalMonthCount.setFebCount(finalMonthCount
									.getFebCount() + hims_ALLHIR.getCount());
						} else if ("03".equalsIgnoreCase(hims_ALLHIR
								.getP_NAME())) {
							data.setMarCount(data.getMarCount()
									+ hims_ALLHIR.getCount());
							finalMonthCount.setMarCount(finalMonthCount
									.getMarCount() + hims_ALLHIR.getCount());
						} else if ("04".equalsIgnoreCase(hims_ALLHIR
								.getP_NAME())) {
							data.setAprilCount(data.getAprilCount()
									+ hims_ALLHIR.getCount());
							finalMonthCount.setAprilCount(finalMonthCount
									.getAprilCount() + hims_ALLHIR.getCount());
						} else if ("05".equalsIgnoreCase(hims_ALLHIR
								.getP_NAME())) {
							data.setMayCount(data.getMayCount()
									+ hims_ALLHIR.getCount());
							finalMonthCount.setMayCount(finalMonthCount
									.getMayCount() + hims_ALLHIR.getCount());
						} else if ("06".equalsIgnoreCase(hims_ALLHIR
								.getP_NAME())) {
							data.setJunCount(data.getJunCount()
									+ hims_ALLHIR.getCount());
							finalMonthCount.setJunCount(finalMonthCount
									.getJunCount() + hims_ALLHIR.getCount());
						} else if ("07".equalsIgnoreCase(hims_ALLHIR
								.getP_NAME())) {
							data.setJulCount(data.getJulCount()
									+ hims_ALLHIR.getCount());
							finalMonthCount.setJulCount(finalMonthCount
									.getJulCount() + hims_ALLHIR.getCount());
						} else if ("08".equalsIgnoreCase(hims_ALLHIR
								.getP_NAME())) {
							data.setAugCount(data.getAugCount()
									+ hims_ALLHIR.getCount());
							finalMonthCount.setAugCount(finalMonthCount
									.getAugCount() + hims_ALLHIR.getCount());
						} else if ("09".equalsIgnoreCase(hims_ALLHIR
								.getP_NAME())) {
							data.setSepCount(data.getSepCount()
									+ hims_ALLHIR.getCount());
							finalMonthCount.setSepCount(finalMonthCount
									.getSepCount() + hims_ALLHIR.getCount());
						} else if ("10".equalsIgnoreCase(hims_ALLHIR
								.getP_NAME())) {
							data.setOctCount(data.getOctCount()
									+ hims_ALLHIR.getCount());
							finalMonthCount.setOctCount(finalMonthCount
									.getOctCount() + hims_ALLHIR.getCount());
						} else if ("11".equalsIgnoreCase(hims_ALLHIR
								.getP_NAME())) {
							data.setNovCount(data.getNovCount()
									+ hims_ALLHIR.getCount());
							finalMonthCount.setNovCount(finalMonthCount
									.getNovCount() + hims_ALLHIR.getCount());
						} else if ("12".equalsIgnoreCase(hims_ALLHIR
								.getP_NAME())) {
							data.setDecCount(data.getDecCount()
									+ hims_ALLHIR.getCount());
							finalMonthCount.setDecCount(finalMonthCount
									.getDecCount() + hims_ALLHIR.getCount());
						}
						data.setTotalCount(finalCityWiseCount.getTotalCount()
								+ data.getJanCount() + data.getFebCount()
								+ data.getMarCount() + data.getAprilCount()
								+ data.getMayCount() + data.getJunCount()
								+ data.getJulCount() + data.getAugCount()
								+ data.getSepCount() + data.getOctCount()
								+ data.getNovCount() + data.getDecCount());
						finalMonthCount.setTotalCount(
								finalMonthCount.getJanCount()
								+ finalMonthCount.getFebCount()
								+ finalMonthCount.getMarCount()
								+ finalMonthCount.getAprilCount()
								+ finalMonthCount.getMayCount()
								+ finalMonthCount.getJunCount()
								+ finalMonthCount.getJulCount()
								+ finalMonthCount.getAugCount()
								+ finalMonthCount.getSepCount()
								+ finalMonthCount.getOctCount()
								+ finalMonthCount.getNovCount()
								+ finalMonthCount.getDecCount());
						flag = true;
						break;
					}
				}
				if (!flag) {
					if ("01".equalsIgnoreCase(hims_ALLHIR.getP_NAME())) {
						finalCityWiseCount.setJanCount(hims_ALLHIR.getCount());
						finalMonthCount
								.setJanCount((hims_ALLHIR.getCount() + finalMonthCount
										.getJanCount()));
					} else if ("02".equalsIgnoreCase(hims_ALLHIR.getP_NAME())) {
						finalCityWiseCount.setFebCount(hims_ALLHIR.getCount());
						finalMonthCount
								.setFebCount((hims_ALLHIR.getCount() + finalMonthCount
										.getFebCount()));
					} else if ("03".equalsIgnoreCase(hims_ALLHIR.getP_NAME())) {
						finalCityWiseCount.setMarCount(hims_ALLHIR.getCount());
						finalMonthCount
								.setMarCount((hims_ALLHIR.getCount() + finalMonthCount
										.getMarCount()));
					} else if ("04".equalsIgnoreCase(hims_ALLHIR.getP_NAME())) {
						finalCityWiseCount
								.setAprilCount(hims_ALLHIR.getCount());
						finalMonthCount
								.setAprilCount((hims_ALLHIR.getCount() + finalMonthCount
										.getAprilCount()));
					} else if ("05".equalsIgnoreCase(hims_ALLHIR.getP_NAME())) {
						finalCityWiseCount.setMayCount(hims_ALLHIR.getCount());
						finalMonthCount
								.setMayCount((hims_ALLHIR.getCount() + finalMonthCount
										.getMayCount()));
					} else if ("06".equalsIgnoreCase(hims_ALLHIR.getP_NAME())) {
						finalCityWiseCount.setJunCount(hims_ALLHIR.getCount());
						finalMonthCount.setJunCount(hims_ALLHIR.getCount()
								+ finalMonthCount.getJunCount());
					} else if ("07".equalsIgnoreCase(hims_ALLHIR.getP_NAME())) {
						finalCityWiseCount.setJulCount(hims_ALLHIR.getCount());
						finalMonthCount.setJulCount(hims_ALLHIR.getCount()
								+ finalMonthCount.getJulCount());
					} else if ("08".equalsIgnoreCase(hims_ALLHIR.getP_NAME())) {
						finalCityWiseCount.setAugCount(hims_ALLHIR.getCount());
						finalMonthCount.setAugCount(hims_ALLHIR.getCount()
								+ finalMonthCount.getAugCount());
					} else if ("09".equalsIgnoreCase(hims_ALLHIR.getP_NAME())) {
						finalCityWiseCount.setSepCount(hims_ALLHIR.getCount());
						finalMonthCount.setSepCount(hims_ALLHIR.getCount()
								+ finalMonthCount.getSepCount());
					} else if ("10".equalsIgnoreCase(hims_ALLHIR.getP_NAME())) {
						finalCityWiseCount.setOctCount(hims_ALLHIR.getCount());
						finalMonthCount.setOctCount(hims_ALLHIR.getCount()
								+ finalMonthCount.getOctCount());
					} else if ("11".equalsIgnoreCase(hims_ALLHIR.getP_NAME())) {
						finalCityWiseCount.setNovCount(hims_ALLHIR.getCount());
						finalMonthCount.setNovCount(hims_ALLHIR.getCount()
								+ finalMonthCount.getNovCount());
					} else if ("12".equalsIgnoreCase(hims_ALLHIR.getP_NAME())) {
						finalCityWiseCount.setDecCount(hims_ALLHIR.getCount());
						finalMonthCount.setDecCount(hims_ALLHIR.getCount()
								+ finalMonthCount.getDecCount());
					}
					finalCityWiseCount.setTotalCount(finalCityWiseCount
							.getJanCount()
							+ finalCityWiseCount.getFebCount()
							+ finalCityWiseCount.getMarCount()
							+ finalCityWiseCount.getAprilCount()
							+ finalCityWiseCount.getMayCount()
							+ finalCityWiseCount.getJunCount()
							+ finalCityWiseCount.getJulCount()
							+ finalCityWiseCount.getAugCount()
							+ finalCityWiseCount.getSepCount()
							+ finalCityWiseCount.getOctCount()
							+ finalCityWiseCount.getNovCount()
							+ finalCityWiseCount.getDecCount());
					finalData.add(finalCityWiseCount);
				}
			}
              finalMonthCount.setTotalCount(
					 finalMonthCount.getJanCount()
					+ finalMonthCount.getFebCount()
					+ finalMonthCount.getMarCount()
					+ finalMonthCount.getAprilCount()
					+ finalMonthCount.getMayCount()
					+ finalMonthCount.getJunCount()
					+ finalMonthCount.getJulCount()
					+ finalMonthCount.getAugCount()
					+ finalMonthCount.getSepCount()
					+ finalMonthCount.getOctCount()
					+ finalMonthCount.getNovCount()
					+ finalMonthCount.getDecCount());
		    if (finalMonthCount.getP_CITY().equalsIgnoreCase("Z-Grand Total")) {
				finalData.add(finalMonthCount);
			}
			if("graph".equalsIgnoreCase(dataorgraph))
			{   
				LinkedHashMap<String,Integer> Citydashboard = new LinkedHashMap<String, Integer>();
			   if(finalMonthCount.getTotalCount()!= 0){
				if(finalMonthCount.getJanCount()!= 0){
					Citydashboard.put("January", finalMonthCount.getJanCount());	
				}
				if(finalMonthCount.getFebCount()!= 0){
					Citydashboard.put("February", finalMonthCount.getFebCount());
				}
				if(finalMonthCount.getMarCount()!= 0){
					Citydashboard.put("March", finalMonthCount.getMarCount());	
				}
				if(finalMonthCount.getAprilCount()!= 0){
					Citydashboard.put("April", finalMonthCount.getAprilCount());
				}
				if(finalMonthCount.getMayCount()!= 0){
					Citydashboard.put("May", finalMonthCount.getMayCount());
				}
				if(finalMonthCount.getJunCount()!= 0){
					Citydashboard.put("June", finalMonthCount.getJunCount());
				}
				if(finalMonthCount.getJulCount()!= 0){
					Citydashboard.put("July", finalMonthCount.getJulCount());	
				}
				if(finalMonthCount.getAugCount()!= 0){
					Citydashboard.put("August", finalMonthCount.getAugCount());	
				}
				if(finalMonthCount.getSepCount()!= 0){
					Citydashboard.put("September", finalMonthCount.getSepCount());	
				}
				if(finalMonthCount.getOctCount()!= 0){
					Citydashboard.put("Oct", finalMonthCount.getOctCount());
				}
				if(finalMonthCount.getNovCount()!= 0){
					Citydashboard.put("November", finalMonthCount.getNovCount());
				}
				if(finalMonthCount.getDecCount()!= 0){
					Citydashboard.put("December", finalMonthCount.getDecCount());
				}
				}
			    Gson gson = new Gson(); 
				String json = gson.toJson(Citydashboard); 
			    return json;
			}
			return UtilityClass.convertToJsonSerializeNulls(finalData);
		}
		List<HIMS_ALLHIR> AllDataDashboard = HIMSService.displayHimsReport(
				startdate, enddate, hims_type, age_range, city);
		List<HIMS_ALLHIR> finalDashboardList = new ArrayList<HIMS_ALLHIR>();
		HIMS_ALLHIR DashboardCount = new HIMS_ALLHIR();
		for (HIMS_ALLHIR hims_allhir : AllDataDashboard) {
			HIMS_ALLHIR finalDashboard = new HIMS_ALLHIR();
			DashboardCount.setR_AGE_RANGE("Grand Total");
			finalDashboard.setR_AGE_RANGE(hims_allhir.getR_AGE_RANGE());
			if ("DIASTOLIC_BP".equalsIgnoreCase(hims_type)) {
				if ("High".equalsIgnoreCase(hims_allhir.getTYPE())) {
					finalDashboard.setHighCount("" + hims_allhir.getCount());
					finalDashboard.setR_DIASYSTOLIC_BP("High");
				} else if ("Low".equalsIgnoreCase(hims_allhir.getTYPE())) {
					finalDashboard.setLowCount("" + hims_allhir.getCount());
					finalDashboard.setR_DIASYSTOLIC_BP("Low");
				} else if ("Normal".equalsIgnoreCase(hims_allhir.getTYPE())) {
					finalDashboard.setNormalCount("" + hims_allhir.getCount());
					finalDashboard.setR_DIASYSTOLIC_BP("Normal");
				} else if (hims_allhir.getTYPE() == null) {
					finalDashboard.setBlankCount("" + hims_allhir.getCount());
					finalDashboard.setR_DIASYSTOLIC_BP("null");
				}
			} else if ("BMI".equalsIgnoreCase(hims_type)) {
				if ("Normal".equalsIgnoreCase(hims_allhir.getTYPE())) {
					finalDashboard.setNormalCount("" + hims_allhir.getCount());
				} else if ("High".equalsIgnoreCase(hims_allhir.getTYPE())) {
					finalDashboard.setHighCount(""
							+ hims_allhir.getCount());
				} else if ("Low".equalsIgnoreCase(hims_allhir.getTYPE())) {
					finalDashboard.setLowCount(""
							+ hims_allhir.getCount());
				} else if (hims_allhir.getTYPE() == null) {
					finalDashboard.setBlankCount("" + hims_allhir.getCount());
				}
			} else if ("SYSTOLIC_BP".equalsIgnoreCase(hims_type)) {
				if ("High".equalsIgnoreCase(hims_allhir.getTYPE())) {
					finalDashboard.setHighCount("" + hims_allhir.getCount());
				} else if ("Low".equalsIgnoreCase(hims_allhir.getTYPE())) {
					finalDashboard.setLowCount("" + hims_allhir.getCount());
				} else if ("Normal".equalsIgnoreCase(hims_allhir.getTYPE())) {
					finalDashboard.setNormalCount("" + hims_allhir.getCount());
				} else if (hims_allhir.getTYPE() == null) {
					finalDashboard.setBlankCount("" + hims_allhir.getCount());
				}
			} else if ("RANDOM_BLOOD_SUGAR".equalsIgnoreCase(hims_type)) {
				if ("Boderline High".equalsIgnoreCase(hims_allhir.getTYPE())) {
					finalDashboard.setBoderlineHighCount(""
							+ hims_allhir.getCount());
				} else if ("High".equalsIgnoreCase(hims_allhir.getTYPE())) {
					finalDashboard.setHighCount("" + hims_allhir.getCount());
				} else if ("Low".equalsIgnoreCase(hims_allhir.getTYPE())) {
					finalDashboard.setLowCount("" + hims_allhir.getCount());
				} else if ("Normal".equalsIgnoreCase(hims_allhir.getTYPE())) {
					finalDashboard.setNormalCount("" + hims_allhir.getCount());
				} else if(hims_allhir.getTYPE() == null) {
				   finalDashboard.setBlankCount("" + hims_allhir.getCount());
				}
			} else if ("SERUM_CHOLESTROL".equalsIgnoreCase(hims_type)) {
				if ("Boderline".equalsIgnoreCase(hims_allhir.getTYPE())) {
					finalDashboard.setBoderlineCount(""
							+ hims_allhir.getCount());
				} else if ("High".equalsIgnoreCase(hims_allhir.getTYPE())) {
					finalDashboard.setHighCount("" + hims_allhir.getCount());
				} else if ("Low".equalsIgnoreCase(hims_allhir.getTYPE())) {
					finalDashboard.setLowCount("" + hims_allhir.getCount());
				} else if ("Normal".equalsIgnoreCase(hims_allhir.getTYPE())) {
					finalDashboard.setNormalCount("" + hims_allhir.getCount());
				} else if (hims_allhir.getTYPE() == null) {
					finalDashboard.setBlankCount("" + hims_allhir.getCount());
				}
			}
			boolean flag = false;
			for (int i = 0; i < finalDashboardList.size(); i++) {
				if ((finalDashboardList.get(i).getR_AGE_RANGE()
						.equalsIgnoreCase(hims_allhir.getR_AGE_RANGE()))) {
					if ("High".equalsIgnoreCase(hims_allhir.getTYPE())) {
						finalDashboardList.get(i).setHighCount(
								"" + hims_allhir.getCount());
					} else if ("Low".equalsIgnoreCase(hims_allhir.getTYPE())) {
						finalDashboardList.get(i).setLowCount(
								"" + hims_allhir.getCount());
					} else if ("Normal".equalsIgnoreCase(hims_allhir.getTYPE())) {
						finalDashboardList.get(i).setNormalCount(
								"" + hims_allhir.getCount());
					} else if (hims_allhir.getTYPE() == null) {
						finalDashboardList.get(i).setBlankCount(
								"" + hims_allhir.getCount());
					} else if ("Boderline High".equalsIgnoreCase(hims_allhir
							.getTYPE())) {
						finalDashboardList.get(i).setBoderlineHighCount(
								"" + hims_allhir.getCount());
					} else if ("Boderline".equalsIgnoreCase(hims_allhir
							.getTYPE())) {
						finalDashboardList.get(i).setBoderlineCount(
								"" + hims_allhir.getCount());
					}
					finalDashboardList
							.get(i)
							.setGrandTotalCount(
									""
											+ (Integer
													.parseInt(finalDashboardList
															.get(i)
															.getGrandTotalCount())
													+ Integer
															.parseInt(finalDashboard
																	.getLowCount())
													+ Integer
															.parseInt(finalDashboard
																	.getBlankCount())
													+ Integer
															.parseInt(finalDashboard
																	.getHighCount())
													+ Integer
															.parseInt(finalDashboard
																	.getNormalCount())
													+ Integer
															.parseInt(finalDashboard
																	.getBoderlineCount()) + Integer
														.parseInt(finalDashboard
																.getBoderlineHighCount())));

					DashboardCount
							.setHighCount(""
									+ (Integer.parseInt(finalDashboard
											.getHighCount()) + Integer
											.parseInt(DashboardCount
													.getHighCount())));
					DashboardCount
							.setLowCount(""
									+ (Integer.parseInt(finalDashboard
											.getLowCount()) + Integer
											.parseInt(DashboardCount
													.getLowCount())));
					DashboardCount
							.setNormalCount(""
									+ (Integer.parseInt(finalDashboard
											.getNormalCount()) + Integer
											.parseInt(DashboardCount
													.getNormalCount())));
					DashboardCount
							.setBlankCount(""
									+ (Integer.parseInt(finalDashboard
											.getBlankCount()) + Integer
											.parseInt(DashboardCount
													.getBlankCount())));
					DashboardCount.setBoderlineCount(""
							+ (Integer.parseInt(finalDashboard
									.getBoderlineCount()) + Integer
									.parseInt(DashboardCount
											.getBoderlineCount())));
					DashboardCount.setBoderlineHighCount(""
							+ (Integer.parseInt(finalDashboard
									.getBoderlineHighCount()) + Integer
									.parseInt(DashboardCount
											.getBoderlineHighCount())));
					DashboardCount.setGrandTotalCount(""
							+ (Integer.parseInt(DashboardCount.getHighCount())
									+ Integer.parseInt(DashboardCount
											.getLowCount())
									+ Integer.parseInt(DashboardCount
											.getNormalCount())
									+ Integer.parseInt(DashboardCount
											.getBlankCount())
									+ Integer.parseInt(DashboardCount
											.getBoderlineCount())
									+ Integer.parseInt(DashboardCount
											.getBoderlineHighCount())));

					flag = true;
					break;
				}
			}

			if (!flag) {
				finalDashboard
						.setGrandTotalCount(""
								+ (Integer.parseInt(finalDashboard
										.getHighCount())
										+ Integer.parseInt(finalDashboard
												.getLowCount())
										+ Integer.parseInt(finalDashboard
												.getNormalCount())
										+ Integer.parseInt(finalDashboard
												.getBoderlineCount())
										+ Integer.parseInt(finalDashboard
												.getBoderlineHighCount())
										+  Integer.parseInt(finalDashboard
													.getBlankCount())));

				finalDashboardList.add(finalDashboard);
				DashboardCount
						.setHighCount(""
								+ (Integer.parseInt(finalDashboard
										.getHighCount()) + Integer
										.parseInt(DashboardCount.getHighCount())));
				DashboardCount
						.setLowCount(""
								+ (Integer.parseInt(finalDashboard
										.getLowCount()) + Integer
										.parseInt(DashboardCount.getLowCount())));
				DashboardCount
						.setNormalCount(""
								+ (Integer.parseInt(finalDashboard
										.getNormalCount()) + Integer
										.parseInt(DashboardCount
												.getNormalCount())));
				DashboardCount
						.setBlankCount(""
								+ (Integer.parseInt(finalDashboard
										.getBlankCount()) + Integer
										.parseInt(DashboardCount
												.getBlankCount())));
				DashboardCount
						.setBoderlineCount(""
								+ (Integer.parseInt(finalDashboard
										.getBoderlineCount()) + Integer
										.parseInt(DashboardCount
												.getBoderlineCount())));
				DashboardCount.setBoderlineHighCount(""
						+ (Integer.parseInt(finalDashboard
								.getBoderlineHighCount()) + Integer
								.parseInt(DashboardCount
										.getBoderlineHighCount())));
				DashboardCount
						.setGrandTotalCount(""
								+ (Integer.parseInt(DashboardCount
										.getHighCount())
										+ Integer.parseInt(DashboardCount
												.getLowCount())
										+ Integer.parseInt(DashboardCount
												.getNormalCount())
										+ Integer.parseInt(DashboardCount
												.getBlankCount())
										+ Integer.parseInt(DashboardCount
												.getBoderlineCount())
										+ Integer.parseInt(DashboardCount
												.getBoderlineHighCount())));

			}
		}
		if("Grand Total".equalsIgnoreCase(DashboardCount.getR_AGE_RANGE())) {
			
			finalDashboardList.add(DashboardCount);
		}
		if("graph".equalsIgnoreCase(dataorgraph))
		{   
			LinkedHashMap<String,Integer> dashboard = new LinkedHashMap<String, Integer>();
			if("DIASTOLIC_BP".equalsIgnoreCase(hims_type) || "SYSTOLIC_BP".equalsIgnoreCase(hims_type) ){
				dashboard.put("High", Integer.parseInt(DashboardCount.getHighCount()));
				dashboard.put("Low", Integer.parseInt(DashboardCount.getLowCount()));
				dashboard.put("Normal", Integer.parseInt(DashboardCount.getNormalCount()));
				dashboard.put("Blank", Integer.parseInt(DashboardCount.getBlankCount()));
			} else if ("BMI".equalsIgnoreCase(hims_type)) {
				dashboard.put("Normal", Integer.parseInt(DashboardCount.getNormalCount()));
				dashboard.put("High", Integer.parseInt(DashboardCount.getHighCount()));
				dashboard.put("Low", Integer.parseInt(DashboardCount.getLowCount()));
				dashboard.put("Blank", Integer.parseInt(DashboardCount.getBlankCount()));
			} else if ("RANDOM_BLOOD_SUGAR".equalsIgnoreCase(hims_type)) {
				 dashboard.put("BoderlineHigh", Integer.parseInt(DashboardCount.getBoderlineHighCount())); 
				 dashboard.put("High", Integer.parseInt(DashboardCount.getHighCount()));
				 dashboard.put("Low", Integer.parseInt(DashboardCount.getLowCount()));
				 dashboard.put("Normal", Integer.parseInt(DashboardCount.getNormalCount()));
				 dashboard.put("Blank", Integer.parseInt(DashboardCount.getBlankCount()));
			 }else if ("SERUM_CHOLESTROL".equalsIgnoreCase(hims_type)) {
				 dashboard.put("Boderline", Integer.parseInt(DashboardCount.getBoderlineCount()));
				 dashboard.put("High", Integer.parseInt(DashboardCount.getHighCount()));
				 dashboard.put("Low", Integer.parseInt(DashboardCount.getLowCount()));
				 dashboard.put("Normal", Integer.parseInt(DashboardCount.getNormalCount()));
				 dashboard.put("Blank", Integer.parseInt(DashboardCount.getBlankCount()));
			 }
		    Gson gson = new Gson(); 
			String json = gson.toJson(dashboard); 
		    return json;
		}
			return UtilityClass.convertToJsonSerializeNulls(finalDashboardList);
	}
}
