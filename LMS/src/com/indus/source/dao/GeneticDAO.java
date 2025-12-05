package com.indus.source.dao;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.indus.source.form.GeneCounselingReportPojo;
import com.indus.source.form.GeneCounselingSummaryStaticDataPojo;
import com.indus.source.form.GeneNutriPanelStaticDataPojo;
import com.indus.source.form.GeneReportDataPojo;
import com.indus.source.form.GeneSummaryAutoMasterDataPojo;
import com.indus.source.form.GeneHealthPanelStaticDataPojo;
import com.indus.source.form.Relation;
import com.indus.source.form.TargetObjective;
import com.indus.source.form.GeneSummaryReportPojo;
import com.indus.source.form.HabitData;
import com.indus.source.form.IhpGeneNutriResult;
import com.indus.source.form.MEDNAwiseSmsEmailData;
import com.indus.source.form.MEDNAwiseSumaryReportPojo;
import com.indus.source.form.MedGeneExportPojo;
import com.indus.source.form.MedReportDataPojo;
import com.indus.source.form.NutriSummaryMaster;
import com.indus.source.form.PersonalDetailsPojo;
import com.indus.source.form.GeneFoodSourcesStaticDataPojo;
import com.indus.source.form.GeneGlossaryStaticDataPojo;
import com.indus.source.form.GeneHindiRefStaticDataPojo;

public interface GeneticDAO {
	public List<GeneHealthPanelStaticDataPojo> getListOfGenHealthData();
	public List<GeneReportDataPojo> getListOfGeneReportData(String barcodeno, String language, String version_type);
	public List<GeneNutriPanelStaticDataPojo> getListOfGenNutritionData();
	public List<GeneReportDataPojo> getListOfGenNutriReportData(String barcodeno, String language, String version_type);
	public boolean updatreportstatus(String barcodeno, String status, String language, String version_type, String path);
	public boolean updatreportstatusfollowupmaster(String barcodeno,String status, String comment, String language, String version_type);
	public List<GeneReportDataPojo> getListOfReportStatus(String startdate,String enddate,String ReportStatusLanguage, String reportStatus, String version_type);
	public String getReportStatus(String barcodeno,String language, String version_type);
	public boolean UpdateFileSendStatus(String barcodeno, String language, String version_type);
	public boolean updateEhrStatus(String barcodeno, String ehrId,String visitId, String reportId, String msg,String language);
	public List<GeneCounselingSummaryStaticDataPojo> getListOfCounselingSummaryData();
	public List<GeneCounselingSummaryStaticDataPojo> getlistOfDiseaseRisk(String beneficary_id,String version_type);
	public boolean sendPatientFamilyDetails(String beneficary_id,String familyObjects, String version_type);
	public boolean UpdatePatientFamilyDetails(String beneficary_id,String familyObjects, String version_type);
	public boolean sendPatientDiseaseDetails(String beneficary_id,String familyObjects, String version_type);
	public boolean sendSummarydata(String beneficary_id,String significant_clinical_history, String nutrition_and_fitness,String additional_remarks, String version_type,String nutrition_and_fitness_add);
	public List<GeneSummaryReportPojo> getSummaryReportData(String beneficary_id, String version_type);
	public List<GeneSummaryReportPojo> getDiseaseDetailsOfPatient(String beneficary_id, String version_type);
	public List<GeneSummaryReportPojo> getFamilyDetailsOfPatient(String beneficary_id, String version_type);
	public String checkSummaryReportExistence(String beneficary_id, String version_type);
	public boolean sendPatientFamilyDetailsforHistory(String beneficary_id,String familyObjects, String version_type);
	public boolean sendPatientDiseaseDetailsforHistory(String beneficary_id,String healthHighRiskDiseaseObjects, String version_type);
	public boolean sendSummarydataforHistory(String beneficary_id,String significant_clinical_history, String nutrition_and_fitness,String additional_remarks, String version_type,String nutrition_and_fitness_add);
	public boolean UpdatePatientDiseaseDetails(String beneficary_id,String healthHighRiskDiseaseObjects, String version_type);
	public boolean UpdateSummarydataforHistory(String beneficary_id,String significant_clinical_history, String nutrition_and_fitness,String additional_remarks, String version_type, String nutrition_and_fitness_add);
	public List<GeneSummaryReportPojo> getSummaryReportStatus(String beneficary_id, String version_type);
	public boolean updatSummaryReportStatus(String beneficary_id, String status,String comment, String version_type, String path);
	public boolean updatSummaryReportStatusfollowupmaster(String beneficary_id,String status, String comment, String version_type, String path);
	public boolean updatPhysicianComment(String beneficary_id,String phy_status, String phy_comment, String version_type);
	public List<GeneSummaryReportPojo> getAllGeneticsSummaryReport(String startdate, String enddate,String reportStatus, String version_type);
	public boolean updatPhysicianStatus(String beneficary_id, String status, String version_type);
	public boolean updatPhysicianStatusfollowupmaster(String beneficary_id, String status, String version_type);
	public String getPhysicianSendStatus(String beneficary_id, String version_type);
	public String getRecordIdForBeneficaryId(String beneficary_id, String version_type);
	public List<GeneReportDataPojo> getListOfReportStatusforSms(String startdate, String enddate, String reportStatus, String version_type, String reportStatusLanguage);
	public boolean UpdateReportTransferAction(String barcode, String data, String action, String version_type, String language);
	public List<GeneReportDataPojo> getAllBarcodeDataForBulkProcessing(String startdate, String enddate);
	public List<GeneReportDataPojo> getAllBarcodeDataForBulkReport(String version_type,String lang);
	public List<GeneReportDataPojo> getListOfFoodSourcesData(String language,String version_type);
	public List<GeneReportDataPojo> getListOfListOfGlossary(String language,String version_type);
	public List<GeneReportDataPojo> getListOfListOfGlossaryForGlobalForHealthAndHabit(String language,String version_type);
	public List<GeneReportDataPojo> getListOfHindiRef(String language,String version_type);
	public List<GeneReportDataPojo> getAllSmsData(String startdate, String enddate, String reportStatus,String version_type);
	public String SetbulkPermission(String startdate, String enddate, String version_type);
	public List<GeneReportDataPojo> getAllSummaryReportSmsEmailData(String startdate, String enddate,String reportStatus, String version_type);
	public boolean UpdateSummaryReportSmsEmailSendStatus(String barcode, String data, String action,String version_type);
	public List<GeneSummaryReportPojo> getSummaryReportDataforSmsEmail(String beneficary_id, String version_type);
	public List<GeneFoodSourcesStaticDataPojo> getListOfGenFoodSourcesData();
	public List<GeneHindiRefStaticDataPojo> getListOfGenHindiRefData();
	public List<GeneGlossaryStaticDataPojo> getListOfGenGlossaryData();
	public String GetReportPathOfSummary(String beneficary_id, String version_type);
	public List<GeneSummaryReportPojo> GetDataforSmsEmail(String beneficary_id, String version_type);
	public List<GeneSummaryAutoMasterDataPojo> getListOfGeneSummaryAutoMaster();
	public List<GeneReportDataPojo> getListOfGeneReportDataOnBeneficaryID(String beneficary_id, String version_type);
	public List<GeneReportDataPojo> getListOfMedReportDataOnBeneficaryID(String beneficary_id);
	public boolean UpdateBmiAgainstBeneficaryID(String bmiresult, String beneficary_id, String version_type);
	public List<GeneCounselingReportPojo> getAddtionalRemarkDetails(String beneficary_id,String version_type);
	public Set<GeneSummaryAutoMasterDataPojo> getRecommendationDetails(String beneficary_id, String version_type);
	public List<GeneCounselingSummaryStaticDataPojo> getCovidDataResult(String beneficary_id, String version_type);
	public String checkAgeCategory(String beneficary_id, String version_type);
	public String getAddonGeneticsReport(String barcodeno, String version_type);
	public List<GeneSummaryReportPojo> GetDataforSmsEmailForGenetic(String barcodeno, String version_type,String language);
	public List<GeneReportDataPojo> GetDataforEmailUpdate(String barcodeno, String version_type);
	public String updateEmailId(String barcodeno, String version_type,String email_id);
	public List<MedReportDataPojo> getListOfMedReportData(String language,
			String barcodeno);
	public String updateComments(String comments, String barcodeno);
	public String getListOfMednawiseRevisedReportsData();
	public String updateMedReportStatus(String barcodeno, String comment);
	public void updateEmailSentReportStatus(String barcodeno);
	public void updateSmsSentReportStatus(String barcodeno);
	public List<MEDNAwiseSmsEmailData> getAllMedReportSmsEmailData(String startdate, String enddate);
	public List<GeneReportDataPojo> getAllBarcodeDataForBulkReportOfGSI(String version_type, String lang);
	public List<GeneReportDataPojo> getListOfGeneReportDataForGSI(String barcodeno, String language,
			String version_type);
	public List<GeneReportDataPojo> getListOfGenNutriReportDataForGSI(String barcodeno, String language,
			String version_type);
	public List<GeneReportDataPojo> getListOfFoodSourcesDataForGlobal(String language, String version);
	public List<GeneReportDataPojo> getListOfFoodSourcesDataForGlobalForHealthAndHabit(String language, String version);
	public List<GeneReportDataPojo> getListOfListOfGlossaryForGlobal(String language, String version);
	public List<GeneReportDataPojo> getListOfHindiRefForGlobal(String language, String version);
	public boolean updatreportstatusfollowupmasterForGSI(String barcodeno, String status, String comment,
			String language, String version_type);
	public void UpdateFileSendStatusForGSI(String barcodeno, String language, String version_type);
	public boolean updatreportstatusForGSI(String barcodeno, String status, String language, String version_type,
			String path);
	public String getDataForWhatsapp(String barcode, String version_type);
	public List<MedGeneExportPojo> getMedGeneExportData(String barcode);
	public List<MEDNAwiseSumaryReportPojo> getListOfGeneMedsummaryReportData(String barcodeno);
	public List<MEDNAwiseSumaryReportPojo> getMedSummaryReportDataforSmsEmail(String beneficary_id);
	public List<GeneReportDataPojo> getAllBarcodeForBulkReportOfAquaLab(String version_type, String lang);
	public List<GeneReportDataPojo> getListOfGeneReportDataForAquaLab(String barcodeno, String language,
			String version_type);
	public List<GeneReportDataPojo> getListOfGenNutriReportDataForAquaLab(String barcodeno, String language,
			String version_type);
	public List<GeneReportDataPojo> getListOfGenhabitReportDataForAquaLab(String barcodeno, String language,
			String version_type);
	public List<GeneReportDataPojo> getAllBarcodeDataForBulkReportForWidya(String version_type, String lang);
	public List<GeneReportDataPojo> getListOfGeneReportDataForWidya(String barcodeno, String language,
			String version_type);
	public List<GeneReportDataPojo> getListOfGenNutriReportDataForWidya(String barcodeno, String language,
			String version_type);
	public List<NutriSummaryMaster> getOutcomesByCategory(String category);
	public List<PersonalDetailsPojo> getPersonalDetails(String beneficary_id, String version_type);
	
	
	public boolean saveClinicalHistory(String beneficary_id, String clinicalHistoryObjects, String version_type);
	public boolean saveFamilyHistrory(String beneficary_id, String familyObjects, String version_type);
	public List<TargetObjective> getTargetObjective();
	public List<Map<String, Object>> getHabitData();
	
	public List<IhpGeneNutriResult> getTraits2PosssibleOutcome();
	public List<IhpGeneNutriResult> getTraits3PosssibleOutcome();
	public List<NutriSummaryMaster> getFitnessDetailsByBenefits_With_Exercise1();
	public List<NutriSummaryMaster> getFitnessDetailsByBenefits_With_Exercise2();
	public List<NutriSummaryMaster> getFitnessDetailsByBenefits_With_Exercise3();
	public List<NutriSummaryMaster> getFitnessDetailsByBenefits_With_Exercise4();
	public List<NutriSummaryMaster> getFitnessDetailsByPower_Vs_ENDURANCE5();
	public List<NutriSummaryMaster> getFitnessDetailsByPower_Vs_ENDURANCE4();
	public List<NutriSummaryMaster> getFitnessDetailsByPower_Vs_ENDURANCE2();
	public List<NutriSummaryMaster> getFitnessDetailsByPower_Vs_ENDURANCE3();
	public List<NutriSummaryMaster> getFitnessDetailsByPower_Vs_ENDURANCE1();
	public List<NutriSummaryMaster> getFitnessBenefitsDetails();
	public List<NutriSummaryMaster> getFitnessPowerDetails();
	public List<NutriSummaryMaster> getFitnessRiskDetails();
	public boolean saveMicronutrientDetails(String beneficary_id, String nutritionObjects, String version_type);
	public boolean savePersonalDetails(String beneficary_id, String personalData, String version_type);
	public boolean saveNutritionDetails(String beneficary_id, String nutritionData, String version_type);
	
	public List<IhpGeneNutriResult> getTraits1PosssibleOutcome();
	public List<Map<String, Object>> getTraits(String beneficary_id);
	public List<String> getPossibleOutcomesByTrait1(List<Map<String, Object>> traits);
	public List<String> getPossibleOutcomesByTrait2(List<Map<String, Object>> traits);
	public List<String> getPossibleOutcomesByTrait3(List<Map<String, Object>> traits);
	public List<String> getPossibleOutcomesByTrait4(List<Map<String, Object>> traits);
	public List<String> getPossibleOutcomesByTrait5(List<Map<String, Object>> traits);
	public boolean saveHabitDetails(String beneficary_id, String habitData, String version_type);
	public boolean saveFitnessDetails(String beneficary_id, String fitnessData, String version_type);
	public boolean saveHealthDetails(String beneficary_id, String healthData, String version_type);
	public boolean saveAdditionalRemark(String beneficary_id, String additional_remarks, String version_type);
	public boolean saveSummaryDetails(String beneficary_id, String version_type);
	public int deleteSummaryDetails(String beneficary_id, String version_type);
	public int deleteClinicalHistory(String beneficary_id, String version_type);
	public int deleteFamilyHistory(String beneficary_id, String version_type);
	public int deletePersonalDetails(String beneficary_id, String version_type);
	public int deleteNutritionDetails(String beneficary_id, String version_type);
	public int deleteMicronutrientDetails(String beneficary_id, String version_type);
	public int deleteHabitDetails(String beneficary_id, String version_type);
	public int deleteFitnessDetails(String beneficary_id, String version_type);
	public int deleteHealthDetails(String beneficary_id, String version_type);
	public int deleteAdditionalRemark(String beneficary_id, String version_type);
	public String getBMI_TYPE(String beneficary_id);
	public String getRecommendations1(String BMI_TYPE);
	public String getRecommendations2(String BMI_TYPE);
	public String getRecommendations3(String BMI_TYPE);
	public String getRecommendations4(String BMI_TYPE);
	public String getRecommendations5(String BMI_TYPE);
	public String getRecommendations6(String BMI_TYPE);
	public String getRecommendations7(String BMI_TYPE);
	public String getRecommendations8(String BMI_TYPE);
	public String getRecommendations9(String BMI_TYPE);
	public String getFitnessRiskPlan1(String BMI_TYPE, String beneficary_id);
	public String getFitnessRiskPlan2(String BMI_TYPE, String beneficary_id);
	public String getFitnessRiskPlan3(String BMI_TYPE, String beneficary_id);
	public String getFitnessRiskPlan4(String BMI_TYPE, String beneficary_id);
	public String getFitnessRiskPlan5(String BMI_TYPE, String beneficary_id);
	public String getTraitRiskCategoryforPostExercise(String beneficary_id);
	public String getTraitRiskCategoryforLikelihoodofInjury(String beneficary_id);
	public String getTraitRiskCategoryforResponsetoPain(String beneficary_id);
	public String getTraitRiskCategoryforAchillesTendenopathy(String beneficary_id);
	public String getTraitRiskCategoryforMotivationtoExercise(String beneficary_id);
	public List<GeneReportDataPojo> getAllBarcodeDataForBulkReportOfUAE(String version_type, String lang);
	public List<GeneReportDataPojo> getListOfGenNutriReportDataForUAE(String barcodeno, String language,
			String version_type);
	public List<GeneReportDataPojo> getListOfGeneReportDataForUAE(String barcodeno, String language,
			String version_type);
	public boolean updatreportstatusForWIDYA(String barcodeno, String status, String language, String version_type,
			String path);
	public boolean updatreportstatusfollowupmasterForWIDYA(String barcodeno, String status, String comment,
			String language, String version_type);
	public void UpdateFileSendStatusForWIDYA(String barcodeno, String language, String version_type);
	public List<GeneReportDataPojo> getAllBarcodeForBulkReportOfNovoGenomics(String version, String lang);
	public List<GeneReportDataPojo> getListOfGeneReportDataForNovoGenomics(String barcodeno, String language,
			String version_type);
	public List<GeneReportDataPojo> getListOfGenNutriReportDataForNovoGenomics(String barcodeno, String language,
			String version_type);
	public List<GeneReportDataPojo> getAllBarcodeDataForBulkReportOfLIFENITY(String version_type, String lang);
	public List<GeneReportDataPojo> getListOfGeneReportDataForLIFENITY(String barcodeno, String language,
			String version_type);
	public List<GeneReportDataPojo> getListOfGenNutriReportDataForLIFENITY(String barcodeno, String language,
			String version_type);
	public List<GeneReportDataPojo> getListOfGeneReportDataForAvisa(String barcodeno, String language,
			String version_type);
	public List<GeneReportDataPojo> getListOfGenNutriReportDataForAvisa(String barcodeno, String language,
			String version_type);
	public List<GeneReportDataPojo> getAllBarcodeDataForBulkReportOfAvisa(String version_type, String lang);
	public List<GeneReportDataPojo> getAllBarcodeDataForBulkReportOfLifespan(String version_type, String lang);
	public List<GeneCounselingReportPojo> getCustAddtionalRemarkDetails(String beneficary_id, String version_type,
			String brand);

}
