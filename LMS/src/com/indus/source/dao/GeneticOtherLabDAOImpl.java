package com.indus.source.dao;

import java.util.List;

import org.hibernate.Hibernate;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.transform.Transformers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.indus.source.form.GeneReportDataPojo;

@Repository
public class GeneticOtherLabDAOImpl implements GeneticOtherLabDAO {
	
	@Autowired
	private SessionFactory sessionFactory;

	@Override
	public List<GeneReportDataPojo> getListLabOfReportStatus(String startdate, String enddate, String language,
			String reportStatus, String version_type, String lab_name) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql = null;
		if (version_type.equalsIgnoreCase("v1")) {
			if (reportStatus.equalsIgnoreCase("Approved") || reportStatus.equalsIgnoreCase("Reject")) {
				query.append(
						"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHRD.REPORT_STATUS \"REPORT_STATUS\",IGFM.REASON_FOR_STATUS \"REASON_FOR_STATUS\",IGFM.RECORD_ID \"RECORD_ID\",GHRD.MEMBER_ID \"MEMBER_ID\","
								+ "IGFM.UPDATED_BY \"UPDATED_BY\",GHRD.ENG_REPORT_LOC \"ENG_REPORT_LOC\",GHRD.MAR_REPORT_LOC \"MAR_REPORT_LOC\",GHRD.HIN_REPORT_LOC \"HIN_REPORT_LOC\""
								+ " FROM IHP_GENE_HEALTH_PANEL_RESULT GHRD INNER JOIN IHP_GENE_FOLLOWUP_MASTER IGFM ON GHRD.barcode=IGFM.barcode WHERE ");
				query.append(
						"IGFM.RECORD_ID IN ((select max(IGFM.RECORD_ID)  from IHP_GENE_FOLLOWUP_MASTER IGFM group by IGFM.barcode)) AND GHRD.REPORT_STATUS ='"
								+ reportStatus + "',GHRD.LAB_NAME='" + lab_name
								+ "' AND IGFM.LANGUAGE ='English' AND GHRD.DATE_OF_DATA_INSERT BETWEEN to_date('"
								+ startdate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
								+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
						.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
						.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
						.addScalar("REPORT_STATUS", Hibernate.STRING).addScalar("RECORD_ID", Hibernate.INTEGER)
						.addScalar("REASON_FOR_STATUS", Hibernate.STRING).addScalar("MEMBER_ID", Hibernate.STRING)
						.addScalar("UPDATED_BY", Hibernate.STRING).addScalar("ENG_REPORT_LOC", Hibernate.STRING)
						.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("HIN_REPORT_LOC", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
			}
		}
			@SuppressWarnings("unchecked")
			List<GeneReportDataPojo> AllGeneticsData = (List<GeneReportDataPojo>) sql.list();
			session.close();
			return AllGeneticsData;
		}

	@Override
	public List<GeneReportDataPojo> getListOfLabReportStatusForGSI(String startdate, String enddate, String language,
			String reportStatus, String version_type, String lab_name) {
		
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql = null;
		
		if (version_type.equals("v2.2.1") && lab_name.equals("gsi")) {
			if (reportStatus.equalsIgnoreCase("Approved") || reportStatus.equalsIgnoreCase("Reject")) {
				query.append(
						"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHRD.REPORT_STATUS \"REPORT_STATUS\",IGFM.REASON_FOR_STATUS \"REASON_FOR_STATUS\",IGFM.RECORD_ID \"RECORD_ID\",GHRD.MEMBER_ID \"MEMBER_ID\","
								+ "IGFM.UPDATED_BY \"UPDATED_BY\",GHRD.ENG_REPORT_LOC \"ENG_REPORT_LOC\",GHRD.MAR_REPORT_LOC \"MAR_REPORT_LOC\",GHRD.HIN_REPORT_LOC \"HIN_REPORT_LOC\""
								+ " FROM IHP_GENE_HEALTH_RESULT_2_GSI GHRD INNER JOIN IHP_GENE_FOLLOWUP_MASTER IGFM ON GHRD.barcode=IGFM.barcode WHERE ");
				query.append(
						"IGFM.RECORD_ID IN ((select max(IGFM.RECORD_ID)  from IHP_GENE_FOLLOWUP_MASTER IGFM group by IGFM.barcode)) AND GHRD.REPORT_STATUS ='"
								+ reportStatus + "' AND GHRD.DATE_OF_DATA_INSERT BETWEEN to_date('"
								+ startdate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
								+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
						.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
						.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
						.addScalar("REPORT_STATUS", Hibernate.STRING).addScalar("RECORD_ID", Hibernate.INTEGER)
						.addScalar("REASON_FOR_STATUS", Hibernate.STRING).addScalar("MEMBER_ID", Hibernate.STRING)
						.addScalar("UPDATED_BY", Hibernate.STRING).addScalar("ENG_REPORT_LOC", Hibernate.STRING)
						.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("HIN_REPORT_LOC", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
			}
			else {
				
				query.append(
						"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHRD.REPORT_STATUS \"REPORT_STATUS\",IGFM.REASON_FOR_STATUS \"REASON_FOR_STATUS\",IGFM.RECORD_ID \"RECORD_ID\",GHRD.MEMBER_ID \"MEMBER_ID\","
								+ "IGFM.UPDATED_BY \"UPDATED_BY\",GHRD.ENG_REPORT_LOC \"ENG_REPORT_LOC\",GHRD.MAR_REPORT_LOC \"MAR_REPORT_LOC\",GHRD.HIN_REPORT_LOC \"HIN_REPORT_LOC\""
								+ " FROM IHP_GENE_HEALTH_RESULT_2_GSI GHRD INNER JOIN IHP_GENE_FOLLOWUP_MASTER IGFM ON GHRD.barcode=IGFM.barcode WHERE ");
				query.append(
						"IGFM.RECORD_ID IN ((select max(IGFM.RECORD_ID)  from IHP_GENE_FOLLOWUP_MASTER IGFM group by IGFM.barcode)) AND GHRD.REPORT_STATUS ='"
								+ reportStatus + "' AND GHRD.DATE_OF_DATA_INSERT BETWEEN to_date('"
								+ startdate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
								+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
						.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
						.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
						.addScalar("REPORT_STATUS", Hibernate.STRING).addScalar("RECORD_ID", Hibernate.INTEGER)
						.addScalar("REASON_FOR_STATUS", Hibernate.STRING).addScalar("MEMBER_ID", Hibernate.STRING)
						.addScalar("UPDATED_BY", Hibernate.STRING).addScalar("ENG_REPORT_LOC", Hibernate.STRING)
						.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("HIN_REPORT_LOC", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
			}
			sql.setFetchSize(50);
		}
			@SuppressWarnings("unchecked")
			List<GeneReportDataPojo> AllGeneticsData = (List<GeneReportDataPojo>) sql.list();
			System.out.println("Before Session Closes");
			session.close();
			return AllGeneticsData;
		
	}

	
}
