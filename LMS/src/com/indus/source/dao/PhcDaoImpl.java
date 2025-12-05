package com.indus.source.dao;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.apache.log4j.Logger;
import org.hibernate.Criteria;
import org.hibernate.Hibernate;
import org.hibernate.Query;
import org.hibernate.ScrollableResults;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.exception.ConstraintViolationException;
import org.hibernate.jdbc.Work;
import org.hibernate.transform.Transformers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.indus.constant.UtilityClass;
import com.indus.phc.process.Activity;
import com.indus.phc.process.IHPProduct;
import com.indus.phc.process.PHCActivityMaster;
import com.indus.phc.process.PhcFollowupsMaster;
import com.indus.phc.process.PhcGroupLocations;
import com.indus.phc.process.PhcLead;
import com.indus.phc.process.PhcSalesType;
import com.indus.phc.process.RegistrationPhc;
import com.indus.source.form.PhcForm;
import com.indus.source.form.PhcTarget;

@Repository
public class PhcDaoImpl implements PhcDao {
	
	@Autowired
	private SessionFactory sessionFactory;
	static final Logger logger = Logger.getLogger("PhcDaoImpl.class");
	

	@Override
	public void addleadphc(PhcForm phclead) {
		
		Session session = sessionFactory.getCurrentSession();
		Transaction tx = session.beginTransaction();
		session.saveOrUpdate(phclead);
		
		logger.info("Data inserted : ");
		
		session.flush();
		tx.commit();
				
	}


	@Override
	public PhcForm loadPhc(String username) {
		Session session = sessionFactory.getCurrentSession();
		Transaction tx = session.beginTransaction();
		Criteria cr = session.createCriteria(PhcForm.class);
		cr.add(Restrictions.eq("username", username));
		PhcForm li = null;
		try{
		
		li = (PhcForm)cr.uniqueResult();
			
		}catch(Exception e){
			logger.info("Print "+e);
		}
		if(li == null){
			li = new PhcForm();
		}
		
		logger.info("Data inserted : ");
		
		session.flush();
		tx.commit();
		
		
		return li;
	}


	@Override
	public void addtargetphc(PhcTarget phctarget) {
		Session session = sessionFactory.getCurrentSession();
		Transaction tx = session.beginTransaction();
		session.saveOrUpdate(phctarget);
		
		logger.info("Data inserted : ");
		
		session.flush();
		tx.commit();
		
		
	}
	
	@Override
	public PhcTarget loadPhctarget(String username) {
		Session session = sessionFactory.getCurrentSession();
		Transaction tx = session.beginTransaction();
		Criteria cr = session.createCriteria(PhcTarget.class);
		cr.add(Restrictions.eq("username", username));
		PhcTarget li = null;
		try{
		
		li = (PhcTarget)cr.uniqueResult();
			
		}catch(Exception e){
			logger.info("Print "+e);
		}
		if(li == null){
			li = new PhcTarget();
		}
		
		logger.info("Data load : ");
		
		session.flush();
		tx.commit();
		
		
		return li;
	}


	@SuppressWarnings("unchecked")
	@Override
	public List<RegistrationPhc> viewregisterPhc(Date startdate,
			Date enddate,String status,String username) 
    {
		logger.info("viewregisterPhc  : ");	
		
		List<RegistrationPhc> listmsipe = null;
		
		Session session = sessionFactory.getCurrentSession();
		Transaction tx = session.beginTransaction();

  		Criteria ltquer = session.createCriteria(RegistrationPhc.class);
  		ltquer.add(Restrictions.between("creationDate", startdate, enddate));
  		ltquer.add(Restrictions.eq("status", status));
  		ltquer.addOrder(Order.desc("record_id")); 
  		ltquer.add(Restrictions.eq("enable", true));
		listmsipe = (List<RegistrationPhc>) ltquer.list();
		logger.info("viewTransactionReport  : "+listmsipe);

		session.flush();
		tx.commit();
		
		
		return listmsipe;
	}


	@Override
	public boolean addPhc(RegistrationPhc addphc) {
	   Session session = sessionFactory.getCurrentSession();
		Transaction tx = session.beginTransaction();
		session.saveOrUpdate(addphc);		
		try {
			session.flush();
			tx.commit();
		} catch (ConstraintViolationException e) {

			return false;
		} finally {
			session.close();
		}
		return true;
	}


	public RegistrationPhc getRegistrationPhcObject(Integer id) {

		Session session = sessionFactory.getCurrentSession();
		Transaction tx = session.beginTransaction();
				
		RegistrationPhc phcfeed = (RegistrationPhc) session.get(RegistrationPhc.class, id);		
			
		Hibernate.initialize(phcfeed.getRegister_Feedbacks());
		
		session.flush();
		tx.commit();
		
		logger.info("data inserted");
		
		return phcfeed;
	}
     public Activity getactivityPhcObject(Integer id) {
		
		Session session = sessionFactory.getCurrentSession();
		Transaction tx = session.beginTransaction();
				
		Activity phcfeed1 = (Activity) session.get(Activity.class, id);		
		session.flush();
		tx.commit();
		
		logger.info("data inserted");
		return phcfeed1;
	}

	@Override
	public void updatePhc(RegistrationPhc updatephc) {

		Session session = sessionFactory.getCurrentSession();
		Transaction tx = session.beginTransaction();		
	    session.update(updatephc);		
		session.flush();
		tx.commit();
		
		logger.info("data inserted");
	}


	@Override
	public List<Activity> viewActivityList(String startdate,
			String enddate) {
		
		List<Activity> listmsipe = null;	
		
		Session session = sessionFactory.getCurrentSession();	
		
		logger.info("view "+session.hashCode());
		Transaction tx = session.beginTransaction();	
			
		Query ltquer = session.createQuery("select activity from Activity as activity "
				+ "where activity.creation_datetime between to_date('"
				+ startdate
		        + " 12:00:00 AM ','dd-mm-yyyy HH:MI:SS am') AND to_date('"
		        + enddate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm') order by activity.record_id desc");
  		
       
		listmsipe = (List<Activity>) ltquer.list();
		
		logger.info("viewTransactionReport  : "+listmsipe);

		session.flush();
		tx.commit();
		
		
		return listmsipe;
	}


	@Override
	public void addPhcActivity(Activity addactivity) {

		Session session = sessionFactory.getCurrentSession();
		Transaction tx = session.beginTransaction();
		session.saveOrUpdate(addactivity);		

		logger.info("addPhcActivity : "+addactivity);
		
		session.flush();
		tx.commit();
		
		logger.info("data inserted");
	}


	@Override
	public List getActivityByType(String activitytype, String userName) {
		
		logger.info("viewActivityType  : ");	
		
		List<Activity> listmsipe = null;
		
		Session session = sessionFactory.getCurrentSession();
		Transaction tx = session.beginTransaction();
		Criteria cr = session.createCriteria(Activity.class);
		cr.setProjection(Projections.property("activityid"));
		cr.add(Restrictions.eq("activitytype", activitytype));	
		listmsipe = (List<Activity>) cr.list();
		
		logger.info("viewActivityType  : "+listmsipe);

		session.flush();
		tx.commit();
		
		
		return listmsipe;
	} 
	
	public PhcLead getPhcLead(Integer phcLeadId)
	{
		Session session = sessionFactory.getCurrentSession();
		Transaction tx = session.beginTransaction();
		PhcLead phclead = (PhcLead) session.get(PhcLead.class,phcLeadId);
		Hibernate.initialize(phclead.getPhcLeadFollowups());
		session.flush();
		tx.commit();
		
		logger.info("returning the PHc Lead");
		
		return phclead;
	}

	public List<PhcLead> fetchPHCleads(Date startdate, Date enddate, String status,String username)
	{	
		
	    Session session = sessionFactory.getCurrentSession();
	    Transaction tx = session.beginTransaction();
	    Criteria c = session.createCriteria(PhcLead.class);
	    c.add(Restrictions.between("creationDate", startdate, enddate));  
	    c.add(Restrictions.eq("status",status));	   
        c.add(Restrictions.eq("enable", true));
        c.addOrder(Order.desc("record_id"));
	    @SuppressWarnings("unchecked")
	    List<PhcLead> allActivePHCLeads = (List<PhcLead>) c.list();
	    session.flush();
	    tx.commit();
				
		return allActivePHCLeads;
	}
	
	public boolean addPHCLead(PhcLead phclead)
	{
		Session session = sessionFactory.getCurrentSession();
		Transaction tx = session.beginTransaction();
		session.save(phclead);
		try {
			session.flush();
			tx.commit();
		} catch (ConstraintViolationException e) {

			return false;
		} finally {
			session.close();
		}
		return true;
	}
	
	public void addLeadFeed(PhcLead phclead)
	{
		Session session = sessionFactory.getCurrentSession();
		Transaction tx = session.beginTransaction();
		session.update(phclead);
		session.flush();
		tx.commit();
		
		logger.info("data inserted");
		
		
	}


	@Override
	public List<PhcFollowupsMaster> listFollowupStatus() {	
		
	    Session session = sessionFactory.getCurrentSession();
	    Transaction tx = session.beginTransaction();
	    Criteria cr = session.createCriteria(PhcFollowupsMaster.class);
	    cr.add(Restrictions.eq("enable", true));  
	    
	    ProjectionList projList = Projections.projectionList();
	    projList.add(Projections.property("followup_code"), "followup_code");
	    projList.add(Projections.property("followup_desc"), "followup_desc");
	    cr.setProjection(projList);
	    cr.setResultTransformer(Transformers.aliasToBean(PhcFollowupsMaster.class));
	    @SuppressWarnings("unchecked")
	    List<PhcFollowupsMaster> allActivePHCLeads = (List<PhcFollowupsMaster>) cr.list();
	    
	    logger.info("Set : "+allActivePHCLeads);
	      
	    session.flush();
		tx.commit();
				
		return allActivePHCLeads;
		
	}
	
	@Override
	public List<String> phcgrouplocationsMaster() {	
		
	    Session session = sessionFactory.getCurrentSession();
	    Transaction tx = session.beginTransaction();
	    Criteria cr = session.createCriteria(PhcGroupLocations.class);
	    cr.add(Restrictions.eq("enable", true));  
	    cr.setProjection(Projections.property("group_location_name"));
	    @SuppressWarnings("unchecked")
	    List<String> allActivePHCLeads = (List<String>) cr.list();
	    
	    logger.info("Set : "+allActivePHCLeads);
	      
	    session.flush();
		tx.commit();
				
		return allActivePHCLeads;
		
	}


	@Override
	public List<String> listPhcSalesTypeMaster() {	
		
	    Session session = sessionFactory.getCurrentSession();
	    Transaction tx = session.beginTransaction();
	    Criteria cr = session.createCriteria(PhcSalesType.class);
	    cr.add(Restrictions.eq("enable", true));  
	    cr.setProjection(Projections.property("sale_type_desc"));
	    @SuppressWarnings("unchecked")
	    List<String> allActivePHCLeads = (List<String>) cr.list();
	    
	    logger.info("Set : "+allActivePHCLeads);
	      
	    session.flush();
		tx.commit();
				
		return allActivePHCLeads;
		
	}


	@Override
	public List<String> listIHPProductMaster() {	
		
	    Session session = sessionFactory.getCurrentSession();
	    Transaction tx = session.beginTransaction();
	    Criteria cr = session.createCriteria(IHPProduct.class);
	    cr.add(Restrictions.eq("enable", true));  
	    cr.setProjection(Projections.property("product_name"));
	    @SuppressWarnings("unchecked")
	    List<String> allActivePHCLeads = (List<String>) cr.list();
	    
	    logger.info("Set : "+allActivePHCLeads);
	      
	    session.flush();
		tx.commit();
				
		return allActivePHCLeads;
		
	}


	@Override
	public List<String> phcactivitymaster() {	
		
	    Session session = sessionFactory.getCurrentSession();
	    Transaction tx = session.beginTransaction();
	    Criteria cr = session.createCriteria(PHCActivityMaster.class);
	    cr.add(Restrictions.eq("enabled", true));  
	    cr.setProjection(Projections.property("activitytypedesc"));
	    @SuppressWarnings("unchecked")
	    List<String> allActivities = (List<String>) cr.list();
	    
	    logger.info("List of PHC Activities : "+ allActivities);
	          
	    session.flush();
		tx.commit();
				
		return allActivities;
		
	}
	
	@Override
	public List<Object> getAllactivatedPHC()
	{
		 Session session = sessionFactory.getCurrentSession();
		    Transaction tx = session.beginTransaction();
		    Criteria cr = session.createCriteria(RegistrationPhc.class);
		    cr.add(Restrictions.eq("enable", true)); 
		    cr.add(Restrictions.eq("status", "activated"));
		    @SuppressWarnings("unchecked")
		    List<Object> allActivePHCLeads = (List<Object>) cr.list();
		    
		    logger.info("Set : "+allActivePHCLeads);
		      
		    session.flush();
			tx.commit();
					
			return allActivePHCLeads;
			
	}


	@Override
	public List checkActivityStatus(String activityid) {
	
		List<Integer> liststatus = new ArrayList<Integer>();
        Session session = sessionFactory.getCurrentSession();
        StringBuffer sb = new StringBuffer(150);
		sb.append("select sum(total) from ");
		sb.append("( select count(*) as total");
		sb.append(" from IHP_PHC_REGISTERATION where ACTIVITY_ID='"+activityid+"'");
		sb.append(" UNION ALL select count(*) as total");
		sb.append(" from IHP_PHC_REGISTER_FOLLOWUP where ACTIVITY_ID='"+activityid+"'");
		sb.append(" UNION ALL select count(*) as total");
		sb.append(" from IHP_PHC_LEADS where ACTIVITY_ID='"+activityid+"'");
		sb.append(" UNION ALL select count(*) as total");
		sb.append(" from IHP_PHCLEADS_FOLLOWUPS where ACTIVITY_ID='"+activityid+"'");
  		sb.append(" )");
  		Query query = session.createSQLQuery(sb.toString());
		liststatus = query.list();
		logger.info("checkActivityStatus query "+query);
		session.flush();
		return liststatus;	
	}
	
		public List<PhcLead> PhcUserDetails(Integer id) {
	       Session session = sessionFactory.openSession();
			List<PhcLead> UserInfo = null;
			StringBuffer query;
	        query = new StringBuffer("SELECT lead_name as lead_name ,mobile as mobile,email as email FROM IHP_PHC_LEADS  WHERE RECORD_ID =" + id);
			 Query sql = session
					.createSQLQuery(query.toString())
					.addScalar("lead_name", Hibernate.STRING)
					.addScalar("mobile", Hibernate.STRING)
					.addScalar("email",Hibernate.STRING)
					.setResultTransformer(
							Transformers.aliasToBean(PhcLead.class)); 
			  UserInfo = (List<PhcLead>) sql.list();
			  session.close();
			 return UserInfo;
	}
		@Override
		public Integer getPhcStatusCount(Integer id) {
			Session session = sessionFactory.openSession();
			Query query = session.createSQLQuery("select count(*) from IHP_PHC_REGISTERATION  WHERE STATUS ='activated'  and record_id =" + id );
			List<Integer>  totalCount = query.list();
			session.close();
			return Integer.parseInt(""+totalCount.get(0));
		}
		
		
		@Override
		public String groupLocationName(String userName) {
			Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			Query query = session.createSQLQuery("SELECT Group_Location_Desc from Ihp_Phc_Group_Locations_Master where Phcusername = '"+userName+"'");
			@SuppressWarnings("rawtypes")
			List getjson = query.list();
			String location = UtilityClass.convertorJson(getjson);
			location = location.replace("[", "").replace("]", "");
			 String new_obj= location.replaceAll("\"", "");
			tx.commit();
			session.close();
			return new_obj;
		}
		
		@Override
		public String findCurrentUserChild(final String username) {
			final StringBuilder currentUserChildList = new StringBuilder(50);
			Session session = sessionFactory.openSession();
			session.doWork(new Work() {
				public void execute(Connection connection) throws SQLException {
					CallableStatement call = connection
							.prepareCall("{ ? = call FIND_ALL_CHILD(?) }");
					call.registerOutParameter(1, Types.CLOB);
					call.setString(2, username);
					call.execute();
					String result = call.getString(1);
					if (result != null && !result.isEmpty()) {
						currentUserChildList.append(result);
					}
					call.close();
				}
	
			});
			
			session.close();
			return currentUserChildList.toString();
		}
		
        @SuppressWarnings("unchecked")
		@Override
		public List<PhcLead> getphcLeads(String startdate, String enddate, String usersList) {
			Session session = sessionFactory.openSession();
			List<PhcLead> phcleadInfo = null;
			StringBuffer query;
	        query = new StringBuffer("SELECT R.RECORD_ID as record_id,R.NEXT_FOLLOWUP_DATE as next_followup_date, R.NEXT_FOLLOWUP_TYPE as next_followup_type,I.CLOSERREMARK AS comments,I.FOLLOWUP_TYPE as followuptype,R.FIRST_NAME ||' '|| R.LAST_NAME AS lead_name,R.MOBILE as mobile,R.PACKAGES AS packagetaken,R.UPDATED_BY as updatedBy FROM IHP_PHC_REGISTER_FOLLOWUP I,IHP_PHC_REGISTERATION R WHERE R.RECORD_ID = I.REGISTRATION_PHC_ID  AND I.CURRENTDATE = R.MODIFIED_DATE AND I.NEXT_FOLLOWUP_DATE between to_date('" + startdate + " 12:00:00 AM ','dd-mm-yyyy HH:MI:SS am') AND to_date('" + enddate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm') AND R.ASSIGNED_TO IN("+usersList+") order by R.RECORD_ID desc");
			 Query sql = session
					.createSQLQuery(query.toString())
					.addScalar("record_id", Hibernate.INTEGER)
					.addScalar("next_followup_date", Hibernate.DATE)
					.addScalar("next_followup_type", Hibernate.STRING)
					.addScalar("comments", Hibernate.STRING)
					.addScalar("followuptype",Hibernate.STRING)
					.addScalar("lead_name",Hibernate.STRING)
					.addScalar("mobile",Hibernate.STRING)
					.addScalar("packagetaken",Hibernate.STRING)
					.addScalar("updatedBy",Hibernate.STRING)
					.setResultTransformer(
							Transformers.aliasToBean(PhcLead.class)); 
			  phcleadInfo = (List<PhcLead>) sql.list();
			  session.close();
			 return phcleadInfo;
		}
        
        @SuppressWarnings("unchecked")
		@Override
		public List<PhcLead> getLeads(String startdate, String enddate, String usersList) {
			Session session = sessionFactory.openSession();
			List<PhcLead> leadsinfo = null;
			StringBuffer query;
	        query = new StringBuffer(" SELECT L.RECORD_ID as record_id,L.NEXT_FOLLOWUP_DATE as next_followup_date,L.NEXT_FOLLOWUP_TYPE as next_followup_type,F.COMMENTS as comments ,F.FOLLOWUP_TYPE as followuptype,L.LEAD_NAME lead_name,L.MOBILE as mobile,L.PACKAGE_TAKEN as packagetaken,L.UPDATED_BY as updatedBy  FROM IHP_PHCLEADS_FOLLOWUPS F,IHP_PHC_LEADS L WHERE  L.RECORD_ID = F.PHCLEADS_RECORD_ID and F.CREATED_DATETIME = L.MODIFIED_DATE AND F.NEXT_FOLLOWUP_DATE between to_date('" + startdate + " 12:00:00 AM ','dd-mm-yyyy HH:MI:SS am') AND to_date('" + enddate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm') AND L.ASSIGNED_TO IN("+usersList+") order by L.RECORD_ID desc");
			 Query sql = session
					.createSQLQuery(query.toString())
					.addScalar("record_id", Hibernate.INTEGER)
					.addScalar("next_followup_date", Hibernate.DATE)
					.addScalar("next_followup_type", Hibernate.STRING)
					.addScalar("comments", Hibernate.STRING)
					.addScalar("followuptype",Hibernate.STRING)
					.addScalar("lead_name",Hibernate.STRING)
					.addScalar("mobile",Hibernate.STRING)
					.addScalar("packagetaken",Hibernate.STRING)
					.addScalar("updatedBy",Hibernate.STRING)
					.setResultTransformer(
							Transformers.aliasToBean(PhcLead.class)); 
			 leadsinfo = (List<PhcLead>) sql.list();
			 session.close();
			 return leadsinfo;
			 
		}
        
        public RegistrationPhc getlistUserData(String fname, String lname, String phno) {

 			Session session = sessionFactory.openSession();
 			Transaction tx = session.beginTransaction();
 			Query ltquer = session.createQuery("select user from RegistrationPhc as user where user.first_name= :fname and user.last_name = :lname and user.mobile=:phno");
 			ltquer.setParameter("fname", fname);
 			ltquer.setParameter("lname", lname);
 			ltquer.setParameter("phno", phno);
 			RegistrationPhc liform = (RegistrationPhc) ltquer.uniqueResult();
 			Hibernate.initialize(liform.getRegister_Feedbacks());
 			session.flush();

 			tx.commit();
 			session.close();

 			return liform;
    	}
        
        public PhcLead getPhcLeadData(String leadName, String mobile) {

 			Session session = sessionFactory.openSession();
 			Transaction tx = session.beginTransaction();
 			Query ltquer = session.createQuery("select user from PhcLead as user where user.lead_name= :leadName and user.mobile = :mobile");
 			ltquer.setParameter("leadName", leadName);
 			ltquer.setParameter("mobile", mobile);
 			PhcLead liform = (PhcLead) ltquer.uniqueResult();
 			Hibernate.initialize(liform.getPhcLeadFollowups());
 			session.flush();

 			tx.commit();
 			session.close();

 			return liform;
    	}

        @Override
		public Integer getEmployeeId(String updatedBy) {
			
			Session session = sessionFactory.openSession();
			Query query = session.createSQLQuery("select EMP_ID from IHP_EMPLOYEEPROFILE where EMP_USERNAME ='"+updatedBy+"'");
			List<Integer>  empid = query.list();
			session.close();
			return Integer.parseInt(""+empid.get(0));
		}


        @SuppressWarnings({ "unchecked", "null" })
     		@Override
     		public  List<PhcLead> GetphcRecipetDateReciptNo(String memid) {
     			if(memid == null)
     			{
     				memid = "0";
     			}
             	Session session = sessionFactory.openSession();
     			List<PhcLead> leadsinfo = null;
     			List<PhcLead>  Updateleadsinfo = new ArrayList<PhcLead>();
     			PhcLead plead = new PhcLead();
     			StringBuffer query;
     	        query = new StringBuffer("select MR_RECEIPT_DATE as modifieddate ,MR_RECEIPT_NO as record_id, MR_CORP_ID as nooffolowups, B.CD_JOIN_DATE as creationDate from ID_RECEIPTS left join id_corp_membermst B on B.cd_memid_disp = MR_CORPMEMID where MR_CORPMEMID ='"+memid+"'");
     			 Query sql = session
     					.createSQLQuery(query.toString())
     					.addScalar("modifieddate", Hibernate.TIMESTAMP)
     					.addScalar("record_id", Hibernate.INTEGER)
     					.addScalar("nooffolowups", Hibernate.INTEGER)
     					.addScalar("creationDate", Hibernate.TIMESTAMP)
     					
     					.setResultTransformer(
     							Transformers.aliasToBean(PhcLead.class)); 
     		
     			 leadsinfo = (List<PhcLead>) sql.list();
     			 if(leadsinfo.size()==0 ){
     				 plead.setReceiptDate("Incorrect Member Id");
     				 plead.setReceiptNo("Incorrect Member Id");
     				plead.setMr_corp_Id("Incorrect Member Id");
     				plead.setCd_join_Date("Incorrect Member Id");
     				 Updateleadsinfo.add(plead);
     			 }
     			 for(PhcLead obj :leadsinfo){
     				 
     			 if ((obj.getRecord_id() != null) ) {
     				 obj.setReceiptNo( obj.getRecord_id().toString());
     				}
     				 if ((obj.getModifieddate() != null)&&(!(obj.getModifieddate().equals("")))) {
     					 obj.setReceiptDate( obj.getModifieddate().toString());
     				} 
     				 if ((obj.getNooffolowups() != null)) {
     					 obj.setMr_corp_Id( obj.getNooffolowups().toString());
     				} 
     				 if ((obj.getCreationDate() != null)) {
     					 obj.setCd_join_Date( obj.getCreationDate().toString());
     				} 
     				
     				 Updateleadsinfo.add(obj);
     			 }
     			session.close();
     			 return Updateleadsinfo;
     		}
        
        @Override
		public Integer getFollowupCount(Integer id,String followuptype) {
			
			Session session = sessionFactory.openSession();
			Query query = session.createSQLQuery("select count(*) as count from IHP_PHC_REGISTER_FOLLOWUP where FOLLOWUP_TYPE='"+ followuptype + "' and REGISTRATION_PHC_ID='" + id +"'");
			List<BigDecimal>  totalCount = query.list();
			session.close();
			return Integer.parseInt(""+totalCount.get(0)) ;
		}


		@Override
		public List<String> listPhcName() {
			Session session = sessionFactory.openSession();
			Query query = session.createSQLQuery("select EMP_USERNAME from IHP_EMPLOYEEPROFILE where DEPARTMENT='PHC'");
			List<String>  totalCount = query.list();
			session.close();
			return totalCount;
		}

        @SuppressWarnings("unchecked")
		@Override
		public List<PhcLead> getReportLeads(String startDate, String endDate,
				String phcName) {
			Session session = sessionFactory.openSession();
			List<PhcLead> leadsinfo = null;
			

			StringBuffer query;
			if(phcName.equals("All")){
			
				 query = new StringBuffer("select Distinct f.CREATED_BY as createdBy,f.FOLLOWUP_TYPE as followuptype, f.CREATED_DATETIME as creationDate, f.COMMENTS as comments,l.RECORD_ID as record_id,l.LEAD_NAME as lead_name,l.mobile as mobile,l.email as email,f.LEAD_STATUS as status from IHP_PHCLEADS_FOLLOWUPS f, IHP_PHC_LEADS l WHERE f.PHCLEADS_RECORD_ID = l.RECORD_ID and f.CREATED_DATETIME BETWEEN to_date('" + startDate + " 12:00:00 AM ','dd-mm-yyyy HH:MI:SS am') AND to_date('" + endDate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm') UNION "+
						 					
						 					"select Distinct f.CREATED_BY as createdBy, f.FOLLOWUP_TYPE as followuptype, f.CURRENTDATE as creationDate, CAST(f.CLOSERREMARK AS VARCHAR(255)) AS comments,l.RECORD_ID as record_id,l.FIRST_NAME||' '||l.LAST_NAME as lead_name,l.MOBILE as mobile, l.EMAIL as email,f.STATUS as status from  IHP_PHC_REGISTER_FOLLOWUP f, IHP_PHC_REGISTERATION l WHERE  f.REGISTRATION_PHC_ID = l.RECORD_ID and f.CURRENTDATE BETWEEN to_date('" + startDate + " 12:00:00 AM ','dd-mm-yyyy HH:MI:SS am') AND to_date('" + endDate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm')"+ 
						 					"order by creationDate desc");
			}else{
			
				 query = new StringBuffer("select Distinct f.CREATED_BY as createdBy,f.FOLLOWUP_TYPE as followuptype, f.CREATED_DATETIME as creationDate, f.COMMENTS as comments,l.RECORD_ID as record_id,l.LEAD_NAME as lead_name,l.mobile as mobile,l.email as email,f.LEAD_STATUS as status from IHP_PHCLEADS_FOLLOWUPS f, IHP_PHC_LEADS l WHERE f.PHCLEADS_RECORD_ID = l.RECORD_ID and f.CREATED_BY='"+phcName+"' and f.CREATED_DATETIME BETWEEN to_date('" + startDate + " 12:00:00 AM ','dd-mm-yyyy HH:MI:SS am') AND to_date('" + endDate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm') UNION "+
		 					
						 					"select Distinct f.CREATED_BY as createdBy, f.FOLLOWUP_TYPE as followuptype, f.CURRENTDATE as creationDate, CAST(f.CLOSERREMARK AS VARCHAR(255)) AS comments,l.RECORD_ID as record_id,l.FIRST_NAME||' '||l.LAST_NAME as lead_name,l.MOBILE as mobile, l.EMAIL as email,f.STATUS as status from  IHP_PHC_REGISTER_FOLLOWUP f, IHP_PHC_REGISTERATION l WHERE  f.REGISTRATION_PHC_ID = l.RECORD_ID and f.CREATED_BY='"+phcName+"' and f.CURRENTDATE BETWEEN to_date('" + startDate + " 12:00:00 AM ','dd-mm-yyyy HH:MI:SS am') AND to_date('" + endDate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm')"+ 
						 					"order by creationDate desc");}
			 Query sql = session
					.createSQLQuery(query.toString())
					.addScalar("createdBy", Hibernate.STRING)
					.addScalar("followuptype", Hibernate.STRING)
					.addScalar("creationDate", Hibernate.TIMESTAMP)
					.addScalar("comments", Hibernate.STRING)
					.addScalar("record_id", Hibernate.INTEGER)
					.addScalar("lead_name", Hibernate.STRING)
					.addScalar("mobile", Hibernate.STRING)
					.addScalar("email", Hibernate.STRING)
					.addScalar("status", Hibernate.STRING)
					.setResultTransformer(
							Transformers.aliasToBean(PhcLead.class)); 
		
			 leadsinfo = (List<PhcLead>) sql.list();
			 session.close();
			 logger.info("leadsinfo::"+leadsinfo);
			 return leadsinfo;
			 
		}


		@Override
		public String[] getphcdata(Integer id) {
			Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			String NAMEOFBUSINESS = null;
			String PanNo = null;
			String Location = null;
			String packages = null;
			String idproof = null;
			String closerremark = null;
			
			Query query = session.createQuery("select r.nameofbusiness as nameofbusiness, r.panno as panno, r.location as location, r.packages as packages, r.idproof as idproof, r.closerremark as closerremark from  RegistrationPhc as r where r.record_id = "+id+"");
			ScrollableResults result = query.scroll();
			if (result.first()) {
				NAMEOFBUSINESS = (String) result.get(0);
				PanNo = (String) result.get(1);
				Location = (String) result.get(2);
				packages = (String) result.get(3);
				idproof = (String) result.get(4);
				closerremark = (String) result.get(5);
				
			}
			String[] strarr = {NAMEOFBUSINESS, PanNo, Location, packages, idproof, closerremark};
			session.flush();

			tx.commit();
			session.close();
			return strarr;
		}


		@Override
		public String getMemberIdd(String receiptNo) {
			 String value = null;
			if (receiptNo.matches("[0-9]+") && receiptNo.length() > 2){
				value = receiptNo;
			}else 
			{
				value="0";
			} 
			Session session = sessionFactory.openSession();
			Query query = session.createSQLQuery("SELECT memberID FROM ("+
					  "SELECT TO_CHAR(MR_MEMBER_ID) AS memberID, MR_RECEIPT_NO as recpt_id from Id_Receipts "+
					  "WHERE (mr_corpmemid is null or TO_CHAR(mr_corpmemid) = '0')"+
					  "AND MR_MEMBER_ID IS NOT NULL "+ 
					  "UNION "+
					  "SELECT mr_corpmemid AS memberID, MR_RECEIPT_NO as recpt_id from Id_Receipts "+
					  "WHERE (TO_CHAR(MR_MEMBER_ID) is null or TO_CHAR(MR_MEMBER_ID) = '0')"+
					  "AND mr_corpmemid IS NOT NULL )where recpt_id='"+value+"'");
			List  member_Id = query.list();
			if(member_Id.contains(null)){
				member_Id.remove(null);
			} 
			session.close();
			return ""+member_Id ;
		}

}