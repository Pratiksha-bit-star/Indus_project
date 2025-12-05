package com.indus.source.controller;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.Principal;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import jcifs.smb.NtlmPasswordAuthentication;
import org.apache.log4j.Logger;
import org.codehaus.jackson.JsonProcessingException;
import org.codehaus.jackson.map.ObjectMapper;
import org.hibernate.SessionFactory;
import org.json.JSONException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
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
import com.indus.constant.SftpLogger;
import com.indus.security.CRMUser;
import com.indus.source.form.GeneCounselingReportPojo;
import com.indus.source.form.GeneCounselingSummaryReportDataPojo;
import com.indus.source.form.GeneCounselingSummaryStaticDataPojo;
import com.indus.source.form.GeneNutriPanelStaticDataPojo;
import com.indus.source.form.GeneRecommendationDataComparatoer;
import com.indus.source.form.GeneReportDataPojo;
import com.indus.source.form.GeneReportDataPojoComparatoer;
import com.indus.source.form.GeneSummaryReportDataPojoComparatoer;
import com.indus.source.form.GeneHealthPanelStaticDataPojo;
import com.indus.source.form.GeneSummaryReportPojo;
import com.indus.source.form.IhpGeneNutriResult;
import com.indus.source.form.MEDNAwiseSmsEmailData;
import com.indus.source.form.MEDNAwiseSumaryReportPojo;
import com.indus.source.form.MaUserTrack;
import com.indus.source.form.MedGeneExportPojo;
import com.indus.source.form.MedReportDataPojo;
import com.indus.source.form.NutriSummaryMaster;
import com.indus.source.form.PersonalDetailsPojo;
import com.indus.source.form.Relation;
import com.indus.source.form.TargetObjective;
import com.indus.source.service.GeneticService;
import com.indus.source.service.MEDNAwiseService;
import com.indus.source.service.SourceService;
import com.indus.user.service.RegisterServies;
import com.itextpdf.text.log.SysoCounter;
import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.SftpATTRS;

import org.apache.commons.codec.binary.Base64;
import com.indus.source.form.GeneHindiRefStaticDataPojo;
import com.indus.source.form.GeneFoodSourcesStaticDataPojo;
import com.indus.source.form.GeneGlossaryStaticDataPojo;
import com.indus.source.form.GeneSummaryAutoMasterDataPojo;

@Controller
public class GeneticController {
	@Autowired
	private GeneticService geneticService;
	@Autowired
	private SourceService contactService;
	@Autowired
	private MEDNAwiseService medService;
	@Autowired
	private RegisterServies registerServies;
	static final Logger logger = Logger.getLogger("GeneticController.class");

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/GeneticsReportsSmsEmail", "/Genetics/GeneticsReports",
			"/Genetics/GeneticsGlobeReports", "/Genetics/GeneHealthPanelDataMaster",
			"/Genetics/GeneNutriPanelDataMaster", "/Genetics/GeneCounselingSummaryMaster",
			"/Genetics/GeneSummaryReportMaster", "/Genetics/GeneticsSummaryReports", "/Genetics/GeneticsBulkProcessing",
			"/Genetics/SummaryAutomation", "/Genetics/NewSummaryAutomation", "/Genetics/SummaryReportsSmsEmail",
			"/Genetics/GeneSummaryAutoMaster", "/Genetics/GeneCustomerEmailIdUpdate", "/Genetics/MEDNAwiseReports",
			"/Genetics/MEDNAwiseSummaryReports", "/Genetics/MEDNAwiseReportSmsEmail",
			"/Genetics/MednawiseSummaryAutomation", "/Genetics/MEDNAwiseSummaryReportSmsEmail",
			"/Genetics/MednawiseSummaryReports", "/Genetics/GeneExportData","/Genetics/Summary",
			"/Genetics/MednawiseResearchReport","/Genetics/MednawiseCustSummaryAutomation" }, method = RequestMethod.GET)
	public String GetGeneticeReport(Model model, HttpServletRequest request) {
		String path = request.getServletPath();
		if (path.contains("/Genetics/GeneticsReportsSmsEmail")) {
			return "/Genetics/GeneticsReportsSmsEmail";
		} else if (path.contains("/Genetics/GeneticsReports")) {
			return "/Genetics/GeneticsReports";
		} else if (path.contains("/Genetics/GeneticsGlobeReports")) {
			return "/Genetics/GeneticsGlobeReports";
		} else if (path.contains("/Genetics/MedSummaryReport")) {
			return "/Genetics/MedSummaryReport";
		} else if (path.contains("/Genetics/GeneHealthPanelDataMaster")) {
			return "/Genetics/GeneHealthPanelDataMaster";

		} else if (path.contains("/Genetics/GeneNutriPanelDataMaster")) {
			return "/Genetics/GeneNutriPanelDataMaster";

		} else if (path.contains("/Genetics/GeneCounselingSummaryMaster")) {
			return "/Genetics/GeneCounselingSummaryMaster";

		} else if (path.contains("/Genetics/GeneSummaryReportMaster")) {
			List<Relation> getRelation = registerServies.getRelation();
			model.addAttribute("getRelation", getRelation);
			return "/Genetics/GeneSummaryReportMaster";

		} else if (path.contains("/Genetics/SummaryAutomation")) {
			List<Relation> getRelation = registerServies.getRelation();
			model.addAttribute("getRelation", getRelation);
			return "/Genetics/SummaryAutomation";

		} else if (path.contains("/Genetics/MednawiseCustSummaryAutomation")) {
			return "/Genetics/MednawiseCustSummaryAutomation";
		}
		else if (path.contains("/Genetics/GeneticsBulkProcessing")) {
			return "/Genetics/GeneticsBulkProcessing";

		} else if (path.contains("/Genetics/GeneticsSummaryReports")) {
			return "/Genetics/GeneticsSummaryReports";

		} else if (path.contains("/Genetics/SummaryReportsSmsEmail")) {
			return "/Genetics/SummaryReportsSmsEmail";

		} else if (path.contains("/Genetics/GeneSummaryAutoMaster")) {
			return "/Genetics/GeneSummaryAutoMaster";

		}
		if (path.contains("/Genetics/MednawiseSummaryAutomation")) {
			return "/Genetics/MednawiseSummaryAutomation";
		} else if (path.contains("/Genetics/GeneCustomerEmailIdUpdate")) {
			List<Relation> getRelation = registerServies.getRelation();
			model.addAttribute("getRelation", getRelation);
			return "/Genetics/GeneCustomerEmailIdUpdate";
		} else if (path.contains("/Genetics/MEDNAwiseReports")) {
			List<Relation> getRelation = registerServies.getRelation();
			model.addAttribute("getRelation", getRelation);
			return "/Genetics/MEDNAwiseReports";
		} else if (path.contains("/Genetics/MEDNAwiseReportSmsEmail")) {
			List<Relation> getRelation = registerServies.getRelation();
			model.addAttribute("getRelation", getRelation);
			return "/Genetics/MEDNAwiseReportSmsEmail";
		} else if (path.contains("/Genetics/MEDNAwiseSummaryReportSmsEmail")) {
			return "/Genetics/MEDNAwiseSummaryReportSmsEmail";
		} else if (path.contains("/Genetics/MednawiseSummaryReports")) {
			return "/Genetics/MednawiseSummaryReports";
		} else if (path.contains("/Genetics/GeneExportData")) {
			return "/Genetics/GeneExportData";
		} else if (path.contains("/Genetics/MednawiseResearchReport")) {
			return "/Genetics/MednawiseResearchReport";
		} else if (path.contains("/Genetics/NewSummaryAutomation")) {
			List<Relation> getRelation = registerServies.getRelation();
			model.addAttribute("getRelation", getRelation);
			return "/Genetics/NewSummaryAutomation";

		}else if (path.contains("/Genetics/Summary")) {
			return "/Genetics/Summary";
		}
		return "/Genetics/GeneticsReports";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/checkIfNotOpenSummay" }, method = RequestMethod.GET)
	@ResponseBody
	public String recordTrackerSummary(@RequestParam("recordId") Integer recordId,
			@RequestParam(value = "purpose", required = false) String purpose, Principal principal) {
		return contactService.checkIfNotOpenSummay(recordId, purpose, principal);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("Genetics/GeneHealthPanelStaticData")
	@ResponseBody
	public String GetGenDataReport(Model model) {
		List<GeneHealthPanelStaticDataPojo> ListOfGenData = geneticService.getListOfGenHealthData();
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ListOfGenData);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("Genetics/GeneNutriPanelStaticData")
	@ResponseBody
	public String GetGenNutritionDataReport(Model model) {
		List<GeneNutriPanelStaticDataPojo> ListOfGenNutriData = geneticService.getListOfGenNutritionData();
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ListOfGenNutriData);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("Genetics/GeneSummaryAutoMasterData")
	@ResponseBody
	public String GeneSummaryAutoMaster(Model model) {
		List<GeneSummaryAutoMasterDataPojo> ListOfGeneSummaryAutoMaster = geneticService
				.getListOfGeneSummaryAutoMaster();
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ListOfGeneSummaryAutoMaster);
	}

	@SuppressWarnings("unchecked")
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/getGeneticsReport.htm")
	@ResponseBody
	public String getGeneticsTestData(@RequestParam("barcodeno") String barcodeno,
			@RequestParam("ReportLanguage") String language, @RequestParam("version_type") String version_type,
			HttpServletRequest request) {
		// language = "English";
		List<GeneReportDataPojo> ListOfGeneReportDataPojo = geneticService.getListOfGeneReportData(barcodeno, language,
				version_type);
		List<GeneReportDataPojo> ListOfGeneNutriReportDataPojo = geneticService.getListOfGenNutriReportData(barcodeno,
				language, version_type);
		@SuppressWarnings("unchecked")
		List FinalReport = new ArrayList(ListOfGeneReportDataPojo);
		if (((version_type.equalsIgnoreCase("v2")) || (version_type.equalsIgnoreCase("v2.1"))
				|| (version_type.equalsIgnoreCase("v2.4")))) {
			FinalReport.addAll(ListOfGeneNutriReportDataPojo);
		}
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(FinalReport);
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/getGneticsPdfReport" }, method = RequestMethod.GET)
	@ResponseBody
	public ModelAndView getGenerateGeneticsReport(@RequestParam("barcodeno") String barcodeno,
			@RequestParam("language") String language, @RequestParam("reportpurpose") String reportpurpose,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {
		List<GeneReportDataPojo> ListOfGeneNutriReportDataPojo = geneticService.getListOfGenNutriReportData(barcodeno,
				language, version_type);
		List<GeneReportDataPojo> ListOfGeneReportDataPojo = geneticService.getListOfGeneReportData(barcodeno, language,
				version_type);
		List SemiFinalReport = new ArrayList(ListOfGeneNutriReportDataPojo);
		if (!((version_type.equalsIgnoreCase("v2.2")) || (version_type.equalsIgnoreCase("v2.3")))) {
			SemiFinalReport.addAll(ListOfGeneReportDataPojo);
		}

		Collections.sort(SemiFinalReport, new GeneReportDataPojoComparatoer());
		List<GeneReportDataPojo> patientDatalist = (List<GeneReportDataPojo>) SemiFinalReport;

		@SuppressWarnings("rawtypes")
		List FinalReport = new ArrayList();
		@SuppressWarnings("rawtypes")
		List HighFinalReport = new ArrayList();
		@SuppressWarnings("rawtypes")
		List MediumFinalReport = new ArrayList();
		@SuppressWarnings("rawtypes")
		List LowFinalReport = new ArrayList();
		@SuppressWarnings("rawtypes")
		List TypicalFinalReport = new ArrayList();
		List OtherFinalReport = new ArrayList();
		if (version_type.equalsIgnoreCase("v2.2")) {
			List<GeneReportDataPojo> ListOfFoodSourcesData = geneticService.getListOfFoodSourcesData(language,
					version_type);
			List<GeneReportDataPojo> ListOfGlossary = geneticService.getListOfListOfGlossary(language, version_type);

			Map<String, List<GeneReportDataPojo>> version2data = new HashMap<String, List<GeneReportDataPojo>>();
			version2data.put("dynamicdata", patientDatalist);
			version2data.put("foodsource", ListOfFoodSourcesData);
			version2data.put("glossary", ListOfGlossary);

			return new ModelAndView("exportGenePDFReportVersion2.2", "GeneticspatientData", version2data);
		} else if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.1")) {
			List<GeneReportDataPojo> ListOfFoodSourcesData = geneticService.getListOfFoodSourcesData(language,
					version_type);
			List<GeneReportDataPojo> ListOfGlossary = geneticService.getListOfListOfGlossary(language, version_type);
			List<GeneReportDataPojo> ListOfHindiRef = geneticService.getListOfHindiRef(language, version_type);
			Map<String, List<GeneReportDataPojo>> version2data = new HashMap<String, List<GeneReportDataPojo>>();
			version2data.put("dynamicdata", patientDatalist);
			version2data.put("foodsource", ListOfFoodSourcesData);
			version2data.put("glossary", ListOfGlossary);
			version2data.put("hindiRef", ListOfHindiRef);

			if (language.equalsIgnoreCase("English")) {
				return new ModelAndView("exportGenePDFReportVersion2", "GeneticspatientData", version2data);
			} else if (language.equalsIgnoreCase("Marathi")) {
				return new ModelAndView("exportGeneticsMarathiPdfReportVersion2", "GeneticspatientData", version2data);
			} else if (language.equalsIgnoreCase("HINDI")) {
				return new ModelAndView("exportGeneticsHindiPdfReportVersion2", "GeneticspatientData", version2data);

			} else {
				return new ModelAndView("exportGenePDFReportVersion2", "GeneticspatientData", version2data);
			}
		} else if (version_type.equalsIgnoreCase("v2.3")) {
			List<GeneReportDataPojo> ListOfFoodSourcesData = geneticService.getListOfFoodSourcesData(language,
					version_type);
			List<GeneReportDataPojo> ListOfGlossary = geneticService.getListOfListOfGlossary(language, version_type);
			List<GeneReportDataPojo> ListOfHindiRef = geneticService.getListOfHindiRef(language, version_type);
			Map<String, List<GeneReportDataPojo>> version2data = new HashMap<String, List<GeneReportDataPojo>>();
			version2data.put("dynamicdata", patientDatalist);
			version2data.put("foodsource", ListOfFoodSourcesData);
			version2data.put("glossary", ListOfGlossary);
			version2data.put("hindiRef", ListOfHindiRef);
			if (language.equalsIgnoreCase("English")) {
				return new ModelAndView("exportGenePDFReportVersion2.3", "GeneticspatientData", version2data);
			} else if (language.equalsIgnoreCase("Marathi")) {
				return new ModelAndView("exportGeneMarathiReportVersion2.3", "GeneticspatientData", version2data);
			} else {
				return new ModelAndView("exportGenePDFReportVersion2.3", "GeneticspatientData", version2data);
			}
		} else if (version_type.equalsIgnoreCase("v2.4")) {
			List<GeneReportDataPojo> ListOfFoodSourcesData = geneticService.getListOfFoodSourcesData(language,
					version_type);
			List<GeneReportDataPojo> ListOfGlossary = geneticService.getListOfListOfGlossary(language, version_type);
			List<GeneReportDataPojo> ListOfHindiRef = geneticService.getListOfHindiRef(language, version_type);
			Map<String, List<GeneReportDataPojo>> version2data = new HashMap<String, List<GeneReportDataPojo>>();
			version2data.put("dynamicdata", patientDatalist);
			version2data.put("foodsource", ListOfFoodSourcesData);
			version2data.put("glossary", ListOfGlossary);
			version2data.put("hindiRef", ListOfHindiRef);
			return new ModelAndView("exportGenePDFReportVersion2.4", "GeneticspatientData", version2data);
		} else if (version_type.equalsIgnoreCase("v1")) {
			for (GeneReportDataPojo patient : patientDatalist) {
				if (patient.getRISK_CATEGORY().contains("Typical")) {
					TypicalFinalReport.add(patient);

				} else if (patient.getRISK_CATEGORY().contains("Low")) {
					LowFinalReport.add(patient);

				} else if (patient.getRISK_CATEGORY().contains("Medium")) {
					MediumFinalReport.add(patient);
				} else if (patient.getRISK_CATEGORY().contains("High")) {
					HighFinalReport.add(patient);
				} else {
					OtherFinalReport.add(patient);
				}

			}

			FinalReport.addAll(TypicalFinalReport);
			FinalReport.addAll(LowFinalReport);
			FinalReport.addAll(MediumFinalReport);
			FinalReport.addAll(HighFinalReport);

			if (language.equalsIgnoreCase("Marathi")) {
				if (reportpurpose.equalsIgnoreCase("printable")) {
					return new ModelAndView("exportGenePDFReportMarathi", "GeneticspatientDataPrint", FinalReport);
				} else {
					return new ModelAndView("exportGenePDFReportMarathi", "GeneticspatientData", FinalReport);
				}

			} else if (language.equalsIgnoreCase("English")) {
				if (reportpurpose.equalsIgnoreCase("printable")) {
					return new ModelAndView("exportGenePDFReport", "GeneticspatientDataPrint", FinalReport);
				} else {
					return new ModelAndView("exportGenePDFReport", "GeneticspatientData", FinalReport);
				}
			} else if (language.equalsIgnoreCase("Hindi")) {
				if (reportpurpose.equalsIgnoreCase("printable")) {
					return new ModelAndView("exportGenePDFReportHindi", "GeneticspatientDataPrint", FinalReport);
				} else {
					return new ModelAndView("exportGenePDFReportHindi", "GeneticspatientData", FinalReport);
				}

			} else {
				return new ModelAndView("exportGenePDFReportHindi", "GeneticspatientData", FinalReport);
			}

		} else {
			return new ModelAndView("exportGenePDFReportHindi", "GeneticspatientData", FinalReport);
		}
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/getGneticsPdfReportForGlobe" }, method = RequestMethod.GET)
	@ResponseBody
	public ModelAndView getGenerateGeneticsReportForUAE(@RequestParam("barcodeno") String barcodeno,
			@RequestParam("language") String language, @RequestParam("reportpurpose") String reportpurpose,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {
		List<GeneReportDataPojo> ListOfGeneNutriReportDataPojo = geneticService.getListOfGenNutriReportData(barcodeno,
				language, version_type);
		List<GeneReportDataPojo> ListOfGeneReportDataPojo = geneticService.getListOfGeneReportData(barcodeno, language,
				version_type);
		List SemiFinalReport = new ArrayList(ListOfGeneNutriReportDataPojo);
		if (!((version_type.equalsIgnoreCase("v2.2")) || (version_type.equalsIgnoreCase("v2.3")))) {
			SemiFinalReport.addAll(ListOfGeneReportDataPojo);
		}
		Collections.sort(SemiFinalReport, new GeneReportDataPojoComparatoer());
		List<GeneReportDataPojo> patientDatalist = (List<GeneReportDataPojo>) SemiFinalReport;

		@SuppressWarnings("rawtypes")
		List FinalReport = new ArrayList();
		@SuppressWarnings("rawtypes")
		List HighFinalReport = new ArrayList();
		@SuppressWarnings("rawtypes")
		List MediumFinalReport = new ArrayList();
		@SuppressWarnings("rawtypes")
		List LowFinalReport = new ArrayList();
		@SuppressWarnings("rawtypes")
		List TypicalFinalReport = new ArrayList();
		List OtherFinalReport = new ArrayList();
		List<GeneReportDataPojo> ListOfFoodSourcesData = geneticService.getListOfFoodSourcesDataForGlobal(language,
				version_type);
		List<GeneReportDataPojo> ListOfGlossary = geneticService.getListOfListOfGlossary(language, version_type);
		List<GeneReportDataPojo> ListOfHindiRef = geneticService.getListOfHindiRef(language, version_type);
		Map<String, List<GeneReportDataPojo>> version2data = new HashMap<String, List<GeneReportDataPojo>>();
		version2data.put("dynamicdata", patientDatalist);
		version2data.put("foodsource", ListOfFoodSourcesData);
		version2data.put("glossary", ListOfGlossary);
		version2data.put("hindiRef", ListOfHindiRef);
		return new ModelAndView("exportGenePDFReportForGlobe", "GeneticspatientData", version2data);

	}

	@SuppressWarnings("unchecked")
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "**/exportGeneticsReports" }, method = RequestMethod.GET)
	public ModelAndView exportexportGeneticsReports(@RequestParam("barcodeno") String barcodeno,
			@RequestParam("vervalexp") String version_type, @RequestParam("Langval") String language,
			HttpServletRequest request) {
		language = "English";
		List<GeneReportDataPojo> ListOfGeneReportDataPojo = geneticService.getListOfGeneReportData(barcodeno, language,
				version_type);
		List<GeneReportDataPojo> ListOfGeneNutriReportDataPojo = geneticService.getListOfGenNutriReportData(barcodeno,
				language, version_type);
		@SuppressWarnings("unchecked")
		List SemiFinalReport = new ArrayList(ListOfGeneReportDataPojo);
		SemiFinalReport.addAll(ListOfGeneNutriReportDataPojo);
		Collections.sort(SemiFinalReport, new GeneReportDataPojoComparatoer());
		List<GeneReportDataPojo> patientDatalist = (List<GeneReportDataPojo>) SemiFinalReport;
		return new ModelAndView("exportGeneReport", "dataGenetics", patientDatalist);

	}

	@RequestMapping(value = { "/Genetics/readPdf" }, method = RequestMethod.GET)
	public void readPdf(@RequestParam("pdfFileName") String pdfFileName, HttpServletRequest request,
			HttpServletResponse response) {
		File file;
		try {
			if (pdfFileName.contains("172.")) {
				file = new File(pdfFileName);
			} else {
				file = new File("D://" + pdfFileName);
			}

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

		}
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/Getfilename" }, method = RequestMethod.GET)
	@ResponseBody
	public String Getfilename(@RequestParam("barcodeno") String barcodeno, @RequestParam("language") String language,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {
		List<GeneReportDataPojo> ListOfGeneReportDataPojo = geneticService.getListOfGeneReportData(barcodeno, language,
				version_type);
		List<GeneReportDataPojo> ListOfGeneNutriReportDataPojo = geneticService.getListOfGenNutriReportData(barcodeno,
				language, version_type);
		String drive = "D://";
		String Name = null;
		String EHR_ID = null;
		String BARCODE = null;
		try {
			if (ListOfGeneReportDataPojo.size() > 0) {
				for (GeneReportDataPojo patient : ListOfGeneReportDataPojo) {
					// if (patient.getTYPE().equalsIgnoreCase("Disease") ||
					// patient.getTYPE().equalsIgnoreCase("Health")) {
					BARCODE = patient.getBARCODE().trim();
					Name = patient.getNAME().trim();
					if (patient.getEHR_ID() != null || !patient.getEHR_ID().isEmpty()) {
						EHR_ID = patient.getEHR_ID().trim();

						// } else {
						// }
					}
				}
			}
		} catch (Exception e) {
			logger.info(e);
		}
		Date mdDate = new Date();
		SimpleDateFormat mdyFormat = new SimpleDateFormat("MM-dd-yyyy");
		String mdy = mdyFormat.format(mdDate);
		String mergedFileLocation = BARCODE + "_" + Name + ".Pdf";

		return mergedFileLocation;

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/sharePdfReportToHRA" }, method = RequestMethod.GET)
	@ResponseBody
	public String sharePdfReportToHRA(@RequestParam("filename") String filename,
			@RequestParam("version_type") String version_type, @RequestParam("language") String language,
			HttpServletRequest request) {
		File file = new File("D://" + filename);
		String result = "failure";
		com.jcraft.jsch.Session session_of_sftp = null;
		Channel channel = null;
		ChannelSftp channelSftp = null;
		String SFTPWORKINGDIR = "/Genetic_SFTP/";
		String SFTPHOST = "172.16.1.252";
		int SFTPPORT = 8711;
		String SFTPUSER = "Ops_Gen";
		String SFTPPASS = "industig@123";
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.1")
				|| version_type.equalsIgnoreCase("v2.2") || version_type.equalsIgnoreCase("v2.3")
				|| version_type.equalsIgnoreCase("v2.4")) {
			if (version_type.equalsIgnoreCase("v2")) {
				if (language.equalsIgnoreCase("Marathi")) {
					SFTPWORKINGDIR = "/Genetic_SFTP/V2/MARATHI/";
				} else if (language.equalsIgnoreCase("Hindi")) {
					SFTPWORKINGDIR = "/Genetic_SFTP/V2/HINDI/";
				} else {
					SFTPWORKINGDIR = "/Genetic_SFTP/V2/ENGLISH/";
				}
			} else if (version_type.equalsIgnoreCase("v2.2")) {
				SFTPWORKINGDIR = "/Genetic_SFTP/V2.2/ENGLISH/";
			} else if (version_type.equalsIgnoreCase("v2.3")) {
				if (language.equalsIgnoreCase("Marathi")) {
					SFTPWORKINGDIR = "/Genetic_SFTP/V2.3/MARATHI/";
				} else {
					SFTPWORKINGDIR = "/Genetic_SFTP/V2.3/ENGLISH/";
				}
			} else if (version_type.equalsIgnoreCase("v2.4")) {
				SFTPWORKINGDIR = "/Genetic_SFTP/V2.4/ENGLISH/";
			} else {
				SFTPWORKINGDIR = "/Genetic_SFTP/V2.1/ENGLISH/";
			}
			try {
				if (file.exists()) {
					JSch.setLogger(new SftpLogger());
					JSch jsch = new JSch();
					session_of_sftp = jsch.getSession(SFTPUSER, SFTPHOST, SFTPPORT);
					session_of_sftp.setPassword(SFTPPASS);
					java.util.Properties config = new java.util.Properties();

					config.put("StrictHostKeyChecking", "no");
					// session_of_sftp.setConfig("kex", "diffie-hellman-group-exchange-sha256");
					// config.put("kex", "hmac-sha2-256");
					session_of_sftp.setConfig(config);
					session_of_sftp.connect();
					channel = session_of_sftp.openChannel("sftp");
					channel.connect();
					channelSftp = (ChannelSftp) channel;

					SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
					String dir = simpleDateFormat.format(new Date());
					SftpATTRS attrs = null;
					try {
						attrs = channelSftp.stat(SFTPWORKINGDIR + dir);

					} catch (Exception e) {
						logger.info(SFTPWORKINGDIR + dir + " not found");
					}

					if (attrs != null) {
						logger.info("Directory exists IsDir=" + attrs.isDir());

						SFTPWORKINGDIR = SFTPWORKINGDIR + dir + "/";
						channelSftp.cd(SFTPWORKINGDIR);
						String fileoffinalreport = file.getAbsolutePath();
						channelSftp.put(fileoffinalreport, SFTPWORKINGDIR, ChannelSftp.OVERWRITE);
						result = "Sucess";

					} else {
						channelSftp.cd(SFTPWORKINGDIR);
						logger.info("Creating dir " + dir);
						channelSftp.mkdir(dir);
						logger.info("SFTPWORKINGDIR" + SFTPWORKINGDIR);
						SFTPWORKINGDIR = SFTPWORKINGDIR + dir + "/";

						String fileoffinalreport = file.getAbsolutePath();
						channelSftp.put(fileoffinalreport, SFTPWORKINGDIR, ChannelSftp.OVERWRITE);
						result = "Sucess";
					}
				}

			} catch (Exception ex) {
				result = "fail";
				ex.printStackTrace();
			} finally {
				channelSftp.exit();
				channel.disconnect();
				session_of_sftp.disconnect();
			}
			return result;

		} else {

			if (language.equalsIgnoreCase("English")) {
				SFTPWORKINGDIR = "/Genetic_SFTP/GENETIC_ENGLISH/";
			} else if (language.equalsIgnoreCase("Hindi")) {
				SFTPWORKINGDIR = "/Genetic_SFTP/GENETIC_HINDI/";
			} else {
				SFTPWORKINGDIR = "/Genetic_SFTP/GENETIC_MARATHI/";
			}
			try {
				if (file.exists()) {
					JSch.setLogger(new SftpLogger());
					JSch jsch = new JSch();
					session_of_sftp = jsch.getSession(SFTPUSER, SFTPHOST, SFTPPORT);
					session_of_sftp.setPassword(SFTPPASS);
					java.util.Properties config = new java.util.Properties();
					config.put("StrictHostKeyChecking", "no");
					session_of_sftp.setConfig(config);
					session_of_sftp.connect();
					channel = session_of_sftp.openChannel("sftp");
					channel.connect();
					channelSftp = (ChannelSftp) channel;
					channelSftp.cd(SFTPWORKINGDIR);
					String fileoffinalreport = file.getAbsolutePath();
					channelSftp.put(fileoffinalreport, SFTPWORKINGDIR, ChannelSftp.OVERWRITE);
					result = "Sucess";
				}
			} catch (Exception ex) {
				result = "fail";
				ex.printStackTrace();
			} finally {
				channelSftp.exit();
				channel.disconnect();
				session_of_sftp.disconnect();
			}

			return result;

		}
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/ReportApproved" }, method = RequestMethod.GET)
	@ResponseBody
	public String ReportApproved(@RequestParam("barcodeno") String barcodeno, @RequestParam("status") String status,
			@RequestParam("comment") String comment, @RequestParam("language") String language,
			@RequestParam("path") String path, @RequestParam("version_type") String version_type,
			HttpServletRequest request) {

		if (language.equalsIgnoreCase("Marathi") || language.equalsIgnoreCase("Hindi")) {
			language = "English";
			if (geneticService.updatreportstatus(barcodeno, status, language, version_type, path)) {
				if (geneticService.updatreportstatusfollowupmaster(barcodeno, status, comment, language,
						version_type)) {
				}
			}
		}

		if (geneticService.updatreportstatus(barcodeno, status, language, version_type, path)) {
			if (geneticService.updatreportstatusfollowupmaster(barcodeno, status, comment, language, version_type)) {
				return "Record successfully updated!";
			}
		}
		return "Record  updation failure";

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/getAllGeneticsReport.htm")
	@ResponseBody
	public String getAllGeneticsReport(@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate, @RequestParam("ReportStatusLanguage") String language,
			@RequestParam("reportStatus") String reportStatus, @RequestParam("version_type") String version_type,
			HttpServletRequest request) {
		List<GeneReportDataPojo> ReportData = geneticService.getListOfReportStatus(startdate, enddate, language,
				reportStatus, version_type);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ReportData);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/CheckReportStatus" }, method = RequestMethod.GET)
	@ResponseBody
	public String CheckReportStatus(@RequestParam("barcodeno") String barcodeno,
			@RequestParam("language") String language, @RequestParam("version_type") String version_type,
			HttpServletRequest request) {
		String status = geneticService.getReportStatus(barcodeno, language, version_type);
		return status;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/UpdateFileSendStatus" }, method = RequestMethod.GET)
	@ResponseBody
	public String UpdateFileSendStatus(@RequestParam("barcodeno") String barcodeno,
			@RequestParam("language") String language, @RequestParam("version_type") String version_type,
			HttpServletRequest request) {
		if (geneticService.UpdateFileSendStatus(barcodeno, language, version_type)) {
			List<GeneReportDataPojo> ListOfGeneReportDataPojo = geneticService.getListOfGeneReportData(barcodeno,
					language, version_type);
			Gson gson = new GsonBuilder().serializeNulls().create();
			return gson.toJson(ListOfGeneReportDataPojo);

		}
		return "Record  updation failure";

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/updateEhrStatus" }, method = RequestMethod.GET)
	@ResponseBody
	public String updateEhrStatus(@RequestParam("barcodeno") String barcodeno,
			@RequestParam("language") String language, @RequestParam("ehrId") String ehrId,
			@RequestParam("visitId") String visitId, @RequestParam("reportId") String reportId,
			@RequestParam("msg") String msg, HttpServletRequest request) {
		if (geneticService.updateEhrStatus(barcodeno, ehrId, visitId, reportId, msg, language)) {
			return "Record  updation sucessful";

		}
		return "Record  updation failure";

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/getDiseaseData" }, method = RequestMethod.GET)
	@ResponseBody
	public String getDiseaseData(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {

		List<GeneCounselingSummaryStaticDataPojo> ListOfGeneReportDataPojo = geneticService
				.getlistOfDiseaseRisk(beneficary_id, version_type);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ListOfGeneReportDataPojo);

	}

	@SuppressWarnings("unchecked")
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/getGeneticsSummaryReportData.htm")
	@ResponseBody
	public String getGeneticsSummaryReportData(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {
		List<GeneSummaryReportPojo> ListOfGeneReportDataPojo = geneticService.getSummaryReportData(beneficary_id,
				version_type);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ListOfGeneReportDataPojo);
	}

	@SuppressWarnings("unchecked")
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/getGneticsSummaryPdfReport" }, method = RequestMethod.GET)
	@ResponseBody
	public ModelAndView getGneticsSummaryPdfReport(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("printtype") String printtype, @RequestParam("version_type") String version_type,
			HttpServletRequest request) {
		List<GeneSummaryReportPojo> SummaryReportDetails = geneticService.getSummaryReportData(beneficary_id,
				version_type);
		List<GeneSummaryReportPojo> DiseaseDetails = geneticService.getDiseaseDetailsOfPatient(beneficary_id,
				version_type);
		List<GeneSummaryReportPojo> FamilyDetails = geneticService.getFamilyDetailsOfPatient(beneficary_id,
				version_type);
		List SemiFinalReport = new ArrayList(FamilyDetails);
		@SuppressWarnings("rawtypes")
		List FinalReport = new ArrayList(SummaryReportDetails);
		if (FamilyDetails.get(0).getAge_of_relative() != null) {
			Collections.sort(SemiFinalReport, new GeneSummaryReportDataPojoComparatoer());
			List<GeneSummaryReportPojo> familyDatalist = (List<GeneSummaryReportPojo>) SemiFinalReport;
			FinalReport.addAll(familyDatalist);
		} else {
			FinalReport.addAll(FamilyDetails);
		}
		if (!version_type.equalsIgnoreCase("v2.3")) {
			FinalReport.addAll(DiseaseDetails);
		}

		if (FinalReport.isEmpty()) {
			return new ModelAndView("exportSummaryReport", "SummaryData", "not exist");
		} else {
			if (printtype.equalsIgnoreCase("printable")) {
				return new ModelAndView("exportSummaryReport", "SummaryDataprintable", FinalReport);
			} else {
				return new ModelAndView("exportSummaryReport", "SummaryData", FinalReport);
			}
		}
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/checkSummaryReportExistence" }, method = RequestMethod.GET)
	@ResponseBody
	public String checkSummaryReportExistence(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {
		String data = geneticService.checkSummaryReportExistence(beneficary_id, version_type);
		return data;
	}

	@SuppressWarnings("unchecked")
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/getAlldataofSummaryReport" }, method = RequestMethod.GET)
	@ResponseBody
	public String getAlldataofSummaryReport(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {
		List<GeneSummaryReportPojo> SummaryReportDetails = geneticService.getSummaryReportData(beneficary_id,
				version_type);
		List<GeneSummaryReportPojo> DiseaseDetails = geneticService.getDiseaseDetailsOfPatient(beneficary_id,
				version_type);
		List<GeneSummaryReportPojo> FamilyDetails = geneticService.getFamilyDetailsOfPatient(beneficary_id,
				version_type);
		@SuppressWarnings("rawtypes")
		List SemiFinalReport = new ArrayList(FamilyDetails);
		Collections.sort(SemiFinalReport, new GeneSummaryReportDataPojoComparatoer());
		List<GeneSummaryReportPojo> familyDatalist = (List<GeneSummaryReportPojo>) SemiFinalReport;
		@SuppressWarnings("rawtypes")
		List FinalReport = new ArrayList(SummaryReportDetails);
		FinalReport.addAll(familyDatalist);
		FinalReport.addAll(DiseaseDetails);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(FinalReport);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/GetSummaryReportfilename" }, method = RequestMethod.GET)
	@ResponseBody
	public String GetSummaryReportfilename(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {
		List<GeneSummaryReportPojo> SummaryReportDetails = geneticService.getSummaryReportData(beneficary_id,
				version_type);
		String drive = "D://";
		// String drive = "D://10 Reports_18_DEC_2018_Rev_DueToFault/";
		String EHR_ID = null;
		String BARCODE = null;
		try {
			for (GeneSummaryReportPojo patient : SummaryReportDetails) {

				if (patient.getEhr_id() != null || !patient.getEhr_id().isEmpty()) {
					EHR_ID = patient.getEhr_id().trim();
					BARCODE = patient.getBarcode().trim();
				} else {
					EHR_ID = "null";
				}

			}
		} catch (Exception e) {
			logger.info(e);
		}
		Date mdDate = new Date();
		SimpleDateFormat mdyFormat = new SimpleDateFormat("MM-dd-yyyy");
		String mdy = mdyFormat.format(mdDate);
		String Name = SummaryReportDetails.get(0).getName();
		Name = Name.trim().toUpperCase();

		String mergedFileLocation = "D://" + BARCODE + "_" + Name + "_Summary.Pdf";

		return mergedFileLocation;

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/CheckSummaryReportStatus" }, method = RequestMethod.GET)
	@ResponseBody
	public String CheckSummaryReportStatus(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {
		List<GeneSummaryReportPojo> status = geneticService.getSummaryReportStatus(beneficary_id, version_type);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(status);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/SummaryReportApproved" }, method = RequestMethod.GET)
	@ResponseBody
	public String SummaryReportApproved(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("status") String status, @RequestParam("comment") String comment,
			@RequestParam("version_type") String version_type, @RequestParam("path") String path,
			HttpServletRequest request) {
		if (geneticService.updatSummaryReportStatus(beneficary_id, status, comment, version_type, path)) {
			if (geneticService.updatSummaryReportStatusfollowupmaster(beneficary_id, status, comment, version_type,
					path)) {
				return "Record successfully updated!";
			}
		} else {

		}
		return "Record  updation failure";

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/SaveSummaryPDFToHRA" }, method = RequestMethod.GET)
	@ResponseBody
	public String SaveSummaryPDFToHRA(@RequestParam("filename") String filename,
			@RequestParam("beneficary_id") String beneficary_id, @RequestParam("version_type") String version_type,
			HttpServletRequest request) {
		NtlmPasswordAuthentication auth = new NtlmPasswordAuthentication(null, "indus", "indus@123");
		File file = new File(filename);
		String result = "failure";
		com.jcraft.jsch.Session session_of_sftp = null;
		Channel channel = null;
		ChannelSftp channelSftp = null;
		String SFTPWORKINGDIR = null;
		/*
		 * String SFTPWORKINGDIR = "/home/administrator/"; String SFTPHOST =
		 * "172.16.3.11"; int SFTPPORT = 22; String SFTPUSER = "administrator"; String
		 * SFTPPASS = "industig@123";
		 */
		if (version_type.equalsIgnoreCase("v1")) {
			SFTPWORKINGDIR = "/Genetic_SFTP/GENETIC_SUMMARY/";
		} else if (version_type.equalsIgnoreCase("v2")) {
			SFTPWORKINGDIR = "/Genetic_SFTP/GENETIC_SUMMARY/v2/";
		} else if (version_type.equalsIgnoreCase("v2.3")) {
			SFTPWORKINGDIR = "/Genetic_SFTP/GENETIC_SUMMARY/v2.3/";
		} else if (version_type.equalsIgnoreCase("v2.2")) {
			SFTPWORKINGDIR = "/Genetic_SFTP/GENETIC_SUMMARY/v2.2/";
		} else {
			SFTPWORKINGDIR = "/Genetic_SFTP/GENETIC_SUMMARY/";
		}

		String SFTPHOST = "172.16.1.252";
		int SFTPPORT = 8711;
		// uat server
		String SFTPUSER = "Ops_Gen";
		String SFTPPASS = "industig@123";

		try {
			if (file.exists()) {

				// if (file.renameTo(newFile)) {
				JSch.setLogger(new SftpLogger());
				JSch jsch = new JSch();
				session_of_sftp = jsch.getSession(SFTPUSER, SFTPHOST, SFTPPORT);
				session_of_sftp.setPassword(SFTPPASS);
				java.util.Properties config = new java.util.Properties();
				config.put("StrictHostKeyChecking", "no");
				session_of_sftp.setConfig(config);
				session_of_sftp.connect();
				channel = session_of_sftp.openChannel("sftp");
				channel.connect();
				channelSftp = (ChannelSftp) channel;

				SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");

				String dir = simpleDateFormat.format(new Date());
				SftpATTRS attrs = null;
				try {
					logger.info("dir" + SFTPWORKINGDIR + dir);
					attrs = channelSftp.stat(SFTPWORKINGDIR + dir);

				} catch (Exception e) {
					logger.info(SFTPWORKINGDIR + dir + " not found");
				}

				if (attrs != null) {
					logger.info("Directory exists IsDir=" + attrs.isDir());

					SFTPWORKINGDIR = SFTPWORKINGDIR + dir + "/";
					channelSftp.cd(SFTPWORKINGDIR);
					String fileoffinalreport = file.getAbsolutePath();
					channelSftp.put(fileoffinalreport, SFTPWORKINGDIR, ChannelSftp.OVERWRITE);
					result = "Sucess";

				} else {
					channelSftp.cd(SFTPWORKINGDIR);
					channelSftp.mkdir(dir);
					SFTPWORKINGDIR = SFTPWORKINGDIR + dir + "/";

					String fileoffinalreport = file.getAbsolutePath();
					channelSftp.put(fileoffinalreport, SFTPWORKINGDIR, ChannelSftp.OVERWRITE);
					result = "Sucess";
				}

			}

		} catch (Exception ex) {
			result = "fail";
			ex.printStackTrace();
		} finally {
			channelSftp.exit();
			channel.disconnect();
			session_of_sftp.disconnect();
		}
		return result;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/SendPhysicianComment" }, method = RequestMethod.GET)
	@ResponseBody
	public String SendPhysicianComment(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("phy_status") String phy_status, @RequestParam("phy_comment") String phy_comment,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {
		if (geneticService.updatPhysicianComment(beneficary_id, phy_status, phy_comment, version_type)) {
			return "Record successfully updated!";

		} else {

			return "Record  updation failure";

		}
	}

	@RequestMapping(value = { "/Genetics/readSummaryPdf" }, method = RequestMethod.GET)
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

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("Genetics/GeneCounselingSummaryData")
	@ResponseBody
	public String getListOfCounselingSummaryData(Model model) {
		List<GeneCounselingSummaryStaticDataPojo> ListOfGenNutriData = geneticService.getListOfCounselingSummaryData();
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ListOfGenNutriData);
	}

	@SuppressWarnings("unchecked")
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/GeneSummaryReportData" }, method = RequestMethod.POST)
	@ResponseBody
	public String GeneSummaryReportData(@RequestParam("action") String action,
			@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("significant_clinical_history") String significant_clinical_history,
			@RequestParam("nutrition_and_fitness") String nutrition_and_fitness,
			@RequestParam("additional_remarks") String additional_remarks,
			@RequestParam("FamilyObjects") String FamilyObjects,
			@RequestParam("HealthHighRiskDiseaseObjects") String HealthHighRiskDiseaseObjects,
			@RequestParam("version_type") String version_type,
			@RequestParam("nutrition_and_fitness_add") String nutrition_and_fitness_add, HttpServletRequest request,
			HttpServletResponse response) {

		String val = "fail";
		if (action.equalsIgnoreCase("insert")) {
			if (geneticService.sendPatientFamilyDetails(beneficary_id, FamilyObjects, version_type)) {
				if (geneticService.sendPatientDiseaseDetails(beneficary_id, HealthHighRiskDiseaseObjects,
						version_type)) {
					if (geneticService.sendSummarydata(beneficary_id, significant_clinical_history,
							nutrition_and_fitness, additional_remarks, version_type, nutrition_and_fitness_add)) {
						List<GeneSummaryReportPojo> ListOfGeneReportDataPojo = geneticService
								.getSummaryReportData(beneficary_id, version_type);
						Gson gson = new GsonBuilder().serializeNulls().create();
						val = gson.toJson(ListOfGeneReportDataPojo);
					}
				}
			}
		} else {
			if (geneticService.UpdatePatientFamilyDetails(beneficary_id, FamilyObjects, version_type)) {
				if (geneticService.sendPatientDiseaseDetailsforHistory(beneficary_id, HealthHighRiskDiseaseObjects,
						version_type)) {
					if (geneticService.sendSummarydataforHistory(beneficary_id, significant_clinical_history,
							nutrition_and_fitness, additional_remarks, version_type, nutrition_and_fitness_add)) {
						if (geneticService.UpdatePatientDiseaseDetails(beneficary_id, HealthHighRiskDiseaseObjects,
								version_type)) {
							if (geneticService.UpdateSummarydataforHistory(beneficary_id, significant_clinical_history,
									nutrition_and_fitness, additional_remarks, version_type,
									nutrition_and_fitness_add)) {
								if (geneticService.sendPatientFamilyDetailsforHistory(beneficary_id, FamilyObjects,
										version_type)) {

									List<GeneSummaryReportPojo> ListOfGeneReportDataPojo = geneticService
											.getSummaryReportData(beneficary_id, version_type);
									Gson gson = new GsonBuilder().serializeNulls().create();
									val = gson.toJson(ListOfGeneReportDataPojo);
								}
							}
						}
					}
				}
			}
		}
		return val;
	}

	@SuppressWarnings("unchecked")
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "**/exportGeneticsSummaryReports" }, method = RequestMethod.GET)
	public ModelAndView exportGeneticsSummaryReports(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {
		List<GeneSummaryReportPojo> ListOfGeneReportDataPojo = geneticService.getSummaryReportData(beneficary_id,
				version_type);
		return new ModelAndView("exportGeneSummaryReport", "dataSummaryForm", ListOfGeneReportDataPojo);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/getAllGeneticsSummaryReport.htm")
	@ResponseBody
	public String getAllGeneticsSummaryReport(@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate, @RequestParam("reportStatus") String reportStatus,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {
		List<GeneSummaryReportPojo> ReportData = geneticService.getAllGeneticsSummaryReport(startdate, enddate,
				reportStatus, version_type);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ReportData);
	}

	@SuppressWarnings("unchecked")
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "**/exportGeneticsSummaryReportsData" }, method = RequestMethod.GET)
	public ModelAndView exportGeneticsSummaryReportsData(@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate, @RequestParam("reportStatus") String reportStatus,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {
		List<GeneSummaryReportPojo> ReportData = geneticService.getAllGeneticsSummaryReport(startdate, enddate,
				reportStatus, version_type);
		return new ModelAndView("exportGeneticsSummaryReportsData", "dataSummary", ReportData);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/SendToPhysician" }, method = RequestMethod.GET)
	@ResponseBody
	public String SendToPhysician(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("status") String status, @RequestParam("version_type") String version_type,
			HttpServletRequest request) {

		if (geneticService.updatPhysicianStatus(beneficary_id, status, version_type)) {
			if (geneticService.updatPhysicianStatusfollowupmaster(beneficary_id, status, version_type)) {
				return "Record successfully updated!";
			}
		} else {

		}
		return "Record  updation failure";

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/checkPhysicianSendStatus" }, method = RequestMethod.GET)
	@ResponseBody
	public String checkPhysicianSendStatus(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {
		String status = geneticService.getPhysicianSendStatus(beneficary_id, version_type);

		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(status);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/getRecordIdForBeneficaryId" }, method = RequestMethod.GET)
	@ResponseBody
	public String getRecordIdForBeneficaryId(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {
		String data = geneticService.getRecordIdForBeneficaryId(beneficary_id, version_type);
		return data;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/checkdept" }, method = RequestMethod.GET)
	@ResponseBody
	public String checkdept(@RequestParam(value = "purpose", required = false) String purpose, Principal principal) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String Dept = user.getDepartment();
		return Dept;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/SendSMSForGeneticsReport")
	@ResponseBody
	public String SendSMSForGeneticsReport(@RequestParam("barcode") String barcode,
			@RequestParam("contact_number") String contact_number, @RequestParam("version_type") String version_type,
			@RequestParam("langSms") String langSms, HttpServletRequest request, Principal principal) {

		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Date currentdatetime = new Date();

		String postData = "";
		String retval = "Resp=";

		// give all Parameters In String
		String User = "indusplus"; /* User Name on SMS Country */
		String passwd = "smsplus"; /* Password */
		String mobilenumber = contact_number; /* No. of Mobile Numbers */
		logger.info("contact_number" + contact_number);

		// mobilenumber = "7798577141";

		barcode = encrypt(barcode);
		String message = null;
		if (version_type.equalsIgnoreCase("v2.1")) {
			message = "Congratulations, Your DNAwise Genetics Report is now available @ https://iconnect.indushealthplus.com/LMS/Genetics/Dw?g="
					+ barcode + "&v=" + version_type + " "
					+ "Click to view and call 9545622222 to schedule your HRA and Genetics counseling. Please download the app to check your Genetic Report. https://www.indushealthplus.com/download-app.html "
					+ "Regards -Indus Health Plus Pvt Ltd";
		} else {
			if (langSms.equalsIgnoreCase("Marathi")) {
				message = "Congratulations, Your DNAwise Genetics Report is now available @ https://iconnect.indushealthplus.com/LMS/Genetics/DwM?g="
						+ barcode + "&v=" + version_type + " "
						+ "Click to view and call 9545622222 to schedule your HRA and Genetics counseling. Please download the app to check your Genetic Report. https://www.indushealthplus.com/download-app.html "
						+ "Regards -Indus Health Plus Pvt Ltd";
			} else if (langSms.equalsIgnoreCase("Hindi")) {
				message = "Congratulations, Your DNAwise Genetics Report is now available @ https://iconnect.indushealthplus.com/LMS/Genetics/DwH?g="
						+ barcode + "&v=" + version_type + " "
						+ "Click to view and call 9545622222 to schedule your HRA and Genetics counseling. Please download the app to check your Genetic Report. https://www.indushealthplus.com/download-app.html "
						+ "Regards -Indus Health Plus Pvt Ltd";
			} else {
				message = "Congratulations, Your DNAwise Genetics Report is now available @ https://iconnect.indushealthplus.com/LMS/Genetics/Dw?g="
						+ barcode + "&v=" + version_type + " "
						+ "Click to view and call 9545622222 to schedule your HRA and Genetics counseling. Please download the app to check your Genetic Report. https://www.indushealthplus.com/download-app.html "
						+ "Regards -Indus Health Plus Pvt Ltd";

			}
		}

		System.out.println("message" + message);
		String sid = "INDUSP"; /* Sender Id */
		String mtype = "N";
		String DR = "Y";

		try {

			postData += "User=" + URLEncoder.encode(User, "UTF-8") + "&passwd=" + passwd + "&mobilenumber="
					+ mobilenumber + "&message=" + URLEncoder.encode(message, "UTF-8") + "&sid=" + sid + "&mtype="
					+ mtype + "&DR=" + DR;

			URL url = new URL("http://smscountry.com/SMSCwebservice_Bulk.aspx");
			/* URL url = new URL("http://www.smscountry.com/index.aspx"); */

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
			System.out.println("retval : " + retval);
			logger.info("Msg is sent from SMS Api");

			in.close();
			Date DateTime = new Date();
			logger.info(dateFormat.format(DateTime) + "-" + "INSIDE END :: SMSSOF msg sent to Cell no:" + mobilenumber);
		} catch (Exception mex) {
			logger.info("-" + "INSIDE Catch :: SMSSOF msg sent to Cell no:" + mobilenumber);
			mex.printStackTrace();
			return "Failure";
		}
		return retval;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/getAllGeneticsReportSmsData.htm")
	@ResponseBody
	public String getAllGeneticsReportSmsData(@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate, @RequestParam("reportStatus") String reportStatus,
			@RequestParam("version_type") String version_type,
			@RequestParam("ReportStatusLanguage") String ReportStatusLanguage, HttpServletRequest request) {

		List<GeneReportDataPojo> ReportData = geneticService.getListOfReportStatusforSms(startdate, enddate,
				reportStatus, version_type, ReportStatusLanguage);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ReportData);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/SendEmailForGeneticsReport" }, method = RequestMethod.GET)
	@ResponseBody
	public String SendEmailForGeneticsReport(@RequestParam("barcode") String barcode,
			@RequestParam("email_id") String email_id, @RequestParam("version_type") String version_type,
			@RequestParam("langEmail") String language, HttpServletRequest request, Principal principal) {

		// String language = "English";
		List<GeneReportDataPojo> ListOfGeneReportDataPojo = geneticService.getListOfGeneReportData(barcode, language,
				version_type);
		List<GeneReportDataPojo> ListOfGeneNutriReportDataPojo = geneticService.getListOfGenNutriReportData(barcode,
				language, version_type);
		String Name = ListOfGeneReportDataPojo.get(0).getNAME().trim().toUpperCase();
		String file_name = null;
		if (language.equalsIgnoreCase("Marathi")) {
			if (ListOfGeneReportDataPojo.get(0).getMAR_REPORT_LOC() != null) {
				file_name = ListOfGeneReportDataPojo.get(0).getMAR_REPORT_LOC().trim();
			} else {
				file_name = "NA";
			}
		} else if (language.equalsIgnoreCase("Hindi")) {
			if (ListOfGeneReportDataPojo.get(0).getHIN_REPORT_LOC() != null) {
				file_name = ListOfGeneReportDataPojo.get(0).getHIN_REPORT_LOC().trim();
			} else {
				file_name = "NA";
			}

		} else {
			if (ListOfGeneReportDataPojo.get(0).getENG_REPORT_LOC() != null) {
				file_name = ListOfGeneReportDataPojo.get(0).getENG_REPORT_LOC().trim();
			} else {
				file_name = "NA";
			}
		}
		// file_name = file_name.replaceAll("%20", " ");
		// email_id="rohitfulari22@gmail.com";
		barcode = encrypt(barcode);
		if (language.equalsIgnoreCase("Marathi")) {
			file_name = "https://iconnect.indushealthplus.com/LMS/Genetics/DwM?g=" + barcode;
		} else if (language.equalsIgnoreCase("Hindi")) {
			file_name = "https://iconnect.indushealthplus.com/LMS/Genetics/DwH?g=" + barcode;
		} else {
			file_name = "https://iconnect.indushealthplus.com/LMS/Genetics/Dw?g=" + barcode;
		}
		Boolean mails = UtilityClass.callToSendEmail("GENETICS_REPORT_EMAIL", "" + file_name, "" + email_id,
				"www.indushealthplus.com", version_type, ListOfGeneReportDataPojo.get(0).getNAME().trim());
		return mails.toString();
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/encrypt")
	@ResponseBody
	public String encrypt(@RequestParam("value") String value) {
		byte[] encryptArray = Base64.encodeBase64(value.getBytes());
		String encstr = null;
		try {
			encstr = new String(encryptArray, "UTF-8");
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		return encstr;
	}

	@RequestMapping(value = { "/Genetics/Dw" }, method = RequestMethod.GET)
	public void downloadPdf(@RequestParam("g") String generate, @RequestParam("v") String version_type,
			HttpServletRequest request, HttpServletResponse response) {
		try {
			byte[] dectryptArray = generate.getBytes();
			byte[] decarray = Base64.decodeBase64(dectryptArray);
			String decstr = new String(decarray, "UTF-8");
			String barcodeno = decstr;
			String language = "English";

			/*
			 * List<GeneReportDataPojo> ListOfGeneNutriReportDataPojo = geneticService
			 * .getListOfGenNutriReportData(barcodeno, language, version_type);
			 */
			List<GeneReportDataPojo> ListOfGeneReportDataPojo = geneticService.getListOfGeneReportData(barcodeno,
					language, version_type);
			// String Name = ListOfGeneReportDataPojo.get(0).getNAME().trim().toUpperCase();
			String mergedFileLocation = ListOfGeneReportDataPojo.get(0).getENG_REPORT_LOC().trim();
			File downloadFile = new File(mergedFileLocation);
			FileInputStream inStream = new FileInputStream(downloadFile);
			String mimeType = "application/octet-stream";
			response.setContentType(mimeType);
			response.setContentLength((int) downloadFile.length());
			String headerKey = "Content-Disposition";
			String headerValue = String.format("attachment; filename=\"%s\"", downloadFile.getName());
			response.setHeader(headerKey, headerValue);
			OutputStream outStream = response.getOutputStream();

			byte[] buffer = new byte[4096];
			int bytesRead = -1;

			while ((bytesRead = inStream.read(buffer)) != -1) {
				outStream.write(buffer, 0, bytesRead);
			}

			inStream.close();
			outStream.close();
		} catch (IOException e) {
			logger.info("check exception" + e);
		}
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/UpdateReportTransferAction" }, method = RequestMethod.GET)
	@ResponseBody
	public String UpdateReportTransferAction(@RequestParam("barcode") String barcode, @RequestParam("data") String data,
			@RequestParam("action") String action, @RequestParam("version_type") String version_type,
			@RequestParam("language") String language, HttpServletRequest request) {
		if (geneticService.UpdateReportTransferAction(barcode, data, action, version_type, language)) {
			return "Record successfully updated!";
		}
		return "Record  updation failure";

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/GenerateBulkSet")
	@ResponseBody
	public String getAllBarcodeDataForBulkProcessing(@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate, HttpServletRequest request) {
		List<GeneReportDataPojo> ReportData = geneticService.getAllBarcodeDataForBulkProcessing(startdate, enddate);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ReportData);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/getAllSmsData.htm")
	@ResponseBody
	public String getAllSmsData(@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate,
			@RequestParam("reportStatus") String reportStatus, @RequestParam("version_type") String version_type,
			HttpServletRequest request) {
		List<GeneReportDataPojo> ReportData = geneticService.getAllSmsData(startdate, enddate, reportStatus,
				version_type);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ReportData);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/SetbulkPermission")
	@ResponseBody
	public String SetbulkPermission(@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate, @RequestParam("version_type") String version_type,
			HttpServletRequest request) {
		String result = geneticService.SetbulkPermission(startdate, enddate, version_type);
		return result;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/getAllSummaryReportSmsEmailData.htm")
	@ResponseBody
	public String getAllSummaryReportSmsEmailData(@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate, @RequestParam("reportStatus") String reportStatus,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {
		List<GeneReportDataPojo> ReportData = geneticService.getAllSummaryReportSmsEmailData(startdate, enddate,
				reportStatus, version_type);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ReportData);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/SendSMSForSummaryReport")
	@ResponseBody
	public String SendSMSForSummaryReport(@RequestParam("barcode") String barcode,
			@RequestParam("contact_number") String contact_number, @RequestParam("version_type") String version_type,
			HttpServletRequest request, Principal principal) {

		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Date currentdatetime = new Date();

		String postData = "";
		String retval = "";

		// give all Parameters In String
		String User = "indusplus"; /* User Name on SMS Country */
		String passwd = "smsplus"; /* Password */
		String mobilenumber;
		if (contact_number.length() == 10) {
			mobilenumber = "91" + contact_number;
		} else {
			mobilenumber = contact_number;
		}

		/* No. of Mobile Numbers */

		// mobilenumber = "919529508975";

		barcode = encrypt(barcode);

		String message = "Congratulations, Your DNAwise Genetics Summary Report is now available @ https://iconnect.indushealthplus.com/LMS/Genetics/Sw?g="
				+ barcode + "=&v=" + version_type
				+ ". The password is the same as your DNAwise Report. Regards -Indus Health Plus Pvt Ltd";
		String sid = "INDUSP"; /* Sender Id */
		String mtype = "N";
		String DR = "Y";

		try {

			postData += "User=" + URLEncoder.encode(User, "UTF-8") + "&passwd=" + passwd + "&mobilenumber="
					+ mobilenumber + "&message=" + URLEncoder.encode(message, "UTF-8") + "&sid=" + sid + "&mtype="
					+ mtype + "&DR=" + DR;

			URL url = new URL("http://smscountry.com/SMSCwebservice_Bulk.aspx");
			/* URL url = new URL("http://www.smscountry.com/index.aspx"); */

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
			logger.info(dateFormat.format(DateTime) + "-" + "INSIDE END :: SMSSOF msg sent to Cell no:" + mobilenumber);
		} catch (Exception mex) {
			logger.info("-" + "INSIDE Catch :: SMSSOF msg sent to Cell no:" + mobilenumber);
			mex.printStackTrace();
			return "Failure";
		}
		return "sucess";
	}

	@RequestMapping(value = { "/Genetics/Sw" }, method = RequestMethod.GET)
	public void downloadSummaryPdf(@RequestParam("g") String generate, @RequestParam("v") String version_type,
			HttpServletRequest request, HttpServletResponse response) {

		try {

			byte[] dectryptArray = generate.getBytes();
			byte[] decarray = Base64.decodeBase64(dectryptArray);
			String decstr = new String(decarray, "UTF-8");
			String barcodeno = decstr;

			String language = "English";
			@SuppressWarnings("unused")

			List<GeneReportDataPojo> ListOfGeneReportDataPojo = geneticService.getListOfGeneReportData(barcodeno,
					language, version_type);
			String Name = ListOfGeneReportDataPojo.get(0).getNAME().trim().toUpperCase();
			String beneficary_id = ListOfGeneReportDataPojo.get(0).getBENEFICARY_ID().trim().toUpperCase();
			List<GeneSummaryReportPojo> SummaryReportDetails = geneticService
					.getSummaryReportDataforSmsEmail(beneficary_id, version_type);

			String mergedFileLocation = SummaryReportDetails.get(0).getReport_path().trim();
			File downloadFile = new File(mergedFileLocation);
			FileInputStream inStream = new FileInputStream(downloadFile);
			String mimeType = "application/octet-stream";
			response.setContentType(mimeType);
			response.setContentLength((int) downloadFile.length());
			String headerKey = "Content-Disposition";
			String headerValue = String.format("attachment; filename=\"%s\"", downloadFile.getName());
			response.setHeader(headerKey, headerValue);
			OutputStream outStream = response.getOutputStream();

			byte[] buffer = new byte[4096];
			int bytesRead = -1;

			while ((bytesRead = inStream.read(buffer)) != -1) {
				outStream.write(buffer, 0, bytesRead);
			}

			inStream.close();
			outStream.close();
		} catch (IOException e) {
			logger.info("check exception" + e);
		}
	}

	@RequestMapping(value = { "/Genetics/Mw" }, method = RequestMethod.GET)
	@ResponseBody
	public String OpenMedSummaryPdf(@RequestParam("g") String generate, HttpServletRequest request,
			HttpServletResponse response) {

		try {
			byte[] dectryptArray = generate.getBytes();
			byte[] decarray = Base64.decodeBase64(dectryptArray);
			String decstr = new String(decarray, "UTF-8");
			String barcodeno = decstr;
			System.out.println("enter into mw");
			String language = "English";
			@SuppressWarnings("unused")
			List<MEDNAwiseSumaryReportPojo> ListOfGeneReportDataPojo = geneticService
					.getListOfGeneMedsummaryReportData(barcodeno, language);
			String Name = ListOfGeneReportDataPojo.get(0).getBENEFICIARY_NAME().trim().toUpperCase();
			String beneficary_id = ListOfGeneReportDataPojo.get(0).getBENEFICIARY_ID().trim().toUpperCase();
			List<MEDNAwiseSumaryReportPojo> SummaryReportDetails = geneticService
					.getMedSummaryReportDataforSmsEmail(beneficary_id);

			String mergedFileLocation = SummaryReportDetails.get(0).getREPORT_PATH().trim();
			File downloadFile = new File(mergedFileLocation);
			FileInputStream inStream = new FileInputStream(downloadFile);
			String mimeType = "application/octet-stream";
			response.setContentType(mimeType);
			response.setContentLength((int) downloadFile.length());
			String headerKey = "Content-Disposition";
			String headerValue = String.format("attachment; filename=\"%s\"", downloadFile.getName());
			response.setHeader(headerKey, headerValue);
			OutputStream outStream = response.getOutputStream();

			byte[] buffer = new byte[4096];
			int bytesRead = -1;

			while ((bytesRead = inStream.read(buffer)) != -1) {
				outStream.write(buffer, 0, bytesRead);
			}

			inStream.close();
			outStream.close();
		} catch (IOException e) {
			logger.info("check exception" + e);
		}
		return "Success";

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/UpdateSummaryReportSmsEmailSendStatus" }, method = RequestMethod.GET)
	@ResponseBody
	public String UpdateSummaryReportSmsEmailSendStatus(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("data") String data, @RequestParam("action") String action,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {

		if (geneticService.UpdateSummaryReportSmsEmailSendStatus(beneficary_id, data, action, version_type)) {
			return "Record successfully updated!";
		}
		return "Record  updation failure";

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/SendEmailForSummaryReport" }, method = RequestMethod.GET)
	@ResponseBody
	public String SendEmailForSummaryReport(@RequestParam("barcode") String barcode,
			@RequestParam("email_id") String email_id, @RequestParam("version_type") String version_type,
			HttpServletRequest request, Principal principal) {

		String language = "English";
		List<GeneReportDataPojo> ListOfGeneReportDataPojo = geneticService.getListOfGeneReportData(barcode, language,
				version_type);

		String Name = ListOfGeneReportDataPojo.get(0).getNAME().trim().toUpperCase();
		String beneficary_id = ListOfGeneReportDataPojo.get(0).getBENEFICARY_ID().trim().toUpperCase();
		String Barcode = ListOfGeneReportDataPojo.get(0).getBARCODE().trim().toUpperCase();
		List<GeneSummaryReportPojo> SummaryReportDetails = geneticService.getSummaryReportData(beneficary_id,
				version_type);

		String file_name = SummaryReportDetails.get(0).getReport_path().trim();

		file_name = file_name.replaceAll("%20", " ");

		// email_id = "rohitfulari22@gmail.com";
		// email_id = "dknaukari@gmail.com";
		// String location = "";
		// file_name = "//172.16.1.252//Genetic_SFTP//V2//ENGLISH//2019-12-31/" +
		// file_name;
		Barcode = encrypt(Barcode);
		file_name = "https://iconnect.indushealthplus.com/LMS/Genetics/Sw?g=" + Barcode;
		Boolean mails = UtilityClass.callToSendEmail("SUMMARY_REPORT_EMAIL", "" + file_name, "" + email_id,
				"www.indushealthplus.com", version_type, ListOfGeneReportDataPojo.get(0).getNAME().trim());
		return mails.toString();
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("Genetics/GeneFoodSourcesStaticData")
	@ResponseBody
	public String GetGenFoodSourcesDataReport(Model model) {
		List<GeneFoodSourcesStaticDataPojo> ListOfGenFoodSourcesData = geneticService.getListOfGenFoodSourcesData();
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ListOfGenFoodSourcesData);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("Genetics/GeneHindiRefStaticData")
	@ResponseBody
	public String GetGenHindiRefDataReport(Model model) {
		List<GeneHindiRefStaticDataPojo> ListOfGenHindiRefData = geneticService.getListOfGenHindiRefData();
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ListOfGenHindiRefData);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("Genetics/GeneGlossaryStaticData")
	@ResponseBody
	public String GetGenGlossaryDataReport(Model model) {
		List<GeneGlossaryStaticDataPojo> ListOfGenGlossaryData = geneticService.getListOfGenGlossaryData();
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ListOfGenGlossaryData);
	}

	@RequestMapping(value = { "/Genetics/GetReportPathOfSummary" }, method = RequestMethod.GET)
	@ResponseBody
	public String GetReportPathOfSummary(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {
		String status = geneticService.GetReportPathOfSummary(beneficary_id, version_type);

		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(status);
	}

	@RequestMapping(value = { "/Genetics/DwM" }, method = RequestMethod.GET)
	public void downloadPdfMarathi(@RequestParam("g") String generate, @RequestParam("v") String version_type,
			HttpServletRequest request, HttpServletResponse response) {
		try {
			byte[] dectryptArray = generate.getBytes();
			byte[] decarray = Base64.decodeBase64(dectryptArray);
			String decstr = new String(decarray, "UTF-8");
			String barcodeno = decstr;
			String language = "Marathi";
			@SuppressWarnings("unused")
			List<GeneReportDataPojo> ListOfGeneNutriReportDataPojo = geneticService
					.getListOfGenNutriReportData(barcodeno, language, version_type);
			List<GeneReportDataPojo> ListOfGeneReportDataPojo = geneticService.getListOfGeneReportData(barcodeno,
					language, version_type);
			String Name = ListOfGeneReportDataPojo.get(0).getNAME().trim().toUpperCase();
			String mergedFileLocation = ListOfGeneReportDataPojo.get(0).getMAR_REPORT_LOC().trim();
			if (mergedFileLocation != null) {
				File downloadFile = new File(mergedFileLocation);
				FileInputStream inStream = new FileInputStream(downloadFile);
				String mimeType = "application/octet-stream";
				response.setContentType(mimeType);
				response.setContentLength((int) downloadFile.length());
				String headerKey = "Content-Disposition";
				String headerValue = String.format("attachment; filename=\"%s\"", downloadFile.getName());
				response.setHeader(headerKey, headerValue);
				OutputStream outStream = response.getOutputStream();

				byte[] buffer = new byte[4096];
				int bytesRead = -1;

				while ((bytesRead = inStream.read(buffer)) != -1) {
					outStream.write(buffer, 0, bytesRead);
				}

				inStream.close();
				outStream.close();
			} else {
				logger.info("No record in db");
			}
		} catch (IOException e) {
			logger.info("check exception" + e);
		}
	}

	@RequestMapping(value = { "/Genetics/DwH" }, method = RequestMethod.GET)
	public void downloadPdfHindi(@RequestParam("g") String generate, @RequestParam("v") String version_type,
			HttpServletRequest request, HttpServletResponse response) {
		try {

			byte[] dectryptArray = generate.getBytes();
			byte[] decarray = Base64.decodeBase64(dectryptArray);
			String decstr = new String(decarray, "UTF-8");
			String barcodeno = decstr;
			String language = "Hindi";
			@SuppressWarnings("unused")
			List<GeneReportDataPojo> ListOfGeneNutriReportDataPojo = geneticService
					.getListOfGenNutriReportData(barcodeno, language, version_type);
			List<GeneReportDataPojo> ListOfGeneReportDataPojo = geneticService.getListOfGeneReportData(barcodeno,
					language, version_type);
			String Name = ListOfGeneReportDataPojo.get(0).getNAME().trim().toUpperCase();
			String mergedFileLocation = ListOfGeneReportDataPojo.get(0).getHIN_REPORT_LOC().trim();
			File downloadFile = new File(mergedFileLocation);
			FileInputStream inStream = new FileInputStream(downloadFile);
			String mimeType = "application/octet-stream";
			response.setContentType(mimeType);
			response.setContentLength((int) downloadFile.length());
			String headerKey = "Content-Disposition";
			String headerValue = String.format("attachment; filename=\"%s\"", downloadFile.getName());
			response.setHeader(headerKey, headerValue);
			OutputStream outStream = response.getOutputStream();

			byte[] buffer = new byte[4096];
			int bytesRead = -1;

			while ((bytesRead = inStream.read(buffer)) != -1) {
				outStream.write(buffer, 0, bytesRead);
			}

			inStream.close();
			outStream.close();
		} catch (IOException e) {
			logger.info("check exception" + e);
		}
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/GetDataforSmsEmail" }, method = RequestMethod.GET)
	@ResponseBody
	public String GetDataforSmsEmail(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {

		List<GeneSummaryReportPojo> ListOfGeneReportDataPojo = geneticService.GetDataforSmsEmail(beneficary_id,
				version_type);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ListOfGeneReportDataPojo);

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/SendSWhatsappMessageForGeneticReport")
	@ResponseBody
	public String SendSWhatsappMessageForGeneticReport(@RequestParam("barcode") String barcode,
			@RequestParam("contact_number") String contact_number, @RequestParam("version_type") String version_type,
			@RequestParam("langSms") String langSms, HttpServletRequest request, Principal principal) {

		String name = geneticService.getDataForWhatsapp(barcode, version_type);

		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

		String postData = "";
		String retval = "Resp=";
		String mobilenumber = contact_number; /* No. of Mobile Numbers */
		logger.info("contact_number" + contact_number);

		if (contact_number.length() == 10) {
			mobilenumber = "91" + contact_number;
		} else {
			mobilenumber = contact_number;
		}
		mobilenumber="919822710179";

		barcode = encrypt(barcode);
		String userid = "indushealthwa";
		String wabaNumber = "919049022222";
		String output = "json";
		String msgType = "text";
		String templateName = "wadnawiserepor";
		String sendMethod = "quick";
		String message = null;
		String path = "https://iconnect.indushealthplus.com/LMS/Genetics/Dw?g=" + barcode + "&v=" + version_type;
		String msg = "Dear " + name + ",\r\n" + "*Congratulations*, Your DNAwise Genetics Report is now available @ "
				+ path + ". Click to view and call 9049033333 to schedule your HRA and Genetics counseling.\r\n"
				+ "\r\n" + "Your report is also available on the mobile app.\r\n"
				+ "For Android user click here https://tinyurl.com/y4rqsbaq\r\n"
				+ "For IOS user click here https://tinyurl.com/y4ygbemw\r\n" + "\r\n" + "Regards,\r\n"
				+ "Indus Health Plus Pvt Ltd";

		logger.info("message" + msg);
		String apikey = "9b63e2e2e720b920acdc2c8d7045350c3746e0a7";
		try {
			postData = "userid=" + URLEncoder.encode(userid, "UTF-8") + "&msg=" + URLEncoder.encode(msg, "UTF-8")
					+ "&wabaNumber=" + URLEncoder.encode(wabaNumber, "UTF-8") + "&output="
					+ URLEncoder.encode(output, "UTF-8") + "&mobile=" + URLEncoder.encode(mobilenumber, "UTF-8")
					+ "&sendMethod=" + URLEncoder.encode(sendMethod, "UTF-8") + "&msgType="
					+ URLEncoder.encode(msgType, "UTF-8") + "&templateName=" + URLEncoder.encode(templateName, "UTF-8");

			URL url = new URL("https://theultimate.io/WAApi/send?" + postData);
			HttpURLConnection urlconnection = (HttpURLConnection) url.openConnection();
			urlconnection.setRequestMethod("POST");
			urlconnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
			urlconnection.setRequestProperty("apikey", apikey);
			urlconnection.setDoOutput(true);
			urlconnection.setDoInput(true);

			try (OutputStream outputStream = urlconnection.getOutputStream()) {
				byte[] requestBodyBytes = postData.getBytes(StandardCharsets.UTF_8);
				outputStream.write(requestBodyBytes, 0, requestBodyBytes.length);
			}
			int responseCode = urlconnection.getResponseCode();

			BufferedReader in = new BufferedReader(new InputStreamReader(urlconnection.getInputStream()));
			String decodedString;
			while ((decodedString = in.readLine()) != null) {
				retval += decodedString;
			}
			logger.info("Msg is sent from SMS Api");
			retval = "Sucess";
			urlconnection.disconnect();
			in.close();
			Date DateTime = new Date();
			logger.info(dateFormat.format(DateTime) + "-" + "INSIDE END :: SMSSOF msg sent to Cell no:" + mobilenumber);
		} catch (Exception mex) {
			logger.info("-" + "INSIDE Catch :: SMSSOF msg sent to Cell no:" + mobilenumber);
			mex.printStackTrace();
			return "Failure";
		}
		return retval;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/SendSWhatsappMessageForSummaryReport")
	@ResponseBody
	public String SendSWhatsappMessageForSummaryReport(@RequestParam("barcode") String barcode,
			@RequestParam("contact_number") String contact_number, @RequestParam("version_type") String version_type,
			HttpServletRequest request, Principal principal) {

		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		String mobilenumber; /* No. of Mobile Numbers */

		if (contact_number.length() == 10) {
			mobilenumber = "91" + contact_number;
		} else {
			mobilenumber = contact_number;
		}
		// mobilenumber="919529508975";
		barcode = encrypt(barcode);
		String token = "5fe191c9758e0af4e5752909";
		String message = "Congratulations, Your DNAwise Genetics Summary Report is now available @ https://iconnect.indushealthplus.com/LMS/Genetics/Sw?g="
				+ barcode + "&v=" + version_type + ". " + "The password is the same as your DNAwise Report." + '\n'
				+ '\n' + "Your report is also available on the mobile app." + '\n'
				+ "For Android user click here https://tinyurl.com/y4rqsbaq" + '\n'
				+ "For IOS user click here https://tinyurl.com/y4ygbemw" + '\n' + '\n'
				+ "Kindly save this number for future updates." + '\n' + '\n' + "Regards," + '\n'
				+ "Indus Health Plus Pvt Ltd";
		String postData = "";
		String retval = "";

		try {
			postData = "token=" + URLEncoder.encode(token, "UTF-8") + "&phone="
					+ URLEncoder.encode(mobilenumber, "UTF-8") + "&message=" + URLEncoder.encode(message, "UTF-8");
			URL url = new URL("https://enotify.app/api/sendText?" + postData);
			HttpURLConnection urlconnection = (HttpURLConnection) url.openConnection();
			urlconnection.setRequestMethod("GET");
			urlconnection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
			urlconnection.setDoOutput(true);
			BufferedReader in = new BufferedReader(new InputStreamReader(urlconnection.getInputStream()));
			String decodedString;
			while ((decodedString = in.readLine()) != null) {
				retval += decodedString;
			}
			logger.info("Msg is sent from SMS Api");

			in.close();
			Date DateTime = new Date();
			logger.info(dateFormat.format(DateTime) + "-" + "INSIDE END :: SMSSOF msg sent to Cell no:" + mobilenumber);
		} catch (Exception mex) {
			logger.info("-" + "INSIDE Catch :: SMSSOF msg sent to Cell no:" + mobilenumber);
			mex.printStackTrace();
			return "Failure";
		}
		return "sucess";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/getGeneticReportOnBeneficaryID" }, method = RequestMethod.GET)
	@ResponseBody
	public String getGeneticReportOnBeneficaryID(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {
		// language = "English";
		List<GeneReportDataPojo> ListOfGeneReportDataPojo = geneticService
				.getListOfGeneReportDataOnBeneficaryID(beneficary_id, version_type);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ListOfGeneReportDataPojo);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/getMedReport" }, method = RequestMethod.GET)
	@ResponseBody
	public String getMedReport(@RequestParam("beneficary_id") String beneficary_id, HttpServletRequest request) {
		// language = "English";
		List<GeneReportDataPojo> ListOfGeneReportDataPojo = geneticService
				.getListOfMedReportDataOnBeneficaryID(beneficary_id);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ListOfGeneReportDataPojo);
	}

	@PreAuthorize("isFullyAuthenticated()")

	@RequestMapping(value = { "/Genetics/Reportencrypt" }, method = RequestMethod.GET)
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

	@RequestMapping(value = { "/Genetics/Op" }, method = RequestMethod.GET)
	public void OpenPdf(@RequestParam("g") String generate, @RequestParam("v") String version_type,
			@RequestParam("l") String languagetype, HttpServletRequest request, HttpServletResponse response) {
		try {
			// INTERNAL PRUPOSE - NOTE- LANG - DON'T DO FOR D
			String mergedFileLocation = null;
			byte[] dectryptArray = generate.getBytes();
			byte[] decarray = Base64.decodeBase64(dectryptArray);
			String decstr = new String(decarray, "UTF-8");
			String barcodeno = decstr;
			@SuppressWarnings("unused")
			String language = null;
			if (languagetype.equalsIgnoreCase("E")) {
				language = "English";
			} else if (languagetype.equalsIgnoreCase("M")) {
				language = "Marathi";
			} else if (languagetype.equalsIgnoreCase("H")) {
				language = "Hindi";
			} else {
				language = "English";
			}

			List<GeneReportDataPojo> ListOfGeneNutriReportDataPojo = geneticService
					.getListOfGenNutriReportData(barcodeno, language, version_type);
			List<GeneReportDataPojo> ListOfGeneReportDataPojo = geneticService.getListOfGeneReportData(barcodeno,
					language, version_type);
			String Name = ListOfGeneReportDataPojo.get(0).getNAME().trim().toUpperCase();
			if (language.equalsIgnoreCase("English")) {
				mergedFileLocation = ListOfGeneReportDataPojo.get(0).getENG_REPORT_LOC().trim();
			} else if (language.equalsIgnoreCase("Marathi")) {
				mergedFileLocation = ListOfGeneReportDataPojo.get(0).getMAR_REPORT_LOC().trim();
			} else {
				mergedFileLocation = ListOfGeneReportDataPojo.get(0).getHIN_REPORT_LOC().trim();
			}
			try {
				File file = new File(mergedFileLocation);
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
		} catch (IOException e) {
			logger.info("check exception" + e);
		}
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/UpdateBmiAgainstBeneficaryID" }, method = RequestMethod.GET)
	@ResponseBody
	public String UpdateBmiAgainstBeneficaryID(@RequestParam("bmiresult") String bmiresult,
			@RequestParam("beneficary_id") String beneficary_id, @RequestParam("version_type") String version_type,
			HttpServletRequest request) {

		if (geneticService.UpdateBmiAgainstBeneficaryID(bmiresult, beneficary_id, version_type)) {
			return "Record successfully updated!";

		} else {

		}
		return "Record  updation failure";

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/getAddtionalRemark" }, method = RequestMethod.GET)
	@ResponseBody
	public String getAddtionalRemark(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {

		List<GeneCounselingReportPojo> ListOfGeneReportDataPojo = geneticService
				.getAddtionalRemarkDetails(beneficary_id, version_type);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ListOfGeneReportDataPojo);

	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/getCustAddtionalRemark" }, method = RequestMethod.GET)
	@ResponseBody
	public String getCustAddtionalRemark(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("version_type") String version_type, 
			@RequestParam("brand") String brand, HttpServletRequest request) {
		System.out.println("brand="+brand);

		List<GeneCounselingReportPojo> ListOfGeneReportDataPojo = geneticService
				.getCustAddtionalRemarkDetails(beneficary_id, version_type,brand);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ListOfGeneReportDataPojo);

	}

	@SuppressWarnings("unchecked")
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/getRecommendation" }, method = RequestMethod.GET)
	@ResponseBody
	public String getRecommendation(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {

		Set<GeneSummaryAutoMasterDataPojo> ListOfrecmd = geneticService.getRecommendationDetails(beneficary_id,
				version_type);
		@SuppressWarnings({ "rawtypes" })
		List SemiFinaldata = new ArrayList(ListOfrecmd);
		Collections.sort(SemiFinaldata, new GeneRecommendationDataComparatoer());
		List<GeneReportDataPojo> Datalist = (List<GeneReportDataPojo>) SemiFinaldata;
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(Datalist);

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/getCovidData" }, method = RequestMethod.GET)
	@ResponseBody
	public String getCovidData(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {

		List<GeneCounselingSummaryStaticDataPojo> ListOfGeneReportDataPojo = geneticService
				.getCovidDataResult(beneficary_id, version_type);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ListOfGeneReportDataPojo);

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/checkAgeCategory" }, method = RequestMethod.GET)
	@ResponseBody
	public String checkAgeCategory(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {
		String data = geneticService.checkAgeCategory(beneficary_id, version_type);
		return data;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/getAddonGeneticsReport" }, method = RequestMethod.GET)
	@ResponseBody
	public String getAddonGeneticsReport(@RequestParam("barcode") String barcodeno,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {
		String data = geneticService.getAddonGeneticsReport(barcodeno, version_type);
		return data;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/GetDataforSmsEmailForGenetic" }, method = RequestMethod.GET)
	@ResponseBody
	public String GetDataforSmsEmailForGenetic(@RequestParam("barcodeno") String barcodeno,
			@RequestParam("version_type") String version_type, @RequestParam("language") String language,
			HttpServletRequest request) {

		List<GeneSummaryReportPojo> ListOfGeneReportDataPojo = geneticService.GetDataforSmsEmailForGenetic(barcodeno,
				version_type, language);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ListOfGeneReportDataPojo);

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/getGeneticDataForEmailIdUpdate.htm" }, method = RequestMethod.GET)
	@ResponseBody
	public String GetGeneCustomerData(@RequestParam("barcode") String barcodeno,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {

		List<GeneReportDataPojo> ListOfGeneReportDataPojo = geneticService.GetDataforEmailUpdate(barcodeno,
				version_type);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ListOfGeneReportDataPojo);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/UpdateEmailIdIDAgainstBarcode.htm" }, method = RequestMethod.GET)
	@ResponseBody
	public String updateEmailId(@RequestParam("barcode") String barcodeno,
			@RequestParam("version_type") String version_type, @RequestParam("email_id") String email_id,
			HttpServletRequest request, Principal principal) {

		System.out.println(barcodeno + "" + version_type + "" + email_id);
		String status = geneticService.updateEmailId(barcodeno, version_type, email_id);

		return status;
	}

	// -------------MEDNAWise --------------------------

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/getMednawiseReport.htm" }, method = RequestMethod.GET)
	@ResponseBody
	public String getAllMEDNAWiseReport(@RequestParam("ReportLanguage") String language,
			@RequestParam("barcodeno") String barcodeno, HttpServletRequest request, HttpServletResponse response) {
		List<MedReportDataPojo> MednawiseReportData = geneticService.getListOfMednawiseReportsData(language, barcodeno);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(MednawiseReportData);
	}

	@SuppressWarnings("unchecked")
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/getMednawsieSummaryReport")
	@ResponseBody
	public String getmedSummaryReport(@RequestParam("beneficary_id") String beneficary_id, HttpServletRequest request) {
		List<MEDNAwiseSumaryReportPojo> medSummaryReport = medService.getMedSummaryReport(beneficary_id);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(medSummaryReport);
	}

	@SuppressWarnings("unchecked")
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/MedSummaryReportData.htm" }, method = RequestMethod.POST)
	@ResponseBody
	public String medSummaryReportData(@RequestParam("action") String action,
			@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("present_medical_surgical_history") String present_medical_surgical_history,
			@RequestParam("genetic_counseling_notes") String genetic_counseling_notes,
			@RequestParam("present_medications") String present_medications, HttpServletRequest request,
			HttpServletResponse response) {
		System.out.println("MedSummaryReportData");
		String val = "fail";
		if (action.equalsIgnoreCase("insert")) {
			System.out.println("if");
			if (medService.insertmednawisesummary(beneficary_id, present_medical_surgical_history,
					genetic_counseling_notes)) {
				if (medService.AddPresentMedications(beneficary_id, present_medications)) {
					// List<MEDNAwiseSumaryReportPojo> summaryReport =
					// medService.getMednawiseSummaryReport(beneficary_id);
					Gson gson = new GsonBuilder().serializeNulls().create();
					val = gson.toJson("insert");
				}
			}
		} else {
			System.out.println("else");
			if (medService.updatePresentMedications(beneficary_id, present_medications)) {
				if (medService.AddPresentMedications(beneficary_id, present_medications)) {
					if (medService.updatemednawisesummary(beneficary_id, present_medical_surgical_history,
							genetic_counseling_notes)) {
						// List<MEDNAwiseSumaryReportPojo> summaryReport =
						// medService.getMednawiseSummaryReport(beneficary_id);
						Gson gson = new GsonBuilder().serializeNulls().create();
						val = gson.toJson("update");
					}
				}
			}
		}
		return val;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/getAllMEDNAwiseSummaryReport.htm")
	@ResponseBody
	public String getAllMEDNAwiseSummaryReport(@RequestParam("startdate") String benificiary_id,
			HttpServletRequest request) {
		List<MEDNAwiseSumaryReportPojo> summaryReport = medService.getMednawiseSummaryReport(benificiary_id);
		Gson create = new GsonBuilder().serializeNulls().create();
		String json = create.toJson(summaryReport);
		return create.toJson(summaryReport);
	}

	@RequestMapping(value = { "/Genetics/Md" }, method = RequestMethod.GET)
	@ResponseBody
	public String OpenMedPdf(@RequestParam("path") String barcodeno, @RequestParam("reportType") String reportType,
			HttpServletRequest request, HttpServletResponse response) {
		try {
			String language = "ENGLISH";
			String reportPath = null;
			byte[] dectryptArray = barcodeno.getBytes();
			byte[] decarray = Base64.decodeBase64(dectryptArray);
			String barcode = new String(decarray, "UTF-8");
			logger.info("Barcode No : " + barcodeno);
			List<MedReportDataPojo> MednawiseReportData = geneticService.getListOfMednawiseReportsData(language,
					barcode);
			for (MedReportDataPojo medData : MednawiseReportData) {
				reportPath = medData.getREPORT_LOC();
			}
			if (reportType.equalsIgnoreCase("v1")) {
				reportPath = "//172.16.1.252/Genetic_SFTP/MEDNAWISEREPORTS/" + barcode + ".pdf";
			} else {
				reportPath = "//172.16.1.252/Genetic_SFTP/MEDNAWISEREPORTS_116_Drugs/" + barcode + ".pdf";
			}

			// mergedFileLocation =
			// "//172.16.1.252//Genetic_SFTP//MEDNAWISEREPORTS//15001710820456.pdf";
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
	@RequestMapping(value = { "/Genetics/UpdateComments.htm" }, method = RequestMethod.GET)
	@ResponseBody
	public String UpdateComments(@RequestParam("comments") String comments, @RequestParam("barcodeno") String barcodeno,
			HttpServletRequest request, HttpServletResponse response) {
		String updatestatus = geneticService.updateComments(comments, barcodeno);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(updatestatus);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/SendSMSForMedReport")
	@ResponseBody
	public String SendSMSForMedReport(@RequestParam("urlval") String urlval,
			@RequestParam("contact_number") String contact_number, HttpServletRequest request,
			HttpServletResponse response) {
		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Date currentdatetime = new Date();

		String postData = "";
		String retval = "Resp=";

		// give all Parameters In String
		String User = "indusplus";
		String passwd = "smsplus";
		String mobilenumber = contact_number;
		logger.info("contact_number" + contact_number);

		// mobilenumber = "9423509008";
		String message = "Congratulations, Your MEDNAwise Genetics Report is now available @ https://iconnect.indushealthplus.com/LMS/Genetics/Md?path="
				+ urlval + " " + "Click here to Download. Please download the app to check your Genetic Report. "
				+ "https://www.indushealthplus.com/download-app.html " + "Regards -Indus Health Plus Pvt Ltd";
		logger.info("message" + message);
		String sid = "INDUSP";
		String mtype = "N";
		String DR = "Y";

		try {

			postData += "User=" + URLEncoder.encode(User, "UTF-8") + "&passwd=" + passwd + "&mobilenumber="
					+ mobilenumber + "&message=" + URLEncoder.encode(message, "UTF-8") + "&sid=" + sid + "&mtype="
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
			logger.info(dateFormat.format(DateTime) + "-" + "INSIDE END :: SMSSOF msg sent to Cell no:" + mobilenumber);
		} catch (Exception mex) {
			logger.info("-" + "INSIDE Catch :: SMSSOF msg sent to Cell no:" + mobilenumber);
			mex.printStackTrace();
			return "Failure";
		}

		return "SUCCESS";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/sendEmailForMedReport")
	@ResponseBody
	public String SendEmailForMedReport(@RequestParam("barcodeno") String barcodeno,
			@RequestParam("langSms") String lang, @RequestParam("email_id") String email_id,
			@RequestParam("urlval") String file_name, @RequestParam("reportType") String reportType) {
		List<MedReportDataPojo> MednawiseReportData = geneticService.getListOfMednawiseReportsData(lang, barcodeno);
		String name = null;
		for (MedReportDataPojo mednawiseReportData : MednawiseReportData) {
			name = mednawiseReportData.getNAME();
		}
		// email_id="qa@indushealthplus.com";
		Boolean mails = UtilityClass.callToSendEmail("MEDNAWISE_REPORT_EMAIL", "" + file_name, "" + email_id,
				"www.indushealthplus.com", "" + reportType + "", "" + name + "");// ListOfGeneReportDataPojo.get(0).getNAME().trim()
		return "SUCCESS";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/getRevisedMedReports")
	@ResponseBody
	public String getRevisedMedReports(@RequestParam("barcodeno") String barcodeno,
			@RequestParam("langSms") String lang) {
		String revisedBarcode = geneticService.getListOfMednawiseRevisedReportsData();
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(revisedBarcode);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/updateMedReportStatus")
	@ResponseBody
	public String updateMedReportStatus(@RequestParam("barcode") String barcodeno,
			@RequestParam("comment") String comment) {
		String revisedBarcode = geneticService.updateMedReportStatus(barcodeno, comment);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(revisedBarcode);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/updateSmsSentReportStatus")
	@ResponseBody
	public void updateSmsSentReportStatus(@RequestParam("barcode") String barcodeno) {
		geneticService.updateSmsSentReportStatus(barcodeno);

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/updateEmailSentReportStatus")
	@ResponseBody
	public void updateEmailSentReportStatus(@RequestParam("barcode") String barcodeno) {
		geneticService.updateEmailSentReportStatus(barcodeno);

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/MednawiseGeneticNotes")
	@ResponseBody
	public StringBuffer getGender(String beneficiary_id) {
		StringBuffer genderdata = medService.getGenderdata(beneficiary_id);
		return genderdata;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/checkMEDSummaryReportExistence" }, method = RequestMethod.GET)
	@ResponseBody
	public String checkMedSummaryReportExistence(@RequestParam("beneficary_id") String beneficary_id,
			HttpServletRequest request) {
		String reportExistence = medService.checkMEDSummaryReportExistence(beneficary_id);
		return reportExistence;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/SendToPhysicianMedSummary" }, method = RequestMethod.GET)
	@ResponseBody
	public String SendToPhysicianMedSummary(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("status") String status, HttpServletRequest request) {

		if (medService.updateMedPhysicianStatus(beneficary_id, status)) {
			// if (geneticService.updatPhysicianStatusfollowupmaster(beneficary_id,
			// status,version_type )) {
			return "Record successfully updated!";
		} else {

		}
		return "Record updation failure";

	}

	/*
	 * @PreAuthorize("isFullyAuthenticated()")
	 * 
	 * @RequestMapping("/Genetics/sendEmailForMedSummaryReport")
	 * 
	 * @ResponseBody public String
	 * SendEmailForMedSummaryReport(@RequestParam("barcode") String
	 * barcode, @RequestParam("email_id") String email_id) { //
	 * List<MedReportDataPojo> MednawiseReportData =
	 * geneticService.getListOfMednawiseReportsData(barcodeno);
	 * System.out.println(barcode); System.out.println(email_id); String file_name =
	 * "NA"; email_id="rohit.fulari@indushealthplus.com"; Boolean mails =
	 * UtilityClass.callToSendEmail("MED_SUMMARY_REPORT_EMAIL", "" + file_name, "" +
	 * email_id, "www.indushealthplus.com","" ,""
	 * );//ListOfGeneReportDataPojo.get(0).getNAME().trim() return "SUCCESS"; }
	 */

	@SuppressWarnings("unchecked")
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/GetMedSummaryAutoData" }, method = RequestMethod.GET)
	@ResponseBody
	public String GetMedSummaryAutoData(@RequestParam("beneficary_id") String beneficary_id,
			HttpServletRequest request) {
		List<MEDNAwiseSumaryReportPojo> MedSummaryReportDetails = medService.getMedSummaryReportData(beneficary_id);
		List<MEDNAwiseSumaryReportPojo> presentMedications = medService.getPresentMedications(beneficary_id);
		List<MEDNAwiseSumaryReportPojo> FinalReport = new ArrayList<MEDNAwiseSumaryReportPojo>();
		FinalReport.addAll(MedSummaryReportDetails);
		FinalReport.addAll(presentMedications);

		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(FinalReport);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/checkGenderForStaticData" }, method = RequestMethod.GET)
	@ResponseBody
	public String getStaticData(@RequestParam("beneficary_id") String beneficary_id, HttpServletRequest request) {
		String reportExistence = medService.checkGenderForStaticData(beneficary_id);
		StringBuffer staticData = medService.getStaticData(beneficary_id, reportExistence);
		return staticData.toString();
	}

	/*
	 * @PreAuthorize("isFullyAuthenticated()")
	 * 
	 * @RequestMapping(value = { "/Genetics/insertPresentMedications" }, method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public String
	 * AddPresentMedications(@RequestParam("beneficary_id") String
	 * beneficary_id,@RequestParam("trade_name") String
	 * trade_name,@RequestParam("generic_name") String generic_name,
	 * HttpServletRequest request) { String reportExistence =
	 * medService.AddPresentMedications(beneficary_id,trade_name,generic_name);
	 * return reportExistence; }
	 */

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/deletePresentMedications" }, method = RequestMethod.GET)
	@ResponseBody
	public String DeletePresentMedications(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("trade_name") String trade_name, @RequestParam("generic_name") String generic_name,
			HttpServletRequest request) {
		String reportExistence = medService.deletePresentMedications(beneficary_id, trade_name, generic_name);
		return reportExistence;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/checkMedPhysicianSendStatus" }, method = RequestMethod.GET)
	@ResponseBody
	public String checkMedPhysicianSendStatus(@RequestParam("beneficary_id") String beneficary_id,
			HttpServletRequest request) {
		String reportExistence = medService.checkMedPhysicianSendStatus(beneficary_id);
		return reportExistence;
	}

	@SuppressWarnings("unchecked")
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/getMedSummaryPdfReport" }, method = RequestMethod.GET)
	@ResponseBody
	public ModelAndView getMedSummaryPdfReport(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("printtype") String printtype, HttpServletRequest request) {

		List<MEDNAwiseSumaryReportPojo> MedSummaryReportDetails = medService.getMedSummaryReportData(beneficary_id);
		List<MEDNAwiseSumaryReportPojo> presentMedications = medService.getPresentMedications(beneficary_id);

		@SuppressWarnings("rawtypes")
		List FinalReport = new ArrayList(MedSummaryReportDetails);
		FinalReport.addAll(presentMedications);

		if (FinalReport.isEmpty()) {
			return new ModelAndView("exportMedSummaryReport", "MedSummaryData", "not exist");
		} else {
			if (printtype.equalsIgnoreCase("printable")) {
				return new ModelAndView("exportMedSummaryReport", "MedSummaryDataprintable", FinalReport);
			} else {
				return new ModelAndView("exportMedSummaryReport", "MedSummaryData", FinalReport);
			}
		}
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/GetMedSummaryReportfilename" }, method = RequestMethod.GET)
	@ResponseBody
	public String GetMedSummaryReportfilename(@RequestParam("beneficary_id") String beneficary_id,
			HttpServletRequest request) {

		List<MEDNAwiseSumaryReportPojo> SummaryReportDetails = medService.getMedSummaryReportData(beneficary_id);
		String drive = "D://";
		String EHR_ID = null;
		String BARCODE = null;
		try {
			for (MEDNAwiseSumaryReportPojo patient : SummaryReportDetails) {
				if (patient.getEHR_ID() != null || !patient.getEHR_ID().isEmpty()) {
					EHR_ID = patient.getEHR_ID().trim();
					BARCODE = patient.getBARCODE_ID().trim();
				} else {
					EHR_ID = "null";
				}

			}
		} catch (Exception e) {
			logger.info(e);
		}
		Date mdDate = new Date();
		SimpleDateFormat mdyFormat = new SimpleDateFormat("MM-dd-yyyy");
		String mdy = mdyFormat.format(mdDate);
		String Name = SummaryReportDetails.get(0).getBENEFICIARY_NAME();
		Name = Name.trim().toUpperCase();

		String mergedFileLocation = "D://" + BARCODE + "_" + Name + "_MedSummary.Pdf";

		return mergedFileLocation;

	}

	@RequestMapping(value = { "/Genetics/readMedSummaryPdf" }, method = RequestMethod.GET)
	public void readMedSummaryPdf(@RequestParam("pdfFileName") String pdfFileName, HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		try {
			logger.info("pdfFileName : " + pdfFileName);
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
	@RequestMapping("/Genetics/getAllMedSummaryReportSmsEmailData.htm")
	@ResponseBody
	public String getAllmEDSummaryReportSmsEmailData(@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate, HttpServletRequest request) {

		List<MEDNAwiseSumaryReportPojo> ReportData = medService.getAllmEDSummaryReportSmsEmailData(startdate, enddate,
				"ok");
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ReportData);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/getDataForMedSummaryReportSmsEmailData.htm")
	@ResponseBody
	public String getDataForMedSummaryReportSmsEmailData(@RequestParam("beneficiary_id") String beneficiary_id,
			HttpServletRequest request) {

		List<MEDNAwiseSumaryReportPojo> ReportData1 = medService.getAllmEDSummaryReportSmsEmailData(beneficiary_id,
				"ok");

		List<Map<String, String>> result = new ArrayList<>();
		for (MEDNAwiseSumaryReportPojo item : ReportData1) {
			Map<String, String> map = new HashMap<>();
			map.put("BARCODE_ID", item.getBARCODE_ID());
			map.put("CONTACT_NO", item.getCONTACT_NO());
			map.put("EMAIL_ID", item.getEMAIL_ID());
			result.add(map);
		}
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(result);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/SendSMSForMedSummaryReport")
	@ResponseBody
	public String SendSMSForMedSummaryReport(@RequestParam("barcode") String barcode,
			@RequestParam("contact_number") String contact_number, HttpServletRequest request, Principal principal) {

		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Date currentdatetime = new Date();

		String postData = "";
		String retval = "";

		// give all Parameters In String
		String User = "indusplus"; /* User Name on SMS Country */
		String passwd = "smsplus"; /* Password */
		String mobilenumber;
		if (contact_number.length() == 10) {
			mobilenumber = "91" + contact_number;
		} else {
			mobilenumber = contact_number;
		}

		/* No. of Mobile Numbers */

		// mobilenumber = "919503981570";

		barcode = encrypt(barcode);

		String message = "Congratulations, Your MEDNAwise Genetics Summary Report is now available @ https://iconnect.indushealthplus.com/LMS/Genetics/Mw?g="
				+ barcode + "Regards -Indus Health Plus Pvt Ltd";
		// "Congratulations, Your DNAwise Genetics Summary Report is now available @
		// https://iconnect.indushealthplus.com/LMS/Genetics/Mw?g="+barcode+". The
		// password is the same as your DNAwise Report. Regards -Indus Health Plus Pvt
		// Ltd";
		String sid = "INDUSP"; /* Sender Id */
		String mtype = "N";
		String DR = "Y";

		try {

			postData += "User=" + URLEncoder.encode(User, "UTF-8") + "&passwd=" + passwd + "&mobilenumber="
					+ mobilenumber + "&message=" + URLEncoder.encode(message, "UTF-8") + "&sid=" + sid + "&mtype="
					+ mtype + "&DR=" + DR;

			URL url = new URL("http://smscountry.com/SMSCwebservice_Bulk.aspx");
			/* URL url = new URL("http://www.smscountry.com/index.aspx"); */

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
			logger.info(dateFormat.format(DateTime) + "-" + "INSIDE END :: SMSSOF msg sent to Cell no:" + mobilenumber);
		} catch (Exception mex) {
			logger.info("-" + "INSIDE Catch :: SMSSOF msg sent to Cell no:" + mobilenumber);
			mex.printStackTrace();
			return "Failure";
		}
		return "sucess";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/SendEmailForMedSummaryReport" }, method = RequestMethod.GET)
	@ResponseBody
	public String SendEmailForMedSummaryReport(@RequestParam("barcode") String barcode,
			@RequestParam("email_id") String email_id, HttpServletRequest request, Principal principal) {

		List<MEDNAwiseSumaryReportPojo> ReportData = medService.getListOfMedReportData(barcode);

		String Name = ReportData.get(0).getBENEFICIARY_NAME().trim().toUpperCase();
		String beneficary_id = ReportData.get(0).getBENEFICIARY_ID().trim().toUpperCase();
		String Barcode = ReportData.get(0).getBARCODE_ID().trim().toUpperCase();
		/*
		 * List<GeneSummaryReportPojo> SummaryReportDetails =
		 * geneticService.getSummaryReportData(beneficary_id,version_type);
		 * 
		 * String file_name = SummaryReportDetails.get(0).getReport_path().trim();
		 * file_name = file_name.replaceAll("%20", " ");
		 */

		// email_id = "pratiksha.patil@indushealthplus.com";
		// email_id = "dknaukari@gmail.com";
		// String location = "";
		// file_name = "//172.16.1.252//Genetic_SFTP//V2//ENGLISH//2019-12-31/" +
		// file_name;
		Barcode = encrypt(Barcode);
		String file_name = "https://iconnect.indushealthplus.com/LMS/Genetics/Mw?g=" + Barcode;
		Boolean mails = UtilityClass.callToSendEmail("MED_SUMMARY_REPORT_EMAIL", "" + file_name, "" + email_id,
				"www.indushealthplus.com", null, "" + Name + "");
		return mails.toString();
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/getAllMednawiseSummaryReports.htm")
	@ResponseBody
	public String getAllMednawiseSummaryReport(@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate, @RequestParam("reportStatus") String reportStatus,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {
		List<MEDNAwiseSumaryReportPojo> ReportData = medService.getAllMednawiseSummaryReport(startdate, enddate,
				reportStatus, version_type);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ReportData);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/CheckMedSummaryReportStatus" }, method = RequestMethod.GET)
	@ResponseBody
	public String CheckMedSummaryReportStatus(@RequestParam("beneficary_id") String beneficary_id,
			HttpServletRequest request) {
		List<MEDNAwiseSumaryReportPojo> status = medService.getMedSummaryReportStatus(beneficary_id);

		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(status);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/getRecordIdOnBeneficaryId" }, method = RequestMethod.GET)
	@ResponseBody
	public String getRecordIdOnBeneficaryId(@RequestParam("beneficary_id") String beneficary_id,
			HttpServletRequest request) {
		String data = medService.getRecordIdOnBeneficaryId(beneficary_id);
		return data;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/checkIfNotOpenMedSummary" }, method = RequestMethod.GET)
	@ResponseBody
	public String recordTrackerMedSummary(@RequestParam("recordId") Integer recordId,
			@RequestParam(value = "purpose", required = false) String purpose, Principal principal) {
		return medService.checkIfNotOpenMedSummary(recordId, purpose, principal);
	}

	@RequestMapping(value = { "/Genetics/GetReportPathOfMedSummary" }, method = RequestMethod.GET)
	@ResponseBody
	public String GetReportPathOfMedSummary(@RequestParam("beneficary_id") String beneficary_id,
			HttpServletRequest request) {
		String status = medService.GetReportPathOfMedSummary(beneficary_id);

		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(status);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/SaveMedSummaryPDFToHRA" }, method = RequestMethod.GET)
	@ResponseBody
	public String SaveMedSummaryPDFToHRA(@RequestParam("filename") String filename,
			@RequestParam("beneficary_id") String beneficary_id, HttpServletRequest request) {

		NtlmPasswordAuthentication auth = new NtlmPasswordAuthentication(null, "indus", "indus@123");
		File file = new File(filename);
		String result = "failure";
		com.jcraft.jsch.Session session_of_sftp = null;
		Channel channel = null;
		ChannelSftp channelSftp = null;
		String SFTPWORKINGDIR = null;

		SFTPWORKINGDIR = "/Genetic_SFTP/MEDNAWISE_SUMMARY/";
		String SFTPHOST = "172.16.1.252";
		int SFTPPORT = 8711;
		// uat server
		String SFTPUSER = "Ops_Gen";
		String SFTPPASS = "industig@123";
		logger.info("Med file : " + file);
		try {
			if (file.exists()) {
				JSch.setLogger(new SftpLogger());
				JSch jsch = new JSch();
				session_of_sftp = jsch.getSession(SFTPUSER, SFTPHOST, SFTPPORT);
				session_of_sftp.setPassword(SFTPPASS);
				java.util.Properties config = new java.util.Properties();
				config.put("StrictHostKeyChecking", "no");
				session_of_sftp.setConfig(config);
				session_of_sftp.connect();
				channel = session_of_sftp.openChannel("sftp");
				channel.connect();
				channelSftp = (ChannelSftp) channel;

				SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");

				String dir = simpleDateFormat.format(new Date());
				SftpATTRS attrs = null;
				try {
					logger.info("dir" + SFTPWORKINGDIR + dir);
					attrs = channelSftp.stat(SFTPWORKINGDIR + dir);

				} catch (Exception e) {
					logger.info(SFTPWORKINGDIR + dir + " not found");
				}

				if (attrs != null) {
					logger.info("Directory exists IsDir=" + attrs.isDir());

					SFTPWORKINGDIR = SFTPWORKINGDIR + dir + "/";
					channelSftp.cd(SFTPWORKINGDIR);
					String fileoffinalreport = file.getAbsolutePath();
					channelSftp.put(fileoffinalreport, SFTPWORKINGDIR, ChannelSftp.OVERWRITE);
					result = "Sucess";

				} else {
					channelSftp.cd(SFTPWORKINGDIR);
					channelSftp.mkdir(dir);
					SFTPWORKINGDIR = SFTPWORKINGDIR + dir + "/";

					String fileoffinalreport = file.getAbsolutePath();
					channelSftp.put(fileoffinalreport, SFTPWORKINGDIR, ChannelSftp.OVERWRITE);
					result = "Sucess";
				}
			}
		} catch (Exception ex) {
			result = "fail";
			ex.printStackTrace();
		} finally {
			channelSftp.exit();
			channel.disconnect();
			session_of_sftp.disconnect();
		}
		return result;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/MedSummaryReportApproved" }, method = RequestMethod.GET)
	@ResponseBody
	public String MedSummaryReportApproved(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("status") String status, @RequestParam("comment") String comment,
			@RequestParam("path") String path, HttpServletRequest request) {
		if (medService.updatMedSummaryReportStatus(beneficary_id, status, comment, path)) {
			/*
			 * if (medService.updateMedSummaryReportStatusfollowupmaster(beneficary_id,
			 * status, comment,path)) { System.out.println("Record successfully updated!");
			 */
			return "Record successfully updated!";
			// }
		} else {
			return "Record  updation failure";
		}

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/GetMedDataforSmsEmail" }, method = RequestMethod.GET)
	@ResponseBody
	public String GetMedDataforSmsEmail(@RequestParam("beneficary_id") String beneficary_id,
			HttpServletRequest request) {

		List<MEDNAwiseSumaryReportPojo> ListOfGeneReportDataPojo = medService.GetMedDataforSmsEmail(beneficary_id);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ListOfGeneReportDataPojo);

	}

	@SuppressWarnings("unchecked")
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/getMedSummaryReportData.htm")
	@ResponseBody
	public String getMedSummaryReportData(@RequestParam("beneficary_id") String beneficary_id,
			HttpServletRequest request) {
		List<MEDNAwiseSumaryReportPojo> ListOfGeneReportDataPojo = medService.getMedReportData(beneficary_id);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ListOfGeneReportDataPojo);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/UpdateMedSummaryReportSmsEmailSendStatus" }, method = RequestMethod.GET)
	@ResponseBody
	public String UpdateMedSummaryReportSmsEmailSendStatus(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("data") String data, @RequestParam("action") String action, HttpServletRequest request) {

		if (medService.UpdateMedSummaryReportSmsEmailSendStatus(beneficary_id, data, action)) {
			return "Record successfully updated!";
		}
		return "Record  updation failure";
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/SendMedSummaryPhysicianComment" }, method = RequestMethod.GET)
	@ResponseBody
	public String SendMedSummaryPhysicianComment(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("phy_status") String phy_status, @RequestParam("phy_comment") String phy_comment,
			HttpServletRequest request) {
		if (medService.updatePhysicianComment(beneficary_id, phy_status, phy_comment)) {
			return "Record successfully updated!";
		} else {
			return "Record  updation failure";
		}
	}

	@RequestMapping(value = { "/Genetics/GetReportPathOfMednawise" }, method = RequestMethod.GET)
	@ResponseBody
	public String GetReportPathOfMednawise(@RequestParam("barcodeno") String barcodeno, HttpServletRequest request) {
		String status = medService.GetReportPathOfMednawise(barcodeno);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(status);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/getAllMedReportSmsEmailData.htm")
	@ResponseBody
	public String getAllMedReportSmsEmailData(@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate, HttpServletRequest request) throws ParseException {
		/*
		 * SimpleDateFormat formatter=new SimpleDateFormat("dd-MM-yyyy"); Date
		 * startDate=formatter.parse(startdate); Date endDate=formatter.parse(enddate);
		 * SimpleDateFormat simpleformat = new SimpleDateFormat("MMM-dd-yyyy");
		 */
		List<MEDNAwiseSmsEmailData> ReportData = geneticService.getAllMedReportSmsEmailData(startdate, enddate);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ReportData);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/Genetics/getMedGeneData")
	@ResponseBody
	public String getUserTrackInfoIHP(@RequestParam("barcode") String barcode, HttpServletRequest request)
			throws JSONException, SQLException, ClassNotFoundException, ParseException {
		System.out.println("barcode : " + barcode);
		List<MedGeneExportPojo> userInfoIHP = geneticService.getMedGeneExportData(barcode);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(userInfoIHP);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "**/exportMedGenedata" }, method = RequestMethod.GET)
	public ModelAndView exportCorporateFollowupReportsIHP(@RequestParam("barcode") String barcode,
			HttpServletRequest request) throws JSONException, SQLException, ClassNotFoundException, ParseException {
		List<MedGeneExportPojo> userInfoIHP = geneticService.getMedGeneExportData(barcode);
		return new ModelAndView("exportMedGenelist", "userTrackExportList", userInfoIHP);

	}

	@RequestMapping(value = { "/Genetics/getAllRelation" }, method = RequestMethod.GET)
	@ResponseBody
	public String getRelation() {
		List<Relation> Relation = registerServies.getAllRelation();
		return UtilityClass.convertorJson(Relation);
	}

	@RequestMapping("/Genetics/getNutritionData")
	@ResponseBody
	public String getNutritionData() throws IOException {
		Map<String, Object> response = new HashMap<>();
		response.put("macronutrientRiskData", geneticService.getOutcomesByCategory("Macronutrient RIsk"));
		response.put("macronutrientBenefitData", geneticService.getOutcomesByCategory("Macronutrient Benefit"));
		response.put("micronutrientRiskData", geneticService.getOutcomesByCategory("Micronutrient Risk"));
		response.put("habitsAndAllergyData", geneticService.getOutcomesByCategory("Habits and Allergy"));
		response.put("nutritionalBenefitData", geneticService.getOutcomesByCategory("Nutritional Benefit"));

		ObjectMapper objectMapper = new ObjectMapper();
		try {
			return objectMapper.writeValueAsString(response);
		} catch (JsonProcessingException e) {
			e.printStackTrace();
			return "{}";
		}
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/Genetics/getPersonalDetails")
	@ResponseBody
	public String getPersonalDetails(@RequestParam("beneficary_id") String beneficary_id,
			@RequestParam("version_type") String version_type, HttpServletRequest request) {

		List<PersonalDetailsPojo> ListOfPersonalDetailsPojo = geneticService.getPersonalDetails(beneficary_id,
				version_type);

		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(ListOfPersonalDetailsPojo);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/Genetics/getTargetObjective")
	@ResponseBody
	public String getTargetObjective() {
		List<TargetObjective> targetObjectives = geneticService.getTargetObjective();

		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(targetObjectives);
	}

	@RequestMapping("/Genetics/getHabitData")
	@ResponseBody
	public String getHabitData() throws IOException {
		List<Map<String, Object>> habitData = geneticService.getHabitData();
		System.out.println("habitData=" + habitData);

		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(habitData);

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/Genetics/getPossibleOutcomeByTraits1")
	@ResponseBody
	public String getPossibleOutcomeByTraits1() {
		System.out.println("getPossibleOutcomeByTraits1");

		List<IhpGeneNutriResult> traits1 = geneticService.getTraits1PosssibleOutcome();

		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(traits1);

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/Genetics/getPossibleOutcomeByTraits2")
	@ResponseBody
	public String getPossibleOutcomeByTraits2() {
		System.out.println("getPossibleOutcomeByTraits2");

		List<IhpGeneNutriResult> traits1 = geneticService.getTraits2PosssibleOutcome();

		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(traits1);

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/Genetics/getPossibleOutcomeByTraits3")
	@ResponseBody
	public String getPossibleOutcomeByTraits3() {
		System.out.println("getPossibleOutcomeByTraits2");

		List<IhpGeneNutriResult> traits1 = geneticService.getTraits3PosssibleOutcome();

		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(traits1);

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/Genetics/getFitnessDetailsByPower_Vs_Endurance", method = RequestMethod.GET)
	@ResponseBody
	public String getFitnessDetailsByPower_Vs_ENDURANCE(@RequestParam(required = false) String type) {
		List<NutriSummaryMaster> fitnessDetails = new ArrayList<>();

		switch (type) {
		case "1":
			fitnessDetails = geneticService.getFitnessDetailsByPower_Vs_ENDURANCE1();
			break;
		case "2":
			fitnessDetails = geneticService.getFitnessDetailsByPower_Vs_ENDURANCE2();
			break;
		case "3":
			fitnessDetails = geneticService.getFitnessDetailsByPower_Vs_ENDURANCE3();
			break;
		case "4":
			fitnessDetails = geneticService.getFitnessDetailsByPower_Vs_ENDURANCE4();
			break;
		case "5":
			fitnessDetails = geneticService.getFitnessDetailsByPower_Vs_ENDURANCE5();
			break;
		default:

			return new Gson().toJson("Invalid type specified.");
		}

		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(fitnessDetails);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/Genetics/getFitnessDetailsByBenefits", method = RequestMethod.GET)
	@ResponseBody
	public String getFitnessDetailsByBenefits(@RequestParam(required = false) String type) {
		List<NutriSummaryMaster> fitnessDetails;

		switch (type) {
		case "1":
			fitnessDetails = geneticService.getFitnessDetailsByBenefits_With_Exercise1();
			break;
		case "2":
			fitnessDetails = geneticService.getFitnessDetailsByBenefits_With_Exercise2();
			break;
		case "3":
			fitnessDetails = geneticService.getFitnessDetailsByBenefits_With_Exercise3();
			break;
		case "4":
			fitnessDetails = geneticService.getFitnessDetailsByBenefits_With_Exercise4();
			break;
		default:
			return new Gson().toJson("Invalid type specified.");
		}

		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(fitnessDetails);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/Genetics/getFitnessBenefitsDetails")
	@ResponseBody
	public String getFitnessBenefitsDetails() {

		List<NutriSummaryMaster> fitness_data = geneticService.getFitnessBenefitsDetails();

		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(fitness_data);

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/Genetics/getFitnessPowerDetails")
	@ResponseBody
	public String getFitnessPowerDetails() {

		List<NutriSummaryMaster> fitness_data = geneticService.getFitnessPowerDetails();

		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(fitness_data);

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/Genetics/getFitnessRiskDetails")
	@ResponseBody
	public String getFitnessRiskDetails() {

		List<NutriSummaryMaster> fitness_data = geneticService.getFitnessRiskDetails();

		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(fitness_data);

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/Genetics/TraitRiskCategory", method = RequestMethod.GET)
	@ResponseBody
	public String getTraitRiskCategory(@RequestParam("beneficiary_id") String beneficiary_id,
			HttpServletRequest request) {
		String riskCategory = null;
		String bmiType = geneticService.getBMI_TYPE(beneficiary_id);
		String riskCategory1 = geneticService.getTraitRiskCategoryforPostExercise(beneficiary_id);
		String riskCategory2 = geneticService.getTraitRiskCategoryforLikelihoodofInjury(beneficiary_id);
		String riskCategory3 = geneticService.getTraitRiskCategoryforResponsetoPain(beneficiary_id);
		String riskCategory4 = geneticService.getTraitRiskCategoryforAchillesTendenopathy(beneficiary_id);
		String riskCategory5 = geneticService.getTraitRiskCategoryforMotivationtoExercise(beneficiary_id);

		Map<String, String> recommendationsMap = new HashMap<>();
		recommendationsMap.put("bmiType", bmiType != null ? bmiType : "N/A");
		recommendationsMap.put("riskCategory1", riskCategory1 != null ? riskCategory : "N/A");
		recommendationsMap.put("riskCategory2", riskCategory2 != null ? riskCategory : "N/A");
		recommendationsMap.put("riskCategory3", riskCategory3 != null ? riskCategory : "N/A");
		recommendationsMap.put("riskCategory4", riskCategory4 != null ? riskCategory : "N/A");
		recommendationsMap.put("riskCategory5", riskCategory5 != null ? riskCategory : "N/A");
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(recommendationsMap);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/Genetics/BMI_TYPE", method = RequestMethod.GET)
	@ResponseBody
	public String getBMI(@RequestParam("beneficiary_id") String beneficiary_id, HttpServletRequest request) {
		String BMI_TYPE = geneticService.getBMI_TYPE(beneficiary_id);
		Map<String, String> recommendationsMap = new HashMap<>();

		if ("normal".equalsIgnoreCase(BMI_TYPE)) {
			BMI_TYPE = "BMI_NORMAL";
			recommendationsMap.put("recommendation1", geneticService.getRecommendations1(BMI_TYPE));
			recommendationsMap.put("recommendation1", geneticService.getRecommendations1(BMI_TYPE));
			recommendationsMap.put("recommendation2", geneticService.getRecommendations2(BMI_TYPE));
			recommendationsMap.put("recommendation3", geneticService.getRecommendations3(BMI_TYPE));
			recommendationsMap.put("recommendation4", geneticService.getRecommendations4(BMI_TYPE));
			recommendationsMap.put("recommendation5", geneticService.getRecommendations5(BMI_TYPE));
			recommendationsMap.put("recommendation6", geneticService.getRecommendations6(BMI_TYPE));
			recommendationsMap.put("recommendation6", geneticService.getRecommendations7(BMI_TYPE));
			recommendationsMap.put("recommendation8", geneticService.getRecommendations8(BMI_TYPE));
			recommendationsMap.put("recommendation9", geneticService.getRecommendations9(BMI_TYPE));
			recommendationsMap.put("fitness_risk_plan1", geneticService.getFitnessRiskPlan1(BMI_TYPE, beneficiary_id));
			recommendationsMap.put("fitness_risk_plan2", geneticService.getFitnessRiskPlan2(BMI_TYPE, beneficiary_id));
			recommendationsMap.put("fitness_risk_plan3", geneticService.getFitnessRiskPlan3(BMI_TYPE, beneficiary_id));
			recommendationsMap.put("fitness_risk_plan4", geneticService.getFitnessRiskPlan4(BMI_TYPE, beneficiary_id));
			recommendationsMap.put("fitness_risk_plan5", geneticService.getFitnessRiskPlan5(BMI_TYPE, beneficiary_id));

		} else if ("Underweight".equalsIgnoreCase(BMI_TYPE)) {
			BMI_TYPE = "BMI_UNDERWEIGHT";
			recommendationsMap.put("recommendation1", geneticService.getRecommendations1(BMI_TYPE));
			recommendationsMap.put("recommendation1", geneticService.getRecommendations1(BMI_TYPE));
			recommendationsMap.put("recommendation2", geneticService.getRecommendations2(BMI_TYPE));
			recommendationsMap.put("recommendation3", geneticService.getRecommendations3(BMI_TYPE));
			recommendationsMap.put("recommendation4", geneticService.getRecommendations4(BMI_TYPE));
			recommendationsMap.put("recommendation5", geneticService.getRecommendations5(BMI_TYPE));
			recommendationsMap.put("recommendation6", geneticService.getRecommendations6(BMI_TYPE));
			recommendationsMap.put("recommendation6", geneticService.getRecommendations7(BMI_TYPE));
			recommendationsMap.put("recommendation8", geneticService.getRecommendations8(BMI_TYPE));
			recommendationsMap.put("recommendation9", geneticService.getRecommendations9(BMI_TYPE));
			recommendationsMap.put("fitness_risk_plan1", geneticService.getFitnessRiskPlan1(BMI_TYPE, beneficiary_id));
			recommendationsMap.put("fitness_risk_plan2", geneticService.getFitnessRiskPlan2(BMI_TYPE, beneficiary_id));
			recommendationsMap.put("fitness_risk_plan3", geneticService.getFitnessRiskPlan3(BMI_TYPE, beneficiary_id));
			recommendationsMap.put("fitness_risk_plan4", geneticService.getFitnessRiskPlan4(BMI_TYPE, beneficiary_id));
			recommendationsMap.put("fitness_risk_plan5", geneticService.getFitnessRiskPlan5(BMI_TYPE, beneficiary_id));

		} else if ("Obesity".equalsIgnoreCase(BMI_TYPE)) {
			BMI_TYPE = "BMI_OVERWEIGHT";
			recommendationsMap.put("recommendation1", geneticService.getRecommendations1(BMI_TYPE));
			recommendationsMap.put("recommendation1", geneticService.getRecommendations1(BMI_TYPE));
			recommendationsMap.put("recommendation2", geneticService.getRecommendations2(BMI_TYPE));
			recommendationsMap.put("recommendation3", geneticService.getRecommendations3(BMI_TYPE));
			recommendationsMap.put("recommendation4", geneticService.getRecommendations4(BMI_TYPE));
			recommendationsMap.put("recommendation5", geneticService.getRecommendations5(BMI_TYPE));
			recommendationsMap.put("recommendation6", geneticService.getRecommendations6(BMI_TYPE));
			recommendationsMap.put("recommendation6", geneticService.getRecommendations7(BMI_TYPE));
			recommendationsMap.put("recommendation8", geneticService.getRecommendations8(BMI_TYPE));
			recommendationsMap.put("recommendation9", geneticService.getRecommendations9(BMI_TYPE));
			recommendationsMap.put("fitness_risk_plan1", geneticService.getFitnessRiskPlan1(BMI_TYPE, beneficiary_id));
			recommendationsMap.put("fitness_risk_plan2", geneticService.getFitnessRiskPlan2(BMI_TYPE, beneficiary_id));
			recommendationsMap.put("fitness_risk_plan3", geneticService.getFitnessRiskPlan3(BMI_TYPE, beneficiary_id));
			recommendationsMap.put("fitness_risk_plan4", geneticService.getFitnessRiskPlan4(BMI_TYPE, beneficiary_id));
			recommendationsMap.put("fitness_risk_plan5", geneticService.getFitnessRiskPlan5(BMI_TYPE, beneficiary_id));

		}

		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(recommendationsMap);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/Genetics/getTraitsAndOutcomes", method = RequestMethod.GET)
	@ResponseBody
	public String getTraitsAndOutcomes(@RequestParam("beneficary_id") String beneficaryId, HttpServletRequest request) {
		Map<String, Object> response = new HashMap<>();

		try {
			List<Map<String, Object>> traits = geneticService.getTraits(beneficaryId);

			List<String> possibleOutcomes1 = geneticService.getPossibleOutcomesByTrait1(traits);
			List<String> possibleOutcomes2 = geneticService.getPossibleOutcomesByTrait2(traits);
			List<String> possibleOutcomes3 = geneticService.getPossibleOutcomesByTrait3(traits);
			List<String> possibleOutcomes4 = geneticService.getPossibleOutcomesByTrait4(traits);
			List<String> possibleOutcomes5 = geneticService.getPossibleOutcomesByTrait5(traits);

			response.put("traits", traits);
			response.put("possibleOutcomes1", possibleOutcomes1);
			response.put("possibleOutcomes2", possibleOutcomes2);
			response.put("possibleOutcomes3", possibleOutcomes3);
			response.put("possibleOutcomes4", possibleOutcomes4);
			response.put("possibleOutcomes5", possibleOutcomes5);

		} catch (Exception e) {
			response.put("error", "An error occurred while retrieving traits and outcomes.");
			response.put("message", e.getMessage());
			e.printStackTrace();
		}

		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(response);
	}

	@SuppressWarnings("unchecked")
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/NewGeneSummaryReportData" }, method = RequestMethod.POST)
	@ResponseBody
	public String newGeneSummaryReportData(@RequestParam("action") String action,
			@RequestParam("beneficary_id") String beneficaryId, @RequestParam("personalData") String personalData,
			@RequestParam("fitnessData") String fitnessData, @RequestParam("FamilyObjects") String familyObjects,
			@RequestParam("ClinicalHistoryObjects") String clinicalHistoryObjects,
			@RequestParam("version_type") String versionType, @RequestParam("nutritionData") String nutritionData,
			@RequestParam("NutritionObjects") String nutritionObjects,
			@RequestParam("additional_remarks") String additionalRemarks, @RequestParam("habitData") String habitData,
			@RequestParam("healthData") String healthData, HttpServletRequest request, HttpServletResponse response) {
		/*
		 * System.out.println("Inside NewGeneSummaryReportData");
		 * System.out.println("Action: " + action); System.out.println("Beneficary ID: "
		 * + beneficaryId); System.out.println("Version Type: " + versionType);
		 * System.out.println("Personal Data: " + personalData);
		 * System.out.println("Family Objects: " + familyObjects);
		 * System.out.println("Clinical History Objects: " + clinicalHistoryObjects);
		 * System.out.println("Nutrition Objects: " + nutritionObjects);
		 * System.out.println("Additional Remarks: " + additionalRemarks);
		 * System.out.println("Habit Data: " + habitData);
		 * System.out.println("Nutrition Data: " + nutritionData);
		 * System.out.println("Fitness Data: " + fitnessData);
		 * System.out.println("Health Data: " + healthData);
		 */

		String responseVal = "fail";

		try {
			if (action.equalsIgnoreCase("insert")
					&& !geneticService.checkSummaryReportExistence(beneficaryId, versionType).equals("True")) {
				saveData(beneficaryId, versionType, clinicalHistoryObjects, familyObjects, personalData, nutritionData,
						nutritionObjects, habitData, fitnessData, healthData, additionalRemarks);
				responseVal = "success";
			} else {
				deleteData(beneficaryId, versionType);
				saveData(beneficaryId, versionType, clinicalHistoryObjects, familyObjects, personalData, nutritionData,
						nutritionObjects, habitData, fitnessData, healthData, additionalRemarks);
				responseVal = "success";
			}
		} catch (Exception e) {

		}

		return responseVal;

	}

	private void saveData(String beneficaryId, String versionType, String clinicalHistoryObjects, String familyObjects,
			String personalData, String nutritionData, String nutritionObjects, String habitData, String fitnessData,
			String healthData, String additionalRemarks) {
		geneticService.saveSummaryDetails(beneficaryId, versionType);
		geneticService.saveClinicalHistory(beneficaryId, clinicalHistoryObjects, versionType);
		geneticService.saveFamilyHistrory(beneficaryId, familyObjects, versionType);
		geneticService.savePersonalDetails(beneficaryId, personalData, versionType);
		geneticService.saveNutritionDetails(beneficaryId, nutritionData, versionType);
		geneticService.saveMicronutrientDetails(beneficaryId, nutritionObjects, versionType);
		geneticService.saveHabitDetails(beneficaryId, habitData, versionType);
		geneticService.saveFitnessDetails(beneficaryId, fitnessData, versionType);
		geneticService.saveHealthDetails(beneficaryId, healthData, versionType);
		geneticService.saveAdditionalRemark(beneficaryId, additionalRemarks, versionType);
	}

	private void deleteData(String beneficaryId, String versionType) {
		geneticService.deleteSummaryDetails(beneficaryId, versionType);
		geneticService.deleteClinicalHistory(beneficaryId, versionType);
		geneticService.deleteFamilyHistory(beneficaryId, versionType);
		geneticService.deletePersonalDetails(beneficaryId, versionType);
		geneticService.deleteNutritionDetails(beneficaryId, versionType);
		geneticService.deleteMicronutrientDetails(beneficaryId, versionType);
		geneticService.deleteHabitDetails(beneficaryId, versionType);
		geneticService.deleteFitnessDetails(beneficaryId, versionType);
		geneticService.deleteHealthDetails(beneficaryId, versionType);
		geneticService.deleteAdditionalRemark(beneficaryId, versionType);
	}
	

	@SuppressWarnings("unchecked")
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/getGneticsCustSummaryPdfReport" }, method = RequestMethod.GET)
	@ResponseBody
	public ModelAndView getGneticsCustSummaryPdfReport(
	        @RequestParam("beneficary_id") String beneficary_id,
	        @RequestParam("printtype") String printtype,
	        @RequestParam("version_type") String version_type,
	        @RequestParam("brand") String brand,
	        HttpServletRequest request) {

	    List<GeneSummaryReportPojo> SummaryReportDetails = geneticService.getSummaryReportData(beneficary_id, version_type);
	    List<GeneSummaryReportPojo> DiseaseDetails = geneticService.getDiseaseDetailsOfPatient(beneficary_id, version_type);
	    List<GeneSummaryReportPojo> FamilyDetails = geneticService.getFamilyDetailsOfPatient(beneficary_id, version_type);

	    List<GeneSummaryReportPojo> SemiFinalReport = new ArrayList<>(FamilyDetails);
	    List<GeneSummaryReportPojo> FinalReport = new ArrayList<>(SummaryReportDetails);

	    if (!FamilyDetails.isEmpty() && FamilyDetails.get(0).getAge_of_relative() != null) {
	        Collections.sort(SemiFinalReport, new GeneSummaryReportDataPojoComparatoer());
	        FinalReport.addAll(SemiFinalReport);
	    } else {
	        FinalReport.addAll(FamilyDetails);
	    }

	    if (!version_type.equalsIgnoreCase("v2.3")) {
	        FinalReport.addAll(DiseaseDetails);
	    }

	    // Return early if no data
	    if (FinalReport.isEmpty()) {
	        return new ModelAndView("exportSummaryReport", "SummaryData", "not exist");
	    }

	    // Prepare model
	    Map<String, Object> model = new HashMap<>();
	    model.put("SummaryData", FinalReport);
	    model.put("brand", brand);

	    // Choose correct view
	    if (printtype.equalsIgnoreCase("printable")) {
	        model.put("SummaryDataprintable", FinalReport);
	        return new ModelAndView("exportSummaryReport", model);
	    } else {
	       return new ModelAndView("exportSummaryReportCustmization", model);
	       
	    }
	}
	@SuppressWarnings("unchecked")
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/getMedCustSummaryPdfReport" }, method = RequestMethod.GET)
	@ResponseBody
	public ModelAndView getMedCustSummaryPdfReport(
	        @RequestParam("beneficary_id") String beneficary_id,
	        @RequestParam("brand") String brand,
	        @RequestParam("printtype") String printtype,
	        HttpServletRequest request) {

	    System.out.println("brand = " + brand);
	    System.out.println("printtype = " + printtype);

	    List<MEDNAwiseSumaryReportPojo> medSummaryReportDetails = medService.getMedSummaryReportData(beneficary_id);
	    List<MEDNAwiseSumaryReportPojo> presentMedications = medService.getPresentMedications(beneficary_id);

	    List<MEDNAwiseSumaryReportPojo> finalReport = new ArrayList<>();
	    finalReport.addAll(medSummaryReportDetails);
	    finalReport.addAll(presentMedications);

	    if (finalReport.isEmpty()) {
	        return new ModelAndView("exportMedSummaryReport", "MedSummaryData", "not exist");
	    }

	  
	    Map<String, Object> model = new HashMap<>();
	    model.put("MedSummaryData", finalReport);
	    model.put("brand", brand); 

	    if (printtype.equalsIgnoreCase("printable")) {
	        return new ModelAndView("exportMedSummaryReport", "MedSummaryDataprintable", finalReport); 
	    } else {
	        return new ModelAndView("exportMedSummaryReportCustmization", model);       
	    }
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/ReportGenarate" }, method = RequestMethod.GET)
	public String ReportGenarate(Model model) {
		return "Genetics/ReportGenarate";
	}
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/getGneticsB2BPdfReport" }, method = RequestMethod.GET)
	@ResponseBody
	public ModelAndView getGneticsB2BPdfReport(
	        @RequestParam("barcodeno") String barcodeno,
	        @RequestParam("language") String language, 
	        @RequestParam("product_name") String product_name,
	        @RequestParam("version_type") String version_type,
	        @RequestParam("reportpurpose") String reportpurpose,
	        HttpServletRequest request) {
	    
	    System.out.println("getGneticsB2BPdfReport");
	    System.out.println("product_name=" + product_name);
	    System.out.println("version_type="+version_type);

	  
	    List<GeneReportDataPojo> ListOfGeneNutriReportDataPojo = geneticService.getListOfGenNutriReportData(barcodeno, language, version_type);
	    List<GeneReportDataPojo> ListOfGeneReportDataPojo = geneticService.getListOfGeneReportData(barcodeno, language, version_type);

	    List<GeneReportDataPojo> SemiFinalReport = new ArrayList<>(ListOfGeneNutriReportDataPojo);

	  
	    if (!(version_type.equalsIgnoreCase("v2.2") || version_type.equalsIgnoreCase("v2.3"))) {
	        SemiFinalReport.addAll(ListOfGeneReportDataPojo);
	    }

	    Collections.sort(SemiFinalReport, new GeneReportDataPojoComparatoer());

	   
	    List<GeneReportDataPojo> patientDatalist = SemiFinalReport;

	    // Create the final report
	    List<GeneReportDataPojo> FinalReport = new ArrayList<>();
	    List<GeneReportDataPojo> HighFinalReport = new ArrayList<>();
	    List<GeneReportDataPojo> MediumFinalReport = new ArrayList<>();
	    List<GeneReportDataPojo> LowFinalReport = new ArrayList<>();
	    List<GeneReportDataPojo> TypicalFinalReport = new ArrayList<>();
	    List<GeneReportDataPojo> OtherFinalReport = new ArrayList<>();

	    // Version specific processing
	    if (version_type.equalsIgnoreCase("v2.2")) {
	        return generateVersion2_2Report(language, patientDatalist);
	    } else if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.1")) {	    
	    	System.out.println("aaaaaaaaa");
	        return generateVersion2Report(language, patientDatalist, product_name);
	    } else if (version_type.equalsIgnoreCase("v2.3")) {
	        return generateVersion2_3Report(language, patientDatalist);
	    } else if (version_type.equalsIgnoreCase("v2.4")) {
	        return generateVersion2_4Report(language, patientDatalist);
	    } else if (version_type.equalsIgnoreCase("v1")) {
	        return generateVersion1Report(language, reportpurpose, patientDatalist, HighFinalReport, MediumFinalReport, LowFinalReport, TypicalFinalReport, FinalReport);
	    } else {
	        // Default handling for unsupported version types
	        return new ModelAndView("exportGenePDFReportHindi", "GeneticspatientData", FinalReport);
	    }
	}

	private ModelAndView generateVersion2Report(String language, List<GeneReportDataPojo> patientDatalist, String product_name) {
	    // Fetch version-specific data
		System.out.println("inside generateVersion2Report");
	    List<GeneReportDataPojo> ListOfFoodSourcesData = geneticService.getListOfFoodSourcesData(language, "v2");
	    List<GeneReportDataPojo> ListOfFoodSources = geneticService.getListOfFoodSourcesDataForGlobalForHealthAndHabit("English", "v2");
	    List<GeneReportDataPojo> ListOfGlossary = geneticService.getListOfListOfGlossary(language, "v2");
	    List<GeneReportDataPojo> ListOfHindiRef = geneticService.getListOfHindiRef(language, "v2");

	    // Create a map to hold data for the view
	    Map<String, List<GeneReportDataPojo>> version2data = new HashMap<>();
	    version2data.put("dynamicdata", patientDatalist);
	    version2data.put("foodsource", ListOfFoodSourcesData);
	    version2data.put("glossary", ListOfGlossary);
	    version2data.put("hindiRef", ListOfHindiRef);
	    version2data.put("Food_Source", ListOfFoodSources);

	    // Adjust the report based on the product name
	    if ( language.equalsIgnoreCase("English") && product_name.equalsIgnoreCase("health")) {
	    	System.out.println("abcd");
	        return new ModelAndView("exportGenePDFReportVersion2Health", "GeneticspatientData", version2data);
	    } else if (language.equalsIgnoreCase("English") && product_name.equalsIgnoreCase("nutrition")) {
	        return new ModelAndView("exportGenePDFReportVersion2Nutri", "GeneticspatientData", version2data);
	    } else if (language.equalsIgnoreCase("English") && product_name.equalsIgnoreCase("fitness")) {
	        return new ModelAndView("exportGenePDFReportVersion2Fitness", "GeneticspatientData", version2data);
	    } else if (language.equalsIgnoreCase("English") && product_name.equalsIgnoreCase("Habit")) {
	        return new ModelAndView("exportGenePDFReportVersion2Habit", "GeneticspatientData", version2data);
	    } else if (language.equalsIgnoreCase("English") && product_name.equalsIgnoreCase("Health+Fitness")) {
	        return new ModelAndView("exportGenePDFReportVersion2HealthFitness", "GeneticspatientData", version2data);
	    } else if (language.equalsIgnoreCase("English") && product_name.equalsIgnoreCase("Health+Nutrition+Fitness")) {
	        return new ModelAndView("exportGenePDFReportVersion2HealthNutritionFitness", "GeneticspatientData", version2data);
	    }else if (language.equalsIgnoreCase("English") && product_name.equalsIgnoreCase("Health+Nutrition+Fitness+Habit")) {
	        return new ModelAndView("exportGenePDFReportVersion2", "GeneticspatientData", version2data);
	    } else if (language.equalsIgnoreCase("English") && product_name.equalsIgnoreCase("Health+Nutrition")) {
	        return new ModelAndView("exportGenePDFReportVersion2HealthNutrition", "GeneticspatientData", version2data);
	    }else if (language.equalsIgnoreCase("English") && product_name.equalsIgnoreCase("Nutrition+Fitness")) {
	        return new ModelAndView("exportGenePDFReportVersion2NutritionFitness", "GeneticspatientData", version2data);
	    }else if (language.equalsIgnoreCase("English") && product_name.equalsIgnoreCase("Nutrition+Fitness+Habit")) {
	        return new ModelAndView("exportGenePDFReportVersion2NutritionFitnessHabit", "GeneticspatientData", version2data);
	    }else if (language.equalsIgnoreCase("English") && product_name.equalsIgnoreCase("Fitness+Habit")) {
	        return new ModelAndView("exportGenePDFReportVersion2FitnessHabit", "GeneticspatientData", version2data);
	    }
	    else {
	        // Default handling if the product name doesn't match
	        return new ModelAndView("exportGenePDFReportVersion2", "GeneticspatientData", version2data);
	    }
	}
	private ModelAndView generateVersion2_2Report(String language, List<GeneReportDataPojo> patientDatalist) {
	    List<GeneReportDataPojo> ListOfFoodSourcesData = geneticService.getListOfFoodSourcesData(language, "v2.2");
	    List<GeneReportDataPojo> ListOfGlossary = geneticService.getListOfListOfGlossary(language, "v2.2");

	    Map<String, List<GeneReportDataPojo>> version2data = new HashMap<>();
	    version2data.put("dynamicdata", patientDatalist);
	    version2data.put("foodsource", ListOfFoodSourcesData);
	    version2data.put("glossary", ListOfGlossary);

	    return new ModelAndView("exportGenePDFReportVersion2.2", "GeneticspatientData", version2data);
	}

	private ModelAndView generateVersion2_3Report(String language, List<GeneReportDataPojo> patientDatalist) {
	    List<GeneReportDataPojo> ListOfFoodSourcesData = geneticService.getListOfFoodSourcesData(language, "v2.3");
	    List<GeneReportDataPojo> ListOfGlossary = geneticService.getListOfListOfGlossary(language, "v2.3");
	    List<GeneReportDataPojo> ListOfHindiRef = geneticService.getListOfHindiRef(language, "v2.3");

	    Map<String, List<GeneReportDataPojo>> version2data = new HashMap<>();
	    version2data.put("dynamicdata", patientDatalist);
	    version2data.put("foodsource", ListOfFoodSourcesData);
	    version2data.put("glossary", ListOfGlossary);
	    version2data.put("hindiRef", ListOfHindiRef);

	    if (language.equalsIgnoreCase("English")) {
	        return new ModelAndView("exportGenePDFReportVersion2.3", "GeneticspatientData", version2data);
	    } else if (language.equalsIgnoreCase("Marathi")) {
	        return new ModelAndView("exportGeneMarathiReportVersion2.3", "GeneticspatientData", version2data);
	    } else {
	        return new ModelAndView("exportGenePDFReportVersion2.3", "GeneticspatientData", version2data);
	    }
	}

	private ModelAndView generateVersion2_4Report(String language, List<GeneReportDataPojo> patientDatalist) {
	    List<GeneReportDataPojo> ListOfFoodSourcesData = geneticService.getListOfFoodSourcesData(language, "v2.4");
	    List<GeneReportDataPojo> ListOfGlossary = geneticService.getListOfListOfGlossary(language, "v2.4");
	    List<GeneReportDataPojo> ListOfHindiRef = geneticService.getListOfHindiRef(language, "v2.4");

	    Map<String, List<GeneReportDataPojo>> version2data = new HashMap<>();
	    version2data.put("dynamicdata", patientDatalist);
	    version2data.put("foodsource", ListOfFoodSourcesData);
	    version2data.put("glossary", ListOfGlossary);
	    version2data.put("hindiRef", ListOfHindiRef);

	    return new ModelAndView("exportGenePDFReportVersion2.4", "GeneticspatientData", version2data);
	}

	private ModelAndView generateVersion1Report(String language, String reportpurpose, List<GeneReportDataPojo> patientDatalist, 
	        List<GeneReportDataPojo> HighFinalReport, List<GeneReportDataPojo> MediumFinalReport, List<GeneReportDataPojo> LowFinalReport,
	        List<GeneReportDataPojo> TypicalFinalReport, List<GeneReportDataPojo> FinalReport) {
	    
	    // Categorize the data by risk category
	    for (GeneReportDataPojo patient : patientDatalist) {
	        if (patient.getRISK_CATEGORY().contains("Typical")) {
	            TypicalFinalReport.add(patient);
	        } else if (patient.getRISK_CATEGORY().contains("Low")) {
	            LowFinalReport.add(patient);
	        } else if (patient.getRISK_CATEGORY().contains("Medium")) {
	            MediumFinalReport.add(patient);
	        } else if (patient.getRISK_CATEGORY().contains("High")) {
	            HighFinalReport.add(patient);
	        } else {
	            // Other category
	            // OtherFinalReport.add(patient); // If you need to handle it later
	        }
	    }

	    FinalReport.addAll(TypicalFinalReport);
	    FinalReport.addAll(LowFinalReport);
	    FinalReport.addAll(MediumFinalReport);
	    FinalReport.addAll(HighFinalReport);

	    // Determine which report format to return
	    String viewName = "exportGenePDFReport";
	    if (language.equalsIgnoreCase("Marathi")) {
	        viewName = reportpurpose.equalsIgnoreCase("printable") ? "exportGenePDFReportMarathi" : "exportGenePDFReportMarathi";
	    } else if (language.equalsIgnoreCase("Hindi")) {
	        viewName = reportpurpose.equalsIgnoreCase("printable") ? "exportGenePDFReportHindi" : "exportGenePDFReportHindi";
	    }

	    return new ModelAndView(viewName, reportpurpose.equalsIgnoreCase("printable") ? "GeneticspatientDataPrint" : "GeneticspatientData", FinalReport);
	}
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/Genetics/GenarateReportHeathHabit" }, method = RequestMethod.GET)
	public String GenarateReportHeathHabit(Model model) {
		return "Genetics/GenarateReportHeathHabit";
	}

}
