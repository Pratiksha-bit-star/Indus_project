package com.indus.source.controller;

import java.util.List;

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

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.indus.source.form.GeneReportDataPojo;
import com.indus.source.service.GeneticOtherLabService;

@Controller
public class GeneticsOtherLabController {
	static final Logger logger = Logger.getLogger("GeneticsOtherLabController.class");

	@Autowired
	private GeneticOtherLabService geneticOtherLabService;

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/GeneticsOtherLabReports/LabReports" }, method = RequestMethod.GET)
	public String GetGeneticeReport(Model model, HttpServletRequest request) {
		String path = request.getServletPath();
		if (path.contains("/GeneticsOtherLabs/GeneticsReports")) {
			return "/GeneticsOtherLabReports/LabReports";
		}
		return "/GeneticsOtherLabReports/LabReports";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/GeneticsOtherLabReports/getAllLabGeneticsReport.htm")
	@ResponseBody
	public String getAllLabGeneticsReport(@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate, @RequestParam("ReportStatusLanguage") String language,
			@RequestParam("reportStatus") String reportStatus, @RequestParam("version_type") String version_type,
			@RequestParam("lab_name") String lab_name, HttpServletRequest request) {

		List<GeneReportDataPojo> ReportData = geneticOtherLabService.getListOfLabReportStatusForGSI(startdate, enddate,
				language, reportStatus, version_type, lab_name);

		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ReportData);
	}

}
