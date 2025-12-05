package com.indus.source.form;

import java.util.List;

public class GeneticsSkinAndSleepSummaryPojo {

	private String clientBarcodeNo;
	private String clientBeneficaryId;
	private String clientName;
	private Integer clientAge = 0;
	private String clientGender;
	private String clientCreatedBy;
	private String clientExamineBy;
	private String clientRecordId;
	private String clientMemberId;
	private String clientEhrId;
	private String clientReportVersion;
	private String clientReportPath;
	private String clientEmailId;
	private String clientContactNo;
	private String clientReportType;

	private String skinCare;
	private String skinCareWithDescrption;

	private String dietaryRecommendations;
	private String skinCareBased;
	private String conditions;
	private String conditionConsultations;

	private String additionalRemarks;
	private String generalSkincareTips;
	private String integratedActionPlanForRiskConditions;
	
	private String generalRecommendtions;
	private String chronotype;
	private String dietRecommendations;
	private String sleepRecommendtions;
	private String lifeStyleRecommendations;
	
	private String clinicalHistory;
	private String familyHistory;
	
	private List<SleepFamilyHistory> clinicalFamilyHistory;
	private List<SkinFamilyHistory> clinicalSkinFamilyHistory;
	
	public List<SkinFamilyHistory> getClinicalSkinFamilyHistory() {
		return clinicalSkinFamilyHistory;
	}
	public void setClinicalSkinFamilyHistory(List<SkinFamilyHistory> clinicalSkinFamilyHistory) {
		this.clinicalSkinFamilyHistory = clinicalSkinFamilyHistory;
	}
	public List<SleepFamilyHistory> getClinicalFamilyHistory() {
		return clinicalFamilyHistory;
	}
	public void setClinicalFamilyHistory(List<SleepFamilyHistory> clinicalFamilyHistory) {
		this.clinicalFamilyHistory = clinicalFamilyHistory;
	}
	private List<ConditionRecommedations> conditionsRecommendations;
	
	public String getClientEhrId() {
		return clientEhrId;
	}
	public void setClientEhrId(String clientEhrId) {
		this.clientEhrId = clientEhrId;
	}
	public String getSkinCareWithDescrption() {
		return skinCareWithDescrption;
	}
	public void setSkinCareWithDescrption(String skinCareWithDescrption) {
		this.skinCareWithDescrption = skinCareWithDescrption;
	}
	public String getClientBarcodeNo() {
		return clientBarcodeNo;
	}
	public void setClientBarcodeNo(String clientBarcodeNo) {
		this.clientBarcodeNo = clientBarcodeNo;
	}
	public String getClientBeneficaryId() {
		return clientBeneficaryId;
	}
	public void setClientBeneficaryId(String clientBeneficaryId) {
		this.clientBeneficaryId = clientBeneficaryId;
	}
	public String getClientName() {
		return clientName;
	}
	public void setClientName(String clientName) {
		this.clientName = clientName;
	}
	public Integer getClientAge() {
		return clientAge;
	}
	public void setClientAge(Integer clientAge) {
		this.clientAge = clientAge;
	}
	public String getClientGender() {
		return clientGender;
	}
	public void setClientGender(String clientGender) {
		this.clientGender = clientGender;
	}
	public String getClientCreatedBy() {
		return clientCreatedBy;
	}
	public void setClientCreatedBy(String clientCreatedBy) {
		this.clientCreatedBy = clientCreatedBy;
	}
	public String getClientExamineBy() {
		return clientExamineBy;
	}
	public void setClientExamineBy(String clientExamineBy) {
		this.clientExamineBy = clientExamineBy;
	}
	public String getClientRecordId() {
		return clientRecordId;
	}
	public void setClientRecordId(String clientRecordId) {
		this.clientRecordId = clientRecordId;
	}
	public String getClientMemberId() {
		return clientMemberId;
	}
	public void setClientMemberId(String clientMemberId) {
		this.clientMemberId = clientMemberId;
	}
	public String getClientReportVersion() {
		return clientReportVersion;
	}
	public void setClientReportVersion(String clientReportVersion) {
		this.clientReportVersion = clientReportVersion;
	}
	public String getClientReportPath() {
		return clientReportPath;
	}
	public void setClientReportPath(String clientReportPath) {
		this.clientReportPath = clientReportPath;
	}
	public String getClientEmailId() {
		return clientEmailId;
	}
	public void setClientEmailId(String clientEmailId) {
		this.clientEmailId = clientEmailId;
	}
	public String getClientContactNo() {
		return clientContactNo;
	}
	public void setClientContactNo(String clientContactNo) {
		this.clientContactNo = clientContactNo;
	}
	public String getClientReportType() {
		return clientReportType;
	}
	public void setClientReportType(String clientReportType) {
		this.clientReportType = clientReportType;
	}
	public String getSkinCare() {
		return skinCare;
	}
	public void setSkinCare(String skinCare) {
		this.skinCare = skinCare;
	}
	public String getSkinCareDescrption() {
		return skinCareWithDescrption;
	}
	public void setSkinCareDescrption(String skinCareWithDescrption) {
		this.skinCareWithDescrption = skinCareWithDescrption;
	}
	public String getDietaryRecommendations() {
		return dietaryRecommendations;
	}
	public void setDietaryRecommendations(String dietaryRecommendations) {
		this.dietaryRecommendations = dietaryRecommendations;
	}
	public String getSkinCareBased() {
		return skinCareBased;
	}
	public void setSkinCareBased(String skinCareBased) {
		this.skinCareBased = skinCareBased;
	}
	public String getConditions() {
		return conditions;
	}
	public void setConditions(String conditions) {
		this.conditions = conditions;
	}
	public String getConditionConsultations() {
		return conditionConsultations;
	}
	public void setConditionConsultations(String conditionConsultations) {
		this.conditionConsultations = conditionConsultations;
	}
	public String getAdditionalRemarks() {
		return additionalRemarks;
	}
	public void setAdditionalRemarks(String additionalRemarks) {
		this.additionalRemarks = additionalRemarks;
	}
	public String getGeneralSkincareTips() {
		return generalSkincareTips;
	}
	public void setGeneralSkincareTips(String generalSkincareTips) {
		this.generalSkincareTips = generalSkincareTips;
	}
	public String getIntegratedActionPlanForRiskConditions() {
		return integratedActionPlanForRiskConditions;
	}
	public void setIntegratedActionPlanForRiskConditions(String integratedActionPlanForRiskConditions) {
		this.integratedActionPlanForRiskConditions = integratedActionPlanForRiskConditions;
	}
	public String getGeneralRecommendtions() {
		return generalRecommendtions;
	}
	public void setGeneralRecommendtions(String generalRecommendtions) {
		this.generalRecommendtions = generalRecommendtions;
	}
	public String getChronotype() {
		return chronotype;
	}
	public void setChronotype(String chronotype) {
		this.chronotype = chronotype;
	}
	public String getDietRecommendations() {
		return dietRecommendations;
	}
	public void setDietRecommendations(String dietRecommendations) {
		this.dietRecommendations = dietRecommendations;
	}
	public String getSleepRecommendtions() {
		return sleepRecommendtions;
	}
	public void setSleepRecommendtions(String sleepRecommendtions) {
		this.sleepRecommendtions = sleepRecommendtions;
	}
	public String getLifeStyleRecommendations() {
		return lifeStyleRecommendations;
	}
	public void setLifeStyleRecommendations(String lifeStyleRecommendations) {
		this.lifeStyleRecommendations = lifeStyleRecommendations;
	}
	public List<ConditionRecommedations> getConditionsRecommendations() {
		return conditionsRecommendations;
	}
	public void setConditionsRecommendations(List<ConditionRecommedations> conditionsRecommendations) {
		this.conditionsRecommendations = conditionsRecommendations;
	}
	public String getClinicalHistory() {
		return clinicalHistory;
	}
	public void setClinicalHistory(String clinicalHistory) {
		this.clinicalHistory = clinicalHistory;
	}
	public String getFamilyHistory() {
		return familyHistory;
	}
	public void setFamilyHistory(String familyHistory) {
		this.familyHistory = familyHistory;
	}
	@Override
	public String toString() {
		return "GeneticsSkinAndSleepSummaryPojo [clientBarcodeNo=" + clientBarcodeNo + ", clientBeneficaryId="
				+ clientBeneficaryId + ", clientName=" + clientName + ", clientAge=" + clientAge + ", clientGender="
				+ clientGender + ", clientCreatedBy=" + clientCreatedBy + ", clientExamineBy=" + clientExamineBy
				+ ", clientRecordId=" + clientRecordId + ", clientMemberId=" + clientMemberId + ", clientEhrId="
				+ clientEhrId + ", clientReportVersion=" + clientReportVersion + ", clientReportPath="
				+ clientReportPath + ", clientEmailId=" + clientEmailId + ", clientContactNo=" + clientContactNo
				+ ", clientReportType=" + clientReportType + ", skinCare=" + skinCare + ", skinCareWithDescrption="
				+ skinCareWithDescrption + ", dietaryRecommendations=" + dietaryRecommendations + ", skinCareBased="
				+ skinCareBased + ", conditions=" + conditions + ", conditionConsultations=" + conditionConsultations
				+ ", additionalRemarks=" + additionalRemarks + ", generalSkincareTips=" + generalSkincareTips
				+ ", integratedActionPlanForRiskConditions=" + integratedActionPlanForRiskConditions
				+ ", generalRecommendtions=" + generalRecommendtions + ", chronotype=" + chronotype
				+ ", dietRecommendations=" + dietRecommendations + ", sleepRecommendtions=" + sleepRecommendtions
				+ ", lifeStyleRecommendations=" + lifeStyleRecommendations + ", clinicalHistory=" + clinicalHistory
				+ ", familyHistory=" + familyHistory + ", conditionsRecommendations=" + conditionsRecommendations + "]";
	}

}
