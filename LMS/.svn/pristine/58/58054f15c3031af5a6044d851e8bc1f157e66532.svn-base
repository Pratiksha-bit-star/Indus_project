package com.indus.source.service;

import java.util.List;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.indus.source.dao.EmployeeMgmtDAO;
import com.indus.source.form.EmployeeDSRMaster;
import com.indus.source.form.EmployeeSprintMaster;
import com.indus.source.form.EmployeeSprintSchedular;
import com.indus.source.form.EmployeeSuperProjectAndProjectTab;
import com.indus.source.form.EmployeeUserMappingTab;

@Service
public class EmployeeMgmtServiceImpl implements EmployeeMgmtService {
	@Autowired
	private EmployeeMgmtDAO employeeMgmtDAO;
	static final Logger logger = Logger.getLogger(EmployeeMgmtServiceImpl.class);

	@Override
	@Transactional
	public List<EmployeeDSRMaster> getEmployeesList(String startdate, String enddate, String callername) {
		return employeeMgmtDAO.getEmployeesList(startdate, enddate, callername);
	}

	@Override
	public List<String> getEmployeeDSRProjectList() {
		return employeeMgmtDAO.getEmployeeDSRProjectList();
	}

	@Override
	public String getEmployeeDSRDeptList() {
		return employeeMgmtDAO.getEmployeeDSRDeptList();
	}

	@Override
	public List<String> getEmployeeDSRSubDeptList() {
		return employeeMgmtDAO.getEmployeeDSRSubDeptList();
	}

	@Override
	public List<String> getEmployeeDSRTypeList() {
		return employeeMgmtDAO.getEmployeeDSRTypeList();
	}

	@Override
	public List<String> getEmployeeDSRStatusPerList() {
		return employeeMgmtDAO.getEmployeeDSRStatusPerList();
	}

	@Override
	public List<EmployeeDSRMaster> getOnloadEmployeeList() {
		return employeeMgmtDAO.getOnloadEmployeeList();
	}

	@Override
	public List<String> getDeptToSubDeptList(String dept) {
		return employeeMgmtDAO.getDeptToSubDeptList(dept);
	}

	@Override
	public List<EmployeeSprintMaster> getDsrReportData(String startDate, String endDate, String department,
			String subdepartment) {
		return employeeMgmtDAO.getDsrReportData(startDate, endDate, department, subdepartment);
	}

	@Override
	public List<EmployeeSprintMaster> getSprintDetailList() {
		return employeeMgmtDAO.getSprintDetailList();
	}

	@Override
	public List<EmployeeSprintSchedular> getSprintSchedular() {
		return employeeMgmtDAO.getSprintSchedular();
	}

	@Override
	public List<EmployeeSprintSchedular> getDsrSprintSchedularDates() {
		return employeeMgmtDAO.getDsrSprintSchedularDates();
	}

	@Override
	public List<EmployeeSprintSchedular> getDsrSprintSchEndDate() {
		return employeeMgmtDAO.getDsrSprintSchEndDate();
	}

	@Override
	public List<String> getDeptToEmpList(String dept) {
		return employeeMgmtDAO.getDeptToEmpList(dept);
	}

	@Override
	public List<String> getSuperProjectList() {
		return employeeMgmtDAO.getSuperProjectList();
	}

	@Override
	public List<String> getSuperProToProjectList(String superProject) {
		return employeeMgmtDAO.getSuperProToProjectList(superProject);
	}

	@Override
	public List<String> getSpentHrsFromDSR(String task,String startdate,String enddate) {
		return employeeMgmtDAO.getSpentHrsFromDSR(task,startdate,enddate);
	}

	@Override
	public List<String> getProjectToSprintTask(String project,String superproject) {
		return employeeMgmtDAO.getProjectToSprintTask(project,superproject);
	}

	@Override
	public List<String> getSprintProjectList() {
		return employeeMgmtDAO.getSprintProjectList();
	}

	@Override
	public List<String> getAllOpenProjectList() {
		return employeeMgmtDAO.getAllOpenProjectList();
	}

	@Override
	public List<String> getSChedularDSRDeptList() {
		return employeeMgmtDAO.getSChedularDSRDeptList();
	}

	@Override
	public List<String> getSChedularFreeze(String fREEZECOUNT) {
		return employeeMgmtDAO.getSChedularFreeze(fREEZECOUNT);
	}

	@Override
	public List<String> getOnloadFreeze() {
		return employeeMgmtDAO.getOnloadFreeze();
	}

	@Override
	public List<String> getSChedularClose(String closeCount) {
		return employeeMgmtDAO.getSChedularClose(closeCount);
	}

	@Override
	public List<String> getOnloadClose() {
		return employeeMgmtDAO.getOnloadClose();
	}

	@Override
	public List<String> getSprintStatusReport() {
		return employeeMgmtDAO.getSprintStatusReport();
	}

	@Override
	public List<EmployeeSprintMaster> getSprintReportData(String startdate, String enddate, String department,
			String subdepartment) {
		return employeeMgmtDAO.getSprintReportData(startdate,enddate,department,subdepartment);
	}

	@Override
	public List<EmployeeSprintMaster> getSprintMasterData(String startdate, String enddate) {
		return employeeMgmtDAO.getSprintMasterData(startdate,enddate);
	}

	@Override
	public List<EmployeeDSRMaster> getAdhocReportData(String startDate, String endDate, String department,
			String subdepartment) {
		return employeeMgmtDAO.getAdhocReportData(startDate, endDate, department, subdepartment);
	}

	@Override
	public List<String> getSubdeptToMemberList(String subDepartment) {
		return employeeMgmtDAO.getSuperProToProjectList(subDepartment);
	}
	
	@Override
	public List<String> getSprintReportList(String recordID) {
		return employeeMgmtDAO.getSprintReportList(recordID);
	}

	@Override
	public List<EmployeeDSRMaster> getEmpDSRData(String recordID) {
		return employeeMgmtDAO.getEmpDSRData(recordID);
	}
	
	@Override
	public List<String> getSubDeptList(String dept) {
		return employeeMgmtDAO.getSubDeptList(dept);
	}
	
	@Override
	public List<String> getSubDeptToSuperProject(String subDepartment) {
		return employeeMgmtDAO.getSubDeptToSuperProject(subDepartment);
	}

	
	@Override
	public List<String> getSubDeptToProject(String subDepartment, String superproject) {
		return employeeMgmtDAO.getSubDeptToProject(subDepartment,superproject);
	}

	@Override
	public List<String> getSprintTaskList() {
			return employeeMgmtDAO.getSprintTaskList();
	}
	
	@Override
	public List<EmployeeUserMappingTab> getUserMappingTab() {
		return employeeMgmtDAO.getUserMappingTab();
	}

	@Override
	public List<EmployeeSuperProjectAndProjectTab> getSuperProjectAndProjectTab() {
		return employeeMgmtDAO.getSuperProjectAndProjectTab();
	}
	
}
