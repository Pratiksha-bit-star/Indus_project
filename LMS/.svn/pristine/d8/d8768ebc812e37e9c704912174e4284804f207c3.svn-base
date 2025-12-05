package com.indus.source.service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.indus.source.dao.GeneticDAO;
import com.indus.source.dao.SkinSleepDAO;
import com.indus.source.form.GeneticsSkinAndSleepSummaryPojo;
import com.indus.source.form.GeneticsSleepSummaryPojo;
import com.indus.source.form.MedReportDataPojo;
import com.indus.source.form.ProductDetails;
import com.indus.source.form.SkinReportDataPojo;
import com.indus.source.form.SkinSmsEmailData;
import com.indus.source.form.SleepReportDataPojo;
import com.indus.source.form.SleepSmsEmailData;

@Service
public class SkinSleepServiceImpl implements SkinSleepService {
	static final Logger logger = Logger.getLogger("SkinSleepServiceImpl.class");
	@Autowired
	private SkinSleepDAO skinSleepDAO;

	@Override
	public List<SkinReportDataPojo> getListOfSkinReportsData(String language, String barcodeno) {
		return skinSleepDAO.getListOfSkinReportData(language, barcodeno);
	}

	@Override
	public String updateComments(String comments, String barcodeno) {
		return skinSleepDAO.updateComments(comments, barcodeno);
	}

	@Override
	public String getListOfSkinRevisedReportsData() {
		return skinSleepDAO.getListOfSkinRevisedReportsData();
	}

	@Override
	public void updateSkinReportStatus(String barcodeno, String comment) {
	            skinSleepDAO.updateSkinReportStatus(barcodeno, comment);
	}

	@Override
	public void updateSmsSentReportStatus(String barcodeno) {
		skinSleepDAO.updateSmsSentReportStatus(barcodeno);

	}

	@Override
	public void updateEmailSentReportStatus(String barcodeno) {
		skinSleepDAO.updateEmailSentReportStatus(barcodeno);

	}

	@Override
	public List<SkinSmsEmailData> getAllSkinReportSmsEmailData(String startdate, String enddate) {
		return skinSleepDAO.getAllSkinReportSmsEmailData(startdate, enddate);
	}

	@Override
	public List<SleepReportDataPojo> getListOfSleepReportsData(String language, String barcodeno) {
		return skinSleepDAO.getListOfSleepReportsData(language, barcodeno);
	}

	@Override
	public String updateSleepReportStatus(String barcodeno, String comment) {
		return skinSleepDAO.updateSleepReportStatus(barcodeno, comment);
	}

	@Override
	public void updateSleepSmsSentReportStatus(String barcodeno) {
		skinSleepDAO.updateSleepSmsSentReportStatus(barcodeno);

	}

	@Override
	public void updateSleepEmailSentReportStatus(String barcodeno) {
		skinSleepDAO.updateSleepEmailSentReportStatus(barcodeno);

	}

	@Override
	public String UpdateSleepComments(String comments, String barcodeno) {
		return skinSleepDAO.UpdateSleepComments(comments, barcodeno);
	}

	@Override
	public String getListOfSleepRevisedReportsData() {
		return skinSleepDAO.getListOfSleepRevisedReportsData();
	}

	@Override
	public List<SleepSmsEmailData> getAllSleepReportSmsEmailData(String startdate, String enddate) {
		return skinSleepDAO.getAllSleepReportSmsEmailData(startdate, enddate);
	}

	@Override
	public GeneticsSkinAndSleepSummaryPojo skinSummaryDataSave(String beneficiaryId, String reportType,
			String skinRecommedations, String dietRecommendations, String conditions, String lifeStyleRecommendations,
			String SkinOrSleep, String generalSkinCare, String integratedActionPlans, String additionaRemarks,String clinicalHistory,String familyHistory,
			GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo) {

		return skinSleepDAO.skinSummaryDataSave(beneficiaryId, reportType, skinRecommedations, dietRecommendations,
				conditions, lifeStyleRecommendations, SkinOrSleep, generalSkinCare, integratedActionPlans,
				additionaRemarks,clinicalHistory,familyHistory, geneticsSkinAndSleepSummaryPojo);

	}

	@Override
	public void deleleExistingSkinData(String beneficiaryId) throws SQLException {
		skinSleepDAO.deleteExistingSkinData(beneficiaryId);
		skinSleepDAO.deleteSkinSummaryFamilyHistoryData(beneficiaryId);


	}

	@Override
	public GeneticsSkinAndSleepSummaryPojo getBeneficiaryDetails(String beneficiaryId) {
		// TODO Auto-generated method stub
		return skinSleepDAO.getBeneficiaryDetails(beneficiaryId);
	}

	@Override
	public List<GeneticsSleepSummaryPojo> getSleepAllData(String beneficiaryId) {

		GeneticsSleepSummaryPojo geneticsSleepSummaryPersonalDetails = new GeneticsSleepSummaryPojo();

		GeneticsSleepSummaryPojo geneticsSleepSummaryPojo = skinSleepDAO.checkSLeepData(beneficiaryId);
		if (geneticsSleepSummaryPojo.getReportExistance()) {
			String chronotypeValue = skinSleepDAO.getChronotype(beneficiaryId);
			geneticsSleepSummaryPojo.setChronotype(chronotypeValue);
			geneticsSleepSummaryPersonalDetails = skinSleepDAO.getCronotypeData(chronotypeValue,
					geneticsSleepSummaryPojo);
			String generalRecommendation = skinSleepDAO.getGeneralRecommendation();
			geneticsSleepSummaryPersonalDetails.setGeneralRecommendations(generalRecommendation);
		}
		List<GeneticsSleepSummaryPojo> arrayList = new ArrayList<GeneticsSleepSummaryPojo>();
		arrayList.add(geneticsSleepSummaryPersonalDetails);
		return arrayList;
	}

	@Override
	public List<GeneticsSleepSummaryPojo> getDiseasesDetails(String beneficiaryId) {
		List<GeneticsSleepSummaryPojo> highDiseasesDetils = skinSleepDAO.getHighDiseasesDetails(beneficiaryId);

		return highDiseasesDetils;
	}

	@Override
	public List<String> listCondtionsObjects() {
		return skinSleepDAO.listCondtionsObjects();
	}

	@Override
	public void deleleExistingSleepData(String beneficiaryId) {
		skinSleepDAO.deleleSummarySleepData(beneficiaryId);
		skinSleepDAO.deleleSummaryConditionsSleepData(beneficiaryId);
		skinSleepDAO.deleteSummaryFamilyHistoryData(beneficiaryId);
		

	}

	@Override
	public GeneticsSkinAndSleepSummaryPojo getBeneficiaryDetailsForSleep(String beneficiaryId) {
		return skinSleepDAO.getBeneficiaryDetailsForSleep(beneficiaryId);
	}

	@Override
	public GeneticsSkinAndSleepSummaryPojo sleepSummaryDataSave(String beneficiaryId, String lifestylerecommendations,
			String sleeprecommendations, String dietrecommendations, String generalrecommendations,
			String conditionsRecommendations_json, String chronotype, String clinicalHistory, String familyHistory,
			GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo) {

		GeneticsSkinAndSleepSummaryPojo sleepSummaryDataSave = skinSleepDAO.sleepSummaryDataSave(beneficiaryId,
				lifestylerecommendations, sleeprecommendations, dietrecommendations, generalrecommendations, chronotype,
				clinicalHistory, familyHistory, geneticsSkinAndSleepSummaryPojo);
		return skinSleepDAO.sleepConditionsSumDataSave(geneticsSkinAndSleepSummaryPojo.getClientBeneficaryId(), conditionsRecommendations_json,
				sleepSummaryDataSave);

	}
	@Override
	public String checkSleepSummaryReportExistence(String beneficiary_id, String version_type) {
		return skinSleepDAO.checkSleepSummaryReportExistence(beneficiary_id, version_type);
	}

	@Override
	public List<String> getMicronutrientByChronotype(String chronotype) {
		return skinSleepDAO.getMicronutrientByChronotype(chronotype);
	}

	@Override
	public List<String> getSleepGeneralRecommendations() {
		return skinSleepDAO.getSleepGeneralRecommendations();
	}

	@Override
	public List<String> getConditionRecommendations(String conditions) {
		return skinSleepDAO.getConditionRecommendations(conditions);
	}

	@Override
	public List<SleepReportDataPojo> getPersonalDetails(String beneficiary_id, String version_type) {
		return skinSleepDAO.getPersonalDetails(beneficiary_id,version_type);
	}

	@Override
	public List<String> getSleepResultByBenificiary(String beneficiary_id, String version_type) {
		return skinSleepDAO.getSleepResultByBenificiary(beneficiary_id,beneficiary_id);
	}

	@Override
	public List<Map<String, String>> getBenificiaryResult(String beneficiaryId, String versionType) {
		return skinSleepDAO.getBenificiaryResult(beneficiaryId,versionType);
	}

	@Override
	public void saveSleepSummaryDetails(String beneficiary_id, String version_type) {
		skinSleepDAO.saveSleepSummaryDetails(beneficiary_id,version_type);
	}


	@Override
	public GeneticsSkinAndSleepSummaryPojo saveSleepSummaryData(
	    String beneficiaryId,
	    String lifestylerecommendations,
	    String sleeprecommendations,
	    String dietrecommendations,
	    String generalrecommendations,
	    String conditionsRecommendations_json,
	    String chronotype,
	    String clinicalHistory,
	    String familyHistory,
	    GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo) {

	    // Save basic summary
	    GeneticsSkinAndSleepSummaryPojo sleepSummaryDataSave = skinSleepDAO.sendSleepSummaryData(
	        beneficiaryId,
	        lifestylerecommendations,
	        sleeprecommendations,
	        dietrecommendations,
	        generalrecommendations,
	        chronotype,
	        clinicalHistory,
	        geneticsSkinAndSleepSummaryPojo
	    );

	    // Save conditions JSON
	    sleepSummaryDataSave = skinSleepDAO.sleepConditionsSumDataSave(
	        geneticsSkinAndSleepSummaryPojo.getClientBeneficaryId(),
	        conditionsRecommendations_json,
	        sleepSummaryDataSave
	    );

	    // ✅ Save family history JSON into a separate table
	    sleepSummaryDataSave = skinSleepDAO.sleepFamilyHistorySave(
	        beneficiaryId,
	        familyHistory,
	        sleepSummaryDataSave
	    );

	    return sleepSummaryDataSave;
	}

	@Override
	public String checkSkinSummaryReportExistence(String beneficiary_id, String version_type) {
		// TODO Auto-generated method stub
		return skinSleepDAO.checkSkinSummaryReportExistence(beneficiary_id,version_type);
	}

	@Override
	public List<String> getSkinAdditionalRemark() {
		// TODO Auto-generated method stub
		return skinSleepDAO.getSkinAdditionalRemark();
	}

	@Override
	public List<String> getGeneralSkincare() {
		// TODO Auto-generated method stub
		return skinSleepDAO.getGeneralSkincare();
	}

	@Override
	public List<String> getIntegratedActionPlanforRiskConditions() {
		return skinSleepDAO.getIntegratedActionPlanforRiskConditions();
	}

	@Override
	public List<String> getSkinConditions(String beneficiary_id, String version_type) {
		return skinSleepDAO.getSkinConditions(beneficiary_id,version_type);
	}

	@Override
	public List<String> getSkinConsultation() {
		return skinSleepDAO.getSkinConsultation();
	}

	@Override
	public List<String> getSkinCareBased() {
		return skinSleepDAO.getSkinCareBased();
	}

	@Override
	public List<String> getSkinRecommendations() {
		return skinSleepDAO.getSkinRecommendations();
	}

	@Override
	public List<String> getDietRecommendations() {
		return skinSleepDAO.getDietRecommendations();
	}

	@Override
	public GeneticsSkinAndSleepSummaryPojo SaveskinSummaryData(String beneficiaryId, String reportType,
			String skinRecommedations, String dietRecommendations, String conditions, String lifeStyleRecommendations,
			String SkinOrSleep, String generalSkinCare, String integratedActionPlans, String additionaRemarks,
			String clinicalHistory, String familyHistory,
			GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo) {
		
		 GeneticsSkinAndSleepSummaryPojo skinSummaryDataSave = skinSleepDAO.skinSummaryDataSave(beneficiaryId, reportType, skinRecommedations, dietRecommendations,
					conditions, lifeStyleRecommendations, SkinOrSleep, generalSkinCare, integratedActionPlans,
					additionaRemarks,clinicalHistory,familyHistory, geneticsSkinAndSleepSummaryPojo);
					
			skinSummaryDataSave = skinSleepDAO.skinFamilyHistorySave(
		        beneficiaryId,
		        familyHistory,
		        skinSummaryDataSave
		    );
		return skinSummaryDataSave;
	}

	@Override
	public String getProductByBrandName(String brandName) {
		return skinSleepDAO.getProductByBrandName(brandName);
		 
	}

	@Override
	public String getClinicalHistory(String beneficiaryId) {
		return skinSleepDAO.getClinicalHistory(beneficiaryId);
	}

	@Override
	public String getFamilyHistory(String beneficiaryId) {
		return skinSleepDAO.getFamilyHistory(beneficiaryId);
	}

}
