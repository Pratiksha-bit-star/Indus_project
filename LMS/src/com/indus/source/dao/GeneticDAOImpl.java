package com.indus.source.dao;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.log4j.Logger;
import org.hibernate.Criteria;
import org.hibernate.Hibernate;
import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;
import org.hibernate.exception.ConstraintViolationException;
import org.hibernate.exception.SQLGrammarException;
import org.hibernate.transform.Transformers;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.indus.security.CRMUser;
import com.indus.source.form.IhpGeneFamilyHistory;
import com.indus.source.form.IhpGeneFitnessHistory;
import com.indus.source.form.IhpGeneHabitDetails;
import com.indus.source.form.IhpGeneHealthDetails;
import com.indus.source.form.IhpGeneMicronutrientHistory;
import com.indus.source.form.GeneCounselingDiseaseFollowupPojo;
import com.indus.source.form.GeneCounselingDiseaseStaticDataPojo;
import com.indus.source.form.GeneCounselingFamilyFollowupPojo;
import com.indus.source.form.GeneCounselingFamilyStaticDataPojo;
import com.indus.source.form.GeneCounselingReportPojo;
import com.indus.source.form.GeneCounselingSummaryReportDataPojo;
import com.indus.source.form.GeneCounselingSummaryReportFollowupPojo;
import com.indus.source.form.GeneCounselingSummaryStaticDataPojo;
import com.indus.source.form.GeneFollowupMasterObject;
import com.indus.source.form.GeneNutriPanelStaticDataPojo;
import com.indus.source.form.GeneReportDataPojo;
import com.indus.source.form.GeneSummaryAutoMasterDataPojo;
import com.indus.source.form.GeneSummaryReportPhysicianSendStatus;
import com.indus.source.form.GeneHealthPanelStaticDataPojo;
import com.indus.source.form.GeneSummaryReportSendStatus;
import com.indus.source.form.IhpGeneAdditionalRemark;
import com.indus.source.form.IhpGeneClinicalHistory;
import com.indus.source.form.IhpGeneNutriResult;
import com.indus.source.form.IhpGeneNutritionHistory;
import com.indus.source.form.IhpGenePersonalDetails;
import com.indus.source.form.MEDNAwiseSmsEmailData;
import com.indus.source.form.MEDNAwiseSumaryReportPojo;
import com.indus.source.form.MedGeneExportPojo;
import com.indus.source.form.MedReportDataPojo;
import com.indus.source.form.NutriSummaryMaster;
import com.indus.source.form.PersonalDetailsPojo;
import com.indus.source.form.Relation;
import com.indus.source.form.TargetObjective;
import com.indus.source.form.GeneSummaryReportPojo;
import com.indus.source.form.GeneHindiRefStaticDataPojo;
import com.indus.source.form.GeneFoodSourcesStaticDataPojo;
import com.indus.source.form.GeneGlossaryStaticDataPojo;

@Repository
public class GeneticDAOImpl implements GeneticDAO {

	@Autowired
	private SessionFactory sessionFactory;
	static final Logger logger = Logger.getLogger("GeneticDAOImpl.class");

	@Override
	public List<GeneHealthPanelStaticDataPojo> getListOfGenHealthData() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria helathCriteria = session.createCriteria(GeneHealthPanelStaticDataPojo.class);
		@SuppressWarnings("unchecked")
		List<GeneHealthPanelStaticDataPojo> listHealthPanelData = helathCriteria.list();
		tx.commit();
		session.close();
		return listHealthPanelData;
	}

	@Override
	public List<GeneReportDataPojo> getListOfGeneReportData(String barcodeno, String language, String version_type) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql;
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.1")
				|| version_type.equalsIgnoreCase("v2.2") || version_type.equalsIgnoreCase("v2.3")
				|| version_type.equalsIgnoreCase("v2.4")) {
			if (!(version_type.equalsIgnoreCase("v2.3") || version_type.equalsIgnoreCase("v2.2"))) {

				if (language.equalsIgnoreCase("Marathi")) {
					query.append("SELECT "
							+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.DISEASES_M\"PHENOTYPE\",GHRD.RISK_SCORE \"YOUR_RISK\","
							+ "GHSD.INTRODUCTION_M \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.GENE_VS_ENVIROMENT \"GENE_VS_ENVIROMENT\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES_M\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHSD.INTRINSIC_FACTORS_M\"INTRINSIC_FACTORS\",GHSD.LIFESTYLE_FACTORS_M\"LIFESTYLE_FACTORS\",GHSD.ASSOCIATED_MEDICAL_CONDITION_M\"ASSOCIATED_MEDICAL_CONDITIONS\",GHSD.GENETICS_M\"GENETICS\",GHSD.SIGNS_AND_SYMPTOMS_M\"SIGNS_AND_SYMPTOMS\",GHSD.RECOMMENDED_TESTS_M\"RECOMMENDED_TESTS\",GHRD.MAR_REPORT_LOC\"MAR_REPORT_LOC\",CASE WHEN GHRD.RISK_CATEGORY = 'High' THEN GHSD.DO_ACTION_M WHEN GHRD.RISK_CATEGORY = 'Typical'  THEN GHSD.RECOMMENDATION_FOR_RS_1_M WHEN GHRD.RISK_CATEGORY = 'Low' THEN GHSD.RECOMMENDATION_FOR_RS_LT_1_M END AS \"DO_ACTION\",CASE WHEN GHRD.RISK_CATEGORY ='High' THEN GHSD.DO_NOT_ACTION_M END AS  \"DO_NOT_ACTION\",GHRD.UPDATED_BY \"UPDATED_BY\""
							+ "FROM IHP_GENE_HEALTH_RESULT_2 GHRD "
							+ "LEFT OUTER JOIN IHP_GENE_HEALTH_MASTER_2 GHSD ON (GHRD.DISEASES = GHSD.DISEASES) WHERE");
					query.append(
							" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
					sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
							.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
							.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
							.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
							.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
							.addScalar("YOUR_RISK", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
							.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
							.addScalar("GENE_VS_ENVIROMENT", Hibernate.STRING).addScalar("SUMMARY", Hibernate.STRING)
							.addScalar("TYPE", Hibernate.STRING).addScalar("DO_ACTION", Hibernate.STRING)
							.addScalar("DO_NOT_ACTION", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
							.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("RISK_CATEGORY", Hibernate.STRING)
							.addScalar("INTRINSIC_FACTORS", Hibernate.STRING)
							.addScalar("LIFESTYLE_FACTORS", Hibernate.STRING)
							.addScalar("ASSOCIATED_MEDICAL_CONDITIONS", Hibernate.STRING)
							.addScalar("GENETICS", Hibernate.STRING).addScalar("SIGNS_AND_SYMPTOMS", Hibernate.STRING)
							.addScalar("RECOMMENDED_TESTS", Hibernate.STRING)
							.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("REPORT_VERSION", Hibernate.STRING)
							.addScalar("UPDATED_BY", Hibernate.STRING)
							.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
				} else if (language.equalsIgnoreCase("Hindi")) {
					query.append("SELECT "
							+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.DISEASES_H\"PHENOTYPE\",GHRD.RISK_SCORE \"YOUR_RISK\","
							+ "GHSD.INTRODUCTION_H \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.GENE_VS_ENVIROMENT \"GENE_VS_ENVIROMENT\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES_H\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHSD.INTRINSIC_FACTORS_H\"INTRINSIC_FACTORS\",GHSD.LIFESTYLE_FACTORS_H\"LIFESTYLE_FACTORS\",GHSD.ASSOCIATED_MEDICAL_CONDITION_H\"ASSOCIATED_MEDICAL_CONDITIONS\",GHSD.GENETICS_H\"GENETICS\",GHSD.SIGNS_AND_SYMPTOMS_H\"SIGNS_AND_SYMPTOMS\",GHSD.RECOMMENDED_TESTS_H\"RECOMMENDED_TESTS\",GHRD.HIN_REPORT_LOC\"MAR_REPORT_LOC\",CASE WHEN GHRD.RISK_CATEGORY = 'High' THEN GHSD.DO_ACTION_H WHEN GHRD.RISK_CATEGORY = 'Typical'  THEN GHSD.RECOMMENDATION_FOR_RS_1_H WHEN GHRD.RISK_CATEGORY = 'Low' THEN GHSD.RECOMMENDATION_FOR_RS_LT_1_H END AS \"DO_ACTION\",CASE WHEN GHRD.RISK_CATEGORY ='High' THEN GHSD.DO_NOT_ACTION_H END AS  \"DO_NOT_ACTION\",GHRD.UPDATED_BY \"UPDATED_BY\""
							+ "FROM IHP_GENE_HEALTH_RESULT_2 GHRD "
							+ "LEFT OUTER JOIN IHP_GENE_HEALTH_MASTER_2 GHSD ON (GHRD.DISEASES = GHSD.DISEASES) WHERE");
					query.append(
							" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
					sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
							.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
							.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
							.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
							.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
							.addScalar("YOUR_RISK", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
							.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
							.addScalar("GENE_VS_ENVIROMENT", Hibernate.STRING).addScalar("SUMMARY", Hibernate.STRING)
							.addScalar("TYPE", Hibernate.STRING).addScalar("DO_ACTION", Hibernate.STRING)
							.addScalar("DO_NOT_ACTION", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
							.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("RISK_CATEGORY", Hibernate.STRING)
							.addScalar("INTRINSIC_FACTORS", Hibernate.STRING)
							.addScalar("LIFESTYLE_FACTORS", Hibernate.STRING)
							.addScalar("ASSOCIATED_MEDICAL_CONDITIONS", Hibernate.STRING)
							.addScalar("GENETICS", Hibernate.STRING).addScalar("SIGNS_AND_SYMPTOMS", Hibernate.STRING)
							.addScalar("RECOMMENDED_TESTS", Hibernate.STRING)
							.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("REPORT_VERSION", Hibernate.STRING)
							.addScalar("UPDATED_BY", Hibernate.STRING)
							.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
				} else {
					query.append("SELECT "
							+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.DISEASES\"PHENOTYPE\",GHRD.RISK_SCORE \"YOUR_RISK\","
							+ "GHSD.INTRODUCTION \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.GENE_VS_ENVIROMENT \"GENE_VS_ENVIROMENT\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHSD.INTRINSIC_FACTORS\"INTRINSIC_FACTORS\",GHSD.LIFESTYLE_FACTORS\"LIFESTYLE_FACTORS\",GHSD.ASSOCIATED_MEDICAL_CONDITIONS\"ASSOCIATED_MEDICAL_CONDITIONS\",GHSD.GENETICS\"GENETICS\",GHSD.SIGNS_AND_SYMPTOMS\"SIGNS_AND_SYMPTOMS\",GHSD.RECOMMENDED_TESTS\"RECOMMENDED_TESTS\",GHRD.ENG_REPORT_LOC\"ENG_REPORT_LOC\",CASE WHEN GHRD.RISK_CATEGORY = 'High' THEN GHSD.DO_ACTION WHEN GHRD.RISK_CATEGORY = 'Typical'  THEN GHSD.RECOMMENDATION_FOR_RS_1 WHEN GHRD.RISK_CATEGORY = 'Low' THEN GHSD.RECOMMENDATION_FOR_RS_LT_1 ELSE to_clob('NA') END AS \"DO_ACTION\",CASE WHEN GHRD.RISK_CATEGORY ='High' THEN GHSD.DO_NOT_ACTION   ELSE to_clob('NA') END AS  \"DO_NOT_ACTION\",GHRD.UPDATED_BY \"UPDATED_BY\""
							+ "FROM IHP_GENE_HEALTH_RESULT_2 GHRD "
							+ "LEFT OUTER JOIN IHP_GENE_HEALTH_MASTER_2 GHSD ON (GHRD.DISEASES = GHSD.DISEASES) WHERE");
					query.append(
							" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
					sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
							.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
							.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
							.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
							.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
							.addScalar("YOUR_RISK", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
							.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
							.addScalar("GENE_VS_ENVIROMENT", Hibernate.STRING).addScalar("SUMMARY", Hibernate.STRING)
							.addScalar("TYPE", Hibernate.STRING).addScalar("DO_ACTION", Hibernate.STRING)
							.addScalar("DO_NOT_ACTION", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
							.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("RISK_CATEGORY", Hibernate.STRING)
							.addScalar("INTRINSIC_FACTORS", Hibernate.STRING)
							.addScalar("LIFESTYLE_FACTORS", Hibernate.STRING)
							.addScalar("ASSOCIATED_MEDICAL_CONDITIONS", Hibernate.STRING)
							.addScalar("GENETICS", Hibernate.STRING).addScalar("SIGNS_AND_SYMPTOMS", Hibernate.STRING)
							.addScalar("RECOMMENDED_TESTS", Hibernate.STRING)
							.addScalar("ENG_REPORT_LOC", Hibernate.STRING).addScalar("REPORT_VERSION", Hibernate.STRING)
							.addScalar("UPDATED_BY", Hibernate.STRING)
							.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
				}
			} else {

				query.append("SELECT "
						+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.TRAITS\"PHENOTYPE\","
						+ "GHSD.INTRODUCTION \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHRD.ENG_REPORT_LOC\"ENG_REPORT_LOC\",GHRD.MAR_REPORT_LOC\"MAR_REPORT_LOC\",GHRD.HIN_REPORT_LOC\"HIN_REPORT_LOC\","
						+ "GHRD.UPDATED_BY \"UPDATED_BY\"" + "FROM IHP_GENE_NUTRI_RESULT_2 GHRD "
						+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GHSD ON (GHRD.TRAITS = GHSD.TRAITS) WHERE");
				query.append(" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
						.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
						.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
						.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
						.addScalar("DESCRIPTION", Hibernate.STRING).addScalar("GENE_TESTED", Hibernate.STRING)
						.addScalar("PRIORITY", Hibernate.INTEGER).addScalar("SUMMARY", Hibernate.STRING)
						.addScalar("TYPE", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
						.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("REPORT_VERSION", Hibernate.STRING)
						.addScalar("RISK_CATEGORY", Hibernate.STRING).addScalar("ENG_REPORT_LOC", Hibernate.STRING)
						.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("HIN_REPORT_LOC", Hibernate.STRING)
						.addScalar("UPDATED_BY", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
			}

		} else {
			if (language.equalsIgnoreCase("Marathi")) {
				query.append("SELECT "
						+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.DISEASE \"PHENOTYPE\",GHSD.DISEASE_M \"DISEASE_M\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHRD.YOUR_RISK \"YOUR_RISK\",GHRD.AVG_POPULATION_RISK \"AVG_POPULATION_RISK\","
						+ "GHSD.DESCRIPTION_M \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.GENE_VS_ENVIROMENT \"GENE_VS_ENVIROMENT\",GHSD.SUMMARY_M\"SUMMARY\",GHSD.TYPE\"TYPE\",CASE WHEN GHRD.RISK_CATEGORY = 'High Risk' THEN GHSD.RECOMMENDATION_HIGH_RISK_M WHEN GHRD.RISK_CATEGORY = 'Medium Risk'  THEN GHSD.RECOMMENDATION_MEDIUM_RISK_M WHEN GHRD.RISK_CATEGORY = 'Low Risk' THEN GHSD.RECOMMENDATION_LOW_RISK_M END \"RECOMMENDATION_HIGH_RISK\",GHRD.UPDATED_BY_M \"UPDATED_BY\",GHRD.ENG_REPORT_LOC \"ENG_REPORT_LOC\",GHRD.MAR_REPORT_LOC \"MAR_REPORT_LOC\",GHRD.HIN_REPORT_LOC \"HIN_REPORT_LOC\""
						+ "FROM IHP_GENE_HEALTH_PANEL_RESULT GHRD "
						+ "RIGHT OUTER JOIN IHP_GENE_HEALTH_PANEL_MASTER GHSD ON (GHRD.PHENOTYPE = GHSD.DISEASE) WHERE");
				query.append(" GHRD.BARCODE = '" + barcodeno + "'");

				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
						.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
						.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
						.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
						.addScalar("DISEASE_M", Hibernate.STRING).addScalar("RISK_CATEGORY", Hibernate.STRING)
						.addScalar("YOUR_RISK", Hibernate.STRING).addScalar("AVG_POPULATION_RISK", Hibernate.STRING)
						.addScalar("DESCRIPTION", Hibernate.STRING).addScalar("GENE_TESTED", Hibernate.STRING)
						.addScalar("PRIORITY", Hibernate.INTEGER).addScalar("GENE_VS_ENVIROMENT", Hibernate.STRING)
						.addScalar("SUMMARY", Hibernate.STRING).addScalar("TYPE", Hibernate.STRING)
						.addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
						.addScalar("UPDATED_BY", Hibernate.STRING).addScalar("ENG_REPORT_LOC", Hibernate.STRING)
						.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("HIN_REPORT_LOC", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
			} else if (language.equalsIgnoreCase("Hindi")) {
				query.append("SELECT "
						+ "GHRD.BARCODE \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.DISEASE \"PHENOTYPE\",GHSD.DISEASE_H \"DISEASE_M\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHRD.YOUR_RISK \"YOUR_RISK\",GHRD.AVG_POPULATION_RISK \"AVG_POPULATION_RISK\","
						+ "GHSD.DESCRIPTION_H \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.GENE_VS_ENVIROMENT \"GENE_VS_ENVIROMENT\",GHSD.SUMMARY_H\"SUMMARY\",GHSD.TYPE\"TYPE\",CASE WHEN GHRD.RISK_CATEGORY = 'High Risk' THEN GHSD.RECOMMENDATION_HIGH_RISK_H WHEN GHRD.RISK_CATEGORY = 'Medium Risk'  THEN GHSD.RECOMMENDATION_MEDIUM_RISK_H WHEN GHRD.RISK_CATEGORY = 'Low Risk' THEN GHSD.RECOMMENDATION_LOW_RISK_H END \"RECOMMENDATION_HIGH_RISK\",GHRD.UPDATED_BY_H \"UPDATED_BY\",GHRD.ENG_REPORT_LOC \"ENG_REPORT_LOC\",GHRD.MAR_REPORT_LOC \"MAR_REPORT_LOC\",GHRD.HIN_REPORT_LOC \"HIN_REPORT_LOC\""
						+ "FROM IHP_GENE_HEALTH_PANEL_RESULT GHRD "
						+ "RIGHT OUTER JOIN IHP_GENE_HEALTH_PANEL_MASTER GHSD ON (GHRD.PHENOTYPE = GHSD.DISEASE) WHERE");
				query.append(" GHRD.BARCODE = '" + barcodeno + "'");

				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
						.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
						.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
						.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("DISEASE_M", Hibernate.STRING)
						.addScalar("RISK_CATEGORY", Hibernate.STRING).addScalar("YOUR_RISK", Hibernate.STRING)
						.addScalar("AVG_POPULATION_RISK", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
						.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
						.addScalar("GENE_VS_ENVIROMENT", Hibernate.STRING).addScalar("SUMMARY", Hibernate.STRING)
						.addScalar("TYPE", Hibernate.STRING).addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
						.addScalar("UPDATED_BY", Hibernate.STRING).addScalar("ENG_REPORT_LOC", Hibernate.STRING)
						.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("HIN_REPORT_LOC", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
			} else {
				query.append("SELECT "
						+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.DISEASE \"PHENOTYPE\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHRD.YOUR_RISK \"YOUR_RISK\",GHRD.AVG_POPULATION_RISK \"AVG_POPULATION_RISK\","
						+ "GHSD.DESCRIPTION \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.GENE_VS_ENVIROMENT \"GENE_VS_ENVIROMENT\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",CASE WHEN GHRD.RISK_CATEGORY = 'High Risk' THEN GHSD.RECOMMENDATION_HIGH_RISK WHEN GHRD.RISK_CATEGORY = 'Medium Risk'  THEN GHSD.RECOMMENDATION_MEDIUM_RISK WHEN GHRD.RISK_CATEGORY = 'Low Risk' THEN GHSD.RECOMMENDATION_LOW_RISK END \"RECOMMENDATION_HIGH_RISK\",GHRD.UPDATED_BY\"UPDATED_BY\",GHRD.ENG_REPORT_LOC \"ENG_REPORT_LOC\",GHRD.MAR_REPORT_LOC \"MAR_REPORT_LOC\",GHRD.HIN_REPORT_LOC \"HIN_REPORT_LOC\""
						+ "FROM IHP_GENE_HEALTH_PANEL_RESULT GHRD "
						+ "RIGHT OUTER JOIN IHP_GENE_HEALTH_PANEL_MASTER GHSD ON (GHRD.PHENOTYPE = GHSD.DISEASE) WHERE");
				query.append(" GHRD.BARCODE = '" + barcodeno + "'");
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
						.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
						.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
						.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
						.addScalar("RISK_CATEGORY", Hibernate.STRING).addScalar("YOUR_RISK", Hibernate.STRING)
						.addScalar("AVG_POPULATION_RISK", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
						.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
						.addScalar("GENE_VS_ENVIROMENT", Hibernate.STRING).addScalar("SUMMARY", Hibernate.STRING)
						.addScalar("TYPE", Hibernate.STRING).addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
						.addScalar("UPDATED_BY", Hibernate.STRING).addScalar("ENG_REPORT_LOC", Hibernate.STRING)
						.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("HIN_REPORT_LOC", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
			}
		}
		sql.setFetchSize(50);

		@SuppressWarnings("unchecked")
		List<GeneReportDataPojo> AllGeneticsData = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return AllGeneticsData;
	}

	@Override
	public List<GeneNutriPanelStaticDataPojo> getListOfGenNutritionData() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria LeadPriCriteria = session.createCriteria(GeneNutriPanelStaticDataPojo.class);
		@SuppressWarnings("unchecked")
		List<GeneNutriPanelStaticDataPojo> listNutritionData = LeadPriCriteria.list();
		tx.commit();
		session.close();
		return listNutritionData;
	}

	@Override
	public List<GeneReportDataPojo> getListOfGenNutriReportData(String barcodeno, String language,
			String version_type) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql;
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.1")
				|| version_type.equalsIgnoreCase("v2.2") || version_type.equalsIgnoreCase("v2.3")
				|| version_type.equalsIgnoreCase("v2.4")) {
			if (version_type.equalsIgnoreCase("v2.1")) {
				query.append("SELECT "
						+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAITS \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",GNRD.POSSIBLE_OUTCOME \"POSSIBLE_OUTCOME\","
						+ "GNSD.INTRODUCTION \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",GNSD.CATEGORIES\"CATEGORIES\",GNSD.SUB_PRI_28PARAM\"SUB_PRI\",GNRD.REPORT_VERSION\"REPORT_VERSION\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK END \"RECOMMENDATION_HIGH_RISK\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.MEANING_OF_HIGH WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.MEANING_OF_MEDIUM WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.MEANING_OF_LOW WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.MEANING_OF_TYPICAL END \"MEANING_OF_HIGH\""
						+ "FROM IHP_GENE_NUTRI_RESULT_2 GNRD "
						+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GNSD ON (GNRD.TRAITS = GNSD.TRAITS) WHERE ");
				query.append("GNRD.BARCODE = '" + barcodeno + "' AND GNRD.REPORT_VERSION = '" + version_type + "'");
			} else {
				if (language.equalsIgnoreCase("Marathi")) {
					query.append("SELECT "
							+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAITS_M \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",IGPO.POSSIBLE_OUTCOME_M \"POSSIBLE_OUTCOME\","
							+ "GNSD.INTRODUCTION_M \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",GNSD.CATEGORIES_M\"CATEGORIES\",GNSD.SUB_PRI\"SUB_PRI\",GNRD.REPORT_VERSION\"REPORT_VERSION\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK_M WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK_M WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK_M WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK_M END \"RECOMMENDATION_HIGH_RISK\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.MEANING_OF_HIGH_M WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.MEANING_OF_MEDIUM_M WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.MEANING_OF_LOW_M WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.MEANING_OF_TYPICAL_M END \"MEANING_OF_HIGH\""
							+ "FROM IHP_GENE_NUTRI_RESULT_2 GNRD "
							+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GNSD ON (GNRD.TRAITS = GNSD.TRAITS)LEFT OUTER JOIN IHP_GENE_POSSIBLE_OUTCOME_2 IGPO ON (GNRD.POSSIBLE_OUTCOME = IGPO.POSSIBLE_OUTCOME) WHERE ");

				} else if (language.equalsIgnoreCase("Hindi")) {
					query.append("SELECT "
							+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAITS_H \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",IGPO.POSSIBLE_OUTCOME_H \"POSSIBLE_OUTCOME\","
							+ "GNSD.INTRODUCTION_H \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",GNSD.CATEGORIES_H\"CATEGORIES\",GNSD.SUB_PRI\"SUB_PRI\",GNRD.REPORT_VERSION\"REPORT_VERSION\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK_H WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK_H WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK_H WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK_H END \"RECOMMENDATION_HIGH_RISK\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.MEANING_OF_HIGH_H WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.MEANING_OF_MEDIUM_H WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.MEANING_OF_LOW_H WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.MEANING_OF_TYPICAL_H END \"MEANING_OF_HIGH\""
							+ "FROM IHP_GENE_NUTRI_RESULT_2 GNRD "
							+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GNSD ON (GNRD.TRAITS = GNSD.TRAITS)LEFT OUTER JOIN IHP_GENE_POSSIBLE_OUTCOME_2 IGPO ON (GNRD.POSSIBLE_OUTCOME = IGPO.POSSIBLE_OUTCOME) WHERE ");

				} else {
					query.append("SELECT "
							+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAITS \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",GNRD.POSSIBLE_OUTCOME \"POSSIBLE_OUTCOME\","
							+ "GNSD.INTRODUCTION \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",GNSD.CATEGORIES\"CATEGORIES\",GNSD.SUB_PRI\"SUB_PRI\",GNRD.REPORT_VERSION\"REPORT_VERSION\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK END \"RECOMMENDATION_HIGH_RISK\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.MEANING_OF_HIGH WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.MEANING_OF_MEDIUM WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.MEANING_OF_LOW WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.MEANING_OF_TYPICAL END \"MEANING_OF_HIGH\""
							+ "FROM IHP_GENE_NUTRI_RESULT_2 GNRD "
							+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GNSD ON (GNRD.TRAITS = GNSD.TRAITS) WHERE ");

				}
				query.append("GNRD.BARCODE = '" + barcodeno + "' AND GNRD.REPORT_VERSION = '" + version_type + "'");
			}

			sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
					.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
					.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
					.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
					.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("RISK_CATEGORY", Hibernate.STRING)
					.addScalar("POSSIBLE_OUTCOME", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
					.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("TYPE", Hibernate.STRING)
					.addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
					.addScalar("MEANING_OF_HIGH", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
					.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("REPORT_VERSION", Hibernate.STRING)

					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		} else {
			if (language.equalsIgnoreCase("Marathi")) {
				query.append("SELECT "
						+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAIT \"PHENOTYPE\",GNSD.TRAIT_M \"DISEASE_M\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",IGPO.POSSIBLE_OUTCOME_M\"POSSIBLE_OUTCOME\","
						+ "GNSD.DESCRIPTION_M \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY_M\"SUMMARY\",GNSD.TYPE\"TYPE\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK_M WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK_M WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK_M WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK_M END \"RECOMMENDATION_HIGH_RISK\""
						+ "FROM IHP_GENE_NUTRI_PANEL_RESULT GNRD "
						+ "RIGHT OUTER JOIN IHP_GENE_NUTRI_PANEL_MASTER GNSD ON (GNRD.TRAIT = GNSD.TRAIT) LEFT OUTER JOIN IHP_GENE_POSSIBLE_OUTCOME_DATA IGPO ON (GNRD.POSSIBLE_OUTCOME = IGPO.POSSIBLE_OUTCOME)  WHERE ");
				query.append("GNRD.BARCODE = '" + barcodeno + "' ");
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
						.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
						.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
						.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("DISEASE_M", Hibernate.STRING)
						.addScalar("RISK_CATEGORY", Hibernate.STRING).addScalar("POSSIBLE_OUTCOME", Hibernate.STRING)
						.addScalar("DESCRIPTION", Hibernate.STRING).addScalar("GENE_TESTED", Hibernate.STRING)
						.addScalar("PRIORITY", Hibernate.INTEGER).addScalar("SUMMARY", Hibernate.STRING)
						.addScalar("TYPE", Hibernate.STRING).addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));

			} else if (language.equalsIgnoreCase("Hindi")) {
				query.append("SELECT "
						+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAIT \"PHENOTYPE\",GNSD.TRAIT_H \"DISEASE_M\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",IGPO.POSSIBLE_OUTCOME_H\"POSSIBLE_OUTCOME\","
						+ "GNSD.DESCRIPTION_H \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY_H\"SUMMARY\",GNSD.TYPE\"TYPE\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK_H WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK_H WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK_H WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK_H END \"RECOMMENDATION_HIGH_RISK\""
						+ "FROM IHP_GENE_NUTRI_PANEL_RESULT GNRD "
						+ "RIGHT OUTER JOIN IHP_GENE_NUTRI_PANEL_MASTER GNSD ON (GNRD.TRAIT = GNSD.TRAIT) LEFT OUTER JOIN IHP_GENE_POSSIBLE_OUTCOME_DATA IGPO ON (GNRD.POSSIBLE_OUTCOME = IGPO.POSSIBLE_OUTCOME)  WHERE ");
				query.append("GNRD.BARCODE = '" + barcodeno + "' ");
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
						.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
						.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
						.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("DISEASE_M", Hibernate.STRING)
						.addScalar("RISK_CATEGORY", Hibernate.STRING).addScalar("POSSIBLE_OUTCOME", Hibernate.STRING)
						.addScalar("DESCRIPTION", Hibernate.STRING).addScalar("GENE_TESTED", Hibernate.STRING)
						.addScalar("PRIORITY", Hibernate.INTEGER).addScalar("SUMMARY", Hibernate.STRING)
						.addScalar("TYPE", Hibernate.STRING).addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));

			} else {

				query.append("SELECT "
						+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAIT \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",GNRD.POSSIBLE_OUTCOME \"POSSIBLE_OUTCOME\","
						+ "GNSD.DESCRIPTION \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK END \"RECOMMENDATION_HIGH_RISK\""
						+ "FROM IHP_GENE_NUTRI_PANEL_RESULT GNRD "
						+ "RIGHT OUTER JOIN IHP_GENE_NUTRI_PANEL_MASTER GNSD ON (GNRD.TRAIT = GNSD.TRAIT) WHERE ");
				query.append("GNRD.BARCODE = '" + barcodeno + "'");
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
						.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
						.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
						.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("RISK_CATEGORY", Hibernate.STRING)
						.addScalar("POSSIBLE_OUTCOME", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
						.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
						.addScalar("SUMMARY", Hibernate.STRING).addScalar("TYPE", Hibernate.STRING)
						.addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
			}
		}
		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<GeneReportDataPojo> AllGeneticsData = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return AllGeneticsData;
	}

	@Override
	public boolean updatreportstatus(String barcodeno, String status, String language, String version_type,
			String path) {
		String username = null;
		if (status.equalsIgnoreCase("Approvedbulk")) {
			username = "admin";
			status = "Approved";
		} else {
			CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			username = user.getUsername();
		}

		String hql = "";
		Session session = sessionFactory.openSession();
		if (version_type.contentEquals("v1")) {
			if (language.equals("English")) {
				hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set ENG_REPORT_LOC ='" + path + "',REPORT_STATUS ='" + status
						+ "', UPDATED_BY='" + username + "',DATE_OF_ACCEPT_REJECT=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'";
			} else if (language.equals("Marathi")) {
				hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set MAR_REPORT_LOC ='" + path + "',REPORT_STATUS_M ='"
						+ status + "', UPDATED_BY_M='" + username
						+ "',DATE_OF_ACCEPT_REJECT_M=systimestamp WHERE BARCODE ='" + barcodeno + "'";
			} else {
				hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set HIN_REPORT_LOC ='" + path + "',REPORT_STATUS_H ='"
						+ status + "', UPDATED_BY_H='" + username
						+ "',DATE_OF_ACCEPT_REJECT_H=systimestamp WHERE BARCODE ='" + barcodeno + "'";
			}

		} else if (version_type.contentEquals("v2") || version_type.contentEquals("v2.1")
				|| version_type.contentEquals("v2.4")) {
			if (language.equals("English")) {
				hql = "UPDATE IHP_GENE_HEALTH_RESULT_2 set ENG_REPORT_LOC ='" + path + "',REPORT_STATUS ='" + status
						+ "', UPDATED_BY='" + username + "',DATE_OF_ACCEPT_REJECT=systimestamp WHERE BARCODE ='"
						+ barcodeno + "' AND REPORT_VERSION='" + version_type + "'";
			} else if (language.equals("Marathi")) {
				hql = "UPDATE IHP_GENE_HEALTH_RESULT_2 set MAR_REPORT_LOC ='" + path + "',REPORT_STATUS_M ='" + status
						+ "', UPDATED_BY_M='" + username + "',DATE_OF_ACCEPT_REJECT_M=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'AND REPORT_VERSION='" + version_type + "'";
			} else {
				hql = "UPDATE IHP_GENE_HEALTH_RESULT_2 set HIN_REPORT_LOC ='" + path + "',REPORT_STATUS_H ='" + status
						+ "', UPDATED_BY_H='" + username + "',DATE_OF_ACCEPT_REJECT_H=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'AND REPORT_VERSION='" + version_type + "'";
			}
		} else {

			if (language.equals("Marathi")) {
				hql = "UPDATE IHP_GENE_NUTRI_RESULT_2 set MAR_REPORT_LOC ='" + path + "',REPORT_STATUS_M ='" + status
						+ "', UPDATED_BY_M='" + username + "',DATE_OF_ACCEPT_REJECT_M=systimestamp WHERE BARCODE ='"
						+ barcodeno + "' AND REPORT_VERSION='" + version_type + "'";
			} else {
				hql = "UPDATE IHP_GENE_NUTRI_RESULT_2 set ENG_REPORT_LOC ='" + path + "',REPORT_STATUS ='" + status
						+ "', UPDATED_BY='" + username + "',DATE_OF_ACCEPT_REJECT=systimestamp WHERE BARCODE ='"
						+ barcodeno + "' AND REPORT_VERSION='" + version_type + "'";
			}
		}
		Query query = session.createSQLQuery(hql);
		int result = query.executeUpdate();
		session.close();
		return true;
	}

	@Override
	public boolean updatreportstatusfollowupmaster(String barcodeno, String status, String comment, String language,
			String version_type) {

		Session session = sessionFactory.openSession();
		String username = null;
		if (status.equalsIgnoreCase("Approvedbulk")) {
			username = "admin";
			status = "Approved";
		} else {
			CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			username = user.getUsername();
		}
		GeneFollowupMasterObject followupObject = new GeneFollowupMasterObject();

		followupObject.setBARCODE(barcodeno.toString());
		followupObject.setSTATUS(status);
		followupObject.setREASON_FOR_STATUS(comment);
		followupObject.setUPDATED_BY(username);
		followupObject.setDATE_OF_STATUS_UPDATE(new Date());
		followupObject.setLANGUAGE(language);
		followupObject.setREPORT_VERSION(version_type);
		session.save(followupObject);

		try {
			session.flush();
		} catch (ConstraintViolationException e) {
			return false;
		} finally {
			session.close();
		}

		logger.info("Data inserted");
		return true;
	}

	@Override
	public List<GeneReportDataPojo> getListOfReportStatus(String startdate, String enddate, String language,
			String reportStatus, String version_type) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql = null;
		if (version_type.equalsIgnoreCase("v1")) {
			if (language.equalsIgnoreCase("Marathi")) {

				if (reportStatus.equalsIgnoreCase("Approved") || reportStatus.equalsIgnoreCase("Reject")) {
					query.append(
							"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHRD.REPORT_STATUS_M \"REPORT_STATUS\",IGFM.REASON_FOR_STATUS \"REASON_FOR_STATUS\",IGFM.RECORD_ID \"RECORD_ID\",GHRD.MEMBER_ID \"MEMBER_ID\","
									+ "IGFM.UPDATED_BY \"UPDATED_BY\",GHRD.ENG_REPORT_LOC \"ENG_REPORT_LOC\",GHRD.MAR_REPORT_LOC \"MAR_REPORT_LOC\",GHRD.HIN_REPORT_LOC \"HIN_REPORT_LOC\""
									+ " FROM IHP_GENE_HEALTH_PANEL_RESULT GHRD INNER JOIN IHP_GENE_FOLLOWUP_MASTER IGFM ON GHRD.barcode=IGFM.barcode WHERE ");
					query.append(
							"IGFM.RECORD_ID IN ((select max(IGFM.RECORD_ID)  from IHP_GENE_FOLLOWUP_MASTER IGFM group by IGFM.barcode)) AND GHRD.REPORT_STATUS_M ='"
									+ reportStatus
									+ "' AND IGFM.LANGUAGE ='Marathi' AND GHRD.DATE_OF_DATA_INSERT BETWEEN to_date('"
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

				} else {
					query.append(
							"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHRD.REPORT_STATUS_M \"REPORT_STATUS\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.UPDATED_BY \"UPDATED_BY\","
									+ "GHRD.ENG_REPORT_LOC \"ENG_REPORT_LOC\",GHRD.MAR_REPORT_LOC \"MAR_REPORT_LOC\",GHRD.HIN_REPORT_LOC \"HIN_REPORT_LOC\""
									+ " FROM IHP_GENE_HEALTH_PANEL_RESULT GHRD  WHERE ");
					query.append("GHRD.REPORT_STATUS_M is null AND GHRD.DATE_OF_DATA_INSERT BETWEEN to_date('"
							+ startdate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
							+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");
					sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
							.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
							.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
							.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
							.addScalar("REPORT_STATUS", Hibernate.STRING).addScalar("MEMBER_ID", Hibernate.STRING)
							.addScalar("UPDATED_BY", Hibernate.STRING).addScalar("ENG_REPORT_LOC", Hibernate.STRING)
							.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("HIN_REPORT_LOC", Hibernate.STRING)
							.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));

				}

				sql.setFetchSize(50);
			} else if (language.equalsIgnoreCase("Hindi")) {

				if (reportStatus.equalsIgnoreCase("Approved") || reportStatus.equalsIgnoreCase("Rejected")) {
					query.append(
							"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHRD.REPORT_STATUS_H \"REPORT_STATUS\",IGFM.REASON_FOR_STATUS \"REASON_FOR_STATUS\","
									+ "IGFM.RECORD_ID \"RECORD_ID\",GHRD.ENG_REPORT_LOC \"ENG_REPORT_LOC\",GHRD.MAR_REPORT_LOC \"MAR_REPORT_LOC\",GHRD.HIN_REPORT_LOC \"HIN_REPORT_LOC\""
									+ " FROM IHP_GENE_HEALTH_PANEL_RESULT GHRD INNER JOIN IHP_GENE_FOLLOWUP_MASTER IGFM ON GHRD.barcode=IGFM.barcode WHERE ");
					query.append(
							"IGFM.RECORD_ID IN ((select max(IGFM.RECORD_ID)  from IHP_GENE_FOLLOWUP_MASTER IGFM group by IGFM.barcode)) AND GHRD.REPORT_STATUS_H ='"
									+ reportStatus
									+ "' AND IGFM.LANGUAGE ='Hindi' AND GHRD.DATE_OF_DATA_INSERT BETWEEN to_date('"
									+ startdate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
									+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");
					sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
							.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
							.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
							.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
							.addScalar("REPORT_STATUS", Hibernate.STRING).addScalar("RECORD_ID", Hibernate.INTEGER)
							.addScalar("REASON_FOR_STATUS", Hibernate.STRING)
							.addScalar("ENG_REPORT_LOC", Hibernate.STRING).addScalar("MAR_REPORT_LOC", Hibernate.STRING)
							.addScalar("HIN_REPORT_LOC", Hibernate.STRING)
							.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));

				} else {
					query.append(
							"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\","
									+ "GHRD.REPORT_STATUS_H \"REPORT_STATUS\",GHRD.ENG_REPORT_LOC \"ENG_REPORT_LOC\",GHRD.MAR_REPORT_LOC \"MAR_REPORT_LOC\",GHRD.HIN_REPORT_LOC \"HIN_REPORT_LOC\""
									+ " FROM IHP_GENE_HEALTH_PANEL_RESULT GHRD  WHERE ");
					query.append("GHRD.REPORT_STATUS_H is null AND GHRD.DATE_OF_DATA_INSERT BETWEEN to_date('"
							+ startdate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
							+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");
					sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
							.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
							.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
							.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
							.addScalar("REPORT_STATUS", Hibernate.STRING).addScalar("ENG_REPORT_LOC", Hibernate.STRING)
							.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("HIN_REPORT_LOC", Hibernate.STRING)
							.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));

				}

				sql.setFetchSize(50);
			} else {
				if (reportStatus.equalsIgnoreCase("Approved") || reportStatus.equalsIgnoreCase("Reject")) {
					query.append(
							"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHRD.REPORT_STATUS \"REPORT_STATUS\",IGFM.REASON_FOR_STATUS \"REASON_FOR_STATUS\",IGFM.RECORD_ID \"RECORD_ID\",GHRD.MEMBER_ID \"MEMBER_ID\","
									+ "IGFM.UPDATED_BY \"UPDATED_BY\",GHRD.ENG_REPORT_LOC \"ENG_REPORT_LOC\",GHRD.MAR_REPORT_LOC \"MAR_REPORT_LOC\",GHRD.HIN_REPORT_LOC \"HIN_REPORT_LOC\""
									+ " FROM IHP_GENE_HEALTH_PANEL_RESULT GHRD INNER JOIN IHP_GENE_FOLLOWUP_MASTER IGFM ON GHRD.barcode=IGFM.barcode WHERE ");
					query.append(
							"IGFM.RECORD_ID IN ((select max(IGFM.RECORD_ID)  from IHP_GENE_FOLLOWUP_MASTER IGFM group by IGFM.barcode)) AND GHRD.REPORT_STATUS ='"
									+ reportStatus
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

				} else {
					query.append(
							"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHRD.REPORT_STATUS \"REPORT_STATUS\",GHRD.MEMBER_ID \"MEMBER_ID\","
									+ "GHRD.UPDATED_BY \"UPDATED_BY\",GHRD.ENG_REPORT_LOC \"ENG_REPORT_LOC\",GHRD.MAR_REPORT_LOC \"MAR_REPORT_LOC\",GHRD.HIN_REPORT_LOC \"HIN_REPORT_LOC\""
									+ " FROM IHP_GENE_HEALTH_PANEL_RESULT GHRD  WHERE ");
					query.append("GHRD.REPORT_STATUS is null AND GHRD.DATE_OF_DATA_INSERT BETWEEN to_date('" + startdate
							+ " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
							+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");
					sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
							.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
							.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
							.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
							.addScalar("REPORT_STATUS", Hibernate.STRING).addScalar("MEMBER_ID", Hibernate.STRING)
							.addScalar("UPDATED_BY", Hibernate.STRING).addScalar("ENG_REPORT_LOC", Hibernate.STRING)
							.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("HIN_REPORT_LOC", Hibernate.STRING)
							.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));

				}

				sql.setFetchSize(50);
			}
		} else if (version_type.equalsIgnoreCase("v2.2") || version_type.equalsIgnoreCase("v2.3")) {

			if (reportStatus.equalsIgnoreCase("Approved") || reportStatus.equalsIgnoreCase("Reject")) {
				query.append(
						"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHRD.REPORT_STATUS \"REPORT_STATUS\",IGFM.REASON_FOR_STATUS \"REASON_FOR_STATUS\",IGFM.RECORD_ID \"RECORD_ID\",GHRD.MEMBER_ID \"MEMBER_ID\","
								+ "IGFM.UPDATED_BY \"UPDATED_BY\",GHRD.ENG_REPORT_LOC \"ENG_REPORT_LOC\""
								+ " FROM IHP_GENE_NUTRI_RESULT_2 GHRD INNER JOIN IHP_GENE_FOLLOWUP_MASTER IGFM ON GHRD.barcode=IGFM.barcode WHERE ");
				query.append(
						"IGFM.RECORD_ID IN ((select max(IGFM.RECORD_ID)  from IHP_GENE_FOLLOWUP_MASTER IGFM group by IGFM.barcode)) AND GHRD.REPORT_STATUS ='"
								+ reportStatus + "' AND IGFM.LANGUAGE ='" + language + "' AND GHRD.REPORT_VERSION ='"
								+ version_type + "' AND GHRD.DATE_OF_DATA_INSERT BETWEEN to_date('" + startdate
								+ " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
								+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
						.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
						.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
						.addScalar("REPORT_STATUS", Hibernate.STRING).addScalar("RECORD_ID", Hibernate.INTEGER)
						.addScalar("REASON_FOR_STATUS", Hibernate.STRING).addScalar("MEMBER_ID", Hibernate.STRING)
						.addScalar("UPDATED_BY", Hibernate.STRING).addScalar("ENG_REPORT_LOC", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
			} else {

				query.append(
						"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHRD.REPORT_STATUS \"REPORT_STATUS\",GHRD.MEMBER_ID \"MEMBER_ID\","
								+ "GHRD.UPDATED_BY \"UPDATED_BY\",GHRD.ENG_REPORT_LOC \"ENG_REPORT_LOC\""
								+ " FROM IHP_GENE_NUTRI_RESULT_2 GHRD  WHERE ");
				query.append("GHRD.REPORT_STATUS is null AND GHRD.REPORT_VERSION ='" + version_type
						+ "' AND GHRD.LANGUAGE ='" + language + "' AND GHRD.DATE_OF_DATA_INSERT BETWEEN to_date('"
						+ startdate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
						+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");

				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
						.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
						.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
						.addScalar("REPORT_STATUS", Hibernate.STRING).addScalar("MEMBER_ID", Hibernate.STRING)
						.addScalar("UPDATED_BY", Hibernate.STRING).addScalar("ENG_REPORT_LOC", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));

			}

		} else {
			if (reportStatus.equalsIgnoreCase("Approved") || reportStatus.equalsIgnoreCase("Reject")) {

				if (language.equalsIgnoreCase("Marathi")) {
					query.append(
							"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHRD.REPORT_STATUS_M \"REPORT_STATUS\",IGFM.REASON_FOR_STATUS \"REASON_FOR_STATUS\",IGFM.RECORD_ID \"RECORD_ID\",GHRD.MEMBER_ID \"MEMBER_ID\","
									+ "IGFM.UPDATED_BY \"UPDATED_BY\",GHRD.MAR_REPORT_LOC \"ENG_REPORT_LOC\""
									+ " FROM IHP_GENE_HEALTH_RESULT_2 GHRD INNER JOIN IHP_GENE_FOLLOWUP_MASTER IGFM ON GHRD.barcode=IGFM.barcode WHERE ");

					query.append(

							"IGFM.RECORD_ID IN ((select max(IGFM.RECORD_ID)  from IHP_GENE_FOLLOWUP_MASTER IGFM group by IGFM.barcode)) AND GHRD.REPORT_STATUS_M ='"
									+ reportStatus + "' AND IGFM.LANGUAGE ='" + language
									+ "' AND GHRD.REPORT_VERSION ='" + version_type
									+ "' AND GHRD.DATE_OF_DATA_INSERT BETWEEN to_date('" + startdate
									+ " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
									+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");
				} else {
					query.append(
							"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHRD.REPORT_STATUS \"REPORT_STATUS\",IGFM.REASON_FOR_STATUS \"REASON_FOR_STATUS\",IGFM.RECORD_ID \"RECORD_ID\",GHRD.MEMBER_ID \"MEMBER_ID\","
									+ "IGFM.UPDATED_BY \"UPDATED_BY\",GHRD.ENG_REPORT_LOC \"ENG_REPORT_LOC\""
									+ " FROM IHP_GENE_HEALTH_RESULT_2 GHRD INNER JOIN IHP_GENE_FOLLOWUP_MASTER IGFM ON GHRD.barcode=IGFM.barcode WHERE ");

					query.append(

							"IGFM.RECORD_ID IN ((select max(IGFM.RECORD_ID)  from IHP_GENE_FOLLOWUP_MASTER IGFM group by IGFM.barcode)) AND GHRD.REPORT_STATUS ='"
									+ reportStatus + "' AND IGFM.LANGUAGE ='" + language
									+ "' AND GHRD.REPORT_VERSION ='" + version_type
									+ "' AND GHRD.DATE_OF_DATA_INSERT BETWEEN to_date('" + startdate
									+ " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
									+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");
				}
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
						.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
						.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
						.addScalar("REPORT_STATUS", Hibernate.STRING).addScalar("RECORD_ID", Hibernate.INTEGER)
						.addScalar("REASON_FOR_STATUS", Hibernate.STRING).addScalar("MEMBER_ID", Hibernate.STRING)
						.addScalar("UPDATED_BY", Hibernate.STRING).addScalar("ENG_REPORT_LOC", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));

			} else {
				if (language.equalsIgnoreCase("Marathi")) {
					query.append(
							"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHRD.REPORT_STATUS_M \"REPORT_STATUS\",GHRD.MEMBER_ID \"MEMBER_ID\","
									+ "GHRD.UPDATED_BY \"UPDATED_BY\",GHRD.MAR_REPORT_LOC \"ENG_REPORT_LOC\""
									+ " FROM IHP_GENE_HEALTH_RESULT_2 GHRD  WHERE GHRD.LANGUAGE ='" + language
									+ "' AND  ");
					query.append("GHRD.REPORT_STATUS_M is null AND GHRD.REPORT_VERSION ='" + version_type
							+ "' AND GHRD.DATE_OF_DATA_INSERT BETWEEN to_date('" + startdate
							+ " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
							+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");
				} else {
					query.append(
							"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHRD.REPORT_STATUS \"REPORT_STATUS\",GHRD.MEMBER_ID \"MEMBER_ID\","
									+ "GHRD.UPDATED_BY \"UPDATED_BY\",GHRD.ENG_REPORT_LOC \"ENG_REPORT_LOC\""
									+ " FROM IHP_GENE_HEALTH_RESULT_2 GHRD  WHERE GHRD.LANGUAGE ='" + language
									+ "' AND  ");
					query.append("GHRD.REPORT_STATUS is null AND GHRD.REPORT_VERSION ='" + version_type
							+ "' AND GHRD.DATE_OF_DATA_INSERT BETWEEN to_date('" + startdate
							+ " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
							+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");
				}
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
						.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
						.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
						.addScalar("REPORT_STATUS", Hibernate.STRING).addScalar("MEMBER_ID", Hibernate.STRING)
						.addScalar("UPDATED_BY", Hibernate.STRING).addScalar("ENG_REPORT_LOC", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
			}
		}
		@SuppressWarnings("unchecked")
		List<GeneReportDataPojo> AllGeneticsData = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return AllGeneticsData;
	}

	@Override
	public String getReportStatus(String barcodeno, String language, String version_type) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = null;
		if (version_type.equalsIgnoreCase("v1")) {
			if (language.equalsIgnoreCase("English")) {
				query = session.createSQLQuery(
						"select distinct(REPORT_STATUS) from IHP_GENE_HEALTH_PANEL_RESULT where barcode='" + barcodeno
								+ "'");
			} else if (language.equalsIgnoreCase("Marathi")) {
				query = session.createSQLQuery(
						"select distinct(REPORT_STATUS_M) from IHP_GENE_HEALTH_PANEL_RESULT where barcode='" + barcodeno
								+ "'");
			} else if (language.equalsIgnoreCase("Hindi")) {
				query = session.createSQLQuery(
						"select distinct(REPORT_STATUS_H) from IHP_GENE_HEALTH_PANEL_RESULT where barcode='" + barcodeno
								+ "'");
			}
		} else if (version_type.equalsIgnoreCase("v2.2") || version_type.equalsIgnoreCase("v2.3")) {
			if (language.equalsIgnoreCase("English")) {
				query = session
						.createSQLQuery("select distinct(REPORT_STATUS) from IHP_GENE_NUTRI_RESULT_2 where barcode='"
								+ barcodeno + "'  AND REPORT_VERSION='" + version_type + "'");
			} else {
				query = session
						.createSQLQuery("select distinct(REPORT_STATUS_M) from IHP_GENE_NUTRI_RESULT_2 where barcode='"
								+ barcodeno + "'  AND REPORT_VERSION='" + version_type + "'");

			}
		} else {
			if (language.equalsIgnoreCase("English")) {
				query = session
						.createSQLQuery("select distinct(REPORT_STATUS) from IHP_GENE_HEALTH_RESULT_2 where barcode='"
								+ barcodeno + "'  AND REPORT_VERSION='" + version_type + "'");
			} else if (language.equalsIgnoreCase("Hindi")) {
				query = session
						.createSQLQuery("select distinct(REPORT_STATUS_H) from IHP_GENE_HEALTH_RESULT_2 where barcode='"
								+ barcodeno + "'  AND REPORT_VERSION='" + version_type + "'");
			} else {
				query = session
						.createSQLQuery("select distinct(REPORT_STATUS_M) from IHP_GENE_HEALTH_RESULT_2 where barcode='"
								+ barcodeno + "' AND REPORT_VERSION='" + version_type + "'");
				;
			}
		}
		String result = (String) query.uniqueResult();
		session.flush();
		tx.commit();
		session.close();
		return result;
	}

	@Override
	public boolean UpdateFileSendStatus(String barcodeno, String language, String version_type) {
		String hql = "";
		Session session = sessionFactory.openSession();
		if (version_type.equalsIgnoreCase("v1")) {

			if (language.equals("Marathi")) {
				hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set FILE_SEND_STATUS='Send', DATE_OF_FILE_SEND_STATUS_M=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'";
			} else if (language.equals("English")) {
				hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set FILE_SEND_STATUS='Send', DATE_OF_FILE_SEND_STATUS=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'";
			} else if (language.equals("Hindi")) {
				hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set FILE_SEND_STATUS_H='Send', DATE_OF_FILE_SEND_STATUS_H=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'";
			} else {
				hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set FILE_SEND_STATUS='Send', DATE_OF_FILE_SEND_STATUS=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'";
			}

		} else if (version_type.equalsIgnoreCase("v2.2") || version_type.equalsIgnoreCase("v2.3")) {
			if (language.equals("Marathi")) {
				hql = "UPDATE IHP_GENE_NUTRI_RESULT_2 set FILE_SEND_STATUS_M='Send', DATE_OF_FILE_SEND_STATUS_M=systimestamp WHERE BARCODE ='"
						+ barcodeno + "' AND REPORT_VERSION='" + version_type + "'";

			} else {
				hql = "UPDATE IHP_GENE_NUTRI_RESULT_2 set FILE_SEND_STATUS='Send', DATE_OF_FILE_SEND_STATUS=systimestamp WHERE BARCODE ='"
						+ barcodeno + "' AND REPORT_VERSION='" + version_type + "'";
			}
		} else {
			if (language.equals("Marathi")) {
				hql = "UPDATE IHP_GENE_HEALTH_RESULT_2 set FILE_SEND_STATUS_M='Send', DATE_OF_FILE_SEND_STATUS_M=systimestamp WHERE BARCODE ='"
						+ barcodeno + "' AND REPORT_VERSION='" + version_type + "'";
			} else if (language.equals("English")) {
				hql = "UPDATE IHP_GENE_HEALTH_RESULT_2 set FILE_SEND_STATUS='Send', DATE_OF_FILE_SEND_STATUS=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'AND REPORT_VERSION='" + version_type + "'";
			} else {
				hql = "UPDATE IHP_GENE_HEALTH_RESULT_2 set FILE_SEND_STATUS_H='Send', DATE_OF_FILE_SEND_STATUS_H=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'AND REPORT_VERSION='" + version_type + "'";

			}
		}

		Query query = session.createSQLQuery(hql);
		int result = query.executeUpdate();
		session.close();
		return true;
	}

	@Override
	public boolean updateEhrStatus(String barcodeno, String ehrId, String visitId, String reportId, String msg,
			String language) {

		String hql = null;
		Query query = null;
		Session session = sessionFactory.openSession();
		if (language.equals("English")) {
			hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set EHR_EHR_ID ='" + ehrId + "', EHR_VISITID ='" + visitId
					+ "', EHR_REPORT_ID ='" + reportId + "',EHR_MESSAGE='" + msg + "' WHERE BARCODE ='" + barcodeno
					+ "'";
		} else if (language.equals("Marathi")) {
			hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set EHR_EHR_ID_M ='" + ehrId + "', EHR_VISITID_M ='" + visitId
					+ "', EHR_REPORT_ID_M ='" + reportId + "',EHR_MESSAGE_M='" + msg + "'  WHERE BARCODE ='" + barcodeno
					+ "'";
		}
		query = session.createSQLQuery(hql);
		int result = query.executeUpdate();
		session.close();
		return true;
	}

	@Override
	public List<GeneCounselingSummaryStaticDataPojo> getListOfCounselingSummaryData() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria helathCriteria = session.createCriteria(GeneCounselingSummaryStaticDataPojo.class);
		@SuppressWarnings("unchecked")
		List<GeneCounselingSummaryStaticDataPojo> listofCounselingSummaryStaticData = helathCriteria.list();
		tx.commit();
		session.close();
		return listofCounselingSummaryStaticData;
	}

	@Override
	public List<GeneCounselingSummaryStaticDataPojo> getlistOfDiseaseRisk(String beneficary_id, String version_type) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		if (version_type.equalsIgnoreCase("V1")) {
			query.append(
					"select IGHPR.RISK_CATEGORY \"created_by\",IGHPR.PHENOTYPE \"disease\",IGCSM.ASSOCIATED_RISK_FACTORS \"associated_risk_factors\",IGCSM.SURVEILLANCE \"survelliance_strategey\" from ihp_gene_health_panel_result IGHPR  inner join ihp_gene_couns_summary_master IGCSM on IGHPR.PHENOTYPE=IGCSM.DISEASE where ");
			query.append("IGHPR.beneficary_id='" + beneficary_id + "' AND IGCSM.REPORT_VERSION='" + version_type
					+ "' AND IGHPR.risk_category IN('High Risk','Medium Risk')");
		} else if (version_type.equalsIgnoreCase("v2")) {
			query.append(
					"select IGHPR.RISK_CATEGORY \"created_by\",IGHPR.DISEASES \"disease\",IGCSM.ASSOCIATED_RISK_FACTORS \"associated_risk_factors\",IGCSM.SURVEILLANCE \"survelliance_strategey\" from IHP_GENE_HEALTH_RESULT_2 IGHPR  inner join ihp_gene_couns_summary_master IGCSM on IGHPR.DISEASES=IGCSM.DISEASE where ");
			query.append("IGHPR.beneficary_id='" + beneficary_id + "' AND IGCSM.REPORT_VERSION='" + version_type
					+ "' AND IGHPR.REPORT_VERSION='" + version_type
					+ "' AND IGHPR.risk_category IN('High') AND IGCSM.GENDER = ( select distinct(GENDER) from IHP_GENE_HEALTH_RESULT_2 where beneficary_id='"
					+ beneficary_id + "' AND REPORT_VERSION='" + version_type + "' )");
		} else {
			query.append(
					"select IGHPR.RISK_CATEGORY \"created_by\",IGHPR.DISEASES \"disease\",IGCSM.ASSOCIATED_RISK_FACTORS \"associated_risk_factors\",IGCSM.SURVEILLANCE \"survelliance_strategey\" from IHP_GENE_HEALTH_RESULT_2 IGHPR  inner join ihp_gene_couns_summary_master IGCSM on IGHPR.DISEASES=IGCSM.DISEASE where ");
			query.append("IGHPR.beneficary_id='" + beneficary_id
					+ "' AND IGCSM.REPORT_VERSION='v2' AND IGHPR.REPORT_VERSION='v2' AND IGHPR.risk_category IN('High') AND IGCSM.GENDER = ( select distinct(GENDER) from IHP_GENE_HEALTH_RESULT_2 where beneficary_id='"
					+ beneficary_id + "' AND REPORT_VERSION='v2' )");

		}
		Query sql = session.createSQLQuery(query.toString()).addScalar("created_by", Hibernate.STRING)
				.addScalar("disease", Hibernate.STRING).addScalar("associated_risk_factors", Hibernate.STRING)
				.addScalar("survelliance_strategey", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(GeneCounselingSummaryStaticDataPojo.class));

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<GeneCounselingSummaryStaticDataPojo> AllRiskDiseaseData = (List<GeneCounselingSummaryStaticDataPojo>) sql
				.list();
		session.close();
		return AllRiskDiseaseData;
	}

	@Override
	public boolean sendPatientFamilyDetails(String beneficary_id, String familyObjects, String version_type) {

		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		GeneCounselingFamilyStaticDataPojo familyDataObject = new GeneCounselingFamilyStaticDataPojo();
		try {
			JSONArray jsonArray = new JSONArray(familyObjects);
			int count = jsonArray.length();
			for (int i = 0; i < count; i++) {
				Session session = sessionFactory.openSession();
				JSONObject jsonObject = jsonArray.getJSONObject(i);
				if (jsonObject.length() == 1
						&& jsonObject.get("Disease").toString().equalsIgnoreCase("No significant family history")) {
					familyDataObject.setRelation("No Data");
					familyDataObject.setAge("00");
				} else {
					familyDataObject.setRelation(jsonObject.get("Relation").toString());
					familyDataObject.setAge(jsonObject.get("age").toString());

				}
				familyDataObject.setDisease(jsonObject.get("Disease").toString());
				familyDataObject.setBeneficary_id(beneficary_id.toString());
				familyDataObject.setCreated_by(username);
				familyDataObject.setCreation_date(new Date());
				familyDataObject.setReport_version(version_type.toString());
				session.save(familyDataObject);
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

	@Override
	public boolean sendPatientDiseaseDetails(String beneficary_id, String HealthHighRiskDiseaseObjects,
			String version_type) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		GeneCounselingDiseaseStaticDataPojo diseaseDataObject = new GeneCounselingDiseaseStaticDataPojo();
		boolean op = false;
		try {
			JSONArray jsonArray = new JSONArray(HealthHighRiskDiseaseObjects);
			int count = jsonArray.length();
			for (int i = 0; i < count; i++) {
				Session session = sessionFactory.openSession();
				JSONObject jsonObject = jsonArray.getJSONObject(i);
				diseaseDataObject.setBeneficary_id(beneficary_id.toString());
				diseaseDataObject.setDisease(jsonObject.get("disease").toString());
				diseaseDataObject.setAssociated_risk_factors(jsonObject.get("associated_risk_factors").toString());
				diseaseDataObject.setSurvelliance_strategey(jsonObject.get("survelliance_strategey").toString());
				diseaseDataObject.setRisk_level(jsonObject.get("risk_level").toString());
				diseaseDataObject.setCreated_by(username);
				diseaseDataObject.setCreation_date(new Date());
				diseaseDataObject.setReport_version(version_type);
				session.save(diseaseDataObject);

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
			return false;
		}
		return true;
	}

	@Override
	public boolean sendSummarydata(String beneficary_id, String significant_clinical_history,
			String nutrition_and_fitness, String additional_remarks, String version_type,
			String nutrition_and_fitness_add) {

		Session session = sessionFactory.openSession();
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		GeneCounselingSummaryReportDataPojo SummaryReportObject = new GeneCounselingSummaryReportDataPojo();
		SummaryReportObject.setBeneficary_id(beneficary_id.toString());
		SummaryReportObject.setSignificant_clinical_history(significant_clinical_history);
		SummaryReportObject.setNutrition_and_fitness(nutrition_and_fitness);
		SummaryReportObject.setAddtional_remarks(additional_remarks);
		SummaryReportObject.setCreated_by(username);
		SummaryReportObject.setCreation_date(new Date());
		SummaryReportObject.setReport_version(version_type);
		SummaryReportObject.setNutrition_and_fitness_add(nutrition_and_fitness_add);
		session.save(SummaryReportObject);

		try {
			session.flush();
		} catch (ConstraintViolationException e) {
			return false;
		} finally {
			session.close();
		}

		logger.info("Send Summary ");
		return true;
	}

	@Override
	public List<GeneSummaryReportPojo> getSummaryReportData(String beneficary_id, String version_type) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		String Dept = user.getDepartment();
		if (version_type.equalsIgnoreCase("v1")) {
			query.append(
					"select distinct(IGHPR.barcode) \"barcode\",IGHPR.beneficary_id \"beneficary_id\",IGHPR.ehr_id \"ehr_id\",IGHPR.visit_id \"visit_id\",IGHPR.name \"name\",IGHPR.age \"age\",IGHPR.gender \"gender\", to_char(IGCSD.NUTRITION_AND_FITNESS ) \"nutrition_and_fitness\",to_char(IGCSD.ADDITIONAL_REMARKS) \"addtional_remarks\",to_char(IGCSD.SIGNIFICANT_CLINICAL_HISTORY) \"significant_clinical_history\" ,IGCSD.created_by\"created_by\" , IGCSD.examine_by\"examine_by\",IGHPR.MEMBER_ID \"member_id\",IGHPR.REPORT_VERSION \"report_version\",to_char(IGCSD.NUTRITION_AND_FITNESS_ADD) \"nutrition_and_fitness_add\",IGCSD.report_path\"report_path\" from ihp_gene_health_panel_result IGHPR  inner join IHP_GENE_COUNS_SUMMARY_DATA IGCSD on IGHPR.beneficary_id= IGCSD.BENEFICARY_ID AND IGHPR.REPORT_VERSION=IGCSD.REPORT_VERSION  where ");
		} else if (version_type.equalsIgnoreCase("v2")) {
			query.append(
					"select distinct(IGHPR.barcode) \"barcode\",IGHPR.beneficary_id \"beneficary_id\",IGHPR.ehr_id \"ehr_id\",IGHPR.visit_id \"visit_id\",IGHPR.name \"name\",IGHPR.age \"age\",IGHPR.gender \"gender\", to_char(IGCSD.NUTRITION_AND_FITNESS ) \"nutrition_and_fitness\",to_char(IGCSD.ADDITIONAL_REMARKS) \"addtional_remarks\",to_char(IGCSD.SIGNIFICANT_CLINICAL_HISTORY) \"significant_clinical_history\" ,IGCSD.created_by\"created_by\" , IGCSD.examine_by\"examine_by\",IGHPR.MEMBER_ID \"member_id\",IGHPR.REPORT_VERSION \"report_version\",to_char(IGCSD.NUTRITION_AND_FITNESS_ADD) \"nutrition_and_fitness_add\" ,IGCSD.report_path\"report_path\" from IHP_GENE_HEALTH_RESULT_2 IGHPR  inner join IHP_GENE_COUNS_SUMMARY_DATA IGCSD on IGHPR.beneficary_id= IGCSD.BENEFICARY_ID  AND IGHPR.REPORT_VERSION=IGCSD.REPORT_VERSION where ");

		} else {
			query.append(
					"select distinct(IGHPR.barcode) \"barcode\",IGHPR.beneficary_id \"beneficary_id\",IGHPR.ehr_id \"ehr_id\",IGHPR.visit_id \"visit_id\",IGHPR.name \"name\",IGHPR.age \"age\",IGHPR.gender \"gender\", to_char(IGCSD.NUTRITION_AND_FITNESS ) \"nutrition_and_fitness\",to_char(IGCSD.ADDITIONAL_REMARKS) \"addtional_remarks\",to_char(IGCSD.SIGNIFICANT_CLINICAL_HISTORY) \"significant_clinical_history\" ,IGCSD.created_by\"created_by\" , IGCSD.examine_by\"examine_by\",IGHPR.MEMBER_ID \"member_id\",IGHPR.REPORT_VERSION \"report_version\",to_char(IGCSD.NUTRITION_AND_FITNESS_ADD) \"nutrition_and_fitness_add\" ,IGCSD.report_path\"report_path\" from IHP_GENE_NUTRI_RESULT_2 IGHPR  inner join IHP_GENE_COUNS_SUMMARY_DATA IGCSD on IGHPR.beneficary_id= IGCSD.BENEFICARY_ID  AND IGHPR.REPORT_VERSION=IGCSD.REPORT_VERSION where ");

		}
		query.append("IGHPR.REPORT_VERSION='" + version_type + "' AND ");
		/*
		 * if ((Dept.equalsIgnoreCase("GENETICS_PHYSICIAN") ||
		 * (Dept.equalsIgnoreCase("GENETICS")))) { query.append("IGCSD.CREATED_BY='" +
		 * username + "' and "); }
		 */
		query.append("IGHPR.beneficary_id='" + beneficary_id + "'");
		Query sql = session.createSQLQuery(query.toString()).addScalar("barcode", Hibernate.STRING)
				.addScalar("beneficary_id", Hibernate.STRING).addScalar("ehr_id", Hibernate.STRING)
				.addScalar("visit_id", Hibernate.STRING).addScalar("name", Hibernate.STRING)
				.addScalar("age", Hibernate.INTEGER).addScalar("gender", Hibernate.STRING)
				.addScalar("nutrition_and_fitness", Hibernate.STRING).addScalar("addtional_remarks", Hibernate.STRING)
				.addScalar("significant_clinical_history", Hibernate.STRING).addScalar("created_by", Hibernate.STRING)
				.addScalar("examine_by", Hibernate.STRING).addScalar("member_id", Hibernate.STRING)
				.addScalar("report_version", Hibernate.STRING).addScalar("nutrition_and_fitness_add", Hibernate.STRING)
				.addScalar("report_path", Hibernate.STRING)

				.setResultTransformer(Transformers.aliasToBean(GeneSummaryReportPojo.class));

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<GeneSummaryReportPojo> AllSummaryData = (List<GeneSummaryReportPojo>) sql.list();
		session.close();
		return AllSummaryData;
	}

	@Override
	public List<GeneSummaryReportPojo> getDiseaseDetailsOfPatient(String beneficary_id, String version_type) {
		List<GeneSummaryReportPojo> diseasedata = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		query.append(
				"select BENEFICARY_ID as beneficary_id,DISEASE as disease,ASSOCIATED_RISK_FACTORS  as associated_risk_factors,SURVEILLANCE as survelliance_strategey ,RISK_LEVEL as risk_level from IHP_GENE_CUST_DISEASE_DTL where BENEFICARY_ID='"
						+ beneficary_id + "' AND REPORT_VERSION='" + version_type + "'");
		Query sql = session.createSQLQuery(query.toString()).addScalar("beneficary_id", Hibernate.STRING)
				.addScalar("disease", Hibernate.STRING).addScalar("associated_risk_factors", Hibernate.STRING)
				.addScalar("survelliance_strategey", Hibernate.STRING).addScalar("risk_level", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(GeneSummaryReportPojo.class));
		diseasedata = (List<GeneSummaryReportPojo>) sql.list();
		session.close();
		return diseasedata;
	}

	@Override
	public List<GeneSummaryReportPojo> getFamilyDetailsOfPatient(String beneficary_id, String version_type) {
		List<GeneSummaryReportPojo> familydata = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		query.append(
				"select BENEFICARY_ID as beneficary_id,RELATION as Relation ,DISEASE_LIST as Diseaselist,AGE_AT_DIAGNOSISI as age_of_relative from IHP_GENE_CUSTOMER_FAMILY_DATA where BENEFICARY_ID='"
						+ beneficary_id + "' AND REPORT_VERSION='" + version_type + "'");
		Query sql = session.createSQLQuery(query.toString()).addScalar("beneficary_id", Hibernate.STRING)
				.addScalar("Diseaselist", Hibernate.STRING).addScalar("Relation", Hibernate.STRING)
				.addScalar("age_of_relative", Hibernate.INTEGER)
				.setResultTransformer(Transformers.aliasToBean(GeneSummaryReportPojo.class));
		familydata = (List<GeneSummaryReportPojo>) sql.list();
		session.close();
		return familydata;
	}

	@Override
	public String checkSummaryReportExistence(String beneficary_id, String version_type) {
		Session session = sessionFactory.openSession();
		Query query = null;

		query = session
				.createSQLQuery("select count(BENEFICARY_ID) from IHP_GENE_COUNS_SUMMARY_DATA where BENEFICARY_ID='"
						+ beneficary_id + "' AND REPORT_VERSION='" + version_type + "'");

		List<Integer> totalCount = query.list();
		session.close();
		if (Integer.parseInt("" + totalCount.get(0)) == 1) {
			return "True";
		} else {
			return "False";
		}

	}

	@Override
	public boolean sendPatientFamilyDetailsforHistory(String beneficary_id, String familyObjects, String version_type) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		GeneCounselingFamilyFollowupPojo familyfollowupDataObject = new GeneCounselingFamilyFollowupPojo();

		try {
			JSONArray jsonArray = new JSONArray(familyObjects);
			int count = jsonArray.length();
			for (int i = 0; i < count; i++) {
				Session session = sessionFactory.openSession();
				JSONObject jsonObject = jsonArray.getJSONObject(i);

				familyfollowupDataObject.setBeneficary_id(beneficary_id.toString());
				familyfollowupDataObject.setRelation(jsonObject.get("Relation").toString());
				familyfollowupDataObject.setDisease(jsonObject.get("Disease").toString());
				familyfollowupDataObject.setAge(jsonObject.get("age").toString());
				familyfollowupDataObject.setUpdated_by(username);
				familyfollowupDataObject.setModified_date(new Date());
				familyfollowupDataObject.setReport_version(version_type.toString());
				session.save(familyfollowupDataObject);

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

	@Override
	public boolean sendPatientDiseaseDetailsforHistory(String beneficary_id, String healthHighRiskDiseaseObjects,
			String version_type) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		GeneCounselingDiseaseFollowupPojo diseaseFollowupDataObject = new GeneCounselingDiseaseFollowupPojo();

		try {
			JSONArray jsonArray = new JSONArray(healthHighRiskDiseaseObjects);

			int count = jsonArray.length();
			for (int i = 0; i < count; i++) {
				Session session = sessionFactory.openSession();
				JSONObject jsonObject = jsonArray.getJSONObject(i);

				diseaseFollowupDataObject.setBeneficary_id(beneficary_id.toString());
				diseaseFollowupDataObject.setDisease(jsonObject.get("disease").toString());
				diseaseFollowupDataObject
						.setAssociated_risk_factors(jsonObject.get("associated_risk_factors").toString());
				diseaseFollowupDataObject
						.setSurvelliance_strategey(jsonObject.get("survelliance_strategey").toString());
				diseaseFollowupDataObject.setRisk_level(jsonObject.get("risk_level").toString());
				diseaseFollowupDataObject.setUpdated_by(username);
				diseaseFollowupDataObject.setModified_date(new Date());
				diseaseFollowupDataObject.setReport_version(version_type.toString());
				session.save(diseaseFollowupDataObject);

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

	@Override
	public boolean sendSummarydataforHistory(String beneficary_id, String significant_clinical_history,
			String nutrition_and_fitness, String additional_remarks, String version_type,
			String nutrition_and_fitness_add) {
		Session session = sessionFactory.openSession();
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		GeneCounselingSummaryReportFollowupPojo SummaryReportFolpObject = new GeneCounselingSummaryReportFollowupPojo();
		SummaryReportFolpObject.setBeneficary_id(beneficary_id.toString());
		SummaryReportFolpObject.setSignificant_clinical_history(significant_clinical_history);
		SummaryReportFolpObject.setNutrition_and_fitness(nutrition_and_fitness);
		SummaryReportFolpObject.setAddtional_remarks(additional_remarks);
		SummaryReportFolpObject.setUpdated_by(username);
		SummaryReportFolpObject.setModified_date(new Date());
		SummaryReportFolpObject.setReport_version(version_type.toString());
		session.save(SummaryReportFolpObject);

		try {
			session.flush();
		} catch (ConstraintViolationException e) {
			return false;
		} finally {
			session.close();
		}

		logger.info("Data inserted summary followup");
		return true;
	}

	@Override
	public boolean UpdatePatientFamilyDetails(String beneficary_id, String familyObjects, String version_type) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		GeneCounselingFamilyStaticDataPojo familyDataObject = new GeneCounselingFamilyStaticDataPojo();
		Session session = sessionFactory.openSession();// iterate through jsonArray
		Transaction tx = session.beginTransaction();
		Query query = session.createSQLQuery("DELETE FROM IHP_GENE_CUSTOMER_FAMILY_DATA WHERE BENEFICARY_ID='"
				+ beneficary_id.toString() + "' AND REPORT_VERSION='" + version_type + "'");
		int result = query.executeUpdate();
		session.flush();
		tx.commit();
		session.close();
		if (result > 0) {
			boolean res = sendPatientFamilyDetails(beneficary_id, familyObjects, version_type);
			return res;
		} else {
			return false;
		}

	}

	@Override
	public boolean UpdatePatientDiseaseDetails(String beneficary_id, String healthHighRiskDiseaseObjects,
			String version_type) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		GeneCounselingDiseaseFollowupPojo diseaseFollowupDataObject = new GeneCounselingDiseaseFollowupPojo();

		try {
			JSONArray jsonArray = new JSONArray(healthHighRiskDiseaseObjects);
			int count = jsonArray.length(); // get totalCount of all jsonObjects
			Session session = sessionFactory.openSession();
			int result = 0;
			for (int i = 0; i < count; i++) {

				JSONObject jsonObject = jsonArray.getJSONObject(i);
				String disease = null;
				String associated_risk_factors = null;
				String survelliance_strategey = null;
				if (jsonObject.get("disease").toString().contains("'")) {
					disease = jsonObject.get("disease").toString().replace("'", "''");

				} else {
					disease = jsonObject.get("disease").toString();
				}
				if (jsonObject.get("associated_risk_factors").toString().contains("'")) {
					associated_risk_factors = jsonObject.get("associated_risk_factors").toString().replace("'", "''");

				} else {
					associated_risk_factors = jsonObject.get("associated_risk_factors").toString();
				}
				if (jsonObject.get("survelliance_strategey").toString().contains("'")) {
					survelliance_strategey = jsonObject.get("survelliance_strategey").toString().replace("'", "''");

				} else {
					survelliance_strategey = jsonObject.get("survelliance_strategey").toString();
				}
				diseaseFollowupDataObject.setBeneficary_id(beneficary_id.toString());
				diseaseFollowupDataObject.setDisease(disease);
				diseaseFollowupDataObject.setAssociated_risk_factors(associated_risk_factors);
				diseaseFollowupDataObject.setSurvelliance_strategey(survelliance_strategey);
				diseaseFollowupDataObject.setRisk_level(jsonObject.get("risk_level").toString());
				diseaseFollowupDataObject.setUpdated_by(username);
				diseaseFollowupDataObject.setModified_date(new Date());
				diseaseFollowupDataObject.setReport_version(version_type.toString());
				String hql = "UPDATE IHP_GENE_CUST_DISEASE_DTL set ASSOCIATED_RISK_FACTORS ='" + associated_risk_factors
						+ "', SURVEILLANCE ='" + survelliance_strategey + "' , UPDATED_BY ='" + username
						+ "', MODIFIED_DATE = SYSDATE WHERE BENEFICARY_ID ='" + beneficary_id.toString()
						+ "' and DISEASE='" + disease + "'and REPORT_VERSION='" + version_type + "'";
				Query query = session.createSQLQuery(hql);
				result = query.executeUpdate();

			}
			session.close();
			if (result > 0) {
				return true;
			} else {
				return false;
			}
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return true;
	}

	@Override
	public boolean UpdateSummarydataforHistory(String beneficary_id, String significant_clinical_history,
			String nutrition_and_fitness, String additional_remarks, String version_type,
			String nutrition_and_fitness_add) {

		Session session = sessionFactory.openSession();
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		String hql = "UPDATE IHP_GENE_COUNS_SUMMARY_DATA set SIGNIFICANT_CLINICAL_HISTORY ='"
				+ significant_clinical_history + "', NUTRITION_AND_FITNESS ='" + nutrition_and_fitness
				+ "',ADDITIONAL_REMARKS ='" + additional_remarks + "', UPDATED_BY ='" + username
				+ "', MODIFIED_DATE =SYSDATE , NUTRITION_AND_FITNESS_ADD='" + nutrition_and_fitness_add
				+ "' WHERE BENEFICARY_ID ='" + beneficary_id.toString() + "' and REPORT_VERSION='" + version_type + "'";

		Query query = session.createSQLQuery(hql);
		int result = query.executeUpdate();
		session.close();
		return true;
	}

	@Override
	public List<GeneSummaryReportPojo> getSummaryReportStatus(String beneficary_id, String version_type) {
		List<GeneSummaryReportPojo> listData = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		query.append(
				"select PHYSICIAN_STATUS as physician_comment,summary_report_send_status as summary_report_send_status from IHP_GENE_COUNS_SUMMARY_DATA where BENEFICARY_ID='"
						+ beneficary_id + "' AND REPORT_VERSION='" + version_type + "'");
		Query sql = session.createSQLQuery(query.toString()).addScalar("physician_comment", Hibernate.STRING)
				.addScalar("summary_report_send_status", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(GeneSummaryReportPojo.class));
		listData = (List<GeneSummaryReportPojo>) sql.list();
		session.close();
		return listData;

	}

	@Override
	public boolean updatPhysicianStatus(String beneficary_id, String status, String version_type) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		Session session = sessionFactory.openSession();
		String hql = "UPDATE IHP_GENE_COUNS_SUMMARY_DATA set SEND_TO_PHYSICIAN_STATUS ='" + status + "',UPDATED_BY='"
				+ username + "',DATE_OF_SEND_TO_PHYSICIAN=systimestamp WHERE BENEFICARY_ID ='" + beneficary_id
				+ "' AND REPORT_VERSION ='" + version_type + "' ";

		Query query = session.createSQLQuery(hql);
		int result = query.executeUpdate();
		session.close();
		return true;
	}

	@Override
	public boolean updatSummaryReportStatus(String beneficary_id, String status, String comment, String version_type,
			String path) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		Session session = sessionFactory.openSession();
		String hql = "UPDATE IHP_GENE_COUNS_SUMMARY_DATA set SUMMARY_REPORT_SEND_STATUS ='" + status
				+ "', REPORT_APPROVEDREJECT_REASON ='" + comment + "',REPORT_SENDBY='" + username
				+ "',DATE_OF_FILE_SEND_STATUS=systimestamp,DATE_OF_APPROVEDREJECT_REASON=systimestamp,REPORT_PATH='"
				+ path + "' WHERE BENEFICARY_ID ='" + beneficary_id + "' AND REPORT_VERSION='" + version_type + "'";

		Query query = session.createSQLQuery(hql);
		int result = query.executeUpdate();
		session.close();
		return true;
	}

	@Override
	public boolean updatSummaryReportStatusfollowupmaster(String beneficary_id, String status, String comment,
			String version_type, String path) {
		Session session = sessionFactory.openSession();
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		GeneSummaryReportSendStatus followupObject = new GeneSummaryReportSendStatus();
		followupObject.setBENEFICIARY_ID(beneficary_id.toString());
		followupObject.setSTATUS(status);
		followupObject.setREASON_FOR_STATUS(comment);
		followupObject.setUPDATED_BY(username);
		followupObject.setDATE_OF_STATUS_UPDATE(new Date());
		followupObject.setREPORT_VERSION(version_type);
		followupObject.setREPORT_PATH(path);
		session.save(followupObject);

		try {
			session.flush();
		} catch (ConstraintViolationException e) {
			return false;
		} finally {
			session.close();
		}

		logger.info("Data inserted");
		return true;
	}

	@Override
	public boolean updatPhysicianComment(String beneficary_id, String phy_status, String phy_comment,
			String version_type) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		Session session = sessionFactory.openSession();
		String hql = "UPDATE IHP_GENE_COUNS_SUMMARY_DATA set PHYSICIAN_STATUS ='" + phy_status
				+ "',PHYSICIAN_COMMENT ='" + phy_comment + "', EXAMINE_BY='" + username
				+ "',PHYSICIAN_COMMENT_DATE=systimestamp WHERE BENEFICARY_ID ='" + beneficary_id
				+ "' AND REPORT_VERSION='" + version_type + "'";

		Query query = session.createSQLQuery(hql);
		int result = query.executeUpdate();
		session.close();
		return true;
	}

	@Override
	public List<GeneSummaryReportPojo> getAllGeneticsSummaryReport(String startdate, String enddate,
			String reportStatus, String version_type) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		String Dept = user.getDepartment();
		if (version_type.equalsIgnoreCase("v1")) {
			query.append(
					"SELECT IGHPR.NAME \"name\",IGHPR.BARCODE \"barcode\",IGCSD.BENEFICARY_ID \"beneficary_id\",IGCSD.PHYSICIAN_COMMENT \"physician_comment\",IGCSD.PHYSICIAN_COMMENT_DATE \"physician_comment_date\",IGCSD.DATE_OF_FILE_SEND_STATUS \"date_of_file_send_status\",IGCSD.SUMMARY_REPORT_SEND_STATUS \"summary_report_send_status\",IGCSD.REPORT_APPROVEDREJECT_REASON \"report_approvedreject_reason\",IGCSD.DATE_OF_APPROVEDREJECT_REASON \"date_approvedreject_reason\",IGCSD.PHYSICIAN_STATUS \"physician_status\",IGCSD.SEND_TO_PHYSICIAN_STATUS\"send_to_physician_status\",IGCSD.DATE_OF_SEND_TO_PHYSICIAN\"date_of_send_to_physician\",IGCSD.CREATED_BY\"created_by\",IGCSD.EXAMINE_BY\"examine_by\",IGCSD.RECORD_ID\"record_id\",IGHPR.MEMBER_ID\"member_id\",IGHPR.REPORT_VERSION\"report_version\",IGCSD.REPORT_PATH\"report_path\",IGHPR.ENG_REPORT_LOC\"eng_report_loc\""
							+ "  FROM IHP_GENE_COUNS_SUMMARY_DATA  IGCSD left join  (select distinct(beneficary_id),name,barcode,member_id,report_version,ENG_REPORT_LOC from  ihp_gene_health_panel_result ) IGHPR on IGHPR.beneficary_id= IGCSD.beneficary_id  WHERE IGCSD.SEND_TO_PHYSICIAN_STATUS='Sent' AND IGHPR.REPORT_VERSION='"
							+ version_type + "'AND ");
		} else if (version_type.equalsIgnoreCase("v2")) {
			query.append(
					"SELECT IGHPR.NAME \"name\",IGHPR.BARCODE \"barcode\",IGCSD.BENEFICARY_ID \"beneficary_id\",IGCSD.PHYSICIAN_COMMENT \"physician_comment\",IGCSD.PHYSICIAN_COMMENT_DATE \"physician_comment_date\",IGCSD.DATE_OF_FILE_SEND_STATUS \"date_of_file_send_status\",IGCSD.SUMMARY_REPORT_SEND_STATUS \"summary_report_send_status\",IGCSD.REPORT_APPROVEDREJECT_REASON \"report_approvedreject_reason\",IGCSD.DATE_OF_APPROVEDREJECT_REASON \"date_approvedreject_reason\",IGCSD.PHYSICIAN_STATUS \"physician_status\",IGCSD.SEND_TO_PHYSICIAN_STATUS\"send_to_physician_status\",IGCSD.DATE_OF_SEND_TO_PHYSICIAN\"date_of_send_to_physician\",IGCSD.CREATED_BY\"created_by\",IGCSD.EXAMINE_BY\"examine_by\",IGCSD.RECORD_ID\"record_id\",IGHPR.MEMBER_ID\"member_id\",IGHPR.REPORT_VERSION\"report_version\",IGCSD.REPORT_PATH\"report_path\",IGHPR.ENG_REPORT_LOC\"eng_report_loc\""
							+ "  FROM IHP_GENE_COUNS_SUMMARY_DATA  IGCSD left join  (select distinct(beneficary_id),name,barcode,member_id,REPORT_VERSION,ENG_REPORT_LOC from  IHP_GENE_HEALTH_RESULT_2 ) IGHPR on IGHPR.beneficary_id= IGCSD.beneficary_id  WHERE IGCSD.SEND_TO_PHYSICIAN_STATUS='Sent' AND IGCSD.REPORT_VERSION='"
							+ version_type + "' AND ");

		} else if (version_type.equalsIgnoreCase("v2.3")) {
			query.append(
					"SELECT IGHPR.NAME \"name\",IGHPR.BARCODE \"barcode\",IGCSD.BENEFICARY_ID \"beneficary_id\",IGCSD.PHYSICIAN_COMMENT \"physician_comment\",IGCSD.PHYSICIAN_COMMENT_DATE \"physician_comment_date\",IGCSD.DATE_OF_FILE_SEND_STATUS \"date_of_file_send_status\",IGCSD.SUMMARY_REPORT_SEND_STATUS \"summary_report_send_status\",IGCSD.REPORT_APPROVEDREJECT_REASON \"report_approvedreject_reason\",IGCSD.DATE_OF_APPROVEDREJECT_REASON \"date_approvedreject_reason\",IGCSD.PHYSICIAN_STATUS \"physician_status\",IGCSD.SEND_TO_PHYSICIAN_STATUS\"send_to_physician_status\",IGCSD.DATE_OF_SEND_TO_PHYSICIAN\"date_of_send_to_physician\",IGCSD.CREATED_BY\"created_by\",IGCSD.EXAMINE_BY\"examine_by\",IGCSD.RECORD_ID\"record_id\",IGHPR.MEMBER_ID\"member_id\",IGHPR.REPORT_VERSION\"report_version\",IGCSD.REPORT_PATH\"report_path\",IGHPR.ENG_REPORT_LOC\"eng_report_loc\""
							+ "  FROM IHP_GENE_COUNS_SUMMARY_DATA  IGCSD left join  (select distinct(beneficary_id),name,barcode,member_id,REPORT_VERSION,ENG_REPORT_LOC from  IHP_GENE_NUTRI_RESULT_2 ) IGHPR on IGHPR.beneficary_id= IGCSD.beneficary_id  WHERE IGCSD.SEND_TO_PHYSICIAN_STATUS='Sent' AND IGHPR.REPORT_VERSION='"
							+ version_type + "' AND ");
		} else {
			query.append(
					"SELECT IGHPR.NAME \"name\",IGHPR.BARCODE \"barcode\",IGCSD.BENEFICARY_ID \"beneficary_id\",IGCSD.PHYSICIAN_COMMENT \"physician_comment\",IGCSD.PHYSICIAN_COMMENT_DATE \"physician_comment_date\",IGCSD.DATE_OF_FILE_SEND_STATUS \"date_of_file_send_status\",IGCSD.SUMMARY_REPORT_SEND_STATUS \"summary_report_send_status\",IGCSD.REPORT_APPROVEDREJECT_REASON \"report_approvedreject_reason\",IGCSD.DATE_OF_APPROVEDREJECT_REASON \"date_approvedreject_reason\",IGCSD.PHYSICIAN_STATUS \"physician_status\",IGCSD.SEND_TO_PHYSICIAN_STATUS\"send_to_physician_status\",IGCSD.DATE_OF_SEND_TO_PHYSICIAN\"date_of_send_to_physician\",IGCSD.CREATED_BY\"created_by\",IGCSD.EXAMINE_BY\"examine_by\",IGCSD.RECORD_ID\"record_id\",IGHPR.MEMBER_ID\"member_id\",IGCSD.REPORT_VERSION\"report_version\",IGCSD.REPORT_PATH\"report_path\",IGHPR.ENG_REPORT_LOC\"eng_report_loc\""
							+ "  FROM IHP_GENE_COUNS_SUMMARY_DATA  IGCSD left join  (select distinct(beneficary_id),name,barcode,member_id,REPORT_VERSION,ENG_REPORT_LOC from  IHP_GENE_HEALTH_RESULT_2 ) IGHPR on IGHPR.beneficary_id= IGCSD.beneficary_id  WHERE IGCSD.SEND_TO_PHYSICIAN_STATUS='Sent' AND IGCSD.REPORT_VERSION='"
							+ version_type + "' AND ");

		}
		if (!reportStatus.equalsIgnoreCase("All")) {
			if (reportStatus.equalsIgnoreCase("Pending")) {
				query.append("IGCSD.PHYSICIAN_STATUS is null and ");
			} else {
				query.append("IGCSD.PHYSICIAN_STATUS is not null and ");
			}
		}
		if (!((username.equalsIgnoreCase("admin")) || (Dept.equalsIgnoreCase("GENETICS_PHYSICIAN")))) {
			query.append("IGCSD.CREATED_BY='" + username + "' and ");
		}
		query.append("IGCSD.CREATION_DATE BETWEEN to_date('" + startdate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') "
				+ "AND to_date('" + enddate
				+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS') order by DATE_OF_APPROVEDREJECT_REASON DESC");
		Query sql = session.createSQLQuery(query.toString()).addScalar("name", Hibernate.STRING)
				.addScalar("barcode", Hibernate.STRING).addScalar("beneficary_id", Hibernate.STRING)
				.addScalar("physician_comment", Hibernate.STRING).addScalar("physician_comment_date", Hibernate.DATE)
				.addScalar("date_of_file_send_status", Hibernate.DATE)
				.addScalar("summary_report_send_status", Hibernate.STRING)
				.addScalar("report_approvedreject_reason", Hibernate.STRING)
				.addScalar("date_approvedreject_reason", Hibernate.DATE).addScalar("physician_status", Hibernate.STRING)
				.addScalar("send_to_physician_status", Hibernate.STRING)
				.addScalar("date_of_send_to_physician", Hibernate.DATE).addScalar("created_by", Hibernate.STRING)
				.addScalar("examine_by", Hibernate.STRING).addScalar("record_id", Hibernate.STRING)
				.addScalar("member_id", Hibernate.STRING).addScalar("report_version", Hibernate.STRING)
				.addScalar("report_path", Hibernate.STRING).addScalar("eng_report_loc", Hibernate.STRING)

				.setResultTransformer(Transformers.aliasToBean(GeneSummaryReportPojo.class));

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<GeneSummaryReportPojo> AllGeneticsData = (List<GeneSummaryReportPojo>) sql.list();
		session.close();
		return AllGeneticsData;
	}

	@Override
	public boolean updatPhysicianStatusfollowupmaster(String beneficary_id, String status, String version_type) {
		Session session = sessionFactory.openSession();
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
		GeneSummaryReportPhysicianSendStatus PhySendStausObj = new GeneSummaryReportPhysicianSendStatus();
		PhySendStausObj.setBENEFICIARY_ID(beneficary_id.toString());
		PhySendStausObj.setSEND_TO_PHYSICIAN_STATUS(status);
		PhySendStausObj.setUPDATED_BY(username);
		PhySendStausObj.setDATE_OF_SEND_TO_PHYSICIAN(new Date());
		PhySendStausObj.setREPORT_VERSION(version_type);
		session.save(PhySendStausObj);

		try {
			session.flush();
		} catch (ConstraintViolationException e) {
			return false;
		} finally {
			session.close();
		}

		logger.info("Data inserted");
		return true;
	}

	@Override
	public String getPhysicianSendStatus(String beneficary_id, String version_type) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = session
				.createSQLQuery("select SEND_TO_PHYSICIAN_STATUS from IHP_GENE_COUNS_SUMMARY_DATA where BENEFICARY_ID='"
						+ beneficary_id + "' AND REPORT_VERSION='" + version_type + "'");
		String result = (String) query.uniqueResult();
		session.flush();
		tx.commit();
		session.close();
		return result;
	}

	@Override
	public String getRecordIdForBeneficaryId(String beneficary_id, String version_type) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = session.createSQLQuery("select RECORD_ID from IHP_GENE_COUNS_SUMMARY_DATA where BENEFICARY_ID='"
				+ beneficary_id + "' AND REPORT_VERSION ='" + version_type + "'");
		String result = query.uniqueResult().toString();
		session.flush();
		tx.commit();
		session.close();
		return result;
	}

	@Override
	public List<GeneReportDataPojo> getListOfReportStatusforSms(String startdate, String enddate, String reportStatus,
			String version_type, String reportStatusLanguage) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.1")) {
			if (reportStatusLanguage.equalsIgnoreCase("Marathi")) {
				query.append(
						"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHRD.REPORT_STATUS_M \"REPORT_STATUS\",IGFM.RECORD_ID \"RECORD_ID\",IGFM.REASON_FOR_STATUS \"REASON_FOR_STATUS\",IGFM.STATUS \"STATUS\",GHRD.CONATCT_NO \"CELL_NO\",GHRD.EMAIL_ID \"EMAIL\",GHRD.SMS_STATUS_M \"SMS_STATUS\",GHRD.EMAIL_STATUS_M \"EMAIL_STATUS\" FROM IHP_GENE_HEALTH_RESULT_2 GHRD INNER JOIN IHP_GENE_FOLLOWUP_MASTER IGFM ON GHRD.barcode=IGFM.barcode  AND GHRD.REPORT_VERSION=IGFM.REPORT_VERSION WHERE ");
				query.append(
						"IGFM.RECORD_ID IN ((select max(IGFM.RECORD_ID)  from IHP_GENE_FOLLOWUP_MASTER IGFM where IGFM.REPORT_VERSION ='"
								+ version_type
								+ "' group by IGFM.barcode )) AND GHRD.REPORT_STATUS_M ='Approved'  AND GHRD.REPORT_VERSION ='"
								+ version_type + "' AND GHRD.DATE_OF_DATA_INSERT BETWEEN to_date('" + startdate
								+ " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
								+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");

			} else {
				query.append(
						"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHRD.REPORT_STATUS \"REPORT_STATUS\",IGFM.RECORD_ID \"RECORD_ID\",IGFM.REASON_FOR_STATUS \"REASON_FOR_STATUS\",IGFM.STATUS \"STATUS\",GHRD.CONATCT_NO \"CELL_NO\",GHRD.EMAIL_ID \"EMAIL\",GHRD.SMS_STATUS \"SMS_STATUS\",GHRD.EMAIL_STATUS \"EMAIL_STATUS\" FROM IHP_GENE_HEALTH_RESULT_2 GHRD INNER JOIN IHP_GENE_FOLLOWUP_MASTER IGFM ON GHRD.barcode=IGFM.barcode  AND GHRD.REPORT_VERSION=IGFM.REPORT_VERSION WHERE ");
				query.append(
						"IGFM.RECORD_ID IN ((select max(IGFM.RECORD_ID)  from IHP_GENE_FOLLOWUP_MASTER IGFM where IGFM.REPORT_VERSION ='"
								+ version_type
								+ "' group by IGFM.barcode )) AND GHRD.REPORT_STATUS ='Approved' AND GHRD.REPORT_VERSION ='"
								+ version_type + "'  AND GHRD.DATE_OF_DATA_INSERT BETWEEN to_date('" + startdate
								+ " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
								+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");

			}
		} else if (version_type.equalsIgnoreCase("v2.2") || version_type.equalsIgnoreCase("v2.3")) {
			query.append(
					"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHRD.REPORT_STATUS \"REPORT_STATUS\",IGFM.RECORD_ID \"RECORD_ID\",IGFM.REASON_FOR_STATUS \"REASON_FOR_STATUS\",IGFM.STATUS \"STATUS\",GHRD.CONATCT_NO \"CELL_NO\",GHRD.EMAIL_ID \"EMAIL\",GHRD.SMS_STATUS \"SMS_STATUS\",GHRD.EMAIL_STATUS \"EMAIL_STATUS\" FROM IHP_GENE_NUTRI_RESULT_2 GHRD INNER JOIN IHP_GENE_FOLLOWUP_MASTER IGFM ON GHRD.barcode=IGFM.barcode  AND GHRD.REPORT_VERSION=IGFM.REPORT_VERSION WHERE ");
			query.append(
					"IGFM.RECORD_ID IN ((select max(IGFM.RECORD_ID)  from IHP_GENE_FOLLOWUP_MASTER IGFM where IGFM.REPORT_VERSION ='"
							+ version_type
							+ "' group by IGFM.barcode )) AND GHRD.REPORT_STATUS ='Approved' AND GHRD.REPORT_VERSION ='"
							+ version_type + "' AND GHRD.DATE_OF_DATA_INSERT BETWEEN to_date('" + startdate
							+ " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
							+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");
		} else {
			if (reportStatusLanguage.equalsIgnoreCase("English")) {
				query.append(
						"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHRD.REPORT_STATUS \"REPORT_STATUS\",IGFM.RECORD_ID \"RECORD_ID\",IGFM.REASON_FOR_STATUS \"REASON_FOR_STATUS\",IGFM.STATUS \"STATUS\",GHRD2.CONATCT_NO \"CELL_NO\",GHRD2.EMAIL_ID \"EMAIL\",GHRD.SMS_STATUS \"SMS_STATUS\",GHRD.EMAIL_STATUS \"EMAIL_STATUS\" FROM IHP_GENE_HEALTH_PANEL_RESULT GHRD INNER JOIN IHP_GENE_FOLLOWUP_MASTER IGFM ON GHRD.barcode=IGFM.barcode INNER JOIN ( select distinct(BENEFICARY_ID),CONATCT_NO,EMAIL_ID,BARCODE from IHP_GENE_HEALTH_RESULT_2 where REPORT_VERSION='v2.1') GHRD2 on GHRD.BARCODE= GHRD2.BARCODE  AND GHRD.REPORT_VERSION=IGFM.REPORT_VERSION WHERE ");
				query.append(
						"IGFM.RECORD_ID IN ((select max(IGFM.RECORD_ID)  from IHP_GENE_FOLLOWUP_MASTER IGFM where IGFM.REPORT_VERSION ='"
								+ version_type
								+ "' group by IGFM.barcode )) AND GHRD.REPORT_STATUS ='Approved'  AND GHRD.DATE_OF_DATA_INSERT BETWEEN to_date('"
								+ startdate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
								+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");
			} else if (reportStatusLanguage.equalsIgnoreCase("Marathi")) {
				query.append(
						"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHRD.REPORT_STATUS_M \"REPORT_STATUS\",IGFM.RECORD_ID \"RECORD_ID\",IGFM.REASON_FOR_STATUS \"REASON_FOR_STATUS\",IGFM.STATUS \"STATUS\",GHRD2.CONATCT_NO \"CELL_NO\",GHRD2.EMAIL_ID \"EMAIL\",GHRD.SMS_STATUS_M \"SMS_STATUS\",GHRD.EMAIL_STATUS_M \"EMAIL_STATUS\" FROM IHP_GENE_HEALTH_PANEL_RESULT GHRD INNER JOIN IHP_GENE_FOLLOWUP_MASTER IGFM ON GHRD.barcode=IGFM.barcode INNER JOIN ( select distinct(BENEFICARY_ID),CONATCT_NO,EMAIL_ID,BARCODE from IHP_GENE_HEALTH_RESULT_2 where REPORT_VERSION='v2.1') GHRD2 on GHRD.BARCODE= GHRD2.BARCODE AND GHRD.REPORT_VERSION=IGFM.REPORT_VERSION WHERE ");
				query.append(
						"IGFM.RECORD_ID IN ((select max(IGFM.RECORD_ID)  from IHP_GENE_FOLLOWUP_MASTER IGFM where IGFM.REPORT_VERSION ='"
								+ version_type
								+ "' group by IGFM.barcode )) AND GHRD.REPORT_STATUS_M ='Approved'  AND GHRD.DATE_OF_DATA_INSERT BETWEEN to_date('"
								+ startdate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
								+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");

			} else {
				query.append(
						"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHRD.REPORT_STATUS_H \"REPORT_STATUS\",IGFM.RECORD_ID \"RECORD_ID\",IGFM.REASON_FOR_STATUS \"REASON_FOR_STATUS\",IGFM.STATUS \"STATUS\",GHRD2.CONATCT_NO \"CELL_NO\",GHRD2.EMAIL_ID \"EMAIL\",GHRD.SMS_STATUS_H \"SMS_STATUS\",GHRD.EMAIL_STATUS_H \"EMAIL_STATUS\" FROM IHP_GENE_HEALTH_PANEL_RESULT GHRD INNER JOIN IHP_GENE_FOLLOWUP_MASTER IGFM ON GHRD.barcode=IGFM.barcode INNER JOIN ( select distinct(BENEFICARY_ID),CONATCT_NO,EMAIL_ID,BARCODE from IHP_GENE_HEALTH_RESULT_2 where REPORT_VERSION='v2.1') GHRD2 on GHRD.BARCODE= GHRD2.BARCODE  AND GHRD.REPORT_VERSION=IGFM.REPORT_VERSION WHERE ");
				query.append(
						"IGFM.RECORD_ID IN ((select max(IGFM.RECORD_ID)  from IHP_GENE_FOLLOWUP_MASTER IGFM where IGFM.REPORT_VERSION ='"
								+ version_type
								+ "' group by IGFM.barcode )) AND GHRD.REPORT_STATUS_H ='Approved'  AND GHRD.DATE_OF_DATA_INSERT BETWEEN to_date('"
								+ startdate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
								+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");
			}
		}
		Query sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
				.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
				.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
				.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
				.addScalar("REPORT_STATUS", Hibernate.STRING).addScalar("RECORD_ID", Hibernate.INTEGER)
				.addScalar("REASON_FOR_STATUS", Hibernate.STRING).addScalar("STATUS", Hibernate.STRING)
				.addScalar("CELL_NO", Hibernate.STRING).addScalar("EMAIL", Hibernate.STRING)
				.addScalar("SMS_STATUS", Hibernate.STRING).addScalar("EMAIL_STATUS", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<GeneReportDataPojo> AllGeneticsData = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return AllGeneticsData;
	}

	@Override
	public boolean UpdateReportTransferAction(String barcode, String data, String action, String version_type,
			String language) {
		String hql = null;
		Query query = null;

		CRMUser userobj = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String user = userobj.getUsername();
		Session session = sessionFactory.openSession();
		if (version_type.equalsIgnoreCase("v1")) {

			if (language.equalsIgnoreCase("Marathi")) {
				if (action.equals("sms")) {
					hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set SMS_STATUS_M ='Sent',DATE_OF_SMS_SEND_STATUS_M=systimestamp,MARATHI_SMS_SENTBY ='"
							+ user + "' WHERE BARCODE ='" + barcode + "' AND REPORT_VERSION='" + version_type + "'";
				} else if (action.equals("email")) {
					hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set EMAIL_STATUS_M ='" + data
							+ "',DATE_OF_EMAIL_SEND_STATUS_M=systimestamp,MARATHI_EMAIL_SENTBY ='" + user
							+ "' WHERE BARCODE ='" + barcode + "' AND REPORT_VERSION='" + version_type + "'";
				} else {
					hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set WHAPP_STATUS_M ='" + data
							+ "',DATE_OF_WHAPP_STATUS_M=systimestamp,WHAPP_STATUS_M_SENTBY ='" + user
							+ "' WHERE BARCODE ='" + barcode + "' AND REPORT_VERSION='" + version_type + "'";

				}

			} else if (language.equalsIgnoreCase("Hindi")) {
				if (action.equals("sms")) {
					hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set SMS_STATUS_H ='Sent',DATE_OF_SMS_SEND_STATUS_H=systimestamp,HINDI_SMS_SENTBY ='"
							+ user + "' WHERE BARCODE ='" + barcode + "' AND REPORT_VERSION='" + version_type + "'";
				} else if (action.equals("email")) {
					hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set EMAIL_STATUS_H ='" + data
							+ "',DATE_OF_EMAIL_SEND_STATUS_H=systimestamp,HINDI_EMAIL_SENTBY ='" + user
							+ "' WHERE BARCODE ='" + barcode + "' AND REPORT_VERSION='" + version_type + "'";
				} else {
					hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set WHAPP_STATUS_H ='" + data
							+ "',DATE_OF_WHAPP_STATUS_H=systimestamp,WHAPP_STATUS_H_SENTBY ='" + user
							+ "' WHERE BARCODE ='" + barcode + "' AND REPORT_VERSION='" + version_type + "'";

				}
			} else {
				if (action.equals("sms")) {
					hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set SMS_STATUS ='Sent',DATE_OF_SMS_SEND_STATUS=systimestamp,ENGLISH_SMS_SENTBY ='"
							+ user + "' WHERE BARCODE ='" + barcode + "' AND REPORT_VERSION='" + version_type + "'";
				} else if (action.equals("email")) {
					hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set EMAIL_STATUS ='" + data
							+ "',DATE_OF_EMAIL_SEND_STATUS=systimestamp,ENGLISH_EMAIL_SENTBY ='" + user
							+ "' WHERE BARCODE ='" + barcode + "' AND REPORT_VERSION='" + version_type + "'";
				} else {
					hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set WHAPP_STATUS_E ='" + data
							+ "',DATE_OF_WHAPP_STATUS_E=systimestamp,WHAPP_STATUS_E_SENTBY ='" + user
							+ "' WHERE BARCODE ='" + barcode + "' AND REPORT_VERSION='" + version_type + "'";

				}
			}
		} else if (version_type.equalsIgnoreCase("v2.2") || version_type.equalsIgnoreCase("v2.3")) {
			if (action.equals("sms")) {
				hql = "UPDATE IHP_GENE_NUTRI_RESULT_2 set SMS_STATUS ='Sent',SMS_CODE ='" + data
						+ "', DATE_OF_SMS_SEND_STATUS=systimestamp,ENGLISH_SMS_SENTBY ='" + user + "' WHERE BARCODE ='"
						+ barcode + "' AND REPORT_VERSION='" + version_type + "'";
			} else if (action.equals("email")) {
				hql = "UPDATE IHP_GENE_NUTRI_RESULT_2 set EMAIL_STATUS ='" + data
						+ "',DATE_OF_EMAIL_SEND_STATUS=systimestamp,ENGLISH_EMAIL_SENTBY ='" + user
						+ "' WHERE BARCODE ='" + barcode + "' AND REPORT_VERSION='" + version_type + "'";
			} else {
				hql = "UPDATE IHP_GENE_NUTRI_RESULT_2 set WHAPP_STATUS_E ='" + data
						+ "',DATE_OF_WHAPP_STATUS_E=systimestamp,WHAPP_STATUS_E_SENTBY ='" + user + "' WHERE BARCODE ='"
						+ barcode + "' AND REPORT_VERSION='" + version_type + "'";

			}
		} else {
			if (language.equalsIgnoreCase("Marathi")) {
				if (action.equals("sms")) {
					hql = "UPDATE IHP_GENE_HEALTH_RESULT_2 set SMS_STATUS_M ='Sent',SMS_CODE ='" + data
							+ "',DATE_OF_SMS_SEND_STATUS_M=systimestamp,MARATHI_SMS_SENTBY ='" + user
							+ "' WHERE BARCODE ='" + barcode + "' AND REPORT_VERSION='" + version_type + "'";
				} else if (action.equals("email")) {
					hql = "UPDATE IHP_GENE_HEALTH_RESULT_2 set EMAIL_STATUS_M ='" + data
							+ "',DATE_OF_EMAIL_SEND_STATUS_M=systimestamp,MARATHI_EMAIL_SENTBY ='" + user
							+ "' WHERE BARCODE ='" + barcode + "' AND REPORT_VERSION='" + version_type + "'";
				} else {
					hql = "UPDATE IHP_GENE_HEALTH_RESULT_2 set WHAPP_STATUS_M ='" + data
							+ "',DATE_OF_WHAPP_STATUS_M=systimestamp,WHAPP_STATUS_M_SENTBY ='" + user
							+ "' WHERE BARCODE ='" + barcode + "' AND REPORT_VERSION='" + version_type + "'";

				}
			} else if (language.equalsIgnoreCase("Hindi")) {
				if (action.equals("sms")) {
					hql = "UPDATE IHP_GENE_HEALTH_RESULT_2 set SMS_STATUS_H ='Sent',SMS_CODE ='" + data
							+ "',DATE_OF_SMS_SEND_STATUS_H=systimestamp,HINDI_SMS_SENTBY ='" + user
							+ "' WHERE BARCODE ='" + barcode + "' AND REPORT_VERSION='" + version_type + "'";
				} else if (action.equals("email")) {
					hql = "UPDATE IHP_GENE_HEALTH_RESULT_2 set EMAIL_STATUS_H ='" + data
							+ "',DATE_OF_EMAIL_SEND_STATUS_H=systimestamp,HINDI_EMAIL_SENTBY ='" + user
							+ "' WHERE BARCODE ='" + barcode + "' AND REPORT_VERSION='" + version_type + "'";
				} else {
					hql = "UPDATE IHP_GENE_HEALTH_RESULT_2 set WHAPP_STATUS_H ='" + data
							+ "',DATE_OF_WHAPP_STATUS_H=systimestamp,WHAPP_STATUS_H_SENTBY ='" + user
							+ "' WHERE BARCODE ='" + barcode + "' AND REPORT_VERSION='" + version_type + "'";

				}
			} else {
				if (action.equals("sms")) {
					hql = "UPDATE IHP_GENE_HEALTH_RESULT_2 set SMS_STATUS ='Sent',SMS_CODE ='" + data
							+ "',DATE_OF_SMS_SEND_STATUS=systimestamp,ENGLISH_SMS_SENTBY ='" + user
							+ "' WHERE BARCODE ='" + barcode + "' AND REPORT_VERSION='" + version_type + "'";
				} else if (action.equals("email")) {
					hql = "UPDATE IHP_GENE_HEALTH_RESULT_2 set EMAIL_STATUS ='" + data
							+ "',DATE_OF_EMAIL_SEND_STATUS=systimestamp,ENGLISH_EMAIL_SENTBY ='" + user
							+ "' WHERE BARCODE ='" + barcode + "' AND REPORT_VERSION='" + version_type + "'";
				} else {
					hql = "UPDATE IHP_GENE_HEALTH_RESULT_2 set WHAPP_STATUS_E ='" + data
							+ "',DATE_OF_WHAPP_STATUS_E=systimestamp,WHAPP_STATUS_E_SENTBY ='" + user
							+ "' WHERE BARCODE ='" + barcode + "' AND REPORT_VERSION='" + version_type + "'";
				}
			}
		}
		query = session.createSQLQuery(hql);
		int result = query.executeUpdate();
		session.close();
		return true;
	}

	@Override
	public List<GeneReportDataPojo> getAllBarcodeDataForBulkProcessing(String startdate, String enddate) {
		List<GeneReportDataPojo> familydata = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		query.append(
				"select DISTINCT BARCODE as BARCODE,LANGUAGE as STATUS,NAME as NAME,REPORT_VERSION as REPORT_VERSION  from IHP_GENE_HEALTH_RESULT_2 where DATE_OF_DATA_INSERT BETWEEN to_date('"
						+ startdate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
						+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");
		Query sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
				.addScalar("STATUS", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
				.addScalar("REPORT_VERSION", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		familydata = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return familydata;
	}

	@Override
	public List<GeneReportDataPojo> getAllBarcodeDataForBulkReport(String version_type, String lang) {
		DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		Date date = new Date();
		String todaysdate = dateFormat.format(date);
		List<GeneReportDataPojo> familydata = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.4")) {
			query.append(
					"select DISTINCT BARCODE as BARCODE,LANGUAGE as STATUS,NAME as NAME,REPORT_VERSION as REPORT_VERSION from IHP_GENE_HEALTH_NM_MEDI where DATE_OF_DATA_INSERT BETWEEN to_date('24-09-2025  00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('30-12-2025 23:59:59', 'dd-mm-yyyy HH24:MI:SS') AND BULK_PERM='Okay' AND REPORT_STATUS is null AND REPORT_VERSION ='"
							+ version_type + "'");
		} else {
			query.append(
					"select DISTINCT BARCODE as BARCODE,LANGUAGE as STATUS,NAME as NAME,REPORT_VERSION as REPORT_VERSION from IHP_GENE_NUTRI_RESULT_2 where DATE_OF_DATA_INSERT BETWEEN to_date('01-02-2024 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('30-12-2024 23:59:59', 'dd-mm-yyyy HH24:MI:SS') AND BULK_PERM='Okay' AND REPORT_STATUS is null  AND  REPORT_VERSION ='"
							+ version_type + "'");
		}

		Query sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
				.addScalar("STATUS", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
				.addScalar("REPORT_VERSION", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		familydata = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return familydata;

	}

	@Override
	public List<GeneReportDataPojo> getListOfFoodSourcesData(String language, String version_type) {
		if (version_type.equalsIgnoreCase("v2.1")) {
			version_type = "v2";
		}
		List<GeneReportDataPojo> foodydata = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql;
		if (language.equals("Marathi")) {
			query.append(
					"select  SOURCENAME_M as NAME,QUANTITY_M as SUMMARY,CATEGORY_M as CATEGORIES,SUBPRIORITY as SUB_PRI,PRIORITY as PRIORITY,SRC_CAT_M AS REPORT_STATUS from IHP_GENE_FOOD_SOURCES where REPORT_VERSION='"
							+ version_type + "'  ORDER BY PRIORITY,SUB_PRI ASC");
			sql = session.createSQLQuery(query.toString()).addScalar("NAME", Hibernate.STRING)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
					.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("PRIORITY", Hibernate.INTEGER)
					.addScalar("REPORT_STATUS", Hibernate.STRING)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		} else if (language.equals("Hindi")) {
			query.append(
					"select  SOURCENAME_H as NAME,QUANTITY_H as SUMMARY,CATEGORY_H as CATEGORIES,SUBPRIORITY as SUB_PRI,PRIORITY as PRIORITY,SRC_CAT_M AS REPORT_STATUS from IHP_GENE_FOOD_SOURCES where REPORT_VERSION='"
							+ version_type + "'  ORDER BY PRIORITY,SUB_PRI ASC");
			sql = session.createSQLQuery(query.toString()).addScalar("NAME", Hibernate.STRING)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
					.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("PRIORITY", Hibernate.INTEGER)
					.addScalar("REPORT_STATUS", Hibernate.STRING)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		} else {
			query.append(
					"select  SOURCENAME as NAME,QUANTITY as SUMMARY,CATEGORY as CATEGORIES,SUBPRIORITY as SUB_PRI,PRIORITY as PRIORITY,SRC_CAT AS REPORT_STATUS from IHP_GENE_FOOD_SOURCES where REPORT_VERSION='"
							+ version_type + "'  ORDER BY PRIORITY,SUB_PRI ASC");
			sql = session.createSQLQuery(query.toString()).addScalar("NAME", Hibernate.STRING)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
					.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("PRIORITY", Hibernate.INTEGER)
					.addScalar("REPORT_STATUS", Hibernate.STRING)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		}
		foodydata = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return foodydata;
	}

	@Override
	public List<GeneReportDataPojo> getListOfListOfGlossary(String language, String version_type) {
		if (version_type.equalsIgnoreCase("v2.1")) {
			version_type = "v2";
		}
		List<GeneReportDataPojo> glossarydata = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql;
		if (language.equals("Marathi")) {
			query.append(
					"select  TERM_M as NAME,TERM_DESC_M as SUMMARY,PRIORITY as PRIORITY  from IHP_GENE_GLOSSARY  where REPORT_VERSION='"
							+ version_type + "'  ORDER BY PRIORITY");
			sql = session.createSQLQuery(query.toString()).addScalar("NAME", Hibernate.STRING)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		} else if (language.equals("Hindi")) {
			query.append(
					"select  TERM_H as NAME,TERM_DESC_H as SUMMARY,PRIORITY as PRIORITY  from IHP_GENE_GLOSSARY  where REPORT_VERSION='"
							+ version_type + "'  ORDER BY PRIORITY");
			sql = session.createSQLQuery(query.toString()).addScalar("NAME", Hibernate.STRING)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		} else {
			query.append(
					"select  TERM as NAME,TERM_DESC as SUMMARY,PRIORITY as PRIORITY  from IHP_GENE_GLOSSARY where REPORT_VERSION='"
							+ version_type + "' ORDER BY PRIORITY");
			sql = session.createSQLQuery(query.toString()).addScalar("NAME", Hibernate.STRING)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		}
		glossarydata = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return glossarydata;
	}
	
	@Override
	public List<GeneReportDataPojo> getListOfListOfGlossaryForGlobalForHealthAndHabit(String language, String version_type) {
		if (version_type.equalsIgnoreCase("v2.1")) {
			version_type = "v2";
		}
		List<GeneReportDataPojo> glossarydata = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql;
		if (language.equals("Marathi")) {
			query.append(
					"select  TERM_M as NAME,TERM_DESC_M as SUMMARY,PRIORITY as PRIORITY  from IHP_GENE_GLSRY_HELT_HABIT  where REPORT_VERSION='"
							+ version_type + "'  ORDER BY PRIORITY");
			sql = session.createSQLQuery(query.toString()).addScalar("NAME", Hibernate.STRING)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		} else if (language.equals("Hindi")) {
			query.append(
					"select  TERM_H as NAME,TERM_DESC_H as SUMMARY,PRIORITY as PRIORITY  from IHP_GENE_GLSRY_HELT_HABIT  where REPORT_VERSION='"
							+ version_type + "'  ORDER BY PRIORITY");
			sql = session.createSQLQuery(query.toString()).addScalar("NAME", Hibernate.STRING)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		} else {
			query.append(
					"select  TERM as NAME,TERM_DESC as SUMMARY,PRIORITY as PRIORITY  from IHP_GENE_GLSRY_HELT_HABIT where REPORT_VERSION='"
							+ version_type + "' ORDER BY PRIORITY");
			sql = session.createSQLQuery(query.toString()).addScalar("NAME", Hibernate.STRING)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		}
		glossarydata = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return glossarydata;
	}

	@Override
	public List<GeneReportDataPojo> getListOfHindiRef(String language, String version_type) {
		if (version_type.equalsIgnoreCase("v2.1")) {
			version_type = "v2";
		}
		List<GeneReportDataPojo> hindirefdata = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql;
		if (language.equals("Marathi")) {
			query.append(
					"select TERM_IN_REPORT_M as NAME,COMMON_NAME_M as SUMMARY,PRIORITY as PRIORITY  from IHP_GENE_HINDI_REF where REPORT_VERSION='"
							+ version_type + "'  ORDER BY PRIORITY ");
			sql = session.createSQLQuery(query.toString()).addScalar("NAME", Hibernate.STRING)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		} else if (language.equals("Hindi")) {
			query.append(
					"select TERM_IN_REPORT_H as NAME,COMMON_NAME_H as SUMMARY,PRIORITY as PRIORITY  from IHP_GENE_HINDI_REF where REPORT_VERSION='"
							+ version_type + "'  ORDER BY PRIORITY ");
			sql = session.createSQLQuery(query.toString()).addScalar("NAME", Hibernate.STRING)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		} else {
			query.append(
					"select TERM_IN_REPORT as NAME,COMMON_NAME as SUMMARY,PRIORITY as PRIORITY  from IHP_GENE_HINDI_REF where REPORT_VERSION='"
							+ version_type + "' ORDER BY PRIORITY ");
			sql = session.createSQLQuery(query.toString()).addScalar("NAME", Hibernate.STRING)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		}
		hindirefdata = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return hindirefdata;
	}

	@Override
	public List<GeneReportDataPojo> getAllSmsData(String startdate, String enddate, String reportStatus,
			String version_type) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		query.append(
				"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHRD.REPORT_STATUS \"REPORT_STATUS\",IGFM.RECORD_ID \"RECORD_ID\",IGFM.REASON_FOR_STATUS \"REASON_FOR_STATUS\",IGFM.STATUS \"STATUS\",GHRD.CONATCT_NO \"CELL_NO\",GHRD.EMAIL_ID \"EMAIL\",GHRD.SMS_STATUS \"SMS_STATUS\",GHRD.EMAIL_STATUS \"EMAIL_STATUS\" FROM IHP_GENE_HEALTH_RESULT_2 GHRD INNER JOIN IHP_GENE_FOLLOWUP_MASTER IGFM ON GHRD.barcode=IGFM.barcode WHERE ");
		query.append(
				"IGFM.RECORD_ID IN ((select max(IGFM.RECORD_ID)  from IHP_GENE_FOLLOWUP_MASTER IGFM group by IGFM.barcode )) AND GHRD.REPORT_STATUS ='Approved' AND EMAIL_STATUS='Sent' AND IGFM.LANGUAGE ='English' AND GHRD.DATE_OF_DATA_INSERT BETWEEN to_date('"
						+ startdate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
						+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");
		Query sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
				.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
				.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
				.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
				.addScalar("REPORT_STATUS", Hibernate.STRING).addScalar("RECORD_ID", Hibernate.INTEGER)
				.addScalar("REASON_FOR_STATUS", Hibernate.STRING).addScalar("STATUS", Hibernate.STRING)
				.addScalar("CELL_NO", Hibernate.STRING).addScalar("EMAIL", Hibernate.STRING)
				.addScalar("SMS_STATUS", Hibernate.STRING).addScalar("EMAIL_STATUS", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<GeneReportDataPojo> AllGeneticsData = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return AllGeneticsData;

	}

	@Override
	public String SetbulkPermission(String startdate, String enddate, String version_type) {
		String hql = null;
		Query query = null;
		String return_val = null;
		Session session =

				sessionFactory.openSession();
		hql = "UPDATE IHP_GENE_HEALTH_RESULT_2 set  BULK_PERM='Okay' where DATE_OF_DATA_INSERT BETWEEN to_date('"
				+ startdate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('" + enddate
				+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS') AND REPORT_VERSION='" + version_type + "'";
		query = session.createSQLQuery(hql);
		Integer result = query.executeUpdate();
		session.close();
		if (result > 0) {
			return_val = "Sucess";
			return return_val;
		} else {
			return_val = "Fail";
			return return_val;
		}
	}

	@Override
	public List<GeneReportDataPojo> getAllSummaryReportSmsEmailData(String startdate, String enddate,
			String reportStatus, String version_type) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql = null;
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.1")) {
			query.append(
					"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",IGCSD.REPORT_APPROVEDREJECT_REASON \"REPORT_STATUS\",IGCSD.RECORD_ID \"RECORD_ID\",IGCSD.SUMMARY_REPORT_SEND_STATUS \"REASON_FOR_STATUS\",IGCSD.REPORT_APPROVEDREJECT_REASON \"STATUS\",GHRD.CONATCT_NO \"CELL_NO\",GHRD.EMAIL_ID \"EMAIL\",IGCSD.SMS_STATUS \"SMS_STATUS\",IGCSD.EMAIL_STATUS \"EMAIL_STATUS\",IGCSD.REPORT_VERSION \"REPORT_VERSION\",IGCSD.DATE_OF_APPROVEDREJECT_REASON \"DATE_OF_APPROVEDREJECT_REASON\",IGCSD.CREATION_DATE \"CREATION_DATE\""
							+ "FROM IHP_GENE_COUNS_SUMMARY_DATA  IGCSD left join   ( select distinct(BENEFICARY_ID),NAME,BARCODE,EHR_ID,VISIT_ID, REPORT_VERSION ,AGE, GENDER,CONATCT_NO,EMAIL_ID from IHP_GENE_HEALTH_RESULT_2  where REPORT_VERSION='v2') GHRD on GHRD.beneficary_id= IGCSD.beneficary_id  WHERE IGCSD.REPORT_VERSION='v2' AND IGCSD.PHYSICIAN_STATUS is not null AND ");
			query.append("IGCSD.DATE_OF_APPROVEDREJECT_REASON BETWEEN to_date('" + startdate
					+ " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
					+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");
			sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
					.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
					.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
					.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
					.addScalar("REPORT_STATUS", Hibernate.STRING).addScalar("RECORD_ID", Hibernate.INTEGER)
					.addScalar("REASON_FOR_STATUS", Hibernate.STRING).addScalar("STATUS", Hibernate.STRING)
					.addScalar("CELL_NO", Hibernate.STRING).addScalar("EMAIL", Hibernate.STRING)
					.addScalar("SMS_STATUS", Hibernate.STRING).addScalar("EMAIL_STATUS", Hibernate.STRING)
					.addScalar("DATE_OF_APPROVEDREJECT_REASON", Hibernate.DATE)
					.addScalar("CREATION_DATE", Hibernate.DATE)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));

		} else if (version_type.equalsIgnoreCase("v2.2")) {
			query.append("SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",G"
					+ "HRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"A"
					+ "GE\",GHRD.GENDER \"GENDER\",IGCSD.REPORT_APPROVEDREJECT_REASON \"REPORT_STATUS\""
					+ ",IGCSD.RECORD_ID \"RECORD_ID\",IGCSD.SUMMARY_REPORT_SEND_STATUS \"REASON_FOR_STA"
					+ "TUS\",IGCSD.REPORT_APPROVEDREJECT_REASON \"STATUS\",GHRD.CONATCT_NO \"CELL_NO\","
					+ "GHRD.EMAIL_ID \"EMAIL\",IGCSD.SMS_STATUS \"SMS_STATUS\",IGCSD.EMAIL_STATUS \"EMA"
					+ "IL_STATUS\",IGCSD.REPORT_VERSION \"REPORT_VERSION\",IGCSD.DATE_OF_APPROVEDREJECT"
					+ "_REASON \"DATE_OF_APPROVEDREJECT_REASON\",IGCSD.CREATION_DATE \"CREATION_DATE\"F"
					+ "ROM IHP_GENE_COUNS_SUMMARY_DATA  IGCSD left join   ( select distinct(BENEFICARY_"
					+ "ID),NAME,BARCODE,EHR_ID,VISIT_ID, REPORT_VERSION ,AGE, GENDER,CONATCT_NO,EMAIL_I"
					+ "D from IHP_GENE_NUTRI_RESULT_2  where REPORT_VERSION='v2.2') GHRD on GHRD.benefi"
					+ "cary_id= IGCSD.beneficary_id  WHERE IGCSD.REPORT_VERSION='v2.2' AND IGCSD.PHYSIC"
					+ "IAN_STATUS='Done' AND ");
			query.append((new StringBuilder("IGCSD.DATE_OF_APPROVEDREJECT_REASON BETWEEN to_date('")).append(startdate)
					.append(" 00:00:00','dd-mm-yyyy HH24:MI:SS') ").append("AND to_date('").append(enddate)
					.append(" 23:59:59', 'dd-mm-yyyy HH24:MI:SS')").toString());
			sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
					.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
					.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
					.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
					.addScalar("REPORT_STATUS", Hibernate.STRING).addScalar("RECORD_ID", Hibernate.INTEGER)
					.addScalar("REASON_FOR_STATUS", Hibernate.STRING).addScalar("STATUS", Hibernate.STRING)
					.addScalar("CELL_NO", Hibernate.STRING).addScalar("EMAIL", Hibernate.STRING)
					.addScalar("SMS_STATUS", Hibernate.STRING).addScalar("EMAIL_STATUS", Hibernate.STRING)
					.addScalar("DATE_OF_APPROVEDREJECT_REASON", Hibernate.DATE)
					.addScalar("CREATION_DATE", Hibernate.DATE)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		} else if (version_type.equalsIgnoreCase("v2.3")) {
			query.append(
					"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHRD.REPORT_STATUS \"REPORT_STATUS\",IGFM.RECORD_ID \"RECORD_ID\",IGFM.REASON_FOR_STATUS \"REASON_FOR_STATUS\",IGFM.STATUS \"STATUS\",GHRD.CONATCT_NO \"CELL_NO\",GHRD.EMAIL_ID \"EMAIL\",GHRD.SMS_STATUS \"SMS_STATUS\",GHRD.EMAIL_STATUS \"EMAIL_STATUS\" FROM IHP_GENE_NUTRI_RESULT_2 GHRD INNER JOIN IHP_GENE_FOLLOWUP_MASTER IGFM ON GHRD.barcode=IGFM.barcode  AND GHRD.REPORT_VERSION=IGFM.REPORT_VERSION WHERE ");
			query.append(
					"IGFM.RECORD_ID IN ((select max(IGFM.RECORD_ID)  from IHP_GENE_FOLLOWUP_MASTER IGFM where IGFM.REPORT_VERSION ='"
							+ version_type
							+ "' group by IGFM.barcode )) AND GHRD.REPORT_STATUS ='Approved' AND GHRD.REPORT_VERSION ='"
							+ version_type + "' AND GHRD.DATE_OF_DATA_INSERT BETWEEN to_date('" + startdate
							+ " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
							+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");
			sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
					.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
					.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
					.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
					.addScalar("REPORT_STATUS", Hibernate.STRING).addScalar("RECORD_ID", Hibernate.INTEGER)
					.addScalar("REASON_FOR_STATUS", Hibernate.STRING).addScalar("STATUS", Hibernate.STRING)
					.addScalar("CELL_NO", Hibernate.STRING).addScalar("EMAIL", Hibernate.STRING)
					.addScalar("SMS_STATUS", Hibernate.STRING).addScalar("EMAIL_STATUS", Hibernate.STRING)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));

		} else {
			query.append(
					"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",IGCSD.REPORT_APPROVEDREJECT_REASON \"REPORT_STATUS\",IGCSD.RECORD_ID \"RECORD_ID\",IGCSD.SUMMARY_REPORT_SEND_STATUS \"REASON_FOR_STATUS\",IGCSD.REPORT_APPROVEDREJECT_REASON \"STATUS\",GHRD2.CONATCT_NO \"CELL_NO\",GHRD2.EMAIL_ID \"EMAIL\",IGCSD.SMS_STATUS \"SMS_STATUS\",IGCSD.EMAIL_STATUS \"EMAIL_STATUS\",IGCSD.REPORT_VERSION \"REPORT_VERSION\",IGCSD.DATE_OF_APPROVEDREJECT_REASON \"DATE_OF_APPROVEDREJECT_REASON\",IGCSD.CREATION_DATE \"CREATION_DATE\""
							+ "FROM IHP_GENE_COUNS_SUMMARY_DATA  IGCSD left join   ( select distinct(BENEFICARY_ID),NAME,BARCODE,EHR_ID,VISIT_ID, REPORT_VERSION ,AGE, GENDER,CONATCT_NO,EMAIL_ID from IHP_GENE_HEALTH_PANEL_RESULT  where REPORT_VERSION='v1') GHRD on GHRD.beneficary_id= IGCSD.beneficary_id  left join( select distinct(BENEFICARY_ID),CONATCT_NO,EMAIL_ID from IHP_GENE_HEALTH_RESULT_2 where REPORT_VERSION='v2.1')GHRD2 on GHRD2.beneficary_id= IGCSD.beneficary_id WHERE IGCSD.REPORT_VERSION='v1' AND IGCSD.PHYSICIAN_STATUS is not null AND ");
			query.append("IGCSD.DATE_OF_APPROVEDREJECT_REASON BETWEEN to_date('" + startdate
					+ " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
					+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");
			sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
					.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
					.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
					.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
					.addScalar("REPORT_STATUS", Hibernate.STRING).addScalar("RECORD_ID", Hibernate.INTEGER)
					.addScalar("REASON_FOR_STATUS", Hibernate.STRING).addScalar("STATUS", Hibernate.STRING)
					.addScalar("CELL_NO", Hibernate.STRING).addScalar("EMAIL", Hibernate.STRING)
					.addScalar("SMS_STATUS", Hibernate.STRING).addScalar("EMAIL_STATUS", Hibernate.STRING)
					.addScalar("DATE_OF_APPROVEDREJECT_REASON", Hibernate.DATE)
					.addScalar("CREATION_DATE", Hibernate.DATE)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));

		}

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<GeneReportDataPojo> AllGeneticsData = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return AllGeneticsData;
	}

	@Override
	public boolean UpdateSummaryReportSmsEmailSendStatus(String beneficary_id, String data, String action,
			String version_type) {
		String hql = null;
		Query query = null;
		CRMUser userobj = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String user = userobj.getUsername();
		Session session = sessionFactory.openSession();

		if (action.equals("sms")) {
			hql = "UPDATE IHP_GENE_COUNS_SUMMARY_DATA set SMS_STATUS ='Sent',SMS_SENTBY ='" + user
					+ "',DATE_OF_SMS_STATUS =systimestamp   WHERE BENEFICARY_ID ='" + beneficary_id
					+ "' AND REPORT_VERSION ='" + version_type + "'";
		} else if (action.equals("email")) {
			hql = "UPDATE IHP_GENE_COUNS_SUMMARY_DATA set EMAIL_STATUS ='Sent' ,EMAIL_SENTBY ='" + user
					+ "',DATE_OF_EMAIL_STATUS =systimestamp  WHERE BENEFICARY_ID ='" + beneficary_id
					+ "'AND REPORT_VERSION ='" + version_type + "'";
		} else {
			hql = "UPDATE IHP_GENE_COUNS_SUMMARY_DATA set WHATTSAPP_STATUS ='Sent',WHATTSAPP_STATUS_SENTBY ='" + user
					+ "',DATE_OF_WHATTSAPP_STATUS =systimestamp WHERE BENEFICARY_ID ='" + beneficary_id
					+ "'AND REPORT_VERSION ='" + version_type + "'";
		}

		query = session.createSQLQuery(hql);
		int result = query.executeUpdate();
		session.close();
		return true;
	}

	@Override
	public List<GeneSummaryReportPojo> getSummaryReportDataforSmsEmail(String beneficary_id, String version_type) {

		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);

		if (version_type.equalsIgnoreCase("v1")) {
			query.append(
					"select distinct(IGHPR.barcode) \"barcode\",IGHPR.beneficary_id \"beneficary_id\",IGHPR.ehr_id \"ehr_id\",IGHPR.visit_id \"visit_id\",IGHPR.name \"name\",IGHPR.age \"age\",IGHPR.gender \"gender\", to_char(IGCSD.NUTRITION_AND_FITNESS ) \"nutrition_and_fitness\",to_char(IGCSD.ADDITIONAL_REMARKS) \"addtional_remarks\",to_char(IGCSD.SIGNIFICANT_CLINICAL_HISTORY) \"significant_clinical_history\" ,IGCSD.created_by\"created_by\" , IGCSD.examine_by\"examine_by\",IGHPR.MEMBER_ID \"member_id\",IGHPR.REPORT_VERSION \"report_version\",to_char(IGCSD.NUTRITION_AND_FITNESS_ADD) \"nutrition_and_fitness_add\",IGCSD.report_path\"report_path\" from ihp_gene_health_panel_result IGHPR  inner join IHP_GENE_COUNS_SUMMARY_DATA IGCSD on IGHPR.beneficary_id= IGCSD.BENEFICARY_ID AND IGHPR.REPORT_VERSION=IGCSD.REPORT_VERSION  where ");
		} else if (version_type.equalsIgnoreCase("v1")) {
			query.append(
					"select distinct(IGHPR.barcode) \"barcode\",IGHPR.beneficary_id \"beneficary_id\",IGHPR.ehr_id \"ehr_id\",IGHPR.visit_id \"visit_id\",IGHPR.name \"name\",IGHPR.age \"age\",IGHPR.gender \"gender\", to_char(IGCSD.NUTRITION_AND_FITNESS ) \"nutrition_and_fitness\",to_char(IGCSD.ADDITIONAL_REMARKS) \"addtional_remarks\",to_char(IGCSD.SIGNIFICANT_CLINICAL_HISTORY) \"significant_clinical_history\" ,IGCSD.created_by\"created_by\" , IGCSD.examine_by\"examine_by\",IGHPR.MEMBER_ID \"member_id\",IGHPR.REPORT_VERSION \"report_version\",to_char(IGCSD.NUTRITION_AND_FITNESS_ADD) \"nutrition_and_fitness_add\" ,IGCSD.report_path\"report_path\" from IHP_GENE_HEALTH_RESULT_2 IGHPR  inner join IHP_GENE_COUNS_SUMMARY_DATA IGCSD on IGHPR.beneficary_id= IGCSD.BENEFICARY_ID  AND IGHPR.REPORT_VERSION=IGCSD.REPORT_VERSION where ");
		} else {
			query.append(
					"select distinct(IGHPR.barcode) \"barcode\",IGHPR.beneficary_id \"beneficary_id\",IGHPR.ehr_id \"ehr_id\",IGHPR.visit_id \"visit_id\",IGHPR.name \"name\",IGHPR.age \"age\",IGHPR.gender \"gender\", to_char(IGCSD.NUTRITION_AND_FITNESS ) \"nutrition_and_fitness\",to_char(IGCSD.ADDITIONAL_REMARKS) \"addtional_remarks\",to_char(IGCSD.SIGNIFICANT_CLINICAL_HISTORY) \"significant_clinical_history\" ,IGCSD.created_by\"created_by\" , IGCSD.examine_by\"examine_by\",IGHPR.MEMBER_ID \"member_id\",IGHPR.REPORT_VERSION \"report_version\",to_char(IGCSD.NUTRITION_AND_FITNESS_ADD) \"nutrition_and_fitness_add\" ,IGCSD.report_path\"report_path\" from IHP_GENE_NUTRI_RESULT_2 IGHPR  inner join IHP_GENE_COUNS_SUMMARY_DATA IGCSD on IGHPR.beneficary_id= IGCSD.BENEFICARY_ID  AND IGHPR.REPORT_VERSION=IGCSD.REPORT_VERSION where ");

		}
		query.append("IGHPR.REPORT_VERSION='" + version_type + "' AND ");

		query.append("IGHPR.beneficary_id='" + beneficary_id + "'");
		Query sql = session.createSQLQuery(query.toString()).addScalar("barcode", Hibernate.STRING)
				.addScalar("beneficary_id", Hibernate.STRING).addScalar("ehr_id", Hibernate.STRING)
				.addScalar("visit_id", Hibernate.STRING).addScalar("name", Hibernate.STRING)
				.addScalar("age", Hibernate.INTEGER).addScalar("gender", Hibernate.STRING)
				.addScalar("nutrition_and_fitness", Hibernate.STRING).addScalar("addtional_remarks", Hibernate.STRING)
				.addScalar("significant_clinical_history", Hibernate.STRING).addScalar("created_by", Hibernate.STRING)
				.addScalar("examine_by", Hibernate.STRING).addScalar("member_id", Hibernate.STRING)
				.addScalar("report_version", Hibernate.STRING).addScalar("nutrition_and_fitness_add", Hibernate.STRING)
				.addScalar("report_path", Hibernate.STRING)

				.setResultTransformer(Transformers.aliasToBean(GeneSummaryReportPojo.class));

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<GeneSummaryReportPojo> AllSummaryData = (List<GeneSummaryReportPojo>) sql.list();
		session.close();
		return AllSummaryData;

	}

	@Override
	public List<GeneFoodSourcesStaticDataPojo> getListOfGenFoodSourcesData() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria LeadPriCriteria = session.createCriteria(GeneFoodSourcesStaticDataPojo.class);
		@SuppressWarnings("unchecked")
		List<GeneFoodSourcesStaticDataPojo> listFoodSourcesData = LeadPriCriteria.list();

		tx.commit();
		session.close();
		return listFoodSourcesData;
	}

	@Override
	public List<GeneHindiRefStaticDataPojo> getListOfGenHindiRefData() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria LeadPriCriteria = session.createCriteria(GeneHindiRefStaticDataPojo.class);
		@SuppressWarnings("unchecked")
		List<GeneHindiRefStaticDataPojo> listHindiRefData = LeadPriCriteria.list();
		tx.commit();
		session.close();
		return listHindiRefData;
	}

	@Override
	public List<GeneGlossaryStaticDataPojo> getListOfGenGlossaryData() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria LeadPriCriteria = session.createCriteria(GeneGlossaryStaticDataPojo.class);
		@SuppressWarnings("unchecked")
		List<GeneGlossaryStaticDataPojo> listGlossaryData = LeadPriCriteria.list();
		tx.commit();
		session.close();
		return listGlossaryData;
	}

	@SuppressWarnings("unchecked")
	@Override
	public String GetReportPathOfSummary(String beneficary_id, String version_type) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = session.createSQLQuery(
				"select REPORT_PATH as report_path  from IHP_GENE_COUNS_SUMMARY_DATA where BENEFICARY_ID='"
						+ beneficary_id + "' AND REPORT_VERSION='" + version_type + "'");
		String result = query.uniqueResult().toString();
		session.flush();
		tx.commit();
		session.close();
		return result;
	}

	@Override
	public List<GeneSummaryReportPojo> GetDataforSmsEmail(String beneficary_id, String version_type) {
		if (version_type.equalsIgnoreCase("v1")) {
			version_type = "v2.1";
		}

		List<GeneSummaryReportPojo> data = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		if (version_type.equalsIgnoreCase("v2.3") || version_type.equalsIgnoreCase("v2.2")) {
			query.append(
					"select distinct(BARCODE) as barcode,EMAIL_ID as email_id,CONATCT_NO as contact_no,REPORT_VERSION as report_version from IHP_GENE_NUTRI_RESULT_2 where BENEFICARY_ID='"
							+ beneficary_id + "' AND REPORT_VERSION='" + version_type + "'");
		} else {
			query.append(
					"select distinct(BARCODE) as barcode,EMAIL_ID as email_id,CONATCT_NO as contact_no,REPORT_VERSION as report_version from IHP_GENE_HEALTH_RESULT_2 where BENEFICARY_ID='"
							+ beneficary_id + "' AND REPORT_VERSION='" + version_type + "'");
		}

		Query sql = session.createSQLQuery(query.toString()).addScalar("barcode", Hibernate.STRING)
				.addScalar("email_id", Hibernate.STRING).addScalar("contact_no", Hibernate.STRING)
				.addScalar("report_version", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(GeneSummaryReportPojo.class));
		data = (List<GeneSummaryReportPojo>) sql.list();
		session.close();
		return data;
	}

	@Override
	public List<GeneSummaryAutoMasterDataPojo> getListOfGeneSummaryAutoMaster() {

		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria LeadPriCriteria = session.createCriteria(GeneSummaryAutoMasterDataPojo.class);
		@SuppressWarnings("unchecked")
		List<GeneSummaryAutoMasterDataPojo> listSummaryAutoMaster = LeadPriCriteria.list();
		tx.commit();
		session.close();
		return listSummaryAutoMaster;

	}

	@Override
	public List<GeneReportDataPojo> getListOfGeneReportDataOnBeneficaryID(String beneficary_id, String version_type) {
		List<GeneReportDataPojo> data = null;
		Session session = sessionFactory.openSession();
		String query;
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.2")) {
			query = "Select distinct(MR.BARCODE) as BARCODE,MR.ENG_REPORT_LOC as ENG_REPORT_LOC,MR.MAR_REPORT_LOC as MAR_REPORT_LOC,MR.HIN_REPORT_LOC as HIN_REPORT_LOC,AR.ENG_REPORT_LOC as CATEGORIES from IHP_GENE_HEALTH_RESULT_2  MR LEFT OUTER JOIN IHP_GENE_NUTRI_RESULT_2 AR ON (MR.BENEFICARY_ID = AR.BENEFICARY_ID) where MR.BENEFICARY_ID='"
					+ beneficary_id + "' AND MR.REPORT_VERSION='v2' AND AR.REPORT_VERSION='v2.2'";
		} else if (version_type.equalsIgnoreCase("v1")) {
			query = "Select distinct(MR.BARCODE) as BARCODE,MR.ENG_REPORT_LOC as ENG_REPORT_LOC,MR.MAR_REPORT_LOC as MAR_REPORT_LOC,MR.HIN_REPORT_LOC as HIN_REPORT_LOC,AR.ENG_REPORT_LOC as CATEGORIES from  IHP_GENE_HEALTH_PANEL_RESULT  MR LEFT OUTER JOIN IHP_GENE_HEALTH_RESULT_2 AR ON (MR.BENEFICARY_ID = AR.BENEFICARY_ID) where MR.BENEFICARY_ID='"
					+ beneficary_id + "'  AND MR.REPORT_VERSION='" + version_type + "'";
		} else {
			query = "Select distinct(MR.BARCODE) as BARCODE,MR.ENG_REPORT_LOC as ENG_REPORT_LOC,MR.MAR_REPORT_LOC as MAR_REPORT_LOC,MR.HIN_REPORT_LOC as HIN_REPORT_LOC,MR.ENG_REPORT_LOC as CATEGORIES from IHP_GENE_NUTRI_RESULT_2  MR  where MR.BENEFICARY_ID='"
					+ beneficary_id + "' AND MR.REPORT_VERSION='" + version_type + "' ";

		}

		Query sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
				.addScalar("ENG_REPORT_LOC", Hibernate.STRING).addScalar("MAR_REPORT_LOC", Hibernate.STRING)
				.addScalar("HIN_REPORT_LOC", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		data = (List<GeneReportDataPojo>) sql.list();
		if (data.size() == 0 && (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.2"))) {
			version_type = "v2";
			query = "Select distinct(MR.BARCODE) as BARCODE,MR.ENG_REPORT_LOC as ENG_REPORT_LOC,MR.MAR_REPORT_LOC as MAR_REPORT_LOC,MR.HIN_REPORT_LOC as HIN_REPORT_LOC,AR.ENG_REPORT_LOC as CATEGORIES from IHP_GENE_HEALTH_RESULT_2  MR LEFT OUTER JOIN IHP_GENE_NUTRI_RESULT_2 AR ON (MR.BENEFICARY_ID = AR.BENEFICARY_ID) where MR.BENEFICARY_ID='"
					+ beneficary_id + "' AND MR.REPORT_VERSION='" + version_type + "'";
			sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
					.addScalar("ENG_REPORT_LOC", Hibernate.STRING).addScalar("MAR_REPORT_LOC", Hibernate.STRING)
					.addScalar("HIN_REPORT_LOC", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
			data = (List<GeneReportDataPojo>) sql.list();
		}
		session.close();
		return data;
	}

	@Override
	public List<GeneReportDataPojo> getListOfMedReportDataOnBeneficaryID(String beneficary_id) {
		List<GeneReportDataPojo> data = null;
		Session session = sessionFactory.openSession();
		String query;
		query = "Select distinct(Barcode_Id), Beneficiary_ID ,Path from INDUS.IHP_MEDNAWISE_REPORT  where Beneficiary_ID='"
				+ beneficary_id + "'";
		session.close();
		return data;
	}

	@Override
	public boolean UpdateBmiAgainstBeneficaryID(String bmiresult, String beneficary_id, String version_type) {
		Session sessionobj = sessionFactory.openSession();
		Transaction tx = sessionobj.beginTransaction();
		Query query = null;
		if (version_type.equalsIgnoreCase("v1")) {
			query = sessionobj
					.createSQLQuery("select distinct(age) from IHP_GENE_HEALTH_PANEL_RESULT where BENEFICARY_ID='"
							+ beneficary_id + "'");
		} else if (version_type.equalsIgnoreCase("v2")) {
			query = sessionobj.createSQLQuery("select distinct(age) from IHP_GENE_HEALTH_RESULT_2 where BENEFICARY_ID='"
					+ beneficary_id + "' and REPORT_VERSION='" + version_type + "'");
		} else {
			query = sessionobj.createSQLQuery("select distinct(age) from IHP_GENE_NUTRI_RESULT_2 where BENEFICARY_ID='"
					+ beneficary_id + "' and REPORT_VERSION='" + version_type + "'");

		}
		int age = Integer.parseInt((String) query.uniqueResult());

		String hql = null;
		String bmi_type = null;
		boolean return_val;
		Session session = sessionFactory.openSession();
		float bmi = Float.parseFloat(bmiresult);
		if (age < 15) {
			// below fifteen is child
			bmi_type = "child";
		} else if (age > 14 && age < 18) {
			// greater than 14 and less than 18 is teenager
			bmi_type = "teenager";
		} else if (age > 17) {
			// who is greater than 17b is adult
			if (bmi < 18.5) {
				bmi_type = "Underweight";
			} else if (bmi > 18.4 && bmi < 23.0) {
				bmi_type = "Normal";
			} else if (bmi > 22.9 && bmi < 27.5) {
				bmi_type = "Overweight";
			} else {
				bmi_type = "Obesity";
			}
		}

		if (version_type.equalsIgnoreCase("v1")) {
			hql = "update IHP_GENE_NUTRI_PANEL_RESULT  set BMI='" + bmiresult + "' ,BMI_TYPE='" + bmi_type
					+ "' WHERE BENEFICARY_ID='" + beneficary_id + "' AND REPORT_VERSION='" + version_type + "'";
		} else if (version_type.equalsIgnoreCase("v2")) {
			hql = "update IHP_GENE_NUTRI_RESULT_2  set BMI='" + bmiresult + "' ,BMI_TYPE='" + bmi_type
					+ "' WHERE BENEFICARY_ID='" + beneficary_id + "' AND REPORT_VERSION='" + version_type + "'";
		} else {
			hql = "update IHP_GENE_NUTRI_RESULT_2  set BMI='" + bmiresult + "' ,BMI_TYPE='" + bmi_type
					+ "' WHERE BENEFICARY_ID='" + beneficary_id + "'";
		}

		query = session.createSQLQuery(hql);
		Integer result = query.executeUpdate();
		sessionobj.flush();
		tx.commit();
		sessionobj.close();
		session.close();
		if (result > 0) {
			return_val = true;
			return return_val;
		} else {
			return_val = false;
			return return_val;
		}

	}

	@Override
	public List<GeneCounselingReportPojo> getAddtionalRemarkDetails(String beneficary_id, String version_type) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		if (version_type.equalsIgnoreCase("V2")) {
			query.append(
					"select DISTINCT (IGHR.AGE) AS age ,IGHR.bmi_type AS BMI_TYPE ,CASE WHEN IGHR.AGE < 15 THEN to_char(IGHCAAR.CHILD) WHEN IGHR.AGE < 18 and IGHR.AGE > 14  THEN to_char(IGHCAAR.TEENAGER) WHEN IGHR.AGE > 17  THEN to_char(IGHCAAR.ADULT) END \"addtional_remarks\" from IHP_GENE_NUTRI_RESULT_2  IGHR LEFT OUTER JOIN IHP_GENE_COUNS_AUTO_ADD_REMARK IGHCAAR ON (IGHR.REPORT_VERSION=IGHCAAR.REPORT_VERSION) where IGHR.BENEFICARY_ID='"
							+ beneficary_id + "' AND IGHR.REPORT_VERSION='v2'");
		} else if (version_type.equalsIgnoreCase("V2.3")) {
			query.append(
					"select DISTINCT (IGHR.AGE) AS age,IGHR.bmi_type AS BMI_TYPE,CASE WHEN IGHR.AGE < 15 THEN to_char(IGHCAAR.CHILD) WHEN IGHR.AGE < 18 and IGHR.AGE > 14  THEN to_char(IGHCAAR.TEENAGER) WHEN IGHR.AGE > 17  THEN to_char(IGHCAAR.ADULT) END \"addtional_remarks\" from IHP_GENE_NUTRI_RESULT_2  IGHR LEFT OUTER JOIN IHP_GENE_COUNS_AUTO_ADD_REMARK IGHCAAR ON (IGHR.REPORT_VERSION=IGHCAAR.REPORT_VERSION) where IGHR.BENEFICARY_ID='"
							+ beneficary_id + "' AND IGHR.REPORT_VERSION='v2.3'");
		} else {
			query.append(
					"select DISTINCT (IGHR.AGE) AS age,IGHR.bmi_type AS BMI_TYPE,CASE WHEN IGHR.AGE < 15 THEN to_char(IGHCAAR.CHILD) WHEN IGHR.AGE < 18 and IGHR.AGE > 14  THEN to_char(IGHCAAR.TEENAGER) WHEN IGHR.AGE > 17  THEN to_char(IGHCAAR.ADULT) END \"addtional_remarks\" from IHP_GENE_NUTRI_RESULT_2  IGHR LEFT OUTER JOIN IHP_GENE_COUNS_AUTO_ADD_REMARK IGHCAAR ON (IGHR.REPORT_VERSION=IGHCAAR.REPORT_VERSION) where IGHR.BENEFICARY_ID='"
							+ beneficary_id + "' AND IGHR.REPORT_VERSION='v2.2'");
		}
		Query sql = session.createSQLQuery(query.toString()).addScalar("age", Hibernate.STRING)
				.addScalar("bmi_type", Hibernate.STRING).addScalar("addtional_remarks", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(GeneCounselingReportPojo.class));

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<GeneCounselingReportPojo> AdditonalRemark = (List<GeneCounselingReportPojo>) sql.list();
		session.close();
		return AdditonalRemark;
	}

	@SuppressWarnings("null")
	@Override
	public Set<GeneSummaryAutoMasterDataPojo> getRecommendationDetails(String beneficary_id, String version_type) {

		Session session = sessionFactory.openSession();

		StringBuffer query = new StringBuffer(250);
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.3")) {
			query.append("select " + "distinct(PRIORITY)  \"priority\", " + "RESULT  \"result\", "
					+ "PRIORITY ||'. '|| RECOMMENDATION  \"recommendation\"" + " from ( select "
					+ "GNRD.BARCODE \"BARCODE\", " + "GNRD.BMI \"RESULT\", " + "GNRD.TRAITS \"TRAITS\", "
					+ "GNRD.RISK_CATEGORY \"RISK_CATEGORY\", " + "GNSD.PRIORITY \"PRIORITY\" , " + "CASE "
					+ "WHEN GNRD.BMI_TYPE ='Normal' AND GNSD.TRAITS = 'Satiety' AND GNSD.COMBINATION_CODE=(select GNRD.RISK_CATEGORY ||'/' ||(select GNRD.RISK_CATEGORY   from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Satiety') from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Eating between Meals/Snacking') THEN TO_CHAR(GNSD.BMI_NORMAL) "
					+ "WHEN GNRD.BMI_TYPE ='Underweight' AND GNSD.TRAITS = 'Satiety' AND GNSD.COMBINATION_CODE=(select GNRD.RISK_CATEGORY ||'/' ||(select GNRD.RISK_CATEGORY   from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Satiety') from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Eating between Meals/Snacking') THEN TO_CHAR(GNSD.BMI_UNDERWEIGHT) "
					+ "WHEN GNRD.BMI_TYPE ='Overweight' AND GNSD.TRAITS = 'Satiety' AND GNSD.COMBINATION_CODE=(select GNRD.RISK_CATEGORY ||'/' ||(select GNRD.RISK_CATEGORY   from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Satiety') from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Eating between Meals/Snacking') THEN TO_CHAR(GNSD.BMI_OVERWEIGHT) "
					+ "WHEN GNRD.BMI_TYPE ='Obesity' AND GNSD.TRAITS = 'Satiety' AND GNSD.COMBINATION_CODE=(select GNRD.RISK_CATEGORY ||'/' ||(select GNRD.RISK_CATEGORY   from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Satiety') from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Eating between Meals/Snacking') THEN TO_CHAR(GNSD.BMI_OBESE) "
					+ "WHEN GNRD.BMI_TYPE ='child'  AND GNSD.TRAITS = 'Satiety' AND GNSD.COMBINATION_CODE=(select GNRD.RISK_CATEGORY ||'/' ||(select GNRD.RISK_CATEGORY   from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Satiety') from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Eating between Meals/Snacking')  THEN TO_CHAR(GNSD.CHILDREN_GROUP) "
					+ "WHEN GNRD.BMI_TYPE ='teenager' AND GNSD.TRAITS = 'Satiety' AND GNSD.COMBINATION_CODE=(select GNRD.RISK_CATEGORY ||'/' ||(select GNRD.RISK_CATEGORY   from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Satiety') from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Eating between Meals/Snacking') THEN TO_CHAR(GNSD.TEENAGERS) "
					+ "WHEN GNRD.BMI_TYPE ='Normal' AND GNSD.TRAITS = 'Caffeine Consumption' AND GNSD.COMBINATION_CODE=(select GNRD.RISK_CATEGORY ||'/' ||(select GNRD.RISK_CATEGORY   from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "' AND GNRD.TRAITS = 'Caffeine Consumption') from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Caffeine Metabolism') THEN TO_CHAR(GNSD.BMI_NORMAL) "
					+ "WHEN GNRD.BMI_TYPE ='Underweight' AND GNSD.TRAITS = 'Caffeine Consumption' AND GNSD.COMBINATION_CODE=(select GNRD.RISK_CATEGORY ||'/' ||(select GNRD.RISK_CATEGORY   from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "' AND GNRD.TRAITS = 'Caffeine Consumption') from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Caffeine Metabolism') THEN TO_CHAR(GNSD.BMI_UNDERWEIGHT) "
					+ "WHEN GNRD.BMI_TYPE ='Overweight' AND GNSD.TRAITS = 'Caffeine Consumption' AND GNSD.COMBINATION_CODE=(select GNRD.RISK_CATEGORY ||'/' ||(select GNRD.RISK_CATEGORY   from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "' AND GNRD.TRAITS = 'Caffeine Consumption') from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Caffeine Metabolism') THEN TO_CHAR(GNSD.BMI_OVERWEIGHT) "
					+ "WHEN GNRD.BMI_TYPE ='Obesity' AND GNSD.TRAITS = 'Caffeine Consumption' AND GNSD.COMBINATION_CODE=(select GNRD.RISK_CATEGORY ||'/' ||(select GNRD.RISK_CATEGORY   from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "' AND GNRD.TRAITS = 'Caffeine Consumption') from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Caffeine Metabolism') THEN TO_CHAR(GNSD.BMI_OBESE) "
					+ "WHEN GNRD.BMI_TYPE ='child' AND GNSD.TRAITS = 'Caffeine Consumption' AND GNSD.COMBINATION_CODE=(select GNRD.RISK_CATEGORY ||'/' ||(select GNRD.RISK_CATEGORY   from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "' AND GNRD.TRAITS = 'Caffeine Consumption') from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Caffeine Metabolism')   THEN TO_CHAR(GNSD.CHILDREN_GROUP) "
					+ "WHEN GNRD.BMI_TYPE ='teenager' AND GNSD.TRAITS = 'Caffeine Consumption' AND GNSD.COMBINATION_CODE=(select GNRD.RISK_CATEGORY ||'/' ||(select GNRD.RISK_CATEGORY   from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "' AND GNRD.TRAITS = 'Caffeine Consumption') from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Caffeine Metabolism')   THEN TO_CHAR(GNSD.TEENAGERS) "
					+ "END \"RECOMMENDATION\" " + "from IHP_GENE_NUTRI_RESULT_2  GNRD "
					+ "LEFT OUTER JOIN IHP_GENE_COUNS_AUTO_SUM_MASTER GNSD " + "ON ( GNRD.TRAITS= GNSD.TRAITS ) "
					+ "where GNRD.BENEFICARY_ID='" + beneficary_id + "' " + "and GNSD.REPORT_VERSION='" + version_type
					+ "' " + "and GNRD.REPORT_VERSION='" + version_type + "' " + "AND GNSD.PRIORITY is not null "
					+ "AND GNSD.COMBINATION_CODE is not  null " + "UNION " + "select " + "GNRD.BARCODE \"BARCODE\", "
					+ "GNRD.BMI \"RESULT\", " + "GNRD.TRAITS \"TRAITS\", " + "GNRD.RISK_CATEGORY \"RISK_CATEGORY\", "
					+ "GNSD.PRIORITY \"PRIORITY\", " + "CASE "
					+ "WHEN GNRD.BMI_TYPE = 'Normal'  and GNSD.COMBINATION_CODE is null THEN  TO_CHAR(GNSD.BMI_NORMAL) "
					+ "WHEN GNRD.BMI_TYPE ='Underweight' and GNSD.COMBINATION_CODE is null THEN TO_CHAR(GNSD.BMI_UNDERWEIGHT) "
					+ "WHEN GNRD.BMI_TYPE ='Overweight' and GNSD.COMBINATION_CODE is null THEN TO_CHAR(GNSD.BMI_OVERWEIGHT) "
					+ "WHEN GNRD.BMI_TYPE ='Obesity' and GNSD.COMBINATION_CODE is null  THEN TO_CHAR(GNSD.BMI_OBESE)  "
					+ "WHEN GNRD.BMI_TYPE ='child' and GNSD.COMBINATION_CODE is null  THEN TO_CHAR(GNSD.CHILDREN_GROUP) "
					+ "WHEN GNRD.BMI_TYPE ='teenager' and GNSD.COMBINATION_CODE is null  THEN TO_CHAR(GNSD.TEENAGERS) "
					+ "END \"RECOMMENDATION\" " + "from IHP_GENE_NUTRI_RESULT_2  GNRD "
					+ "LEFT OUTER JOIN IHP_GENE_COUNS_AUTO_SUM_MASTER GNSD "
					+ "ON ( GNRD.TRAITS= GNSD.TRAITS and GNRD.RISK_CATEGORY = GNSD.RESULT) "
					+ "where GNRD.BENEFICARY_ID='" + beneficary_id + "' " + "and GNSD.REPORT_VERSION='" + version_type
					+ "'  " + "and GNRD.REPORT_VERSION='" + version_type + "' " + "AND GNSD.PRIORITY is not null "
					+ "AND GNSD.COMBINATION_CODE is  null )" + "where " + "RECOMMENDATION  is not null "
					+ "order by PRIORITY asc");

		} else {
			version_type = "v2";
			query.append("select " + "distinct(PRIORITY)  \"priority\", " + "RESULT  \"result\", "
					+ "PRIORITY ||'. '|| RECOMMENDATION  \"recommendation\"" + " from ( select "
					+ "GNRD.BARCODE \"BARCODE\", " + "GNRD.BMI \"RESULT\", " + "GNRD.TRAITS \"TRAITS\", "
					+ "GNRD.RISK_CATEGORY \"RISK_CATEGORY\", " + "GNSD.PRIORITY \"PRIORITY\" , " + "CASE "
					+ "WHEN GNRD.BMI_TYPE ='Normal' AND GNSD.TRAITS = 'Satiety' AND GNSD.COMBINATION_CODE=(select GNRD.RISK_CATEGORY ||'/' ||(select GNRD.RISK_CATEGORY   from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Satiety') from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Eating between Meals/Snacking') THEN TO_CHAR(GNSD.BMI_NORMAL) "
					+ "WHEN GNRD.BMI_TYPE ='Underweight' AND GNSD.TRAITS = 'Satiety' AND GNSD.COMBINATION_CODE=(select GNRD.RISK_CATEGORY ||'/' ||(select GNRD.RISK_CATEGORY   from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Satiety') from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Eating between Meals/Snacking') THEN TO_CHAR(GNSD.BMI_UNDERWEIGHT) "
					+ "WHEN GNRD.BMI_TYPE ='Overweight' AND GNSD.TRAITS = 'Satiety' AND GNSD.COMBINATION_CODE=(select GNRD.RISK_CATEGORY ||'/' ||(select GNRD.RISK_CATEGORY   from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Satiety') from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Eating between Meals/Snacking') THEN TO_CHAR(GNSD.BMI_OVERWEIGHT) "
					+ "WHEN GNRD.BMI_TYPE ='Obesity' AND GNSD.TRAITS = 'Satiety' AND GNSD.COMBINATION_CODE=(select GNRD.RISK_CATEGORY ||'/' ||(select GNRD.RISK_CATEGORY   from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Satiety') from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Eating between Meals/Snacking') THEN TO_CHAR(GNSD.BMI_OBESE) "
					+ "WHEN GNRD.BMI_TYPE ='child'  AND GNSD.TRAITS = 'Satiety' AND GNSD.COMBINATION_CODE=(select GNRD.RISK_CATEGORY ||'/' ||(select GNRD.RISK_CATEGORY   from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Satiety') from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Eating between Meals/Snacking')  THEN TO_CHAR(GNSD.CHILDREN_GROUP) "
					+ "WHEN GNRD.BMI_TYPE ='teenager' AND GNSD.TRAITS = 'Satiety' AND GNSD.COMBINATION_CODE=(select GNRD.RISK_CATEGORY ||'/' ||(select GNRD.RISK_CATEGORY   from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Satiety') from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Eating between Meals/Snacking') THEN TO_CHAR(GNSD.TEENAGERS) "
					+ "WHEN GNRD.BMI_TYPE ='Normal' AND GNSD.TRAITS = 'Caffeine Consumption' AND GNSD.COMBINATION_CODE=(select GNRD.RISK_CATEGORY ||'/' ||(select GNRD.RISK_CATEGORY   from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "' AND GNRD.TRAITS = 'Caffeine Consumption') from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Caffeine Metabolism') THEN TO_CHAR(GNSD.BMI_NORMAL) "
					+ "WHEN GNRD.BMI_TYPE ='Underweight' AND GNSD.TRAITS = 'Caffeine Consumption' AND GNSD.COMBINATION_CODE=(select GNRD.RISK_CATEGORY ||'/' ||(select GNRD.RISK_CATEGORY   from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "' AND GNRD.TRAITS = 'Caffeine Consumption') from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Caffeine Metabolism') THEN TO_CHAR(GNSD.BMI_UNDERWEIGHT) "
					+ "WHEN GNRD.BMI_TYPE ='Overweight' AND GNSD.TRAITS = 'Caffeine Consumption' AND GNSD.COMBINATION_CODE=(select GNRD.RISK_CATEGORY ||'/' ||(select GNRD.RISK_CATEGORY   from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "' AND GNRD.TRAITS = 'Caffeine Consumption') from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Caffeine Metabolism') THEN TO_CHAR(GNSD.BMI_OVERWEIGHT) "
					+ "WHEN GNRD.BMI_TYPE ='Obesity' AND GNSD.TRAITS = 'Caffeine Consumption' AND GNSD.COMBINATION_CODE=(select GNRD.RISK_CATEGORY ||'/' ||(select GNRD.RISK_CATEGORY   from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "' AND GNRD.TRAITS = 'Caffeine Consumption') from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Caffeine Metabolism') THEN TO_CHAR(GNSD.BMI_OBESE) "
					+ "WHEN GNRD.BMI_TYPE ='child' AND GNSD.TRAITS = 'Caffeine Consumption' AND GNSD.COMBINATION_CODE=(select GNRD.RISK_CATEGORY ||'/' ||(select GNRD.RISK_CATEGORY   from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "' AND GNRD.TRAITS = 'Caffeine Consumption') from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Caffeine Metabolism')   THEN TO_CHAR(GNSD.CHILDREN_GROUP) "
					+ "WHEN GNRD.BMI_TYPE ='teenager' AND GNSD.TRAITS = 'Caffeine Consumption' AND GNSD.COMBINATION_CODE=(select GNRD.RISK_CATEGORY ||'/' ||(select GNRD.RISK_CATEGORY   from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "' AND GNRD.TRAITS = 'Caffeine Consumption') from IHP_GENE_NUTRI_RESULT_2  GNRD where GNRD.BENEFICARY_ID='"
					+ beneficary_id + "' and GNRD.REPORT_VERSION='" + version_type
					+ "'AND GNRD.TRAITS = 'Caffeine Metabolism')   THEN TO_CHAR(GNSD.TEENAGERS) "
					+ "END \"RECOMMENDATION\" " + "from IHP_GENE_NUTRI_RESULT_2  GNRD "
					+ "LEFT OUTER JOIN IHP_GENE_COUNS_AUTO_SUM_MASTER GNSD " + "ON ( GNRD.TRAITS= GNSD.TRAITS ) "
					+ "where GNRD.BENEFICARY_ID='" + beneficary_id + "' " + "and GNSD.REPORT_VERSION='v2.2' "
					+ "and GNRD.REPORT_VERSION='" + version_type + "' " + "AND GNSD.PRIORITY is not null "
					+ "AND GNSD.COMBINATION_CODE is not  null " + "UNION " + "select " + "GNRD.BARCODE \"BARCODE\", "
					+ "GNRD.BMI \"RESULT\", " + "GNRD.TRAITS \"TRAITS\", " + "GNRD.RISK_CATEGORY \"RISK_CATEGORY\", "
					+ "GNSD.PRIORITY \"PRIORITY\", " + "CASE "
					+ "WHEN GNRD.BMI_TYPE = 'Normal'  and GNSD.COMBINATION_CODE is null THEN  TO_CHAR(GNSD.BMI_NORMAL) "
					+ "WHEN GNRD.BMI_TYPE ='Underweight' and GNSD.COMBINATION_CODE is null THEN TO_CHAR(GNSD.BMI_UNDERWEIGHT) "
					+ "WHEN GNRD.BMI_TYPE ='Overweight' and GNSD.COMBINATION_CODE is null THEN TO_CHAR(GNSD.BMI_OVERWEIGHT) "
					+ "WHEN GNRD.BMI_TYPE ='Obesity' and GNSD.COMBINATION_CODE is null  THEN TO_CHAR(GNSD.BMI_OBESE)  "
					+ "WHEN GNRD.BMI_TYPE ='child' and GNSD.COMBINATION_CODE is null  THEN TO_CHAR(GNSD.CHILDREN_GROUP) "
					+ "WHEN GNRD.BMI_TYPE ='teenager' and GNSD.COMBINATION_CODE is null  THEN TO_CHAR(GNSD.TEENAGERS) "
					+ "END \"RECOMMENDATION\" " + "from IHP_GENE_NUTRI_RESULT_2  GNRD "
					+ "LEFT OUTER JOIN IHP_GENE_COUNS_AUTO_SUM_MASTER GNSD "
					+ "ON ( GNRD.TRAITS= GNSD.TRAITS and GNRD.RISK_CATEGORY = GNSD.RESULT) "
					+ "where GNRD.BENEFICARY_ID='" + beneficary_id + "' " + "and GNSD.REPORT_VERSION='v2.2'  "
					+ "and GNRD.REPORT_VERSION='" + version_type + "' " + "AND GNSD.PRIORITY is not null "
					+ "AND GNSD.COMBINATION_CODE is  null )" + "where " + "RECOMMENDATION  is not null "
					+ "order by PRIORITY asc");
		}
		Query sql = session.createSQLQuery(query.toString()).addScalar("priority", Hibernate.INTEGER)
				.addScalar("result", Hibernate.STRING).addScalar("recommendation", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(GeneSummaryAutoMasterDataPojo.class));

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<GeneSummaryAutoMasterDataPojo> recommendation = (List<GeneSummaryAutoMasterDataPojo>) sql.list();
		for (GeneSummaryAutoMasterDataPojo recmd : recommendation) {
			int priorityno = recmd.getPriority();

			float bmi = Float.parseFloat(recmd.getResult());
			String bmidetails = Float.toString(bmi);
			if (priorityno == 1) {
				String recmddetails = recmd.getRecommendation();
				if (recmddetails.contains("22.0") || recmddetails.contains("24.0") || recmddetails.contains("28.0")
						|| recmddetails.contains("15.4")) {
					if (bmi < 18.5) {
						recmddetails = recmddetails.replaceAll("15.4", bmidetails);
					} else if (bmi > 18.4 && bmi < 23.0) {
						recmddetails = recmddetails.replaceAll("22.0", bmidetails);
					} else if (bmi > 23.0 && bmi < 27.6) {
						recmddetails = recmddetails.replaceAll("24.0", bmidetails);
					} else {
						recmddetails = recmddetails.replaceAll("28.0", bmidetails);
					}

				}
				recmd.setRecommendation(recmddetails);
			}
		}
		Set<GeneSummaryAutoMasterDataPojo> recommendations = new HashSet<GeneSummaryAutoMasterDataPojo>(recommendation);
		recommendations.addAll(recommendation);
		session.close();
		return recommendations;

	}

	@Override
	public List<GeneCounselingSummaryStaticDataPojo> getCovidDataResult(String beneficary_id, String version_type) {

		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		query.append(
				"select IGHPR.RISK_CATEGORY \"created_by\",IGHPR.TRAITS \"disease\",IGHPR.POSSIBLE_OUTCOME \"associated_risk_factors\",IGCSM.RECOMMENDATION \"survelliance_strategey\" from IHP_GENE_NUTRI_RESULT_2 IGHPR  inner join IHP_GENE_SUMMARY_COVID_MASTER IGCSM on IGHPR.TRAITS=IGCSM.DISEASE  AND IGHPR.RISK_CATEGORY=IGCSM.CODE where ");
		query.append("IGHPR.beneficary_id='" + beneficary_id + "' AND IGHPR.REPORT_VERSION='v2.2' ");

		Query sql = session.createSQLQuery(query.toString()).addScalar("created_by", Hibernate.STRING)
				.addScalar("disease", Hibernate.STRING).addScalar("associated_risk_factors", Hibernate.STRING)
				.addScalar("survelliance_strategey", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(GeneCounselingSummaryStaticDataPojo.class));

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<GeneCounselingSummaryStaticDataPojo> AllRiskCovidData = (List<GeneCounselingSummaryStaticDataPojo>) sql
				.list();
		session.close();
		return AllRiskCovidData;

	}

	@Override
	public String checkAgeCategory(String beneficary_id, String version_type) {

		Session sessionobj = sessionFactory.openSession();
		Transaction tx = sessionobj.beginTransaction();
		Query query = null;
		if (version_type.equalsIgnoreCase("v1")) {
			query = sessionobj
					.createSQLQuery("select distinct(age) from IHP_GENE_HEALTH_PANEL_RESULT where BENEFICARY_ID='"
							+ beneficary_id + "'");
		} else if (version_type.equalsIgnoreCase("v2")) {
			query = sessionobj.createSQLQuery("select distinct(age) from IHP_GENE_HEALTH_RESULT_2 where BENEFICARY_ID='"
					+ beneficary_id + "' and REPORT_VERSION='" + version_type + "'");
		} else {
			query = sessionobj.createSQLQuery("select distinct(age) from IHP_GENE_NUTRI_RESULT_2 where BENEFICARY_ID='"
					+ beneficary_id + "' and REPORT_VERSION='" + version_type + "'");

		}
		int age = Integer.parseInt((String) query.uniqueResult());

		Session session = sessionFactory.openSession();

		String bmi_type;

		if (age < 15) {
			bmi_type = "child";
		} else if (age > 14 && age < 18) {
			bmi_type = "teenager";
		} else {
			bmi_type = "adult";
		}
		String hql = null;
		if (version_type.equalsIgnoreCase("v1")) {
			hql = "update IHP_GENE_NUTRI_PANEL_RESULT  set BMI='00' ,BMI_TYPE='" + bmi_type + "' WHERE BENEFICARY_ID='"
					+ beneficary_id + "' AND REPORT_VERSION='" + version_type + "'";
		} else if (version_type.equalsIgnoreCase("v2")) {
			hql = "update IHP_GENE_NUTRI_RESULT_2  set BMI='00' ,BMI_TYPE='" + bmi_type + "' WHERE BENEFICARY_ID='"
					+ beneficary_id + "' AND REPORT_VERSION='" + version_type + "'";
		} else {
			hql = "update IHP_GENE_NUTRI_RESULT_2  set BMI='00' ,BMI_TYPE='" + bmi_type + "' WHERE BENEFICARY_ID='"
					+ beneficary_id + "'";
		}

		query = session.createSQLQuery(hql);
		Integer result = query.executeUpdate();
		sessionobj.flush();
		tx.commit();
		sessionobj.close();

		// TODO Auto-generated method stub
		return bmi_type;
	}

	@Override
	public String getAddonGeneticsReport(String barcodeno, String version_type) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = null;
		if (version_type.equalsIgnoreCase("v1")) {
			query = session
					.createSQLQuery("select distinct(ENG_REPORT_LOC) from IHP_GENE_HEALTH_RESULT_2 where BARCODE='"
							+ barcodeno + "' and REPORT_VERSION='v2.1'");
		} else if (version_type.equalsIgnoreCase("v2.2")) {
			query = session
					.createSQLQuery("select distinct(ENG_REPORT_LOC) from IHP_GENE_NUTRI_RESULT_2 where BARCODE='"
							+ barcodeno + "' and REPORT_VERSION='v2.2'");
		} else {
			query = session.createSQLQuery("select distinct(age) from IHP_GENE_HEALTH_RESULT_2 where BARCODE='"
					+ barcodeno + "' and REPORT_VERSION='" + version_type + "'");

		}
		String path = (String) query.uniqueResult();
		session.flush();
		tx.commit();
		session.close();
		return path;

	}

	@Override
	public List<GeneSummaryReportPojo> GetDataforSmsEmailForGenetic(String barcodeno, String version_type,
			String language) {

		if (version_type.equalsIgnoreCase("v1")) {
			version_type = "v2.1";
		}

		List<GeneSummaryReportPojo> data = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		if (version_type.equalsIgnoreCase("v2.3") || version_type.equalsIgnoreCase("v2.2")) {
			query.append(
					"select distinct(BARCODE) as barcode,EMAIL_ID as email_id,CONATCT_NO as contact_no,REPORT_VERSION as report_version from IHP_GENE_NUTRI_RESULT_2 where BARCODE='"
							+ barcodeno + "' AND REPORT_VERSION='" + version_type + "'");
		} else {
			query.append(
					"select distinct(BARCODE) as barcode,EMAIL_ID as email_id,CONATCT_NO as contact_no,REPORT_VERSION as report_version from IHP_GENE_HEALTH_RESULT_2 where BARCODE='"
							+ barcodeno + "' AND REPORT_VERSION='" + version_type + "'");
		}

		Query sql = session.createSQLQuery(query.toString()).addScalar("barcode", Hibernate.STRING)
				.addScalar("email_id", Hibernate.STRING).addScalar("contact_no", Hibernate.STRING)
				.addScalar("report_version", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(GeneSummaryReportPojo.class));
		data = (List<GeneSummaryReportPojo>) sql.list();
		session.close();
		return data;
	}

	@Override
	public List<GeneReportDataPojo> GetDataforEmailUpdate(String barcodeno, String version_type) {

		List<GeneReportDataPojo> data = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql = null;
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.1")) {
			query.append(
					"SELECT distinct(GHRD.BARCODE) \"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHRD.CONATCT_NO \"CELL_NO\",GHRD.EMAIL_ID \"EMAIL\" FROM IHP_GENE_HEALTH_RESULT_2 GHRD WHERE ");
			query.append("GHRD.REPORT_VERSION ='" + version_type + "' AND GHRD.BARCODE='" + barcodeno + "'");
			sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
					.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
					.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
					.addScalar("GENDER", Hibernate.STRING).addScalar("CELL_NO", Hibernate.STRING)
					.addScalar("EMAIL", Hibernate.STRING)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		} else if (version_type.equalsIgnoreCase("v2.2") || version_type.equalsIgnoreCase("v2.3")
				|| version_type.equalsIgnoreCase("v2.4")) {
			query.append(
					"SELECT distinct(GHRD.BARCODE)\"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHRD.CONATCT_NO \"CELL_NO\",GHRD.EMAIL_ID \"EMAIL\" FROM IHP_GENE_NUTRI_RESULT_2 GHRD WHERE ");
			query.append("GHRD.REPORT_VERSION ='" + version_type + "' AND GHRD.BARCODE='" + barcodeno + "'");
			sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
					.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
					.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
					.addScalar("GENDER", Hibernate.STRING).addScalar("CELL_NO", Hibernate.STRING)
					.addScalar("EMAIL", Hibernate.STRING)

					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		} else {
			query.append(
					"SELECT distinct(GHRD.BARCODE)\"BARCODE\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHRD.REPORT_STATUS_M \"REPORT_STATUS\",GHRD.CONATCT_NO \"CELL_NO\",GHRD.EMAIL_ID \"EMAIL\" FROM IHP_GENE_HEALTH_PANEL_RESULT GHRD WHERE ");
			query.append("GHRD.REPORT_VERSION ='" + version_type + "' AND GHRD.BARCODE='" + barcodeno + "'");
			sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
					.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
					.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
					.addScalar("GENDER", Hibernate.STRING).addScalar("CELL_NO", Hibernate.STRING)
					.addScalar("EMAIL", Hibernate.STRING)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		}

		sql.setFetchSize(50);

		@SuppressWarnings("unchecked")
		List<GeneReportDataPojo> AllGeneticsData = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return AllGeneticsData;
	}

	@Override
	public String updateEmailId(String barcodeno, String version_type, String email_id) {
		Session session = sessionFactory.openSession();
		String hql = "";
		if (version_type.equalsIgnoreCase("v2.3") || version_type.equalsIgnoreCase("v2.2")
				|| version_type.equalsIgnoreCase("v2.4")) {
			hql = "UPDATE IHP_GENE_NUTRI_RESULT_2 SET EMAIL_ID='" + email_id + "' WHERE BARCODE ='" + barcodeno
					+ "' AND REPORT_VERSION ='" + version_type + "'";
		} else if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.1")) {
			hql = "UPDATE IHP_GENE_HEALTH_RESULT_2 SET EMAIL_ID='" + email_id + "' WHERE BARCODE ='" + barcodeno
					+ "' AND REPORT_VERSION ='" + version_type + "'";
		} else {
			hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT SET EMAIL_ID='" + email_id + "' WHERE BARCODE ='" + barcodeno
					+ "' AND REPORT_VERSION ='" + version_type + "'";
		}
		Query query = session.createSQLQuery(hql);
		int result = query.executeUpdate();

		String status = "Not Updated";
		if (result > 0) {
			status = "updated";
		}
		session.close();

		return status;
	}

	@Override
	public List<MedReportDataPojo> getListOfMedReportData(String language, String barcodeno) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql = null;
		query.append(
				"SELECT DISTINCT(MAD.BARCODE_ID)\"BARCODE\",MAD.BENEFICIARY_NAME \"NAME\",MAD.BENEFICIARY_ID\"BENEFICARY_ID\",MAD.EHR_ID\"EHR_ID\",MAD.CONTACT_NO\"CONTACT_NO\",MAD.EMAIL_ID \"EMAIL_ID\",IMR.REPORT_LOC \"REPORT_LOC\"  FROM MEDNAWISE_ALL_DATA MAD"
						+ " LEFT OUTER JOIN IHP_MEDNAWISE_REPORT IMR ON (MAD.BARCODE_ID=IMR.BARCODE) WHERE MAD.BARCODE_ID='"
						+ barcodeno + "' AND IMR.REPORT_LOC IS NOT NULL");
		sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
				.addScalar("NAME", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
				.addScalar("EHR_ID", Hibernate.STRING).addScalar("CONTACT_NO", Hibernate.STRING)
				.addScalar("EMAIL_ID", Hibernate.STRING).addScalar("REPORT_LOC", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(MedReportDataPojo.class));

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<MedReportDataPojo> AllGeneticsData = (List<MedReportDataPojo>) sql.list();
		session.close();
		return AllGeneticsData;
	}

	@Override
	public String updateComments(String comments, String barcodeno) {
		String username = null;
		String result = null;
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		username = user.getUsername();

		String hql = "";
		Session session = sessionFactory.openSession();
		hql = "UPDATE IHP_MEDNAWISE_REPORT SET COMMENTS ='" + comments
				+ "', REPORT_ACCEPT_REJECT = 'Reject', UPDATED_BY ='" + username + "',"
				+ "DATE_OF_ACCEPT_REJECT=systimestamp WHERE BARCODE ='" + barcodeno + "'";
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
	public String getListOfMednawiseRevisedReportsData() {

		String revisedBarcode = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql = null;
		query.append(
				"SELECT distinct(BARCODE) FROM IHP_MEDNAWISE_REPORT WHERE REPORT_ACCEPT_REJECT='Reject' and REPORT_ACCEPT_REJECT is not null");
		sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(MedReportDataPojo.class));
		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<MedReportDataPojo> AllGeneticsData = (List<MedReportDataPojo>) sql.list();
		for (MedReportDataPojo revisedBarcodeNo : AllGeneticsData) {
			revisedBarcode = revisedBarcode + " , " + revisedBarcodeNo.getBARCODE();
		}
		session.close();
		return revisedBarcode;
	}

	@Override
	public String updateMedReportStatus(String barcodeno, String comment) {
		String username = null;
		String result = null;
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		username = user.getUsername();

		String hql = "";
		Session session = sessionFactory.openSession();
		hql = "UPDATE IHP_MEDNAWISE_REPORT SET REPORT_ACCEPT_REJECT = '" + comment + "', UPDATED_BY ='" + username
				+ "'," + "DATE_OF_ACCEPT_REJECT=systimestamp WHERE BARCODE ='" + barcodeno + "'";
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
	public void updateEmailSentReportStatus(String barcodeno) {

		Session session = sessionFactory.openSession();
		String hql = "UPDATE IHP_MEDNAWISE_REPORT SET EMAIL_STATUS ='SENT' WHERE BARCODE ='" + barcodeno + "'";
		Query query = session.createSQLQuery(hql);
		int updateresult = query.executeUpdate();
		session.close();

	}

	@Override
	public void updateSmsSentReportStatus(String barcodeno) {

		Session session = sessionFactory.openSession();
		String hql = "UPDATE IHP_MEDNAWISE_REPORT SET SMS_STATUS ='SENT' WHERE BARCODE ='" + barcodeno + "'";
		Query query = session.createSQLQuery(hql);
		int updateresult = query.executeUpdate();
		session.close();

	}

	@Override
	public List<MEDNAwiseSmsEmailData> getAllMedReportSmsEmailData(String startdate, String enddate) {

		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);

		query.append(
				"SELECT DISTINCT(GHRD.BARCODE_ID) \"BARCODE\",GHRD.BENEFICIARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.BENEFICIARY_NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.SEX \"GENDER\",GHRD.REPORT_STATUS \"REPORT_STATUS\",GHRD.CONTACT_NO \"CELL_NO\",GHRD.EMAIL_ID \"EMAIL\",GHRD.SMS_STATUS \"SMS_STATUS\",GHRD.EMAIL_STATUS \"EMAIL_STATUS\" FROM MEDNAWISE_ALL_DATA GHRD INNER JOIN IHP_MEDNAWISE_REPORT IGFM ON GHRD.BARCODE_ID=IGFM.BARCODE WHERE ");
		query.append("  GHRD.DATE_OF_DATA_INSERT BETWEEN to_date('" + startdate // GHRD.REPORT_STATUS ='Approved' AND
				+ " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
				+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");

		Query sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
				.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
				.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
				.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
				.addScalar("REPORT_STATUS", Hibernate.STRING).addScalar("CELL_NO", Hibernate.STRING)
				.addScalar("EMAIL", Hibernate.STRING).addScalar("SMS_STATUS", Hibernate.STRING)
				.addScalar("EMAIL_STATUS", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(MEDNAwiseSmsEmailData.class));

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<MEDNAwiseSmsEmailData> AllGeneticsData = (List<MEDNAwiseSmsEmailData>) sql.list();
		session.close();
		return AllGeneticsData;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<GeneReportDataPojo> getAllBarcodeDataForBulkReportOfGSI(String version_type, String lang) {
		DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		Date date = new Date();
		String todaysdate = dateFormat.format(date);
		List<GeneReportDataPojo> familydata = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.4")) {
			query.append(
					"select DISTINCT BARCODE as BARCODE,LANGUAGE as STATUS,NAME as NAME,REPORT_VERSION as REPORT_VERSION from IHP_GENE_HEALTH_RESULT_2_GSI where DATE_OF_DATA_INSERT BETWEEN to_date('12-09-2025 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('30-11-2025 23:59:59', 'dd-mm-yyyy HH24:MI:SS') AND BULK_PERM='Okay' AND REPORT_STATUS is null AND REPORT_VERSION ='"
							+ version_type + "'");
		} else {
			query.append(
					"select DISTINCT BARCODE as BARCODE,LANGUAGE as STATUS,NAME as NAME,REPORT_VERSION as REPORT_VERSION from IHP_GENE_NUTRI_RESULT_2_GSI where DATE_OF_DATA_INSERT BETWEEN to_date('01-09-2021 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('30-11-2025 23:59:59', 'dd-mm-yyyy HH24:MI:SS') AND BULK_PERM='Okay' AND REPORT_STATUS is null  AND  REPORT_VERSION ='"
							+ version_type + "'");
		}
		System.out.println(query);
		Query sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
				.addScalar("STATUS", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
				.addScalar("REPORT_VERSION", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		familydata = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return familydata;
	}

	@Override
	public List<GeneReportDataPojo> getListOfGeneReportDataForGSI(String barcodeno, String language,
			String version_type) {

		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql = null;
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.1")
				|| version_type.equalsIgnoreCase("v2.2") || version_type.equalsIgnoreCase("v2.3")
				|| version_type.equalsIgnoreCase("v2.4")) {
			if (!(version_type.equalsIgnoreCase("v2.3") || version_type.equalsIgnoreCase("v2.2"))) {
				if (language.equalsIgnoreCase("Marathi")) {
					query.append("SELECT "
							+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.DISEASES_M\"PHENOTYPE\",GHRD.RISK_SCORE \"YOUR_RISK\","
							+ "GHSD.INTRODUCTION_M \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.GENE_VS_ENVIROMENT \"GENE_VS_ENVIROMENT\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES_M\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHSD.INTRINSIC_FACTORS_M\"INTRINSIC_FACTORS\",GHSD.LIFESTYLE_FACTORS_M\"LIFESTYLE_FACTORS\",GHSD.ASSOCIATED_MEDICAL_CONDITION_M\"ASSOCIATED_MEDICAL_CONDITIONS\",GHSD.GENETICS_M\"GENETICS\",GHSD.SIGNS_AND_SYMPTOMS_M\"SIGNS_AND_SYMPTOMS\",GHSD.RECOMMENDED_TESTS_M\"RECOMMENDED_TESTS\",GHRD.MAR_REPORT_LOC\"MAR_REPORT_LOC\",CASE WHEN GHRD.RISK_CATEGORY = 'High' THEN GHSD.DO_ACTION_M WHEN GHRD.RISK_CATEGORY = 'Typical'  THEN GHSD.RECOMMENDATION_FOR_RS_1_M WHEN GHRD.RISK_CATEGORY = 'Low' THEN GHSD.RECOMMENDATION_FOR_RS_LT_1_M END AS \"DO_ACTION\",CASE WHEN GHRD.RISK_CATEGORY ='High' THEN GHSD.DO_NOT_ACTION_M END AS  \"DO_NOT_ACTION\",GHRD.UPDATED_BY \"UPDATED_BY\""
							+ "FROM IHP_GENE_HEALTH_RESULT_2 GHRD "
							+ "LEFT OUTER JOIN IHP_GENE_HEALTH_MASTER_2 GHSD ON (GHRD.DISEASES = GHSD.DISEASES) WHERE");
					query.append(
							" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
					sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
							.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
							.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
							.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
							.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
							.addScalar("YOUR_RISK", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
							.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
							.addScalar("GENE_VS_ENVIROMENT", Hibernate.STRING).addScalar("SUMMARY", Hibernate.STRING)
							.addScalar("TYPE", Hibernate.STRING).addScalar("DO_ACTION", Hibernate.STRING)
							.addScalar("DO_NOT_ACTION", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
							.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("RISK_CATEGORY", Hibernate.STRING)
							.addScalar("INTRINSIC_FACTORS", Hibernate.STRING)
							.addScalar("LIFESTYLE_FACTORS", Hibernate.STRING)
							.addScalar("ASSOCIATED_MEDICAL_CONDITIONS", Hibernate.STRING)
							.addScalar("GENETICS", Hibernate.STRING).addScalar("SIGNS_AND_SYMPTOMS", Hibernate.STRING)
							.addScalar("RECOMMENDED_TESTS", Hibernate.STRING)
							.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("REPORT_VERSION", Hibernate.STRING)
							.addScalar("UPDATED_BY", Hibernate.STRING)
							.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
				} else if (language.equalsIgnoreCase("Hindi")) {
					query.append("SELECT "
							+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.DISEASES_H\"PHENOTYPE\",GHRD.RISK_SCORE \"YOUR_RISK\","
							+ "GHSD.INTRODUCTION_H \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.GENE_VS_ENVIROMENT \"GENE_VS_ENVIROMENT\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES_H\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHSD.INTRINSIC_FACTORS_H\"INTRINSIC_FACTORS\",GHSD.LIFESTYLE_FACTORS_H\"LIFESTYLE_FACTORS\",GHSD.ASSOCIATED_MEDICAL_CONDITION_H\"ASSOCIATED_MEDICAL_CONDITIONS\",GHSD.GENETICS_H\"GENETICS\",GHSD.SIGNS_AND_SYMPTOMS_H\"SIGNS_AND_SYMPTOMS\",GHSD.RECOMMENDED_TESTS_H\"RECOMMENDED_TESTS\",GHRD.HIN_REPORT_LOC\"MAR_REPORT_LOC\",CASE WHEN GHRD.RISK_CATEGORY = 'High' THEN GHSD.DO_ACTION_H WHEN GHRD.RISK_CATEGORY = 'Typical'  THEN GHSD.RECOMMENDATION_FOR_RS_1_H WHEN GHRD.RISK_CATEGORY = 'Low' THEN GHSD.RECOMMENDATION_FOR_RS_LT_1_H END AS \"DO_ACTION\",CASE WHEN GHRD.RISK_CATEGORY ='High' THEN GHSD.DO_NOT_ACTION_H END AS  \"DO_NOT_ACTION\",GHRD.UPDATED_BY \"UPDATED_BY\""
							+ "FROM IHP_GENE_HEALTH_RESULT_2 GHRD "
							+ "LEFT OUTER JOIN IHP_GENE_HEALTH_MASTER_2 GHSD ON (GHRD.DISEASES = GHSD.DISEASES) WHERE");
					query.append(
							" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
					sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
							.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
							.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
							.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
							.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
							.addScalar("YOUR_RISK", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
							.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
							.addScalar("GENE_VS_ENVIROMENT", Hibernate.STRING).addScalar("SUMMARY", Hibernate.STRING)
							.addScalar("TYPE", Hibernate.STRING).addScalar("DO_ACTION", Hibernate.STRING)
							.addScalar("DO_NOT_ACTION", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
							.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("RISK_CATEGORY", Hibernate.STRING)
							.addScalar("INTRINSIC_FACTORS", Hibernate.STRING)
							.addScalar("LIFESTYLE_FACTORS", Hibernate.STRING)
							.addScalar("ASSOCIATED_MEDICAL_CONDITIONS", Hibernate.STRING)
							.addScalar("GENETICS", Hibernate.STRING).addScalar("SIGNS_AND_SYMPTOMS", Hibernate.STRING)
							.addScalar("RECOMMENDED_TESTS", Hibernate.STRING)
							.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("REPORT_VERSION", Hibernate.STRING)
							.addScalar("UPDATED_BY", Hibernate.STRING)
							.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
				} else {
					query.append("SELECT "
							+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.DISEASES\"PHENOTYPE\",GHRD.RISK_SCORE \"YOUR_RISK\","
							+ "GHSD.INTRODUCTION \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.GENE_VS_ENVIROMENT \"GENE_VS_ENVIROMENT\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHSD.INTRINSIC_FACTORS\"INTRINSIC_FACTORS\",GHSD.LIFESTYLE_FACTORS\"LIFESTYLE_FACTORS\",GHSD.ASSOCIATED_MEDICAL_CONDITIONS\"ASSOCIATED_MEDICAL_CONDITIONS\",GHSD.GENETICS\"GENETICS\",GHSD.SIGNS_AND_SYMPTOMS\"SIGNS_AND_SYMPTOMS\",GHSD.RECOMMENDED_TESTS\"RECOMMENDED_TESTS\",GHRD.ENG_REPORT_LOC\"ENG_REPORT_LOC\",CASE WHEN GHRD.RISK_CATEGORY = 'High' THEN GHSD.DO_ACTION WHEN GHRD.RISK_CATEGORY = 'Typical'  THEN GHSD.RECOMMENDATION_FOR_RS_1 WHEN GHRD.RISK_CATEGORY = 'Low' THEN GHSD.RECOMMENDATION_FOR_RS_LT_1 ELSE to_clob('NA') END AS \"DO_ACTION\",CASE WHEN GHRD.RISK_CATEGORY ='High' THEN GHSD.DO_NOT_ACTION   ELSE to_clob('NA') END AS  \"DO_NOT_ACTION\",GHRD.UPDATED_BY \"UPDATED_BY\""
							+ "FROM IHP_GENE_HEALTH_RESULT_2_GSI GHRD "
							+ "LEFT OUTER JOIN IHP_GENE_HEALTH_MASTER_2 GHSD ON (GHRD.DISEASES = GHSD.DISEASES) WHERE");
					query.append(
							" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
					sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
							.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
							.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
							.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
							.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
							.addScalar("YOUR_RISK", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
							.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
							.addScalar("GENE_VS_ENVIROMENT", Hibernate.STRING).addScalar("SUMMARY", Hibernate.STRING)
							.addScalar("TYPE", Hibernate.STRING).addScalar("DO_ACTION", Hibernate.STRING)
							.addScalar("DO_NOT_ACTION", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
							.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("RISK_CATEGORY", Hibernate.STRING)
							.addScalar("INTRINSIC_FACTORS", Hibernate.STRING)
							.addScalar("LIFESTYLE_FACTORS", Hibernate.STRING)
							.addScalar("ASSOCIATED_MEDICAL_CONDITIONS", Hibernate.STRING)
							.addScalar("GENETICS", Hibernate.STRING).addScalar("SIGNS_AND_SYMPTOMS", Hibernate.STRING)
							.addScalar("RECOMMENDED_TESTS", Hibernate.STRING)
							.addScalar("ENG_REPORT_LOC", Hibernate.STRING).addScalar("REPORT_VERSION", Hibernate.STRING)
							.addScalar("UPDATED_BY", Hibernate.STRING)
							.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
				}
			} else {

				query.append("SELECT "
						+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.TRAITS\"PHENOTYPE\","
						+ "GHSD.INTRODUCTION \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHRD.ENG_REPORT_LOC\"ENG_REPORT_LOC\",GHRD.MAR_REPORT_LOC\"MAR_REPORT_LOC\",GHRD.HIN_REPORT_LOC\"HIN_REPORT_LOC\","
						+ "GHRD.UPDATED_BY \"UPDATED_BY\"" + "FROM IHP_GENE_NUTRI_RESULT_2_GSI GHRD "
						+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GHSD ON (GHRD.TRAITS = GHSD.TRAITS) WHERE");
				query.append(" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
						.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
						.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
						.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
						.addScalar("DESCRIPTION", Hibernate.STRING).addScalar("GENE_TESTED", Hibernate.STRING)
						.addScalar("PRIORITY", Hibernate.INTEGER).addScalar("SUMMARY", Hibernate.STRING)
						.addScalar("TYPE", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
						.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("REPORT_VERSION", Hibernate.STRING)
						.addScalar("RISK_CATEGORY", Hibernate.STRING).addScalar("ENG_REPORT_LOC", Hibernate.STRING)
						.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("HIN_REPORT_LOC", Hibernate.STRING)
						.addScalar("UPDATED_BY", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
			}
		}
		sql.setFetchSize(50);

		@SuppressWarnings("unchecked")
		List<GeneReportDataPojo> AllGeneticsData = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return AllGeneticsData;

	}

	@Override
	public List<GeneReportDataPojo> getListOfGenNutriReportDataForGSI(String barcodeno, String language,
			String version_type) {

		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql;
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.1")
				|| version_type.equalsIgnoreCase("v2.2") || version_type.equalsIgnoreCase("v2.3")
				|| version_type.equalsIgnoreCase("v2.4")) {
			if (version_type.equalsIgnoreCase("v2.1")) {
				query.append("SELECT "
						+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAITS \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",GNRD.POSSIBLE_OUTCOME \"POSSIBLE_OUTCOME\","
						+ "GNSD.INTRODUCTION \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",GNSD.CATEGORIES\"CATEGORIES\",GNSD.SUB_PRI_28PARAM\"SUB_PRI\",GNRD.REPORT_VERSION\"REPORT_VERSION\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK END \"RECOMMENDATION_HIGH_RISK\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.MEANING_OF_HIGH WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.MEANING_OF_MEDIUM WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.MEANING_OF_LOW WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.MEANING_OF_TYPICAL END \"MEANING_OF_HIGH\""
						+ "FROM IHP_GENE_NUTRI_RESULT_2 GNRD "
						+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GNSD ON (GNRD.TRAITS = GNSD.TRAITS) WHERE ");
				query.append("GNRD.BARCODE = '" + barcodeno + "' AND GNRD.REPORT_VERSION = '" + version_type + "'");
			} else {
				if (language.equalsIgnoreCase("Marathi")) {
					query.append("SELECT "
							+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAITS_M \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",IGPO.POSSIBLE_OUTCOME_M \"POSSIBLE_OUTCOME\","
							+ "GNSD.INTRODUCTION_M \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",GNSD.CATEGORIES_M\"CATEGORIES\",GNSD.SUB_PRI\"SUB_PRI\",GNRD.REPORT_VERSION\"REPORT_VERSION\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK_M WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK_M WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK_M WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK_M END \"RECOMMENDATION_HIGH_RISK\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.MEANING_OF_HIGH_M WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.MEANING_OF_MEDIUM_M WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.MEANING_OF_LOW_M WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.MEANING_OF_TYPICAL_M END \"MEANING_OF_HIGH\""
							+ "FROM IHP_GENE_NUTRI_RESULT_2 GNRD "
							+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GNSD ON (GNRD.TRAITS = GNSD.TRAITS)LEFT OUTER JOIN IHP_GENE_POSSIBLE_OUTCOME_2 IGPO ON (GNRD.POSSIBLE_OUTCOME = IGPO.POSSIBLE_OUTCOME) WHERE ");

				} else if (language.equalsIgnoreCase("Hindi")) {
					query.append("SELECT "
							+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAITS_H \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",IGPO.POSSIBLE_OUTCOME_H \"POSSIBLE_OUTCOME\","
							+ "GNSD.INTRODUCTION_H \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",GNSD.CATEGORIES_H\"CATEGORIES\",GNSD.SUB_PRI\"SUB_PRI\",GNRD.REPORT_VERSION\"REPORT_VERSION\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK_H WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK_H WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK_H WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK_H END \"RECOMMENDATION_HIGH_RISK\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.MEANING_OF_HIGH_H WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.MEANING_OF_MEDIUM_H WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.MEANING_OF_LOW_H WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.MEANING_OF_TYPICAL_H END \"MEANING_OF_HIGH\""
							+ "FROM IHP_GENE_NUTRI_RESULT_2 GNRD "
							+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GNSD ON (GNRD.TRAITS = GNSD.TRAITS)LEFT OUTER JOIN IHP_GENE_POSSIBLE_OUTCOME_2 IGPO ON (GNRD.POSSIBLE_OUTCOME = IGPO.POSSIBLE_OUTCOME) WHERE ");

				} else {
					query.append("SELECT "
							+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAITS \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",GNRD.POSSIBLE_OUTCOME \"POSSIBLE_OUTCOME\","
							+ "GNSD.INTRODUCTION \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",GNSD.CATEGORIES\"CATEGORIES\",GNSD.SUB_PRI\"SUB_PRI\",GNRD.REPORT_VERSION\"REPORT_VERSION\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK END \"RECOMMENDATION_HIGH_RISK\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.MEANING_OF_HIGH WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.MEANING_OF_MEDIUM WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.MEANING_OF_LOW WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.MEANING_OF_TYPICAL END \"MEANING_OF_HIGH\""
							+ "FROM IHP_GENE_NUTRI_RESULT_2_GSI GNRD "
							+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GNSD ON (GNRD.TRAITS = GNSD.TRAITS) WHERE ");

				}
				query.append("GNRD.BARCODE = '" + barcodeno + "' AND GNRD.REPORT_VERSION = '" + version_type + "'");
			}

			sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
					.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
					.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
					.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
					.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("RISK_CATEGORY", Hibernate.STRING)
					.addScalar("POSSIBLE_OUTCOME", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
					.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("TYPE", Hibernate.STRING)
					.addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
					.addScalar("MEANING_OF_HIGH", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
					.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("REPORT_VERSION", Hibernate.STRING)

					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		} else {
			if (language.equalsIgnoreCase("Marathi")) {
				query.append("SELECT "
						+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAIT \"PHENOTYPE\",GNSD.TRAIT_M \"DISEASE_M\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",IGPO.POSSIBLE_OUTCOME_M\"POSSIBLE_OUTCOME\","
						+ "GNSD.DESCRIPTION_M \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY_M\"SUMMARY\",GNSD.TYPE\"TYPE\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK_M WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK_M WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK_M WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK_M END \"RECOMMENDATION_HIGH_RISK\""
						+ "FROM IHP_GENE_NUTRI_PANEL_RESULT GNRD "
						+ "RIGHT OUTER JOIN IHP_GENE_NUTRI_PANEL_MASTER GNSD ON (GNRD.TRAIT = GNSD.TRAIT) LEFT OUTER JOIN IHP_GENE_POSSIBLE_OUTCOME_DATA IGPO ON (GNRD.POSSIBLE_OUTCOME = IGPO.POSSIBLE_OUTCOME)  WHERE ");
				query.append("GNRD.BARCODE = '" + barcodeno + "' ");
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
						.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
						.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
						.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("DISEASE_M", Hibernate.STRING)
						.addScalar("RISK_CATEGORY", Hibernate.STRING).addScalar("POSSIBLE_OUTCOME", Hibernate.STRING)
						.addScalar("DESCRIPTION", Hibernate.STRING).addScalar("GENE_TESTED", Hibernate.STRING)
						.addScalar("PRIORITY", Hibernate.INTEGER).addScalar("SUMMARY", Hibernate.STRING)
						.addScalar("TYPE", Hibernate.STRING).addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));

			} else if (language.equalsIgnoreCase("Hindi")) {
				query.append("SELECT "
						+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAIT \"PHENOTYPE\",GNSD.TRAIT_H \"DISEASE_M\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",IGPO.POSSIBLE_OUTCOME_H\"POSSIBLE_OUTCOME\","
						+ "GNSD.DESCRIPTION_H \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY_H\"SUMMARY\",GNSD.TYPE\"TYPE\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK_H WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK_H WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK_H WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK_H END \"RECOMMENDATION_HIGH_RISK\""
						+ "FROM IHP_GENE_NUTRI_PANEL_RESULT GNRD "
						+ "RIGHT OUTER JOIN IHP_GENE_NUTRI_PANEL_MASTER GNSD ON (GNRD.TRAIT = GNSD.TRAIT) LEFT OUTER JOIN IHP_GENE_POSSIBLE_OUTCOME_DATA IGPO ON (GNRD.POSSIBLE_OUTCOME = IGPO.POSSIBLE_OUTCOME)  WHERE ");
				query.append("GNRD.BARCODE = '" + barcodeno + "' ");
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
						.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
						.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
						.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("DISEASE_M", Hibernate.STRING)
						.addScalar("RISK_CATEGORY", Hibernate.STRING).addScalar("POSSIBLE_OUTCOME", Hibernate.STRING)
						.addScalar("DESCRIPTION", Hibernate.STRING).addScalar("GENE_TESTED", Hibernate.STRING)
						.addScalar("PRIORITY", Hibernate.INTEGER).addScalar("SUMMARY", Hibernate.STRING)
						.addScalar("TYPE", Hibernate.STRING).addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));

			} else {

				query.append("SELECT "
						+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAIT \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",GNRD.POSSIBLE_OUTCOME \"POSSIBLE_OUTCOME\","
						+ "GNSD.DESCRIPTION \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK END \"RECOMMENDATION_HIGH_RISK\""
						+ "FROM IHP_GENE_NUTRI_PANEL_RESULT GNRD "
						+ "RIGHT OUTER JOIN IHP_GENE_NUTRI_PANEL_MASTER GNSD ON (GNRD.TRAIT = GNSD.TRAIT) WHERE ");
				query.append("GNRD.BARCODE = '" + barcodeno + "'");
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
						.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
						.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
						.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("RISK_CATEGORY", Hibernate.STRING)
						.addScalar("POSSIBLE_OUTCOME", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
						.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
						.addScalar("SUMMARY", Hibernate.STRING).addScalar("TYPE", Hibernate.STRING)
						.addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
			}
		}
		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<GeneReportDataPojo> AllGeneticsData = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return AllGeneticsData;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<GeneReportDataPojo> getListOfFoodSourcesDataForGlobal(String language, String version_type) {
		if (version_type.equalsIgnoreCase("v2.1")) {
			version_type = "v2";
		}
		List<GeneReportDataPojo> foodydata = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql;
		if (language.equals("Marathi")) {
			query.append(
					"select  SOURCENAME_M as NAME,QUANTITY_M as SUMMARY,CATEGORY_M as CATEGORIES,SUBPRIORITY as SUB_PRI,PRIORITY as PRIORITY,SRC_CAT_M AS REPORT_STATUS from IHP_GENE_FOOD_SOURCES_GLOBE where REPORT_VERSION='"
							+ version_type + "'  ORDER BY PRIORITY,SUB_PRI ASC");
			sql = session.createSQLQuery(query.toString()).addScalar("NAME", Hibernate.STRING)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
					.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("PRIORITY", Hibernate.INTEGER)
					.addScalar("REPORT_STATUS", Hibernate.STRING)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		} else if (language.equals("Hindi")) {
			query.append(
					"select  SOURCENAME_H as NAME,QUANTITY_H as SUMMARY,CATEGORY_H as CATEGORIES,SUBPRIORITY as SUB_PRI,PRIORITY as PRIORITY,SRC_CAT_M AS REPORT_STATUS from IHP_GENE_FOOD_SOURCES_GLOBE where REPORT_VERSION='"
							+ version_type + "'  ORDER BY PRIORITY,SUB_PRI ASC");
			sql = session.createSQLQuery(query.toString()).addScalar("NAME", Hibernate.STRING)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
					.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("PRIORITY", Hibernate.INTEGER)
					.addScalar("REPORT_STATUS", Hibernate.STRING)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		} else {
			query.append(
					"select  SOURCENAME as NAME,QUANTITY as SUMMARY,CATEGORY as CATEGORIES,SUBPRIORITY as SUB_PRI,PRIORITY as PRIORITY,SRC_CAT AS REPORT_STATUS from IHP_GENE_FOOD_SOURCES_GLOBE where REPORT_VERSION='"
							+ version_type + "'  ORDER BY PRIORITY,SUB_PRI ASC");
			sql = session.createSQLQuery(query.toString()).addScalar("NAME", Hibernate.STRING)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
					.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("PRIORITY", Hibernate.INTEGER)
					.addScalar("REPORT_STATUS", Hibernate.STRING)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		}
		foodydata = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return foodydata;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<GeneReportDataPojo> getListOfFoodSourcesDataForGlobalForHealthAndHabit(String language, String version_type) {
		version_type = "v2";
		List<GeneReportDataPojo> foodydata = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql;
		
			query.append(
					"select  SOURCENAME as NAME,QUANTITY as SUMMARY,CATEGORY as CATEGORIES,SUBPRIORITY as SUB_PRI,PRIORITY as PRIORITY,SRC_CAT AS REPORT_STATUS from IHP_GENE_FOOD_SRC_HLTH_HABIT where REPORT_VERSION='"
							+ version_type + "'  ORDER BY PRIORITY,SUB_PRI ASC");
			sql = session.createSQLQuery(query.toString()).addScalar("NAME", Hibernate.STRING)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
					.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("PRIORITY", Hibernate.INTEGER)
					.addScalar("REPORT_STATUS", Hibernate.STRING)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
	
		foodydata = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return foodydata;
	}

	@Override
	public List<GeneReportDataPojo> getListOfListOfGlossaryForGlobal(String language, String version_type) {
		if (version_type.equalsIgnoreCase("v2.1")) {
			version_type = "v2";
		}
		List<GeneReportDataPojo> glossarydata = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql;
		if (language.equals("Marathi")) {
			query.append(
					"select  TERM_M as NAME,TERM_DESC_M as SUMMARY,PRIORITY as PRIORITY  from IHP_GENE_GLOSSARY  where REPORT_VERSION='"
							+ version_type + "'  ORDER BY PRIORITY");
			sql = session.createSQLQuery(query.toString()).addScalar("NAME", Hibernate.STRING)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		} else if (language.equals("Hindi")) {
			query.append(
					"select  TERM_H as NAME,TERM_DESC_H as SUMMARY,PRIORITY as PRIORITY  from IHP_GENE_GLOSSARY  where REPORT_VERSION='"
							+ version_type + "'  ORDER BY PRIORITY");
			sql = session.createSQLQuery(query.toString()).addScalar("NAME", Hibernate.STRING)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		} else {
			query.append(
					"select  TERM as NAME,TERM_DESC as SUMMARY,PRIORITY as PRIORITY  from IHP_GENE_GLOSSARY where REPORT_VERSION='"
							+ version_type + "' ORDER BY PRIORITY");
			sql = session.createSQLQuery(query.toString()).addScalar("NAME", Hibernate.STRING)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		}
		glossarydata = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return glossarydata;
	}

	@Override
	public List<GeneReportDataPojo> getListOfHindiRefForGlobal(String language, String version_type) {
		if (version_type.equalsIgnoreCase("v2.1")) {
			version_type = "v2";
		}
		List<GeneReportDataPojo> hindirefdata = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql;
		if (language.equals("Marathi")) {
			query.append(
					"select TERM_IN_REPORT_M as NAME,COMMON_NAME_M as SUMMARY,PRIORITY as PRIORITY  from IHP_GENE_HINDI_REF where REPORT_VERSION='"
							+ version_type + "'  ORDER BY PRIORITY ");
			sql = session.createSQLQuery(query.toString()).addScalar("NAME", Hibernate.STRING)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		} else if (language.equals("Hindi")) {
			query.append(
					"select TERM_IN_REPORT_H as NAME,COMMON_NAME_H as SUMMARY,PRIORITY as PRIORITY  from IHP_GENE_HINDI_REF where REPORT_VERSION='"
							+ version_type + "'  ORDER BY PRIORITY ");
			sql = session.createSQLQuery(query.toString()).addScalar("NAME", Hibernate.STRING)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		} else {
			query.append(
					"select TERM_IN_REPORT as NAME,COMMON_NAME as SUMMARY,PRIORITY as PRIORITY  from IHP_GENE_HINDI_REF where REPORT_VERSION='"
							+ version_type + "' ORDER BY PRIORITY ");
			sql = session.createSQLQuery(query.toString()).addScalar("NAME", Hibernate.STRING)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		}
		hindirefdata = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return hindirefdata;
	}

	@Override
	public boolean updatreportstatusfollowupmasterForGSI(String barcodeno, String status, String comment,
			String language, String version_type) {
		Session session = sessionFactory.openSession();
		String username = null;
		if (status.equalsIgnoreCase("Approvedbulk")) {
			username = "admin";
			status = "Approved";
		} else {
			CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			username = user.getUsername();
		}
		GeneFollowupMasterObject followupObject = new GeneFollowupMasterObject();

		followupObject.setBARCODE(barcodeno.toString());
		followupObject.setSTATUS(status);
		followupObject.setREASON_FOR_STATUS(comment);
		followupObject.setUPDATED_BY(username);
		followupObject.setDATE_OF_STATUS_UPDATE(new Date());
		followupObject.setLANGUAGE(language);
		followupObject.setREPORT_VERSION(version_type);
		session.save(followupObject);

		try {
			session.flush();
		} catch (ConstraintViolationException e) {
			return false;
		} finally {
			session.close();
		}

		logger.info("Data inserted");
		return true;

	}

	@Override
	public void UpdateFileSendStatusForGSI(String barcodeno, String language, String version_type) {
		String hql = "";
		Session session = sessionFactory.openSession();
		if (version_type.equalsIgnoreCase("v1")) {

			if (language.equals("Marathi")) {
				hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set FILE_SEND_STATUS='Send', DATE_OF_FILE_SEND_STATUS_M=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'";
			} else if (language.equals("English")) {
				hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set FILE_SEND_STATUS='Send', DATE_OF_FILE_SEND_STATUS=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'";
			} else if (language.equals("Hindi")) {
				hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set FILE_SEND_STATUS_H='Send', DATE_OF_FILE_SEND_STATUS_H=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'";
			} else {
				hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set FILE_SEND_STATUS='Send', DATE_OF_FILE_SEND_STATUS=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'";
			}

		} else if (version_type.equalsIgnoreCase("v2.2") || version_type.equalsIgnoreCase("v2.3")) {
			if (language.equals("Marathi")) {
				hql = "UPDATE IHP_GENE_NUTRI_RESULT_2 set FILE_SEND_STATUS_M='Send', DATE_OF_FILE_SEND_STATUS_M=systimestamp WHERE BARCODE ='"
						+ barcodeno + "' AND REPORT_VERSION='" + version_type + "'";

			} else {
				hql = "UPDATE IHP_GENE_NUTRI_RESULT_2 set FILE_SEND_STATUS='Send', DATE_OF_FILE_SEND_STATUS=systimestamp WHERE BARCODE ='"
						+ barcodeno + "' AND REPORT_VERSION='" + version_type + "'";
			}
		} else {
			if (language.equals("Marathi")) {
				hql = "UPDATE IHP_GENE_HEALTH_RESULT_2 set FILE_SEND_STATUS_M='Send', DATE_OF_FILE_SEND_STATUS_M=systimestamp WHERE BARCODE ='"
						+ barcodeno + "' AND REPORT_VERSION='" + version_type + "'";
			} else if (language.equals("English")) {
				hql = "UPDATE IHP_GENE_HEALTH_RESULT_2_GSI set FILE_SEND_STATUS='Send', DATE_OF_FILE_SEND_STATUS=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'AND REPORT_VERSION='" + version_type + "'";
			} else {
				hql = "UPDATE IHP_GENE_HEALTH_RESULT_2 set FILE_SEND_STATUS_H='Send', DATE_OF_FILE_SEND_STATUS_H=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'AND REPORT_VERSION='" + version_type + "'";

			}
		}

		Query query = session.createSQLQuery(hql);
		int result = query.executeUpdate();
		session.close();

	}

	@Override
	public boolean updatreportstatusForGSI(String barcodeno, String status, String language, String version_type,
			String path) {
		String username = null;
		if (status.equalsIgnoreCase("Approvedbulk")) {
			username = "admin";
			status = "Approved";
		} else {
			CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			username = user.getUsername();
		}

		String hql = "";
		Session session = sessionFactory.openSession();
		if (version_type.contentEquals("v1")) {
			if (language.equals("English")) {
				hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set ENG_REPORT_LOC ='" + path + "',REPORT_STATUS ='" + status
						+ "', UPDATED_BY='" + username + "',DATE_OF_ACCEPT_REJECT=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'";
			} else if (language.equals("Marathi")) {
				hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set MAR_REPORT_LOC ='" + path + "',REPORT_STATUS_M ='"
						+ status + "', UPDATED_BY_M='" + username
						+ "',DATE_OF_ACCEPT_REJECT_M=systimestamp WHERE BARCODE ='" + barcodeno + "'";
			} else {
				hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set HIN_REPORT_LOC ='" + path + "',REPORT_STATUS_H ='"
						+ status + "', UPDATED_BY_H='" + username
						+ "',DATE_OF_ACCEPT_REJECT_H=systimestamp WHERE BARCODE ='" + barcodeno + "'";
			}

		} else if (version_type.contentEquals("v2") || version_type.contentEquals("v2.1")
				|| version_type.contentEquals("v2.4")) {
			if (language.equals("English")) {
				hql = "UPDATE IHP_GENE_HEALTH_RESULT_2_GSI set ENG_REPORT_LOC ='" + path + "',REPORT_STATUS ='" + status
						+ "', UPDATED_BY='" + username + "',DATE_OF_ACCEPT_REJECT=systimestamp WHERE BARCODE ='"
						+ barcodeno + "' AND REPORT_VERSION='" + version_type + "'";
			} else if (language.equals("Marathi")) {
				hql = "UPDATE IHP_GENE_HEALTH_RESULT_2 set MAR_REPORT_LOC ='" + path + "',REPORT_STATUS_M ='" + status
						+ "', UPDATED_BY_M='" + username + "',DATE_OF_ACCEPT_REJECT_M=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'AND REPORT_VERSION='" + version_type + "'";
			} else {
				hql = "UPDATE IHP_GENE_HEALTH_RESULT_2 set HIN_REPORT_LOC ='" + path + "',REPORT_STATUS_H ='" + status
						+ "', UPDATED_BY_H='" + username + "',DATE_OF_ACCEPT_REJECT_H=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'AND REPORT_VERSION='" + version_type + "'";
			}
		} else {

			if (language.equals("Marathi")) {
				hql = "UPDATE IHP_GENE_NUTRI_RESULT_2 set MAR_REPORT_LOC ='" + path + "',REPORT_STATUS_M ='" + status
						+ "', UPDATED_BY_M='" + username + "',DATE_OF_ACCEPT_REJECT_M=systimestamp WHERE BARCODE ='"
						+ barcodeno + "' AND REPORT_VERSION='" + version_type + "'";
			} else {
				hql = "UPDATE IHP_GENE_NUTRI_RESULT_2_GSI set ENG_REPORT_LOC ='" + path + "',REPORT_STATUS ='" + status
						+ "', UPDATED_BY='" + username + "',DATE_OF_ACCEPT_REJECT=systimestamp WHERE BARCODE ='"
						+ barcodeno + "' AND REPORT_VERSION='" + version_type + "'";
			}
		}
		Query query = session.createSQLQuery(hql);
		int result = query.executeUpdate();
		session.close();
		return true;
	}

	@Override
	public String getDataForWhatsapp(String barcode, String version_type) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = null;

		if (version_type.equalsIgnoreCase("v2")) {
			query = session.createSQLQuery("SELECT DISTINCT(NAME) AS NAME FROM IHP_GENE_HEALTH_RESULT_2 where BARCODE='"
					+ barcode + "' AND REPORT_VERSION='" + version_type + "'");
		} else if (version_type.equalsIgnoreCase("v2.2") || version_type.equalsIgnoreCase("v2.3")
				|| version_type.equalsIgnoreCase("v2.1")) {
			query = session.createSQLQuery("SELECT DISTINCT(NAME) AS NAME FROM IHP_GENE_NUTRI_RESULT_2 where BARCODE='"
					+ barcode + "' AND REPORT_VERSION='" + version_type + "'");
		} else {
			query = session.createSQLQuery("SELECT DISTINCT(NAME) AS NAME FROM IHP_GENE_NUTRI_RESULT_2 where BARCODE='"
					+ barcode + "' AND REPORT_VERSION='" + version_type + "'");
		}
		String result = query.uniqueResult().toString();
		session.flush();
		tx.commit();
		session.close();
		return result;
	}

	@Override
	public List<MedGeneExportPojo> getMedGeneExportData(String barcode) {

		List<MedGeneExportPojo> medGeneExportData = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql;
		query.append(
				"SELECT BENEFICIARY_ID,BENEFICIARY_NAME,BARCODE_ID,GENE,MEMBER_ID,CATOGERY,SEX,DRUG_NAME,DRUG_RESPONSE,SYMBOL,PHENOTYPE,RECOMENDATION,AGE FROM MEDNAWISE_ALL_DATA WHERE BARCODE_ID='"
						+ barcode + "'");
		sql = session.createSQLQuery(query.toString()).addScalar("BENEFICIARY_ID", Hibernate.STRING)
				.addScalar("BENEFICIARY_NAME", Hibernate.STRING).addScalar("BARCODE_ID", Hibernate.STRING)
				.addScalar("GENE", Hibernate.STRING).addScalar("MEMBER_ID", Hibernate.STRING)
				.addScalar("CATOGERY", Hibernate.STRING).addScalar("SEX", Hibernate.STRING)
				.addScalar("DRUG_NAME", Hibernate.STRING).addScalar("DRUG_RESPONSE", Hibernate.STRING)
				.addScalar("SYMBOL", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
				.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("RECOMENDATION", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(MedGeneExportPojo.class));
		medGeneExportData = (List<MedGeneExportPojo>) sql.list();
		session.close();
		return medGeneExportData;
	}

	@Override
	public List<MEDNAwiseSumaryReportPojo> getListOfGeneMedsummaryReportData(String barcodeno) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql;
		query.append(
				"SELECT DISTINCT(GHRD.BARCODE_ID) \"BARCODE_ID\",GHRD.BENEFICIARY_ID \"BENEFICIARY_ID\",GHRD.BENEFICIARY_NAME \"BENEFICIARY_NAME\",GHRD.EHR_ID \"EHR_ID\",GHRD.EMAIL_ID \"EMAIL_ID\",GHRD.CONTACT_NO \"CONTACT_NO\" FROM MEDNAWISE_ALL_DATA GHRD WHERE GHRD.BARCODE_ID='"
						+ barcodeno + "'");
		sql = session.createSQLQuery(query.toString()).addScalar("BARCODE_ID", Hibernate.STRING)
				.addScalar("BENEFICIARY_ID", Hibernate.STRING).addScalar("BENEFICIARY_NAME", Hibernate.STRING)
				.addScalar("EHR_ID", Hibernate.STRING).addScalar("EMAIL_ID", Hibernate.STRING)
				.addScalar("CONTACT_NO", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(MEDNAwiseSumaryReportPojo.class));

		sql.setFetchSize(50);

		@SuppressWarnings("unchecked")
		List<MEDNAwiseSumaryReportPojo> AllGeneticsData = (List<MEDNAwiseSumaryReportPojo>) sql.list();
		session.close();
		return AllGeneticsData;

	}

	@Override
	public List<MEDNAwiseSumaryReportPojo> getMedSummaryReportDataforSmsEmail(String beneficary_id) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		query.append(
				"select distinct(IGHPR.BENEFICARY_ID) \"BENEFICIARY_ID\",IGHPR.MEMBER_ID \"MEMBER_ID\",IGHPR.REPORT_PATH \"REPORT_PATH\" FROM IHP_MED_COUNS_SUMMARY_DATA IGHPR WHERE ");
		query.append("IGHPR.BENEFICARY_ID='" + beneficary_id + "'");
		Query sql = session.createSQLQuery(query.toString()).addScalar("BENEFICIARY_ID", Hibernate.STRING)
				.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("REPORT_PATH", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(MEDNAwiseSumaryReportPojo.class));
		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<MEDNAwiseSumaryReportPojo> AllSummaryData = (List<MEDNAwiseSumaryReportPojo>) sql.list();
		session.close();
		return AllSummaryData;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<GeneReportDataPojo> getAllBarcodeForBulkReportOfAquaLab(String version_type, String lang) {

		List<GeneReportDataPojo> familydata = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		if (version_type.equalsIgnoreCase("v2")) {
			query.append(
					"select DISTINCT BARCODE as BARCODE,LANGUAGE as STATUS,NAME as NAME,REPORT_VERSION as REPORT_VERSION from IHP_DNA_HEALTH_AQUALAB where DATE_OF_DATA_INSERT BETWEEN to_date('08-06-2025 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('30-11-2025 23:59:59', 'dd-mm-yyyy HH24:MI:SS') AND BULK_PERM='Okay' AND REPORT_STATUS is null AND REPORT_VERSION ='"
							+ version_type + "'");
		} else {
			query.append(
					"select DISTINCT BARCODE as BARCODE,LANGUAGE as STATUS,NAME as NAME,REPORT_VERSION as REPORT_VERSION from IHP_DNA_NUTRI_AQUALAB where DATE_OF_DATA_INSERT BETWEEN to_date('08-06-2025 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('30-11-2025 23:59:59', 'dd-mm-yyyy HH24:MI:SS') AND BULK_PERM='Okay' AND REPORT_STATUS is null  AND  REPORT_VERSION ='"
							+ version_type + "'");
		}
		Query sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
				.addScalar("STATUS", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
				.addScalar("REPORT_VERSION", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		familydata = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return familydata;

	}

	@Override
	public List<GeneReportDataPojo> getListOfGeneReportDataForAquaLab(String barcodeno, String language,
			String version_type) {

		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql = null;
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.3")) {
			if (!(version_type.equalsIgnoreCase("v2.3"))) {
				if (language.equalsIgnoreCase("English")) {
					query.append("SELECT "
							+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.DISEASES\"PHENOTYPE\",GHRD.RISK_SCORE \"YOUR_RISK\","
							+ "GHSD.INTRODUCTION \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.GENE_VS_ENVIROMENT \"GENE_VS_ENVIROMENT\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHSD.INTRINSIC_FACTORS\"INTRINSIC_FACTORS\",GHSD.LIFESTYLE_FACTORS\"LIFESTYLE_FACTORS\",GHSD.ASSOCIATED_MEDICAL_CONDITIONS\"ASSOCIATED_MEDICAL_CONDITIONS\",GHSD.GENETICS\"GENETICS\",GHSD.SIGNS_AND_SYMPTOMS\"SIGNS_AND_SYMPTOMS\",GHSD.RECOMMENDED_TESTS\"RECOMMENDED_TESTS\",GHRD.ENG_REPORT_LOC\"ENG_REPORT_LOC\",CASE WHEN GHRD.RISK_CATEGORY = 'High' THEN GHSD.DO_ACTION WHEN GHRD.RISK_CATEGORY = 'Typical'  THEN GHSD.RECOMMENDATION_FOR_RS_1 WHEN GHRD.RISK_CATEGORY = 'Low' THEN GHSD.RECOMMENDATION_FOR_RS_LT_1 ELSE to_clob('NA') END AS \"DO_ACTION\",CASE WHEN GHRD.RISK_CATEGORY ='High' THEN GHSD.DO_NOT_ACTION   ELSE to_clob('NA') END AS  \"DO_NOT_ACTION\",GHRD.UPDATED_BY \"UPDATED_BY\""
							+ "FROM IHP_DNA_HEALTH_AQUALAB GHRD "
							+ "LEFT OUTER JOIN IHP_GENE_HEALTH_MASTER_2 GHSD ON (GHRD.DISEASES = GHSD.DISEASES) WHERE");
					query.append(
							" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
					sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
							.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
							.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
							.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
							.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
							.addScalar("YOUR_RISK", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
							.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
							.addScalar("GENE_VS_ENVIROMENT", Hibernate.STRING).addScalar("SUMMARY", Hibernate.STRING)
							.addScalar("TYPE", Hibernate.STRING).addScalar("DO_ACTION", Hibernate.STRING)
							.addScalar("DO_NOT_ACTION", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
							.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("RISK_CATEGORY", Hibernate.STRING)
							.addScalar("INTRINSIC_FACTORS", Hibernate.STRING)
							.addScalar("LIFESTYLE_FACTORS", Hibernate.STRING)
							.addScalar("ASSOCIATED_MEDICAL_CONDITIONS", Hibernate.STRING)
							.addScalar("GENETICS", Hibernate.STRING).addScalar("SIGNS_AND_SYMPTOMS", Hibernate.STRING)
							.addScalar("RECOMMENDED_TESTS", Hibernate.STRING)
							.addScalar("ENG_REPORT_LOC", Hibernate.STRING).addScalar("REPORT_VERSION", Hibernate.STRING)
							.addScalar("UPDATED_BY", Hibernate.STRING)
							.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
				}
			} else {
				if (language.equalsIgnoreCase("English")) {
					query.append("SELECT "
							+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.TRAITS\"PHENOTYPE\","
							+ "GHSD.INTRODUCTION \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHRD.ENG_REPORT_LOC\"ENG_REPORT_LOC\",GHRD.MAR_REPORT_LOC\"MAR_REPORT_LOC\",GHRD.HIN_REPORT_LOC\"HIN_REPORT_LOC\","
							+ "GHRD.UPDATED_BY \"UPDATED_BY\"" + "FROM IHP_DNA_NUTRI_AQUALAB GHRD "
							+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GHSD ON (GHRD.TRAITS = GHSD.TRAITS) WHERE");
					query.append(
							" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
					sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
							.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
							.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
							.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
							.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
							.addScalar("DESCRIPTION", Hibernate.STRING).addScalar("GENE_TESTED", Hibernate.STRING)
							.addScalar("PRIORITY", Hibernate.INTEGER).addScalar("SUMMARY", Hibernate.STRING)
							.addScalar("TYPE", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
							.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("REPORT_VERSION", Hibernate.STRING)
							.addScalar("RISK_CATEGORY", Hibernate.STRING).addScalar("ENG_REPORT_LOC", Hibernate.STRING)
							.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("HIN_REPORT_LOC", Hibernate.STRING)
							.addScalar("UPDATED_BY", Hibernate.STRING)
							.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
				}
			}
		}
		sql.setFetchSize(50);

		@SuppressWarnings("unchecked")
		List<GeneReportDataPojo> AllGeneticsData = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return AllGeneticsData;

	}

	@Override
	public List<GeneReportDataPojo> getListOfGenNutriReportDataForAquaLab(String barcodeno, String language,
			String version_type) {

		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql = null;
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.3")) {
			if (language.equalsIgnoreCase("English")) {
				query.append("SELECT "
						+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAITS \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",GNRD.POSSIBLE_OUTCOME \"POSSIBLE_OUTCOME\","
						+ "GNSD.INTRODUCTION \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",GNSD.CATEGORIES\"CATEGORIES\",GNSD.SUB_PRI\"SUB_PRI\",GNRD.REPORT_VERSION\"REPORT_VERSION\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK END \"RECOMMENDATION_HIGH_RISK\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.MEANING_OF_HIGH WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.MEANING_OF_MEDIUM WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.MEANING_OF_LOW WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.MEANING_OF_TYPICAL END \"MEANING_OF_HIGH\""
						+ "FROM IHP_DNA_NUTRI_AQUALAB GNRD "
						+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GNSD ON (GNRD.TRAITS = GNSD.TRAITS) WHERE ");
			}
			query.append("GNRD.BARCODE = '" + barcodeno + "' AND GNRD.REPORT_VERSION = '" + version_type + "'");

			sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
					.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
					.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
					.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
					.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("RISK_CATEGORY", Hibernate.STRING)
					.addScalar("POSSIBLE_OUTCOME", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
					.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("TYPE", Hibernate.STRING)
					.addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
					.addScalar("MEANING_OF_HIGH", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
					.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("REPORT_VERSION", Hibernate.STRING)

					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		}

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<GeneReportDataPojo> AllGeneticsData = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return AllGeneticsData;

	}
	
	@Override
	public List<GeneReportDataPojo> getListOfGenhabitReportDataForAquaLab(String barcodeno, String language,
			String version_type) {

		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql = null;
		if (version_type.equalsIgnoreCase("v2")) {
			if (language.equalsIgnoreCase("English")) {
				query.append("SELECT "
						+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAITS \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",GNRD.POSSIBLE_OUTCOME \"POSSIBLE_OUTCOME\","
						+ "GNSD.INTRODUCTION \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",GNSD.CATEGORIES\"CATEGORIES\",GNSD.SUB_PRI\"SUB_PRI\",GNRD.REPORT_VERSION\"REPORT_VERSION\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK END \"RECOMMENDATION_HIGH_RISK\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.MEANING_OF_HIGH WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.MEANING_OF_MEDIUM WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.MEANING_OF_LOW WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.MEANING_OF_TYPICAL END \"MEANING_OF_HIGH\""
						+ "FROM IHP_DNA_NUTRI_AQUALAB GNRD "
						+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GNSD ON (GNRD.TRAITS = GNSD.TRAITS) WHERE ");
			}
			query.append("GNRD.BARCODE = '" + barcodeno + "' AND GNRD.REPORT_VERSION = '" + version_type + "' AND GNSD.SUMMARY='Habit'");

			sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
					.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
					.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
					.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
					.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("RISK_CATEGORY", Hibernate.STRING)
					.addScalar("POSSIBLE_OUTCOME", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
					.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("TYPE", Hibernate.STRING)
					.addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
					.addScalar("MEANING_OF_HIGH", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
					.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("REPORT_VERSION", Hibernate.STRING)

					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		}

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<GeneReportDataPojo> AllGeneticsData = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return AllGeneticsData;

	}

	@Override
	public List<GeneReportDataPojo> getAllBarcodeDataForBulkReportForWidya(String version_type, String lang) {
		List<GeneReportDataPojo> familydata = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		if (version_type.equalsIgnoreCase("v2")) {
			query.append(
					"select DISTINCT BARCODE as BARCODE,LANGUAGE as STATUS,NAME as NAME,REPORT_VERSION as REPORT_VERSION from IHP_GENE_HEALTH_WYDNA where DATE_OF_DATA_INSERT BETWEEN to_date('28-01-2025 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('30-11-2025 23:59:59', 'dd-mm-yyyy HH24:MI:SS') AND BULK_PERM='Okay' AND REPORT_STATUS is null AND REPORT_VERSION ='"
							+ version_type + "'");
		} else {
			query.append(
					"select DISTINCT BARCODE as BARCODE,LANGUAGE as STATUS,NAME as NAME,REPORT_VERSION as REPORT_VERSION from IHP_GENE_NUTRI_WYDNA where DATE_OF_DATA_INSERT BETWEEN to_date('01-01-2021 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('30-11-2024 23:59:59', 'dd-mm-yyyy HH24:MI:SS') AND BULK_PERM='Okay' AND REPORT_STATUS is null  AND  REPORT_VERSION ='"
							+ version_type + "'");
		}
		Query sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
				.addScalar("STATUS", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
				.addScalar("REPORT_VERSION", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		familydata = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return familydata;
	}

	@Override
	public List<GeneReportDataPojo> getListOfGeneReportDataForWidya(String barcodeno, String language,
			String version_type) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql = null;
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.3")) {
			if (!(version_type.equalsIgnoreCase("v2.3"))) {
				if (language.equalsIgnoreCase("English")) {
					query.append("SELECT "
							+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.DISEASES\"PHENOTYPE\",GHRD.RISK_SCORE \"YOUR_RISK\","
							+ "GHSD.INTRODUCTION \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.GENE_VS_ENVIROMENT \"GENE_VS_ENVIROMENT\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHSD.INTRINSIC_FACTORS\"INTRINSIC_FACTORS\",GHSD.LIFESTYLE_FACTORS\"LIFESTYLE_FACTORS\",GHSD.ASSOCIATED_MEDICAL_CONDITIONS\"ASSOCIATED_MEDICAL_CONDITIONS\",GHSD.GENETICS\"GENETICS\",GHSD.SIGNS_AND_SYMPTOMS\"SIGNS_AND_SYMPTOMS\",GHSD.RECOMMENDED_TESTS\"RECOMMENDED_TESTS\",GHRD.ENG_REPORT_LOC\"ENG_REPORT_LOC\",CASE WHEN GHRD.RISK_CATEGORY = 'High' THEN GHSD.DO_ACTION WHEN GHRD.RISK_CATEGORY = 'Typical'  THEN GHSD.RECOMMENDATION_FOR_RS_1 WHEN GHRD.RISK_CATEGORY = 'Low' THEN GHSD.RECOMMENDATION_FOR_RS_LT_1 ELSE to_clob('NA') END AS \"DO_ACTION\",CASE WHEN GHRD.RISK_CATEGORY ='High' THEN GHSD.DO_NOT_ACTION   ELSE to_clob('NA') END AS  \"DO_NOT_ACTION\",GHRD.UPDATED_BY \"UPDATED_BY\""
							+ "FROM IHP_GENE_HEALTH_WYDNA GHRD "
							+ "LEFT OUTER JOIN IHP_GENE_HEALTH_MASTER_2 GHSD ON (GHRD.DISEASES = GHSD.DISEASES) WHERE");
					query.append(
							" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
					sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
							.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
							.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
							.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
							.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
							.addScalar("YOUR_RISK", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
							.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
							.addScalar("GENE_VS_ENVIROMENT", Hibernate.STRING).addScalar("SUMMARY", Hibernate.STRING)
							.addScalar("TYPE", Hibernate.STRING).addScalar("DO_ACTION", Hibernate.STRING)
							.addScalar("DO_NOT_ACTION", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
							.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("RISK_CATEGORY", Hibernate.STRING)
							.addScalar("INTRINSIC_FACTORS", Hibernate.STRING)
							.addScalar("LIFESTYLE_FACTORS", Hibernate.STRING)
							.addScalar("ASSOCIATED_MEDICAL_CONDITIONS", Hibernate.STRING)
							.addScalar("GENETICS", Hibernate.STRING).addScalar("SIGNS_AND_SYMPTOMS", Hibernate.STRING)
							.addScalar("RECOMMENDED_TESTS", Hibernate.STRING)
							.addScalar("ENG_REPORT_LOC", Hibernate.STRING).addScalar("REPORT_VERSION", Hibernate.STRING)
							.addScalar("UPDATED_BY", Hibernate.STRING)
							.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
				}
			} else {
				if (language.equalsIgnoreCase("English")) {
					query.append("SELECT "
							+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.TRAITS\"PHENOTYPE\","
							+ "GHSD.INTRODUCTION \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHRD.ENG_REPORT_LOC\"ENG_REPORT_LOC\",GHRD.MAR_REPORT_LOC\"MAR_REPORT_LOC\",GHRD.HIN_REPORT_LOC\"HIN_REPORT_LOC\","
							+ "GHRD.UPDATED_BY \"UPDATED_BY\"" + "FROM IHP_GENE_NUTRI_WYDNA GHRD "
							+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GHSD ON (GHRD.TRAITS = GHSD.TRAITS) WHERE");
					query.append(
							" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
					sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
							.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
							.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
							.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
							.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
							.addScalar("DESCRIPTION", Hibernate.STRING).addScalar("GENE_TESTED", Hibernate.STRING)
							.addScalar("PRIORITY", Hibernate.INTEGER).addScalar("SUMMARY", Hibernate.STRING)
							.addScalar("TYPE", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
							.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("REPORT_VERSION", Hibernate.STRING)
							.addScalar("RISK_CATEGORY", Hibernate.STRING).addScalar("ENG_REPORT_LOC", Hibernate.STRING)
							.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("HIN_REPORT_LOC", Hibernate.STRING)
							.addScalar("UPDATED_BY", Hibernate.STRING)
							.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
				}
			}
		}
		sql.setFetchSize(50);

		@SuppressWarnings("unchecked")
		List<GeneReportDataPojo> AllGeneticsData = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return AllGeneticsData;
	}

	@Override
	public List<GeneReportDataPojo> getListOfGenNutriReportDataForWidya(String barcodeno, String language,
			String version_type) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql = null;
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.3")) {
			if (language.equalsIgnoreCase("English")) {
				query.append("SELECT "
						+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAITS \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",GNRD.POSSIBLE_OUTCOME \"POSSIBLE_OUTCOME\","
						+ "GNSD.INTRODUCTION \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",GNSD.CATEGORIES\"CATEGORIES\",GNSD.SUB_PRI\"SUB_PRI\",GNRD.REPORT_VERSION\"REPORT_VERSION\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK END \"RECOMMENDATION_HIGH_RISK\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.MEANING_OF_HIGH WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.MEANING_OF_MEDIUM WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.MEANING_OF_LOW WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.MEANING_OF_TYPICAL END \"MEANING_OF_HIGH\""
						+ "FROM IHP_GENE_NUTRI_WYDNA GNRD "
						+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GNSD ON (GNRD.TRAITS = GNSD.TRAITS) WHERE ");
			}
			query.append("GNRD.BARCODE = '" + barcodeno + "' AND GNRD.REPORT_VERSION = '" + version_type + "'");

			sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
					.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
					.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
					.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
					.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("RISK_CATEGORY", Hibernate.STRING)
					.addScalar("POSSIBLE_OUTCOME", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
					.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("TYPE", Hibernate.STRING)
					.addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
					.addScalar("MEANING_OF_HIGH", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
					.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("REPORT_VERSION", Hibernate.STRING)

					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		}

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<GeneReportDataPojo> AllGeneticsData = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return AllGeneticsData;
	}

	@Override
	public List<NutriSummaryMaster> getOutcomesByCategory(String category) {
		List<NutriSummaryMaster> outcomes = new ArrayList<>();
		if (category.equals("Macronutrient RIsk")) {
			outcomes = getNutritionDataByCategory("Macronutrient RIsk");
		} else if (category.equals("Macronutrient Benefit")) {
			outcomes = getNutritionDataByCategory("Macronutrient Benefit");
		} else if (category.equals("Micronutrient Risk")) {
			outcomes = getNutritionDataByCategory("Micronutrient Risk");
		} else if (category.equals("Habits and Allergy")) {
			outcomes = getNutritionDataByCategory("Habits and Allergy");
		} else if (category.equals("Nutritional Benefit")) {
			outcomes = getNutritionDataByCategory("Nutritional Benefit");
		}
		return outcomes;
	}

	@SuppressWarnings("unchecked")
	public ArrayList<NutriSummaryMaster> getNutritionDataByCategory(String category) {
		Session session = null;
		Transaction tx = null;
		ArrayList<NutriSummaryMaster> outcomes = null;
		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();
			String hql = "select NSM.possible_outcome FROM NutriSummaryMaster NSM WHERE NSM.category = :category";
			Query query = session.createQuery(hql);
			query.setParameter("category", category);
			outcomes = (ArrayList<NutriSummaryMaster>) query.list();
			tx.commit();
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
		} finally {
			if (session != null)
				session.close();
		}
		return outcomes;
	}

	@Override
	public List<PersonalDetailsPojo> getPersonalDetails(String beneficary_id, String version_type) {
		Session session = sessionFactory.openSession();
		Query query = null;

		if (version_type.equalsIgnoreCase("v1")) {
			query = session
					.createSQLQuery("SELECT DISTINCT h.age AS age, h.name AS name, h.gender AS gender, n.BMI AS bmi "
							+ "FROM IHP_GENE_HEALTH_PANEL_RESULT h "
							+ "JOIN IHP_GENE_NUTRI_PANEL_RESULT n ON h.BENEFICARY_ID = n.BENEFICARY_ID "
							+ "WHERE h.BENEFICARY_ID = :beneficiary_id");
		} else if (version_type.equalsIgnoreCase("v2")) {
			query = session
					.createSQLQuery("SELECT DISTINCT h.age AS age, h.name AS name, h.gender AS gender, n.BMI AS bmi "
							+ "FROM IHP_GENE_HEALTH_RESULT_2 h "
							+ "JOIN IHP_GENE_NUTRI_RESULT_2 n ON h.BENEFICARY_ID = n.BENEFICARY_ID "
							+ "WHERE h.BENEFICARY_ID = :beneficiary_id AND h.REPORT_VERSION = :version_type AND n.REPORT_VERSION = :version_type");
			query.setParameter("version_type", version_type);
		} else {
			query = session
					.createSQLQuery("SELECT DISTINCT h.age AS age, h.name AS name, h.gender AS gender, n.BMI AS bmi "
							+ "FROM IHP_GENE_NUTRI_RESULT_2 h "
							+ "JOIN IHP_GENE_NUTRI_RESULT_2 n ON h.BENEFICARY_ID = n.BENEFICARY_ID "
							+ "WHERE h.BENEFICARY_ID = :beneficiary_id AND h.REPORT_VERSION = :version_type AND n.REPORT_VERSION = :version_type");
			query.setParameter("version_type", version_type);
		}
		query.setParameter("beneficiary_id", beneficary_id);
		((SQLQuery) query).addScalar("age", Hibernate.INTEGER).addScalar("name", Hibernate.STRING)
				.addScalar("gender", Hibernate.STRING).addScalar("bmi", Hibernate.FLOAT)
				.setResultTransformer(Transformers.aliasToBean(PersonalDetailsPojo.class));

		@SuppressWarnings("unchecked")
		List<PersonalDetailsPojo> allSummaryData = (List<PersonalDetailsPojo>) query.list();

		session.close();
		return allSummaryData;
	}

	@Override
	public boolean saveClinicalHistory(String beneficary_id, String clinicalHistoryObjects, String version_type) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();

		Session session = null;
		Transaction transaction = null;
		try {
			JSONArray jsonArray = new JSONArray(clinicalHistoryObjects);
			int count = jsonArray.length();

			session = sessionFactory.openSession();
			transaction = session.beginTransaction(); // Start the transaction

			for (int i = 0; i < count; i++) {
				JSONObject jsonObject = jsonArray.getJSONObject(i);

				IhpGeneClinicalHistory clinicalHistory = new IhpGeneClinicalHistory();
				clinicalHistory.setBeneficary_id(beneficary_id);
				clinicalHistory.setVersion_type(version_type);
				clinicalHistory.setCondition(jsonObject.optString("Condition", "N/A"));
				clinicalHistory.setAge_of_onset(jsonObject.optString("AgeOfOnset", "N/A"));
				clinicalHistory.setTreatment_details(jsonObject.optString("TreatmentDetails", ""));
				clinicalHistory.setStatus(jsonObject.optString("Status", "N/A"));
				clinicalHistory.setCreated_by(username);
				clinicalHistory.setCreation_date(new Date());
				clinicalHistory.setModified_date(new Date());
				session.save(clinicalHistory);
			}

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

	@Override
	public boolean saveFamilyHistrory(String beneficary_id, String familyObjects, String version_type) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();

		Session session = null;
		Transaction transaction = null;
		try {

			JSONArray jsonArray = new JSONArray(familyObjects);
			int count = jsonArray.length();

			session = sessionFactory.openSession();
			transaction = session.beginTransaction();

			for (int i = 0; i < count; i++) {
				JSONObject jsonObject = jsonArray.getJSONObject(i);
				IhpGeneFamilyHistory FamilyHistoryEntity = new IhpGeneFamilyHistory();
				FamilyHistoryEntity.setBeneficary_id(beneficary_id);
				FamilyHistoryEntity.setVersion_type(version_type);
				FamilyHistoryEntity.setCondition(jsonObject.optString("Condition", "N/A"));
				FamilyHistoryEntity.setAge_of_onset(jsonObject.optString("AgeOfOnset", "N/A"));
				FamilyHistoryEntity.setTreatment_details(jsonObject.optString("TreatmentDetails", ""));
				FamilyHistoryEntity.setStatus(jsonObject.optString("Status", "N/A"));
				FamilyHistoryEntity.setRelationship(jsonObject.optString("relationship"));
				FamilyHistoryEntity.setCreated_by(username);
				FamilyHistoryEntity.setCreation_date(new Date());
				FamilyHistoryEntity.setModified_date(new Date());

				session.save(FamilyHistoryEntity);
			}

			session.getTransaction().commit();
			return true;

		} catch (JSONException e) {
			e.printStackTrace();
			return false;
		} catch (Exception e) {
			e.printStackTrace();
			if (session.getTransaction() != null) {
				session.getTransaction().rollback();
			}
			return false;
		} finally {
			if (session != null) {
				session.close();
			}
		}
	}

	public List<TargetObjective> getTargetObjective() {
		Session session = sessionFactory.openSession();
		Query query = session.createSQLQuery(
				"SELECT TARGET_OBJECTIVE FROM IHP_NUTRI_SUMMARY_MASTER WHERE TARGET_OBJECTIVE IS NOT NULL");

		@SuppressWarnings("unchecked")
		List<TargetObjective> targetObjectives = query.list();

		session.close();
		return targetObjectives;
	}

	public List<Map<String, Object>> getHabitData() {
		List<Map<String, Object>> keyValueList = new ArrayList<>();
		Session session = null;

		try {
			session = sessionFactory.openSession();

			String hql = "SELECT h.traits, h.recommendation_high_risk " + "FROM HabitData h " + "WHERE h.type = :type";
			Query query = session.createQuery(hql);
			query.setParameter("type", "Habit");
			List<Object[]> results = query.list();

			for (Object[] row : results) {
				Map<String, Object> keyValueMap = new HashMap<>();
				keyValueMap.put("TRAITS", row[0]);

				String recommendation_high_risk = (String) row[1];
				keyValueMap.put("RECOMMENDATION_HIGH_RISK", recommendation_high_risk);

				keyValueList.add(keyValueMap);
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (session != null && session.isOpen())
				session.close();
		}
		return keyValueList;
	}

	@Override
	public List<IhpGeneNutriResult> getTraits1PosssibleOutcome() {

		Session session = sessionFactory.openSession();
		Query query = null;
		query = session.createSQLQuery(
				"SELECT  h.possible_outcome,h.bmi_normal FROM IHP_NUTRI_SUMMARY_MASTER h " + "WHERE h.TRAITS=:traits");
		query.setParameter("traits", "Alcohol Dependence");
		((SQLQuery) query).addScalar("possible_outcome", Hibernate.STRING).addScalar("bmi_normal", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(IhpGeneNutriResult.class));
		@SuppressWarnings("unchecked")
		List<IhpGeneNutriResult> trait1 = (List<IhpGeneNutriResult>) query.list();
		return trait1;
	}

	@Override
	public List<IhpGeneNutriResult> getTraits2PosssibleOutcome() {
		Session session = sessionFactory.openSession();
		Query query = null;
		query = session.createSQLQuery(
				"SELECT  h.possible_outcome,h.bmi_normal FROM IHP_NUTRI_SUMMARY_MASTER h " + "WHERE h.TRAITS=:traits");
		query.setParameter("traits", "Caffeine Consumption");

		((SQLQuery) query).addScalar("possible_outcome", Hibernate.STRING).addScalar("bmi_normal", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(IhpGeneNutriResult.class));

		@SuppressWarnings("unchecked")
		List<IhpGeneNutriResult> trait1 = (List<IhpGeneNutriResult>) query.list();
		return trait1;
	}

	@Override
	public List<IhpGeneNutriResult> getTraits3PosssibleOutcome() {
		Session session = sessionFactory.openSession();
		Query query = null;
		query = session.createSQLQuery(
				"SELECT  h.possible_outcome,h.bmi_normal FROM IHP_NUTRI_SUMMARY_MASTER h " + "WHERE h.TRAITS=:traits");
		query.setParameter("traits", "Nicotine Dependence");
		((SQLQuery) query).addScalar("possible_outcome", Hibernate.STRING).addScalar("bmi_normal", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(IhpGeneNutriResult.class));

		@SuppressWarnings("unchecked")
		List<IhpGeneNutriResult> trait1 = (List<IhpGeneNutriResult>) query.list();
		return trait1;
	}

	@Override
	public List<NutriSummaryMaster> getFitnessBenefitsDetails() {
		Session session = null;
		Transaction tx = null;
		ArrayList<NutriSummaryMaster> fitness_data = null;

		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();
			String hql = "select NSM.benefits_with_exercise FROM NutriSummaryMaster NSM WHERE NSM.benefits_with_exercise IS NOT NULL";
			Query query = session.createQuery(hql);

			fitness_data = (ArrayList<NutriSummaryMaster>) query.list();

			tx.commit();
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
		} finally {
			if (session != null)
				session.close();
		}
		return fitness_data;
	}

	@Override
	public List<NutriSummaryMaster> getFitnessDetailsByBenefits_With_Exercise1() {
		Session session = null;
		Transaction tx = null;
		ArrayList<NutriSummaryMaster> fitness_data = null;

		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();

			String hql = "select NSM.benefits_with_exe FROM NutriSummaryMaster NSM where benefits_with_exercise='Blood Pressure response to Exercise'";
			System.out.println("hql = " + hql);
			Query query = session.createQuery(hql);
			fitness_data = (ArrayList<NutriSummaryMaster>) query.list();

			tx.commit();
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
		} finally {
			if (session != null)
				session.close();
		}
		return fitness_data;
	}

	@Override
	public List<NutriSummaryMaster> getFitnessDetailsByBenefits_With_Exercise2() {
		Session session = null;
		Transaction tx = null;
		ArrayList<NutriSummaryMaster> fitness_data = null;

		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();

			String hql = "select NSM.benefits_with_exe FROM NutriSummaryMaster NSM where benefits_with_exercise='HDL cholesterol levels with exercise'";
			Query query = session.createQuery(hql);

			fitness_data = (ArrayList<NutriSummaryMaster>) query.list();

			tx.commit();
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
		} finally {
			if (session != null)
				session.close();
		}
		return fitness_data;
	}

	@Override
	public List<NutriSummaryMaster> getFitnessDetailsByBenefits_With_Exercise3() {
		Session session = null;
		Transaction tx = null;
		ArrayList<NutriSummaryMaster> fitness_data = null;

		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();

			String hql = "select NSM.benefits_with_exe FROM NutriSummaryMaster NSM where benefits_with_exercise='Insulin Sensitivity with exercise'";
			Query query = session.createQuery(hql);

			fitness_data = (ArrayList<NutriSummaryMaster>) query.list();

			tx.commit();
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
		} finally {
			if (session != null)
				session.close();
		}
		return fitness_data;
	}

	@Override
	public List<NutriSummaryMaster> getFitnessDetailsByBenefits_With_Exercise4() {
		Session session = null;
		Transaction tx = null;
		ArrayList<NutriSummaryMaster> fitness_data = null;

		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();

			String hql = "select NSM.benefits_with_exe FROM NutriSummaryMaster NSM where benefits_with_exercise='Weight loss or Gain with Exercise'";
			Query query = session.createQuery(hql);

			fitness_data = (ArrayList<NutriSummaryMaster>) query.list();

			tx.commit();
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
		} finally {
			if (session != null)
				session.close();
		}
		return fitness_data;
	}

	@Override
	public List<NutriSummaryMaster> getFitnessDetailsByPower_Vs_ENDURANCE1() {
		Session session = null;
		Transaction tx = null;
		ArrayList<NutriSummaryMaster> fitness_data = null;

		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();
			String hql = "select NSM.powervsendurance FROM NutriSummaryMaster NSM where power_vs_endurance='Achilles Tendenopathy'";
			System.out.println("hql = " + hql);
			Query query = session.createQuery(hql);
			fitness_data = (ArrayList<NutriSummaryMaster>) query.list();

			tx.commit();
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
		} finally {
			if (session != null)
				session.close();
		}
		return fitness_data;
	}

	@Override
	public List<NutriSummaryMaster> getFitnessDetailsByPower_Vs_ENDURANCE2() {
		Session session = null;
		Transaction tx = null;
		ArrayList<NutriSummaryMaster> fitness_data = null;

		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();

			String hql = "select NSM.powervsendurance FROM NutriSummaryMaster NSM where power_vs_endurance='HandGrip Strength'";
			Query query = session.createQuery(hql);

			fitness_data = (ArrayList<NutriSummaryMaster>) query.list();

			tx.commit();
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
		} finally {
			if (session != null)
				session.close();
		}
		return fitness_data;
	}

	@Override
	public List<NutriSummaryMaster> getFitnessDetailsByPower_Vs_ENDURANCE3() {
		Session session = null;
		Transaction tx = null;
		ArrayList<NutriSummaryMaster> fitness_data = null;

		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();

			String hql = "select NSM.powervsendurance FROM NutriSummaryMaster NSM where power_vs_endurance='Aerobic capacity'";
			System.out.println("hql = " + hql);
			Query query = session.createQuery(hql);

			fitness_data = (ArrayList<NutriSummaryMaster>) query.list();

			tx.commit();
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
		} finally {
			if (session != null)
				session.close();
		}
		return fitness_data;
	}

	@Override
	public List<NutriSummaryMaster> getFitnessDetailsByPower_Vs_ENDURANCE4() {
		Session session = null;
		Transaction tx = null;
		ArrayList<NutriSummaryMaster> fitness_data = null;

		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();
			String hql = "select NSM.powervsendurance FROM NutriSummaryMaster NSM where power_vs_endurance='Endurance'";
			System.out.println("hql = " + hql);
			Query query = session.createQuery(hql);

			fitness_data = (ArrayList<NutriSummaryMaster>) query.list();

			tx.commit();
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
		} finally {
			if (session != null)
				session.close();
		}
		return fitness_data;
	}

	@Override
	public List<NutriSummaryMaster> getFitnessDetailsByPower_Vs_ENDURANCE5() {
		Session session = null;
		Transaction tx = null;
		ArrayList<NutriSummaryMaster> fitness_data = null;

		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();

			String hql = "select NSM.powervsendurance FROM NutriSummaryMaster NSM where power_vs_endurance='Power'";
			Query query = session.createQuery(hql);

			fitness_data = (ArrayList<NutriSummaryMaster>) query.list();

			tx.commit();
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
		} finally {
			if (session != null)
				session.close();
		}
		return fitness_data;
	}

	@Override
	public List<NutriSummaryMaster> getFitnessPowerDetails() {
		Session session = null;
		Transaction tx = null;
		ArrayList<NutriSummaryMaster> fitness_data = null;

		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();

			String hql = "select NSM.power_vs_endurance FROM NutriSummaryMaster NSM WHERE NSM.power_vs_endurance IS NOT NULL";
			Query query = session.createQuery(hql);

			fitness_data = (ArrayList<NutriSummaryMaster>) query.list();

			tx.commit();
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
		} finally {
			if (session != null)
				session.close();
		}
		return fitness_data;
	}

	@Override
	public List<NutriSummaryMaster> getFitnessRiskDetails() {
		Session session = null;
		Transaction tx = null;
		ArrayList<NutriSummaryMaster> fitness_data = null;

		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();

			String hql = "select NSM.fitness_risk FROM NutriSummaryMaster NSM WHERE NSM.fitness_risk IS NOT NULL";
			System.out.println("hql = " + hql);
			Query query = session.createQuery(hql);

			fitness_data = (ArrayList<NutriSummaryMaster>) query.list();

			tx.commit();
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
		} finally {
			if (session != null)
				session.close();
		}
		return fitness_data;
	}

	@Override
	public boolean saveMicronutrientDetails(String beneficary_id, String nutritionObjects, String version_type) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();

		Session session = null;
		Transaction transaction = null;
		try {

			JSONArray jsonArray = new JSONArray(nutritionObjects);
			int count = jsonArray.length();

			session = sessionFactory.openSession();
			transaction = session.beginTransaction();

			for (int i = 0; i < count; i++) {
				JSONObject jsonObject = jsonArray.getJSONObject(i);
				IhpGeneMicronutrientHistory micronutrientHistory = new IhpGeneMicronutrientHistory();
				micronutrientHistory.setBeneficary_id(beneficary_id);
				micronutrientHistory.setVersion_type(version_type);
				micronutrientHistory.setMicronutrient(jsonObject.optString("micronutrient", "N/A"));

				JSONObject currentValues = jsonObject.getJSONObject("currentValues");
				micronutrientHistory.setCurrent_value1(currentValues.optInt("value1", 0));
				micronutrientHistory.setCurrent_value2(currentValues.optInt("value2", 0));

				JSONObject suggestedValues = jsonObject.getJSONObject("suggestedValues");
				micronutrientHistory.setSuggested_value1(suggestedValues.optInt("value1", 0));
				micronutrientHistory.setSuggested_value2(suggestedValues.optInt("value2", 0));

				micronutrientHistory.setCreated_by(username);
				micronutrientHistory.setCreation_date(new Date());
				micronutrientHistory.setModified_date(new Date());

				session.save(micronutrientHistory);
			}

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

	@Override
	public boolean savePersonalDetails(String beneficiaryId, String personalData, String versionType) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();

		Session session = null;
		Transaction transaction = null;
		try {
			JSONArray jsonArray;
			try {
				jsonArray = new JSONArray(personalData);
			} catch (JSONException e) {
				JSONObject jsonObject = new JSONObject(personalData);
				jsonArray = new JSONArray();
				jsonArray.put(jsonObject);
			}

			int count = jsonArray.length();

			session = sessionFactory.openSession();
			transaction = session.beginTransaction();

			for (int i = 0; i < count; i++) {
				JSONObject jsonObject = jsonArray.getJSONObject(i);

				IhpGenePersonalDetails personalDetails = new IhpGenePersonalDetails();
				personalDetails.setBeneficary_id(beneficiaryId);
				personalDetails.setVersion_type(versionType);
				personalDetails.setName(jsonObject.optString("name", ""));
				personalDetails.setAge(jsonObject.optInt("age", 0));
				personalDetails.setGender(jsonObject.optString("gender", ""));
				personalDetails.setBmi(jsonObject.optDouble("bmi", 0.0));
				personalDetails.setTarget_objectives(jsonObject.optString("targetObjective", ""));

				personalDetails.setCreated_by(username);
				personalDetails.setCreation_date(new Date());
				personalDetails.setModified_date(new Date());
				session.save(personalDetails);
			}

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

	@Override
	public boolean saveNutritionDetails(String beneficiaryId, String nutritionData, String versionType) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();

		Session session = null;
		Transaction transaction = null;

		try {
			JSONArray jsonArray = parseNutritionData(nutritionData);

			session = sessionFactory.openSession();
			transaction = session.beginTransaction();

			for (int i = 0; i < jsonArray.length(); i++) {
				JSONObject jsonObject = jsonArray.getJSONObject(i);

				IhpGeneNutritionHistory nutritionHistory = new IhpGeneNutritionHistory();
				nutritionHistory.setBeneficary_id(beneficiaryId);
				nutritionHistory.setVersion_type(versionType);
				nutritionHistory.setMacronutrient_rIsk(jsonObject.optString("macronutrientRisk", ""));
				nutritionHistory.setMacronutrient_benefit(jsonObject.optString("macronutrientBenefit", ""));
				nutritionHistory.setMicronutrient_risk(jsonObject.optString("micronutrientRisk", ""));
				nutritionHistory.setHabits_and_allergy(jsonObject.optString("habitsAndAllergy", ""));
				nutritionHistory.setNutritional_benefit(jsonObject.optString("nutritionalBenefit", ""));
				nutritionHistory.setCreated_by(username);
				nutritionHistory.setCreation_date(new Date());
				nutritionHistory.setModified_date(new Date());

				session.save(nutritionHistory);
			}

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

	private JSONArray parseNutritionData(String nutritionData) throws JSONException {
		try {
			return new JSONArray(nutritionData);
		} catch (JSONException e) {
			JSONObject jsonObject = new JSONObject(nutritionData);
			JSONArray jsonArray = new JSONArray();
			jsonArray.put(jsonObject);
			return jsonArray;
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Map<String, Object>> getTraits(String beneficiaryId) {
		List<Map<String, Object>> traits = new ArrayList<>();
		Session session = sessionFactory.openSession();
		try {
			Query query = session.createSQLQuery("SELECT h.traits, h.risk_category FROM IHP_GENE_NUTRI_RESULT_2 h "
					+ "WHERE h.beneficary_id = :beneficary_id");
			query.setParameter("beneficary_id", beneficiaryId);

			List<Object[]> results = query.list();

			for (Object[] row : results) {
				Map<String, Object> traitMap = new HashMap<>();
				traitMap.put("traits", row[0]); // Assuming the first column is traits
				traitMap.put("risk_category", row[1]); // Assuming the second column is risk_category
				traits.add(traitMap);
			}
		} catch (SQLGrammarException e) {
			System.err.println("SQLGrammarException: " + e.getMessage());
		} catch (Exception e) {
			System.err.println("Error retrieving traits: " + e.getMessage());
			e.printStackTrace();
		}
		return traits;
	}

	@Override
	public List<String> getPossibleOutcomesByTrait1(List<Map<String, Object>> traits) {
		Set<String> outcomesSet = new HashSet<>();
		Session session = sessionFactory.openSession();

		try {
			int traitCount = traits != null ? traits.size() : 0;

			if (traitCount == 0) {
				return new ArrayList<>(outcomesSet); // Return empty if no traits are provided
			}

			for (Map<String, Object> traitMap : traits) {
				String trait = (String) traitMap.get("traits");
				String riskCategory = (String) traitMap.get("risk_category");

				if (trait == null || trait.trim().isEmpty()) {
					logger.info("Trait type is null or empty, skipping...");
					continue;
				}

				if (riskCategory == null || riskCategory.trim().isEmpty()) {
					logger.info("Risk category is null or empty, skipping...");
					continue;
				}

				String sql = "SELECT possible_outcome FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE traits = :traitType AND risk_category = :riskCategory "
						+ "AND Enable = 1 AND category = 'Macronutrient RIsk'";

				Query query = session.createSQLQuery(sql);
				query.setParameter("traitType", trait);
				query.setParameter("riskCategory", riskCategory);

				List<String> possibleOutcomes = query.list();
				for (String outcome : possibleOutcomes) {
					if (outcome != null) {
						outcomesSet.add(outcome);
					} else {
						logger.info("Possible outcome is null, skipping...");
					}
				}

			}
		} catch (Exception e) {
			logger.info("Error retrieving possible outcomes: " + e.getMessage());
			e.printStackTrace();
		} finally {
			session.close();
		}

		return new ArrayList<>(outcomesSet);
	}

	@Override
	public List<String> getPossibleOutcomesByTrait2(List<Map<String, Object>> traits) {
		Set<String> outcomesSet = new HashSet<>();
		Session session = sessionFactory.openSession();

		try {
			int traitCount = traits != null ? traits.size() : 0;

			if (traitCount == 0) {
				return new ArrayList<>(outcomesSet);
			}

			for (Map<String, Object> traitMap : traits) {
				String trait = (String) traitMap.get("traits");
				String riskCategory = (String) traitMap.get("risk_category");

				if (trait == null || trait.trim().isEmpty()) {
					logger.info("Trait type is null or empty, skipping...");
					continue;
				}

				if (riskCategory == null || riskCategory.trim().isEmpty()) {
					logger.info("Risk category is null or empty, skipping...");
					continue;
				}

				String sql = "SELECT possible_outcome FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE traits = :traitType AND risk_category = :riskCategory "
						+ "AND Enable = 1 AND category = 'Macronutrient Benefit'";
				System.out.println("Generated SQL for trait: " + sql);

				Query query = session.createSQLQuery(sql);
				query.setParameter("traitType", trait);
				query.setParameter("riskCategory", riskCategory);

				List<String> possibleOutcomes = query.list();
				for (String outcome : possibleOutcomes) {
					if (outcome != null) {
						outcomesSet.add(outcome);
					} else {
						logger.info("Possible outcome is null, skipping...");
					}
				}
			}
		} catch (Exception e) {
			logger.info("Error retrieving possible outcomes: " + e.getMessage());
			e.printStackTrace();
		} finally {
			session.close();
		}

		return new ArrayList<>(outcomesSet);
	}

	@Override
	public List<String> getPossibleOutcomesByTrait3(List<Map<String, Object>> traits) {
		Set<String> outcomesSet = new HashSet<>();
		Session session = sessionFactory.openSession();

		try {
			int traitCount = traits != null ? traits.size() : 0;

			if (traitCount == 0) {
				return new ArrayList<>(outcomesSet); // Return empty if no traits are provided
			}

			for (Map<String, Object> traitMap : traits) {
				String trait = (String) traitMap.get("traits");
				String riskCategory = (String) traitMap.get("risk_category");

				if (trait == null || trait.trim().isEmpty()) {
					logger.info("Trait type is null or empty, skipping...");
					continue;
				}

				if (riskCategory == null || riskCategory.trim().isEmpty()) {
					logger.info("Risk category is null or empty, skipping...");
					continue;
				}

				String sql = "SELECT possible_outcome FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE traits = :traitType AND risk_category = :riskCategory "
						+ "AND Enable = 1 AND category = 'Micronutrient Risk'";
				System.out.println("Generated SQL for trait: " + sql);

				Query query = session.createSQLQuery(sql);
				query.setParameter("traitType", trait);
				query.setParameter("riskCategory", riskCategory);

				List<String> possibleOutcomes = query.list();
				for (String outcome : possibleOutcomes) {
					if (outcome != null) {
						outcomesSet.add(outcome);
					} else {
						logger.info("Possible outcome is null, skipping...");
					}
				}

				logger.info("Possible outcomes for trait '" + trait + "' with risk category '" + riskCategory + "': "
						+ possibleOutcomes);
			}
		} catch (Exception e) {
			logger.info("Error retrieving possible outcomes: " + e.getMessage());
			e.printStackTrace();
		} finally {
			session.close();
		}

		return new ArrayList<>(outcomesSet);
	}

	@Override
	public List<String> getPossibleOutcomesByTrait4(List<Map<String, Object>> traits) {
		Set<String> outcomesSet = new HashSet<>();
		Session session = sessionFactory.openSession();

		try {
			int traitCount = traits != null ? traits.size() : 0;

			if (traitCount == 0) {
				return new ArrayList<>(outcomesSet); // Return empty if no traits are provided
			}

			for (Map<String, Object> traitMap : traits) {
				String trait = (String) traitMap.get("traits");
				String riskCategory = (String) traitMap.get("risk_category");

				if (trait == null || trait.trim().isEmpty()) {
					logger.info("Trait type is null or empty, skipping...");
					continue;
				}

				if (riskCategory == null || riskCategory.trim().isEmpty()) {
					logger.info("Risk category is null or empty, skipping...");
					continue;
				}

				String sql = "SELECT possible_outcome FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE traits = :traitType AND risk_category = :riskCategory "
						+ "AND Enable = 1 AND category = 'Habits and Allergy'";

				Query query = session.createSQLQuery(sql);
				query.setParameter("traitType", trait);
				query.setParameter("riskCategory", riskCategory);

				List<String> possibleOutcomes = query.list();
				for (String outcome : possibleOutcomes) {
					if (outcome != null) {
						outcomesSet.add(outcome);
					} else {
						logger.info("Possible outcome is null, skipping...");
					}
				}

				logger.info("Possible outcomes for trait '" + trait + "' with risk category '" + riskCategory + "': "
						+ possibleOutcomes);
			}
		} catch (Exception e) {
			System.err.println("Error retrieving possible outcomes: " + e.getMessage());
			e.printStackTrace();
		} finally {
			session.close();
		}

		return new ArrayList<>(outcomesSet);
	}

	@Override
	public List<String> getPossibleOutcomesByTrait5(List<Map<String, Object>> traits) {
		Set<String> outcomesSet = new HashSet<>();
		Session session = sessionFactory.openSession();

		try {
			int traitCount = traits != null ? traits.size() : 0;

			if (traitCount == 0) {
				return new ArrayList<>(outcomesSet);
			}

			for (Map<String, Object> traitMap : traits) {
				String trait = (String) traitMap.get("traits");
				String riskCategory = (String) traitMap.get("risk_category");

				if (trait == null || trait.trim().isEmpty()) {
					logger.info("Trait type is null or empty, skipping...");
					continue;
				}

				if (riskCategory == null || riskCategory.trim().isEmpty()) {
					logger.info("Risk category is null or empty, skipping...");
					continue;
				}

				String sql = "SELECT possible_outcome FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE traits = :traitType AND risk_category = :riskCategory "
						+ "AND Enable = 1 AND category = 'Nutritional Benefit'";
				System.out.println("Generated SQL for trait: " + sql);

				Query query = session.createSQLQuery(sql);
				query.setParameter("traitType", trait);
				query.setParameter("riskCategory", riskCategory);

				List<String> possibleOutcomes = query.list();
				for (String outcome : possibleOutcomes) {
					if (outcome != null) {
						outcomesSet.add(outcome);
					} else {
						logger.info("Possible outcome is null, skipping...");
					}
				}

				logger.info("Possible outcomes for trait '" + trait + "' with risk category '" + riskCategory + "': "
						+ possibleOutcomes);
			}
		} catch (Exception e) {
			logger.info("Error retrieving possible outcomes: " + e.getMessage());
			e.printStackTrace();
		} finally {
			session.close();
		}

		return new ArrayList<>(outcomesSet);
	}

	@Override
	public boolean saveHabitDetails(String beneficary_id, String habitData, String version_type) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();

		Session session = null;
		Transaction transaction = null;

		try {

			JSONArray jsonArray = parseNutritionData(habitData);

			session = sessionFactory.openSession();
			transaction = session.beginTransaction();

			for (int i = 0; i < jsonArray.length(); i++) {
				JSONObject jsonObject = jsonArray.getJSONObject(i);

				IhpGeneHabitDetails habitDetails = new IhpGeneHabitDetails();
				habitDetails.setBeneficary_id(beneficary_id);
				habitDetails.setVersion_type(version_type);
				habitDetails.setTraits(jsonObject.optString("traits", ""));

				String recommendation = jsonObject.getString("recommendation");
				System.out.println("recommendation=" + recommendation);
				habitDetails.setRecommendation(recommendation);

				habitDetails.setCreated_by(username);
				habitDetails.setCreation_date(new Date());
				habitDetails.setModified_date(new Date());

				session.save(habitDetails);
			}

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

	@Override
	public boolean saveFitnessDetails(String beneficary_id, String fitnessData, String version_type) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();

		Session session = null;
		Transaction transaction = null;

		try {

			JSONArray jsonArray = parseNutritionData(fitnessData);

			session = sessionFactory.openSession();
			transaction = session.beginTransaction();

			for (int i = 0; i < jsonArray.length(); i++) {
				JSONObject jsonObject = jsonArray.getJSONObject(i);

				IhpGeneFitnessHistory fitnessDetails = new IhpGeneFitnessHistory();
				fitnessDetails.setBeneficary_id(beneficary_id);
				fitnessDetails.setVersion_type(version_type);
				fitnessDetails.setBenefits_with_exercise(jsonObject.optString("benefitsWithExercise", ""));
				fitnessDetails.setPower_vs_endurance(jsonObject.optString("powerVsEndurance", ""));
				fitnessDetails.setRecommendations(jsonObject.optString("recommendations", ""));
				fitnessDetails.setFitness_risk(jsonObject.optString("fitnessRisk", ""));
				fitnessDetails.setFitness_risk_plan(jsonObject.optString("fitnessRiskPlan", ""));
				fitnessDetails.setSuggested_exercise_plan(jsonObject.optString("suggestedExercisePlan", ""));
				fitnessDetails.setPhysical_activity_profile(jsonObject.optString("physicalActivityProfile", ""));
				fitnessDetails.setNumber_of_days_week_exercise(jsonObject.optInt("numberOfDays", 0));
				fitnessDetails.setCurrent_type_of_exercises(jsonObject.optString("currentExercises", ""));
				fitnessDetails.setCreated_by(username);
				fitnessDetails.setCreation_date(new Date());
				fitnessDetails.setModified_date(new Date());

				session.save(fitnessDetails);
			}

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

	@Override
	public boolean saveHealthDetails(String beneficary_id, String healthData, String version_type) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();

		Session session = null;
		Transaction transaction = null;

		try {

			JSONObject jsonObject = new JSONObject(healthData);
			JSONArray diseases = jsonObject.getJSONArray("diseases");
			JSONArray recommendedTests = jsonObject.getJSONArray("recommendedTests");
			String consultation = jsonObject.optString("consultation", "");
			String packageName = jsonObject.optString("package", "");

			session = sessionFactory.openSession();
			transaction = session.beginTransaction();

			for (int i = 0; i < diseases.length(); i++) {
				IhpGeneHealthDetails healthDetails = new IhpGeneHealthDetails();
				healthDetails.setBeneficary_id(beneficary_id);
				healthDetails.setVersion_type(version_type);
				healthDetails.setDisease(diseases.getString(i));
				healthDetails.setRecommended_test(recommendedTests.join(", "));
				healthDetails.setConsultation(consultation);
				healthDetails.setPackages(packageName);

				healthDetails.setCreated_by(username);
				healthDetails.setCreation_date(new Date());
				healthDetails.setModified_date(new Date());

				session.save(healthDetails);
			}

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

	@Override
	public boolean saveAdditionalRemark(String beneficary_id, String additional_remarks, String version_type) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();

		Session session = null;
		Transaction transaction = null;

		try {

			session = sessionFactory.openSession();
			transaction = session.beginTransaction();

			IhpGeneAdditionalRemark additionalRemark = new IhpGeneAdditionalRemark();
			additionalRemark.setBeneficary_id(beneficary_id);
			additionalRemark.setVersion_type(version_type);
			additionalRemark.setAdditional_remark(additional_remarks);
			additionalRemark.setCreated_by(username);
			additionalRemark.setCreation_date(new Date());
			additionalRemark.setModified_date(new Date());

			session.save(additionalRemark);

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

	@Override
	public boolean saveSummaryDetails(String beneficary_id, String version_type) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();

		Session session = null;
		Transaction transaction = null;

		try {

			session = sessionFactory.openSession();
			transaction = session.beginTransaction();

			GeneCounselingSummaryReportDataPojo summaryData = new GeneCounselingSummaryReportDataPojo();
			summaryData.setBeneficary_id(beneficary_id);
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

	@Override
	public int deleteSummaryDetails(String beneficiary_id, String version_type) {
		Session session = sessionFactory.openSession();
		Transaction transaction = null;
		int result = 0;

		try {
			transaction = session.beginTransaction();

			Query query = session.createSQLQuery("DELETE FROM IHP_GENE_COUNS_SUMMARY_DATA WHERE BENEFICARY_ID='"
					+ beneficiary_id.toString() + "' AND REPORT_VERSION='" + version_type + "'");
			result = query.executeUpdate();
			session.flush();
			transaction.commit();

			if (result > 0) {
				// System.out.println("deleted.... ");
			} else {
				// System.out.println("No records found to delete.");
			}
		} catch (Exception e) {
			if (transaction != null) {
				transaction.rollback();
			}

		} finally {
			session.close();
		}
		return result;

	}

	@Override
	public int deleteClinicalHistory(String beneficary_id, String version_type) {
		Session session = sessionFactory.openSession();
		Transaction transaction = null;
		int result = 0;

		try {
			transaction = session.beginTransaction();

			Query query = session.createSQLQuery("DELETE FROM IHP_GENE_CLINICAL_HISTORY WHERE BENEFICARY_ID='"
					+ beneficary_id.toString() + "' AND VERSION_TYPE='" + version_type + "'");
			result = query.executeUpdate();
			session.flush();
			transaction.commit();

			if (result > 0) {
				// System.out.println("deleted.... ");
			} else {
				// System.out.println("No records found to delete.");
			}
		} catch (Exception e) {
			if (transaction != null) {
				transaction.rollback();
			}

		} finally {
			session.close();
		}
		return result;
	}

	@Override
	public int deleteFamilyHistory(String beneficary_id, String version_type) {
		Session session = sessionFactory.openSession();
		Transaction transaction = null;
		int result = 0;

		try {
			transaction = session.beginTransaction();

			Query query = session.createSQLQuery("DELETE FROM IHP_GENE_FAMILY_HISTORY WHERE BENEFICARY_ID='"
					+ beneficary_id.toString() + "' AND VERSION_TYPE='" + version_type + "'");
			result = query.executeUpdate();
			session.flush();
			transaction.commit();

			if (result > 0) {
				// System.out.println("deleted.... ");
			} else {
				// System.out.println("No records found to delete.");
			}
		} catch (Exception e) {
			if (transaction != null) {
				transaction.rollback();
			}

		} finally {
			session.close();
		}
		return result;
	}

	@Override
	public int deletePersonalDetails(String beneficary_id, String version_type) {
		Session session = sessionFactory.openSession();
		Transaction transaction = null;
		int result = 0;

		try {
			transaction = session.beginTransaction();

			Query query = session.createSQLQuery("DELETE FROM IHP_GENE_PERSONAL_DETAILS WHERE BENEFICARY_ID='"
					+ beneficary_id.toString() + "' AND VERSION_TYPE='" + version_type + "'");
			result = query.executeUpdate();
			session.flush();
			transaction.commit();

			if (result > 0) {
				// System.out.println("deleted.... ");
			} else {
				// System.out.println("No records found to delete.");
			}
		} catch (Exception e) {
			if (transaction != null) {
				transaction.rollback();
			}

		} finally {
			session.close();
		}
		return result;
	}

	@Override
	public int deleteNutritionDetails(String beneficary_id, String version_type) {
		Session session = sessionFactory.openSession();
		Transaction transaction = null;
		int result = 0;

		try {
			transaction = session.beginTransaction();
			Query query = session.createSQLQuery("DELETE FROM IHP_GENE_NUTRITION_HISTORY WHERE BENEFICARY_ID='"
					+ beneficary_id.toString() + "' AND VERSION_TYPE='" + version_type + "'");
			result = query.executeUpdate();
			session.flush();
			transaction.commit();

			if (result > 0) {
				// System.out.println("deleted.... ");
			} else {
				// System.out.println("No records found to delete.");
			}
		} catch (Exception e) {
			if (transaction != null) {
				transaction.rollback();
			}

		} finally {
			session.close();
		}
		return result;
	}

	@Override
	public int deleteMicronutrientDetails(String beneficary_id, String version_type) {
		Session session = sessionFactory.openSession();
		Transaction transaction = null;
		int result = 0;

		try {
			transaction = session.beginTransaction();

			Query query = session.createSQLQuery("DELETE FROM IHP_GENE_MICRNUTRIENT_HISTORY WHERE BENEFICARY_ID='"
					+ beneficary_id.toString() + "' AND VERSION_TYPE='" + version_type + "'");
			result = query.executeUpdate();
			session.flush();
			transaction.commit();

			if (result > 0) {
				// System.out.println("deleted.... ");
			} else {
				// System.out.println("No records found to delete.");
			}
		} catch (Exception e) {
			if (transaction != null) {
				transaction.rollback();
			}

		} finally {
			session.close();
		}
		return result;
	}

	@Override
	public int deleteHabitDetails(String beneficary_id, String version_type) {
		Session session = sessionFactory.openSession();
		Transaction transaction = null;
		int result = 0;

		try {
			transaction = session.beginTransaction();

			Query query = session.createSQLQuery("DELETE FROM IHP_GENE_HABIT_DETAILS WHERE BENEFICARY_ID='"
					+ beneficary_id.toString() + "' AND VERSION_TYPE='" + version_type + "'");
			result = query.executeUpdate();
			session.flush();
			transaction.commit();

			if (result > 0) {
				// System.out.println("deleted.... ");
			} else {
				// System.out.println("No records found to delete.");
			}
		} catch (Exception e) {
			if (transaction != null) {
				transaction.rollback();
			}

		} finally {
			session.close();
		}
		return result;
	}

	@Override
	public int deleteFitnessDetails(String beneficary_id, String version_type) {
		Session session = sessionFactory.openSession();
		Transaction transaction = null;
		int result = 0;

		try {
			transaction = session.beginTransaction();

			Query query = session.createSQLQuery("DELETE FROM IHP_GENE_FITNESS_HISTORY WHERE BENEFICARY_ID='"
					+ beneficary_id.toString() + "' AND VERSION_TYPE='" + version_type + "'");
			result = query.executeUpdate();
			session.flush();
			transaction.commit();

			if (result > 0) {
				// System.out.println("deleted.... ");
			} else {
				// System.out.println("No records found to delete.");
			}
		} catch (Exception e) {
			if (transaction != null) {
				transaction.rollback();
			}

		} finally {
			session.close();
		}
		return result;
	}

	@Override
	public int deleteHealthDetails(String beneficary_id, String version_type) {
		Session session = sessionFactory.openSession();
		Transaction transaction = null;
		int result = 0;

		try {
			transaction = session.beginTransaction();

			Query query = session.createSQLQuery("DELETE FROM IHP_GENE_HEALTH_DETAILS WHERE BENEFICARY_ID='"
					+ beneficary_id.toString() + "' AND VERSION_TYPE='" + version_type + "'");
			result = query.executeUpdate();
			session.flush();
			transaction.commit();

			if (result > 0) {
				// System.out.println("deleted.... ");
			} else {
				// System.out.println("No records found to delete.");
			}
		} catch (Exception e) {
			if (transaction != null) {
				transaction.rollback();
			}

		} finally {
			session.close();
		}
		return result;
	}

	@Override
	public int deleteAdditionalRemark(String beneficary_id, String version_type) {
		Session session = sessionFactory.openSession();
		Transaction transaction = null;
		int result = 0;

		try {
			transaction = session.beginTransaction();

			Query query = session.createSQLQuery("DELETE FROM IHP_GENE_ADDITIONAL_REMARK WHERE BENEFICARY_ID='"
					+ beneficary_id.toString() + "' AND VERSION_TYPE='" + version_type + "'");
			result = query.executeUpdate();
			session.flush();
			transaction.commit();

			if (result > 0) {
				// System.out.println("deleted.... ");
			} else {
				// System.out.println("No records found to delete.");
			}
		} catch (Exception e) {
			if (transaction != null) {
				transaction.rollback();
			}

		} finally {
			session.close();
		}
		return result;
	}

	@Override
	public String getBMI_TYPE(String beneficary_id) {
		Session sessionobj = null;
		Transaction tx = null;
		String bmiType = null;

		try {
			sessionobj = sessionFactory.openSession();
			tx = sessionobj.beginTransaction();

			String sql = "SELECT DISTINCT BMI_TYPE FROM IHP_GENE_NUTRI_RESULT_2 WHERE BENEFICARY_ID = :beneficary_id";
			Query query = sessionobj.createSQLQuery(sql);
			query.setParameter("beneficary_id", beneficary_id);

			bmiType = (String) query.uniqueResult();

			tx.commit();
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
		} finally {
			if (sessionobj != null) {
				sessionobj.close();
			}
		}
		return bmiType;
	}

	@Override
	public String getRecommendations1(String BMI_TYPE) {

		Session sessionobj = null;
		Transaction tx = null;
		String bMIValue = null;
		String sql = null;

		try {
			sessionobj = sessionFactory.openSession();
			tx = sessionobj.beginTransaction();

			if ("BMI_OVERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_OVERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else if ("BMI_NORMAL".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_NORMAL FROM IHP_NUTRI_SUMMARY_MASTER " + "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else if ("BMI_UNDERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_UNDERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else {
				throw new IllegalArgumentException("Invalid BMI_TYPE: " + BMI_TYPE);
			}

			Query query = sessionobj.createSQLQuery(sql);
			query.setParameter("POSSIBLE_OUTCOME", "Decreased weight gain with exercise");

			bMIValue = (String) query.uniqueResult();

			tx.commit();
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
		} finally {
			if (sessionobj != null) {
				sessionobj.close();
			}
		}
		return bMIValue;
	}

	@Override
	public String getRecommendations2(String BMI_TYPE) {

		Session sessionobj = null;
		Transaction tx = null;
		String bMIValue = null;
		String sql = null;

		try {
			sessionobj = sessionFactory.openSession();
			tx = sessionobj.beginTransaction();

			if ("BMI_OVERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_OVERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else if ("BMI_NORMAL".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_NORMAL FROM IHP_NUTRI_SUMMARY_MASTER " + "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else if ("BMI_UNDERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_UNDERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else {
				throw new IllegalArgumentException("Invalid BMI_TYPE: " + BMI_TYPE);
			}

			Query query = sessionobj.createSQLQuery(sql);
			query.setParameter("POSSIBLE_OUTCOME", "Moderate decrease in BP with exercise");

			bMIValue = (String) query.uniqueResult();

			tx.commit();
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
		} finally {
			if (sessionobj != null) {
				sessionobj.close();
			}
		}
		return bMIValue;
	}

	@Override
	public String getRecommendations3(String BMI_TYPE) {

		Session sessionobj = null;
		Transaction tx = null;
		String bMIValue = null;
		String sql = null;

		try {
			sessionobj = sessionFactory.openSession();
			tx = sessionobj.beginTransaction();

			if ("BMI_OVERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_OVERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else if ("BMI_NORMAL".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_NORMAL FROM IHP_NUTRI_SUMMARY_MASTER " + "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else if ("BMI_UNDERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_UNDERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else {
				throw new IllegalArgumentException("Invalid BMI_TYPE: " + BMI_TYPE);
			}

			Query query = sessionobj.createSQLQuery(sql);
			query.setParameter("POSSIBLE_OUTCOME", "Enhanced insulin sensitivity with exercise" + "");

			bMIValue = (String) query.uniqueResult();

			tx.commit();
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
		} finally {
			if (sessionobj != null) {
				sessionobj.close();
			}
		}
		return bMIValue;
	}

	@Override
	public String getRecommendations4(String BMI_TYPE) {
		Session sessionobj = null;
		Transaction tx = null;
		String bMIValue = null;

		String sql = null;

		try {
			sessionobj = sessionFactory.openSession();
			tx = sessionobj.beginTransaction();

			if ("BMI_OVERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_OVERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else if ("BMI_NORMAL".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_NORMAL FROM IHP_NUTRI_SUMMARY_MASTER " + "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else if ("BMI_UNDERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_UNDERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else {
				throw new IllegalArgumentException("Invalid BMI_TYPE: " + BMI_TYPE);
			}

			Query query = sessionobj.createSQLQuery(sql);
			query.setParameter("POSSIBLE_OUTCOME", "Less increase in HDL level with exercise" + "");

			bMIValue = (String) query.uniqueResult();

			tx.commit();
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
		} finally {
			if (sessionobj != null) {
				sessionobj.close();
			}
		}
		return bMIValue;
	}

	@Override
	public String getRecommendations5(String BMI_TYPE) {
		Session sessionobj = null;
		Transaction tx = null;
		String bMIValue = null;

		String sql = null;

		try {
			sessionobj = sessionFactory.openSession();
			tx = sessionobj.beginTransaction();

			if ("BMI_OVERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_OVERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else if ("BMI_NORMAL".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_NORMAL FROM IHP_NUTRI_SUMMARY_MASTER " + "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else if ("BMI_UNDERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_UNDERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else {
				throw new IllegalArgumentException("Invalid BMI_TYPE: " + BMI_TYPE);
			}

			Query query = sessionobj.createSQLQuery(sql);
			query.setParameter("POSSIBLE_OUTCOME", "Decreased likelihood of high hand grip strength" + "");

			bMIValue = (String) query.uniqueResult();

			tx.commit();
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
		} finally {
			if (sessionobj != null) {
				sessionobj.close();
			}
		}
		return bMIValue;
	}

	@Override
	public String getRecommendations6(String BMI_TYPE) {
		Session sessionobj = null;
		Transaction tx = null;
		String bMIValue = null;

		String sql = null;

		try {
			sessionobj = sessionFactory.openSession();
			tx = sessionobj.beginTransaction();

			if ("BMI_OVERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_OVERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else if ("BMI_NORMAL".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_NORMAL FROM IHP_NUTRI_SUMMARY_MASTER " + "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else if ("BMI_UNDERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_UNDERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else {
				throw new IllegalArgumentException("Invalid BMI_TYPE: " + BMI_TYPE);
			}

			Query query = sessionobj.createSQLQuery(sql);
			query.setParameter("POSSIBLE_OUTCOME", "Less likelihood of Achilles Tendinopathy" + "" + "");

			bMIValue = (String) query.uniqueResult();

			tx.commit();
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
		} finally {
			if (sessionobj != null) {
				sessionobj.close();
			}
		}
		return bMIValue;
	}

	@Override
	public String getRecommendations7(String BMI_TYPE) {
		Session sessionobj = null;
		Transaction tx = null;
		String bMIValue = null;

		String sql = null;

		try {
			sessionobj = sessionFactory.openSession();
			tx = sessionobj.beginTransaction();

			if ("BMI_OVERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_OVERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else if ("BMI_NORMAL".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_NORMAL FROM IHP_NUTRI_SUMMARY_MASTER " + "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else if ("BMI_UNDERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_UNDERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else {
				throw new IllegalArgumentException("Invalid BMI_TYPE: " + BMI_TYPE);
			}

			Query query = sessionobj.createSQLQuery(sql);
			query.setParameter("POSSIBLE_OUTCOME", "Likelihood of low aerobic capacity" + "" + "");

			bMIValue = (String) query.uniqueResult();

			tx.commit();
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
		} finally {
			if (sessionobj != null) {
				sessionobj.close();
			}
		}
		return bMIValue;
	}

	@Override
	public String getRecommendations8(String BMI_TYPE) {
		Session sessionobj = null;
		Transaction tx = null;
		String bMIValue = null;

		String sql = null;

		try {
			sessionobj = sessionFactory.openSession();
			tx = sessionobj.beginTransaction();

			if ("BMI_OVERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_OVERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else if ("BMI_NORMAL".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_NORMAL FROM IHP_NUTRI_SUMMARY_MASTER " + "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else if ("BMI_UNDERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_UNDERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else {
				throw new IllegalArgumentException("Invalid BMI_TYPE: " + BMI_TYPE);
			}

			Query query = sessionobj.createSQLQuery(sql);
			query.setParameter("POSSIBLE_OUTCOME", "Likely to perform average in power based activities" + "" + "");
			bMIValue = (String) query.uniqueResult();

			tx.commit();
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
		} finally {
			if (sessionobj != null) {
				sessionobj.close();
			}
		}
		return bMIValue;
	}

	@Override
	public String getRecommendations9(String BMI_TYPE) {
		Session sessionobj = null;
		Transaction tx = null;
		String bMIValue = null;

		String sql = null;

		try {
			sessionobj = sessionFactory.openSession();
			tx = sessionobj.beginTransaction();

			if ("BMI_OVERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_OVERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else if ("BMI_NORMAL".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_NORMAL FROM IHP_NUTRI_SUMMARY_MASTER " + "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else if ("BMI_UNDERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_UNDERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE POSSIBLE_OUTCOME = :POSSIBLE_OUTCOME";
			} else {
				throw new IllegalArgumentException("Invalid BMI_TYPE: " + BMI_TYPE);
			}

			Query query = sessionobj.createSQLQuery(sql);
			query.setParameter("POSSIBLE_OUTCOME", "Likely to perform better in endurance based activities" + "" + "");

			bMIValue = (String) query.uniqueResult();

			tx.commit();
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
		} finally {
			if (sessionobj != null) {
				sessionobj.close();
			}
		}
		return bMIValue;
	}

	@Override
	public String getTraitRiskCategoryforPostExercise(String beneficary_id) {
		Session sessionobj = null;
		Transaction tx = null;
		String RISK_CATEGORY = null;

		try {
			sessionobj = sessionFactory.openSession();
			tx = sessionobj.beginTransaction();

			String sql = "SELECT RISK_CATEGORY FROM IHP_GENE_NUTRI_RESULT_2 "
					+ "WHERE beneficary_id = :beneficary_id AND TRAITS = :TRAITS";

			Query query = sessionobj.createSQLQuery(sql);
			query.setParameter("beneficary_id", beneficary_id);
			query.setParameter("TRAITS", "Post-Exercise Recovery");

			RISK_CATEGORY = (String) query.uniqueResult();

			tx.commit();
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
		} finally {
			if (sessionobj != null) {
				sessionobj.close();
			}
		}
		return RISK_CATEGORY;
	}

	@Override
	public String getFitnessRiskPlan1(String BMI_TYPE, String beneficary_id) {
		Session sessionobj = null;
		Transaction tx = null;
		String bMIValue = null;
		String sql = null;

		try {
			sessionobj = sessionFactory.openSession();
			tx = sessionobj.beginTransaction();

			String RISK_CATEGORY1 = getTraitRiskCategoryforPostExercise(beneficary_id);
			System.out.println("RISK_CATEGORY1=" + RISK_CATEGORY1);

			if ("BMI_OVERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_OVERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE TRAITS = :TRAITS AND ENABLE = 1 AND RISK_CATEGORY = :RISK_CATEGORY";
			} else if ("BMI_NORMAL".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_NORMAL FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE TRAITS = :TRAITS AND ENABLE = 1 AND RISK_CATEGORY = :RISK_CATEGORY";
			} else if ("BMI_UNDERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_UNDERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE TRAITS = :TRAITS AND ENABLE = 1 AND RISK_CATEGORY = :RISK_CATEGORY";
			} else {
				throw new IllegalArgumentException("Invalid BMI_TYPE: " + BMI_TYPE);
			}

			Query query = sessionobj.createSQLQuery(sql);
			query.setParameter("TRAITS", "Post-Exercise Recovery");
			query.setParameter("RISK_CATEGORY", RISK_CATEGORY1);

			bMIValue = (String) query.uniqueResult();

			tx.commit();
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
		} finally {
			if (sessionobj != null) {
				sessionobj.close();
			}
		}
		return bMIValue;
	}

	@Override
	public String getTraitRiskCategoryforLikelihoodofInjury(String beneficary_id) {
		Session sessionobj = null;
		Transaction tx = null;
		String RISK_CATEGORY = null;

		try {
			sessionobj = sessionFactory.openSession();
			tx = sessionobj.beginTransaction();

			String sql = "SELECT RISK_CATEGORY FROM IHP_GENE_NUTRI_RESULT_2 "
					+ "WHERE beneficary_id = :beneficary_id AND TRAITS = :TRAITS";

			Query query = sessionobj.createSQLQuery(sql);
			query.setParameter("beneficary_id", beneficary_id);
			query.setParameter("TRAITS", "Likelihood of Injury");

			RISK_CATEGORY = (String) query.uniqueResult();

			tx.commit();
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
		} finally {
			if (sessionobj != null) {
				sessionobj.close();
			}
		}
		return RISK_CATEGORY;
	}

	@Override
	public String getFitnessRiskPlan2(String BMI_TYPE, String beneficary_id) {
		Session sessionobj = null;
		Transaction tx = null;
		String bMIValue = null;
		String sql = null;

		try {
			sessionobj = sessionFactory.openSession();
			tx = sessionobj.beginTransaction();

			String RISK_CATEGORY2 = getTraitRiskCategoryforLikelihoodofInjury(beneficary_id);

			if ("BMI_OVERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_OVERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE TRAITS = :TRAITS AND ENABLE = 1 AND RISK_CATEGORY = :RISK_CATEGORY";
			} else if ("BMI_NORMAL".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_NORMAL FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE TRAITS = :TRAITS AND ENABLE = 1 AND RISK_CATEGORY = :RISK_CATEGORY";
			} else if ("BMI_UNDERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_UNDERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE TRAITS = :TRAITS AND ENABLE = 1 AND RISK_CATEGORY = :RISK_CATEGORY";
			} else {
				throw new IllegalArgumentException("Invalid BMI_TYPE: " + BMI_TYPE);
			}

			Query query = sessionobj.createSQLQuery(sql);
			query.setParameter("TRAITS", "Likelihood of Injury");
			query.setParameter("RISK_CATEGORY", RISK_CATEGORY2);

			bMIValue = (String) query.uniqueResult();

			tx.commit();
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
		} finally {
			if (sessionobj != null) {
				sessionobj.close();
			}
		}
		return bMIValue;
	}

	@Override
	public String getFitnessRiskPlan3(String BMI_TYPE, String beneficary_id) {
		Session sessionobj = null;
		Transaction tx = null;
		String bMIValue = null;
		String sql = null;

		try {
			sessionobj = sessionFactory.openSession();
			tx = sessionobj.beginTransaction();

			String RISK_CATEGORY3 = getTraitRiskCategoryforResponsetoPain(beneficary_id);

			if ("BMI_OVERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_OVERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE TRAITS = :TRAITS AND ENABLE = 1 AND RISK_CATEGORY = :RISK_CATEGORY";
			} else if ("BMI_NORMAL".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_NORMAL FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE TRAITS = :TRAITS AND ENABLE = 1 AND RISK_CATEGORY = :RISK_CATEGORY";
			} else if ("BMI_UNDERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_UNDERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE TRAITS = :TRAITS AND ENABLE = 1 AND RISK_CATEGORY = :RISK_CATEGORY";
			} else {
				throw new IllegalArgumentException("Invalid BMI_TYPE: " + BMI_TYPE);
			}

			Query query = sessionobj.createSQLQuery(sql);
			query.setParameter("TRAITS", "Response to Pain");
			query.setParameter("RISK_CATEGORY", RISK_CATEGORY3);

			bMIValue = (String) query.uniqueResult();

			tx.commit();
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
		} finally {
			if (sessionobj != null) {
				sessionobj.close();
			}
		}
		return bMIValue;
	}

	@Override
	public String getFitnessRiskPlan4(String BMI_TYPE, String beneficary_id) {
		Session sessionobj = null;
		Transaction tx = null;
		String bMIValue = null;
		String sql = null;

		try {
			sessionobj = sessionFactory.openSession();
			tx = sessionobj.beginTransaction();

			String RISK_CATEGORY4 = getTraitRiskCategoryforAchillesTendenopathy(beneficary_id);

			if ("BMI_OVERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_OVERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE TRAITS = :TRAITS AND ENABLE = 1 AND RISK_CATEGORY = :RISK_CATEGORY";
			} else if ("BMI_NORMAL".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_NORMAL FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE TRAITS = :TRAITS AND ENABLE = 1 AND RISK_CATEGORY = :RISK_CATEGORY";
			} else if ("BMI_UNDERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_UNDERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE TRAITS = :TRAITS AND ENABLE = 1 AND RISK_CATEGORY = :RISK_CATEGORY";
			} else {
				throw new IllegalArgumentException("Invalid BMI_TYPE: " + BMI_TYPE);
			}

			Query query = sessionobj.createSQLQuery(sql);
			query.setParameter("TRAITS", "Achilles Tendenopathy");
			query.setParameter("RISK_CATEGORY", RISK_CATEGORY4);

			bMIValue = (String) query.uniqueResult();

			tx.commit();
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
		} finally {
			if (sessionobj != null) {
				sessionobj.close();
			}
		}
		return bMIValue;
	}

	@Override
	public String getFitnessRiskPlan5(String BMI_TYPE, String beneficary_id) {
		Session sessionobj = null;
		Transaction tx = null;
		String bMIValue = null;
		String sql = null;

		try {
			sessionobj = sessionFactory.openSession();
			tx = sessionobj.beginTransaction();

			String RISK_CATEGORY5 = getTraitRiskCategoryforMotivationtoExercise(beneficary_id);

			if ("BMI_OVERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_OVERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE TRAITS = :TRAITS AND ENABLE = 1 AND RISK_CATEGORY = :RISK_CATEGORY";
			} else if ("BMI_NORMAL".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_NORMAL FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE TRAITS = :TRAITS AND ENABLE = 1 AND RISK_CATEGORY = :RISK_CATEGORY";
			} else if ("BMI_UNDERWEIGHT".equalsIgnoreCase(BMI_TYPE)) {
				sql = "SELECT BMI_UNDERWEIGHT FROM IHP_NUTRI_SUMMARY_MASTER "
						+ "WHERE TRAITS = :TRAITS AND ENABLE = 1 AND RISK_CATEGORY = :RISK_CATEGORY";
			} else {
				throw new IllegalArgumentException("Invalid BMI_TYPE: " + BMI_TYPE);
			}

			Query query = sessionobj.createSQLQuery(sql);
			query.setParameter("TRAITS", "Motivation to Exercise");
			query.setParameter("RISK_CATEGORY", RISK_CATEGORY5);

			bMIValue = (String) query.uniqueResult();

			tx.commit();
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
		} finally {
			if (sessionobj != null) {
				sessionobj.close();
			}
		}
		return bMIValue;
	}

	@Override
	public String getTraitRiskCategoryforResponsetoPain(String beneficary_id) {
		Session sessionobj = null;
		Transaction tx = null;
		String RISK_CATEGORY = null;

		try {
			sessionobj = sessionFactory.openSession();
			tx = sessionobj.beginTransaction();

			String sql = "SELECT RISK_CATEGORY FROM IHP_GENE_NUTRI_RESULT_2 "
					+ "WHERE beneficary_id = :beneficary_id AND TRAITS = :TRAITS";

			Query query = sessionobj.createSQLQuery(sql);
			query.setParameter("beneficary_id", beneficary_id);
			query.setParameter("TRAITS", "Response to Pain");

			RISK_CATEGORY = (String) query.uniqueResult();

			tx.commit();
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
		} finally {
			if (sessionobj != null) {
				sessionobj.close();
			}
		}
		return RISK_CATEGORY;
	}

	@Override
	public String getTraitRiskCategoryforAchillesTendenopathy(String beneficary_id) {
		Session sessionobj = null;
		Transaction tx = null;
		String RISK_CATEGORY = null;

		try {
			sessionobj = sessionFactory.openSession();
			tx = sessionobj.beginTransaction();

			String sql = "SELECT RISK_CATEGORY FROM IHP_GENE_NUTRI_RESULT_2 "
					+ "WHERE beneficary_id = :beneficary_id AND TRAITS = :TRAITS";

			Query query = sessionobj.createSQLQuery(sql);
			query.setParameter("beneficary_id", beneficary_id);
			query.setParameter("TRAITS", "Achilles Tendenopathy");
			RISK_CATEGORY = (String) query.uniqueResult();

			tx.commit();
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
		} finally {
			if (sessionobj != null) {
				sessionobj.close();
			}
		}
		return RISK_CATEGORY;
	}

	@Override
	public String getTraitRiskCategoryforMotivationtoExercise(String beneficary_id) {
		Session sessionobj = null;
		Transaction tx = null;
		String RISK_CATEGORY = null;

		try {
			sessionobj = sessionFactory.openSession();
			tx = sessionobj.beginTransaction();

			String sql = "SELECT RISK_CATEGORY FROM IHP_GENE_NUTRI_RESULT_2 "
					+ "WHERE beneficary_id = :beneficary_id AND TRAITS = :TRAITS";

			Query query = sessionobj.createSQLQuery(sql);
			query.setParameter("beneficary_id", beneficary_id);
			query.setParameter("TRAITS", "Motivation to Exercise");

			RISK_CATEGORY = (String) query.uniqueResult();

			tx.commit();
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
		} finally {
			if (sessionobj != null) {
				sessionobj.close();
			}
		}
		return RISK_CATEGORY;
	}

	@Override
	public List<GeneReportDataPojo> getAllBarcodeDataForBulkReportOfUAE(String version_type, String lang) {
		DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		Date date = new Date();
		String todaysdate = dateFormat.format(date);
		List<GeneReportDataPojo> familydata = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.4")) {
			query.append(
					"select DISTINCT BARCODE as BARCODE,LANGUAGE as STATUS,NAME as NAME,REPORT_VERSION as REPORT_VERSION from IHP_GENE_HEALTH_UAE where DATE_OF_DATA_INSERT BETWEEN to_date('01-09-2022 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('30-11-2025 23:59:59', 'dd-mm-yyyy HH24:MI:SS') AND BULK_PERM='Okay' AND REPORT_STATUS is null AND REPORT_VERSION ='"
							+ version_type + "'");
		} else {
			query.append(
					"select DISTINCT BARCODE as BARCODE,LANGUAGE as STATUS,NAME as NAME,REPORT_VERSION as REPORT_VERSION from IHP_GENE_NUTRI_UAE where DATE_OF_DATA_INSERT BETWEEN to_date('01-09-2022 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('30-11-2025 23:59:59', 'dd-mm-yyyy HH24:MI:SS') AND BULK_PERM='Okay' AND REPORT_STATUS is null  AND  REPORT_VERSION ='"
							+ version_type + "'");
		}
		System.out.println(query);
		Query sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
				.addScalar("STATUS", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
				.addScalar("REPORT_VERSION", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		familydata = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return familydata;
	}

	@Override
	public List<GeneReportDataPojo> getListOfGenNutriReportDataForUAE(String barcodeno, String language,
			String version_type) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql;
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.1")
				|| version_type.equalsIgnoreCase("v2.2") || version_type.equalsIgnoreCase("v2.3")
				|| version_type.equalsIgnoreCase("v2.4")) {
			if (version_type.equalsIgnoreCase("v2.1")) {
				query.append("SELECT "
						+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAITS \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",GNRD.POSSIBLE_OUTCOME \"POSSIBLE_OUTCOME\","
						+ "GNSD.INTRODUCTION \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",GNSD.CATEGORIES\"CATEGORIES\",GNSD.SUB_PRI_28PARAM\"SUB_PRI\",GNRD.REPORT_VERSION\"REPORT_VERSION\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK END \"RECOMMENDATION_HIGH_RISK\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.MEANING_OF_HIGH WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.MEANING_OF_MEDIUM WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.MEANING_OF_LOW WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.MEANING_OF_TYPICAL END \"MEANING_OF_HIGH\""
						+ "FROM IHP_GENE_NUTRI_RESULT_2 GNRD "
						+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GNSD ON (GNRD.TRAITS = GNSD.TRAITS) WHERE ");
				query.append("GNRD.BARCODE = '" + barcodeno + "' AND GNRD.REPORT_VERSION = '" + version_type + "'");
			} else {
				if (language.equalsIgnoreCase("Marathi")) {
					query.append("SELECT "
							+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAITS_M \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",IGPO.POSSIBLE_OUTCOME_M \"POSSIBLE_OUTCOME\","
							+ "GNSD.INTRODUCTION_M \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",GNSD.CATEGORIES_M\"CATEGORIES\",GNSD.SUB_PRI\"SUB_PRI\",GNRD.REPORT_VERSION\"REPORT_VERSION\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK_M WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK_M WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK_M WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK_M END \"RECOMMENDATION_HIGH_RISK\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.MEANING_OF_HIGH_M WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.MEANING_OF_MEDIUM_M WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.MEANING_OF_LOW_M WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.MEANING_OF_TYPICAL_M END \"MEANING_OF_HIGH\""
							+ "FROM IHP_GENE_NUTRI_RESULT_2 GNRD "
							+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GNSD ON (GNRD.TRAITS = GNSD.TRAITS)LEFT OUTER JOIN IHP_GENE_POSSIBLE_OUTCOME_2 IGPO ON (GNRD.POSSIBLE_OUTCOME = IGPO.POSSIBLE_OUTCOME) WHERE ");

				} else if (language.equalsIgnoreCase("Hindi")) {
					query.append("SELECT "
							+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAITS_H \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",IGPO.POSSIBLE_OUTCOME_H \"POSSIBLE_OUTCOME\","
							+ "GNSD.INTRODUCTION_H \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",GNSD.CATEGORIES_H\"CATEGORIES\",GNSD.SUB_PRI\"SUB_PRI\",GNRD.REPORT_VERSION\"REPORT_VERSION\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK_H WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK_H WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK_H WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK_H END \"RECOMMENDATION_HIGH_RISK\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.MEANING_OF_HIGH_H WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.MEANING_OF_MEDIUM_H WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.MEANING_OF_LOW_H WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.MEANING_OF_TYPICAL_H END \"MEANING_OF_HIGH\""
							+ "FROM IHP_GENE_NUTRI_RESULT_2 GNRD "
							+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GNSD ON (GNRD.TRAITS = GNSD.TRAITS)LEFT OUTER JOIN IHP_GENE_POSSIBLE_OUTCOME_2 IGPO ON (GNRD.POSSIBLE_OUTCOME = IGPO.POSSIBLE_OUTCOME) WHERE ");

				} else {
					query.append("SELECT "
							+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAITS \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",GNRD.POSSIBLE_OUTCOME \"POSSIBLE_OUTCOME\","
							+ "GNSD.INTRODUCTION \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",GNSD.CATEGORIES\"CATEGORIES\",GNSD.SUB_PRI\"SUB_PRI\",GNRD.REPORT_VERSION\"REPORT_VERSION\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK END \"RECOMMENDATION_HIGH_RISK\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.MEANING_OF_HIGH WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.MEANING_OF_MEDIUM WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.MEANING_OF_LOW WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.MEANING_OF_TYPICAL END \"MEANING_OF_HIGH\""
							+ "FROM IHP_GENE_NUTRI_UAE GNRD "
							+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GNSD ON (GNRD.TRAITS = GNSD.TRAITS) WHERE ");

				}
				query.append("GNRD.BARCODE = '" + barcodeno + "' AND GNRD.REPORT_VERSION = '" + version_type + "'");
			}

			sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
					.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
					.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
					.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
					.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("RISK_CATEGORY", Hibernate.STRING)
					.addScalar("POSSIBLE_OUTCOME", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
					.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("TYPE", Hibernate.STRING)
					.addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
					.addScalar("MEANING_OF_HIGH", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
					.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("REPORT_VERSION", Hibernate.STRING)

					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		} else {
			if (language.equalsIgnoreCase("Marathi")) {
				query.append("SELECT "
						+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAIT \"PHENOTYPE\",GNSD.TRAIT_M \"DISEASE_M\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",IGPO.POSSIBLE_OUTCOME_M\"POSSIBLE_OUTCOME\","
						+ "GNSD.DESCRIPTION_M \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY_M\"SUMMARY\",GNSD.TYPE\"TYPE\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK_M WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK_M WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK_M WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK_M END \"RECOMMENDATION_HIGH_RISK\""
						+ "FROM IHP_GENE_NUTRI_PANEL_RESULT GNRD "
						+ "RIGHT OUTER JOIN IHP_GENE_NUTRI_PANEL_MASTER GNSD ON (GNRD.TRAIT = GNSD.TRAIT) LEFT OUTER JOIN IHP_GENE_POSSIBLE_OUTCOME_DATA IGPO ON (GNRD.POSSIBLE_OUTCOME = IGPO.POSSIBLE_OUTCOME)  WHERE ");
				query.append("GNRD.BARCODE = '" + barcodeno + "' ");
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
						.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
						.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
						.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("DISEASE_M", Hibernate.STRING)
						.addScalar("RISK_CATEGORY", Hibernate.STRING).addScalar("POSSIBLE_OUTCOME", Hibernate.STRING)
						.addScalar("DESCRIPTION", Hibernate.STRING).addScalar("GENE_TESTED", Hibernate.STRING)
						.addScalar("PRIORITY", Hibernate.INTEGER).addScalar("SUMMARY", Hibernate.STRING)
						.addScalar("TYPE", Hibernate.STRING).addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));

			} else if (language.equalsIgnoreCase("Hindi")) {
				query.append("SELECT "
						+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAIT \"PHENOTYPE\",GNSD.TRAIT_H \"DISEASE_M\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",IGPO.POSSIBLE_OUTCOME_H\"POSSIBLE_OUTCOME\","
						+ "GNSD.DESCRIPTION_H \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY_H\"SUMMARY\",GNSD.TYPE\"TYPE\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK_H WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK_H WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK_H WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK_H END \"RECOMMENDATION_HIGH_RISK\""
						+ "FROM IHP_GENE_NUTRI_PANEL_RESULT GNRD "
						+ "RIGHT OUTER JOIN IHP_GENE_NUTRI_PANEL_MASTER GNSD ON (GNRD.TRAIT = GNSD.TRAIT) LEFT OUTER JOIN IHP_GENE_POSSIBLE_OUTCOME_DATA IGPO ON (GNRD.POSSIBLE_OUTCOME = IGPO.POSSIBLE_OUTCOME)  WHERE ");
				query.append("GNRD.BARCODE = '" + barcodeno + "' ");
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
						.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
						.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
						.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("DISEASE_M", Hibernate.STRING)
						.addScalar("RISK_CATEGORY", Hibernate.STRING).addScalar("POSSIBLE_OUTCOME", Hibernate.STRING)
						.addScalar("DESCRIPTION", Hibernate.STRING).addScalar("GENE_TESTED", Hibernate.STRING)
						.addScalar("PRIORITY", Hibernate.INTEGER).addScalar("SUMMARY", Hibernate.STRING)
						.addScalar("TYPE", Hibernate.STRING).addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));

			} else {

				query.append("SELECT "
						+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAIT \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",GNRD.POSSIBLE_OUTCOME \"POSSIBLE_OUTCOME\","
						+ "GNSD.DESCRIPTION \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK END \"RECOMMENDATION_HIGH_RISK\""
						+ "FROM IHP_GENE_NUTRI_PANEL_RESULT GNRD "
						+ "RIGHT OUTER JOIN IHP_GENE_NUTRI_PANEL_MASTER GNSD ON (GNRD.TRAIT = GNSD.TRAIT) WHERE ");
				query.append("GNRD.BARCODE = '" + barcodeno + "'");
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
						.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
						.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
						.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("RISK_CATEGORY", Hibernate.STRING)
						.addScalar("POSSIBLE_OUTCOME", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
						.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
						.addScalar("SUMMARY", Hibernate.STRING).addScalar("TYPE", Hibernate.STRING)
						.addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
			}
		}
		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<GeneReportDataPojo> AllGeneticsData = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return AllGeneticsData;
	}

	@Override
	public List<GeneReportDataPojo> getListOfGeneReportDataForUAE(String barcodeno, String language,
			String version_type) {

		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql = null;
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.1")
				|| version_type.equalsIgnoreCase("v2.2") || version_type.equalsIgnoreCase("v2.3")
				|| version_type.equalsIgnoreCase("v2.4")) {
			if (!(version_type.equalsIgnoreCase("v2.3") || version_type.equalsIgnoreCase("v2.2"))) {
				if (language.equalsIgnoreCase("Marathi")) {
					query.append("SELECT "
							+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.DISEASES_M\"PHENOTYPE\",GHRD.RISK_SCORE \"YOUR_RISK\","
							+ "GHSD.INTRODUCTION_M \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.GENE_VS_ENVIROMENT \"GENE_VS_ENVIROMENT\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES_M\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHSD.INTRINSIC_FACTORS_M\"INTRINSIC_FACTORS\",GHSD.LIFESTYLE_FACTORS_M\"LIFESTYLE_FACTORS\",GHSD.ASSOCIATED_MEDICAL_CONDITION_M\"ASSOCIATED_MEDICAL_CONDITIONS\",GHSD.GENETICS_M\"GENETICS\",GHSD.SIGNS_AND_SYMPTOMS_M\"SIGNS_AND_SYMPTOMS\",GHSD.RECOMMENDED_TESTS_M\"RECOMMENDED_TESTS\",GHRD.MAR_REPORT_LOC\"MAR_REPORT_LOC\",CASE WHEN GHRD.RISK_CATEGORY = 'High' THEN GHSD.DO_ACTION_M WHEN GHRD.RISK_CATEGORY = 'Typical'  THEN GHSD.RECOMMENDATION_FOR_RS_1_M WHEN GHRD.RISK_CATEGORY = 'Low' THEN GHSD.RECOMMENDATION_FOR_RS_LT_1_M END AS \"DO_ACTION\",CASE WHEN GHRD.RISK_CATEGORY ='High' THEN GHSD.DO_NOT_ACTION_M END AS  \"DO_NOT_ACTION\",GHRD.UPDATED_BY \"UPDATED_BY\""
							+ "FROM IHP_GENE_HEALTH_UAE GHRD "
							+ "LEFT OUTER JOIN IHP_GENE_HEALTH_MASTER_2 GHSD ON (GHRD.DISEASES = GHSD.DISEASES) WHERE");
					query.append(
							" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
					sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
							.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
							.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
							.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
							.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
							.addScalar("YOUR_RISK", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
							.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
							.addScalar("GENE_VS_ENVIROMENT", Hibernate.STRING).addScalar("SUMMARY", Hibernate.STRING)
							.addScalar("TYPE", Hibernate.STRING).addScalar("DO_ACTION", Hibernate.STRING)
							.addScalar("DO_NOT_ACTION", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
							.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("RISK_CATEGORY", Hibernate.STRING)
							.addScalar("INTRINSIC_FACTORS", Hibernate.STRING)
							.addScalar("LIFESTYLE_FACTORS", Hibernate.STRING)
							.addScalar("ASSOCIATED_MEDICAL_CONDITIONS", Hibernate.STRING)
							.addScalar("GENETICS", Hibernate.STRING).addScalar("SIGNS_AND_SYMPTOMS", Hibernate.STRING)
							.addScalar("RECOMMENDED_TESTS", Hibernate.STRING)
							.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("REPORT_VERSION", Hibernate.STRING)
							.addScalar("UPDATED_BY", Hibernate.STRING)
							.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
				} else if (language.equalsIgnoreCase("Hindi")) {
					query.append("SELECT "
							+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.DISEASES_H\"PHENOTYPE\",GHRD.RISK_SCORE \"YOUR_RISK\","
							+ "GHSD.INTRODUCTION_H \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.GENE_VS_ENVIROMENT \"GENE_VS_ENVIROMENT\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES_H\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHSD.INTRINSIC_FACTORS_H\"INTRINSIC_FACTORS\",GHSD.LIFESTYLE_FACTORS_H\"LIFESTYLE_FACTORS\",GHSD.ASSOCIATED_MEDICAL_CONDITION_H\"ASSOCIATED_MEDICAL_CONDITIONS\",GHSD.GENETICS_H\"GENETICS\",GHSD.SIGNS_AND_SYMPTOMS_H\"SIGNS_AND_SYMPTOMS\",GHSD.RECOMMENDED_TESTS_H\"RECOMMENDED_TESTS\",GHRD.HIN_REPORT_LOC\"MAR_REPORT_LOC\",CASE WHEN GHRD.RISK_CATEGORY = 'High' THEN GHSD.DO_ACTION_H WHEN GHRD.RISK_CATEGORY = 'Typical'  THEN GHSD.RECOMMENDATION_FOR_RS_1_H WHEN GHRD.RISK_CATEGORY = 'Low' THEN GHSD.RECOMMENDATION_FOR_RS_LT_1_H END AS \"DO_ACTION\",CASE WHEN GHRD.RISK_CATEGORY ='High' THEN GHSD.DO_NOT_ACTION_H END AS  \"DO_NOT_ACTION\",GHRD.UPDATED_BY \"UPDATED_BY\""
							+ "FROM IHP_GENE_HEALTH_RESULT_2 GHRD "
							+ "LEFT OUTER JOIN IHP_GENE_HEALTH_MASTER_2 GHSD ON (GHRD.DISEASES = GHSD.DISEASES) WHERE");
					query.append(
							" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
					sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
							.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
							.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
							.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
							.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
							.addScalar("YOUR_RISK", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
							.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
							.addScalar("GENE_VS_ENVIROMENT", Hibernate.STRING).addScalar("SUMMARY", Hibernate.STRING)
							.addScalar("TYPE", Hibernate.STRING).addScalar("DO_ACTION", Hibernate.STRING)
							.addScalar("DO_NOT_ACTION", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
							.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("RISK_CATEGORY", Hibernate.STRING)
							.addScalar("INTRINSIC_FACTORS", Hibernate.STRING)
							.addScalar("LIFESTYLE_FACTORS", Hibernate.STRING)
							.addScalar("ASSOCIATED_MEDICAL_CONDITIONS", Hibernate.STRING)
							.addScalar("GENETICS", Hibernate.STRING).addScalar("SIGNS_AND_SYMPTOMS", Hibernate.STRING)
							.addScalar("RECOMMENDED_TESTS", Hibernate.STRING)
							.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("REPORT_VERSION", Hibernate.STRING)
							.addScalar("UPDATED_BY", Hibernate.STRING)
							.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
				} else {
					query.append("SELECT "
							+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.DISEASES\"PHENOTYPE\",GHRD.RISK_SCORE \"YOUR_RISK\","
							+ "GHSD.INTRODUCTION \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.GENE_VS_ENVIROMENT \"GENE_VS_ENVIROMENT\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHSD.INTRINSIC_FACTORS\"INTRINSIC_FACTORS\",GHSD.LIFESTYLE_FACTORS\"LIFESTYLE_FACTORS\",GHSD.ASSOCIATED_MEDICAL_CONDITIONS\"ASSOCIATED_MEDICAL_CONDITIONS\",GHSD.GENETICS\"GENETICS\",GHSD.SIGNS_AND_SYMPTOMS\"SIGNS_AND_SYMPTOMS\",GHSD.RECOMMENDED_TESTS\"RECOMMENDED_TESTS\",GHRD.ENG_REPORT_LOC\"ENG_REPORT_LOC\",CASE WHEN GHRD.RISK_CATEGORY = 'High' THEN GHSD.DO_ACTION WHEN GHRD.RISK_CATEGORY = 'Typical'  THEN GHSD.RECOMMENDATION_FOR_RS_1 WHEN GHRD.RISK_CATEGORY = 'Low' THEN GHSD.RECOMMENDATION_FOR_RS_LT_1 ELSE to_clob('NA') END AS \"DO_ACTION\",CASE WHEN GHRD.RISK_CATEGORY ='High' THEN GHSD.DO_NOT_ACTION   ELSE to_clob('NA') END AS  \"DO_NOT_ACTION\",GHRD.UPDATED_BY \"UPDATED_BY\""
							+ "FROM IHP_GENE_HEALTH_UAE GHRD "
							+ "LEFT OUTER JOIN IHP_GENE_HEALTH_MASTER_2 GHSD ON (GHRD.DISEASES = GHSD.DISEASES) WHERE");
					query.append(
							" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
					sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
							.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
							.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
							.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
							.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
							.addScalar("YOUR_RISK", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
							.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
							.addScalar("GENE_VS_ENVIROMENT", Hibernate.STRING).addScalar("SUMMARY", Hibernate.STRING)
							.addScalar("TYPE", Hibernate.STRING).addScalar("DO_ACTION", Hibernate.STRING)
							.addScalar("DO_NOT_ACTION", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
							.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("RISK_CATEGORY", Hibernate.STRING)
							.addScalar("INTRINSIC_FACTORS", Hibernate.STRING)
							.addScalar("LIFESTYLE_FACTORS", Hibernate.STRING)
							.addScalar("ASSOCIATED_MEDICAL_CONDITIONS", Hibernate.STRING)
							.addScalar("GENETICS", Hibernate.STRING).addScalar("SIGNS_AND_SYMPTOMS", Hibernate.STRING)
							.addScalar("RECOMMENDED_TESTS", Hibernate.STRING)
							.addScalar("ENG_REPORT_LOC", Hibernate.STRING).addScalar("REPORT_VERSION", Hibernate.STRING)
							.addScalar("UPDATED_BY", Hibernate.STRING)
							.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
				}
			} else {

				query.append("SELECT "
						+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.TRAITS\"PHENOTYPE\","
						+ "GHSD.INTRODUCTION \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHRD.ENG_REPORT_LOC\"ENG_REPORT_LOC\",GHRD.MAR_REPORT_LOC\"MAR_REPORT_LOC\",GHRD.HIN_REPORT_LOC\"HIN_REPORT_LOC\","
						+ "GHRD.UPDATED_BY \"UPDATED_BY\"" + "FROM IHP_GENE_NUTRI_RESULT_2_GSI GHRD "
						+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GHSD ON (GHRD.TRAITS = GHSD.TRAITS) WHERE");
				query.append(" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
						.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
						.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
						.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
						.addScalar("DESCRIPTION", Hibernate.STRING).addScalar("GENE_TESTED", Hibernate.STRING)
						.addScalar("PRIORITY", Hibernate.INTEGER).addScalar("SUMMARY", Hibernate.STRING)
						.addScalar("TYPE", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
						.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("REPORT_VERSION", Hibernate.STRING)
						.addScalar("RISK_CATEGORY", Hibernate.STRING).addScalar("ENG_REPORT_LOC", Hibernate.STRING)
						.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("HIN_REPORT_LOC", Hibernate.STRING)
						.addScalar("UPDATED_BY", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
			}
		}
		sql.setFetchSize(50);

		@SuppressWarnings("unchecked")
		List<GeneReportDataPojo> AllGeneticsData = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return AllGeneticsData;

	}

	@Override
	public void UpdateFileSendStatusForWIDYA(String barcodeno, String language, String version_type) {
		String hql = "";
		Session session = sessionFactory.openSession();
		if (version_type.equalsIgnoreCase("v1")) {

			if (language.equals("Marathi")) {
				hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set FILE_SEND_STATUS='Send', DATE_OF_FILE_SEND_STATUS_M=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'";
			} else if (language.equals("English")) {
				hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set FILE_SEND_STATUS='Send', DATE_OF_FILE_SEND_STATUS=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'";
			} else if (language.equals("Hindi")) {
				hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set FILE_SEND_STATUS_H='Send', DATE_OF_FILE_SEND_STATUS_H=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'";
			} else {
				hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set FILE_SEND_STATUS='Send', DATE_OF_FILE_SEND_STATUS=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'";
			}

		} else if (version_type.equalsIgnoreCase("v2.2") || version_type.equalsIgnoreCase("v2.3")) {
			if (language.equals("Marathi")) {
				hql = "UPDATE IHP_GENE_NUTRI_RESULT_2 set FILE_SEND_STATUS_M='Send', DATE_OF_FILE_SEND_STATUS_M=systimestamp WHERE BARCODE ='"
						+ barcodeno + "' AND REPORT_VERSION='" + version_type + "'";

			} else {
				hql = "UPDATE IHP_GENE_NUTRI_RESULT_2 set FILE_SEND_STATUS='Send', DATE_OF_FILE_SEND_STATUS=systimestamp WHERE BARCODE ='"
						+ barcodeno + "' AND REPORT_VERSION='" + version_type + "'";
			}
		} else {
			if (language.equals("Marathi")) {
				hql = "UPDATE IHP_GENE_HEALTH_RESULT_2 set FILE_SEND_STATUS_M='Send', DATE_OF_FILE_SEND_STATUS_M=systimestamp WHERE BARCODE ='"
						+ barcodeno + "' AND REPORT_VERSION='" + version_type + "'";
			} else if (language.equals("English")) {
				hql = "UPDATE IHP_GENE_HEALTH_WYDNA  set FILE_SEND_STATUS='Send', DATE_OF_FILE_SEND_STATUS=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'AND REPORT_VERSION='" + version_type + "'";
			} else {
				hql = "UPDATE IHP_GENE_HEALTH_RESULT_2 set FILE_SEND_STATUS_H='Send', DATE_OF_FILE_SEND_STATUS_H=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'AND REPORT_VERSION='" + version_type + "'";

			}
		}

		Query query = session.createSQLQuery(hql);
		int result = query.executeUpdate();
		session.close();

	}

	@Override
	public boolean updatreportstatusfollowupmasterForWIDYA(String barcodeno, String status, String comment,
			String language, String version_type) {
		Session session = sessionFactory.openSession();
		String username = null;
		if (status.equalsIgnoreCase("Approvedbulk")) {
			username = "admin";
			status = "Approved";
		} else {
			CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			username = user.getUsername();
		}
		GeneFollowupMasterObject followupObject = new GeneFollowupMasterObject();

		followupObject.setBARCODE(barcodeno.toString());
		followupObject.setSTATUS(status);
		followupObject.setREASON_FOR_STATUS(comment);
		followupObject.setUPDATED_BY(username);
		followupObject.setDATE_OF_STATUS_UPDATE(new Date());
		followupObject.setLANGUAGE(language);
		followupObject.setREPORT_VERSION(version_type);
		session.save(followupObject);

		try {
			session.flush();
		} catch (ConstraintViolationException e) {
			return false;
		} finally {
			session.close();
		}

		logger.info("Data inserted");
		return true;

	}

	@Override
	public boolean updatreportstatusForWIDYA(String barcodeno, String status, String language, String version_type,
			String path) {
		String username = null;
		if (status.equalsIgnoreCase("Approvedbulk")) {
			username = "admin";
			status = "Approved";
		} else {
			CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			username = user.getUsername();
		}

		String hql = "";
		Session session = sessionFactory.openSession();
		if (version_type.contentEquals("v1")) {
			if (language.equals("English")) {
				hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set ENG_REPORT_LOC ='" + path + "',REPORT_STATUS ='" + status
						+ "', UPDATED_BY='" + username + "',DATE_OF_ACCEPT_REJECT=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'";
			} else if (language.equals("Marathi")) {
				hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set MAR_REPORT_LOC ='" + path + "',REPORT_STATUS_M ='"
						+ status + "', UPDATED_BY_M='" + username
						+ "',DATE_OF_ACCEPT_REJECT_M=systimestamp WHERE BARCODE ='" + barcodeno + "'";
			} else {
				hql = "UPDATE IHP_GENE_HEALTH_PANEL_RESULT set HIN_REPORT_LOC ='" + path + "',REPORT_STATUS_H ='"
						+ status + "', UPDATED_BY_H='" + username
						+ "',DATE_OF_ACCEPT_REJECT_H=systimestamp WHERE BARCODE ='" + barcodeno + "'";
			}

		} else if (version_type.contentEquals("v2") || version_type.contentEquals("v2.1")
				|| version_type.contentEquals("v2.4")) {
			if (language.equals("English")) {
				hql = "UPDATE IHP_GENE_HEALTH_WYDNA set ENG_REPORT_LOC ='" + path + "',REPORT_STATUS ='" + status
						+ "', UPDATED_BY='" + username + "',DATE_OF_ACCEPT_REJECT=systimestamp WHERE BARCODE ='"
						+ barcodeno + "' AND REPORT_VERSION='" + version_type + "'";
			} else if (language.equals("Marathi")) {
				hql = "UPDATE IHP_GENE_HEALTH_RESULT_2 set MAR_REPORT_LOC ='" + path + "',REPORT_STATUS_M ='" + status
						+ "', UPDATED_BY_M='" + username + "',DATE_OF_ACCEPT_REJECT_M=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'AND REPORT_VERSION='" + version_type + "'";
			} else {
				hql = "UPDATE IHP_GENE_HEALTH_RESULT_2 set HIN_REPORT_LOC ='" + path + "',REPORT_STATUS_H ='" + status
						+ "', UPDATED_BY_H='" + username + "',DATE_OF_ACCEPT_REJECT_H=systimestamp WHERE BARCODE ='"
						+ barcodeno + "'AND REPORT_VERSION='" + version_type + "'";
			}
		} else {

			if (language.equals("Marathi")) {
				hql = "UPDATE IHP_GENE_NUTRI_RESULT_2 set MAR_REPORT_LOC ='" + path + "',REPORT_STATUS_M ='" + status
						+ "', UPDATED_BY_M='" + username + "',DATE_OF_ACCEPT_REJECT_M=systimestamp WHERE BARCODE ='"
						+ barcodeno + "' AND REPORT_VERSION='" + version_type + "'";
			} else {
				hql = "UPDATE IHP_GENE_NUTRI_WYDNA set ENG_REPORT_LOC ='" + path + "',REPORT_STATUS ='" + status
						+ "', UPDATED_BY='" + username + "',DATE_OF_ACCEPT_REJECT=systimestamp WHERE BARCODE ='"
						+ barcodeno + "' AND REPORT_VERSION='" + version_type + "'";
			}
		}
		Query query = session.createSQLQuery(hql);
		int result = query.executeUpdate();
		session.close();
		return true;
	}

	@Override
	public List<GeneReportDataPojo> getAllBarcodeForBulkReportOfNovoGenomics(String version_type, String lang) {
		List<GeneReportDataPojo> familydata = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		if (version_type.equalsIgnoreCase("v2")) {
			query.append(
					"select DISTINCT BARCODE as BARCODE,LANGUAGE as STATUS,NAME as NAME,REPORT_VERSION as REPORT_VERSION from IHP_GENE_HEALTH_NOVO_GENO where DATE_OF_DATA_INSERT BETWEEN to_date('01-01-2025 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('30-11-2025 23:59:59', 'dd-mm-yyyy HH24:MI:SS') AND BULK_PERM='Okay' AND REPORT_STATUS is null AND REPORT_VERSION ='"
							+ version_type + "'");
		} else {
			query.append(
					"select DISTINCT BARCODE as BARCODE,LANGUAGE as STATUS,NAME as NAME,REPORT_VERSION as REPORT_VERSION from IHP_GENE_NUTRI_NOVO_GENO where DATE_OF_DATA_INSERT BETWEEN to_date('01-01-2025 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('30-11-2025 23:59:59', 'dd-mm-yyyy HH24:MI:SS') AND BULK_PERM='Okay' AND REPORT_STATUS is null  AND  REPORT_VERSION ='"
							+ version_type + "'");
		}
		Query sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
				.addScalar("STATUS", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
				.addScalar("REPORT_VERSION", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		familydata = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return familydata;
	}
	
	@Override
	public List<GeneReportDataPojo> getListOfGeneReportDataForNovoGenomics(String barcodeno, String language,
			String version_type) {

		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql = null;
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.3")) {
			if (!(version_type.equalsIgnoreCase("v2.3"))) {
				if (language.equalsIgnoreCase("English")) {
					query.append("SELECT "
							+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.DISEASES\"PHENOTYPE\",GHRD.RISK_SCORE \"YOUR_RISK\","
							+ "GHSD.INTRODUCTION \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.GENE_VS_ENVIROMENT \"GENE_VS_ENVIROMENT\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHSD.INTRINSIC_FACTORS\"INTRINSIC_FACTORS\",GHSD.LIFESTYLE_FACTORS\"LIFESTYLE_FACTORS\",GHSD.ASSOCIATED_MEDICAL_CONDITIONS\"ASSOCIATED_MEDICAL_CONDITIONS\",GHSD.GENETICS\"GENETICS\",GHSD.SIGNS_AND_SYMPTOMS\"SIGNS_AND_SYMPTOMS\",GHSD.RECOMMENDED_TESTS\"RECOMMENDED_TESTS\",GHRD.ENG_REPORT_LOC\"ENG_REPORT_LOC\",CASE WHEN GHRD.RISK_CATEGORY = 'High' THEN GHSD.DO_ACTION WHEN GHRD.RISK_CATEGORY = 'Typical'  THEN GHSD.RECOMMENDATION_FOR_RS_1 WHEN GHRD.RISK_CATEGORY = 'Low' THEN GHSD.RECOMMENDATION_FOR_RS_LT_1 ELSE to_clob('NA') END AS \"DO_ACTION\",CASE WHEN GHRD.RISK_CATEGORY ='High' THEN GHSD.DO_NOT_ACTION   ELSE to_clob('NA') END AS  \"DO_NOT_ACTION\",GHRD.UPDATED_BY \"UPDATED_BY\""
							+ "FROM IHP_GENE_HEALTH_NOVO_GENO GHRD "
							+ "LEFT OUTER JOIN IHP_GENE_HEALTH_MASTER_2 GHSD ON (GHRD.DISEASES = GHSD.DISEASES) WHERE");
					query.append(
							" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
					sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
							.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
							.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
							.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
							.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
							.addScalar("YOUR_RISK", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
							.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
							.addScalar("GENE_VS_ENVIROMENT", Hibernate.STRING).addScalar("SUMMARY", Hibernate.STRING)
							.addScalar("TYPE", Hibernate.STRING).addScalar("DO_ACTION", Hibernate.STRING)
							.addScalar("DO_NOT_ACTION", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
							.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("RISK_CATEGORY", Hibernate.STRING)
							.addScalar("INTRINSIC_FACTORS", Hibernate.STRING)
							.addScalar("LIFESTYLE_FACTORS", Hibernate.STRING)
							.addScalar("ASSOCIATED_MEDICAL_CONDITIONS", Hibernate.STRING)
							.addScalar("GENETICS", Hibernate.STRING).addScalar("SIGNS_AND_SYMPTOMS", Hibernate.STRING)
							.addScalar("RECOMMENDED_TESTS", Hibernate.STRING)
							.addScalar("ENG_REPORT_LOC", Hibernate.STRING).addScalar("REPORT_VERSION", Hibernate.STRING)
							.addScalar("UPDATED_BY", Hibernate.STRING)
							.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
				}
			} else {
				if (language.equalsIgnoreCase("English")) {
					query.append("SELECT "
							+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.TRAITS\"PHENOTYPE\","
							+ "GHSD.INTRODUCTION \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHRD.ENG_REPORT_LOC\"ENG_REPORT_LOC\",GHRD.MAR_REPORT_LOC\"MAR_REPORT_LOC\",GHRD.HIN_REPORT_LOC\"HIN_REPORT_LOC\","
							+ "GHRD.UPDATED_BY \"UPDATED_BY\"" + "FROM IHP_GENE_NUTRI_NOVO_GENO GHRD "
							+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GHSD ON (GHRD.TRAITS = GHSD.TRAITS) WHERE");
					query.append(
							" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
					sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
							.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
							.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
							.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
							.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
							.addScalar("DESCRIPTION", Hibernate.STRING).addScalar("GENE_TESTED", Hibernate.STRING)
							.addScalar("PRIORITY", Hibernate.INTEGER).addScalar("SUMMARY", Hibernate.STRING)
							.addScalar("TYPE", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
							.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("REPORT_VERSION", Hibernate.STRING)
							.addScalar("RISK_CATEGORY", Hibernate.STRING).addScalar("ENG_REPORT_LOC", Hibernate.STRING)
							.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("HIN_REPORT_LOC", Hibernate.STRING)
							.addScalar("UPDATED_BY", Hibernate.STRING)
							.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
				}
			}
		}
		sql.setFetchSize(50);

		@SuppressWarnings("unchecked")
		List<GeneReportDataPojo> AllGeneticsData = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return AllGeneticsData;

	}
	
	@Override
	public List<GeneReportDataPojo> getListOfGenNutriReportDataForNovoGenomics(String barcodeno, String language,
			String version_type) {

		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql = null;
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.3")) {
			if (language.equalsIgnoreCase("English")) {
				query.append("SELECT "
						+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAITS \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",GNRD.POSSIBLE_OUTCOME \"POSSIBLE_OUTCOME\","
						+ "GNSD.INTRODUCTION \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",GNSD.CATEGORIES\"CATEGORIES\",GNSD.SUB_PRI\"SUB_PRI\",GNRD.REPORT_VERSION\"REPORT_VERSION\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK END \"RECOMMENDATION_HIGH_RISK\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.MEANING_OF_HIGH WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.MEANING_OF_MEDIUM WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.MEANING_OF_LOW WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.MEANING_OF_TYPICAL END \"MEANING_OF_HIGH\""
						+ "FROM IHP_GENE_NUTRI_NOVO_GENO GNRD "
						+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GNSD ON (GNRD.TRAITS = GNSD.TRAITS) WHERE ");
			}
			query.append("GNRD.BARCODE = '" + barcodeno + "' AND GNRD.REPORT_VERSION = '" + version_type + "'");

			sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
					.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
					.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
					.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
					.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("RISK_CATEGORY", Hibernate.STRING)
					.addScalar("POSSIBLE_OUTCOME", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
					.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("TYPE", Hibernate.STRING)
					.addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
					.addScalar("MEANING_OF_HIGH", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
					.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("REPORT_VERSION", Hibernate.STRING)

					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		}

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<GeneReportDataPojo> AllGeneticsData = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return AllGeneticsData;

	}

	@Override
	public List<GeneReportDataPojo> getAllBarcodeDataForBulkReportOfLIFENITY(String version_type, String lang) {
		DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		Date date = new Date();
		String todaysdate = dateFormat.format(date);
		List<GeneReportDataPojo> familydata = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.4")) {
			query.append(
					"select DISTINCT BARCODE as BARCODE,LANGUAGE as STATUS,NAME as NAME,REPORT_VERSION as REPORT_VERSION from IHP_GENE_HEALTH_LIFENITY where DATE_OF_DATA_INSERT BETWEEN to_date('01-09-2022 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('30-11-2025 23:59:59', 'dd-mm-yyyy HH24:MI:SS') AND BULK_PERM='Okay' AND REPORT_STATUS is null AND REPORT_VERSION ='"
							+ version_type + "'");
		} else {
			query.append(
					"select DISTINCT BARCODE as BARCODE,LANGUAGE as STATUS,NAME as NAME,REPORT_VERSION as REPORT_VERSION from IHP_GENE_NUTRI_LIFENITY where DATE_OF_DATA_INSERT BETWEEN to_date('01-09-2022 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('30-11-2025 23:59:59', 'dd-mm-yyyy HH24:MI:SS') AND BULK_PERM='Okay' AND REPORT_STATUS is null  AND  REPORT_VERSION ='"
							+ version_type + "'");
		}
		System.out.println(query);
		Query sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
				.addScalar("STATUS", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
				.addScalar("REPORT_VERSION", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		familydata = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return familydata;
	}

	@Override
	public List<GeneReportDataPojo> getListOfGeneReportDataForLIFENITY(String barcodeno, String language,
			String version_type) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql = null;
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.1")
				|| version_type.equalsIgnoreCase("v2.2") || version_type.equalsIgnoreCase("v2.3")
				|| version_type.equalsIgnoreCase("v2.4")) {
			if (!(version_type.equalsIgnoreCase("v2.3") || version_type.equalsIgnoreCase("v2.2"))) {
				if (language.equalsIgnoreCase("Marathi")) {
					query.append("SELECT "
							+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.DISEASES_M\"PHENOTYPE\",GHRD.RISK_SCORE \"YOUR_RISK\","
							+ "GHSD.INTRODUCTION_M \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.GENE_VS_ENVIROMENT \"GENE_VS_ENVIROMENT\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES_M\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHSD.INTRINSIC_FACTORS_M\"INTRINSIC_FACTORS\",GHSD.LIFESTYLE_FACTORS_M\"LIFESTYLE_FACTORS\",GHSD.ASSOCIATED_MEDICAL_CONDITION_M\"ASSOCIATED_MEDICAL_CONDITIONS\",GHSD.GENETICS_M\"GENETICS\",GHSD.SIGNS_AND_SYMPTOMS_M\"SIGNS_AND_SYMPTOMS\",GHSD.RECOMMENDED_TESTS_M\"RECOMMENDED_TESTS\",GHRD.MAR_REPORT_LOC\"MAR_REPORT_LOC\",CASE WHEN GHRD.RISK_CATEGORY = 'High' THEN GHSD.DO_ACTION_M WHEN GHRD.RISK_CATEGORY = 'Typical'  THEN GHSD.RECOMMENDATION_FOR_RS_1_M WHEN GHRD.RISK_CATEGORY = 'Low' THEN GHSD.RECOMMENDATION_FOR_RS_LT_1_M END AS \"DO_ACTION\",CASE WHEN GHRD.RISK_CATEGORY ='High' THEN GHSD.DO_NOT_ACTION_M END AS  \"DO_NOT_ACTION\",GHRD.UPDATED_BY \"UPDATED_BY\""
							+ "FROM IHP_GENE_HEALTH_LIFENITY GHRD "
							+ "LEFT OUTER JOIN IHP_GENE_HEALTH_MASTER_2 GHSD ON (GHRD.DISEASES = GHSD.DISEASES) WHERE");
					query.append(
							" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
					sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
							.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
							.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
							.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
							.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
							.addScalar("YOUR_RISK", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
							.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
							.addScalar("GENE_VS_ENVIROMENT", Hibernate.STRING).addScalar("SUMMARY", Hibernate.STRING)
							.addScalar("TYPE", Hibernate.STRING).addScalar("DO_ACTION", Hibernate.STRING)
							.addScalar("DO_NOT_ACTION", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
							.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("RISK_CATEGORY", Hibernate.STRING)
							.addScalar("INTRINSIC_FACTORS", Hibernate.STRING)
							.addScalar("LIFESTYLE_FACTORS", Hibernate.STRING)
							.addScalar("ASSOCIATED_MEDICAL_CONDITIONS", Hibernate.STRING)
							.addScalar("GENETICS", Hibernate.STRING).addScalar("SIGNS_AND_SYMPTOMS", Hibernate.STRING)
							.addScalar("RECOMMENDED_TESTS", Hibernate.STRING)
							.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("REPORT_VERSION", Hibernate.STRING)
							.addScalar("UPDATED_BY", Hibernate.STRING)
							.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
				} else if (language.equalsIgnoreCase("Hindi")) {
					query.append("SELECT "
							+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.DISEASES_H\"PHENOTYPE\",GHRD.RISK_SCORE \"YOUR_RISK\","
							+ "GHSD.INTRODUCTION_H \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.GENE_VS_ENVIROMENT \"GENE_VS_ENVIROMENT\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES_H\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHSD.INTRINSIC_FACTORS_H\"INTRINSIC_FACTORS\",GHSD.LIFESTYLE_FACTORS_H\"LIFESTYLE_FACTORS\",GHSD.ASSOCIATED_MEDICAL_CONDITION_H\"ASSOCIATED_MEDICAL_CONDITIONS\",GHSD.GENETICS_H\"GENETICS\",GHSD.SIGNS_AND_SYMPTOMS_H\"SIGNS_AND_SYMPTOMS\",GHSD.RECOMMENDED_TESTS_H\"RECOMMENDED_TESTS\",GHRD.HIN_REPORT_LOC\"MAR_REPORT_LOC\",CASE WHEN GHRD.RISK_CATEGORY = 'High' THEN GHSD.DO_ACTION_H WHEN GHRD.RISK_CATEGORY = 'Typical'  THEN GHSD.RECOMMENDATION_FOR_RS_1_H WHEN GHRD.RISK_CATEGORY = 'Low' THEN GHSD.RECOMMENDATION_FOR_RS_LT_1_H END AS \"DO_ACTION\",CASE WHEN GHRD.RISK_CATEGORY ='High' THEN GHSD.DO_NOT_ACTION_H END AS  \"DO_NOT_ACTION\",GHRD.UPDATED_BY \"UPDATED_BY\""
							+ "FROM IHP_GENE_HEALTH_RESULT_2 GHRD "
							+ "LEFT OUTER JOIN IHP_GENE_HEALTH_MASTER_2 GHSD ON (GHRD.DISEASES = GHSD.DISEASES) WHERE");
					query.append(
							" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
					sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
							.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
							.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
							.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
							.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
							.addScalar("YOUR_RISK", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
							.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
							.addScalar("GENE_VS_ENVIROMENT", Hibernate.STRING).addScalar("SUMMARY", Hibernate.STRING)
							.addScalar("TYPE", Hibernate.STRING).addScalar("DO_ACTION", Hibernate.STRING)
							.addScalar("DO_NOT_ACTION", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
							.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("RISK_CATEGORY", Hibernate.STRING)
							.addScalar("INTRINSIC_FACTORS", Hibernate.STRING)
							.addScalar("LIFESTYLE_FACTORS", Hibernate.STRING)
							.addScalar("ASSOCIATED_MEDICAL_CONDITIONS", Hibernate.STRING)
							.addScalar("GENETICS", Hibernate.STRING).addScalar("SIGNS_AND_SYMPTOMS", Hibernate.STRING)
							.addScalar("RECOMMENDED_TESTS", Hibernate.STRING)
							.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("REPORT_VERSION", Hibernate.STRING)
							.addScalar("UPDATED_BY", Hibernate.STRING)
							.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
				} else {
					query.append("SELECT "
							+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.DISEASES\"PHENOTYPE\",GHRD.RISK_SCORE \"YOUR_RISK\","
							+ "GHSD.INTRODUCTION \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.GENE_VS_ENVIROMENT \"GENE_VS_ENVIROMENT\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHSD.INTRINSIC_FACTORS\"INTRINSIC_FACTORS\",GHSD.LIFESTYLE_FACTORS\"LIFESTYLE_FACTORS\",GHSD.ASSOCIATED_MEDICAL_CONDITIONS\"ASSOCIATED_MEDICAL_CONDITIONS\",GHSD.GENETICS\"GENETICS\",GHSD.SIGNS_AND_SYMPTOMS\"SIGNS_AND_SYMPTOMS\",GHSD.RECOMMENDED_TESTS\"RECOMMENDED_TESTS\",GHRD.ENG_REPORT_LOC\"ENG_REPORT_LOC\",CASE WHEN GHRD.RISK_CATEGORY = 'High' THEN GHSD.DO_ACTION WHEN GHRD.RISK_CATEGORY = 'Typical'  THEN GHSD.RECOMMENDATION_FOR_RS_1 WHEN GHRD.RISK_CATEGORY = 'Low' THEN GHSD.RECOMMENDATION_FOR_RS_LT_1 ELSE to_clob('NA') END AS \"DO_ACTION\",CASE WHEN GHRD.RISK_CATEGORY ='High' THEN GHSD.DO_NOT_ACTION   ELSE to_clob('NA') END AS  \"DO_NOT_ACTION\",GHRD.UPDATED_BY \"UPDATED_BY\""
							+ "FROM IHP_GENE_HEALTH_LIFENITY GHRD "
							+ "LEFT OUTER JOIN IHP_GENE_HEALTH_MASTER_2 GHSD ON (GHRD.DISEASES = GHSD.DISEASES) WHERE");
					query.append(
							" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
					sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
							.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
							.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
							.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
							.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
							.addScalar("YOUR_RISK", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
							.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
							.addScalar("GENE_VS_ENVIROMENT", Hibernate.STRING).addScalar("SUMMARY", Hibernate.STRING)
							.addScalar("TYPE", Hibernate.STRING).addScalar("DO_ACTION", Hibernate.STRING)
							.addScalar("DO_NOT_ACTION", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
							.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("RISK_CATEGORY", Hibernate.STRING)
							.addScalar("INTRINSIC_FACTORS", Hibernate.STRING)
							.addScalar("LIFESTYLE_FACTORS", Hibernate.STRING)
							.addScalar("ASSOCIATED_MEDICAL_CONDITIONS", Hibernate.STRING)
							.addScalar("GENETICS", Hibernate.STRING).addScalar("SIGNS_AND_SYMPTOMS", Hibernate.STRING)
							.addScalar("RECOMMENDED_TESTS", Hibernate.STRING)
							.addScalar("ENG_REPORT_LOC", Hibernate.STRING).addScalar("REPORT_VERSION", Hibernate.STRING)
							.addScalar("UPDATED_BY", Hibernate.STRING)
							.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
				}
			} else {

				query.append("SELECT "
						+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.TRAITS\"PHENOTYPE\","
						+ "GHSD.INTRODUCTION \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHRD.ENG_REPORT_LOC\"ENG_REPORT_LOC\",GHRD.MAR_REPORT_LOC\"MAR_REPORT_LOC\",GHRD.HIN_REPORT_LOC\"HIN_REPORT_LOC\","
						+ "GHRD.UPDATED_BY \"UPDATED_BY\"" + "FROM IHP_GENE_NUTRI_RESULT_2_LIFENITY GHRD "
						+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GHSD ON (GHRD.TRAITS = GHSD.TRAITS) WHERE");
				query.append(" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
						.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
						.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
						.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
						.addScalar("DESCRIPTION", Hibernate.STRING).addScalar("GENE_TESTED", Hibernate.STRING)
						.addScalar("PRIORITY", Hibernate.INTEGER).addScalar("SUMMARY", Hibernate.STRING)
						.addScalar("TYPE", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
						.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("REPORT_VERSION", Hibernate.STRING)
						.addScalar("RISK_CATEGORY", Hibernate.STRING).addScalar("ENG_REPORT_LOC", Hibernate.STRING)
						.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("HIN_REPORT_LOC", Hibernate.STRING)
						.addScalar("UPDATED_BY", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
			}
		}
		sql.setFetchSize(50);

		@SuppressWarnings("unchecked")
		List<GeneReportDataPojo> AllGeneticsData = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return AllGeneticsData;
	}

	@Override
	public List<GeneReportDataPojo> getListOfGenNutriReportDataForLIFENITY(String barcodeno, String language,
			String version_type) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql;
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.1")
				|| version_type.equalsIgnoreCase("v2.2") || version_type.equalsIgnoreCase("v2.3")
				|| version_type.equalsIgnoreCase("v2.4")) {
			if (version_type.equalsIgnoreCase("v2.1")) {
				query.append("SELECT "
						+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAITS \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",GNRD.POSSIBLE_OUTCOME \"POSSIBLE_OUTCOME\","
						+ "GNSD.INTRODUCTION \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",GNSD.CATEGORIES\"CATEGORIES\",GNSD.SUB_PRI_28PARAM\"SUB_PRI\",GNRD.REPORT_VERSION\"REPORT_VERSION\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK END \"RECOMMENDATION_HIGH_RISK\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.MEANING_OF_HIGH WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.MEANING_OF_MEDIUM WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.MEANING_OF_LOW WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.MEANING_OF_TYPICAL END \"MEANING_OF_HIGH\""
						+ "FROM IHP_GENE_NUTRI_RESULT_2 GNRD "
						+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GNSD ON (GNRD.TRAITS = GNSD.TRAITS) WHERE ");
				query.append("GNRD.BARCODE = '" + barcodeno + "' AND GNRD.REPORT_VERSION = '" + version_type + "'");
			} else {
				if (language.equalsIgnoreCase("Marathi")) {
					query.append("SELECT "
							+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAITS_M \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",IGPO.POSSIBLE_OUTCOME_M \"POSSIBLE_OUTCOME\","
							+ "GNSD.INTRODUCTION_M \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",GNSD.CATEGORIES_M\"CATEGORIES\",GNSD.SUB_PRI\"SUB_PRI\",GNRD.REPORT_VERSION\"REPORT_VERSION\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK_M WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK_M WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK_M WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK_M END \"RECOMMENDATION_HIGH_RISK\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.MEANING_OF_HIGH_M WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.MEANING_OF_MEDIUM_M WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.MEANING_OF_LOW_M WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.MEANING_OF_TYPICAL_M END \"MEANING_OF_HIGH\""
							+ "FROM IHP_GENE_NUTRI_RESULT_2 GNRD "
							+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GNSD ON (GNRD.TRAITS = GNSD.TRAITS)LEFT OUTER JOIN IHP_GENE_POSSIBLE_OUTCOME_2 IGPO ON (GNRD.POSSIBLE_OUTCOME = IGPO.POSSIBLE_OUTCOME) WHERE ");

				} else if (language.equalsIgnoreCase("Hindi")) {
					query.append("SELECT "
							+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAITS_H \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",IGPO.POSSIBLE_OUTCOME_H \"POSSIBLE_OUTCOME\","
							+ "GNSD.INTRODUCTION_H \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",GNSD.CATEGORIES_H\"CATEGORIES\",GNSD.SUB_PRI\"SUB_PRI\",GNRD.REPORT_VERSION\"REPORT_VERSION\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK_H WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK_H WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK_H WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK_H END \"RECOMMENDATION_HIGH_RISK\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.MEANING_OF_HIGH_H WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.MEANING_OF_MEDIUM_H WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.MEANING_OF_LOW_H WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.MEANING_OF_TYPICAL_H END \"MEANING_OF_HIGH\""
							+ "FROM IHP_GENE_NUTRI_RESULT_2 GNRD "
							+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GNSD ON (GNRD.TRAITS = GNSD.TRAITS)LEFT OUTER JOIN IHP_GENE_POSSIBLE_OUTCOME_2 IGPO ON (GNRD.POSSIBLE_OUTCOME = IGPO.POSSIBLE_OUTCOME) WHERE ");

				} else {
					query.append("SELECT "
							+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAITS \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",GNRD.POSSIBLE_OUTCOME \"POSSIBLE_OUTCOME\","
							+ "GNSD.INTRODUCTION \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",GNSD.CATEGORIES\"CATEGORIES\",GNSD.SUB_PRI\"SUB_PRI\",GNRD.REPORT_VERSION\"REPORT_VERSION\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK END \"RECOMMENDATION_HIGH_RISK\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.MEANING_OF_HIGH WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.MEANING_OF_MEDIUM WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.MEANING_OF_LOW WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.MEANING_OF_TYPICAL END \"MEANING_OF_HIGH\""
							+ "FROM IHP_GENE_NUTRI_LIFENITY GNRD "
							+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GNSD ON (GNRD.TRAITS = GNSD.TRAITS) WHERE ");

				}
				query.append("GNRD.BARCODE = '" + barcodeno + "' AND GNRD.REPORT_VERSION = '" + version_type + "'");
			}

			sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
					.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
					.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
					.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
					.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("RISK_CATEGORY", Hibernate.STRING)
					.addScalar("POSSIBLE_OUTCOME", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
					.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("TYPE", Hibernate.STRING)
					.addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
					.addScalar("MEANING_OF_HIGH", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
					.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("REPORT_VERSION", Hibernate.STRING)

					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		} else {
			if (language.equalsIgnoreCase("Marathi")) {
				query.append("SELECT "
						+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAIT \"PHENOTYPE\",GNSD.TRAIT_M \"DISEASE_M\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",IGPO.POSSIBLE_OUTCOME_M\"POSSIBLE_OUTCOME\","
						+ "GNSD.DESCRIPTION_M \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY_M\"SUMMARY\",GNSD.TYPE\"TYPE\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK_M WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK_M WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK_M WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK_M END \"RECOMMENDATION_HIGH_RISK\""
						+ "FROM IHP_GENE_NUTRI_PANEL_RESULT GNRD "
						+ "RIGHT OUTER JOIN IHP_GENE_NUTRI_PANEL_MASTER GNSD ON (GNRD.TRAIT = GNSD.TRAIT) LEFT OUTER JOIN IHP_GENE_POSSIBLE_OUTCOME_DATA IGPO ON (GNRD.POSSIBLE_OUTCOME = IGPO.POSSIBLE_OUTCOME)  WHERE ");
				query.append("GNRD.BARCODE = '" + barcodeno + "' ");
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
						.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
						.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
						.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("DISEASE_M", Hibernate.STRING)
						.addScalar("RISK_CATEGORY", Hibernate.STRING).addScalar("POSSIBLE_OUTCOME", Hibernate.STRING)
						.addScalar("DESCRIPTION", Hibernate.STRING).addScalar("GENE_TESTED", Hibernate.STRING)
						.addScalar("PRIORITY", Hibernate.INTEGER).addScalar("SUMMARY", Hibernate.STRING)
						.addScalar("TYPE", Hibernate.STRING).addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));

			} else if (language.equalsIgnoreCase("Hindi")) {
				query.append("SELECT "
						+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAIT \"PHENOTYPE\",GNSD.TRAIT_H \"DISEASE_M\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",IGPO.POSSIBLE_OUTCOME_H\"POSSIBLE_OUTCOME\","
						+ "GNSD.DESCRIPTION_H \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY_H\"SUMMARY\",GNSD.TYPE\"TYPE\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK_H WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK_H WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK_H WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK_H END \"RECOMMENDATION_HIGH_RISK\""
						+ "FROM IHP_GENE_NUTRI_PANEL_RESULT GNRD "
						+ "RIGHT OUTER JOIN IHP_GENE_NUTRI_PANEL_MASTER GNSD ON (GNRD.TRAIT = GNSD.TRAIT) LEFT OUTER JOIN IHP_GENE_POSSIBLE_OUTCOME_DATA IGPO ON (GNRD.POSSIBLE_OUTCOME = IGPO.POSSIBLE_OUTCOME)  WHERE ");
				query.append("GNRD.BARCODE = '" + barcodeno + "' ");
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
						.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
						.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
						.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("DISEASE_M", Hibernate.STRING)
						.addScalar("RISK_CATEGORY", Hibernate.STRING).addScalar("POSSIBLE_OUTCOME", Hibernate.STRING)
						.addScalar("DESCRIPTION", Hibernate.STRING).addScalar("GENE_TESTED", Hibernate.STRING)
						.addScalar("PRIORITY", Hibernate.INTEGER).addScalar("SUMMARY", Hibernate.STRING)
						.addScalar("TYPE", Hibernate.STRING).addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));

			} else {

				query.append("SELECT "
						+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAIT \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",GNRD.POSSIBLE_OUTCOME \"POSSIBLE_OUTCOME\","
						+ "GNSD.DESCRIPTION \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK END \"RECOMMENDATION_HIGH_RISK\""
						+ "FROM IHP_GENE_NUTRI_PANEL_RESULT GNRD "
						+ "RIGHT OUTER JOIN IHP_GENE_NUTRI_PANEL_MASTER GNSD ON (GNRD.TRAIT = GNSD.TRAIT) WHERE ");
				query.append("GNRD.BARCODE = '" + barcodeno + "'");
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
						.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
						.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
						.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("RISK_CATEGORY", Hibernate.STRING)
						.addScalar("POSSIBLE_OUTCOME", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
						.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
						.addScalar("SUMMARY", Hibernate.STRING).addScalar("TYPE", Hibernate.STRING)
						.addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
			}
		}
		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<GeneReportDataPojo> AllGeneticsData = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return AllGeneticsData;
	}

	@Override
	public List<GeneReportDataPojo> getListOfGeneReportDataForAvisa(String barcodeno, String language,
			String version_type) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql = null;
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.1")
				|| version_type.equalsIgnoreCase("v2.2") || version_type.equalsIgnoreCase("v2.3")
				|| version_type.equalsIgnoreCase("v2.4")) {
			if (!(version_type.equalsIgnoreCase("v2.3") || version_type.equalsIgnoreCase("v2.2"))) {
				if (language.equalsIgnoreCase("Marathi")) {
					query.append("SELECT "
							+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.DISEASES_M\"PHENOTYPE\",GHRD.RISK_SCORE \"YOUR_RISK\","
							+ "GHSD.INTRODUCTION_M \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.GENE_VS_ENVIROMENT \"GENE_VS_ENVIROMENT\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES_M\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHSD.INTRINSIC_FACTORS_M\"INTRINSIC_FACTORS\",GHSD.LIFESTYLE_FACTORS_M\"LIFESTYLE_FACTORS\",GHSD.ASSOCIATED_MEDICAL_CONDITION_M\"ASSOCIATED_MEDICAL_CONDITIONS\",GHSD.GENETICS_M\"GENETICS\",GHSD.SIGNS_AND_SYMPTOMS_M\"SIGNS_AND_SYMPTOMS\",GHSD.RECOMMENDED_TESTS_M\"RECOMMENDED_TESTS\",GHRD.MAR_REPORT_LOC\"MAR_REPORT_LOC\",CASE WHEN GHRD.RISK_CATEGORY = 'High' THEN GHSD.DO_ACTION_M WHEN GHRD.RISK_CATEGORY = 'Typical'  THEN GHSD.RECOMMENDATION_FOR_RS_1_M WHEN GHRD.RISK_CATEGORY = 'Low' THEN GHSD.RECOMMENDATION_FOR_RS_LT_1_M END AS \"DO_ACTION\",CASE WHEN GHRD.RISK_CATEGORY ='High' THEN GHSD.DO_NOT_ACTION_M END AS  \"DO_NOT_ACTION\",GHRD.UPDATED_BY \"UPDATED_BY\""
							+ "FROM IHP_GENE_HEALTH_AVISA GHRD "
							+ "LEFT OUTER JOIN IHP_GENE_HEALTH_MASTER_2 GHSD ON (GHRD.DISEASES = GHSD.DISEASES) WHERE");
					query.append(
							" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
					sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
							.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
							.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
							.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
							.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
							.addScalar("YOUR_RISK", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
							.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
							.addScalar("GENE_VS_ENVIROMENT", Hibernate.STRING).addScalar("SUMMARY", Hibernate.STRING)
							.addScalar("TYPE", Hibernate.STRING).addScalar("DO_ACTION", Hibernate.STRING)
							.addScalar("DO_NOT_ACTION", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
							.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("RISK_CATEGORY", Hibernate.STRING)
							.addScalar("INTRINSIC_FACTORS", Hibernate.STRING)
							.addScalar("LIFESTYLE_FACTORS", Hibernate.STRING)
							.addScalar("ASSOCIATED_MEDICAL_CONDITIONS", Hibernate.STRING)
							.addScalar("GENETICS", Hibernate.STRING).addScalar("SIGNS_AND_SYMPTOMS", Hibernate.STRING)
							.addScalar("RECOMMENDED_TESTS", Hibernate.STRING)
							.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("REPORT_VERSION", Hibernate.STRING)
							.addScalar("UPDATED_BY", Hibernate.STRING)
							.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
				} else if (language.equalsIgnoreCase("Hindi")) {
					query.append("SELECT "
							+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.DISEASES_H\"PHENOTYPE\",GHRD.RISK_SCORE \"YOUR_RISK\","
							+ "GHSD.INTRODUCTION_H \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.GENE_VS_ENVIROMENT \"GENE_VS_ENVIROMENT\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES_H\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHSD.INTRINSIC_FACTORS_H\"INTRINSIC_FACTORS\",GHSD.LIFESTYLE_FACTORS_H\"LIFESTYLE_FACTORS\",GHSD.ASSOCIATED_MEDICAL_CONDITION_H\"ASSOCIATED_MEDICAL_CONDITIONS\",GHSD.GENETICS_H\"GENETICS\",GHSD.SIGNS_AND_SYMPTOMS_H\"SIGNS_AND_SYMPTOMS\",GHSD.RECOMMENDED_TESTS_H\"RECOMMENDED_TESTS\",GHRD.HIN_REPORT_LOC\"MAR_REPORT_LOC\",CASE WHEN GHRD.RISK_CATEGORY = 'High' THEN GHSD.DO_ACTION_H WHEN GHRD.RISK_CATEGORY = 'Typical'  THEN GHSD.RECOMMENDATION_FOR_RS_1_H WHEN GHRD.RISK_CATEGORY = 'Low' THEN GHSD.RECOMMENDATION_FOR_RS_LT_1_H END AS \"DO_ACTION\",CASE WHEN GHRD.RISK_CATEGORY ='High' THEN GHSD.DO_NOT_ACTION_H END AS  \"DO_NOT_ACTION\",GHRD.UPDATED_BY \"UPDATED_BY\""
							+ "FROM IHP_GENE_HEALTH_RESULT_2 GHRD "
							+ "LEFT OUTER JOIN IHP_GENE_HEALTH_MASTER_2 GHSD ON (GHRD.DISEASES = GHSD.DISEASES) WHERE");
					query.append(
							" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
					sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
							.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
							.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
							.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
							.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
							.addScalar("YOUR_RISK", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
							.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
							.addScalar("GENE_VS_ENVIROMENT", Hibernate.STRING).addScalar("SUMMARY", Hibernate.STRING)
							.addScalar("TYPE", Hibernate.STRING).addScalar("DO_ACTION", Hibernate.STRING)
							.addScalar("DO_NOT_ACTION", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
							.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("RISK_CATEGORY", Hibernate.STRING)
							.addScalar("INTRINSIC_FACTORS", Hibernate.STRING)
							.addScalar("LIFESTYLE_FACTORS", Hibernate.STRING)
							.addScalar("ASSOCIATED_MEDICAL_CONDITIONS", Hibernate.STRING)
							.addScalar("GENETICS", Hibernate.STRING).addScalar("SIGNS_AND_SYMPTOMS", Hibernate.STRING)
							.addScalar("RECOMMENDED_TESTS", Hibernate.STRING)
							.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("REPORT_VERSION", Hibernate.STRING)
							.addScalar("UPDATED_BY", Hibernate.STRING)
							.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
				} else {
					query.append("SELECT "
							+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.DISEASES\"PHENOTYPE\",GHRD.RISK_SCORE \"YOUR_RISK\","
							+ "GHSD.INTRODUCTION \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.GENE_VS_ENVIROMENT \"GENE_VS_ENVIROMENT\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHSD.INTRINSIC_FACTORS\"INTRINSIC_FACTORS\",GHSD.LIFESTYLE_FACTORS\"LIFESTYLE_FACTORS\",GHSD.ASSOCIATED_MEDICAL_CONDITIONS\"ASSOCIATED_MEDICAL_CONDITIONS\",GHSD.GENETICS\"GENETICS\",GHSD.SIGNS_AND_SYMPTOMS\"SIGNS_AND_SYMPTOMS\",GHSD.RECOMMENDED_TESTS\"RECOMMENDED_TESTS\",GHRD.ENG_REPORT_LOC\"ENG_REPORT_LOC\",CASE WHEN GHRD.RISK_CATEGORY = 'High' THEN GHSD.DO_ACTION WHEN GHRD.RISK_CATEGORY = 'Typical'  THEN GHSD.RECOMMENDATION_FOR_RS_1 WHEN GHRD.RISK_CATEGORY = 'Low' THEN GHSD.RECOMMENDATION_FOR_RS_LT_1 ELSE to_clob('NA') END AS \"DO_ACTION\",CASE WHEN GHRD.RISK_CATEGORY ='High' THEN GHSD.DO_NOT_ACTION   ELSE to_clob('NA') END AS  \"DO_NOT_ACTION\",GHRD.UPDATED_BY \"UPDATED_BY\""
							+ "FROM IHP_GENE_HEALTH_AVISA GHRD "
							+ "LEFT OUTER JOIN IHP_GENE_HEALTH_MASTER_2 GHSD ON (GHRD.DISEASES = GHSD.DISEASES) WHERE");
					query.append(
							" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
					sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
							.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
							.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
							.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
							.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
							.addScalar("YOUR_RISK", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
							.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
							.addScalar("GENE_VS_ENVIROMENT", Hibernate.STRING).addScalar("SUMMARY", Hibernate.STRING)
							.addScalar("TYPE", Hibernate.STRING).addScalar("DO_ACTION", Hibernate.STRING)
							.addScalar("DO_NOT_ACTION", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
							.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("RISK_CATEGORY", Hibernate.STRING)
							.addScalar("INTRINSIC_FACTORS", Hibernate.STRING)
							.addScalar("LIFESTYLE_FACTORS", Hibernate.STRING)
							.addScalar("ASSOCIATED_MEDICAL_CONDITIONS", Hibernate.STRING)
							.addScalar("GENETICS", Hibernate.STRING).addScalar("SIGNS_AND_SYMPTOMS", Hibernate.STRING)
							.addScalar("RECOMMENDED_TESTS", Hibernate.STRING)
							.addScalar("ENG_REPORT_LOC", Hibernate.STRING).addScalar("REPORT_VERSION", Hibernate.STRING)
							.addScalar("UPDATED_BY", Hibernate.STRING)
							.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
				}
			} else {

				query.append("SELECT "
						+ "GHRD.BARCODE \"BARCODE\",GHRD.MEMBER_ID \"MEMBER_ID\",GHRD.BENEFICARY_ID \"BENEFICARY_ID\",GHRD.EHR_ID \"EHR_ID\",GHRD.VISIT_ID \"VISIT_ID\",GHRD.NAME \"NAME\",GHRD.AGE \"AGE\",GHRD.GENDER \"GENDER\",GHSD.TRAITS\"PHENOTYPE\","
						+ "GHSD.INTRODUCTION \"DESCRIPTION\",GHSD.GENE_TESTED \"GENE_TESTED\",GHSD.PRIORITY \"PRIORITY\",GHSD.SUMMARY\"SUMMARY\",GHSD.TYPE\"TYPE\",GHSD.CATEGORIES\"CATEGORIES\",GHSD.SUB_PRI\"SUB_PRI\",GHRD.REPORT_VERSION\"REPORT_VERSION\",GHRD.RISK_CATEGORY\"RISK_CATEGORY\",GHRD.ENG_REPORT_LOC\"ENG_REPORT_LOC\",GHRD.MAR_REPORT_LOC\"MAR_REPORT_LOC\",GHRD.HIN_REPORT_LOC\"HIN_REPORT_LOC\","
						+ "GHRD.UPDATED_BY \"UPDATED_BY\"" + "FROM IHP_GENE_NUTRI_RESULT_2_GSI GHRD "
						+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GHSD ON (GHRD.TRAITS = GHSD.TRAITS) WHERE");
				query.append(" GHRD.BARCODE = '" + barcodeno + "' AND  GHRD.REPORT_VERSION = '" + version_type + "'");
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("MEMBER_ID", Hibernate.STRING).addScalar("BENEFICARY_ID", Hibernate.STRING)
						.addScalar("EHR_ID", Hibernate.STRING).addScalar("VISIT_ID", Hibernate.STRING)
						.addScalar("NAME", Hibernate.STRING).addScalar("AGE", Hibernate.STRING)
						.addScalar("GENDER", Hibernate.STRING).addScalar("PHENOTYPE", Hibernate.STRING)
						.addScalar("DESCRIPTION", Hibernate.STRING).addScalar("GENE_TESTED", Hibernate.STRING)
						.addScalar("PRIORITY", Hibernate.INTEGER).addScalar("SUMMARY", Hibernate.STRING)
						.addScalar("TYPE", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
						.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("REPORT_VERSION", Hibernate.STRING)
						.addScalar("RISK_CATEGORY", Hibernate.STRING).addScalar("ENG_REPORT_LOC", Hibernate.STRING)
						.addScalar("MAR_REPORT_LOC", Hibernate.STRING).addScalar("HIN_REPORT_LOC", Hibernate.STRING)
						.addScalar("UPDATED_BY", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
			}
		}
		sql.setFetchSize(50);

		@SuppressWarnings("unchecked")
		List<GeneReportDataPojo> AllGeneticsData = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return AllGeneticsData;

	}

	@Override
	public List<GeneReportDataPojo> getListOfGenNutriReportDataForAvisa(String barcodeno, String language,
			String version_type) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql;
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.1")
				|| version_type.equalsIgnoreCase("v2.2") || version_type.equalsIgnoreCase("v2.3")
				|| version_type.equalsIgnoreCase("v2.4")) {
			if (version_type.equalsIgnoreCase("v2.1")) {
				query.append("SELECT "
						+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAITS \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",GNRD.POSSIBLE_OUTCOME \"POSSIBLE_OUTCOME\","
						+ "GNSD.INTRODUCTION \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",GNSD.CATEGORIES\"CATEGORIES\",GNSD.SUB_PRI_28PARAM\"SUB_PRI\",GNRD.REPORT_VERSION\"REPORT_VERSION\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK END \"RECOMMENDATION_HIGH_RISK\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.MEANING_OF_HIGH WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.MEANING_OF_MEDIUM WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.MEANING_OF_LOW WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.MEANING_OF_TYPICAL END \"MEANING_OF_HIGH\""
						+ "FROM IHP_GENE_NUTRI_RESULT_2 GNRD "
						+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GNSD ON (GNRD.TRAITS = GNSD.TRAITS) WHERE ");
				query.append("GNRD.BARCODE = '" + barcodeno + "' AND GNRD.REPORT_VERSION = '" + version_type + "'");
			} else {
				if (language.equalsIgnoreCase("Marathi")) {
					query.append("SELECT "
							+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAITS_M \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",IGPO.POSSIBLE_OUTCOME_M \"POSSIBLE_OUTCOME\","
							+ "GNSD.INTRODUCTION_M \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",GNSD.CATEGORIES_M\"CATEGORIES\",GNSD.SUB_PRI\"SUB_PRI\",GNRD.REPORT_VERSION\"REPORT_VERSION\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK_M WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK_M WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK_M WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK_M END \"RECOMMENDATION_HIGH_RISK\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.MEANING_OF_HIGH_M WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.MEANING_OF_MEDIUM_M WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.MEANING_OF_LOW_M WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.MEANING_OF_TYPICAL_M END \"MEANING_OF_HIGH\""
							+ "FROM IHP_GENE_NUTRI_RESULT_2 GNRD "
							+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GNSD ON (GNRD.TRAITS = GNSD.TRAITS)LEFT OUTER JOIN IHP_GENE_POSSIBLE_OUTCOME_2 IGPO ON (GNRD.POSSIBLE_OUTCOME = IGPO.POSSIBLE_OUTCOME) WHERE ");

				} else if (language.equalsIgnoreCase("Hindi")) {
					query.append("SELECT "
							+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAITS_H \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",IGPO.POSSIBLE_OUTCOME_H \"POSSIBLE_OUTCOME\","
							+ "GNSD.INTRODUCTION_H \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",GNSD.CATEGORIES_H\"CATEGORIES\",GNSD.SUB_PRI\"SUB_PRI\",GNRD.REPORT_VERSION\"REPORT_VERSION\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK_H WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK_H WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK_H WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK_H END \"RECOMMENDATION_HIGH_RISK\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.MEANING_OF_HIGH_H WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.MEANING_OF_MEDIUM_H WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.MEANING_OF_LOW_H WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.MEANING_OF_TYPICAL_H END \"MEANING_OF_HIGH\""
							+ "FROM IHP_GENE_NUTRI_RESULT_2 GNRD "
							+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GNSD ON (GNRD.TRAITS = GNSD.TRAITS)LEFT OUTER JOIN IHP_GENE_POSSIBLE_OUTCOME_2 IGPO ON (GNRD.POSSIBLE_OUTCOME = IGPO.POSSIBLE_OUTCOME) WHERE ");

				} else {
					query.append("SELECT "
							+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAITS \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",GNRD.POSSIBLE_OUTCOME \"POSSIBLE_OUTCOME\","
							+ "GNSD.INTRODUCTION \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",GNSD.CATEGORIES\"CATEGORIES\",GNSD.SUB_PRI\"SUB_PRI\",GNRD.REPORT_VERSION\"REPORT_VERSION\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK END \"RECOMMENDATION_HIGH_RISK\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.MEANING_OF_HIGH WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.MEANING_OF_MEDIUM WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.MEANING_OF_LOW WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.MEANING_OF_TYPICAL END \"MEANING_OF_HIGH\""
							+ "FROM IHP_GENE_NUTRI_AVISA GNRD "
							+ "LEFT OUTER JOIN IHP_GENE_NUTRI__MASTER_2 GNSD ON (GNRD.TRAITS = GNSD.TRAITS) WHERE ");

				}
				query.append("GNRD.BARCODE = '" + barcodeno + "' AND GNRD.REPORT_VERSION = '" + version_type + "'");
			}

			sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
					.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
					.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
					.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
					.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("RISK_CATEGORY", Hibernate.STRING)
					.addScalar("POSSIBLE_OUTCOME", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
					.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
					.addScalar("SUMMARY", Hibernate.STRING).addScalar("TYPE", Hibernate.STRING)
					.addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
					.addScalar("MEANING_OF_HIGH", Hibernate.STRING).addScalar("CATEGORIES", Hibernate.STRING)
					.addScalar("SUB_PRI", Hibernate.INTEGER).addScalar("REPORT_VERSION", Hibernate.STRING)

					.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		} else {
			if (language.equalsIgnoreCase("Marathi")) {
				query.append("SELECT "
						+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAIT \"PHENOTYPE\",GNSD.TRAIT_M \"DISEASE_M\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",IGPO.POSSIBLE_OUTCOME_M\"POSSIBLE_OUTCOME\","
						+ "GNSD.DESCRIPTION_M \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY_M\"SUMMARY\",GNSD.TYPE\"TYPE\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK_M WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK_M WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK_M WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK_M END \"RECOMMENDATION_HIGH_RISK\""
						+ "FROM IHP_GENE_NUTRI_PANEL_RESULT GNRD "
						+ "RIGHT OUTER JOIN IHP_GENE_NUTRI_PANEL_MASTER GNSD ON (GNRD.TRAIT = GNSD.TRAIT) LEFT OUTER JOIN IHP_GENE_POSSIBLE_OUTCOME_DATA IGPO ON (GNRD.POSSIBLE_OUTCOME = IGPO.POSSIBLE_OUTCOME)  WHERE ");
				query.append("GNRD.BARCODE = '" + barcodeno + "' ");
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
						.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
						.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
						.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("DISEASE_M", Hibernate.STRING)
						.addScalar("RISK_CATEGORY", Hibernate.STRING).addScalar("POSSIBLE_OUTCOME", Hibernate.STRING)
						.addScalar("DESCRIPTION", Hibernate.STRING).addScalar("GENE_TESTED", Hibernate.STRING)
						.addScalar("PRIORITY", Hibernate.INTEGER).addScalar("SUMMARY", Hibernate.STRING)
						.addScalar("TYPE", Hibernate.STRING).addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));

			} else if (language.equalsIgnoreCase("Hindi")) {
				query.append("SELECT "
						+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAIT \"PHENOTYPE\",GNSD.TRAIT_H \"DISEASE_M\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",IGPO.POSSIBLE_OUTCOME_H\"POSSIBLE_OUTCOME\","
						+ "GNSD.DESCRIPTION_H \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY_H\"SUMMARY\",GNSD.TYPE\"TYPE\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK_H WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK_H WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK_H WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK_H END \"RECOMMENDATION_HIGH_RISK\""
						+ "FROM IHP_GENE_NUTRI_PANEL_RESULT GNRD "
						+ "RIGHT OUTER JOIN IHP_GENE_NUTRI_PANEL_MASTER GNSD ON (GNRD.TRAIT = GNSD.TRAIT) LEFT OUTER JOIN IHP_GENE_POSSIBLE_OUTCOME_DATA IGPO ON (GNRD.POSSIBLE_OUTCOME = IGPO.POSSIBLE_OUTCOME)  WHERE ");
				query.append("GNRD.BARCODE = '" + barcodeno + "' ");
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
						.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
						.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
						.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("DISEASE_M", Hibernate.STRING)
						.addScalar("RISK_CATEGORY", Hibernate.STRING).addScalar("POSSIBLE_OUTCOME", Hibernate.STRING)
						.addScalar("DESCRIPTION", Hibernate.STRING).addScalar("GENE_TESTED", Hibernate.STRING)
						.addScalar("PRIORITY", Hibernate.INTEGER).addScalar("SUMMARY", Hibernate.STRING)
						.addScalar("TYPE", Hibernate.STRING).addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));

			} else {

				query.append("SELECT "
						+ "GNRD.BARCODE \"BARCODE\",GNRD.BENEFICARY_ID \"BENEFICARY_ID\",GNRD.EHR_ID \"EHR_ID\",GNRD.VISIT_ID \"VISIT_ID\",GNRD.NAME \"NAME\",GNRD.AGE \"AGE\",GNRD.GENDER \"GENDER\",GNSD.TRAIT \"PHENOTYPE\",GNRD.RISK_CATEGORY \"RISK_CATEGORY\",GNRD.POSSIBLE_OUTCOME \"POSSIBLE_OUTCOME\","
						+ "GNSD.DESCRIPTION \"DESCRIPTION\",GNSD.GENE_TESTED \"GENE_TESTED\",GNSD.PRIORITY \"PRIORITY\",GNSD.SUMMARY\"SUMMARY\",GNSD.TYPE\"TYPE\",CASE WHEN GNRD.RISK_CATEGORY = 'High' THEN GNSD.RECOMMENDATION_HIGH_RISK WHEN GNRD.RISK_CATEGORY ='Medium'  THEN GNSD.RECOMMENDATION_MEDIUM_RISK WHEN GNRD.RISK_CATEGORY ='Low'  THEN GNSD.RECOMMENDATION_LOW_RISK WHEN GNRD.RISK_CATEGORY ='Typical'  THEN GNSD.RECOMMENDATION_TYPICAL_RISK END \"RECOMMENDATION_HIGH_RISK\""
						+ "FROM IHP_GENE_NUTRI_PANEL_RESULT GNRD "
						+ "RIGHT OUTER JOIN IHP_GENE_NUTRI_PANEL_MASTER GNSD ON (GNRD.TRAIT = GNSD.TRAIT) WHERE ");
				query.append("GNRD.BARCODE = '" + barcodeno + "'");
				sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
						.addScalar("BENEFICARY_ID", Hibernate.STRING).addScalar("EHR_ID", Hibernate.STRING)
						.addScalar("VISIT_ID", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
						.addScalar("AGE", Hibernate.STRING).addScalar("GENDER", Hibernate.STRING)
						.addScalar("PHENOTYPE", Hibernate.STRING).addScalar("RISK_CATEGORY", Hibernate.STRING)
						.addScalar("POSSIBLE_OUTCOME", Hibernate.STRING).addScalar("DESCRIPTION", Hibernate.STRING)
						.addScalar("GENE_TESTED", Hibernate.STRING).addScalar("PRIORITY", Hibernate.INTEGER)
						.addScalar("SUMMARY", Hibernate.STRING).addScalar("TYPE", Hibernate.STRING)
						.addScalar("RECOMMENDATION_HIGH_RISK", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
			}
		}
		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<GeneReportDataPojo> AllGeneticsData = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return AllGeneticsData;
	}

	@Override
	public List<GeneReportDataPojo> getAllBarcodeDataForBulkReportOfAvisa(String version_type, String lang) {
		DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		Date date = new Date();
		String todaysdate = dateFormat.format(date);
		List<GeneReportDataPojo> familydata = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.4")) {
			query.append(
					"select DISTINCT BARCODE as BARCODE,LANGUAGE as STATUS,NAME as NAME,REPORT_VERSION as REPORT_VERSION from IHP_GENE_HEALTH_AVISA where DATE_OF_DATA_INSERT BETWEEN to_date('05-06-2025 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('30-11-2025 23:59:59', 'dd-mm-yyyy HH24:MI:SS') AND BULK_PERM='Okay' AND REPORT_STATUS is null AND REPORT_VERSION ='"
							+ version_type + "'");
		} else {
			query.append(
					"select DISTINCT BARCODE as BARCODE,LANGUAGE as STATUS,NAME as NAME,REPORT_VERSION as REPORT_VERSION from IHP_GENE_NUTRI_AVISA where DATE_OF_DATA_INSERT BETWEEN to_date('05-06-2025 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('30-11-2025 23:59:59', 'dd-mm-yyyy HH24:MI:SS') AND BULK_PERM='Okay' AND REPORT_STATUS is null  AND  REPORT_VERSION ='"
							+ version_type + "'");
		}
		System.out.println(query);
		Query sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
				.addScalar("STATUS", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
				.addScalar("REPORT_VERSION", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		familydata = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return familydata;
	}

	@Override
	public List<GeneReportDataPojo> getAllBarcodeDataForBulkReportOfLifespan(String version_type, String lang) {
		DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		Date date = new Date();
		String todaysdate = dateFormat.format(date);
		List<GeneReportDataPojo> familydata = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		if (version_type.equalsIgnoreCase("v2") || version_type.equalsIgnoreCase("v2.4")) {
			query.append(
					"select DISTINCT BARCODE as BARCODE,LANGUAGE as STATUS,NAME as NAME,REPORT_VERSION as REPORT_VERSION from IHP_GENE_HEALTH_LIFESPAN where DATE_OF_DATA_INSERT BETWEEN to_date('12-09-2025 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('30-11-2025 23:59:59', 'dd-mm-yyyy HH24:MI:SS') AND BULK_PERM='Okay' AND REPORT_STATUS is null AND REPORT_VERSION ='"
							+ version_type + "'");
		} else {
			query.append(
					"select DISTINCT BARCODE as BARCODE,LANGUAGE as STATUS,NAME as NAME,REPORT_VERSION as REPORT_VERSION from IHP_GENE_NUTRI_LIFESPAN where DATE_OF_DATA_INSERT BETWEEN to_date('01-09-2021 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('30-11-2025 23:59:59', 'dd-mm-yyyy HH24:MI:SS') AND BULK_PERM='Okay' AND REPORT_STATUS is null  AND  REPORT_VERSION ='"
							+ version_type + "'");
		}
		System.out.println(query);
		Query sql = session.createSQLQuery(query.toString()).addScalar("BARCODE", Hibernate.STRING)
				.addScalar("STATUS", Hibernate.STRING).addScalar("NAME", Hibernate.STRING)
				.addScalar("REPORT_VERSION", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(GeneReportDataPojo.class));
		familydata = (List<GeneReportDataPojo>) sql.list();
		session.close();
		return familydata;
	}

	@Override
	public List<GeneCounselingReportPojo> getCustAddtionalRemarkDetails(String beneficary_id, String version_type, String brand) {
	    Session session = sessionFactory.openSession();
	    StringBuffer query = new StringBuffer(300);

	    // Build query dynamically based on version_type
	    if (version_type.equalsIgnoreCase("V2")) {
	        query.append(
	            "SELECT DISTINCT (IGHR.AGE) AS age, IGHR.bmi_type AS BMI_TYPE, " +
	            "CASE " +
	            " WHEN IGHR.AGE < 15 THEN TO_CHAR(IGHCAAR.CHILD) " +
	            " WHEN IGHR.AGE < 18 AND IGHR.AGE > 14 THEN TO_CHAR(IGHCAAR.TEENAGER) " +
	            " WHEN IGHR.AGE > 17 THEN TO_CHAR(IGHCAAR.ADULT) " +
	            "END AS addtional_remarks " +
	            "FROM IHP_GENE_NUTRI_RESULT_2 IGHR " +
	            "LEFT OUTER JOIN IHP_GENE_COUNS_AUTO_ADD_REMARK IGHCAAR " +
	            "ON (IGHR.REPORT_VERSION = IGHCAAR.REPORT_VERSION) " +
	            "WHERE IGHR.BENEFICARY_ID = :beneficary_id " +
	            "AND IGHR.REPORT_VERSION = 'v2' " +
	            "AND IGHCAAR.BRAND = :brand"
	        );
	    } else if (version_type.equalsIgnoreCase("V2.3")) {
	        query.append(
	            "SELECT DISTINCT (IGHR.AGE) AS age, IGHR.bmi_type AS BMI_TYPE, " +
	            "CASE " +
	            " WHEN IGHR.AGE < 15 THEN TO_CHAR(IGHCAAR.CHILD) " +
	            " WHEN IGHR.AGE < 18 AND IGHR.AGE > 14 THEN TO_CHAR(IGHCAAR.TEENAGER) " +
	            " WHEN IGHR.AGE > 17 THEN TO_CHAR(IGHCAAR.ADULT) " +
	            "END AS addtional_remarks " +
	            "FROM IHP_GENE_NUTRI_RESULT_2 IGHR " +
	            "LEFT OUTER JOIN IHP_GENE_COUNS_AUTO_ADD_REMARK IGHCAAR " +
	            "ON (IGHR.REPORT_VERSION = IGHCAAR.REPORT_VERSION) " +
	            "WHERE IGHR.BENEFICARY_ID = :beneficary_id " +
	            "AND IGHR.REPORT_VERSION = 'v2.3' " +
	            "AND IGHCAAR.BRAND = :brand"
	        );
	    } else {
	        query.append(
	            "SELECT DISTINCT (IGHR.AGE) AS age, IGHR.bmi_type AS BMI_TYPE, " +
	            "CASE " +
	            " WHEN IGHR.AGE < 15 THEN TO_CHAR(IGHCAAR.CHILD) " +
	            " WHEN IGHR.AGE < 18 AND IGHR.AGE > 14 THEN TO_CHAR(IGHCAAR.TEENAGER) " +
	            " WHEN IGHR.AGE > 17 THEN TO_CHAR(IGHCAAR.ADULT) " +
	            "END AS addtional_remarks " +
	            "FROM IHP_GENE_NUTRI_RESULT_2 IGHR " +
	            "LEFT OUTER JOIN IHP_GENE_COUNS_AUTO_ADD_REMARK IGHCAAR " +
	            "ON (IGHR.REPORT_VERSION = IGHCAAR.REPORT_VERSION) " +
	            "WHERE IGHR.BENEFICARY_ID = :beneficary_id " +
	            "AND IGHR.REPORT_VERSION = 'v2.2' " +
	            "AND IGHCAAR.BRAND = :brand"
	        );
	    }

	    Query sql = session.createSQLQuery(query.toString())
	            .addScalar("age", Hibernate.STRING)
	            .addScalar("bmi_type", Hibernate.STRING)
	            .addScalar("addtional_remarks", Hibernate.STRING)
	            .setResultTransformer(Transformers.aliasToBean(GeneCounselingReportPojo.class));

	    // Set parameters safely
	    sql.setParameter("beneficary_id", beneficary_id);
	    sql.setParameter("brand", brand);

	    sql.setFetchSize(50);

	    @SuppressWarnings("unchecked")
	    List<GeneCounselingReportPojo> additionalRemark = sql.list();

	    session.close();
	    return additionalRemark;
	}


}