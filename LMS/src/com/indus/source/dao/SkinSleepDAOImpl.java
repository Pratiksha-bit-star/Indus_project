package com.indus.source.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.apache.log4j.Logger;
import org.codehaus.jackson.map.ObjectMapper;
import org.hibernate.Hibernate;
import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.transform.Transformers;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.indus.resources.DatabaseConnection;
import com.indus.security.CRMUser;
import com.indus.source.form.ConditionRecommedations;
import com.indus.source.form.GeneCounselingSummaryReportDataPojo;
import com.indus.source.form.GeneticsSkinAndSleepSummaryPojo;
import com.indus.source.form.GeneticsSleepSummaryPojo;
import com.indus.source.form.ProductDetails;
import com.indus.source.form.SkinFamilyHistory;
import com.indus.source.form.SkinReportDataPojo;
import com.indus.source.form.SkinSmsEmailData;
import com.indus.source.form.SleepFamilyHistory;
import com.indus.source.form.SleepReportDataPojo;
import com.indus.source.form.SleepSmsEmailData;

@Repository
public class SkinSleepDAOImpl implements SkinSleepDAO {
	@Autowired
	private static SessionFactory customSessionFactory;

	@Autowired
	private SessionFactory sessionFactory;

	static {
		try {
			// Create a configuration instance
			Configuration configuration = new Configuration();

			configuration.setProperty("hibernate.connection.driver_class", "oracle.jdbc.driver.OracleDriver");
			configuration.setProperty("hibernate.dialect", "org.hibernate.dialect.OracleDialect");
			// Use SERVICE_NAME instead of SID
			configuration.setProperty("hibernate.connection.url", "jdbc:oracle:thin:@172.16.1.24:1521/bioinfo");
			configuration.setProperty("hibernate.connection.username", "bio");
			configuration.setProperty("hibernate.connection.password", "admin_789");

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
	static final Logger logger = Logger.getLogger("SkinSleepDAOImpl.class");

	@SuppressWarnings("unchecked")
	@Override
	public List<SkinReportDataPojo> getListOfSkinReportData(String language, String barcodeno) {
		Session session = null;
		Transaction tx = null;
		List<SkinReportDataPojo> allSkinData = new ArrayList<>();

		try {
			session = customSessionFactory.openSession();
			tx = session.beginTransaction();

			String query = "SELECT DISTINCT(SAD.BARCODE_ID) AS BARCODE, " + "SAD.BENEFICIARY_NAME AS NAME, "
					+ "SAD.BENEFICIARY_ID AS BENEFICARY_ID, " + "SAD.EHR_ID AS EHR_ID, "
					+ "SAD.CONTACT_NO AS CONTACT_NO, " + "SAD.EMAIL_ID AS EMAIL_ID, " + "ISR.REPORT_LOC AS REPORT_LOC "
					+ "FROM DNAWISE_SKIN_CLIENT_INFO SAD "
					+ "LEFT OUTER JOIN GENETICS_SKIN_REPORT_LOC ISR ON SAD.BARCODE_ID = ISR.BARCODE_ID "
					+ "WHERE SAD.BARCODE_ID = :barcodeno AND ISR.REPORT_LOC IS NOT NULL";

			Query sql = session.createSQLQuery(query).addScalar("BARCODE", Hibernate.STRING)
					.addScalar("NAME", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
					.addScalar("EHR_ID", Hibernate.STRING).addScalar("CONTACT_NO", Hibernate.STRING)
					.addScalar("EMAIL_ID", Hibernate.STRING).addScalar("REPORT_LOC", Hibernate.STRING)
					.setParameter("barcodeno", barcodeno)
					.setResultTransformer(Transformers.aliasToBean(SkinReportDataPojo.class));

			sql.setFetchSize(50);
			allSkinData = (List<SkinReportDataPojo>) sql.list();

			tx.commit();
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace(); // or use a logger
		} finally {
			if (session != null) {
				session.close();
			}
		}

		System.out.println("AllSkinData=" + allSkinData);
		return allSkinData;
	}

	@Override
	public String updateComments(String comments, String barcodeno) {
		String username = null;
		String result = null;
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		username = user.getUsername();

		String hql = "";
		Session session = customSessionFactory.openSession();
		tx = session.beginTransaction();
		hql = "UPDATE GENETICS_SKIN_REPORT_LOC SET COMMENTS ='" + comments
				+ "', REPORT_ACCEPT_REJECT = 'Reject', UPDATED_BY ='" + username + "',"
				+ "DATE_OF_ACCEPT_REJECT=systimestamp WHERE BARCODE_ID ='" + barcodeno + "'";
		Query query = session.createSQLQuery(hql);
		int updateresult = query.executeUpdate();
		System.out.println("updateresult=" + updateresult);
		session.close();
		if (updateresult > 0) {
			result = "Success";
		} else {
			result = "FAIL";
		}
		return result;
	}

	@Override
	public String getListOfSkinRevisedReportsData() {

	    String revisedBarcode = "";
	    Session session = customSessionFactory.openSession();
	    StringBuffer query = new StringBuffer(250);
	    Query sql = null;
	    query.append(
	            "SELECT distinct BARCODE_ID AS BARCODE FROM GENETICS_SKIN_REPORT_LOC WHERE REPORT_ACCEPT_REJECT='Reject' AND REPORT_ACCEPT_REJECT IS NOT NULL");
	    
	    sql = session.createSQLQuery(query.toString())
	                .addScalar("BARCODE", Hibernate.STRING)
	                .setResultTransformer(Transformers.aliasToBean(SkinReportDataPojo.class));
	    
	    sql.setFetchSize(50);
	    
	    @SuppressWarnings("unchecked")
	    List<SkinReportDataPojo> AllSkinData = (List<SkinReportDataPojo>) sql.list();
	    for (SkinReportDataPojo revisedBarcodeNo : AllSkinData) {
	        revisedBarcode = revisedBarcode + " , " + revisedBarcodeNo.getBARCODE();
	    }
	    session.close();
	    return revisedBarcode;
	}
	@Override
	public String updateSkinReportStatus(String barcodeno , String comments) {
		String username = null;
		String result = null;
		System.out.println("barcodeno="+barcodeno);
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		username = user.getUsername();

		String hql = "";
		Session session = customSessionFactory.openSession();
		tx = session.beginTransaction();
		hql = "UPDATE GENETICS_SKIN_REPORT_LOC SET REPORT_ACCEPT_REJECT ='" + comments
				+ "',  UPDATED_BY ='" + username + "',"
				+ "DATE_OF_ACCEPT_REJECT=systimestamp WHERE BARCODE_ID ='" + barcodeno + "'";
		Query query = session.createSQLQuery(hql);
		int updateresult = query.executeUpdate();
		System.out.println("updateresult=" + updateresult);
		session.close();
		if (updateresult > 0) {
			result = "Success";
		} else {
			result = "FAIL";
		}
		return result;
	}

	

	   
	        
	       
	


	
	@Override
	public void updateEmailSentReportStatus(String barcodeno) {
		Session session = customSessionFactory.openSession();
		String hql = "UPDATE GENETICS_SKIN_REPORT_LOC SET EMAIL_STATUS ='SENT' WHERE BARCODE_ID ='" + barcodeno + "'";
		Query query = session.createSQLQuery(hql);
		query.executeUpdate();
		session.close();

	}

	@Override
	public void updateSmsSentReportStatus(String barcodeno) {

		Session session = customSessionFactory.openSession();
		String hql = "UPDATE GENETICS_SKIN_REPORT_LOC SET SMS_STATUS ='SENT' WHERE BARCODE_ID ='" + barcodeno + "'";
		Query query = session.createSQLQuery(hql);
		query.executeUpdate();
		session.close();

	}

	@Override
	public List<SkinSmsEmailData> getAllSkinReportSmsEmailData(String startdate, String enddate) {
	    Session session = customSessionFactory.openSession();
	    StringBuffer query = new StringBuffer(250);

	    query.append("SELECT DISTINCT(GHRD.BARCODE_ID) AS BARCODE_ID, "
	            + "GHRD.BENEFICIARY_ID AS BENEFICIARY_ID, "
	            + "GHRD.EHR_ID AS EHR_ID, "
	            + "GHRD.VISIT_ID AS VISIT_ID, "
	            + "GHRD.BENEFICIARY_NAME AS NAME, "
	            + "GHRD.AGE AS AGE, "
	            + "GHRD.SEX AS GENDER, "
	            + "GHRD.CONTACT_NO AS CELL_NO, "
	            + "GHRD.EMAIL_ID AS EMAIL, "
	            + "IGFM.EMAIL_STATUS AS EMAIL_STATUS, "
	            + "IGFM.SMS_STATUS AS SMS_STATUS "
	            + "FROM DNAWISE_SKIN_CLIENT_INFO GHRD "
	            + "INNER JOIN GENETICS_SKIN_REPORT_LOC IGFM "
	            + "ON GHRD.BARCODE_ID = IGFM.BARCODE_ID "
	            + "WHERE GHRD.UPLOAD_DATE BETWEEN "
	            + "TO_DATE('" + startdate + " 00:00:00','DD-MM-YYYY HH24:MI:SS') "
	            + "AND TO_DATE('" + enddate + " 23:59:59','DD-MM-YYYY HH24:MI:SS')");

	    Query sql = session.createSQLQuery(query.toString())
	    		 .addScalar("BARCODE_ID", Hibernate.STRING)
	             .addScalar("BENEFICIARY_ID", Hibernate.STRING)
	             .addScalar("EHR_ID", Hibernate.STRING)
	             .addScalar("VISIT_ID", Hibernate.STRING)
	             .addScalar("NAME", Hibernate.STRING)
	             .addScalar("AGE", Hibernate.STRING)
	             .addScalar("GENDER", Hibernate.STRING)
	             .addScalar("CELL_NO", Hibernate.STRING)
	             .addScalar("EMAIL", Hibernate.STRING)
	             .addScalar("EMAIL_STATUS", Hibernate.STRING)
	             .addScalar("SMS_STATUS", Hibernate.STRING)
	             .setResultTransformer(Transformers.aliasToBean(SkinSmsEmailData.class));

	    sql.setFetchSize(50);
	    @SuppressWarnings("unchecked")
	    List<SkinSmsEmailData> allSkinData = (List<SkinSmsEmailData>) sql.list();
	  
	    session.close();
	    return allSkinData;
	}


	@Override
	public List<SleepReportDataPojo> getListOfSleepReportsData(String language, String barcode) {
		System.out.println("barcode=" + barcode);

		Session session = customSessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql = null;
		query.append(
				"SELECT DISTINCT(SAD.BARCODE_ID)\"BARCODE\",SAD.BENEFICIARY_NAME \"NAME\",SAD.BENEFICIARY_ID\"BENEFICARY_ID\",SAD.EHR_ID\"EHR_ID\",SAD.CONTACT_NO\"CONTACT_NO\",SAD.EMAIL_ID \"EMAIL_ID\",ISR.REPORT_LOC \"REPORT_LOC\"  FROM DNAWISE_SLEEP_CLIENT_INFO SAD"
						+ " LEFT OUTER JOIN GENETICS_SLEEP_REPORT_LOC ISR ON (SAD.BARCODE_ID=ISR.BARCODE_ID) WHERE SAD.BARCODE_ID='"
						+ barcode + "' AND ISR.REPORT_LOC IS NOT NULL");
		sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
				.addScalar("NAME", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
				.addScalar("EHR_ID", Hibernate.STRING).addScalar("CONTACT_NO", Hibernate.STRING)
				.addScalar("EMAIL_ID", Hibernate.STRING).addScalar("REPORT_LOC", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(SleepReportDataPojo.class));

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<SleepReportDataPojo> AllSleepData = (List<SleepReportDataPojo>) sql.list();
		session.close();
		return AllSleepData;
	}

	@Override
	public String updateSleepReportStatus(String barcodeno , String comments) {
		String username = null;
		String result = null;
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		username = user.getUsername();

		String hql = "";
		Session session = customSessionFactory.openSession();
		tx = session.beginTransaction();
		hql = "UPDATE GENETICS_SLEEP_REPORT_LOC SET REPORT_ACCEPT_REJECT ='" + comments
				+ "',  UPDATED_BY ='" + username + "',"
				+ "DATE_OF_ACCEPT_REJECT=systimestamp WHERE BARCODE_ID ='" + barcodeno + "'";
		Query query = session.createSQLQuery(hql);
		int updateresult = query.executeUpdate();
		System.out.println("updateresult=" + updateresult);
	    tx.commit();
		session.close();
		if (updateresult > 0) {
			result = "Success";
		} else {
			result = "FAIL";
		}
		return result;
	}

	
	@Override
	public void updateSleepSmsSentReportStatus(String barcodeno) {

		Session session = customSessionFactory.openSession();
		String hql = "UPDATE GENETICS_SLEEP_REPORT_LOC SET SMS_STATUS ='SENT' WHERE BARCODE_ID ='" + barcodeno + "'";
		Query query = session.createSQLQuery(hql);
		query.executeUpdate();
		session.close();

	}

	@Override
	public void updateSleepEmailSentReportStatus(String barcodeno) {
	
		Session session = customSessionFactory.openSession();
		String hql = "UPDATE GENETICS_SLEEP_REPORT_LOC SET EMAIL_STATUS ='SENT' WHERE BARCODE_ID ='" + barcodeno + "'";
		Query query = session.createSQLQuery(hql);
		query.executeUpdate();
		session.close();

	}

	@Override
	public String UpdateSleepComments(String comments, String barcodeno) {
		String username = null;
		String result = null;
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		username = user.getUsername();

		String hql = "";
		Session session = customSessionFactory.openSession();
		hql = "UPDATE GENETICS_SLEEP_REPORT_LOC SET COMMENTS ='" + comments
				+ "', REPORT_ACCEPT_REJECT = 'Reject', UPDATED_BY ='" + username + "',"
				+ "DATE_OF_ACCEPT_REJECT=systimestamp WHERE BARCODE_ID ='" + barcodeno + "'";
		Query query = session.createSQLQuery(hql);
		int updateresult = query.executeUpdate();
		session.close();
		if (updateresult > 0) {
			result = "Success";
		} else {
			result = "FAIL";
		}
		return result;
	}

	@Override
	public String getListOfSleepRevisedReportsData() {

	    String revisedBarcode = "";
	    Session session = customSessionFactory.openSession();
	    StringBuffer query = new StringBuffer(250);
	    Query sql = null;
	    query.append(
	            "SELECT distinct BARCODE_ID AS BARCODE FROM GENETICS_SLEEP_REPORT_LOC WHERE REPORT_ACCEPT_REJECT='Reject' AND REPORT_ACCEPT_REJECT IS NOT NULL");
	    
	    sql = session.createSQLQuery(query.toString())
	                .addScalar("BARCODE", Hibernate.STRING)
	                .setResultTransformer(Transformers.aliasToBean(SleepReportDataPojo.class));
	    
	    sql.setFetchSize(50);
	    
	    @SuppressWarnings("unchecked")
	    List<SleepReportDataPojo> AllSleepData = (List<SleepReportDataPojo>) sql.list();
	    for (SleepReportDataPojo revisedBarcodeNo : AllSleepData) {
	        revisedBarcode = revisedBarcode + " , " + revisedBarcodeNo.getBARCODE();
	    }
	    session.close();
	    return revisedBarcode;
	}

	@Override
	public List<SleepSmsEmailData> getAllSleepReportSmsEmailData(String startdate, String enddate) {
		Session session = customSessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);

		query.append(
				"SELECT DISTINCT(GHRD.BARCODE_ID) \"BARCODE\",GHRD.BENEFICIARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.BENEFICIARY_NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.SEX \"GENDER\",GHRD.CONTACT_NO \"CELL_NO\",GHRD.EMAIL_ID \"EMAIL\",IGFM.SMS_STATUS \"SMS_STATUS\",IGFM.EMAIL_STATUS \"EMAIL_STATUS\" FROM DNAWISE_SLEEP_CLIENT_INFO GHRD INNER JOIN GENETICS_SLEEP_REPORT_LOC IGFM ON GHRD.BARCODE_ID=IGFM.BARCODE_ID WHERE ");
		query.append("  GHRD.UPLOAD_DATE BETWEEN to_date('" + startdate // GHRD.REPORT_STATUS ='Approved' AND
				+ " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
				+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");

		Query sql = session.createSQLQuery(query.toString())
				.addScalar("BARCODE", Hibernate.STRING)
				.addScalar("BENEFICARY_ID", Hibernate.STRING)
				.addScalar("EHR_ID", Hibernate.STRING)
				.addScalar("VISIT_ID", Hibernate.STRING)
				.addScalar("NAME", Hibernate.STRING)
				.addScalar("AGE", Hibernate.STRING)
				.addScalar("GENDER", Hibernate.STRING)
				.addScalar("CELL_NO", Hibernate.STRING)
				.addScalar("EMAIL", Hibernate.STRING)
				.addScalar("SMS_STATUS", Hibernate.STRING)
				.addScalar("EMAIL_STATUS", Hibernate.STRING)
				
				.setResultTransformer(Transformers.aliasToBean(SleepSmsEmailData.class));

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<SleepSmsEmailData> AllSleepData = (List<SleepSmsEmailData>) sql.list();
		session.close();
		return AllSleepData;
	}


	@Override
	public String SleepSummaryDataSave(String beneficiaryId, String reportType, String skinRecommedations,
			String dietRecommendations, String conditions, String lifeStyleRecommendations, String generalSkinCare,
			String integratedActionPlans, String additionaRemarks) {

		return null;
	}

	@Override
	public void deleteExistingSkinData(String beneficiaryId) throws SQLException {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = session.createSQLQuery(
				"DELETE FROM IHP_DNAWISE_SKIN_SUMMARY_DATA WHERE BENEFICIARY_ID='" + beneficiaryId.toString() + "'");
		query.executeUpdate();
		session.flush();
		tx.commit();
		session.close();

	}

	@Override
	public GeneticsSkinAndSleepSummaryPojo getBeneficiaryDetails(String beneficiaryId) {

		GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo = new GeneticsSkinAndSleepSummaryPojo();
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet beneficiaryDetails = null;
		try {
			conn = DatabaseConnection.bioinfoDbCon();
			String query = "SELECT MEMBER_ID,BENEFICIARY_NAME,AGE,SEX,BARCODE_ID,BENEFICIARY_ID,EHR_ID,CONTACT_NO,EMAIL_ID FROM DNAWISE_SKIN_CLIENT_INFO WHERE BENEFICIARY_ID='"
					+ beneficiaryId + "'";
			ps = conn.prepareStatement(query);
			beneficiaryDetails = ps.executeQuery();
			if (beneficiaryDetails.next()) {

				geneticsSkinAndSleepSummaryPojo.setClientMemberId(beneficiaryDetails.getString("MEMBER_ID"));
				geneticsSkinAndSleepSummaryPojo.setClientName(beneficiaryDetails.getString("BENEFICIARY_NAME"));
				geneticsSkinAndSleepSummaryPojo.setClientAge(Integer.parseInt(beneficiaryDetails.getString("AGE")));
				geneticsSkinAndSleepSummaryPojo.setClientGender(beneficiaryDetails.getString("SEX"));
				geneticsSkinAndSleepSummaryPojo.setClientBarcodeNo(beneficiaryDetails.getString("BARCODE_ID"));
				geneticsSkinAndSleepSummaryPojo.setClientBeneficaryId(beneficiaryDetails.getString("BENEFICIARY_ID"));
				geneticsSkinAndSleepSummaryPojo.setClientEhrId(beneficiaryDetails.getString("EHR_ID"));
				geneticsSkinAndSleepSummaryPojo.setClientContactNo(beneficiaryDetails.getString("CONTACT_NO"));
				geneticsSkinAndSleepSummaryPojo.setClientEmailId(beneficiaryDetails.getString("EMAIL_ID"));

			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				beneficiaryDetails.close();
				ps.close();
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return geneticsSkinAndSleepSummaryPojo;
	}

	/*
	 * @Override public GeneticsSleepSummaryPojo getSleepAllData(String
	 * beneficiaryId) {
	 * 
	 * Connection conn = null; PreparedStatement ps = null; ResultSet rs = null;
	 * String beneficiaryID = "NA"; try { conn = DatabaseConnection.bioinfoDbCon();
	 * String query =
	 * "SELECT DSCI.BENEFICIARY_ID FROM DNAWISE_SLEEP_CLIENT_INFO DSCI JOIN GENETICS_SLEEP_REPORT_LOC GSRL ON (DSCI.BENEFICIARY_ID = GSRL.BENEFICIARY_ID) WHERE DSCI.BENEFICIARY_ID='"
	 * + beneficiaryId + "'"; ps = conn.prepareStatement(query); rs =
	 * ps.executeQuery(); if (rs.next()) { beneficiaryID =
	 * rs.getString("BENEFICIARY_ID") != null ? rs.getString("BENEFICIARY_ID") :
	 * "NA"; } if (beneficiaryID.equals(beneficiaryId)) { String getChronotypeQuery
	 * =
	 * "SELECT RESULT FROM DNAWISE_SLEEP_CLIENT_INFO WHERE DISEASE like 'Chronotype%' AND BENEFICIARY_ID='"
	 * + beneficiaryID + "'"; ps = conn.prepareStatement(getChronotypeQuery); } else
	 * { } } catch (Exception e) { e.printStackTrace(); } finally { try {
	 * rs.close(); ps.close(); conn.close(); } catch (SQLException e) {
	 * e.printStackTrace(); } } }
	 */

	@SuppressWarnings("unused")
	@Override
	public GeneticsSleepSummaryPojo checkSLeepData(String beneficiaryId) {

		GeneticsSleepSummaryPojo geneticsSleepSummaryPojo = new GeneticsSleepSummaryPojo();

		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			conn = DatabaseConnection.bioinfoDbCon();
			String query = "SELECT DSCI.BENEFICIARY_ID,DSCI.AGE,DSCI.BARCODE_ID,DSCI.BENEFICIARY_NAME,DSCI.CONTACT_NO,DSCI.EHR_ID,"
					+ "DSCI.SEX,DSCI.EMAIL_ID FROM DNAWISE_SLEEP_CLIENT_INFO DSCI JOIN GENETICS_SLEEP_REPORT_LOC GSRL ON "
					+ "(DSCI.BENEFICIARY_ID = GSRL.BENEFICIARY_ID) WHERE DSCI.BENEFICIARY_ID='" + beneficiaryId + "'";
			ps = conn.prepareStatement(query);
			rs = ps.executeQuery();
			if (rs.next()) {
				geneticsSleepSummaryPojo.setReportExistance(true);
				geneticsSleepSummaryPojo.setClientAge(rs.getInt("AGE"));
				geneticsSleepSummaryPojo.setClientName(rs.getString("BENEFICIARY_NAME"));
				geneticsSleepSummaryPojo.setClientBarcodeNo(rs.getString("BARCODE_ID"));
				geneticsSleepSummaryPojo.setClientContactNo(rs.getString("CONTACT_NO"));
				geneticsSleepSummaryPojo.setClientEmailId(rs.getString("EMAIL_ID"));
				geneticsSleepSummaryPojo.setClientGender(rs.getString("SEX"));
				geneticsSleepSummaryPojo.setClientEhrId(rs.getString("EHR_ID"));
			} else {
				geneticsSleepSummaryPojo.setReportExistance(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				rs.close();
				ps.close();
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return geneticsSleepSummaryPojo;
	}

	@Override
	public String getChronotype(String beneficiaryId) {

		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String chronotype = "NA";
		try {
			conn = DatabaseConnection.bioinfoDbCon();
			String getChronotypeQuery = "SELECT RESULT FROM DNAWISE_SLEEP_CLIENT_INFO WHERE DISEASE like 'Chronotype%' AND BENEFICIARY_ID='"
					+ beneficiaryId + "'";
			ps = conn.prepareStatement(getChronotypeQuery);
			rs = ps.executeQuery();
			if (rs.next()) {
				chronotype = rs.getString("RESULT");
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				rs.close();
				ps.close();
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return chronotype;
	}

	@SuppressWarnings("unchecked")
	@Override
	public GeneticsSleepSummaryPojo getCronotypeData(String chronotypeValue,
			GeneticsSleepSummaryPojo geneticsSleepSummaryPojo) {

		Session session = sessionFactory.openSession();
		String hql = "SELECT LIFESTYLE_RECOMMENDATIONS,SLEEP_RECOMMENDATIONS,DIET_RECOMMENDATIONS FROM IHP_DNA_SLEEP_CHRONO_REC WHERE CHRONOTYPE='"
				+ chronotypeValue + "'";
		Query query = session.createSQLQuery(hql);

		List<Object[]> results = (List<Object[]>) query.list();

		for (Object[] row : results) {
			String lifestyleRecommendations = (String) row[0];
			String sleepRecommendations = (String) row[1];
			String dietRecommendations = (String) row[2];
			geneticsSleepSummaryPojo.setLifeStyleRecommendations(lifestyleRecommendations);
			geneticsSleepSummaryPojo.setSleepRecommendations(sleepRecommendations);
			geneticsSleepSummaryPojo.setDietRecommendations(dietRecommendations);
		}
		session.close();

		return geneticsSleepSummaryPojo;
	}

	@Override
	public String getGeneralRecommendation() {

		String generalRecommendation = "NA";
		Session session = sessionFactory.openSession();
		String hql = "SELECT GENERAL_RECOMMENDATIONS FROM IHP_DNA_SLEEP_CONDITION_REC WHERE DISEASE='General Recommendations' AND GENERAL_RECOMMENDATIONS IS NOT NULL";
		Query query = session.createSQLQuery(hql);
		Object uniqueResult = query.uniqueResult();
		if (uniqueResult != null) {
			generalRecommendation = (String) uniqueResult;
		}
		session.close();
		return generalRecommendation;
	}

	@Override
	public GeneticsSleepSummaryPojo getSleepAllData(String beneficiaryId) {
		return null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<GeneticsSleepSummaryPojo> getHighDiseasesDetails(String beneficiaryId) {

		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<String> diseaseList = new ArrayList<String>();
		List<GeneticsSleepSummaryPojo> listGeneticsSleepSummaryPojo = new ArrayList<GeneticsSleepSummaryPojo>();

		try {
			conn = DatabaseConnection.bioinfoDbCon();
			String getChronotypeQuery = "SELECT DISEASE FROM DNAWISE_SLEEP_CLIENT_INFO WHERE RESULT='High' AND DISEASE NOT like 'Chronotype%' AND BENEFICIARY_ID='"
					+ beneficiaryId + "'";
			ps = conn.prepareStatement(getChronotypeQuery);
			rs = ps.executeQuery();
			while (rs.next()) {
				diseaseList.add(rs.getString("DISEASE"));
			}
			if (diseaseList.size() > 0) {
				System.out.println("bvmxcvkjdhhfhdbxfnsjdsdjifhfsdjflskjsfjsdfshkjhkjh");
				for (String result : diseaseList) {
					System.out.println("result : " + result);
					Session session = sessionFactory.openSession();
					String hql = "SELECT DISEASE,DO_ON_CONDITION,DONT_ON_CONDITIONS FROM IHP_DNA_SLEEP_CONDITION_REC WHERE DISEASE = '"
							+ result + "'";
					Query query = session.createSQLQuery(hql);
					List<Object[]> results = query.list();
					for (Object[] row : results) {
						GeneticsSleepSummaryPojo geneticsSleepSummary = new GeneticsSleepSummaryPojo();
						geneticsSleepSummary.setConditions((String) row[0]);
						geneticsSleepSummary.setDoOnConditins((String) row[1]);
						geneticsSleepSummary.setDontOnConditions((String) row[2]);
						listGeneticsSleepSummaryPojo.add(geneticsSleepSummary);
					}
					session.close();
				}
			} else {
				diseaseList.add("NA");
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				rs.close();
				ps.close();
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

		return listGeneticsSleepSummaryPojo;
	}

	@Override
	public List<String> listCondtionsObjects() {

		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<String> conditionsList = new ArrayList<String>();

		try {
			conn = DatabaseConnection.bioinfoDbCon();
			String getCondtionsQuery = "SELECT DISTINCT(TRAITS) FROM DNAWISE_SLEEP_CONTENT WHERE TRAITS NOT LIKE 'Chronotype%'";
			ps = conn.prepareStatement(getCondtionsQuery);
			rs = ps.executeQuery();

			while (rs.next()) {
				conditionsList.add(rs.getString("TRAITS"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				rs.close();
				ps.close();
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return conditionsList;
	}

	@Override
	public void deleleSummarySleepData(String beneficiaryId) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = session.createSQLQuery(
				"DELETE FROM IHP_DNAWISE_SLEEP_SUMMARY_DATA WHERE BENEFICIARY_ID='" + beneficiaryId.toString() + "'");
		query.executeUpdate();
		session.flush();
		tx.commit();
		session.close();

	}

	@Override
	public void deleleSummaryConditionsSleepData(String beneficiaryId) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = session.createSQLQuery(
				"DELETE FROM IHP_DNAWISE_SLEEP_SUM_CON_RECM WHERE BENEFICIARY_ID='" + beneficiaryId.toString() + "'");
		query.executeUpdate();
		session.flush();
		tx.commit();
		session.close();

	}

	@Override
	public GeneticsSkinAndSleepSummaryPojo getBeneficiaryDetailsForSleep(String beneficiaryId) {

		GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo = new GeneticsSkinAndSleepSummaryPojo();
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet beneficiaryDetails = null;
		try {
			conn = DatabaseConnection.bioinfoDbCon();
			String query = "SELECT MEMBER_ID,BENEFICIARY_NAME,AGE,SEX,BARCODE_ID,BENEFICIARY_ID,EHR_ID,CONTACT_NO,EMAIL_ID FROM DNAWISE_SLEEP_CLIENT_INFO WHERE BENEFICIARY_ID='"
					+ beneficiaryId + "'";
			ps = conn.prepareStatement(query);
			beneficiaryDetails = ps.executeQuery();
			if (beneficiaryDetails.next()) {

				geneticsSkinAndSleepSummaryPojo.setClientMemberId(beneficiaryDetails.getString("MEMBER_ID"));
				geneticsSkinAndSleepSummaryPojo.setClientName(beneficiaryDetails.getString("BENEFICIARY_NAME"));
				geneticsSkinAndSleepSummaryPojo.setClientAge(Integer.parseInt(beneficiaryDetails.getString("AGE")));
				geneticsSkinAndSleepSummaryPojo.setClientGender(beneficiaryDetails.getString("SEX"));
				geneticsSkinAndSleepSummaryPojo.setClientBarcodeNo(beneficiaryDetails.getString("BARCODE_ID"));
				geneticsSkinAndSleepSummaryPojo.setClientBeneficaryId(beneficiaryDetails.getString("BENEFICIARY_ID"));
				geneticsSkinAndSleepSummaryPojo.setClientEhrId(beneficiaryDetails.getString("EHR_ID"));
				geneticsSkinAndSleepSummaryPojo.setClientContactNo(beneficiaryDetails.getString("CONTACT_NO"));
				geneticsSkinAndSleepSummaryPojo.setClientEmailId(beneficiaryDetails.getString("EMAIL_ID"));

			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				beneficiaryDetails.close();
				ps.close();
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return geneticsSkinAndSleepSummaryPojo;
	}

	@Override
	public GeneticsSkinAndSleepSummaryPojo sleepSummaryDataSave(String beneficiaryId, String lifestylerecommendations,
			String sleeprecommendations, String dietrecommendations, String generalrecommendations, String chronotype,
			String clinicalHistory, String familyHistory, GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo) {

		String recordId = "sleepsummary_seq.nextval";
		String reportVersion = "v1";
		String cratedBy = "apeksha";
		//String examnineBy = "kala";
		String examnineBy = "sayali";
		Session session = sessionFactory.openSession();

		String sql = "INSERT INTO IHP_DNAWISE_SLEEP_SUMMARY_DATA "
				+ "(RECORD_ID, BENEFICIARY_ID, BARCODE_ID, EHR_ID, CLIENT_NAME, CLIENT_AGE, CLIENT_GENDER, EMAIL_ID, "
				+ "CONTACT_NO, REPORT_VERSION, CREATED_BY, EXAMINE_BY, GENERAL_RECOMMENDATIONS, CHRONOTYPE, "
				+ "DIET_RECOMMENDATIONS, SLEEP_RECOMMENDATIONS, LIFESTYLE_RECOMMENDATIONS, "
				+ "REPORT_PATH, CLINICAL_HISTORY, FAMILY_HISTORY, CREATION_DATE)" + "VALUES (" + recordId
				+ ", ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, SYSDATE)";// 21
		try {
			Transaction tx = session.beginTransaction();

			Query query = session.createSQLQuery(sql);

			query.setParameter(0, Objects.toString(beneficiaryId, ""));
			query.setParameter(1, Objects.toString(geneticsSkinAndSleepSummaryPojo.getClientBarcodeNo(), ""));
			query.setParameter(2, Objects.toString(geneticsSkinAndSleepSummaryPojo.getClientEhrId(), ""));
			query.setParameter(3, Objects.toString(geneticsSkinAndSleepSummaryPojo.getClientName(), ""));
			query.setParameter(4,
					geneticsSkinAndSleepSummaryPojo.getClientAge() != null
							? Integer.valueOf(geneticsSkinAndSleepSummaryPojo.getClientAge())
							: 0);
			query.setParameter(5, Objects.toString(geneticsSkinAndSleepSummaryPojo.getClientGender(), ""));
			query.setParameter(6, Objects.toString(geneticsSkinAndSleepSummaryPojo.getClientEmailId(), ""));
			query.setParameter(7, Objects.toString(geneticsSkinAndSleepSummaryPojo.getClientContactNo(), ""));
			query.setParameter(8, Objects.toString(reportVersion, ""));
			query.setParameter(9, Objects.toString(cratedBy, ""));
			query.setParameter(10, Objects.toString(examnineBy, ""));
			query.setParameter(11, Objects.toString(generalrecommendations, ""));
			query.setParameter(12, Objects.toString(chronotype, ""));
			query.setParameter(13, Objects.toString(dietrecommendations, ""));
			query.setParameter(14, Objects.toString(sleeprecommendations, ""));
			query.setParameter(15, Objects.toString(lifestylerecommendations, ""));
			query.setParameter(16, "D://" + geneticsSkinAndSleepSummaryPojo.getClientBarcodeNo() + "_"
					+ geneticsSkinAndSleepSummaryPojo.getClientName() + "_SleepSummary.Pdf");
			query.setParameter(17, Objects.toString(clinicalHistory, ""));
			query.setParameter(18, Objects.toString(familyHistory, ""));

			int result = query.executeUpdate();
			tx.commit();

		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace(); // Log properly in real applications
		} finally {
			session.flush();
			session.close();
		}
		String reportType = "v1";
		geneticsSkinAndSleepSummaryPojo.setClientReportType(reportType);
		geneticsSkinAndSleepSummaryPojo.setChronotype(chronotype);
		geneticsSkinAndSleepSummaryPojo.setDietRecommendations(dietrecommendations);
		geneticsSkinAndSleepSummaryPojo.setSleepRecommendtions(sleeprecommendations);
		geneticsSkinAndSleepSummaryPojo.setLifeStyleRecommendations(lifestylerecommendations);
		geneticsSkinAndSleepSummaryPojo.setGeneralRecommendtions(generalrecommendations);
		geneticsSkinAndSleepSummaryPojo.setClinicalHistory(clinicalHistory);
		geneticsSkinAndSleepSummaryPojo.setFamilyHistory(familyHistory);

		return geneticsSkinAndSleepSummaryPojo;

	}

	/*@Override
	public GeneticsSkinAndSleepSummaryPojo sleepConditionsSumDataSave(String beneficiaryId,
			String conditionsRecommendations_json, GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo) {

		System.out.println("inside sleepConditionsSumDataSave");
		String conditions = "NA";
		String dos = "NA";
		String donts = "NA";
		String recordId = "sleepsummary_seq.nextval";
		Session session = null;
		Transaction tx = null;
		List<ConditionRecommedations> listOfconditionRecommedationspojo = new ArrayList<ConditionRecommedations>();

		String sql = "INSERT INTO IHP_DNAWISE_SLEEP_SUM_CON_RECM "
				+ "(RECORD_ID,BENEFICIARY_ID,CONDTIONS,DOS,DONTS) VALUES (" + recordId + "," + beneficiaryId
				+ ",?,?,?)";

		JSONArray jsonArray = new JSONArray(conditionsRecommendations_json);
		int count = jsonArray.length();

		for (int i = 0; i < count; i++) {
			JSONObject jsonObject = jsonArray.getJSONObject(i);
			if (jsonObject.length() == 1) {
			} else {
				if (jsonObject.get("dos").toString().replaceAll("\\\\n|\\\\t", "").trim().length() > 0) {
					conditions = jsonObject.get("conditions").toString();
					dos = jsonObject.get("dos").toString();
					donts = jsonObject.get("donts").toString();

					try {
						session = sessionFactory.openSession();
						Query query = session.createSQLQuery(sql);
						tx = session.beginTransaction();
						query.setParameter(0, Objects.toString(conditions));
						query.setParameter(1, Objects.toString(dos));
						query.setParameter(2, Objects.toString(donts));
						ConditionRecommedations conditionRecommedationspojo = new ConditionRecommedations();

						conditionRecommedationspojo.setConditons(Objects.toString(conditions));
						conditionRecommedationspojo.setDos(Objects.toString(dos));
						conditionRecommedationspojo.setDonts(Objects.toString(donts));

						listOfconditionRecommedationspojo.add(conditionRecommedationspojo);
						query.executeUpdate();
						tx.commit();

					} catch (Exception e) {
						if (tx != null) {
							tx.rollback();
						}
						e.printStackTrace();
					} finally {
						session.flush();
						session.close();
					}
				}
			}
		}
		geneticsSkinAndSleepSummaryPojo.setConditionsRecommendations(listOfconditionRecommedationspojo);
		return geneticsSkinAndSleepSummaryPojo;
	}*/
	@Override
	public GeneticsSkinAndSleepSummaryPojo sleepConditionsSumDataSave(
	        String beneficiaryId,
	        String conditionsRecommendations_json,
	        GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo) {

	    List<ConditionRecommedations> listOfConditionRecommendations = new ArrayList<>();
	    Session session = null;
	    Transaction tx = null;

	    try {
	        session = sessionFactory.openSession();
	        tx = session.beginTransaction();

	        JSONArray jsonArray = new JSONArray(conditionsRecommendations_json);

	        String sql = "INSERT INTO IHP_DNAWISE_SLEEP_SUM_CON_RECM " +
	                     "(RECORD_ID, BENEFICIARY_ID, CONDTIONS, DOS, DONTS) " +
	                     "VALUES (sleepsummary_seq.nextval, :beneficiaryId, :conditions, :dos, :donts)";

	        for (int i = 0; i < jsonArray.length(); i++) {
	            JSONObject obj = jsonArray.getJSONObject(i);
	            if (obj.length() <= 1) continue;

	            String conditions = obj.optString("conditions", "NA");
	            String dos = obj.optString("dos", "NA").replaceAll("\\\\n|\\\\t", "").trim();
	            String donts = obj.optString("donts", "NA");

	            if (!dos.isEmpty()) {
	                Query query = session.createSQLQuery(sql);
	                query.setParameter("beneficiaryId", beneficiaryId);
	                query.setParameter("conditions", conditions);
	                query.setParameter("dos", dos);
	                query.setParameter("donts", donts);

	                ConditionRecommedations cr = new ConditionRecommedations();
	                cr.setConditons(conditions);
	                cr.setDos(dos);
	                cr.setDonts(donts);
	                listOfConditionRecommendations.add(cr);

	                query.executeUpdate();
	            }
	        }

	        tx.commit();
	    } catch (Exception e) {
	        if (tx != null) tx.rollback();
	        e.printStackTrace(); // Replace with logger in production
	    } finally {
	        if (session != null) {
	            session.flush();
	            session.close();
	        }
	    }

	    geneticsSkinAndSleepSummaryPojo.setConditionsRecommendations(listOfConditionRecommendations);
	    return geneticsSkinAndSleepSummaryPojo;
	}

	@Override
	public GeneticsSkinAndSleepSummaryPojo skinSummaryDataSave(String beneficiaryId, String reportType,
	        String skinRecommedations, String dietRecommendations, String conditions, String lifeStyleRecommendations,
	        String SkinOrSleep, String generalSkinCare, String integratedActionPlans, String additionaRemarks,
	        String clinicalHistory, String familyHistory,
	        GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo) {

	    String reportVersion = "v1";
	    String createdBy = "apeksha";
	    //String examinedBy = "kala";
	    String examinedBy = "sayali";
	    Session session = sessionFactory.openSession();
	    Transaction tx = null;

	    String sql = "INSERT INTO IHP_DNAWISE_SKIN_SUMMARY_DATA "
	            + "(RECORD_ID, BENEFICIARY_ID, BARCODE_ID, EHR_ID, CLIENT_NAME, CLIENT_AGE, CLIENT_GENDER, EMAIL_ID, "
	            + "CONTACT_NO, REPORT_VERSION, CREATED_BY, EXAMINE_BY, SKINCAREWITHDESCRIPTION, CONDITIONS, "
	            + "DIET_RECOMMENDATIONS, SKINCARE_BASED, CONSULTATION_ON_CONDITIONS, ADDITIONAL_REMARK, CLINICAL_HISTORY, FAMILY_HISTORY, "
	            + "GENERAL_SKIN_CARE, INTEGRATED_RISK_ACTIONPLAN, REPORT_PATH, CREATION_DATE) "
	            + "VALUES (skinsummary_seq.nextval, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, SYSDATE)";

	    try {
	        tx = session.beginTransaction();
	        Query query = session.createSQLQuery(sql);

	        // Set parameters in the same order as the columns (excluding RECORD_ID which uses the sequence)
	        query.setParameter(0, Objects.toString(beneficiaryId, ""));
	        query.setParameter(1, Objects.toString(geneticsSkinAndSleepSummaryPojo.getClientBarcodeNo(), ""));
	        query.setParameter(2, Objects.toString(geneticsSkinAndSleepSummaryPojo.getClientEhrId(), ""));
	        query.setParameter(3, Objects.toString(geneticsSkinAndSleepSummaryPojo.getClientName(), ""));
	        query.setParameter(4,
	                geneticsSkinAndSleepSummaryPojo.getClientAge() != null
	                        ? Integer.valueOf(geneticsSkinAndSleepSummaryPojo.getClientAge())
	                        : 0);
	        query.setParameter(5, Objects.toString(geneticsSkinAndSleepSummaryPojo.getClientGender(), ""));
	        query.setParameter(6, Objects.toString(geneticsSkinAndSleepSummaryPojo.getClientEmailId(), ""));
	        query.setParameter(7, Objects.toString(geneticsSkinAndSleepSummaryPojo.getClientContactNo(), ""));
	        query.setParameter(8, reportVersion);
	        query.setParameter(9, createdBy);
	        query.setParameter(10, examinedBy);
	        query.setParameter(11, Objects.toString(skinRecommedations, ""));
	        query.setParameter(12, Objects.toString(conditions, ""));
	        query.setParameter(13, Objects.toString(dietRecommendations, ""));
	        query.setParameter(14, Objects.toString(SkinOrSleep, ""));
	        query.setParameter(15, Objects.toString(lifeStyleRecommendations, ""));
	        query.setParameter(16, Objects.toString(additionaRemarks, ""));
	        query.setParameter(17, Objects.toString(clinicalHistory, ""));
	        query.setParameter(18, Objects.toString(familyHistory, ""));
	        query.setParameter(19, Objects.toString(generalSkinCare, ""));
	        query.setParameter(20, Objects.toString(integratedActionPlans, ""));
	        query.setParameter(21, "D://" + geneticsSkinAndSleepSummaryPojo.getClientBarcodeNo() + "_"
	                + geneticsSkinAndSleepSummaryPojo.getClientName() + "_SkinSummary.Pdf");

	        int result = query.executeUpdate();
	        tx.commit();

	    } catch (Exception e) {
	        if (tx != null) {
	            tx.rollback();
	        }
	        e.printStackTrace(); // Ideally log this
	    } finally {
	        session.flush();
	        session.close();
	    }

	    // Set data back to the POJO for return
	    geneticsSkinAndSleepSummaryPojo.setClientReportType(reportType);
	    geneticsSkinAndSleepSummaryPojo.setSkinCareDescrption(skinRecommedations);
	    geneticsSkinAndSleepSummaryPojo.setConditions(conditions);
	    geneticsSkinAndSleepSummaryPojo.setDietaryRecommendations(dietRecommendations);
	    geneticsSkinAndSleepSummaryPojo.setConditionConsultations(lifeStyleRecommendations);
	    geneticsSkinAndSleepSummaryPojo.setSkinCareBased(SkinOrSleep);
	    geneticsSkinAndSleepSummaryPojo.setGeneralSkincareTips(generalSkinCare);
	    geneticsSkinAndSleepSummaryPojo.setIntegratedActionPlanForRiskConditions(integratedActionPlans);
	    geneticsSkinAndSleepSummaryPojo.setAdditionalRemarks(additionaRemarks);
	    geneticsSkinAndSleepSummaryPojo.setClinicalHistory(clinicalHistory);
	    geneticsSkinAndSleepSummaryPojo.setFamilyHistory(familyHistory);

	    return geneticsSkinAndSleepSummaryPojo;
	}
	
	
	@Override
	public String checkSleepSummaryReportExistence(String beneficiary_id, String version_type) {
		Session session = sessionFactory.openSession();
		Query query = null;

		query = session
				.createSQLQuery("select count(BENEFICIARY_ID) from IHP_DNAWISE_SLEEP_SUMMARY_DATA where BENEFICIARY_ID='"
						+ beneficiary_id + "' AND REPORT_VERSION='" + version_type + "'");

		List<Integer> totalCount = query.list();
		session.close();
		if (Integer.parseInt("" + totalCount.get(0)) == 1) {
			return "True";
		} else {
			return "False";
		}

	}

	@Override
	public List<String> getMicronutrientByChronotype(String chronotype) {
	    Session session = null;
	    Transaction tx = null;
	    List<String> chrnotype_list = new ArrayList<>();

	    try {
	        session = sessionFactory.openSession();
	        tx = session.beginTransaction();

	        String sql = "SELECT LIFESTYLE_RECOMMENDATIONS, SLEEP_RECOMMENDATIONS, DIET_RECOMMENDATIONS " +
	                     "FROM SLEEP_CHRONOTYPE WHERE CHRONOTYPE = :chronotype";

	        Query query = session.createSQLQuery(sql);
	        query.setParameter("chronotype", chronotype); 

	        @SuppressWarnings("unchecked")
	        List<Object[]> results = query.list();

	        for (Object[] row : results) {
	            String lifestyle = row[0] != null ? row[0].toString() : "";
	            String sleep = row[1] != null ? row[1].toString() : "";
	            String diet = row[2] != null ? row[2].toString() : "";

	            chrnotype_list.add("Lifestyle: " + lifestyle);
	            chrnotype_list.add("Sleep: " + sleep);
	            chrnotype_list.add("Diet: " + diet);
	        }

	        tx.commit();
	    } catch (Exception e) {
	        if (tx != null) tx.rollback();
	        e.printStackTrace();
	    } finally {
	        if (session != null) session.close();
	    }

	    return chrnotype_list;
	}

	@Override
	public List<String> getSleepGeneralRecommendations() {
		Session session = null;
	    Transaction tx = null;
	    List<String> sleep_reconmmendation = new ArrayList<>();

	    try {
	        session = sessionFactory.openSession();
	        tx = session.beginTransaction();

	        Query query = session.createSQLQuery("SELECT GENERAL_RECOMMENDATIONS FROM SLEEP_GENERAL_RECOMMENDATIONS");

	        @SuppressWarnings("unchecked")
	        List<Object> results = query.list(); 

	        for (Object obj : results) {
	            if (obj != null) {
	            	sleep_reconmmendation.add(obj.toString());
	            }
	        }

	        tx.commit();
	    } catch (Exception e) {
	        if (tx != null) tx.rollback();
	        e.printStackTrace();
	    } finally {
	        if (session != null) session.close();
	    }

	    return sleep_reconmmendation;
	}

	@Override
	public List<String> getConditionRecommendations(String condition) {
	    Session session = null;
	    Transaction tx = null;
	    List<String> recommendations = new ArrayList<>();

	    try {
	        session = sessionFactory.openSession();
	        tx = session.beginTransaction();

	        String normalizedCondition = condition != null ? condition.trim().toUpperCase() : "";

	        String sql = "SELECT DOS, DONTS FROM SLEEP_COND_RECOMM WHERE UPPER(TRIM(CONDITION)) = :conditions";

	        @SuppressWarnings("unchecked")
	        List<Object[]> results = session.createSQLQuery(sql)
	                                        .setParameter("conditions", normalizedCondition)
	                                        .list();

	        for (Object[] row : results) {
	            String dos = row[0] != null ? row[0].toString().trim() : "No Do's found.";
	            String donts = row[1] != null ? row[1].toString().trim() : "No Don'ts found.";

	            recommendations.add("Do's: " + dos);
	            recommendations.add("Don'ts: " + donts);
	        }

	        tx.commit();
	    } catch (Exception e) {
	        if (tx != null) tx.rollback();
	        e.printStackTrace();
	    } finally {
	        if (session != null) session.close();
	    }

	    return recommendations;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<SleepReportDataPojo> getPersonalDetails(String beneficiary_id, String version_type) {
	    Session session = customSessionFactory.openSession();
	    List<SleepReportDataPojo> personalDetailsList = new ArrayList<>();

	    try {
	        StringBuilder query = new StringBuilder();
	        query.append("SELECT DISTINCT ")
	             .append("SAD.BARCODE_ID AS BARCODE, ")
	             .append("SAD.BENEFICIARY_NAME AS NAME, ")
	             .append("SAD.BENEFICIARY_ID AS BENEFICARY_ID, ") 
	             .append("SAD.EHR_ID AS EHR_ID, ")
	             .append("SAD.CONTACT_NO AS CONTACT_NO, ")
	             .append("SAD.EMAIL_ID AS EMAIL_ID, ")
	             .append("SAD.PRODUCT_DETAILS AS REPORT_LOC, ")  
	             .append("SAD.SEX AS SEX, ")
	             .append("SAD.AGE AS AGE ")
	             .append("FROM DNAWISE_SLEEP_CLIENT_INFO SAD ")
	             .append("WHERE SAD.BENEFICIARY_ID = :beneficiary_id");

	        Query sql = session.createSQLQuery(query.toString())
	            .addScalar("BARCODE", Hibernate.STRING)
	            .addScalar("NAME", Hibernate.STRING)
	            .addScalar("BENEFICARY_ID", Hibernate.STRING)
	            .addScalar("EHR_ID", Hibernate.STRING)
	            .addScalar("CONTACT_NO", Hibernate.STRING)
	            .addScalar("EMAIL_ID", Hibernate.STRING)
	            .addScalar("REPORT_LOC", Hibernate.STRING)
	            .addScalar("SEX", Hibernate.STRING)
	            .addScalar("AGE", Hibernate.INTEGER)
	            .setResultTransformer(Transformers.aliasToBean(SleepReportDataPojo.class));

	        sql.setParameter("beneficiary_id", beneficiary_id);
	        sql.setFetchSize(50);

	        personalDetailsList = sql.list();
	    } finally {
	        session.close();
	    }

	    return personalDetailsList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<String> getSleepResultByBenificiary(String beneficiary_id, String version_type) {
	    Session session = null;
	    List<String> sleepResults = new ArrayList<>();

	    try {
	        session = customSessionFactory.openSession();

	        String sqlQuery = "SELECT DISTINCT SAD.RESULT " +
	                          "FROM DNAWISE_SLEEP_CLIENT_INFO SAD " +
	                          "WHERE SAD.BENEFICIARY_ID = :beneficiary_id " +
	                          "AND SAD.DISEASE = :disease";

	        SQLQuery query = session.createSQLQuery(sqlQuery);
	        query.addScalar("RESULT", Hibernate.STRING);
	        query.setParameter("beneficiary_id", beneficiary_id);
	        query.setParameter("disease", "Chronotype (Morning vs. Evening)");
	        query.setFetchSize(50);

	        List results = query.list();

	        for (Object result : results) {
	            if (result != null) {
	                sleepResults.add((String) result);
	                System.out.println((String) result);
	            }
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        if (session != null) {
	            session.close();
	        }
	    }

	    return sleepResults;
	}

	@Override
	public List<Map<String, String>> getBenificiaryResult(String beneficiary_id, String version_type) {
	    Session session = null;
	    List<Map<String, String>> sleepResults = new ArrayList<>();

	    try {
	        session = customSessionFactory.openSession();

	        String sqlQuery = "SELECT SAD.RESULT, SAD.DISEASE " +
	                          "FROM DNAWISE_SLEEP_CLIENT_INFO SAD " +
	                          "WHERE SAD.BENEFICIARY_ID = :beneficiary_id";

	        SQLQuery query = session.createSQLQuery(sqlQuery);
	        query.addScalar("RESULT", Hibernate.STRING);
	        query.addScalar("DISEASE", Hibernate.STRING);
	        query.setParameter("beneficiary_id", beneficiary_id);
	        query.setFetchSize(50);

	        List<Object[]> results = query.list();

	        for (Object[] row : results) {
	            String result = (String) row[0];
	            String disease = (String) row[1];

	            Map<String, String> map = new HashMap<>();
	            map.put("result", result);
	            map.put("disease", disease);

	            sleepResults.add(map);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        if (session != null) {
	            session.close();
	        }
	    }

	    return sleepResults;
	}

	@Override
	public boolean saveSleepSummaryDetails(String beneficiary_id, String version_type) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();

		Session session = null;
		Transaction transaction = null;

		try {

			session = sessionFactory.openSession();
			transaction = session.beginTransaction();

			GeneCounselingSummaryReportDataPojo summaryData = new GeneCounselingSummaryReportDataPojo();
			summaryData.setBeneficary_id(beneficiary_id);
			summaryData.setReport_version(version_type);
			summaryData.setCreated_by(username);
			summaryData.setCreation_date(new Date());
			summaryData.setModified_date(new Date());

			session.save(summaryData);

			transaction.commit();
			return true;

		} catch (JSONException e) {
			e.printStackTrace();
			return false;
		} catch (Exception e) {
			e.printStackTrace();
			if (transaction != null) {
				transaction.rollback();
			}
			return false;
		} finally {
			if (session != null) {
				session.close();
			}
		}
		
	}


	/*@Override
	public GeneticsSkinAndSleepSummaryPojo sleepFamilyHistorySave(String beneficiaryId, String familyHistory,
	        GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo) {
		
		System.out.println("inside sleepFamilyHistorySave" );
		Session session = null;
	    Transaction tx = null;

	    List<SleepFamilyHistory> listOfSleepFamilyHistory = new ArrayList<>();

	    // Correct SQL with placeholders for parameters
	    String sql = "INSERT INTO IHP_SLEEP_CUSTOMER_FAMILY_DATA "
	               + "(RECORD_ID, BENEFICIARY_ID, RELATION, AGE_OF_ONSET, STATUS) "
	               + "VALUES (sleep_family_seq.nextval, ?, ?, ?, ?)";

	    try {
	        JSONArray jsonArray = new JSONArray(familyHistory);
	        int count = jsonArray.length();

	        session = sessionFactory.openSession();
	        tx = session.beginTransaction();

	        for (int i = 0; i < count; i++) {
	            JSONObject jsonObject = jsonArray.getJSONObject(i);

	            if (jsonObject.length() > 1 &&
	                jsonObject.optString("dos").replaceAll("\\\\n|\\\\t", "").trim().length() > 0) {

	                String relation = jsonObject.optString("relation", "NA");
	                String disease = jsonObject.optString("disease", "NA");
	                String age_of_onset = jsonObject.optString("age_of_onset", "NA");
	                String status = jsonObject.optString("status", "NA");

	                Query query = session.createSQLQuery(sql);

	                // Set all parameters properly
	                query.setParameter(0, beneficiaryId);
	                query.setParameter(1, relation);
	                query.setParameter(2, disease);
	                query.setParameter(3, age_of_onset);
	                query.setParameter(4, status);

	                query.executeUpdate();

	                // Save to list for return
	                SleepFamilyHistory sleepFamilyHistory = new SleepFamilyHistory();
	                sleepFamilyHistory.setRelation(relation);
	                sleepFamilyHistory.setDisease(disease);
	                sleepFamilyHistory.setAge_of_onset(age_of_onset);
	                sleepFamilyHistory.setStatus(status);

	                listOfSleepFamilyHistory.add(sleepFamilyHistory);
	            }
	        }

	        tx.commit();

	    } catch (Exception e) {
	        if (tx != null) {
	            tx.rollback();
	        }
	        e.printStackTrace();
	    } finally {
	        if (session != null) {
	            session.flush();
	            session.close();
	        }
	    }

	    geneticsSkinAndSleepSummaryPojo.setClinicalFamilyHistory(listOfSleepFamilyHistory);
	    return geneticsSkinAndSleepSummaryPojo;
	}
	*/
	@Override
	public GeneticsSkinAndSleepSummaryPojo sleepFamilyHistorySave(
	        String beneficiaryId,
	        String familyHistory,
	        GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo) {

	   

	    Transaction tx = null;
	    List<SleepFamilyHistory> listOfSleepFamilyHistory = new ArrayList<>();

	    String sql = "INSERT INTO IHP_SLEEP_CUSTOMER_FAMILY_DATA "
	               + "(RECORD_ID, BENEFICIARY_ID, RELATION, DISEASE, AGE_OF_ONSET, STATUS) "
	               + "VALUES (sleep_family_seq.nextval, :beneficiaryId, :relation, :disease, :ageOfOnset, :status)";

	    Session session = null;

	    try {
	        JSONArray jsonArray = new JSONArray(familyHistory);

	        session = sessionFactory.openSession();
	        tx = session.beginTransaction();

	        for (int i = 0; i < jsonArray.length(); i++) {
	            JSONObject jsonObject = jsonArray.getJSONObject(i);

	            // MATCH KEYS EXACTLY FROM JSON (all lowercase)
	            String relation = jsonObject.optString("relation", "NA");
	            String disease = jsonObject.optString("disease", "NA");
	            String ageOfOnset = jsonObject.optString("age_of_onset", "NA");
	            String status = jsonObject.optString("status", "NA");

	            // Optionally skip rows with all fields empty
	            if ("NA".equals(relation) && "NA".equals(disease)) {
	                continue;
	            }

	            Query query = session.createSQLQuery(sql)
	                    .setParameter("beneficiaryId", beneficiaryId)
	                    .setParameter("relation", relation)
	                    .setParameter("disease", disease)
	                    .setParameter("ageOfOnset", ageOfOnset)
	                    .setParameter("status", status);

	            query.executeUpdate();

	            // Add to return list
	            SleepFamilyHistory sleepFamilyHistory = new SleepFamilyHistory();
	            sleepFamilyHistory.setRelation(relation);
	            sleepFamilyHistory.setDisease(disease);
	            sleepFamilyHistory.setAge_of_onset(ageOfOnset);
	            sleepFamilyHistory.setStatus(status);

	            listOfSleepFamilyHistory.add(sleepFamilyHistory);
	        }

	        tx.commit();

	    } catch (Exception e) {
	        if (tx != null) {
	            tx.rollback();
	        }
	        e.printStackTrace(); // Use proper logging in production
	    } finally {
	        if (session != null) {
	            session.flush();
	            session.close();
	        }
	    }

	    geneticsSkinAndSleepSummaryPojo.setClinicalFamilyHistory(listOfSleepFamilyHistory);
	    return geneticsSkinAndSleepSummaryPojo;
	}


	@Override
	public GeneticsSkinAndSleepSummaryPojo sendSleepSummaryData(
	    String beneficiaryId,
	    String lifestylerecommendations,
	    String sleeprecommendations,
	    String dietrecommendations,
	    String generalrecommendations,
	    String chronotype,
	    String clinicalHistory,
	    GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo) {

		
		System.out.println("inside sendSleepSummaryData");
	    Session session = null;
	    Transaction tx = null;

	    final String reportVersion = "v1";
	    final String createdBy = "apeksha";
	   // final String examinedBy = "kala";
	    final String examinedBy = "sayali";
	    try {
	        session = sessionFactory.openSession();
	        tx = session.beginTransaction();

	        // Use named parameters instead of positional ones
	        String sql = "INSERT INTO IHP_DNAWISE_SLEEP_SUMMARY_DATA ("
	                + "RECORD_ID, BENEFICIARY_ID, BARCODE_ID, EHR_ID, CLIENT_NAME, CLIENT_AGE, "
	                + "CLIENT_GENDER, EMAIL_ID, CONTACT_NO, REPORT_VERSION, CREATED_BY, EXAMINE_BY, "
	                + "GENERAL_RECOMMENDATIONS, CHRONOTYPE, DIET_RECOMMENDATIONS, SLEEP_RECOMMENDATIONS, "
	                + "LIFESTYLE_RECOMMENDATIONS, REPORT_PATH, CLINICAL_HISTORY, CREATION_DATE) "
	                + "VALUES (sleepsummary_seq.nextval, :beneficiaryId, :barcodeId, :ehrId, :clientName, :clientAge, "
	                + ":clientGender, :emailId, :contactNo, :reportVersion, :createdBy, :examinedBy, "
	                + ":generalRecommendations, :chronotype, :dietRecommendations, :sleepRecommendations, "
	                + ":lifestyleRecommendations, :reportPath, :clinicalHistory, SYSDATE)";

	        Query query = session.createSQLQuery(sql);
	        System.out.println("query="+query);

	        // Prepare PDF path
	        String safeName = geneticsSkinAndSleepSummaryPojo.getClientName()
	            .replaceAll("[^a-zA-Z0-9]", "_");
	        String pdfPath = "D://"
	            + geneticsSkinAndSleepSummaryPojo.getClientBarcodeNo() + "_"
	            + safeName + "_SleepSummary.Pdf";

	        // Set parameters
	        query.setParameter("beneficiaryId", beneficiaryId);
	        query.setParameter("barcodeId", Objects.toString(geneticsSkinAndSleepSummaryPojo.getClientBarcodeNo(), ""));
	        query.setParameter("ehrId", Objects.toString(geneticsSkinAndSleepSummaryPojo.getClientEhrId(), ""));
	        query.setParameter("clientName", Objects.toString(geneticsSkinAndSleepSummaryPojo.getClientName(), ""));
	        query.setParameter("clientAge", geneticsSkinAndSleepSummaryPojo.getClientAge() != null
	                ? Integer.valueOf(geneticsSkinAndSleepSummaryPojo.getClientAge()) : 0);
	        query.setParameter("clientGender", Objects.toString(geneticsSkinAndSleepSummaryPojo.getClientGender(), ""));
	        query.setParameter("emailId", Objects.toString(geneticsSkinAndSleepSummaryPojo.getClientEmailId(), ""));
	        query.setParameter("contactNo", Objects.toString(geneticsSkinAndSleepSummaryPojo.getClientContactNo(), ""));
	        query.setParameter("reportVersion", reportVersion);
	        query.setParameter("createdBy", createdBy);
	        query.setParameter("examinedBy", examinedBy);
	        query.setParameter("generalRecommendations", generalrecommendations);
	        query.setParameter("chronotype", chronotype);
	        query.setParameter("dietRecommendations", dietrecommendations);
	        query.setParameter("sleepRecommendations", sleeprecommendations);
	        query.setParameter("lifestyleRecommendations", lifestylerecommendations);
	        query.setParameter("reportPath", pdfPath);
	        query.setParameter("clinicalHistory", clinicalHistory);

	        query.executeUpdate();
	        tx.commit();

	        // Set output fields in POJO
	        geneticsSkinAndSleepSummaryPojo.setClientReportPath(pdfPath);
	        geneticsSkinAndSleepSummaryPojo.setClientReportType(reportVersion);
	        geneticsSkinAndSleepSummaryPojo.setChronotype(chronotype);
	        geneticsSkinAndSleepSummaryPojo.setDietRecommendations(dietrecommendations);
	        geneticsSkinAndSleepSummaryPojo.setSleepRecommendtions(sleeprecommendations);
	        geneticsSkinAndSleepSummaryPojo.setLifeStyleRecommendations(lifestylerecommendations);
	        geneticsSkinAndSleepSummaryPojo.setGeneralRecommendtions(generalrecommendations);
	        geneticsSkinAndSleepSummaryPojo.setClinicalHistory(clinicalHistory);

	    } catch (Exception e) {
	        if (tx != null) tx.rollback();
	        e.printStackTrace();
	    } finally {
	        if (session != null) {
	            session.flush();
	            session.close();
	        }
	    }

	    System.out.println("geneticsSkinAndSleepSummaryPojo="+geneticsSkinAndSleepSummaryPojo);
	    return geneticsSkinAndSleepSummaryPojo;
	}

	@Override
	public String checkSkinSummaryReportExistence(String beneficiary_id, String version_type) {
		Session session = sessionFactory.openSession();
		Query query = null;

		query = session
				.createSQLQuery("select count(BENEFICIARY_ID) from IHP_DNAWISE_SKIN_SUMMARY_DATA where BENEFICIARY_ID='"
						+ beneficiary_id + "' AND REPORT_VERSION='" + version_type + "'");

		List<Integer> totalCount = query.list();
		session.close();
		if (Integer.parseInt("" + totalCount.get(0)) == 1) {
			return "True";
		} else {
			return "False";
		}

	}

	@Override
	public List<String> getSkinAdditionalRemark() {
		Session session = null;
	    Transaction tx = null;
	    List<String> skin_additionalRemark = new ArrayList<>();

	    try {
	        session = sessionFactory.openSession();
	        tx = session.beginTransaction();

	        Query query = session.createSQLQuery("SELECT ADDITIONAL_REMARKS FROM SKIN_SUMMARY_STATIC_DETAILS");

	        @SuppressWarnings("unchecked")
	        List<Object> results = query.list(); 

	        for (Object obj : results) {
	            if (obj != null) {
	            	skin_additionalRemark.add(obj.toString());
	            }
	        }

	        tx.commit();
	    } catch (Exception e) {
	        if (tx != null) tx.rollback();
	        e.printStackTrace();
	    } finally {
	        if (session != null) session.close();
	    }

	    return skin_additionalRemark;
	}

	@Override
	public List<String> getGeneralSkincare() {
		Session session = null;
	    Transaction tx = null;
	    List<String> skin_GeneralSkincare = new ArrayList<>();

	    try {
	        session = sessionFactory.openSession();
	        tx = session.beginTransaction();

	        Query query = session.createSQLQuery("SELECT GENERAL_SKIN_CARE FROM SKIN_SUMMARY_STATIC_DETAILS");

	        @SuppressWarnings("unchecked")
	        List<Object> results = query.list(); 

	        for (Object obj : results) {
	            if (obj != null) {
	            	skin_GeneralSkincare.add(obj.toString());
	            }
	        }

	        tx.commit();
	    } catch (Exception e) {
	        if (tx != null) tx.rollback();
	        e.printStackTrace();
	    } finally {
	        if (session != null) session.close();
	    }

	    return skin_GeneralSkincare;
	}

	@Override
	public List<String> getIntegratedActionPlanforRiskConditions() {
		Session session = null;
	    Transaction tx = null;
	    List<String> skin_IntegratedActionPlan = new ArrayList<>();

	    try {
	        session = sessionFactory.openSession();
	        tx = session.beginTransaction();

	        Query query = session.createSQLQuery("SELECT INTEGRATED_ACTION_PLAN FROM SKIN_SUMMARY_STATIC_DETAILS");

	        @SuppressWarnings("unchecked")
	        List<Object> results = query.list(); 

	        for (Object obj : results) {
	            if (obj != null) {
	            	skin_IntegratedActionPlan.add(obj.toString());
	            }
	        }

	        tx.commit();
	    } catch (Exception e) {
	        if (tx != null) tx.rollback();
	        e.printStackTrace();
	    } finally {
	        if (session != null) session.close();
	    }

	    return skin_IntegratedActionPlan;
	}

	@Override
	public List<String> getSkinConditions(String beneficiary_id, String version_type) {
	    List<String> skinConditions = new ArrayList<>();
	    Connection conn = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    try {
	        conn = DatabaseConnection.bioinfoDbCon();
	        String getConditionsQuery = "SELECT DISEASE FROM DNAWISE_SKIN_CLIENT_INFO WHERE RESULT = ? AND CATEGORY= ? AND BENEFICIARY_ID = ?";
	        ps = conn.prepareStatement(getConditionsQuery);
	        ps.setString(1, "High");
	        ps.setString(2, "Skin Nutrition");
	        ps.setString(3, beneficiary_id);

	        rs = ps.executeQuery();
	        while (rs.next()) {
	            skinConditions.add(rs.getString("DISEASE"));
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        try {
	            if (rs != null) rs.close();
	            if (ps != null) ps.close();
	            if (conn != null) conn.close();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    return skinConditions;
	}

	@Override
	public List<String> getSkinConsultation() {
		Session session = null;
	    Transaction tx = null;
	    List<String> skin_Consultations = new ArrayList<>();

	    try {
	        session = sessionFactory.openSession();
	        tx = session.beginTransaction();

	        Query query = session.createSQLQuery("SELECT CONSULTATIONS FROM SKIN_SUMMARY_STATIC_DETAILS");

	        @SuppressWarnings("unchecked")
	        List<Object> results = query.list(); 

	        for (Object obj : results) {
	            if (obj != null) {
	            	skin_Consultations.add(obj.toString());
	            }
	        }

	        tx.commit();
	    } catch (Exception e) {
	        if (tx != null) tx.rollback();
	        e.printStackTrace();
	    } finally {
	        if (session != null) session.close();
	    }

	    return skin_Consultations;
	}

	@Override
	public List<String> getSkinCareBased() {
		Session session = null;
	    Transaction tx = null;
	    List<String> skin_Skin_Based = new ArrayList<>();

	    try {
	        session = sessionFactory.openSession();
	        tx = session.beginTransaction();

	        Query query = session.createSQLQuery("SELECT SKIN_CARE_BASED FROM SKIN_SUMMARY_STATIC_DETAILS");

	        @SuppressWarnings("unchecked")
	        List<Object> results = query.list(); 

	        for (Object obj : results) {
	            if (obj != null) {
	            	skin_Skin_Based.add(obj.toString());
	            }
	        }

	        tx.commit();
	    } catch (Exception e) {
	        if (tx != null) tx.rollback();
	        e.printStackTrace();
	    } finally {
	        if (session != null) session.close();
	    }

	    return skin_Skin_Based;
	}

	@Override
	public List<String> getSkinRecommendations() {
		Session session = null;
	    Transaction tx = null;
	    List<String> skin_recommendations = new ArrayList<>();

	    try {
	        session = sessionFactory.openSession();
	        tx = session.beginTransaction();

	        Query query = session.createSQLQuery("SELECT SKIN_RECOMMENDATIONS FROM SKIN_SUMMARY_STATIC_DETAILS");

	        @SuppressWarnings("unchecked")
	        List<Object> results = query.list(); 

	        for (Object obj : results) {
	            if (obj != null) {
	            	skin_recommendations.add(obj.toString());
	            }
	        }

	        tx.commit();
	    } catch (Exception e) {
	        if (tx != null) tx.rollback();
	        e.printStackTrace();
	    } finally {
	        if (session != null) session.close();
	    }

	    return skin_recommendations;
	}

	@Override
	public void deleteSummaryFamilyHistoryData(String beneficiaryId) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = session.createSQLQuery(
				"DELETE FROM IHP_SLEEP_CUSTOMER_FAMILY_DATA WHERE BENEFICIARY_ID='" + beneficiaryId.toString() + "'");
		query.executeUpdate();
		session.flush();
		tx.commit();
		session.close();
		
	}

	@Override
	public List<String> getDietRecommendations() {
		Session session = null;
	    Transaction tx = null;
	    List<String> diet_recommendations = new ArrayList<>();

	    try {
	        session = sessionFactory.openSession();
	        tx = session.beginTransaction();

	        Query query = session.createSQLQuery("SELECT DIET_RECOMMENDATIONS FROM SKIN_SUMMARY_STATIC_DETAILS");

	        @SuppressWarnings("unchecked")
	        List<Object> results = query.list(); 

	        for (Object obj : results) {
	            if (obj != null) {
	            	diet_recommendations.add(obj.toString());
	            }
	        }

	        tx.commit();
	    } catch (Exception e) {
	        if (tx != null) tx.rollback();
	        e.printStackTrace();
	    } finally {
	        if (session != null) session.close();
	    }

	    return diet_recommendations;
	}


	@Override
	public GeneticsSkinAndSleepSummaryPojo skinFamilyHistorySave(
	        String beneficiaryId,
	        String familyHistory,
	        GeneticsSkinAndSleepSummaryPojo geneticsSkinAndSleepSummaryPojo) {

	   

	    Transaction tx = null;
	    List<SkinFamilyHistory> listOfSkinFamilyHistory = new ArrayList<>();

	    String sql = "INSERT INTO IHP_SKIN_CUSTOMER_FAMILY_DATA "
	               + "(RECORD_ID, BENEFICIARY_ID, RELATION, DISEASE, AGE_OF_ONSET, STATUS) "
	               + "VALUES (skin_family_seq.nextval, :beneficiaryId, :relation, :disease, :ageOfOnset, :status)";

	    Session session = null;

	    try {
	        JSONArray jsonArray = new JSONArray(familyHistory);

	        session = sessionFactory.openSession();
	        tx = session.beginTransaction();

	        for (int i = 0; i < jsonArray.length(); i++) {
	            JSONObject jsonObject = jsonArray.getJSONObject(i);

	            // MATCH KEYS EXACTLY FROM JSON (all lowercase)
	            String relation = jsonObject.optString("relation", "NA");
	            String disease = jsonObject.optString("disease", "NA");
	            String ageOfOnset = jsonObject.optString("age_of_onset", "NA");
	            String status = jsonObject.optString("status", "NA");

	            // Optionally skip rows with all fields empty
	            if ("NA".equals(relation) && "NA".equals(disease)) {
	                continue;
	            }

	            Query query = session.createSQLQuery(sql)
	                    .setParameter("beneficiaryId", beneficiaryId)
	                    .setParameter("relation", relation)
	                    .setParameter("disease", disease)
	                    .setParameter("ageOfOnset", ageOfOnset)
	                    .setParameter("status", status);

	            query.executeUpdate();

	            // Add to return list
	            SkinFamilyHistory skinFamilyHistory = new SkinFamilyHistory();
	            skinFamilyHistory.setRelation(relation);
	            skinFamilyHistory.setDisease(disease);
	            skinFamilyHistory.setAge_of_onset(ageOfOnset);
	            skinFamilyHistory.setStatus(status);

	            listOfSkinFamilyHistory.add(skinFamilyHistory);
	        }

	        tx.commit();

	    } catch (Exception e) {
	        if (tx != null) {
	            tx.rollback();
	        }
	        e.printStackTrace();
	    } finally {
	        if (session != null) {
	            session.flush();
	            session.close();
	        }
	    }

	    geneticsSkinAndSleepSummaryPojo.setClinicalSkinFamilyHistory(listOfSkinFamilyHistory);
	    return geneticsSkinAndSleepSummaryPojo;
	}

	@Override
	public void deleteSkinSummaryFamilyHistoryData(String beneficiaryId) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = session.createSQLQuery(
				"DELETE FROM IHP_SKIN_CUSTOMER_FAMILY_DATA WHERE BENEFICIARY_ID='" + beneficiaryId.toString() + "'");
		query.executeUpdate();
		session.flush();
		tx.commit();
		session.close();
		
	}

	@Override
	public String getProductByBrandName(String brandName) {
	    System.out.println("brandName = " + brandName);

	    String product = null;
	    Connection conn = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    try {
	        conn = DatabaseConnection.bioinfoDbCon();
	        String query = "SELECT PRODUCT_NAME FROM SKIN_PRODUCT_DETAILS WHERE BRAND_NAME = ?";
	        ps = conn.prepareStatement(query);
	        ps.setString(1, brandName);

	        rs = ps.executeQuery();
	        if (rs.next()) {
	            product = rs.getString("PRODUCT_NAME");  // Return the first product found
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        try {
	            if (rs != null) rs.close();
	            if (ps != null) ps.close();
	            if (conn != null) conn.close();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    System.out.println("product = " + product);
	    return product;
	}

	@Override
	public String getClinicalHistory(String beneficiaryId) {
	    Session session = null;
	    Transaction tx = null;
	    String clinicalHistory = null;

	    try {
	        session = sessionFactory.openSession();
	        tx = session.beginTransaction();

	        Query query = session.createSQLQuery(
	            "SELECT CLINICAL_HISTORY FROM IHP_DNAWISE_SKIN_SUMMARY_DATA WHERE BENEFICIARY_ID = :beneficiaryId"
	        );
	        query.setParameter("beneficiaryId", beneficiaryId);

	        Object result = query.uniqueResult();

	        if (result != null) {
	            clinicalHistory = result.toString();
	        }

	        tx.commit();
	    } catch (Exception e) {
	        if (tx != null) tx.rollback();
	        e.printStackTrace(); // Consider using proper logging
	    } finally {
	        if (session != null) session.close();
	    }

	    return clinicalHistory;
	}

	@Override
	public String getFamilyHistory(String beneficiaryId) {
	    Session session = null;
	    Transaction tx = null;
	    List<Object[]> familyHistory = new ArrayList<>();
	    List<Map<String, String>> familyList = new ArrayList<>();

	    try {
	        session = sessionFactory.openSession();
	        tx = session.beginTransaction();

	        Query query = session.createSQLQuery(
	            "SELECT RELATION, DISEASE, AGE_OF_ONSET, STATUS " +
	            "FROM IHP_SKIN_CUSTOMER_FAMILY_DATA " +
	            "WHERE BENEFICIARY_ID = :beneficiaryId"
	        );
	        query.setParameter("beneficiaryId", beneficiaryId);

	        familyHistory = query.list();
	        tx.commit();
	    } catch (Exception e) {
	        if (tx != null) tx.rollback();
	        e.printStackTrace();
	    } finally {
	        if (session != null) session.close();
	    }

	    // Build structured JSON
	    if (familyHistory != null && !familyHistory.isEmpty()) {
	        for (Object[] row : familyHistory) {
	            Map<String, String> familyObj = new HashMap<>();
	            familyObj.put("relation", row[0] != null ? row[0].toString() : "");
	            familyObj.put("disease", row[1] != null ? row[1].toString() : "");
	            familyObj.put("age_of_onset", row[2] != null ? row[2].toString() : "");
	            familyObj.put("status", row[3] != null ? row[3].toString() : "");
	            familyList.add(familyObj);
	        }
	    }

	    try {
	        ObjectMapper mapper = new ObjectMapper();
	        return mapper.writeValueAsString(familyList);
	    } catch (Exception e) {
	        e.printStackTrace();
	        return "[]"; // fallback
	    }
	}



}
