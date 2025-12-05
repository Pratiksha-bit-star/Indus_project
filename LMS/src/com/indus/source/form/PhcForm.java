package com.indus.source.form;

import java.util.Date;

public class PhcForm {
	
	private int record_id;
	private int presentations; 
	private int clinicalcamps;  
	private int seminars; 
	private int naturalmarket;
	private int seminarattendee;  
	private int coldcall;
	private int coveringphc;
	private int traineeattendance; 
	private int starperformer;
	private Date current_date;
	private boolean enable = true;
	private String username;
	
	public int getRecord_id() {
		return record_id;
	}
	public void setRecord_id(int record_id) {
		this.record_id = record_id;
	}
	public int getPresentations() {
		return presentations;
	}
	public void setPresentations(int presentations) {
		this.presentations = presentations;
	}
	public int getClinicalcamps() {
		return clinicalcamps;
	}
	public void setClinicalcamps(int clinicalcamps) {
		this.clinicalcamps = clinicalcamps;
	}
	public int getSeminars() {
		return seminars;
	}
	public void setSeminars(int seminars) {
		this.seminars = seminars;
	}
	public int getNaturalmarket() {
		return naturalmarket;
	}
	public void setNaturalmarket(int naturalmarket) {
		this.naturalmarket = naturalmarket;
	}
	
	public int getColdcall() {
		return coldcall;
	}
	public void setColdcall(int coldcall) {
		this.coldcall = coldcall;
	}
	public int getCoveringphc() {
		return coveringphc;
	}
	public void setCoveringphc(int coveringphc) {
		this.coveringphc = coveringphc;
	}
	public int getTraineeattendance() {
		return traineeattendance;
	}
	public void setTraineeattendance(int traineeattendance) {
		this.traineeattendance = traineeattendance;
	}
	public int getStarperformer() {
		return starperformer;
	}
	public void setStarperformer(int starperformer) {
		this.starperformer = starperformer;
	}
	public Date getCurrent_date() {
		return current_date;
	}
	public void setCurrent_date(Date current_date) {
		this.current_date = current_date;
	}
	public boolean isEnable() {
		return enable;
	}
	public void setEnable(boolean enable) {
		this.enable = enable;
	}
	public int getSeminarattendee() {
		return seminarattendee;
	}
	public void setSeminarattendee(int seminarattendee) {
		this.seminarattendee = seminarattendee;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	@Override
	public String toString() {
		return "PhcForm [record_id=" + record_id + ", presentations="
				+ presentations + ", clinicalcamps=" + clinicalcamps
				+ ", seminars=" + seminars + ", naturalmarket=" + naturalmarket
				+ ", seminarattendee=" + seminarattendee + ", coldcall="
				+ coldcall + ", coveringphc=" + coveringphc
				+ ", traineeattendance=" + traineeattendance
				+ ", starperformer=" + starperformer + ", current_date="
				+ current_date + ", enable=" + enable + ", username="
				+ username + "]";
	}
	

}
