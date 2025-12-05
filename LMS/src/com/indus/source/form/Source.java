package com.indus.source.form;

import java.util.Date;

import com.itextpdf.text.log.SysoCounter;

public class Source {

	private int RECORDID;
	private Date REQUESTDATETIME;
	private String CITY;
	private String inquiryType;
	private String CONTACT_NO;
	private String QUERY;
	private String EMAIL_ID;
	private String FULL_NAME;
	private String SOURCE_LANDINGPAGE;
	private String REFERER;
	private boolean enabled;
	private String companyname;
	private String no_emp;
	private String source;
	private String sourceThrough;
	private String createdBy;
	private String processingID;
	private String age;
	private String gender;
	private String utm_source;
	private String utm_medium;
	private String utm_campaign;
	private String utm_term;
	private String utm_group;
	private String utm_device;
	private String otp;
	private String otpv;
	private String designation;
	private int PagePriority;
	private String ip;
	private String countryCode;
	private String height;
	private String weight;
	private String bmi;
	private String checkupCity;
	private String drinking;
	private String exercise;
	private String smoking;
	private String corporate_email;
	private String covid_19_result;
	private String PINCODE;
	private String SLOT;
	private String BOOKING_DATE;
	private String ADDRESS;
	private String Member_Id;
	private String Cust_Member_Id;
	private String HEALTH_CARE_TYPE;
	private String TREATMENT_COUNTRY;
	private String COUNTRY_OF_RESIDENCE;
	private String PAYMENT_TYPE;
	private String MEMBER_ID;
	private String SENT_CONTACT_REQ;

	public String getPAYMENT_TYPE() {
		return PAYMENT_TYPE;
	}

	public void setPAYMENT_TYPE(String pAYMENT_TYPE) {
		PAYMENT_TYPE = pAYMENT_TYPE;
	}

	public String getCOUNTRY_OF_RESIDENCE() {
		return COUNTRY_OF_RESIDENCE;
	}

	public void setCOUNTRY_OF_RESIDENCE(String cOUNTRY_OF_RESIDENCE) {
		COUNTRY_OF_RESIDENCE = cOUNTRY_OF_RESIDENCE;
	}

	public String getTREATMENT_COUNTRY() {
		return TREATMENT_COUNTRY;
	}

	public void setTREATMENT_COUNTRY(String tREATMENT_COUNTRY) {
		TREATMENT_COUNTRY = tREATMENT_COUNTRY;
	}

	public String getHEALTH_CARE_TYPE() {
		return HEALTH_CARE_TYPE;
	}

	public void setHEALTH_CARE_TYPE(String hEALTH_CARE_TYPE) {
		HEALTH_CARE_TYPE = hEALTH_CARE_TYPE;
	}

	public String getCust_Member_Id() {
		return Cust_Member_Id;
	}

	public void setCust_Member_Id(String cust_Member_Id) {
		Cust_Member_Id = cust_Member_Id;
	}

	public String getMember_Id() {
		return Member_Id;
	}

	public void setMember_Id(String member_Id) {
		Member_Id = member_Id;
	}

	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}

	public int getRECORDID() {
		return RECORDID;
	}

	public void setRECORDID(int rECORDID) {
		RECORDID = rECORDID;
	}

	public String getCITY() {
		return CITY;
	}

	public void setCITY(String cITY) {
		if (cITY == null) {
			cITY = "NA";
		}
		CITY = cITY;
	}

	public String getCONTACT_NO() {
		return CONTACT_NO;
	}

	public String getSENT_CONTACT_REQ() {
		return SENT_CONTACT_REQ;
	}

	public void setSENT_CONTACT_REQ(String sENT_CONTACT_REQ) {
		SENT_CONTACT_REQ = sENT_CONTACT_REQ;
	}

	public void setCONTACT_NO(String cONTACT_NO) {
		CONTACT_NO = cONTACT_NO;
	}

	public String getQUERY() {
		return QUERY;
	}

	public void setQUERY(String qUERY) {
		if (qUERY == null) {
			qUERY = "NA";
		}
		QUERY = qUERY;
	}

	public String getEMAIL_ID() {
		return EMAIL_ID;
	}

	public void setEMAIL_ID(String eMAIL_ID) {
		EMAIL_ID = eMAIL_ID;
	}

	public String getFULL_NAME() {
		return FULL_NAME;
	}

	public void setFULL_NAME(String fULL_NAME) {
		FULL_NAME = fULL_NAME;
	}

	public String getSOURCE_LANDINGPAGE() {
		return SOURCE_LANDINGPAGE;
	}

	public void setSOURCE_LANDINGPAGE(String sOURCE_LANDINGPAGE) {
		SOURCE_LANDINGPAGE = sOURCE_LANDINGPAGE;
	}

	public String getREFERER() {
		return REFERER;
	}

	public void setREFERER(String rEFERER) {

		if (rEFERER == null) {
			rEFERER = "NA";
		}

		REFERER = rEFERER;
	}

	public Date getREQUESTDATETIME() {
		return REQUESTDATETIME;
	}

	public void setREQUESTDATETIME(Date rEQUESTDATETIME) {
		REQUESTDATETIME = rEQUESTDATETIME;
	}

	public String getInquiryType() {
		return inquiryType;
	}

	public void setInquiryType(String inquiryType) {
		this.inquiryType = inquiryType;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getSourceThrough() {
		return sourceThrough;
	}

	public void setSourceThrough(String sourceThrough) {
		this.sourceThrough = sourceThrough;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getProcessingID() {
		return processingID;
	}

	public void setProcessingID(String processingID) {
		this.processingID = processingID;
	}

	public String getAge() {
		return age;
	}

	public String getGender() {
		return gender;
	}

	public void setAge(String age) {
		this.age = age;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getUtm_source() {
		return utm_source;
	}

	public void setUtm_source(String utm_source) {
		this.utm_source = utm_source;
	}

	public String getUtm_medium() {
		return utm_medium;
	}

	public void setUtm_medium(String utm_medium) {
		this.utm_medium = utm_medium;
	}

	public String getUtm_campaign() {
		return utm_campaign;
	}

	public void setUtm_campaign(String utm_campaign) {
		this.utm_campaign = utm_campaign;
	}

	public String getUtm_term() {
		return utm_term;
	}

	public void setUtm_term(String utm_term) {
		this.utm_term = utm_term;
	}

	public String getUtm_group() {
		return utm_group;
	}

	public void setUtm_group(String utm_group) {
		this.utm_group = utm_group;
	}

	public String getUtm_device() {
		return utm_device;
	}

	public void setUtm_device(String utm_device) {
		this.utm_device = utm_device;
	}

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		System.out.println();

		try {
			if (otp.equalsIgnoreCase("Yes") || otp.equalsIgnoreCase("Verified")) {
				this.otp = "Verified";
			}
		} catch (NullPointerException e) {
			this.otp = "NA";
		}
	}

	public String getOtpv() {
		return otpv;
	}

	public void setOtpv(String otpv) {
		this.otpv = otpv;
	}

	public String getCompanyname() {
		return companyname;
	}

	public void setCompanyname(String companyname) {
		this.companyname = companyname;
	}

	public String getNo_emp() {
		return no_emp;
	}

	public void setNo_emp(String no_emp) {
		this.no_emp = no_emp;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public int getPagePriority() {
		return PagePriority;
	}

	public void setPagePriority(int pagePriority) {
		PagePriority = pagePriority;
	}

	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}

	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public String getHeight() {
		return height;
	}

	public void setHeight(String height) {
		this.height = height;
	}

	public String getWeight() {
		return weight;
	}

	public void setWeight(String weight) {
		this.weight = weight;
	}

	public String getBmi() {
		return bmi;
	}

	public void setBmi(String bmi) {
		this.bmi = bmi;
	}

	public String getCheckupCity() {
		return checkupCity;
	}

	public void setCheckupCity(String checkupCity) {
		this.checkupCity = checkupCity;
	}

	public String getDrinking() {
		return drinking;
	}

	public void setDrinking(String drinking) {
		this.drinking = drinking;
	}

	public String getExercise() {
		return exercise;
	}

	public void setExercise(String exercise) {
		this.exercise = exercise;
	}

	public String getSmoking() {
		return smoking;
	}

	public void setSmoking(String smoking) {
		this.smoking = smoking;
	}

	public String getCorporate_email() {
		return corporate_email;
	}

	public void setCorporate_email(String corporate_email) {
		this.corporate_email = corporate_email;
	}

	public String getCovid_19_result() {
		return covid_19_result;
	}

	public void setCovid_19_result(String covid_19_result) {
		this.covid_19_result = covid_19_result;
	}

	public String getPINCODE() {
		return PINCODE;
	}

	public void setPINCODE(String pINCODE) {
		PINCODE = pINCODE;
	}

	public String getSLOT() {
		return SLOT;
	}

	public void setSLOT(String sLOT) {
		SLOT = sLOT;
	}

	public String getBOOKING_DATE() {
		return BOOKING_DATE;
	}

	public void setBOOKING_DATE(String bOOKING_DATE) {
		BOOKING_DATE = bOOKING_DATE;
	}
	
	public String getADDRESS() {
		return ADDRESS;
	}

	public void setADDRESS(String aDDRESS) {
		ADDRESS = aDDRESS;
	}
	

	public String getMEMBER_ID() {
		return MEMBER_ID;
	}

	public void setMEMBER_ID(String mEMBER_ID) {
		MEMBER_ID = mEMBER_ID;
	}

	@Override
	public String toString() {
		return "Source [RECORDID=" + RECORDID + ", REQUESTDATETIME=" + REQUESTDATETIME + ", CITY=" + CITY
				+ ", inquiryType=" + inquiryType + ", CONTACT_NO=" + CONTACT_NO + ", QUERY=" + QUERY + ", EMAIL_ID="
				+ EMAIL_ID + ", FULL_NAME=" + FULL_NAME + ", SOURCE_LANDINGPAGE=" + SOURCE_LANDINGPAGE + ", REFERER="
				+ REFERER + ", enabled=" + enabled + ", companyname=" + companyname + ", no_emp=" + no_emp + ", source="
				+ source + ", sourceThrough=" + sourceThrough + ", createdBy=" + createdBy + ", processingID="
				+ processingID + ", age=" + age + ", gender=" + gender + ", utm_source=" + utm_source + ", utm_medium="
				+ utm_medium + ", utm_campaign=" + utm_campaign + ", utm_term=" + utm_term + ", utm_group=" + utm_group
				+ ", utm_device=" + utm_device + ", otp=" + otp + ", otpv=" + otpv + ", designation=" + designation
				+ ", PagePriority=" + PagePriority + ", ip=" + ip + ", countryCode=" + countryCode + ", height="
				+ height + ", weight=" + weight + ", bmi=" + bmi + ", checkupCity=" + checkupCity + ", drinking="
				+ drinking + ", exercise=" + exercise + ", smoking=" + smoking + ", corporate_email=" + corporate_email
				+ ", covid_19_result=" + covid_19_result + ", PINCODE=" + PINCODE + ", SLOT=" + SLOT + ", BOOKING_DATE="
				+ BOOKING_DATE + ", ADDRESS=" + ADDRESS + "]";
	}

}