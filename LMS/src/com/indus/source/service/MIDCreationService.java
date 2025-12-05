package com.indus.source.service;

import java.util.List;
import java.util.Map;

import com.google.gson.JsonObject;
import com.indus.source.model.IHPMemberAppt;
import com.indus.source.model.IHPTranProduct;


public interface MIDCreationService
{
    public String getBeneficiaryDetailsByTrackId(String Id);

	public String getTrackID(int recordid);

	public Map<String, Object> checkMidexists(String trackid);

	public List<IHPTranProduct> getProductsInTransaction(String trackid);

	public JsonObject getBeneficiary(String trackid);

	public void setAppointmentDetails(IHPMemberAppt addapptdetails);
	
	public Map<String, Object> validateTransaction(int recordid) throws Exception;
	
	public List getAppointmentDetails(String trackId);
	
	public Map<String, Object> processApptDetails(IHPMemberAppt addapptdetails);
		
	public void saveMemberIdForTransaction(String trackId, int newMemberId);

	public String getCorpoBeneficiaryDetailsByTrackId(String id);  
}