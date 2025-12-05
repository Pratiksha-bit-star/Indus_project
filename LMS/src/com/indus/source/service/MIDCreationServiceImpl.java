package com.indus.source.service;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.indus.constant.UtilityClass;
import com.indus.source.beans.Centre;
import com.indus.source.dao.MIDCreationDAO;
import com.indus.source.model.IHPMemberAppt;
import com.indus.source.model.IHPTranProduct;
import com.indus.source.utils.MmidUrlConnection;


@Service
public class MIDCreationServiceImpl implements MIDCreationService
{
    static final Logger logger = Logger.getLogger(MIDCreationServiceImpl.class);  
   
    @Autowired
	private MIDCreationDAO midDAO;

    @Override
    public String getBeneficiaryDetailsByTrackId(String Id)
    { 
       String returnVal = UtilityClass.convertorJson("");
       List<IHPMemberAppt> memberAppt = midDAO.getBeneficiaryDetailsByTrackId(Id);
       if(memberAppt != null )
       {
         returnVal = UtilityClass.convertToJsonSerializeNulls(memberAppt);
       }
       return returnVal;
    }

	@Override
	public String getTrackID(int recordid) {
		return midDAO.getTrackid(recordid);
	}



	@Override
	public Map checkMidexists(String trackid) {
		return midDAO.checkMidexists(trackid);
	}



	@Override
	public List<IHPTranProduct> getProductsInTransaction(String trackid) {
		return midDAO.getProductsInTransaction(trackid);
	}

	@Override
	public JsonObject getBeneficiary(String trackid) {
		return midDAO.getBeneficiary(trackid);
	}

	@Override
	public void setAppointmentDetails(IHPMemberAppt addapptdetails) {
		
		midDAO.setBeneficiary(addapptdetails);
	}


	@Override
	public List getAppointmentDetails(String trackId) {
		
		return midDAO.getAppointmentDetails(trackId);
		
	}

	public Map<String, Object> processApptDetails(IHPMemberAppt addapptdetails)
	{	  
		logger.info("handleRequest SetAppointmentDetails : ");
		Map<String, Object> returnValues = new HashMap<String, Object>();
		
		String errorMsg = "Request processing stopped.\nReason : ";
		
	   /* Get city code using city name, required to generate member id */
      logger.info(" City name : " + addapptdetails.getCityname());
      int cityCode = MmidUrlConnection.getCity(addapptdetails.getCityname());
      logger.info("City code " + cityCode);
      if(cityCode == 0)
      {
    	 returnValues.put("success", false);
         returnValues.put("errorMsg", errorMsg + " For this moment we could not generate Appointment for "+ addapptdetails.getCityname());
         return returnValues;
      }
     
      /**/
      
      /* Get scheme details required to generate member id */
      logger.info("Track id:  " + addapptdetails.getTrackid());
      String trackid = addapptdetails.getTrackid();
      List<IHPTranProduct> productList = getProductsInTransaction(trackid);
      IHPTranProduct productInTransaction = productList.get(0);
      String schemeId = Integer.toString(productInTransaction.getScheme_id());
      String schemeSrNo = Integer.toString(productInTransaction.getScheme_sr_no());
      logger.info("schid : = " + schemeId + " schSrNo : " + schemeSrNo);
      /**/
      
      /* Generate Member ID using above city code and scheme details if not already present */
      Integer existingMemberId = addapptdetails.getMember_id();
      if(existingMemberId == null || existingMemberId == 0)
      {
         int newMemberId = MmidUrlConnection.generateMemberId(trackid, String.valueOf(cityCode),
               schemeId, schemeSrNo);
         logger.info("newly generated mid : = " + newMemberId); 
         addapptdetails.setMember_id(newMemberId); 
         saveMemberIdForTransaction(trackid, newMemberId);
      }
      else
      {
    	 returnValues.put("success", false);
         returnValues.put("errorMsg", errorMsg + "For this moment we could not generate Member ID");
         return returnValues;
      }
      /**/

		/* calculate age */
		logger.info("date Birth :"+ addapptdetails.getDateOfBirth());
		int age = UtilityClass.calculateAge(addapptdetails.getDateOfBirth());
	   addapptdetails.setAge(age);
		/**/
		
		/* Format DOB as required by appointment details service*/
		SimpleDateFormat dobfsc = new SimpleDateFormat("dd-MMM-yyyy");
		String dob = dobfsc.format(addapptdetails.getDateOfBirth());
		/**/
		
		/* Generate appointment */
		int apptno = MmidUrlConnection.getAppointmentDetail(
					addapptdetails.getCentre_code(),
					addapptdetails.getProduct_code(), dobfsc.format(addapptdetails.getAppt_date()),
					addapptdetails.getMember_id(), addapptdetails.getBeneficiary_name(), age,
					addapptdetails.getGender(), dob,
					addapptdetails.getBen_contact_no(),
					addapptdetails.getBen_email());
		logger.info("apt number " + apptno);
		if(apptno == 0)
		{
		   returnValues.put("success", false);
		   returnValues.put("errorMsg", errorMsg + "For this moment we could not generate Appointment no.");
		   return returnValues;
		}
		addapptdetails.setAppt_number(apptno);
		/**/

		/*Save appointment details in DB*/
		setAppointmentDetails(addapptdetails);
		/**/

		returnValues.put("success", true);
		returnValues.put("benf",getAppointmentDetails(trackid));
		//call mail template with mail type 
		Boolean appointmentmailsent=UtilityClass.callToSendEmail("AppointmentConfirmation",trackid,addapptdetails.getBen_email(),null,null,null);		
		if(appointmentmailsent)
		{
		   logger.info("Appointment Mail sent successfully to the User " +trackid);
		  
		}
		else
		{
		   returnValues.put("mailStatus", false);
		   returnValues.put("errorMsg", "Appointment Mail is not sent to User because of some server issue.");
		}		
		//Mail is Sent
		
		return returnValues;
		
	}
	public void saveMemberIdForTransaction(String trackId, int newMemberId)
	{
	   midDAO.saveMemberIdForTransaction(trackId, newMemberId);
	}
	

	/* Check if Transaction is valid for generating Member ID
	 * Perform following validations
	 * 1) Check if Member ID and beneficiary details already exist for the transaction, if yes, return details.
	 * 2) Verify that the Transaction contains a product.  
	 * 3) Verify that the transaction does not contain multiple products.
	 * 4) Check if product contains scheme details.
	 * 5) Find Indusites product code.
	 * 6) Check center availability for this product.
	 * */
	
	@Override
	public Map<String, Object> validateTransaction(int recordid) throws Exception 
   {
		logger.info("Inside validateTransaction for record ID : "+ recordid);	
		Map<String, Object> returnValues = new HashMap<String, Object>();
		String errorMsg = "Request could not be processed.\nReason : "; 
		
		/* Get list of products against transaction */
		String trackid = midDAO.getTrackid(recordid);
		
	    /* 1) Check if Member ID and beneficiary details already exist for the transaction, if yes, return details. */
      @SuppressWarnings("unchecked")
      Map<String, Object> mmid = midDAO.checkMidexists(trackid);
      if (((mmid.get("mmid") != null && !((Integer) mmid.get("mmid") == 0)) ||
           (mmid.get("appt_member_id") != null && !((Integer) mmid.get("appt_member_id") == 0)))
          && (mmid.get("apptnumber") != null && !(((Integer) mmid.get("apptnumber")) == 0))) 
      {
    	  returnValues.put("benf", getAppointmentDetails(trackid));
          returnValues.put("showBenf", true);  
          return returnValues;
      }
		
		/* 2) Verify that the Transaction contains a product */
      List<IHPTranProduct> productList = getProductsInTransaction(trackid);
		if(productList == null || productList.size() == 0)
      {
          returnValues.put("success", false);
          returnValues.put("errormsg", errorMsg + "No products found for this Transaction");
          return returnValues;
      }

		/* 3) Verify that the transaction does not contain multiple products. */
		if(productList != null && productList.size() > 1)
		{
		   returnValues.put("success", false);
		   returnValues.put("errormsg", errorMsg + "Transaction contains multiple products");
		   return returnValues;
		}
		 
		/* Transaction contains single product, proceed with other validations */
		/* 4) Check if product contains scheme details */
		IHPTranProduct productInTransaction = productList.get(0);
		int schemeId = productInTransaction.getScheme_id();
		int schemeSrNo = productInTransaction.getScheme_sr_no();
		if( schemeId == 0 || schemeSrNo == 0 )
		{
		   returnValues.put("success", false);
		   returnValues.put("errormsg", errorMsg + "Scheme ID not mapped for the product");
		   return returnValues;
		}
		      
      /* 5) Find Indusites product code */
      int indusSitesProductCode = MmidUrlConnection.getProductInfo(String.valueOf(schemeId), String.valueOf(schemeSrNo));
      if(indusSitesProductCode == 0)
      {
         returnValues.put("success", false);
         returnValues.put("errormsg", errorMsg + "Indusites product code could not be fetched");
         return returnValues;
      }
      
      /* 6) Check center availability for this product */
      Map<String, Centre[]> centres = MmidUrlConnection.centerAvailblity(indusSitesProductCode);

      if(centres == null || centres.size() <= 0)
      {
         returnValues.put("success", false);
         returnValues.put("errormsg", errorMsg + "No centers currently available for the product.");
         return returnValues;
      }
      
      JsonObject benf = midDAO.getBeneficiary(trackid);
      logger.info("centers Set : " + new Gson().toJson(centres));
   
      returnValues.put("mmid", mmid.get("mmid"));
      returnValues.put("apptnumber", mmid.get("apptnumber"));
      returnValues.put("productnametesthdfc",   mmid.get("productnametesthdfc"));
      returnValues.put("procodeindus", indusSitesProductCode);
      returnValues.put("centres", centres);
      returnValues.put("benf", benf);
      returnValues.put("trackid", trackid);
      returnValues.put("schemeId", schemeId);
      returnValues.put("schemeSrNo", schemeSrNo);
      
      return returnValues;
		
		
	}

	@Override
	public String getCorpoBeneficiaryDetailsByTrackId(String Id) {
		String returnVal = UtilityClass.convertorJson("");
	       List<IHPMemberAppt> memberAppt = midDAO.getCorpoBeneficiaryDetailsByTrackId(Id);
	       if(memberAppt != null )
	       {
	         returnVal = UtilityClass.convertToJsonSerializeNulls(memberAppt);
	       }
	       return returnVal;
	}

}