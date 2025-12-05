package com.indus.source.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.indus.source.form.GeneticsSkinAndSleepSummaryPojo;
import com.indus.source.form.GeneticsSleepSummaryPojo;
import com.indus.source.form.MEDNAwiseSmsEmailData;
import com.indus.source.form.ProductDetails;
import com.indus.source.form.SkinReportDataPojo;
import com.indus.source.form.SkinSmsEmailData;
import com.indus.source.form.SleepReportDataPojo;
import com.indus.source.form.SleepSmsEmailData;

public interface SkinSleepService {

	List<SkinReportDataPojo> getListOfSkinReportsData(String language, String barcodeno);

	String updateComments(String comments, String barcodeno);

	String getListOfSkinRevisedReportsData();

	void updateSkinReportStatus(String barcodeno, String comment);

	void updateSmsSentReportStatus(String barcodeno);

	void updateEmailSentReportStatus(String barcodeno);

	List<SkinSmsEmailData> getAllSkinReportSmsEmailData(String startdate, String enddate);

	List<SleepReportDataPojo> getListOfSleepReportsData(String lang, String barcodeno);

	String updateSleepReportStatus(String barcodeno, String comment);

	void updateSleepSmsSentReportStatus(String barcodeno);

	void updateSleepEmailSentReportStatus(String barcodeno);

	String UpdateSleepComments(String comments, String barcodeno);

	String getListOfSleepRevisedReportsData();

	List<SleepSmsEmailData> getAllSleepReportSmsEmailData(String startdate, String enddate);

	GeneticsSkinAndSleepSummaryPojo skinSummaryDataSave(String beneficiaryId, String reportType, String skinRecommedations,
			String dietRecommendations, String conditions, String lifeStyleRecommendations, String SkinOrSleep, String generalSkinCare,
			String integratedActionPlans, String additionaRemarks,String clinicalHistory, String familyHistory, GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo);

	void deleleExistingSkinData(String beneficiaryId) throws SQLException;

	GeneticsSkinAndSleepSummaryPojo getBeneficiaryDetails(String beneficiaryId);

	List<GeneticsSleepSummaryPojo> getSleepAllData(String beneficiaryId);

	List<GeneticsSleepSummaryPojo> getDiseasesDetails(String beneficiaryId);

	List<String> listCondtionsObjects();

	void deleleExistingSleepData(String beneficiaryId);

	GeneticsSkinAndSleepSummaryPojo getBeneficiaryDetailsForSleep(String beneficiaryId);

	GeneticsSkinAndSleepSummaryPojo sleepSummaryDataSave(String beneficiaryId, String lifestylerecommendations,
			String sleeprecommendations, String dietrecommendations, String generalrecommendations,
			String conditionsRecommendations_json, String chronotype, String clinicalHistory, String familyHistory, GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo);

	String checkSleepSummaryReportExistence(String beneficary_id, String version_type);

	List<String> getMicronutrientByChronotype(String chronotype);

	List<String> getSleepGeneralRecommendations();

	List<String> getConditionRecommendations(String conditions);

	List<SleepReportDataPojo> getPersonalDetails(String beneficiary_id, String version_type);

	List<String> getSleepResultByBenificiary(String beneficiary_id, String version_type);

	List<Map<String, String>> getBenificiaryResult(String beneficiaryId, String versionType);

	void saveSleepSummaryDetails(String beneficiary_id, String version_type);

	GeneticsSkinAndSleepSummaryPojo saveSleepSummaryData(String beneficiaryId, String lifestylerecommendations,
			String sleeprecommendations, String dietrecommendations, String generalrecommendations,
			String conditionsRecommendations_json, String chronotype, String clinicalHistory, String familyHistory,
			GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo);

	String checkSkinSummaryReportExistence(String beneficiary_id, String version_type);

	List<String> getSkinAdditionalRemark();

	List<String> getGeneralSkincare();

	List<String> getIntegratedActionPlanforRiskConditions();

	List<String> getSkinConditions(String beneficiary_id, String version_type);

	List<String> getSkinConsultation();

	List<String> getSkinCareBased();

	List<String> getSkinRecommendations();
	GeneticsSkinAndSleepSummaryPojo SaveskinSummaryData(String beneficiaryId, String reportType, String skinRecommedations,
			String dietRecommendations, String conditions, String lifeStyleRecommendations, String SkinOrSleep, String generalSkinCare,
			String integratedActionPlans, String additionaRemarks,String clinicalHistory, String familyHistory, GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo);


	List<String> getDietRecommendations();

	String getProductByBrandName(String brandName);

	String getClinicalHistory(String beneficiaryId);

	String getFamilyHistory(String beneficiaryId);

	



}
