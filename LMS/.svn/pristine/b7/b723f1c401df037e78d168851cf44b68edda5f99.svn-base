package com.indus.source.dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.hibernate.Criteria;
import org.hibernate.Hibernate;
import org.hibernate.Query;
import org.hibernate.ScrollableResults;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.google.gson.JsonObject;
import com.indus.source.form.Test_hdfc;
import com.indus.source.form.Test_hdfc_corporate;
import com.indus.source.model.IHPMemberAppt;
import com.indus.source.model.IHPTranProduct;

@Repository
public class MIDCreationDAOImpl implements MIDCreationDAO
{
	  
   @Autowired
   private SessionFactory sessionFactory;
   static final Logger logger = Logger.getLogger(MIDCreationDAOImpl.class);
    
   public List<IHPMemberAppt> getBeneficiaryDetailsByTrackId(String Id)
   {
      List<IHPMemberAppt> returnObject = null;

      if(Id != null && !Id.trim().isEmpty())
      {
         Session session = sessionFactory.openSession();
         Transaction tx = session.beginTransaction();
         
         Test_hdfc testHdfc = (Test_hdfc)session.load(Test_hdfc.class, Integer.parseInt(Id));

         if(testHdfc != null)
         {
            String trackId = testHdfc.getTrackid();
            if(trackId != null && !trackId.trim().isEmpty())
            {
               Criteria cr = session.createCriteria(IHPMemberAppt.class);
               cr.add(Restrictions.eq("trackid", trackId));
               returnObject = cr.list();
            }
         }    
         tx.commit();
         session.close();
      }
      return returnObject;
   }   
   
   
	   
    @Override
	public String getTrackid(int recordid) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query ltquer = session.createQuery("select leadprocess.orderId from Leadprocess as leadprocess where leadprocess.AllLead.record_id = :record_id");

		ltquer.setParameter("record_id", recordid);

		ScrollableResults result = ltquer.scroll();
		String liform = null;
		if (result.first()) {
			liform = (String) result.get(0);
		}

		session.flush();
		tx.commit();
		session.close();
		
		return liform;
	}

	@Override
	public Map<String, Object> checkMidexists(String trackid) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query ltquer = session.createSQLQuery("select th.MEMBER_ID as member_id, appt.MEMBER_ID as appt_member_id, th.UDF5 as product,"
								+ "appt.APPT_NUMBER as appt_no from test_hdfc th left join IHP_MEMBER_APPOINTMENTS appt "
								+ "on th.trackid = appt.trackid where th.trackid = '"
								+ trackid + "'")
				.addScalar("member_id", Hibernate.INTEGER)
				.addScalar("appt_member_id", Hibernate.INTEGER)
				.addScalar("product", Hibernate.STRING)
				.addScalar("appt_no", Hibernate.INTEGER);
		

		Integer mmid = 0;
		Integer appt_member_id = 0;
		String product = null;
		Integer apptnumber = 0;

		Map<String , Object> maptrack = new HashMap<String , Object>();

		ScrollableResults result = ltquer.scroll();
		if (result.first()) {
			Object[] fields = result.get();
			mmid = (Integer) fields[0] != null ? (Integer) fields[0] : 0;
			appt_member_id = (Integer) fields[1] != null ? (Integer) fields[1] : 0;
			product = (String) fields[2];
			apptnumber = (Integer) fields[3];
		}

		logger.info(" mmid : " + mmid + " appt_member_id : " + appt_member_id + " product : " + product
				+ " apptnumber : " + apptnumber);

		maptrack.put("productnametesthdfc", product);

		if (mmid > 0 || appt_member_id > 0) {
			maptrack.put("mmid", mmid);
			maptrack.put("appt_member_id", mmid);
			maptrack.put("apptnumber", apptnumber);
		}

		session.flush();
		tx.commit();
		session.close();
		return maptrack;
	}

	@SuppressWarnings("unchecked")
    @Override
	public List<IHPTranProduct> getProductsInTransaction(String trackid) {		
		
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria cr = session.createCriteria(IHPTranProduct.class);
		cr.add(Restrictions.eq("trackid", trackid));
		List<IHPTranProduct> result = cr.list();
		Map<String, String> mapproductinfo = new HashMap<String, String>();
		session.flush();
		tx.commit();
		session.close();
		return result;
	}

	@Override
	public JsonObject getBeneficiary(String trackid) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();

		Criteria cr = session.createCriteria(Test_hdfc.class);
		cr.add(Restrictions.eq("trackid", trackid));

		ProjectionList projList = Projections.projectionList();
		projList.add(Projections.property("udf1"));
		projList.add(Projections.property("udf2"));
		projList.add(Projections.property("udf3"));

		cr.setProjection(projList);

		List result = cr.list();
		JsonObject jsonObject = new JsonObject();

		Object[] values = (Object[]) result.get(0);

		jsonObject.addProperty("name", values[0].toString());
		jsonObject.addProperty("mobno", values[1].toString());
		jsonObject.addProperty("email", values[2].toString());

		session.flush();
		tx.commit();
		session.close();
		return jsonObject;
	}

	@Override
	public void setBeneficiary(IHPMemberAppt addapptdetails) 
	{
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria cr = session.createCriteria(IHPMemberAppt.class);
		cr.add(Restrictions.eq("trackid", addapptdetails.getTrackid()));

		IHPMemberAppt ihpmem = (IHPMemberAppt) cr.uniqueResult();

		if(ihpmem != null)
		{
		   addapptdetails.setRec_id(ihpmem.getRec_id());
		}
		session.evict(ihpmem);
		session.saveOrUpdate(addapptdetails);
		session.flush();
		tx.commit();
		session.close();

		logger.info("Add Data into Add Beneficiary data inserted");
	}

	@Override
	public void saveMemberIdForTransaction(String trackId, int newMemberId)
	{
      Session session = sessionFactory.openSession();
      Transaction tx = session.beginTransaction();
      Criteria testcr = session.createCriteria(Test_hdfc.class);
      testcr.add(Restrictions.eq("trackid", trackId));

      Test_hdfc hdfc = (Test_hdfc) testcr.uniqueResult();
      hdfc.setMember_id(newMemberId);
      
      session.update(hdfc);
      session.flush();
      tx.commit();
      session.close();	   
	}

	@Override
	public List getAppointmentDetails(String trackid) {

		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria cr = session.createCriteria(IHPMemberAppt.class);
		cr.add(Restrictions.eq("trackid", trackid));
		List result = cr.list();
		session.flush();
		tx.commit();
		session.close();
		return result;
	}

	@Override
	public List<IHPMemberAppt> getCorpoBeneficiaryDetailsByTrackId(String Id) {

	      List<IHPMemberAppt> returnObject = null;

	      if(Id != null && !Id.trim().isEmpty())
	      {
	         Session session = sessionFactory.openSession();
	         Transaction tx = session.beginTransaction();
	         
	         Test_hdfc_corporate Corpohdfc = (Test_hdfc_corporate)session.load(Test_hdfc_corporate.class, Integer.parseInt(Id));
	         if(Corpohdfc != null)
	         {
	            String trackId = Corpohdfc.getTrackid();
	            if(trackId != null && !trackId.trim().isEmpty())
	            {
	               Criteria cr = session.createCriteria(IHPMemberAppt.class);
	               cr.add(Restrictions.eq("trackid", trackId));
	               returnObject = cr.list();
	            }
	         }    
	         tx.commit();
	         session.close();
	      }
	      return returnObject;
	}
}