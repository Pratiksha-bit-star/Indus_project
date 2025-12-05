package com.indus.source.dao;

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
import org.hibernate.exception.ConstraintViolationException;
import org.hibernate.transform.Transformers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import com.indus.phc.process.PHCActivityMaster;
import com.indus.phc.process.PhcFollowupsMaster;
import com.indus.phc.process.PhcGroupLocations;
import com.indus.security.CRMUser;
import com.indus.source.form.BilldeskEMI;
import com.indus.source.form.CorporateProducts;
import com.indus.source.form.EmployeeSuperProjectAndProjectTab;
import com.indus.source.form.EmployeeUserMappingTab;
import com.indus.source.form.FollowupTypeMaster;
import com.indus.source.form.GeneCounselingDiseaseFollowupPojo;
import com.indus.source.form.GeneCounselingDiseaseStaticDataPojo;
import com.indus.source.form.GeneCounselingFamilyFollowupPojo;
import com.indus.source.form.GeneCounselingFamilyStaticDataPojo;
import com.indus.source.form.GeneCounselingReportPojo;
import com.indus.source.form.GeneCounselingSummaryReportDataPojo;
import com.indus.source.form.GeneCounselingSummaryReportFollowupPojo;
import com.indus.source.form.GeneCounselingSummaryStaticDataPojo;
import com.indus.source.form.GeneFollowupMasterObject;
import com.indus.source.form.GeneHealthCurationcDataPojo;
import com.indus.source.form.GeneNutriPanelStaticDataPojo;
import com.indus.source.form.GeneReportDataPojo;
import com.indus.source.form.GeneSummaryReportPhysicianSendStatus;
import com.indus.source.form.GeneHealthPanelStaticDataPojo;
import com.indus.source.form.GeneNutriCurationcDataPojo;
import com.indus.source.form.GeneSummaryReportSendStatus;
import com.indus.source.form.HIMS_ALLHIR;
import com.indus.source.form.IhpCity;
import com.indus.source.form.IhpFollowup;
import com.indus.source.form.IhpHolidays;
import com.indus.source.form.IhpInvalidReason;
import com.indus.source.form.IhpMtCostProcedure;
import com.indus.source.form.IhpS;
import com.indus.source.form.LeadPriorityPojo;
import com.indus.source.form.MetaTag;
import com.indus.source.form.NewsForMarcom;
import com.indus.source.form.ProductEventPromo;
import com.indus.source.form.PromocodeDetails;
import com.indus.source.form.PromocodeEvents;
import com.indus.source.form.Relation;
import com.indus.source.form.SourcTh;
import com.indus.source.form.StatusEnquiry;
import com.indus.source.form.SubStatus;
import com.indus.source.form.TEMPLATE_MAILER;
import com.indus.user.model.ProductMaster;
import com.indus.user.model.URLGroupHome;
import com.indus.source.form.GeneSummaryReportPojo;
import com.indus.source.form.IhpAutomationMobileNo;

@Repository
public class MasterDAOImpl implements MasterDAO {

	@Autowired
	private SessionFactory sessionFactory;
	static final Logger logger = Logger.getLogger("MasterDAOImpl.class");

	Session session;

	@Override
	public boolean addMaster(Object object) {
		Session session = sessionFactory.openSession();
		session.save(object);
		try {
			session.flush();
		} catch (ConstraintViolationException e) {

			return false;
		} finally {
			session.close();
		}

		logger.info("Master inserted");
		return true;
	}

	@Override
	public boolean updateMaster(Object object) {
		Session session = sessionFactory.openSession();
		session.update(object);

		try {
			session.flush();
		} catch (ConstraintViolationException e) {

			return false;
		} finally {
			session.close();
		}

		logger.info("Master updated");
		return true;
	}
	
	public boolean deleteMaster(Object object) {
		Session session = sessionFactory.openSession();
		session.delete(object);

		try {
			session.flush();
		} catch (ConstraintViolationException e) {

			return false;
		} finally {
			session.close();
		}

		logger.info("Master deleted");
		return true;
	}


	@Override
	public int getHighestRecord(String Table) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();

		String hql = "select max(recordid) from " + Table + " ";
		Query query = session.createQuery(hql);
		List list = query.list();

		int count = 0;
		if (list != null && list.size() > 0) {
			if (list.get(0) != null) {
				count = (Integer) list.get(0);
			}
		}
		tx.commit();
		session.close();

		return count;
	}

	public List<String> getURLList() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		String hql = "select distinct urlString from UrlGroup";
		Query query = session.createQuery(hql);
		List<String> urlList = query.list();
		tx.commit();
		session.close();
		return urlList;
	}

	public List<String> getUserGroupList() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		String hql = "select distinct userGroupName from UserGroup";
		Query query = session.createQuery(hql);
		List<String> userGroupList = query.list();
		tx.commit();
		session.close();
		return userGroupList;
	}

	public List<String> getURLGroupList() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		String hql = "select distinct urlGroup from UrlGroup";
		Query query = session.createQuery(hql);
		List<String> urlGroupList = query.list();
		tx.commit();
		session.close();
		return urlGroupList;
	}

	public List<URLGroupHome> getHomeUrlMaps() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria cr = session.createCriteria(URLGroupHome.class);
		List<URLGroupHome> urlGroupHomeList = cr.list();
		tx.commit();
		session.close();
		return urlGroupHomeList;
	}

	@Override
	public List<IhpCity> listCityObjects(String department) {
		Session session = sessionFactory.openSession();
		Criteria cityCriteria = session.createCriteria(IhpCity.class);
		if (department != null && !department.isEmpty()) {
			cityCriteria.add(Restrictions.eq("department", department));
		}
		List<IhpCity> cityList = cityCriteria.list();
		session.close();
		return cityList;
	}

	@Override
	public List<String> getCountry() {
		Session session = sessionFactory.openSession();
		String hql = "SELECT DISTINCT country FROM IhpCity where country is NOT null order by country asc";
		Query query = session.createQuery(hql);
		List<String> cList = query.list();
		session.close();
		return cList;
	}
	
	@Override
	public List<String> getState() {
		Session session = sessionFactory.openSession();
		String hql = "SELECT DISTINCT state FROM IhpCity where state is NOT null order by state asc";
		Query query = session.createQuery(hql);
		List<String> urlList = query.list();
		session.close();
		return urlList;
	}
	
	@Override
	public List<IhpHolidays> listHolidayObjects(String department) {
		Session session = sessionFactory.openSession();
		Criteria holidayCriteria = session.createCriteria(IhpHolidays.class);
		if (department != null && !department.isEmpty()) {
			holidayCriteria.add(Restrictions.eq("department", department));
		}
		List<IhpHolidays> holidayList = holidayCriteria.list();
		session.close();
		return holidayList;
	}

	@Override
	public List<PromocodeEvents> listPromocodeEvents() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria promoCriteria = session.createCriteria(PromocodeEvents.class);
		@SuppressWarnings("unchecked")
		List<PromocodeEvents> listPromocodeEvents = promoCriteria.list();
		tx.commit();
		session.close();
		return listPromocodeEvents;
	}

	@Override
	public List<ProductMaster> listProducts() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria promoCriteria = session.createCriteria(ProductMaster.class);
		@SuppressWarnings("unchecked")
		List<ProductMaster> listProducts = promoCriteria.list();
		tx.commit();
		session.close();
		return listProducts;
	}

	@Override
	public List<com.indus.source.form.ProductMasters> getProductMaster() {
		Session session = sessionFactory.getCurrentSession();
		Criteria promoCriteria = session
				.createCriteria(com.indus.source.form.ProductMasters.class);
		promoCriteria.add(Restrictions.eq("visibility_flag",true));
		@SuppressWarnings("unchecked")
		List<com.indus.source.form.ProductMasters> productMaster = promoCriteria
				.list();
		promoCriteria.addOrder(Order.asc("product_name"));
		return productMaster;
	}

	@Override
	public List<PromocodeDetails> listPromocodeDetails() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		logger.info("PromocodeDetails Class : " + PromocodeDetails.class);
		Criteria promoCriteria = session.createCriteria(PromocodeDetails.class);
		@SuppressWarnings("unchecked")
		List<PromocodeDetails> listPromocodeDetails = promoCriteria.list();
		tx.commit();
		session.close();
		return listPromocodeDetails;
	}

	@Override
	public List<ProductEventPromo> listProductEventPromo() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		logger.info("ProductEventPromo Class : " + ProductEventPromo.class);
		Criteria promoCriteria = session
				.createCriteria(ProductEventPromo.class);
		@SuppressWarnings("unchecked")
		List<ProductEventPromo> listProductEventPromo = promoCriteria.list();
		tx.commit();
		session.close();
		return listProductEventPromo;
	}

	@Override
	public List<IhpInvalidReason> listReasonObjects(String department) {
		Session session = sessionFactory.openSession();
		logger.info("Reason Class " + IhpInvalidReason.class);
		Criteria reasonCriteria = session
				.createCriteria(IhpInvalidReason.class);
		if (department != null && !department.isEmpty()) {
			reasonCriteria.add(Restrictions.eq("department", department));
		}
		List<IhpInvalidReason> reasonlist = reasonCriteria.list();
		session.close();
		return reasonlist;
	}

	@Override
	public List<SubStatus> listSubStatusObjects(String department) {
		Session session = sessionFactory.openSession();
		logger.info("Sub Status class : " + SubStatus.class);
		Criteria subStatusCriteria = session.createCriteria(SubStatus.class);
		if (department != null && !department.isEmpty()) {
			subStatusCriteria.add(Restrictions.eq("department", department));
		}
		@SuppressWarnings("unchecked")
		List<SubStatus> subStatusList = subStatusCriteria.list();
		session.close();
		return subStatusList;
	}

	@Override
	public List<TEMPLATE_MAILER> listAutoMailerObjects() {
		Session session = sessionFactory.openSession();
		logger.info("Auto Mailer class : " + TEMPLATE_MAILER.class);
		Criteria AutoMailerCriteria = session.createCriteria(TEMPLATE_MAILER.class);
		@SuppressWarnings("unchecked")
		List<TEMPLATE_MAILER> autoMailerList = AutoMailerCriteria.list();
		session.close();
		return autoMailerList;
	}
	@Override
	public List<MetaTag> getMetaTag() {
		Session session = sessionFactory.openSession();
		logger.info("MetaTag class : " + MetaTag.class);
		Criteria MetaTagCriteria = session.createCriteria(MetaTag.class);
		@SuppressWarnings("unchecked")
		List<MetaTag> MetaTagList = MetaTagCriteria.list();
	    return MetaTagList;
	}
	@Override
	public List<IhpS> listSourceObjects(String department) {
		Session session = sessionFactory.openSession();
		logger.info("Source Class : " + IhpS.class);
		Criteria sourceCriteria = session.createCriteria(IhpS.class);
		if (department != null && !department.isEmpty()) {
			sourceCriteria.add(Restrictions.eq("department", department));
		}
		@SuppressWarnings("unchecked")
		List<IhpS> sourceList = sourceCriteria.list();
		session.close();
		return sourceList;
	}

	@Override
	public List<SourcTh> listSourceThroughObjects(String department) {
		Session session = sessionFactory.openSession();
		logger.info("Class : " + SourcTh.class);
		Criteria cr = session.createCriteria(SourcTh.class);
		if (department != null && !department.isEmpty()) {
			cr.add(Restrictions.eq("department", department));
		}
		@SuppressWarnings("unchecked")
		List<SourcTh> sourceThList = cr.list();
		session.close();
		return sourceThList;
	}

	public List<IhpFollowup> listFollowupobjects() {
		Session session = sessionFactory.openSession();
		logger.info("followup Class " + IhpFollowup.class);
		Criteria followCriteria = session.createCriteria(IhpFollowup.class);
		followCriteria.addOrder(Order.desc("creationDate"));
		@SuppressWarnings("unchecked")
		List<IhpFollowup> followlist = followCriteria.list();
		session.close();
		return followlist;
	}

	@Override
	public List<PhcFollowupsMaster> listPhcFollowupsMaster() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		logger.info("PhcFollowupMaster Class : " + PhcFollowupsMaster.class);
		Criteria promoCriteria = session
				.createCriteria(PhcFollowupsMaster.class);
		@SuppressWarnings("unchecked")
		List<PhcFollowupsMaster> listPhcFollowupsMaster = promoCriteria.list();
		tx.commit();
		session.close();
		return listPhcFollowupsMaster;
	}

	@Override
	public List<PhcGroupLocations> getPhcGroupLocationMaster() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		logger.info("PhcFollowupMaster Class : " + PhcFollowupsMaster.class);
		Criteria promoCriteria = session
				.createCriteria(PhcGroupLocations.class);
		@SuppressWarnings("unchecked")
		List<PhcGroupLocations> listPhcGroupLocations = promoCriteria.list();
		tx.commit();
		session.close();
		return listPhcGroupLocations;
	}

	@Override
	public List<PHCActivityMaster> getPhcActivityMaster() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		logger.info("PHCActivityMaster Class : " + PHCActivityMaster.class);
		Criteria activityCriteria = session
				.createCriteria(PHCActivityMaster.class);
		@SuppressWarnings("unchecked")
		List<PHCActivityMaster> listPhcActivityMaster = activityCriteria.list();
		tx.commit();
		session.close();
		return listPhcActivityMaster;
	}

	@Override
	public List<String> getPageType() {
		Session session = sessionFactory.openSession();
		String hql = "SELECT DISTINCT page_type FROM MetaTag where page_type is NOT null order by page_type asc";
		Query query = session.createQuery(hql);
		List<String> urlList = query.list();
		session.close();
		return urlList;
	}
	@Override
	public List<BilldeskEMI> getBilldeskEmi() {
		Session session = sessionFactory.openSession();
		logger.info("BilldeskEMI class : " + BilldeskEMI.class);
		Criteria BilldeskEmiCriteria = session.createCriteria(BilldeskEMI.class);
		BilldeskEmiCriteria.add(Restrictions.eq("STATUS","A"));
		@SuppressWarnings("unchecked")
		List<BilldeskEMI> billdeskEmiList =BilldeskEmiCriteria.list();
	    return billdeskEmiList;
	}
	
	@Override
	public List getGroupMailIds(String groupId) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query Sql = session.createSQLQuery("SELECT  EMAIL_ID from IHP_OFFER_MAILER WHERE GROUP_ID = "+groupId+" AND ENABLED =1");
		List emailIds =  Sql.list();
		tx.commit();
		session.close();
	    return emailIds;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<Integer> getGroupIdsFromDB() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query Sql = session.createSQLQuery("SELECT DISTINCT GROUP_ID from IHP_OFFER_MAILER WHERE ENABLED =1 AND GROUP_ID IS NOT NULL ORDER BY GROUP_ID");
		List<Integer> groupIds =  Sql.list();
		tx.commit();
		session.close();
	    return groupIds;
	}
	@Override
	public List<NewsForMarcom> listNewsForMarcomObjects() {
		Session session = sessionFactory.openSession();
		logger.info("NewsForMarcom  class : " + NewsForMarcom.class);
		Criteria NewsForMarcomCriteria = session.createCriteria(NewsForMarcom.class);
		@SuppressWarnings("unchecked")
		List<NewsForMarcom> NewsForMarcomList = NewsForMarcomCriteria.list();
		session.close();
		return NewsForMarcomList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<String> getPHCUserNamesList() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		String query = "SELECT DISTINCT EMP_USERNAME from IHP_EMPLOYEEPROFILE where DEPARTMENT = 'PHC'";
		List<String> usernames = this.sessionFactory.getCurrentSession().createSQLQuery(query).list();	
		tx.commit();
		session.close();
		if(usernames.size()>0)
			return usernames;
		return null;
	}
	
	@Override
	public List<FollowupTypeMaster> listFollowupTypeMaster() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		logger.info("PhcFollowupMaster Class : " + FollowupTypeMaster.class);
		Criteria promoCriteria = session
				.createCriteria(FollowupTypeMaster.class);
		@SuppressWarnings("unchecked")
		List<FollowupTypeMaster> listFollowupTypeMaster = promoCriteria.list();
		tx.commit();
		session.close();
		return listFollowupTypeMaster;
	}

	@Override
	public List<StatusEnquiry> listOfStatusEnquiry() {
		Session session = sessionFactory.openSession();
		logger.info("StatusEnquiry  class : " + StatusEnquiry.class);
		Criteria StatusEnquiryCriteria = session.createCriteria(StatusEnquiry.class);
		@SuppressWarnings("unchecked")
		List<StatusEnquiry> statusEnquiry = StatusEnquiryCriteria.list();
		session.close();
		return statusEnquiry;
  	}
 @Override
	public List<CorporateProducts> listCorporateProducts() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria promoCriteria = session.createCriteria(CorporateProducts.class);
		@SuppressWarnings("unchecked")
		List<CorporateProducts> listProducts = promoCriteria.list();
		tx.commit();
		session.close();
		return listProducts;
	}
 
 @Override
 public List<String> getCityListForAutocomplete(String city) {
 	Session session = sessionFactory.openSession();
 	Transaction tx = session.beginTransaction();
 	String query = "select Distinct CITY from Ihp_City where CITY LIKE '"+city+"%' order by City";
 	@SuppressWarnings("unchecked")
 	List<String> cityList = this.sessionFactory.getCurrentSession().createSQLQuery(query).list();	
 	tx.commit();
 	session.close();
 	if(cityList.size()>0)
 		return cityList;
 	return null;
 }

@Override
public List<IhpMtCostProcedure> listCostProceduresObjects() {
	Session session = sessionFactory.openSession();
	Transaction tx = session.beginTransaction();
	logger.info("PhcFollowupMaster Class : " + IhpMtCostProcedure.class);
	Criteria promoCriteria = session
			.createCriteria(IhpMtCostProcedure.class);
	@SuppressWarnings("unchecked")
	List<IhpMtCostProcedure> listprocedure = promoCriteria.list();
	tx.commit();
	session.close();
	return listprocedure;
}

@Override
public List<LeadPriorityPojo> getListOfKeywords() {
	Session session = sessionFactory.openSession();
	Transaction tx = session.beginTransaction();
	Criteria LeadPriCriteria = session.createCriteria(LeadPriorityPojo.class);
	@SuppressWarnings("unchecked")
	List<LeadPriorityPojo> listLeadPriorityData = LeadPriCriteria.list();
	tx.commit();
	session.close();
	return listLeadPriorityData;
}

@SuppressWarnings("unchecked")
@Override
public List<LeadPriorityPojo> getListOfActiveKeywords() {
	List<LeadPriorityPojo> listLeadPriorityData = null;
	Session session = sessionFactory.openSession();
	StringBuffer query = new StringBuffer(250);
	query.append("select KEYWORD_PRIORITY as keywordpriority,KEYWORD_DETAILS as keyworddetails from  IHP_LEAD_PRIORITY where KEYWORD_STATUS='Active'");
	Query sql = session.createSQLQuery(query.toString())
			.addScalar("keywordpriority", Hibernate.INTEGER)
			.addScalar("keyworddetails", Hibernate.STRING)
			.setResultTransformer(Transformers.aliasToBean(LeadPriorityPojo.class));
	listLeadPriorityData = (List<LeadPriorityPojo>) sql.list();
    session.close();
	return listLeadPriorityData;
   }
	@Override
	public List<GeneHealthCurationcDataPojo> getGeneHealthCurationcData() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria LeadPriCriteria = session.createCriteria(GeneHealthCurationcDataPojo.class);
		@SuppressWarnings("unchecked")
		List<GeneHealthCurationcDataPojo> curationDataList = LeadPriCriteria.list();
		tx.commit();
		session.close();
		return curationDataList;
	}

	@Override
	public List<GeneNutriCurationcDataPojo> getGeneNutriCurationcData() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria LeadPriCriteria = session.createCriteria(GeneNutriCurationcDataPojo.class);
		@SuppressWarnings("unchecked")
		List<GeneNutriCurationcDataPojo> nutriCurationDataList = LeadPriCriteria.list();
		tx.commit();
		session.close();
		return nutriCurationDataList;
	}
	@Override
	public String checkSummaryReportExistence(String beneficary_id) {
		Session session = sessionFactory.openSession();
		Query query = session
				.createSQLQuery("select count(BENEFICARY_ID) from IHP_GENE_COUNS_SUMMARY_DATA where BENEFICARY_ID='"
						+ beneficary_id + "'");
		List<Integer> totalCount = query.list();
		session.close();
		if (Integer.parseInt("" + totalCount.get(0)) == 1) {
			return "True";
		} else {
			return "False";
		}

	}


	@Override
	public List<Relation> listRelationObjects(String department) {
		Session session = sessionFactory.openSession();
		logger.info("Class : " + Relation.class);
		Criteria cr = session.createCriteria(Relation.class);
		if (department != null && !department.isEmpty()) {
			cr.add(Restrictions.eq("department", department));
		}
		@SuppressWarnings("unchecked")
		List<Relation> relationList = cr.list();
		// logger.info("SourcTh List : " + sourceThList);
		session.close();
		return relationList;
	}
		@Override
	public List<IhpAutomationMobileNo> getAutomationMobileNo() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria contactPriCriteria = session.createCriteria(IhpAutomationMobileNo.class);
		@SuppressWarnings("unchecked")
		List<IhpAutomationMobileNo> listContactPriorityData = contactPriCriteria.list();
		tx.commit();
		session.close();
		return listContactPriorityData;
	}
	
		@Override
		public List<EmployeeUserMappingTab> getUserMappingTab() {
			Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			Criteria LeadPriCriteria = session.createCriteria(EmployeeUserMappingTab.class);
			@SuppressWarnings("unchecked")
			List<EmployeeUserMappingTab> userMappingTab = LeadPriCriteria.list();
			tx.commit();
			session.close();
			return userMappingTab;
		}

		@Override
		public List<EmployeeSuperProjectAndProjectTab> getSuperProjectAndProjectTab() {
			Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			Criteria LeadPriCriteria = session.createCriteria(EmployeeSuperProjectAndProjectTab.class);
			@SuppressWarnings("unchecked")
			List<EmployeeSuperProjectAndProjectTab> superProjectAndProjectTab = LeadPriCriteria.list();
			tx.commit();
			session.close();
			return superProjectAndProjectTab;
		}

}