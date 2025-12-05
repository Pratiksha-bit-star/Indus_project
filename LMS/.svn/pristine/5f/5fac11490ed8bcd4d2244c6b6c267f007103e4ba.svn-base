package com.indus.source.dao;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.sql.Clob;
//import java.sql.Connection;
/*import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;*/
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import javax.persistence.Transient;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.log4j.Logger;
import org.hibernate.Criteria;
import org.hibernate.Hibernate;
import org.hibernate.NonUniqueResultException;
import org.hibernate.Query;
import org.hibernate.ScrollableResults;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.LogicalExpression;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import com.indus.constant.UtilityClass;
import com.indus.security.CRMUser;
import com.indus.source.beans.TEST_HDFC_CORPO_VIEWBEAN;
import com.indus.source.beans.Test_HdfcviewBean;
import com.indus.source.form.AtomReport;
import com.indus.source.form.IhpCity;
import com.indus.source.form.IhpEnquiryType;
import com.indus.source.form.IhpInvalidReason;
import com.indus.source.form.IhpS;
import com.indus.source.form.JoiningType;
import com.indus.source.form.MEDNAwiseSumaryReportPojo;
import com.indus.source.form.MailSettings;
import com.indus.source.form.MetaTag;
import com.indus.source.form.Mvt_Cost;
import com.indus.source.form.Mvt_Doctor;
import com.indus.source.form.Mvt_Hospital;
import com.indus.source.form.OfflineTrans;
import com.indus.source.form.SourcTh;
import com.indus.source.form.Source;
import com.indus.source.form.SubStatus;
import com.indus.source.form.TEMPLATE_MAILER;
import com.indus.source.form.TVT;
import com.indus.source.form.Test_hdfc;
import com.indus.source.form.Test_hdfc_corporate;
import com.indus.source.model.AgencyLead;
import com.indus.source.model.LMSReport;
import com.indus.source.model.LeadDetailsOnRecoedId;
import com.indus.source.process.AllFeedback;
import com.indus.source.process.AllLead;
import com.indus.source.process.ClobAllLead;
import com.indus.source.process.DeliveryPartner;
import com.indus.source.process.LeadDataForPGLink;
import com.indus.source.process.Leadprocess;
import com.indus.source.process.TRFeedback;
import com.indus.user.model.UrlGroup;
import com.indus.user.model.User;
import com.indus.user.model.UserGrpUrlsMapping;
import com.indus.user.model.UserProcessGroup;
import com.itextpdf.text.log.SysoCounter;
import com.sun.mail.iap.Response;

@Repository
public class SourceDAOImpl implements SourceDAO {

	@Autowired
	private SessionFactory sessionFactory;

	/*
	 * @Autowired
	 *  private Connection connection;
	 */

	static final Logger logger = Logger.getLogger("SourceDAOImpl.class");

	public int addContact(AllFeedback contact, Leadprocess contact1) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		int allleadSourceID = (Integer) session.save(contact);
		int allLeadFeedbackID = (Integer) session.save(contact1);
		session.flush();
		tx.commit();
		session.close();
		session = null;
		if ("Assign To Corporate Sales".equalsIgnoreCase(contact.getSubstatus()) || "Assign To UaeCorporate".equalsIgnoreCase(contact.getSubstatus())|| "Assign To Marketing".equalsIgnoreCase(contact.getSubstatus())||"Assign To B2B".equalsIgnoreCase(contact.getSubstatus())) {
			session = sessionFactory.openSession();
			AllFeedback fed = (AllFeedback) session.load(AllFeedback.class, allleadSourceID);
			/*Boolean mail=UtilityClass.callToSendEmail("Corporate",""+fed.getAllLead().getRecord_id(),"email","www.indushealthplus.com","CORPORATE_INQUIRY",null);
			if(mail) 
			{
			  logger.info("CorporateMail sent successfully for " + allleadSourceID);

			} 
			else
			{
				logger.info("CorporateMail not sent successfully for " + allleadSourceID);
			}*/
			session.flush();
			session.close();
		}
		
		
		logger.info("data inserted");
		return allLeadFeedbackID;

	}

	public void updateContact(AllFeedback contact, Leadprocess contact1) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		session.save(contact);
		session.update(contact1);

		session.flush();

		tx.commit();
		session.close();

		logger.info("data updated");
		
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

	public List<AllLead> listAllLead(String startDate, String endDate, String callerName, String leadStatus,
			String source, String subStatus, String Dept) {
		StringBuffer sb = new StringBuffer(150);
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		sb.append("SELECT alllead.record_id as record_id, alllead.ldate as ldate, alllead.source as source,").append(
				"alllead.clientname as clientname, alllead.contno as contno, alllead.email as email, alllead.city as city,")
				.append("alllead.query as query, alllead.distruby as distruby, alllead.callername as callername, alllead.pkg_pitched as pkg_pitched,")
				.append("alllead.assigndate as assigndate, alllead.status as status, alllead.substatus as substatus,")
				.append("alllead.sourth as sourth, TO_CHAR(alllead.closerremark) as closure_remark, alllead.followdate as followdate, ")
				.append("alllead.openclosed as openclosed, alllead.alternateno as alternateno,alllead.age as age,alllead.gender as gender,alllead.pkg_pitched_status as pkg_pitched_status,alllead.pkg_pitched_count as pkg_pitched_count, alllead.rateCust as rateCust,alllead.covid_19_result as covid_19_result, alllead.s_100_ML as s_100_ML, alllead.s_200_ML as s_200_ML, alllead.s_500_ML as s_500_ML, alllead.s_1_LTS as s_1_LTS, alllead.s_5_LTS as s_5_LTS, alllead.s_10_LTS as s_10_LTS, alllead.total_box_qty as total_box_qty,alllead.sale_done_amount as sale_done_amount,alllead.receipt_no as receipt_no from AllLead as alllead ")
				.append("where (alllead.ldate BETWEEN to_date('" + startDate
						+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') ")
				.append("AND to_date('" + endDate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm')) ")
				.append("AND alllead.enable = 1 ");

		if (!"admin".equalsIgnoreCase(user.getFirstName())) {
			sb.append("AND alllead.substatus not in('Assign To Insurance')");
		}

		if (!user.getUsername().equals("admin")) {
			if ((!Dept.equals("ECOMMERCE")) || (!Dept.equals("EMPANELMENT"))) {
				sb.append(
						"AND alllead.substatus not in('Assign To Empanelment') AND alllead.source not in('EMPANELMENT')");
			} else {
				sb.append("AND alllead.substatus  in('Assign To Empanelment') AND alllead.source  in('EMPANELMENT')");
			}
		}

		if (callerName != null && !callerName.trim().isEmpty() && !callerName.equalsIgnoreCase("all")) {
			if (Dept.equalsIgnoreCase("CORPORATE")) {
				sb.append("AND (alllead.distruby = '" + callerName + "') ");
			} else {
				sb.append("AND (alllead.callername = '" + callerName + "') ");
			}
		}
		if (leadStatus != null && !leadStatus.trim().isEmpty() && !leadStatus.equalsIgnoreCase("all")) {
			sb.append("AND (alllead.openclosed = '" + leadStatus + "' ) ");
		} else {
			sb.append("AND ( alllead.openclosed = 'open' OR  alllead.openclosed = 'close') ");
		}
		if (source != null && !source.trim().isEmpty() && !source.equalsIgnoreCase("all")) {
			sb.append("AND (alllead.source = '" + source + "' ) ");
		}
		if (subStatus != null && !subStatus.trim().isEmpty() && !subStatus.equalsIgnoreCase("all")) {
			sb.append("AND (alllead.substatus = '" + subStatus + "' ) ");
		}

		sb.append(" order by alllead.record_id desc");
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query sql = session.createQuery(sb.toString()).setResultTransformer(Transformers.aliasToBean(AllLead.class));
		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<AllLead> query = (List<AllLead>) sql.list();
		session.flush();

		tx.commit();
		session.close();
		System.out.println("query="+query);
		return query;
	}

	public void removeContact(Integer id) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Source contact = (Source) session.load(Source.class, id);
		if (null != contact) {
			session.delete(contact);
		}
		session.flush();
		tx.commit();
		session.close();
	}

	@Override
	public List<Source> listForm(Integer id) {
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
	public List<IhpS> listSources(String sour) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query ltquer = session.createQuery("select ihps from IhpS as ihps where ihps.uniquename = :Source");

		ltquer.setParameter("Source", sour);

		@SuppressWarnings("unchecked")
		List<IhpS> liform = (List<IhpS>) ltquer.list();
		session.flush();

		tx.commit();
		session.close();
		return liform;
	}

	@Override
	public List<TVT> listtvt(String sour) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query ltquer = session.createQuery(
				"select tvt from TVT as tvt where tvt.date_time = (select max(td.date_time) from TVT as td where td.customer_no = :customer_no)");

		ltquer.setParameter("customer_no", sour);

		@SuppressWarnings("unchecked")
		List<TVT> liform = (List<TVT>) ltquer.list();
		session.flush();

		tx.commit();
		session.close();
		return liform;
	}

	@Override
	public List<String> listSub(String department) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria cr = session.createCriteria(SubStatus.class);
		cr.add(Restrictions.eq("enabled", true));

		if (department != null && !department.isEmpty()) {
			cr.add(Restrictions.eq("department", department));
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
	public List<String> listSubsOffer(String department) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria cr = session.createCriteria(TEMPLATE_MAILER.class);
		cr.add(Restrictions.eq("ENABLED", true));
		cr.addOrder(Order.asc("MAIL_SUB_TYPE"));
		cr.setProjection(Projections.property("MAIL_SUB_TYPE"));

		@SuppressWarnings("unchecked")
		List<String> mailsubs = (List<String>) cr.list();
		session.flush();

		tx.commit();
		session.close();
		return mailsubs;
	}

	@Override
	public List<IhpEnquiryType> listEnquiryType() {
		Session session = sessionFactory.openSession();

		logger.info("Class : " + IhpEnquiryType.class);

		Criteria cr = session.createCriteria(IhpEnquiryType.class);
		ProjectionList projList = Projections.projectionList();
		projList.add(Projections.property("enquiryName"));
		cr.setProjection(projList);

		@SuppressWarnings("unchecked")
		List<IhpEnquiryType> listEnQry = cr.list();
		logger.info("Enquiry List : " + listEnQry);

		session.close();
		return listEnQry;
	}

	@Override
	public List<String> listSourTh(String department) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria cr = session.createCriteria(SourcTh.class);
		cr.add(Restrictions.eq("enabled", true));
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (department != null && !department.isEmpty() && !user.getUsername().equals("admin")) {
			cr.add(Restrictions.eq("department", department));
		}

		cr.addOrder(Order.asc("sourceth"));
		cr.setProjection(Projections.property("sourceth"));

		@SuppressWarnings("unchecked")
		List<String> liform = (List<String>) cr.list();

		session.flush();

		tx.commit();
		session.close();
		return liform;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<MetaTag> pageType() {
		List<MetaTag> listMetaTag = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		query.append("select page_url,page_type from  IHP_META_TAG where enable=1");
		Query sql = session.createSQLQuery(query.toString()).addScalar("page_type", Hibernate.STRING)
				.addScalar("page_url", Hibernate.STRING).setResultTransformer(Transformers.aliasToBean(MetaTag.class));
		listMetaTag = (List<MetaTag>) sql.list();
		session.close();
		return listMetaTag;
	}

	@Override
	public List<JoiningType> listJoiningTypeObjects() {

		Session session = sessionFactory.openSession();
		logger.info("Joining TypeClass " + JoiningType.class);
		Criteria joinintypelistCriteria = session.createCriteria(JoiningType.class);
		List<JoiningType> joinintypelist = joinintypelistCriteria.list();
		logger.info("Joining Type List " + joinintypelist);
		session.close();
		return joinintypelist;
	}

	@Override
	public List<String> listEmp(String department) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query ltquer;
		ltquer = session.createQuery(
				"select ihpemp.emp_firstname from IhpEmp as ihpemp where ihpemp.enable = 1 and ihpemp.emp_firstname is not null  and  ihpemp.department='"
						+ department + "' ORDER BY emp_firstname");
		@SuppressWarnings("unchecked")
		List<String> liform = (List<String>) ltquer.list();
		liform.add(0, "All");
		session.flush();
		tx.commit();
		session.close();
		return liform;
	}

	@Override
	public TreeMap<String, String> listEmpUname(String department) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		String ltquer;
		if (department != null && !department.isEmpty()) {
			ltquer = "select ihpemp.emp_firstname, ihpemp.emp_uname from IhpEmp as ihpemp where ihpemp.status = 1 and ihpemp.department='"
					+ department + "'  and ihpemp.emp_firstname is not null ORDER BY emp_firstname";
		} else {
			ltquer = "select ihpemp.emp_firstname, ihpemp.emp_uname from IhpEmp as ihpemp where ihpemp.status = 1 and ihpemp.emp_firstname is not null ORDER BY emp_firstname";
		}

		List<List<Object>> permission = session.createQuery(ltquer).setResultTransformer(Transformers.TO_LIST).list();
		HashMap<String, String> map = new HashMap<String, String>();
		for (List<Object> x : permission) {
			map.put((String) x.get(0), (String) x.get(1));
		}
		session.flush();

		tx.commit();
		session.close();

		return new TreeMap<String, String>(map);
	}

	@Override
	public List<Source> listPending(String startdate, String enddate) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		@SuppressWarnings("unchecked")
		List<Source> query = (List<Source>) session.createQuery(
				"select source from Source as source where source.RECORDID not in (select leadprocess.que_id from Leadprocess as leadprocess) and (source.REQUESTDATETIME BETWEEN to_date('"
						+ startdate + "','dd-mm-yyyy') AND to_date('" + enddate + "', 'dd-mm-yyyy'))")
				.list();
		session.flush();
		tx.commit();
		session.close();
		return query;
	}

	@Override
	public List<AllLead> listProccessing(String startdate, String enddate) {

		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		@SuppressWarnings("unchecked")
		List<AllLead> query = session.createQuery(
				"select alllead from AllLead as alllead where alllead.record_id in (select max(feed.AllLead.record_id)"
						+ "from Leadprocess as feed where feed.proccesdate BETWEEN to_date('" + startdate
						+ "','dd-mm-yyyy') AND to_date('" + enddate + "', 'dd-mm-yyyy')group by feed.que_id)")
				.list();
		session.flush();

		tx.commit();
		session.close();
		return query;
	}

	@Override
	public List<AllLead> listByFollowUpDate(String startDate, String endDate, String callerName, String leadStatus,
			String source, String subStatus, String time, String Dept) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		StringBuffer sb = new StringBuffer(150);
		sb.append("SELECT alllead.record_id as record_id, alllead.ldate as ldate, alllead.source as source,").append(
				"alllead.clientname as clientname, alllead.contno as contno, alllead.email as email, alllead.city as city,")
				.append("alllead.query as query, alllead.distruby as distruby, alllead.callername as callername,alllead.pkg_pitched as pkg_pitched, ")
				.append("alllead.assigndate as assigndate, alllead.status as status, alllead.substatus as substatus,")
				.append("alllead.sourth as sourth, TO_CHAR(alllead.closerremark) as closure_remark, alllead.followdate as followdate, ")
				.append("alllead.openclosed as openclosed,alllead.alternateno as alternateno,alllead.age as age,alllead.gender as gender,alllead.pkg_pitched_status as pkg_pitched_status,alllead.pkg_pitched_count as pkg_pitched_count, alllead.rateCust as rateCust,alllead.covid_19_result as covid_19_result, alllead.s_100_ML as s_100_ML, alllead.s_200_ML as s_200_ML, alllead.s_500_ML as s_500_ML, alllead.s_1_LTS as s_1_LTS, alllead.s_5_LTS as s_5_LTS, alllead.s_10_LTS as s_10_LTS, alllead.total_box_qty as total_box_qty,alllead.member_id as member_id  from AllLead as alllead ")
				.append("where alllead.enable = 1");

		if (!"admin".equalsIgnoreCase(user.getFirstName())) {
			sb.append(" AND alllead.substatus not in('Assign To Insurance') ");
		}
		if (!user.getUsername().equals("admin")) {
			if ((!Dept.equals("ECOMMERCE")) || (!Dept.equals("EMPANELMENT"))) {
				sb.append(
						"AND alllead.substatus not in('Assign To Empanelment') AND alllead.source not in('EMPANELMENT')");
			} else {
				sb.append("AND alllead.substatus  in('Assign To Empanelment') AND alllead.source  in('EMPANELMENT')");
			}
		}
		if (time != null && !time.trim().isEmpty() && !time.equalsIgnoreCase("all")) {
			sb.append(" AND (alllead.followdate BETWEEN to_date('" + startDate
					+ " 12:00:00 AM', 'dd-mm-yyyy HH:MI:SS am') ");
			sb.append("AND to_date('" + endDate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm')) ");
		} else {
			sb.append(" AND (alllead.followdate BETWEEN to_date('" + startDate
					+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') ");
			sb.append("AND to_date('" + endDate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm')) ");
		}
		if (callerName != null && !callerName.trim().isEmpty() && !callerName.equalsIgnoreCase("all")) {
			if (Dept.equalsIgnoreCase("CORPORATE")) {
				sb.append("AND (alllead.distruby = '" + callerName + "') ");
			} else {
				sb.append("AND (alllead.callername = '" + callerName + "') ");
			}
		}
		if (leadStatus != null && !leadStatus.trim().isEmpty() && !leadStatus.equalsIgnoreCase("all")) {
			sb.append("AND (alllead.openclosed = '" + leadStatus + "' ) ");
		} else {
			sb.append("AND ( alllead.openclosed = 'open' OR  alllead.openclosed = 'close') ");
		}
		if (source != null && !source.trim().isEmpty() && !source.equalsIgnoreCase("all")) {
			sb.append("AND (alllead.source = '" + source + "' ) ");
		}
		if (subStatus != null && !subStatus.trim().isEmpty() && !subStatus.equalsIgnoreCase("all")) {
			sb.append("AND (alllead.substatus = '" + subStatus + "' ) ");
		}
		sb.append(" order by alllead.record_id desc");
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();

		Query sql = session.createQuery(sb.toString()).setResultTransformer(Transformers.aliasToBean(AllLead.class));
		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<AllLead> query = (List<AllLead>) sql.list();
		session.flush();

		tx.commit();
		session.close();

		return query;
	}

	@Override
	public List<String> listNewSources(String department) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();

		Criteria cr = session.createCriteria(IhpS.class);
		cr.add(Restrictions.eq("enable", true));

		if (department != null && !department.isEmpty()) {
			cr.add(Restrictions.eq("department", department));
		}

		cr.addOrder(Order.asc("sources"));
		cr.setProjection(Projections.property("sources"));

		@SuppressWarnings("unchecked")
		List<String> liform = (List<String>) cr.list();

		session.flush();

		tx.commit();
		session.close();
		return liform;
	}

	@Override
	public Map<String, String> listjointype() {

		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		String join_id = null;
		String join_name = null;

		Query query = session
				.createQuery("select joiningType, displayName from JoiningType where enable=true order by ordr asc");
		ScrollableResults result = query.scroll();
		Map<String, String> lijointype = new LinkedHashMap<String, String>();
		while (result.next()) {
			join_id = (String) result.get(0);
			join_name = (String) result.get(1);
			lijointype.put(join_id, join_name);
		}

		session.flush();

		tx.commit();
		session.close();

		return lijointype;

	}

	@Override
	public List<String> cityLisy(String department) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();

		Criteria cr = session.createCriteria(IhpCity.class);
		cr.add(Restrictions.eq("enable", true));

		if (department != null && !department.isEmpty()) {
			cr.add(Restrictions.eq("department", department));
		}

		cr.addOrder(Order.asc("city"));
		cr.setProjection(Projections.property("city"));

		@SuppressWarnings("unchecked")
		List<String> liform = (List<String>) cr.list();

		session.flush();

		tx.commit();
		session.close();
		return liform;
	}

	public List<String> getAllCities() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria cr = session.createCriteria(IhpCity.class);
		cr.add(Restrictions.eq("enable", true));
		cr.setProjection(Projections.distinct(Projections.property("city")));
		@SuppressWarnings("unchecked")
		List<String> allcities = (List<String>) cr.list();
		session.flush();
		tx.commit();
		session.close();
		return allcities;
	}

	@Override
	public String listFeedbacksForRecordID(String recordID) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = session.createQuery(
				"select TO_CHAR(allfeedback.AllLead.record_id),allfeedback.followdate,allfeedback.openclosed,TO_CHAR(allfeedback.closerremark),allfeedback.sourth,allfeedback.status,allfeedback.substatus,allfeedback.validinvalid,allfeedback.currentdate, allfeedback.updatedBy, allfeedback.validinreason,allfeedback.pkg_pitched,allfeedback.rateCust,allfeedback.covid_19_result,allfeedback.s_100_ML,allfeedback.s_200_ML,allfeedback.s_500_ML,allfeedback.s_1_LTS,allfeedback.s_5_LTS,allfeedback.s_10_LTS,allfeedback.total_box_qty,allfeedback.member_id, allfeedback.WhatsApp_No, allfeedback.Cust_Member_Id,allfeedback.HEALTH_CARE_TYPE,allfeedback.query,allfeedback.checkup_type from AllFeedback as allfeedback where allfeedback.AllLead.record_id ="
						+ recordID + " order by allfeedback.feedbackid desc");
		@SuppressWarnings("rawtypes")
		List getjson = query.list();

		String getFeedback = UtilityClass.convertorJson(getjson);

		session.flush();

		tx.commit();
		session.close();
		return getFeedback;
	}
	@Override
	public String listFeedbacksForMarketingRecordID(String recordID) {

			Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			Query query = session.createQuery(
					"select TO_CHAR(allfeedback.AllLead.record_id),allfeedback.followdate,allfeedback.openclosed,TO_CHAR(allfeedback.closerremark),allfeedback.sourth,allfeedback.status,allfeedback.substatus,allfeedback.validinvalid,allfeedback.currentdate,allfeedback.Interested_In ,allfeedback.validinreason,allfeedback.pkg_pitched,allfeedback.member_id, allfeedback.WhatsApp_No,allfeedback.Leader_Name from AllFeedback as allfeedback where allfeedback.AllLead.record_id ="
							+ recordID + " order by allfeedback.feedbackid desc");
			@SuppressWarnings("rawtypes")
			List getjson = query.list();

			String getFeedback = UtilityClass.convertorJson(getjson);

			session.flush();

			tx.commit();
			session.close();
			return getFeedback;
	}

	@Override
	public String validinvalid(String id) {

		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = session.createQuery(
				"select allfeedback.validinvalid from AllFeedback as allfeedback where allfeedback.feedbackid = (select max(allfeedback.feedbackid) from AllFeedback as allfeedback where allfeedback.AllLead.record_id= "
						+ id + ")");

		String result = (String) query.uniqueResult();
		session.flush();
		tx.commit();
		session.close();
		return result;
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
		String company = null;
		String empno = null;
		String designation = null;
		String disemp = null;
		String s_100_ML = null;
		String s_200_ML = null;
		String s_500_ML = null;
		String s_1_LTS = null;
		String s_5_LTS = null;
		String s_10_LTS = null;

		Query query = session.createQuery(
				"select allfeedback.substatus as substatus,allfeedback.openclosed as openclosed, allfeedback.status as status, allfeedback.AllLead.city as city, allfeedback.AllLead.age as age,allfeedback.AllLead.email as email,allfeedback.AllLead.clientname as clientname,allfeedback.AllLead.alternateno as alternateno,allfeedback.AllLead.gender as gender, allfeedback.area as area , allfeedback.AllLead.pkg_pitched as pkg_pitched,allfeedback.AllLead.companyname as companyname,allfeedback.AllLead.empno as empno,allfeedback.AllLead.designation as designation,allfeedback.AllLead.distruby as dislistemp,allfeedback.AllLead.s_100_ML as s_100_ML,allfeedback.AllLead.s_200_ML as s_200_ML,allfeedback.AllLead.s_500_ML as s_500_ML,allfeedback.AllLead.s_1_LTS as s_1_LTS,allfeedback.AllLead.s_5_LTS as s_5_LTS,allfeedback.AllLead.s_10_LTS as s_10_LTS from AllFeedback as allfeedback where allfeedback.feedbackid = (select max(allfeedback.feedbackid) from AllFeedback as allfeedback where allfeedback.AllLead.record_id= "
						+ id + ")");
		ScrollableResults result = query.scroll();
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
			pkg_pitched = (String) result.get(10);
			company = (String) result.get(11);
			empno = (String) result.get(12);
			designation = (String) result.get(13);
			disemp = (String) result.get(14);
			s_100_ML = String.valueOf(result.get(15));
			s_200_ML = String.valueOf(result.get(16));
			s_500_ML = String.valueOf(result.get(17));
			s_1_LTS = String.valueOf(result.get(18));
			s_5_LTS = String.valueOf(result.get(19));
			s_10_LTS = String.valueOf(result.get(20));
		}
		String[] strarr = { substatus, openclosed, status, city, age, email, name, alternateno, gender, area,
				pkg_pitched, company, empno, designation, disemp, s_100_ML, s_200_ML, s_500_ML, s_1_LTS, s_5_LTS,
				s_10_LTS };
		session.flush();

		tx.commit();
		session.close();

		return strarr;
	}

	public User getCallername(String username) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query ltquer = session.createQuery(
				"select user from User as user where user.username= :username and user.status = 1 ORDER BY emp_firstname");
		ltquer.setParameter("username", username);
		User liform = (User) ltquer.uniqueResult();
		session.flush();

		tx.commit();
		session.close();

		return liform;
	}

	public String getTransactions(String status, String product, String payOption, String sourceSite, String startdate,
			String enddate, String salestype, String leadtype, String viewtype) {
		Date startDate = null;
		Date endDate = null;
		Date currentDate;
		DateFormat dateFormater = new SimpleDateFormat("dd-MM-yyyy");
		try {
			currentDate = dateFormater.parse(enddate);
			startDate = dateFormater.parse(startdate);
			endDate = DateUtils.addDays(currentDate, +1);
			logger.info("Start Date::" + startDate + ":: End Date::" + endDate);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		StringBuilder sb = new StringBuilder();
		List transactions = null;
		Session session = sessionFactory.openSession();
		sb.append(
				"select testhdfc.RECORD_ID as record_id, testhdfc.SOURCE_SITE as source_site, testhdfc.LEAD_FROM as lead_from, testhdfc.CITY as city, testhdfc.RESULT as result, testhdfc.MEMBER_ID as member_id,testhdfc.TRANSACTIONDATETIME as transactionDateTime, testhdfc.UDF1 as udf1, testhdfc.UDF2 as udf2, "
						+ " testhdfc.UDF3 as udf3, testhdfc.UDF4 as udf4 ,testhdfc.UDF5 as udf5, testhdfc.AMT as amt, testhdfc.REFERER as referer, testhdfc.PAYMENT_OPTION as payment_option,testhdfc.BANK_CURRENCY as bank_currency, testhdfc.PAYMODE as paymode, testhdfc.TRANID as tranid, testhdfc.TRACKID as trackid, "
						+ " testhdfc.AVR as avr, testhdfc.ERRORNO as errorno, testhdfc.ERRORTEXT as errortext, testhdfc.SALESTYPE as salestype, testhdfc.PRODUCT_TYPE as product_type, testhdfc.PROMOCODE as promocode,testhdfc.SOURCETH as sourceth,testhdfc.UTM_SOURCE as utm_source,testhdfc.UTM_MEDIUM as utm_medium,testhdfc.UTM_CAMPAIGN as utm_campaign, C.SUB_STATUS as fb_sent, C.UPDATEDBY_LIST as relation, C.RECORD_ID as mm_temp_id, C.SOURCE_THROUGH as tel_res, "
						+ " C.LEAD_DATE as lead_arrival_date from TEST_HDFC testhdfc left JOIN IHP_MEMBER_APPOINTMENTS mmappt on testhdfc.TRACKID = mmappt.TRACKID left join (select CASE WHEN length(CONTACT_NO)=10 THEN CONCAT('91',CONTACT_NO) ELSE CONTACT_NO  END CONTACT_NO ,SUB_STATUS,UPDATEDBY_LIST, RECORD_ID, SOURCE_THROUGH,LEAD_DATE from LEAD_ALLSOURCE where upper(SUB_STATUS) like upper('%Payment Received%')) C"
						+ " on C.CONTACT_NO = testhdfc.UDF2");
		sb.append(" where (TRANSACTIONDATETIME BETWEEN to_date('" + dateFormater.format(startDate)
				+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') ");
		sb.append(" AND to_date('" + dateFormater.format(endDate) + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm')) ");
		if (!status.equalsIgnoreCase("all")) {
			logger.info("status is::" + status);
			sb.append("AND (testhdfc.result='" + status + "' )");
		}
		if (!payOption.equalsIgnoreCase("all")) {
			logger.info("paymode is::" + payOption);
			sb.append("AND (testhdfc.paymode='" + payOption + "' )");
		}
		if (!viewtype.equalsIgnoreCase("uae")) {
			if (!sourceSite.equalsIgnoreCase("all")) {
				logger.info("sourceSite is::" + sourceSite);
				sb.append("AND (testhdfc.source_site='" + sourceSite + "' )");
			}
		} else {
			sb.append("AND testhdfc.source_site='IHP_AE_Joining'");
		}
		if (!salestype.equalsIgnoreCase("-Select-")) {
			logger.info("salestype is::" + salestype);
			sb.append("AND (testhdfc.salestype='" + salestype + "' )");
		}
		if (!leadtype.equalsIgnoreCase("-Select-")) {
			logger.info("leadtype is::" + leadtype);
			sb.append("AND (testhdfc.lead_from ='" + leadtype + "' )");
		}
		sb.append("order by record_id desc");
		Query qu = session.createSQLQuery(sb.toString()).addScalar("record_id", Hibernate.INTEGER)
				.addScalar("source_site", Hibernate.STRING).addScalar("lead_from", Hibernate.STRING)
				.addScalar("city", Hibernate.STRING).addScalar("result", Hibernate.STRING)
				.addScalar("member_id", Hibernate.INTEGER).addScalar("transactionDateTime", Hibernate.TIMESTAMP)
				.addScalar("udf1", Hibernate.STRING).addScalar("udf2", Hibernate.STRING)
				.addScalar("udf3", Hibernate.STRING).addScalar("udf4", Hibernate.STRING)
				.addScalar("udf5", Hibernate.STRING).addScalar("amt", Hibernate.INTEGER)
				.addScalar("referer", Hibernate.STRING).addScalar("payment_option", Hibernate.STRING)
				.addScalar("bank_currency", Hibernate.STRING).addScalar("paymode", Hibernate.STRING)
				.addScalar("tranid", Hibernate.STRING).addScalar("trackid", Hibernate.STRING)
				.addScalar("avr", Hibernate.STRING).addScalar("errorno", Hibernate.STRING)
				.addScalar("errortext", Hibernate.STRING).addScalar("salestype", Hibernate.STRING)
				.addScalar("product_type", Hibernate.STRING).addScalar("promocode", Hibernate.STRING)
				.addScalar("fb_sent", Hibernate.STRING).addScalar("relation", Hibernate.STRING)
				.addScalar("mm_temp_id", Hibernate.INTEGER).addScalar("tel_res", Hibernate.STRING)
				.addScalar("lead_arrival_date", Hibernate.TIMESTAMP)
				.addScalar("sourceth", Hibernate.STRING).addScalar("sourceth", Hibernate.STRING)
				.addScalar("utm_source", Hibernate.STRING).addScalar("utm_source", Hibernate.STRING)
				.addScalar("utm_medium", Hibernate.STRING).addScalar("utm_medium", Hibernate.STRING)
				.addScalar("utm_campaign", Hibernate.STRING).addScalar("utm_campaign", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(Test_HdfcviewBean.class));
		transactions = qu.list();
		String transactionsJson = UtilityClass.convertorJson(transactions);
		logger.info("UAE TR Record Fetched ::" + transactions.size());
		session.close();
		return transactionsJson;
	}

	public String getCorpoTransactions(String status, String product, String payOption, String sourceSite,
			String startdate, String enddate, String salestype, String leadtype) {
		Date startDate = null;
		Date endDate = null;
		Date currentDate;
		DateFormat dateFormater = new SimpleDateFormat("dd-MM-yyyy");
		try {
			currentDate = dateFormater.parse(enddate);
			startDate = dateFormater.parse(startdate);
			endDate = DateUtils.addDays(currentDate, +1);
			logger.info("Start Datetttt::" + startDate + ":: End Date::" + endDate);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		StringBuilder sb = new StringBuilder();
		List transactions = null;
		Session session = sessionFactory.openSession();
		sb.append(
				" select testhdfccorpo.RECORD_ID as record_id,testhdfccorpo.SOURCE_SITE as source_site,testhdfccorpo.LEAD_FROM as lead_from,testhdfccorpo.CITY as city,testhdfccorpo.RESULT as result,testhdfccorpo.MEMBER_ID as member_id, "
						+ " testhdfccorpo.TRANSACTIONDATETIME as transactionDateTime,testhdfccorpo.UDF1 as udf1,testhdfccorpo.UDF2 as udf2,testhdfccorpo.UDF3 as udf3,testhdfccorpo.UDF4 as udf4 ,testhdfccorpo.UDF5 as udf5,testhdfccorpo.AMT as amt, "
						+ " testhdfccorpo.REFERER as referer,testhdfccorpo.PAYMENT_OPTION as payment_option,testhdfccorpo.BANK_CURRENCY as bank_currency,testhdfccorpo.PAYMODE as paymode,testhdfccorpo.TRANID as tranid,testhdfccorpo.TRACKID as trackid, "
						+ " testhdfccorpo.ERRORNO as errorno,testhdfccorpo.ERRORTEXT as errortext,testhdfccorpo.SALESTYPE as salestype,testhdfccorpo.PRODUCT_TYPE as product_type,testhdfccorpo.APPOINTMENT_DATE as appointment_date, C.SUB_STATUS as fb_sent,"
						+ " C.UPDATEDBY_LIST as relation, C.RECORD_ID as mm_temp_id, C.SOURCE_THROUGH as tel_res, C.LEAD_DATE as lead_arrival_date from TEST_HDFC_CORPORATE testhdfccorpo "
						+ " left join (select CASE WHEN length(CONTACT_NO)=10 THEN CONCAT('91',CONTACT_NO) ELSE CONTACT_NO  END CONTACT_NO ,SUB_STATUS,UPDATEDBY_LIST, RECORD_ID, SOURCE_THROUGH,LEAD_DATE from LEAD_ALLSOURCE where upper(SUB_STATUS) like upper('%Payment Received%')) C"
						+ " on  C.CONTACT_NO = testhdfccorpo.UDF2");
		sb.append(" where (TRANSACTIONDATETIME BETWEEN to_date('" + dateFormater.format(startDate)
				+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') ");
		sb.append(" AND to_date('" + dateFormater.format(endDate) + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm')) ");
		if (!status.equalsIgnoreCase("all")) {
			logger.info("status is::" + status);
			sb.append("AND (testhdfccorpo.result='" + status + "' )");
		}
		if (!payOption.equalsIgnoreCase("all")) {
			logger.info("paymode is::" + payOption);
			sb.append("AND (testhdfccorpo.paymode='" + payOption + "' )");
		}
		if (!sourceSite.equalsIgnoreCase("all")) {
			logger.info("sourceSite is::" + sourceSite);
			sb.append("AND (testhdfccorpo.source_site='" + sourceSite + "' )");
		}
		if (!salestype.equalsIgnoreCase("-Select-")) {
			logger.info("salestype is::" + salestype);
			sb.append("AND (testhdfccorpo.salestype='" + salestype + "' )");
		}
		if (!leadtype.equalsIgnoreCase("-Select-")) {
			logger.info("leadtype is::" + leadtype);
			sb.append("AND (testhdfccorpo.lead_from ='" + leadtype + "' )");
		}
		sb.append("order by record_id desc");
		Query qu = session.createSQLQuery(sb.toString()).addScalar("record_id", Hibernate.INTEGER)
				.addScalar("source_site", Hibernate.STRING).addScalar("lead_from", Hibernate.STRING)
				.addScalar("city", Hibernate.STRING).addScalar("result", Hibernate.STRING)
				.addScalar("member_id", Hibernate.STRING).addScalar("transactionDateTime", Hibernate.TIMESTAMP)
				.addScalar("udf1", Hibernate.STRING).addScalar("udf2", Hibernate.STRING)
				.addScalar("udf3", Hibernate.STRING).addScalar("udf4", Hibernate.STRING)
				.addScalar("udf5", Hibernate.STRING).addScalar("amt", Hibernate.INTEGER)
				.addScalar("referer", Hibernate.STRING).addScalar("payment_option", Hibernate.STRING)
				.addScalar("bank_currency", Hibernate.STRING).addScalar("paymode", Hibernate.STRING)
				.addScalar("tranid", Hibernate.STRING).addScalar("trackid", Hibernate.STRING)
				.addScalar("errorno", Hibernate.STRING).addScalar("errortext", Hibernate.STRING)
				.addScalar("salestype", Hibernate.STRING).addScalar("product_type", Hibernate.STRING)
				.addScalar("appointment_date", Hibernate.DATE).addScalar("fb_sent", Hibernate.STRING)
				.addScalar("relation", Hibernate.STRING).addScalar("mm_temp_id", Hibernate.INTEGER)
				.addScalar("tel_res", Hibernate.STRING).addScalar("lead_arrival_date", Hibernate.TIMESTAMP)
				.setResultTransformer(Transformers.aliasToBean(TEST_HDFC_CORPO_VIEWBEAN.class));
		transactions = qu.list();
		String transactionsJson = UtilityClass.convertorJson(transactions);
		logger.info("Corporate TR Record Fetched ::" + transactions.size());
		session.close();
		return transactionsJson;
	}

	public String getAtomReport(String startdate, String enddate, String status) {
		Date startDate = null;
		Date endDate = null;
		Date currentDate;
		DateFormat dateFormater = new SimpleDateFormat("dd-MM-yyyy");
		try {
			currentDate = dateFormater.parse(enddate);
			startDate = dateFormater.parse(startdate);
			endDate = DateUtils.addDays(currentDate, +1);
			logger.info("Start Datetttt::" + startDate + ":: End Date::" + endDate);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		Session session = sessionFactory.openSession();
		Criteria crAtom = session.createCriteria(AtomReport.class);
		crAtom.add(Restrictions.between("TXN_DATETIME", startDate, endDate));

		Criterion mr = Restrictions.like("TXN_STATUS", "%(MR)%");
		Criterion sna = Restrictions.like("REASON", "%Status not available%");
		Criterion not_sna = Restrictions.not(Restrictions.like("REASON", "%Status not available%"));
		Criterion fl = Restrictions.like("TXN_STATUS", "%(FL)%");
		Criterion ea = Restrictions.like("TXN_STATUS", "%(EA)%");

		if (status.equalsIgnoreCase("captured")) {
			crAtom.add(Restrictions.like("TXN_STATUS", "%(OK)%"));
		} else if (status.equalsIgnoreCase("pending")) {
			LogicalExpression orExp = Restrictions.and(mr, sna);
			crAtom.add(orExp);
		} else if (status.equalsIgnoreCase("decline")) {
			LogicalExpression orExp = Restrictions.or(Restrictions.and(mr, not_sna), fl);
			crAtom.add(orExp);
		} else if (status.equalsIgnoreCase("not captured")) {
			LogicalExpression orExp = Restrictions.and(ea, sna);
			crAtom.add(orExp);
		} else if (status.equalsIgnoreCase("np")) {
			LogicalExpression orExp = Restrictions.and(ea, not_sna);
			crAtom.add(orExp);
		}

		crAtom.addOrder(Order.desc("TXN_DATETIME")).addOrder(Order.desc("TXN_ID"));

		List<AtomReport> atomRecordList = crAtom.list();

		String atomJson = UtilityClass.convertorJson(atomRecordList);
		logger.info(" Atom Record Fetched ::" + atomRecordList.size());
		session.close();
		return atomJson;
	}

	@Override
	public List<Source> getQuickleads(String startdate, String enddate, String listEnquiryType, String Dept) {
		Session session = sessionFactory.openSession();
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		logger.info(startdate + " " + enddate);
		StringBuffer sb = new StringBuffer(150);

		sb.append("select source from Source as source");
		sb.append(" where source.enabled=1 and source.REQUESTDATETIME between to_date('" + startdate
				+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS AM')");
		sb.append(" AND to_date('" + enddate
				+ " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS PM')  and (CONTACT_NO!='NA') and (CONTACT_NO is not null) ");
		sb.append(
				" and source. RECORDID not in(select process.que_id from Leadprocess as process where process.leadtype like '%Online%' group by process.que_id)");
		sb.append(" and (source.inquiryType is null or source.inquiryType not like '%OFFLINE%')");
		 sb.append(" and (source.inquiryType is null or source.inquiryType not like '%CORPORATE%')");
		 sb.append("and(source.source not like '%Quick Assistance_B2B_Genetics%' )");
		 sb.append("and(source.sourceThrough not like '%Quick_Assistance_Corp_FSSAI')");
		/*if (Dept.equalsIgnoreCase("TELESALES") || user.getUsername().equalsIgnoreCase("admin")) {
			sb.append(" AND (source.createdBy IS NULL)");
		} else {
			sb.append(" AND (source.createdBy IS NOT NULL )");
		}*/
		if (listEnquiryType != null && !listEnquiryType.trim().isEmpty() && !listEnquiryType.equalsIgnoreCase("all")) {
			sb.append(" AND (source.inquiryType = '" + listEnquiryType + "' ) ");
		}
		sb.append(
				"AND (source.ip not in('202.71.142.42','157.33.198.174', '49.35.249.154','106.79.185.254','157.33.156.241','49.35.50.26','147.243.239.15') or source.ip IS NULL) order by source.RECORDID desc");// '115.113.153.154',,'115.113.153.200'
		
		System.out.println(sb.toString());
		
		Query query = session.createQuery(sb.toString());
		List result = query.list();
		session.close();
		return result;
	}

	@Override
	public String getPendingOfflineLeads(String startdate, String enddate) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		logger.info(startdate + " " + enddate);

		Query query = session.createQuery(
				"select source from Source as source where source.enabled=1 and source.REQUESTDATETIME between to_date('"
						+ startdate + " 12:00:00 AM','dd-mm-yyyy HH:MI:SS AM') AND to_date('" + enddate
						+ " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS PM') and source.RECORDID not in (select process.que_id from Leadprocess as process) and (source.inquiryType like '%OFFLINE%') order by source.RECORDID desc");
		List offlinePending = query.list();

		String offlineleadJson = UtilityClass.convertorJson(offlinePending);
		tx.commit();
		session.close();
		return offlineleadJson;
	}

	@Override
	public List getDatalead(String id) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = session.createQuery("select source from Source as source where source.RECORDID = " + id + "");
		List result = query.list();
		tx.commit();
		session.close();
		return result;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Source> checkDuplicateProcessingQuickLead(String startdate, String enddate) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		List<Source> list2 = null;
		if (startdate.equalsIgnoreCase(enddate)) {
			String sb1 = "select source.CONTACT_NO from Source as source WHERE source.REQUESTDATETIME between to_date ('"
					+ startdate + " 12:00:00 AM','dd-mm-yyyy HH:MI:SS AM') AND to_date('" + enddate
					+ " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS PM') AND source.enabled ='1'  GROUP BY source.CONTACT_NO HAVING COUNT(source.CONTACT_NO)>1 ";
			Query query1 = session.createQuery(sb1.toString());
			List duplicateAllLeads = query1.list();
			if (duplicateAllLeads.size() > 0) {
				for (int i = 0; i < duplicateAllLeads.size(); i++) {
					String contact_No = (String) duplicateAllLeads.get(i);
					String sb2 = "SELECT source FROM Source as source WHERE CONTACT_NO='" + contact_No
							+ "' AND source.REQUESTDATETIME between to_date ('" + startdate
							+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS AM') AND to_date('" + enddate
							+ " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS PM') ORDER BY REQUESTDATETIME ASC ";
					Query query2 = session.createQuery(sb2.toString());
					list2 = query2.list();
					list2.remove(0);
					for (int j = 0; j < list2.size(); j++) {
						for (Source data : list2) {
							String CONTACT_NO = data.getCONTACT_NO();
							int RECORD_ID = data.getRECORDID();
							String updateQuery = "UPDATE Source SET ENABLE='0' WHERE CONTACT_NO='"
									+ data.getCONTACT_NO() + "' AND RECORD_ID='" + data.getRECORDID() + "'";
							Query query3 = session.createQuery(updateQuery.toString());
							int update = query3.executeUpdate();
						}
					}
				}
			}
		}
		tx.commit();
		session.flush();
		session.close();
		return list2;
	}

	@Override
	public List<Source> getProcessingQuickLead(String startdate, String enddate, String listEnquiryType, String Dept) {
		Session session = sessionFactory.openSession();
		logger.info(startdate + " " + enddate);

		StringBuffer sb = new StringBuffer(150);

		sb.append(" select source from Source as source");
		sb.append(" where source.enabled=1 and  source.REQUESTDATETIME between to_date('" + startdate
				+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS AM')");
		sb.append(" AND to_date('" + enddate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS PM')");
		sb.append(
				" and source.RECORDID in(select process.que_id from Leadprocess as process where process.leadtype like '%Online%' group by process.que_id)");
		sb.append(" and source.inquiryType not like '%OFFLINE%'");
		/*if (Dept.equalsIgnoreCase("CORPORATE")) {
			sb.append(" AND (source.createdBy IS NOT NULL )");
		} else {
			sb.append(" AND (source.createdBy IS NULL)");
		}*/
		if (listEnquiryType != null && !listEnquiryType.trim().isEmpty() && !listEnquiryType.equalsIgnoreCase("all")) {
			sb.append(" AND (source.inquiryType = '" + listEnquiryType + "' ) ");
		}

		sb.append(" order by source.RECORDID desc");

		Query query = session.createQuery(sb.toString());

		List quickprocessresult = query.list();

		session.close();
		return quickprocessresult;
	}

	@Override
	public String getProcessingOfflineLeads(String startdate, String enddate) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		logger.info("getProcessingOfflineLeads : " + startdate + " " + enddate);

		Query query = session.createQuery(
				"select src from Source as src, Leadprocess as lp where src.enabled=1 and src.REQUESTDATETIME between to_date('"
						+ startdate + " 12:00:00 AM','dd-mm-yyyy HH:MI:SS AM') AND to_date('" + enddate
						+ " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS PM') and (src.RECORDID = lp.que_id) and (src.inquiryType LIKE '%OFFLINE%') order by src.RECORDID desc");
		List offlineLEadProcessresult = query.list();

		String offileLeadProcess = UtilityClass.convertorJson(offlineLEadProcessresult);
		tx.commit();
		session.close();
		return offileLeadProcess;
	}

	@Override
	public List<Source> getEditDatalead(String id) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();

		Query query = session.createQuery(
				"select allfeedback.area as area,allfeedback.validinvalid as valiinvalid,allfeedback.validinreason as validinreason,allfeedback.AllLead.pkg_pitched,allfeedback.AllLead.companyname,allfeedback.AllLead.empno,allfeedback.AllLead.assignto as assignto from AllFeedback as allfeedback  where allfeedback.feedbackid=(select max(allfeedback.feedbackid) from AllFeedback as allfeedback where allfeedback.AllLead.record_id ="
						+ id + ")");
		ScrollableResults results = query.scroll();

		String area = null;
		String valiinvalid = null;
		String validinreason = null;
		String packagepitched = null;
		String company = null;
		String noofemp = null;
		String assignTo = null;
		if (results.first()) {

			area = (String) results.get(0);
			valiinvalid = (String) results.get(1);
			validinreason = results.getString(2);
			packagepitched = results.getString(3);
			company = results.getString(4);
			noofemp = results.getString(5);
			assignTo = results.getString(6);
		}

		logger.info(area + valiinvalid);

		List result = new ArrayList();
		result.add(area);
		result.add(valiinvalid);
		result.add(validinreason);
		result.add(packagepitched);
		result.add(company);
		result.add(noofemp);
		result.add(assignTo);
		tx.commit();
		session.close();
		return result;
	}

	@Override
	public void EditLead(AllFeedback allFeedback) {

		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		session.saveOrUpdate(allFeedback);

		session.flush();
		tx.commit();
		session.close();
		logger.info("Data Update ");
	}

	@Override
	public List listEditLead(String id) {

		StringBuffer sb = new StringBuffer(150);
		sb.append(
				"SELECT cloballLead.record_id as record_id, cloballLead.ldate as ldate, cloballLead.source as source,")
				.append("cloballLead.clientname as clientname, cloballLead.contno as contno, cloballLead.email as email, cloballLead.city as city,")
				.append("cloballLead.query as query, cloballLead.distruby as distruby, cloballLead.callername as callername, ")
				.append("cloballLead.assigndate as assigndate, cloballLead.status as status, cloballLead.substatus as substatus,")
				.append("cloballLead.pkg_pitched as pkg_pitched,cloballLead.sourth as sourth, cloballLead.closure_remark as closure_remark, cloballLead.followdate as followdate, ")
				.append("cloballLead.openclosed as openclosed,cloballLead.alternateno as alternateno,cloballLead.age as age,cloballLead.gender as gender,cloballLead.company as company,cloballLead.noofemp as noofemp from ClobAllLead as cloballLead ")
				.append("where cloballLead.record_id =" + id + " ").append("AND cloballLead.enable = 1")
				.append(" order by cloballLead.record_id desc");

		logger.info("Check query string " + sb.toString());

		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query sql = session.createQuery(sb.toString())
				.setResultTransformer(Transformers.aliasToBean(ClobAllLead.class));
		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<AllLead> query = (List<AllLead>) sql.list();
		session.flush();

		tx.commit();
		session.close();
		return query;
	}

	@Override
	public int assignLeadsToAnotherUser(String allID, String userName, String loginUser) {
		logger.info("allID" + allID);
		logger.info("userName" + userName);
		logger.info("loginUser" + loginUser);
		int outval = 0;
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		for (String retval : allID.split(",")) {
		int id = Integer.parseInt(retval);
		logger.info(retval);

			AllLead allObjest = (AllLead) session.load(AllLead.class, id);
			allObjest.setCallername(userName);
			allObjest.setDistruby(loginUser);
			session.update(allObjest);

			Query query = session.createQuery(
					"select allfeedback from AllFeedback as allfeedback where allfeedback.feedbackid = (select max(allfeedback.feedbackid) from AllFeedback as allfeedback where allfeedback.AllLead.record_id= "
							+ id + ")");
			AllFeedback allFeedBackObjest = (AllFeedback) query.uniqueResult();

			AllFeedback newAllFeedBackObject = new AllFeedback(allFeedBackObjest);
			newAllFeedBackObject.setUpdatedBy(loginUser);

			newAllFeedBackObject.setCurrentdate(new Timestamp(new Date().getTime()));
			newAllFeedBackObject.setFeedbackid(0);
			Clob clob = Hibernate.createClob((loginUser + " assinged lead to " + userName));
			newAllFeedBackObject.setCloserremark(clob);
			newAllFeedBackObject.setPkg_pitched(allObjest.getPkg_pitched());
			outval = (Integer) session.save(newAllFeedBackObject);
		}

		session.flush();
		tx.commit();
		session.close();
		return outval;
	}

	@Override
	public List<AllLead> getDisabledLeads(Date startDate, Date endDate) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria cr = session.createCriteria(AllLead.class);
		cr.add(Restrictions.between("ldate", startDate, endDate));
		cr.add(Restrictions.eq("enable", 0));
		cr.addOrder(Order.desc("record_id"));
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if ((!"ECOMMERCE".equalsIgnoreCase(user.getDepartment()))
				&& (!"EMPANELMENT".equalsIgnoreCase(user.getDepartment()))) {
			cr.add(Restrictions.ne("substatus", "Assign To Empanelment"));
			cr.add(Restrictions.ne("source", "EMPANELMENT"));
		}
		if (!"admin".equalsIgnoreCase(user.getUsername())) {
			cr.add(Restrictions.ne("substatus", "Assign To Empanelment"));
			cr.add(Restrictions.ne("source", "EMPANELMENT"));
		}
		@SuppressWarnings("unchecked")
		List<AllLead> disabledLeadsList = (List<AllLead>) cr.list();
		tx.commit();
		session.close();
		return disabledLeadsList;
	}

	@Override
	public String checkUsername(String username) {

		if (username == null) {
			return null;
		}

		Session session = sessionFactory.openSession();
		Transaction tx = null;
		String useraval = null;
		User employee = null;

		try {

			tx = session.beginTransaction();
			Criteria cr = session.createCriteria(User.class);
			cr.add(Restrictions.ilike("username", username, MatchMode.EXACT));

			try {
				employee = (User) cr.uniqueResult();
			} catch (NonUniqueResultException e) {

				useraval = "Username already exists";
			}

			if (employee != null) {
				useraval = "Username already exists";
			}

			logger.info(useraval);

			tx.commit();

		} catch (Exception e) {

			if (tx != null)
				tx.rollback();
			e.printStackTrace();
		} finally {
			session.flush();
			session.close();
		}

		return useraval;
	}

	public List getExportAtom(String status, String startdate, String enddate) {
		Date startDate = null;
		Date endDate = null;
		Date currentDate;
		DateFormat dateFormater = new SimpleDateFormat("dd-MM-yyyy");
		List atomReport = null;
		try {
			currentDate = dateFormater.parse(enddate);
			startDate = dateFormater.parse(startdate);
			endDate = DateUtils.addDays(currentDate, +1);
			logger.info("Start Datetttt::" + startDate + ":: End Date::" + endDate);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		Session session = sessionFactory.openSession();
		Criteria crAtom = session.createCriteria(AtomReport.class);
		crAtom.add(Restrictions.between("TXN_DATETIME", startDate, endDate));

		Criterion mr = Restrictions.like("TXN_STATUS", "%(MR)%");
		Criterion sna = Restrictions.like("REASON", "%Status not available%");
		Criterion not_sna = Restrictions.not(Restrictions.like("REASON", "%Status not available%"));
		Criterion fl = Restrictions.like("TXN_STATUS", "%(FL)%");
		Criterion ea = Restrictions.like("TXN_STATUS", "%(EA)%");

		if (status.equalsIgnoreCase("captured")) {
			crAtom.add(Restrictions.like("TXN_STATUS", "%(OK)%"));
		} else if (status.equalsIgnoreCase("pending")) {
			LogicalExpression orExp = Restrictions.and(mr, sna);
			crAtom.add(orExp);
		} else if (status.equalsIgnoreCase("decline")) {
			LogicalExpression orExp = Restrictions.or(Restrictions.and(mr, not_sna), fl);
			crAtom.add(orExp);
		} else if (status.equalsIgnoreCase("not captured")) {
			LogicalExpression orExp = Restrictions.and(ea, sna);
			crAtom.add(orExp);
		} else if (status.equalsIgnoreCase("np")) {
			LogicalExpression orExp = Restrictions.and(ea, not_sna);
			crAtom.add(orExp);
		}

		crAtom.addOrder(Order.desc("TXN_DATETIME")).addOrder(Order.desc("TXN_ID"));

		atomReport = crAtom.list();
		logger.info(" Atom Record Fetched ::" + atomReport.size());
		session.close();
		return atomReport;
	}

	public List<OfflineTrans> getExportOffline(String startdate, String enddate, String status, String paymode) {
		Date sd = null;
		Date ed = null;
		Date cd;
		DateFormat dateFormater = new SimpleDateFormat("dd-MM-yyyy");
		List<OfflineTrans> RecordList = null;
		try {
			cd = dateFormater.parse(enddate);
			sd = dateFormater.parse(startdate);
			ed = DateUtils.addDays(cd, +1);
			logger.info("getExportOffline Start Datet::" + sd + ":: End Date::" + ed);
		} catch (ParseException e) {
			e.printStackTrace();
			return RecordList;
		}
		Session session = sessionFactory.openSession();
		Criteria crOffln = session.createCriteria(OfflineTrans.class);
		crOffln.add(Restrictions.between("TXN_DATETIME", sd, ed));

		if (status != null && !status.equalsIgnoreCase("all")) {
			logger.info("getExportOffline status is::" + status);
			crOffln.add(Restrictions.like("STATUS", status));
		}

		if (!paymode.equalsIgnoreCase("all")) {
			if (paymode.equalsIgnoreCase("cash")) {
				crOffln.add(Restrictions.like("PAYMENT_MODE", paymode));
			} else if (paymode.equalsIgnoreCase("card")) {
				crOffln.add(Restrictions.not(Restrictions.like("PAYMENT_MODE", "CASH")));
			}
		}

		crOffln.addOrder(Order.desc("TXN_DATETIME"));
		RecordList = crOffln.list();

		logger.info(" Offline Record Fetched ::" + RecordList.size());
		session.close();
		return RecordList;
	}

	@Override
	public String getFeedback(String id) {

		String hql = "select trfeedback from TRFeedback as trfeedback where trfeedback.trRecordID ='" + id + "'";
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();

		Query query = session.createQuery(hql);

		List ligetlist = query.list();
		String getFeedback = UtilityClass.convertorJson(ligetlist);

		tx.commit();
		session.close();
		return getFeedback;
	}

	@Override
	public String saveExcelData(List<Source> fileContent) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		int counter = 0;
		for (Source sourceObj : fileContent) {
			if (sourceObj != null) {
				session.save(sourceObj);
				counter++;
			}
			if (counter > 20) {
				session.flush();
				session.clear();
				counter = 0;
			}
		}

		tx.commit();
		session.close();
		logger.info("saveExcelData : Excel Data Saved");
		return null;
	}

	@Override
	public String getNotificount(String startdate, String enddate) {
		String hql = "select count(source.RECORDID) from Source as source where source.enabled=1 and source.REQUESTDATETIME between to_date('"
				+ startdate + " 12:00:00 AM','dd-mm-yyyy HH:MI:SS AM') AND to_date('" + enddate
				+ " 11:59:59 PM','dd-mm-yyyy HH:MI:SS AM') and source.RECORDID not in(select leadprocess.que_id from Leadprocess as leadprocess where leadprocess.proccesdate between to_date('"
				+ startdate + " 12:00:00 AM','dd-mm-yyyy HH:MI:SS AM') AND to_date('" + enddate
				+ " 11:59:59 PM','dd-mm-yyyy HH:MI:SS AM')  and leadprocess.leadtype like 'Online%') and (source.inquiryType is null or source.inquiryType not like 'OFFLINE%') and ( source.source not like '%Quick Assistance_B2B_Genetics%') and ( source.CONTACT_NO is not null ) and ( source.inquiryType not like 'CORPORATE' )";
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = session.createQuery(hql);
		Long count = (Long) query.list().get(0);
		tx.commit();
		session.close();
		String count1 = String.valueOf(count);

		return count1;
	}

	@Override
	public List<IhpInvalidReason> ValidInvalidReson(String department) {
		System.out.println("department=+department");
	    Session session = sessionFactory.openSession();
	    Transaction tx = session.beginTransaction();

	    Criteria criteria = session.createCriteria(IhpInvalidReason.class);
	    criteria.add(Restrictions.eq("enable", true));
	    
	    if (department != null && !department.isEmpty()) {
	        if (department.equalsIgnoreCase("UAECORPORATE")) {
	            department = "CORPORATE";
	        }
	        criteria.add(Restrictions.eq("department", department));
	    }

	    List<IhpInvalidReason> querycr = criteria.list();

	    tx.commit();
	    session.close();

	    // 👇 Print each item using toString()
	    System.out.println("Closure Reasons:");
	    for (IhpInvalidReason reason : querycr) {
	        System.out.println(reason.toString());
	    }

	    return querycr;
	}


	@Override
	public Test_hdfc getCaptureTr(int id) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();

		Test_hdfc trobject = (Test_hdfc) session.load(Test_hdfc.class, id);

		tx.commit();
		session.close();
		return trobject;
	}

	@Override
	public List<MailSettings> getMailInfo() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria mailCriteria = session.createCriteria(MailSettings.class);
		mailCriteria.add(Restrictions.eq("sub_code", "TA"));
		@SuppressWarnings("unchecked")
		List<MailSettings> Mailinfo = mailCriteria.list();
		session.flush();
		tx.commit();
		session.close();
		return Mailinfo;
	}

	public Source getProcessedRecordById(int id) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();

		Source source = null;

		StringBuffer sb = new StringBuffer(150);
		sb.append(" select source from Source as source, Leadprocess as process");
		sb.append(" where source.RECORDID = " + id);
		sb.append(" and source.enabled=1 ");
		sb.append(" and source.RECORDID = process.que_id ");
		sb.append(" and  process.leadtype like '%Online%' ");
		sb.append(" and source.inquiryType not like '%OFFLINE%'");

		Query query = session.createQuery(sb.toString());

		List sourceList = query.list();

		if (sourceList != null && sourceList.size() > 0) {
			source = (Source) sourceList.get(0);
		}
		tx.commit();
		session.close();
		return source;
	}

	@Override
	public List<UrlGroup> listUrlGroupsObjects() {

		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		logger.info("UrlGroup Class : " + UrlGroup.class);
		Criteria sourceCriteria = session.createCriteria(UrlGroup.class);
		@SuppressWarnings("unchecked")
		List<UrlGroup> urlgroups = sourceCriteria.list();
		logger.info("UrlGroups List : " + urlgroups);
		tx.commit();
		session.close();
		return urlgroups;

	}

	@Override
	public List<UserGrpUrlsMapping> listUserUrlMaps() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		logger.info("USerUrlGroupMaps Class : " + UserGrpUrlsMapping.class);
		Criteria sourceCriteria = session.createCriteria(UserGrpUrlsMapping.class);
		@SuppressWarnings("unchecked")
		List<UserGrpUrlsMapping> userurlmaps = sourceCriteria.list();
		logger.info("userurlmaps List : " + userurlmaps);
		tx.commit();
		session.close();
		return userurlmaps;
	}

	@Override
	public List<UserProcessGroup> listUserProcessGroupObjects() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		logger.info("UserProcessGroup Class : " + UserProcessGroup.class);
		Criteria sourceCriteria = session.createCriteria(UserProcessGroup.class);
		@SuppressWarnings("unchecked")
		List<UserProcessGroup> userprocessgroup = sourceCriteria.list();
		logger.info("userprocessgroup List : " + userprocessgroup);
		tx.commit();
		session.close();
		return userprocessgroup;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<String> getUserNamesList() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		List<String> usernames = new ArrayList<String>();

		usernames = session
				.createQuery("select distinct username from User as user where user.status = 1 order by user.username")
				.list();

		tx.commit();
		session.close();
		if (usernames.size() > 0)
			return usernames;

		return null;
	}

	public List<LMSReport> getLMSReport(String startdate, String enddate, String user, String sources,
			String[] sourceTh) {
		logger.info(startdate + " : " + enddate);
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		String sourcethrfilter = "";
		String all = "all";
		boolean b = true;
		if (sourceTh != null) {
			b = Arrays.asList(sourceTh).contains(all);
			{
				sourcethrfilter = sourcethrfilter.concat(" AND LA.SOURCE_THROUGH IN (");
				int size = Arrays.asList(sourceTh).size();
				for (int i = 0; i < size; i++) {
					sourcethrfilter = sourcethrfilter
							.concat(" " + " '" + Arrays.asList(sourceTh).get(i).replace("'", "''") + "'");
					if (i < size - 1) {
						sourcethrfilter = sourcethrfilter.concat(" ,");
					}
				}
				sourcethrfilter = sourcethrfilter.concat(" )");
			}
		}

		query.append("SELECT "
				+ "LA.RECORD_ID \"recordId\",LA.CLIENT_NAME \"fullName\", LA.CONTACT_NO \"contactNo\", LA.EMAIL \"emailId\","
				+ "LA.SOURCE \"source\", LA.SOURCE_THROUGH \"sourceThrough\", LA.CITY \"city\","
				+ "LA.AGE \"age\",LA.GENDER \"gender\", SCD.CREATED_BY \"createdBy\",LAF.UPDATED_BY \"updatedBy\","
				+ "LA.LEAD_DATE \"createdDate\",LA.QUERY \"query\",IP.RECORD_ID \"lmsRecordId\","
				+ "SCD.SOURCE_LANDINGPAGE \"sourceSite\",SCD.REFERER \"referer\",SCD.UTM_SOURCE \"utm_source\","
				+ "SCD.UTM_MEDIUM \"utm_medium\",SCD.UTM_CAMPAIGN \"utm_campaign\",SCD.UTM_TERM \"utm_term\",SCD.UTM_GROUP \"utm_group\",SCD.UTM_DEVICE \"utm_device\","
				+ "LA.LEAD_DATE \"leadDate\",LA.ASSIGN_DATE \"assignDate\",LA.SUB_STATUS \"substatus\", LA.FOLLOWUP_DATES \"followupDate\","
				+ "LA.STATUS \"Status\",LA.LEAD_STATUS \"leadStatus\",LAF.VALID_INVALID \"ValidInvalid\",LAF.VALIIN_REASON \"ValidInvalidReason\","
				+ " SCD.OTPV \"otpv\",LA.PKG_PITCHED \"Pkg_pitched\",LA.SANITIZER_100_ML \"s_100_ML\",LA.SANITIZER_200_ML \"s_200_ML\",LA.SANITIZER_500_ML \"s_500_ML\",LA.SANITIZER_1_LTS \"s_1_LTS\",LA.SANITIZER_5_LTS \"s_5_LTS\",LA.SANITIZER_10_LTS \"s_10_LTS\",LA.TOTAL_SANITIZER_BOX_QTY \"total_box_qty\",LA.RATE_CUSTOMER \"rate_cust\",LA.LEAD_PRIORITY \"leadpriority\",LA.COVID_19_RESULT \"covid_19_result\",SCD.PINCODE \"PINCODE\",SCD.slot \"slot\",SCD.BOOKING_DATE \"BOOKING_DATE\",SCD.ADDRESS \"ADDRESS\",LA.MEMBER_ID\"MEMBER_ID\""
				+ "FROM  LEAD_ALLSOURCE LA  " + "LEFT OUTER JOIN IHP_PROCESSING IP ON (LA.RECORD_ID = IP.RECORD_ID) "
				+ "LEFT OUTER JOIN (select max(FEEDBACK_ID) FEEDBACK_ID, RECORD_ID from LEAD_ALLSOURCE_FEEDBACK GROUP BY RECORD_ID ) allfeedback1 ON  ( LA.RECORD_ID = allfeedback1.RECORD_ID) "
				+ "LEFT OUTER JOIN LEAD_ALLSOURCE_FEEDBACK LAF ON ( allfeedback1.FEEDBACK_ID = LAF.FEEDBACK_ID)"
				+ "LEFT OUTER JOIN  SUBSCRIBER_CONTACT_DETAILS SCD  ON (IP.QUE_ID = SCD.RECORD_ID ) WHERE  ");
		query.append(" LA.LEAD_DATE BETWEEN to_date('" + startdate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') "
				+ "AND to_date('" + enddate + " 23:59:59', 'dd-mm-yyyy HH24:MI:SS') ");
		query.append(
				"AND (SCD.IP NOT IN ('202.71.142.42','157.33.198.174','49.35.249.154','106.79.185.254','157.33.156.241','49.35.50.26') OR SCD.IP is null)");

		if (sources != null) {
			query.append("AND LA.SOURCE IN (" + sources + ")");
		}

		if (sourceTh != null) {
			query.append(sourcethrfilter);
		}

		Query sql = session.createSQLQuery(query.toString()).addScalar("recordId", Hibernate.INTEGER)
				.addScalar("fullName").addScalar("contactNo").addScalar("emailId").addScalar("source")
				.addScalar("sourceThrough").addScalar("city").addScalar("age").addScalar("gender")
				.addScalar("createdBy").addScalar("updatedBy").addScalar("createdDate")
				.addScalar("lmsRecordId", Hibernate.INTEGER).addScalar("sourceSite").addScalar("referer")
				.addScalar("query").addScalar("utm_source").addScalar("utm_medium").addScalar("utm_campaign")
				.addScalar("utm_term").addScalar("utm_group").addScalar("utm_device")
				.addScalar("leadDate", Hibernate.STRING).addScalar("assignDate", Hibernate.STRING)
				.addScalar("substatus").addScalar("followupDate", Hibernate.STRING).addScalar("Status")
				.addScalar("leadStatus").addScalar("ValidInvalid").addScalar("ValidInvalidReason")
				.addScalar("otpv", Hibernate.STRING).addScalar("Pkg_pitched", Hibernate.STRING)
				.addScalar("rate_Cust", Hibernate.STRING).addScalar("leadpriority", Hibernate.STRING)
				.addScalar("covid_19_result", Hibernate.STRING).addScalar("s_100_ML", Hibernate.INTEGER)
				.addScalar("s_200_ML", Hibernate.INTEGER).addScalar("s_500_ML", Hibernate.INTEGER)
				.addScalar("s_1_LTS", Hibernate.INTEGER).addScalar("s_5_LTS", Hibernate.INTEGER)
				.addScalar("s_10_LTS", Hibernate.INTEGER).addScalar("total_box_qty", Hibernate.INTEGER)
				.addScalar("PINCODE", Hibernate.STRING).addScalar("SLOT", Hibernate.STRING)
				.addScalar("BOOKING_DATE", Hibernate.STRING).addScalar("ADDRESS", Hibernate.STRING)
				.addScalar("MEMBER_ID",Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(LMSReport.class));

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<LMSReport> LMSReportquery = (List<LMSReport>) sql.list();
		session.close();
		return LMSReportquery;
	}

	public List<LMSReport> getDashboardReport(String startdate, String enddate, String[] sourcethrough,
			String groupByField, String dateWiseSelection, String sourcesite) {
		String sourcethrfilter = "";
		String all = "all";
		boolean b = true;
		b = Arrays.asList(sourcethrough).contains(all);
		{
			sourcethrfilter = sourcethrfilter.concat(" AND LA.SOURCE_THROUGH IN (");
			int size = Arrays.asList(sourcethrough).size();
			for (int i = 0; i < size; i++) {
				sourcethrfilter = sourcethrfilter
						.concat(" " + " '" + Arrays.asList(sourcethrough).get(i).replace("'", "''") + "'");
				if (i < size - 1) {
					sourcethrfilter = sourcethrfilter.concat(" ,");
				}
			}
			sourcethrfilter = sourcethrfilter.concat(" )");
		}

		String select = "SELECT LA.SOURCE_THROUGH \"sourth\", ";
		String groupByFields = "LA.SOURCE_THROUGH";
		if (groupByField != null && !groupByField.isEmpty()) {
			select = select + groupByField + "\"groupBy\", ";

			groupByFields = groupByFields + ", SCD." + groupByField;
		}
		StringBuffer query = new StringBuffer(250);
		query.append(select);
		query.append("count(FB2.VALID_INVALID) \"total\", ");
		query.append("SUM((CASE WHEN FB2.VALID_INVALID = 'blank' THEN 1 ELSE 0 END)) \"blank\", ");
		query.append("SUM((CASE WHEN FB2.VALID_INVALID = 'invalid' THEN 1 ELSE 0 END)) \"invalid\", ");
		query.append("SUM((CASE WHEN FB2.VALID_INVALID = 'valid' THEN 1 ELSE 0 END)) \"valid\", ");
		query.append("SUM((CASE WHEN FB2.VALIIN_REASON = 'Sale done' THEN 1 ELSE 0 END)) \"conversion\", ");
		query.append(
				"ROUND(SUM((CASE  WHEN FB2.VALID_INVALID = 'blank' THEN 1 ELSE 0 END))*100/count(FB2.VALID_INVALID),2) \"Blank_Percent\", ");
		query.append(
				"ROUND(SUM((CASE WHEN FB2.VALID_INVALID = 'invalid' THEN 1 ELSE 0 END))*100/count(FB2.VALID_INVALID),2) \"Invalid_Percent\", ");
		query.append(
				"ROUND(SUM((CASE WHEN FB2.VALID_INVALID = 'valid' THEN 1 ELSE 0 END))*100/count(FB2.VALID_INVALID),2) \"Valid_Percent\", ");
		query.append(
				"ROUND(SUM((CASE WHEN FB2.VALIIN_REASON = 'Sale done' THEN 1 ELSE 0 END))*100/(SUM((CASE WHEN FB2.VALID_INVALID = 'valid'THEN 1 END))),2) \"SaleDone_Percent\" ");
		query.append("FROM ");
		query.append("LEAD_ALLSOURCE LA ");
		query.append("LEFT OUTER JOIN ");
		query.append("( ");
		query.append("   select ");
		query.append("        max(FEEDBACK_ID) FEEDBACK_ID, ");
		query.append("        RECORD_ID ");
		query.append("   from ");
		query.append("        LEAD_ALLSOURCE_FEEDBACK ");
		query.append("    GROUP BY ");
		query.append("        RECORD_ID  ");
		query.append(") FB1 ");
		query.append("ON  ( ");
		query.append("        LA.RECORD_ID = FB1.RECORD_ID ");
		query.append("    ) ");
		query.append("LEFT OUTER JOIN ");
		query.append("LEAD_ALLSOURCE_FEEDBACK FB2 ");
		query.append("ON ( ");
		query.append("        FB1.FEEDBACK_ID = FB2.FEEDBACK_ID ");
		query.append("    ) ");
		query.append("LEFT OUTER JOIN ");
		query.append("IHP_PROCESSING IP ON (LA.RECORD_ID = IP.RECORD_ID) ");
		query.append("LEFT OUTER JOIN ");
		query.append("SUBSCRIBER_CONTACT_DETAILS SCD ON (IP.QUE_ID = SCD.RECORD_ID) ");
		query.append("WHERE ");
		query.append("LA." + dateWiseSelection + " BETWEEN to_date('" + startdate
				+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') AND to_date('" + enddate
				+ " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm') AND ");
		query.append("LA.SOURCE_THROUGH IS NOT NULL " + sourcethrfilter + " AND ");
		query.append(
				"(SCD.IP NOT IN ('202.71.142.42','157.33.198.174','49.35.249.154','106.79.185.254','157.33.156.241','49.35.50.26') OR SCD.IP is null) AND ");

		if (!sourcesite.equalsIgnoreCase("all")) {
			if (sourcesite.contains("AE")) {
				query.append("(SCD.INQUIRY_TYPE NOT IN('MVT') OR SCD.INQUIRY_TYPE IS NULL) AND ");
				query.append("LA.CITY IN('Dubai','Abu Dhabi','AI Ain','Sharjah','Oman') AND ");
			} else if (sourcesite.contains("MVT")) {
				query.append("SCD.INQUIRY_TYPE IN('MVT') AND ");

			} else {
				query.append("(SCD.INQUIRY_TYPE NOT IN('MVT') OR SCD.INQUIRY_TYPE IS NULL) AND ");
				query.append("LA.CITY NOT IN('Dubai','Abu Dhabi','AI Ain','Sharjah','Oman') AND ");
			}
		}
		query.append("LA.ENABLE = 1 ");
		query.append("GROUP BY " + groupByFields);

		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query sql = session.createSQLQuery(query.toString())
				.setResultTransformer(Transformers.aliasToBean(LMSReport.class));

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<LMSReport> query1 = (List<LMSReport>) sql.list();
		session.flush();

		tx.commit();
		session.close();
		return query1;

	}

	@Override
	public void addDeliveryPartner(DeliveryPartner allLead) {

		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		session.save(allLead);
		session.flush();
		tx.commit();
		session.close();
		logger.info("Add Data into Add Delivery Partner data inserted");
	}

	@Override
	public void editPartner(DeliveryPartner processlead) {

		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();

		session.update(processlead);

		session.flush();
		tx.commit();
		session.close();
		logger.info("Edit Partner data update Data Update ");
	}

	@Override
	public List listPartner() {

		List<DeliveryPartner> RecordDp = null;

		Session session = sessionFactory.openSession();
		Criteria crDp = session.createCriteria(DeliveryPartner.class);
		crDp.add(Restrictions.eq("enable", true));
		crDp.addOrder(Order.desc("record_id"));

		RecordDp = crDp.list();

		logger.info(" Delivery Partner Record Fetched ::" + RecordDp.size());
		session.close();
		return RecordDp;
	}

	@Override
	public void addAgencyLead(Source agencyLead) {

		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		session.save(agencyLead);
		session.flush();
		tx.commit();
		session.close();
		logger.info("Added New Agency Lead Data into Subscriber ");
	}

	@Override
	public List<AgencyLead> listAgencyLeads(String startdate, String enddate, String user, String sources,
			String sourceTh) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		query.append("SELECT " + "LA.CLIENT_NAME \"fullName\", LA.CONTACT_NO \"contactNo\", LA.EMAIL \"emailId\","
				+ "LA.SOURCE \"source\", LA.SOURCE_THROUGH \"sourceThrough\", LA.CITY \"city\","
				+ "LA.AGE \"age\",LA.GENDER \"gender\", LA.CREATED_BY \"createdBy\","
				+ "LA.LEAD_DATE \"createdDate\",LA.QUERY \"query\",IP.RECORD_ID \"lmsRecordId\","
				+ "SCD.SOURCE_LANDINGPAGE \"sourceSite\",SCD.REFERER \"referer\",SCD.UTM_SOURCE \"utm_source\","
				+ "SCD.UTM_MEDIUM \"utm_medium\",SCD.UTM_CAMPAIGN \"utm_campaign\",SCD.UTM_TERM \"utm_term\",SCD.UTM_GROUP \"utm_group\",SCD.UTM_DEVICE \"utm_device\","
				+ "LA.LEAD_DATE \"leadDate\",LA.ASSIGN_DATE \"assignDate\",LA.SUB_STATUS \"substatus\", LA.FOLLOWUP_DATES \"followupDate\","
				+ "LA.STATUS \"Status\",LA.LEAD_STATUS \"leadStatus\",LAF.VALID_INVALID \"ValidInvalid\",LAF.VALIIN_REASON \"ValidInvalidReason\","
				+ " SCD.OTPV \"otpv\",LA.PKG_PITCHED \"Pkg_pitched\"" + "FROM  LEAD_ALLSOURCE LA  "
				+ "LEFT OUTER JOIN IHP_PROCESSING IP ON (LA.RECORD_ID = IP.RECORD_ID) "
				+ "LEFT OUTER JOIN (select max(FEEDBACK_ID) FEEDBACK_ID, RECORD_ID from LEAD_ALLSOURCE_FEEDBACK GROUP BY RECORD_ID ) allfeedback1 ON  ( LA.RECORD_ID = allfeedback1.RECORD_ID) "
				+ "LEFT OUTER JOIN LEAD_ALLSOURCE_FEEDBACK LAF ON ( allfeedback1.FEEDBACK_ID = LAF.FEEDBACK_ID)"
				+ "LEFT OUTER JOIN  SUBSCRIBER_CONTACT_DETAILS SCD  ON (IP.QUE_ID = SCD.RECORD_ID ) WHERE ");

		query.append(" LA.LEAD_DATE BETWEEN to_date('" + startdate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') "
				+ "AND to_date('" + enddate + " 23:59:59', 'dd-mm-yyyy HH24:MI:SS') ");

		if (sources != null) {
			query.append("AND LA.SOURCE IN (" + sources + ")");
		}

		if (sourceTh != null) {
			query.append("AND LA.SOURCE_THROUGH IN (" + sourceTh + ")");
		}
		query.append(" AND SCD.ENABLE=1 ORDER BY SCD.RECORD_ID DESC");

		Query sql = session.createSQLQuery(query.toString()).addScalar("fullName").addScalar("contactNo")
				.addScalar("emailId").addScalar("source").addScalar("sourceThrough").addScalar("city").addScalar("age")
				.addScalar("gender").addScalar("createdBy").addScalar("createdDate")
				.addScalar("lmsRecordId", Hibernate.INTEGER).addScalar("sourceSite").addScalar("referer")
				.addScalar("query").addScalar("utm_source").addScalar("utm_medium").addScalar("utm_campaign")
				.addScalar("utm_term").addScalar("utm_group").addScalar("utm_device").addScalar("leadDate")
				.addScalar("assignDate").addScalar("substatus").addScalar("followupDate", Hibernate.TIMESTAMP)
				.addScalar("Status").addScalar("leadStatus").addScalar("ValidInvalid").addScalar("ValidInvalidReason")
				.addScalar("otpv", Hibernate.STRING).addScalar("Pkg_pitched", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(AgencyLead.class));

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<AgencyLead> query1 = (List<AgencyLead>) sql.list();
		session.close();
		return query1;
	}

	public IhpS getFirstSourceByDepartment(String department) {
		IhpS resultObject = null;
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria c = session.createCriteria(IhpS.class);
		c.add(Restrictions.eq("department", department));
		c.add(Restrictions.eq("enable", true));
		c.addOrder(Order.asc("recordid"));

		@SuppressWarnings("unchecked")
		List<IhpS> sourceList = (List<IhpS>) c.list();

		if (sourceList.size() > 0) {
			resultObject = sourceList.get(0);
		}
		session.flush();
		tx.commit();
		session.close();
		return resultObject;
	}

	public SourcTh getFirstSourceThByDepartment(String department) {
		SourcTh resultObject = null;
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria c = session.createCriteria(SourcTh.class);
		c.add(Restrictions.eq("department", department));
		c.add(Restrictions.eq("enabled", true));
		c.addOrder(Order.asc("recordid"));

		@SuppressWarnings("unchecked")
		List<SourcTh> sourceThList = (List<SourcTh>) c.list();

		if (sourceThList.size() > 0) {
			resultObject = sourceThList.get(0);
		}
		session.flush();
		tx.commit();
		session.close();
		return resultObject;
	}

	@Override
	public String getInquiry_type(String Id) {
		StringBuffer sb = new StringBuffer(150);
		sb.append("SELECT subscriber_contact_details.inquiry_type ").append("FROM  subscriber_contact_details ")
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

	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public List<String> isUserExstingORNew(String mobileNo, String leadDate) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		Calendar c = Calendar.getInstance();
		Date date = new Date();
		Date Date = null;
		String dd = null;
		int value = 0;
		try {
			Date = dateFormat.parse(dateFormat.format(date));
		} catch (ParseException e) {
			e.printStackTrace();
		}
		c.setTime(Date);
		Date = c.getTime();
		String TodayDate = dateFormat.format(Date);
		c.add(Calendar.DATE, -30);
		Date onemonthbackdate = c.getTime();
		String onemonthbackdates = dateFormat.format(onemonthbackdate);
		try {
			Date dateBefore = dateFormat.parse(leadDate);
			Date dateAfter = dateFormat.parse(TodayDate);
			long difference = dateAfter.getTime() - dateBefore.getTime();
			float daysBetween = (difference / (1000 * 60 * 60 * 24));
			value = (int) daysBetween;
		} catch (Exception e) {
			e.printStackTrace();
		}
		Query query = session.createSQLQuery(
				"SELECT COUNT(lead_allsource.CONTACT_NO) AS TOTALCOUNT FROM lead_allsource WHERE LEAD_DATE BETWEEN to_date('"
						+ onemonthbackdates + " 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('" + TodayDate
						+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS') AND  contact_no = '" + mobileNo + "'");
		List totalCount = query.list();
		int ans = ((BigDecimal) totalCount.get(0)).intValue();
		if (ans == 0) {
			String k = "0";
			totalCount = Arrays.asList(k.split(","));
		} else if ((ans != 0) && (value <= 30)) {
			String k = "1";
			totalCount = Arrays.asList(k.split(","));
		} else {
			String k = "2";
			totalCount = Arrays.asList(k.split(","));
		}
		tx.commit();
		session.close();
		return totalCount;
	}

	@Override
	public List<String> getAutomailerSubStatus(String Subsvalue) {
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yy");
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = session
				.createSQLQuery("SELECT MAIL_TYPE FROM IHP_TEMPLATE_MAILER WHERE MAIL_TYPE = '" + Subsvalue + "'");
		List<String> totalSubsvalue = query.list();

		if (totalSubsvalue.size() > 0) {
			query = null;
			query = session.createSQLQuery(
					"SELECT MAIL_SUB_TYPE FROM IHP_TEMPLATE_MAILER table1 WHERE ENABLED = 1 AND MAIL_TYPE = '"
							+ Subsvalue + "' AND '" + formatter.format(new Date())
							+ "'  BETWEEN table1.START_DATE AND table1.END_DATE");
			totalSubsvalue.clear();
			totalSubsvalue = query.list();
		} else {
			totalSubsvalue.add("false");
		}
		tx.commit();
		session.close();
		return totalSubsvalue;
	}

	@Override
	public Integer AssignToCorporateSalesCount(int id, String leadsatus) {
		Session session = sessionFactory.openSession();
		Query query = session.createSQLQuery("select count(*) from lead_allsource_feedback  WHERE current_status ='"
				+ leadsatus + "' and record_id =" + id);
		List<Integer> totalCount = query.list();
		session.close();
		return Integer.parseInt("" + totalCount.get(0));
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<AllFeedback> getUserDataList(String startDate, String endDate, String department, String userName,
			String loginUserName, String report, String work_status) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		if (work_status.equalsIgnoreCase("Lead Update")) {
			if (report.equalsIgnoreCase("Single Record")) {
				if (department.equalsIgnoreCase("CORPORATE")) {
					if (userName.equals("All")) {
						query.append(
								" select t.UPDATED_BY,t.DEPARTMENT,t.CREATE_DATE,to_char(FEEDBACK)as FEEDBACK from (select UPDATED_BY, max(CREATE_DATE) as MaxCreatedDate from lead_allsource_feedback WHERE DEPARTMENT ='"
										+ department + "' and (CREATE_DATE BETWEEN to_date('" + startDate
										+ " 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('" + endDate
										+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS') ) group by UPDATED_BY )tm inner join lead_allsource_feedback t on tm.UPDATED_BY = t.UPDATED_BY and tm.MaxCreatedDate = t.CREATE_DATE ");
					} else {
						query.append(
								"select t.UPDATED_BY,t.DEPARTMENT, t.CREATE_DATE,to_char(FEEDBACK)as FEEDBACK from (select UPDATED_BY, max(CREATE_DATE) as MaxCreatedDate from lead_allsource_feedback WHERE DEPARTMENT ='CORPORATE' and ( CREATE_DATE BETWEEN to_date('01-01-2017 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('17-02-2017 23:59:59', 'dd-mm-yyyy HH24:MI:SS') ) AND UPDATED_BY = '"
										+ userName
										+ "' group by UPDATED_BY )tm inner join lead_allsource_feedback t on tm.UPDATED_BY = t.UPDATED_BY and tm.MaxCreatedDate = t.CREATE_DATE ");
					}
				} else {

					if (userName.equals("All")) {
						query.append(
								"select t.CREATED_BY,t.FOLLOWUP_TYPE, to_char(t.CREATED_DATETIME,'DD-MON-YYYY HH:MI:SS AM'),t.COMMENTS from (select CREATED_BY, max(CREATED_DATETIME) as CREATED_DATETIME from IHP_PHCLEADS_FOLLOWUPS WHERE CREATED_DATETIME IS NOT NULL and CREATED_DATETIME BETWEEN to_date('"
										+ startDate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('" + endDate
										+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS') group by CREATED_BY ) tm inner join IHP_PHCLEADS_FOLLOWUPS t on tm.CREATED_BY = t.CREATED_BY and tm.CREATED_DATETIME = t.CREATED_DATETIME ");
					} else {

						query.append(
								"select t.CREATED_BY,t.FOLLOWUP_TYPE, to_char(t.CREATED_DATETIME,'DD-MON-YYYY HH:MI:SS AM'),t.COMMENTS from (select CREATED_BY, max(CREATED_DATETIME) as CREATED_DATETIME from IHP_PHCLEADS_FOLLOWUPS WHERE CREATED_DATETIME IS NOT NULL and CREATED_DATETIME BETWEEN to_date('"
										+ startDate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('" + endDate
										+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS') AND CREATED_BY = '" + userName
										+ "' group by CREATED_BY ) tm inner join IHP_PHCLEADS_FOLLOWUPS t on tm.CREATED_BY = t.CREATED_BY and tm.CREATED_DATETIME = t.CREATED_DATETIME ");
					}
				}
			} else {
				if (department.equalsIgnoreCase("CORPORATE")) {

					if (userName.equals("All")) {
						query.append(
								" select Distinct UPDATED_BY,DEPARTMENT,CREATE_DATE,to_char(FEEDBACK)as FEEDBACK from lead_allsource_feedback  WHERE  DEPARTMENT ='"
										+ department + "' and CREATE_DATE BETWEEN to_date('" + startDate
										+ " 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('" + endDate
										+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS') order by CREATE_DATE desc ");
					} else {
						query.append(
								"select UPDATED_BY,DEPARTMENT, CREATE_DATE,to_char(FEEDBACK)as FEEDBACK from lead_allsource_feedback  WHERE  DEPARTMENT ='"
										+ department + "' AND UPDATED_BY = '" + userName
										+ "' and CREATE_DATE BETWEEN to_date('" + startDate
										+ " 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('" + endDate
										+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')order by CREATE_DATE desc ");
					}

				} else {
					if (userName.equals("All")) {
						query.append(
								"select  Distinct CREATED_BY,FOLLOWUP_TYPE,to_char(CREATED_DATETIME,'DD-MON-YYYY HH:MI:SS AM'),COMMENTS from IHP_PHCLEADS_FOLLOWUPS  WHERE CREATED_DATETIME BETWEEN to_date('"
										+ startDate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('" + endDate
										+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')order by  to_char(CREATED_DATETIME,'DD-MON-YYYY HH:MI:SS AM') desc ");
					} else {
						query.append(
								"select CREATED_BY,FOLLOWUP_TYPE,to_char(CREATED_DATETIME,'DD-MON-YYYY HH:MI:SS AM'), COMMENTS from IHP_PHCLEADS_FOLLOWUPS  WHERE  CREATED_BY = '"
										+ userName + "' and CREATED_DATETIME BETWEEN to_date('" + startDate
										+ " 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('" + endDate
										+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')order by to_char(CREATED_DATETIME,'DD-MON-YYYY HH:MI:SS AM') desc ");
					}
				}
			}
		}

		if (work_status.equalsIgnoreCase("Lead Insert")) {

			if (report.equalsIgnoreCase("Single Record")) {
				if (department.equalsIgnoreCase("CORPORATE")) {

					if (userName.equals("All")) {
						query.append(
								"select t.Created_By,t.Company_Name,to_char(t.Requestdatetime,'DD-MON-YYYY HH:MI:SS AM'),t.Full_Name from (select Created_By,max(Requestdatetime) as MaxCreatedDate from Subscriber_Contact_Details  WHERE Created_By IS NOT NULL  and Created_By IN (SELECT EMP_FIRSTNAME FROM IHP_EMPLOYEEPROFILE WHERE DEPARTMENT ='CORPORATE') and INQUIRY_TYPE ='CORPORATE' and ( Requestdatetime BETWEEN to_date('"
										+ startDate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('" + endDate
										+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS') )group by Created_By )tm inner join Subscriber_Contact_Details t on tm.Created_By = t.Created_By and tm.MaxCreatedDate = t.Requestdatetime");
					} else {
						query.append(
								"select t.Created_By,t.Company_Name,to_char(t.Requestdatetime,'DD-MON-YYYY HH:MI:SS AM'),t.Full_Name from (select Created_By,max(Requestdatetime) as MaxCreatedDate from Subscriber_Contact_Details  WHERE Created_By IS NOT NULL  and Created_By IN (SELECT EMP_FIRSTNAME FROM IHP_EMPLOYEEPROFILE WHERE DEPARTMENT ='CORPORATE') and INQUIRY_TYPE ='CORPORATE' and ( Requestdatetime BETWEEN to_date('01-01-2015 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') AND to_date('02-02-2017 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm') ) AND Created_By = '"
										+ userName
										+ "' group by Created_By )tm inner join Subscriber_Contact_Details t on tm.Created_By = t.Created_By and tm.MaxCreatedDate = t.Requestdatetime");
					}

				} else {
					if (userName.equals("All")) {
						query.append(
								" select  Distinct t.CREATED_BY,t.ACTIVITY_TYPE,to_char(t.CREATION_DATE,'DD-MON-YYYY HH:MI:SS AM'),concat(concat(t.FIRST_NAME,' '), t.LAST_NAME)   as FullName from (select CREATED_BY,max(CREATION_DATE) as CREATION_DATE from IHP_PHC_REGISTERATION  WHERE CREATION_DATE IS NOT NULL and CREATION_DATE BETWEEN to_date('"
										+ startDate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('" + endDate
										+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS') group by CREATED_BY ) tm  inner join IHP_PHC_REGISTERATION t on tm.CREATED_BY = t.CREATED_BY and tm.CREATION_DATE = t.CREATION_DATE ");
					} else {
						query.append(
								" select  Distinct t.CREATED_BY,t.ACTIVITY_TYPE,to_char(t.CREATION_DATE,'DD-MON-YYYY HH:MI:SS AM'),concat(concat(t.FIRST_NAME,' '), t.LAST_NAME)   as FullName from (select CREATED_BY,max(CREATION_DATE) as CREATION_DATE from IHP_PHC_REGISTERATION  WHERE CREATION_DATE IS NOT NULL and CREATION_DATE BETWEEN to_date('"
										+ startDate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('" + endDate
										+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS') and CREATED_BY = '" + userName
										+ "'  group by CREATED_BY ) tm  inner join IHP_PHC_REGISTERATION t on tm.CREATED_BY = t.CREATED_BY and tm.CREATION_DATE = t.CREATION_DATE ");

					}

				}
			} else {
				if (department.equalsIgnoreCase("CORPORATE")) {
					if (userName.equals("All")) {
						query.append(
								" select Created_By,Company_Name,to_char(Requestdatetime,'DD-MON-YYYY HH:MI:SS AM') ,Full_Name from Subscriber_Contact_Details  WHERE Created_By IS NOT NULL and Created_By IN ( SELECT EMP_FIRSTNAME  FROM IHP_EMPLOYEEPROFILE WHERE DEPARTMENT ='CORPORATE' )  and  INQUIRY_TYPE ='CORPORATE' and ( Requestdatetime BETWEEN to_date('"
										+ startDate + " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') AND to_date('" + endDate
										+ " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm')  ) order by Requestdatetime  desc ");
					} else {
						query.append(
								" select Created_By,Company_Name,to_char(Requestdatetime,'DD-MON-YYYY HH:MI:SS AM') ,Full_Name from Subscriber_Contact_Details  WHERE Created_By IS NOT NULL and Created_By IN ( SELECT EMP_FIRSTNAME  FROM IHP_EMPLOYEEPROFILE WHERE DEPARTMENT ='CORPORATE' )  and  INQUIRY_TYPE ='CORPORATE' and ( Requestdatetime BETWEEN to_date('"
										+ startDate + " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') AND to_date('" + endDate
										+ " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm')  ) AND Created_By = '" + userName
										+ "' order by Requestdatetime  desc ");

					}

				} else {

					if (userName.equals("All")) {
						query.append(
								" select Distinct CREATED_BY,ACTIVITY_TYPE,to_char(CREATION_DATE,'DD-MON-YYYY HH:MI:SS AM'),concat(concat(FIRST_NAME,' '),LAST_NAME)   as FullName from IHP_PHC_REGISTERATION  WHERE CREATION_DATE IS NOT NULL and CREATION_DATE BETWEEN to_date('"
										+ startDate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('" + endDate
										+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS') order by to_char(CREATION_DATE,'DD-MON-YYYY HH:MI:SS AM') desc");
					} else {
						query.append(
								"select CREATED_BY,ACTIVITY_TYPE, to_char(CREATION_DATE,'DD-MON-YYYY HH:MI:SS AM'),concat(concat(FIRST_NAME,' '), LAST_NAME)   as FullName from IHP_PHC_REGISTERATION WHERE  CREATION_DATE IS NOT NULL and CREATED_BY = '"
										+ userName + "' and CREATION_DATE BETWEEN to_date('" + startDate
										+ " 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('" + endDate
										+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS') order by CREATION_DATE desc ");
					}

				}
			}
		}

		Query sql = session.createSQLQuery(query.toString());
		Transaction tx = session.beginTransaction();
		sql.setFetchSize(50);
		@SuppressWarnings("rawtypes")
		List query1 = sql.list();
		session.flush();
		tx.commit();
		session.close();
		return query1;
	}

	@SuppressWarnings("unchecked")
	@Transient
	public List<AllFeedback> getCorporateFollowUpData(String startDate, String endDate, String recordId,
			String searchBy) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql = null;
		if (searchBy.equalsIgnoreCase("m")) {
			query.append(
					"SELECT LAF.FEEDBACK_ID\"feedbackid\",LAF.RECORD_ID\"recordid\",LAF.STATUS\"status\",LAF.CURRENT_STATUS\"substatus\",LAF.SOURCE_THROUGH\"sourth\","
							+ "LAF.AREA\"area\",TO_CHAR(LAF.FEEDBACK)\"feedback\",LAF.FOLLOWUP_DATES\"followdate\",LAF.OPENCLOSED\"openclosed\",LAF.VALID_INVALID\"validinvalid\",LAF.CURRENT_DATE\"currentdate\","
							+ "LAF.UPDATED_BY\"updatedBy\",LAF.VALIIN_REASON\"validinreason\",LAF.PKG_PITCHED\"pkg_pitched\",LAF.DEPARTMENT\"department\",LAF.CREATE_DATE\"creationdate\","
							+ "LAF.FOLLOWUP_TYPE\"followup_type\",LAF.ENQUIRYSTATUS\"enquiryStatus\",LAF.COMPLETION_PERCENT\"completion_percent\",LAF.STATUS_REASON\"statusreason\","
							+ "LAF.RENEWAL_DATE\"renewaldate\",LAF.CORPORATE_PRODUCT\"product\",LAF.SUB_PRODUCT\"subproduct\",LAF.CONTRACT_VALUE\"contract_value\","
							+ "LAF.NEXT_FOLLOWUP_TYPE\"next_followup_type\",LAF.CC\"cc\",LAF.SENDTO\"sendTo\",LAF.SUBJECT\"subject\","
							+ "LAF.UPDATEDBY_LIST\"updatedBy_list\",LAF.COMPANY_NAME\"companyname\",LA.CALLER_NAME\"body\",LA.CONTACT_NO\"contno\""
							+ "FROM LEAD_ALLSOURCE_FEEDBACK LAF LEFT OUTER JOIN LEAD_ALLSOURCE LA ON(LAF.RECORD_ID = LA.RECORD_ID) ");
			query.append(" WHERE CURRENT_STATUS ='Assign To Corporate Sales' AND LAF.CREATE_DATE BETWEEN to_date('"
					+ startDate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + endDate
					+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS') ");

			sql = session.createSQLQuery(query.toString()).addScalar("feedbackid", Hibernate.INTEGER)
					.addScalar("recordid", Hibernate.INTEGER).addScalar("status", Hibernate.STRING)
					.addScalar("substatus", Hibernate.STRING).addScalar("sourth", Hibernate.STRING)
					.addScalar("area", Hibernate.STRING).addScalar("feedback", Hibernate.STRING)
					.addScalar("followdate", Hibernate.TIMESTAMP).addScalar("openclosed", Hibernate.STRING)
					.addScalar("validinvalid", Hibernate.STRING).addScalar("currentdate", Hibernate.TIMESTAMP)
					.addScalar("updatedBy", Hibernate.STRING).addScalar("validinreason", Hibernate.STRING)
					.addScalar("pkg_pitched", Hibernate.STRING).addScalar("department", Hibernate.STRING)
					.addScalar("creationdate", Hibernate.TIMESTAMP).addScalar("followup_type", Hibernate.STRING)
					.addScalar("enquiryStatus", Hibernate.STRING).addScalar("completion_percent", Hibernate.INTEGER)
					.addScalar("statusreason", Hibernate.STRING).addScalar("renewaldate", Hibernate.TIMESTAMP)
					.addScalar("product", Hibernate.STRING).addScalar("subproduct", Hibernate.STRING)
					.addScalar("contract_value", Hibernate.INTEGER).addScalar("next_followup_type", Hibernate.STRING)
					.addScalar("cc", Hibernate.STRING).addScalar("sendTo", Hibernate.STRING)
					.addScalar("subject", Hibernate.STRING).addScalar("updatedBy_list", Hibernate.STRING)
					.addScalar("companyname", Hibernate.STRING).addScalar("body", Hibernate.STRING)
					.addScalar("contno", Hibernate.STRING)
					.setResultTransformer(Transformers.aliasToBean(AllFeedback.class));

		} else {
			query.append(
					"SELECT LAF.FEEDBACK_ID\"feedbackid\",LAF.RECORD_ID\"recordid\",LAF.STATUS\"status\",LAF.CURRENT_STATUS\"substatus\",LAF.SOURCE_THROUGH\"sourth\","
							+ "LAF.AREA\"area\",TO_CHAR(LAF.FEEDBACK)\"feedback\",LAF.FOLLOWUP_DATES\"followdate\",LAF.OPENCLOSED\"openclosed\",LAF.VALID_INVALID\"validinvalid\",LAF.CURRENT_DATE\"currentdate\","
							+ "LAF.UPDATED_BY\"updatedBy\",LAF.VALIIN_REASON\"validinreason\",LAF.PKG_PITCHED\"pkg_pitched\",LAF.DEPARTMENT\"department\",LAF.CREATE_DATE\"creationdate\","
							+ "LAF.FOLLOWUP_TYPE\"followup_type\",LAF.ENQUIRYSTATUS\"enquiryStatus\",LAF.COMPLETION_PERCENT\"completion_percent\",LAF.STATUS_REASON\"statusreason\","
							+ "LAF.RENEWAL_DATE\"renewaldate\",LAF.CORPORATE_PRODUCT\"product\",LAF.SUB_PRODUCT\"subproduct\",LAF.CONTRACT_VALUE\"contract_value\","
							+ "LAF.NEXT_FOLLOWUP_TYPE\"next_followup_type\",LAF.CC\"cc\",LAF.SENDTO\"sendTo\",LAF.SUBJECT\"subject\","
							+ "LAF.UPDATEDBY_LIST\"updatedBy_list\",LAF.COMPANY_NAME\"companyname\",LA.CALLER_NAME\"body\" "
							+ "FROM LEAD_ALLSOURCE_FEEDBACK LAF LEFT OUTER JOIN LEAD_ALLSOURCE LA ON(LAF.RECORD_ID = LA.RECORD_ID) ");
			query.append(" WHERE CURRENT_STATUS ='Assign To Corporate Sales' AND LAF.CREATE_DATE BETWEEN to_date('"
					+ startDate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + endDate
					+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS') AND LAF.AllLead.record_id = " + recordId);

			sql = session.createSQLQuery(query.toString()).addScalar("feedbackid", Hibernate.INTEGER)
					.addScalar("recordid", Hibernate.INTEGER).addScalar("status", Hibernate.STRING)
					.addScalar("substatus", Hibernate.STRING).addScalar("sourth", Hibernate.STRING)
					.addScalar("area", Hibernate.STRING).addScalar("feedback", Hibernate.STRING)
					.addScalar("followdate", Hibernate.TIMESTAMP).addScalar("openclosed", Hibernate.STRING)
					.addScalar("validinvalid", Hibernate.STRING).addScalar("currentdate", Hibernate.TIMESTAMP)
					.addScalar("updatedBy", Hibernate.STRING).addScalar("validinreason", Hibernate.STRING)
					.addScalar("pkg_pitched", Hibernate.STRING).addScalar("department", Hibernate.STRING)
					.addScalar("creationdate", Hibernate.TIMESTAMP).addScalar("followup_type", Hibernate.STRING)
					.addScalar("enquiryStatus", Hibernate.STRING).addScalar("completion_percent", Hibernate.INTEGER)
					.addScalar("statusreason", Hibernate.STRING).addScalar("renewaldate", Hibernate.TIMESTAMP)
					.addScalar("product", Hibernate.STRING).addScalar("subproduct", Hibernate.STRING)
					.addScalar("contract_value", Hibernate.INTEGER).addScalar("next_followup_type", Hibernate.STRING)
					.addScalar("cc", Hibernate.STRING).addScalar("sendTo", Hibernate.STRING)
					.addScalar("subject", Hibernate.STRING).addScalar("updatedBy_list", Hibernate.STRING)
					.addScalar("companyname", Hibernate.STRING).addScalar("body", Hibernate.STRING)
					.setResultTransformer(Transformers.aliasToBean(AllFeedback.class));
		}
		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<AllFeedback> FollowupReport = (List<AllFeedback>) sql.list();
		session.close();
		return FollowupReport;
	}

	@SuppressWarnings("unchecked")
	@Transient
	public List<AllFeedback> getIndusFollowUpData(String startDate, String endDate, String searchBy, String recordId) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		Query sql = null;
		if (searchBy.equalsIgnoreCase("m")) {
			query.append(
					"SELECT LAF.FEEDBACK_ID\"feedbackid\",LAF.RECORD_ID\"recordid\",LAF.STATUS\"status\",LAF.CURRENT_STATUS\"substatus\",LAF.SOURCE_THROUGH\"sourth\","
							+ "LAF.AREA\"area\",TO_CHAR(LAF.FEEDBACK)\"feedback\",LAF.FOLLOWUP_DATES\"followdate\",LAF.OPENCLOSED\"openclosed\",LAF.VALID_INVALID\"validinvalid\",LAF.CURRENT_DATE\"currentdate\","
							+ "LAF.UPDATED_BY\"updatedBy\",LAF.VALIIN_REASON\"validinreason\",LAF.PKG_PITCHED\"pkg_pitched\",LAF.DEPARTMENT\"department\",LAF.CREATE_DATE\"creationdate\","
							+ "LAF.FOLLOWUP_TYPE\"followup_type\",LAF.ENQUIRYSTATUS\"enquiryStatus\",LAF.COMPLETION_PERCENT\"completion_percent\",LAF.STATUS_REASON\"statusreason\","
							+ "LAF.RENEWAL_DATE\"renewaldate\",LAF.CORPORATE_PRODUCT\"product\",LAF.SUB_PRODUCT\"subproduct\",LAF.CONTRACT_VALUE\"contract_value\","
							+ "LAF.NEXT_FOLLOWUP_TYPE\"next_followup_type\",LAF.CC\"cc\",LAF.SENDTO\"sendTo\",LAF.SUBJECT\"subject\","
							+ "LAF.UPDATEDBY_LIST\"updatedBy_list\",LAF.COMPANY_NAME\"companyname\",LA.CALLER_NAME\"body\",LA.CONTACT_NO\"contno\",LA.CORPORATE_LEAD_TYPE\"corporate_lead_type\",LA.CALLER_NAME\"assignto\",LA.CREATED_BY\"createdby\",LAF.QUOTE_SEND_DATE\"Quote_send_date\""
							+ "FROM LEAD_ALLSOURCE_FEEDBACK LAF LEFT OUTER JOIN LEAD_ALLSOURCE LA ON(LAF.RECORD_ID = LA.RECORD_ID) WHERE ");
			query.append("LAF.CREATE_DATE BETWEEN to_date('" + startDate
					+ " 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('" + endDate
					+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");

			sql = session.createSQLQuery(query.toString()).addScalar("feedbackid", Hibernate.INTEGER)
					.addScalar("recordid", Hibernate.INTEGER).addScalar("status", Hibernate.STRING)
					.addScalar("substatus", Hibernate.STRING).addScalar("sourth", Hibernate.STRING)
					.addScalar("area", Hibernate.STRING).addScalar("feedback", Hibernate.STRING)
					.addScalar("followdate", Hibernate.TIMESTAMP).addScalar("openclosed", Hibernate.STRING)
					.addScalar("validinvalid", Hibernate.STRING).addScalar("currentdate", Hibernate.TIMESTAMP)
					.addScalar("updatedBy", Hibernate.STRING).addScalar("validinreason", Hibernate.STRING)
					.addScalar("pkg_pitched", Hibernate.STRING).addScalar("department", Hibernate.STRING)
					.addScalar("creationdate", Hibernate.TIMESTAMP).addScalar("followup_type", Hibernate.STRING)
					.addScalar("enquiryStatus", Hibernate.STRING).addScalar("completion_percent", Hibernate.INTEGER)
					.addScalar("statusreason", Hibernate.STRING).addScalar("renewaldate", Hibernate.TIMESTAMP)
					.addScalar("product", Hibernate.STRING).addScalar("subproduct", Hibernate.STRING)
					.addScalar("contract_value", Hibernate.INTEGER).addScalar("next_followup_type", Hibernate.STRING)
					.addScalar("cc", Hibernate.STRING).addScalar("sendTo", Hibernate.STRING)
					.addScalar("subject", Hibernate.STRING).addScalar("updatedBy_list", Hibernate.STRING)
					.addScalar("companyname", Hibernate.STRING).addScalar("body", Hibernate.STRING)
					.addScalar("contno", Hibernate.STRING).addScalar("corporate_lead_type", Hibernate.STRING)
					.addScalar("assignto", Hibernate.STRING).addScalar("createdby", Hibernate.STRING)
					.addScalar("Quote_send_date", Hibernate.TIMESTAMP) 
					.setResultTransformer(Transformers.aliasToBean(AllFeedback.class));
		} else if (searchBy.equalsIgnoreCase("r")) {
			query.append(
					"SELECT LAF.FEEDBACK_ID\"feedbackid\",LAF.RECORD_ID\"recordid\",LAF.STATUS\"status\",LAF.CURRENT_STATUS\"substatus\",LAF.SOURCE_THROUGH\"sourth\","
							+ "LAF.AREA\"area\",TO_CHAR(LAF.FEEDBACK)\"feedback\",LAF.FOLLOWUP_DATES\"followdate\",LAF.OPENCLOSED\"openclosed\",LAF.VALID_INVALID\"validinvalid\",LAF.CURRENT_DATE\"currentdate\","
							+ "LAF.UPDATED_BY\"updatedBy\",LAF.VALIIN_REASON\"validinreason\",LAF.PKG_PITCHED\"pkg_pitched\",LAF.DEPARTMENT\"department\",LAF.CREATE_DATE\"creationdate\","
							+ "LAF.FOLLOWUP_TYPE\"followup_type\",LAF.ENQUIRYSTATUS\"enquiryStatus\",LAF.COMPLETION_PERCENT\"completion_percent\",LAF.STATUS_REASON\"statusreason\","
							+ "LAF.RENEWAL_DATE\"renewaldate\",LAF.CORPORATE_PRODUCT\"product\",LAF.SUB_PRODUCT\"subproduct\",LAF.CONTRACT_VALUE\"contract_value\","
							+ "LAF.NEXT_FOLLOWUP_TYPE\"next_followup_type\",LAF.CC\"cc\",LAF.SENDTO\"sendTo\",LAF.SUBJECT\"subject\","
							+ "LAF.UPDATEDBY_LIST\"updatedBy_list\",LAF.COMPANY_NAME\"companyname\",LA.CALLER_NAME\"body\",LA.CORPORATE_LEAD_TYPE\"corporate_lead_type\",LA.CALLER_NAME\"assignto\",LA.CREATED_BY\"createdby\",LAF.QUOTE_SEND_DATE\"Quote_send_date\""
							+ "FROM LEAD_ALLSOURCE_FEEDBACK LAF LEFT OUTER JOIN LEAD_ALLSOURCE LA ON(LAF.RECORD_ID = LA.RECORD_ID) WHERE ");
			query.append(" LAF.record_id = " + recordId);
			query.append(" AND LAF.CREATE_DATE BETWEEN to_date('" + startDate
					+ " 00:00:00','dd-mm-yyyy HH24:MI:SS') AND to_date('" + endDate
					+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");

			sql = session.createSQLQuery(query.toString()).addScalar("feedbackid", Hibernate.INTEGER)
					.addScalar("recordid", Hibernate.INTEGER).addScalar("status", Hibernate.STRING)
					.addScalar("substatus", Hibernate.STRING).addScalar("sourth", Hibernate.STRING)
					.addScalar("area", Hibernate.STRING).addScalar("feedback", Hibernate.STRING)
					.addScalar("followdate", Hibernate.TIMESTAMP).addScalar("openclosed", Hibernate.STRING)
					.addScalar("validinvalid", Hibernate.STRING).addScalar("currentdate", Hibernate.TIMESTAMP)
					.addScalar("updatedBy", Hibernate.STRING).addScalar("validinreason", Hibernate.STRING)
					.addScalar("pkg_pitched", Hibernate.STRING).addScalar("department", Hibernate.STRING)
					.addScalar("creationdate", Hibernate.TIMESTAMP).addScalar("followup_type", Hibernate.STRING)
					.addScalar("enquiryStatus", Hibernate.STRING).addScalar("completion_percent", Hibernate.INTEGER)
					.addScalar("statusreason", Hibernate.STRING).addScalar("renewaldate", Hibernate.TIMESTAMP)
					.addScalar("product", Hibernate.STRING).addScalar("subproduct", Hibernate.STRING)
					.addScalar("contract_value", Hibernate.INTEGER).addScalar("next_followup_type", Hibernate.STRING)
					.addScalar("cc", Hibernate.STRING).addScalar("sendTo", Hibernate.STRING)
					.addScalar("subject", Hibernate.STRING).addScalar("updatedBy_list", Hibernate.STRING)
					.addScalar("companyname", Hibernate.STRING).addScalar("body", Hibernate.STRING)
					.addScalar("corporate_lead_type", Hibernate.STRING).addScalar("assignto", Hibernate.STRING)
					.addScalar("createdby", Hibernate.STRING)
					.addScalar("Quote_send_date", Hibernate.TIMESTAMP) 
					.setResultTransformer(Transformers.aliasToBean(AllFeedback.class));
		}
		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<AllFeedback> FollowupReport = (List<AllFeedback>) sql.list();
		session.close();
		return FollowupReport;
	}

	@Override
	public String getTrCorpoFeedback(String id) {
		String hql = "select trfeedback from TRFeedback as trfeedback where trfeedback.trRecordID ='" + id + "'";
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = session.createQuery(hql);

		List ligetlist = query.list();
		String getFeedback = UtilityClass.convertorJson(ligetlist);
		tx.commit();
		session.close();
		return getFeedback;

	}

	@Override
	public Test_hdfc_corporate getCorpoCaptureTr(int id) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();

		Test_hdfc_corporate trobject = (Test_hdfc_corporate) session.load(Test_hdfc_corporate.class, id);
		tx.commit();
		session.close();
		return trobject;
	}

	@Transient
	public int deleteRecord(String recordId) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = session.createQuery("DELETE FROM NewsForMarcom WHERE RECORDID =" + recordId);
		int result = query.executeUpdate();
		session.flush();
		tx.commit();
		session.close();
		return result;
	}

	public int addEmpContact(AllFeedback contact, Leadprocess contact1) {

		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		int allleadSourceID = (Integer) session.save(contact);
		int allLeadFeedbackID = (Integer) session.save(contact1);
		session.flush();
		tx.commit();
		session.close();
		session = null;
		if ("Assign To Insurance".equalsIgnoreCase(contact.getSubstatus())
				|| "Assign To Corporate Sales".equalsIgnoreCase(contact.getSubstatus())
				|| "Assign To UaeCorporate".equalsIgnoreCase(contact.getSubstatus())) {
			session = sessionFactory.openSession();
			AllFeedback fed = (AllFeedback) session.load(AllFeedback.class, allleadSourceID);
			session.flush();
			session.close();
		}
		logger.info("data inserted");
		return allLeadFeedbackID;

	}

	@Override
	public List<AllFeedback> getCorporateLeadStatus(String startdate, String enddate, String report) {
		List<AllFeedback> getCorporateLeadStatus = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		if (report.equalsIgnoreCase("CreationTimeReport")) {
			query.append(
					"select RECORD_ID as recordid from  LEAD_ALLSOURCE_FEEDBACK where ENQUIRYSTATUS = 'Closed- Lost' AND CREATE_DATE  BETWEEN to_date('"
							+ startdate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
							+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");
		} else {
			query.append(
					"select RECORD_ID as recordid from  LEAD_ALLSOURCE_FEEDBACK where ENQUIRYSTATUS = 'Closed- Lost' AND FOLLOWUP_DATES  BETWEEN to_date('"
							+ startdate + " 00:00:00','dd-mm-yyyy HH24:MI:SS') " + "AND to_date('" + enddate
							+ " 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");
		}
		Query sql = session.createSQLQuery(query.toString()).addScalar("recordid", Hibernate.INTEGER)
				.setResultTransformer(Transformers.aliasToBean(AllFeedback.class));
		getCorporateLeadStatus = (List<AllFeedback>) sql.list();
		session.close();
		return getCorporateLeadStatus;
	}

	@Override
	public List<AllFeedback> getLeadStatus(int record_id) {
		List<AllFeedback> getCorporateLeadStatus = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		query.append(
				"select ENQUIRYSTATUS as enquiryStatus from  LEAD_ALLSOURCE_FEEDBACK where  RECORD_ID =" + record_id);
		Query sql = session.createSQLQuery(query.toString()).addScalar("enquiryStatus", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(AllFeedback.class));
		getCorporateLeadStatus = (List<AllFeedback>) sql.list();
		session.close();
		return getCorporateLeadStatus;
	}

	@Override
	public List<Test_HdfcviewBean> getTransactionsReport(String startdate, String enddate, String type) {
		List<Test_HdfcviewBean> transactions = null;

		Date startDate = null;
		Date endDate = null;
		Date currentDate;
		DateFormat dateFormater = new SimpleDateFormat("dd-MM-yyyy");
		try {
			currentDate = dateFormater.parse(enddate);
			startDate = dateFormater.parse(startdate);
			endDate = DateUtils.addDays(currentDate, +1);
			logger.info("Start Date::" + startDate + ":: End Date::" + endDate);
		} catch (ParseException e) {
			e.printStackTrace();
		}

		StringBuilder sb = new StringBuilder();

		Session session = sessionFactory.openSession();

		if (type.equals("monthwise")) {
			sb.append(
					"select count(*) as no_of_trans,SUM(CASE WHEN testhdfc.Result= 'CAPTURED' then 1 else 0 end) as auth,");
			sb.append("SUM(CASE WHEN testhdfc.Result= 'NP' then 1 else 0 end) AS amt_sent,");
			sb.append("SUM(CASE WHEN testhdfc.Result= 'Pending' then 1 else 0 end) AS mm_temp_id,");
			sb.append("SUM(CASE WHEN testhdfc.Result= 'NOT CAPTURED' then 1 else 0 end) AS member_id,");
			sb.append("SUM(CASE WHEN testhdfc.errortext like ('%Authentication%') then 1 else 0 end) AS dc_age,");
			sb.append("SUM(CASE WHEN testhdfc.errortext like ('%Denied%') then 1 else 0 end) AS appt_number,");
			sb.append("SUM(CASE WHEN testhdfc.result= 'CANCELED' then 1 else 0 end) AS canceled,");
			sb.append("SUM(CASE WHEN UPPER(testhdfc.result) LIKE UPPER('%decline%') then 1 else 0 end) AS decline ");
			sb.append(" FROM TEST_HDFC testhdfc ");
			sb.append("where (transactionDateTime BETWEEN to_date('" + dateFormater.format(startDate)
					+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') ");
			sb.append("AND to_date('" + dateFormater.format(endDate)
					+ " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm')) order by transactionDateTime");

			Query sql = session.createSQLQuery(sb.toString()).addScalar("no_of_trans", Hibernate.INTEGER)
					.addScalar("auth", Hibernate.INTEGER).addScalar("amt_sent", Hibernate.INTEGER)
					.addScalar("mm_temp_id", Hibernate.INTEGER).addScalar("member_id", Hibernate.INTEGER)
					.addScalar("dc_age", Hibernate.INTEGER).addScalar("appt_number", Hibernate.INTEGER)
					.addScalar("canceled", Hibernate.INTEGER).addScalar("decline", Hibernate.INTEGER)
					.setResultTransformer(Transformers.aliasToBean(Test_HdfcviewBean.class));

			transactions = sql.list();
			String transactionsJsonn = UtilityClass.convertorJson(transactions);
			session.close();
			return transactions;

		} else {

			List<Test_HdfcviewBean> finaltransactions = new ArrayList<Test_HdfcviewBean>();
			List<Date> dates = new ArrayList<Date>();
			Calendar calendar = new GregorianCalendar();
			calendar.setTime(startDate);

			while (calendar.getTime().before(endDate)) {
				Date result = calendar.getTime();
				dates.add(result);
				calendar.add(Calendar.DATE, 1);
			}
			for (int i = 0; i < dates.size(); i++) {

				String listDate = (dates.get(i)).toString();

				String dateStr = listDate;
				DateFormat formatter = new SimpleDateFormat("E MMM dd HH:mm:ss Z yyyy");
				Date date = null;
				try {
					date = (Date) formatter.parse(dateStr);
				} catch (ParseException e) {
					e.printStackTrace();
				}
				Calendar cal = Calendar.getInstance();
				cal.setTime(date);
				String formatedDate = cal.get(Calendar.DATE) + "-" + (cal.get(Calendar.MONTH) + 1) + "-"
						+ cal.get(Calendar.YEAR);
				String finalformatedDate = null;
				SimpleDateFormat format1 = new SimpleDateFormat("dd-MM-yyyy");
				SimpleDateFormat format2 = new SimpleDateFormat("dd-MMM-yyyy");
				try {
					Date datea = format1.parse(formatedDate);
				} catch (ParseException e) {
					e.printStackTrace();
				}

				finalformatedDate = format2.format(date);

				List<Test_HdfcviewBean> ttt = null;
				StringBuilder sbuf = new StringBuilder();

				sbuf.append("select distinct to_date ('" + finalformatedDate.toUpperCase()
						+ "', 'DD.MON.YYYY') As datee, count(*) as no_of_trans,SUM(CASE WHEN testhdfc.Result= 'CAPTURED' then 1 else 0 end) as auth,");
				sbuf.append("SUM(CASE WHEN testhdfc.Result= 'NP' then 1 else 0 end) AS amt_sent,");
				sbuf.append("SUM(CASE WHEN testhdfc.Result= 'Pending' then 1 else 0 end) AS mm_temp_id,");
				sbuf.append("SUM(CASE WHEN testhdfc.Result= 'NOT CAPTURED' then 1 else 0 end) AS member_id,");
				sbuf.append("SUM(CASE WHEN testhdfc.errortext like ('%Authentication%') then 1 else 0 end) AS dc_age,");
				sbuf.append("SUM(CASE WHEN testhdfc.errortext like ('%Denied%') then 1 else 0 end) AS appt_number,");
				sbuf.append("SUM(CASE WHEN testhdfc.result= 'CANCELED' then 1 else 0 end) AS canceled,");
				sbuf.append(
						"SUM(CASE WHEN UPPER(testhdfc.result) LIKE UPPER('%decline%') then 1 else 0 end) AS decline ");
				sbuf.append(" FROM TEST_HDFC testhdfc ");
				sbuf.append("where (transactionDateTime BETWEEN to_date('" + finalformatedDate.toUpperCase()
						+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') ");
				sbuf.append("AND to_date('" + finalformatedDate.toUpperCase()
						+ " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm')) order by transactionDateTime");

				Query sql = session.createSQLQuery(sbuf.toString()).addScalar("datee", Hibernate.DATE)
						.addScalar("no_of_trans", Hibernate.INTEGER).addScalar("auth", Hibernate.INTEGER)
						.addScalar("amt_sent", Hibernate.INTEGER).addScalar("mm_temp_id", Hibernate.INTEGER)
						.addScalar("member_id", Hibernate.INTEGER).addScalar("dc_age", Hibernate.INTEGER)
						.addScalar("appt_number", Hibernate.INTEGER).addScalar("canceled", Hibernate.INTEGER)
						.addScalar("decline", Hibernate.INTEGER)
						.setResultTransformer(Transformers.aliasToBean(Test_HdfcviewBean.class));
				sql.setFetchSize(50);
				ttt = sql.list();
				finaltransactions.addAll(ttt);
			}

			session.close();
			return finaltransactions;

		}
	}

	public static List<Mvt_Doctor> deleteFBDuplicates(List<Mvt_Doctor> listContainingDuplicates) {
		final List<Mvt_Doctor> setToReturn = new ArrayList<Mvt_Doctor>();
		final Set<String> set1 = new HashSet<String>();
		for (Mvt_Doctor yourInt : listContainingDuplicates) {
			if (yourInt != null) {
				if (set1.add(yourInt.getName())) {
					setToReturn.add(yourInt);
				}
			}
		}
		return setToReturn;
	}

	public static ArrayList<String> findFBDuplicates(List<Mvt_Doctor> listContainingDuplicates) {

		final ArrayList<String> setToReturn = new ArrayList<String>();
		final Set<String> set1 = new HashSet<String>();

		for (Mvt_Doctor yourInt : listContainingDuplicates) {
			if (yourInt != null) {

				if (!set1.add(yourInt.getName())) {

					setToReturn.add(yourInt.getName());

				}
			}
		}

		return setToReturn;
	}

	@Override
	public List<String> saveMVTExcelData(List<Mvt_Doctor> fileContent) {

		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		List<Mvt_Doctor> fetchnameData = fetchAllDoctName();
		List<Mvt_Doctor> fetchhospitalnamedata = fetchAllHospName();
		List<Mvt_Doctor> fetchlocation = fetchAlllocation();

		List<String> repeatedId = new ArrayList<String>();
		for (Iterator<Mvt_Doctor> iterator = fileContent.iterator(); iterator.hasNext();) {
			Mvt_Doctor value = iterator.next();
			if (fetchnameData.indexOf(value.getName()) == -1
					&& fetchhospitalnamedata.indexOf(value.getHOSPITALNAME()) == -1
					&& fetchlocation.indexOf(value.getLOCATION()) == -1) {
				session.save(value);
			} else {
				repeatedId.add(value.getName());
				Set<String> hs = new HashSet<String>();
				hs.addAll(repeatedId);
				repeatedId.clear();
				repeatedId.addAll(hs);
			}
		}
		tx.commit();
		session.close();

		return repeatedId;

	}

	public List<Mvt_Doctor> fetchAllDoctName() {
		Session session = sessionFactory.openSession();
		ArrayList<Mvt_Doctor> list = null;
		Query query = session.createQuery("SELECT name FROM Mvt_Doctor");
		list = (ArrayList<Mvt_Doctor>) query.list();
		session.close();
		return list;
	}

	public List<Mvt_Doctor> fetchAllHospName() {
		Session session = sessionFactory.openSession();
		ArrayList<Mvt_Doctor> list = null;
		Query query = session.createQuery("SELECT HOSPITALNAME FROM Mvt_Doctor");
		list = (ArrayList<Mvt_Doctor>) query.list();
		session.close();
		return list;
	}

	public List<Mvt_Doctor> fetchAlllocation() {
		Session session = sessionFactory.openSession();
		ArrayList<Mvt_Doctor> list = null;
		Query query = session.createQuery("SELECT LOCATION FROM Mvt_Doctor");
		list = (ArrayList<Mvt_Doctor>) query.list();
		session.close();
		return list;
	}

	@Override
	public List<String> saveHospitalMVTExcelData(List<Mvt_Hospital> fileContent) {

		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		List<String> repeatedId = new ArrayList<String>();
		for (Iterator<Mvt_Hospital> iterator = fileContent.iterator(); iterator.hasNext();) {
			Mvt_Hospital value = iterator.next();
			session.save(value);
		}
		tx.commit();
		session.close();

		return repeatedId;

	}

	@Override
	public List<String> saveCostMVTExcelData(List<Mvt_Cost> fileContent) {

		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		List<String> repeatedId = new ArrayList<String>();
		for (Iterator<Mvt_Cost> iterator = fileContent.iterator(); iterator.hasNext();) {
			Mvt_Cost value = iterator.next();
			session.save(value);
		}
		tx.commit();
		session.close();

		return repeatedId;

	}

	@Override
	public Integer GetSalesCount(int id) {
		Session session = sessionFactory.openSession();
		Query query = session.createSQLQuery(
				"select count(*) from lead_allsource_feedback  WHERE VALIIN_REASON ='Sale done' and record_id =" + id);
		List<Integer> totalCount = query.list();
		session.close();
		return Integer.parseInt("" + totalCount.get(0));
	}

	@Override
	public void Addtransactionform(Test_hdfc test_hdfc) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		session.save(test_hdfc);
		logger.info("newtransactiondform : " + test_hdfc);
		session.flush();
		tx.commit();
		logger.info("data inserted");
		session.close();
		logger.info("Add Data into Test hdfc done");

	}

	@SuppressWarnings("unchecked")
	@Override
	public List<LMSReport> getGoogleReport(String startdate, String enddate, String[] sourcethrough,
			String groupByField, String dateWiseSelection, String sourcesite, String subgroupBy) {
		if (groupByField.equalsIgnoreCase("UTM_CAMPAIGN")) {
			groupByField = "CAMPAIGN";
		} else if (groupByField.equalsIgnoreCase("UTM_GROUP")) {
			groupByField = "AD_GROUP";
		} else if (groupByField.equalsIgnoreCase("UTM_TERM")) {
			groupByField = "KEYWORD";
		} else {

		}
		String subgroupByroot = null;
		if (subgroupBy.equalsIgnoreCase("UTM_GROUP")) {
			subgroupByroot = "AD_GROUP";
		} else {
			subgroupByroot = "KEYWORD";
		}
		String sourcethrfilter = "";
		String all = "all";
		boolean b = true;
		b = Arrays.asList(sourcethrough).contains(all);
		{
			sourcethrfilter = sourcethrfilter.concat(" AND SOURCE_THROUGH IN (");
			int size = Arrays.asList(sourcethrough).size();
			for (int i = 0; i < size; i++) {
				sourcethrfilter = sourcethrfilter
						.concat(" " + " '" + Arrays.asList(sourcethrough).get(i).replace("'", "''") + "'");
				if (i < size - 1) {
					sourcethrfilter = sourcethrfilter.concat(" ,");
				}
			}
			sourcethrfilter = sourcethrfilter.concat(" )");
		}

		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		String select = "SELECT SOURCE_THROUGH  \"sourceThrough\" , ";
		String groupByFields = "SOURCE_THROUGH";
		if (groupByField != null && !groupByField.isEmpty()) {
			select = select + groupByField + " \"groupBy\", ";

			groupByFields = groupByFields + ", " + groupByField;
		}
		if (subgroupBy != null && !subgroupBy.isEmpty()) {
			select = select + subgroupByroot + "\"utm_group\", ";
			groupByFields = groupByFields + ", " + subgroupByroot;
		}
		query.append(select);
		query.append("sum(clicks) \"Clicks\" , sum(cost)  \"Cost\"   from IHP_GOOGLE_PAID_REPORT ");
		query.append("WHERE REPORT_DATE ");
		query.append("BETWEEN to_date('" + startdate + " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') AND to_date('" + enddate
				+ " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm') AND SOURCE_THROUGH!=' --' AND ");
		query.append("SOURCE_THROUGH IS NOT NULL " + sourcethrfilter + "");
		query.append("GROUP BY " + groupByFields);

		Transaction tx = session.beginTransaction();
		Query sql = session.createSQLQuery(query.toString())
				.setResultTransformer(Transformers.aliasToBean(LMSReport.class));

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<LMSReport> googlepaidreport = (List<LMSReport>) sql.list();
		session.flush();

		tx.commit();
		session.close();
		return googlepaidreport;
	}

	@Override
	public List<LMSReport> getDashboardGoogleReport(String startdate, String enddate, String[] sourcethrough,
			String groupByField, String dateWiseSelection, String sourcesite, String subgroupBy) {

		String sourcethrfilter = "";
		String all = "all";
		boolean b = true;
		b = Arrays.asList(sourcethrough).contains(all);
		{
			sourcethrfilter = sourcethrfilter.concat(" AND LA.SOURCE_THROUGH IN (");
			int size = Arrays.asList(sourcethrough).size();
			for (int i = 0; i < size; i++) {
				sourcethrfilter = sourcethrfilter
						.concat(" " + " '" + Arrays.asList(sourcethrough).get(i).replace("'", "''") + "'");
				if (i < size - 1) {
					sourcethrfilter = sourcethrfilter.concat(" ,");
				}
			}
			sourcethrfilter = sourcethrfilter.concat(" )");
		}

		String select = "SELECT LA.SOURCE_THROUGH \"sourth\", ";
		String groupByFields = "LA.SOURCE_THROUGH";
		if (groupByField != null && !groupByField.isEmpty()) {
			select = select + groupByField + "\"groupBy\", ";

			groupByFields = groupByFields + ", SCD." + groupByField;
		}
		if (subgroupBy != null && !subgroupBy.isEmpty()) {
			select = select + subgroupBy + "\"utm_group\", ";
			groupByFields = groupByFields + ", SCD." + subgroupBy.toLowerCase();
		}
		StringBuffer query = new StringBuffer(250);
		query.append(select);
		query.append("count(FB2.VALID_INVALID) \"total\", ");
		query.append("SUM((CASE WHEN FB2.VALID_INVALID = 'blank' THEN 1 ELSE 0 END)) \"blank\", ");
		query.append("SUM((CASE WHEN FB2.VALID_INVALID = 'invalid' THEN 1 ELSE 0 END)) \"invalid\", ");
		query.append("SUM((CASE WHEN FB2.VALID_INVALID = 'valid' THEN 1 ELSE 0 END)) \"valid\", ");
		query.append("SUM((CASE WHEN FB2.VALIIN_REASON = 'Sale done' THEN 1 ELSE 0 END)) \"conversion\", ");
		query.append(
				"ROUND(SUM((CASE  WHEN FB2.VALID_INVALID = 'blank' THEN 1 ELSE 0 END))*100/count(FB2.VALID_INVALID),2) \"Blank_Percent\", ");
		query.append(
				"ROUND(SUM((CASE WHEN FB2.VALID_INVALID = 'invalid' THEN 1 ELSE 0 END))*100/count(FB2.VALID_INVALID),2) \"Invalid_Percent\", ");
		query.append(
				"ROUND(SUM((CASE WHEN FB2.VALID_INVALID = 'valid' THEN 1 ELSE 0 END))*100/count(FB2.VALID_INVALID),2) \"Valid_Percent\", ");
		query.append(
				"ROUND(SUM((CASE WHEN FB2.VALIIN_REASON = 'Sale done' THEN 1 ELSE 0 END))*100/(SUM((CASE WHEN FB2.VALID_INVALID = 'valid'THEN 1 END))),2) \"SaleDone_Percent\" ");
		query.append("FROM ");
		query.append("LEAD_ALLSOURCE LA ");
		query.append("LEFT OUTER JOIN ");
		query.append("( ");
		query.append("   select ");
		query.append("        max(FEEDBACK_ID) FEEDBACK_ID, ");
		query.append("        RECORD_ID ");
		query.append("   from ");
		query.append("        LEAD_ALLSOURCE_FEEDBACK ");
		query.append("    GROUP BY ");
		query.append("        RECORD_ID  ");
		query.append(") FB1 ");
		query.append("ON  ( ");
		query.append("        LA.RECORD_ID = FB1.RECORD_ID ");
		query.append("    ) ");
		query.append("LEFT OUTER JOIN ");
		query.append("LEAD_ALLSOURCE_FEEDBACK FB2 ");
		query.append("ON ( ");
		query.append("        FB1.FEEDBACK_ID = FB2.FEEDBACK_ID ");
		query.append("    ) ");
		query.append("LEFT OUTER JOIN ");
		query.append("IHP_PROCESSING IP ON (LA.RECORD_ID = IP.RECORD_ID) ");
		query.append("LEFT OUTER JOIN ");
		query.append("SUBSCRIBER_CONTACT_DETAILS SCD ON (IP.QUE_ID = SCD.RECORD_ID) ");
		query.append("WHERE ");
		query.append("LA." + dateWiseSelection + " BETWEEN to_date('" + startdate
				+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') AND to_date('" + enddate
				+ " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS pm') AND ");
		query.append("LA.SOURCE_THROUGH IS NOT NULL " + sourcethrfilter + " AND ");
		query.append(
				"(SCD.IP NOT IN ('202.71.142.42','115.113.153.154','157.33.198.174','49.35.249.154','106.79.185.254','157.33.156.241','49.35.50.26','115.113.153.200') OR SCD.IP is null) AND ");

		if (!sourcesite.equalsIgnoreCase("all")) {
			if (sourcesite.contains("AE")) {
				query.append("(SCD.INQUIRY_TYPE NOT IN('MVT') OR SCD.INQUIRY_TYPE IS NULL) AND ");
				query.append("LA.CITY IN('Dubai','Abu Dhabi','AI Ain','Sharjah','Oman') AND ");
			} else if (sourcesite.contains("MVT")) {
				query.append("SCD.INQUIRY_TYPE IN('MVT') AND ");

			} else {
				query.append("(SCD.INQUIRY_TYPE NOT IN('MVT') OR SCD.INQUIRY_TYPE IS NULL) AND ");
				query.append("LA.CITY NOT IN('Dubai','Abu Dhabi','AI Ain','Sharjah','Oman') AND ");
			}
		}
		query.append("LA.ENABLE = 1 ");
		query.append("GROUP BY " + groupByFields);

		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query sql = session.createSQLQuery(query.toString())
				.setResultTransformer(Transformers.aliasToBean(LMSReport.class));

		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<LMSReport> query1 = (List<LMSReport>) sql.list();
		session.flush();

		tx.commit();
		session.close();
		return query1;
	}

	@Override
	public String getReminder(String startdate, String enddate) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getFirstName();
		String dept = user.getDepartment();
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query;
		List<Integer> totalCount = null;
		if (dept.equals("TELESALES")) {

			if (!user.getUsername().equals("admin")) {
				query = session.createSQLQuery(
						"select count(*) from LEAD_ALLSOURCE la where(la .FOLLOWUP_DATES BETWEEN to_date('" + startdate
								+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') AND to_date('" + enddate
								+ "', 'dd-mm-yyyy HH:MI:SS pm')) and la.ENABLE=1 and la.CALLER_NAME='" + username
								+ "'");
			} else {
				query = session.createSQLQuery(
						"select count(*) from LEAD_ALLSOURCE la where(la .FOLLOWUP_DATES BETWEEN to_date('" + startdate
								+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') AND to_date('" + enddate
								+ "', 'dd-mm-yyyy HH:MI:SS pm')) and la.ENABLE=1");
			}
			// logger.info("Reminder count query : " + query);
			totalCount = query.list();
			// logger.info("Reminder count is : " + totalCount);
			session.flush();
			tx.commit();
			session.close();
			return "" + totalCount.get(0);
		} else {
			return "0";
		}
	}

	@Override
	public List<AllLead> getReminderData(String startdate, String enddate) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getFirstName();
		String dept = user.getDepartment();
		List<AllLead> query = null;
		if (dept.equals("TELESALES")) {
			StringBuffer sb = new StringBuffer(150);
			sb.append(
					"SELECT alllead.record_id as record_id, alllead.ldate as ldate, alllead.source as source,alllead.clientname as clientname, alllead.contno as contno, alllead.email as email, alllead.city as city,alllead.query as query, alllead.distruby as distruby, alllead.callername as callername, alllead.pkg_pitched as pkg_pitched,alllead.assigndate as assigndate, alllead.status as status, alllead.substatus as substatus,alllead.sourth as sourth, TO_CHAR(alllead.closerremark) as closure_remark, alllead.followdate as followdate,alllead.openclosed as openclosed, alllead.alternateno as alternateno,alllead.age as age,alllead.gender as gender,alllead.pkg_pitched_status as pkg_pitched_status,alllead.pkg_pitched_count as pkg_pitched_count from AllLead as alllead ")
					.append("where (alllead.followdate BETWEEN to_date('" + startdate
							+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS am') AND to_date('" + enddate
							+ "', 'dd-mm-yyyy HH:MI:SS pm')) ")
					.append("AND alllead.enable = 1 ");
			if (!user.getUsername().equals("admin")) {
				sb.append("AND (alllead.callername = '" + username + "') order by alllead.followdate asc ");
			} else {
				sb.append("order by alllead.followdate asc");
			}

			Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			Query sql = session.createQuery(sb.toString())
					.setResultTransformer(Transformers.aliasToBean(AllLead.class));
			// logger.info("Reminder all data query : " + sql);
			sql.setFetchSize(50);
			query = (List<AllLead>) sql.list();
			// logger.info("Reminder all data list : " + query);
			session.flush();
			tx.commit();
			session.close();
		}
		return query;

	}

	@Override
	public List<String> getChatbotData(String ID) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		String query = "SELECT RECORD_ID,FULL_NAME,AGE,CHECKUP_CITY,MEDICAL_HISTORY,FAMILY_HISTORY,HEALTH_PACKAGE,HEIGHT,WEIGHT,BMI,DRINKING,EXERCISE,SMOKING,CONTACT_NO,CITY,EMAIL_ID,GENDER,IP,MEDICAL_CONDITION,WHAT_CONTACT_NO,MLM_STATUS,PACKAGE_FOR from SUBSCRIBER_CONTACT_DETAILS where record_id ="
				+ ID + " ";
		@SuppressWarnings("unchecked")
		List<String> sponsorList = this.sessionFactory.getCurrentSession().createSQLQuery(query).list();
		tx.commit();
		session.close();
		if (sponsorList.size() > 0)
			return sponsorList;
		return null;
	}

	@Override
	public String getSummaryProcessedRecordById(Integer recordId) {
		Session session = sessionFactory.openSession();
		Query query = session.createSQLQuery(
				"select PHYSICIAN_STATUS from IHP_GENE_COUNS_SUMMARY_DATA where RECORD_ID='" + recordId + "'");
		String result = (String) query.uniqueResult();
		session.flush();
		session.close();
		if (result != null) {
			if (result.equalsIgnoreCase("Done")) {
				return "True";
			} else {
				return "False";
			}
		} else {
			return "False";
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<LeadDetailsOnRecoedId> getDataOnMobileNo(String record_id) {

		List<LeadDetailsOnRecoedId> details = new ArrayList<LeadDetailsOnRecoedId>();
		LeadDetailsOnRecoedId allDetails = new LeadDetailsOnRecoedId();
		Session session = sessionFactory.openSession();
		String query = "SELECT SCD.RECORD_ID as record_id ,SCD.CLIENT_NAME as client_name,SCD.EMAIL as email,SCD.CONTACT_NO as contact_No,SCD.AGE as age,SCD.GENDER as gender,SCD.CITY as city FROM LEAD_ALLSOURCE SCD WHERE SCD.RECORD_ID='"
				+ record_id.trim() + "'";
		Query sql = session.createSQLQuery(query.toString()).addScalar("record_id", Hibernate.STRING)
				.addScalar("client_name", Hibernate.STRING).addScalar("email", Hibernate.STRING)
				.addScalar("contact_No", Hibernate.STRING).addScalar("age", Hibernate.STRING)
				.addScalar("gender", Hibernate.STRING).addScalar("city", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(LeadDetailsOnRecoedId.class));
		sql.setFetchSize(50);
		List<LeadDetailsOnRecoedId> alldata = (List<LeadDetailsOnRecoedId>) sql.list();
		for (LeadDetailsOnRecoedId data : alldata) {
			allDetails.setAge(data.getAge());
			allDetails.setCity(data.getCity());
			allDetails.setContact_No(data.getContact_No());
			allDetails.setEmail(data.getEmail());
			allDetails.setGender(data.getGender());
			allDetails.setClient_name(data.getClient_name());
			// String full_name = data.getFull_Name();
			/*
			 * String[] splitStr = full_name.trim().split("\\s+"); if(splitStr.length==2) {
			 * allDetails.setFirstName(splitStr[0]); allDetails.setLastName(splitStr[1]); }
			 * if(splitStr.length>2) { allDetails.setFirstName(splitStr[0]);
			 * allDetails.setMiddleName(splitStr[1]);
			 * 
			 * String lastName = new String(); if(splitStr.length>3) { for(int i=2;
			 * i<splitStr.length; i++) { lastName = lastName +splitStr[i]+" "; } }else {
			 * allDetails.setLastName(splitStr[2]); } allDetails.setLastName(lastName); }
			 */
			details.add(allDetails);

		}
		return details;
	}

	@Override
	public boolean SaveDetailsForPG(String recordId, String firstName, String age, String gender, String city,
			String contactNo, String email, String packageName, String bookingAmt, String currency) {

		String str = "firstName=" + firstName + "&contactNo=" + contactNo + "&email=" + email + "&gender=" + gender
				+ "&age=" + age + "&city=" + city + "&packageName=" + packageName + "&bookingAmt=" + bookingAmt
				+ "&recordId=" + recordId + "&currency=" + currency;

		int linkCount = 1;
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Date date = new Date();
		Calendar calendar = Calendar.getInstance();
		calendar.add(Calendar.DAY_OF_YEAR, 1);
		Date tomorrow = calendar.getTime();
		String tomorrowAsString = formatter.format(tomorrow);
		String format = formatter.format(date);

		Session session = sessionFactory.openSession();
		String hql = "INSERT INTO IHP_IPG_LINK_DETAILS  (RECORD_ID,SUB_RECORD_ID,FULL_NAME,CURRENCY,CONTACT_NO,EMAID_ID,AGE\r\n"
				+ ",GENDER,CITY,PACKAGE_NAME,BOOKING_AMOUNT,LINK_CREATE_COUNT,LINK_CREATE_DATE,LINK_EXPIRY_DATE) VALUES(INDUS.IPG_LINK_DETAILS_seq.nextval,"
				+ recordId + ",'" + firstName + "','" + currency + "','" + contactNo + "','" + email + "','" + age
				+ "','" + gender + "','" + city + "','" + packageName + "','" + bookingAmt + "','" + linkCount + "','"
				+ format + "','" + tomorrowAsString + "') ";

		Query query = session.createSQLQuery(hql);
		int result = query.executeUpdate();
		session.close();
		if (result > 0) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public boolean sendSMSForPGLink(String contactNo, String firstName, String recordId, String bookingAmt) {
		boolean result = false;
		String file_name = encrypt(recordId);
		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Date currentdatetime = new Date();

		String postData = "";
		String retval = "Resp=";

		String User = "indusplus"; /* User Name on SMS Country */
		String passwd = "smsplus"; /* Password */
		String mobilenumber = contactNo; /* No. of Mobile Numbers */
		logger.info("contact_number" + contactNo);

		// String message="Dear Customer, Indus has requested payment of INR
		// "+bookingAmt+". You can pay through this
		// link: https://iconnect.indushealthplus.com/IHP/IPGLink?url="+file_name+",
		// Regards Indus Health Plus Pvt. Ltd";
		String message = "Dear Customer, Indus has requested payment of INR " + bookingAmt
				+ ". You can pay through this link: https://iconnect.indushealthplus.com/IHP/IPGLink?url=" + file_name
				+ ", Regards Indus Health Plus Pvt. Ltd";

		String sid = "INDUSP"; /* Sender Id */
		String mtype = "N";
		String DR = "Y";
		// mobilenumber="919423509008";

		try {
			postData += "User=" + URLEncoder.encode(User, "UTF-8") + "&passwd=" + passwd + "&mobilenumber="
					+ mobilenumber + "&message=" + URLEncoder.encode(message, "UTF-8") + "&sid=" + sid + "&mtype="
					+ mtype + "&DR=" + DR;

			URL url = new URL("https://api.smscountry.com/SMSCwebservice_bulk.aspx");
			/* URL url = new URL("http://www.smscountry.com/index.aspx"); */

			HttpURLConnection urlconnection = (HttpURLConnection) url.openConnection();

			urlconnection.setRequestMethod("POST");
			urlconnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
			urlconnection.setDoOutput(true);

			OutputStreamWriter out = new OutputStreamWriter(urlconnection.getOutputStream());

			out.write(postData);

			out.close();

			BufferedReader in = new BufferedReader(new InputStreamReader(urlconnection.getInputStream()));
			String decodedString;

			while ((decodedString = in.readLine()) != null) {
				retval += decodedString;
			}
			logger.info("Msg is sent from SMS Api");
			in.close();
			Date DateTime = new Date();
			
			if(retval.contains("OK")) {
				logger.info(dateFormat.format(DateTime) + "-" + "INSIDE END :: SMSSOF msg sent to Cell no:" + mobilenumber);
				result=true;
			}else {
				result=false;
				logger.info("message is not sent");
			}
		} catch (Exception mex) {
			// mex.printStackTrace();
			logger.info("-" + "INSIDE Catch :: SMSSOF msg sent to Cell no:" + mobilenumber);
			result= false;
		}
		return result;

	}

	@Override
	public boolean sendEmailForPGLink(String email, String firstName, String recordId, String bookingAmt) {
		// email="rohit.fulari@indushealthplus.com";
		String file_name = encrypt(recordId);
		String url = file_name;
		Boolean mails = UtilityClass.callToSendEmail("IPG_LINK", "" + url, "" + email, "www.indushealthplus.com", " ",
				bookingAmt);
		return mails;
	}

	public String encrypt(@RequestParam("value") String value) {
		byte[] encryptArray = Base64.encodeBase64(value.getBytes());
		String encstr = null;
		try {
			encstr = new String(encryptArray, "UTF-8");
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		return encstr;
	}

	@Override
	public void updateSmsDetailsForPG(String recordId) {

		Session session = sessionFactory.openSession();
		String hql = "UPDATE IHP_IPG_LINK_DETAILS SET SMS_SENT='SENT' WHERE SUB_RECORD_ID='" + recordId
				+ "' AND RECORD_ID=(SELECT MAX(RECORD_ID) FROM IHP_IPG_LINK_DETAILS)";
		Query query = session.createSQLQuery(hql);
		int result = query.executeUpdate();
		session.close();
	}

	@Override
	public void updateEmailDetailsForPG(String recordId) {
		Session session = sessionFactory.openSession();
		String hql = "UPDATE IHP_IPG_LINK_DETAILS SET EMAIL_SENT='SENT' WHERE SUB_RECORD_ID='" + recordId
				+ "' AND RECORD_ID=(SELECT MAX(RECORD_ID) FROM IHP_IPG_LINK_DETAILS)";
		Query query = session.createSQLQuery(hql);
		int result = query.executeUpdate();
		session.close();
	}

	@Override
	public Object checkRecordIdExist(String recordId) {
		Session session = sessionFactory.openSession();
		Query query = null;
		query = session.createSQLQuery(
				"SELECT DISTINCT(SUB.RECORD_ID) FROM LEAD_ALLSOURCE SUB INNER JOIN IHP_PROCESSING IP ON (SUB.RECORD_ID = IP.QUE_ID) INNER JOIN LEAD_ALLSOURCE LA ON (LA.RECORD_ID = IP.RECORD_ID) WHERE SUB.RECORD_ID='"
						+ recordId + "'");
		Object uniqueResult = query.uniqueResult();
		session.close();
		return uniqueResult;

	}

	@Override
	public boolean sendWhatsAppForPGLink(String contactNo, String firstName, String recordId, String bookingAmt) {
		boolean result = false;
		String file_name = encrypt(recordId);
		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Date currentdatetime = new Date();
		String postData = "";
		String retval = "Resp=";
		String mobilenumber = contactNo; /* No. of Mobile Numbers */
		logger.info("contact_number" + contactNo);

		if (contactNo.length() == 10) {
			mobilenumber = "91" + contactNo;
		} else {
			mobilenumber = contactNo;
		}
		recordId = encrypt(recordId);
		String userid = "indushealthwa";
		String wabaNumber = "919049022222";
		String output = "json";
		String msgType = "text";
		String templateName = "waipgpaymentlink";
		String sendMethod = "quick";
		String message = null;
		// String path =
		// "https://iconnect.indushealthplus.com/LMS/Genetics/Dw?g=1234567&v=v2";
		String msg = "Dear " + firstName + ",\r\n" + "Indus has requested payment of INR " + bookingAmt
				+ ". You can pay through this link: https://iconnect.indushealthplus.com/IHP/IPGLink?url=" + file_name
				+ ", \r\n" + "\r\n" + "Regards\r\n" + "Indus Health Plus Pvt. Ltd";

		logger.info("message" + msg);
		String apikey = "9b63e2e2e720b920acdc2c8d7045350c3746e0a7";
		try {
			postData = "userid=" + URLEncoder.encode(userid, "UTF-8") + "&msg=" + URLEncoder.encode(msg, "UTF-8")
					+ "&wabaNumber=" + URLEncoder.encode(wabaNumber, "UTF-8") + "&output="
					+ URLEncoder.encode(output, "UTF-8") + "&mobile=" + URLEncoder.encode(mobilenumber, "UTF-8")
					+ "&sendMethod=" + URLEncoder.encode(sendMethod, "UTF-8") + "&msgType="
					+ URLEncoder.encode(msgType, "UTF-8") + "&templateName=" + URLEncoder.encode(templateName, "UTF-8");

			URL url = new URL("https://theultimate.io/WAApi/send?" + postData);
			HttpURLConnection urlconnection = (HttpURLConnection) url.openConnection();
			urlconnection.setRequestMethod("POST");
			urlconnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
			urlconnection.setRequestProperty("apikey", apikey);
			urlconnection.setDoOutput(true);
			urlconnection.setDoInput(true);

			try (OutputStream outputStream = urlconnection.getOutputStream()) {
				byte[] requestBodyBytes = postData.getBytes(StandardCharsets.UTF_8);
				outputStream.write(requestBodyBytes, 0, requestBodyBytes.length);
			}
			int responseCode = urlconnection.getResponseCode();
			BufferedReader in = new BufferedReader(new InputStreamReader(urlconnection.getInputStream()));
			String decodedString;
			while ((decodedString = in.readLine()) != null) {
				retval += decodedString;
			}
			logger.info("Msg is sent from SMS Api");
			in.close();
			Date DateTime = new Date();
			logger.info(dateFormat.format(DateTime) + "-" + "INSIDE END :: SMSSOF msg sent to Cell no:" + mobilenumber);
			if (retval.contains("success")) {
				result = true;
			} else {
				result = false;
				logger.info("whatsApp message is not sent");
			}

		} catch (Exception mex) {
			// mex.printStackTrace();
			logger.info("-" + "INSIDE Catch :: SMSSOF msg sent to Cell no:" + mobilenumber);
			result = false;
		}
		return result;
	}

	@Override
	public List<Source> getCorporateQuickleads(String startdate, String enddate, String listEnquiryType, String dept) 
	{
		Session session = sessionFactory.openSession();
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		logger.info(startdate + " " + enddate);
		StringBuffer sb = new StringBuffer(150);

		sb.append(" select source from Source as source");
		sb.append(" where source.enabled=1 and source.REQUESTDATETIME between to_date('" + startdate
				+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS AM')");
		sb.append(" AND to_date('" + enddate
				+ " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS PM') and (CONTACT_NO!='NA') and (CONTACT_NO is not null) ");
		sb.append(
				" and source.RECORDID not in(select process.que_id from Leadprocess as process where process.leadtype like '%Online%' group by process.que_id)");
		sb.append(" and (source.inquiryType is null or source.inquiryType not like '%OFFLINE%')");
		if (dept.equalsIgnoreCase("CORPORATE") || user.getUsername().equalsIgnoreCase("admin")) {
			sb.append(" AND (source.createdBy IS NULL)");
		} else {
			sb.append(" AND (source.createdBy IS NOT NULL )");
		}
		if (listEnquiryType != null && !listEnquiryType.trim().isEmpty() && !listEnquiryType.equalsIgnoreCase("CORPORATE")) {
		    sb.append(" AND (source.inquiryType = 'CORPORATE') ");
		}
		sb.append(
				"AND (source.ip not in('202.71.142.42','157.33.198.174', '49.35.249.154','106.79.185.254','157.33.156.241','49.35.50.26') or source.ip IS NULL) order by source.RECORDID desc");
		
		Query query = session.createQuery(sb.toString());
		List<Source> l1 = query.list();
		session.close();
		return l1;
	}

	@Override
	public List<Source> getCorporateProcessingQuickLead(String startdate, String enddate, String listEnquiryType,
			String dept) {
		Session session = sessionFactory.openSession();
		logger.info(startdate + " " + enddate);
		StringBuffer sb = new StringBuffer(150);

		sb.append(" select source from Source as source");
		sb.append(" where source.enabled=1 and  source.REQUESTDATETIME between to_date('" + startdate
				+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS AM')");
		sb.append(" AND to_date('" + enddate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS PM')");
		sb.append(
				" and source.RECORDID in(select process.que_id from Leadprocess as process where process.leadtype like '%Online%' group by process.que_id)");
		sb.append(" and source.inquiryType not like '%OFFLINE%'");
		if (dept.equalsIgnoreCase("CORPORATE")) {
			sb.append(" AND (source.createdBy IS NOT NULL )");
		} else {
			sb.append(" AND (source.createdBy IS NULL)");
		}
		if (listEnquiryType != null && !listEnquiryType.trim().isEmpty() && !listEnquiryType.equalsIgnoreCase("CORPORATE")) {
		    sb.append(" AND (source.inquiryType = 'CORPORATE') ");
		}
		sb.append(" order by source.RECORDID desc");
		
		
		Query query = session.createQuery(sb.toString());
		List quickprocessresult = query.list();
		session.close();
		return quickprocessresult;
	}

	@Override
	public void deleteContact(AllFeedback contact, Leadprocess contact1)
	{
	    Session session = sessionFactory.openSession();
	    Transaction tx = session.beginTransaction();
	    session.delete(contact1); 
	    session.flush();
	    tx.commit();
	    session.close();
	    logger.info("data deleted");
	}

	@Override
	public void saveContact(Source source) 
	{
		 Session session = sessionFactory.openSession();
		 Transaction tx = session.beginTransaction();
		 session.save(source);
		 session.flush();
		 tx.commit();
		 session.close();
		 logger.info("data inserted");
	}

	
	@Override
	public String getMarketingInquiry_type(String id) {
		StringBuffer sb = new StringBuffer(150);
		sb.append("SELECT subscriber_contact_details.inquiry_type ").append("FROM  subscriber_contact_details ")
				.append("JOIN  ihp_processing ON (subscriber_contact_details.record_id = ihp_processing.que_id) ")
				.append("JOIN  Lead_allsource ON (ihp_processing.record_id = Lead_allsource.record_id) ")
				.append("WHERE Lead_allsource.record_id = " + id)
				.append(" AND subscriber_contact_details.inquiry_type='MARKETING'");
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

	@Override
	public List<Source> getB2BGeneticsQuickleads(String startdate, String enddate, String listEnquiryType,
			String dept) {
		
		Session session = sessionFactory.openSession();
		logger.info(startdate + " " + enddate);
		StringBuffer sb = new StringBuffer(150);
		
		sb.append(" select source from Source as source");
		sb.append(" where source.enabled=1 and  source.REQUESTDATETIME between to_date('" + startdate
				+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS AM')");
		sb.append(" AND to_date('" + enddate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS PM')");
		
		
		return null;
	}

	
	@Override
	public List<Source> getB2BProcessingQuickLead(String startdate, String enddate, String listEnquiryType,
	        String dept) {
	    Session session = sessionFactory.openSession();
	    logger.info(startdate + " " + enddate);
	    StringBuffer sb = new StringBuffer(150);

	    sb.append(" select source from Source as source");
	    sb.append(" where source.enabled=1 and  source.REQUESTDATETIME between to_date('" + startdate
	            + " 12:00:00 AM','dd-mm-yyyy HH:MI:SS AM')");
	    sb.append(" AND to_date('" + enddate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS PM')");
	    sb.append(
	            " and source.RECORDID in(select process.que_id from Leadprocess as process where process.leadtype like '%Online%' group by process.que_id)");
	    sb.append(" and source.inquiryType not like '%OFFLINE%'");
	    if (dept.equalsIgnoreCase("NORMAL")) {
	        sb.append(" AND (source.createdBy IS NOT NULL )");
	    } else {
	        sb.append(" AND (source.createdBy IS NULL)");
	    }
	    if (listEnquiryType != null && !listEnquiryType.trim().isEmpty() && !listEnquiryType.equalsIgnoreCase("CORPORATE")) {
	        sb.append(" AND (source.inquiryType = 'NORMAL') ");
	        sb.append(" AND (source.source = 'Quick Assistance_B2B_Genetics') ");
	        sb.append(" AND (source.source_through = 'Quick Assistance_SEO_DNA_B2B') ");
	    }
	    sb.append(" order by source.RECORDID desc");

	    System.out.println(sb.toString());

	    Query query = session.createQuery(sb.toString());
	    List<Source> quickprocessresult = query.list();
	    session.close();
	    return quickprocessresult;
	}


	@Override
	public List<Source> getB2BQuickleads(String startdate, String enddate, String listEnquiryType, String dept) {
		Session session = sessionFactory.openSession();
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		logger.info(startdate + " " + enddate);
		StringBuffer sb = new StringBuffer(150);

		sb.append(" select source from Source as source");
		sb.append(" where source.enabled=1 and source.REQUESTDATETIME between to_date('" + startdate
				+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS AM')");
		sb.append(" AND to_date('" + enddate
				+ " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS PM') and (CONTACT_NO!='NA') and (CONTACT_NO is not null) ");
		sb.append(
				" and source.RECORDID not in(select process.que_id from Leadprocess as process where process.leadtype like '%Online%' group by process.que_id)");
		sb.append(" and (source.inquiryType is null or source.inquiryType not like '%OFFLINE%')");
		if (dept.equalsIgnoreCase("NORMAL") || user.getUsername().equalsIgnoreCase("admin")) {
			sb.append(" AND (source.createdBy IS NULL)");
		} 
		 if (listEnquiryType != null && !listEnquiryType.trim().isEmpty() && !listEnquiryType.equalsIgnoreCase("NORMAL")) {
		        sb.append(" AND (source.inquiryType = 'NORMAL') ");
		        sb.append(" AND (source.source = 'Quick Assistance_B2B_Genetics') ");
		    }
		sb.append(
				"AND (source.ip not in('202.71.142.42','157.33.198.174', '49.35.249.154','106.79.185.254','157.33.156.241','49.35.50.26') or source.ip IS NULL) order by source.RECORDID desc");
		
		Query query = session.createQuery(sb.toString());
		List<Source> l1 = query.list();
		session.close();
		return l1;
	}

	@Override
	public Integer getHctFollowupCount(String recordId, String admissionCount) {
	    Session session = null;
	    Integer followUpCount = 0;
	    
	    try {
	        session = sessionFactory.openSession();
	        Transaction tx = session.beginTransaction();
	        
	        Query countQuery = session.createSQLQuery(
	            "SELECT COUNT(no_of_followups) AS followup_count " +
	            "FROM HctFollowUp " +
	            "WHERE RECORD_ID = :recordId AND Admission_count = :admissionCount"
	        );
	        countQuery.setParameter("recordId", recordId);
	        countQuery.setParameter("admissionCount", admissionCount);
	 
	        followUpCount = ((Number) countQuery.uniqueResult()).intValue();
	        
	        tx.commit();
	    } catch (Exception e) {
	        // Handle exception
	        e.printStackTrace();
	    } finally {
	        if (session != null) {
	            session.close();
	        }
	    }
	    System.out.println("final_count=" + followUpCount);
	    return followUpCount;
	}

	@Override
	public List<Source> getMVTQuickleads(String startdate, String enddate, String listEnquiryType, String dept) {
		Session session = sessionFactory.openSession();
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		logger.info(startdate + " " + enddate);
		StringBuffer sb = new StringBuffer(150);

		sb.append(" select source from Source as source");
		sb.append(" where source.enabled=1 and source.REQUESTDATETIME between to_date('" + startdate
				+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS AM')");
		sb.append(" AND to_date('" + enddate
				+ " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS PM') and (CONTACT_NO!='NA') and (CONTACT_NO is not null) ");
		sb.append(
				" and source.RECORDID not in(select process.que_id from Leadprocess as process where process.leadtype like '%Online%' group by process.que_id)");
		sb.append(" and (source.inquiryType is null or source.inquiryType not like '%OFFLINE%')");
		if (dept.equalsIgnoreCase("NORMAL") || user.getUsername().equalsIgnoreCase("admin")) {
			sb.append(" AND (source.createdBy IS NULL)");
		} 
		 if (listEnquiryType != null && !listEnquiryType.trim().isEmpty() && !listEnquiryType.equalsIgnoreCase("NORMAL")) {
		        sb.append(" AND (source.inquiryType = 'MVT') ");
		        sb.append(" AND (source.source = 'Quick Assistance_MVT') ");
		    }
		sb.append(
				"AND (source.ip not in('202.71.142.42','157.33.198.174', '49.35.249.154','106.79.185.254','157.33.156.241','49.35.50.26') or source.ip IS NULL) order by source.RECORDID desc");
		
		Query query = session.createQuery(sb.toString());
		List<Source> l1 = query.list();
		session.close();
		return l1;
	}
	
	@Override
	public boolean saveREForm(String clientname, String contact, String alternate, String query, String status, String memberId) {
	    Session session = sessionFactory.openSession();
	    Transaction transaction = null;
	    boolean isSaved = false;

	    try {
	      
	        CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	        String username = user.getUsername();
	        
	        String source = "Quick Assistance";
	        String sourceThrough = "Quick Assistance_Centre-Through";
	       
	        transaction = session.beginTransaction();
	        
	        String hql = "INSERT INTO SUBSCRIBER_CONTACT_DETAILS (RECORD_ID, MEMBER_ID, FULL_NAME, CONTACT_NO, SENT_CONTACT_REQ, QUERY, SUBSTATUS, CREATED_BY, SOURCE, SOURCE_THROUGH, REQUESTDATETIME) "
	                + "VALUES (INDUS.LP_SUBSCRIBER_seq.nextval, :memberId, :clientname, :contact, :alternate, :query, :status, :username, :source, :sourceThrough, SYSDATE)";
	        
	       
	        Query sqlQuery = session.createSQLQuery(hql);
	        sqlQuery.setParameter("memberId", memberId);
	        sqlQuery.setParameter("clientname", clientname);
	        sqlQuery.setParameter("contact", contact);
	        sqlQuery.setParameter("alternate", alternate);
	        sqlQuery.setParameter("query", query);
	        sqlQuery.setParameter("status", status);
	        sqlQuery.setParameter("username", username);
	        sqlQuery.setParameter("source", source);
	        sqlQuery.setParameter("sourceThrough", sourceThrough);
	        
	        
	        int result = sqlQuery.executeUpdate();
	        transaction.commit();
	        
	        isSaved = (result > 0);
	    } catch (Exception e) {
	        if (transaction != null) {
	            transaction.rollback();
	        }
	        e.printStackTrace(); 
	    } finally {
	        session.close();
	    }
	    return isSaved;
	}

	@Override
	public List<Source> getFoodHandlerProcessingQuickLead(String startdate, String enddate, String listEnquiryType,
			String dept) {
		Session session = sessionFactory.openSession();
	    logger.info(startdate + " " + enddate);
	    StringBuffer sb = new StringBuffer(150);

	    sb.append(" select source from Source as source");
	    sb.append(" where source.enabled=1 and  source.REQUESTDATETIME between to_date('" + startdate
	            + " 12:00:00 AM','dd-mm-yyyy HH:MI:SS AM')");
	    sb.append(" AND to_date('" + enddate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS PM')");
	    sb.append(
	            " and source.RECORDID in(select process.que_id from Leadprocess as process where process.leadtype like '%Online%' group by process.que_id)");
	    sb.append(" and source.inquiryType not like '%OFFLINE%'");
	    if (dept.equalsIgnoreCase("NORMAL")) {
	        sb.append(" AND (source.createdBy IS NOT NULL )");
	    } else {
	        sb.append(" AND (source.createdBy IS NULL)");
	    }
	    if (listEnquiryType != null && !listEnquiryType.trim().isEmpty() && !listEnquiryType.equalsIgnoreCase("CORPORATE")) {
	        sb.append(" AND (source.inquiryType = 'NORMAL') ");
	        sb.append(" AND (source.source = 'Quick_Assistance') ");
	        sb.append(" AND (source.sourceThrough = 'Quick_Assistance_Corp_FSSAI') ");
	    }
	    sb.append(" order by source.RECORDID desc");

	    System.out.println(sb.toString());

	    Query query = session.createQuery(sb.toString());
	    List<Source> quickprocessresult = query.list();
	    session.close();
	    return quickprocessresult;
	}

	@Override
	public List<Source> getFoodHandlerQuickleads(String startdate, String enddate, String listEnquiryType,
			String dept) {
		Session session = sessionFactory.openSession();
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		logger.info(startdate + " " + enddate);
		StringBuffer sb = new StringBuffer(150);

		sb.append(" select source from Source as source");
		sb.append(" where source.enabled=1 and source.REQUESTDATETIME between to_date('" + startdate
				+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS AM')");
		sb.append(" AND to_date('" + enddate
				+ " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS PM') and (CONTACT_NO!='NA') and (CONTACT_NO is not null) ");
		sb.append(
				" and source.RECORDID not in(select process.que_id from Leadprocess as process where process.leadtype like '%Online%' group by process.que_id)");
		sb.append(" and (source.inquiryType is null or source.inquiryType not like '%OFFLINE%')");
		if (dept.equalsIgnoreCase("NORMAL") || user.getUsername().equalsIgnoreCase("admin")) {
			sb.append(" AND (source.createdBy IS NULL)");
		} 
		 if (listEnquiryType != null && !listEnquiryType.trim().isEmpty() && !listEnquiryType.equalsIgnoreCase("CORPORATE")) {
		        sb.append(" AND (source.inquiryType = 'NORMAL') ");
		        sb.append(" AND (source.source = 'Quick_Assistance') ");
		        sb.append(" AND (source.sourceThrough = 'Quick_Assistance_Corp_FSSAI') ");
		    }
		sb.append(
				"AND (source.ip not in('202.71.142.42','157.33.198.174', '49.35.249.154','106.79.185.254','157.33.156.241','49.35.50.26') or source.ip IS NULL) order by source.RECORDID desc");
		
		Query query = session.createQuery(sb.toString());
		List<Source> l1 = query.list();
		session.close();
		return l1;
	}

	@Override
	public List<Source> getHCTProcessingQuickLead(String startdate, String enddate, String listEnquiryType,
			String dept) {
		Session session = sessionFactory.openSession();
	    logger.info(startdate + " " + enddate);
	    StringBuffer sb = new StringBuffer(150);

	    sb.append(" select source from Source as source");
	    sb.append(" where source.enabled=1 and  source.REQUESTDATETIME between to_date('" + startdate
	            + " 12:00:00 AM','dd-mm-yyyy HH:MI:SS AM')");
	    sb.append(" AND to_date('" + enddate + " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS PM')");
	    sb.append(
	            " and source.RECORDID in(select process.que_id from Leadprocess as process where process.leadtype like '%Online%' group by process.que_id)");
	    sb.append(" and source.inquiryType not like '%OFFLINE%'");
	    if (dept.equalsIgnoreCase("NORMAL")) {
	        sb.append(" AND (source.createdBy IS NOT NULL )");
	    } else {
	        sb.append(" AND (source.createdBy IS NULL)");
	    }
	    if (listEnquiryType != null && !listEnquiryType.trim().isEmpty() && !listEnquiryType.equalsIgnoreCase("CORPORATE")) {
	        sb.append(" AND (source.inquiryType = 'NORMAL') ");
	        sb.append(" AND (source.source = '') ");
	        sb.append(" AND (source.sourceThrough = 'Assistance_Google_Ads_HCT'||'Quick Assistance_LinkedIn_HCT'||'Quick Assistance_SEO_HCT') ");
	    }
	    sb.append(" order by source.RECORDID desc");

	    System.out.println(sb.toString());

	    Query query = session.createQuery(sb.toString());
	    List<Source> quickprocessresult = query.list();
	    session.close();
	    return quickprocessresult;
	}

	@Override
	public List<Source> getHCTQuickleads(String startdate, String enddate, String listEnquiryType, String dept) {
		Session session = sessionFactory.openSession();
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		logger.info(startdate + " " + enddate);
		StringBuffer sb = new StringBuffer(150);

		sb.append(" select source from Source as source");
		sb.append(" where source.enabled=1 and source.REQUESTDATETIME between to_date('" + startdate
				+ " 12:00:00 AM','dd-mm-yyyy HH:MI:SS AM')");
		sb.append(" AND to_date('" + enddate
				+ " 11:59:59 PM', 'dd-mm-yyyy HH:MI:SS PM') and (CONTACT_NO!='NA') and (CONTACT_NO is not null) ");
		sb.append(
				" and source.RECORDID not in(select process.que_id from Leadprocess as process where process.leadtype like '%Online%' group by process.que_id)");
		sb.append(" and (source.inquiryType is null or source.inquiryType not like '%OFFLINE%')");
		if (dept.equalsIgnoreCase("NORMAL") || user.getUsername().equalsIgnoreCase("admin")) {
			sb.append(" AND (source.createdBy IS NULL)");
		} 
		if (listEnquiryType != null && !listEnquiryType.trim().isEmpty() && !listEnquiryType.equalsIgnoreCase("CORPORATE")) {
		    sb.append(" AND (source.inquiryType = 'NORMAL') ");
		    sb.append(" AND (source.sourceThrough IN ('Quick Assistance_Google_Ads_HCT', 'Quick Assistance_LinkedIn_HCT', 'Quick Assistance_SEO_HCT')) ");
		}

		sb.append(
				"AND (source.ip not in('202.71.142.42','157.33.198.174', '49.35.249.154','106.79.185.254','157.33.156.241','49.35.50.26') or source.ip IS NULL) order by source.RECORDID desc");
		
		Query query = session.createQuery(sb.toString());
		List<Source> l1 = query.list();
		session.close();
		return l1;
	}

	

}