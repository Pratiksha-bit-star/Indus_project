package com.indus.source.service;

import java.security.Principal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.indus.source.dao.MednawiseDaoImpl;
import com.indus.source.form.GeneSummaryReportPojo;
import com.indus.source.form.MEDNAwiseSumaryReportPojo;

@Service
public class MednawiseServiceImpl implements MEDNAwiseService {

	@Autowired
	private MednawiseDaoImpl medDao;

	@Override
	public List<MEDNAwiseSumaryReportPojo> getMednawiseSummaryReport(String benificiary_id) {
		return medDao.getMednawiseSummaryReport(benificiary_id);
	}

	@Override
	public List<MEDNAwiseSumaryReportPojo> getMedSummaryReport(String beneficary_id) {
		return medDao.getMedSummaryReport(beneficary_id);
	}

	@Override
	public boolean insertmednawisesummary(String beneficiary_id, String present_medical_surgical_history,
			String genetic_counseling_notes) {
		//medDao.updateMembarId(beneficiary_id);
		return medDao.insertmednawisesummary(beneficiary_id, present_medical_surgical_history,
				genetic_counseling_notes);

	}

	@Override
	public boolean updatemednawisesummary(String beneficiary_id, String present_medical_surgical_history,
			String genetic_counseling_notes) {
		return medDao.UpdateMedSummarydata(beneficiary_id, present_medical_surgical_history, genetic_counseling_notes);
	}

	@Override
	public StringBuffer getGenderdata(String beneficiary_id) {
		Date date = new Date();
		String format = new SimpleDateFormat("dd.MM.yyyy").format(date);
		String gender = "Male";
		// String gender="Female";
		// String gender = medDao.getGender(beneficiary_id);
		StringBuffer sb = new StringBuffer();
		if (gender.equalsIgnoreCase("male") || gender.equalsIgnoreCase("M")) {
			sb.append("Telephonic Post-test counseling was done on " + format
					+ " and following points were discussed:\r\n");
			sb.append("• The concept of pharmacogenetic testing was explained – Science behind the test, drug\r\n"
					+ "metabolism, role of genes in drug metabolism.\r\n"
					+ "• In your report we have covered 115 medications across 17 categories and the results and\r\n"
					+ "outcome are summarized.\r\n"
					+ "• Explained how MEDNAwise will guide in utilizing the results for short term and long term illness.\r\n"
					+ "•There are other genetic and non genetic factors that may also affect your response to the\r\n"
					+ "medications such as other genetic changes, age, body weight, ethnicity, lifestyle factors- diet,\r\n"
					+ "exercise, any habits, other health conditions and drug-drug interactions.\r\n" + "");
		} else {
			sb.append("Telephonic Post-test counseling was done on " + format
					+ " and following points were discussed:\r\n");

			sb.append("• The concept of pharmacogenetic testing was explained – Science behind the test, drug\r\n"
					+ "metabolism, role of genes in drug metabolism.\r\n"
					+ "• In your report we have covered 116 medications across 18 categories and the results and\r\n"
					+ "outcome are summarized.\r\n"
					+ "• Explained how MEDNAwise will guide in utilizing the results for short term and long term illness.\r\n"
					+ "•There are other genetic and non genetic factors that may also affect your response to the\r\n"
					+ "medications such as other genetic changes, age, body weight, ethnicity, lifestyle factors- diet,\r\n"
					+ "exercise, any habits, other health conditions and drug-drug interactions.\r\n" + "");
		}

		return sb;
	}

	@Override
	public String checkMEDSummaryReportExistence(String beneficary_id) {
		return medDao.checkMEDSummaryReportExistence(beneficary_id);
	}

	@Override
	public boolean updateMedPhysicianStatus(String beneficary_id, String status) {

		return medDao.updatPhysicianStatus(beneficary_id, status);
	}

	@Override
	public boolean updateMedSummaryReportStatus(String beneficary_id, String status, String comment, String path) {
		return medDao.updatSummaryReportStatus(beneficary_id, status, comment, path);
	}

	@Override
	public boolean updateMedPhysicianComment(String beneficary_id, String phy_status, String phy_comment) {
		return medDao.updatPhysicianComment(beneficary_id, phy_status, phy_comment);
	}

	@Override
	public String GetMedSummaryAutoData(String beneficary_id) {
		return medDao.GetMedSummaryAutoData(beneficary_id);
	}

	@Override
	public String checkGenderForStaticData(String beneficary_id) {
		return medDao.checkGenderForStaticData(beneficary_id);
	}

	@Override
	public StringBuffer getStaticData(String beneficary_id, String reportExistence) {

		Date date = new Date();
		String format = new SimpleDateFormat("dd.MM.yyyy").format(date);
		StringBuffer sb = new StringBuffer();

		if (reportExistence.equals("Male") || reportExistence.equals("male")) {
			sb.append("Telephonic Post-test counseling was done on " + format
					+ " and following points were discussed :\r\n");

			sb.append("1. The concept of pharmacogenetic testing was explained - Science behind the test, drug\r\n"
					+ "metabolism, role of genes in drug metabolism.\r\n"
					+ "2. In your report we have covered 115 medications across 17 categories and the results and\r\n"
					+ "outcome are summarized.\r\n"
					+ "3. Explained how MEDNAwise will guide in utilizing the results for short term and long term illness.\r\n"
					+ "4. There are other genetic and non genetic factors that may also affect your response to the\r\n"
					+ "medications such as other genetic changes, age, body weight, ethnicity, lifestyle factors - diet,\r\n"
					+ "exercise, any habits, other health conditions and drug - drug interactions.\r\n" + "");
		} else {

			sb.append("Telephonic Post-test counseling was done on " + format
					+ " and following points were discussed:\r\n");

			sb.append("1. The concept of pharmacogenetic testing was explained - Science behind the test, drug\r\n"
					+ "metabolism, role of genes in drug metabolism.\r\n"
					+ "2. In your report we have covered 116 medications across 18 categories and the results and\r\n"
					+ "outcome are summarized.\r\n"
					+ "3. Explained how MEDNAwise will guide in utilizing the results for short term and long term illness.\r\n"
					+ "4. There are other genetic and non genetic factors that may also affect your response to the\r\n"
					+ "medications such as other genetic changes, age, body weight, ethnicity, lifestyle factors - diet,\r\n"
					+ "exercise, any habits, other health conditions and drug - drug interactions.\r\n" + "");
		}
		return sb;

	}

	@Override
	public boolean AddPresentMedications(String beneficary_id, String present_medications) {
		return medDao.AddPresentMedications(beneficary_id, present_medications);
	}

	@Override
	public String checkMedPhysicianSendStatus(String beneficary_id) {
		return medDao.checkMedPhysicianSendStatus(beneficary_id);
	}

	@Override
	public String deletePresentMedications(String beneficary_id, String trade_name, String generic_name) {
		return medDao.deletePresentMedications(beneficary_id, trade_name, generic_name);
	}

	@Override
	public List<MEDNAwiseSumaryReportPojo> getMedSummaryReportData(String beneficary_id) {
		return medDao.getMedSummaryReportData(beneficary_id);
	}

	@Override
	public List<MEDNAwiseSumaryReportPojo> getPresentMedications(String beneficary_id) {
		return medDao.getPresentMedications(beneficary_id);
	}

	@Override
	public boolean updatePresentMedications(String beneficary_id, String present_medications) {
		return medDao.updatePresentMedications(beneficary_id, present_medications);
	}

	@Override
	public List<MEDNAwiseSumaryReportPojo> getAllmEDSummaryReportSmsEmailData(String startdate, String enddate,
			String reportStatus) {
		return medDao.getAllmEDSummaryReportSmsEmailData(startdate, enddate, reportStatus);
	}

	@Override
	public List<MEDNAwiseSumaryReportPojo> getListOfMedReportData(String barcode) {
		return medDao.getListOfMedReportData(barcode);
	}

	@Override
	public List<MEDNAwiseSumaryReportPojo> getAllMednawiseSummaryReport(String startdate, String enddate,
			String reportStatus, String version_type) {
		return medDao.getAllMednawiseSummaryReport(startdate, enddate, reportStatus, version_type);
	}

	@Override
	public List<MEDNAwiseSumaryReportPojo> getMedSummaryReportStatus(String beneficary_id) {
		return medDao.getMedSummaryReportStatus(beneficary_id);
	}

	@Override
	public String getRecordIdOnBeneficaryId(String beneficary_id) {
		return medDao.getRecordIdOnBeneficaryId(beneficary_id);
	}

	@Override
	public String checkIfNotOpenMedSummary(Integer recordId, String purpose, Principal principal) {
		return medDao.checkIfNotOpenMedSummary(recordId, purpose, principal);
	}

	@Override
	public String GetReportPathOfMedSummary(String beneficary_id) {
		return medDao.GetReportPathOfMedSummary(beneficary_id);
	}

	@Override
	public List<MEDNAwiseSumaryReportPojo> getMedReportData(String beneficary_id) {
		return medDao.getMedReportData(beneficary_id);
	}

	@Override
	public boolean updatMedSummaryReportStatus(String beneficary_id, String status, String comment, String path) {
		return medDao.updatMedSummaryReportStatus(beneficary_id, status, comment, path);
	}

	@Override
	public boolean updateMedSummaryReportStatusfollowupmaster(String beneficary_id, String status, String comment,
			String path) {
		return medDao.updateMedSummaryReportStatusfollowupmaster(beneficary_id, status, comment, path);
	}

	@Override
	public List<MEDNAwiseSumaryReportPojo> GetMedDataforSmsEmail(String beneficary_id) {
		return medDao.GetMedDataforSmsEmail(beneficary_id);
	}

	@Override
	public boolean UpdateMedSummaryReportSmsEmailSendStatus(String beneficary_id, String data, String action) {
		return medDao.UpdateMedSummaryReportSmsEmailSendStatus(beneficary_id, data, action);
	}

	@Override
	public boolean updatePhysicianComment(String beneficary_id, String phy_status, String phy_comment) {
		return medDao.updatePhysicianComment(beneficary_id, phy_status, phy_comment);
	}

	@Override
	public String GetReportPathOfMednawise(String barcodeno) {
		return medDao.GetReportPathOfMednawise(barcodeno);
	}

	@Override
	public List<MEDNAwiseSumaryReportPojo> getAllmEDSummaryReportSmsEmailData(String beneficiary_id, String reportStatus) {
		return medDao.getAllmEDSummaryReportSmsEmailData(beneficiary_id, reportStatus);
	}

}
