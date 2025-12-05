package com.indus.source.form;
import java.util.Date;
public class GeneNutriCurationcDataPojo {
	private int record_id;
	private String phenotype;
	private String genotype;
	private String gene;
	private String rsid;
	public String getRsid() {
		return rsid;
	}
	public void setRsid(String rsid) {
		this.rsid = rsid;
	}
	public int getRecord_id() {
		return record_id;
	}
	public void setRecord_id(int record_id) {
		this.record_id = record_id;
	}
	public String getPhenotype() {
		return phenotype;
	}
	public void setPhenotype(String phenotype) {
		this.phenotype = phenotype;
	}
	public String getGenotype() {
		return genotype;
	}
	public void setGenotype(String genotype) {
		this.genotype = genotype;
	}
	public String getGene() {
		return gene;
	}
	public void setGene(String gene) {
		this.gene = gene;
	}
	public String getOutcome() {
		return outcome;
	}
	public void setOutcome(String outcome) {
		this.outcome = outcome;
	}
	public String getYour_results() {
		return your_results;
	}
	public void setYour_results(String your_results) {
		this.your_results = your_results;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getInference() {
		return inference;
	}
	public void setInference(String inference) {
		this.inference = inference;
	}
	public String getReference() {
		return reference;
	}
	public void setReference(String reference) {
		this.reference = reference;
	}
	
	public String getJournal() {
		return journal;
	}
	public void setJournal(String journal) {
		this.journal = journal;
	}
	public String getComments() {
		return comments;
	}
	public void setComments(String comments) {
		this.comments = comments;
	}
	public String getCurated_by() {
		return curated_by;
	}
	public void setCurated_by(String curated_by) {
		this.curated_by = curated_by;
	}
	
	public Date getCurrent_date() {
		return current_date;
	}
	public void setCurrent_date(Date current_date) {
		this.current_date = current_date;
	}
	public String getQc_one() {
		return qc_one;
	}
	public void setQc_one(String qc_one) {
		this.qc_one = qc_one;
	}
	public String getComent_one() {
		return coment_one;
	}
	public void setComent_one(String coment_one) {
		this.coment_one = coment_one;
	}
	public String getApproved_by() {
		return approved_by;
	}
	public void setApproved_by(String approved_by) {
		this.approved_by = approved_by;
	}
	public Date getApproved_date() {
		return approved_date;
	}
	public void setApproved_date(Date approved_date) {
		this.approved_date = approved_date;
	}
	public String getQc_two() {
		return qc_two;
	}
	public void setQc_two(String qc_two) {
		this.qc_two = qc_two;
	}
	public String getComent_two() {
		return coment_two;
	}
	public void setComent_two(String coment_two) {
		this.coment_two = coment_two;
	}
	private String outcome;
	private String your_results;
	private String category;
	private String inference;
	private String reference;
	private String journal;
	private String comments;
	private String curated_by;
	private Date current_date;
	private String qc_one;
	private String coment_one;
	private String approved_by;
	private Date approved_date;
	private String qc_two;
	private String coment_two;
}