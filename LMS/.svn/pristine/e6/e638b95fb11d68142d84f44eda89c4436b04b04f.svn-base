package com.indus.source.dao;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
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
import com.indus.source.form.MswipeFollowup;
import com.indus.source.form.MswipeProduct;
import com.indus.source.form.MswipeTransactionReport;
@Repository
public class MswipeDaoImpl implements MswipeDao {

	@Autowired
	private SessionFactory sessionFactory;
	
	static final Logger logger = Logger.getLogger(MswipeDaoImpl.class);
	
	@SuppressWarnings("unchecked")
	@Override
	public List<MswipeTransactionReport> viewTransactionReport(Date startDate, Date endDate) 
	{
	   
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		   List<MswipeTransactionReport> listmsipe = null;
			
			Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			
			Query cr = session.createSQLQuery("select "
			      +"mt.RECORD_ID \"record_id\", mt.TRANSACTION_DATE \"transaction_date\", mt.MID \"mid\","
			      +"mt.PRODUCT_TYPE \"product_type\", m.NAME \"runner_name\", mt.CUSTOMER_NAME \"customer_name\", mt.TRANSACTION_TYPE \"transaction_type\","
			      +"mt.APPLICATION_NO \"application_no\", mt.MERCHANT_NAME \"merchant_name\" , mt.MERCHANT_CITY \"merchant_city\","
			      +"mt.MERCHANT_MOBILE \"merchant_mobile\", mt.TID \"tid\", mt.AMT \"amt\","
			      +"mt.CARD_NUMBER \"card_number\", mt.MESSAGE \"message\" , mt.AUTH_NO \"auth_no\","
			      +"mt.RR_NO \"rr_no\", mt.BATCH_NO \"batch_no\", mt.CC_DD \"cc_dd\", mt.TYPE \"type\","
			      +"mt.TOTAL_TRANSACTION \"total_transaction\", mt.NOTES \"notes\", mt.sale_type \"sale_type\", mt.creation_date \"creation_date\","
			      +"mt.LONGITUDE \"longitude\", mt.LATITUDE \"latitude\", mt.ADDRESS \"address\",mt.AREA \"area\",mt.CITY \"city\","
			      +"mt.STATE \"state\", mt.COUNTRY \"country\", mt.PINCODE \"pincode\",m.EMP_ID \"empID\",mt.RID \"rid\""
			      +"from IHP_MSWIPE_TRANSACTION mt LEFT OUTER join "
	            +"IHP_MSWIPE_RUNNER m on m.RUNNER_ID = mt.RID where mt.TRANSACTION_DATE between to_date('"+dateFormat.format(startDate)+"','dd-MM-yyyy')"
	            +" and to_date('"+dateFormat.format(endDate)+"','dd-MM-yyyy') and m.ENABLE=1 ")
	            .addScalar("record_id",Hibernate.INTEGER).addScalar("transaction_date",Hibernate.TIMESTAMP).addScalar("mid",Hibernate.STRING).addScalar("product_type",Hibernate.STRING)
	                                          .addScalar("runner_name",Hibernate.STRING).addScalar("customer_name",Hibernate.STRING).addScalar("transaction_type",Hibernate.STRING).addScalar("application_no",Hibernate.STRING)
	                                          .addScalar("merchant_name",Hibernate.STRING).addScalar("merchant_city",Hibernate.STRING)
	                                          .addScalar("merchant_mobile",Hibernate.STRING).addScalar("tid",Hibernate.STRING).addScalar("amt",Hibernate.INTEGER).addScalar("card_number",Hibernate.STRING).addScalar("message",Hibernate.STRING)
	                                          .addScalar("auth_no",Hibernate.STRING).addScalar("rr_no",Hibernate.STRING).addScalar("batch_no",Hibernate.STRING).addScalar("cc_dd",Hibernate.STRING)
	                                          .addScalar("type",Hibernate.STRING).addScalar("total_transaction",Hibernate.STRING).addScalar("notes",Hibernate.STRING)
	                                          .addScalar("sale_type",Hibernate.STRING).addScalar("creation_date",Hibernate.TIMESTAMP).addScalar("longitude",Hibernate.STRING).addScalar("latitude",Hibernate.STRING)
	                                          .addScalar("address",Hibernate.STRING).addScalar("area",Hibernate.STRING).addScalar("city",Hibernate.STRING).addScalar("state",Hibernate.STRING).addScalar("country",Hibernate.STRING)
	                                          .addScalar("pincode",Hibernate.STRING).addScalar("empID",Hibernate.INTEGER).addScalar("rid",Hibernate.STRING)
	                                          .setResultTransformer(Transformers.aliasToBean(MswipeTransactionReport.class));
			
			listmsipe =  cr.list(); 
			session.flush();
			tx.commit();
			session.close();
			
			return listmsipe;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<MswipeTransactionReport> getExport(Date startDate, Date endDate)
	{
		logger.info("getExport  : ");
		List<MswipeTransactionReport> transactions = null;
		
		Session session = sessionFactory.openSession();
		Criteria cr = session.createCriteria(MswipeTransactionReport.class);
		cr.add(Restrictions.between("transaction_date", startDate, endDate));		
		cr.addOrder(Order.desc("record_id"));
		transactions = (List<MswipeTransactionReport>)cr.list();
		session.flush();
		session.close();
		return transactions;
	}

	
	@Override
	public List<MswipeFollowup> viewFollowupReport(Date startdate, Date enddate, Integer mmid) 
	{
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
			logger.info("viewFollowupReport");
			List<MswipeFollowup> listmsipe = null;
			Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			StringBuffer data = new StringBuffer();
			data.append("select "
				      +"mf.RECORD_ID \"record_id\", mf.CREATION_DATE \"creation_date\", mf.MEMBER_ID \"member_id\","
				      +"mf.FOLLOWUP_STATUS\"followup_status\",mf.REMARKS \"remarks\","
				      +"mf.LONGITUDE \"longitude\", mf.LATITUDE \"latitude\", mf.ADDRESS \"address\",mf.AREA \"area\",mf.CITY \"city\","
				      +"mf.STATE \"state\", mf.COUNTRY \"country\", mf.PINCODE \"pincode\","
				      +"m.NAME \"name\",m.EMP_ID \"empID\",mf.RID \"r_id\""
				      +"from IHP_MSWIPE_FOLLOWUP mf LEFT OUTER join "
		            +"IHP_MSWIPE_RUNNER m on m.RUNNER_ID = mf.RID where mf.CREATION_DATE between to_date('"+dateFormat.format(startdate)+"','dd-MM-yyyy')"
		            +" and to_date('"+dateFormat.format(enddate)+"','dd-MM-yyyy') and m.ENABLE=1 ");
					
				if(mmid != null)
				{
					data.append(" AND member_id = " + mmid);
				}   	
			
			Query cr = session.createSQLQuery(data.toString())
		            .addScalar("record_id",Hibernate.INTEGER).addScalar("creation_date",Hibernate.TIMESTAMP).addScalar("member_id",Hibernate.INTEGER).addScalar("followup_status",Hibernate.STRING)
		                                          .addScalar("remarks",Hibernate.STRING).addScalar("longitude",Hibernate.STRING).addScalar("latitude",Hibernate.STRING)
		                                           .addScalar("address",Hibernate.STRING).addScalar("area",Hibernate.STRING).addScalar("city",Hibernate.STRING)
		                                          .addScalar("state",Hibernate.STRING).addScalar("country",Hibernate.STRING).addScalar("pincode",Hibernate.STRING)
		                                          .addScalar("name",Hibernate.STRING).addScalar("empID",Hibernate.INTEGER).addScalar("r_id",Hibernate.STRING)
		                                          .setResultTransformer(Transformers.aliasToBean(MswipeFollowup.class));
			     
			
			listmsipe =  cr.list(); 

			session.flush();
			tx.commit();
			session.close();
			
			return listmsipe;	
	}

	@Override
	public List<com.indus.source.form.MswipeRunner> listMswipeRunners() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria runnerCriteria = session.createCriteria(com.indus.source.form.MswipeRunner.class);
		@SuppressWarnings("unchecked")		
		List<com.indus.source.form.MswipeRunner> listRunners = runnerCriteria.list();
		tx.commit();
		session.close();
		return listRunners;
	}

   @Override
   public List<MswipeProduct> listMswipeProducts()
   {
	   logger.info("Master MswipeProducts List:   ");
      Session session = sessionFactory.openSession();
      Transaction tx = session.beginTransaction();
      Criteria productCriteria = session.createCriteria(MswipeProduct.class);
      @SuppressWarnings("unchecked")
      List<MswipeProduct> listProducts = productCriteria.list();
      tx.commit();
      session.close();
      return listProducts;
   }
}
