package com.indus.source.service;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import com.indus.security.CRMUser;
import com.indus.source.dao.GeneticDAO;
import com.indus.source.form.GeneCounselingReportPojo;
import com.indus.source.form.GeneCounselingSummaryStaticDataPojo;
import com.indus.source.form.GeneHealthPanelStaticDataPojo;
import com.indus.source.form.GeneNutriPanelStaticDataPojo;
import com.indus.source.form.GeneReportDataPojo;
import com.indus.source.form.GeneSummaryAutoMasterDataPojo;
import com.indus.source.form.Relation;
import com.indus.source.form.TargetObjective;
import com.indus.source.form.GeneSummaryReportPojo;
import com.indus.source.form.IhpGeneNutriResult;
import com.indus.source.form.MEDNAwiseSmsEmailData;
import com.indus.source.form.MEDNAwiseSumaryReportPojo;
import com.indus.source.form.MedGeneExportPojo;
import com.indus.source.form.MedReportDataPojo;
import com.indus.source.form.NutriSummaryMaster;
import com.indus.source.form.PersonalDetailsPojo;
import com.indus.source.form.GeneHindiRefStaticDataPojo;
import com.indus.source.form.GeneFoodSourcesStaticDataPojo;
import com.indus.source.form.GeneGlossaryStaticDataPojo;

@Service
public class GeneticServiceImpl implements GeneticService {
	static final Logger logger = Logger.getLogger(GeneticServiceImpl.class);
	@Autowired
	private GeneticDAO geneticDAO;

	@Override
	public List<GeneHealthPanelStaticDataPojo> getListOfGenHealthData() {
		return geneticDAO.getListOfGenHealthData();
	}

	@Override
	public List<GeneReportDataPojo> getListOfGeneReportData(String barcodeno, String language, String version_type) {
		return geneticDAO.getListOfGeneReportData(barcodeno, language, version_type);
	}

	@Override
	public List<GeneNutriPanelStaticDataPojo> getListOfGenNutritionData() {
		return geneticDAO.getListOfGenNutritionData();
	}

	@Override
	public List<GeneReportDataPojo> getListOfGenNutriReportData(String barcodeno, String language,
			String version_type) {
		return geneticDAO.getListOfGenNutriReportData(barcodeno, language, version_type);
	}

	@Override
	public boolean updatreportstatus(String barcodeno, String status, String language, String version_type,
			String path) {
		return geneticDAO.updatreportstatus(barcodeno, status, language, version_type, path);
	}

	@Override
	public boolean updatreportstatusfollowupmaster(String barcodeno, String status, String comment, String language,
			String version_type) {
		return geneticDAO.updatreportstatusfollowupmaster(barcodeno, status, comment, language, version_type);
	}

	@Override
	public List<GeneReportDataPojo> getListOfReportStatus(String startdate, String enddate, String language,
			String reportStatus, String version_type) {
		return geneticDAO.getListOfReportStatus(startdate, enddate, language, reportStatus, version_type);
	}

	@Override
	public String getReportStatus(String barcodeno, String language, String version_type) {
		return geneticDAO.getReportStatus(barcodeno, language, version_type);
	}

	@Override
	public boolean UpdateFileSendStatus(String barcodeno, String language, String version_type) {
		return geneticDAO.UpdateFileSendStatus(barcodeno, language, version_type);
	}

	@Override
	public boolean updateEhrStatus(String barcodeno, String ehrId, String visitId, String reportId, String msg,
			String language) {

		return geneticDAO.updateEhrStatus(barcodeno, ehrId, visitId, reportId, msg, language);
	}

	@Override
	public List<GeneCounselingSummaryStaticDataPojo> getListOfCounselingSummaryData() {
		return geneticDAO.getListOfCounselingSummaryData();
	}

	@Override
	public List<GeneCounselingSummaryStaticDataPojo> getlistOfDiseaseRisk(String beneficary_id, String version_type) {
		return geneticDAO.getlistOfDiseaseRisk(beneficary_id, version_type);
	}

	@Override
	public boolean sendPatientFamilyDetails(String beneficary_id, String familyObjects, String version_type) {
		return geneticDAO.sendPatientFamilyDetails(beneficary_id, familyObjects, version_type);
	}

	@Override
	public boolean sendPatientDiseaseDetails(String beneficary_id, String HealthHighRiskDiseaseObjects,
			String version_type) {
		return geneticDAO.sendPatientDiseaseDetails(beneficary_id, HealthHighRiskDiseaseObjects, version_type);
	}

	@Override
	public boolean sendSummarydata(String beneficary_id, String significant_clinical_history,
			String nutrition_and_fitness, String additional_remarks, String version_type,
			String nutrition_and_fitness_add) {
		return geneticDAO.sendSummarydata(beneficary_id, significant_clinical_history, nutrition_and_fitness,
				additional_remarks, version_type, nutrition_and_fitness_add);
	}

	@Override
	public List<GeneSummaryReportPojo> getSummaryReportData(String beneficary_id, String version_type) {
		return geneticDAO.getSummaryReportData(beneficary_id, version_type);
	}

	@Override
	public List<GeneSummaryReportPojo> getDiseaseDetailsOfPatient(String beneficary_id, String version_type) {
		return geneticDAO.getDiseaseDetailsOfPatient(beneficary_id, version_type);
	}

	@Override
	public List<GeneSummaryReportPojo> getFamilyDetailsOfPatient(String beneficary_id, String version_type) {
		return geneticDAO.getFamilyDetailsOfPatient(beneficary_id, version_type);
	}

	@Override
	public String checkSummaryReportExistence(String beneficary_id, String version_type) {
		return geneticDAO.checkSummaryReportExistence(beneficary_id, version_type);
	}

	@Override
	public boolean sendPatientFamilyDetailsforHistory(String beneficary_id, String familyObjects, String version_type) {
		return geneticDAO.sendPatientFamilyDetailsforHistory(beneficary_id, familyObjects, version_type);
	}

	@Override
	public boolean sendPatientDiseaseDetailsforHistory(String beneficary_id, String HealthHighRiskDiseaseObjects,
			String version_type) {
		return geneticDAO.sendPatientDiseaseDetailsforHistory(beneficary_id, HealthHighRiskDiseaseObjects,
				version_type);
	}

	@Override
	public boolean sendSummarydataforHistory(String beneficary_id, String significant_clinical_history,
			String nutrition_and_fitness, String additional_remarks, String version_type,
			String nutrition_and_fitness_add) {
		return geneticDAO.sendSummarydataforHistory(beneficary_id, significant_clinical_history, nutrition_and_fitness,
				additional_remarks, version_type, nutrition_and_fitness_add);
	}

	@Override
	public boolean UpdatePatientFamilyDetails(String beneficary_id, String familyObjects, String version_type) {
		return geneticDAO.UpdatePatientFamilyDetails(beneficary_id, familyObjects, version_type);
	}

	@Override
	public boolean UpdatePatientDiseaseDetails(String beneficary_id, String HealthHighRiskDiseaseObjects,
			String version_type) {
		return geneticDAO.UpdatePatientDiseaseDetails(beneficary_id, HealthHighRiskDiseaseObjects, version_type);
	}

	@Override
	public boolean UpdateSummarydataforHistory(String beneficary_id, String significant_clinical_history,
			String nutrition_and_fitness, String additional_remarks, String version_type,
			String nutrition_and_fitness_add) {
		return geneticDAO.UpdateSummarydataforHistory(beneficary_id, significant_clinical_history,
				nutrition_and_fitness, additional_remarks, version_type, nutrition_and_fitness_add);
	}

	@Override
	public List<GeneSummaryReportPojo> getSummaryReportStatus(String beneficary_id, String version_type) {
		return geneticDAO.getSummaryReportStatus(beneficary_id, version_type);
	}

	@Override
	public boolean updatSummaryReportStatus(String beneficary_id, String status, String comment, String version_type,
			String path) {
		return geneticDAO.updatSummaryReportStatus(beneficary_id, status, comment, version_type, path);
	}

	@Override
	public boolean updatSummaryReportStatusfollowupmaster(String beneficary_id, String status, String comment,
			String version_type, String path) {
		return geneticDAO.updatSummaryReportStatusfollowupmaster(beneficary_id, status, comment, version_type, path);
	}

	@Override
	public boolean updatPhysicianComment(String beneficary_id, String phy_status, String phy_comment,
			String version_type) {
		return geneticDAO.updatPhysicianComment(beneficary_id, phy_status, phy_comment, version_type);
	}

	@Override
	public List<GeneSummaryReportPojo> getAllGeneticsSummaryReport(String startdate, String enddate,
			String reportStatus, String version_type) {
		return geneticDAO.getAllGeneticsSummaryReport(startdate, enddate, reportStatus, version_type);
	}

	@Override
	public boolean updatPhysicianStatus(String beneficary_id, String status, String version_type) {
		return geneticDAO.updatPhysicianStatus(beneficary_id, status, version_type);
	}

	@Override
	public boolean updatPhysicianStatusfollowupmaster(String beneficary_id, String status, String version_type) {
		return geneticDAO.updatPhysicianStatusfollowupmaster(beneficary_id, status, version_type);
	}

	@Override
	public String getPhysicianSendStatus(String beneficary_id, String version_type) {
		return geneticDAO.getPhysicianSendStatus(beneficary_id, version_type);
	}

	@Override
	public String getRecordIdForBeneficaryId(String beneficary_id, String version_type) {
		return geneticDAO.getRecordIdForBeneficaryId(beneficary_id, version_type);
	}

	@Override
	public List<GeneReportDataPojo> getListOfReportStatusforSms(String startdate, String enddate, String reportStatus,
			String version_type, String reportStatusLanguage) {
		return geneticDAO.getListOfReportStatusforSms(startdate, enddate, reportStatus, version_type,
				reportStatusLanguage);
	}

	@Override
	public boolean UpdateReportTransferAction(String barcode, String data, String action, String version_type,
			String language) {
		return geneticDAO.UpdateReportTransferAction(barcode, data, action, version_type, language);
	}

	@Override
	public List<GeneReportDataPojo> getAllBarcodeDataForBulkProcessing(String startdate, String enddate) {
		return geneticDAO.getAllBarcodeDataForBulkProcessing(startdate, enddate);
	}

	@Override
	public List<GeneReportDataPojo> getAllBarcodeDataForBulkReport(String version_type, String lang) {
		return geneticDAO.getAllBarcodeDataForBulkReport(version_type, lang);
	}

	@Override
	public List<GeneReportDataPojo> getListOfFoodSourcesData(String language, String version_type) {
		return geneticDAO.getListOfFoodSourcesData(language, version_type);
	}

	@Override
	public List<GeneReportDataPojo> getListOfListOfGlossary(String language, String version_type) {
		return geneticDAO.getListOfListOfGlossary(language, version_type);
	}

	@Override
	public List<GeneReportDataPojo> getListOfHindiRef(String language, String version_type) {
		return geneticDAO.getListOfHindiRef(language, version_type);
	}

	@Override
	public List<GeneReportDataPojo> getAllSmsData(String startdate, String enddate, String reportStatus,
			String version_type) {
		return geneticDAO.getAllSmsData(startdate, enddate, reportStatus, version_type);
	}

	@Override
	public String SetbulkPermission(String startdate, String enddate, String version_type) {
		return geneticDAO.SetbulkPermission(startdate, enddate, version_type);
	}

	@Override
	public List<GeneReportDataPojo> getAllSummaryReportSmsEmailData(String startdate, String enddate,
			String reportStatus, String version_type) {
		return geneticDAO.getAllSummaryReportSmsEmailData(startdate, enddate, reportStatus, version_type);

	}

	@Override
	public boolean UpdateSummaryReportSmsEmailSendStatus(String beneficary_id, String data, String action,
			String version_type) {
		return geneticDAO.UpdateSummaryReportSmsEmailSendStatus(beneficary_id, data, action, version_type);
	}

	@Override
	public List<GeneSummaryReportPojo> getSummaryReportDataforSmsEmail(String beneficary_id, String version_type) {
		return geneticDAO.getSummaryReportDataforSmsEmail(beneficary_id, version_type);
	}

	@Override
	public List<GeneFoodSourcesStaticDataPojo> getListOfGenFoodSourcesData() {
		return geneticDAO.getListOfGenFoodSourcesData();
	}

	@Override
	public List<GeneHindiRefStaticDataPojo> getListOfGenHindiRefData() {
		return geneticDAO.getListOfGenHindiRefData();
	}

	@Override
	public List<GeneGlossaryStaticDataPojo> getListOfGenGlossaryData() {
		return geneticDAO.getListOfGenGlossaryData();
	}

	@Override
	public String GetReportPathOfSummary(String beneficary_id, String version_type) {
		return geneticDAO.GetReportPathOfSummary(beneficary_id, version_type);
	}

	@Override
	public List<GeneSummaryReportPojo> GetDataforSmsEmail(String beneficary_id, String version_type) {
		return geneticDAO.GetDataforSmsEmail(beneficary_id, version_type);
	}

	@Override
	public List<GeneSummaryAutoMasterDataPojo> getListOfGeneSummaryAutoMaster() {
		return geneticDAO.getListOfGeneSummaryAutoMaster();
	}

	@Override
	public List<GeneReportDataPojo> getListOfGeneReportDataOnBeneficaryID(String beneficary_id, String version_type) {
		return geneticDAO.getListOfGeneReportDataOnBeneficaryID(beneficary_id, version_type);
	}

	@Override
	public List<GeneReportDataPojo> getListOfMedReportDataOnBeneficaryID(String beneficary_id) {
		return geneticDAO.getListOfMedReportDataOnBeneficaryID(beneficary_id);
	}

	@Override
	public boolean UpdateBmiAgainstBeneficaryID(String bmiresult, String beneficary_id, String version_type) {
		return geneticDAO.UpdateBmiAgainstBeneficaryID(bmiresult, beneficary_id, version_type);

	}

	@Override
	public List<GeneCounselingReportPojo> getAddtionalRemarkDetails(String beneficary_id, String version_type) {
		return geneticDAO.getAddtionalRemarkDetails(beneficary_id, version_type);
	}

	@Override
	public Set<GeneSummaryAutoMasterDataPojo> getRecommendationDetails(String beneficary_id, String version_type) {
		return geneticDAO.getRecommendationDetails(beneficary_id, version_type);
	}

	@Override
	public List<GeneCounselingSummaryStaticDataPojo> getCovidDataResult(String beneficary_id, String version_type) {
		return geneticDAO.getCovidDataResult(beneficary_id, version_type);
	}

	@Override
	public String checkAgeCategory(String beneficary_id, String version_type) {
		return geneticDAO.checkAgeCategory(beneficary_id, version_type);
	}

	@Override
	public String getAddonGeneticsReport(String barcodeno, String version_type) {
		return geneticDAO.getAddonGeneticsReport(barcodeno, version_type);
	}

	@Override
	public List<GeneSummaryReportPojo> GetDataforSmsEmailForGenetic(String barcodeno, String version_type,
			String language) {
		return geneticDAO.GetDataforSmsEmailForGenetic(barcodeno, version_type, language);

	}

	@Override
	public List<GeneReportDataPojo> GetDataforEmailUpdate(String barcodeno, String version_type) {

		return geneticDAO.GetDataforEmailUpdate(barcodeno, version_type);
	}

	@Override
	public String updateEmailId(String barcodeno, String version_type, String email_id) {

		return geneticDAO.updateEmailId(barcodeno, version_type, email_id);
	}

	@Override
	public List<MedReportDataPojo> getListOfMednawiseReportsData(String language, String barcodeno) {
		return geneticDAO.getListOfMedReportData(language, barcodeno);
	}

	@Override
	public String updateComments(String comments, String barcodeno) {
		return geneticDAO.updateComments(comments, barcodeno);
	}

	@Override
	public String getListOfMednawiseRevisedReportsData() {
		return geneticDAO.getListOfMednawiseRevisedReportsData();
	}

	@Override
	public String updateMedReportStatus(String barcodeno, String comment) {
		return geneticDAO.updateMedReportStatus(barcodeno, comment);
	}

	@Override
	public void updateEmailSentReportStatus(String barcodeno) {
		geneticDAO.updateEmailSentReportStatus(barcodeno);
	}

	@Override
	public void updateSmsSentReportStatus(String barcodeno) {
		geneticDAO.updateSmsSentReportStatus(barcodeno);
	}

	@Override
	public List<MEDNAwiseSmsEmailData> getAllMedReportSmsEmailData(String startdate, String enddate) {
		return geneticDAO.getAllMedReportSmsEmailData(startdate, enddate);
	}

	@Override
	public List<GeneReportDataPojo> getAllBarcodeDataForBulkReportOfGSI(String version_type, String lang) {
		return geneticDAO.getAllBarcodeDataForBulkReportOfGSI(version_type, lang);
	}

	@Override
	public List<GeneReportDataPojo> getListOfGeneReportDataForGSI(String barcodeno, String language,
			String version_type) {
		return geneticDAO.getListOfGeneReportDataForGSI(barcodeno, language, version_type);
	}
	@Override
	public List<GeneReportDataPojo> getListOfGeneReportDataForUAE(String barcodeno, String language,
			String version_type) {
		return geneticDAO.getListOfGeneReportDataForUAE(barcodeno, language, version_type);
	}

	@Override
	public List<GeneReportDataPojo> getListOfGenNutriReportDataForGSI(String barcodeno, String language,
			String version_type) {
		return geneticDAO.getListOfGenNutriReportDataForGSI(barcodeno, language, version_type);
	}

	@Override
	public List<GeneReportDataPojo> getListOfFoodSourcesDataForGlobal(String language, String version) {
		return geneticDAO.getListOfFoodSourcesDataForGlobal(language, version);
	}
	
	@Override
	public List<GeneReportDataPojo> getListOfFoodSourcesDataForGlobalForHealthAndHabit(String language, String version) {
		return geneticDAO.getListOfFoodSourcesDataForGlobalForHealthAndHabit(language, version);
	}

	@Override
	public List<GeneReportDataPojo> getListOfListOfGlossaryForGlobal(String language, String version) {
		return geneticDAO.getListOfListOfGlossary(language, version);
	}
	
	@Override
	public List<GeneReportDataPojo> getListOfListOfGlossaryForGlobalForHealthAndHabit(String language, String version) {
		return geneticDAO.getListOfListOfGlossaryForGlobalForHealthAndHabit(language, version);
	}

	@Override
	public List<GeneReportDataPojo> getListOfHindiRefForGlobal(String language, String version) {
		return geneticDAO.getListOfHindiRefForGlobal(language, version);
	}

	@Override
	public boolean updatreportstatusfollowupmasterForGSI(String barcodeno, String status, String comment,
			String language, String version_type) {
		return geneticDAO.updatreportstatusfollowupmasterForGSI(barcodeno, status, comment, language, version_type);
	}

	@Override
	public void UpdateFileSendStatusForGSI(String barcodeno, String language, String version_type) {
		geneticDAO.UpdateFileSendStatusForGSI(barcodeno, language, version_type);
	}

	@Override
	public boolean updatreportstatusForGSI(String barcodeno, String status, String language, String version_type,
			String path) {
		return geneticDAO.updatreportstatusForGSI(barcodeno, status, language, version_type, path);
	}

	@Override
	public String getDataForWhatsapp(String barcode, String version_type) {
		return geneticDAO.getDataForWhatsapp(barcode, version_type);
	}

	@Override
	public List<MedGeneExportPojo> getMedGeneExportData(String barcode) {
		return geneticDAO.getMedGeneExportData(barcode);
	}

	@Override
	public List<MEDNAwiseSumaryReportPojo> getListOfGeneMedsummaryReportData(String barcodeno, String language) {
		return geneticDAO.getListOfGeneMedsummaryReportData(barcodeno);
	}

	@Override
	public List<MEDNAwiseSumaryReportPojo> getMedSummaryReportDataforSmsEmail(String beneficary_id) {
		return geneticDAO.getMedSummaryReportDataforSmsEmail(beneficary_id);
	}

	@Override
	public List<GeneReportDataPojo> getAllBarcodeForBulkReportOfAquaLab(String version_type, String lang) {
		return geneticDAO.getAllBarcodeForBulkReportOfAquaLab(version_type, lang);
	}

	@Override
	public List<GeneReportDataPojo> getListOfGeneReportDataForAquaLab(String barcodeno, String language,
			String version_type) {
		return geneticDAO.getListOfGeneReportDataForAquaLab(barcodeno, language, version_type);
	}

	@Override
	public List<GeneReportDataPojo> getListOfGenNutriReportDataForAquaLab(String barcodeno, String language,
			String version_type) {
		return geneticDAO.getListOfGenNutriReportDataForAquaLab(barcodeno, language, version_type);
	}
	
	@Override
	public List<GeneReportDataPojo> getListOfGenhabitReportDataForAquaLab(String barcodeno, String language,
			String version_type) {
		return geneticDAO.getListOfGenhabitReportDataForAquaLab(barcodeno, language, version_type);
	}

	@Override
	public List<GeneReportDataPojo> getAllBarcodeDataForBulkReportForWidya(String version, String language) {
		return geneticDAO.getAllBarcodeDataForBulkReportForWidya(version, language);
	}

	@Override
	public List<GeneReportDataPojo> getListOfGeneReportDataForWidya(String barcodeno, String language,
			String version_type) {
		return geneticDAO.getListOfGeneReportDataForWidya(barcodeno, language, version_type);
	}

	@Override
	public List<GeneReportDataPojo> getListOfGenNutriReportDataForWidya(String barcodeno, String language,
			String version_type) {
		return geneticDAO.getListOfGenNutriReportDataForWidya(barcodeno, language, version_type);
	}

	@Override
	public List<NutriSummaryMaster> getOutcomesByCategory(String Category) {
		// TODO Auto-generated method stub
		return geneticDAO.getOutcomesByCategory(Category);
	}

	@Override
	public List<PersonalDetailsPojo> getPersonalDetails(String beneficary_id, String version_type) {
		return geneticDAO.getPersonalDetails(beneficary_id, version_type);

	}

	@Override
	public void saveClinicalHistory(String beneficary_id, String clinicalHistoryObjects, String version_type) {
		// TODO Auto-generated method stub
		geneticDAO.saveClinicalHistory(beneficary_id, clinicalHistoryObjects, version_type);
	}

	@Override
	public void saveFamilyHistrory(String beneficary_id, String familyObjects, String version_type) {
		// TODO Auto-generated method stub
		geneticDAO.saveFamilyHistrory(beneficary_id, familyObjects, version_type);
	}

	@Override
	public List<TargetObjective> getTargetObjective() {
		// TODO Auto-generated method stub
		return geneticDAO.getTargetObjective();

	}

	@Override
	public List<Map<String, Object>> getHabitData() {
		// TODO Auto-generated method stub
		return geneticDAO.getHabitData();
	}

	@Override
	public List<IhpGeneNutriResult> getTraits1PosssibleOutcome() {
		// TODO Auto-generated method stub
		return geneticDAO.getTraits1PosssibleOutcome();
	}

	@Override
	public List<IhpGeneNutriResult> getTraits2PosssibleOutcome() {
		// TODO Auto-generated method stub
		return geneticDAO.getTraits2PosssibleOutcome();
	}

	@Override
	public List<IhpGeneNutriResult> getTraits3PosssibleOutcome() {
		return geneticDAO.getTraits3PosssibleOutcome();
	}

	@Override
	public List<NutriSummaryMaster> getFitnessDetailsByBenefits_With_Exercise1() {
		// TODO Auto-generated method stub
		return geneticDAO.getFitnessDetailsByBenefits_With_Exercise1();
	}

	@Override
	public List<NutriSummaryMaster> getFitnessDetailsByBenefits_With_Exercise2() {
		// TODO Auto-generated method stub
		return geneticDAO.getFitnessDetailsByBenefits_With_Exercise2();
	}

	@Override
	public List<NutriSummaryMaster> getFitnessDetailsByBenefits_With_Exercise3() {
		return geneticDAO.getFitnessDetailsByBenefits_With_Exercise3();
	}

	@Override
	public List<NutriSummaryMaster> getFitnessDetailsByBenefits_With_Exercise4() {
		// TODO Auto-generated method stub
		return geneticDAO.getFitnessDetailsByBenefits_With_Exercise4();
	}

	@Override
	public List<NutriSummaryMaster> getFitnessDetailsByPower_Vs_ENDURANCE1() {
		// TODO Auto-generated method stub
		return geneticDAO.getFitnessDetailsByPower_Vs_ENDURANCE1();
	}

	@Override
	public List<NutriSummaryMaster> getFitnessDetailsByPower_Vs_ENDURANCE3() {
		// TODO Auto-generated method stub
		return geneticDAO.getFitnessDetailsByPower_Vs_ENDURANCE3();
	}

	@Override
	public List<NutriSummaryMaster> getFitnessDetailsByPower_Vs_ENDURANCE2() {
		// TODO Auto-generated method stub
		return geneticDAO.getFitnessDetailsByPower_Vs_ENDURANCE2();
	}

	@Override
	public List<NutriSummaryMaster> getFitnessDetailsByPower_Vs_ENDURANCE4() {
		// TODO Auto-generated method stub
		return geneticDAO.getFitnessDetailsByPower_Vs_ENDURANCE4();
	}

	@Override
	public List<NutriSummaryMaster> getFitnessDetailsByPower_Vs_ENDURANCE5() {
		// TODO Auto-generated method stub
		return geneticDAO.getFitnessDetailsByPower_Vs_ENDURANCE5();
	}

	public List<NutriSummaryMaster> getFitnessBenefitsDetails() {
		// TODO Auto-generated method stub
		return geneticDAO.getFitnessBenefitsDetails();
	}

	@Override
	public List<NutriSummaryMaster> getFitnessPowerDetails() {
		// TODO Auto-generated method stub
		return geneticDAO.getFitnessPowerDetails();
	}

	@Override
	public List<NutriSummaryMaster> getFitnessRiskDetails() {
		// TODO Auto-generated method stub
		return geneticDAO.getFitnessRiskDetails();
	}

	@Override
	public void saveMicronutrientDetails(String beneficary_id, String nutritionObjects, String version_type) {
		// TODO Auto-generated method stub
		geneticDAO.saveMicronutrientDetails(beneficary_id, nutritionObjects, version_type);
	}

	@Override
	public void savePersonalDetails(String beneficary_id, String personalData, String version_type) {
		// TODO Auto-generated method stub
		geneticDAO.savePersonalDetails(beneficary_id, personalData, version_type);
	}

	@Override
	public void saveNutritionDetails(String beneficary_id, String nutritionData, String version_type) {
		// TODO Auto-generated method stub
		geneticDAO.saveNutritionDetails(beneficary_id, nutritionData, version_type);
	}

	@Override
	public List<Map<String, Object>> getTraits(String beneficary_id) {
		// TODO Auto-generated method stub
		return geneticDAO.getTraits(beneficary_id);
	}

	@Override
	public List<String> getPossibleOutcomesByTrait1(List<Map<String, Object>> traits) {
		// TODO Auto-generated method stub
		return geneticDAO.getPossibleOutcomesByTrait1(traits);
	}

	@Override
	public List<String> getPossibleOutcomesByTrait2(List<Map<String, Object>> traits) {
		// TODO Auto-generated method stub
		return geneticDAO.getPossibleOutcomesByTrait2(traits);
	}

	@Override
	public List<String> getPossibleOutcomesByTrait3(List<Map<String, Object>> traits) {
		return geneticDAO.getPossibleOutcomesByTrait3(traits);

	}

	@Override
	public List<String> getPossibleOutcomesByTrait4(List<Map<String, Object>> traits) {
		return geneticDAO.getPossibleOutcomesByTrait4(traits);
	}

	@Override
	public List<String> getPossibleOutcomesByTrait5(List<Map<String, Object>> traits) {
		return geneticDAO.getPossibleOutcomesByTrait5(traits);
	}

	@Override
	public void saveHabitDetails(String beneficary_id, String habitData, String version_type) {
		geneticDAO.saveHabitDetails(beneficary_id, habitData, version_type);

	}

	@Override
	public void saveFitnessDetails(String beneficary_id, String fitnessData, String version_type) {
		geneticDAO.saveFitnessDetails(beneficary_id, fitnessData, version_type);
	}

	@Override
	public void saveHealthDetails(String beneficary_id, String healthData, String version_type) {
		geneticDAO.saveHealthDetails(beneficary_id, healthData, version_type);

	}

	@Override
	public void saveAdditionalRemark(String beneficary_id, String additional_remarks, String version_type) {
		geneticDAO.saveAdditionalRemark(beneficary_id, additional_remarks, version_type);

	}

	@Override
	public void saveSummaryDetails(String beneficary_id, String version_type) {
		geneticDAO.saveSummaryDetails(beneficary_id, version_type);

	}

	@Override
	public void deleteSummaryDetails(String beneficary_id, String version_type) {
		geneticDAO.deleteSummaryDetails(beneficary_id, version_type);

	}

	@Override
	public void deleteClinicalHistory(String beneficary_id, String version_type) {
		geneticDAO.deleteClinicalHistory(beneficary_id, version_type);

	}

	@Override
	public void deleteFamilyHistory(String beneficary_id, String version_type) {
		geneticDAO.deleteFamilyHistory(beneficary_id, version_type);

	}

	@Override
	public void deletePersonalDetails(String beneficary_id, String version_type) {
		geneticDAO.deletePersonalDetails(beneficary_id, version_type);

	}

	@Override
	public void deleteNutritionDetails(String beneficary_id, String version_type) {
		geneticDAO.deleteNutritionDetails(beneficary_id, version_type);

	}

	@Override
	public void deleteMicronutrientDetails(String beneficary_id, String version_type) {
		geneticDAO.deleteMicronutrientDetails(beneficary_id, version_type);

	}

	@Override
	public void deleteHabitDetails(String beneficary_id, String version_type) {
		geneticDAO.deleteHabitDetails(beneficary_id, version_type);
	}

	@Override
	public void deleteFitnessDetails(String beneficary_id, String version_type) {
		geneticDAO.deleteFitnessDetails(beneficary_id, version_type);
	}

	@Override
	public void deleteHealthDetails(String beneficary_id, String version_type) {
		geneticDAO.deleteHealthDetails(beneficary_id, version_type);

	}

	@Override
	public void deleteAdditionalRemark(String beneficary_id, String version_type) {
		geneticDAO.deleteAdditionalRemark(beneficary_id, version_type);

	}

	@Override
	public String getBMI_TYPE(String beneficary_id) {
		return geneticDAO.getBMI_TYPE(beneficary_id);
	}

	@Override
	public String getRecommendations1(String BMI_TYPE) {
		return geneticDAO.getRecommendations1(BMI_TYPE);
	}

	@Override
	public String getRecommendations2(String BMI_TYPE) {
		return geneticDAO.getRecommendations2(BMI_TYPE);
	}

	@Override
	public String getRecommendations3(String BMI_TYPE) {
		return geneticDAO.getRecommendations3(BMI_TYPE);
	}

	@Override
	public String getRecommendations4(String BMI_TYPE) {
		return geneticDAO.getRecommendations4(BMI_TYPE);
	}

	@Override
	public String getRecommendations5(String BMI_TYPE) {
		return geneticDAO.getRecommendations5(BMI_TYPE);
	}

	@Override
	public String getRecommendations6(String BMI_TYPE) {
		return geneticDAO.getRecommendations6(BMI_TYPE);
	}

	@Override
	public String getRecommendations7(String BMI_TYPE) {
		return geneticDAO.getRecommendations7(BMI_TYPE);
	}

	@Override
	public String getRecommendations8(String BMI_TYPE) {
		return geneticDAO.getRecommendations8(BMI_TYPE);
	}

	@Override
	public String getRecommendations9(String BMI_TYPE) {
		return geneticDAO.getRecommendations9(BMI_TYPE);
	}

	@Override
	public String getFitnessRiskPlan1(String BMI_TYPE, String beneficary_id) {
		return geneticDAO.getFitnessRiskPlan1(BMI_TYPE, beneficary_id);
	}

	@Override
	public String getFitnessRiskPlan2(String BMI_TYPE, String beneficary_id) {
		return geneticDAO.getFitnessRiskPlan2(BMI_TYPE, beneficary_id);
	}

	@Override
	public String getFitnessRiskPlan3(String BMI_TYPE, String beneficary_id) {
		return geneticDAO.getFitnessRiskPlan3(BMI_TYPE, beneficary_id);
	}

	@Override
	public String getFitnessRiskPlan4(String BMI_TYPE, String beneficary_id) {
		return geneticDAO.getFitnessRiskPlan4(BMI_TYPE, beneficary_id);
	}

	@Override
	public String getFitnessRiskPlan5(String BMI_TYPE, String beneficary_id) {
		return geneticDAO.getFitnessRiskPlan5(BMI_TYPE, beneficary_id);
	}

	@Override
	public String getTraitRiskCategoryforPostExercise(String beneficary_id) {
		return geneticDAO.getTraitRiskCategoryforPostExercise(beneficary_id);
	}

	@Override
	public String getTraitRiskCategoryforLikelihoodofInjury(String beneficary_id) {
		return geneticDAO.getTraitRiskCategoryforLikelihoodofInjury(beneficary_id);
	}

	@Override
	public String getTraitRiskCategoryforResponsetoPain(String beneficary_id) {
		return geneticDAO.getTraitRiskCategoryforResponsetoPain(beneficary_id);
	}

	@Override
	public String getTraitRiskCategoryforAchillesTendenopathy(String beneficary_id) {
		return geneticDAO.getTraitRiskCategoryforAchillesTendenopathy(beneficary_id);
	}

	@Override
	public String getTraitRiskCategoryforMotivationtoExercise(String beneficary_id) {
		return geneticDAO.getTraitRiskCategoryforMotivationtoExercise(beneficary_id);
	}

	
	@Override
	public List<GeneReportDataPojo> getAllBarcodeDataForBulkReportOfUAE(String version_type, String lang) {
		return geneticDAO.getAllBarcodeDataForBulkReportOfUAE(version_type, lang);
	}

	
	@Override
	public List<GeneReportDataPojo> getListOfGenNutriReportDataForUAE(String barcodeno, String language,
			String version_type) {
		return geneticDAO.getListOfGenNutriReportDataForUAE(barcodeno, language, version_type);
	}

	@Override
	public boolean updatreportstatusForWIDYA(String barcodeno, String status, String language, String version_type,
			String path) {
		return geneticDAO.updatreportstatusForWIDYA(barcodeno, status, language, version_type, path);
	}
	@Override
	public boolean updatreportstatusfollowupmasterForWIDYA(String barcodeno, String status, String comment,
			String language, String version_type) {
		return geneticDAO.updatreportstatusfollowupmasterForWIDYA(barcodeno, status, comment, language, version_type);
	}
	@Override
	public void UpdateFileSendStatusForWIDYA(String barcodeno, String language, String version_type) {
		geneticDAO.UpdateFileSendStatusForWIDYA(barcodeno, language, version_type);
	}

	@Override
	public List<GeneReportDataPojo> getAllBarcodeForBulkReportOfNovoGenomics(String version, String lang) {
		
		 return geneticDAO.getAllBarcodeForBulkReportOfNovoGenomics(version, lang);
	}
	
	@Override
	public List<GeneReportDataPojo> getListOfGeneReportDataForNovoGenomics(String barcodeno, String language,
			String version_type) {
		return geneticDAO.getListOfGeneReportDataForNovoGenomics(barcodeno, language, version_type);
	}
	
	@Override
	public List<GeneReportDataPojo> getListOfGenNutriReportDataForNovoGenomics(String barcodeno, String language,
			String version_type) {
		return geneticDAO.getListOfGenNutriReportDataForNovoGenomics(barcodeno, language, version_type);
	}
	

	@Override
	public List<GeneReportDataPojo> getAllBarcodeDataForBulkReportOfLIFENITY(String version_type, String lang) {
		return geneticDAO.getAllBarcodeDataForBulkReportOfLIFENITY(version_type, lang);
	}
	
	@Override
	public List<GeneReportDataPojo> getListOfGeneReportDataForLIFENITY(String barcodeno, String language,
			String version_type) {
		return geneticDAO.getListOfGeneReportDataForLIFENITY(barcodeno, language, version_type);
	}

	@Override
	public List<GeneReportDataPojo> getListOfGenNutriReportDataForLIFENITY(String barcodeno, String language,
			String version_type) {
		return geneticDAO.getListOfGenNutriReportDataForLIFENITY(barcodeno, language, version_type);
	}

	
	@Override
	public List<GeneReportDataPojo> getListOfGeneReportDataForAvisa(String barcodeno, String language,
			String version_type) {
		// TODO Auto-generated method stub
		return geneticDAO.getListOfGeneReportDataForAvisa(barcodeno,language,version_type);
	}

	@Override
	public List<GeneReportDataPojo> getListOfGenNutriReportDataForAvisa(String barcodeno, String language,
			String version_type) {
		
		return geneticDAO.getListOfGenNutriReportDataForAvisa(barcodeno,language,version_type);
	}

	@Override
	public List<GeneReportDataPojo> getAllBarcodeDataForBulkReportOfAvisa(String version_type, String lang) {
		return geneticDAO.getAllBarcodeDataForBulkReportOfAvisa(version_type, lang);
	}

	@Override
	public List<GeneReportDataPojo> getAllBarcodeDataForBulkReportOfLifespan(String version_type, String lang) {
		return geneticDAO.getAllBarcodeDataForBulkReportOfLifespan(version_type,lang);
	}

	@Override
	public List<GeneCounselingReportPojo> getCustAddtionalRemarkDetails(String beneficary_id, String version_type,
			String brand) {
		return geneticDAO.getCustAddtionalRemarkDetails(beneficary_id,version_type,brand);
	}
}
