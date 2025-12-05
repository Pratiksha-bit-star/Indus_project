package com.indus.source.dao;
import java.math.BigDecimal;
import java.sql.Clob;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import org.apache.log4j.Logger;
import org.hibernate.Criteria;
import org.hibernate.Hibernate;
import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.ScrollableResults;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.LogicalExpression;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.indus.constant.UtilityClass;
import com.indus.phc.process.PhcFollowupsMaster;
import com.indus.security.CRMUser;
import com.indus.source.form.HctCreateLead;
import com.indus.source.form.CorporateCustomerFeedback;
import com.indus.source.form.FollowupTypeMaster;
import com.indus.source.form.HctFollowUp;
import com.indus.source.form.IhpInvalidReason;
import com.indus.source.form.Source;
import com.indus.source.form.SubStatus;
import com.indus.source.form.Test_hdfc;
import com.indus.source.model.CorporateLead;
import com.indus.source.process.AllFeedback;
import com.indus.source.process.AllLead;
import com.indus.source.process.ClobAllLead;
import com.indus.source.process.Leadprocess;
import com.indus.source.process.TRFeedback;
import com.indus.user.model.Department;
import com.indus.user.model.User;
import com.itextpdf.text.log.SysoCounter;

@Repository
public class CorporateLeadDAOImpl implements CorporateLeadDAO
{
   @Autowired
   private SessionFactory sessionFactory;
   private static SessionFactory customSessionFactory;
   static {
       try {
           // Create a configuration instance
           Configuration configuration = new Configuration();

           configuration.setProperty("hibernate.connection.driver_class", "oracle.jdbc.driver.OracleDriver");
           configuration.setProperty("hibernate.dialect", "org.hibernate.dialect.OracleDialect");
           // Use SERVICE_NAME instead of SID
           configuration.setProperty("hibernate.connection.url", "jdbc:oracle:thin:@172.16.1.2:1521/indus");
           configuration.setProperty("hibernate.connection.username", "indusb2b");
           configuration.setProperty("hibernate.connection.password", "indus#b2b");

           // Enable logging for debugging
           configuration.setProperty("hibernate.show_sql", "true");
           configuration.setProperty("hibernate.format_sql", "true");
           configuration.setProperty("hibernate.use_sql_comments", "true");
           configuration.setProperty("hibernate.generate_statistics", "true");

           // Create session factory instance
           customSessionFactory = configuration.buildSessionFactory();
       } catch (Exception e) {
           e.printStackTrace();
           throw new RuntimeException("There was an error building the factory: " + e.getMessage());
       }
   }
   Transaction tx;
   static final Logger logger = Logger.getLogger(CorporateLeadDAOImpl.class);

   public List<CorporateLead> listCorporateLeads(Date startdate, Date enddate, String callername)
   {
	   SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy");
	      String sdate = format.format(startdate);
	      String edate = format.format(enddate);
	      Session session = sessionFactory.openSession();
	      StringBuffer query = new StringBuffer(1600);
	      query.append("SELECT "
	               + "LA.CLIENT_NAME \"fullName\",LA.DESIGNATION \"designation\",LA.MO_CORPORATE_ID \"mo_corporate_id\",LA.CONTACT_NO \"contactNo\",LA.EMAIL \"emailId\","
	               + "SCD.SOURCE \"source\",SCD.SOURCE_THROUGH \"sourceThrough\",LA.CITY \"city\",LA.COVERAGE_LOCATION \"coverage_location\","
	               + "LA.AGE \"age\",SCD.GENDER \"gender\",SCD.CREATED_BY \"createdBy\", SCD.INQUIRY_TYPE\"inquiry_type\","
	               + "SCD.REQUESTDATETIME \"createdDate\",SCD.QUERY \"query\",IP.RECORD_ID \"lmsRecordId\","
	               + "SCD.SOURCE_LANDINGPAGE \"sourceSite\",SCD.REFERER \"referer\",SCD.UTM_SOURCE \"utm_source\","
	               + "SCD.UTM_MEDIUM \"utm_medium\",SCD.UTM_CAMPAIGN \"utm_campaign\",SCD.UTM_TERM \"utm_term\",SCD.UTM_GROUP \"utm_group\",SCD.UTM_DEVICE \"utm_device\","
	               + "LA.LEAD_DATE \"leadDate\",LA.ASSIGN_DATE \"assignDate\",LAF.CREATE_DATE \"creationdate\",LAF.CURRENT_DATE \"updatedDate\",LA.SUB_STATUS \"substatus\", LA.FOLLOWUP_DATES \"followupDate\", LAF.CC \"cc\", LAF.SENDTO \"sendTo\", LAF.SUBJECT \"subject\", LAF.BODY \"body\","      
	               + "LA.STATUS \"Status\",LA.LEAD_STATUS \"leadStatus\",LAF.VALID_INVALID \"ValidInvalid\",LAF.VALIIN_REASON \"ValidInvalidReason\",LAF.ENQUIRYSTATUS \"enquirystatus\",LAF.STATUS_REASON \"statusreason\",LAF.FOLLOWUP_TYPE \"followup_type\",LAF.NEXT_FOLLOWUP_TYPE \"next_followup_type\", SCD.OTPV \"otpv\""
	               + ",LA.NO_OF_FOLLOWUPS \"no_of_followups\",LA.COMPANY_NAME \"company_name\", LA.NO_OF_EMP \"no_of_emp\",LAF.FEEDBACK \"closerremark\",LAF.CORPORATE_PRODUCT \"product\",LAF.SUB_PRODUCT \"subproduct\",LA.CREATED_BY \"createdby\",LA.CALLER_NAME \"assignto\",LA.PKG_PITCHED \"pkg_pitched\",LAF.UPDATED_BY \"updatedBy\",LAF.CONTRACT_VALUE \"contract_value\",LA.CORPORATE_LEAD_TYPE \"corporate_lead_type\""
	               + "FROM SUBSCRIBER_CONTACT_DETAILS SCD "
	               + "LEFT OUTER JOIN IHP_PROCESSING IP ON (SCD.RECORD_ID = IP.QUE_ID) "
	               + "LEFT OUTER JOIN LEAD_ALLSOURCE LA ON (LA.RECORD_ID = IP.RECORD_ID)"
	               + "LEFT OUTER JOIN (  select max(FEEDBACK_ID) FEEDBACK_ID, RECORD_ID from LEAD_ALLSOURCE_FEEDBACK GROUP BY RECORD_ID ) allfeedback1 ON  ( LA.RECORD_ID = allfeedback1.RECORD_ID) "
	               + "LEFT OUTER JOIN LEAD_ALLSOURCE_FEEDBACK LAF ON ( allfeedback1.FEEDBACK_ID = LAF.FEEDBACK_ID) WHERE "
	               + "SCD.INQUIRY_TYPE='CORPORATE' AND LA.SUB_STATUS NOT IN('Assign To UaeCorporate') AND LA.SUB_STATUS NOT IN('Assign To Insurance') AND ");

	      query.append("(SCD.REQUESTDATETIME BETWEEN to_date('" + sdate
	              + " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') AND " + "to_date('"
	              + edate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm'))");

	      if (callername != null && !callername.trim().isEmpty() && !callername.equalsIgnoreCase("all"))
	      {
	         query.append("AND (LA.CALLER_NAME = '" + callername + "') ");
	      }      
	      query.append(" AND LA.ENABLE=1 ORDER BY LA.RECORD_ID DESC");
	      Query sql = session.createSQLQuery(query.toString())
	               .addScalar("lmsRecordId", Hibernate.INTEGER).addScalar("fullName", Hibernate.STRING).addScalar("designation",Hibernate.STRING)
	               .addScalar("mo_corporate_id", Hibernate.INTEGER).addScalar("contactNo", Hibernate.STRING).addScalar("emailId", Hibernate.STRING)
	               .addScalar("source", Hibernate.STRING).addScalar("sourceThrough", Hibernate.STRING)
	               .addScalar("city", Hibernate.STRING).addScalar("coverage_location", Hibernate.STRING).addScalar("age", Hibernate.STRING)
	               .addScalar("gender", Hibernate.STRING).addScalar("createdby", Hibernate.STRING).addScalar("inquiry_type",Hibernate.STRING)
	               .addScalar("createdDate").addScalar("query", Hibernate.STRING)
	               .addScalar("sourceSite", Hibernate.STRING).addScalar("referer", Hibernate.STRING)
	               .addScalar("utm_source", Hibernate.STRING).addScalar("utm_medium", Hibernate.STRING)
	               .addScalar("utm_campaign", Hibernate.STRING)
	               .addScalar("utm_group", Hibernate.STRING).addScalar("utm_device", Hibernate.STRING).addScalar("utm_term", Hibernate.STRING)
	               .addScalar("leadDate", Hibernate.TIMESTAMP).addScalar("assignDate" , Hibernate.TIMESTAMP).addScalar("creationdate" , Hibernate.TIMESTAMP).addScalar("updatedDate" , Hibernate.TIMESTAMP)
	               .addScalar("substatus", Hibernate.STRING)
	               .addScalar("followupDate", Hibernate.TIMESTAMP).addScalar("cc", Hibernate.STRING).addScalar("sendTo", Hibernate.STRING).addScalar("subject", Hibernate.STRING).addScalar("body", Hibernate.STRING).addScalar("Status", Hibernate.STRING)
	               .addScalar("followup_type", Hibernate.STRING).addScalar("next_followup_type", Hibernate.STRING).addScalar("no_of_followups", Hibernate.INTEGER)
	               .addScalar("leadStatus", Hibernate.STRING)
	               .addScalar("ValidInvalid", Hibernate.STRING)
	               .addScalar("ValidInvalidReason", Hibernate.STRING)
	               .addScalar("enquirystatus", Hibernate.STRING)
	               .addScalar("statusreason", Hibernate.STRING)
	               .addScalar("otpv", Hibernate.STRING).addScalar("company_name", Hibernate.STRING).addScalar("no_of_followups", Hibernate.INTEGER)
	               .addScalar("no_of_emp", Hibernate.STRING)
	               .addScalar("product", Hibernate.STRING)
	               .addScalar("subproduct", Hibernate.STRING)
	               .addScalar("closerremark", Hibernate.STRING)
	               .addScalar("assignto", Hibernate.STRING) .addScalar("pkg_pitched", Hibernate.STRING).addScalar("updatedBy", Hibernate.STRING).addScalar("contract_value", Hibernate.INTEGER).addScalar("corporate_lead_type", Hibernate.STRING)
	               .setResultTransformer(Transformers.aliasToBean(CorporateLead.class));

	      sql.setFetchSize(50);
	      @SuppressWarnings("unchecked")
	      List<CorporateLead> query1 = (List<CorporateLead>) sql.list();
	      session.close();
	      return query1;
   }

   public int addCorporateLead(Source corporateLead)
   {
      Session session = sessionFactory.openSession();
      Transaction tx = session.beginTransaction();
      logger.info("Corporate lead save : " + corporateLead);
      int id = (Integer)session.save(corporateLead);
      System.out.println("Corporate lead save after save: " + corporateLead);
      logger.info("Corporate lead save after save: " + corporateLead);
      session.flush();
      tx.commit();
      session.close();
      logger.info("Added New Corporate Lead Data into Subscriber ");
      return id;
   }
  
   public int addMarketingLead(Source corporateLead)
   {
      Session session = sessionFactory.openSession();
      Transaction tx = session.beginTransaction();
      logger.info("Corporate lead save : " + corporateLead);
      int id = (Integer)session.save(corporateLead);
      logger.info("Corporate lead save after save: " + corporateLead);
      session.flush();
      tx.commit();
      session.close();
      logger.info("Added New Corporate Lead Data into Subscriber ");
      return id;
   }
   @Override
   public String getcorporateuser()
   {
      Session session = sessionFactory.openSession();
      Transaction tx = session.beginTransaction();
      Criteria c=session.createCriteria(Department.class);  
      c.add(Restrictions.eq("dept","CORPORATE"));  
      c.setProjection(Projections.property("departmentAdmin"));
      String query =(String) c.uniqueResult();
      session.flush();
      tx.commit();
      session.close();
      logger.info(query);
      return query;
   }
   @Override
   public String getMarketinguser()
   {
      Session session = sessionFactory.openSession();
      Transaction tx = session.beginTransaction();
      Criteria c=session.createCriteria(Department.class);  
      c.add(Restrictions.eq("dept","MARKETING"));  
      c.setProjection(Projections.property("departmentAdmin"));
      String query =(String) c.uniqueResult();
      session.flush();
      tx.commit();
      session.close();
      logger.info(query);
      return query;
   }
   
   @Override
   public String getuaecorporateAdmin()
   {
      Session session = sessionFactory.openSession();
      Transaction tx = session.beginTransaction();
      Criteria c=session.createCriteria(Department.class);  
      c.add(Restrictions.eq("dept","UAECORPORATE"));  
      c.setProjection(Projections.property("departmentAdmin"));
      String query =(String) c.uniqueResult();
      session.flush();
      tx.commit();
      session.close();
      logger.info(query);
      return query;
   }
   
   @Override
   public String getempanelmentuser()
   {
      Session session = sessionFactory.openSession();
      Transaction tx = session.beginTransaction();
      Criteria c=session.createCriteria(Department.class);  
      c.add(Restrictions.eq("dept","EMPANELMENT"));  
      c.setProjection(Projections.property("departmentAdmin"));
      String query =(String) c.uniqueResult();
      session.flush();
      tx.commit();
      session.close();
      logger.info(query);
      return query;
   }
   
   @Override
   public int getLeadprocessiduser(int record_id)
   {
      Session session = sessionFactory.openSession();
      Transaction tx = session.beginTransaction();
      SQLQuery c = session
            .createSQLQuery("select QUE_ID,RECORD_ID from IHP_PROCESSING where RECORD_ID = "
                  + record_id + "");
      List<Object[]> query = c.list();
      int quid = 0;
      for (Object[] ihpquid : query)
      {
         quid = Integer.parseInt(ihpquid[0].toString());
      }
      session.flush();
      tx.commit();
      session.close();
      logger.info(query);
      return quid;
   }

   public void updateprocessQuid(AllFeedback contact, Leadprocess contact1,
         int quid)
   {
      Session session = sessionFactory.openSession();
      Transaction tx = session.beginTransaction();
      session.save(contact);
      String updatequery = "update IHP_PROCESSING set QUE_ID=?, MODIFIED_DATE= ?, LEAD_TYPE=? where RECORD_ID=? ";
      Query q = session.createSQLQuery(updatequery);
      q.setInteger(0, contact1.getQue_id());
      q.setTimestamp(1, new Timestamp(new Date().getTime()));
      q.setString(2, contact1.getLeadtype());
      q.setInteger(3, quid);
      q.executeUpdate();
      logger.info("Lead object :" + contact);
      session.flush();
      tx.commit();
      session.close();
      logger.info("updateprocessQuid");
   }
   @Override
   public void updateInquirytype(int quid, String comp, String empno, String type, String corporate_email) {
       // Remove commas from the company name
       if (comp != null) {
           comp = comp.replace(",", ""); // Remove commas
       }

       Session session = sessionFactory.openSession();
       Transaction tx = session.beginTransaction();
       
       String updatequery = "update SUBSCRIBER_CONTACT_DETAILS set COMPANY_NAME = ?, NO_OF_EMP = ?, INQUIRY_TYPE = ?, CORPORATE_EMIAL = ? where RECORD_ID = ?";
       Query q = session.createSQLQuery(updatequery);
       q.setString(0, comp);
       q.setString(1, empno);
       q.setString(2, type);
       q.setString(3, corporate_email);
       q.setInteger(4, quid);
       
       q.executeUpdate();
       session.flush();
       tx.commit();
       session.close();
       
       System.out.println("updateInquirytype");
       logger.info("updateInquirytype");
   }


   @Override
	public String validinvalid(String id) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = session.createQuery("select allfeedback.validinvalid from AllFeedback as allfeedback where allfeedback.feedbackid = (select max(allfeedback.feedbackid) from AllFeedback as allfeedback where allfeedback.AllLead.record_id= " + id + ")");
		String result = (String) query.uniqueResult();
		session.flush();
		tx.commit();
		session.close();
		return result;
	}
   
   @SuppressWarnings("unchecked")
@Override
  	public List<String> getIndependdatalist(String id)
  	{
	    Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query Sql = session.createSQLQuery("Select CORPOPRODUCTNAME  from ihp_corporate_product where  enable='1' and STATUS='Independent' and CORPOPRODUCTNAME IS NOT NULL");
		@SuppressWarnings("rawtypes")
		List listofproduct =  Sql.list();
		tx.commit();
		session.close();
	    return listofproduct;
  	}
   
   @SuppressWarnings("unchecked")
@Override
	public List<String> getdependdatalist(String id) 
	{
		   Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			Query Sql = session.createSQLQuery("Select CORPOPRODUCTNAME  from ihp_corporate_product where  enable='1'and STATUS='Dependent' and CORPOPRODUCTNAME IS NOT NULL");
			@SuppressWarnings("rawtypes")
			List listofproduct =  Sql.list();
			tx.commit();
			session.close();
		    return listofproduct;
	}
   
   @Override
	public String[] checkLeadStatus(String id) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		String substatus = null;
		String openclosed = null;
		String status = null;
		String city = null;
		String age = null;
		String email = null;
		String name = null;
		String alternateno = null;
		String gender = null;
		String area = null;
		String pkg_pitched = null;
		String company=null;
		String empno=null;
		String contno =null;
		String designation = null;
		String coverage_location = null;
		String product = null;
		String followup_type = null;
		int no_of_followups = 0;
		String corporate_lead_type=null;
		String country=null;
		String HEALTH_CARE_TYPE=null;
		String query=null;
		String TREATMENT_COUNTRY=null;
		String checkup_type=null;
		Query query1 = session.createQuery("select allfeedback.substatus as substatus,allfeedback.openclosed as openclosed, allfeedback.status as status, allfeedback.AllLead.city as city,  allfeedback.AllLead.age as age,allfeedback.AllLead.email as email,allfeedback.AllLead.clientname as clientname,allfeedback.AllLead.alternateno as alternateno,allfeedback.AllLead.gender as gender, allfeedback.area as area , allfeedback.AllLead.pkg_pitched as pkg_pitched,allfeedback.AllLead.companyname as companyname,allfeedback.AllLead.empno as empno,allfeedback.AllLead.contno as contno,allfeedback.AllLead.designation as designation,allfeedback.AllLead.coverage_location as coverage_location,allfeedback.product as product,allfeedback.followup_type as followup_type,allfeedback.AllLead.no_of_followups as no_of_followups,allfeedback.AllLead.corporate_lead_type as corporate_lead_type,allfeedback.AllLead.country as country,allfeedback.AllLead.HEALTH_CARE_TYPE as HEALTH_CARE_TYPE,allfeedback.AllLead.query as QUERY,allfeedback.AllLead.TREATMENT_COUNTRY as TREATMENT_COUNTRY,allfeedback.AllLead.checkup_type as checkup_type from AllFeedback as allfeedback where allfeedback.feedbackid = (select max(allfeedback.feedbackid) from AllFeedback as allfeedback where allfeedback.AllLead.record_id= " + id + ")");
		ScrollableResults result = query1.scroll();
		if (result.first()) {
			substatus = (String) result.get(0);
			openclosed = (String) result.get(1);
			status = (String) result.get(2);
			city = (String) result.get(3);
			age = (String) result.get(4);
			email = (String) result.get(5);
			name = (String) result.get(6);
			alternateno = (String) result.get(7);
			gender = (String) result.get(8);
			area = (String) result.get(9);
			pkg_pitched=(String) result.get(10);
			company = (String) result.get(11);
			empno = (String) result.get(12);
			contno = (String) result.get(13);
			designation = (String) result.get(14);	
			coverage_location = (String) result.get(15);
			product = (String) result.get(16);
			followup_type =  (String) result.get(17);
			if(result.get(18)!=null){
				no_of_followups = (Integer) result.get(18);
			} else {
				no_of_followups = 0;
			}
			corporate_lead_type =  (String) result.get(19);
			country=(String) result.get(20);
			HEALTH_CARE_TYPE=(String) result.get(21);
			query=(String) result.get(22);
			TREATMENT_COUNTRY=(String) result.get(23);
			checkup_type=(String) result.get(24);
			System.out.println("checkup_type="+checkup_type);
			
		}
		String[] strarr = {
			substatus, openclosed, status, city, age, email, name, alternateno, gender, area ,pkg_pitched,company,empno,contno,designation,coverage_location,product,followup_type, ""+no_of_followups,corporate_lead_type,country,HEALTH_CARE_TYPE,query,TREATMENT_COUNTRY,checkup_type};
		session.flush();
		tx.commit();
		session.close();
		System.out.println("strarr="+strarr);
		return strarr;
	}

   @Override
	public List<String> listSub( String department ) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria cr = session.createCriteria(SubStatus.class);
		cr.add(Restrictions.eq("enabled", true));

		if( department != null && !department.isEmpty() )
		{
			if(department.equalsIgnoreCase("UAECORPORATE")){
				department="CORPORATE";
			}
			cr.add(Restrictions.eq("department",department ));
		}
		cr.addOrder(Order.asc("substatus"));
		cr.setProjection(Projections.property("substatus"));
		@SuppressWarnings("unchecked")
		List<String> liform = (List<String>) cr.list();
		session.flush();
		tx.commit();
		session.close();
		return liform;
	}
	@Override
	public String listFeedbacksForRecordIDCorp(String recordID) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = session.createQuery("select TO_CHAR(allfeedback.AllLead.record_id),"
				+ " allfeedback.enquiryStatus,"
				+ "TO_CHAR(allfeedback.closerremark),"
				+ "allfeedback.next_followup_type,"
				+ "allfeedback.attachment,"
				+ "allfeedback.followdate,"
				+ "allfeedback.currentdate, "
				+ "allfeedback.updatedBy "
				+ "from AllFeedback as allfeedback where allfeedback.AllLead.record_id =" + recordID + " order by allfeedback.feedbackid desc");
		List getjson = query.list();
		String getFeedback = UtilityClass.convertorJson(getjson);
		logger.info(getFeedback);
		session.flush();
		tx.commit();
		session.close();
		return getFeedback;
	}
	@Override
	public String listFeedbacksForRecordID(String recordID) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = session.createQuery("select TO_CHAR(allfeedback.AllLead.record_id),"
				+ " allfeedback.enquiryStatus,"
				+ "TO_CHAR(allfeedback.closerremark),"
				+ "allfeedback.next_followup_type,"
				+ "allfeedback.attachment,"
				+ "allfeedback.followdate,"
				+ "allfeedback.Quote_send_date, "
				+ "allfeedback.currentdate, "
				+ "allfeedback.updatedBy "
				+ "from AllFeedback as allfeedback where allfeedback.AllLead.record_id =" + recordID + " order by allfeedback.feedbackid desc");
		List getjson = query.list();
		String getFeedback = UtilityClass.convertorJson(getjson);
		logger.info(getFeedback);
		session.flush();
		tx.commit();
		session.close();
		return getFeedback;
	}
	@Override
	public String getInquiry_type(String Id) 
	{
		StringBuffer sb = new StringBuffer(150);
		sb.append("SELECT subscriber_contact_details.inquiry_type ")
		  .append("FROM  subscriber_contact_details ")
		  .append("JOIN  ihp_processing ON (subscriber_contact_details.record_id = ihp_processing.que_id) ")
		  .append("JOIN  Lead_allsource ON (ihp_processing.record_id = Lead_allsource.record_id) ")
		  .append("WHERE Lead_allsource.record_id = " + Id)
		  .append(" AND subscriber_contact_details.inquiry_type='CORPORATE'");
		
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query sql = session.createSQLQuery(sb.toString());
		sql.setFetchSize(50);
		String query = (String) sql.uniqueResult();
		session.flush();
		tx.commit();
		session.close();
		return query;
	}
	public User getCallername(String username) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query ltquer = session.createQuery("select user from User as user where user.username= :username and user.status = 1 ORDER BY emp_firstname");
		ltquer.setParameter("username", username);
		User liform = (User) ltquer.uniqueResult();
		session.flush();
		tx.commit();
		session.close();
		return liform;
	}
	@Override
	public void assignLeadsToAnotherUser(String allID, String userName, String loginUser) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		for (String retval : allID.split(",")) {
			int id = Integer.parseInt(retval);
			logger.info(retval);
			AllLead allObjest = (AllLead) session.load(AllLead.class, id);
			allObjest.setCallername(userName);
			allObjest.setDistruby(loginUser);
			session.update(allObjest);
			Query query = session.createQuery("select allfeedback from AllFeedback as allfeedback where allfeedback.feedbackid = (select max(allfeedback.feedbackid) from AllFeedback as allfeedback where allfeedback.AllLead.record_id= " + id + ")");
			AllFeedback allFeedBackObjest = (AllFeedback) query.uniqueResult();
			AllFeedback newAllFeedBackObject = new AllFeedback(allFeedBackObjest);
			newAllFeedBackObject.setUpdatedBy(loginUser);
			newAllFeedBackObject.setCurrentdate(new Timestamp(new Date().getTime()));
			newAllFeedBackObject.setFeedbackid(0);
			Clob clob = Hibernate.createClob((loginUser + " assinged lead to " + userName));
			newAllFeedBackObject.setCloserremark(clob);
			session.save(newAllFeedBackObject);
		}
		session.flush();
		tx.commit();
		session.close();

	}
	public boolean addTRFeedback(TRFeedback trFeedback, Test_hdfc test_hdfc) {
		Session session = sessionFactory.openSession();
		try {
			Transaction tx = session.beginTransaction();
			session.save(trFeedback);
			session.flush();
			session.update(test_hdfc);
			session.flush();
			tx.commit();
		} catch (Exception e) {
			logger.info(e.getMessage());
			return false;
		} finally {
			session.close();
		}
		logger.info("data updated in TR feedback");
		return true;
	}
	
	public List<CorporateLead> listcorporateleadFollowUp(Date startdate, Date enddate,String callername)
	   { 
	      SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy");
	      String sdate = format.format(startdate);
	      String edate = format.format(enddate);
	     
	      Session session = sessionFactory.openSession();
	      StringBuffer query = new StringBuffer(1600);
	      query.append("SELECT "
	               + "LA.CLIENT_NAME \"fullName\",LA.DESIGNATION \"designation\",LA.MO_CORPORATE_ID \"mo_corporate_id\",LA.CONTACT_NO \"contactNo\",LA.EMAIL \"emailId\","
	               + "SCD.SOURCE \"source\",SCD.SOURCE_THROUGH \"sourceThrough\",LA.CITY \"city\",LA.COVERAGE_LOCATION \"coverage_location\","
	               + "LA.AGE \"age\",SCD.GENDER \"gender\",SCD.CREATED_BY \"createdBy\", SCD.INQUIRY_TYPE\"inquiry_type\","
	               + "SCD.REQUESTDATETIME \"createdDate\",SCD.QUERY \"query\",IP.RECORD_ID \"lmsRecordId\","
	               + "SCD.SOURCE_LANDINGPAGE \"sourceSite\",SCD.REFERER \"referer\",SCD.UTM_SOURCE \"utm_source\","
	               + "SCD.UTM_MEDIUM \"utm_medium\",SCD.UTM_CAMPAIGN \"utm_campaign\",SCD.UTM_TERM \"utm_term\",SCD.UTM_GROUP \"utm_group\",SCD.UTM_DEVICE \"utm_device\","
	               + "LA.LEAD_DATE \"leadDate\",LA.ASSIGN_DATE \"assignDate\",LA.SUB_STATUS \"substatus\", LA.FOLLOWUP_DATES \"followupDate\", LAF.CC \"cc\", LAF.SENDTO \"sendTo\", LAF.SUBJECT \"subject\", LAF.BODY \"body\","
	               + "LA.STATUS \"Status\",LA.LEAD_STATUS \"leadStatus\",LAF.VALID_INVALID \"ValidInvalid\",LAF.VALIIN_REASON \"ValidInvalidReason\",LAF.ENQUIRYSTATUS \"enquirystatus\",LAF.STATUS_REASON \"statusreason\",LAF.FOLLOWUP_TYPE \"followup_type\",LAF.NEXT_FOLLOWUP_TYPE \"next_followup_type\", SCD.OTPV \"otpv\""
	               + ",LA.NO_OF_FOLLOWUPS \"no_of_followups\",LA.COMPANY_NAME \"company_name\", LA.NO_OF_EMP \"no_of_emp\",LAF.FEEDBACK \"closerremark\",LAF.CORPORATE_PRODUCT \"product\",LAF.SUB_PRODUCT \"subproduct\",LA.CREATED_BY \"createdby\",LA.CALLER_NAME \"assignto\",LA.PKG_PITCHED \"pkg_pitched\",LAF.UPDATED_BY \"updatedBy\",LAF.CURRENT_DATE \"updatedDate\",LAF.CONTRACT_VALUE \"contract_value\""
	               + "FROM SUBSCRIBER_CONTACT_DETAILS SCD "
	               + "LEFT OUTER JOIN IHP_PROCESSING IP ON (SCD.RECORD_ID = IP.QUE_ID) "
	               + "LEFT OUTER JOIN LEAD_ALLSOURCE LA ON (LA.RECORD_ID = IP.RECORD_ID)"
	               + "LEFT OUTER JOIN (  select max(FEEDBACK_ID) FEEDBACK_ID, RECORD_ID from LEAD_ALLSOURCE_FEEDBACK GROUP BY RECORD_ID ) allfeedback1 ON  ( LA.RECORD_ID = allfeedback1.RECORD_ID) "
	               + "LEFT OUTER JOIN LEAD_ALLSOURCE_FEEDBACK LAF ON ( allfeedback1.FEEDBACK_ID = LAF.FEEDBACK_ID) WHERE "
	               + "SCD.INQUIRY_TYPE='CORPORATE' AND LA.SUB_STATUS NOT IN('Assign To UaeCorporate') AND LA.SUB_STATUS NOT IN('Assign To Insurance') AND ");
	     
	      query.append("(LA.FOLLOWUP_DATES BETWEEN to_date('" + sdate
	              + " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') AND " + "to_date('"
	              + edate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm'))");

	      if (callername != null && !callername.trim().isEmpty() && !callername.equalsIgnoreCase("all"))
	      {
	         query.append("AND (LA.CALLER_NAME = '" + callername + "') ");
	      }      
	      query.append(" AND LA.ENABLE=1 AND (LAF.STATUS_REASON! ='Duplicate Lead' OR LAF.STATUS_REASON ! ='Fake Lead' OR LAF.STATUS_REASON IS NULL) ORDER BY LA.RECORD_ID DESC");
	      Query sql = session.createSQLQuery(query.toString())
	               .addScalar("lmsRecordId", Hibernate.INTEGER).addScalar("fullName", Hibernate.STRING).addScalar("designation",Hibernate.STRING)
	               .addScalar("mo_corporate_id", Hibernate.INTEGER).addScalar("contactNo", Hibernate.STRING).addScalar("emailId", Hibernate.STRING)
	               .addScalar("source", Hibernate.STRING).addScalar("sourceThrough", Hibernate.STRING)
	               .addScalar("city", Hibernate.STRING).addScalar("coverage_location", Hibernate.STRING).addScalar("age", Hibernate.STRING)
	               .addScalar("gender", Hibernate.STRING).addScalar("createdby", Hibernate.STRING).addScalar("inquiry_type",Hibernate.STRING)
	               .addScalar("createdDate", Hibernate.TIMESTAMP).addScalar("query", Hibernate.STRING)
	               .addScalar("sourceSite", Hibernate.STRING).addScalar("referer", Hibernate.STRING)
	               .addScalar("utm_source", Hibernate.STRING).addScalar("utm_medium", Hibernate.STRING)
	               .addScalar("utm_campaign", Hibernate.STRING)
	               .addScalar("utm_group", Hibernate.STRING).addScalar("utm_device", Hibernate.STRING).addScalar("utm_term", Hibernate.STRING)
	               .addScalar("leadDate", Hibernate.TIMESTAMP).addScalar("assignDate" , Hibernate.TIMESTAMP)
	               .addScalar("substatus", Hibernate.STRING)
	               .addScalar("followupDate", Hibernate.TIMESTAMP).addScalar("cc", Hibernate.STRING).addScalar("sendTo", Hibernate.STRING).addScalar("subject", Hibernate.STRING).addScalar("body", Hibernate.STRING).addScalar("Status", Hibernate.STRING)
	               .addScalar("followup_type", Hibernate.STRING).addScalar("next_followup_type", Hibernate.STRING).addScalar("no_of_followups", Hibernate.INTEGER)
	               .addScalar("leadStatus", Hibernate.STRING)
	               .addScalar("ValidInvalid", Hibernate.STRING)
	               .addScalar("ValidInvalidReason", Hibernate.STRING)
	               .addScalar("enquirystatus", Hibernate.STRING)
	               .addScalar("statusreason", Hibernate.STRING)
	               .addScalar("otpv", Hibernate.STRING).addScalar("company_name", Hibernate.STRING)
	               .addScalar("no_of_emp", Hibernate.STRING)
	               .addScalar("product", Hibernate.STRING)
	               .addScalar("subproduct", Hibernate.STRING)
	               .addScalar("closerremark", Hibernate.STRING)
	               .addScalar("assignto", Hibernate.STRING) .addScalar("pkg_pitched", Hibernate.STRING).addScalar("updatedBy", Hibernate.STRING).addScalar("updatedDate", Hibernate.TIMESTAMP).addScalar("contract_value", Hibernate.INTEGER)
	               .setResultTransformer(Transformers.aliasToBean(CorporateLead.class));

	      sql.setFetchSize(50);
	      @SuppressWarnings("unchecked")
	      List<CorporateLead> query1 = (List<CorporateLead>) sql.list();
	      session.close();
	      return query1;
	   }
	@Override
	public List<String> EnquiryStatusData() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		String query = "select status,code from Ihp_Statusenquiry Order By status asc";
		@SuppressWarnings("unchecked")
		List<String> statusEnquiryList = this.sessionFactory.getCurrentSession().createSQLQuery(query).list();
		tx.commit();
		session.close();
		if(statusEnquiryList.size()>0)
			return statusEnquiryList;
		return null;
	}
	
	@Override
	public List<FollowupTypeMaster> listFollowupTypes() {	
		
	    Session session = sessionFactory.getCurrentSession();
	    Transaction tx = session.beginTransaction();
	    Criteria cr = session.createCriteria(FollowupTypeMaster.class);
	    cr.add(Restrictions.eq("enable", true));  
	    
	    ProjectionList projList = Projections.projectionList();
	    projList.add(Projections.property("followup_code"), "followup_code");
	    projList.add(Projections.property("followup_desc"), "followup_desc");
	    cr.setProjection(projList);
	    cr.setResultTransformer(Transformers.aliasToBean(PhcFollowupsMaster.class));
	    @SuppressWarnings("unchecked")
	    List<FollowupTypeMaster> allFollowupTypes = (List<FollowupTypeMaster>) cr.list();
	    session.flush();
		tx.commit();
		return allFollowupTypes;
	}
	
	@Override
	public List listCorpoMailIds() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query Sql = session.createSQLQuery("SELECT  EMP_EMAIL from IHP_EMPLOYEEPROFILE WHERE DEPARTMENT = 'CORPORATE' AND ENABLED =1 AND EMP_EMAIL IS NOT NULL");
		List emailIds =  Sql.list();
		tx.commit();
		session.close();
	    return emailIds;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public Integer getEquiryStatus(String enquiryStatus)
	{ 
	    String[] enquiryStatusVal= enquiryStatus.split(",");
		Session session = sessionFactory.getCurrentSession();
		Transaction tx = session.beginTransaction();
		Query query = session.createQuery("SELECT percentage FROM  StatusEnquiry WHERE status = '"+enquiryStatusVal[0]+"' AND department ='CORPORATE'");
		List<Integer>  percent = query.list();
		tx.commit();
		session.close();
		return Integer.parseInt(""+percent.get(0));
	}
	
	public List<CorporateLead> listEmpanelmentLeads(Date startdate, Date enddate, String callername,String deptUsersList,String distrName)
	   {
		  CRMUser user = (CRMUser) SecurityContextHolder.getContext()
				.getAuthentication().getPrincipal();
	      SimpleDateFormat format = new SimpleDateFormat("dd-MM-yy");
	      String sdate = format.format(startdate);
	      String edate = format.format(enddate);
	      Session session = sessionFactory.openSession();
	      StringBuffer query = new StringBuffer(1600);
	    /*  query.append("SELECT "
	               + "LA.CLIENT_NAME \"fullName\",LA.DESIGNATION \"designation\",LA.MO_CORPORATE_ID \"mo_corporate_id\",LA.CONTACT_NO \"contactNo\",LA.EMAIL \"emailId\","
	               + "SCD.SOURCE \"source\",SCD.SOURCE_THROUGH \"sourceThrough\",LA.CITY \"city\",LA.COVERAGE_LOCATION \"coverage_location\","
	               + "LA.AGE \"age\",SCD.GENDER \"gender\", SCD.INQUIRY_TYPE\"inquiry_type\","
	               + "SCD.REQUESTDATETIME \"createdDate\",SCD.QUERY \"query\",IP.RECORD_ID \"lmsRecordId\","
	               + "SCD.SOURCE_LANDINGPAGE \"sourceSite\",SCD.REFERER \"referer\",SCD.UTM_SOURCE \"utm_source\","
	               + "SCD.UTM_MEDIUM \"utm_medium\",SCD.UTM_CAMPAIGN \"utm_campaign\",SCD.UTM_TERM \"utm_term\",SCD.UTM_GROUP \"utm_group\",SCD.UTM_DEVICE \"utm_device\","
	               + "LA.LEAD_DATE \"leadDate\",LA.ASSIGN_DATE \"assignDate\",LAF.CURRENT_DATE \"updatedDate\",LA.SUB_STATUS \"substatus\", LA.FOLLOWUP_DATES \"followupDate\", LAF.CC \"cc\", LAF.SENDTO \"sendTo\", LAF.SUBJECT \"subject\", LAF.BODY \"body\","
	               + "LA.STATUS \"Status\",LA.LEAD_STATUS \"leadStatus\",LAF.VALID_INVALID \"ValidInvalid\",LAF.VALIIN_REASON \"ValidInvalidReason\",LAF.ENQUIRYSTATUS \"enquirystatus\",LAF.STATUS_REASON \"statusreason\",LAF.FOLLOWUP_TYPE \"followup_type\",LAF.NEXT_FOLLOWUP_TYPE \"next_followup_type\", SCD.OTPV \"otpv\""
	               + ",LA.NO_OF_FOLLOWUPS \"no_of_followups\",LA.COMPANY_NAME \"company_name\", LA.NO_OF_EMP \"no_of_emp\",LAF.FEEDBACK \"closerremark\",LAF.CORPORATE_PRODUCT \"product\",LAF.SUB_PRODUCT \"subproduct\",LA.CREATED_BY \"createdby\",LA.CALLER_NAME \"assignto\",LA.PKG_PITCHED \"pkg_pitched\",LAF.UPDATED_BY \"updatedBy\",LAF.CONTRACT_VALUE \"contract_value\""
	               + "FROM SUBSCRIBER_CONTACT_DETAILS SCD "
	               + "LEFT OUTER JOIN IHP_PROCESSING IP ON (SCD.RECORD_ID = IP.QUE_ID) "
	               + "LEFT OUTER JOIN LEAD_ALLSOURCE LA ON (LA.RECORD_ID = IP.RECORD_ID)"
	               + "LEFT OUTER JOIN ( select max(FEEDBACK_ID) FEEDBACK_ID, RECORD_ID from LEAD_ALLSOURCE_FEEDBACK GROUP BY RECORD_ID ) allfeedback1 ON  ( LA.RECORD_ID = allfeedback1.RECORD_ID) "
	               + "LEFT OUTER JOIN LEAD_ALLSOURCE_FEEDBACK LAF ON ( allfeedback1.FEEDBACK_ID = LAF.FEEDBACK_ID) WHERE "
	               + "LA.SUB_STATUS = 'Assign To Empanelment' OR LA.SUB_STATUS = 'Medical Tourism' OR LA.SUB_STATUS = 'MVT' OR LA.SOURCE = 'Quick Assistance_MVT' OR LA.SOURCE = 'Incoming Mobile' AND ");
*/
	      query.append("SELECT "
	               + "LA.CLIENT_NAME \"fullName\",LA.DESIGNATION \"designation\",LA.MO_CORPORATE_ID \"mo_corporate_id\",LA.CONTACT_NO \"contactNo\",LA.EMAIL \"emailId\","
	               + "SCD.SOURCE \"source\",SCD.SOURCE_THROUGH \"sourceThrough\",LA.CITY \"city\",LA.COVERAGE_LOCATION \"coverage_location\","
	               + "LA.AGE \"age\",SCD.GENDER \"gender\", SCD.INQUIRY_TYPE\"inquiry_type\","
	               + "SCD.REQUESTDATETIME \"createdDate\",SCD.QUERY \"query\",IP.RECORD_ID \"lmsRecordId\","
	               + "SCD.SOURCE_LANDINGPAGE \"sourceSite\",SCD.REFERER \"referer\",SCD.UTM_SOURCE \"utm_source\","
	               + "SCD.UTM_MEDIUM \"utm_medium\",SCD.UTM_CAMPAIGN \"utm_campaign\",SCD.UTM_TERM \"utm_term\",SCD.UTM_GROUP \"utm_group\",SCD.UTM_DEVICE \"utm_device\","
	               + "LA.LEAD_DATE \"leadDate\",LA.ASSIGN_DATE \"assignDate\",LAF.CURRENT_DATE \"updatedDate\",LA.SUB_STATUS \"substatus\", LA.FOLLOWUP_DATES \"followupDate\", LAF.CC \"cc\", LAF.SENDTO \"sendTo\", LAF.SUBJECT \"subject\", LAF.BODY \"body\","
	               + "LA.STATUS \"Status\",LA.LEAD_STATUS \"leadStatus\",LAF.VALID_INVALID \"ValidInvalid\",LAF.VALIIN_REASON \"ValidInvalidReason\",LAF.ENQUIRYSTATUS \"enquirystatus\",LAF.STATUS_REASON \"statusreason\",LAF.FOLLOWUP_TYPE \"followup_type\",LAF.NEXT_FOLLOWUP_TYPE \"next_followup_type\", SCD.OTPV \"otpv\""
	               + ",LA.NO_OF_FOLLOWUPS \"no_of_followups\",LA.COMPANY_NAME \"company_name\", LA.NO_OF_EMP \"no_of_emp\",LAF.FEEDBACK \"closerremark\",LAF.CORPORATE_PRODUCT \"product\",LAF.SUB_PRODUCT \"subproduct\",LA.CREATED_BY \"createdby\",LA.CALLER_NAME \"assignto\",LA.PKG_PITCHED \"pkg_pitched\",LAF.UPDATED_BY \"updatedBy\",LAF.CONTRACT_VALUE \"contract_value\""
	               + "FROM SUBSCRIBER_CONTACT_DETAILS SCD "
	               + "LEFT OUTER JOIN IHP_PROCESSING IP ON (SCD.RECORD_ID = IP.QUE_ID) "
	               + "LEFT OUTER JOIN LEAD_ALLSOURCE LA ON (LA.RECORD_ID = IP.RECORD_ID)"
	               + "LEFT OUTER JOIN ( select max(FEEDBACK_ID) FEEDBACK_ID, RECORD_ID from LEAD_ALLSOURCE_FEEDBACK GROUP BY RECORD_ID ) allfeedback1 ON  ( LA.RECORD_ID = allfeedback1.RECORD_ID) "
	               + "LEFT OUTER JOIN LEAD_ALLSOURCE_FEEDBACK LAF ON ( allfeedback1.FEEDBACK_ID = LAF.FEEDBACK_ID) WHERE "
	               + "(LA.SUB_STATUS = 'Assign To Empanelment' OR LA.SOURCE = 'Incoming Mobile') AND ");

	      
	      
	      
      
	      query.append("SCD.REQUESTDATETIME BETWEEN to_date('" + sdate + "','dd-MM-yy') "
	               + "AND to_date('" + edate + "', 'dd-MM-yy') ".intern());
	          
      	  if (callername != null && !callername.trim().isEmpty() && !callername.equalsIgnoreCase("all"))
  	      {
  	         query.append("AND (LA.CALLER_NAME = '" + callername + "' )");
  	      }  else if(user.getFirstName().equalsIgnoreCase(distrName)){
  		     query.append("AND (LA.CALLER_NAME NOT IN ('"+deptUsersList+"'))");
  	      }
      	  
	      query.append(" AND LA.ENABLE=1 ORDER BY LA.RECORD_ID DESC");
	      Query sql = session.createSQLQuery(query.toString())
	               .addScalar("lmsRecordId", Hibernate.INTEGER).addScalar("fullName", Hibernate.STRING).addScalar("designation",Hibernate.STRING)
	               .addScalar("mo_corporate_id", Hibernate.INTEGER).addScalar("contactNo", Hibernate.STRING).addScalar("emailId", Hibernate.STRING)
	               .addScalar("source", Hibernate.STRING).addScalar("sourceThrough", Hibernate.STRING)
	               .addScalar("city", Hibernate.STRING).addScalar("coverage_location", Hibernate.STRING).addScalar("age", Hibernate.STRING)
	               .addScalar("gender", Hibernate.STRING).addScalar("createdby", Hibernate.STRING).addScalar("inquiry_type",Hibernate.STRING)
	               .addScalar("createdDate").addScalar("query", Hibernate.STRING)
	               .addScalar("sourceSite", Hibernate.STRING).addScalar("referer", Hibernate.STRING)
	               .addScalar("utm_source", Hibernate.STRING).addScalar("utm_medium", Hibernate.STRING)
	               .addScalar("utm_campaign", Hibernate.STRING)
	               .addScalar("utm_group", Hibernate.STRING).addScalar("utm_device", Hibernate.STRING).addScalar("utm_term", Hibernate.STRING)
	               .addScalar("leadDate", Hibernate.TIMESTAMP).addScalar("assignDate" , Hibernate.TIMESTAMP).addScalar("updatedDate" , Hibernate.TIMESTAMP)
	               .addScalar("substatus", Hibernate.STRING)
	               .addScalar("followupDate", Hibernate.TIMESTAMP).addScalar("cc", Hibernate.STRING).addScalar("sendTo", Hibernate.STRING).addScalar("subject", Hibernate.STRING).addScalar("body", Hibernate.STRING).addScalar("Status", Hibernate.STRING)
	               .addScalar("followup_type", Hibernate.STRING).addScalar("next_followup_type", Hibernate.STRING).addScalar("no_of_followups", Hibernate.INTEGER)
	               .addScalar("leadStatus", Hibernate.STRING)
	               .addScalar("ValidInvalid", Hibernate.STRING)
	               .addScalar("ValidInvalidReason", Hibernate.STRING)
	               .addScalar("enquirystatus", Hibernate.STRING)
	               .addScalar("statusreason", Hibernate.STRING)
	               .addScalar("otpv", Hibernate.STRING).addScalar("company_name", Hibernate.STRING)
	               .addScalar("no_of_emp", Hibernate.STRING)
	               .addScalar("product", Hibernate.STRING)
	               .addScalar("subproduct", Hibernate.STRING)
	               .addScalar("closerremark", Hibernate.STRING)
	               .addScalar("assignto", Hibernate.STRING) .addScalar("pkg_pitched", Hibernate.STRING).addScalar("updatedBy", Hibernate.STRING).addScalar("contract_value", Hibernate.INTEGER)
	               .setResultTransformer(Transformers.aliasToBean(CorporateLead.class));

	      sql.setFetchSize(50);
	      @SuppressWarnings("unchecked")
	      List<CorporateLead> query1 = (List<CorporateLead>) sql.list();
	      session.close();
	      return query1;
	   }
	
	public List<CorporateLead> listMVTLeads(Date startdate, Date enddate, String callername,String deptUsersList,String distrName)
	   {
		  CRMUser user = (CRMUser) SecurityContextHolder.getContext()
				.getAuthentication().getPrincipal();
	      SimpleDateFormat format = new SimpleDateFormat("dd-MM-yy");
	      String sdate = format.format(startdate);
	      String edate = format.format(enddate);
	      Session session = sessionFactory.openSession();
	      StringBuffer query = new StringBuffer(1600);
	      query.append("SELECT "
	               + "LA.CLIENT_NAME \"fullName\",LA.DESIGNATION \"designation\",LA.MO_CORPORATE_ID \"mo_corporate_id\",LA.CONTACT_NO \"contactNo\",LA.EMAIL \"emailId\","
	               + "SCD.SOURCE \"source\",SCD.SOURCE_THROUGH \"sourceThrough\",LA.CITY \"city\",LA.COVERAGE_LOCATION \"coverage_location\","
	               + "LA.AGE \"age\",SCD.GENDER \"gender\", SCD.INQUIRY_TYPE\"inquiry_type\","
	               + "SCD.REQUESTDATETIME \"createdDate\",SCD.QUERY \"query\",IP.RECORD_ID \"lmsRecordId\","
	               + "SCD.SOURCE_LANDINGPAGE \"sourceSite\",SCD.REFERER \"referer\",SCD.UTM_SOURCE \"utm_source\","
	               + "SCD.UTM_MEDIUM \"utm_medium\",SCD.UTM_CAMPAIGN \"utm_campaign\",SCD.UTM_TERM \"utm_term\",SCD.UTM_GROUP \"utm_group\",SCD.UTM_DEVICE \"utm_device\","
	               + "LA.LEAD_DATE \"leadDate\",LA.ASSIGN_DATE \"assignDate\",LAF.CURRENT_DATE \"updatedDate\",LA.SUB_STATUS \"substatus\", LA.FOLLOWUP_DATES \"followupDate\", LAF.CC \"cc\", LAF.SENDTO \"sendTo\", LAF.SUBJECT \"subject\", LAF.BODY \"body\","
	               + "LA.STATUS \"Status\",LA.LEAD_STATUS \"leadStatus\",LAF.VALID_INVALID \"ValidInvalid\",LAF.VALIIN_REASON \"ValidInvalidReason\",LAF.ENQUIRYSTATUS \"enquirystatus\",LAF.STATUS_REASON \"statusreason\",LAF.FOLLOWUP_TYPE \"followup_type\",LAF.NEXT_FOLLOWUP_TYPE \"next_followup_type\", SCD.OTPV \"otpv\""
	               + ",LA.NO_OF_FOLLOWUPS \"no_of_followups\",LA.COMPANY_NAME \"company_name\", LA.NO_OF_EMP \"no_of_emp\",LAF.FEEDBACK \"closerremark\",LAF.CORPORATE_PRODUCT \"product\",LAF.SUB_PRODUCT \"subproduct\",LA.CREATED_BY \"createdby\",LA.CALLER_NAME \"assignto\",LA.PKG_PITCHED \"pkg_pitched\",LAF.UPDATED_BY \"updatedBy\",LAF.CONTRACT_VALUE \"contract_value\""
	               + "FROM SUBSCRIBER_CONTACT_DETAILS SCD "
	               + "LEFT OUTER JOIN IHP_PROCESSING IP ON (SCD.RECORD_ID = IP.QUE_ID) "
	               + "LEFT OUTER JOIN LEAD_ALLSOURCE LA ON (LA.RECORD_ID = IP.RECORD_ID)"
	               + "LEFT OUTER JOIN ( select max(FEEDBACK_ID) FEEDBACK_ID, RECORD_ID from LEAD_ALLSOURCE_FEEDBACK GROUP BY RECORD_ID ) allfeedback1 ON  ( LA.RECORD_ID = allfeedback1.RECORD_ID) "
	               + "LEFT OUTER JOIN LEAD_ALLSOURCE_FEEDBACK LAF ON ( allfeedback1.FEEDBACK_ID = LAF.FEEDBACK_ID) WHERE "
	               + "(LA.SUB_STATUS = 'Medical Tourism' OR LA.SUB_STATUS = 'MVT' OR LA.SOURCE = 'Quick Assistance_MVT') AND ");
	      
	      query.append("SCD.REQUESTDATETIME BETWEEN to_date('" + sdate + "','dd-MM-yy') "
	               + "AND to_date('" + edate + "', 'dd-MM-yy') ".intern());
	          
      	  if (callername != null && !callername.trim().isEmpty() && !callername.equalsIgnoreCase("all"))
  	      {
  	         query.append("AND (LA.CALLER_NAME = '" + callername + "' )");
  	      }  else if(user.getFirstName().equalsIgnoreCase(distrName)){
  		     query.append("AND (LA.CALLER_NAME NOT IN ('"+deptUsersList+"'))");
  	      }
      	  
	      query.append(" AND LA.ENABLE=1 ORDER BY LA.RECORD_ID DESC");
	      Query sql = session.createSQLQuery(query.toString())
	               .addScalar("lmsRecordId", Hibernate.INTEGER).addScalar("fullName", Hibernate.STRING).addScalar("designation",Hibernate.STRING)
	               .addScalar("mo_corporate_id", Hibernate.INTEGER).addScalar("contactNo", Hibernate.STRING).addScalar("emailId", Hibernate.STRING)
	               .addScalar("source", Hibernate.STRING).addScalar("sourceThrough", Hibernate.STRING)
	               .addScalar("city", Hibernate.STRING).addScalar("coverage_location", Hibernate.STRING).addScalar("age", Hibernate.STRING)
	               .addScalar("gender", Hibernate.STRING).addScalar("createdby", Hibernate.STRING).addScalar("inquiry_type",Hibernate.STRING)
	               .addScalar("createdDate").addScalar("query", Hibernate.STRING)
	               .addScalar("sourceSite", Hibernate.STRING).addScalar("referer", Hibernate.STRING)
	               .addScalar("utm_source", Hibernate.STRING).addScalar("utm_medium", Hibernate.STRING)
	               .addScalar("utm_campaign", Hibernate.STRING)
	               .addScalar("utm_group", Hibernate.STRING).addScalar("utm_device", Hibernate.STRING).addScalar("utm_term", Hibernate.STRING)
	               .addScalar("leadDate", Hibernate.TIMESTAMP).addScalar("assignDate" , Hibernate.TIMESTAMP).addScalar("updatedDate" , Hibernate.TIMESTAMP)
	               .addScalar("substatus", Hibernate.STRING)
	               .addScalar("followupDate", Hibernate.TIMESTAMP).addScalar("cc", Hibernate.STRING).addScalar("sendTo", Hibernate.STRING).addScalar("subject", Hibernate.STRING).addScalar("body", Hibernate.STRING).addScalar("Status", Hibernate.STRING)
	               .addScalar("followup_type", Hibernate.STRING).addScalar("next_followup_type", Hibernate.STRING).addScalar("no_of_followups", Hibernate.INTEGER)
	               .addScalar("leadStatus", Hibernate.STRING)
	               .addScalar("ValidInvalid", Hibernate.STRING)
	               .addScalar("ValidInvalidReason", Hibernate.STRING)
	               .addScalar("enquirystatus", Hibernate.STRING)
	               .addScalar("statusreason", Hibernate.STRING)
	               .addScalar("otpv", Hibernate.STRING).addScalar("company_name", Hibernate.STRING)
	               .addScalar("no_of_emp", Hibernate.STRING)
	               .addScalar("product", Hibernate.STRING)
	               .addScalar("subproduct", Hibernate.STRING)
	               .addScalar("closerremark", Hibernate.STRING)
	               .addScalar("assignto", Hibernate.STRING) .addScalar("pkg_pitched", Hibernate.STRING).addScalar("updatedBy", Hibernate.STRING).addScalar("contract_value", Hibernate.INTEGER)
	               .setResultTransformer(Transformers.aliasToBean(CorporateLead.class));

	      sql.setFetchSize(50);
	      @SuppressWarnings("unchecked")
	      List<CorporateLead> query1 = (List<CorporateLead>) sql.list();
	      session.close();
	      return query1;
	   }
	
	@Override
	public List<CorporateLead> getlistEmpanelmentleadFollowUp(Date startdate,
			Date enddate, String callername) {
	    SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy");
	      String sdate = format.format(startdate);
	      String edate = format.format(enddate);
	     
	      Session session = sessionFactory.openSession();
	      StringBuffer query = new StringBuffer(1600);
	     
	      query.append("SELECT "
	               + "LA.CLIENT_NAME \"fullName\",LA.DESIGNATION \"designation\",LA.MO_CORPORATE_ID \"mo_corporate_id\",LA.CONTACT_NO \"contactNo\",LA.EMAIL \"emailId\","
	               + "SCD.SOURCE \"source\",SCD.SOURCE_THROUGH \"sourceThrough\",LA.CITY \"city\",LA.COVERAGE_LOCATION \"coverage_location\","
	               + "LA.AGE \"age\",SCD.GENDER \"gender\",SCD.CREATED_BY \"createdBy\", SCD.INQUIRY_TYPE\"inquiry_type\","
	               + "SCD.REQUESTDATETIME \"createdDate\",SCD.QUERY \"query\",IP.RECORD_ID \"lmsRecordId\","
	               + "SCD.SOURCE_LANDINGPAGE \"sourceSite\",SCD.REFERER \"referer\",SCD.UTM_SOURCE \"utm_source\","
	               + "SCD.UTM_MEDIUM \"utm_medium\",SCD.UTM_CAMPAIGN \"utm_campaign\",SCD.UTM_TERM \"utm_term\",SCD.UTM_GROUP \"utm_group\",SCD.UTM_DEVICE \"utm_device\","
	               + "LA.LEAD_DATE \"leadDate\",LA.ASSIGN_DATE \"assignDate\",LA.SUB_STATUS \"substatus\", LAF.FOLLOWUP_DATES \"followupDate\", LAF.CC \"cc\", LAF.SENDTO \"sendTo\", LAF.SUBJECT \"subject\", LAF.BODY \"body\","
	               + "LA.STATUS \"Status\",LA.LEAD_STATUS \"leadStatus\",LAF.VALID_INVALID \"ValidInvalid\",LAF.VALIIN_REASON \"ValidInvalidReason\",LAF.ENQUIRYSTATUS \"enquirystatus\",LAF.STATUS_REASON \"statusreason\",LAF.FOLLOWUP_TYPE \"followup_type\",LAF.NEXT_FOLLOWUP_TYPE \"next_followup_type\", SCD.OTPV \"otpv\""
	               + ",LA.NO_OF_FOLLOWUPS \"no_of_followups\",LA.COMPANY_NAME \"company_name\", LA.NO_OF_EMP \"no_of_emp\",LAF.FEEDBACK \"closerremark\",LAF.CORPORATE_PRODUCT \"product\",LAF.SUB_PRODUCT \"subproduct\",LA.CREATED_BY \"createdby\",LA.CALLER_NAME \"assignto\",LA.PKG_PITCHED \"pkg_pitched\",LAF.UPDATED_BY \"updatedBy\",LAF.CURRENT_DATE \"updatedDate\",LAF.CONTRACT_VALUE \"contract_value\""
	               + "FROM SUBSCRIBER_CONTACT_DETAILS SCD "
	               + "LEFT OUTER JOIN IHP_PROCESSING IP ON (SCD.RECORD_ID = IP.QUE_ID) "
	               + "LEFT OUTER JOIN LEAD_ALLSOURCE LA ON (LA.RECORD_ID = IP.RECORD_ID)"
	               + "LEFT OUTER JOIN (  select max(FEEDBACK_ID) FEEDBACK_ID, RECORD_ID from LEAD_ALLSOURCE_FEEDBACK GROUP BY RECORD_ID ) allfeedback1 ON  ( LA.RECORD_ID = allfeedback1.RECORD_ID) "
	               + "LEFT OUTER JOIN LEAD_ALLSOURCE_FEEDBACK LAF ON ( allfeedback1.FEEDBACK_ID = LAF.FEEDBACK_ID) WHERE "
	               + "SCD.INQUIRY_TYPE='CORPORATE' AND LA.SUB_STATUS NOT IN('Assign To Corporate Sales') AND LA.SUB_STATUS NOT IN('Assign To UaeCorporate') AND ");
	 
	      query.append("(LA.FOLLOWUP_DATES BETWEEN to_date('" + sdate
	              + " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') AND " + "to_date('"
	              + edate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm'))");

	      if (callername != null && !callername.trim().isEmpty() && !callername.equalsIgnoreCase("all"))
	      {
	         query.append("AND (LA.CALLER_NAME = '" + callername + "') ");
	      }      
	      query.append(" AND LA.ENABLE=1 AND (LAF.STATUS_REASON! ='Duplicate Lead' OR LAF.STATUS_REASON ! ='Fake Lead' OR LAF.STATUS_REASON IS NULL) ORDER BY LA.RECORD_ID DESC");
	     
	      
	      Query sql = session.createSQLQuery(query.toString())
	               .addScalar("lmsRecordId", Hibernate.INTEGER).addScalar("fullName", Hibernate.STRING).addScalar("designation",Hibernate.STRING)
	               .addScalar("mo_corporate_id", Hibernate.INTEGER).addScalar("contactNo", Hibernate.STRING).addScalar("emailId", Hibernate.STRING)
	               .addScalar("source", Hibernate.STRING).addScalar("sourceThrough", Hibernate.STRING)
	               .addScalar("city", Hibernate.STRING).addScalar("coverage_location", Hibernate.STRING).addScalar("age", Hibernate.STRING)
	               .addScalar("gender", Hibernate.STRING).addScalar("createdby", Hibernate.STRING).addScalar("inquiry_type",Hibernate.STRING)
	               .addScalar("createdDate", Hibernate.TIMESTAMP).addScalar("query", Hibernate.STRING)
	               .addScalar("sourceSite", Hibernate.STRING).addScalar("referer", Hibernate.STRING)
	               .addScalar("utm_source", Hibernate.STRING).addScalar("utm_medium", Hibernate.STRING)
	               .addScalar("utm_campaign", Hibernate.STRING)
	               .addScalar("utm_group", Hibernate.STRING).addScalar("utm_device", Hibernate.STRING).addScalar("utm_term", Hibernate.STRING)
	               .addScalar("leadDate", Hibernate.TIMESTAMP).addScalar("assignDate" , Hibernate.TIMESTAMP)
	               .addScalar("substatus", Hibernate.STRING)
	               .addScalar("followupDate", Hibernate.TIMESTAMP).addScalar("cc", Hibernate.STRING).addScalar("sendTo", Hibernate.STRING).addScalar("subject", Hibernate.STRING).addScalar("body", Hibernate.STRING).addScalar("Status", Hibernate.STRING)
	               .addScalar("followup_type", Hibernate.STRING).addScalar("next_followup_type", Hibernate.STRING).addScalar("no_of_followups", Hibernate.INTEGER)
	               .addScalar("leadStatus", Hibernate.STRING)
	               .addScalar("ValidInvalid", Hibernate.STRING)
	               .addScalar("ValidInvalidReason", Hibernate.STRING)
	               .addScalar("enquirystatus", Hibernate.STRING)
	               .addScalar("statusreason", Hibernate.STRING)
	               .addScalar("otpv", Hibernate.STRING).addScalar("company_name", Hibernate.STRING)
	               .addScalar("no_of_emp", Hibernate.STRING)
	               .addScalar("product", Hibernate.STRING)
	               .addScalar("subproduct", Hibernate.STRING)
	               .addScalar("closerremark", Hibernate.STRING)
	               .addScalar("assignto", Hibernate.STRING) .addScalar("pkg_pitched", Hibernate.STRING).addScalar("updatedBy", Hibernate.STRING).addScalar("updatedDate", Hibernate.TIMESTAMP).addScalar("contract_value", Hibernate.INTEGER)
	               .setResultTransformer(Transformers.aliasToBean(CorporateLead.class));

	      sql.setFetchSize(50);
	      @SuppressWarnings("unchecked")
	      List<CorporateLead> query1 = (List<CorporateLead>) sql.list();
	      session.close();
	      return query1;
	}
	
	@Override
	public TreeMap<String, String> listEmpUname(String department) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		String ltquer;
		if( department != null && !department.isEmpty())
		{
			ltquer = "select ihpemp.emp_firstname, ihpemp.emp_uname from IhpEmp as ihpemp where ihpemp.status = 1 and ihpemp.department='"+department+"'  and ihpemp.emp_firstname is not null ORDER BY emp_firstname";
		}
		else
		{
			ltquer = "select ihpemp.emp_firstname, ihpemp.emp_uname from IhpEmp as ihpemp where ihpemp.status = 1 and ihpemp.emp_firstname is not null ORDER BY emp_firstname";
		}
		
		List<List<Object>> permission = session.createQuery(ltquer).setResultTransformer(Transformers.TO_LIST).list();
		HashMap<String,String> map= new HashMap<String,String>();
		for(List<Object> x: permission){ 
		     map.put((String) x.get(0),(String)x.get(1));
		}
		session.flush();

		tx.commit();
		session.close();
		
		return new TreeMap<String, String>(map);
	}

	
	@SuppressWarnings("unchecked")
	@Override
	public Integer getFollowUpCount(int id) {
		Session session = sessionFactory.getCurrentSession();
		Transaction tx = session.beginTransaction();
		Query countquery = session.createSQLQuery("SELECT NO_OF_FOLLOWUPS FROM  LEAD_ALLSOURCE WHERE RECORD_ID = '"+id+"'");
		List<Integer>  follUpCount = countquery.list();
		tx.commit();
		session.close();
		Integer followUpCount = 0;
		if(follUpCount.get(0)!= null){
			followUpCount = Integer.parseInt(""+follUpCount.get(0));
		}
		logger.info("followUpCount :: "+followUpCount);
		return followUpCount;
	}
	   
	   public List<CorporateLead> listuaecorporatelead(Date startdate, Date enddate, String callername,String deptUsersList,String distrName)
	   {
		    SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy");
		      String sdate = format.format(startdate);
		      String edate = format.format(enddate);
		     
		      Session session = sessionFactory.openSession();
		      StringBuffer query = new StringBuffer(1600);
		      query.append("SELECT "
		               + "LA.CLIENT_NAME \"fullName\",LA.DESIGNATION \"designation\",LA.MO_CORPORATE_ID \"mo_corporate_id\",LA.CONTACT_NO \"contactNo\",LA.EMAIL \"emailId\","
		               + "SCD.SOURCE \"source\",SCD.SOURCE_THROUGH \"sourceThrough\",LA.CITY \"city\",LA.COVERAGE_LOCATION \"coverage_location\","
		               + "LA.AGE \"age\",SCD.GENDER \"gender\",SCD.CREATED_BY \"createdBy\", SCD.INQUIRY_TYPE\"inquiry_type\","
		               + "SCD.REQUESTDATETIME \"createdDate\",SCD.QUERY \"query\",IP.RECORD_ID \"lmsRecordId\","
		               + "SCD.SOURCE_LANDINGPAGE \"sourceSite\",SCD.REFERER \"referer\",SCD.UTM_SOURCE \"utm_source\","
		               + "SCD.UTM_MEDIUM \"utm_medium\",SCD.UTM_CAMPAIGN \"utm_campaign\",SCD.UTM_TERM \"utm_term\",SCD.UTM_GROUP \"utm_group\",SCD.UTM_DEVICE \"utm_device\","
		               + "LA.LEAD_DATE \"leadDate\",LA.ASSIGN_DATE \"assignDate\",LA.SUB_STATUS \"substatus\", LAF.FOLLOWUP_DATES \"followupDate\", LAF.CC \"cc\", LAF.SENDTO \"sendTo\", LAF.SUBJECT \"subject\", LAF.BODY \"body\","
		               + "LA.STATUS \"Status\",LA.LEAD_STATUS \"leadStatus\",LAF.VALID_INVALID \"ValidInvalid\",LAF.VALIIN_REASON \"ValidInvalidReason\",LAF.ENQUIRYSTATUS \"enquirystatus\",LAF.STATUS_REASON \"statusreason\",LAF.FOLLOWUP_TYPE \"followup_type\",LAF.NEXT_FOLLOWUP_TYPE \"next_followup_type\", SCD.OTPV \"otpv\""
		               + ",LA.NO_OF_FOLLOWUPS \"no_of_followups\",LA.COMPANY_NAME \"company_name\", LA.NO_OF_EMP \"no_of_emp\",LAF.FEEDBACK \"closerremark\",LAF.CORPORATE_PRODUCT \"product\",LAF.SUB_PRODUCT \"subproduct\",LA.CREATED_BY \"createdby\",LA.CALLER_NAME \"assignto\",LA.PKG_PITCHED \"pkg_pitched\",LAF.UPDATED_BY \"updatedBy\",LAF.CURRENT_DATE \"updatedDate\",LAF.CONTRACT_VALUE \"contract_value\""
		               + "FROM SUBSCRIBER_CONTACT_DETAILS SCD "
		               + "LEFT OUTER JOIN IHP_PROCESSING IP ON (SCD.RECORD_ID = IP.QUE_ID) "
		               + "LEFT OUTER JOIN LEAD_ALLSOURCE LA ON (LA.RECORD_ID = IP.RECORD_ID)"
		               + "LEFT OUTER JOIN (  select max(FEEDBACK_ID) FEEDBACK_ID, RECORD_ID from LEAD_ALLSOURCE_FEEDBACK GROUP BY RECORD_ID ) allfeedback1 ON  ( LA.RECORD_ID = allfeedback1.RECORD_ID) "
		               + "LEFT OUTER JOIN LEAD_ALLSOURCE_FEEDBACK LAF ON ( allfeedback1.FEEDBACK_ID = LAF.FEEDBACK_ID) WHERE "
		               + "SCD.INQUIRY_TYPE='CORPORATE' AND LA.SUB_STATUS NOT IN('Assign To Corporate Sales') AND LA.SUB_STATUS NOT IN('Assign To Insurance') AND ");
		     
		      query.append("(LA.FOLLOWUP_DATES BETWEEN to_date('" + sdate
		              + " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') AND " + "to_date('"
		              + edate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm'))");

		      if (callername != null && !callername.trim().isEmpty() && !callername.equalsIgnoreCase("all"))
		      {
		         query.append("AND (LA.CALLER_NAME = '" + callername + "') ");
		      }      
		      query.append(" AND LA.ENABLE=1 AND (LAF.STATUS_REASON! ='Duplicate Lead' OR LAF.STATUS_REASON ! ='Fake Lead' OR LAF.STATUS_REASON IS NULL) ORDER BY LA.RECORD_ID DESC");
		      Query sql = session.createSQLQuery(query.toString())
		               .addScalar("lmsRecordId", Hibernate.INTEGER).addScalar("fullName", Hibernate.STRING).addScalar("designation",Hibernate.STRING)
		               .addScalar("mo_corporate_id", Hibernate.INTEGER).addScalar("contactNo", Hibernate.STRING).addScalar("emailId", Hibernate.STRING)
		               .addScalar("source", Hibernate.STRING).addScalar("sourceThrough", Hibernate.STRING)
		               .addScalar("city", Hibernate.STRING).addScalar("coverage_location", Hibernate.STRING).addScalar("age", Hibernate.STRING)
		               .addScalar("gender", Hibernate.STRING).addScalar("createdby", Hibernate.STRING).addScalar("inquiry_type",Hibernate.STRING)
		               .addScalar("createdDate", Hibernate.TIMESTAMP).addScalar("query", Hibernate.STRING)
		               .addScalar("sourceSite", Hibernate.STRING).addScalar("referer", Hibernate.STRING)
		               .addScalar("utm_source", Hibernate.STRING).addScalar("utm_medium", Hibernate.STRING)
		               .addScalar("utm_campaign", Hibernate.STRING)
		               .addScalar("utm_group", Hibernate.STRING).addScalar("utm_device", Hibernate.STRING).addScalar("utm_term", Hibernate.STRING)
		               .addScalar("leadDate", Hibernate.TIMESTAMP).addScalar("assignDate" , Hibernate.TIMESTAMP)
		               .addScalar("substatus", Hibernate.STRING)
		               .addScalar("followupDate", Hibernate.TIMESTAMP).addScalar("cc", Hibernate.STRING).addScalar("sendTo", Hibernate.STRING).addScalar("subject", Hibernate.STRING).addScalar("body", Hibernate.STRING).addScalar("Status", Hibernate.STRING)
		               .addScalar("followup_type", Hibernate.STRING).addScalar("next_followup_type", Hibernate.STRING).addScalar("no_of_followups", Hibernate.INTEGER)
		               .addScalar("leadStatus", Hibernate.STRING)
		               .addScalar("ValidInvalid", Hibernate.STRING)
		               .addScalar("ValidInvalidReason", Hibernate.STRING)
		               .addScalar("enquirystatus", Hibernate.STRING)
		               .addScalar("statusreason", Hibernate.STRING)
		               .addScalar("otpv", Hibernate.STRING).addScalar("company_name", Hibernate.STRING)
		               .addScalar("no_of_emp", Hibernate.STRING)
		               .addScalar("product", Hibernate.STRING)
		               .addScalar("subproduct", Hibernate.STRING)
		               .addScalar("closerremark", Hibernate.STRING)
		               .addScalar("assignto", Hibernate.STRING) .addScalar("pkg_pitched", Hibernate.STRING).addScalar("updatedBy", Hibernate.STRING).addScalar("updatedDate", Hibernate.TIMESTAMP).addScalar("contract_value", Hibernate.INTEGER)
		               .setResultTransformer(Transformers.aliasToBean(CorporateLead.class));

		      sql.setFetchSize(50);
		      @SuppressWarnings("unchecked")
		      List<CorporateLead> query1 = (List<CorporateLead>) sql.list();
		      session.close();
		      return query1;
		}

	@Override
	public List<CorporateLead> getlistUaecorporateleadFollowUp(Date startdate,
			Date enddate, String callername) {
	    SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy");
	      String sdate = format.format(startdate);
	      String edate = format.format(enddate);
	     
	      Session session = sessionFactory.openSession();
	      StringBuffer query = new StringBuffer(1600);
	      query.append("SELECT "
	               + "LA.CLIENT_NAME \"fullName\",LA.DESIGNATION \"designation\",LA.MO_CORPORATE_ID \"mo_corporate_id\",LA.CONTACT_NO \"contactNo\",LA.EMAIL \"emailId\","
	               + "SCD.SOURCE \"source\",SCD.SOURCE_THROUGH \"sourceThrough\",LA.CITY \"city\",LA.COVERAGE_LOCATION \"coverage_location\","
	               + "LA.AGE \"age\",SCD.GENDER \"gender\",SCD.CREATED_BY \"createdBy\", SCD.INQUIRY_TYPE\"inquiry_type\","
	               + "SCD.REQUESTDATETIME \"createdDate\",SCD.QUERY \"query\",IP.RECORD_ID \"lmsRecordId\","
	               + "SCD.SOURCE_LANDINGPAGE \"sourceSite\",SCD.REFERER \"referer\",SCD.UTM_SOURCE \"utm_source\","
	               + "SCD.UTM_MEDIUM \"utm_medium\",SCD.UTM_CAMPAIGN \"utm_campaign\",SCD.UTM_TERM \"utm_term\",SCD.UTM_GROUP \"utm_group\",SCD.UTM_DEVICE \"utm_device\","
	               + "LA.LEAD_DATE \"leadDate\",LA.ASSIGN_DATE \"assignDate\",LA.SUB_STATUS \"substatus\", LAF.FOLLOWUP_DATES \"followupDate\", LAF.CC \"cc\", LAF.SENDTO \"sendTo\", LAF.SUBJECT \"subject\", LAF.BODY \"body\","
	               + "LA.STATUS \"Status\",LA.LEAD_STATUS \"leadStatus\",LAF.VALID_INVALID \"ValidInvalid\",LAF.VALIIN_REASON \"ValidInvalidReason\",LAF.ENQUIRYSTATUS \"enquirystatus\",LAF.STATUS_REASON \"statusreason\",LAF.FOLLOWUP_TYPE \"followup_type\",LAF.NEXT_FOLLOWUP_TYPE \"next_followup_type\", SCD.OTPV \"otpv\""
	               + ",LA.NO_OF_FOLLOWUPS \"no_of_followups\",LA.COMPANY_NAME \"company_name\", LA.NO_OF_EMP \"no_of_emp\",LAF.FEEDBACK \"closerremark\",LAF.CORPORATE_PRODUCT \"product\",LAF.SUB_PRODUCT \"subproduct\",LA.CREATED_BY \"createdby\",LA.CALLER_NAME \"assignto\",LA.PKG_PITCHED \"pkg_pitched\",LAF.UPDATED_BY \"updatedBy\",LAF.CURRENT_DATE \"updatedDate\",LAF.CONTRACT_VALUE \"contract_value\""
	               + "FROM SUBSCRIBER_CONTACT_DETAILS SCD "
	               + "LEFT OUTER JOIN IHP_PROCESSING IP ON (SCD.RECORD_ID = IP.QUE_ID) "
	               + "LEFT OUTER JOIN LEAD_ALLSOURCE LA ON (LA.RECORD_ID = IP.RECORD_ID)"
	               + "LEFT OUTER JOIN (  select max(FEEDBACK_ID) FEEDBACK_ID, RECORD_ID from LEAD_ALLSOURCE_FEEDBACK GROUP BY RECORD_ID ) allfeedback1 ON  ( LA.RECORD_ID = allfeedback1.RECORD_ID) "
	               + "LEFT OUTER JOIN LEAD_ALLSOURCE_FEEDBACK LAF ON ( allfeedback1.FEEDBACK_ID = LAF.FEEDBACK_ID) WHERE "
	               + "SCD.INQUIRY_TYPE='CORPORATE' AND LA.SUB_STATUS NOT IN('Assign To Corporate Sales') AND LA.SUB_STATUS NOT IN('Assign To Insurance') AND "
	     		   + "SCD.IP NOT IN ('202.71.142.42','115.113.153.154','157.33.198.174','49.35.249.154','106.79.185.254','157.33.156.241','49.35.50.26','115.113.153.200') OR SCD.IP is null AND ");

	      query.append("(LA.FOLLOWUP_DATES BETWEEN to_date('" + sdate
	              + " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') AND " + "to_date('"
	              + edate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm'))");

	      if (callername != null && !callername.trim().isEmpty() && !callername.equalsIgnoreCase("all"))
	      {
	         query.append("AND (LA.CALLER_NAME = '" + callername + "') ");
	      }      
	      query.append(" AND LA.ENABLE=1 AND (LAF.STATUS_REASON! ='Duplicate Lead' OR LAF.STATUS_REASON ! ='Fake Lead' OR LAF.STATUS_REASON IS NULL) ORDER BY LA.RECORD_ID DESC");
	      Query sql = session.createSQLQuery(query.toString())
	               .addScalar("lmsRecordId", Hibernate.INTEGER).addScalar("fullName", Hibernate.STRING).addScalar("designation",Hibernate.STRING)
	               .addScalar("mo_corporate_id", Hibernate.INTEGER).addScalar("contactNo", Hibernate.STRING).addScalar("emailId", Hibernate.STRING)
	               .addScalar("source", Hibernate.STRING).addScalar("sourceThrough", Hibernate.STRING)
	               .addScalar("city", Hibernate.STRING).addScalar("coverage_location", Hibernate.STRING).addScalar("age", Hibernate.STRING)
	               .addScalar("gender", Hibernate.STRING).addScalar("createdby", Hibernate.STRING).addScalar("inquiry_type",Hibernate.STRING)
	               .addScalar("createdDate", Hibernate.TIMESTAMP).addScalar("query", Hibernate.STRING)
	               .addScalar("sourceSite", Hibernate.STRING).addScalar("referer", Hibernate.STRING)
	               .addScalar("utm_source", Hibernate.STRING).addScalar("utm_medium", Hibernate.STRING)
	               .addScalar("utm_campaign", Hibernate.STRING)
	               .addScalar("utm_group", Hibernate.STRING).addScalar("utm_device", Hibernate.STRING).addScalar("utm_term", Hibernate.STRING)
	               .addScalar("leadDate", Hibernate.TIMESTAMP).addScalar("assignDate" , Hibernate.TIMESTAMP)
	               .addScalar("substatus", Hibernate.STRING)
	               .addScalar("followupDate", Hibernate.TIMESTAMP).addScalar("cc", Hibernate.STRING).addScalar("sendTo", Hibernate.STRING).addScalar("subject", Hibernate.STRING).addScalar("body", Hibernate.STRING).addScalar("Status", Hibernate.STRING)
	               .addScalar("followup_type", Hibernate.STRING).addScalar("next_followup_type", Hibernate.STRING).addScalar("no_of_followups", Hibernate.INTEGER)
	               .addScalar("leadStatus", Hibernate.STRING)
	               .addScalar("ValidInvalid", Hibernate.STRING)
	               .addScalar("ValidInvalidReason", Hibernate.STRING)
	               .addScalar("enquirystatus", Hibernate.STRING)
	               .addScalar("statusreason", Hibernate.STRING)
	               .addScalar("otpv", Hibernate.STRING).addScalar("company_name", Hibernate.STRING)
	               .addScalar("no_of_emp", Hibernate.STRING)
	               .addScalar("product", Hibernate.STRING)
	               .addScalar("subproduct", Hibernate.STRING)
	               .addScalar("closerremark", Hibernate.STRING)
	               .addScalar("assignto", Hibernate.STRING) .addScalar("pkg_pitched", Hibernate.STRING).addScalar("updatedBy", Hibernate.STRING).addScalar("updatedDate", Hibernate.TIMESTAMP).addScalar("contract_value", Hibernate.INTEGER)
	               .setResultTransformer(Transformers.aliasToBean(CorporateLead.class));

	      sql.setFetchSize(50);
	      @SuppressWarnings("unchecked")
	      List<CorporateLead> query1 = (List<CorporateLead>) sql.list();
	      session.close();
	      return query1;
	}
	@Override
	public TreeMap<String, String> getEmpanelmentEmpList() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
	    
	      String query = "Select Emp_Firstname as empFirstName from Ihp_Employeeprofile where Department='EMPANELMENT'";
	      @SuppressWarnings("unchecked")
			TreeMap<String, String> empanelmentEmpList = (TreeMap<String, String>) this.sessionFactory.getCurrentSession().createSQLQuery(query).list();
			tx.commit();
			session.close();
			if(empanelmentEmpList.size()>0)
				return empanelmentEmpList;
			return null;
	}

	@Override
	public List<ClobAllLead> getCorporateHistory(String emailid, String mobno, String recordId, String cname) {
		
		Session session = sessionFactory.openSession();
	      int recNo = 0;
	      CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	      if(emailid == null || emailid.trim().length() == 0)
	      {
		      emailid = null;
	      }
	      if(cname == null || cname.trim().length() == 0)
	      {
	    	  cname = null;
	      }
	      if(mobno == null || mobno.trim().length() == 0)
	      {
		      mobno = null;
	      }
	      if(recordId != null && recordId.trim().length() != 0 && !recordId.isEmpty())
	      {
	    	  recNo = Integer.parseInt(recordId);
	      }
	      Transaction tx = session.beginTransaction();
			Criteria cr = session.createCriteria(ClobAllLead.class);
			cr.add(Restrictions.eq("enable", 1));
			
			if(!user.getUsername().equals("admin"))
			{
		     if((user.getDepartment().equalsIgnoreCase("CORPORATE")) )
		    		 {
		    	 	cr.add(Restrictions.like("substatus","Assign To Corporate%"));
		    		 }
			}
			Criterion mail = Restrictions.like("email", emailid+"%");
			Criterion ph1 = Restrictions.like("contno",mobno+"%");
			Criterion ph2 = Restrictions.like("contno","%"+mobno);
			Criterion recId = Restrictions.eq("record_id" , recNo);
			Criterion clientNameCr = Restrictions.like("clientname" , "%"+cname+"%").ignoreCase();
			Criterion altMo1 = Restrictions.like("alternateno" , mobno+"%");
			Criterion altMo2 = Restrictions.like("alternateno" , "%"+mobno);
			LogicalExpression orExp1 ;
			LogicalExpression orExp2 ;
			LogicalExpression orExp3 ;
			LogicalExpression orExp4 ;
			orExp1 = Restrictions.or(ph1, ph2);
			orExp2 = Restrictions.or(altMo1, altMo2);
			if(mobno != null && emailid == null && (recordId.length() == 0) && cname == null)
			{
				orExp4 = Restrictions.or(orExp1, orExp2);
				cr.add(orExp4);
				
			} else if( !(recordId.length()==0) && mobno == null && emailid == null && cname == null)
			{
				cr.add(recId);
				
			} else if( emailid != null && (recordId.length()==0) && mobno == null && cname == null)
			{
				cr.add(mail);
			}else if( cname != null && (recordId.length()==0) && mobno == null && emailid == null)
			{
				cr.add(clientNameCr);
			}
			else if( !(recordId.length()==0) && mobno != null && emailid == null)
			{
				orExp3 = Restrictions.or(orExp1, orExp2);
				orExp4 = Restrictions.and(orExp3, recId);
				cr.add(orExp4);
			} 
			else if ( emailid != null && mobno != null && (recordId.length() == 0))
			{
				orExp3 = Restrictions.or(orExp1, orExp2);
				orExp4 = Restrictions.and(orExp3, mail);
				cr.add(orExp4);
				
		    } else if( emailid != null && !(recordId.length()==0) && mobno == null)
			{
				orExp4 = Restrictions.and(mail, recId);
				cr.add(orExp4);
			}		
			else if( emailid != null && mobno != null && !(recordId.length()==0))
			{
				orExp3 = Restrictions.and(Restrictions.or(orExp1,orExp2), recId);
				orExp4 = Restrictions.and(orExp3, mail);
				cr.add(orExp4);
			} 	
			cr.addOrder(Order.desc("record_id"));
			cr.setFetchSize(50);
			List<ClobAllLead> historylist= null;
			try {
				historylist = cr.list();
				logger.info(historylist);
			}catch(Exception exception){
				historylist = new ArrayList<ClobAllLead>();
			}finally {
				session.flush();
				tx.commit();
				session.close();
			}
			return historylist;
		
		
			
		/*System.out.println("clientname : "+clientname);
		System.out.println("emailid : "+emailid);
		System.out.println("mobno : "+mobno);
		System.out.println("recordId : "+recordId);
		
		  Session session = sessionFactory.openSession();
	      int recNo = 0;
	      CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	      
	      if(emailid == null || emailid.trim().length() == 0)
	      {
		      emailid = null;
	      }
	      if(clientname == null || clientname.trim().length() == 0)
	      {
	    	  clientname = null;
	      }
	      if(mobno == null || mobno.trim().length() == 0)
	      {
		      mobno = null;
	      }
	      if(recordId != null && recordId.trim().length() != 0 && !recordId.isEmpty())
	      {
	    	  recNo = Integer.parseInt(recordId);
	      }
	      
			Transaction tx = session.beginTransaction();
			Criteria cr = session.createCriteria(ClobAllLead.class);
			cr.add(Restrictions.eq("enable", 1));
			cr.add(Restrictions.like("substatus","Assign To Corporate%"));
			if(!"admin".equalsIgnoreCase(user.getFirstName())){
				cr.add(Restrictions.ne("substatus","Assign To Corporate"));
			}
			if(!user.getUsername().equals("admin"))
			{
		     if((!user.getDepartment().equals("ECOMMERCE")) || (!user.getDepartment().equals("CORPOARATE")))
		    		 {
		    	 	cr.add(Restrictions.ne("substatus","Assign To Corporate Sales"));
					cr.add(Restrictions.ne("source","CORPOARATE"));
		    		 }
		     else{
		    	 cr.add(Restrictions.eq("substatus","Assign To Corporate Sales"));
					cr.add(Restrictions.eq("source","CORPOARATE"));
		       }
			}
			
			Criterion mail = Restrictions.like("email", emailid+"%");
			Criterion ph1 = Restrictions.like("contno",mobno+"%");
			Criterion ph2 = Restrictions.like("contno","%"+mobno);
			Criterion recId = Restrictions.eq("record_id" , recNo);
			Criterion clientNameCr = Restrictions.like("clientname" , "%"+clientname+"%");
			 if("CORPORATE".equalsIgnoreCase(user.getDepartment())){
				  cr.add(Restrictions.like("substatus","Assign To Corporate%"));
		     }
			Criterion altMo1 = Restrictions.like("alternateno" , mobno+"%");
			Criterion altMo2 = Restrictions.like("alternateno" , "%"+mobno);
			LogicalExpression orExp1 ;
			LogicalExpression orExp2 ;
			LogicalExpression orExp3 ;
			LogicalExpression orExp4 ;
			orExp1 = Restrictions.or(ph1, ph2);
			orExp2 = Restrictions.or(altMo1, altMo2);
			if(mobno != null && emailid == null && (recordId.length() == 0) && clientname == null)
			{
				orExp4 = Restrictions.or(orExp1, orExp2);
				cr.add(orExp4);
				
			} else if( !(recordId.length()==0) && mobno == null && emailid == null && clientname == null)
			{
				cr.add(recId);
				
			} else if( emailid != null && (recordId.length()==0) && mobno == null && clientname == null)
			{
				cr.add(mail);
			}else if( clientname != null && (recordId.length()==0) && mobno == null && emailid == null)
			{
				cr.add(clientNameCr);
			}
			else if( !(recordId.length()==0) && mobno != null && emailid == null)
			{
				orExp3 = Restrictions.or(orExp1, orExp2);
				orExp4 = Restrictions.and(orExp3, recId);
				cr.add(orExp4);
			} 
			else if ( emailid != null && mobno != null && (recordId.length() == 0))
			{
				orExp3 = Restrictions.or(orExp1, orExp2);
				orExp4 = Restrictions.and(orExp3, mail);
				cr.add(orExp4);
				
		    } else if( emailid != null && !(recordId.length()==0) && mobno == null)
			{
				orExp4 = Restrictions.and(mail, recId);
				cr.add(orExp4);
			}		
			else if( emailid != null && mobno != null && !(recordId.length()==0))
			{
				orExp3 = Restrictions.and(Restrictions.or(orExp1,orExp2), recId);
				orExp4 = Restrictions.and(orExp3, mail);
				cr.add(orExp4);
			} 	
			cr.addOrder(Order.desc("record_id"));
			cr.setFetchSize(50);
			@SuppressWarnings("unchecked")
			List<ClobAllLead> historylist = cr.list();
			logger.info(historylist);
			session.flush();
			tx.commit();
			session.close();
			return historylist;*/
		}

	@Override
	public List<String> getIndiaCorporateEnquiryStatusData(
			String corporate_lead_type) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		String query=null;
		if(corporate_lead_type.equalsIgnoreCase("ColdCorporate")){
			 query = "select status,code from Ihp_Statusenquiry Order By status asc";
		
		}else{
			  query = "select status,code from Ihp_Statusenquiry where code!='CL' Order By status asc";
		}
		
		@SuppressWarnings("unchecked")
		List<String> statusEnquiryList = this.sessionFactory.getCurrentSession().createSQLQuery(query).list();
		tx.commit();
		session.close();
		if(statusEnquiryList.size()>0)
			return statusEnquiryList;
		return null;
	}

	// post create lead data in database of HCT 
	@Override
	public void saveEmpanelmentLead(String patientName, String MiddleName, String LastName, String treatmentRequirement, String EDD, String country, String state,
	        String city, String leadDate, String insuranceName, String approximate_Cost) {
	    Session session = sessionFactory.openSession();
	    Transaction transaction = null;

	    try {
	        transaction = session.beginTransaction();
	        // Step 1: Check for duplicate entry
	        String checkDuplicateHql = "SELECT COUNT(*) FROM HctCreateLead WHERE "
	                + "PATIENT_NAME = :patientName AND "
	                + "MIDDLE_NAME = :middleName AND "
	                + "LAST_NAME = :lastName AND "
	                + "TREATMENT_REQUIREMENT = :treatmentRequirement AND "
	                + "EDD = :EDD AND "
	                + "COUNTRY = :country AND "
	                + "STATE_NAME = :state AND "
	                + "CITY = :city AND "
	                + "LEAD_DATENAME = :leadDate AND "
	                + "INSURANCE_NAME = :insuranceName";

	        Query checkQuery = session.createSQLQuery(checkDuplicateHql)
	                .setParameter("patientName", patientName)
	                .setParameter("middleName", MiddleName)
	                .setParameter("lastName", LastName)
	                .setParameter("treatmentRequirement", treatmentRequirement)
	                .setParameter("EDD", EDD)
	                .setParameter("country", country)
	                .setParameter("state", state)
	                .setParameter("city", city)
	                .setParameter("leadDate", leadDate)
	                .setParameter("insuranceName", insuranceName);

	        Number count = (Number) checkQuery.uniqueResult();
	        if (count.intValue() > 0) {
	            System.out.println("Duplicate lead detected. Skipping insert.");
	            transaction.rollback(); // Optional: Rollback if no insert
	            return;
	        }
	        // Get the next value from the sequence
	      // String hql1="SELECT Seq_sequence.NEXTVAL FROM DUAL";
	        //String hql1="SELECT catalog_seq.NEXTVAL FROM DUAL";
	        String hql1="SELECT catalog_sequence.NEXTVAL FROM DUAL";
	         Query query1 = session.createSQLQuery(hql1);
	        Object result= query1.uniqueResult();
	        Calendar calendar = Calendar.getInstance();
	        int currentYear = calendar.get(Calendar.YEAR);
	        int nextYear = currentYear + 1;
	        String record_id = "HCT/" + currentYear + "-" + nextYear + "/" + result;

	        String hql = "INSERT INTO HctCreateLead (RECORD_ID,PATIENT_NAME, MIDDLE_NAME, LAST_NAME, TREATMENT_REQUIREMENT,EDD, COUNTRY, STATE_NAME, CITY, LEAD_DATENAME, INSURANCE_NAME, FORM_SUB_DATE, approximate_Cost) " +
	                     "VALUES (:record_id,:patientName,:middleName,:lastName,:treatmentRequirement, :EDD, :country, :state, :city, :leadDate, :insuranceName, CURRENT_TIMESTAMP, :approximate_Cost)";

	        Query query = session.createSQLQuery(hql)
	            .setParameter("record_id", record_id)
	            .setParameter("patientName", patientName)
	            .setParameter("middleName", MiddleName)
	            .setParameter("lastName", LastName)
	            .setParameter("treatmentRequirement", treatmentRequirement)
	            .setParameter("EDD", EDD)
	            .setParameter("country", country)
	            .setParameter("state", state)
	            .setParameter("city", city)
	            .setParameter("leadDate", leadDate)
	            .setParameter("insuranceName", insuranceName)
	            .setParameter("approximate_Cost", approximate_Cost);

	        query.executeUpdate();

	        transaction.commit();
	    } catch (Exception e) {
	        if (transaction != null) {
	            transaction.rollback();
	        }
	        e.printStackTrace();
	    } finally {
	        session.close();
	    }     
	}

	//save follow up form
	@Override
	public void saveFollowUpFrom(String record_Id, String hospitalName, String status, String subStatus,
			String followupDate, String patient, String insurance, String hospital, String admissionDate, String reason,
			String Admission_Count, BigDecimal Approximate_Cost, String Probability, int no_of_followups,String Contact_No) {
		Session session = sessionFactory.openSession();
		Transaction transaction = null;
		try {
			transaction = session.beginTransaction();
			
			  //  Step 1: Check if a follow-up already exists for the same combination
	        String duplicateCheckHql = "SELECT COUNT(*) FROM HctFollowUp WHERE "
	                + "Record_Id = :record_Id AND "
	                + "Hospital_Name = :hospitalName AND "
	                + "Status = :status AND "
	                + "Sub_Status = :subStatus AND "
	                + "followupDate = :followupDate AND "
	                + "Patient = :patient AND "
	                + "Insurance = :insurance AND "
	                + "Hospital = :hospital AND "
	                + "AdmissionDate = :admissionDate AND "
	                + "reason = :reason AND "
	                + "Admission_Count = :Admission_Count AND "
	                + "Approximate_Cost = :Approximate_Cost AND "
	                + "Probability = :Probability AND "
	                + "Contact_No = :Contact_No";

	        Query checkQuery = session.createSQLQuery(duplicateCheckHql)
	                .setParameter("record_Id", record_Id)
	                .setParameter("hospitalName", hospitalName)
	                .setParameter("status", status)
	                .setParameter("subStatus", subStatus)
	                .setParameter("followupDate", followupDate)
	                .setParameter("patient", patient)
	                .setParameter("insurance", insurance)
	                .setParameter("hospital", hospital)
	                .setParameter("admissionDate", admissionDate)
	                .setParameter("reason", reason)
	                .setParameter("Admission_Count", Admission_Count)
	                .setParameter("Approximate_Cost", Approximate_Cost)
	                .setParameter("Probability", Probability)
	                .setParameter("Contact_No", Contact_No);

	        Number count = (Number) checkQuery.uniqueResult();
	        if (count.intValue() > 0) {
	            System.out.println("Duplicate follow-up detected. Skipping insert.");
	            transaction.rollback(); // Rollback optional, since no update
	            return;
	        }
			
			no_of_followups = no_of_followups + 1;

			String hql = "INSERT INTO HctFollowUp (Record_Id, Hospital_Name, Status, Sub_Status, followupDate, Patient, Insurance, Hospital,  AdmissionDate,Folloup_Sub_Date,reason,Admission_Count,Approximate_Cost,Probability,no_of_followups,Contact_No) "
					+ "VALUES (:record_Id, :hospitalName, :status, :subStatus, :followupDate, :patient, :insurance, :hospital,  :admissionDate, CURRENT_DATE,:reason,:Admission_Count,:Approximate_Cost,:Probability,:no_of_followups,:Contact_No)";

			Query query = session.createSQLQuery(hql).setParameter("record_Id", record_Id)
					.setParameter("hospitalName", hospitalName).setParameter("status", status)
					.setParameter("subStatus", subStatus).setParameter("followupDate", followupDate)
					.setParameter("patient", patient).setParameter("insurance", insurance)
					.setParameter("hospital", hospital).setParameter("admissionDate", admissionDate)
					.setParameter("reason", reason).setParameter("Admission_Count", Admission_Count)
					.setParameter("Approximate_Cost", Approximate_Cost).setParameter("Probability", Probability)
					.setParameter("no_of_followups", no_of_followups)
			        .setParameter("Contact_No", Contact_No);


			query.executeUpdate();
			
			/*
			 * String updateStatusHql =
			 * "UPDATE HctFollowUp SET Status = :status WHERE Record_Id = :record_Id"; Query
			 * updateStatusQuery = session.createSQLQuery(updateStatusHql)
			 * .setParameter("record_Id", record_Id) .setParameter("status", status);
			 * 
			 * updateStatusQuery.executeUpdate();
			 */
			transaction.commit();
		} catch (Exception e) {
			if (transaction != null) {
				transaction.rollback();
			}
			e.printStackTrace();
		} finally {
			session.close();
		}
	}

	//get data by datewise for HCT
	/*@Override
	public List<HctCreateLead> getHtcLeadData(Date startdate, Date enddate) {
	    SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy");
	    String sdate = format.format(startdate);
	    String edate = format.format(enddate);
	    List<HctCreateLead> leads = null;
	    Session session = sessionFactory.openSession();
	    System.out.println("sdate :" + sdate);
	    System.out.println("edate :" + edate);

	    String hql = "FROM HctCreateLead WHERE FORM_SUB_DATE BETWEEN "
	            + "to_date(:sdate || ' 00:00:00', 'dd-mm-yyyy HH24:MI:SS') AND to_date(:edate || ' 23:59:59', 'dd-mm-yyyy HH24:MI:SS')";

	    Query query = session.createQuery(hql);
	    System.out.println("hql:" + hql);
	    query.setParameter("sdate", sdate);
	    query.setParameter("edate", edate);
	    leads = query.list();
	    return leads;
	}*/
	//get new lead by date 
	@Override
	public List<HctCreateLead> getHtcLeadData(Date startdate, Date enddate, String status) {    
	    CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	    SimpleDateFormat format = new SimpleDateFormat("dd-MMM-yy");
	    String sdate = format.format(startdate);
	    String edate = format.format(enddate);

	    Session session = sessionFactory.openSession();
	    StringBuffer query = new StringBuffer(1600);

	    query.append("SELECT DISTINCT "
	            + "LA.record_id as record_id, LA.Patient_Name as Patient_Name, LA.Middle_Name, LA.Last_Name, LA.Treatment_Requirement as Treatment_Requirement, LA.EDD as EDD, LA.Country as Country, LA.State_Name as State_Name, LA.City as City,"
	            + "LA.lead_datename as lead_datename, LA.Insurance_Name as Insurance_Name,LA.Email as Email,LA.Contact_No as Contact_No "
	            + "FROM HctCreateLead LA");

	    if (!"All".equalsIgnoreCase(status)) {
	        query.append(" INNER JOIN HctFollowUp SCD ON(LA.record_id=SCD.Record_Id) WHERE ");
	        query.append("(SCD.Status = '" + status + "' AND LA.form_sub_date BETWEEN to_date('" + sdate
	                + " 00:00:00','dd-mm-yy HH24:MI:SS') AND to_date('"
	                + edate + " 23:59:59', 'dd-mm-yy HH24:MI:SS'))");
	        query.append("AND LA.record_id NOT IN (SELECT Record_Id FROM HctFollowUp)");
	    } else {
	        query.append(" WHERE LA.form_sub_date BETWEEN to_date('" + sdate
	                + " 00:00:00','dd-mm-yy HH24:MI:SS') AND to_date('"
	                + edate + " 23:59:59', 'dd-mm-yy HH24:MI:SS')");
	        query.append("AND LA.record_id NOT IN (SELECT Record_Id FROM HctFollowUp)");
	    }
	    

	    Query sql = session.createSQLQuery(query.toString())
	            .addScalar("record_id", Hibernate.STRING).addScalar("Patient_Name", Hibernate.STRING).addScalar("Middle_Name", Hibernate.STRING).addScalar("Last_Name", Hibernate.STRING).addScalar("Treatment_Requirement", Hibernate.STRING).addScalar("EDD", Hibernate.STRING)
	            .addScalar("Country", Hibernate.STRING).addScalar("State_Name", Hibernate.STRING).addScalar("City", Hibernate.STRING)
	            .addScalar("lead_datename", Hibernate.STRING).addScalar("Insurance_Name", Hibernate.STRING).addScalar("Email", Hibernate.STRING).addScalar("Contact_No", Hibernate.STRING)
	            .setResultTransformer(Transformers.aliasToBean(HctCreateLead.class));

	    sql.setFetchSize(50);
	    @SuppressWarnings("unchecked")
	    List<HctCreateLead> query1 = (List<HctCreateLead>) sql.list();
	    session.close();
	    return query1;
	}
	
	@Override
	public List<HctCreateLead> getHTCLeadsByFollowUp(Date startdate, Date enddate, String status) {    
	    CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	    SimpleDateFormat format = new SimpleDateFormat("dd-MMM-yy");
	    String sdate = format.format(startdate);
	    String edate = format.format(enddate);

	    Session session = sessionFactory.openSession();
	    StringBuffer query = new StringBuffer(1600);

	    query.append("SELECT DISTINCT "
	            + "LA.record_id as record_id, LA.Patient_Name as Patient_Name, LA.Middle_Name, LA.Last_Name, LA.Treatment_Requirement as Treatment_Requirement, LA.EDD as EDD, LA.Country as Country, LA.State_Name as State_Name, LA.City as City,"
	            + "LA.lead_datename as lead_datename, LA.Insurance_Name as Insurance_Name,LA.Email as Email,LA.Contact_No as Contact_No "
	            + "FROM HctCreateLead LA");

	    if (!"All".equalsIgnoreCase(status)) {
	        query.append(" INNER JOIN HctFollowUp SCD ON(LA.record_id=SCD.Record_Id) WHERE ");
	        query.append("(SCD.Status = '" + status + "' AND SCD.Folloup_Sub_Date BETWEEN to_date('" + sdate
	                + " 00:00:00','dd-mm-yy HH24:MI:SS') AND to_date('"
	                + edate + " 23:59:59', 'dd-mm-yy HH24:MI:SS'))");
	    } else {
	    	query.append(" INNER JOIN HctFollowUp SCD ON(LA.record_id=SCD.Record_Id) WHERE ");
	        query.append("SCD.Folloup_Sub_Date BETWEEN to_date('" + sdate
	                + " 00:00:00','dd-mm-yy HH24:MI:SS') AND to_date('"
	                + edate + " 23:59:59', 'dd-mm-yy HH24:MI:SS')");
	    }

	    Query sql = session.createSQLQuery(query.toString())
	            .addScalar("record_id", Hibernate.STRING).addScalar("Patient_Name", Hibernate.STRING).addScalar("Middle_Name", Hibernate.STRING).addScalar("Last_Name", Hibernate.STRING).addScalar("Treatment_Requirement", Hibernate.STRING).addScalar("EDD", Hibernate.STRING)
	            .addScalar("Country", Hibernate.STRING).addScalar("State_Name", Hibernate.STRING).addScalar("City", Hibernate.STRING)
	            .addScalar("lead_datename", Hibernate.STRING).addScalar("Insurance_Name", Hibernate.STRING).addScalar("Email", Hibernate.STRING).addScalar("Contact_No", Hibernate.STRING)
	            .setResultTransformer(Transformers.aliasToBean(HctCreateLead.class));

	    sql.setFetchSize(50);
	    @SuppressWarnings("unchecked")
	    List<HctCreateLead> query1 = (List<HctCreateLead>) sql.list();
	    session.close();
	    return query1;
	}
	
	//get feedback data against record Id
	@Override
	public String listFeedbacksForRecordIDHct(String Id) {
		Session session = sessionFactory.openSession();
		Query query = session.createQuery("SELECT Record_Id,Hospital_Name,Status,Sub_Status,reason,Patient,Insurance,Hospital,AdmissionDate,followupDate, TO_CHAR(Folloup_Sub_Date, 'YYYY-MM-DD') as EntryDate ,Admission_Count,Approximate_Cost,Probability,no_of_followups,Contact_No from HctFollowUp WHERE RECORD_ID ='"+Id+"' ORDER BY FOLLOUP_SUB_DATE DESC");
		List getjson = query.list();
		String getFeedback = UtilityClass.convertorJson(getjson);
		logger.info(getFeedback);
		session.flush();
		session.close();
		return getFeedback;
	}
	// get data by Id for home country treatement
	@Override
	public HctCreateLead getDataById(String id) {
		System.out.println("id="+id);
	    Session session = null;
	    HctCreateLead result = null;
	    try {
	        session = sessionFactory.openSession();
	        String hql = "FROM HctCreateLead WHERE record_id = :recordId";
	        Query query = session.createQuery(hql);
	        query.setParameter("recordId", id);
	      
	        result = (HctCreateLead) query.uniqueResult();
	    } catch (Exception e) {
	        e.printStackTrace(); // Replace with a logger in production
	    } finally {
	        if (session != null) {
	            session.close();
	        }
	    }
	    return result;
	}


	//export excel
	@Override
	public List<HctCreateLead> listEmpanelmentLeadsHtc(Date startdate, Date enddate,String status) {
	    {        
	        CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	        SimpleDateFormat format = new SimpleDateFormat("dd-MMM-yy");
	        String sdate = format.format(startdate);
	        String edate = format.format(enddate);
	        Session session = sessionFactory.openSession();
	        StringBuffer query = new StringBuffer(1600);

	        query.append("SELECT "
	                   + "LA.record_id as record_id,LA.Patient_Name as Patient_Name,LA.Middle_Name,LA.Last_Name,LA.Treatment_Requirement as Treatment_Requirement,LA.EDD as EDD ,LA.Country as Country,LA.State_Name as State_Name,LA.City as City,"
	                   + "LA.lead_datename as lead_datename,LA.Insurance_Name as Insurance_Name,"
	                   + "SCD.Hospital_Name as Hospital_Name,SCD.Status as Status,SCD.Sub_Status as Sub_Status,"
	                   + "SCD.followupDate as followupDate, SCD.Admission_Count as Admission_Count,SCD.No_Of_Followups as No_Of_Followups,SCD.Approximate_Cost as Approximate_Cost, SCD.Probability as Probability,SCD.AdmissionDate as AdmissionDate,SCD.reason as reason,SCD.Patient as Patient,SCD.Insurance as Insurance,SCD.Hospital as Hospital,SCD.Contact_No as Contact_No,TO_CHAR(Folloup_Sub_Date, 'YYYY-MM-DD') as Folloup_Sub_Date "
	                   + "FROM HctCreateLead LA LEFT JOIN HctFollowUp SCD ON(LA.record_id=SCD.Record_Id) WHERE  ");
	        if (!"All".equalsIgnoreCase(status)) {
	        	query.append("LA.FORM_SUB_DATE BETWEEN '"+sdate+"' AND '"+edate+"' AND SCD.status='"+status+"'ORDER BY LA.RECORD_ID DESC");
	        }else {
	        	query.append("LA.FORM_SUB_DATE BETWEEN '"+sdate+"' AND '"+edate+"' ORDER BY LA.RECORD_ID DESC");
	        }
	        
	        Query sql = session.createSQLQuery(query.toString())
	                   .addScalar("record_id", Hibernate.STRING).addScalar("Patient_Name", Hibernate.STRING).addScalar("Middle_Name",Hibernate.STRING).addScalar("Last_Name",Hibernate.STRING).addScalar("Treatment_Requirement",Hibernate.STRING).addScalar("EDD",Hibernate.STRING)
	                   .addScalar("Country", Hibernate.STRING).addScalar("State_Name", Hibernate.STRING).addScalar("City", Hibernate.STRING)
	                   .addScalar("lead_datename", Hibernate.STRING).addScalar("Insurance_Name", Hibernate.STRING)
	                   .addScalar("Hospital_Name", Hibernate.STRING).addScalar("Status", Hibernate.STRING).addScalar("Sub_Status", Hibernate.STRING)
	                   .addScalar("followupDate", Hibernate.STRING).addScalar("Admission_Count", Hibernate.STRING).addScalar("No_Of_Followups", Hibernate.STRING).addScalar("AdmissionDate", Hibernate.STRING).addScalar("reason", Hibernate.STRING).addScalar("Patient", Hibernate.STRING).addScalar("Insurance", Hibernate.STRING)
	                   .addScalar("Hospital", Hibernate.STRING).addScalar("Contact_No", Hibernate.STRING).addScalar("Folloup_Sub_Date", Hibernate.STRING).addScalar("Approximate_Cost", Hibernate.BIG_DECIMAL).addScalar("Probability", Hibernate.STRING)
	                   .setResultTransformer(Transformers.aliasToBean(HctCreateLead.class));

	        sql.setFetchSize(50);
	        @SuppressWarnings("unchecked")
	        List<HctCreateLead> query1 = (List<HctCreateLead>) sql.list();
	        session.close();
	        return query1;
	    }
	}

	 //export by followupdate
		@Override
		public List<HctCreateLead> listEmpanelmentLeadsHtcByFollowUp(Date startdate, Date enddate,String status) {
		    {        
		        CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		        SimpleDateFormat format = new SimpleDateFormat("dd-MMM-yy");
		        String sdate = format.format(startdate);
		        String edate = format.format(enddate);
		        Session session = sessionFactory.openSession();
		        StringBuffer query = new StringBuffer(1600);

		        query.append("SELECT "
		                   + "LA.record_id as record_id,LA.Patient_Name as Patient_Name,LA.Middle_Name,LA.Last_Name,LA.Treatment_Requirement as Treatment_Requirement,LA.EDD as EDD ,LA.Country as Country,LA.State_Name as State_Name,LA.City as City,"
		                   + "LA.lead_datename as lead_datename,LA.Insurance_Name as Insurance_Name,"
		                   + "SCD.Hospital_Name as Hospital_Name,SCD.Status as Status,SCD.Sub_Status as Sub_Status,"
		                   + "SCD.followupDate as followupDate, SCD.Admission_Count as Admission_Count,SCD.No_Of_Followups as No_Of_Followups,SCD.Approximate_Cost as Approximate_Cost, SCD.Probability as Probability,SCD.AdmissionDate as AdmissionDate,SCD.reason as reason,SCD.Patient as Patient,SCD.Insurance as Insurance,SCD.Hospital as Hospital,SCD.Contact_No as Contact_No,TO_CHAR(Folloup_Sub_Date, 'YYYY-MM-DD') as Folloup_Sub_Date "
		                   + "FROM HctCreateLead LA LEFT JOIN HctFollowUp SCD ON(LA.record_id=SCD.Record_Id) WHERE  ");
		        if (!"All".equalsIgnoreCase(status)) {
		        	query.append("SCD.Folloup_Sub_Date BETWEEN '"+sdate+"' AND '"+edate+"' AND SCD.status='"+status+"'ORDER BY LA.RECORD_ID DESC");
		        }else {
		        	query.append("SCD.Folloup_Sub_Date BETWEEN '"+sdate+"' AND '"+edate+"' ORDER BY LA.RECORD_ID DESC");
		        }
		        
		        Query sql = session.createSQLQuery(query.toString())
		                   .addScalar("record_id", Hibernate.STRING).addScalar("Patient_Name", Hibernate.STRING).addScalar("Middle_Name",Hibernate.STRING).addScalar("Last_Name",Hibernate.STRING).addScalar("Treatment_Requirement",Hibernate.STRING).addScalar("EDD",Hibernate.STRING)
		                   .addScalar("Country", Hibernate.STRING).addScalar("State_Name", Hibernate.STRING).addScalar("City", Hibernate.STRING)
		                   .addScalar("lead_datename", Hibernate.STRING).addScalar("Insurance_Name", Hibernate.STRING)
		                   .addScalar("Hospital_Name", Hibernate.STRING).addScalar("Status", Hibernate.STRING).addScalar("Sub_Status", Hibernate.STRING)
		                   .addScalar("followupDate", Hibernate.STRING).addScalar("Admission_Count", Hibernate.STRING).addScalar("No_Of_Followups", Hibernate.STRING).addScalar("AdmissionDate", Hibernate.STRING).addScalar("reason", Hibernate.STRING).addScalar("Patient", Hibernate.STRING).addScalar("Insurance", Hibernate.STRING)
		                   .addScalar("Hospital", Hibernate.STRING).addScalar("Contact_No", Hibernate.STRING).addScalar("Folloup_Sub_Date", Hibernate.STRING).addScalar("Approximate_Cost", Hibernate.BIG_DECIMAL).addScalar("Probability", Hibernate.STRING)
		                   .setResultTransformer(Transformers.aliasToBean(HctCreateLead.class));

		        sql.setFetchSize(50);
		        @SuppressWarnings("unchecked")
		        List<HctCreateLead> query1 = (List<HctCreateLead>) sql.list();
		        session.close();
		        return query1;
		    }
		}
		
	
	//get list of states
	@Override
	public List<String> getStates(String Id) {
	    Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query Sql = session.createSQLQuery("select state_name from States where Country_Id ='"+Id+"'");
		@SuppressWarnings("rawtypes")
		List listofstaes =  Sql.list();
		tx.commit();
		session.close();
	    return listofstaes;
  	}

	// get list of cities
	@Override
	public List<String> getCities(String Id) {
		    Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			Query Sql = session.createSQLQuery("SELECT CITY_NAME FROM CITIES WHERE STATE_ID ='"+Id+"'");
			@SuppressWarnings("rawtypes")
			List listofCities =  Sql.list();
			tx.commit();
			session.close();
		    return listofCities;
		
	  	}

	//get list of country
	@Override
	public List<String> getCountries() {
		 Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			Query Sql = session.createSQLQuery("SELECT COUNTRY_NAME FROM HCT_COUNTRY");
			@SuppressWarnings("rawtypes")
			List country =  Sql.list();
			tx.commit();
			session.close();
		    return country;
		
	}

	//get list of Insurance Names
	@Override
	public List<String> getInsuranceName() {
		 Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			Query Sql = session.createSQLQuery("SELECT INSURANCE_NAME FROM HCT_INSURANCE");
			@SuppressWarnings("rawtypes")
			List insurance =  Sql.list();
			tx.commit();
			session.close();
		    return insurance;
	}

	//update insurance name
	@Override
	public void updateInsurance(String insuranceName) {
		 Session session = sessionFactory.openSession();
		    Transaction transaction = null; 
		    try {  
		        transaction = session.beginTransaction();
             
		        String hql = "INSERT INTO HCT_INSURANCE (Insurance_Name) " +
		                  "VALUES (:insuranceName)";
		        Query query = session.createSQLQuery(hql)
		            .setParameter("insuranceName", insuranceName);
		        query.executeUpdate();

		        transaction.commit();
		    } catch (Exception e) {
		        if (transaction != null) {
		            transaction.rollback();
		        }
		        e.printStackTrace();
		    } finally {
		        session.close();
		    }
		}

	//update state
	@Override
	public void updateState(String state,String country) {
		 Session session = sessionFactory.openSession();
		    Transaction transaction = null; 
		    try {
		        transaction = session.beginTransaction();
             
		        String hql = "INSERT INTO STATES (STATE_ID, STATE_NAME, COUNTRY_ID) " +
		                     "VALUES (:stateId, :stateName, :country)";
		        logger.info("update state:"+hql);
		        Query query = session.createSQLQuery(hql)
		            .setParameter("stateId", state)
		            .setParameter("stateName", state)
		            .setParameter("country", country);
		        
		        query.executeUpdate();

		        transaction.commit();
		    } catch (Exception e) {
		        if (transaction != null) {
		            transaction.rollback();
		        }
		        e.printStackTrace();
		    } finally {
		        session.close();
		    }
		

	}
    //update city 
	@Override
	public void updateCity(String city, String state) {
		 Session session = sessionFactory.openSession();
		    Transaction transaction = null; 
		    try {
		        transaction = session.beginTransaction();
          
		        String hql = "INSERT INTO CITIES (CITY_ID, CITY_NAME, STATE_ID) " +
		                     "VALUES (:cityId, :cityName, :state)";
		        logger.info("update city:"+hql);
		        Query query = session.createSQLQuery(hql)
		            .setParameter("cityId", city)
		            .setParameter("cityName", city)
		            .setParameter("state", state);

		        query.executeUpdate();

		        transaction.commit();
		    } catch (Exception e) {
		        if (transaction != null) {
		            transaction.rollback();
		        }
		        e.printStackTrace();
		    } finally {
		        session.close();
		    }
	}
	
	//get list of treatment requirement
	@Override
	public List<String> getSpecialty() {
		 Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			Query Sql = session.createSQLQuery("SELECT SPECIALTY FROM HCT_Specialty");
			@SuppressWarnings("rawtypes")
			List country =  Sql.list();
			tx.commit();
			session.close();
		    return country;
		
	}

	//update country
	@Override
	public void updateCountry(String country) {
		 Session session = sessionFactory.openSession();
		    Transaction transaction = null; 
		    try {
		        transaction = session.beginTransaction();
       
		        String hql = "INSERT INTO HCT_COUNTRY (COUNTRY_ID, COUNTRY_NAME) " +
		                     "VALUES (:countryId, :countryName)";
		        logger.info("update country:"+hql);
		        Query query = session.createSQLQuery(hql)
		            .setParameter("countryId", country)
		            .setParameter("countryName", country);

		        query.executeUpdate();

		        transaction.commit();
		    } catch (Exception e) {
		        if (transaction != null) {
		            transaction.rollback();
		        }
		        e.printStackTrace();
		    } finally {
		        session.close();
		    }
			
	}
     
	//update treatment Requirement
	@Override
	public void updatetreatment(String treatmentRequirement,String Specialty) {
			 Session session = sessionFactory.openSession();
			    Transaction transaction = null; 
			    try {  
			        transaction = session.beginTransaction();
			        String hql = "INSERT INTO HCT_Treatment_Requirement (TREAT_ID,TREATMENT_REQUIREMENT,SPECIALTY_ID) " +
			                  "VALUES (:treatId,:treatement,:specialityId)";
			        logger.info("Update Treatement"+hql);
			        Query query = session.createSQLQuery(hql)
			        	.setParameter("treatId", treatmentRequirement)
			            .setParameter("treatement", treatmentRequirement)
			            .setParameter("specialityId", Specialty);
			        query.executeUpdate();

			        transaction.commit();
			    } catch (Exception e) {
			        if (transaction != null) {
			            transaction.rollback();
			        }
			        e.printStackTrace();
			    } finally {
			        session.close();
			    }
			}
	
	//update create lead form
	@Override
	public void updatecreateleadform(String Record_Id, String country, String state_Name, String city,String TreatmentRequirement) {
	    Session session = sessionFactory.openSession();
	    Transaction transaction = null; 
	    try {
	        transaction = session.beginTransaction();

	        String hql = "UPDATE HctCreateLead SET Country = :country, State_Name = :stateName, City = :city, Treatment_Requirement=:Treatment_Requirement " +
	                     "WHERE RECORD_ID = :recordId";
	         
	        Query query = session.createQuery(hql)
	            .setParameter("country", country)
	            .setParameter("stateName", state_Name) // Changed parameter name to stateName
	            .setParameter("city", city)
	            .setParameter("recordId", Record_Id)
	            .setParameter("Treatment_Requirement", TreatmentRequirement); // Added parameter for Record_Id

	        int updatedRows = query.executeUpdate();

	        transaction.commit();

	    } catch (Exception e) {
	        if (transaction != null) {
	            transaction.rollback();
	        }
	        e.printStackTrace();
	    } finally {
	        session.close();
	    }
	}

	@Override
	public List<String> getTreatment(String id) {
		 Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			Query Sql = session.createSQLQuery("select TREATMENT_REQUIREMENT from HCT_Treatment_Requirement where SPECIALTY_ID ='"+id+"'");
			@SuppressWarnings("rawtypes")
			List listofTreatment =  Sql.list();
			tx.commit();
			session.close();
		    return listofTreatment;
	  	
	}

	@Override
	public List<String> getCity() 
	{
		 Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			Query Sql = session.createSQLQuery("select Distinct CITY from Ihp_City where CITY LIKE city order by City");

			@SuppressWarnings("rawtypes")
			List city =  Sql.list();
			tx.commit();
			session.close();
		    return city;
	}

	@Override
	public String getTelesalesuser() {
		Session session = sessionFactory.openSession();
	      Transaction tx = session.beginTransaction();
	      Criteria c=session.createCriteria(Department.class);  
	      c.add(Restrictions.eq("dept","TELESALES"));  
	      c.setProjection(Projections.property("departmentAdmin"));
	      String query =(String) c.uniqueResult();
	      session.flush();
	      tx.commit();
	      session.close();
	      logger.info(query);
	      return query;
	}
	 @Override
	   public void deleteInquirytype(int quid)
	   {
	      Session session = sessionFactory.openSession();
	      Transaction tx = session.beginTransaction();
	      String deleteQuery = "delete from SUBSCRIBER_CONTACT_DETAILS where RECORD_ID=:quid ";
	      Query q = session.createSQLQuery(deleteQuery);
	      q.setParameter("quid", quid);
	      int deletedRows = q.executeUpdate();
	      session.flush();
	      tx.commit();
	      session.close();

	      logger.info("deleteInquirytype");
	   }
	 @Override
	   public void deleteInquirytypeFromFinal(int record_id)
	   {
	      Session session = sessionFactory.openSession();
	      Transaction tx = session.beginTransaction();
	      String deleteQuery = "delete from IHP_PROCESSING where RECORD_ID= :recordId";
	      Query q = session.createSQLQuery(deleteQuery);
	      q.setParameter("recordId", record_id); 
	      int deletedRows = q.executeUpdate();
	      session.flush();
	      tx.commit();
	      session.close();
	      logger.info("deleteInquirytype");
	   }

	@Override
	public void deleteInquirytypeFromAllLead(int record_id) 
	{
	      Session session = sessionFactory.openSession();
	      Transaction tx = session.beginTransaction();
	      String deleteQuery = "delete from LEAD_ALLSOURCE where RECORD_ID= :recordId";
	      Query q = session.createSQLQuery(deleteQuery);
	      q.setParameter("recordId", record_id); 
	      int deletedRows = q.executeUpdate();
	      session.flush();
	      tx.commit();
	      session.close();
	      logger.info("deleteInquirytype");
	}

	@Override
	public void deleteInquirytypeFormAllFeedback(int record_id)
	{
	      Session session = sessionFactory.openSession();
	      Transaction tx = session.beginTransaction();
	      String deleteQuery = "delete from LEAD_ALLSOURCE_FEEDBACK where RECORD_ID= :recordId";
	      Query q = session.createSQLQuery(deleteQuery);
	      q.setParameter("recordId", record_id); 
	      int deletedRows = q.executeUpdate();
	      session.flush();
	      tx.commit();
	      session.close();

	      logger.info("deleteInquirytype");
	}

	@Override
	public List<Source> retrieveRecordsByRecordId(int id) 
	{
		   Session session = sessionFactory.openSession();
	       Transaction tx = session.beginTransaction();
	       Query ltquer = session.createQuery("select source from Source as source WHERE source.RECORDID = :RECORDID");
	    	ltquer.setParameter("RECORDID", id);
	    	@SuppressWarnings("unchecked")
			List<Source> liform = (List<Source>) ltquer.list();
			session.flush();
			tx.commit();
			session.close();
			return liform;
	}

	@Override
	public int addCorpLead(Source source) 
	{
		Session session = sessionFactory.openSession();
	    Transaction tx = session.beginTransaction();
	    int id = (Integer)session.save(source);
	    logger.info("Corporate lead save after save: " + source);
	    session.flush();
	    tx.commit();
	    session.close(); 
	    logger.info("Added New Corporate Lead Data into Subscriber ");
	    return id;
	}

	
	public List<CorporateLead> listmarketingleadFollowUp(Date startdate, Date enddate)
	   { 
		 SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy");
	      String sdate = format.format(startdate);
	      String edate = format.format(enddate);
	     
	      Session session = sessionFactory.openSession();
	      StringBuffer query = new StringBuffer(1600);
	      query.append("SELECT "
	               + "LA.CLIENT_NAME \"fullName\",LA.DESIGNATION \"designation\",LA.MO_CORPORATE_ID \"mo_corporate_id\",LA.CONTACT_NO \"contactNo\",LA.EMAIL \"emailId\","
	               + "SCD.SOURCE \"source\",SCD.SOURCE_THROUGH \"sourceThrough\",LA.CITY \"city\",LA.COVERAGE_LOCATION \"coverage_location\","
	               + "LA.AGE \"age\",SCD.GENDER \"gender\",SCD.CREATED_BY \"createdBy\", SCD.INQUIRY_TYPE\"inquiry_type\","
	               + "SCD.REQUESTDATETIME \"createdDate\",SCD.QUERY \"query\",IP.RECORD_ID \"lmsRecordId\","
	               + "SCD.SOURCE_LANDINGPAGE \"sourceSite\",SCD.REFERER \"referer\",SCD.UTM_SOURCE \"utm_source\","
	               + "SCD.UTM_MEDIUM \"utm_medium\",SCD.UTM_CAMPAIGN \"utm_campaign\",SCD.UTM_TERM \"utm_term\",SCD.UTM_GROUP \"utm_group\",SCD.UTM_DEVICE \"utm_device\","
	               + "LA.LEAD_DATE \"leadDate\",LA.ASSIGN_DATE \"assignDate\",LA.Member_Id \"member_id\",LA.LEADER_NAME \"leader_name\",LA.WhatsApp_No \"whatsapp_no\" ,LA.SUB_STATUS \"substatus\", LA.FOLLOWUP_DATES \"followupDate\", LAF.CC \"cc\", LAF.SENDTO \"sendTo\", LAF.SUBJECT \"subject\", LAF.BODY \"body\","
	               + "LA.STATUS \"Status\",LA.LEAD_STATUS \"leadStatus\",LAF.VALID_INVALID \"ValidInvalid\",LAF.VALIIN_REASON \"ValidInvalidReason\",LAF.ENQUIRYSTATUS \"enquirystatus\",LAF.STATUS_REASON \"statusreason\",LAF.FOLLOWUP_TYPE \"followup_type\",LAF.NEXT_FOLLOWUP_TYPE \"next_followup_type\", SCD.OTPV \"otpv\""
	               + ",LA.NO_OF_FOLLOWUPS \"no_of_followups\",LA.COMPANY_NAME \"company_name\", LA.NO_OF_EMP \"no_of_emp\",LAF.FEEDBACK \"closerremark\",LAF.CORPORATE_PRODUCT \"product\",LAF.SUB_PRODUCT \"subproduct\",LA.CREATED_BY \"createdby\",LA.CALLER_NAME \"assignto\",LA.PKG_PITCHED \"pkg_pitched\",LAF.UPDATED_BY \"updatedBy\",LAF.CURRENT_DATE \"updatedDate\",LAF.CONTRACT_VALUE \"contract_value\""
	               + "FROM SUBSCRIBER_CONTACT_DETAILS SCD "
	               + "LEFT OUTER JOIN IHP_PROCESSING IP ON (SCD.RECORD_ID = IP.QUE_ID) "
	               + "LEFT OUTER JOIN LEAD_ALLSOURCE LA ON (LA.RECORD_ID = IP.RECORD_ID)"
	               + "LEFT OUTER JOIN (  select max(FEEDBACK_ID) FEEDBACK_ID, RECORD_ID from LEAD_ALLSOURCE_FEEDBACK GROUP BY RECORD_ID ) allfeedback1 ON  ( LA.RECORD_ID = allfeedback1.RECORD_ID) "
	               + "LEFT OUTER JOIN LEAD_ALLSOURCE_FEEDBACK LAF ON ( allfeedback1.FEEDBACK_ID = LAF.FEEDBACK_ID) WHERE "
	               + "SCD.INQUIRY_TYPE='MARKETING' AND LA.SUB_STATUS NOT IN('Assign To UaeCorporate') AND LA.SUB_STATUS NOT IN('Assign To Insurance') AND ");
	     
	      query.append("(LA.FOLLOWUP_DATES BETWEEN to_date('" + sdate
	              + " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') AND " + "to_date('"
	              + edate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm'))");

	     /* if (callername != null && !callername.trim().isEmpty() && !callername.equalsIgnoreCase("all"))
	      {
	         query.append("AND (LA.CALLER_NAME = '" + callername + "') ");
	      }  */    
	      query.append(" AND LA.ENABLE=1 AND (LAF.STATUS_REASON! ='Duplicate Lead' OR LAF.STATUS_REASON ! ='Fake Lead' OR LAF.STATUS_REASON IS NULL) ORDER BY LA.RECORD_ID DESC");
	      Query sql = session.createSQLQuery(query.toString())
	               .addScalar("lmsRecordId", Hibernate.INTEGER).addScalar("fullName", Hibernate.STRING).addScalar("designation",Hibernate.STRING)
	               .addScalar("mo_corporate_id", Hibernate.INTEGER).addScalar("contactNo", Hibernate.STRING).addScalar("emailId", Hibernate.STRING)
	               .addScalar("source", Hibernate.STRING).addScalar("sourceThrough", Hibernate.STRING)
	               .addScalar("city", Hibernate.STRING).addScalar("coverage_location", Hibernate.STRING).addScalar("age", Hibernate.STRING)
	               .addScalar("gender", Hibernate.STRING).addScalar("createdby", Hibernate.STRING).addScalar("inquiry_type",Hibernate.STRING)
	               .addScalar("createdDate", Hibernate.TIMESTAMP).addScalar("query", Hibernate.STRING)
	               .addScalar("sourceSite", Hibernate.STRING).addScalar("referer", Hibernate.STRING)
	               .addScalar("utm_source", Hibernate.STRING).addScalar("utm_medium", Hibernate.STRING)
	               .addScalar("utm_campaign", Hibernate.STRING)
	               .addScalar("utm_group", Hibernate.STRING).addScalar("utm_device", Hibernate.STRING).addScalar("utm_term", Hibernate.STRING)
	               .addScalar("leadDate", Hibernate.TIMESTAMP).addScalar("assignDate" , Hibernate.TIMESTAMP)
	               
	               .addScalar("member_id", Hibernate.STRING).addScalar("leader_name", Hibernate.STRING)
	               .addScalar("whatsapp_no", Hibernate.STRING).addScalar("substatus", Hibernate.STRING)
	               .addScalar("followupDate", Hibernate.TIMESTAMP).addScalar("cc", Hibernate.STRING).addScalar("sendTo", Hibernate.STRING).addScalar("subject", Hibernate.STRING).addScalar("body", Hibernate.STRING).addScalar("Status", Hibernate.STRING)
	               .addScalar("followup_type", Hibernate.STRING).addScalar("next_followup_type", Hibernate.STRING).addScalar("no_of_followups", Hibernate.INTEGER)
	               .addScalar("leadStatus", Hibernate.STRING)
	               .addScalar("ValidInvalid", Hibernate.STRING)
	               .addScalar("ValidInvalidReason", Hibernate.STRING)
	               .addScalar("enquirystatus", Hibernate.STRING)
	               .addScalar("statusreason", Hibernate.STRING)
	               .addScalar("otpv", Hibernate.STRING).addScalar("company_name", Hibernate.STRING)
	               .addScalar("no_of_emp", Hibernate.STRING)
	               .addScalar("product", Hibernate.STRING)
	               .addScalar("subproduct", Hibernate.STRING)
	               .addScalar("closerremark", Hibernate.STRING)
	               .addScalar("assignto", Hibernate.STRING) .addScalar("pkg_pitched", Hibernate.STRING).addScalar("updatedBy", Hibernate.STRING).addScalar("updatedDate", Hibernate.TIMESTAMP).addScalar("contract_value", Hibernate.INTEGER)
	               .setResultTransformer(Transformers.aliasToBean(CorporateLead.class));

	      sql.setFetchSize(50);
	      @SuppressWarnings("unchecked")
	      List<CorporateLead> query1 = (List<CorporateLead>) sql.list();
	      session.close();

	      return query1;
	   }



	@Override
	public List<IhpInvalidReason> getValidReasonList(String v_NVCHECK) {
	
	    Session session = sessionFactory.openSession();
	    Transaction tx = null;
	    List<IhpInvalidReason> validReasonList = null;
	    try {
	        tx = session.beginTransaction();
	        Query query = session.createQuery("select reason from IhpInvalidReason where V_NVCHECK = :v_NVCHECK");
	        query.setParameter("v_NVCHECK", v_NVCHECK);
	        validReasonList = query.list();
	        tx.commit();
	    } catch (HibernateException e) {
	        if (tx != null) {
	            tx.rollback();
	        }
	        logger.error("Error occurred while fetching valid reasons: " + e.getMessage());
	    } finally {
	        session.close();
	    }
	    return validReasonList;
	}


	@Override
	public List<SubStatus> getSubStatusList() {
	    Session session = sessionFactory.openSession();
	    Transaction tx = null;
	    List<SubStatus> subStatusList = new ArrayList<>();
	    try {
	        tx = session.beginTransaction();
	        Query query = session.createQuery("SELECT s.substatus FROM SubStatus s"); // Assuming 'substatus' is a property of SubStatus entity
	        subStatusList = query.list();
	        tx.commit();
	    } catch (HibernateException e) {
	        if (tx != null) {
	            tx.rollback();
	        }
	        logger.error("Error occurred while fetching sub status list: " + e.getMessage());
	    } finally {
	        session.close();
	    }
	    return subStatusList;
	}

	@Override
	public List<CorporateLead> listB2BleadFollowUp(Date startdate, Date enddate, String callerName) {
		SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy");
	      String sdate = format.format(startdate);
	      String edate = format.format(enddate);
	     
	      Session session = sessionFactory.openSession();
	      StringBuffer query = new StringBuffer(1600);
	      query.append("SELECT "
	               + "LA.CLIENT_NAME \"fullName\",LA.DESIGNATION \"designation\",LA.MO_CORPORATE_ID \"mo_corporate_id\",LA.CONTACT_NO \"contactNo\",LA.EMAIL \"emailId\","
	               + "SCD.SOURCE \"source\",SCD.SOURCE_THROUGH \"sourceThrough\",LA.CITY \"city\",LA.COUNTRY \"country\" ,LA.COVERAGE_LOCATION \"coverage_location\","
	               + "LA.AGE \"age\",SCD.GENDER \"gender\",SCD.CREATED_BY \"createdBy\", SCD.INQUIRY_TYPE\"inquiry_type\","
	               + "SCD.REQUESTDATETIME \"createdDate\",LA.QUERY \"query\",IP.RECORD_ID \"lmsRecordId\","
	               + "SCD.SOURCE_LANDINGPAGE \"sourceSite\",SCD.REFERER \"referer\","
	               + "LA.LEAD_DATE \"leadDate\",LA.ASSIGN_DATE \"assignDate\",LA.Member_Id \"member_id\",LA.LEADER_NAME \"leader_name\",LA.WhatsApp_No \"whatsapp_no\" ,LA.SUB_STATUS \"substatus\", LA.FOLLOWUP_DATES \"followupDate\","
	               + "LA.STATUS \"Status\",LA.LEAD_STATUS \"leadStatus\",LAF.VALID_INVALID \"ValidInvalid\",LAF.VALIIN_REASON \"ValidInvalidReason\",LAF.ENQUIRYSTATUS \"enquirystatus\",LAF.STATUS_REASON \"statusreason\",LAF.FOLLOWUP_TYPE \"followup_type\",LAF.NEXT_FOLLOWUP_TYPE \"next_followup_type\", SCD.OTPV \"otpv\""
	               + ",LA.NO_OF_FOLLOWUPS \"no_of_followups\",LA.COMPANY_NAME \"company_name\",LA.CMENAME \"cmename\", LA.NO_OF_EMP \"no_of_emp\",LAF.FEEDBACK \"closerremark\",LAF.CORPORATE_PRODUCT \"product\",LAF.SUB_PRODUCT \"subproduct\",LA.CREATED_BY \"createdby\",LA.CALLER_NAME \"assignto\",LA.PKG_PITCHED \"pkg_pitched\",LAF.UPDATED_BY \"updatedBy\",LAF.CURRENT_DATE \"updatedDate\",LAF.HEALTH_CARE_TYPE \"HEALTH_CARE_TYPE\",LAF.CONTRACT_VALUE \"contract_value\""
	               + "FROM SUBSCRIBER_CONTACT_DETAILS SCD "
	               + "LEFT OUTER JOIN IHP_PROCESSING IP ON (SCD.RECORD_ID = IP.QUE_ID) "
	               + "LEFT OUTER JOIN LEAD_ALLSOURCE LA ON (LA.RECORD_ID = IP.RECORD_ID)"
	               + "LEFT OUTER JOIN (  select max(FEEDBACK_ID) FEEDBACK_ID, RECORD_ID from LEAD_ALLSOURCE_FEEDBACK GROUP BY RECORD_ID ) allfeedback1 ON  ( LA.RECORD_ID = allfeedback1.RECORD_ID) "
	               + "LEFT OUTER JOIN LEAD_ALLSOURCE_FEEDBACK LAF ON ( allfeedback1.FEEDBACK_ID = LAF.FEEDBACK_ID) WHERE "
	               + "SCD.INQUIRY_TYPE='NORMAL' AND LA.SUB_STATUS='Assign To B2B' AND ");
	     
	      query.append("(SCD.REQUESTDATETIME BETWEEN to_date('" + sdate
	              + " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') AND " + "to_date('"
	              + edate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm'))");
    
	      query.append(" AND LA.ENABLE=1 AND (LAF.STATUS_REASON! ='Duplicate Lead' OR LAF.STATUS_REASON ! ='Fake Lead' OR LAF.STATUS_REASON IS NULL) ORDER BY LA.RECORD_ID DESC");
	      Query sql = session.createSQLQuery(query.toString())
	               .addScalar("lmsRecordId", Hibernate.INTEGER)
	               .addScalar("fullName", Hibernate.STRING)
	               .addScalar("designation",Hibernate.STRING)
	               .addScalar("mo_corporate_id", Hibernate.INTEGER)
	               .addScalar("contactNo", Hibernate.STRING)
	               .addScalar("emailId", Hibernate.STRING)
	               .addScalar("source", Hibernate.STRING)
	               .addScalar("sourceThrough", Hibernate.STRING)
	               .addScalar("city", Hibernate.STRING)
	               .addScalar("country", Hibernate.STRING)
	               .addScalar("coverage_location", Hibernate.STRING)
	               .addScalar("age", Hibernate.STRING)
	               .addScalar("gender", Hibernate.STRING)
	               .addScalar("createdby", Hibernate.STRING)
	               .addScalar("inquiry_type",Hibernate.STRING)
	               .addScalar("createdDate", Hibernate.TIMESTAMP)
	               .addScalar("query", Hibernate.STRING)
	               .addScalar("sourceSite", Hibernate.STRING)
	               .addScalar("referer", Hibernate.STRING)
	               .addScalar("leadDate", Hibernate.TIMESTAMP)
	               .addScalar("assignDate" , Hibernate.TIMESTAMP)             
	               .addScalar("member_id", Hibernate.STRING)
	               .addScalar("leader_name", Hibernate.STRING)
	               .addScalar("whatsapp_no", Hibernate.STRING)
	               .addScalar("substatus", Hibernate.STRING)
	               .addScalar("followupDate", Hibernate.TIMESTAMP)
	               .addScalar("Status", Hibernate.STRING)
	               .addScalar("followup_type", Hibernate.STRING)
	               .addScalar("next_followup_type", Hibernate.STRING)
	               .addScalar("no_of_followups", Hibernate.INTEGER)
	               .addScalar("leadStatus", Hibernate.STRING)
	               .addScalar("ValidInvalid", Hibernate.STRING)
	               .addScalar("ValidInvalidReason", Hibernate.STRING)
	               .addScalar("enquirystatus", Hibernate.STRING)
	               .addScalar("statusreason", Hibernate.STRING)
	               .addScalar("otpv", Hibernate.STRING)
	               .addScalar("company_name", Hibernate.STRING)
	               .addScalar("no_of_emp", Hibernate.STRING)
	               .addScalar("product", Hibernate.STRING)
	               .addScalar("subproduct", Hibernate.STRING)
	               .addScalar("closerremark", Hibernate.STRING)
	               .addScalar("HEALTH_CARE_TYPE",Hibernate.STRING)
	               .addScalar("assignto", Hibernate.STRING) 
	               .addScalar("pkg_pitched", Hibernate.STRING)
	               .addScalar("updatedBy", Hibernate.STRING)
	               .addScalar("updatedDate", Hibernate.TIMESTAMP)
	               .addScalar("contract_value", Hibernate.INTEGER)
	               .addScalar("cmename", Hibernate.STRING)
	               .setResultTransformer(Transformers.aliasToBean(CorporateLead.class));

	      sql.setFetchSize(50);
	      @SuppressWarnings("unchecked")
	      List<CorporateLead> query1 = (List<CorporateLead>) sql.list();
	      session.close();

	      return query1;
	}

	@Override
	public String getB2Bguser() {
		Session session = sessionFactory.openSession();
	      Transaction tx = session.beginTransaction();
	      Criteria c=session.createCriteria(Department.class);  
	      c.add(Restrictions.eq("dept","B2B_GENETICS"));  
	      c.setProjection(Projections.property("departmentAdmin"));
	      String query =(String) c.uniqueResult();
	      session.flush();
	      tx.commit();
	      session.close();
	      logger.info(query);
	      return query;
	}

	@Override
	public List<String> getEnquiryStatusList() {
		 Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			Query Sql = session.createSQLQuery("SELECT STATUS FROM IHP_STATUSENQUIRY WHERE  department ='CORPORATE'");

			@SuppressWarnings("rawtypes")
			List enquirystatuslist =  Sql.list();
			tx.commit();
			session.close();
		    return enquirystatuslist;
	}

	@Override
	public String listB2BFeedbacksForRecordID(String recordID) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = session.createQuery("select TO_CHAR(allfeedback.AllLead.record_id),"
				+ " allfeedback.enquiryStatus,"
				+ "TO_CHAR(allfeedback.closerremark),"
				+ "allfeedback.next_followup_type,"
				+ "allfeedback.attachment,"
				+ "allfeedback.followdate,"
				+ "allfeedback.currentdate, "
				+ "allfeedback.updatedBy "
				+ "from AllFeedback as allfeedback where allfeedback.AllLead.record_id =" + recordID + " order by allfeedback.feedbackid desc");
		List getjson = query.list();
		String getFeedback = UtilityClass.convertorJson(getjson);
		logger.info(getFeedback);
		session.flush();
		tx.commit();
		session.close();
		return getFeedback;
	}

	@Override
	public void updateB2BInquirytype(int quid, String empno, String type, String corporate_email) {
		Session session = sessionFactory.openSession();
	      Transaction tx = session.beginTransaction();
	      String updatequery = "update SUBSCRIBER_CONTACT_DETAILS set NO_OF_EMP = ?,INQUIRY_TYPE=?,CORPORATE_EMIAL=? where RECORD_ID=? ";
	      Query q = session.createSQLQuery(updatequery);
	   
	      q.setString(0, empno);
	      q.setString(1, type);
	      q.setString(2, corporate_email);
	      q.setInteger(3, quid);
	     
	      q.executeUpdate();
	      session.flush();
	      tx.commit();
	      session.close();

	      logger.info("updateB2BInquirytype");
	}

	@Override
	public void saveClientDetails(Long clientId, MultipartFile companyLogo, String companyName, MultipartFile appLogo,
			String appName, MultipartFile splashScreen, MultipartFile clientsLogo, String customerCareDetails,
			MultipartFile termsAndConditionsIcon, MultipartFile aboutUsIcon, String dashboardMenu, String copyRightYear,
			MultipartFile appBgImage, MultipartFile helpCenterIcon, String aboutUs, String termsAndConditions) {
		System.out.println("Inside saveClientDetails");
	   

	   
	  
	  
	   
	   
	  
	   
	  
	   
	   
	   
	    
	   
	   
	    Session session = null;
	    Transaction transaction = null;
	    PreparedStatement preparedStatement = null;

	    try {
	        session = customSessionFactory.openSession();
	        transaction = session.beginTransaction();
	        
	        String sqlInsert = "INSERT INTO Clients_details (record_id, client_Id, Company_Logo, Company_Name, App_Logo, App_Name, " +
	                           "Splash_Screen, Clients_Logo, Customer_Care_Details, Terms_And_Conditions_Icon,  About_Us_Icon, " +
	                           "Dashboard_Menu, Copy_Right_Year, App_Bg_Image, Help_Center_Icon, About_Us,  Terms_And_Conditions) " +
	                           "VALUES (clientrecordid_seq.NEXTVAL, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
	        System.out.println("sqlInsert="+sqlInsert);
	        preparedStatement = session.connection().prepareStatement(sqlInsert);
	        preparedStatement.setLong(1, clientId);
	        preparedStatement.setString(2, companyLogo.getOriginalFilename()); // Save image file name
	        preparedStatement.setString(3, companyName);
	        preparedStatement.setString(4, appLogo.getOriginalFilename()); // Save image file name
	        preparedStatement.setString(5, appName);
	        preparedStatement.setString(6, splashScreen.getOriginalFilename()); // Save image file name
	        preparedStatement.setString(7, clientsLogo.getOriginalFilename()); // Save image file name
	        preparedStatement.setString(8, customerCareDetails);
	        preparedStatement.setString(9,  termsAndConditionsIcon.getOriginalFilename());
	        preparedStatement.setString(10, aboutUsIcon.getOriginalFilename());
	        preparedStatement.setString(11, dashboardMenu);
	        preparedStatement.setString(12, copyRightYear);
	        preparedStatement.setString(13, appBgImage.getOriginalFilename()); // Save image file name
	        preparedStatement.setString(14, helpCenterIcon.getOriginalFilename()); // Save image file name
	        preparedStatement.setString(15,aboutUs ); // Save image file name
	        //System.out.println("About Us: " + aboutUs);
	        preparedStatement.setString(16, termsAndConditions); // Save image file name
	        //System.out.println("Terms and Conditions: " + termsAndConditions);
	        preparedStatement.executeUpdate();
	        
	        transaction.commit();
	    } catch (Exception e) {
	       
	        e.printStackTrace();
	    } finally {
	        try {
	            if (preparedStatement != null) {
	                preparedStatement.close();
	            }
	            if (session != null) {
	                session.close();
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}

	@Override
	public void saveBannerDetails(Long clientId, List<MultipartFile> bannerImages, List<String> bannerUrls) {
		System.out.println("Inside saveBannerDetails");
	    Session session = null;
	    Transaction transaction = null;
	    PreparedStatement preparedStatement = null;

	    try {
	        session = customSessionFactory.openSession();
	        transaction = session.beginTransaction();
	        
	        String sqlInsert = "INSERT INTO Banner (client_Id, banner_Images, banner_Urls) VALUES (?, ?, ?)";
	        preparedStatement = session.connection().prepareStatement(sqlInsert);
	        
	        for (int i = 0; i < bannerImages.size(); i++) {
	            MultipartFile bannerImage = bannerImages.get(i);
	            String bannerUrl = bannerUrls.get(i);
	            
	            preparedStatement.setLong(1, clientId);
	            preparedStatement.setString(2, bannerImage.getOriginalFilename());
	            preparedStatement.setString(3, bannerUrl);
	            preparedStatement.addBatch();
	        }
	        
	        preparedStatement.executeBatch();
	        transaction.commit();
	    } catch (Exception e) {
	        if (transaction != null) {
	            transaction.rollback();
	        }
	        e.printStackTrace();
	    } finally {
	        try {
	            if (preparedStatement != null) {
	                preparedStatement.close();
	            }
	            if (session != null) {
	                session.close();
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}

	@Override
	public void saveProductDetails(Long clientId, List<String> productNames, List<MultipartFile> productImages) {
		System.out.println("Inside saveProductDetails");
	    Session session = null;
	    Transaction transaction = null;
	    PreparedStatement preparedStatement = null;

	    try {
	        session = customSessionFactory.openSession();
	        transaction = session.beginTransaction();
	        
	        String sqlInsert = "INSERT INTO Product (client_Id, product_Images, product_Names) VALUES (?, ?, ?)";
	        preparedStatement = session.connection().prepareStatement(sqlInsert);
	        
	        for (int i = 0; i < productImages.size(); i++) {
	            MultipartFile productImage = productImages.get(i);
	            String productName = productNames.get(i);
	            
	            preparedStatement.setLong(1, clientId);
	            preparedStatement.setString(2, productImage.getOriginalFilename());
	            preparedStatement.setString(3, productName);
	            preparedStatement.addBatch();
	        }
	        
	        preparedStatement.executeBatch();
	        transaction.commit();
	    } catch (Exception e) {
	        if (transaction != null) {
	            transaction.rollback();
	        }
	        e.printStackTrace();
	    } finally {
	        try {
	            if (preparedStatement != null) {
	                preparedStatement.close();
	            }
	            if (session != null) {
	                session.close();
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}


	@Override
	public void saveBurgerDetails(Long clientId, List<String> burgerMenus, List<MultipartFile> burgerIcons) {
	    System.out.println("Inside saveBurgerDetails");

	    // Print clientId
	    System.out.println("Client ID: " + clientId);

	    // Print details for each burger menu and icon
	    for (int i = 0; i < burgerIcons.size(); i++) {
	       // System.out.println("Burger Menu: " + burgerMenus.get(i));
	       // System.out.println("Burger Icon: " + burgerIcons.get(i).getOriginalFilename());
	    }

	    Session session = null;
	    Transaction transaction = null;
	    PreparedStatement preparedStatement = null;

	    try {
	        session = customSessionFactory.openSession();
	        transaction = session.beginTransaction();

	        String sqlInsert = "INSERT INTO Burger (client_Id, burger_Menus, burger_Icons) VALUES (?, ?, ?)";
	        preparedStatement = session.connection().prepareStatement(sqlInsert);

	        for (int i = 0; i < burgerIcons.size(); i++) {
	            MultipartFile burgerIcon = burgerIcons.get(i);
	            String burgerMenu = burgerMenus.get(i);

	            preparedStatement.setLong(1, clientId);
	            preparedStatement.setString(2, burgerMenu);
	            preparedStatement.setString(3, burgerIcon.getOriginalFilename());
	            preparedStatement.addBatch();
	        }

	        preparedStatement.executeBatch();
	        transaction.commit();
	    } catch (Exception e) {
	        if (transaction != null) {
	            transaction.rollback();
	        }
	        e.printStackTrace();
	    } finally {
	        try {
	            if (preparedStatement != null) {
	                preparedStatement.close();
	            }
	            if (session != null) {
	                session.close();
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}

	@Override
	public List<CorporateLead> listMVTleadFollowUp(Date startdate, Date enddate, String callername) {
		SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy");
	      String sdate = format.format(startdate);
	      String edate = format.format(enddate);
	     
	      Session session = sessionFactory.openSession();
	      StringBuffer query = new StringBuffer(1600);
	      query.append("SELECT "
	               + "LA.CLIENT_NAME \"fullName\",LA.DESIGNATION \"designation\",LA.MO_CORPORATE_ID \"mo_corporate_id\",LA.CONTACT_NO \"contactNo\",LA.EMAIL \"emailId\","
	               + "SCD.SOURCE \"source\",SCD.SOURCE_THROUGH \"sourceThrough\",LA.CITY \"city\",LA.COUNTRY \"country\" ,LA.COVERAGE_LOCATION \"coverage_location\","
	               + "LA.AGE \"age\",SCD.GENDER \"gender\",SCD.CREATED_BY \"createdBy\", SCD.INQUIRY_TYPE\"inquiry_type\","
	               + "SCD.REQUESTDATETIME \"createdDate\",SCD.QUERY \"query\",IP.RECORD_ID \"lmsRecordId\","
	               + "SCD.SOURCE_LANDINGPAGE \"sourceSite\",SCD.REFERER \"referer\","
	               + "LA.LEAD_DATE \"leadDate\",LA.ASSIGN_DATE \"assignDate\",LA.Member_Id \"member_id\",LA.LEADER_NAME \"leader_name\",LA.WhatsApp_No \"whatsapp_no\" ,LA.SUB_STATUS \"substatus\", LA.FOLLOWUP_DATES \"followupDate\","
	               + "LA.STATUS \"Status\",LA.LEAD_STATUS \"leadStatus\",LAF.VALID_INVALID \"ValidInvalid\",LAF.VALIIN_REASON \"ValidInvalidReason\",LAF.ENQUIRYSTATUS \"enquirystatus\",LAF.STATUS_REASON \"statusreason\",LAF.FOLLOWUP_TYPE \"followup_type\",LAF.NEXT_FOLLOWUP_TYPE \"next_followup_type\", SCD.OTPV \"otpv\""
	               + ",LA.NO_OF_FOLLOWUPS \"no_of_followups\",LA.COMPANY_NAME \"company_name\",LAF.TREATMENT_COUNTRY \"treatment_country\", LA.NO_OF_EMP \"no_of_emp\",LAF.FEEDBACK \"closerremark\",LAF.CORPORATE_PRODUCT \"product\",LAF.SUB_PRODUCT \"subproduct\",LA.CREATED_BY \"createdby\",LA.CALLER_NAME \"assignto\",LA.PKG_PITCHED \"pkg_pitched\",LAF.UPDATED_BY \"updatedBy\",LAF.CURRENT_DATE \"updatedDate\",LAF.HEALTH_CARE_TYPE \"HEALTH_CARE_TYPE\",LAF.CONTRACT_VALUE \"contract_value\""
	               + "FROM SUBSCRIBER_CONTACT_DETAILS SCD "
	               + "LEFT OUTER JOIN IHP_PROCESSING IP ON (SCD.RECORD_ID = IP.QUE_ID) "
	               + "LEFT OUTER JOIN LEAD_ALLSOURCE LA ON (LA.RECORD_ID = IP.RECORD_ID)"
	               + "LEFT OUTER JOIN (  select max(FEEDBACK_ID) FEEDBACK_ID, RECORD_ID from LEAD_ALLSOURCE_FEEDBACK GROUP BY RECORD_ID ) allfeedback1 ON  ( LA.RECORD_ID = allfeedback1.RECORD_ID) "
	               + "LEFT OUTER JOIN LEAD_ALLSOURCE_FEEDBACK LAF ON ( allfeedback1.FEEDBACK_ID = LAF.FEEDBACK_ID) WHERE "
	               + "SCD.INQUIRY_TYPE='MVT' AND LA.SUB_STATUS='Assign To MVT' AND ");
	     
	      query.append("(LA.FOLLOWUP_DATES BETWEEN to_date('" + sdate
	              + " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') AND " + "to_date('"
	              + edate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm'))");
    
	      query.append(" AND LA.ENABLE=1 AND (LAF.STATUS_REASON! ='Duplicate Lead' OR LAF.STATUS_REASON ! ='Fake Lead' OR LAF.STATUS_REASON IS NULL) ORDER BY LA.RECORD_ID DESC");
	      Query sql = session.createSQLQuery(query.toString())
	               .addScalar("lmsRecordId", Hibernate.INTEGER).addScalar("fullName", Hibernate.STRING).addScalar("designation",Hibernate.STRING)
	               .addScalar("mo_corporate_id", Hibernate.INTEGER).addScalar("contactNo", Hibernate.STRING).addScalar("emailId", Hibernate.STRING)
	               .addScalar("source", Hibernate.STRING).addScalar("sourceThrough", Hibernate.STRING)
	               .addScalar("city", Hibernate.STRING).addScalar("country", Hibernate.STRING).addScalar("coverage_location", Hibernate.STRING).addScalar("age", Hibernate.STRING)
	               .addScalar("gender", Hibernate.STRING).addScalar("createdby", Hibernate.STRING).addScalar("inquiry_type",Hibernate.STRING)
	               .addScalar("createdDate", Hibernate.TIMESTAMP).addScalar("query", Hibernate.STRING)
	               .addScalar("sourceSite", Hibernate.STRING).addScalar("referer", Hibernate.STRING)
	               .addScalar("leadDate", Hibernate.TIMESTAMP).addScalar("assignDate" , Hibernate.TIMESTAMP)
	               
	               .addScalar("member_id", Hibernate.STRING).addScalar("leader_name", Hibernate.STRING)
	               .addScalar("whatsapp_no", Hibernate.STRING).addScalar("substatus", Hibernate.STRING)
	               .addScalar("followupDate", Hibernate.TIMESTAMP).addScalar("Status", Hibernate.STRING)
	               .addScalar("followup_type", Hibernate.STRING).addScalar("next_followup_type", Hibernate.STRING).addScalar("no_of_followups", Hibernate.INTEGER)
	               .addScalar("leadStatus", Hibernate.STRING)
	               .addScalar("ValidInvalid", Hibernate.STRING)
	               .addScalar("ValidInvalidReason", Hibernate.STRING)
	               .addScalar("enquirystatus", Hibernate.STRING)
	               .addScalar("statusreason", Hibernate.STRING)
	               .addScalar("otpv", Hibernate.STRING).addScalar("company_name", Hibernate.STRING)
	               .addScalar("no_of_emp", Hibernate.STRING)
	               .addScalar("product", Hibernate.STRING)
	               .addScalar("subproduct", Hibernate.STRING)
	               .addScalar("closerremark", Hibernate.STRING)
	               .addScalar("HEALTH_CARE_TYPE",Hibernate.STRING)
	               .addScalar("TREATMENT_COUNTRY",Hibernate.STRING)
	               .addScalar("assignto", Hibernate.STRING) .addScalar("pkg_pitched", Hibernate.STRING).addScalar("updatedBy", Hibernate.STRING).addScalar("updatedDate", Hibernate.TIMESTAMP).addScalar("contract_value", Hibernate.INTEGER)
	               .setResultTransformer(Transformers.aliasToBean(CorporateLead.class));

	      sql.setFetchSize(50);
	      @SuppressWarnings("unchecked")
	      List<CorporateLead> query1 = (List<CorporateLead>) sql.list();
	      session.close();

	      return query1;

	}

	@Override
	public String getMVTuser() {
		Session session = sessionFactory.openSession();
	      Transaction tx = session.beginTransaction();
	      Criteria c=session.createCriteria(Department.class);  
	      c.add(Restrictions.eq("dept","MVT"));  
	      c.setProjection(Projections.property("departmentAdmin"));
	      String query =(String) c.uniqueResult();
	      session.flush();
	      tx.commit();
	      session.close();
	      logger.info(query);
	      return query;
	}

	
	@Override
	public List<String> getEnquiryStatus() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		String query=null;
		
			 query = "select status from Ihp_Statusenquiry Order By status asc";
		
		
		
		@SuppressWarnings("unchecked")
		List<String> statusEnquiryList = this.sessionFactory.getCurrentSession().createSQLQuery(query).list();
		tx.commit();
		session.close();
		if(statusEnquiryList.size()>0)
			return statusEnquiryList;
		return null;
	}

	
	@SuppressWarnings("unchecked")
	@Override
	public Integer getMVTFollowUpCount(int id) {
	    Session session = sessionFactory.getCurrentSession();
	    Transaction tx = session.beginTransaction();
	    
	    // Create and execute the query
	    Query countquery = session.createSQLQuery("SELECT NO_OF_FOLLOWUPS FROM LEAD_ALLSOURCE WHERE RECORD_ID = :id");
	    countquery.setParameter("id", id); // Use parameter binding to prevent SQL injection
	    
	    List<Integer> followUpCountList = countquery.list();
	    tx.commit();
	    session.close();
	    
	    // Initialize followUpCount to 0
	    Integer followUpCount = 0;
	    
	    // Check if the list is not empty and the first element is not null
	    if (followUpCountList != null && !followUpCountList.isEmpty() && followUpCountList.get(0) != null) {
	        followUpCount = followUpCountList.get(0); // Directly use the Integer value
	    }
	    
	    logger.info("followUpCount :: " + followUpCount);
	    return followUpCount;
	}

	@Override
	public List<String> getB2BCities(String Id) {
		 Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			Query Sql = session.createSQLQuery("select city_name from B2B_CITIES where Country_Id ='"+Id+"'");
			@SuppressWarnings("rawtypes")
			List listofcities =  Sql.list();
			tx.commit();
			session.close();
		    return listofcities;
	}

	@Override
	public List<CorporateLead> listfoodhandlerleadFollowUp(Date startdate, Date enddate, String callername) {
		  SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy");
	      String sdate = format.format(startdate);
	      String edate = format.format(enddate);
	     
	      Session session = sessionFactory.openSession();
	      StringBuffer query = new StringBuffer(1600);
	      query.append("SELECT "
	               + "LA.CLIENT_NAME \"fullName\",LA.DESIGNATION \"designation\",LA.MO_CORPORATE_ID \"mo_corporate_id\",LA.CONTACT_NO \"contactNo\",LA.EMAIL \"emailId\","
	               + "SCD.SOURCE \"source\",SCD.SOURCE_THROUGH \"sourceThrough\",LA.CITY \"city\",LA.COVERAGE_LOCATION \"coverage_location\","
	               + "LA.AGE \"age\",SCD.GENDER \"gender\",SCD.CREATED_BY \"createdBy\", SCD.INQUIRY_TYPE\"inquiry_type\","
	               + "SCD.REQUESTDATETIME \"createdDate\",SCD.QUERY \"query\",IP.RECORD_ID \"lmsRecordId\","
	               + "SCD.SOURCE_LANDINGPAGE \"sourceSite\",SCD.REFERER \"referer\",SCD.UTM_SOURCE \"utm_source\","
	               + "SCD.UTM_MEDIUM \"utm_medium\",SCD.UTM_CAMPAIGN \"utm_campaign\",SCD.UTM_TERM \"utm_term\",SCD.UTM_GROUP \"utm_group\",SCD.UTM_DEVICE \"utm_device\","
	               + "LA.LEAD_DATE \"leadDate\",LA.ASSIGN_DATE \"assignDate\",LA.SUB_STATUS \"substatus\", LA.FOLLOWUP_DATES \"followupDate\", LAF.CC \"cc\", LAF.SENDTO \"sendTo\", LAF.SUBJECT \"subject\", LAF.BODY \"body\","
	               + "LA.STATUS \"Status\",LA.LEAD_STATUS \"leadStatus\",LAF.VALID_INVALID \"ValidInvalid\",LAF.VALIIN_REASON \"ValidInvalidReason\",LAF.ENQUIRYSTATUS \"enquirystatus\",LAF.STATUS_REASON \"statusreason\",LAF.FOLLOWUP_TYPE \"followup_type\",LAF.NEXT_FOLLOWUP_TYPE \"next_followup_type\", SCD.OTPV \"otpv\""
	               + ",LA.NO_OF_FOLLOWUPS \"no_of_followups\",LA.COMPANY_NAME \"company_name\", LA.NO_OF_EMP \"no_of_emp\",LAF.FEEDBACK \"closerremark\",LAF.CORPORATE_PRODUCT \"product\",LAF.SUB_PRODUCT \"subproduct\",LA.CREATED_BY \"createdby\",LA.CALLER_NAME \"assignto\",LA.PKG_PITCHED \"pkg_pitched\",LAF.UPDATED_BY \"updatedBy\",LAF.CURRENT_DATE \"updatedDate\",LAF.CHECKUP_TYPE \"checkup_type\",LAF.CONTRACT_VALUE \"contract_value\""
	               + "FROM SUBSCRIBER_CONTACT_DETAILS SCD "
	               + "LEFT OUTER JOIN IHP_PROCESSING IP ON (SCD.RECORD_ID = IP.QUE_ID) "
	               + "LEFT OUTER JOIN LEAD_ALLSOURCE LA ON (LA.RECORD_ID = IP.RECORD_ID)"
	               + "LEFT OUTER JOIN (  select max(FEEDBACK_ID) FEEDBACK_ID, RECORD_ID from LEAD_ALLSOURCE_FEEDBACK GROUP BY RECORD_ID ) allfeedback1 ON  ( LA.RECORD_ID = allfeedback1.RECORD_ID) "
	               + "LEFT OUTER JOIN LEAD_ALLSOURCE_FEEDBACK LAF ON ( allfeedback1.FEEDBACK_ID = LAF.FEEDBACK_ID) WHERE "
	               + "SCD.INQUIRY_TYPE='CORPORATE' AND LA.SUB_STATUS  IN('Assign To FSSAI') AND ");
	     
	      query.append("(LA.FOLLOWUP_DATES BETWEEN to_date('" + sdate
	              + " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') AND " + "to_date('"
	              + edate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm'))");

	      if (callername != null && !callername.trim().isEmpty() && !callername.equalsIgnoreCase("all"))
	      {
	         query.append("AND (LA.CALLER_NAME = '" + callername + "') ");
	      }      
	      query.append(" AND LA.ENABLE=1 AND (LAF.STATUS_REASON! ='Duplicate Lead' OR LAF.STATUS_REASON ! ='Fake Lead' OR LAF.STATUS_REASON IS NULL) ORDER BY LA.RECORD_ID DESC");
	      Query sql = session.createSQLQuery(query.toString())
	               .addScalar("lmsRecordId", Hibernate.INTEGER).addScalar("fullName", Hibernate.STRING).addScalar("designation",Hibernate.STRING)
	               .addScalar("mo_corporate_id", Hibernate.INTEGER).addScalar("contactNo", Hibernate.STRING).addScalar("emailId", Hibernate.STRING)
	               .addScalar("source", Hibernate.STRING).addScalar("sourceThrough", Hibernate.STRING)
	               .addScalar("city", Hibernate.STRING).addScalar("coverage_location", Hibernate.STRING).addScalar("age", Hibernate.STRING)
	               .addScalar("gender", Hibernate.STRING).addScalar("createdby", Hibernate.STRING).addScalar("inquiry_type",Hibernate.STRING)
	               .addScalar("createdDate", Hibernate.TIMESTAMP).addScalar("query", Hibernate.STRING)
	               .addScalar("sourceSite", Hibernate.STRING).addScalar("referer", Hibernate.STRING)
	               .addScalar("utm_source", Hibernate.STRING).addScalar("utm_medium", Hibernate.STRING)
	               .addScalar("utm_campaign", Hibernate.STRING)
	               .addScalar("utm_group", Hibernate.STRING).addScalar("utm_device", Hibernate.STRING).addScalar("utm_term", Hibernate.STRING)
	               .addScalar("leadDate", Hibernate.TIMESTAMP).addScalar("assignDate" , Hibernate.TIMESTAMP)
	               .addScalar("substatus", Hibernate.STRING)
	               .addScalar("followupDate", Hibernate.TIMESTAMP).addScalar("cc", Hibernate.STRING).addScalar("sendTo", Hibernate.STRING).addScalar("subject", Hibernate.STRING).addScalar("body", Hibernate.STRING).addScalar("Status", Hibernate.STRING)
	               .addScalar("followup_type", Hibernate.STRING).addScalar("next_followup_type", Hibernate.STRING).addScalar("no_of_followups", Hibernate.INTEGER)
	               .addScalar("leadStatus", Hibernate.STRING)
	               .addScalar("ValidInvalid", Hibernate.STRING)
	               .addScalar("ValidInvalidReason", Hibernate.STRING)
	               .addScalar("enquirystatus", Hibernate.STRING)
	               .addScalar("statusreason", Hibernate.STRING)
	               .addScalar("otpv", Hibernate.STRING).addScalar("company_name", Hibernate.STRING)
	               .addScalar("no_of_emp", Hibernate.STRING)
	               .addScalar("product", Hibernate.STRING)
	               .addScalar("subproduct", Hibernate.STRING)
	               .addScalar("closerremark", Hibernate.STRING)
	               .addScalar("checkup_type", Hibernate.STRING)
	               .addScalar("assignto", Hibernate.STRING) .addScalar("pkg_pitched", Hibernate.STRING).addScalar("updatedBy", Hibernate.STRING).addScalar("updatedDate", Hibernate.TIMESTAMP).addScalar("contract_value", Hibernate.INTEGER)
	               .setResultTransformer(Transformers.aliasToBean(CorporateLead.class));

	      sql.setFetchSize(50);
	      @SuppressWarnings("unchecked")
	      List<CorporateLead> query1 = (List<CorporateLead>) sql.list();
	      session.close();
	      return query1;
	}


	@Override
	public void saveHCTLead(String clname, String middleName, String lastName, String treatmentRequirement, String edd,
			String country, String state, String state2, String city, String leadDate, String insuranceName,
			String approximateCost, String orgnizationName, String email, String query,String contact_no) {
		 Session session = sessionFactory.openSession();
		    Transaction transaction = null;

		    try {
		        transaction = session.beginTransaction();

		        // Get the next value from the sequence
		        String hql1 = "SELECT catalog_sequence.NEXTVAL FROM DUAL";
		        Query query1 = session.createSQLQuery(hql1);
		        Object result = query1.uniqueResult();
		        
		        // Generate record_id using the sequence result and current year
		        Calendar calendar = Calendar.getInstance();
		        int currentYear = calendar.get(Calendar.YEAR);
		        int nextYear = currentYear + 1;
		        String recordId = "HCT/" + currentYear + "-" + nextYear + "/" + result;

		        // Prepare the insert query
		        String hql = "INSERT INTO HctCreateLead (RECORD_ID, PATIENT_NAME, MIDDLE_NAME, LAST_NAME, TREATMENT_REQUIREMENT, EDD, " +
		                     "COUNTRY, STATE_NAME, CITY, LEAD_DATENAME, INSURANCE_NAME, FORM_SUB_DATE, APPROXIMATE_COST, " +
		                     "ORGNIZARION_NAME, EMAIL,QUERY,CONTACT_NO) " +
		                     "VALUES (:record_id, :clname, :middleName, :lastName, :treatmentRequirement, :edd, :country, :state, " +
		                     ":city, :leadDate, :insuranceName, CURRENT_TIMESTAMP, :approximateCost, :orgnizationName, :email, :query, :contact_no)";

		        // Set query parameters
		        Query query2 = session.createSQLQuery(hql)
		            .setParameter("record_id", recordId)
		            .setParameter("clname", clname)
		            .setParameter("middleName", middleName)
		            .setParameter("lastName", lastName)
		            .setParameter("treatmentRequirement", treatmentRequirement)
		            .setParameter("edd", edd)
		            .setParameter("country", country)
		            .setParameter("state", state)
		           
		            .setParameter("city", city)
		            .setParameter("leadDate", leadDate)
		            .setParameter("insuranceName", insuranceName)
		            .setParameter("approximateCost", approximateCost)
		            .setParameter("orgnizationName", orgnizationName)  
		            .setParameter("email", email)
		            .setParameter("query", query)
		            .setParameter("contact_no", contact_no); 
		        // Execute update
		        query2.executeUpdate();

		        // Commit the transaction
		        transaction.commit();
		    } catch (Exception e) {
		        if (transaction != null) {
		            transaction.rollback();
		        }
		        e.printStackTrace();
		    } finally {
		        session.close();
		    }     
		
	}

	@Override
	public void updateHCTLead(String recordId) {
	    Transaction tx = null;
	   Session session = sessionFactory.openSession();
	        tx = session.beginTransaction();

	        // Update query with parameter binding
	        String updateQuery = "UPDATE SUBSCRIBER_CONTACT_DETAILS SET ENABLE = 0 WHERE RECORD_ID = :recordId";
	        Query q = session.createSQLQuery(updateQuery);
	        q.setParameter("recordId", recordId);

	        // Execute the update query
	        int rowsUpdated = q.executeUpdate();
	        session.flush();
	        
	        // Commit the transaction
	        tx.commit();
	      

	    } 
	
	@Override
	public List<CorporateCustomerFeedback> getCorporateFeedback(Date startdate, Date enddate) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
		String sdate = format.format(startdate);
		String edate = format.format(enddate);


	    Session session = sessionFactory.openSession();
	    StringBuffer query = new StringBuffer(1600);

	    query.append("SELECT DISTINCT ")
	    .append(" LA.name, LA.corporate_name, LA.phone, LA.checkup, ")
	    .append(" LA.facilities, LA.experience, LA.updated_at, LA.created_at ")
	    .append(" FROM CORPORATE_CUSTOMER_FEEDBACK LA ")
	    .append(" WHERE LA.created_at BETWEEN ")
	    .append(" TO_DATE('" + sdate + " 00:00:00', 'yyyy-MM-dd HH24:MI:SS') AND ")
	    .append(" TO_DATE('" + edate + " 23:59:59', 'yyyy-MM-dd HH24:MI:SS')")
	    .append("order by LA.CREATED_AT desc");

	    Query sql = session.createSQLQuery(query.toString())
	            .addScalar("name", Hibernate.STRING).addScalar("corporate_name", Hibernate.STRING).addScalar("phone", Hibernate.STRING).addScalar("checkup", Hibernate.STRING).addScalar("facilities", Hibernate.STRING)
	            .addScalar("experience", Hibernate.STRING).addScalar("updated_at", Hibernate.TIMESTAMP).addScalar("created_at", Hibernate.TIMESTAMP)
	            .setResultTransformer(Transformers.aliasToBean(CorporateCustomerFeedback.class));

	    sql.setFetchSize(50);
	    @SuppressWarnings("unchecked")
	    List<CorporateCustomerFeedback> query1 = (List<CorporateCustomerFeedback>) sql.list();
	    session.close();
	    return query1;
	}
	}



   

	

