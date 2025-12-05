package com.indus.source.form;

public class GeneticsSleepSummaryPojo {

	private boolean reportExistance;
	private String clientBarcodeNo;
	private String clientBeneficaryId;
	private String clientName;
	private Integer clientAge = 0;
	private String clientGender;
	private String clientCreatedBy;
	private String clientExamineBy;
	private String clientMemberId;
	private String clientEhrId;
	private String clientReportVersion;
	private String clientReportPath;
	private String clientEmailId;
	private String clientContactNo;
	private String clientReportType;
	
	private String conditions;
	private String doOnConditins;
	private String dontOnConditions;

	private String chronotype;
	private String lifeStyleRecommendations;
	private String sleepRecommendations;
	private String dietRecommendations;

	private String generalRecommendations;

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

	public String getClientMemberId() {
		return clientMemberId;
	}

	public void setClientMemberId(String clientMemberId) {
		this.clientMemberId = clientMemberId;
	}

	public String getClientEhrId() {
		return clientEhrId;
	}

	public void setClientEhrId(String clientEhrId) {
		this.clientEhrId = clientEhrId;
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

	public String getChronotype() {
		return chronotype;
	}

	public void setChronotype(String chronotype) {
		this.chronotype = chronotype;
	}

	public String getLifeStyleRecommendations() {
		return lifeStyleRecommendations;
	}

	public void setLifeStyleRecommendations(String lifeStyleRecommendations) {
		this.lifeStyleRecommendations = lifeStyleRecommendations;
	}

	public String getSleepRecommendations() {
		return sleepRecommendations;
	}

	public void setSleepRecommendations(String sleepRecommendations) {
		this.sleepRecommendations = sleepRecommendations;
	}

	public String getDietRecommendations() {
		return dietRecommendations;
	}

	public void setDietRecommendations(String dietRecommendations) {
		this.dietRecommendations = dietRecommendations;
	}

	public String getGeneralRecommendations() {
		return generalRecommendations;
	}

	public void setGeneralRecommendations(String generalRecommendations) {
		this.generalRecommendations = generalRecommendations;
	}

	public boolean getReportExistance() {
		return reportExistance;
	}

	public void setReportExistance(boolean reportExistance) {
		this.reportExistance = reportExistance;
	}
	
	public String getConditions() {
		return conditions;
	}

	public void setConditions(String conditions) {
		this.conditions = conditions;
	}

	public String getDoOnConditins() {
		return doOnConditins;
	}

	public void setDoOnConditins(String doOnConditins) {
		this.doOnConditins = doOnConditins;
	}

	public String getDontOnConditions() {
		return dontOnConditions;
	}

	public void setDontOnConditions(String dontOnConditions) {
		this.dontOnConditions = dontOnConditions;
	}

	@Override
	public String toString() {
		return "GeneticsSleepSummaryPojo [reportExistance=" + reportExistance + ", clientBarcodeNo=" + clientBarcodeNo
				+ ", clientBeneficaryId=" + clientBeneficaryId + ", clientName=" + clientName + ", clientAge="
				+ clientAge + ", clientGender=" + clientGender + ", clientCreatedBy=" + clientCreatedBy
				+ ", clientExamineBy=" + clientExamineBy + ", clientMemberId=" + clientMemberId + ", clientEhrId="
				+ clientEhrId + ", clientReportVersion=" + clientReportVersion + ", clientReportPath="
				+ clientReportPath + ", clientEmailId=" + clientEmailId + ", clientContactNo=" + clientContactNo
				+ ", clientReportType=" + clientReportType + ", conditions=" + conditions + ", doOnConditins="
				+ doOnConditins + ", dontOnConditions=" + dontOnConditions + ", chronotype=" + chronotype
				+ ", lifeStyleRecommendations=" + lifeStyleRecommendations + ", sleepRecommendations="
				+ sleepRecommendations + ", dietRecommendations=" + dietRecommendations + ", generalRecommendations="
				+ generalRecommendations + "]";
	}

}
