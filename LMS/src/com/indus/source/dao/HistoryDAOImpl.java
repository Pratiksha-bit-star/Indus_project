package com.indus.source.dao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.log4j.Logger;
import org.hibernate.Criteria;
import org.hibernate.Hibernate;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.LogicalExpression;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import com.indus.security.CRMUser;
import com.indus.source.beans.FeedbackExportBean;
import com.indus.source.export.ExportData;
import com.indus.source.process.AllLead;
import com.indus.source.process.ClobAllLead;

@Repository
public class HistoryDAOImpl implements HistoryDAO {

	@Autowired
	private SessionFactory sessionFactory;

	Session session;

	static final Logger logger = Logger.getLogger("HistoryDAOImpl.class");

	@SuppressWarnings("unchecked")
	@Override
	public List<ClobAllLead> getHistory(String emailid, String mobno, String recordId, String cname) {
		Session session = sessionFactory.openSession();
		int recNo = 0;
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		if (emailid == null || emailid.trim().length() == 0) {
			emailid = null;
		}
		if (cname == null || cname.trim().length() == 0) {
			cname = null;
		}

		if (mobno == null || mobno.trim().length() == 0) {
			mobno = null;
		}
		if (recordId != null && recordId.trim().length() != 0 && !recordId.isEmpty()) {
			recNo = Integer.parseInt(recordId);
		}

		Transaction tx = session.beginTransaction();
		Criteria cr = session.createCriteria(ClobAllLead.class);
		cr.add(Restrictions.eq("enable", 1));

		{
			if ((user.getDepartment().equalsIgnoreCase("ECOMMERCE"))
					|| (user.getDepartment().equalsIgnoreCase("EMPANELMENT"))) {
				cr.add(Restrictions.ne("substatus", "Assign To Empanelment"));
				cr.add(Restrictions.ne("source", "EMPANELMENT"));
			}
			
			/*
			 * else{ cr.add(Restrictions.eq("substatus","Assign To Empanelment"));
			 * cr.add(Restrictions.eq("source","EMPANELMENT")); }
			 */
			// }

			Criterion mail = Restrictions.like("email", emailid + "%");
			Criterion ph1 = Restrictions.like("contno", mobno + "%");
			Criterion ph2 = Restrictions.like("contno", "%" + mobno);
			Criterion recId = Restrictions.eq("record_id", recNo);
			Criterion clientNameCr = Restrictions.like("clientname", "%" + cname + "%").ignoreCase();
			if ("CORPORATE".equalsIgnoreCase(user.getDepartment())) {
				//cr.add(Restrictions.like("substatus", "Assign To Corporate%"));
				
			}
			Criterion altMo1 = Restrictions.like("alternateno", mobno + "%");
			Criterion altMo2 = Restrictions.like("alternateno", "%" + mobno);
			
			LogicalExpression orExp1;
			LogicalExpression orExp2;
			LogicalExpression orExp3;
			LogicalExpression orExp4;
			orExp1 = Restrictions.or(ph1, ph2);
			orExp2 = Restrictions.or(altMo1, altMo2);
			if (mobno != null && emailid == null && (recordId.length() == 0) && cname == null) {
				orExp4 = Restrictions.or(orExp1, orExp2);
				cr.add(orExp4);

			} else if (!(recordId.length() == 0) && mobno == null && emailid == null && cname == null) {
				cr.add(recId);

			} else if (emailid != null && (recordId.length() == 0) && mobno == null && cname == null) {
				cr.add(mail);
			} else if (cname != null && (recordId.length() == 0) && mobno == null && emailid == null) {
				cr.add(clientNameCr);
			} else if (!(recordId.length() == 0) && mobno != null && emailid == null) {
				orExp3 = Restrictions.or(orExp1, orExp2);
				orExp4 = Restrictions.and(orExp3, recId);
				cr.add(orExp4);
			} else if (emailid != null && mobno != null && (recordId.length() == 0)) {
				orExp3 = Restrictions.or(orExp1, orExp2);
				orExp4 = Restrictions.and(orExp3, mail);
				cr.add(orExp4);

			} else if (emailid != null && !(recordId.length() == 0) && mobno == null) {
				orExp4 = Restrictions.and(mail, recId);
				cr.add(orExp4);
			} else if (emailid != null && mobno != null && !(recordId.length() == 0)) {
				orExp3 = Restrictions.and(Restrictions.or(orExp1, orExp2), recId);
				orExp4 = Restrictions.and(orExp3, mail);
				cr.add(orExp4);
			}
			cr.addOrder(Order.desc("record_id"));
			cr.setFetchSize(50);
			List<ClobAllLead> historylist = null;
			try {
				historylist = cr.list();
				logger.info(historylist);
			} catch (Exception exception) {
				historylist = new ArrayList<ClobAllLead>();
			} finally {
				session.flush();
				tx.commit();
				session.close();
			}
			System.out.println("historylist : " + historylist);
			return historylist;
		}
	}

	@Override
	public List<ExportData> getExport(String statdate, String enddate, String callerName, String leadStatus,
			String source) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		StringBuffer sb = new StringBuffer(150);
		sb.append("select ");
		sb.append("alllead.RECORD_ID as \"record_id\",");
		sb.append("alllead.LEAD_DATE as \"ldate\",");
		sb.append("alllead.ASSIGN_DATE as \"assigndate\",");
		sb.append("alllead.SOURCE as \"source\",");
		sb.append("alllead.CLIENT_NAME as \"clientname\",");
		sb.append("alllead.CALLER_NAME as \"callername\",");
		sb.append("alllead.CONTACT_NO as \"contno\",");
		sb.append("alllead.EMAIL as \"email\",");
		sb.append("alllead.CITY as \"city\",");
		sb.append("alllead.QUERY as \"query\",");
		sb.append("alllead.DISTRIBUTEDBY as \"distruby\",");
		sb.append("alllead.SOURCE_THROUGH as \"sourth\",");
		sb.append("alllead.ALTERNATE_NO as \"alternateno\",");
		sb.append("alllead.AGE as \"age\",");
		sb.append("alllead.GENDER as \"gender\",");
		sb.append("allfeedback2.CURRENT_STATUS as \"substatus\",");
		sb.append("allfeedback2.CURRENT_DATE as \"currentdate\",");
		sb.append("allfeedback2.FOLLOWUP_DATES as \"followdate\",");
		// sb.append("allfeedback2.Quote_send_date as \"Quote_send_date\",");
		sb.append("allfeedback2.STATUS as \"status\",");
		sb.append("allfeedback2.OPENCLOSED as \"openclosed\",");
		sb.append("allfeedback2.AREA as \"area\",");
		sb.append("allfeedback2.VALID_INVALID as \"validinvalid\",");
		sb.append("allfeedback2.VALIIN_REASON as \"validinreason\", ");
		sb.append("subscriber.UTM_SOURCE as \"utmSource\",");
		sb.append("subscriber.UTM_MEDIUM as \"utmMedium\",");
		sb.append("subscriber.UTM_CAMPAIGN as \"utmCampaign\",");
		sb.append("subscriber.UTM_TERM as \"utmTerm\",");
		sb.append("subscriber.UTM_GROUP as \"utmGroup\", ");
		sb.append("subscriber.SOURCE_LANDINGPAGE as \"sourceLandingpage\", ");
		sb.append("alllead.PKG_PITCHED as \"pkg_pitched\", ");
		sb.append("alllead.PKG_PITCHED_STATUS as \"pkg_pitched_status\", ");
		sb.append("alllead.PKG_PITCHED_COUNT as \"pkg_pitched_count\", ");
		sb.append("alllead.RATE_CUSTOMER as \"rate_customer\", ");
		sb.append("alllead.COVID_19_RESULT as \"covid_19_result\", ");
		sb.append("alllead.SANITIZER_100_ML as \"s_100_ML\", ");
		sb.append("alllead.SANITIZER_200_ML as \"s_200_ML\", ");
		sb.append("alllead.SANITIZER_500_ML as \"s_500_ML\", ");
		sb.append("alllead.SANITIZER_1_LTS as \"s_1_LTS\", ");
		sb.append("alllead.SANITIZER_5_LTS as \"s_5_LTS\", ");
		sb.append("alllead.SANITIZER_10_LTS as \"s_10_LTS\", ");
		sb.append("alllead.TOTAL_SANITIZER_BOX_QTY as \"total_box_qty\", ");
		sb.append("alllead.SALE_DONE_AMOUNT as \"Sale_Done_Amount\", ");
		sb.append("alllead.RECEIPT_NO as \"receipt_no\", ");
		sb.append("alllead.OLD_MEMBER_ID as \"old_member_id\", ");
		sb.append("alllead.NEW_MEMBER_ID as \"new_member_id\", ");
		sb.append("alllead.PACKAGE_TYPE as \"package_type\", ");
		sb.append("alllead.TOTAL_PRICE as \"total_price\", ");
		sb.append("alllead.ADDITIONAL_TEST_PRICE as \"additional_test_price\", ");
		sb.append("alllead.DISCOUNTED_NONDISCOUNTED as \"discounted_non_discounted\", ");
		sb.append("alllead.COLLECT_BY as \"collect_by\", ");
		sb.append("alllead.PAY_MODE as \"pay_mode\", ");
		sb.append("alllead.BANK_OFFER as \"bank_offer\", ");
		sb.append("alllead.FRESH_CALLABLE as \"fresh_callable\", ");
		sb.append("alllead.DM_REGULAR as \"dm_regular\", ");

		sb.append("subscriber.OTPV as \"otpv\" ");

		sb.append(" FROM ");
		sb.append("    LEAD_ALLSOURCE alllead ");
		sb.append("LEFT OUTER JOIN");
		sb.append("   (  select");
		sb.append("          max(FEEDBACK_ID) FEEDBACK_ID, RECORD_ID");
		sb.append("       from");
		sb.append("          LEAD_ALLSOURCE_FEEDBACK");
		sb.append("       GROUP BY RECORD_ID");
		sb.append("    ) allfeedback1 ");
		sb.append("ON  ( alllead.RECORD_ID = allfeedback1.RECORD_ID) ");
		sb.append("LEFT OUTER JOIN");
		sb.append("   LEAD_ALLSOURCE_FEEDBACK allfeedback2 ");
		sb.append("ON ( allfeedback1.FEEDBACK_ID = allfeedback2.FEEDBACK_ID) ");
		sb.append("LEFT OUTER JOIN ");
		sb.append("   IHP_PROCESSING processing ");
		sb.append("ON  (alllead.RECORD_ID = processing.RECORD_ID)");
		sb.append("LEFT OUTER JOIN");
		sb.append("   SUBSCRIBER_CONTACT_DETAILS subscriber ");
		sb.append("ON (processing.QUE_ID = subscriber.RECORD_ID) ");
		sb.append("WHERE");
		sb.append("   (");
		sb.append("       alllead.LEAD_DATE between to_date(' " + statdate
				+ " 12:00:00 AM', 'dd-mm-yyyy HH:MI:SS am') and to_date('" + enddate
				+ " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm')");
		sb.append("   )");
		sb.append("AND alllead.ENABLE=1 ");
		sb.append("AND (");
		sb.append("        alllead.LEAD_STATUS='open'");
		sb.append("     OR alllead.LEAD_STATUS='close'");
		sb.append("    )");
		sb.append(" ");

		sb.append(generateWhereClauseForExport(callerName, leadStatus, source));
		sb.append(" order by alllead.record_id desc");

		Query query = session.createSQLQuery(sb.toString()).addScalar("record_id", Hibernate.INTEGER)
				.addScalar("ldate", Hibernate.TIMESTAMP).addScalar("assigndate", Hibernate.TIMESTAMP)
				.addScalar("source", Hibernate.STRING).addScalar("clientname", Hibernate.STRING)
				.addScalar("callername", Hibernate.STRING).addScalar("contno", Hibernate.STRING)
				.addScalar("email", Hibernate.STRING).addScalar("city", Hibernate.STRING)
				.addScalar("query", Hibernate.STRING).addScalar("distruby", Hibernate.STRING)
				.addScalar("sourth", Hibernate.STRING).addScalar("alternateno", Hibernate.STRING)
				.addScalar("age", Hibernate.STRING).addScalar("gender", Hibernate.STRING)
				.addScalar("substatus", Hibernate.STRING).addScalar("currentdate", Hibernate.TIMESTAMP)
				.addScalar("followdate", Hibernate.TIMESTAMP)
				// .addScalar("Quote_send_date", Hibernate.TIMESTAMP)
				.addScalar("status", Hibernate.STRING).addScalar("openclosed", Hibernate.STRING)
				.addScalar("area", Hibernate.STRING).addScalar("validinvalid", Hibernate.STRING)
				.addScalar("validinreason", Hibernate.STRING).addScalar("utmSource", Hibernate.STRING)
				.addScalar("utmMedium", Hibernate.STRING).addScalar("utmCampaign", Hibernate.STRING)
				.addScalar("utmTerm", Hibernate.STRING).addScalar("utmGroup", Hibernate.STRING)
				.addScalar("sourceLandingpage", Hibernate.STRING).addScalar("pkg_pitched", Hibernate.STRING)
				.addScalar("pkg_pitched_status", Hibernate.STRING).addScalar("pkg_pitched_count", Hibernate.INTEGER)
				.addScalar("rate_customer", Hibernate.STRING).addScalar("covid_19_result", Hibernate.STRING)
				.addScalar("s_100_ML", Hibernate.INTEGER).addScalar("s_200_ML", Hibernate.INTEGER)
				.addScalar("s_500_ML", Hibernate.INTEGER).addScalar("s_1_LTS", Hibernate.INTEGER)
				.addScalar("s_5_LTS", Hibernate.INTEGER).addScalar("s_10_LTS", Hibernate.INTEGER)
				.addScalar("total_box_qty", Hibernate.INTEGER).addScalar("Sale_Done_Amount", Hibernate.INTEGER)
				.addScalar("receipt_no", Hibernate.STRING).addScalar("old_member_id", Hibernate.STRING)
				.addScalar("new_member_id", Hibernate.STRING).addScalar("package_type", Hibernate.STRING)
				.addScalar("total_price", Hibernate.INTEGER).addScalar("additional_test_price", Hibernate.INTEGER)
				.addScalar("discounted_non_discounted", Hibernate.STRING).addScalar("collect_by", Hibernate.STRING)
				.addScalar("pay_mode", Hibernate.STRING).addScalar("bank_offer", Hibernate.STRING)
				.addScalar("fresh_callable", Hibernate.STRING).addScalar("dm_regular", Hibernate.STRING)
				.addScalar("otpv", Hibernate.STRING).setResultTransformer(Transformers.aliasToBean(ExportData.class));
		query.setFetchSize(100);

		@SuppressWarnings("unchecked")
		List<ExportData> getExport = (List<ExportData>) query.list();

		Map<Integer, String> feedbackMap = getFeedbackMap(statdate, enddate, callerName, leadStatus, source,
				"assigndate");
		session.flush();
		tx.commit();
		session.close();

		for (ExportData data : getExport) {
			data.setToDataString(feedbackMap.get(data.getRecord_id()));
		}
		return getExport;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<ExportData> getFollowUpExport(String statdate, String enddate, String callerName, String leadStatus,
			String source) {
		List<ExportData> getExport = new ArrayList<ExportData>();
		try {
			Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			StringBuffer sb = new StringBuffer(150);
			sb.append("select ");
			sb.append("alllead.RECORD_ID as \"record_id\",");
			sb.append("alllead.LEAD_DATE as \"ldate\",");
			sb.append("alllead.ASSIGN_DATE as \"assigndate\",");
			sb.append("alllead.SOURCE as \"source\",");
			sb.append("alllead.CLIENT_NAME as \"clientname\",");
			sb.append("alllead.CALLER_NAME as \"callername\",");
			sb.append("alllead.CONTACT_NO as \"contno\",");
			sb.append("alllead.EMAIL as \"email\",");
			sb.append("alllead.CITY as \"city\",");
			sb.append("alllead.QUERY as \"query\",");
			sb.append("alllead.DISTRIBUTEDBY as \"distruby\",");
			sb.append("alllead.SOURCE_THROUGH as \"sourth\",");
			sb.append("alllead.ALTERNATE_NO as \"alternateno\",");
			sb.append("alllead.AGE as \"age\",");
			sb.append("alllead.GENDER as \"gender\",");
			sb.append("allfeedback2.CURRENT_STATUS as \"substatus\",");
			sb.append("allfeedback2.CURRENT_DATE as \"currentdate\",");
			sb.append("allfeedback2.FOLLOWUP_DATES as \"followdate\",");
			sb.append("allfeedback2.STATUS as \"status\",");
			sb.append("allfeedback2.OPENCLOSED as \"openclosed\",");
			sb.append("allfeedback2.AREA as \"area\",");
			sb.append("allfeedback2.VALID_INVALID as \"validinvalid\",");
			sb.append("allfeedback2.VALIIN_REASON as \"validinreason\", ");
			sb.append("subscriber.UTM_SOURCE as \"utmSource\",");
			sb.append("subscriber.UTM_MEDIUM as \"utmMedium\",");
			sb.append("subscriber.UTM_CAMPAIGN as \"utmCampaign\",");
			sb.append("subscriber.UTM_TERM as \"utmTerm\",");
			sb.append("subscriber.UTM_GROUP as \"utmGroup\", ");
			sb.append("subscriber.SOURCE_LANDINGPAGE as \"sourceLandingpage\", ");
			sb.append("alllead.PKG_PITCHED as \"pkg_pitched\", ");
			sb.append("alllead.PKG_PITCHED_STATUS as \"pkg_pitched_status\", ");
			sb.append("alllead.PKG_PITCHED_COUNT as \"pkg_pitched_count\", ");
			sb.append("alllead.RATE_CUSTOMER as \"rate_customer\", ");
			sb.append("alllead.COVID_19_RESULT as \"covid_19_result\", ");
			sb.append("alllead.SANITIZER_100_ML as \"s_100_ML\", ");
			sb.append("alllead.SANITIZER_200_ML as \"s_200_ML\", ");
			sb.append("alllead.SANITIZER_500_ML as \"s_500_ML\", ");
			sb.append("alllead.SANITIZER_1_LTS as \"s_1_LTS\", ");
			sb.append("alllead.SANITIZER_5_LTS as \"s_5_LTS\", ");
			sb.append("alllead.SANITIZER_10_LTS as \"s_10_LTS\", ");
			sb.append("alllead.TOTAL_SANITIZER_BOX_QTY as \"total_box_qty\", ");
			sb.append("subscriber.OTPV as \"otpv\" ");
			sb.append(" FROM ");
			sb.append("    LEAD_ALLSOURCE alllead ");
			sb.append("LEFT OUTER JOIN");
			sb.append("   (  select");
			sb.append("          max(FEEDBACK_ID) FEEDBACK_ID, RECORD_ID");
			sb.append("       from");
			sb.append("          LEAD_ALLSOURCE_FEEDBACK");
			sb.append("       GROUP BY RECORD_ID");
			sb.append("    ) allfeedback1 ");
			sb.append("ON  ( alllead.RECORD_ID = allfeedback1.RECORD_ID) ");
			sb.append("LEFT OUTER JOIN");
			sb.append("   LEAD_ALLSOURCE_FEEDBACK allfeedback2 ");
			sb.append("ON ( allfeedback1.FEEDBACK_ID = allfeedback2.FEEDBACK_ID) ");
			sb.append("LEFT OUTER JOIN ");
			sb.append("   IHP_PROCESSING processing ");
			sb.append("ON  (alllead.RECORD_ID = processing.RECORD_ID)");
			sb.append("LEFT OUTER JOIN");
			sb.append("   SUBSCRIBER_CONTACT_DETAILS subscriber ");
			sb.append("ON (processing.QUE_ID = subscriber.RECORD_ID) ");
			sb.append("WHERE");
			sb.append("   (");
			sb.append("       alllead.FOLLOWUP_DATES between to_date(' " + statdate
					+ " 12:00:00 AM', 'dd-mm-yyyy HH:MI:SS am') and to_date('" + enddate
					+ " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm')");
			sb.append("   )");
			sb.append("AND alllead.ENABLE=1 ");
			sb.append(" ");
			sb.append(generateWhereClauseForExport(callerName, "", source));
			sb.append(" order by alllead.record_id desc");

			Query query = session.createSQLQuery(sb.toString()).addScalar("record_id", Hibernate.INTEGER)
					.addScalar("ldate", Hibernate.TIMESTAMP).addScalar("assigndate", Hibernate.TIMESTAMP)
					.addScalar("source", Hibernate.STRING).addScalar("clientname", Hibernate.STRING)
					.addScalar("callername", Hibernate.STRING).addScalar("contno", Hibernate.STRING)
					.addScalar("email", Hibernate.STRING).addScalar("city", Hibernate.STRING)
					.addScalar("query", Hibernate.STRING).addScalar("distruby", Hibernate.STRING)
					.addScalar("sourth", Hibernate.STRING).addScalar("alternateno", Hibernate.STRING)
					.addScalar("age", Hibernate.STRING).addScalar("gender", Hibernate.STRING)
					.addScalar("substatus", Hibernate.STRING).addScalar("currentdate", Hibernate.TIMESTAMP)
					.addScalar("followdate", Hibernate.TIMESTAMP).addScalar("status", Hibernate.STRING)
					.addScalar("openclosed", Hibernate.STRING).addScalar("area", Hibernate.STRING)
					.addScalar("validinvalid", Hibernate.STRING).addScalar("validinreason", Hibernate.STRING)
					.addScalar("utmSource", Hibernate.STRING).addScalar("utmMedium", Hibernate.STRING)
					.addScalar("utmCampaign", Hibernate.STRING).addScalar("utmTerm", Hibernate.STRING)
					.addScalar("utmGroup", Hibernate.STRING).addScalar("sourceLandingpage", Hibernate.STRING)
					.addScalar("pkg_pitched", Hibernate.STRING).addScalar("pkg_pitched_status", Hibernate.STRING)
					.addScalar("pkg_pitched_count", Hibernate.INTEGER).addScalar("rate_customer", Hibernate.STRING)
					.addScalar("covid_19_result", Hibernate.STRING).addScalar("s_100_ML", Hibernate.INTEGER)
					.addScalar("s_200_ML", Hibernate.INTEGER).addScalar("s_500_ML", Hibernate.INTEGER)
					.addScalar("s_1_LTS", Hibernate.INTEGER).addScalar("s_5_LTS", Hibernate.INTEGER)
					.addScalar("s_10_LTS", Hibernate.INTEGER).addScalar("total_box_qty", Hibernate.INTEGER)
					.addScalar("otpv", Hibernate.STRING)
					.setResultTransformer(Transformers.aliasToBean(ExportData.class));

			query.setFetchSize(100);
			getExport = (List<ExportData>) query.list();
			Map<Integer, String> feedbackMap = getFeedbackMap(statdate, enddate, callerName, "", source, "followdate");
			for (ExportData data : getExport) {
				data.setToDataString(feedbackMap.get(data.getRecord_id()));
			}
			logger.info("Data export finish " + getExport.size());

			session.flush();
			tx.commit();
			session.close();
		} catch (Exception e) {
			logger.info("in catch clause of export data");
		}
		return getExport;
	}

	public Map<Integer, String> getFeedbackMap(String statdate, String enddate, String callerName, String leadStatus,
			String source, String fieldName) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		StringBuffer sb = new StringBuffer(150);
		sb.append("SELECT allsourceexport.recordid as recordid, allsourceexport.updatedBy as updatedBy, "
				+ "allsourceexport.currentdate as currentdate, allsourceexport.feedbackid as feebackId, "
				+ "CASE WHEN dbms_lob.getlength(allsourceexport.closerremark) <= 4000 THEN TO_CHAR(allsourceexport.closerremark) ELSE '' END as toDataString,"
				+ "CASE WHEN dbms_lob.getlength(allsourceexport.closerremark) > 4000 THEN allsourceexport.closerremark ELSE TO_CLOB('') END as closerremark "
				+ "from AllSourceExport as allsourceexport "
				+ "where allsourceexport.recordid IN (SELECT alllead.record_id from AllLead as alllead "
				+ "where (alllead." + fieldName + " BETWEEN to_date('" + statdate
				+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') " + "AND to_date('" + enddate
				+ " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm')) " + "AND alllead.enable = 1 ");
		sb.append(generateWhereClause(callerName, leadStatus, source));

		sb.append(" ) ");
		Query feedbacksQuery = session.createQuery(sb.toString())
				.setResultTransformer(Transformers.aliasToBean(FeedbackExportBean.class));
		feedbacksQuery.setFetchSize(100);
		@SuppressWarnings("unchecked")
		List<FeedbackExportBean> feedbacks = (List<FeedbackExportBean>) feedbacksQuery.list();
		Collections.sort(feedbacks);
		session.flush();
		tx.commit();
		session.close();
		int recordID = 0;
		String feedback;
		Iterator<FeedbackExportBean> iterator = feedbacks.iterator();
		FeedbackExportBean export = null;
		Map<Integer, String> feedbackMap = new HashMap<Integer, String>();
		boolean loop;
		if (loop = iterator.hasNext()) {
			for (export = iterator.next(); loop;) {
				feedback = "";
				recordID = export.getRecordid();
				while (recordID == export.getRecordid()) {
					if (feedback.isEmpty()) {
						feedback = export.getToDataString();
					} else {
						feedback = feedback + "\n\n" + "New Comment [Added By:"
								+ (export.getUpdatedBy() == null ? ""
										: export.getUpdatedBy() + " on Date: " + export.getCurrentdate())
								+ "]" + "\n" + export.getToDataString();
					}
					if (loop = iterator.hasNext()) {
						export = iterator.next();
					} else {
						break;
					}
				}
				feedbackMap.put(recordID, feedback);
			}
		}
		return feedbackMap;
	}

	public String generateWhereClause(String callerName, String leadStatus, String source) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		StringBuffer sb = new StringBuffer("");
		Session session = sessionFactory.openSession();
		Criteria crAtom = session.createCriteria(AllLead.class);

		if (!user.getUsername().equals("admin")) {
			if ((!user.getDepartment().equals("ECOMMERCE")) || (!user.getDepartment().equals("EMPANELMENT"))) {
				crAtom.add(Restrictions.ne("substatus", "Assign To Empanelment"));
				crAtom.add(Restrictions.ne("source", "EMPANELMENT"));
			} else {
				crAtom.add(Restrictions.eq("substatus", "Assign To Empanelment"));
				crAtom.add(Restrictions.eq("source", "EMPANELMENT"));
			}
		}
		if (callerName != null && !callerName.trim().isEmpty() && !callerName.equalsIgnoreCase("all")) {
			sb.append("AND (alllead.callername = '" + callerName + "' ) ");
		}
		if (leadStatus != null && !leadStatus.trim().isEmpty() && !leadStatus.equalsIgnoreCase("all")) {
			sb.append("AND (alllead.openclosed = '" + leadStatus + "' ) ");
		} else if (leadStatus.equalsIgnoreCase("all")) {
			sb.append("AND ( alllead.openclosed = 'open' OR  alllead.openclosed = 'close') ");
		}
		if (source != null && !source.trim().isEmpty() && !source.equalsIgnoreCase("all")) {
			sb.append("AND (alllead.source = '" + source + "' ) ");
		}

		return sb.toString();
	}

	public String generateWhereClauseForExport(String callerName, String leadStatus, String source) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		StringBuffer sb = new StringBuffer("");
		Session session = sessionFactory.openSession();
		Criteria crcon = session.createCriteria(AllLead.class);
		if (!user.getUsername().equals("admin")) {
			if ((!user.getDepartment().equals("ECOMMERCE")) || (!user.getDepartment().equals("EMPANELMENT"))) {
				crcon.add(Restrictions.ne("substatus", "Assign To Empanelment"));
				crcon.add(Restrictions.ne("source", "EMPANELMENT"));
			} else {
				crcon.add(Restrictions.eq("substatus", "Assign To Empanelment"));
				crcon.add(Restrictions.eq("source", "EMPANELMENT"));
			}
		}
		if (callerName != null && !callerName.trim().isEmpty() && !callerName.equalsIgnoreCase("all")) {
			sb.append("AND (alllead.CALLER_NAME = '" + callerName + "' ) ");
		}
		if (leadStatus != null && !leadStatus.trim().isEmpty() && !leadStatus.equalsIgnoreCase("all")) {
			sb.append("AND (alllead.LEAD_STATUS = '" + leadStatus + "' ) ");
		} else if (leadStatus.equalsIgnoreCase("all")) {
			sb.append("AND ( alllead.LEAD_STATUS = 'open' OR  alllead.LEAD_STATUS = 'close') ");
		}
		if (source != null && !source.trim().isEmpty() && !source.equalsIgnoreCase("all")) {
			sb.append("AND (alllead.SOURCE = '" + source + "' ) ");
		}
		return sb.toString();
	}
}