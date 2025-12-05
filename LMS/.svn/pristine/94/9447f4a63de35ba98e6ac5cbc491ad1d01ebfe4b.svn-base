package com.indus.source.dao;

import java.security.Principal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ConcurrentMap;

import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.apache.poi.util.SystemOutLogger;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.exception.ConstraintViolationException;
import org.hibernate.transform.Transformers;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.google.gson.JsonObject;
import com.indus.security.CRMUser;
import com.indus.source.form.GeneCounselingFamilyStaticDataPojo;
import com.indus.source.form.GeneCounselingSummaryReportDataPojo;
import com.indus.source.form.GeneReportDataPojo;
import com.indus.source.form.GeneSummaryReportPojo;
import com.indus.source.form.GeneSummaryReportSendStatus;
import com.indus.source.form.MEDNAwiseSumaryReportPojo;
import com.indus.source.form.MednawiseSummaryDescription;
import com.indus.source.form.PresentMedicationsDataObjects;
import com.indus.source.utils.PopupTracker;
import com.indus.user.dao.UserDao;
import com.indus.user.model.User;

@Repository
public class MednawiseDaoImpl implements MednawiseDao {

	@Autowired
	private SessionFactory sessionFactory;
	
	@Autowired
	private ApplicationContext applicationContext;
	
	@Autowired
	private UserDao userDao;

	@Override
	public List<MEDNAwiseSumaryReportPojo> getMednawiseSummaryReport(String benificiary_id) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql;
		query.append("SELECT "
				+ "IMR.BARCODE \"BARCODE\",IMR.NAME \"NAME\",IMR.BENEFICARY_ID \"BENEFICARY_ID\",IMR.EHR_ID \"EHR_ID\",IMR.CONTACT_NO \"CONTACT_NO\",IMR.EMAIL_ID \"EMAIL_ID\",IMR.DATE_OF_ACCEPT_REJECT \"DATE_OF_ACCEPT_REJECT\",IMR.COMMENTS \"COMMENTS\",IMR.REPORT_ACCEPT_REJECT \"REPORT_ACCEPT_REJECT\",IMR.UPDATED_BY \"UPDATED_BY\",IMR.SMS_STATUS \"SMS_STATUS\",IMR.EMAIL_STATUS \"EMAIL_STATUS\",MEMBER_ID \"MEMBER_ID\""
				+ "FROM IHP_MEDNAWISE_REPORT IMR  where ");

		// query.append(MAD.DATA_INSERT_DATE >= '" + startdate + "' AND
		// MAD.DATA_INSERT_DATE < '" + enddate + "' ");
		query.append("BENEFICARY_ID='" + benificiary_id + "'");
		sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
				.addScalar("NAME", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
				.addScalar("EHR_ID", Hibernate.STRING).addScalar("CONTACT_NO", Hibernate.STRING)
				.addScalar("EMAIL_ID", Hibernate.STRING).addScalar("DATE_OF_ACCEPT_REJECT", Hibernate.STRING)
				.addScalar("COMMENTS", Hibernate.STRING).addScalar("REPORT_ACCEPT_REJECT", Hibernate.STRING)
				.addScalar("UPDATED_BY", Hibernate.STRING).addScalar("SMS_STATUS", Hibernate.STRING)
				.addScalar("EMAIL_STATUS", Hibernate.STRING).addScalar("MEMBER_ID",Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(MEDNAwiseSumaryReportPojo.class));

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<MEDNAwiseSumaryReportPojo> medData = sql.list();
		session.close();

		System.out.println(query);
		System.out.println(sql);
		System.out.println(medData);
		return medData;
	}

	@Override
	public List<MEDNAwiseSumaryReportPojo> getMedSummaryReport(String beneficary_id) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		String Dept = user.getDepartment();

		query.append("SELECT "
				+ "DISTINCT (IMR.BARCODE) \"BARCODE_ID\",IMR.NAME \"BENEFICIARY_NAME\",IMR.BENEFICARY_ID \"BENEFICIARY_ID\",IMR.EHR_ID \"EHR_ID\",IMR.CONTACT_NO \"CONTACT_NO\",IMR.EMAIL_ID \"EMAIL_ID\""
				+ "FROM IHP_MEDNAWISE_REPORT IMR  where ");

		query.append("IMR.BENEFICARY_ID='" + beneficary_id + "'");
		Query sql = session.createSQLQuery(query.toString()).addScalar("BARCODE_ID", Hibernate.STRING)
				.addScalar("BENEFICIARY_NAME", Hibernate.STRING).addScalar("BENEFICIARY_ID", Hibernate.STRING)
				.addScalar("EHR_ID", Hibernate.STRING).addScalar("CONTACT_NO", Hibernate.STRING)
				.addScalar("EMAIL_ID", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(MEDNAwiseSumaryReportPojo.class));

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<MEDNAwiseSumaryReportPojo> medsummaryData = sql.list();
		session.close();
		return medsummaryData;
	}

	@Override
	public boolean insertmednawisesummary(String beneficary_id, String present_medical_surgical_history,
			String genetic_counseling_notes) {
		Session session = sessionFactory.openSession();
		try {
			CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String username = user.getUsername();
			MednawiseSummaryDescription SummaryReport = new MednawiseSummaryDescription();
			SummaryReport.setBeneficary_id(beneficary_id.toString());
			SummaryReport.setPresent_medical_surgical_history(present_medical_surgical_history);
			SummaryReport.setGenetic_counseling_notes(genetic_counseling_notes);
			SummaryReport.setCreated_by(username);
			SummaryReport.setCreation_date(new Date());

			session.save(SummaryReport);
			session.flush();
			boolean member_id=updateMembarId(beneficary_id);
		} catch (Exception e) {
			System.out.println("exceptioin occured");
			e.printStackTrace();
		}

		session.close();

		return true;

	}

	@Override
	public boolean UpdateMedSummarydata(String beneficiary_id, String present_medical_surgical_history,String genetic_counseling_notes) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		Session session = sessionFactory.openSession();
		String hql = "UPDATE IHP_MED_COUNS_SUMMARY_DATA set SUMMARY_REPORT_SEND_STATUS='Approved',REPORT_APPROVEDREJECT_REASON='Okay good!!!',MEDICAL_SURGICAL_HISTORY ='"
				+ present_medical_surgical_history + "', GENETIC_COUNSELING_NOTES ='" + genetic_counseling_notes
				+ "', UPDATED_BY ='" + username
				+ "', MODIFIED_DATE =SYSDATE WHERE BENEFICARY_ID ='" + beneficiary_id.toString() + "'";
		Query query = session.createSQLQuery(hql);
		int result = query.executeUpdate();
		session.close();
		return true;
		
	}

	@Override
	public String getGender(String beneficiary_id) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = null;

		query = session.createSQLQuery(
				"select Distinct(SEX) from MEDNAWISE_ALL_DATA where BENEFICIARY_ID='" + beneficiary_id + "'");

		String result = (String) query.uniqueResult();
		session.flush();
		tx.commit();
		session.close();
		System.out.println(result);
		return result;

	}

	@Override
	public String checkMEDSummaryReportExistence(String beneficiary_id) {
		Session session = sessionFactory.openSession();
		Query query = null;

		query = session
				.createSQLQuery("select count(BENEFICARY_ID) from IHP_MED_COUNS_SUMMARY_DATA where BENEFICARY_ID='"
						+ beneficiary_id + "'");
		List<Integer> totalCount = query.list();
		session.close();
		if (Integer.parseInt("" + totalCount.get(0)) == 1) {
			return "True";
		} else {
			return "False";
		}
	}

	@Override
	public boolean updatPhysicianStatus(String beneficary_id, String status) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		Session session = sessionFactory.openSession();
		String hql = "UPDATE IHP_MED_COUNS_SUMMARY_DATA SET SEND_TO_PHYSICIAN_STATUS ='" + status + "',UPDATED_BY='"
				+ username + "',DATE_OF_SEND_TO_PHYSICIAN=systimestamp WHERE BENEFICARY_ID ='" + beneficary_id + "' ";

		Query query = session.createSQLQuery(hql);
		int result = query.executeUpdate();
		session.close();
		return true;

	}

	@Override
	public boolean updatSummaryReportStatus(String beneficary_id, String status, String comment, String path) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		Session session = sessionFactory.openSession();
		String hql = "UPDATE IHP_GENE_COUNS_SUMMARY_DATA set SUMMARY_REPORT_SEND_STATUS ='" + status
				+ "', REPORT_APPROVEDREJECT_REASON ='" + comment + "',REPORT_SENDBY='" + username
				+ "',DATE_OF_FILE_SEND_STATUS=systimestamp,DATE_OF_APPROVEDREJECT_REASON=systimestamp,REPORT_PATH='"
				+ path + "' WHERE BENEFICARY_ID ='" + beneficary_id + "'";

		Query query = session.createSQLQuery(hql);
		int result = query.executeUpdate();
		session.close();
		return true;
	}

	@Override
	public boolean updatPhysicianComment(String beneficary_id, String phy_status, String phy_comment) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		Session session = sessionFactory.openSession();
		String hql = "UPDATE MEDNAWISE_SUMMARY set PHYSICIAN_STATUS ='" + phy_status + "',PHYSICIAN_COMMENT ='"
				+ phy_comment + "', EXAMINE_BY='" + username
				+ "',PHYSICIAN_COMMENT_DATE=systimestamp WHERE BENEFICARY_ID ='" + beneficary_id + "'";

		Query query = session.createSQLQuery(hql);
		int result = query.executeUpdate();
		session.close();
		return true;
	}

	public String GetMedSummaryAutoData(String beneficary_id) {

		return null;
	}

	public String checkGenderForStaticData(String beneficary_id) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = null;

		query = session.createSQLQuery(
				"select Distinct(SEX) from MEDNAWISE_ALL_DATA where BENEFICIARY_ID='" + beneficary_id + "'");
		String result = (String) query.uniqueResult();
		session.flush();
		tx.commit();
		session.close();
		System.out.println(result);
		return result;

	}

	public boolean AddPresentMedications(String beneficary_id, String present_medications) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		
		PresentMedicationsDataObjects presentMedications = new PresentMedicationsDataObjects();
		try {
			JSONArray jsonArray = new JSONArray(present_medications);
			int count = jsonArray.length();
			for (int i = 0; i < count; i++) {
				Session session = sessionFactory.openSession();
				JSONObject jsonObject = jsonArray.getJSONObject(i);
				if (jsonObject.length() == 0)
			    {
					presentMedications.setTrade_name("No Trade Data".toUpperCase());
					presentMedications.setGeneric_name("No Generic Data".toUpperCase());
				}else {
					
					presentMedications.setTrade_name(jsonObject.getString("trade_name").toUpperCase());
					presentMedications.setGeneric_name(jsonObject.getString("generic_name").toUpperCase());
					
				}
				presentMedications.setBeneficary_id(beneficary_id);
				presentMedications.setCreated_by(username);
				presentMedications.setCreation_date(new Date());
				session.save(presentMedications);
				try {
					session.flush();
				} catch (ConstraintViolationException e) {
					return false;
				} finally {
					session.close();
				}
			}
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return true;
	}

	public String checkMedPhysicianSendStatus(String beneficary_id) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = null;

		query = session.createSQLQuery(
				"select SEND_TO_PHYSICIAN_STATUS from IHP_MED_COUNS_SUMMARY_DATA where BENEFICARY_ID='" + beneficary_id + "'");
		String result = (String) query.uniqueResult();
		session.flush();
		tx.commit();
		session.close();
		return result;
	}

	public String deletePresentMedications(String beneficary_id, String trade_name, String generic_name) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = null;
		query = session.createSQLQuery(
				"DELETE from IHP_MED_PRESENT_MEDICATIONS where BENEFICARY_ID='" + beneficary_id + "' AND TRADE_NAME = '"+trade_name.toUpperCase()+"' AND GENERIC_NAME = '"+generic_name.toUpperCase()+"'");
		String result = (String) query.uniqueResult();
		session.flush();
		tx.commit();
		session.close();
		return result;
	}

	public List<MEDNAwiseSumaryReportPojo> getMedSummaryReportData(String beneficary_id) {
		
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		String Dept = user.getDepartment();
		query.append("select distinct(MED.BARCODE_ID) \"BARCODE_ID\",MED.BENEFICIARY_ID \"BENEFICIARY_ID\",MED.EHR_ID \"EHR_ID\",MED.VISIT_ID \"VISIT_ID\",MED.BENEFICIARY_NAME \"BENEFICIARY_NAME\",MED.AGE \"AGE\",MED.SEX \"SEX\", to_char(IMCSD.MEDICAL_SURGICAL_HISTORY ) \"MEDICAL_SURGICAL_HISTORY\",to_char(IMCSD.GENETIC_COUNSELING_NOTES) \"GENETIC_COUNSELING_NOTES\",IMCSD.CREATED_BY\"CREATED_BY\" , IMCSD.EXAMINE_BY\"EXAMINE_BY\",MED.MEMBER_ID \"MEMBER_ID\",IMCSD.REPORT_PATH\"REPORT_PATH\" from MEDNAWISE_ALL_DATA MED  inner join IHP_MED_COUNS_SUMMARY_DATA IMCSD on MED.BENEFICIARY_ID= IMCSD.BENEFICARY_ID where ");		
		if (!((username.equalsIgnoreCase("admin"))
				|| (Dept.equalsIgnoreCase("GENETICS_PHYSICIAN") || (Dept.equalsIgnoreCase("GENETICS"))))) {
			query.append("IMCSD.CREATED_BY='" + username + "' and ");
		}
		query.append("MED.BENEFICIARY_ID='" + beneficary_id + "'");
		
		Query sql = session.createSQLQuery(query.toString()).addScalar("BARCODE_ID", Hibernate.STRING)
				.addScalar("BENEFICIARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
				.addScalar("VISIT_ID", Hibernate.STRING).addScalar("BENEFICIARY_NAME", Hibernate.STRING)
				.addScalar("AGE", Hibernate.INTEGER).addScalar("SEX", Hibernate.STRING)
				.addScalar("MEDICAL_SURGICAL_HISTORY", Hibernate.STRING).addScalar("GENETIC_COUNSELING_NOTES", Hibernate.STRING)
				.addScalar("CREATED_BY", Hibernate.STRING)
				.addScalar("EXAMINE_BY", Hibernate.STRING).addScalar("MEMBER_ID", Hibernate.STRING)
				.addScalar("REPORT_PATH", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(MEDNAwiseSumaryReportPojo.class));

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<MEDNAwiseSumaryReportPojo> AllSummaryData = (List<MEDNAwiseSumaryReportPojo>) sql.list();
		session.close();
		return AllSummaryData;
	}

	public List<MEDNAwiseSumaryReportPojo> getPresentMedications(String beneficary_id) {
		
		List<MEDNAwiseSumaryReportPojo> present_medication = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		query.append(
				"SELECT BENEFICARY_ID as BENEFICIARY_ID,TRADE_NAME as TRADE_NAME ,GENERIC_NAME as GENERIC_NAME FROM IHP_MED_PRESENT_MEDICATIONS WHERE BENEFICARY_ID='"
						+ beneficary_id + "'");
		Query sql = session.createSQLQuery(query.toString()).addScalar("BENEFICIARY_ID", Hibernate.STRING)
				.addScalar("TRADE_NAME", Hibernate.STRING).addScalar("GENERIC_NAME", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(MEDNAwiseSumaryReportPojo.class));
		present_medication = (List<MEDNAwiseSumaryReportPojo>) sql.list();
		session.close();
		return present_medication;
	}

	public boolean updatePresentMedications(String beneficary_id, String present_medications) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		PresentMedicationsDataObjects presentMedications = new PresentMedicationsDataObjects();
		Session session = sessionFactory.openSession();// iterate through jsonArray
		Transaction tx = session.beginTransaction();
		Query query = session.createSQLQuery("DELETE FROM IHP_MED_PRESENT_MEDICATIONS WHERE BENEFICARY_ID='"
				+ beneficary_id.toString() + "'");
		int result = query.executeUpdate();
		session.flush();
		tx.commit();
		session.close();
		if (result > 0) {
			return true;
		} else {
			return false;
		}
	}

	public List<MEDNAwiseSumaryReportPojo> getAllmEDSummaryReportSmsEmailData(String startdate, String enddate,
			String reportStatus) {
		
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
			query.append(
					"SELECT distinct(GHRD.BARCODE_ID) \"BARCODE_ID\",GHRD.BENEFICIARY_ID \"BENEFICIARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.BENEFICIARY_NAME \"BENEFICIARY_NAME\",GHRD.AGE \"AGE\",GHRD.SEX \"SEX\",IGCSD.REPORT_APPROVEDREJECT_REASON \"REPORT_APPROVEDREJECT_REASON\",IGCSD.RECORD_ID \"RECORD_ID\",IGCSD.SUMMARY_REPORT_SEND_STATUS \"SUMMARY_REPORT_SEND_STATUS\",GHRD.CONTACT_NO \"CONTACT_NO\",GHRD.EMAIL_ID \"EMAIL_ID\",IGCSD.SMS_STATUS \"SMS_STATUS\",IGCSD.EMAIL_STATUS \"EMAIL_STATUS\",IGCSD.DATE_OF_APPROVEDREJECT_REASON \"DATE_OF_APPROVEDREJECT_REASON\",IGCSD.CREATION_DATE \"CREATION_DATE\""
							+ "FROM IHP_MED_COUNS_SUMMARY_DATA  IGCSD left join   ( select distinct(BENEFICIARY_ID),BENEFICIARY_NAME,BARCODE_ID,EHR_ID,VISIT_ID,AGE,SEX,CONTACT_NO,EMAIL_ID from MEDNAWISE_ALL_DATA ) GHRD on GHRD.BENEFICIARY_ID= IGCSD.BENEFICARY_ID  WHERE IGCSD.PHYSICIAN_STATUS is not null AND ");
			query.append("IGCSD.DATE_OF_APPROVEDREJECT_REASON BETWEEN to_date('" + startdate
					+ " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
					+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");

			Query sql = session.createSQLQuery(query.toString()).addScalar("BARCODE_ID", Hibernate.STRING)
					.addScalar("BENEFICIARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
					.addScalar("VISIT_ID", Hibernate.STRING).addScalar("BENEFICIARY_NAME", Hibernate.STRING)
					.addScalar("AGE", Hibernate.INTEGER).addScalar("SEX", Hibernate.STRING)
					.addScalar("REPORT_APPROVEDREJECT_REASON", Hibernate.STRING).addScalar("RECORD_ID", Hibernate.STRING)
					.addScalar("SUMMARY_REPORT_SEND_STATUS", Hibernate.STRING)
					.addScalar("CONTACT_NO", Hibernate.STRING).addScalar("EMAIL_ID", Hibernate.STRING)
					.addScalar("SMS_STATUS", Hibernate.STRING).addScalar("EMAIL_STATUS", Hibernate.STRING)
					.addScalar("DATE_OF_APPROVEDREJECT_REASON", Hibernate.DATE).addScalar("CREATION_DATE", Hibernate.DATE)
					.setResultTransformer(Transformers.aliasToBean(MEDNAwiseSumaryReportPojo.class));
			sql.setFetchSize(50);
			@SuppressWarnings("unchecked")
			List<MEDNAwiseSumaryReportPojo> AllGeneticsData = (List<MEDNAwiseSumaryReportPojo>) sql.list();
			session.close();
			return AllGeneticsData;
		
	}

	public List<MEDNAwiseSumaryReportPojo> getListOfMedReportData(String barcode) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql;
		query.append(
				"SELECT distinct(GHRD.BARCODE_ID) \"BARCODE_ID\",GHRD.BENEFICIARY_ID \"BENEFICIARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.BENEFICIARY_NAME \"BENEFICIARY_NAME\",GHRD.AGE \"AGE\",GHRD.SEX \"SEX\",IGCSD.REPORT_APPROVEDREJECT_REASON \"REPORT_APPROVEDREJECT_REASON\",IGCSD.RECORD_ID \"RECORD_ID\",IGCSD.SUMMARY_REPORT_SEND_STATUS \"SUMMARY_REPORT_SEND_STATUS\",GHRD.CONTACT_NO \"CONTACT_NO\",GHRD.EMAIL_ID \"EMAIL_ID\",IGCSD.SMS_STATUS \"SMS_STATUS\",IGCSD.EMAIL_STATUS \"EMAIL_STATUS\",IGCSD.DATE_OF_APPROVEDREJECT_REASON \"DATE_OF_APPROVEDREJECT_REASON\",IGCSD.CREATION_DATE \"CREATION_DATE\""
						+ "FROM IHP_MED_COUNS_SUMMARY_DATA  IGCSD left join   ( select distinct(BENEFICIARY_ID),BENEFICIARY_NAME,BARCODE_ID,EHR_ID,VISIT_ID,AGE,SEX,CONTACT_NO,EMAIL_ID from MEDNAWISE_ALL_DATA ) GHRD on GHRD.BENEFICIARY_ID= IGCSD.BENEFICARY_ID  WHERE ");
		query.append("GHRD.BARCODE_ID = '" + barcode + "'");

		 sql = session.createSQLQuery(query.toString()).addScalar("BARCODE_ID", Hibernate.STRING)
				.addScalar("BENEFICIARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
				.addScalar("VISIT_ID", Hibernate.STRING).addScalar("BENEFICIARY_NAME", Hibernate.STRING)
				.addScalar("AGE", Hibernate.INTEGER).addScalar("SEX", Hibernate.STRING)
				.addScalar("REPORT_APPROVEDREJECT_REASON", Hibernate.STRING).addScalar("RECORD_ID", Hibernate.STRING)
				.addScalar("SUMMARY_REPORT_SEND_STATUS", Hibernate.STRING)
				.addScalar("CONTACT_NO", Hibernate.STRING).addScalar("EMAIL_ID", Hibernate.STRING)
				.addScalar("SMS_STATUS", Hibernate.STRING).addScalar("EMAIL_STATUS", Hibernate.STRING)
				.addScalar("DATE_OF_APPROVEDREJECT_REASON", Hibernate.DATE).addScalar("CREATION_DATE", Hibernate.DATE)
				.setResultTransformer(Transformers.aliasToBean(MEDNAwiseSumaryReportPojo.class));
		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<MEDNAwiseSumaryReportPojo> AllGeneticsMedData = (List<MEDNAwiseSumaryReportPojo>) sql.list();
		session.close();
		return AllGeneticsMedData;
	}

	public List<MEDNAwiseSumaryReportPojo> getAllMednawiseSummaryReport(String startdate, String enddate,
			String reportStatus, String version_type) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		String Dept = user.getDepartment();
		query.append(
				"SELECT IGHPR.NAME \"BENEFICIARY_NAME\",IGHPR.BARCODE \"BARCODE_ID\",IGCSD.BENEFICARY_ID \"BENEFICIARY_ID\",IGCSD.MEMBER_ID \"MEMBER_ID\",IGCSD.PHYSICIAN_COMMENT \"PHYSICIAN_COMMENT\",IGCSD.PHYSICIAN_COMMENT_DATE \"PHYSICIAN_COMMENT_DATE\",IGCSD.DATE_OF_FILE_SEND_STATUS \"DATE_OF_FILE_SEND_STATUS\",IGCSD.SUMMARY_REPORT_SEND_STATUS \"SUMMARY_REPORT_SEND_STATUS\",IGCSD.REPORT_APPROVEDREJECT_REASON \"REPORT_APPROVEDREJECT_REASON\",IGCSD.DATE_OF_APPROVEDREJECT_REASON \"DATE_OF_APPROVEDREJECT_REASON\",IGCSD.PHYSICIAN_STATUS \"PHYSICIAN_STATUS\",IGCSD.SEND_TO_PHYSICIAN_STATUS\"SEND_TO_PHYSICIAN_STATUS\",IGCSD.DATE_OF_SEND_TO_PHYSICIAN\"DATE_OF_SEND_TO_PHYSICIAN\",IGCSD.CREATED_BY\"CREATED_BY\",IGCSD.EXAMINE_BY\"EXAMINE_BY\",IGCSD.RECORD_ID\"RECORD_ID\",IGCSD.REPORT_PATH\"REPORT_PATH\",IGHPR.REPORT_LOC\"MEDREPORT_PATH\""
						+ "  FROM IHP_MED_COUNS_SUMMARY_DATA  IGCSD INNER join  (select distinct(BENEFICARY_ID),name,BARCODE,REPORT_LOC FROM  IHP_MEDNAWISE_REPORT ) IGHPR on IGHPR.BENEFICARY_ID= IGCSD.BENEFICARY_ID  WHERE IGCSD.SEND_TO_PHYSICIAN_STATUS='Sent' AND ");
		if (!reportStatus.equalsIgnoreCase("All")) {
			if (reportStatus.equalsIgnoreCase("Pending")) {
				query.append("IGCSD.PHYSICIAN_STATUS is null and ");
			} else {
				query.append("IGCSD.PHYSICIAN_STATUS is not null and ");
			}
		}
		if (!((username.equalsIgnoreCase("admin")) || (Dept.equalsIgnoreCase("GENETICS_PHYSICIAN")))) {
			query.append("IGCSD.CREATED_BY='" + username + "' AND ");
		}
		query.append("IGCSD.CREATION_DATE BETWEEN to_date('" + startdate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') "
				+ "AND to_date('" + enddate
				+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS') order by DATE_OF_APPROVEDREJECT_REASON DESC");
		Query sql = session.createSQLQuery(query.toString()).addScalar("BENEFICIARY_NAME", Hibernate.STRING)
				.addScalar("BARCODE_ID", Hibernate.STRING).addScalar("BENEFICIARY_ID", Hibernate.STRING).addScalar("MEMBER_ID", Hibernate.STRING)
				.addScalar("PHYSICIAN_COMMENT", Hibernate.STRING).addScalar("PHYSICIAN_COMMENT_DATE", Hibernate.DATE)
				.addScalar("DATE_OF_FILE_SEND_STATUS", Hibernate.DATE)
				.addScalar("SUMMARY_REPORT_SEND_STATUS", Hibernate.STRING)
				.addScalar("REPORT_APPROVEDREJECT_REASON", Hibernate.STRING)
				.addScalar("DATE_OF_APPROVEDREJECT_REASON", Hibernate.DATE).addScalar("PHYSICIAN_STATUS", Hibernate.STRING)
				.addScalar("SEND_TO_PHYSICIAN_STATUS", Hibernate.STRING)
				.addScalar("DATE_OF_SEND_TO_PHYSICIAN", Hibernate.DATE).addScalar("CREATED_BY", Hibernate.STRING)
				.addScalar("EXAMINE_BY", Hibernate.STRING).addScalar("RECORD_ID", Hibernate.STRING)
				.addScalar("REPORT_PATH", Hibernate.STRING).addScalar("MEDREPORT_PATH", Hibernate.STRING)

				.setResultTransformer(Transformers.aliasToBean(MEDNAwiseSumaryReportPojo.class));

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<MEDNAwiseSumaryReportPojo> AllMedSumData = (List<MEDNAwiseSumaryReportPojo>) sql.list();
		session.close();
		return AllMedSumData;
		
	}

	public List<MEDNAwiseSumaryReportPojo> getMedSummaryReportStatus(String beneficary_id) {
		List<MEDNAwiseSumaryReportPojo> listData = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		query.append(
				"select PHYSICIAN_STATUS as PHYSICIAN_COMMENT,SUMMARY_REPORT_SEND_STATUS as SUMMARY_REPORT_SEND_STATUS from IHP_MED_COUNS_SUMMARY_DATA where BENEFICARY_ID='"
						+ beneficary_id + "'");
		Query sql = session.createSQLQuery(query.toString()).addScalar("PHYSICIAN_COMMENT", Hibernate.STRING)
				.addScalar("SUMMARY_REPORT_SEND_STATUS", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(MEDNAwiseSumaryReportPojo.class));
		listData = (List<MEDNAwiseSumaryReportPojo>) sql.list();
		session.close();
		return listData;
	}

	public String getRecordIdOnBeneficaryId(String beneficary_id) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = session.createSQLQuery("select RECORD_ID from IHP_MED_COUNS_SUMMARY_DATA where BENEFICARY_ID='"
				+ beneficary_id + "'");
		String result = query.uniqueResult().toString();
		session.flush();
		tx.commit();
		session.close();
		return result;
	}

	public String checkIfNotOpenMedSummary(Integer recordId, String purpose, Principal principal) {
		
		PopupTracker tracker=(PopupTracker)applicationContext.getBean("popuptracker");
		 JsonObject jo = new JsonObject();
		    
		 String currentUser = "";
		 if( principal != null )
		    {
		       currentUser = principal.getName();
	          if( currentUser == null || currentUser.trim().isEmpty() )
	          {
	      	    jo.addProperty("returnValue", false);
	      	    jo.addProperty("userName", "invaliduser");
	      	    return jo.toString(); 
	          }
	          if( purpose != null && purpose.equals("add"))
		       {
			       if(recordId == null)
			       {
				       jo.addProperty("returnValue", true);
			          return jo.toString();
			       } 
			       else
			       {  
			    	   if( getMedSummaryProcessedRecordById(recordId)=="True" )
			      	 {
					       jo.addProperty("returnValue", true);
				          return jo.toString();
			      	 }
			       }
			       ConcurrentMap<Integer, String> trackedLeads = tracker.getTrackedLeads();
			   	    String processingUser = trackedLeads.get(recordId); 
			   	 if( processingUser == null )
			       {
			   		 trackedLeads.put( recordId, currentUser);
	  			       jo.addProperty("returnValue", true);
			       }
			       else
			       {
			   	     jo.addProperty("returnValue", false);
			   	  User user = userDao.findByUserName(processingUser);
			   	     if( user != null )
			   	     {
			   	   	  String firstname = user.getEmp_firstname();	 
			   	   	  if( firstname != null && !firstname.isEmpty())
			   	   	  {
			   	   		  processingUser = firstname;
			   	   	  }
			   	     }
			   	     jo.addProperty("userName", processingUser);
			        }
			        return jo.toString();
			     }   	
		        else
		        {
		   	      if( recordId != null )
		   	      {
		               ConcurrentMap<Integer, String> trackedLeads = tracker.getTrackedLeads();
		               trackedLeads.remove(recordId);
		               jo.addProperty("returnValue", true);
		   	      }
		   	      else
		   	      {
		   	      	jo.addProperty("returnValue", false);
		   	      }
	               return jo.toString();
		         }
		      }
		      else
		      {
	     	       jo.addProperty("returnValue", false);
	   	       jo.addProperty("userName", "invaliduser");
	   	       return jo.toString(); 
		      }
		
	}

	public String GetReportPathOfMedSummary(String beneficary_id) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = session.createSQLQuery(
				"select REPORT_PATH as report_path from IHP_MED_COUNS_SUMMARY_DATA where BENEFICARY_ID='"
						+ beneficary_id + "'");
		String result = query.uniqueResult().toString();
		session.flush();
		tx.commit();
		session.close();
		return result;
	}
	
	public String getMedSummaryProcessedRecordById(Integer recordId) {
		Session session = sessionFactory.openSession();
		Query query = session.createSQLQuery("select PHYSICIAN_STATUS from IHP_MED_COUNS_SUMMARY_DATA where RECORD_ID='"+recordId+"'");
		 String result = (String) query.uniqueResult();
			session.flush();
			session.close();
			if(result !=null) {
		 if(result.equalsIgnoreCase("Done")){
			 return "True";
		 }else{
			 return "False";
		 }
			}else {
				return "False";
			}
	}

	public List<MEDNAwiseSumaryReportPojo> getMedReportData(String beneficary_id) {
		
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		String Dept = user.getDepartment();
		query.append(
				"select distinct(IGHPR.BARCODE_ID) \"BARCODE_ID\",IGHPR.BENEFICIARY_ID \"BENEFICIARY_ID\",IGHPR.EHR_ID \"EHR_ID\",IGHPR.VISIT_ID \"VISIT_ID\",IGHPR.BENEFICIARY_NAME \"BENEFICIARY_NAME\",IGHPR.AGE \"AGE\",IGHPR.SEX \"SEX\", to_char(IGCSD.GENETIC_COUNSELING_NOTES ) \"GENETIC_COUNSELING_NOTES\",to_char(IGCSD.MEDICAL_SURGICAL_HISTORY) \"MEDICAL_SURGICAL_HISTORY\",IGCSD.CREATED_BY\"CREATED_BY\" , IGCSD.EXAMINE_BY\"EXAMINE_BY\",IGHPR.MEMBER_ID \"MEMBER_ID\",IGCSD.REPORT_PATH\"REPORT_PATH\" from MEDNAWISE_ALL_DATA IGHPR  inner join IHP_MED_COUNS_SUMMARY_DATA IGCSD on IGHPR.BENEFICIARY_ID= IGCSD.BENEFICARY_ID  where ");
		if (!((username.equalsIgnoreCase("admin"))
				|| (Dept.equalsIgnoreCase("GENETICS_PHYSICIAN") || (Dept.equalsIgnoreCase("GENETICS"))))) {
			query.append("IGCSD.CREATED_BY='" + username + "' AND ");
		}
		query.append("IGHPR.BENEFICIARY_ID='" + beneficary_id + "'");
		Query sql = session.createSQLQuery(query.toString()).addScalar("BARCODE_ID", Hibernate.STRING)
				.addScalar("BENEFICIARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
				.addScalar("VISIT_ID", Hibernate.STRING).addScalar("BENEFICIARY_NAME", Hibernate.STRING)
				.addScalar("AGE", Hibernate.INTEGER).addScalar("SEX", Hibernate.STRING)
				.addScalar("GENETIC_COUNSELING_NOTES", Hibernate.STRING).addScalar("MEDICAL_SURGICAL_HISTORY", Hibernate.STRING)
				.addScalar("CREATED_BY", Hibernate.STRING)
				.addScalar("EXAMINE_BY", Hibernate.STRING).addScalar("MEMBER_ID", Hibernate.STRING)
				.addScalar("REPORT_PATH", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(MEDNAwiseSumaryReportPojo.class));

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<MEDNAwiseSumaryReportPojo> AllSummaryData = (List<MEDNAwiseSumaryReportPojo>) sql.list();
		session.close();
		return AllSummaryData;
	}

	public boolean updatMedSummaryReportStatus(String beneficary_id, String status, String comment, String path) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		Session session = sessionFactory.openSession();
		String hql = "UPDATE IHP_MED_COUNS_SUMMARY_DATA set SUMMARY_REPORT_SEND_STATUS ='" + status
				+ "', REPORT_APPROVEDREJECT_REASON ='" + comment + "',REPORT_SENDBY='" + username
				+ "',DATE_OF_FILE_SEND_STATUS=systimestamp,DATE_OF_APPROVEDREJECT_REASON=systimestamp,REPORT_PATH='"
				+ path + "' WHERE BENEFICARY_ID ='" + beneficary_id + "'";

		Query query = session.createSQLQuery(hql);
		int result = query.executeUpdate();
		session.close();
		return true;
	}

	public boolean updateMedSummaryReportStatusfollowupmaster(String beneficary_id, String status, String comment,
			String path) {
		/*Session session = sessionFactory.openSession();
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		GeneSummaryReportSendStatus followupObject = new GeneSummaryReportSendStatus();
		followupObject.setBENEFICIARY_ID(beneficary_id.toString());
		followupObject.setSTATUS(status);
		followupObject.setREASON_FOR_STATUS(comment);
		followupObject.setUPDATED_BY(username);
		followupObject.setDATE_OF_STATUS_UPDATE(new Date());
		followupObject.setREPORT_PATH(path);
		session.save(followupObject);

		try {
			session.flush();
		} catch (ConstraintViolationException e) {
			return false;
		} finally {
			session.close();
		}*/
		return true;
	}

	public List<MEDNAwiseSumaryReportPojo> GetMedDataforSmsEmail(String beneficary_id) {
		List<MEDNAwiseSumaryReportPojo> data = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		query.append(
				"select distinct(BARCODE_ID) as BARCODE_ID,EMAIL_ID as EMAIL_ID,CONTACT_NO as CONTACT_NO,BENEFICIARY_NAME as BENEFICIARY_NAME from MEDNAWISE_ALL_DATA where BENEFICIARY_ID='"
						+ beneficary_id + "'");
		Query sql = session.createSQLQuery(query.toString()).addScalar("BARCODE_ID", Hibernate.STRING)
				.addScalar("EMAIL_ID", Hibernate.STRING).addScalar("CONTACT_NO", Hibernate.STRING).addScalar("BENEFICIARY_NAME", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(MEDNAwiseSumaryReportPojo.class));
		data = (List<MEDNAwiseSumaryReportPojo>) sql.list();
		session.close();
		return data;
	}

	public boolean UpdateMedSummaryReportSmsEmailSendStatus(String beneficary_id, String data, String action) {
		
		String hql = null;
		Query query = null;
		CRMUser userobj = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String user = userobj.getUsername();
		Session session = sessionFactory.openSession();
		if (action.equals("sms")) {
			hql = "UPDATE IHP_MED_COUNS_SUMMARY_DATA set SMS_STATUS ='Sent',SMS_SENTBY ='" + user
					+ "',DATE_OF_SMS_STATUS =systimestamp   WHERE BENEFICARY_ID ='" + beneficary_id
					+ "'";
		} else if (action.equals("email")) {
			hql = "UPDATE IHP_MED_COUNS_SUMMARY_DATA set EMAIL_STATUS ='Sent' ,MAIL_SENTBY ='" + user
					+ "',DATE_OF_EMAIL_STATUS =systimestamp  WHERE BENEFICARY_ID ='" + beneficary_id
					+ "'";
		} else {
			hql = "UPDATE IHP_MED_COUNS_SUMMARY_DATA set WHATTSAPP_STATUS ='Sent',WHATTSAPP_STATUS_SENTBY ='" + user
					+ "',DATE_OF_WHATTSAPP_STATUS =systimestamp WHERE BENEFICARY_ID ='" + beneficary_id
					+ "'";
		}
		query = session.createSQLQuery(hql);
		int result = query.executeUpdate();
		session.close();
		return true;
	
	}

	public boolean updatePhysicianComment(String beneficary_id, String phy_status, String phy_comment) {
			CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String username = user.getUsername();
			Session session = sessionFactory.openSession();
			String hql = "UPDATE IHP_MED_COUNS_SUMMARY_DATA set PHYSICIAN_STATUS ='" + phy_status
					+ "',PHYSICIAN_COMMENT ='" + phy_comment + "', EXAMINE_BY='" + username
					+ "',PHYSICIAN_COMMENT_DATE=systimestamp WHERE BENEFICARY_ID ='" + beneficary_id
					+ "'";

			Query query = session.createSQLQuery(hql);
			int result = query.executeUpdate();
			session.close();
			return true;
	}

	public String GetReportPathOfMednawise(String barcodeno) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = session.createSQLQuery(
				"select REPORT_LOC as REPORT_LOC FROM IHP_MEDNAWISE_REPORT where BARCODE='"
						+ barcodeno + "'");
		String result = query.uniqueResult().toString();
		session.flush();
		tx.commit();
		session.close();
		return result;
	}

	public boolean updateMembarId(String beneficiary_id) {
		
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		String hql = "UPDATE IHP_MED_COUNS_SUMMARY_DATA SET MEMBER_ID=(SELECT DISTINCT(MAD.MEMBER_ID) FROM MEDNAWISE_ALL_DATA MAD WHERE MAD.BENEFICIARY_ID='"+beneficiary_id+"') WHERE BENEFICARY_ID='"+beneficiary_id+"'";
		Query query1 = session.createSQLQuery(hql);
		query1.executeUpdate();
		tx.commit();
		session.flush();
		session.close();		
		return true;
	}

	public List<MEDNAwiseSumaryReportPojo> getAllmEDSummaryReportSmsEmailData(String beneficiary_id,
	        String reportStatus) {
	    Session session = sessionFactory.openSession();
	    StringBuffer query = new StringBuffer(250);
	    query.append(
	            "SELECT distinct(GHRD.BARCODE_ID) \"BARCODE_ID\", GHRD.CONTACT_NO \"CONTACT_NO\", GHRD.EMAIL_ID \"EMAIL_ID\" "
	                    + "FROM IHP_MED_COUNS_SUMMARY_DATA  IGCSD "
	                    + "LEFT JOIN (SELECT DISTINCT BENEFICIARY_ID, BENEFICIARY_NAME, BARCODE_ID, EHR_ID, VISIT_ID, AGE, SEX, CONTACT_NO, EMAIL_ID FROM MEDNAWISE_ALL_DATA) GHRD ON GHRD.BENEFICIARY_ID = IGCSD.BENEFICARY_ID "
	                    + "WHERE IGCSD.PHYSICIAN_STATUS IS NOT NULL ");
	    // Adding beneficiary_id condition
	    query.append(" AND GHRD.BENEFICIARY_ID = :beneficiaryId");

	    Query sql = ((SQLQuery) session.createSQLQuery(query.toString())
	            .setParameter("beneficiaryId", beneficiary_id) // Set beneficiary_id parameter
)
	            .addScalar("BARCODE_ID", Hibernate.STRING)
	            .addScalar("CONTACT_NO", Hibernate.STRING)
	            .addScalar("EMAIL_ID", Hibernate.STRING)
	            .setResultTransformer(Transformers.aliasToBean(MEDNAwiseSumaryReportPojo.class));
	    sql.setFetchSize(50);
	    @SuppressWarnings("unchecked")
	    List<MEDNAwiseSumaryReportPojo> AllGeneticsData = (List<MEDNAwiseSumaryReportPojo>) sql.list();
	    session.close();
	    return AllGeneticsData;

	}


}
