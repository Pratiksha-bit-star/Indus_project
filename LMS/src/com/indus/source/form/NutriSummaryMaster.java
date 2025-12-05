package com.indus.source.form;

public class NutriSummaryMaster {

    private int record_id;
    private String benefits_with_exe;
    private String powervsendurance;
	private String section;
    private String shorthand;
    private String category;
    private String benefits_with_exercise;
    private String power_vs_endurance;
    private String fitness_risk;
    private String possible_outcome;
    private String risk_category;
    private String traits;
  
    
	public NutriSummaryMaster(String possible_outcome) {

		
		this.possible_outcome = possible_outcome;
		//this .category=category;
		
	}
	public String getPossible_outcome() {
		return possible_outcome;
	}
	public void setPossible_outcome(String possible_outcome) {
		this.possible_outcome = possible_outcome;
	}
	public String getRisk_category() {
		return risk_category;
	}
	public void setRisk_category(String risk_category) {
		this.risk_category = risk_category;
	}
	public String getTraits() {
		return traits;
	}
	public void setTraits(String traits) {
		this.traits = traits;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	private String outcome;
    private String yourresult;
    private String combination_code;
    private String combination_details;
    private String bmi_normal;
    private String bmi_overweight;
    private String bmi_underweight;
    private String minor_above_fifteen;
    private String minor_below_fifteen;
    private String bmi_obese;
    private String phenotype;
	public int getRecord_id() {
		return record_id;
	}
	public void setRecord_id(int record_id) {
		this.record_id = record_id;
	}
	public String getSection() {
		return section;
	}
	public void setSection(String section) {
		this.section = section;
	}
	public String getShorthand() {
		return shorthand;
	}
	public void setShorthand(String shorthand) {
		this.shorthand = shorthand;
	}
	public String getOutcome() {
		return outcome;
	}
	public void setOutcome(String outcome) {
		this.outcome = outcome;
	}
	public String getYourresult() {
		return yourresult;
	}
	public void setYourresult(String yourresult) {
		this.yourresult = yourresult;
	}
	public String getCombination_code() {
		return combination_code;
	}
	public void setCombination_code(String combination_code) {
		this.combination_code = combination_code;
	}
	public String getCombination_details() {
		return combination_details;
	}
	public void setCombination_details(String combination_details) {
		this.combination_details = combination_details;
	}
	public String getBmi_normal() {
		return bmi_normal;
	}
	public void setBmi_normal(String bmi_normal) {
		this.bmi_normal = bmi_normal;
	}
	public String getBmi_overweight() {
		return bmi_overweight;
	}
	public void setBmi_overweight(String bmi_overweight) {
		this.bmi_overweight = bmi_overweight;
	}
	public String getBmi_underweight() {
		return bmi_underweight;
	}
	public void setBmi_underweight(String bmi_underweight) {
		this.bmi_underweight = bmi_underweight;
	}
	public String getMinor_above_fifteen() {
		return minor_above_fifteen;
	}
	public void setMinor_above_fifteen(String minor_above_fifteen) {
		this.minor_above_fifteen = minor_above_fifteen;
	}
	public String getMinor_below_fifteen() {
		return minor_below_fifteen;
	}
	public void setMinor_below_fifteen(String minor_below_fifteen) {
		this.minor_below_fifteen = minor_below_fifteen;
	}
	public String getBmi_obese() {
		return bmi_obese;
	}
	public void setBmi_obese(String bmi_obese) {
		this.bmi_obese = bmi_obese;
	}
	public String getPhenotype() {
		return phenotype;
	}
	public void setPhenotype(String phenotype) {
		this.phenotype = phenotype;
	}
	public String getPowervsendurance() {
		return powervsendurance;
	}
	public void setPowervsendurance(String powervsendurance) {
		this.powervsendurance = powervsendurance;
	}
	public String getBenefits_with_exe() {
		return benefits_with_exe;
	}
	public void setBenefits_with_exe(String benefits_with_exe) {
		this.benefits_with_exe = benefits_with_exe;
	}
	public String getBenefits_with_exercise() {
		return benefits_with_exercise;
	}
	public void setBenefits_with_exercise(String benefits_with_exercise) {
		this.benefits_with_exercise = benefits_with_exercise;
	}
	public String getPower_vs_endurance() {
		return power_vs_endurance;
	}
	public void setPower_vs_endurance(String power_vs_endurance) {
		this.power_vs_endurance = power_vs_endurance;
	}
	public String getFitness_risk() {
		return fitness_risk;
	}
	public void setFitness_risk(String fitness_risk) {
		this.fitness_risk = fitness_risk;
	}
    
}
