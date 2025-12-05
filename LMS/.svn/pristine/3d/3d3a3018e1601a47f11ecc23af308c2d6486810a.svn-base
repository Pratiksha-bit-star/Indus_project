package com.indus.source.dao;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.indus.source.form.GeneticsSkinAndSleepSummaryPojo;
import com.indus.source.form.GeneticsSleepSummaryPojo;
import com.indus.source.form.MedReportDataPojo;
import com.indus.source.form.ProductDetails;
import com.indus.source.form.SkinReportDataPojo;
import com.indus.source.form.SkinSmsEmailData;
import com.indus.source.form.SleepReportDataPojo;
import com.indus.source.form.SleepSmsEmailData;

public interface SkinSleepDAO {

	List<SkinReportDataPojo> getListOfSkinReportData(String language, String barcodeno);

	String updateComments(String comments, String barcodeno);

	String getListOfSkinRevisedReportsData();

	String updateSkinReportStatus(String barcodeno, String comment);

	void updateEmailSentReportStatus(String barcodeno);

	void updateSmsSentReportStatus(String barcodeno);

	List<SkinSmsEmailData> getAllSkinReportSmsEmailData(String startdate, String enddate);

	List<SleepReportDataPojo> getListOfSleepReportsData(String language, String barcodeno);

	String updateSleepReportStatus(String barcodeno, String comment);

	void updateSleepSmsSentReportStatus(String barcodeno);

	void updateSleepEmailSentReportStatus(String barcodeno);

	String UpdateSleepComments(String comments, String barcodeno);

	String getListOfSleepRevisedReportsData();

	List<SleepSmsEmailData> getAllSleepReportSmsEmailData(String startdate, String enddate);

	String SleepSummaryDataSave(String beneficiaryId, String reportType, String skinRecommedations,
			String dietRecommendations, String conditions, String lifeStyleRecommendations, String generalSkinCare,
			String integratedActionPlans, String additionaRemarks);

	GeneticsSkinAndSleepSummaryPojo skinSummaryDataSave(String beneficiaryId, String reportType,
			String skinRecommedations, String dietRecommendations, String conditions, String lifeStyleRecommendations,
			String skinOrSleep, String generalSkinCare, String integratedActionPlans, String additionaRemarks,
			String clinicalHistory, String familyHistory,
			GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo);

	void deleteExistingSkinData(String beneficiaryId) throws SQLException;

	GeneticsSkinAndSleepSummaryPojo getBeneficiaryDetails(String beneficiaryId);

	GeneticsSleepSummaryPojo getSleepAllData(String beneficiaryId);

	GeneticsSleepSummaryPojo checkSLeepData(String beneficiaryId);

	String getChronotype(String beneficiaryId);

	GeneticsSleepSummaryPojo getCronotypeData(String chronotypeValue,
			GeneticsSleepSummaryPojo geneticsSleepSummaryPojo);

	String getGeneralRecommendation();

	List<GeneticsSleepSummaryPojo> getHighDiseasesDetails(String beneficiaryId);

	List<String> listCondtionsObjects();

	void deleleSummarySleepData(String beneficiaryId);

	void deleleSummaryConditionsSleepData(String beneficiaryId);

	GeneticsSkinAndSleepSummaryPojo getBeneficiaryDetailsForSleep(String beneficiaryId);

	GeneticsSkinAndSleepSummaryPojo sleepSummaryDataSave(String beneficiaryId, String lifestylerecommendations,
			String sleeprecommendations, String dietrecommendations, String generalrecommendations, String chronotype,
			String clinicalHistory, String familyHistory, GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo);

	GeneticsSkinAndSleepSummaryPojo sleepConditionsSumDataSave(String beneficiaryId,
			String conditionsRecommendations_json, GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo);

	String checkSleepSummaryReportExistence(String beneficary_id, String version_type);

	List<String> getMicronutrientByChronotype(String chronotype);

	List<String> getSleepGeneralRecommendations();

	List<String> getConditionRecommendations(String conditions);

	List<SleepReportDataPojo> getPersonalDetails(String beneficiary_id, String version_type);

	List<String> getSleepResultByBenificiary(String beneficiary_id, String beneficiary_id2);

	List<Map<String, String>> getBenificiaryResult(String beneficiaryId, String versionType);

	boolean saveSleepSummaryDetails(String beneficiary_id, String version_type);

	GeneticsSkinAndSleepSummaryPojo sleepFamilyHistorySave(String beneficiaryId, String familyHistory,
			GeneticsSkinAndSleepSummaryPojo sleepSummaryDataSave);



	GeneticsSkinAndSleepSummaryPojo sendSleepSummaryData(String beneficiaryId, String lifestylerecommendations,
			String sleeprecommendations, String dietrecommendations, String generalrecommendations, String chronotype,
			String clinicalHistory, GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo);

	String checkSkinSummaryReportExistence(String beneficiary_id, String version_type);

	

	List<String> getSkinAdditionalRemark();

	List<String> getGeneralSkincare();

	List<String> getIntegratedActionPlanforRiskConditions();

	List<String> getSkinConditions(String beneficiary_id, String version_type);


	List<String> getSkinConsultation();

	List<String> getSkinCareBased();

	List<String> getSkinRecommendations();

	void deleteSummaryFamilyHistoryData(String beneficiaryId);

	List<String> getDietRecommendations();

	GeneticsSkinAndSleepSummaryPojo skinFamilyHistorySave(String beneficiaryId, String familyHistory,
			GeneticsSkinAndSleepSummaryPojo skinSummaryDataSave);



	void deleteSkinSummaryFamilyHistoryData(String beneficiaryId);

	String getProductByBrandName(String brandName);

	String getClinicalHistory(String beneficiaryId);

	String getFamilyHistory(String beneficiaryId);
}
