package com.indus.source.dao;


import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.log4j.Logger;
import org.hibernate.Criteria;
import org.hibernate.Hibernate;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.indus.constant.UtilityClass;
import com.indus.source.form.HIMS_ALLHIR;
import com.indus.source.form.HIMS_DLPL;
import com.indus.source.form.HIMS_IHP;
import com.indus.source.form.IHP_OFFER_MAILER;
import com.indus.source.form.MetaTag;
import com.indus.source.form.PromocodeDetails;
import com.indus.source.form.Source;

@Repository
public class HIMSDaoImpl implements HIMSDao {
	static final Logger logger = Logger.getLogger("HIMSDaoImpl.class");
	@Autowired
	private SessionFactory sessionFactory;
	
	
	@Override
	public List<String> saveExcelData(List<HIMS_DLPL> filecontent) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		int counter = 0;
		List<String> repeatedId = new ArrayList<String>();
		List<HIMS_DLPL> fetchDBData = fetchAll_DLPL_P_ID();
		List<HIMS_DLPL>  nonDuplicateData = deleteDLPLDuplicates(filecontent);
		ArrayList<String> rID = findDLPLDuplicates(filecontent);
		if(rID.size() > 0){
			repeatedId.addAll(rID);
		}
		for (HIMS_DLPL himsInfo : nonDuplicateData) {
			if (himsInfo != null) {
				if(fetchDBData.indexOf(himsInfo.getLAB_NUMBER()) == -1){
					fetchDBData.add(himsInfo);
					session.save(himsInfo);
					counter++;
					if (counter > 20) {
						session.flush();
						session.clear();
						counter = 0;
					}
				} else 
					repeatedId.add(himsInfo.getLAB_NUMBER());
			}
		}
		tx.commit();
		session.close();
		logger.info("saveExcelData : Excel Data Saved");
		
		return repeatedId ;
	}
	
	@Override
	public List<String> saveIHPExcelData(List<HIMS_IHP> filecontent) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		int counter = 0;
		List<String> repeatedId = new ArrayList<String>();
		List<HIMS_IHP> fetchDBData = fetchAll_IHP_P_ID();
		List<HIMS_IHP>  nonDuplicateData = deleteIHPDuplicates(filecontent);
		ArrayList<String> rID = findIHPDuplicates(filecontent);
		if(rID.size() > 0){
			repeatedId.addAll(rID);
		}
		
		for (HIMS_IHP himsInfo : nonDuplicateData) {
			if (himsInfo != null) {
				if(fetchDBData.indexOf(himsInfo.getP_ID())== -1) {
					fetchDBData.add(himsInfo);
					session.save(himsInfo);
					counter++;
					if (counter > 20) {
						session.flush();
						session.clear();
						counter = 0;
					}
				} else 
					repeatedId.add(himsInfo.getP_ID());
				}	
			}
		tx.commit();
		session.close();
		//logger.info("saveExcelData : Excel Data Saved");
		
		return repeatedId ;
	}
	//===============METATAG==========//
	@Override
	public List<String> saveMetaTagExcelData(List<MetaTag> fileContent) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		List<String> repeatedId = new ArrayList<String>();
		for (Iterator<MetaTag> iterator = fileContent.iterator(); iterator.hasNext(); ) {
		    MetaTag value = iterator.next();
		    session.save(value); 	    
		}
		tx.commit();
		session.close();
		
		return repeatedId ;
	}
	@Override
	public List<String> saveFacebookExcelData(List<Source> fileContent) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		List<String> repeatedId = new ArrayList<String>();
		List<Source> fetchConData = fetchAll_ContNo();
		int counter = 0;
		
		List<Source>  nonDuplicateData = deleteFBDuplicates(fileContent);
		ArrayList<String> rID = findFBDuplicates(fileContent);
		if(rID.size() > 0){
			repeatedId.addAll(rID);
		}
		
		for (Source faceInfo : nonDuplicateData) {
			if (faceInfo != null) {
				if(fetchConData.indexOf(faceInfo.getCONTACT_NO())== -1) {
					fetchConData.add(faceInfo);
					session.saveOrUpdate(faceInfo);
					counter++;
					if (counter > 20) {
						session.flush();
						session.clear();
						counter = 0;
					}
				} else 
					repeatedId.add(faceInfo.getCONTACT_NO());
					Set<String> hs = new HashSet<String>();
					hs.addAll(repeatedId);
					repeatedId.clear();
					repeatedId.addAll(hs);
				}	
			}
		tx.commit();
		session.close();
		return repeatedId ;
	}
	
	//===============PROMOCODE==========//
	@Override
	public List<String> savePromoExcelData(List<PromocodeDetails> fileContent) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		List<String> repeatedId = new ArrayList<String>();
		for (Iterator<PromocodeDetails> iterator = fileContent.iterator(); iterator.hasNext(); ) {
			PromocodeDetails value = iterator.next();
		   if (value.getPromocode().trim() == null || value.getPromocode().trim().isEmpty()) {
		        iterator.remove();
		    }
		   else
		   {
			   session.save(value);
		   }
		  
		}
		tx.commit();
		session.close();
		
		return repeatedId ;
	}
	
	//OFFER MAILER
		@Override
		public List<String> saveMailExcelData(List<IHP_OFFER_MAILER> fileContent) {
			Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			List<String> repeatedId = new ArrayList<String>();
			for (Iterator<IHP_OFFER_MAILER> iterator = fileContent.iterator(); iterator.hasNext(); ) {
				IHP_OFFER_MAILER value = iterator.next();
			    session.save(value); 	    
			}
			tx.commit();
			session.close();
			
			return repeatedId ;
		}
	  @SuppressWarnings("unchecked")
	@Override
	 public List<HIMS_IHP> getIHPHIMSRecords(String startdate, String enddate)
	 {
	   
	      
	      List<HIMS_IHP> listihphims = null;
	      Date startDateObject = UtilityClass.parseStringToDate(startdate, null); 
	       Date endDateObject = UtilityClass.parseStringToDate(enddate, null);
	        
          endDateObject = UtilityClass.addDaysToDate(endDateObject, 1);
	      Session session = sessionFactory.getCurrentSession();
	      Transaction tx = session.beginTransaction();

	      Criteria ltquer = session.createCriteria(HIMS_IHP.class);
	      ltquer.add(Restrictions.between("P_RECORD_DATE", startDateObject, endDateObject));
	      ltquer.addOrder(Order.desc("P_ID")); 
	      listihphims = (List<HIMS_IHP>) ltquer.list();
	     // logger.info("viewTransactionReport  : "+listihphims);

	      session.flush();
	      tx.commit();
	     return listihphims;
	 }


   @SuppressWarnings("unchecked")
   @Override
   public List<HIMS_DLPL> getHIRDLPLRecords(String startdate, String enddate)
   {
      
      List<HIMS_DLPL> listdlplhims = null;
      Date startDateObject = UtilityClass.parseStringToDate(startdate, null); 
       Date endDateObject = UtilityClass.parseStringToDate(enddate, null);
       endDateObject = UtilityClass.addDaysToDate(endDateObject, 1);
      Session session = sessionFactory.getCurrentSession();
      Transaction tx = session.beginTransaction();

      Criteria ltquer = session.createCriteria(HIMS_DLPL.class);
      ltquer.add(Restrictions.between("P_RECORD_DATE", startDateObject, endDateObject));
      ltquer.addOrder(Order.desc("LAB_NUMBER")); 
      listdlplhims = (List<HIMS_DLPL>) ltquer.list();
      //logger.info("viewTransactionReport  : "+listdlplhims);

      session.flush();
      tx.commit();
               
      return listdlplhims;  
   }


   @Override
   public  List<HIMS_ALLHIR> getALLHIRRecords(String startdate, String enddate)
   {
    
      Session session = sessionFactory.openSession();
      StringBuffer query=new StringBuffer(250);
               
      query.append("SELECT "+
                "SCD.P_NAME \"P_NAME\",SCD.P_ADHAR_ID \"P_ADHAR_ID\",SCD.P_VILLAGE_NAME \"P_VILLAGE_NAME\"," + 
                "SCD.P_AGE \"P_AGE\",SCD.P_SEX  \"P_SEX\",SCD.P_BEHAVE_RISK_FACTOR_ONE \"P_BEHAVE_RISK_FACTOR_ONE\"," +
                "SCD.P_BEHAVE_RISK_FACTOR_TWO \"P_BEHAVE_RISK_FACTOR_TWO\",SCD.P_BEHAVE_RISK_FACTOR_OIL_SALT \"P_BEHAVE_RISK_FACTOR_OIL_SALT\",SCD.P_BEHAVE_RISK_FACTOR_FOUR \"P_BEHAVE_RISK_FACTOR_FOUR\"," +
                "SCD.P_HEIGHT \"P_HEIGHT\",SCD.P_WEIGHT \"P_WEIGHT\",SCD.P_BMI \"P_BMI\","+
                "SCD.P_SYSTOLIC_BP \"P_SYSTOLIC_BP\",SCD.P_DIASYSTOLIC_BP \"P_DIASYSTOLIC_BP\",SCD.P_CITY \"P_CITY\",SCD.R_SYSTOLIC_BP \"R_SYSTOLIC_BP\",SCD.R_DIASYSTOLIC_BP \"R_DIASYSTOLIC_BP\",SCD.R_AGE_RANGE \"R_AGE_RANGE\",SCD.R_BMI \"R_BMI\",SCD.MODIFIED_DATE \"MODIFIED_DATE\"," +
                "SCD.CREATE_DATE \"CREATE_DATE\",SCD.CREATED_BY \"CREATED_BY\",SCD.UPDATED_BY \"UPDATED_BY\",DLPL.P_FIRST_NAME \"P_FIRST_NAME\"," +
                "DLPL.P_MID_NAME \"P_MID_NAME\",DLPL.P_LAST_NAME \"P_LAST_NAME\",DLPL.AGE \"AGE\", DLPL.SEX \"SEX\"," +
                "DLPL.RANDOM_BLOOD_SUGAR \"RANDOM_BLOOD_SUGAR\",DLPL.R_RANDOM_BLOOD_SUGAR\"R_RANDOM_BLOOD_SUGAR\",DLPL.R_SERUM_CHOLESTROL \"R_SERUM_CHOLESTROL\",DLPL.RBS_RANGE \"RBS_RANGE\",DLPL.RBS_UNIT \"RBS_UNIT\",DLPL.CHOLESTEROL_RESULT \"CHOLESTEROL_RESULT\", DLPL.CHOLESTEROL_RANGE \"CHOLESTEROL_RANGE\","+
                "DLPL.CHOLESREROL_UNIT \"CHOLESREROL_UNIT\",DLPL.ENABLED \"ENABLED\",DLPL.CREATIONDATE \"CREATIONDATE\",DLPL.CREATEDBY \"CREATEDBY\",DLPL.MODIFIEDDATE \"MODIFIEDDATE\", DLPL.UPDATEDBY \"UPDATEDBY\",SCD.P_ID \"P_ID\",DLPL.LAB_NUMBER \"LAB_NUMBER\",SCD.P_TAHSIL \"P_TAHSIL\",SCD.P_RECORD_DATE \"P_RECORD_DATE_IHP\",DLPL.P_RECORD_DATE \"P_RECORD_DATE_DLPL\""+
                "FROM IHP_HIMS_IHP_HIR SCD "+                             
                "LEFT OUTER JOIN IHP_HIMS_DLPL_HIR DLPL ON ( SCD.P_ID = DLPL.LAB_NUMBER) WHERE ") ;
               
             query.append("SCD.P_RECORD_DATE BETWEEN to_date('" + startdate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') "+ 
               "AND to_date('" + enddate + " 23:59:59', 'dd-mm-yyyy HH24:MI:SS') ");
              
               query.append(" ORDER BY SCD.P_ID DESC");

               Query sql = session.createSQLQuery(query.toString())
                                   .addScalar("P_NAME",Hibernate.STRING).addScalar("P_ADHAR_ID",Hibernate.INTEGER).addScalar("P_VILLAGE_NAME",Hibernate.STRING).addScalar("P_AGE",Hibernate.INTEGER)
                                   .addScalar("P_SEX",Hibernate.STRING).addScalar("P_BEHAVE_RISK_FACTOR_ONE",Hibernate.STRING).addScalar("P_BEHAVE_RISK_FACTOR_TWO",Hibernate.STRING).addScalar("P_BEHAVE_RISK_FACTOR_OIL_SALT",Hibernate.STRING)
                                   .addScalar("P_BEHAVE_RISK_FACTOR_FOUR",Hibernate.STRING).addScalar("P_HEIGHT",Hibernate.FLOAT).addScalar("P_WEIGHT", Hibernate.INTEGER)
                                   .addScalar("P_BMI",Hibernate.FLOAT).addScalar("P_SYSTOLIC_BP",Hibernate.INTEGER).addScalar("P_DIASYSTOLIC_BP",Hibernate.INTEGER).addScalar("P_CITY",Hibernate.STRING).addScalar("R_SYSTOLIC_BP",Hibernate.STRING).addScalar("R_DIASYSTOLIC_BP",Hibernate.STRING).addScalar("R_AGE_RANGE",Hibernate.STRING).addScalar("R_BMI",Hibernate.STRING).addScalar("MODIFIED_DATE",Hibernate.DATE).addScalar("CREATE_DATE",Hibernate.DATE).addScalar("CREATED_BY",Hibernate.STRING)
                                   .addScalar("UPDATED_BY",Hibernate.STRING).addScalar("P_FIRST_NAME",Hibernate.STRING).addScalar("P_MID_NAME",Hibernate.STRING).addScalar("P_LAST_NAME",Hibernate.STRING)
                                   .addScalar("AGE",Hibernate.STRING).addScalar("SEX",Hibernate.STRING).addScalar("RANDOM_BLOOD_SUGAR", Hibernate.INTEGER).addScalar("R_RANDOM_BLOOD_SUGAR", Hibernate.STRING).addScalar("R_SERUM_CHOLESTROL", Hibernate.STRING)
                                   .addScalar("RBS_RANGE",Hibernate.STRING).addScalar("RBS_UNIT",Hibernate.STRING).addScalar("CHOLESTEROL_RESULT",Hibernate.INTEGER).addScalar("CHOLESTEROL_RANGE",Hibernate.STRING).addScalar("CHOLESREROL_UNIT", Hibernate.STRING)
                                    .addScalar("ENABLED",Hibernate.BOOLEAN).addScalar("CREATIONDATE",Hibernate.DATE).addScalar("CREATEDBY",Hibernate.STRING).addScalar("MODIFIEDDATE",Hibernate.DATE)
                                   .addScalar("UPDATEDBY",Hibernate.STRING).addScalar("P_ID",Hibernate.STRING).addScalar("LAB_NUMBER",Hibernate.STRING).addScalar("P_TAHSIL",Hibernate.STRING).addScalar("P_RECORD_DATE_IHP",Hibernate.DATE).addScalar("P_RECORD_DATE_DLPL",Hibernate.DATE)
                                    .setResultTransformer(Transformers.aliasToBean(HIMS_ALLHIR.class));
                
         sql.setFetchSize(50);
         @SuppressWarnings("unchecked")
         List<HIMS_ALLHIR> ALLHIMSData = (List<HIMS_ALLHIR>) sql.list();
         session.close();          
         return ALLHIMSData;   
     
   }
	@SuppressWarnings("unchecked")
	@Override
	public List<HIMS_IHP> fetchAll_IHP_P_ID() {
		Session session = sessionFactory.openSession();
		ArrayList<HIMS_IHP> ihp_list = null;
		Query query = session.createQuery("SELECT P_ID FROM HIMS_IHP");
		ihp_list = (ArrayList<HIMS_IHP>) query.list();
		return ihp_list;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<Source> fetchAll_ContNo() {
		Session session = sessionFactory.openSession();
		ArrayList<Source> contNo_list = null;
		Query query = session.createQuery("SELECT CONTACT_NO FROM Source");
		contNo_list = (ArrayList<Source>) query.list();
		return contNo_list;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<HIMS_DLPL> fetchAll_DLPL_P_ID() {
		Session session = sessionFactory.openSession();
		ArrayList<HIMS_DLPL> ihp_list = null;
		Query query = session.createQuery("SELECT LAB_NUMBER FROM HIMS_DLPL");
		ihp_list = (ArrayList<HIMS_DLPL>) query.list();
		return ihp_list;
	}
	
	public static List<HIMS_IHP>  deleteIHPDuplicates(List<HIMS_IHP> listContainingDuplicates) {
		final List<HIMS_IHP>  setToReturn = new ArrayList<HIMS_IHP>();
		final Set<String> set1 = new HashSet<String>();
		for (HIMS_IHP yourInt : listContainingDuplicates) {
			if(yourInt != null){
				if (set1.add(yourInt.getP_ID())) {
					setToReturn.add(yourInt);
				} 
			}
		}
		return setToReturn;
	}
	
	public static List<Source>  deleteFBDuplicates(List<Source> listContainingDuplicates) {
		final List<Source>  setToReturn = new ArrayList<Source>();
		final Set<String> set1 = new HashSet<String>();
		for (Source yourInt : listContainingDuplicates) {
			if(yourInt != null){
				if (set1.add(yourInt.getCONTACT_NO())) {
					setToReturn.add(yourInt);
				} 
			}
		}
		return setToReturn;
	}
	
	public static List<HIMS_DLPL>  deleteDLPLDuplicates(List<HIMS_DLPL> listContainingDuplicates) {
		final List<HIMS_DLPL>  setToReturn = new ArrayList<HIMS_DLPL>();
		final Set<String> set1 = new HashSet<String>();
		for (HIMS_DLPL yourInt : listContainingDuplicates) {
			if(yourInt != null){
				if (set1.add(yourInt.getLAB_NUMBER())) {
					setToReturn.add(yourInt);
				} 
			}
		}
		return setToReturn;
	}
	
	public static ArrayList<String> findDLPLDuplicates(List<HIMS_DLPL> listContainingDuplicates) {
		 
		final ArrayList<String> setToReturn = new ArrayList<String>();
		final Set<String> set1 = new HashSet<String>();
 
		for (HIMS_DLPL yourInt : listContainingDuplicates) {
			if(yourInt != null){
				if (!set1.add(yourInt.getLAB_NUMBER())) {
					setToReturn.add(yourInt.getLAB_NUMBER());
				}
			}
		}
		
		return setToReturn;
	}
	public static ArrayList<String> findIHPDuplicates(List<HIMS_IHP> listContainingDuplicates) {
		 
		final ArrayList<String> setToReturn = new ArrayList<String>();
		final Set<String> set1 = new HashSet<String>();
 
		for (HIMS_IHP yourInt : listContainingDuplicates) {
			if(yourInt != null){
				
				if (!set1.add(yourInt.getP_ID())) {
					
					setToReturn.add(yourInt.getP_ID());
					
				}
			}
		}
		
		return setToReturn;
	}
	
	public static ArrayList<String> findFBDuplicates(List<Source> listContainingDuplicates) {
		 
		final ArrayList<String> setToReturn = new ArrayList<String>();
		final Set<String> set1 = new HashSet<String>();
 
		for (Source yourInt : listContainingDuplicates) {
			if(yourInt != null){
				
				if (!set1.add(yourInt.getCONTACT_NO())) {
					
					setToReturn.add(yourInt.getCONTACT_NO());
					
				}
			}
		}
		
		return setToReturn;
	}



	@SuppressWarnings("unchecked")
	public List<HIMS_IHP> GetDashboardData() {
		List<HIMS_IHP> listihphims = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		query.append(" SELECT r.R_AGE_RANGE as TYPE,1 as P_ID FROM IHP_HIMS_IHP_HIR r UNION  SELECT p.P_CITY ,2  AS P_CITY FROM IHP_HIMS_IHP_HIR p UNION SELECT p.TYPE  ,3  AS P_CITY1 FROM IHP_HIMS_IHP_HIR p");
		Query sql = session.createSQLQuery(query.toString())
				.addScalar("TYPE", Hibernate.STRING)
				.addScalar("P_ID", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(HIMS_IHP.class));
		listihphims = (List<HIMS_IHP>) sql.list();
		//logger.info("hims dashboard  : " + listihphims);
		session.close();
		return listihphims;
	}

	@Override
	public List<HIMS_ALLHIR> displayHimsReport(String startdate,
			String enddate, String hims_type, String age_range, String city) {

		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer("SELECT COUNT(*) AS  \"Count\",R_AGE_RANGE AS \"R_AGE_RANGE\" ");
		String str = "R_SYSTOLIC_BP";
		StringBuffer whCond = new StringBuffer();
		
      if (!"All".equalsIgnoreCase(age_range)) {
			if (hims_type.equalsIgnoreCase("R_RANDOM_BLOOD_SUGAR")
					|| hims_type.equalsIgnoreCase("R_SERUM_CHOLESTROL")) {
				whCond.append(" AND SCD.R_AGE_RANGE  IN ('" + age_range + "')");
			}else{
				whCond.append(" AND R_AGE_RANGE  IN ('" + age_range + "')");
			}
			
			
		}
      if (!"All".equalsIgnoreCase(city)) {
			if (hims_type.equalsIgnoreCase("R_RANDOM_BLOOD_SUGAR")
					|| hims_type.equalsIgnoreCase("R_SERUM_CHOLESTROL")) {
				whCond.append(" AND SCD.P_CITY IN ('" + city + "')");
			}else{
				whCond.append(" AND P_CITY IN ('" + city + "')");
			}
			
			
		}

		if ("SYSTOLIC_BP".equalsIgnoreCase(hims_type)) {
			query.append(" ,R_SYSTOLIC_BP \"TYPE\" FROM IHP_HIMS_IHP_HIR  WHERE P_RECORD_DATE BETWEEN to_date('"
					+ startdate
					+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') AND to_date('"
					+ enddate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm')");
			query.append(whCond);
			query.append(" GROUP BY R_SYSTOLIC_BP,R_AGE_RANGE");
		} else if ("DIASTOLIC_BP".equalsIgnoreCase(hims_type)) {
			str = "R_DIASYSTOLIC_BP";
			query.append(" ,R_DIASYSTOLIC_BP \"TYPE\" FROM IHP_HIMS_IHP_HIR  WHERE P_RECORD_DATE BETWEEN to_date('"
					+ startdate
					+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') AND to_date('"
					+ enddate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm')");
			query.append(whCond);
			query.append(" GROUP BY R_DIASYSTOLIC_BP,R_AGE_RANGE");

		} else if ("RANDOM_BLOOD_SUGAR".equalsIgnoreCase(hims_type)) {

			str = "R_RANDOM_BLOOD_SUGAR";
			query.append(" ,DLPL.R_RANDOM_BLOOD_SUGAR \"TYPE\" FROM IHP_HIMS_IHP_HIR SCD LEFT OUTER JOIN IHP_HIMS_DLPL_HIR DLPL ON ( SCD.P_ID = DLPL.LAB_NUMBER) WHERE SCD.P_RECORD_DATE BETWEEN to_date('"
					+ startdate
					+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') AND to_date('"
					+ enddate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm')");
			query.append(whCond);
			query.append(" GROUP BY R_RANDOM_BLOOD_SUGAR,R_AGE_RANGE");

		} else if ("SERUM_CHOLESTROL".equalsIgnoreCase(hims_type)) {
			str = "R_SERUM_CHOLESTROL";
			query.append(" ,DLPL.R_SERUM_CHOLESTROL \"TYPE\" FROM IHP_HIMS_IHP_HIR SCD LEFT OUTER JOIN IHP_HIMS_DLPL_HIR DLPL ON ( SCD.P_ID = DLPL.LAB_NUMBER) WHERE SCD.P_RECORD_DATE BETWEEN to_date('"
					+ startdate
					+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') AND to_date('"
					+ enddate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm')");
			query.append(whCond);
			query.append(" GROUP BY R_SERUM_CHOLESTROL,R_AGE_RANGE");
		} else if ("BMI".equalsIgnoreCase(hims_type)) {
			str = "R_BMI";
			query.append(" ,R_BMI \"TYPE\" FROM IHP_HIMS_IHP_HIR  WHERE P_RECORD_DATE BETWEEN to_date('"
					+ startdate
					+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') AND to_date('"
					+ enddate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm')");
			query.append(whCond);
			query.append(" GROUP BY R_BMI,R_AGE_RANGE");
		}
		
  Query sql = session
					.createSQLQuery(query.toString())
					.addScalar("Count", Hibernate.INTEGER)
					.addScalar("R_AGE_RANGE", Hibernate.STRING)
					.addScalar("TYPE", Hibernate.STRING)
					.setResultTransformer(
							Transformers.aliasToBean(HIMS_ALLHIR.class));
		

		@SuppressWarnings("unchecked")
		List<HIMS_ALLHIR> query1 = (List<HIMS_ALLHIR>) sql.list();
		logger.info("hims dashboard query : " + query1);
		session.close();
		return query1;

	}
    @SuppressWarnings("unchecked")
	@Override
	public List<String> GetYearlyData() {
		 Session session = sessionFactory.openSession();
			List<String> listOfYear = null;
			Query query = session.createQuery("select distinct(to_char(P_RECORD_DATE,'yyyy')) as PID from HIMS_IHP");
			listOfYear = (List<String>) query.list();
			return listOfYear;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<HIMS_ALLHIR> displayCityReport(String year,
			String city) {
		Session session = sessionFactory.openSession();
		List<HIMS_ALLHIR> listOfCityCount = null;
		StringBuffer query;
		 if ("All".equalsIgnoreCase(city)) {
		 query = new StringBuffer("SELECT COUNT(*) AS  \"Count\",P_CITY AS \"P_CITY\" ,(to_char(P_RECORD_DATE,'mm')) AS \"P_NAME\" FROM IHP_HIMS_IHP_HIR WHERE (to_char(P_RECORD_DATE,'yyyy'))=" + year + " GROUP BY P_CITY, P_RECORD_DATE");
		 }
		 else{
			 query = new StringBuffer("SELECT COUNT(*) AS  \"Count\",P_CITY AS \"P_CITY\" ,(to_char(P_RECORD_DATE,'mm')) AS \"P_NAME\" FROM IHP_HIMS_IHP_HIR WHERE (to_char(P_RECORD_DATE,'yyyy'))=" + year + "AND P_CITY = '" + city  + "'  GROUP BY P_CITY, P_RECORD_DATE"); 
		 }
		Query sql = session
				.createSQLQuery(query.toString())
				.addScalar("Count", Hibernate.INTEGER)
				.addScalar("P_CITY", Hibernate.STRING)
				.addScalar("P_NAME",Hibernate.STRING)
				.setResultTransformer(
						Transformers.aliasToBean(HIMS_ALLHIR.class)); 
		  listOfCityCount = (List<HIMS_ALLHIR>) sql.list();
		 return listOfCityCount;
	}

}
