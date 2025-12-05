package com.indus.source.process;

import java.sql.Clob;
import java.sql.Timestamp;

public class AllLead {
	private int record_id;
    private String status;
	private String substatus;
	private String sub_status;
	private Timestamp followdate;
	private Timestamp Quote_send_date;
	private Timestamp ldate;
	private String source;
	private String clientname;
	private String contno;
	private String email;
	private String city;
	private String query;
	private String callername;
	private Timestamp assigndate;
    private String sourthrough;	 
	private String sourth;
	private Clob closerremark;
	private String openclosed;
	private String validinvalid;
	private String closure_remark = "";
	private String distruby;
	private int enable = 1;
	private String alternateno;
	private String age;
	private String gender;
	private String assignto;
	private String createdby;
	private String companyname;
    private String empno;
    private String pkg_pitched;
    private String designation;
    private Integer mo_corporate_id;
    private String coverage_location;
	private String product ;
    private String subproduct ;
    private Timestamp renewaldate;
	private Integer contract_value;
	private String enquiryStatus ;
	private String attachment;
	private String cc;
	private String sendTo;
	private String subject;
	private String body;
	private String updatedBy_list;
	private String  next_Followup_Type;
	private Integer no_of_followups;
	private String  pkg_pitched_status;
	private Integer pkg_pitched_count;
	private String empFirstName;
	private int leadpriority;
	private Integer sale_done_amount;
	private String corporate_lead_type;
	private String rateCust;
	private String  covid_19_result;
	private Integer s_100_ML;
    private Integer s_200_ML;
    private Integer s_500_ML;
    private String checkup_type;
    private String cmename;
    public String getCmename() {
		return cmename;
	}

	public void setCmename(String cmename) {
		this.cmename = cmename;
	}

	public String getCheckup_type() {
		return checkup_type;
	}

	public void setCheckup_type(String checkup_type) {
		this.checkup_type = checkup_type;
	}

	public String getOld_member_id() {
		return old_member_id;
	}

	public void setOld_member_id(String old_member_id) {
		this.old_member_id = old_member_id;
	}
	private Integer s_1_LTS;
    private Integer s_5_LTS;
    private Integer s_10_LTS;
    private Integer total_box_qty;
    private String corporate_email;
   // private String SOURCE_LANDINGPAGE;
    private String pincode;
    private String member_id;
    private String WhatsApp_No;
    private String Cust_Memeber_Id;
    private String Interested_In;
    private String Leader_Name;
    private String Country;
    private String HEALTH_CARE_TYPE; 
    private String TREATMENT_COUNTRY;
    private String COUNTRY_OF_RESIDENCE;
    private String receipt_no;
    private String old_member_id;
    private String new_member_id;
    private String package_type;
    private Integer total_price;
    private Integer additional_test_price;
    private String discounted_non_discounted;
    private String collect_by;
    private String pay_mode;
    private String bank_offer;
    private String fresh_callable;
    private String dm_regular;
    
   
   	public String getNew_member_id() {
		return new_member_id;
	}

	public void setNew_member_id(String new_member_id) {
		this.new_member_id = new_member_id;
	}

	public String getPackage_type() {
		return package_type;
	}

	public void setPackage_type(String package_type) {
		this.package_type = package_type;
	}

	public Integer getTotal_price() {
		return total_price;
	}

	public void setTotal_price(Integer total_price) {
		this.total_price = total_price;
	}

	public Integer getAdditional_test_price() {
		return additional_test_price;
	}

	public void setAdditional_test_price(Integer additional_test_price) {
		this.additional_test_price = additional_test_price;
	}

	public String getDiscounted_non_discounted() {
		return discounted_non_discounted;
	}

	public void setDiscounted_non_discounted(String discounted_non_discounted) {
		this.discounted_non_discounted = discounted_non_discounted;
	}

	public String getCollect_by() {
		return collect_by;
	}

	public void setCollect_by(String collect_by) {
		this.collect_by = collect_by;
	}

	public String getPay_mode() {
		return pay_mode;
	}

	public void setPay_mode(String pay_mode) {
		this.pay_mode = pay_mode;
	}

	public String getBank_offer() {
		return bank_offer;
	}

	public void setBank_offer(String bank_offer) {
		this.bank_offer = bank_offer;
	}

	public String getFresh_callable() {
		return fresh_callable;
	}

	public void setFresh_callable(String fresh_callable) {
		this.fresh_callable = fresh_callable;
	}

	public String getDm_regular() {
		return dm_regular;
	}

	public void setDm_regular(String dm_regular) {
		this.dm_regular = dm_regular;
	}

	public String getReceipt_no() {
   		return receipt_no;
   	}

   	public void setReceipt_no(String receipt_no) {
   		this.receipt_no = receipt_no;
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
	public String getCountry() {
		return Country;
	}
	public void setCountry(String country) {
		Country = country;
	}
	public String getLeader_Name() {
		return Leader_Name;
	}
	public void setLeader_Name(String leader_Name) {
		Leader_Name = leader_Name;
	}
	public String getInterested_In() {
		return Interested_In;
	}
	public void setInterested_In(String interested_In) {
		Interested_In = interested_In;
	}
	public String getCust_Memeber_Id() {
		return Cust_Memeber_Id;
	}
	public void setCust_Memeber_Id(String cust_Memeber_Id) {
		Cust_Memeber_Id = cust_Memeber_Id;
	}
	public String getMember_id() {
		return member_id;
	}
	public String getWhatsApp_No() {
		return WhatsApp_No;
	}
	public void setWhatsApp_No(String whatsApp_No) {
		WhatsApp_No = whatsApp_No;
	}
	public void setMember_id(String member_id) {
		this.member_id = member_id;
	}
	public String getPincode() {
		return pincode;
	}
	public void setPincode(String pincode) {
		this.pincode = pincode;
	}
	public Timestamp getQuote_send_date() {
		return Quote_send_date;
	}
	public void setQuote_send_date(Timestamp quote_send_date) {
		Quote_send_date = quote_send_date;
	}
	public Integer getTotal_box_qty() {
   		return total_box_qty;
   	}
   	public void setTotal_box_qty(Integer total_box_qty) {
   		this.total_box_qty = total_box_qty;
   	}
	public Integer getS_100_ML() {
		return s_100_ML;
	}
	public void setS_100_ML(Integer s_100_ML) {
		this.s_100_ML = s_100_ML;
	}
	public Integer getS_200_ML() {
		return s_200_ML;
	}
	public void setS_200_ML(Integer s_200_ML) {
		this.s_200_ML = s_200_ML;
	}
	public Integer getS_500_ML() {
		return s_500_ML;
	}
	public void setS_500_ML(Integer s_500_ML) {
		this.s_500_ML = s_500_ML;
	}
	public Integer getS_1_LTS() {
		return s_1_LTS;
	}
	public void setS_1_LTS(Integer s_1_LTS) {
		this.s_1_LTS = s_1_LTS;
	}
	public Integer getS_5_LTS() {
		return s_5_LTS;
	}
	public void setS_5_LTS(Integer s_5_LTS) {
		this.s_5_LTS = s_5_LTS;
	}
	public Integer getS_10_LTS() {
		return s_10_LTS;
	}
	public void setS_10_LTS(Integer s_10_LTS) {
		this.s_10_LTS = s_10_LTS;
	}
	public String getEmpFirstName() {
		return empFirstName;
	}
	public void setEmpFirstName(String empFirstName) {
		this.empFirstName = empFirstName;
	}
	public String getCc() {
		return cc;
	}
	public void setCc(String cc) {
		this.cc = cc;
	}
	public String getSendTo() {
		return sendTo;
	}
	public void setSendTo(String sendTo) {
		this.sendTo = sendTo;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getBody() {
		return body;
	}
	public void setBody(String body) {
		this.body = body;
	}
	public String getClosure_remark()
	{
		return closure_remark;
	}
	public void setClosure_remark(String closure_remark)
	{
		this.closure_remark = closure_remark;
	}
	public int getRecord_id() {
		return record_id;
	}
	public void setRemark(String remark)
	{
		this.closure_remark = remark;
	}
	public void setRecord_id(int record_id) {
		this.record_id = record_id;
	}
	
	public String getSource() {
		return source;
	}
	public void setSource(String source) {
		this.source = source;
	}
	public String getClientname() {
		return clientname;
	}
	public void setClientname(String clientname) {
		this.clientname = clientname;
	}
	public String getContno() {
		return contno;
	}
	public void setContno(String contno) {
		this.contno = contno;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getQuery() {
		return query;
	}
	public void setQuery(String query) {
		this.query = query;
	}
	public String getDistruby() {
		return distruby;
	}
	public void setDistruby(String distruby) {
		this.distruby = distruby;
	}
	public String getCallername() {
		return callername;
	}
	public void setCallername(String callername) {
		this.callername = callername;
	}
	public Timestamp getLdate() {
		return ldate;
	}
	public void setLdate(Timestamp ldate) {
		this.ldate = ldate;
	}
	public Timestamp getAssigndate() {
		return assigndate;
	}
	public void setAssigndate(Timestamp assigndate) {
		this.assigndate = assigndate;
	}
	public String getSourthrough() {
		return sourthrough;
	}
	public void setSourthrough(String sourthrough) {
		this.sourthrough = sourthrough;
	}
	public String getStatus() {
		return status;
	}
	public String getSubstatus() {
		return substatus;
	}
	public String getSourth() {
		return sourth;
	}
	public Clob getCloserremark() {
		return closerremark;
	}
	public Timestamp getFollowdate() {
		return followdate;
	}
	public String getOpenclosed() {
		return openclosed;
	}
	public String getValidinvalid() {
		return validinvalid;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public void setSubstatus(String substatus) {
		this.substatus = substatus;
	}
	public void setSourth(String sourth) {
		this.sourth = sourth;
	}
	public void setCloserremark(Clob closerremark)
	{
		this.closerremark = closerremark;
		if(closerremark != null)
		{
/*			try
			{
				//this.closure_remark = closerremark.getSubString((long)1, (int)closerremark.length());
			} catch (SQLException e)
			{
				e.printStackTrace();
			}*/
		}
	}
	public void setFollowdate(Timestamp followdate) {
		this.followdate = followdate;
	}
	public void setOpenclosed(String openclosed) {
		this.openclosed = openclosed;
	}
	public void setValidinvalid(String validinvalid) {
		this.validinvalid = validinvalid;
	}

	public int getEnable() {
		return enable;
	}

	public void setEnable(int enable) {
		this.enable = enable;
	}

	public String getAlternateno() {
		return alternateno;
	}

	public void setAlternateno(String alternateno) {
		this.alternateno = alternateno;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

   public String getAssignto()
   {
      return assignto;
   }

   public void setAssignto(String assignto)
   {
      this.assignto = assignto;
   }

   public String getCreatedby()
   {
      return createdby;
   }

   public void setCreatedby(String createdby)
   {
      this.createdby = createdby;
   }
   public String getCompanyname()
   {
      return companyname;
   }

   public void setCompanyname(String companyname)
   {
      this.companyname = companyname;
   }

   public String getEmpno()
   {
      return empno;
   }

   public void setEmpno(String empno)
   {
      this.empno = empno;
   }

   public String getPkg_pitched()
   {
      return pkg_pitched;
   }

   public void setPkg_pitched(String pkg_pitched)
   {
      this.pkg_pitched = pkg_pitched;
   }
   public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public Integer getMo_corporate_id() {
		return mo_corporate_id;
	}

	public void setMo_corporate_id(Integer mo_corporate_id) {
		this.mo_corporate_id = mo_corporate_id;
	}
	
	public String getCoverage_location() {
		return coverage_location;
	}

	public void setCoverage_location(String coverage_location) {
		this.coverage_location = coverage_location;
	}
	

	public String getProduct() {
		return product;
	}

	public void setProduct(String product) {
		this.product = product;
	}

	public String getSubproduct() {
		return subproduct;
	}

	public void setSubproduct(String subproduct) {
		this.subproduct = subproduct;
	}

	public Timestamp getRenewaldate() {
		return renewaldate;
	}

	public void setRenewaldate(Timestamp renewaldate) {
		this.renewaldate = renewaldate;
	}
		public Integer getContract_value() {
		return contract_value;
	}

	public void setContract_value(Integer contract_value) {
		this.contract_value = contract_value;
	}


	public String getEnquiryStatus() {
		return enquiryStatus;
	}

	public void setEnquiryStatus(String enquiryStatus) {
		this.enquiryStatus = enquiryStatus;
	}
	public String getAttachment() {
		return attachment;
	}

	public void setAttachment(String attachment) {
		this.attachment = attachment;
	}

	public String getUpdatedBy_list() {
		return updatedBy_list;
	}

	public void setUpdatedBy_list(String updatedBy_list) {
		this.updatedBy_list = updatedBy_list;
	}

	public String getNext_Followup_Type() {
		return next_Followup_Type;
	}
	public void setNext_Followup_Type(String next_Followup_Type) {
		this.next_Followup_Type = next_Followup_Type;
	}
	
	public Integer getNo_of_followups() {
		return no_of_followups;
	}
	public void setNo_of_followups(Integer no_of_followups) {
		this.no_of_followups = no_of_followups;
	}
	
	public String getSub_status() {
		return sub_status;
	}
	public void setSub_status(String sub_status) {
		this.sub_status = sub_status;
	}
	public String getPkg_pitched_status() {
		return pkg_pitched_status;
	}
	public void setPkg_pitched_status(String pkg_pitched_status) {
		this.pkg_pitched_status = pkg_pitched_status;
	}
	public Integer getPkg_pitched_count() {
		return pkg_pitched_count;
	}
	public void setPkg_pitched_count(Integer pkg_pitched_count) {
		this.pkg_pitched_count = pkg_pitched_count;
	}
	
	public int getLeadpriority() {
		return leadpriority;
	}
	public void setLeadpriority(int leadpriority) {
		this.leadpriority = leadpriority;
	}
	
	public Integer getSale_done_amount() {
		return sale_done_amount;
	}
	public void setSale_done_amount(Integer sale_done_amount) {
		this.sale_done_amount = sale_done_amount;
	}
	
	public String getCorporate_lead_type() {
		return corporate_lead_type;
	}
	public void setCorporate_lead_type(String corporate_lead_type) {
		this.corporate_lead_type = corporate_lead_type;
	}
	public String getRateCust() {
		return rateCust;
	}
	public void setRateCust(String rateCust) {
		this.rateCust = rateCust;
	}
	
	public String getCovid_19_result() {
		return covid_19_result;
	}
	public void setCovid_19_result(String covid_19_result) {
		this.covid_19_result = covid_19_result;
	}
	public String getCorporate_email() {
		return corporate_email;
	}
	public void setCorporate_email(String corporate_email) {
		this.corporate_email = corporate_email;
	}
	@Override
	public String toString() {
		return "AllLead [record_id=" + record_id + ", status=" + status + ", substatus=" + substatus + ", sub_status="
				+ sub_status + ", followdate=" + followdate + ", ldate=" + ldate + ", source=" + source
				+ ", clientname=" + clientname + ", contno=" + contno + ", email=" + email + ", city=" + city
				+ ", query=" + query + ", callername=" + callername + ", assigndate=" + assigndate + ", sourthrough="
				+ sourthrough + ", sourth=" + sourth + ", closerremark=" + closerremark + ", openclosed=" + openclosed
				+ ", validinvalid=" + validinvalid + ", closure_remark=" + closure_remark + ", distruby=" + distruby
				+ ", enable=" + enable + ", alternateno=" + alternateno + ", age=" + age + ", gender=" + gender
				+ ", assignto=" + assignto + ", createdby=" + createdby + ", companyname=" + companyname + ", empno="
				+ empno + ", pkg_pitched=" + pkg_pitched + ", designation=" + designation + ", mo_corporate_id="
				+ mo_corporate_id + ", coverage_location=" + coverage_location + ", product=" + product
				+ ", subproduct=" + subproduct + ", renewaldate=" + renewaldate + ", contract_value=" + contract_value
				+ ", enquiryStatus=" + enquiryStatus + ", attachment=" + attachment + ", cc=" + cc + ", sendTo="
				+ sendTo + ", subject=" + subject + ", body=" + body + ", updatedBy_list=" + updatedBy_list
				+ ", next_Followup_Type=" + next_Followup_Type + ", no_of_followups=" + no_of_followups
				+ ", pkg_pitched_status=" + pkg_pitched_status + ", pkg_pitched_count=" + pkg_pitched_count
				+ ", empFirstName=" + empFirstName + ", leadpriority=" + leadpriority + ", sale_done_amount="
				+ sale_done_amount + ", corporate_lead_type=" + corporate_lead_type + ", rateCust=" + rateCust
				+ ", covid_19_result=" + covid_19_result + ", s_100_ML=" + s_100_ML + ", s_200_ML=" + s_200_ML
				+ ", s_500_ML=" + s_500_ML + ", s_1_LTS=" + s_1_LTS + ", s_5_LTS=" + s_5_LTS + ", s_10_LTS=" + s_10_LTS
				+ ", total_box_qty=" + total_box_qty + ", corporate_email=" + corporate_email + "]";
	}
	
	
	
	

}
