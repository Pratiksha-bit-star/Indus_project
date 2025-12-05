package com.indus.source.service;

import java.security.Principal;
import java.util.List;

import com.indus.source.form.GeneReportDataPojo;
import com.indus.source.form.GeneSummaryReportPojo;
import com.indus.source.form.MEDNAwiseSumaryReportPojo;

public interface MEDNAwiseService {
	public List<MEDNAwiseSumaryReportPojo> getMednawiseSummaryReport(String benificiary_id);

	public List<MEDNAwiseSumaryReportPojo> getMedSummaryReport(String barcode);

	public boolean insertmednawisesummary(String beneficiary_id, String present_medical_surgical_history,
			String trade_name);

	public boolean updatemednawisesummary(String beneficiary_id, String present_medical_surgical_history,
			String trade_name);

	public StringBuffer getGenderdata(String beneficiary_id);

	public String checkMEDSummaryReportExistence(String beneficary_id);

	public boolean updateMedPhysicianStatus(String beneficary_id, String status);

	public boolean updateMedSummaryReportStatus(String beneficary_id, String status, String comment, String path);

	public boolean updateMedPhysicianComment(String beneficary_id, String phy_status, String phy_comment);

	public String GetMedSummaryAutoData(String beneficary_id);

	public String checkGenderForStaticData(String beneficary_id);

	public StringBuffer getStaticData(String beneficary_id, String reportExistence);

	public boolean AddPresentMedications(String beneficary_id, String trade_name);

	public String checkMedPhysicianSendStatus(String beneficary_id);

	public String deletePresentMedications(String beneficary_id, String trade_name, String generic_name);

	public List<MEDNAwiseSumaryReportPojo> getMedSummaryReportData(String beneficary_id);

	public List<MEDNAwiseSumaryReportPojo> getPresentMedications(String beneficary_id);

	public boolean updatePresentMedications(String beneficary_id, String present_medications);

	public List<MEDNAwiseSumaryReportPojo> getAllmEDSummaryReportSmsEmailData(String startdate, String enddate,
			String reportStatus);

	public List<MEDNAwiseSumaryReportPojo> getListOfMedReportData(String barcode);

	public List<MEDNAwiseSumaryReportPojo> getAllMednawiseSummaryReport(String startdate, String enddate,
			String reportStatus, String version_type);

	public List<MEDNAwiseSumaryReportPojo> getMedSummaryReportStatus(String beneficary_id);

	public String getRecordIdOnBeneficaryId(String beneficary_id);

	public String checkIfNotOpenMedSummary(Integer recordId, String purpose, Principal principal);

	public String GetReportPathOfMedSummary(String beneficary_id);

	public List<MEDNAwiseSumaryReportPojo> getMedReportData(String beneficary_id);

	public boolean updatMedSummaryReportStatus(String beneficary_id, String status, String comment, String path);

	public boolean updateMedSummaryReportStatusfollowupmaster(String beneficary_id, String status, String comment,
			String path);

	public List<MEDNAwiseSumaryReportPojo> GetMedDataforSmsEmail(String beneficary_id);

	public boolean updatePhysicianComment(String beneficary_id, String phy_status, String phy_comment);

	public boolean UpdateMedSummaryReportSmsEmailSendStatus(String beneficary_id, String data, String action);

	public String GetReportPathOfMednawise(String barcodeno);

	public List<MEDNAwiseSumaryReportPojo> getAllmEDSummaryReportSmsEmailData(String beneficiary_id, String string);

}
