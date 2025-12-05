package com.indus.source.dao;
import java.util.List;
import java.util.Map;
import com.google.gson.JsonObject;
import com.indus.source.model.IHPMemberAppt;
import com.indus.source.model.IHPTranProduct;
public interface MIDCreationDAO
{
    public List<IHPMemberAppt> getBeneficiaryDetailsByTrackId(String Id);

	public String getTrackid(int recordid);

	public Map checkMidexists(String trackid);

	public List<IHPTranProduct> getProductsInTransaction(String trackid);

	public JsonObject getBeneficiary(String trackid);

	public void setBeneficiary(IHPMemberAppt addapptdetails);	

	public List getAppointmentDetails(String trackId);

	public void saveMemberIdForTransaction(String trackId, int newMemberId);

	public List<IHPMemberAppt> getCorpoBeneficiaryDetailsByTrackId(String id);	
}