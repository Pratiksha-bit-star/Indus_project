package com.indus.source.process;

import java.sql.Timestamp;

public class Leadprocess {
	
	private int record_no;
	private int que_id;
	private int recordid;
	private String leadtype;
	private Timestamp proccesdate;
	private String status;
	private String orderId;
	private String memberId;
	private Timestamp modifydate;
	private String SOURCE_LANDINGPAGE;
	
	public String getSOURCE_LANDINGPAGE() {
		return SOURCE_LANDINGPAGE;
	}
	public void setSOURCE_LANDINGPAGE(String sOURCE_LANDINGPAGE) {
		SOURCE_LANDINGPAGE = sOURCE_LANDINGPAGE;
	}
	public String getStatus()
	{
		return status;
	}
	public void setStatus(String status)
	{
		this.status = status;
	}
	private AllLead allLead;
	
	public int getRecord_no() {
		return record_no;
	}
	public void setRecord_no(int record_no) {
		this.record_no = record_no;
	}
	public int getQue_id() {
		return que_id;
	}
	public void setQue_id(int que_id) {
		this.que_id = que_id;
	}
	public int getRecordid() {
		return recordid;
	}
	public void setRecordid(int recordid) {
		this.recordid = recordid;
	}
	public String getLeadtype() {
		return leadtype;
	}
	public void setLeadtype(String leadtype) {
		this.leadtype = leadtype;
	}
	
	public AllLead getAllLead() {
		return allLead;
	}
	public void setAllLead(AllLead allLead) {
		this.allLead = allLead;
	}
	public Timestamp getProccesdate() {
		return proccesdate;
	}
	public void setProccesdate(Timestamp proccesdate) {
		this.proccesdate = proccesdate;
	}
	public String getOrderId() {
		return orderId;
	}
	public String getMemberId() {
		return memberId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}
   @Override
   public String toString()
   {
      return "Leadprocess [record_no=" + record_no + ", que_id=" + que_id
            + ", recordid=" + recordid + ", leadtype=" + leadtype
            + ", proccesdate=" + proccesdate + ", status=" + status
            + ", orderId=" + orderId + ", memberId=" + memberId + ", allLead="
            + allLead + "]";
   }
   public Timestamp getModifydate()
   {
      return modifydate;
   }
   public void setModifydate(Timestamp modifydate)
   {
      this.modifydate = modifydate;
   }
	

}
