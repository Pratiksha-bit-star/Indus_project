package com.indus.source.controller;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;
import org.codehaus.jackson.JsonNode;
import org.codehaus.jackson.map.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.indus.constant.UtilityClass;
import com.indus.resources.DatabaseConnection;
import com.indus.source.form.ConditionRecommedations;
import com.indus.source.form.GeneticsSkinAndSleepSummaryPojo;
import com.indus.source.form.GeneticsSleepSummaryPojo;
import com.indus.source.form.MEDNAwiseSmsEmailData;
import com.indus.source.form.ProductDetails;
import com.indus.source.form.Relation;
import com.indus.source.form.SkinReportDataPojo;
import com.indus.source.form.SkinSmsEmailData;
import com.indus.source.form.SleepReportDataPojo;
import com.indus.source.form.SleepSmsEmailData;
import com.indus.source.service.SkinSleepService;
import com.indus.user.service.RegisterServies;

@Controller
public class SkinAndSleepController {

	@Autowired
	private SkinSleepService skinsleepService;
	@Autowired
	private RegisterServies registerServies;

	static final Logger logger = Logger.getLogger("SkinAndSleepController.class");

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Skin/SkinReports", "/Skin/SkinReportSmsEmail", "/Skin/SkinSummaryReports",
			"/Skin/SkinSummaryAutomation", "/Sleep/SleepSummaryReports",
			"/Sleep/SleepSummaryAutomation" }, method = RequestMethod.GET)
	public String GetSkinReport(Model model, HttpServletRequest request) {

		String path = request.getServletPath();
		if (path.contains("/Skin/SkinReports")) {
			return "/Skin/SkinReports";
		} else if (path.contains("/Skin/SkinReportSmsEmail")) {
			List<Relation> getRelation = registerServies.getRelation();
			model.addAttribute("getRelation", getRelation);
			return "/Skin/SkinReportSmsEmail";
		} else if (path.contains("/Skin/SkinSummaryReports")) {
			return "/Skin/SkinSummaryReports";
		} else if (path.contains("/Skin/SkinSummaryAutomation")) {
			return "/Skin/SkinSummaryAutomation";
		} else if (path.contains("/Sleep/SleepSummaryReports")) {
			return "/Sleep/SleepSummaryReports";
		} else if (path.contains("/Sleep/SleepSummaryAutomation")) {
			return "/Sleep/SleepSummaryAutomation";
		}
		return "/Skin/SkinReports";

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Skin/getSkinReport.htm" }, method = RequestMethod.GET)
	@ResponseBody
	public String getSkinReport(@RequestParam("ReportLanguage") String language,
			@RequestParam("barcodeno") String barcodeno, HttpServletRequest request, HttpServletResponse response) {

		List<SkinReportDataPojo> SkinReportData = skinsleepService.getListOfSkinReportsData(language, barcodeno);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(SkinReportData);
	}

	@RequestMapping(value = { "/Skin/Reportencrypt" }, method = RequestMethod.GET)
	@ResponseBody
	public String Reportencrypt(@RequestParam("value") String value, HttpServletRequest request) {
		byte[] encryptArray = Base64.encodeBase64(value.getBytes());
		String encstr = null;
		try {
			encstr = new String(encryptArray, "UTF-8");
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		return encstr;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Skin/UpdateComments.htm" }, method = RequestMethod.GET)
	@ResponseBody
	public String updateComments(@RequestParam("comments") String comments,
			@RequestParam("barcodeno") String barcodeno) {
		String updateStatus = skinsleepService.updateComments(comments, barcodeno);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(updateStatus);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Skin/SendSMSForSkinReport")
	@ResponseBody
	public String SendSMSForSkinReport(@RequestParam("urlval") String urlval,
			@RequestParam("contact_number") String contact_number, HttpServletRequest request,
			HttpServletResponse response) {

		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Date currentdatetime = new Date();

		String postData = "";
		String retval = "Resp=";

		// SMS API Credentials
		String User = "indusplus";
		String passwd = "smsplus";
		// String contact_number = "9503981570";
		logger.info("contact_number=" + contact_number);

		String message = "Congratulations, Your DNAwise Skin Genetics Report is now available @ "
				+ "https://iconnect.indushealthplus.com/LMS/Skin/Sd?path=" + urlval + " "
				+ "Download the app to view the report. : "
				+ "https://www.indushealthplus.com/download-app.html Regards, Team Indus";

		logger.info("message=" + message);

		String sid = "INDUSP";
		String mtype = "N";
		String DR = "Y";

		try {
			postData += "User=" + URLEncoder.encode(User, "UTF-8") + "&passwd=" + passwd + "&mobilenumber="
					+ contact_number + "&message=" + URLEncoder.encode(message, "UTF-8") + "&sid=" + sid + "&mtype="
					+ mtype + "&DR=" + DR;

			URL url = new URL("http://smscountry.com/SMSCwebservice_Bulk.aspx");
			HttpURLConnection urlconnection = (HttpURLConnection) url.openConnection();

			urlconnection.setRequestMethod("POST");
			urlconnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
			urlconnection.setDoOutput(true);

			OutputStreamWriter out = new OutputStreamWriter(urlconnection.getOutputStream());
			out.write(postData);
			out.close();

			BufferedReader in = new BufferedReader(new InputStreamReader(urlconnection.getInputStream()));
			String decodedString;
			while ((decodedString = in.readLine()) != null) {
				retval += decodedString;

			}
			logger.info("Msg is sent from SMS API");

			in.close();

			logger.info(
					dateFormat.format(new Date()) + " - INSIDE END :: SMSSOF msg sent to Cell no: " + contact_number);
		} catch (Exception mex) {
			logger.info(" - INSIDE Catch :: SMSSOF msg sent to Cell no: " + contact_number);
			mex.printStackTrace();
			return "Failure";
		}

		return "SUCCESS";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Skin/sendEmailForSkinReport")
	@ResponseBody
	public String sendEmailForSkinReport(@RequestParam("barcodeno") String barcodeno,
			@RequestParam("langSms") String lang, @RequestParam("email_id") String email_id,
			@RequestParam("urlval") String file_name, @RequestParam("reportType") String reportType) {

		System.out.println("file_name=" + file_name);
		List<SkinReportDataPojo> SkinReportData = skinsleepService.getListOfSkinReportsData(lang, barcodeno);
		String name = null;
		for (SkinReportDataPojo skinReportData : SkinReportData) {
			name = skinReportData.getNAME();
		}
		// String email_id="pratiksha.patil@indushealthplus.com";
		Boolean mails = UtilityClass.callToSendEmail("SKIN_REPORT_EMAIL", file_name, email_id,
				"www.indushealthplus.com", barcodeno, name);

		return "SUCCESS";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Skin/getRevisedSkinReports")
	@ResponseBody
	public String getRevisedMedReports(@RequestParam("barcodeno") String barcodeno,
			@RequestParam("langSms") String lang) {
		String revisedBarcode = skinsleepService.getListOfSkinRevisedReportsData();
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(revisedBarcode);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Skin/updateSkinReportStatus")
	@ResponseBody
	public void updateSkinReportStatus(@RequestParam("barcode") String barcodeno,
			@RequestParam("comment") String comment) {

		skinsleepService.updateSkinReportStatus(barcodeno, comment);

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Skin/updateSmsSentReportStatus")
	@ResponseBody
	public void updateSmsSentReportStatus(@RequestParam("barcode") String barcodeno) {
		skinsleepService.updateSmsSentReportStatus(barcodeno);

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Skin/updateEmailSentReportStatus")
	@ResponseBody
	public String updateEmailSentReportStatus(@RequestParam("barcode") String barcode) {
		System.out.println("barcode=" + barcode);
		try {
			skinsleepService.updateEmailSentReportStatus(barcode);

			return "Email sent report status updated successfully.";
		} catch (Exception e) {

			return "Failed to update email sent report status.";
		}
	}

	@RequestMapping(value = { "/Skin/Sd" }, method = RequestMethod.GET)
	@ResponseBody
	public String OpenSkinPdf(@RequestParam("path") String barcodeno, @RequestParam("reportType") String reportType,
			HttpServletRequest request, HttpServletResponse response) {
		System.out.println("barcodeno=" + barcodeno);
		try {
			String language = "ENGLISH";
			String reportPath = null;
			byte[] dectryptArray = barcodeno.getBytes();
			byte[] decarray = Base64.decodeBase64(dectryptArray);
			String barcode = new String(decarray, "UTF-8");
			logger.info("Barcode No : " + barcodeno);
			List<SkinReportDataPojo> SkinReportData = skinsleepService.getListOfSkinReportsData(language, barcode);
			for (SkinReportDataPojo skinData : SkinReportData) {
				reportPath = skinData.getREPORT_LOC();
			}
			if (reportType.equalsIgnoreCase("v1")) {
				reportPath = "//172.16.1.252/Genetic_SFTP/DNAwise_SKIN_PDFREPORTS/" + barcode + "_SKIN.pdf";
			} else {
				reportPath = "//172.16.1.252/Genetic_SFTP/DNAwise_SKIN_PDFREPORTS/" + barcode + "_SKIN.pdf";
			}

			logger.info("REPORT_LOC : " + reportPath);
			File file = new File(reportPath);
			FileInputStream inputStream = new FileInputStream(file);
			byte[] buffer = new byte[8192];
			ByteArrayOutputStream baos = new ByteArrayOutputStream();

			int bytesRead;
			while ((bytesRead = inputStream.read(buffer)) != -1) {
				baos.write(buffer, 0, bytesRead);
			}
			response.setHeader("Content-Disposition", "inline; filename=\"" + file.getName() + "\"");
			response.setContentType("application/pdf");
			ServletOutputStream outputStream = response.getOutputStream();
			baos.writeTo(outputStream);
			outputStream.flush();
			outputStream.close();
			inputStream.close();
		} catch (Exception e) {
			logger.info("File reading exception" + e);
			e.printStackTrace();
			return "File not Found";
		}
		return "Success";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Skin/getAllSkinReportSmsEmailData.htm")
	@ResponseBody
	public String getAllSkinReportSmsEmailData(@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate, HttpServletRequest request) throws ParseException {

		List<SkinSmsEmailData> ReportData = skinsleepService.getAllSkinReportSmsEmailData(startdate, enddate);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ReportData);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Sleep/SleepReports", "/Sleep/SleepReportSmsEmail" }, method = RequestMethod.GET)
	public String GetSleepReport(Model model, HttpServletRequest request) {

		String path = request.getServletPath();
		if (path.contains("/Sleep/SleepReports")) {

			return "Sleep/SleepReports";
		} else if (path.contains("/Sleep/SleepReportSmsEmail")) {
			List<Relation> getRelation = registerServies.getRelation();
			model.addAttribute("getRelation", getRelation);
			return "Sleep/SleepReportSmsEmail";
		}
		return "/Sleep/SleepReports";

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Sleep/getSleepReport.htm" }, method = RequestMethod.GET)
	@ResponseBody
	public String getSleepReport(@RequestParam("ReportLanguage") String language,
			@RequestParam("barcodeno") String barcodeno, HttpServletRequest request, HttpServletResponse response) {

		List<SleepReportDataPojo> SleepReportData = skinsleepService.getListOfSleepReportsData(language, barcodeno);

		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(SleepReportData);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Sleep/SendSMSForSleepReport")
	@ResponseBody
	public String SendSMSForSleepReport(@RequestParam("urlval") String urlval,
			@RequestParam("contact_number") String contact_number, HttpServletRequest request,
			HttpServletResponse response) {
		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Date currentdatetime = new Date();

		String postData = "";
		String retval = "Resp=";

		// give all Parameters In String
		String User = "indusplus";
		String passwd = "smsplus";
		// String contact_number = "9503981570";
		logger.info("contact_number" + contact_number);

		// mobilenumber = "9423509008";

		String message = "Congratulations, Your DNAwise Sleep Genetics Report is now available @ https://iconnect.indushealthplus.com/LMS/Sleep/SLd?path="
				+ urlval + " "
				+ "Download the app to view the report. : https://www.indushealthplus.com/download-app.html Regards, Team Indus";
		logger.info("message" + message);
		String sid = "INDUSP";
		String mtype = "N";
		String DR = "Y";

		try {

			postData += "User=" + URLEncoder.encode(User, "UTF-8") + "&passwd=" + passwd + "&mobilenumber="
					+ contact_number + "&message=" + URLEncoder.encode(message, "UTF-8") + "&sid=" + sid + "&mtype="
					+ mtype + "&DR=" + DR;

			URL url = new URL("http://smscountry.com/SMSCwebservice_Bulk.aspx");
			// URL url = new URL("http://www.smscountry.com/index.aspx");

			HttpURLConnection urlconnection = (HttpURLConnection) url.openConnection();

			urlconnection.setRequestMethod("POST");
			urlconnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
			urlconnection.setDoOutput(true);

			OutputStreamWriter out = new OutputStreamWriter(urlconnection.getOutputStream());

			out.write(postData);

			out.close();

			BufferedReader in = new BufferedReader(new InputStreamReader(urlconnection.getInputStream()));
			String decodedString;

			while ((decodedString = in.readLine()) != null) {
				retval += decodedString;
			}
			logger.info("Msg is sent from SMS Api");

			in.close();
			Date DateTime = new Date();
			logger.info(
					dateFormat.format(DateTime) + "-" + "INSIDE END :: SMSSOF msg sent to Cell no:" + contact_number);
		} catch (Exception mex) {
			logger.info("-" + "INSIDE Catch :: SMSSOF msg sent to Cell no:" + contact_number);
			mex.printStackTrace();
			return "Failure";
		}

		return "SUCCESS";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Sleep/sendEmailForSleepReport")
	@ResponseBody
	public String sendEmailForSleepReport(@RequestParam("barcodeno") String barcodeno,
			@RequestParam("langSms") String lang, @RequestParam("email_id") String email_id,
			@RequestParam("urlval") String file_name, @RequestParam("reportType") String reportType) {

		List<SleepReportDataPojo> SleepReportData = skinsleepService.getListOfSleepReportsData(lang, barcodeno);
		String name = null;
		for (SleepReportDataPojo sleepReportData : SleepReportData) {
			name = sleepReportData.getNAME();
		}
		// String email_id="qa@indushealthplus.com";
		// String email_id="pratiksha.patil@indushealthplus.com";
		Boolean mails = UtilityClass.callToSendEmail("SLEEP_REPORT_EMAIL", file_name, email_id,
				"www.indushealthplus.com", barcodeno, name);
		return "SUCCESS";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Sleep/updateSleepReportStatus")
	@ResponseBody
	public String updateSleepReportStatus(@RequestParam("barcode") String barcodeno,
			@RequestParam("comment") String comment) {
		String revisedBarcode = skinsleepService.updateSleepReportStatus(barcodeno, comment);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(revisedBarcode);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Sleep/updateSleepSmsSentReportStatus")
	@ResponseBody
	public void updateSleepSmsSentReportStatus(@RequestParam("barcode") String barcodeno) {
		skinsleepService.updateSleepSmsSentReportStatus(barcodeno);

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Sleep/updateSleepEmailSentReportStatus")
	@ResponseBody
	public String updateSleepEmailSentReportStatus(@RequestParam("barcode") String barcode) {
		try {
			skinsleepService.updateSleepEmailSentReportStatus(barcode);

			return "Email sent report status updated successfully.";
		} catch (Exception e) {

			return "Failed to update email sent report status.";
		}
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Sleep/UpdateSleepComments.htm" }, method = RequestMethod.GET)
	@ResponseBody
	public String UpdateSleepComments(@RequestParam("comments") String comments,
			@RequestParam("barcodeno") String barcodeno, HttpServletRequest request, HttpServletResponse response) {
		String updatestatus = skinsleepService.UpdateSleepComments(comments, barcodeno);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(updatestatus);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Sleep/getRevisedSleepReports")
	@ResponseBody
	public String getRevisedSleepReports(@RequestParam("barcodeno") String barcodeno,
			@RequestParam("langSms") String lang) {
		String revisedBarcode = skinsleepService.getListOfSleepRevisedReportsData();
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(revisedBarcode);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Sleep/getAllSleepReportSmsEmailData.htm")
	@ResponseBody
	public String getAllSleepReportSmsEmailData(@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate, HttpServletRequest request) throws ParseException {

		List<SleepSmsEmailData> ReportData = skinsleepService.getAllSleepReportSmsEmailData(startdate, enddate);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ReportData);
	}

	@RequestMapping(value = { "/Sleep/SLd" }, method = RequestMethod.GET)
	@ResponseBody
	public String OpenSleepPdf(@RequestParam("path") String barcodeno, @RequestParam("reportType") String reportType,
			HttpServletRequest request, HttpServletResponse response) {

		try {
			String language = "ENGLISH";
			String reportPath = null;
			byte[] dectryptArray = barcodeno.getBytes();
			byte[] decarray = Base64.decodeBase64(dectryptArray);
			String barcode = new String(decarray, "UTF-8");
			logger.info("Barcode No : " + barcode);

			List<SkinReportDataPojo> SkinReportData = skinsleepService.getListOfSkinReportsData(language, barcode);
			for (SkinReportDataPojo skinData : SkinReportData) {
				reportPath = skinData.getREPORT_LOC();
			}
			if (reportType.equalsIgnoreCase("v1")) {
				reportPath = "//172.16.1.252/Genetic_SFTP/DNAwise_SLEEP_PDFREPORTS/" + barcode + "_SLEEP.pdf";
			} else {
				reportPath = "//172.16.1.252/Genetic_SFTP/DNAwise_SLEEP_PDFREPORTS/" + barcode + "_SLEEP.pdf";
			}

			logger.info("REPORT_LOC : " + reportPath);
			File file = new File(reportPath);
			FileInputStream inputStream = new FileInputStream(file);
			byte[] buffer = new byte[8192];
			ByteArrayOutputStream baos = new ByteArrayOutputStream();

			int bytesRead;
			while ((bytesRead = inputStream.read(buffer)) != -1) {
				baos.write(buffer, 0, bytesRead);
			}
			response.setHeader("Content-Disposition", "inline; filename=\"" + file.getName() + "\"");
			response.setContentType("application/pdf");
			ServletOutputStream outputStream = response.getOutputStream();
			baos.writeTo(outputStream);
			outputStream.flush();
			outputStream.close();
			inputStream.close();
		} catch (Exception e) {
			logger.info("File reading exception" + e);
			e.printStackTrace();
			return "File not Found";
		}
		return "Success";
	}

	@RequestMapping(value = { "/Sleep/SleepReportencrypt" }, method = RequestMethod.GET)
	@ResponseBody
	public String SleepReportencrypt(@RequestParam("value") String value, HttpServletRequest request) {
		byte[] encryptArray = Base64.encodeBase64(value.getBytes());
		String encstr = null;
		try {
			encstr = new String(encryptArray, "UTF-8");
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		return encstr;
	}

	@RequestMapping(value = { "/skin/testconnection" })
	@ResponseBody
	public String dbConnectionTest() {

		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			conn = DatabaseConnection.bioinfoDbCon();

			String query = "UPDATE GENETICS_SKIN_REPORT_LOC SET COMMENTS ='aaaa',REPORT_ACCEPT_REJECT = 'Reject',UPDATED_BY ='admin',DATE_OF_ACCEPT_REJECT=systimestamp WHERE BARCODE_ID ='IHP230011352'";
			PreparedStatement prepareStatement = conn.prepareStatement(query);
			int executeUpdate = prepareStatement.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return "Success";
	}

	@RequestMapping(value = { "/Skin/skinsleepSummaryData" }, method = RequestMethod.POST)
	@ResponseBody
	public ModelAndView skinSleepSummaryDataSave(@RequestParam("beneficiaryId") String beneficiaryId,
			@RequestParam("reportType") String reportType,
			@RequestParam("skinRecommedations") String skinRecommedations,
			@RequestParam("dietRecommendations") String dietRecommendations,
			@RequestParam("conditions") String conditions,
			@RequestParam("lifeStyleRecommendations") String lifeStyleRecommendations,
			@RequestParam("skinOrSleep") String skinOrSleep, @RequestParam("generalSkinCare") String generalSkinCare,
			@RequestParam("integratedActionPlans") String integratedActionPlans,
			@RequestParam("additionaRemarks") String additionaRemarks,
			@RequestParam("clinicalHistory") String clinicalHistory, @RequestParam("familyHistory") String familyHistory
	/* @RequestParam("brandName") String brandName */) {

		System.out.println("clinicalHistory=" + clinicalHistory);
		System.out.println("familyHistory=" + familyHistory);
		String status = "insert";
		GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo = new GeneticsSkinAndSleepSummaryPojo();

		if (reportType.equalsIgnoreCase("skin")) {
			if (status.equalsIgnoreCase("insert")) {
				try {
					skinsleepService.deleleExistingSkinData(beneficiaryId);
					geneticsSkinAndSleepSummaryPojo = skinsleepService.getBeneficiaryDetails(beneficiaryId);
					GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummary = skinsleepService.skinSummaryDataSave(
							beneficiaryId, reportType, skinRecommedations, dietRecommendations, conditions,
							lifeStyleRecommendations, skinOrSleep, generalSkinCare, integratedActionPlans,
							additionaRemarks, clinicalHistory, familyHistory, geneticsSkinAndSleepSummaryPojo);
					geneticsSkinAndSleepSummary.setClientReportType("skin");
					if (beneficiaryId.isEmpty()) {
						return new ModelAndView("exportSkinSleepSummaryReport", "skinSleepSummaryData", "not exist");
					} else {
						return new ModelAndView("exportSkinSleepSummaryReport", "skinSleepSummaryData",
								geneticsSkinAndSleepSummary);
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		} else { // this else part is for sleep report

		}
		return new ModelAndView("exportSkinSleepSummaryReport", "skinSleepSummaryData", "not exist");
	}

	@RequestMapping(value = { "/Skin/checkSkinSleepSummaryData" }, method = RequestMethod.POST)
	@ResponseBody
	public String skinSleepSummaryDataSave(@RequestParam("beneficiaryId") String beneficiaryId,
			@RequestParam("reportType") String reportType) {
		System.out.println("beneficiaryId=" + beneficiaryId);
		System.out.println("reportType=" + reportType);
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String beneficiaryID = "NA";
		try {
			conn = DatabaseConnection.bioinfoDbCon();

			String query = "SELECT DSCI.BENEFICIARY_ID FROM DNAWISE_SKIN_CLIENT_INFO DSCI JOIN GENETICS_SKIN_REPORT_LOC GSRL ON (DSCI.BENEFICIARY_ID = GSRL.BENEFICIARY_ID) WHERE DSCI.BENEFICIARY_ID='"
					+ beneficiaryId + "'";
			ps = conn.prepareStatement(query);
			rs = ps.executeQuery();
			if (rs.next()) {
				beneficiaryID = rs.getString("BENEFICIARY_ID") != null ? rs.getString("BENEFICIARY_ID") : "NA";
			}
			if (beneficiaryID.equals(beneficiaryId)) {
				return "success";
			} else {
				return "failure";
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				rs.close();
				ps.close();
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return "failure";
	}

	@RequestMapping("/Skin/GetSkinSummaryReportfilename")
	@ResponseBody
	public String GetSkinSummaryReportfilename(@RequestParam("beneficiaryId") String beneficiaryId,
			@RequestParam("reportType") String reportType) {
		System.out.println("beneficiaryId=" + beneficiaryId);
		System.out.println("reportType=" + reportType);
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String path = "NA";
		try {
			conn = DatabaseConnection.bioinfoDbCon();

			String query = "SELECT DSCI.BARCODE_ID, DSCI.BENEFICIARY_NAME FROM DNAWISE_SKIN_CLIENT_INFO DSCI JOIN GENETICS_SKIN_REPORT_LOC GSRL ON (DSCI.BENEFICIARY_ID = GSRL.BENEFICIARY_ID) WHERE DSCI.BENEFICIARY_ID='"
					+ beneficiaryId + "'";
			ps = conn.prepareStatement(query);
			rs = ps.executeQuery();
			if (rs.next()) {
				String barcode = rs.getString("BARCODE_ID");
				String name = rs.getString("BENEFICIARY_NAME");
				path = "D://" + barcode + "_" + name + "_SkinSummary.pdf";
				logger.info("path="+path);
				return path;
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				rs.close();
				ps.close();
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return "No File Found!";
	}

	@RequestMapping(value = { "/Skin/readSummaryPdf" }, method = RequestMethod.GET)
	public void readSummaryPdf(@RequestParam("pdfFileName") String pdfFileName, HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		try {
			File file = new File(pdfFileName);
			FileInputStream inputStream = new FileInputStream(file);
			byte[] buffer = new byte[8192];
			ByteArrayOutputStream baos = new ByteArrayOutputStream();

			int bytesRead;
			while ((bytesRead = inputStream.read(buffer)) != -1) {
				baos.write(buffer, 0, bytesRead);
			}
			response.setHeader("Content-Disposition", "inline; filename=\"" + file.getName() + "\"");
			response.setContentType("application/pdf");
			ServletOutputStream outputStream = response.getOutputStream();
			baos.writeTo(outputStream);
			outputStream.flush();
			outputStream.close();
			inputStream.close();
		} catch (Exception e) {
			logger.info("File reading exception" + e);
		}
	}

	@SuppressWarnings("unchecked")
	@RequestMapping(value = { "/Sleep/checkSleepSummaryData" }, method = RequestMethod.GET)
	@ResponseBody
	public String checkAndGetSleepSummaryData(@RequestParam("beneficiaryId") String beneficiaryId,
			@RequestParam("reportType") String reportType) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String beneficiaryID = "NA";
		try {
			conn = DatabaseConnection.bioinfoDbCon();

			String query = "SELECT DSCI.BENEFICIARY_ID FROM DNAWISE_SLEEP_CLIENT_INFO DSCI JOIN GENETICS_SLEEP_REPORT_LOC GSRL ON (DSCI.BENEFICIARY_ID = GSRL.BENEFICIARY_ID) WHERE DSCI.BENEFICIARY_ID='"
					+ beneficiaryId + "'";
			ps = conn.prepareStatement(query);
			rs = ps.executeQuery();
			if (rs.next()) {
				beneficiaryID = rs.getString("BENEFICIARY_ID") != null ? rs.getString("BENEFICIARY_ID") : "NA";
			}
			if (beneficiaryID.equals(beneficiaryId)) {
				return "success";
			} else {
				return "failure";
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				rs.close();
				ps.close();
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return "failure";
	}

	@RequestMapping("Sleep/getCondtions")
	@ResponseBody
	public String getRelation() {
		List<String> listCondtions = skinsleepService.listCondtionsObjects();

		String conditionsData = UtilityClass.convertorJson(listCondtions);
		return conditionsData;
	}

	@RequestMapping(value = { "/Sleep/sleepSummaryData" }, method = RequestMethod.POST)
	@ResponseBody
	public ModelAndView sleepSummaryData(@RequestParam("beneficiaryId") String beneficiaryId,
			@RequestParam("lifestylerecommendations") String lifestylerecommendations,
			@RequestParam("sleeprecommendations") String sleeprecommendations,
			@RequestParam("dietrecommendations") String dietrecommendations,
			@RequestParam("conditionsRecommendations_json") String conditionsRecommendations_json,
			@RequestParam("generalrecommendations") String generalrecommendations,
			@RequestParam("chronotype") String chronotype, @RequestParam("clinicalHistory") String clinicalHistory,
			@RequestParam("familyHistory") String familyHistory) throws SQLException {

		skinsleepService.deleleExistingSleepData(beneficiaryId);
		GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo = skinsleepService
				.getBeneficiaryDetailsForSleep(beneficiaryId);
		GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummary = skinsleepService.sleepSummaryDataSave(
				beneficiaryId, lifestylerecommendations, sleeprecommendations, dietrecommendations,
				generalrecommendations, conditionsRecommendations_json, chronotype, clinicalHistory, familyHistory,
				geneticsSkinAndSleepSummaryPojo);

		geneticsSkinAndSleepSummary.setClientReportType("sleep");

		if (beneficiaryId.isEmpty()) {
			return new ModelAndView("exportSleepSummaryReport", "skinSleepSummaryData", "not exist");
		} else {
			return new ModelAndView("exportSleepSummaryReport", "skinSleepSummaryData", geneticsSkinAndSleepSummary);
		}
	}

	@RequestMapping(value = { "/Sleep/GetSleepSummaryReportfilename" }, method = RequestMethod.POST)
	@ResponseBody
	public String GetSleepSummaryReportfilename(@RequestParam("beneficiaryId") String beneficiaryId) {

		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String path = "NA";
		try {
			conn = DatabaseConnection.bioinfoDbCon();

			String query = "SELECT DSCI.BARCODE_ID, DSCI.BENEFICIARY_NAME FROM DNAWISE_SLEEP_CLIENT_INFO DSCI JOIN GENETICS_SLEEP_REPORT_LOC GSRL ON (DSCI.BENEFICIARY_ID = GSRL.BENEFICIARY_ID) WHERE DSCI.BENEFICIARY_ID='"
					+ beneficiaryId + "'";
			ps = conn.prepareStatement(query);
			rs = ps.executeQuery();
			if (rs.next()) {
				String barcode = rs.getString("BARCODE_ID");
				String name = rs.getString("BENEFICIARY_NAME");
				path = "D://" + barcode + "_" + name + "_SleepSummary.pdf";
				logger.info("path="+path);
				return path;
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				rs.close();
				ps.close();
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return "No File Found!";
	}

	@RequestMapping(value = { "/Sleep/readSleepSummaryPdf" }, method = RequestMethod.GET)
	public void readSleepSummaryPdf(@RequestParam("pdfFileName") String pdfFileName, HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		try {
			File file = new File(pdfFileName);
			FileInputStream inputStream = new FileInputStream(file);
			byte[] buffer = new byte[8192];
			ByteArrayOutputStream baos = new ByteArrayOutputStream();

			int bytesRead;
			while ((bytesRead = inputStream.read(buffer)) != -1) {
				baos.write(buffer, 0, bytesRead);
			}
			response.setHeader("Content-Disposition", "inline; filename=\"" + file.getName() + "\"");
			response.setContentType("application/pdf");
			ServletOutputStream outputStream = response.getOutputStream();
			baos.writeTo(outputStream);
			outputStream.flush();
			outputStream.close();
			inputStream.close();
		} catch (Exception e) {
			logger.info("File reading exception" + e);
		}
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Sleep/checkSleepSummaryReportExistence" }, method = RequestMethod.GET)
	@ResponseBody
	public String checkSummaryReportExistence(@RequestParam("beneficiary_id") String beneficiary_id,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {
		System.out.println("beneficiary_id=" + beneficiary_id);
		String data = skinsleepService.checkSleepSummaryReportExistence(beneficiary_id, version_type);
		return data;
	}

	@RequestMapping(value = "/Sleep/getSleepGeneralRecommendations", method = RequestMethod.GET)
	@ResponseBody
	public String getSleepGeneralRecommendations() {
		List<String> sleepGeneralRecommendations = skinsleepService.getSleepGeneralRecommendations();
		return new Gson().toJson(sleepGeneralRecommendations);
	}

	@RequestMapping(value = "/Sleep/getMicronutrient", method = RequestMethod.GET)
	@ResponseBody
	public String getMicronutrient(@RequestParam("chronotype") String chronotype) {
		System.out.println("chronotype=" + chronotype);

		List<String> micronutrientDetails = skinsleepService.getMicronutrientByChronotype(chronotype);

		Map<String, Object> response = new HashMap<>();
		response.put("chronotype", chronotype);
		response.put("micronutrients", micronutrientDetails);

		return new Gson().toJson(response);
	}

	@RequestMapping(value = "/Sleep/getConditionRecommendations", method = RequestMethod.GET)
	@ResponseBody
	public String getConditionRecommendations(@RequestParam("conditions") String conditions) {
		System.out.println("conditions=" + conditions);

		List<String> conditionsDetails = skinsleepService.getConditionRecommendations(conditions);

		Map<String, Object> response = new HashMap<>();
		response.put("conditions", conditions);
		response.put("conditionsDetails", conditionsDetails);

		return new Gson().toJson(response);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/Sleep/getPersonalDetails", method = RequestMethod.GET)
	@ResponseBody
	public String getPersonalDetails(@RequestParam("beneficiary_id") String beneficiary_id,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {

		List<SleepReportDataPojo> listOfPersonalDetails = skinsleepService.getPersonalDetails(beneficiary_id,
				version_type);

		SleepReportDataPojo personalDetail = listOfPersonalDetails != null && !listOfPersonalDetails.isEmpty()
				? listOfPersonalDetails.get(0)
				: new SleepReportDataPojo();

		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(personalDetail);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/Sleep/getResultByBenificiary", method = RequestMethod.GET)
	@ResponseBody
	public String getResultByBenificiary(@RequestParam("beneficiary_id") String beneficiaryId,
			@RequestParam("version_type") String versionType, HttpServletRequest request) {

		List<String> result = skinsleepService.getSleepResultByBenificiary(beneficiaryId, versionType);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(result);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/Sleep/getBenificiaryResult", method = RequestMethod.GET)
	@ResponseBody
	public String getBenificiaryResult(@RequestParam("beneficiary_id") String beneficiaryId,
			@RequestParam("version_type") String versionType, HttpServletRequest request) {

		List<Map<String, String>> result = skinsleepService.getBenificiaryResult(beneficiaryId, versionType);

		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(result);
	}

	@RequestMapping(value = { "/Sleep/saveSleepSummaryData" }, method = RequestMethod.POST)
	@ResponseBody
	public ModelAndView saveSleepSummaryData(@RequestParam("beneficiaryId") String beneficiaryId,
			@RequestParam("lifestylerecommendations") String lifestylerecommendations,
			@RequestParam("sleeprecommendations") String sleeprecommendations,
			@RequestParam("dietrecommendations") String dietrecommendations,
			@RequestParam("conditionsRecommendations_json") String conditionsRecommendations_json,
			@RequestParam("generalrecommendations") String generalrecommendations,
			@RequestParam("chronotype") String chronotype, 
			@RequestParam("clinicalHistory") String clinicalHistory,
			@RequestParam("familyHistory") String familyHistory,
			@RequestParam("reportType") String reportType,
			@RequestParam("brandName") String brandName) 
					throws SQLException 
	{
        System.out.println("familyHistoryy="+familyHistory);
        System.out.println("brandName="+brandName);
        System.out.println("reportType="+reportType);
		skinsleepService.deleleExistingSleepData(beneficiaryId);
		GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo = skinsleepService
				.getBeneficiaryDetailsForSleep(beneficiaryId);
		GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummary = skinsleepService.saveSleepSummaryData(
				beneficiaryId, lifestylerecommendations, sleeprecommendations, dietrecommendations,
				generalrecommendations, conditionsRecommendations_json, chronotype, clinicalHistory, familyHistory, geneticsSkinAndSleepSummaryPojo);

		geneticsSkinAndSleepSummary.setClientReportType("sleep");
		 ModelAndView modelAndView = new ModelAndView();
		 if (beneficiaryId.isEmpty()) {
		        modelAndView.setViewName("exportSleepSummaryReportAutomation");
		        modelAndView.addObject("skinSleepSummaryData", "not exist");
		        modelAndView.addObject("brandName", brandName); 
		    } else {
		        // Select view based on brand
		        if (brandName.equalsIgnoreCase("Aqua Medical Laboratories")) {
		            modelAndView.setViewName("exportSleepSummaryReportAutomation_AQUA");
		        } else if (brandName.equalsIgnoreCase("GSI")) {
		            modelAndView.setViewName("exportSleepSummaryReportAutomation_GSI");
		        } else {
		            modelAndView.setViewName("exportSleepSummaryReportAutomation");
		        }

		        // Add objects to the model
		        modelAndView.addObject("skinSleepSummaryData", geneticsSkinAndSleepSummary);
		        modelAndView.addObject("brandName", brandName);
		    }

		    return modelAndView;
	}


	

	/**************************************
	 * SKIN SUMMARY
	 *****************************************/
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Skin/checkSkinSummaryReportExistence" }, method = RequestMethod.GET)
	@ResponseBody
	public String checkSkinReportExistence(@RequestParam("beneficiary_id") String beneficiary_id,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {
		System.out.println("beneficiary_id=" + beneficiary_id);
		String data = skinsleepService.checkSkinSummaryReportExistence(beneficiary_id, version_type);
		return data;
	}

	@RequestMapping(value = "/Skin/getSkinAdditionalRemark", method = RequestMethod.GET)
	@ResponseBody
	public String getSkinAdditionalRemark() {
		List<String> skinAdditionalRemark = skinsleepService.getSkinAdditionalRemark();
		return new Gson().toJson(skinAdditionalRemark);
	}

	@RequestMapping(value = "/Skin/getGeneralSkincare", method = RequestMethod.GET)
	@ResponseBody
	public String getGeneralSkincare() {
		List<String> skinGeneralSkincare = skinsleepService.getGeneralSkincare();
		return new Gson().toJson(skinGeneralSkincare);
	}

	@RequestMapping(value = "/Skin/getIntegratedActionPlanforRiskConditions", method = RequestMethod.GET)
	@ResponseBody
	public String getIntegratedActionPlanforRiskConditions() {
		List<String> integratedActionPlanforRiskConditions = skinsleepService
				.getIntegratedActionPlanforRiskConditions();
		return new Gson().toJson(integratedActionPlanforRiskConditions);
	}

	@RequestMapping(value = "/Skin/getSkinConditions", method = RequestMethod.GET)
	@ResponseBody
	public String getSkinConditions(@RequestParam("beneficiary_id") String beneficiary_id,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {
		List<String> skinConditions = skinsleepService.getSkinConditions(beneficiary_id, version_type);
		return new Gson().toJson(skinConditions);
	}

	@RequestMapping(value = "/Skin/getSkinConsultation", method = RequestMethod.GET)
	@ResponseBody
	public String getSkinConsultation() {
		List<String> skinConsultation = skinsleepService.getSkinConsultation();
		return new Gson().toJson(skinConsultation);
	}

	@RequestMapping(value = "/Skin/getSkinCareBased", method = RequestMethod.GET)
	@ResponseBody
	public String getSkinCareBased() {
		List<String> skinCareBased = skinsleepService.getSkinCareBased();
		return new Gson().toJson(skinCareBased);
	}

	@RequestMapping(value = "/Skin/getSkinRecommendations", method = RequestMethod.GET)
	@ResponseBody
	public String getSkinRecommendations() {
		List<String> skinRecommendations = skinsleepService.getSkinRecommendations();
		return new Gson().toJson(skinRecommendations);
	}

	@RequestMapping(value = "/Skin/getDietRecommendations", method = RequestMethod.GET)
	@ResponseBody
	public String getDietRecommendations() {
		List<String> dietRecommendations = skinsleepService.getDietRecommendations();
		return new Gson().toJson(dietRecommendations);
	}


	
	
	@RequestMapping(value = { "/Skin/saveSkinSummaryData" }, method = RequestMethod.POST)
	@ResponseBody
	public ModelAndView SkinSummaryData_Save(
	        @RequestParam("beneficiaryId") String beneficiaryId,
	        @RequestParam("reportType") String reportType,
	        @RequestParam("skinRecommedations") String skinRecommedations,
	        @RequestParam("dietRecommendations") String dietRecommendations,
	        @RequestParam("conditions") String conditions,
	        @RequestParam("lifeStyleRecommendations") String lifeStyleRecommendations,
	        @RequestParam("skinOrSleep") String skinOrSleep,
	        @RequestParam("generalSkinCare") String generalSkinCare,
	        @RequestParam("integratedActionPlans") String integratedActionPlans,
	        @RequestParam("additionaRemarks") String additionaRemarks,
	        @RequestParam("clinicalHistory") String clinicalHistory,
	        @RequestParam("familyHistory") String familyHistory,
	        @RequestParam("brandName") String brandName // ✅
	) {
	    System.out.println("clinicalHistory=" + clinicalHistory);
	    System.out.println("familyHistory=" + familyHistory);
	    System.out.println("brandName=" + brandName);

	    String status = "insert";
	    GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo = new GeneticsSkinAndSleepSummaryPojo();

	    if (reportType.equalsIgnoreCase("skin")) {
	        if (status.equalsIgnoreCase("insert")) {
	            try {
	                skinsleepService.deleleExistingSkinData(beneficiaryId);
	                geneticsSkinAndSleepSummaryPojo = skinsleepService.getBeneficiaryDetails(beneficiaryId);
                    
	                GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummary = skinsleepService.SaveskinSummaryData(
	                        beneficiaryId,
	                        reportType,
	                        skinRecommedations,
	                        dietRecommendations,
	                        conditions,
	                        lifeStyleRecommendations,
	                        skinOrSleep,
	                        generalSkinCare,
	                        integratedActionPlans,
	                        additionaRemarks,
	                        clinicalHistory,
	                        familyHistory,
	                        geneticsSkinAndSleepSummaryPojo
	                );

	                geneticsSkinAndSleepSummary.setClientReportType("skin");

	                if (beneficiaryId.isEmpty()) {
	                    return new ModelAndView("exportSkinReportAutomation", "skinSleepSummaryData", "not exist");
	                } else {
	                    // ✅ Switch-case to select appropriate PDF view
	                    String viewName;
	                
	                    if (brandName != null && brandName.equalsIgnoreCase("gsi")) {
							viewName = "exportSkinReportAutomation_GSI";
						} else if (brandName != null && brandName.equalsIgnoreCase("avisa")) {
							viewName = "exportSkinReportAutomation_AVISA";
						} else if (brandName != null && brandName.equalsIgnoreCase("Aqua Medical Laboratories")) {
							viewName = "exportSkinReportAutomation_AQUA";
						} else {
							viewName = "exportSkinReportAutomation";
						}
	                    
	                    String product = skinsleepService.getProductByBrandName(brandName);
	                    System.out.println("product="+product);
	                    //ProductDetails product = skinsleepService.getProductByBrandName(brandName);
	                    ModelAndView modelAndView = new ModelAndView(viewName);
	                    modelAndView.addObject("skinSleepSummaryData", geneticsSkinAndSleepSummary);
	                    modelAndView.addObject("brandName", brandName);
	                    modelAndView.addObject("productName", product); 
	                    return modelAndView;
	                }

	            } catch (Exception e) {
	                e.printStackTrace();
	            }
	        }
	    }

	    return new ModelAndView("exportSkinSleepSummaryReport", "skinSleepSummaryData", "not exist");
	}
	@RequestMapping(value = { "/Skin/getClinicalHistory" }, method = RequestMethod.GET)
	@ResponseBody
	public String getClinicalHistory(
	        @RequestParam("action") String action,
	        @RequestParam("beneficiaryId") String beneficiaryId) {

	    Map<String, Object> response = new HashMap<>();

	    String clinicalHistory = skinsleepService.getClinicalHistory(beneficiaryId);
	    response.put("clinicalHistory", clinicalHistory != null ? clinicalHistory : "");
	    return new Gson().toJson(clinicalHistory);
	    
	}
	@RequestMapping(value = { "/Skin/getFamilyHistory" }, method = RequestMethod.GET)
	@ResponseBody
	public String getFamilyHistory(
	        @RequestParam("action") String action,
	        @RequestParam("beneficiaryId") String beneficiaryId) {

	    Map<String, Object> response = new HashMap<>();

	    String familyHistory = skinsleepService.getFamilyHistory(beneficiaryId);
	    response.put("familyHistory", familyHistory != null ? familyHistory : "");
	    return new Gson().toJson(familyHistory);
	    
	}

}
