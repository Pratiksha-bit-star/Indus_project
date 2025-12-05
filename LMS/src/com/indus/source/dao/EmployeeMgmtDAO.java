package com.indus.source.dao;

import java.util.List;
import com.indus.source.form.EmployeeDSRMaster;
import com.indus.source.form.EmployeeSprintMaster;
import com.indus.source.form.EmployeeSprintSchedular;
import com.indus.source.form.EmployeeSuperProjectAndProjectTab;
import com.indus.source.form.EmployeeUserMappingTab;
import com.indus.source.form.Source;

public interface EmployeeMgmtDAO {
	public List<EmployeeDSRMaster> getEmployeesList(String startdate, String enddate, String callername);

	public List<String> getEmployeeDSRProjectList();

	public String getEmployeeDSRDeptList();

	public List<String> getEmployeeDSRSubDeptList();

	public List<String> getEmployeeDSRTypeList();

	public List<String> getEmployeeDSRStatusPerList();

	public List<EmployeeDSRMaster> getOnloadEmployeeList();

	public List<String> getDeptToSubDeptList(String dept);

	public List<EmployeeSprintMaster> getDsrReportData(String startDate, String endDate, String department,
			String subdepartment);

	public List<EmployeeSprintMaster> getSprintDetailList();

	public List<EmployeeSprintSchedular> getSprintSchedular();

	public List<EmployeeSprintSchedular> getDsrSprintSchedularDates();

	public List<EmployeeSprintSchedular> getDsrSprintSchEndDate();

	public List<String> getDeptToEmpList(String dept);

	public List<String> getSuperProjectList();

	public List<String> getSuperProToProjectList(String superProject);

	public List<String> getSpentHrsFromDSR(String task,String startdate,String enddate);

	public List<String> getProjectToSprintTask(String project, String superproject);

	public List<String> getSprintProjectList();

	public List<String> getAllOpenProjectList();

	public List<String> getSChedularDSRDeptList();

	public List<String> getSChedularFreeze(String fREEZECOUNT);
	
	public List<String> getOnloadFreeze();
	
    public List<String> getSChedularClose(String closeCount);
	
	public List<String> getOnloadClose();
	
	public List<String> getSprintStatusReport();
	
	public List<EmployeeSprintMaster> getSprintReportData(String startdate, String enddate , String department, String subdepartment);
	
	public List<EmployeeSprintMaster> getSprintMasterData(String startdate, String enddate);
	
	public List<EmployeeDSRMaster> getAdhocReportData(String startDate, String endDate, String department,
			String subdepartment);
	
	public List<String> getSubdeptToMemberList(String subDepartment);

	List<String> getSprintReportList(String recordID);

	public void updateRemark(String recordID, String remark,String status,String statusperc);
	
	public List<EmployeeDSRMaster> getEmpDSRData(String recordID);
	
	public List<String> getSubDeptList(String dept);
	
	public List<String> getSubDeptToSuperProject(String subDepartment);
	
	public List<String> getSubDeptToProject(String subDepartment,String superproject);
	
	public List<String> getSprintTaskList();
	
	public List<EmployeeUserMappingTab> getUserMappingTab();

	public List<EmployeeSuperProjectAndProjectTab> getSuperProjectAndProjectTab();


}
