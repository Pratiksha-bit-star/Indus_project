package com.indus.source.dao;

import java.util.List;

import com.indus.source.form.MEDNAwiseSumaryReportPojo;

public interface MednawiseDao {
	public List<MEDNAwiseSumaryReportPojo> getMednawiseSummaryReport(String beneficiary_id);

	public List<MEDNAwiseSumaryReportPojo> getMedSummaryReport(String barcode);

	public boolean insertmednawisesummary(String benificaiar_id, String present_medical_surgical_history,
			String genetic_counseling_notes);

	public boolean UpdateMedSummarydata(String beneficiary_id, String present_medical_surgical_history,
			String genetic_counseling_notes);

	public String getGender(String beneficiary_id);

	public String checkMEDSummaryReportExistence(String beneficiary_id);

	public boolean updatPhysicianStatus(String beneficary_id, String status);

	public boolean updatSummaryReportStatus(String beneficary_id, String status, String comment, String path);

	public boolean updatPhysicianComment(String beneficary_id, String phy_status, String phy_comment);

	public String getMedSummaryProcessedRecordById(Integer recordId);
}
