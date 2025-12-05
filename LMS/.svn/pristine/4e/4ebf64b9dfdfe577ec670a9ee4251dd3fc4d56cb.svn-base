package com.indus.source.controller;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;
import com.indus.constant.UtilityClass;
import com.indus.source.form.MswipeFollowup;
import com.indus.source.form.MswipeProduct;
import com.indus.source.form.MswipeRunner;
import com.indus.source.form.MswipeTransactionReport;
import com.indus.source.service.MswipeMasterService;
@Controller
public class MSwipeController {
	static final Logger logger = Logger.getLogger("ThirdController.class");
	@Autowired
	private MswipeMasterService mswipemaster;
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = {"/mswipe/mswipetransaction", "/mswipe/mswipefollowup", "/mswipe/mswipeRunner",
	      "/mswipe/MswipeProducts","/mswipe/mswipeProductMaster"}, method = RequestMethod.GET)
	public String sendDisplayPage(HttpServletRequest request) 
	{
	   String path = request.getServletPath();
      if (path.contains("/mswipe/mswipetransaction")) 
      {    
         return "/mswipe/mswipetransaction";
      }        
      else if (path.contains("/mswipe/mswipefollowup")) 
      {
         return "/mswipe/mswipefollowup";
      }  
      else if (path.contains("/mswipe/mswipeRunner")) 
      {
         return "/mswipe/mswipeRunner";
      }  
      else if (path.contains("/mswipe/mswipeProductMaster")) 
      {
         return "/mswipe/mswipeProductMaster";
      }  
      return "LeadsReports";
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/mswipe/getMswipeTransactionReport", method = RequestMethod.GET)	
   @ResponseBody
	public String getMswipeTransactionReport(@RequestParam("startdate") Date startDate, @RequestParam("enddate") Date endDate)
	{
		logger.info("getMswipeTransactionReport  : "+startDate + endDate);		
		List<MswipeTransactionReport> obj = mswipemaster.viewTransactionReport(startDate,endDate);			
		logger.info("getMswipeTransactionReport Data  : "+obj);
		return UtilityClass.convertorJson(obj);		
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/mswipe/getMswipeRunner", method = RequestMethod.GET)	
   @ResponseBody
	public String getMswipeRunnerReport() 
	{
		List<MswipeRunner> listMswipeReport = mswipemaster.listMswipeRunners();			
		logger.info("listMswipeRunner Data  : " + listMswipeReport);
		return UtilityClass.convertToJsonSerializeNulls(listMswipeReport);		
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/mswipe/exportmswipetransaction","/mswipe/exportgetfollowuphistory"}, method = RequestMethod.GET)
	protected ModelAndView exportMswipeTransaction(
			@RequestParam("startdate") Date startDate,
			@RequestParam("enddate") Date endDate,
			@RequestParam(value= "mmid",required = false) Integer mmid, HttpServletRequest request) throws Exception {
		logger.info("exportMswipeTransaction Data  : ");
		List dataexport = new ArrayList();
		dataexport = mswipemaster.viewTransactionReport(startDate,endDate);			
		logger.info("exportMswipeTransaction Data  : "+ dataexport);
		List<MswipeFollowup> mswipfollowupexport = mswipemaster.viewFollowupReport(startDate, endDate, mmid);
      if(request.getServletPath().contains("exportgetfollowuphistory")){
         return new ModelAndView("excelMswipeFollowupReport", "mswipfollowupexport", mswipfollowupexport);
      }
      return new ModelAndView("excelMswipeTr", "dataexport", dataexport);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/mswipe/getFollowupHistory", method = RequestMethod.GET)	
   @ResponseBody
	public String getMswipeFollowupReport(@RequestParam("startdate") Date startdate, 
			@RequestParam("enddate") Date enddate, @RequestParam("mmid") Integer mmid)
	{		
		logger.info("getMswipeFollowupReport Data  : ");
		List<MswipeFollowup> obj = mswipemaster.viewFollowupReport(startdate, enddate, mmid);
		logger.info("getMswipeFollowupReport Data  : "+obj);
		return UtilityClass.convertorJson(obj);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/mswipe/getMswipeProducts", method = RequestMethod.GET)   
	@ResponseBody
	public String getMswipeProducts()
	{     
		 logger.info("getMswipeProducts called..");
	     List<MswipeProduct> mswipeProducts = mswipemaster.listMswipeProducts();	     
	     logger.info(" Mswipe Product List  : "+ mswipeProducts);
	     return UtilityClass.convertToJsonSerializeNulls(mswipeProducts);      
	}
	@InitBinder
	public void initBinder(WebDataBinder binder) 
	{
	    SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
	    dateFormat.setLenient(true);
	    binder.registerCustomEditor(Date.class, new CustomDateEditor(dateFormat, true));
	}
}
