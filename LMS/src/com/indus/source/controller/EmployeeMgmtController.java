package com.indus.source.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

import javax.servlet.http.HttpServletRequest;
import org.apache.log4j.Logger;
import org.json.JSONException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;
import com.indus.constant.UtilityClass;
import com.indus.security.CRMUser;
import com.indus.source.dao.EmployeeMgmtDAO;
import com.indus.source.form.EmployeeDSRMaster;
import com.indus.source.form.EmployeeSprintMaster;
import com.indus.source.form.EmployeeSprintSchedular;
import com.indus.source.form.EmployeeSuperProjectAndProjectTab;
import com.indus.source.form.EmployeeUserMappingTab;

@Controller
public class EmployeeMgmtController {

	static final Logger logger = Logger.getLogger("EmployeeMgmtController.class");
	@Autowired
	private EmployeeMgmtDAO employeeMgmtService;

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/emp/dsrManagement" }, method = RequestMethod.GET)
	public String returnView(HttpServletRequest request, Model model) {
		String path = request.getServletPath();
		if (path.contains("/emp/dsrManagement")) {
			return "/emp/dsrManagement";
		} else {
			return null;
		}
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/emp/dsrReportManagement" }, method = RequestMethod.GET)
	public String returnDsr(HttpServletRequest request, Model model) {
		String path = request.getServletPath();
		if (path.contains("/emp/dsrReportManagement")) {
			return "/emp/dsrReportManagement";
		} else {
			return null;
		}
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/emp/dsrSprintMaster" }, method = RequestMethod.GET)
	public String returnDsrSprintDetails(HttpServletRequest request, Model model) {
		String path = request.getServletPath();
		if (path.contains("/emp/dsrSprintMaster")) {
			return "/emp/dsrSprintMaster";
		} else {
			return null;
		}
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/emp/dsrSprintSchedular" }, method = RequestMethod.GET)
	public String returnDsrSprintSchedular(HttpServletRequest request, Model model) {
		String path = request.getServletPath();
		if (path.contains("/emp/dsrSprintSchedular")) {
			return "/emp/dsrSprintSchedular";
		} else {
			return null;
		}
	}
	
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/emp/dsrUserMappingTab" }, method = RequestMethod.GET)
	public String returnDsrUserMappingTab(HttpServletRequest request, Model model) {
		String path = request.getServletPath();
		if (path.contains("/emp/dsrUserMappingTab")) {
			return "/emp/dsrUserMappingTab";
		} else {
			return null;
		}
	}
	
	
	
	
	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/emp/dsrSuperProjectAndProjectTab" }, method = RequestMethod.GET)
	public String returnDsrSuperProjectAndProjectTab(HttpServletRequest request, Model model) {
		String path = request.getServletPath();
		if (path.contains("/emp/dsrSuperProjectAndProjectTab")) {
			return "/emp/dsrSuperProjectAndProjectTab";
		} else {
			return null;
		}
	}
	
	

	@RequestMapping(value = { "/emp/getUserMappingTab" }, method = RequestMethod.GET)
	@ResponseBody
	public String getUserMappingTab() {
		List<EmployeeUserMappingTab> employeeList = employeeMgmtService.getUserMappingTab();
		return UtilityClass.convertToJsonSerializeNulls(employeeList);

	}
	
	@RequestMapping(value = { "/emp/getSuperProjectAndProjectTab" }, method = RequestMethod.GET)
	@ResponseBody
	public String getSuperProjectAndProjectTab() {
		List<EmployeeSuperProjectAndProjectTab> employeeList = employeeMgmtService.getSuperProjectAndProjectTab();
		return UtilityClass.convertToJsonSerializeNulls(employeeList);

	}
	
	@RequestMapping(value = { "/emp/getEmployeesList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getEmployeesList(@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate,
			@RequestParam("startdate") String dept) {
		return UtilityClass.convertToJsonSerializeNulls(employeeMgmtService.getEmployeesList(startdate, enddate, dept));

	}

	@RequestMapping(value = { "emp/getEmployeeDSRProjectList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getAllVideoConsoleList() {
		List<String> employeeDSRProjectList = employeeMgmtService.getEmployeeDSRProjectList();
		return UtilityClass.convertToJsonSerializeNulls(employeeDSRProjectList);
	}

	@RequestMapping(value = { "/emp/getEmployeeDSRDeptList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getEmployeeDSRDeptList() {
		String employeeDSRDeptList = employeeMgmtService.getEmployeeDSRDeptList();
		return UtilityClass.convertToJsonSerializeNulls(employeeDSRDeptList);
	}

	@RequestMapping(value = { "/emp/getEmployeeDSRSubDeptList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getEmployeeDSRSubDeptList() {
		List<String> employeeDSRSubDeptList = employeeMgmtService.getEmployeeDSRSubDeptList();
		return UtilityClass.convertToJsonSerializeNulls(employeeDSRSubDeptList);
	}

	@RequestMapping(value = { "/emp/getEmployeeDSRTypeList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getEmployeeDSRTypeList() {
		List<String> employeeDSRTypeList = employeeMgmtService.getEmployeeDSRTypeList();
		return UtilityClass.convertToJsonSerializeNulls(employeeDSRTypeList);
	}

	@RequestMapping(value = { "/emp/getEmployeeDSRStatusPerList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getEmployeeDSRStatusPerList() {
		List<String> employeeDSRStatusPerList = employeeMgmtService.getEmployeeDSRStatusPerList();
		return UtilityClass.convertToJsonSerializeNulls(employeeDSRStatusPerList);
	}

	@RequestMapping(value = { "/emp/getSuperProjectList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getSuperProjectList() {
		List<String> employeeSuperProjectList = employeeMgmtService.getSuperProjectList();
		return UtilityClass.convertToJsonSerializeNulls(employeeSuperProjectList);
	}

	@RequestMapping(value = { "/emp/getOnloadEmployeeList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getOnloadEmployeeList() {
	
		List<EmployeeDSRMaster> employeeList = employeeMgmtService.getOnloadEmployeeList();
		return UtilityClass.convertToJsonSerializeNulls(employeeList);

	}

	@RequestMapping(value = { "/emp/getDeptToSubDeptList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getDeptToSubDeptList(@RequestParam("department") String department) {
		List<String> subDeptList = employeeMgmtService.getDeptToSubDeptList(department);
		return UtilityClass.convertToJsonSerializeNulls(subDeptList);

	}

	@RequestMapping(value = { "/emp/getDeptToEmpList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getDeptToEmpList(@RequestParam("department") String department) {
		List<String> subDeptList = employeeMgmtService.getDeptToEmpList(department);
		return UtilityClass.convertToJsonSerializeNulls(subDeptList);

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/emp/getDSRReportData", method = RequestMethod.GET)
	@ResponseBody
	public String getDsrReportData(@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate,
			@RequestParam("department") String department, @RequestParam("subdepartment") String subdepartment,
			HttpServletRequest request) {
		logger.info("startdate : " + startdate);
		logger.info("enddate : " + enddate);
		logger.info("department : " + department);
		logger.info("subdepartment : " + subdepartment);
		List<EmployeeSprintMaster> dsrReportData = new ArrayList<EmployeeSprintMaster>();
		dsrReportData = employeeMgmtService.getDsrReportData(startdate, enddate, department, subdepartment);
		String aaData = UtilityClass.convertorJson(dsrReportData);
		return aaData;
	}

	@RequestMapping(value = { "/emp/getSprintDetailList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getSprintDetailList() {
		List<EmployeeSprintMaster> employeeList = employeeMgmtService.getSprintDetailList();
		return UtilityClass.convertToJsonSerializeNulls(employeeList);

	}

	@RequestMapping(value = { "/emp/getSprintSchedular" }, method = RequestMethod.GET)
	@ResponseBody
	public String getSprintSchedular() {
		List<EmployeeSprintSchedular> employeeList = employeeMgmtService.getSprintSchedular();
		return UtilityClass.convertToJsonSerializeNulls(employeeList);

	}

	@RequestMapping(value = { "/emp/getDsrSprintSchedularDates" }, method = RequestMethod.GET)
	@ResponseBody
	public String getDsrSprintSchedularDates() {
		List<EmployeeSprintSchedular> employeeList = employeeMgmtService.getDsrSprintSchedularDates();
		return UtilityClass.convertToJsonSerializeNulls(employeeList);
	}

	@RequestMapping(value = { "/emp/getDsrSprintSchEndDate" }, method = RequestMethod.GET)
	@ResponseBody
	public String getDsrSprintSchEndDate() {
		List<EmployeeSprintSchedular> employeeList = employeeMgmtService.getDsrSprintSchEndDate();
		return UtilityClass.convertToJsonSerializeNulls(employeeList);
	}

	@RequestMapping(value = { "/emp/getSuperProToProjectList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getSuperProToProjectList(@RequestParam("superproject") String superproject) {
		List<String> superProToProjectList = employeeMgmtService.getSuperProToProjectList(superproject);
		return UtilityClass.convertToJsonSerializeNulls(superProToProjectList);

	}

	@RequestMapping(value = { "/emp/getSpentHrsFromDSR" }, method = RequestMethod.GET)
	@ResponseBody
	public String getSpentHrsFromDSR(@RequestParam("task") String task, @RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate) {
		List<String> superProToProjectList = employeeMgmtService.getSpentHrsFromDSR(task, startdate, enddate);
		return UtilityClass.convertToJsonSerializeNulls(superProToProjectList);

	}

	@RequestMapping(value = { "/emp/getProjectToSprintTask" }, method = RequestMethod.GET)
	@ResponseBody
	public String getProjectToSprintTask(@RequestParam("project") String project,@RequestParam("superproject") String superproject) {
		List<String> superProToProjectList = employeeMgmtService.getProjectToSprintTask(project,superproject);
		return UtilityClass.convertToJsonSerializeNulls(superProToProjectList);

	}
	
	@RequestMapping(value = { "/emp/getSprintProjectList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getSprintProjectList() {
		List<String> sprintProjects = employeeMgmtService.getSprintProjectList();
		return UtilityClass.convertToJsonSerializeNulls(sprintProjects);
	}

	@RequestMapping(value = { "/emp/getAllOpenProjectList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getAllOpenProjectList() {
		List<String> sprintProjects = employeeMgmtService.getAllOpenProjectList();
		return UtilityClass.convertToJsonSerializeNulls(sprintProjects);
	}

	@RequestMapping(value = { "/emp/getSChedularDSRDeptList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getSChedularDSRDeptList() {
		List<String> schedulardept = employeeMgmtService.getSChedularDSRDeptList();
		return UtilityClass.convertToJsonSerializeNulls(schedulardept);
	}

	@RequestMapping(value = { "/emp/getSChedularFreeze" }, method = RequestMethod.GET)
	@ResponseBody
	public String getSChedularFreeze(@RequestParam("FREEZECOUNT") String FREEZECOUNT) {
		List<String> freezeCount = employeeMgmtService.getSChedularFreeze(FREEZECOUNT);
		return UtilityClass.convertToJsonSerializeNulls(freezeCount);
	}

	@RequestMapping(value = { "/emp/getOnloadFreeze" }, method = RequestMethod.GET)
	@ResponseBody
	public String getOnloadFreeze() {
		List<String> freezeCount = employeeMgmtService.getOnloadFreeze();
		return freezeCount.get(0);
	}

	@RequestMapping(value = { "/emp/getSChedularClose" }, method = RequestMethod.GET)
	@ResponseBody
	public String getSChedularClose(@RequestParam("CLOSECOUNT") String CLOSECOUNT) {
		List<String> freezeCount = employeeMgmtService.getSChedularClose(CLOSECOUNT);
		return UtilityClass.convertToJsonSerializeNulls(freezeCount);

	}

	@RequestMapping(value = { "/emp/getOnloadClose" }, method = RequestMethod.GET)
	@ResponseBody
	public String getOnloadClose() {
		List<String> closeCount = employeeMgmtService.getOnloadClose();
		return closeCount.get(0);
	}

	@RequestMapping(value = { "/emp/getSprintStatusReport" }, method = RequestMethod.GET)
	@ResponseBody
	public String getSprintStatusReport() {
		List<String> closeCount = employeeMgmtService.getSprintStatusReport();
		return closeCount.get(0);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "**/exportSprintReportDataUrl" }, method = RequestMethod.GET)
	public ModelAndView exportSprintReportDataUrl(@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate, @RequestParam("department") String department,
			@RequestParam("subDepartment") String subdepartment) throws JSONException {
		List<EmployeeSprintMaster> listFollowupData = employeeMgmtService.getSprintReportData(startdate, enddate,
				department, subdepartment);
		return new ModelAndView("exportSprintReportData", "SprintReportDataExport", listFollowupData);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "**/exportSprintMasterDataUrl" }, method = RequestMethod.GET)
	public ModelAndView exportSprintMasterDataUrl(@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate) throws JSONException {
		List<EmployeeSprintMaster> listFollowupData = employeeMgmtService.getSprintMasterData(startdate, enddate);
		return new ModelAndView("exportSprintMasterData", "SprintMasterDataExport", listFollowupData);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = "/emp/getAdhocReportData", method = RequestMethod.GET)
	@ResponseBody
	public String getAdhocReportData(@RequestParam("startdate") String startdate,
			@RequestParam("enddate") String enddate, @RequestParam("department") String department,
			@RequestParam("subdepartment") String subdepartment, HttpServletRequest request) {
		logger.info("startdate : " + startdate);
		logger.info("enddate : " + enddate);
		logger.info("department : " + department);
		logger.info("subdepartment : " + subdepartment);
		List<EmployeeDSRMaster> dsrReportData = new ArrayList<EmployeeDSRMaster>();
		dsrReportData = employeeMgmtService.getAdhocReportData(startdate, enddate, department, subdepartment);
		String aaData = UtilityClass.convertorJson(dsrReportData);
		return aaData;
	}
	
	@RequestMapping(value = { "/emp/getSubdeptToMemberList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getSubdeptToMemberList(@RequestParam("subDepartment") String subDepartment) {
		List<String> SubdeptToMemberList = employeeMgmtService.getSubdeptToMemberList(subDepartment);
		return UtilityClass.convertToJsonSerializeNulls(SubdeptToMemberList);

	}
	
	@RequestMapping(value = { "/emp/getEmployeeDSRReport" }, method = RequestMethod.GET)
	@ResponseBody
	public String getEmployeeDSRReport() {
		List<EmployeeDSRMaster> employeeList = employeeMgmtService.getOnloadEmployeeList();
		return UtilityClass.convertToJsonSerializeNulls(employeeList);
	}	
	
	@PreAuthorize("isFullyAuthenticated()")
		@RequestMapping(value = { "/emp/getSprintReportList" }, method = RequestMethod.GET)
		@ResponseBody
		public String getSprintReportList(@RequestParam("recordID") String recordID) {
		   List<String> springList = employeeMgmtService
					.getSprintReportList(recordID);
		 return UtilityClass.convertorJson(springList);
		}
	 
	 @PreAuthorize("isFullyAuthenticated()")
		@RequestMapping(value = "emp/updateDSRRemark", method = RequestMethod.POST)
		@ResponseBody
		public void updateDSRRemark(@RequestParam("recordID") String recordID,@RequestParam("remark") String remark,@RequestParam("status") String status,@RequestParam("statusperc") String statusperc,
				HttpServletRequest request) {
				employeeMgmtService.updateRemark(recordID,remark,status,statusperc);
		}
	 
	 	@PreAuthorize("isFullyAuthenticated()")
		@RequestMapping(value = "/emp/getEmpDSRtData", method = RequestMethod.GET)
		@ResponseBody
		public String getEmpDSRtData(@RequestParam("recordID") String recordID) {
			
			List<EmployeeDSRMaster> dsrReportData = new ArrayList<EmployeeDSRMaster>();
			dsrReportData = employeeMgmtService.getEmpDSRData(recordID);
			String aaData = UtilityClass.convertorJson(dsrReportData);
			return aaData;
		}
	 	
	 
	 	@RequestMapping(value = { "/emp/getUpdateRemarkAccess" }, method = RequestMethod.GET)
		@ResponseBody
		public String getEmployeeName() {
	 		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String Desg = user.getDesignation();
			String result;
			if(Desg.equalsIgnoreCase("Manager") || Desg.equalsIgnoreCase("HOD") || Desg.equalsIgnoreCase("MD") ) {
				result ="Yes";
			}
			else {
				result="No";
			}
			
			return result;
		}
	 	
	 	@PreAuthorize("isFullyAuthenticated()")
		@RequestMapping(value = "/emp/getDSRReportRemarkData", method = RequestMethod.GET)
		@ResponseBody
		public String getDSRReportRemarkData(@RequestParam("startdate") String startdate, @RequestParam("enddate") String enddate,
				@RequestParam("department") String department, @RequestParam("subdepartment") String subdepartment,
				HttpServletRequest request) {
			logger.info("startdate : " + startdate);
			logger.info("enddate : " + enddate);
			logger.info("department : " + department);
			logger.info("subdepartment : " + subdepartment);
			List<EmployeeSprintMaster> dsrReportData = new ArrayList<EmployeeSprintMaster>();
			dsrReportData = employeeMgmtService.getDsrReportData(startdate, enddate, department, subdepartment);
			String aaData = UtilityClass.convertorJson(dsrReportData);
			return aaData;
		}

	 	@RequestMapping(value = { "/emp/getSubDeptList" }, method = RequestMethod.GET)
		@ResponseBody
		public String getSubDeptList(@RequestParam("department") String department) {
			List<String> subDeptList = employeeMgmtService.getSubDeptList(department);
			return UtilityClass.convertToJsonSerializeNulls(subDeptList);

		}
	 	
	 	@RequestMapping(value = { "/emp/getSuperProjectFromSprint" }, method = RequestMethod.GET)
		@ResponseBody
		public String getSuperProjectFromSprint(@RequestParam("subDepartment") String subDepartment) {
			List<String> SubDeptToProjectList = employeeMgmtService.getSubDeptToSuperProject(subDepartment);
			return UtilityClass.convertToJsonSerializeNulls(SubDeptToProjectList);

		}

	 	
	 	@RequestMapping(value = { "/emp/getProjectFromSprint" }, method = RequestMethod.GET)
		@ResponseBody
		public String getProjectFromSprint(@RequestParam("subDepartment") String subDepartment, @RequestParam("superproject") String superproject) {
			List<String> SubDeptToProjectList = employeeMgmtService.getSubDeptToProject(subDepartment,superproject);
			return UtilityClass.convertToJsonSerializeNulls(SubDeptToProjectList);

		}
	 	
	 	@RequestMapping(value = { "/emp/getSprintTaskList" }, method = RequestMethod.GET)
		@ResponseBody
		public String getSprintTaskList() {
			List<String> superProToProjectList = employeeMgmtService.getSprintTaskList();
			return UtilityClass.convertToJsonSerializeNulls(superProToProjectList);

		}
	 	
	 
}
