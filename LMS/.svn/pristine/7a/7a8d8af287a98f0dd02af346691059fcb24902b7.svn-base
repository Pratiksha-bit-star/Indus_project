 package com.indus.source.dao;

import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.log4j.Logger;
import org.hibernate.Criteria;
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
import com.indus.constant.UtilityClass;
import com.indus.source.form.Source;
import com.indus.source.form.Test_hdfc;

@Repository
public class GraphDAOImpl implements GraphDAO {

	@Autowired
	private SessionFactory sessionFactory;
	static final Logger logger = Logger.getLogger("GraphDAOImpl.class");
	
	public String getSourceThroughDataCount(String startdate, String enddate,String graphFor,String cityName)
	{
		Session session = sessionFactory.openSession();
		Map< String,Long> sourcemap= new HashMap<String,Long>();
        StringBuffer sb = new StringBuffer(150);         
        sb.append("select upper(source."+graphFor+"),count(source.RECORDID) from Source as source ");
        sb.append("where source.REQUESTDATETIME between to_date('"+startdate+" 12:00:00 AM','dd-mm-yyyy HH:MI:SS AM')");
        sb.append(" AND to_date('"+enddate+" 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS PM')");
        if(!cityName.trim().isEmpty())
        {
           sb.append(" and upper(source.CITY) ='"+cityName.toUpperCase()+"' " );	
        }      			
        sb.append(" and  source.enabled=1 ");  
		sb.append(" and source.RECORDID in(select process.que_id from Leadprocess as process where process.leadtype like '%Online%' group by process.que_id)");
		sb.append(" and (source.inquiryType is null or source.inquiryType not like '%OFFLINE%')");
		sb.append("GROUP BY upper(source."+graphFor+")");        
		Query query = session.createQuery(sb.toString());
	  	ScrollableResults result=query.scroll();
		while (result.next()) {			
			String  sourcename=result.getString(0);			
			Long sourcecount=result.getLong(1);			
			sourcemap.put(sourcename,sourcecount);				
		}
		String json = UtilityClass.convertorJson(sourcemap);
		session.close();
		return json;
		}
	
	
	public List<Source> getSourceThroughLeads(String startdate, String enddate,String listEnquiryType)
	{
		Session session = sessionFactory.openSession();
		logger.info(startdate +" "+ enddate );
		
		StringBuffer sb = new StringBuffer(150);		
		
		sb.append("select source from Source as source");
		sb.append(" where source.enabled=1");		    
		sb.append("  and source.REQUESTDATETIME between to_date('"+startdate+" 12:00:00 AM','dd-mm-yyyy HH:MI:SS AM')");
		sb.append("  AND to_date('"+enddate+" 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS PM')");
		sb.append(" and source.RECORDID in(select process.que_id from Leadprocess as process where process.leadtype like '%Online%' group by process.que_id)");
		sb.append(" and (source.inquiryType is null or source.inquiryType not like '%OFFLINE%')");
	    if(listEnquiryType != null && !listEnquiryType.trim().isEmpty() && !listEnquiryType.equalsIgnoreCase("all"))
		{
			sb.append(" AND (source.inquiryType = '" + listEnquiryType + "' ) ");
		}
		sb.append(" order by source.RECORDID desc");
		
		Query query = session.createQuery(sb.toString());
		
		List<Source> quickprocessresult = query.list();
		return quickprocessresult;
	}
	
	public String getTrDataCount(String startdate, String enddate,String status, String payOption, String sourceSite,String salestype, String leadFrom)
	{
		Map< String,Integer> sourcemap= new HashMap<String,Integer>();
    	Date startDate=null;
		Date endDate=null;
		Date currentDate;
		DateFormat dateFormater = new SimpleDateFormat("dd-MM-yyyy");
		try {
			currentDate=dateFormater.parse(enddate);
			 startDate=dateFormater.parse(startdate);
			 endDate = DateUtils.addDays(currentDate, +1);
			 logger.info("Start Datetttt::"+startDate+":: End Date::"+endDate);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		Session session = sessionFactory.openSession();
		Criteria cr = session.createCriteria(Test_hdfc.class);
		ProjectionList projectionList = Projections.projectionList();	
		cr.add(Restrictions.between("transactionDateTime", startDate, endDate));
		projectionList.add(Projections.groupProperty("lead_from").as("LeadFrom"));
		projectionList.add(Projections.rowCount());		
		cr.setProjection(projectionList);
		if(!status.equalsIgnoreCase("all"))
		{
			logger.info("status is::"+status);
			cr.add( Restrictions.eq("result", status));
		}
		if(!payOption.equalsIgnoreCase("all"))
		{
			logger.info("paymode is::"+payOption);
			cr.add(Restrictions.like("paymode", payOption));
		}
		if(!sourceSite.equalsIgnoreCase("all"))
		{
			logger.info("sourceSite is::"+sourceSite);
			cr.add( Restrictions.like("source_site", sourceSite));
		}
		if(!salestype.equalsIgnoreCase("-Select-"))
		{
			logger.info("salestype is::"+salestype);
			cr.add( Restrictions.like("salestype", salestype));
		}
		if(!leadFrom.equalsIgnoreCase("-Select-"))
		{
			logger.info("leadFrom is::"+leadFrom);
			cr.add( Restrictions.like("lead_from", leadFrom));
		}		
		ScrollableResults result= cr.scroll();
		
		while (result.next()) {			
			String  sourcename=result.getString(0);			
			int sourcecount=result.getInteger(1);
		
			sourcemap.put(sourcename,sourcecount);				
		}
		
		String json = UtilityClass.convertorJson(sourcemap);
		session.close();
		return json;   		
	}

   public String getLMSBarGraphData(String startdate, String enddate,
         Integer checkBarvalue)
   {
      Session session = sessionFactory.openSession();
      Transaction tx = session.beginTransaction();

      String query ="SELECT * from ( SELECT "
            + " SCD.CITY \"city\", "
            + "count(SCD.CITY) \"citycount\", "
            + " ROW_NUMBER() OVER (ORDER BY count(SCD.CITY) DESC) AS rowCount "
            + " FROM "
            + " SUBSCRIBER_CONTACT_DETAILS SCD "
            + "LEFT OUTER JOIN "
            + "IHP_PROCESSING IP "
            + "ON ( "
            + " SCD.RECORD_ID = IP.QUE_ID "
            + ")"
            + "LEFT OUTER JOIN "
            + "LEAD_ALLSOURCE LA "
            + " ON ("
            + "LA.RECORD_ID = IP.RECORD_ID "
            + ") "
            + "LEFT OUTER JOIN (  select max(FEEDBACK_ID) FEEDBACK_ID, RECORD_ID from LEAD_ALLSOURCE_FEEDBACK GROUP BY RECORD_ID ) allfeedback1 ON  ( LA.RECORD_ID = allfeedback1.RECORD_ID) "
            + " LEFT OUTER JOIN LEAD_ALLSOURCE_FEEDBACK LAF ON ( allfeedback1.FEEDBACK_ID = LAF.FEEDBACK_ID) "
            + " WHERE " + " SCD.REQUESTDATETIME BETWEEN to_date('" + startdate
            + " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') AND " + "to_date('"
            + enddate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm') AND "
            + " SCD.ENABLE=1 " + " GROUP BY" + " SCD.CITY" + " ORDER BY"
            + " count(SCD.CITY) DESC)" + " WHERE " + "rowCount <= "
            + checkBarvalue + " AND SCD.IP NOT IN ('202.71.142.42','115.113.153.154','157.33.198.174','49.35.249.154','106.79.185.254','157.33.156.241','49.35.50.26','115.113.153.200') OR SCD.IP is null";

      Query query1 = session.createSQLQuery(query);

      @SuppressWarnings("unchecked")
      List<Object[]> tuples = (List<Object[]>) query1.list();
      Map<String, Integer> resultsMap = new HashMap<String, Integer>();
      for (Object[] tuple : tuples)
      {
         String source = (String) tuple[0];
         Integer count = ((BigDecimal) tuple[1]).intValue();
         resultsMap.put(source, count);
      }

      String json = UtilityClass.convertorJson(resultsMap);
      tx.commit();
      session.close();
      return json;
   }
	
   public String getLMSPieGraphData(String startdate, String enddate)
   {

      Session session = sessionFactory.openSession();
      Transaction tx = session.beginTransaction();

      String query = "SELECT SCD.SOURCE \"SOURCE\", count(SCD.SOURCE) \"count\" "
            + "FROM SUBSCRIBER_CONTACT_DETAILS SCD LEFT OUTER JOIN IHP_PROCESSING IP "
            + "ON ( SCD.RECORD_ID = IP.QUE_ID ) LEFT OUTER JOIN LEAD_ALLSOURCE LA "
            + "ON ( LA.RECORD_ID = IP.RECORD_ID ) LEFT OUTER JOIN (  select max(FEEDBACK_ID) FEEDBACK_ID, RECORD_ID "
            + "from LEAD_ALLSOURCE_FEEDBACK GROUP BY RECORD_ID ) allfeedback1 ON  ( LA.RECORD_ID = allfeedback1.RECORD_ID) "
            + "LEFT OUTER JOIN LEAD_ALLSOURCE_FEEDBACK LAF ON ( allfeedback1.FEEDBACK_ID = LAF.FEEDBACK_ID) "
            + "WHERE SCD.REQUESTDATETIME BETWEEN to_date('"
            + startdate
            + " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') AND "
            + "to_date('"
            + enddate
            + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm') AND SCD.ENABLE=1 AND (SCD.IP NOT IN ('202.71.142.42','115.113.153.154','157.33.198.174','49.35.249.154','106.79.185.254','157.33.156.241','49.35.50.26','115.113.153.200') OR SCD.IP is null) GROUP BY SCD.SOURCE";
  		

      Query query1 = session.createSQLQuery(query);
      @SuppressWarnings("unchecked")
      List<Object[]> tuples = (List<Object[]>) query1.list();
      Map<String, Integer> resultsMap = new HashMap<String, Integer>();
      for (Object[] tuple : tuples)
      {
         String source = (String) tuple[0];
         Integer count = ((BigDecimal) tuple[1]).intValue();
         resultsMap.put(source, count);
      }
      String json = UtilityClass.convertorJson(resultsMap);
      tx.commit();
      session.close();
      return json;
   }

}