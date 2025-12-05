package com.indus.source.service;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.apache.commons.lang3.text.WordUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.log4j.Logger;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.indus.constant.UtilityClass;
import com.indus.phc.process.PHCActivityMaster;
import com.indus.phc.process.PhcFollowupsMaster;
import com.indus.phc.process.PhcGroupLocations;
import com.indus.security.CRMUser;
import com.indus.security.Cache;
import com.indus.source.dao.MasterDAO;
import com.indus.source.form.BilldeskEMI;
import com.indus.source.form.CorporateProducts;
import com.indus.source.form.EmployeeDSRMaster;
import com.indus.source.form.EmployeeSprintFreeze;
import com.indus.source.form.EmployeeSprintMaster;
import com.indus.source.form.EmployeeSprintSchedular;
import com.indus.source.form.EmployeeSuperProjectAndProjectTab;
import com.indus.source.form.EmployeeUserMappingTab;
import com.indus.source.form.FollowupTypeMaster;
import com.indus.source.form.GeneCounselingDiseaseStaticDataPojo;
import com.indus.source.form.GeneCounselingFamilyStaticDataPojo;
import com.indus.source.form.GeneCounselingReportPojo;
import com.indus.source.form.GeneCounselingSummaryFollowupDataPojo;
import com.indus.source.form.GeneCounselingSummaryReportDataPojo;
import com.indus.source.form.GeneCounselingSummaryStaticDataPojo;
import com.indus.source.form.GeneHealthCurationcDataPojo;
import com.indus.source.form.GeneHealthFollowupDataPojo;
import com.indus.source.form.GeneHealthPanelStaticDataPojo;
import com.indus.source.form.GeneHindiRefStaticDataPojo;
import com.indus.source.form.GeneNutriCurationcDataPojo;
import com.indus.source.form.GeneNutriFolloupMasterDataPojo;
import com.indus.source.form.GeneNutriPanelStaticDataPojo;
import com.indus.source.form.GeneReportDataPojo;
import com.indus.source.form.GeneSummaryAutoMasterDataPojo;
import com.indus.source.form.GeneHealthPanelStaticDataPojo;
import com.indus.source.form.IhpCity;
import com.indus.source.form.IhpFollowup;
import com.indus.source.form.IhpHolidays;
import com.indus.source.form.IhpInvalidReason;
import com.indus.source.form.IhpMtCostProcedure;
import com.indus.source.form.IhpS;
import com.indus.source.form.IndusOfferPage;
import com.indus.source.form.JoiningType;
import com.indus.source.form.LeadPriorityPojo;
import com.indus.source.form.MaCheckupCenter;
import com.indus.source.form.MetaTag;
import com.indus.source.form.MswipeProduct;
import com.indus.source.form.MswipeRunner;
import com.indus.source.form.NewsForMarcom;
import com.indus.source.form.ProductEventPromo;
import com.indus.source.form.ProductMasters;
import com.indus.source.form.PromocodeDetails;
import com.indus.source.form.PromocodeEvents;
import com.indus.source.form.Relation;
import com.indus.source.form.SourcTh;
import com.indus.source.form.StatusEnquiry;
import com.indus.source.form.SubStatus;
import com.indus.source.form.TEMPLATE_MAILER;
import com.indus.source.form.VideoConsole;
import com.indus.source.form.maEvent;
import com.indus.user.model.Department;
import com.indus.user.model.ProductMaster;
import com.indus.user.model.URLGroupHome;
import com.indus.user.model.UrlGroup;
import com.indus.user.model.User;
import com.indus.user.model.UserGrpUrlsMapping;
import com.indus.user.model.UserProcessGroup;
import com.indus.source.form.GeneHealthFollowupDataPojo;
import com.indus.source.form.GeneNutriFolloupMasterDataPojo;
import com.indus.source.form.GeneSummaryReportPojo;
import com.indus.source.form.GeneFoodSourcesStaticDataPojo;
import com.indus.source.form.GeneGlossaryStaticDataPojo;
import com.indus.source.form.IhpAutomationMobileNo;
@Service
public class MasterServiceImpl implements MasterService {
	@Autowired
	private SessionFactory sessionFactory;
	static final Logger logger = Logger.getLogger(MasterServiceImpl.class);
	@Autowired
	private MasterDAO masterDAO;
	
	@Autowired
	private Cache cache;

	@Transactional
	public boolean addMaster(Map<String, String> params) {
		params.put("recordID", "");
		Object object = prepareObjectFromParams(params);
		boolean isAdded = masterDAO.addMaster(object);
		if( isAdded )
		{
         updateCache( params.get("tableName") ) ;
		}
		return isAdded;
	}

	@Transactional
	public boolean updateMaster(Map<String, String> params) {
		Object object = prepareObjectFromParams(params);
		boolean isUpdated = masterDAO.updateMaster(object);
		if( isUpdated )
		{
			updateCache( params.get("tableName") );
		}
		return isUpdated;
	}
	
	@Transactional
	public boolean deleteMaster(Map<String, String> params) {
		Object object = prepareObjectFromParams(params);
		String ESTIMATED_HRS = params.get("estimatedHrs");
		boolean isDeleted=false;
		if(Integer.parseInt(ESTIMATED_HRS)<1) {
		isDeleted = masterDAO.deleteMaster(object);
		if( isDeleted )
		{
			updateCache(params.get("tableName") );
		} 
		
		}
		return isDeleted;
	}
	
	public List<NewsForMarcom> getBrowseFiles(String recordID) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria newsCriteria = session.createCriteria(NewsForMarcom.class);
		newsCriteria.add(Restrictions.eq("recordID", Integer.parseInt(recordID)));
		
		ProjectionList p1 = Projections.projectionList();
        p1.add(Projections.property("PDF_URL"));
        p1.add(Projections.property("PAGE_IMAGE"));	
        p1.add(Projections.property("SLIDER_IMAGE"));	
        p1.add(Projections.property("SLIDER_THUMB"));	
        newsCriteria.setProjection(p1);		
	
		@SuppressWarnings("unchecked")
		List<NewsForMarcom> listData = newsCriteria.list();
		tx.commit();
		session.close();
		return listData;
	}

	private Object prepareObjectFromParams(Map<String, String> params) {
		String tableName = params.get("tableName");
		logger.info(" tableName : " + tableName);
		Object object = null;
		if (tableName != null) {
			if (tableName.equals("SourceThrough")) {
				object = generateSourceThroughObject(params);
			} else if (tableName.equals("Source")) {
				object = generateSourceObject(params);
			} else if (tableName.equals("SubStatus")) {
				object = generateSubStatusObject(params);
			} else if (tableName.equals("Reason")) {
				object = generateReasonObject(params);
			} else if (tableName.equals("JoiningType")) {
				object = generateJoiningTypeObject(params);
			} else if (tableName.equals("User")) {
				object = generateUserObject(params);
			} 
			else if(tableName.equals("UrlGroups"))
			{
				object =generateUrlGroupTypeObject(params);
			}
			
			else if(tableName.equals("UserUrlGroupMaps"))
			{
				object =generateUserUrlGroupTypeObject(params);	
			}
			else if(tableName.equals("UserProcessGroups"))
			{
				object =generateUserProcessGroupsTypeObject(params);
			}
			else if(tableName.equals("URLGroupHome"))
			{
				object =generateURLGroupHomeObject(params);
			}
			else if(tableName.equals("City"))
			{
				object = generateCityObject(params);
			}
			
			else if(tableName.equals("Holidays"))
			{
				object = generateHolidayObject(params);
			}
			else if(tableName.equals("Department"))
			{
				object = generateDepartmentObject(params);
			}
			else if(tableName.equals("PromocodeEvents"))
			{
				object = generatePromoEventsObject(params);
			}
			else if(tableName.equals("PromocodeDetails"))
			{
				object = generatePromoDetailsObject(params);
			}
			else if(tableName.equals("ProductEventPromo"))
			{
				object = generateProductEventPromo(params);
			}
			else if(tableName.equals("IHP_MSWIPE_FOLLOWUPMASTER"))
			{
				object = generateFollowupobject(params);
			}
			else if(tableName.equals("mswipeRunner")) 
			{ 				
				object = generateMswipeRunner(params);				
			}
	         else if(tableName.equals("mswipeProducts")) 
	         {           
	            object = generateMswipeProduct(params);          
	         }
	         else if(tableName.equals("PhcFollowupsMaster")) 
	         {           
	         object = generatePhcFollowupsMaster(params);          
	         }
	         else if(tableName.equals("FollowupTypeMaster")) 
	         {           
	         object = generateFollowupTypeMaster(params);          
	         }
			 else if(tableName.equals("ProductMaster")) { 
				object = generateProductMaster(params);
			 }
			 else if(tableName.equals("CheckupCenter")) {
				object = generateCheckupCenter(params);
			 }
			 else if(tableName.equals("eventMaster")) {
					object = generateEvent(params);
			}
			 else if(tableName.equals("videoConsoleMaster")) {
					object = generatevideoConsoleMaster(params);
			}
			 else if(tableName.equals("indusOfferMaster")) {
					object = generateindusOfferMasterr(params);
			} 
			 else if(tableName.equals("PhcActivityMaster")) {
					object = generatePhcActivityMaster(params);
			}
			else if(tableName.equals("PhcGroupLocationMaster")) {
				object = generatePhcGroupLocation(params);
			}
			else if(tableName.equals("TEMPLATE_MAILER")) {
				object = generateAutoMailerObject(params);
			}
			else if(tableName.equals("MetaTagMaster")) {
				object = generateMetaTag(params);
			}
			else if(tableName.equals("BILLDESK_EMI_BANK")) {
				object = generateBilldeskEmi(params);
			}
			else if(tableName.equals("IHP_NEWS_FOR_MARCOM")) {
				object = generateNewsForMarcom(params);
			}
			else if(tableName.equals("IHP_STATUSENQUIRY")) {
				object = generateIHP_STATUSENQUIRY(params);
			}
			else if(tableName.equals("corporateproducts")) {
		       object = generateCorporateproductObject(params);	
			}
			else if(tableName.equals("IHP_MT_COST_MASTER1")) {
			       object = generateCostObject(params);	
				}
			else if(tableName.equals("IHP_LEAD_PRIORITY")) {
			       object = generateLeadPriorityObject(params);	
				}
	
	       else if(tableName.equals("IHP_GEN_HEALTH_CURATION")) {
		       object = generateGeneHealthCurationMaster(params);	
          }
	       else if(tableName.equals("IHP_GEN_NUTRI_CURATION")) {
		       object = generateGeneNutriCurationMaster(params);	
          }
	       else if(tableName.equals("IHP_EMP_DSR_MST")) {
				object = generateEmployeeDSRMaster(params);
		}
	    else if(tableName.equals("IHP_EMP_SPRINT_MST")) {
				object = generateEmpSprintMaster(params);
		}
	    else if(tableName.equals("IHP_EMP_SPRINT_SCHEDULAR")) {
			object = generateEmpSprintSchedular(params);
	    }
		else if(tableName.equals("IHP_GENE_COUNS_SUMMARY_MASTER")) {
		       object = generateCounselingSummaryMaster(params);	
	       }
				else if(tableName.equals("IHP_GENE_COUNS_MASTER_FOLLOWUP")) {
	       object = generateCounselingSummaryMasterFolloupMaster(params);	
	       }
			
	    else if(tableName.equals("IHP_EMP_DSR_USER_MAP")) {
			object = generateUserMappingTab(params);
	}
       else if(tableName.equals("IHP_EMP_DSR_PROJECT_MST")) {
			object = generateSuperProjectAndProjectTab(params);
	}else if(tableName.equals("IHP_EMP_SPRINT_ACESS")) {
			object = generateSchedularFreeze(params);
	    }else if(tableName.equals("IHP_GENE_COUNS_AUTO_SUM_MASTER")) {
			object = generateSumAutoObject(params);
	    }else if(tableName.equals("IHP_LEAD_PRIORITY")) {
			       object = generateLeadPriorityObject(params);	
				}
			else if (tableName.equals("IHP_GENE_HEALTH_PANEL_MASTER")) {
				object = generateGeneHealthPanelDataObject(params);
			} else if (tableName.equals("IHP_GENE_NUTRI_PANEL_MASTER")) {
				object = generateGeneNutriPanelDataObject(params);
			} else if (tableName.equals("IHP_GENE_HEALTH_FOLLOWUP")) {
				object = generateHealthFolloupMaster(params);
			} else if (tableName.equals("IHP_GENE_NUTRI_FOLLOWUP")) {
				object = generateNutriFolloupMaster(params);
			} else if (tableName.equals("IHP_RELATION_MASTER")) {
				object = generateIhpRelationMaster(params);
			} else if (tableName.equals("IHP_TEST_LEAD_CONTACTNO")) {
				object = generate_Ihp_Automation_Mobile_No_Object(params);
			} else if (tableName.equals("IHP_GENE_FOOD_SOURCES")) {
				object = generateFoodSourcesMaster(params);
			} else if (tableName.equals("IHP_GENE_GLOSSARY")) {
				object = generateGlossaryFolloupMaster(params);
			} else if (tableName.equals("IHP_GENE_FOOD_SOURCES")) {
			object = generateHindiRefFolloupMaster(params);
		
		}

		}
		return object;
	}

		private Object generateEmpSprintSchedular(Map<String, String> params) {
			EmployeeSprintSchedular employeeSprintSchedular = new EmployeeSprintSchedular();
			String RecordId = params.get("recordID");
			if (RecordId != null && !RecordId.trim().isEmpty()) {
				employeeSprintSchedular.setRECORD_ID(Integer.parseInt(RecordId));
			}
			String DEPARTMENT = params.get("department");
			if (DEPARTMENT != null && !DEPARTMENT.trim().isEmpty()){
				employeeSprintSchedular.setDEPARTMENT(DEPARTMENT);
			}
			String STARTDATE = params.get("startdate");
		DateFormat df = new SimpleDateFormat("MMM dd,yyyy");
		Date d1;
		try {
			d1 = df.parse(STARTDATE);
			employeeSprintSchedular.setSTARTDATES(d1);
		} catch (ParseException e) {
			e.printStackTrace();
		}

		String ENDDATE = params.get("enddate");
		DateFormat edf = new SimpleDateFormat("MMM dd,yyyy");
		Date edate;
		try {
			edate = edf.parse(ENDDATE);
			employeeSprintSchedular.setENDDATES(edate);
		} catch (ParseException e) {
			e.printStackTrace();
		}
	
			return employeeSprintSchedular;
	}
		private Object generateSchedularFreeze(Map<String, String> params) {
			EmployeeSprintFreeze employeeSprintFreeze = new EmployeeSprintFreeze();
			String RecordId = params.get("recordID");
			if (RecordId != null && !RecordId.trim().isEmpty()) {
				employeeSprintFreeze.setRECORD_ID(Integer.parseInt(RecordId));
			}
			String FREEZE = params.get("freeze");
			if (FREEZE != null && !FREEZE.trim().isEmpty()){
				employeeSprintFreeze.setFREEZECOUNT(FREEZE);
			}
			
			return employeeSprintFreeze;
	}
		private Object generateEmpSprintMaster(Map<String, String> params) {
			EmployeeSprintMaster employeeSprintMaster = new EmployeeSprintMaster();
			String RecordId = params.get("recordID");
			if (RecordId != null && !RecordId.trim().isEmpty()) {
				employeeSprintMaster.setRECORD_ID(Integer.parseInt(RecordId));
			}
			String DEPARTMENT = params.get("department");
			if (DEPARTMENT != null && !DEPARTMENT.trim().isEmpty()){
				employeeSprintMaster.setDEPARTMENT(DEPARTMENT);
			}
			String SUB_DEPARTMENT = params.get("subDepartment");
			if(SUB_DEPARTMENT.equals("Testing"))
			{
				employeeSprintMaster.setFLAG(1);
			}
			else{
				employeeSprintMaster.setFLAG(0);
			}
			if (SUB_DEPARTMENT != null && !SUB_DEPARTMENT.trim().isEmpty()){
				employeeSprintMaster.setSUB_DEPARTMENT(SUB_DEPARTMENT);
			}
			String PROJECT = params.get("project");
			if (PROJECT != null && !PROJECT.trim().isEmpty()){
				employeeSprintMaster.setPROJECT(PROJECT);
			}
			String TASK = params.get("task");
			if (TASK != null && !TASK.trim().isEmpty()){
				employeeSprintMaster.setTASK(TASK);
			}
			String PRIORITY = params.get("priority");
			if (PRIORITY != null && !PRIORITY.trim().isEmpty()){
				employeeSprintMaster.setPRIORITY(PRIORITY);
			}
			String STATUS = params.get("status");
			if (STATUS != null && !STATUS.trim().isEmpty()){
				employeeSprintMaster.setSTATUS(STATUS);
			}
			else if (STATUS == null){
				employeeSprintMaster.setSTATUS("Pending");
			}
			String STATUS_PERCENTAGE = params.get("statusPercent");
			if (STATUS_PERCENTAGE != null && !STATUS_PERCENTAGE.trim().isEmpty()){
				employeeSprintMaster.setSTATUS_PERCENTAGE(STATUS_PERCENTAGE);
			}
			else if (STATUS_PERCENTAGE == null){
				employeeSprintMaster.setSTATUS_PERCENTAGE("0");
			}
			
		String STARTDATE = params.get("startdate");
		DateFormat df = new SimpleDateFormat("MMM dd,yyyy");
		Date d1;
		try {
			d1 = df.parse(STARTDATE);
			employeeSprintMaster.setSTARTDATES(d1);
		} catch (ParseException e) {
			e.printStackTrace();
		}

		String ENDDATE = params.get("enddate");
		DateFormat edf = new SimpleDateFormat("MMM dd,yyyy");
		Date edate;
		try {
			edate = edf.parse(ENDDATE);
			employeeSprintMaster.setENDDATES(edate);
		} catch (ParseException e) {
			e.printStackTrace();
		}

		String DELIVARYDATE = params.get("deliveryDate");
		DateFormat ddf = new SimpleDateFormat("MMM dd,yyyy");
		Date ddate;
		try {
			ddate = ddf.parse(DELIVARYDATE);
			employeeSprintMaster.setDELIVARYDATES(ddate);
		} catch (ParseException e) {
			e.printStackTrace();
		}
			String ESTIMATED_HRS = params.get("estimatedHrs");
			if (ESTIMATED_HRS != null && !ESTIMATED_HRS.trim().isEmpty()){
				employeeSprintMaster.setESTIMATED_HRS(ESTIMATED_HRS);
			}
			String SPENT_HRS = params.get("spentHrs");
			if (SPENT_HRS != null && !SPENT_HRS.trim().isEmpty()){
				employeeSprintMaster.setSPENT_HRS(SPENT_HRS);
			}
			if (SPENT_HRS == null){
				employeeSprintMaster.setSPENT_HRS("0");
			}
			String ASSIGNTO = params.get("assignTo");
			if (ASSIGNTO != null && !ASSIGNTO.trim().isEmpty()){
				employeeSprintMaster.setASSIGNTO(ASSIGNTO);
			}
			String REMARK = params.get("remark");
			if (REMARK != null && !REMARK.trim().isEmpty()){
				employeeSprintMaster.setREMARK(REMARK);
			}
			String DEPENDENCIES = params.get("dependencies");
			if (DEPENDENCIES != null && !DEPENDENCIES.trim().isEmpty()){
				employeeSprintMaster.setDEPENDENCIES(DEPENDENCIES);
			}
			String SUPERPROJECT = params.get("superproject");
			if (SUPERPROJECT != null && !SUPERPROJECT.trim().isEmpty()){
				employeeSprintMaster.setSUPERPROJECT(SUPERPROJECT);
			}
			return employeeSprintMaster;
	}

		private Object generateEmployeeDSRMaster(Map<String, String> params) {
			EmployeeDSRMaster employeeDSRMaster = new EmployeeDSRMaster();
			CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userName = user.getUsername();
			String RecordId = params.get("recordID");
			if (RecordId != null && !RecordId.trim().isEmpty()) {
				employeeDSRMaster.setRECORD_ID(Integer.parseInt(RecordId));
			}
			String FLAG = params.get("checkedValue");
			if (FLAG != null && !FLAG.trim().isEmpty()) {
				employeeDSRMaster.setFLAG(Integer.parseInt(FLAG));
			}
			String DEPARTMENT = params.get("department");
			if (DEPARTMENT != null && !DEPARTMENT.trim().isEmpty()){
				employeeDSRMaster.setDEPARTMENT(DEPARTMENT);
			}
			String SUB_DEPARTMENT = params.get("subDepartment");
			if (SUB_DEPARTMENT != null && !SUB_DEPARTMENT.trim().isEmpty()){
				employeeDSRMaster.setSUB_DEPARTMENT(SUB_DEPARTMENT);
			}
			String PROJECT = params.get("project");
			if (PROJECT != null && !PROJECT.trim().isEmpty()){
				employeeDSRMaster.setPROJECT(PROJECT);
			}
			String TYPE = params.get("type");
			if (TYPE != null && !TYPE.trim().isEmpty()){
				employeeDSRMaster.setTYPE(TYPE);
			}
			String TASK = params.get("task");
			if (TASK != null && !TASK.trim().isEmpty()){
				employeeDSRMaster.setTASK(TASK);
			}
			String SUB_TASK = params.get("subTask");
			if (SUB_TASK != null && !SUB_TASK.trim().isEmpty()){
				employeeDSRMaster.setSUB_TASK(SUB_TASK);
			}
			String PRIORITY = params.get("priority");
			if (PRIORITY != null && !PRIORITY.trim().isEmpty()){
				employeeDSRMaster.setPRIORITY(PRIORITY);
			}
			String STATUS = params.get("status");
			if (STATUS != null && !STATUS.trim().isEmpty()){
				employeeDSRMaster.setSTATUS(STATUS);
			}
			String STATUS_PERCENTAGE = params.get("statusPercent");
			if (STATUS_PERCENTAGE != null && !STATUS_PERCENTAGE.trim().isEmpty()){
				employeeDSRMaster.setSTATUS_PERCENTAGE(STATUS_PERCENTAGE);
			}
		String STARTDATE = params.get("startdate");
		DateFormat df = new SimpleDateFormat("MMM dd,yyyy");
		Date d1;
		try {
			d1 = df.parse(STARTDATE);
			employeeDSRMaster.setSTARTDATES(d1);
		} catch (ParseException e) {
			e.printStackTrace();
		}

		String ENDDATE = params.get("enddate");
		DateFormat edf = new SimpleDateFormat("MMM dd,yyyy");
		Date edate;
		try {
			edate = edf.parse(ENDDATE);
			employeeDSRMaster.setENDDATES(edate);
		} catch (ParseException e) {
			e.printStackTrace();
		}

		String DELIVARYDATE = params.get("deliveryDate");
		DateFormat ddf = new SimpleDateFormat("MMM dd,yyyy");
		Date ddate;
		try {
			ddate = ddf.parse(DELIVARYDATE);
			employeeDSRMaster.setDELIVARYDATES(ddate);
		} catch (ParseException e) {
			e.printStackTrace();
		}
			String ESTIMATED_HRS = params.get("estimatedHrs");
			if (ESTIMATED_HRS != null && !ESTIMATED_HRS.trim().isEmpty()){
				employeeDSRMaster.setESTIMATED_HRS(ESTIMATED_HRS);
			}
			String SPENT_HRS = params.get("spentHrs");
			if (SPENT_HRS != null && !SPENT_HRS.trim().isEmpty()){
				employeeDSRMaster.setSPENT_HRS(SPENT_HRS);
			}
			if (userName != null && !userName.trim().isEmpty()){
				employeeDSRMaster.setUSERNAME(userName);
			}
			String SUPERPROJECT = params.get("superproject");
			if (SUPERPROJECT != null && !SUPERPROJECT.trim().isEmpty()){
				employeeDSRMaster.setSUPERPROJECT(SUPERPROJECT);
			}
			return employeeDSRMaster;
	}

		private Object generateindusOfferMasterr(Map<String, String> params) {
			IndusOfferPage indusOfferPage = new IndusOfferPage();
			String offer_Id = params.get("recordID");
			if (offer_Id != null && !offer_Id.trim().isEmpty()) {
				indusOfferPage.setOffer_Id(Integer.parseInt(offer_Id));
				}
			String datepicker = params.get("datepicker");
			if (datepicker != null && !datepicker.isEmpty()){
				SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
			        Date date ;	
				try {
					date = formatter.parse(datepicker);
					indusOfferPage.setFirst_Start_Date(date);
				    } catch (ParseException ex) {
				       ex.printStackTrace();
				    }
			}
			else{
				indusOfferPage.setFirst_Start_Date(null);
			}
			String datepicker0 = params.get("datepicker0");
			if (datepicker0 != null && !datepicker0.isEmpty()) {
				SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
			        Date date ;	
				try {
					date = formatter.parse(datepicker0);
					indusOfferPage.setFirst_End_Date(date);
				    } catch (ParseException ex) {
				       ex.printStackTrace();
				    }
			}
			else{
				indusOfferPage.setFirst_End_Date(null);
			}
			String Small_Description = params.get("Small_Description");
			if (Small_Description != null && !Small_Description.trim().isEmpty()) {
				indusOfferPage.setSmall_Description(Small_Description);
			} 
			return indusOfferPage;
	}
		private Object generatevideoConsoleMaster(Map<String, String> params) {
			VideoConsole videoConsole = new VideoConsole();
			String Video_Id = params.get("recordID");
			if (Video_Id != null && !Video_Id.trim().isEmpty()) {
				videoConsole.setVideo_Id(Integer.parseInt(Video_Id));
			}
			String Video_Url = params.get("Video_Url");
			if (Video_Url != null && !Video_Url.trim().isEmpty()){
				videoConsole.setVideo_Url(Video_Url);
			} 
			String Video_Date = params.get("Video_Date");
			if (Video_Date != null && !Video_Date.isEmpty()){
				SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
			        Date date ;	
				try {
					date = formatter.parse(Video_Date);
				        videoConsole.setVideo_Date(date);
				    } catch (ParseException ex) {
				       ex.printStackTrace();
				    }
			}
			else{
				videoConsole.setVideo_Date(null);
			}
			String Video_Speaker = params.get("Video_Speaker");
			if (Video_Speaker != null && !Video_Speaker.trim().isEmpty()){
				videoConsole.setVideo_Speaker(Video_Speaker);
			}
			String video_Title = params.get("video_Title");
			if (video_Title != null && !video_Title.trim().isEmpty()){
				videoConsole.setVideo_Title(video_Title);
			}
			String Enabled = params.get("Enabled");
			if (Enabled != null && !Enabled.isEmpty()){
				videoConsole.setEnabled(Integer.parseInt(Enabled));
			}
			String Curr_Level = params.get("Curr_Level");
			if (Curr_Level != null && !Curr_Level.trim().isEmpty()){
				videoConsole.setCurr_Level(Curr_Level);
			}
			return videoConsole;
	}

		private Object generateCorporateproductObject(Map<String, String> params) {
		logger.info("Record id : " + params.get("recordID"));
		CorporateProducts corporateProducts = new CorporateProducts();
	    logger.info("Enable : " + params.get("enable"));
		if (params.get("recordID") != null && !params.get("recordID").isEmpty()) {
			corporateProducts.setRecordID(Integer.parseInt(params.get("recordID")));
		} 
		if (params.get("corpo_product_name") != null && !params.get("corpo_product_name").isEmpty()) {
			corporateProducts.setCorpo_product_name(params.get("corpo_product_name"));
		}
		if (params.get("status") != null && !params.get("status").isEmpty()) {
			corporateProducts.setStatus(params.get("status"));
		}
		if (params.get("enabled") != null && !params.get("enabled").isEmpty()) {
			corporateProducts.setEnabled("1".equals(params.get("enabled")));
		}
		 corporateProducts.setCreationDate(new Date());
		 corporateProducts.setModifiedDate(new Date());
         logger.info(" list of corporateProducts  : " + corporateProducts);
	     return corporateProducts;
     	}
	
	private Object generateIHP_STATUSENQUIRY(Map<String, String> params) {
		logger.info("Record id : " + params.get("recordID"));

		StatusEnquiry statusEnquiry = new StatusEnquiry();
		String recordId = params.get("recordID");
		if (recordId != null && !recordId.isEmpty()) {
			statusEnquiry.setRecordid(Integer.parseInt(recordId));
		} 
		String status = params.get("status");
		if (status != null && !status.isEmpty()) {
			statusEnquiry.setStatus(status);
		}
		String department = params.get("department");
		if (department != null && !department.isEmpty()) {
			statusEnquiry.setDepartment(department);
		}
		String percentage = params.get("percentage");
		if (percentage != null && !percentage.isEmpty()) {
			statusEnquiry.setPercentage(percentage);
		}
		String code = params.get("code");
		if (code != null && !code.isEmpty()) {
			statusEnquiry.setCode(code);
		}
		if (params.get("enabled") != null && !params.get("enabled").isEmpty()) {
			statusEnquiry.setEnable("1".equals(params.get("enabled")));
		}
		return statusEnquiry;
	}

	private Object generateMetaTag(Map<String, String> params) {

		logger.info("Record id : " + params.get("recordID"));

		MetaTag metaTag = new MetaTag();
		if (params.get("recordID") != null && !params.get("recordID").isEmpty()) {
			metaTag.setRecordID(Integer.parseInt(params.get("recordID")));
		} 
		if (params.get("page_url") != null && !params.get("page_url").isEmpty()) {
			metaTag.setPage_url(params.get("page_url"));
		}
		if (params.get("canonical_url") != null && !params.get("canonical_url").isEmpty()) {
			metaTag.setCanonical_url(params.get("canonical_url"));
		}
		if (params.get("twitter_card") != null && !params.get("twitter_card").isEmpty()) {
			metaTag.setTwitter_card(params.get("twitter_card"));
		}
		if (params.get("twitter_data1") != null && !params.get("twitter_data1").isEmpty()) {
			
			metaTag.setTwitter_data1(Integer.parseInt(params.get("twitter_data1")));
		}
        if (params.get("twitter_label1") != null && !params.get("twitter_label1").isEmpty()) {
        	metaTag.setTwitter_label1(params.get("twitter_label1"));
		}
        if (params.get("facebook_image") != null && !params.get("facebook_image").isEmpty()) {
        	metaTag.setFacebook_image(params.get("facebook_image"));
		}
        if (params.get("og_type") != null && !params.get("og_type").isEmpty()) {
        	metaTag.setOg_type(params.get("og_type"));
		}
        String enabled = params.get("enable");
        	metaTag.setEnable("1".equals(enabled));
       if (params.get("og_type") != null && !params.get("og_type").isEmpty()) {
             	metaTag.setOg_type(params.get("og_type"));
     		}
       if (params.get("country") != null && !params.get("country").isEmpty()) {
        	metaTag.setCountry(params.get("country"));
		}
       if (params.get("page_type") != null && !params.get("page_type").isEmpty()) {
    	   if("OTHER".equalsIgnoreCase(params.get("page_type"))){
    		 metaTag.setPage_type(params.get("page_types").toUpperCase()); 

    	   }else{
    		 metaTag.setPage_type(params.get("page_type").toUpperCase()); 
    	   }
        	
		}
       if (params.get("images") != null && !params.get("images").isEmpty()) {
       	metaTag.setImages(params.get("images"));
		}
       if (params.get("meta_title") != null && !params.get("meta_title").isEmpty()) {
          	metaTag.setMeta_title(params.get("meta_title"));
   		}
       if (params.get("meta_desc") != null && !params.get("meta_desc").isEmpty()) {
         	metaTag.setMeta_desc(params.get("meta_desc"));
  		}
       if (params.get("meta_keywords") != null && !params.get("meta_keywords").isEmpty()) {
        	metaTag.setMeta_keywords(params.get("meta_keywords"));
 		}
    
       metaTag.setCreation_date(new Date());
       metaTag.setModified_date(new Date());
	
	   CRMUser user = (CRMUser) SecurityContextHolder.getContext()
				.getAuthentication().getPrincipal();
	   metaTag.setCreated_by(user.getUsername());
	   metaTag.setUpdated_by(user.getUsername());
	   logger.info(" list of meta tag : " + metaTag);
		
		return metaTag;
	
	}
	
	private Object generateNewsForMarcom(Map<String, String> params) {
		logger.info("Record id : " + params.get("recordID"));
		logger.info("params List:" +params);
		NewsForMarcom newsForMarcom = new NewsForMarcom();
		String recordId = params.get("recordID");
		if (recordId != null && !recordId.isEmpty()) {
			newsForMarcom.setRecordID(Integer.parseInt(recordId));
		} 
		String headerName = params.get("HEADER_NAME");
		if (headerName != null && !headerName.isEmpty()) {
			newsForMarcom.setTITLE(headerName);
		}
		String shortDesc = params.get("SHORT_DESC");
		if (shortDesc != null && !shortDesc.isEmpty()) {
			newsForMarcom.setSMALL_DESCRIPTION(shortDesc);
		}
		String longDesc = params.get("LONG_DESC");
		if (longDesc != null && !longDesc.isEmpty()) {
			newsForMarcom.setDETAIL_DESCRIPTION(longDesc);
		}

		String PDF_URL = params.get("PDF_URL");
		String PAGE_IMAGE = params.get("PAGE_IMAGE");
		String SLIDER_THUMB = params.get("SLIDER_THUMB");
	    String SLIDER_IMAGE = params.get("SLIDER_IMAGE");
		if(!"update".equalsIgnoreCase(params.get("action"))) {
			if (PDF_URL != null && !PDF_URL.isEmpty()) {
				PDF_URL = PDF_URL.replace("C:\\fakepath\\", "");
				PDF_URL = PDF_URL.substring(0, PDF_URL.lastIndexOf("|")) + "";
				newsForMarcom.setPDF_URL(PDF_URL);
			} 
			if (PAGE_IMAGE != null && !PAGE_IMAGE.isEmpty()) {
				PAGE_IMAGE = PAGE_IMAGE.replace("C:\\fakepath\\", "");
				PAGE_IMAGE = PAGE_IMAGE.substring(0, PAGE_IMAGE.lastIndexOf("|")) + "";
				newsForMarcom.setPAGE_IMAGE(PAGE_IMAGE);
				logger.info("PAGE_IMAGE :" +PAGE_IMAGE);
		    }
			if (SLIDER_IMAGE != null && !SLIDER_IMAGE.isEmpty()) {
				SLIDER_IMAGE = SLIDER_IMAGE.replace("C:\\fakepath\\", "");
				logger.info("SLIDER_IMAGE :" +SLIDER_IMAGE);
				newsForMarcom.setSLIDER_IMAGE(SLIDER_IMAGE);
		    }
		    if (SLIDER_THUMB != null && !SLIDER_THUMB.isEmpty()) {
				SLIDER_THUMB = SLIDER_THUMB.replace("C:\\fakepath\\", "");
				logger.info("SLIDER_THUMB :" +SLIDER_THUMB);
				newsForMarcom.setSLIDER_THUMB(SLIDER_THUMB);
		    }
		} else {
			List<NewsForMarcom> resFiles = getBrowseFiles(params.get("recordID"));
			String aaData = UtilityClass.convertorJson(resFiles);
			aaData = aaData.replaceAll("\\[", "").replaceAll("\\]","").replace("\"", " ");;
			String[] arrValues = aaData.split(",");
			String Pre_Pdf_Files = arrValues[0].trim();
			String Pre_Page_Image = arrValues[1].trim();
        	String Pre_Slider_Image = arrValues[2].trim();
			String Pre_Thumb_Image = arrValues[3].trim();
			
            if(!"null".equalsIgnoreCase(Pre_Pdf_Files)&& Pre_Pdf_Files !=""){
            	if(!Pre_Pdf_Files.contains(PDF_URL)){
            		PDF_URL = Pre_Pdf_Files+"|"+PDF_URL; 
            		PDF_URL = PDF_URL.substring(0, PDF_URL.lastIndexOf("|")) + "";
    				newsForMarcom.setPDF_URL(PDF_URL);
            	} else {
            		newsForMarcom.setPDF_URL(Pre_Pdf_Files);
            	}
			} else {
				if(PDF_URL != ""){
					PDF_URL = PDF_URL.substring(0, PDF_URL.lastIndexOf("|")) + "";
					newsForMarcom.setPDF_URL(PDF_URL);
				}				 
			}
            if(!"null".equalsIgnoreCase(Pre_Page_Image) && Pre_Page_Image !=""){      
            	if(!Pre_Page_Image.contains(PAGE_IMAGE)){
            	PAGE_IMAGE = Pre_Page_Image+"|"+PAGE_IMAGE;
            	PAGE_IMAGE = PAGE_IMAGE.substring(0, PAGE_IMAGE.lastIndexOf("|")) + "";
				newsForMarcom.setPAGE_IMAGE(PAGE_IMAGE);
            	} else {
            		newsForMarcom.setPAGE_IMAGE(Pre_Page_Image);
            	}
			} else {
				if(PAGE_IMAGE != ""){
					PAGE_IMAGE = PAGE_IMAGE.substring(0, PAGE_IMAGE.lastIndexOf("|")) + "";
					newsForMarcom.setPAGE_IMAGE(PAGE_IMAGE);
				} 				
			}
            if(SLIDER_IMAGE != "" && SLIDER_IMAGE != null){
				SLIDER_IMAGE = SLIDER_IMAGE.replace("C:\\fakepath\\", "");
			    newsForMarcom.setSLIDER_IMAGE(SLIDER_IMAGE);
			} else if(!"null".equalsIgnoreCase(Pre_Slider_Image) && Pre_Slider_Image!=""){	
            	newsForMarcom.setSLIDER_IMAGE(Pre_Slider_Image);
			}
			if(SLIDER_THUMB != "" && SLIDER_THUMB != null){
		        SLIDER_THUMB = SLIDER_THUMB.replace("C:\\fakepath\\", "");
			    newsForMarcom.setSLIDER_THUMB(SLIDER_THUMB);
			} else if(!"null".equalsIgnoreCase(Pre_Thumb_Image) && Pre_Thumb_Image !=""){
            	newsForMarcom.setSLIDER_THUMB(Pre_Thumb_Image);
			}	
		}
				
		String category = params.get("CATEGORY");
		if (category != null && !category.isEmpty()) {
			newsForMarcom.setCATEGORY(category);
		}
		String categoryType = params.get("CATEGORY_TYPE");
		if (categoryType != null && !categoryType.isEmpty()) {
			newsForMarcom.setCATEGORY_TYPE(categoryType);
		}
		String domain = params.get("DOMAIN");
		if (domain != null && !domain.isEmpty()) {
			newsForMarcom.setDOMAIN(domain);
		}
		String title = params.get("TITLE");
		if (title != null && !title.isEmpty()) {
			newsForMarcom.setTITLE(title);
		}
		String publisher = params.get("PUBLISHER");
		if (publisher != null && !publisher.isEmpty()) {
			newsForMarcom.setPUBLISHER(publisher);
		}
		String small_desc = params.get("SMALL_DESCRIPTION");
		if (small_desc != null && !small_desc.isEmpty()) {
			newsForMarcom.setSMALL_DESCRIPTION(small_desc);
		}
		String detail_desc = params.get("DETAIL_DESCRIPTION");
		if (detail_desc != null && !detail_desc.isEmpty()) {
			newsForMarcom.setDETAIL_DESCRIPTION(detail_desc);
		}
		String gallaryName = params.get("GALLARY_NAME");
		if (gallaryName != null && !gallaryName.isEmpty()) {
			newsForMarcom.setGALLARY_NAME(gallaryName);
		}
		String testMonialBy = params.get("TEST_MONIAL_BY");
		if (testMonialBy != null && !testMonialBy.isEmpty()) {
			newsForMarcom.setTEST_MONIAL_BY(testMonialBy);
		}
		String testMonialFrom = params.get("TEST_MONIAL_FROM");
		if (testMonialFrom != null && !testMonialFrom.isEmpty()) {
			newsForMarcom.setTEST_MONIAL_FROM(testMonialFrom);
		}
		String vedio_Url = params.get("VEDIO_URL");
		if (vedio_Url != null && !vedio_Url.isEmpty()) {
			newsForMarcom.setVEDIO_URL(vedio_Url);
		}
		String publisher_table = params.get("PUBLISHER_TABLE");
		if (publisher_table != null && !publisher_table.isEmpty()) {
			newsForMarcom.setPUBLISHER_TABLE(publisher_table);
		}
		String url = params.get("URL");
		if (url != null && !url.isEmpty()) {
			newsForMarcom.setURL(url);
		}
		String page_id = params.get("PAGE_ID");
		if (page_id != null && !page_id.isEmpty()) {
			newsForMarcom.setPAGE_ID(Integer.parseInt(page_id));
		}
		String status = params.get("STATUS");
		if (status != null && !status.isEmpty()) {
			newsForMarcom.setSTATUS(status);
		}
		
		if (params.get("ENABLED") != null && !params.get("ENABLED").isEmpty()) {
			newsForMarcom.setENABLED("1".equals(params.get("ENABLED")));
		}
  
		String metaTitle = params.get("META_TITLE");
		if (metaTitle != null && !metaTitle.isEmpty()) {
			newsForMarcom.setMETA_TITLE(metaTitle);
		}
		String metaDesc = params.get("META_DESC");
		if (metaDesc != null && !metaDesc.isEmpty()) {
			newsForMarcom.setMETA_DESC(metaDesc);
		}
		String metaKeywords = params.get("META_KEYWORDS");
		if (metaKeywords != null && !metaKeywords.isEmpty()) {
			newsForMarcom.setMETA_KEYWORDS(metaKeywords);
		}
		String creation_date = params.get("CREATE_DATE");
		if (creation_date != null && !creation_date.isEmpty()) 
		{
			try {
				SimpleDateFormat dateformat = new SimpleDateFormat("dd-MM-yyyy");
				Date parseddate = dateformat.parse((String) params.get("CREATE_DATE"));
				java.sql.Date sqldate = new java.sql.Date(parseddate.getTime());
				newsForMarcom.setCREATE_DATE(sqldate);
				Calendar c = Calendar.getInstance();
		        c.setTime(sqldate);
				newsForMarcom.setDTAE(c.get(Calendar.DATE));
				newsForMarcom.setMONTH(c.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.ENGLISH ));
				newsForMarcom.setYEAR(c.get(Calendar.YEAR));
			} catch (ParseException e) {
				e.printStackTrace();
			}			
		}
		else
		{
			newsForMarcom.setCREATE_DATE(null);
		}
		
		String priority = params.get("PRIORITY");
		if (priority != null && !priority.isEmpty()) 
		{
			try {
				SimpleDateFormat dateformat = new SimpleDateFormat("dd-MM-yyyy");
				Date parseddate = dateformat.parse((String) params.get("PRIORITY"));
				java.sql.Date sqldate = new java.sql.Date(parseddate.getTime());
				newsForMarcom.setPRIORITY(sqldate);
				logger.info("Priority :"+sqldate);
			} catch (ParseException e) {
				e.printStackTrace();
			}			
		}
		else
		{
			newsForMarcom.setPRIORITY(null);
		}
		logger.info(" list of newsForMarcom  : " + newsForMarcom);
		return newsForMarcom;
	
	}
	
	private Object generateBilldeskEmi(Map<String, String> params) {
		logger.info("Record id : " + params.get("recordID"));

		BilldeskEMI billdeskEmi = new BilldeskEMI();
		String recordId = params.get("SR_NO");
		if (recordId != null && !recordId.isEmpty()) {
			billdeskEmi.setRecordID(Integer.parseInt(recordId));
		} 
		String bankName = params.get("EMI_BANKNAME");
		if (bankName != null && !bankName.isEmpty()) {
			billdeskEmi.setEMI_BANKNAME(bankName);
		}
		String months = params.get("EMI_MONTH");
		if (months != null && !months.isEmpty()) {
			billdeskEmi.setEMI_MONTH(Integer.parseInt(months));
		}
		String status = params.get("STATUS");
		if (status != null && !status.isEmpty()) {
			billdeskEmi.setSTATUS(status);
		}
		String interest = params.get("EMI_INT");
		if (interest != null && !interest.isEmpty()) {
			
			billdeskEmi.setEMI_INT(Float.parseFloat(interest));
		}
        if (params.get("EMI_INT_BK") != null && !params.get("EMI_INT_BK").isEmpty()) {
        	
        	billdeskEmi.setEMI_INT_BK(Float.parseFloat(params.get("EMI_INT_BK")));
		}		
        billdeskEmi.setCREATE_DATE(new Date());
        billdeskEmi.setMODIFIED_DATE(new Date());
        
		logger.info(" list of Billdesk EMI : " + billdeskEmi);
		return billdeskEmi;
	
	}

	private Object generatePhcActivityMaster(Map<String, String> params) {
		PHCActivityMaster PhcActivityMaster = new PHCActivityMaster();
		
		String activity_type_id = params.get("recordID");
		if (activity_type_id != null && !activity_type_id.trim().isEmpty()) 
		{
			PhcActivityMaster.setActivity_type_id(Integer.parseInt(activity_type_id));
		}
		String activitytypedesc = params.get("activitytypedesc");
		if (activitytypedesc != null && !activitytypedesc.trim().isEmpty()) 
		{
			PhcActivityMaster.setActivitytypedesc(activitytypedesc);
		} 
		
		String enabled = params.get("enabled");
		PhcActivityMaster.setEnabled("1".equals(enabled));
		Date today = new Date();
		CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		PhcActivityMaster.setCreated_by(user.getUsername());
		PhcActivityMaster.setUpdated_by(user.getUsername());
		PhcActivityMaster.setCreation_datetime(today);
		PhcActivityMaster.setModified_datetime(today);
		return PhcActivityMaster;
	}

	private Object generateEvent(Map<String, String> params) {
		maEvent maEvent = new maEvent();
		
		String event_id = params.get("recordID");
		if (event_id != null && !event_id.trim().isEmpty()) 
		{
			maEvent.setEvent_id(Integer.parseInt(event_id));
		}
		
		String event_type = params.get("event_type");
		if("0".equalsIgnoreCase(event_type)){
			maEvent.setEvent_type("Event");
		} else if("1".equalsIgnoreCase(event_type)) {
			maEvent.setEvent_type("Target");
		}
		 
		String event_name = params.get("event_name");
		if (event_name != null && !event_name.trim().isEmpty()) 
		{
			maEvent.setEvent_name(event_name);
		} 
		
		String image_url = params.get("image_url");
		if (image_url != null && !image_url.trim().isEmpty()) 
		{
			maEvent.setImage_url(image_url);
		} 
		String image_redirection_url = params.get("image_redirection_url");
		if (image_redirection_url != null && !image_redirection_url.trim().isEmpty()) 
		{
			maEvent.setImage_redirection_url(image_redirection_url);
		}
		String enabled = params.get("enabled");
		maEvent.setEnabled("1".equals(enabled));
		Date today = new Date();
		CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	    maEvent.setCreated_by(user.getUsername());
		maEvent.setCreated_date(today);
		maEvent.setModified_date(today);
		return maEvent;
		
	}
	
	private PhcGroupLocations generatePhcGroupLocation(Map<String, String> params) {
		PhcGroupLocations phcGroupLocations = new PhcGroupLocations();
		
		String recordID = params.get("recordID");
		if (recordID != null && !recordID.trim().isEmpty()) 
		{
			phcGroupLocations.setRecord_id(Integer.parseInt(recordID));
		}
		String group_loc_name = params.get("group_loc_name");
		String phcUserName = params.get("EMP_USERNAME");
		if (group_loc_name != null && !group_loc_name.trim().isEmpty()) 
		{
			phcGroupLocations.setGroup_location_name(group_loc_name);
			phcGroupLocations.setPhcUserName(phcUserName);
		}
		String enabled = params.get("enable");
		phcGroupLocations.setEnable("1".equals(enabled));
		Date today = new Date();
		CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		phcGroupLocations.setCreated_by(user.getUsername());
		phcGroupLocations.setUpdated_by(user.getUsername());
		phcGroupLocations.setCreationDate(today);
		phcGroupLocations.setModifiedDate(today);
		return phcGroupLocations;
	}

	private Object generateUserProcessGroupsTypeObject(
			Map<String, String> params) {
		UserProcessGroup userprocessgroup=new UserProcessGroup();
		if(params.get("enabled") != null && !params.get("enabled").isEmpty())
		{
			userprocessgroup.setEnabled("1".equals(params.get("enabled")));
		}
		
		if(params.get("recordID") != null && !params.get("recordID").isEmpty())
		{
			userprocessgroup.setRecordid((Integer.parseInt(params.get("recordID"))));
		}
		else
		{
			userprocessgroup.setRecordid(masterDAO.getHighestRecord("UserProcessGroup")+1);
		}
		
		String username = params.get("username").trim();
		if(username != null && !username.isEmpty())
		{
			userprocessgroup.setUserName(username);
		}
		
		String userGroup = params.get("processgroup").trim();
		if(userGroup != null && !userGroup.isEmpty())
		{
			userprocessgroup.setUserGroupDesc(userGroup.toUpperCase());
		}
         return userprocessgroup;
	}

	private Object generateUserUrlGroupTypeObject(Map<String, String> params) {
		
		UserGrpUrlsMapping userurlmapobj=new UserGrpUrlsMapping();
		if(params.get("enabled") != null && !params.get("enabled").isEmpty())
		{
			userurlmapobj.setEnabled("1".equals(params.get("enabled")));
		}
		
		if(params.get("recordID") != null && !params.get("recordID").isEmpty())
		{
			userurlmapobj.setRecordid((Integer.parseInt(params.get("recordID"))));
		}
		else
		{
			userurlmapobj.setRecordid(masterDAO.getHighestRecord("UserGrpUrlsMapping")+1);
		}
		
		String urlGroup = params.get("urlgroup").trim();
		if(urlGroup != null && !urlGroup.isEmpty())
		{
			userurlmapobj.setUrlGroup(urlGroup.toUpperCase());
		}
		
		String userGroup = params.get("usergroup").trim();
		if(userGroup != null && !userGroup.isEmpty())
		{
			userurlmapobj.setUserGroup(userGroup.toUpperCase());
		}
         return userurlmapobj; 
	}

	private Object generateUrlGroupTypeObject(Map<String, String> params) {
		UrlGroup urlGroupObject=new UrlGroup(); 
		if(params.get("enabled") != null && !params.get("enabled").isEmpty())
		{
			urlGroupObject.setEnabled("1".equals(params.get("enabled")));
		}
		if(params.get("recordID") != null && !params.get("recordID").isEmpty())
		{
			urlGroupObject.setRecordid((Integer.parseInt(params.get("recordID"))));
		}
		else
		{
			urlGroupObject.setRecordid(masterDAO.getHighestRecord("UrlGroup")+1);
		}
		String urlString = params.get("urlmapping").trim();
		if(urlString != null && !urlString.isEmpty())
		{
			urlGroupObject.setUrlString(urlString);;
		}
		
		String urlGroup = params.get("urlgroup").trim();
		if(urlGroup != null && !urlGroup.isEmpty())
		{
			urlGroupObject.setUrlGroup(urlGroup.toUpperCase());
		}
		logger.info("UrlGroups Types list : " + urlGroupObject);
		return urlGroupObject;
	}

	private Object generateJoiningTypeObject(Map<String, String> params) {

		logger.info("Record ID : " + params.get("recordID"));

		JoiningType joiningtype = new JoiningType();
		logger.info("joiningType : " + params.get("joiningType"));
		logger.info("joiningCode : " + params.get("joiningCode"));
		logger.info("displayName : " + params.get("displayName"));
		logger.info("displayedCurrency : " + params.get("displayedCurrency"));

		logger.info("enabled: " + params.get("enable"));

		if (params.get("recordID") != null && !params.get("recordID").isEmpty()) {
			joiningtype.setRecordid(Integer.parseInt(params.get("recordID")));
		} else {
			joiningtype.setCreationDate(new Date());
		}

		String joiningcode = params.get("joiningCode");
		if (joiningcode != null && !joiningcode.isEmpty()) {
			joiningtype.setJoiningCode(joiningcode);
		}
		String joiningtypestring = params.get("joiningType");
		if (joiningtypestring != null && !joiningtypestring.isEmpty()) {
			joiningtype.setJoiningType(joiningtypestring);
		}

		String displayName = params.get("displayName");
		if (displayName != null && !displayName.isEmpty()) {
			joiningtype.setDisplayName(displayName);
		}

		String displayedCurrency = params.get("displayedCurrency");
		if (displayedCurrency != null && !displayedCurrency.isEmpty()) {
			joiningtype.setDisplayedCurrency(displayedCurrency);
		}

		if (params.get("enable") != null && !params.get("enable").isEmpty()) {
			joiningtype.setEnable("1".equals(params.get("enable")));
		}
		logger.info("Joining Types list : " + joiningtype);
		return joiningtype;
	}

	private Object generateReasonObject(Map<String, String> params) {
		logger.info("Record ID : " + params.get("recordID"));

		IhpInvalidReason reason = new IhpInvalidReason();
		logger.info("reason : " + params.get("reason"));
		logger.info("enabled: " + params.get("enabled"));

		if (params.get("recordID") != null && !params.get("recordID").isEmpty()) {
			reason.setRecordid(Integer.parseInt(params.get("recordID")));
		} else {
			reason.setCreationDate(new Date());
		}

		String reasonString = params.get("reason");
		if (reasonString != null && !reasonString.isEmpty()) {
			reason.setReason(reasonString);
		}

		if (params.get("validity") != null && !params.get("validity").isEmpty()) {
			reason.setValidity(params.get("validity"));
		}

		if (params.get("enabled") != null && !params.get("enabled").isEmpty()) {
			reason.setEnable("1".equals(params.get("enabled")));
		}
		
		if (params.get("department") != null && !params.get("department").isEmpty()) {
			reason.setDepartment( params.get("department") );
		}
		
		logger.info("Reason list : " + reason);
		return reason;

	}

	private SubStatus generateSubStatusObject(Map<String, String> params) {
		logger.info("Record id : " + params.get("recordID"));

		SubStatus substatus = new SubStatus();
		logger.info("Sub Status : " + params.get("substatus"));
		logger.info("Enable : " + params.get("enable"));
		if (params.get("recordID") != null && !params.get("recordID").isEmpty()) {
			substatus.setRecordid(Integer.parseInt(params.get("recordID")));
		} else {
			substatus.setCreationDate(new Date());
		}
		String subst = params.get("substatus");
		if (subst != null && !subst.isEmpty()) {
			substatus.setSubstatus(subst);
		}
		if (params.get("enabled") != null && !params.get("enabled").isEmpty()) {
			substatus.setEnabled("1".equals(params.get("enabled")));
		}
		
		if (params.get("department") != null && !params.get("department").isEmpty()) {
			substatus.setDepartment( params.get("department") );
		}
		
		logger.info("Sub status list : " + substatus);
		return substatus;
	}
	
	private TEMPLATE_MAILER generateAutoMailerObject(Map<String, String> params) {
		logger.info("Record id : " + params.get("recordID"));
		TEMPLATE_MAILER autoMailer = new TEMPLATE_MAILER();
		//logger.info("Sub Status : " + params.get("substatus"));
		logger.info("Enable : " + params.get("enable"));
		if (params.get("recordID") != null && !params.get("recordID").isEmpty()) {
			autoMailer.setRecordID(Integer.parseInt(params.get("recordID")));
		} 
		String mail_type = params.get("MAIL_TYPE");
		if (mail_type != null && !mail_type.isEmpty()) {
			autoMailer.setMAIL_TYPE(mail_type);
		}
		if (params.get("ENABLED") != null && !params.get("ENABLED").isEmpty()) {
			autoMailer.setENABLED("1".equals(params.get("ENABLED")));
		}
		if (params.get("MAIL_SUB_TYPE") != null && !params.get("MAIL_SUB_TYPE").isEmpty()) {
			autoMailer.setMAIL_SUB_TYPE(params.get("MAIL_SUB_TYPE"));
		}
		if (params.get("MAIL_SUBJECT") != null && !params.get("MAIL_SUBJECT").isEmpty()) {
			
			autoMailer.setMAIL_SUBJECT(params.get("MAIL_SUBJECT"));
		}
		if (params.get("MAIL_CONTENT") != null && !params.get("MAIL_CONTENT").isEmpty()) 
		{
		    if(params.get("MAIL_CONTENT").contains("<plaintext>"))
		    {
			    autoMailer.setMAIL_CONTENT(params.get("MAIL_CONTENT"));
		    }
		    else
		    {
		    	autoMailer.setMAIL_CONTENT("<plaintext>" + params.get("MAIL_CONTENT"));
		    } 
		}
		
        String start_date = params.get("START_DATE");
		if (start_date != null && !start_date.isEmpty()) 
		{
			try {
				SimpleDateFormat dateformat = new SimpleDateFormat("dd-MM-yyyy");
				Date parseddate = dateformat.parse((String) params.get("START_DATE"));
				java.sql.Date sqldate = new java.sql.Date(parseddate.getTime());
				autoMailer.setSTART_DATE(sqldate);
			} catch (ParseException e) {
				e.printStackTrace();
			}			
		}
		else
		{
			autoMailer.setEND_DATE(null);
		}
		String end_date = params.get("END_DATE");
		if (end_date != null && !end_date.isEmpty()) 
		{
			try {
				SimpleDateFormat dateformat = new SimpleDateFormat("dd-MM-yyyy");
				Date parseddate = dateformat.parse((String) params.get("END_DATE"));
				java.sql.Date sqldate = new java.sql.Date(parseddate.getTime());
				autoMailer.setEND_DATE(sqldate);
			} catch (ParseException e) {
				e.printStackTrace();
			}			
		}
		else
		{
			autoMailer.setEND_DATE(null);
		}
		autoMailer.setCREATION_DATE(new Date());
		autoMailer.setMODIFIED_DATE(new Date());
	
		CRMUser user = (CRMUser) SecurityContextHolder.getContext()
				.getAuthentication().getPrincipal();
		autoMailer.setCREATED_BY(user.getUsername());
		autoMailer.setUPDATED_BY(user.getUsername());

		return autoMailer;
	}
	
	private IhpCity generateCityObject(Map<String, String> params) {
		logger.info("Record ID : " + params.get("recordID"));

		IhpCity city = new IhpCity();
		logger.info("sourceThrough : " + params.get("city"));
		logger.info("enabled: " + params.get("enabled"));

		if (params.get("recordID") != null && !params.get("recordID").isEmpty()) {
			city.setRecordid(Integer.parseInt(params.get("recordID")));
		} else {
			city.setCreationDate(new Date());
		}

		String cityName = params.get("city");
		if (cityName != null && !cityName.isEmpty()) {
			city.setCity(cityName.substring(0, 1).toUpperCase() + cityName.substring(1));

		}
		String statevalue=params.get("state");
		String otherState=params.get("otherState");
		if (statevalue != null && !statevalue.isEmpty()) {
			if(otherState != null && !otherState.isEmpty()){
				otherState=WordUtils.capitalizeFully(otherState);	
	    		city.setState(otherState) ;  
	    	   }else{
	    		   city.setState(statevalue) ;   
	    	   }	
			}
		String countryvalue=params.get("country");
		String otherCountry=params.get("otherCountry");
		if (countryvalue != null && !countryvalue.isEmpty()) {
			if(otherCountry != null && !otherCountry.isEmpty()){
				otherCountry=WordUtils.capitalizeFully(otherCountry);
			
	    		city.setCountry(otherCountry) ; 
	    		 
	    	   }else{
	    		   city.setCountry(countryvalue) ;   
	    	   }	
			}
		
		if (params.get("enabled") != null && !params.get("enabled").isEmpty()) {
			city.setEnable("1".equals(params.get("enabled")));
		}
		
		if (params.get("department") != null && !params.get("department").isEmpty()) {
			city.setDepartment( params.get("department") );
		}
		 city.setCreationDate(new Date());
		 city.setModifiedDate(new Date());
		logger.info("City list : " + city);
		return city;
	}
	private IhpHolidays generateHolidayObject(Map<String, String> params) {
		
		String recordId = params.get("recordID");
		logger.info("Record ID : " + recordId);

		IhpHolidays holiday = new IhpHolidays();				

		if (recordId != null && !recordId.isEmpty()) {
			holiday.setRecordid(Integer.parseInt(recordId));
		} else {
			holiday.setCreationDate(new Date());
		}

		String holidayString = params.get("holiday");
		logger.info("holidayString : " + holidayString);
		if (holidayString != null && !holidayString.isEmpty()) {
			SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
			Date holidayDate;
			try {
				holidayDate = formatter.parse(holidayString);
				holiday.setHoliday(holidayDate);
			} catch (ParseException e) {
				e.printStackTrace();
			}
			
		}
		
		String holidayOccassion = params.get("holiday_occasion");
		logger.info("enabled: " + holidayOccassion);
		if (holidayOccassion != null && !holidayOccassion.isEmpty()) {
			holiday.setHoliday_occasion(holidayOccassion);
		}
		
		String category = params.get("category");
		logger.info("enabled: " + category);
		if (category != null && !category.isEmpty()) {
			holiday.setCategory(category);
		}
		else
		{
			holiday.setCategory("Indus");
		}
		
		holiday.setType("full");
		
		String enabled = params.get("enabled");
		logger.info("enabled: " + enabled);
		if (enabled != null && !enabled.isEmpty()) {
			holiday.setEnable("1".equals(enabled));
		}
		/*if (params.get("department") != null && !params.get("department").isEmpty()) {
			city.setDepartment( params.get("department") );
		}*/
		
		logger.info("City list : " + holiday);
		return holiday;
	}

	
	

	private SourcTh generateSourceThroughObject(Map<String, String> params) {
		logger.info("Record ID : " + params.get("recordID"));

		SourcTh sourceThr = new SourcTh();
		logger.info("sourceThrough : " + params.get("sourceThrough"));
		logger.info("enabled: " + params.get("enabled"));

		if (params.get("recordID") != null && !params.get("recordID").isEmpty()) {
			sourceThr.setRecordid(Integer.parseInt(params.get("recordID")));
		} else {
			sourceThr.setCreationDate(new Date());
		}
		String sourceThroughName = params.get("sourceThrough");
		if (sourceThroughName != null && !sourceThroughName.isEmpty()) {
			sourceThr.setSourceth(sourceThroughName);
		}

		if (params.get("enabled") != null && !params.get("enabled").isEmpty()) {
			sourceThr.setEnabled("1".equals(params.get("enabled")));
		}
		
		if (params.get("department") != null && !params.get("department").isEmpty()) {
			sourceThr.setDepartment( params.get("department") );
		}
		
		logger.info("sourceThr : " + sourceThr);
		return sourceThr;
	}

	private IhpS generateSourceObject(Map<String, String> params) {
		logger.info("Record ID : " + params.get("recordID"));

		IhpS source = new IhpS();
		logger.info("sourceThrough : " + params.get("source"));
		logger.info("enabled: " + params.get("enabled"));

		if (params.get("recordID") != null && !params.get("recordID").isEmpty()) {
			source.setRecordid(Integer.parseInt(params.get("recordID")));
		} else {
			source.setCreationDate(new Date());
		}
		String sourceName = params.get("source");
		if (sourceName != null && !sourceName.isEmpty()) {
			source.setSources(sourceName);
		}

		if (params.get("enabled") != null && !params.get("enabled").isEmpty()) {
			source.setEnable("1".equals(params.get("enabled")));
		}
		
		if (params.get("department") != null && !params.get("department").isEmpty()) {
			source.setDepartment( params.get("department") );
		}
		
		logger.info("sourceThr : " + source);
		return source;
	}
	
	private Department generateDepartmentObject(Map<String, String> params) 
	{
		logger.info("Department Record ID : " + params.get("recordID"));

		Department department = new Department();
        String recordID = params.get("recordID");
		if (recordID != null && !recordID.trim().isEmpty()) 
		{
			department.setRecordid(Integer.parseInt(recordID));
		} 
		else 
		{
			department.setCreationDate(new Date());
		}
		
		String departmentName = params.get("dept");
		if (departmentName != null && !departmentName.isEmpty()) 
		{
			department.setDept(departmentName);
		}
      
		String enabled = params.get("enabled");
		if (enabled != null && !enabled.isEmpty()) 
		{
			department.setStatus(Integer.parseInt(enabled));
		}
			
		logger.info("Department : " + department);
		return department;
	}
	
	private PromocodeEvents generatePromoEventsObject(Map<String, String> params) 
	{
		logger.info("PromocodeEvents Record ID : " + params.get("recordID"));

		PromocodeEvents promocodeEvents = new PromocodeEvents();
		String recordID = params.get("recordID");
		if (recordID != null && !recordID.trim().isEmpty()) 
		{
			promocodeEvents.setRecordid(Integer.parseInt(recordID));
		} 
				
		String eventcode = params.get("event_code");
		if (eventcode != null && !eventcode.isEmpty()) 
		{
			promocodeEvents.setEventcode(eventcode);
		}
		
		String eventname = params.get("event_name");
		if (eventname != null && !eventname.isEmpty()) 
		{
			promocodeEvents.setEventname(eventname);
		}
		
		String eventdesc = params.get("event_description");
		if (eventdesc != null && !eventdesc.isEmpty()) 
		{
			promocodeEvents.setEventdescription(eventdesc);
		}
					
		logger.info("PromocodeEvents : " + promocodeEvents);
		return promocodeEvents;
	}
	
	private PromocodeDetails generatePromoDetailsObject(Map<String, String> params) 
	{
		logger.info("PromocodeDetails Record ID : " + params.get("recordID"));

		PromocodeDetails promocodeDetails = new PromocodeDetails();
		String recordID = params.get("recordID");
		if (recordID != null && !recordID.trim().isEmpty()) 
		{
			promocodeDetails.setRecordid(Integer.parseInt(recordID));
		} 
				
		String eventcode = params.get("event_code");
		if (eventcode != null && !eventcode.isEmpty()) 
		{
			promocodeDetails.setEventcode(eventcode);
		}
		
		String promocode = params.get("promo_code");
		if (promocode != null && !promocode.isEmpty()) 
		{
			promocodeDetails.setPromocode(promocode.toLowerCase());
		}
		
		String type = params.get("type");
		if (type != null && !type.isEmpty()) 
		{
			promocodeDetails.setType(type);
		}
		
		String usedbefore = params.get("used_before");
		if (usedbefore != null && !usedbefore.isEmpty()) 
		{
			promocodeDetails.setUsedbefore(usedbefore);
		}
				
		String status = params.get("status");
		if (status != null && !status.isEmpty()) 
		{
			promocodeDetails.setStatus(status);
		}
		
		String usagecount = params.get("usage_count");
		if (usagecount != null && !usagecount.isEmpty()) 
		{
			promocodeDetails.setUsagecount(usagecount);
		}
		
		String specialpromo = params.get("special_promo");
		if (specialpromo != null && !specialpromo.isEmpty()) 
		{
			promocodeDetails.setSpecialpromo(specialpromo);
		}
		
		SimpleDateFormat dateformat = new SimpleDateFormat("dd-MM-yyyy");
				
		String fromdate = params.get("from_date");
		if (fromdate != null && !fromdate.isEmpty()) 
		{
			try {
				Date parseddate = dateformat.parse((String) params.get("from_date"));
				java.sql.Date sqldate = new java.sql.Date(parseddate.getTime());
				promocodeDetails.setFromdate(sqldate);
			} catch (ParseException e) {
				e.printStackTrace();
			}			
		}
		
		String todate = params.get("to_date");
		if (todate != null && !todate.isEmpty()) 
		{
			try {
				Date parseddate = dateformat.parse((String) params.get("to_date"));
				java.sql.Date sqldate = new java.sql.Date(parseddate.getTime());
				promocodeDetails.setTodate(sqldate);
			} catch (ParseException e) {
				e.printStackTrace();
			}			
		}
					
		logger.info("PromocodeDetails : " + promocodeDetails);
		return promocodeDetails;
	}
	private MswipeRunner generateMswipeRunner(Map<String, String> params)
	{
		MswipeRunner mswipeRunner = new MswipeRunner();
		String recordID = params.get("recordID");
		if (recordID != null && !recordID.trim().isEmpty()) 
		{
			mswipeRunner.setRecordid(Integer.parseInt(recordID));
		}
		String name = params.get("name");
		if (name != null && !name.trim().isEmpty()) 
		{
			mswipeRunner.setName(name);
		}
		String runnerID = params.get("runnerID");
		if (runnerID != null && !runnerID.trim().isEmpty()) 
		{
			mswipeRunner.setRunnerID(runnerID);
		}
		String empID = params.get("empID");
      if (empID != null && !empID.trim().isEmpty()) 
      {
         mswipeRunner.setEmpID(Integer.parseInt(empID));
      }
		String location = params.get("location");
		if (location != null && !location.trim().isEmpty()) 
		{
			mswipeRunner.setLocation(location);
		}
		
	   String enabled = params.get("enabled");
	   if (enabled != null && !enabled.trim().isEmpty()) 
	   {
	      mswipeRunner.setEnabled("1".equals(enabled));
	   }   
	      
		mswipeRunner.setModified_date(new Date());
		mswipeRunner.setCreation_Date(new Date());
		
		return mswipeRunner;
		
	}
	private MaCheckupCenter generateCheckupCenter(Map<String, String> params) {
		MaCheckupCenter maCheckupCenter = new MaCheckupCenter();
		
		String slNo = params.get("recordID");
		if (slNo != null && !slNo.trim().isEmpty()) 
		{
			maCheckupCenter.setSlNo(Integer.parseInt(slNo));
		}
		
		String domain = params.get("domain");
		if (domain != null && !domain.trim().isEmpty()) 
		{
			maCheckupCenter.setDomain(domain);
		}
		
		String centerCode = params.get("center_code");
		if (centerCode != null && !centerCode.trim().isEmpty()) 
		{
			maCheckupCenter.setCenterCode(Integer.parseInt(centerCode));
		} 
		
		String hospital_name = params.get("hospital_name");
		if (hospital_name != null && !hospital_name.trim().isEmpty()) 
		{
			maCheckupCenter.setHospital_name(hospital_name);
		} 
		
		String url = params.get("url");
		if (url != null && !url.trim().isEmpty()) 
		{
			maCheckupCenter.setUrl(url);
		} 
		
		String product_code = params.get("product_code");
		if (product_code != null && !product_code.trim().isEmpty()) 
		{
			maCheckupCenter.setProduct_code(Integer.parseInt(product_code));
		} 
		
		String hospital_image = params.get("hospital_image");
		if (hospital_image != null && !hospital_image.trim().isEmpty()) 
		{
			maCheckupCenter.setHospital_image(hospital_image);
		} 
		
		String hospital_address = params.get("hospital_address");
		if (hospital_address != null && !hospital_address.trim().isEmpty()) 
		{
			maCheckupCenter.setHospitial_address(hospital_address);
		}

		String city = params.get("city");
		if (city != null && !city.trim().isEmpty()) 
		{
			maCheckupCenter.setCity(city);
		}
		
		String state = params.get("state");
		if (state != null && !state.trim().isEmpty()) 
		{
			maCheckupCenter.setState(state);
		}
		
		String hospital_Desc = params.get("hospital_Desc");
		if (hospital_Desc != null && !hospital_Desc.trim().isEmpty()) 
		{
			maCheckupCenter.setHospital_desc(hospital_Desc);
		}
		
		String services = params.get("services");
		if (services != null && !services.trim().isEmpty()) 
		{
			maCheckupCenter.setServices(services);
		}
		
		String cc_name = params.get("cc_name");
		if (cc_name != null && !cc_name.trim().isEmpty()) 
		{
			maCheckupCenter.setCc_name(cc_name);
		}
		
		String product_idfr = params.get("product_idfr");
		if (product_idfr != null && !product_idfr.trim().isEmpty()) 
		{
			maCheckupCenter.setProduct_idfr(product_idfr);
		}
		
		String enabled = params.get("enabled");
		if (enabled != null && !enabled.trim().isEmpty()) 
		{
			maCheckupCenter.setEnabled("1".equals(enabled));
		}
		
		String latitude = params.get("latitude");
		if (latitude != null && !latitude.trim().isEmpty()) 
		{
			maCheckupCenter.setCc_latitude(Float.parseFloat(latitude));
		} 
		String longitude = params.get("longitude");
		if (longitude != null && !longitude.trim().isEmpty()) 
		{
			maCheckupCenter.setCc_longitude(Float.parseFloat(longitude));
		} 	
		
		String center_code = params.get("center_code");
		if (center_code != null && !center_code.trim().isEmpty()) 
		{
			maCheckupCenter.setProduct_code(Integer.parseInt(center_code));
		} 
		
		String cc_number = params.get("cc_number");
		if (cc_number != null && !cc_number.trim().isEmpty()) 
		{
			maCheckupCenter.setCc_number(Long.parseLong(cc_number));
		} 
		
		String cc_email = params.get("cc_email");
		if (cc_email != null && !cc_email.trim().isEmpty()) 
		{
			maCheckupCenter.setCc_email(cc_email);
		}
		
		String country = params.get("country");
		if (country != null && !country.trim().isEmpty()) 
		{
			maCheckupCenter.setCountry(country);
		}
		
		Date today = new Date();
		maCheckupCenter.setCreation_date(today);
		maCheckupCenter.setModified_date(today);
		return maCheckupCenter;
	}
	
	
	private ProductMasters generateProductMaster(Map<String, String> params) {
		logger.info("generateProductMaster --------> : " + params);
		ProductMasters productMaster = new ProductMasters();
		
		String recordID = params.get("recordID");
		if (recordID != null && !recordID.trim().isEmpty()) 
		{
			productMaster.setRecordID(Integer.parseInt(recordID));
		} 
		String product_code = params.get("product_code");
		if (product_code != null && !product_code.trim().isEmpty()) 
		{
			productMaster.setProduct_code(Integer.parseInt(product_code));
		}
		String product_name = params.get("product_name");
		if (product_name != null && !product_name.trim().isEmpty()) 
		{
			productMaster.setProduct_name(product_name);
		}
		String product_type = params.get("product_type");
		if (product_type != null && !product_type.trim().isEmpty()) 
		{
			productMaster.setProduct_type(product_type);
		}
		String product_desc = params.get("product_desc");
		if (product_desc != null && !product_desc.trim().isEmpty()) 
		{
			productMaster.setProduct_desc(product_desc);
		}
		String product_tests = params.get("product_tests");
		if (product_tests != null && !product_tests.trim().isEmpty()) 
		{
			productMaster.setProduct_tests(Integer.parseInt(product_tests));
		}
		String product_off_Price = params.get("product_off_Price");
		if (product_off_Price != null && !product_off_Price.trim().isEmpty()) 
		{
			productMaster.setProduct_off_Price(Integer.parseInt(product_off_Price));
		}
		String product_MRP = params.get("product_MRP");
		if (product_MRP != null && !product_MRP.trim().isEmpty()) 
		{
			productMaster.setProduct_MRP(Integer.parseInt(product_MRP));
		}
		String produst_status = params.get("produst_status");
		if (produst_status != null && !produst_status.trim().isEmpty()) 
		{
			productMaster.setProdust_status(produst_status);
		}
		String dollar_price = params.get("dollar_price");
		if (dollar_price != null && !dollar_price.trim().isEmpty()) 
		{
			productMaster.setDollar_price(Integer.parseInt(dollar_price));
		}
		String visibility_flag = params.get("visibility_flag");
		if (visibility_flag != null && !visibility_flag.trim().isEmpty()) 
		{
			if("0".equalsIgnoreCase(visibility_flag)){
				 productMaster.setVisibility_flag(false);
			 } else if("1".equalsIgnoreCase(visibility_flag)) {
				 productMaster.setVisibility_flag(true);
			 }
		}
		String thumbnaimage_path = params.get("thumbnaimage_path");
		if (thumbnaimage_path != null && !thumbnaimage_path.trim().isEmpty()) 
		{
			productMaster.setThumbnaimage_path(thumbnaimage_path);
		}
		String view_details_link = params.get("view_details_link");
		if (view_details_link != null && !view_details_link.trim().isEmpty()) 
		{
			productMaster.setView_details_link(view_details_link);
		}
		String AED_price = params.get("AED_price");
		if (AED_price != null && !AED_price.trim().isEmpty()) 
		{
			productMaster.setAED_price(Integer.parseInt(AED_price));
		}
		String product_short_code = params.get("product_short_code");
		if (product_short_code != null && !product_short_code.trim().isEmpty()) 
		{
			productMaster.setProduct_short_code(product_short_code);
		}
		
		SimpleDateFormat dateformat = new SimpleDateFormat("dd-MM-yyyy");
		
		String Product_sale_start_date = params.get("Product_sale_start_date");
		if (Product_sale_start_date != null && !Product_sale_start_date.trim().isEmpty()) 
		{
			try {
				Date parseddate = dateformat.parse((String) params.get("Product_sale_start_date"));
				java.sql.Date sqldate = new java.sql.Date(parseddate.getTime());
				productMaster.setProduct_sale_start_date(sqldate);
			} catch (ParseException e) {
				e.printStackTrace();
			}	
		}
		
		String Product_sale_end_date = params.get("Product_sale_end_date");
		if (Product_sale_end_date != null && !Product_sale_end_date.trim().isEmpty()) 
		{
			try {
				Date parseddate = dateformat.parse((String) params.get("Product_sale_end_date"));
				java.sql.Date sqldate = new java.sql.Date(parseddate.getTime());
				productMaster.setProduct_sale_end_date(sqldate);
			} catch (ParseException e) {
				e.printStackTrace();
			}	
		}
		 productMaster.setProduct_date_added(new Date());
		 productMaster.setProduct_Last_modified(new Date());
		return productMaster;
	}
	private ProductEventPromo generateProductEventPromo(Map<String, String> params) 
	{
		logger.info("ProductEventPromo Record ID : " + params.get("recordID"));

		ProductEventPromo productEventPromo = new ProductEventPromo();
		String recordID = params.get("recordID");
		if (recordID != null && !recordID.trim().isEmpty()) 
		{
			productEventPromo.setRecordid(Integer.parseInt(recordID));
		} 
				
		String eventcode = params.get("event_code");
		if (eventcode != null && !eventcode.isEmpty()) 
		{
			productEventPromo.setEventcode(eventcode);
		}
		
		String productcode = params.get("product_code");
		if (productcode != null && !productcode.isEmpty()) 
		{
			productEventPromo.setProductcode(productcode);
		}
		
		String disctype = params.get("disc_type");
		if (disctype != null && !disctype.isEmpty()) 
		{
			productEventPromo.setDisctype(disctype);
		}
		
		String discount = params.get("discount");
		if (discount != null && !discount.isEmpty()) 
		{
			productEventPromo.setDiscount(discount);
		}
		
		String schemeno = params.get("scheme_no");
		if (schemeno != null && !schemeno.isEmpty()) 
		{
			productEventPromo.setSchemeno(schemeno);
		}
		
		String schemesrno = params.get("scheme_sr_no");
		if (schemesrno != null && !schemesrno.isEmpty()) 
		{
			productEventPromo.setSchemesrno(schemesrno);
		}
		String applicable_paymodes = params.get("applicable_paymodes");
		if (applicable_paymodes != null && !applicable_paymodes.isEmpty()) 
		{
			productEventPromo.setApplicable_paymodes(applicable_paymodes);
		}
					
		logger.info("ProductEventPromo : " + productEventPromo);
		return productEventPromo;
	}
	
	private User generateUserObject(Map<String, String> params) {
		logger.info("Record ID : " + params.get("recordID"));

		User user = new User();
		logger.info("sourceThrough : " + params.get("source"));
		logger.info("enabled: " + params.get("enabled"));


		if (params.get("recordID") != null && !params.get("recordID").isEmpty()) {
			user.setRecord_id(Integer.parseInt(params.get("recordID")));
		} else {
			user.setCreationDate(new Date());
		}

		user.setEmp_firstname(params.get("firstname"));
		user.setDesignation(params.get("designation"));
		user.setDepartment(params.get("department"));
		user.setPhno(params.get("phno"));
		user.setEmailid(params.get("email"));
		user.setDob(params.get("dob"));
		user.setDoj(params.get("doj"));
		user.setUsername(params.get("username"));
		user.setPassword(params.get("password"));
		user.setModifiedDate(new Date());
		user.setParentid(params.get("parentid"));
		user.setEmpid(params.get("empid"));
		if (params.get("enabled") != null && !params.get("enabled").isEmpty()) {
			user.setEnabled("1".equals(params.get("enabled")));
		}
		logger.info("sourceThr : " + user);
		return user;
	}
	
	public List<String> getURLList()
	{
		return masterDAO.getURLList();
	}
	
	public List<String> getUserGroupList()
	{
		return masterDAO.getUserGroupList();
	}
	
	public List<String> getURLGroupList()
	{
		return masterDAO.getURLGroupList();
	}
	
	@Transactional
	public List<SourcTh> listSourceThroughObjects()
	{
      CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
      String department = "";
      if(!user.getUsername().equalsIgnoreCase("admin"))
      {
      	department = user.getDepartment();
      }
		return masterDAO.listSourceThroughObjects( department );
	}
	
	@Transactional
	public List<IhpS> listSourceObjects() 
	{
		CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
      String department = "";
      if(!user.getUsername().equalsIgnoreCase("admin"))
      {
      	department = user.getDepartment();
      }
		return masterDAO.listSourceObjects( department );
	}

	@Transactional
	public List<SubStatus> listSubStatusObjects() 
	{
		CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
      String department = "";
      if(!user.getUsername().equalsIgnoreCase("admin"))
      {
      	department = user.getDepartment();
      }
		return masterDAO.listSubStatusObjects( department );
	}
	
	@Transactional
	public List<TEMPLATE_MAILER> listAutoMailerObjects() 
	{
		return masterDAO.listAutoMailerObjects( );
	}
	
	@Transactional
	public List<MetaTag> listOfMetaTag() 
	{
	 return masterDAO.getMetaTag();
	}
	@Transactional
	public List<BilldeskEMI> listOfBilldeskEmi() 
	{
	 return masterDAO.getBilldeskEmi();
	}
	
	@Transactional
	public List<IhpCity> listCityObjects() 
	{
		CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
      String department = "";
      if(!user.getUsername().equalsIgnoreCase("admin"))
      {
      	department = user.getDepartment();
      }
		return masterDAO.listCityObjects( department );
	}
	
	@Transactional
	public List<IhpHolidays> listHolidayObjects() 
	{
		CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String department = "";
		if(!user.getUsername().equalsIgnoreCase("admin"))
		{
			department = user.getDepartment();
		}
		return masterDAO.listHolidayObjects( department );
	}
	
	@Transactional
	public List<PromocodeEvents> listPromocodeEvents() 
	{
		return masterDAO.listPromocodeEvents();
	}
	
	@Transactional
	public List<ProductMaster> listProducts() 
	{
		return masterDAO.listProducts();
	}
	
	@Override
	public List<com.indus.source.form.ProductMasters> getProductMaster() {
		return masterDAO.getProductMaster();
	}

	@Transactional
	public List<PromocodeDetails> listPromocodeDetails() 
	{
		return masterDAO.listPromocodeDetails();
	}
	
	@Transactional
	public List<ProductEventPromo> listProductEventPromo() 
	{
		return masterDAO.listProductEventPromo();
	}

	@Transactional
    public List<IhpInvalidReason> listReasonObjects()
    {
		CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
      String department = "";
      if(!user.getUsername().equalsIgnoreCase("admin"))
      {
      	department = user.getDepartment();
      }
		return masterDAO.listReasonObjects( department );
	}
	
	private void updateCache(String tableName)
	{
		if( tableName != null && (tableName.equalsIgnoreCase("UserUrlGroupMaps") 
				|| tableName.equalsIgnoreCase("UrlGroups") || tableName.equalsIgnoreCase("UserProcessGroups") ))
		{
			cache.updateUrlUserGroupMap();
		}
		
		if(tableName != null && (tableName.equalsIgnoreCase("User") ) )
		{
		   cache.clearUserList();
		}
	}
	
	public List<URLGroupHome> getHomeUrlMaps()
	{
		return masterDAO.getHomeUrlMaps();
	}
	
	private Object generateURLGroupHomeObject(
			Map<String, String> params) {
		URLGroupHome urlGroupHome=new URLGroupHome();
		
		String enabled = params.get("enabled");
		logger.info("-------------- enabled : " + enabled);
		if(enabled != null && !enabled.isEmpty())
		{
			urlGroupHome.setEnabled("1".equals(enabled.trim()));
		}
		
		String recordID = params.get("recordID");
		if(recordID != null && !recordID.isEmpty())
		{
			urlGroupHome.setRecordid(Integer.parseInt(recordID));
		}
		
		String preference = params.get("preference");
		if(preference != null && !preference.isEmpty())
		{
			urlGroupHome.setPreference(Integer.parseInt(preference));
		}
		
		String urlGroup = params.get("urlgroup");
		if(urlGroup != null && !urlGroup.isEmpty())
		{
			urlGroupHome.setUrlGroup(urlGroup);
		}
		
		String url = params.get("url");
		if(url != null && !url.isEmpty())
		{
			urlGroupHome.setHomeURL(url);
		}
		
      return urlGroupHome;
	}

	public List<IhpFollowup> listFollowupobjects() 
	{
		return masterDAO.listFollowupobjects();
	}
	
	
	private Object generateFollowupobject(Map<String, String> params) 
	{
		String recordId = params.get("recordID");
		logger.info("Record ID : " + recordId);

		IhpFollowup followup = new IhpFollowup();				

		if (recordId != null && !recordId.isEmpty()) 
		{
			followup.setRecordid(Integer.parseInt(recordId));
		} 
		else 
		{
			followup.setCreationDate(new Date());
		}

		String templatecode = params.get("templatecode");
		logger.info("templatecode: " + templatecode);
		if (templatecode != null && !templatecode.isEmpty()) 
		{
			followup.setTemplatecode(templatecode);
		}
		
		String description = params.get("description");
		logger.info("description: " + description);
		if (description != null && !description.isEmpty())
		{
			followup.setDescription(description);
		}
		
		
		String enabled = params.get("enabled");
		logger.info("enabled: " + enabled);
		if (enabled != null && !enabled.isEmpty()) 
		{
			followup.setEnable("1".equals(enabled));
		}
		
		String smstemplate = params.get("smstemplate");
		logger.info("smstemplate: " + smstemplate);
		if (smstemplate != null && !smstemplate.isEmpty()) 
		{
			followup.setSms_template(smstemplate);
		}
		
		logger.info("Followuplist " + followup);
		return followup;
	}
	
	private MswipeProduct generateMswipeProduct(Map<String, String> params) 
	{
      logger.info("Record ID : " + params.get("record_id"));

      MswipeProduct mswipeProduct = new MswipeProduct();

      if (params.get("record_id") != null && !params.get("record_id").isEmpty()) {
         mswipeProduct.setRecordid(Integer.parseInt(params.get("record_id")));
      } else {
         mswipeProduct.setCreation_date(new Date());
      }

      String saleType = params.get("sale_type");
      if (saleType != null && !saleType.isEmpty()) 
      {
         mswipeProduct.setSale_type(saleType);
      }

      String productType = params.get("product_type");
      if (productType != null && !productType.isEmpty()) 
      {
         mswipeProduct.setProduct_type(productType);
      }

      String productName = params.get("product_name");
      if (productName != null && !productName.isEmpty()) 
      {
         mswipeProduct.setProduct_name(productName);
      }
      
      String productPrice = params.get("product_prise");
      if (productPrice != null && !productPrice.isEmpty()) 
      {
         mswipeProduct.setProduct_prise(productPrice);
      }
      
      mswipeProduct.setModified_date(new Date());      
      String enabled = params.get("enabel");
      logger.info("enabel: " + enabled);
      if (enabled != null && !enabled.isEmpty()) 
      {
         mswipeProduct.setEnabel("1".equals(enabled));
      }
      
      logger.info("Created object for Mswipe Product: " + mswipeProduct);
      return mswipeProduct;
   }

	private PhcFollowupsMaster generatePhcFollowupsMaster(Map<String, String> params) 
	{
	     logger.info("Record ID : " + params.get("recordID"));

	     PhcFollowupsMaster phcFollowupsMaster = new PhcFollowupsMaster();

	     if (params.get("recordID") != null && !params.get("recordID").isEmpty()) {
	        phcFollowupsMaster.setRecordid(Integer.parseInt(params.get("recordID")));
	        } 
	     
	     String followup_desc = params.get("Followupdesc");
	     if (followup_desc != null && !followup_desc.isEmpty()) 
	     {
	        phcFollowupsMaster.setFollowup_desc(followup_desc);
	     }

	     String followup_code = params.get("Followupcode");
	     if (followup_code != null && !followup_code.isEmpty()) 
	     {
	        phcFollowupsMaster.setFollowup_code(followup_code);
	     }

	     String related_to = params.get("Relatedto");
	     if (related_to != null && !related_to.isEmpty()) 
	     {
	        phcFollowupsMaster.setRelated_to(related_to);
	     }
	     
	     CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();   
	     phcFollowupsMaster.setCreated_by(user.getUsername());
	     
	     
	     phcFollowupsMaster.setModifiedDate(new Date());
	     
	     phcFollowupsMaster.setCreationDate(new Date());
	        
	     String enable = params.get("Enabled");
	     logger.info("enabel: " + enable);
	     if (enable != null && !enable.isEmpty()) 
	     {
	        phcFollowupsMaster.setEnable("1".equals(enable));
	     }
	     
	     logger.info("Created object for Mswipe Product: " + phcFollowupsMaster);
	     return phcFollowupsMaster;
	}
	
	private FollowupTypeMaster generateFollowupTypeMaster(Map<String, String> params) 
	{
	     logger.info("Record ID : " + params.get("recordID"));

	     FollowupTypeMaster FollowupsMaster = new FollowupTypeMaster();

	     if (params.get("recordID") != null && !params.get("recordID").isEmpty()) {
	    	 FollowupsMaster.setRecordid(Integer.parseInt(params.get("recordID")));
	        } 
	     
	     String followup_desc = params.get("Followupdesc");
	     if (followup_desc != null && !followup_desc.isEmpty()) 
	     {
	    	 FollowupsMaster.setFollowup_desc(followup_desc);
	     }

	     String followup_code = params.get("Followupcode");
	     if (followup_code != null && !followup_code.isEmpty()) 
	     {
	    	 FollowupsMaster.setFollowup_code(followup_code);
	     }
	     
	     CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();   
	     FollowupsMaster.setCreated_by(user.getUsername());
	     
	     
	     FollowupsMaster.setModifiedDate(new Date());
	     
	     FollowupsMaster.setCreationDate(new Date());
	        
	     String enable = params.get("Enabled");
	     logger.info("enabel: " + enable);
	     if (enable != null && !enable.isEmpty()) 
	     {
	    	 FollowupsMaster.setEnable("1".equals(enable));
	     }
	     
	     logger.info("Created object for Mswipe Product: " + FollowupsMaster);
	     return FollowupsMaster;
	}
	
   @Transactional
   public List<PhcFollowupsMaster> listPhcFollowupsMaster() 
   {
    return masterDAO.listPhcFollowupsMaster();
   }

	@Override
	public List<PhcGroupLocations> getPhcGroupLocationMaster() {
		
		return masterDAO.getPhcGroupLocationMaster();
	}
	
	@Override
	public List<PHCActivityMaster> getPhcActivityMaster() {
		return masterDAO.getPhcActivityMaster();
	}

	@Override
	public List<String> getState(){
		return masterDAO.getState();
	}
	
	@Override
	public List<String> getCountry(){
		return masterDAO.getCountry();
	}
	@Override
	public List<String> getPageType() {
		return masterDAO.getPageType();
	}
	
	@Override
	public List listGroupMailIds(String groupId) {
		return masterDAO.getGroupMailIds(groupId);
	}
	
	@Override
	public List<Integer> getGroupIdsFromDB() {
		return masterDAO.getGroupIdsFromDB();
	}

	@Override
	public List<NewsForMarcom> listNewsForMarcomObjects() {
		return masterDAO.listNewsForMarcomObjects();
	}

	@Override
	public List<String> getPHCUserNamesList() {
		return masterDAO.getPHCUserNamesList();
	}

	@Transactional
	public List<FollowupTypeMaster> listFollowupTypeMaster() {
		return masterDAO.listFollowupTypeMaster();
	}
	
	@Override
	public List<StatusEnquiry> listOfStatusEnquiry() {
		return masterDAO.listOfStatusEnquiry();
	}

	@Override
	public List<CorporateProducts> listCorporateProducts() {
		return masterDAO.listCorporateProducts();
	}
	
	@Override
	public List<String> getCityListForAutocomplete(String city) {
		return masterDAO.getCityListForAutocomplete(city);
	}

	@Override
	public List<IhpMtCostProcedure> listCostProceduresObjects() {
		return masterDAO.listCostProceduresObjects();
	}

	@Override
	public boolean updateCostMaster(Map<String, String> params) {
		Object object = prepareObjectFromParams(params);
		boolean isUpdated = masterDAO.updateMaster(object);
		if( isUpdated )
		{
			updateCache( params.get("tableName") );
		}
		return isUpdated;
	}
	
	private Object generateCostObject(Map<String, String> params) {
		logger.info("Record id : " + params.get("recordID"));
		IhpMtCostProcedure procedure = new IhpMtCostProcedure();
	    logger.info("Enable : " + params.get("enable"));
		if (params.get("RECORD_ID") != null && !params.get("RECORD_ID").isEmpty()) {
			procedure.setRECORD_ID(Integer.parseInt(params.get("RECORD_ID")));
		}  else {
			procedure.setRECORD_ID(0);
		}
		if (params.get("TREATMENT") != null && !params.get("TREATMENT").isEmpty()) {
			procedure.setTREATMENT(params.get("TREATMENT"));
		}
		if (params.get("SHORT_PROCE_DESC") != null && !params.get("SHORT_PROCE_DESC").isEmpty()) {
			procedure.setSHORT_PROCE_DESC(params.get("SHORT_PROCE_DESC"));
		}
		if (params.get("PROCEDURE_URL") != null && !params.get("PROCEDURE_URL").isEmpty()) {
			procedure.setPROCEDURE_URL(params.get("PROCEDURE_URL"));
		}
		if (params.get("PROCEDURE_DETAILS") != null && !params.get("PROCEDURE_DETAILS").isEmpty()) {
			procedure.setPROCEDURE_DETAILS(params.get("PROCEDURE_DETAILS"));
		}
		if (params.get("PRIORITY") != null && !params.get("PRIORITY").isEmpty()) {
			procedure.setPRIORITY(Integer.parseInt(params.get("PRIORITY")));
		}
		if (params.get("ENABLE") != null && !params.get("ENABLE").isEmpty()) {
			procedure.setENABLE(Integer.parseInt(params.get("ENABLE")));
		}
		if (params.get("DEPARTMENT") != null && !params.get("DEPARTMENT").isEmpty()) {
			procedure.setDEPARTMENT(params.get("DEPARTMENT"));
		}
		
         logger.info(" list of procedure  : " + procedure);
	     return procedure;
     	}

	@Override
	public List getListOfKeywords() {
		return masterDAO.getListOfKeywords();
	}
	private Object generateLeadPriorityObject(Map<String, String> params) {
		logger.info("PromocodeEvents Record ID : " + params.get("recordID"));

		LeadPriorityPojo LeadPriorityPojo = new LeadPriorityPojo();
		String recordID = params.get("recordID");
		if (recordID != null && !recordID.trim().isEmpty()) 
		{
			LeadPriorityPojo.setRecordID(Integer.parseInt(recordID));
		} 
				
		String keyword_priority = params.get("keyword_priority");
		if (keyword_priority != null && !keyword_priority.isEmpty()) 
		{
			LeadPriorityPojo.setKeywordpriority(Integer.parseInt(keyword_priority));
		}
		
		String keyword_details = params.get("keyword_details");
		if (keyword_details != null && !keyword_details.isEmpty()) 
		{
			LeadPriorityPojo.setKeyworddetails(keyword_details);
		}
		String keyword_status = params.get("keyword_status");
		   if (keyword_status != null && !keyword_status.trim().isEmpty()) 
		   {
			   LeadPriorityPojo.setKeywordstatus(keyword_status);
		   } 
		   LeadPriorityPojo.setModifiedDate(new Date());
		   LeadPriorityPojo.setCreationDate(new Date());
		logger.info("PromocodeEvents : " + LeadPriorityPojo);
		return LeadPriorityPojo;
     	}

	private Object generateGeneHealthPanelDataObject(Map<String, String> params) {
		logger.info("Gene Record ID : " + params.get("record_id"));

		GeneHealthPanelStaticDataPojo GeneStaticDataPojo = new GeneHealthPanelStaticDataPojo();
		String record_id = params.get("record_id");
		if (record_id != null && !record_id.trim().isEmpty()) {
			GeneStaticDataPojo.setRecord_id(Integer.parseInt(record_id));
		}

		String disease = params.get("disease");
		if (disease != null && !disease.isEmpty()) {
			GeneStaticDataPojo.setDisease(disease);
		}

		String gene_tested = params.get("gene_tested");
		if (gene_tested != null && !gene_tested.isEmpty()) {
			GeneStaticDataPojo.setGene_tested(gene_tested);
		}
		String description = params.get("description");
		if (description != null && !description.isEmpty()) {
			GeneStaticDataPojo.setDescription(description);
		}
		String recommendation_high_risk = params
				.get("recommendation_high_risk");
		if (recommendation_high_risk != null
				&& !recommendation_high_risk.trim().isEmpty()) {
			GeneStaticDataPojo
					.setRecommendation_high_risk(recommendation_high_risk);
		}
		String recommendation_medium_risk = params
				.get("recommendation_medium_risk");
		if (recommendation_medium_risk != null
				&& !recommendation_medium_risk.trim().isEmpty()) {
			GeneStaticDataPojo
					.setRecommendation_medium_risk(recommendation_medium_risk);
		}
		String recommendation_low_risk = params.get("recommendation_low_risk");
		if (recommendation_low_risk != null
				&& !recommendation_low_risk.trim().isEmpty()) {
			GeneStaticDataPojo
					.setRecommendation_low_risk(recommendation_low_risk);
		}
		String gene_env = params.get("gene_env");
		if (gene_env != null && !gene_env.trim().isEmpty()) {
			GeneStaticDataPojo.setGene_env(gene_env);
		}
		GeneStaticDataPojo.setModified_date(new Date());
		GeneStaticDataPojo.setCreation_date(new Date());
		CRMUser user = (CRMUser) SecurityContextHolder.getContext()
				.getAuthentication().getPrincipal();
		GeneStaticDataPojo.setCreated_by(user.getUsername());
		GeneStaticDataPojo.setUpdated_by(user.getUsername());
		String summary = params.get("summary");
		if (summary != null && !summary.isEmpty()) {
			GeneStaticDataPojo.setSummary(summary);
		}
		String type = params.get("type");
		if (type != null && !type.isEmpty()) {
			GeneStaticDataPojo.setType(type);
		}
		String priority = params.get("priority");
		if (priority != null && !priority.isEmpty()) {
			GeneStaticDataPojo.setPriority(priority);
		}
		logger.info("GENE : " + GeneStaticDataPojo);
		return GeneStaticDataPojo;
	}

	private Object generateGeneNutriPanelDataObject(Map<String, String> params) {
		logger.info("Gene Record ID : " + params.get("record_id"));

		GeneNutriPanelStaticDataPojo GeneNutriStaticDataPojo = new GeneNutriPanelStaticDataPojo();
		String recordID = params.get("record_id");
		if (recordID != null && !recordID.trim().isEmpty()) {
			GeneNutriStaticDataPojo.setRecord_id(Integer.parseInt(recordID));
		}

		String trait = params.get("trait");
		if (trait != null && !trait.isEmpty()) {
			GeneNutriStaticDataPojo.setTrait(trait);
		}

		String gene_tested = params.get("gene_tested");
		if (gene_tested != null && !gene_tested.isEmpty()) {
			GeneNutriStaticDataPojo.setGene_tested(gene_tested);
		}
		String description = params.get("description");
		if (description != null && !description.isEmpty()) {
			GeneNutriStaticDataPojo.setDescription(description);
		}
		String recommendation_high_risk = params.get("recommendation_high_risk");
		if (recommendation_high_risk != null&& !recommendation_high_risk.trim().isEmpty()) {
			GeneNutriStaticDataPojo.setRecommendation_high_risk(recommendation_high_risk);
		}
		String recommendation_medium_risk = params.get("recommendation_medium_risk");
		if (recommendation_medium_risk != null && !recommendation_medium_risk.trim().isEmpty()) {
			GeneNutriStaticDataPojo.setRecommendation_medium_risk(recommendation_medium_risk);
		}
		String recommendation_low_risk = params.get("recommendation_low_risk");
		if (recommendation_low_risk != null && !recommendation_low_risk.trim().isEmpty()) {
			GeneNutriStaticDataPojo.setRecommendation_low_risk(recommendation_low_risk);
		}

		GeneNutriStaticDataPojo.setModified_date(new Date());
		GeneNutriStaticDataPojo.setCreation_date(new Date());
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		GeneNutriStaticDataPojo.setCreated_by(user.getUsername());
		GeneNutriStaticDataPojo.setUpdated_by(user.getUsername());
		String summary = params.get("summary");
		if (summary != null && !summary.isEmpty()) {
			GeneNutriStaticDataPojo.setSummary(summary);
		}
		String type = params.get("type");
		if (type != null && !type.isEmpty()) {
			GeneNutriStaticDataPojo.setType(type);
		}
		String recommendation_typical_risk = params.get("recommendation_typical_risk");
		if (recommendation_typical_risk != null && !recommendation_typical_risk.trim().isEmpty()) {
			GeneNutriStaticDataPojo.setRecommendation_typical_risk(recommendation_typical_risk);
		}
		String priority = params.get("priority");
		if (priority != null && !priority.isEmpty()) {
			GeneNutriStaticDataPojo.setPriority(priority);
		}

		logger.info("GENE : " + GeneNutriStaticDataPojo);
		return GeneNutriStaticDataPojo;
	}

	@Override
	public List<LeadPriorityPojo> getListOfActiveKeywords() {
		return masterDAO.getListOfActiveKeywords();
	}

	
	@SuppressWarnings("unused")
	private Object generateNutriFolloupMaster(Map<String, String> params) {
		logger.info("Gene Record ID : " + params.get("record_id"));

		GeneNutriFolloupMasterDataPojo nutrifollowup = new GeneNutriFolloupMasterDataPojo();
		String recordID = params.get("record_id");
		if (recordID != null && !recordID.trim().isEmpty()) {
			nutrifollowup.setRecord_id(Integer.parseInt(recordID));
		}

		String trait = params.get("trait");
		if (trait != null && !trait.isEmpty()) {
			nutrifollowup.setTrait(trait);
		}

		String gene_tested = params.get("gene_tested");
		if (gene_tested != null && !gene_tested.isEmpty()) {
			nutrifollowup.setGene_tested(gene_tested);
		}
		String description = params.get("description");
		if (description != null && !description.isEmpty()) {
			nutrifollowup.setDescription(description);
		}
		String recommendation_high_risk = params.get("recommendation_high_risk");
		if (recommendation_high_risk != null && !recommendation_high_risk.trim().isEmpty()) {
			nutrifollowup.setRecommendation_high_risk(recommendation_high_risk);
		}
		String recommendation_medium_risk = params.get("recommendation_medium_risk");
		if (recommendation_medium_risk != null && !recommendation_medium_risk.trim().isEmpty()) {
			nutrifollowup.setRecommendation_medium_risk(recommendation_medium_risk);
		}
		String recommendation_low_risk = params.get("recommendation_low_risk");
		if (recommendation_low_risk != null && !recommendation_low_risk.trim().isEmpty()) {
			nutrifollowup.setRecommendation_low_risk(recommendation_low_risk);
		}

		nutrifollowup.setModified_date(new Date());

		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		nutrifollowup.setUpdated_by(user.getUsername());
		String summary = params.get("summary");
		if (summary != null && !summary.isEmpty()) {
			nutrifollowup.setSummary(summary);
		}
		String type = params.get("type");
		if (type != null && !type.isEmpty()) {
			nutrifollowup.setType(type);
		}
		String recommendation_typical_risk = params.get("recommendation_typical_risk");
		if (recommendation_typical_risk != null && !recommendation_typical_risk.trim().isEmpty()) {
			nutrifollowup.setRecommendation_typical_risk(recommendation_typical_risk);
		}
		String priority = params.get("priority");
		if (priority != null && !priority.isEmpty()) {
			nutrifollowup.setPriority(priority);
		}

		logger.info("GENE : " + nutrifollowup);
		return nutrifollowup;

	}

	private Object generateHealthFolloupMaster(Map<String, String> params) {
		logger.info("Gene Record ID : " + params.get("record_id"));

		GeneHealthFollowupDataPojo healthfollowup = new GeneHealthFollowupDataPojo();
		String record_id = params.get("record_id");
		if (record_id != null && !record_id.trim().isEmpty()) {
			healthfollowup.setRecord_id(Integer.parseInt(record_id));
		}

		String disease = params.get("disease");
		if (disease != null && !disease.isEmpty()) {
			healthfollowup.setDisease(disease);
		}

		String gene_tested = params.get("gene_tested");
		if (gene_tested != null && !gene_tested.isEmpty()) {
			healthfollowup.setGene_tested(gene_tested);
		}
		String description = params.get("description");
		if (description != null && !description.isEmpty()) {
			healthfollowup.setDescription(description);
		}
		String recommendation_high_risk = params.get("recommendation_high_risk");
		if (recommendation_high_risk != null && !recommendation_high_risk.trim().isEmpty()) {
			healthfollowup.setRecommendation_high_risk(recommendation_high_risk);
		}
		String recommendation_medium_risk = params.get("recommendation_medium_risk");
		if (recommendation_medium_risk != null && !recommendation_medium_risk.trim().isEmpty()) {
			healthfollowup.setRecommendation_medium_risk(recommendation_medium_risk);
		}
		String recommendation_low_risk = params.get("recommendation_low_risk");
		if (recommendation_low_risk != null&& !recommendation_low_risk.trim().isEmpty()) {
			healthfollowup.setRecommendation_low_risk(recommendation_low_risk);
		}
		String gene_env = params.get("gene_env");
		if (gene_env != null && !gene_env.trim().isEmpty()) {
			healthfollowup.setGene_env(gene_env);
		}
		healthfollowup.setModified_date(new Date());

		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		healthfollowup.setUpdated_by(user.getUsername());
		String summary = params.get("summary");
		if (summary != null && !summary.isEmpty()) {
			healthfollowup.setSummary(summary);
		}
		String type = params.get("type");
		if (type != null && !type.isEmpty()) {
			healthfollowup.setType(type);
		}
		String priority = params.get("priority");
		if (priority != null && !priority.isEmpty()) {
			healthfollowup.setPriority(priority);
		}
		logger.info("GENE : " + healthfollowup);
		return healthfollowup;
	}

	
		private Object generateCounselingSummaryMaster(Map<String, String> params) {
			logger.info("Gene Record ID : " + params.get("record_id"));

			GeneCounselingSummaryStaticDataPojo GeneCounselingStaticDataPojo = new GeneCounselingSummaryStaticDataPojo();
			String record_id = params.get("record_id");
			if (record_id != null && !record_id.trim().isEmpty()) {
				GeneCounselingStaticDataPojo.setRecord_id(Integer.parseInt(record_id));
			}
			String REPORT_VERSION = params.get("REPORT_VERSION");
			if (REPORT_VERSION != null && !REPORT_VERSION.isEmpty()) {
				GeneCounselingStaticDataPojo.setREPORT_VERSION(REPORT_VERSION);
			}
			
			String GENDER = params.get("GENDER");
			if (GENDER != null && !GENDER.isEmpty()) {
				GeneCounselingStaticDataPojo.setGENDER(GENDER);
			}

			String disease = params.get("disease");
			if (disease != null && !disease.isEmpty()) {
				GeneCounselingStaticDataPojo.setDisease(disease);
			}
			String priority = params.get("priority");
			if (priority != null && !priority.isEmpty()) {
				GeneCounselingStaticDataPojo.setPriority(priority);
			}
			
			String associated_risk_factors = params.get("associated_risk_factors");
			if (associated_risk_factors != null&& !associated_risk_factors.trim().isEmpty()) {
				GeneCounselingStaticDataPojo.setAssociated_risk_factors(associated_risk_factors);
			}
			String survelliance_strategey = params.get("survelliance_strategey");
			if (survelliance_strategey != null && !survelliance_strategey.trim().isEmpty()) {
				GeneCounselingStaticDataPojo.setSurvelliance_strategey(survelliance_strategey);
			}
			GeneCounselingStaticDataPojo.setModified_date(new Date());
			GeneCounselingStaticDataPojo.setCreation_date(new Date());
			CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			GeneCounselingStaticDataPojo.setCreated_by(user.getUsername());
			GeneCounselingStaticDataPojo.setUpdated_by(user.getUsername());
			
			
			logger.info("GENE : " + GeneCounselingStaticDataPojo);
			return GeneCounselingStaticDataPojo;
	}
		
		private Object generateCounselingSummaryMasterFolloupMaster(Map<String, String> params) {
			logger.info("Gene Record ID : " + params.get("record_id"));

			GeneCounselingSummaryFollowupDataPojo GeneCounselingFollowupDataPojo = new GeneCounselingSummaryFollowupDataPojo();
			String record_id = params.get("record_id");
			if (record_id != null && !record_id.trim().isEmpty()) {
				GeneCounselingFollowupDataPojo.setRecord_id(Integer.parseInt(record_id));
			}

			String REPORT_VERSION = params.get("REPORT_VERSION");
			if (REPORT_VERSION != null && !REPORT_VERSION.isEmpty()) {
				GeneCounselingFollowupDataPojo.setREPORT_VERSION(REPORT_VERSION);
			}
			
			String GENDER = params.get("GENDER");
			if (GENDER != null && !GENDER.isEmpty()) {
				GeneCounselingFollowupDataPojo.setGENDER(GENDER);
			}
			
			String disease = params.get("disease");
			if (disease != null && !disease.isEmpty()) {
				GeneCounselingFollowupDataPojo.setDisease(disease);
			}
			String priority = params.get("priority");
			if (priority != null && !priority.isEmpty()) {
				GeneCounselingFollowupDataPojo.setPriority(priority);
			}
			
			String associated_risk_factors = params.get("associated_risk_factors");
			if (associated_risk_factors != null&& !associated_risk_factors.trim().isEmpty()) {
				GeneCounselingFollowupDataPojo.setAssociated_risk_factors(associated_risk_factors);
			}
			String survelliance_strategey = params.get("survelliance_strategey");
			if (survelliance_strategey != null && !survelliance_strategey.trim().isEmpty()) {
				GeneCounselingFollowupDataPojo.setSurvelliance_strategey(survelliance_strategey);
			}
			GeneCounselingFollowupDataPojo.setModified_date(new Date());
			CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			GeneCounselingFollowupDataPojo.setUpdated_by(user.getUsername());
			
			
			logger.info("GENE : " + GeneCounselingFollowupDataPojo);
			return GeneCounselingFollowupDataPojo;
		}

		

		@Override
		public String checkSummaryReportExistence(String beneficary_id) {
			return masterDAO.checkSummaryReportExistence(beneficary_id);
		}

		

		private Object generateIhpRelationMaster(Map<String, String> params) {
			logger.info("Record ID : " + params.get("recordID"));

			Relation relation = new Relation();
			logger.info("relation : " + params.get("relation"));
			logger.info("enabled: " + params.get("enabled"));

			if (params.get("recordID") != null && !params.get("recordID").isEmpty()) {
				relation.setRecordid(Integer.parseInt(params.get("recordID")));
			} 
			String relationName = params.get("relation");
			if (relationName != null && !relationName.isEmpty()) {
				relation.setRelation(relationName);
			}

			if (params.get("enabled") != null && !params.get("enabled").isEmpty()) {
				relation.setEnabled("1".equals(params.get("enabled")));
			}
			
			if (params.get("department") != null && !params.get("department").isEmpty()) {
				relation.setDepartment( params.get("department") );
			}
			relation.setModified_date(new Date());
			relation.setCreation_date(new Date());
			CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			relation.setCreated_by(user.getUsername());
			relation.setUpdated_by(user.getUsername());
			logger.info("relation : " + relation);
			return relation;
		}

		@Override
		public List<Relation> listRelationObjects() {

		  CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	      String department = "";
	      if(!user.getUsername().equalsIgnoreCase("admin"))
	      {
	      	department = user.getDepartment();
	      }
			return masterDAO.listRelationObjects( department );
		}
	@Override
	public List<GeneNutriCurationcDataPojo> getGeneNutriCurationcData() {
		return masterDAO.getGeneNutriCurationcData();
	}
	
	@Override
	public List<GeneHealthCurationcDataPojo> getGeneHealthCurationcData() {
		return masterDAO.getGeneHealthCurationcData();
	}
	
	private Object generateGeneHealthCurationMaster(Map<String, String> params) {
		logger.info("Gene Record ID : " + params.get("record_id"));

		GeneHealthCurationcDataPojo geneHealthCurationcDataPojo = new GeneHealthCurationcDataPojo();
		String record_id = params.get("record_id");
		if (record_id != null && !record_id.trim().isEmpty()) {
			geneHealthCurationcDataPojo.setRecord_id(Integer.parseInt(record_id));
		}

		String rsid = params.get("rsid");
		if (rsid != null && !rsid.isEmpty()) {
			geneHealthCurationcDataPojo.setRsid(rsid);
		}

		String phenotype = params.get("phenotype");
		if (phenotype != null && !phenotype.isEmpty()) {
			geneHealthCurationcDataPojo.setPhenotype(phenotype);
		}

		String genotype = params.get("genotype");
		if (genotype != null && !genotype.isEmpty()) {
			geneHealthCurationcDataPojo.setGenotype(Integer.parseInt(genotype));
		}
		String gene = params.get("gene");
		if (gene != null && !gene.isEmpty()) {
			geneHealthCurationcDataPojo.setGene(gene);
		}
		String p_value = params.get("p_value");
		if (p_value != null && !p_value.trim().isEmpty()) {
			geneHealthCurationcDataPojo.setP_value(p_value);
		}
		String risk_allele_maf = params.get("risk_allele_maf");
		if (risk_allele_maf != null && !risk_allele_maf.trim().isEmpty()) {
			geneHealthCurationcDataPojo.setRisk_allele_maf(risk_allele_maf);
		}

		String ci_interval = params.get("ci_interval");
		if (ci_interval != null && !ci_interval.trim().isEmpty()) {
			geneHealthCurationcDataPojo.setCi_interval(ci_interval);
		}

		String gene_synonyms = params.get("gene_synonyms");
		if (gene_synonyms != null && !gene_synonyms.trim().isEmpty()) {
			geneHealthCurationcDataPojo.setGene_synonyms(gene_synonyms);
		}
		String chromosome_position = params.get("chromosome_position");
		if (chromosome_position != null && !chromosome_position.trim().isEmpty()) {
			geneHealthCurationcDataPojo.setChromosome_position(chromosome_position);
		}
		String cases = params.get("cases");
		if (cases != null && !cases.trim().isEmpty()) {
			geneHealthCurationcDataPojo.setCases(Integer.parseInt(cases));
		}
		String controls = params.get("controls");
		if (controls != null && !controls.trim().isEmpty()) {
			geneHealthCurationcDataPojo.setControls(Integer.parseInt(controls));
		}
		String population_ethencity = params.get("population_ethencity");
		if (population_ethencity != null && !population_ethencity.trim().isEmpty()) {
			geneHealthCurationcDataPojo.setPopulation_ethencity(population_ethencity);
		}
		String geno_type_cases = params.get("geno_type_cases");
		if (geno_type_cases != null && !geno_type_cases.trim().isEmpty()) {
			geneHealthCurationcDataPojo.setGeno_type_cases(geno_type_cases);
		}
		String pmid = params.get("pmid");
		if (pmid != null && !pmid.trim().isEmpty()) {
			geneHealthCurationcDataPojo.setPmid(pmid);
		}
		String ref_citation = params.get("ref_citation");
		if (ref_citation != null && !ref_citation.trim().isEmpty()) {
			geneHealthCurationcDataPojo.setRef_citation(ref_citation);
		}
		String inference = params.get("inference");
		if (inference != null && !inference.trim().isEmpty()) {
			geneHealthCurationcDataPojo.setInference(inference);
		}
		String journal = params.get("journal");
		if (journal != null && !journal.trim().isEmpty()) {
			geneHealthCurationcDataPojo.setJournal(journal);
		}
		String comments = params.get("comments");
		if (comments != null && !comments.trim().isEmpty()) {
			geneHealthCurationcDataPojo.setComments(comments);
		}
		String curated_by = params.get("curated_by");
		if (curated_by != null && !curated_by.trim().isEmpty()) {
			geneHealthCurationcDataPojo.setCurated_by(curated_by);
		}
		String current_date = params.get("current_date");
		DateFormat df = new SimpleDateFormat("dd-MM-yyyy");
		Date d1;
		try {
			d1 = df.parse(current_date);
			geneHealthCurationcDataPojo.setCurrent_date(d1);
		} catch (ParseException e) {
			e.printStackTrace();
		}

		String qc_one = params.get("qc_one");
		if (qc_one != null && !qc_one.trim().isEmpty()) {
			geneHealthCurationcDataPojo.setQc_one(qc_one);
		}
		String first_comment = params.get("first_comment");
		if (first_comment != null && !first_comment.trim().isEmpty()) {
			geneHealthCurationcDataPojo.setFirst_comment(first_comment);
		}
		String qc_two = params.get("qc_two");
		if (qc_two != null && !qc_two.trim().isEmpty()) {
			geneHealthCurationcDataPojo.setQc_two(qc_two);
		}
		String second_comment = params.get("second_comment");
		if (second_comment != null && !second_comment.trim().isEmpty()) {
			geneHealthCurationcDataPojo.setSecond_comment(second_comment);
		}
		String approved_by = params.get("approved_by");
		if (approved_by != null && !approved_by.trim().isEmpty()) {
			geneHealthCurationcDataPojo.setApproved_by(approved_by);
		}

		String approved_date = params.get("approved_date");
		DateFormat df2 = new SimpleDateFormat("dd-MM-yyyy");
		Date d2;
		try {
			d2 = df2.parse(approved_date);
			geneHealthCurationcDataPojo.setApproved_date(d2);
		} catch (ParseException e) {
			e.printStackTrace();
		}

		logger.info("GeneHealthCurationcDataPojo : " + geneHealthCurationcDataPojo);
		return geneHealthCurationcDataPojo;
	}

	private Object generateGeneNutriCurationMaster(Map<String, String> params) {
		logger.info("Gene Record ID : " + params.get("record_id"));

		GeneNutriCurationcDataPojo geneNutriCurationcDataPojo = new GeneNutriCurationcDataPojo();
		String record_id = params.get("record_id");
		if (record_id != null && !record_id.trim().isEmpty()) {
			geneNutriCurationcDataPojo.setRecord_id(Integer.parseInt(record_id));
		}

		String rsid = params.get("rsid");
		if (rsid != null && !rsid.isEmpty()) {
			geneNutriCurationcDataPojo.setRsid(rsid);
		}

		String phenotype = params.get("phenotype");
		if (phenotype != null && !phenotype.isEmpty()) {
			geneNutriCurationcDataPojo.setPhenotype(phenotype);
		}

		String genotype = params.get("genotype");
		if (genotype != null && !genotype.isEmpty()) {
			geneNutriCurationcDataPojo.setGenotype(genotype);
		}
		String gene = params.get("gene");
		if (gene != null && !gene.isEmpty()) {
			geneNutriCurationcDataPojo.setGene(gene);
		}
		String outcome = params.get("outcome");
		if (outcome != null && !outcome.trim().isEmpty()) {
			geneNutriCurationcDataPojo.setOutcome(outcome);
		}
		String your_results = params.get("your_results");
		if (your_results != null && !your_results.trim().isEmpty()) {
			geneNutriCurationcDataPojo.setYour_results(your_results);
		}
		String category = params.get("category");
		if (category != null && !category.trim().isEmpty()) {
			geneNutriCurationcDataPojo.setCategory(category);
		}
		String inference = params.get("inference");
		if (inference != null && !inference.trim().isEmpty()) {
			geneNutriCurationcDataPojo.setInference(inference);
		}
		String reference = params.get("reference");
		if (reference != null && !reference.trim().isEmpty()) {
			geneNutriCurationcDataPojo.setReference(reference);
		}
		String journal = params.get("journal");
		if (journal != null && !journal.trim().isEmpty()) {
			geneNutriCurationcDataPojo.setJournal(journal);
		}
		String comments = params.get("comments");
		if (comments != null && !comments.trim().isEmpty()) {
			geneNutriCurationcDataPojo.setComments(comments);
		}
		String curated_by = params.get("curated_by");
		if (curated_by != null && !curated_by.trim().isEmpty()) {
			geneNutriCurationcDataPojo.setCurated_by(curated_by);
		}
		String qc_one = params.get("qc_one");
		if (qc_one != null && !qc_one.trim().isEmpty()) {
			geneNutriCurationcDataPojo.setQc_one(qc_one);
		}
		String coment_one = params.get("coment_one");
		if (coment_one != null && !coment_one.trim().isEmpty()) {
			geneNutriCurationcDataPojo.setComent_one(coment_one);
		}
		String qc_two = params.get("qc_two");
		if (qc_two != null && !qc_two.trim().isEmpty()) {
			geneNutriCurationcDataPojo.setQc_two(qc_two);
		}
		String coment_two = params.get("coment_two");
		if (coment_two != null && !coment_two.trim().isEmpty()) {
			geneNutriCurationcDataPojo.setComent_two(coment_two);
		}
		String approved_by = params.get("approved_by");
		if (approved_by != null && !approved_by.trim().isEmpty()) {
			geneNutriCurationcDataPojo.setApproved_by(approved_by);
		}
		String approved_date = params.get("approved_date");
		DateFormat df = new SimpleDateFormat("dd-MM-yyyy");
		Date d1;
		try {
			d1 = df.parse(approved_date);
			geneNutriCurationcDataPojo.setApproved_date(d1);
		} catch (ParseException e) {
			e.printStackTrace();
		}

		String current_date = params.get("current_date");
		DateFormat df2 = new SimpleDateFormat("dd-MM-yyyy");
		Date d2;
		try {
			d2 = df2.parse(current_date);
			geneNutriCurationcDataPojo.setCurrent_date(d2);
		} catch (ParseException e) {
			e.printStackTrace();
		}

		logger.info("GeneNutrationCurationcDataPojo : " + geneNutriCurationcDataPojo);
		return geneNutriCurationcDataPojo;

}

	private Object generateFoodSourcesMaster(Map<String, String> params) {
		
			GeneFoodSourcesStaticDataPojo foodSourcesfollowup = new GeneFoodSourcesStaticDataPojo();
			String recordID = params.get("record_id");
			if (recordID != null && !recordID.trim().isEmpty()) {
				foodSourcesfollowup.setRecord_id(Integer.parseInt(recordID));
			}

			String sourcename = params.get("sourcename");
			if (sourcename != null && !sourcename.isEmpty()) {
				foodSourcesfollowup.setSourcename(sourcename);
			}

			String quantity = params.get("quantity");
			if (quantity != null && !quantity.isEmpty()) {
				foodSourcesfollowup.setQuantity(quantity);
			}
			String category = params.get("category");
			if (category != null && !category.isEmpty()) {
				foodSourcesfollowup.setCategory(category);
			}
			String subpriority = params.get("subpriority");
			if (subpriority != null && !subpriority.trim().isEmpty()) {
				foodSourcesfollowup.setSubpriority(subpriority);
			}
			String src = params.get("src");
			if (src != null && !src.trim().isEmpty()) {
				foodSourcesfollowup.setSrc(src);
			}
			String priority = params.get("priority");
			if (priority != null && !priority.trim().isEmpty()) {
				foodSourcesfollowup.setPriority(priority);
			}
					
			logger.info("GENE : " + foodSourcesfollowup);
			return foodSourcesfollowup;

		}
		
		@SuppressWarnings("unused")
		private Object generateHindiRefFolloupMaster(Map<String, String> params) {
			logger.info("Gene Record ID : " + params.get("record_id"));

			GeneHindiRefStaticDataPojo hindiReffollowup = new GeneHindiRefStaticDataPojo();
			String recordID = params.get("record_id");
			if (recordID != null && !recordID.trim().isEmpty()) {
				hindiReffollowup.setRecord_id(Integer.parseInt(recordID));
			}

			String term_in_report = params.get("term_in_report");
			if (term_in_report != null && !term_in_report.isEmpty()) {
				hindiReffollowup.setTerm_in_report(term_in_report);
			}

			String common_name = params.get("common_name");
			if (common_name != null && !common_name.isEmpty()) {
				hindiReffollowup.setCommon_name(common_name);
			}
			String priority = params.get("priority");
			if (priority != null && !priority.trim().isEmpty()) {
				hindiReffollowup.setPriority(priority);
			}
					
			logger.info("GENE : " + hindiReffollowup);
			return hindiReffollowup;

		}

		@SuppressWarnings("unused")
		private Object generateGlossaryFolloupMaster(Map<String, String> params) {
			logger.info("Gene Record ID : " + params.get("record_id"));

			GeneGlossaryStaticDataPojo glossaryfollowup = new GeneGlossaryStaticDataPojo();
			String recordID = params.get("record_id");
			if (recordID != null && !recordID.trim().isEmpty()) {
				glossaryfollowup.setRecord_id(Integer.parseInt(recordID));
			}

			String term = params.get("term");
			if (term != null && !term.isEmpty()) {
				glossaryfollowup.setTerm(term);
			}

			String term_desc = params.get("term_desc");
			if (term_desc != null && !term_desc.isEmpty()) {
				glossaryfollowup.setTerm_desc(term_desc);
			}
			
			String priority = params.get("priority");
			if (priority != null && !priority.trim().isEmpty()) {
				glossaryfollowup.setPriority(priority);
			}
					
			logger.info("GENE : " + glossaryfollowup);
			return glossaryfollowup;

		}
	private IhpAutomationMobileNo generate_Ihp_Automation_Mobile_No_Object(Map<String, String> params) {
		logger.info("Record ID : " + params.get("recordID"));

		IhpAutomationMobileNo automation_Mobile_No = new IhpAutomationMobileNo();
		logger.info("sourceThrough : " + params.get("contactno"));
		logger.info("enabled: " + params.get("enabled"));

		if (params.get("recordID") != null && !params.get("recordID").isEmpty()) {
			automation_Mobile_No.setRecordid(Integer.parseInt(params.get("recordID")));
		} else {
			automation_Mobile_No.setCreationDate(new Date());
		}

		String contactno = params.get("contactno");
		if (contactno != null && !contactno.isEmpty()) {
			automation_Mobile_No.setContactno(contactno.substring(0, 1).toUpperCase() + contactno.substring(1));
		}

		if (params.get("enabled") != null && !params.get("enabled").isEmpty()) {
			automation_Mobile_No.setEnable("1".equals(params.get("enabled")));
		}

		automation_Mobile_No.setCreationDate(new Date());
		automation_Mobile_No.setModifiedDate(new Date());

		logger.info("Number list : " + automation_Mobile_No);
		return automation_Mobile_No;
	}
	
		public List<IhpAutomationMobileNo> getAutomationMobileNo() {
		return masterDAO.getAutomationMobileNo();
	}
		private EmployeeUserMappingTab generateUserMappingTab(Map<String, String> params) {
			EmployeeUserMappingTab employeeUserMappingTab = new EmployeeUserMappingTab();
			String RecordId = params.get("recordID");
			String RecordId2 = params.get("RECORD_ID");
			if (RecordId != null && !RecordId.trim().isEmpty()) {
				employeeUserMappingTab.setRecordID(Integer.parseInt(params.get("recordID")));
			} else {
				employeeUserMappingTab.setCREATION_DATE(new Date());
			}
			String DEPARTMENT = params.get("DEPARTMENT");
			if (DEPARTMENT != null && !DEPARTMENT.trim().isEmpty()){
				employeeUserMappingTab.setDEPARTMENT(DEPARTMENT);
			}
			String SUB_DEPARTMENT = params.get("SUB_DEPARTMENT");
			if(SUB_DEPARTMENT.equals("Testing"))
			{
				//employeeUserMappingTab.setFLAG(1);
			}
			else{
				//employeeUserMappingTab.setFLAG(0);
			}
			if (SUB_DEPARTMENT != null && !SUB_DEPARTMENT.trim().isEmpty()){
				employeeUserMappingTab.setSUB_DEPARTMENT(SUB_DEPARTMENT);
			}
			String USERNAME = params.get("USERNAME");
			if (USERNAME != null && !USERNAME.trim().isEmpty()){
				employeeUserMappingTab.setUSERNAME(USERNAME);
			}
			String DEPTCOMBINATION = params.get("DEPTCOMBINATION");
			if (DEPTCOMBINATION != null && !DEPTCOMBINATION.trim().isEmpty()){
				employeeUserMappingTab.setDEPTCOMBINATION(DEPTCOMBINATION);
			}
			/*
			 * String UPDATED_BY = params.get("UPDATED_BY"); if (UPDATED_BY != null &&
			 * !UPDATED_BY.trim().isEmpty()){
			 * employeeUserMappingTab.setUPDATED_BY(UPDATED_BY); }
			 */
			CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			//employeeUserMappingTab.setCreated_by(user.getUsername());
			employeeUserMappingTab.setUPDATED_BY(user.getUsername());
			
			if (params.get("ENABLE") != null && !params.get("ENABLE").isEmpty()) {
				employeeUserMappingTab.setENABLE("1".equals(params.get("ENABLE")));
			}

			employeeUserMappingTab.setCREATION_DATE(new Date());
			employeeUserMappingTab.setMODIFIED_DATE(new Date());
			
			return employeeUserMappingTab;
		}

		private EmployeeSuperProjectAndProjectTab generateSuperProjectAndProjectTab(Map<String, String> params) {
			EmployeeSuperProjectAndProjectTab employeeSuperProjectAndProjectTab = new EmployeeSuperProjectAndProjectTab();
			String RecordId = params.get("recordID");
			if (RecordId != null && !RecordId.trim().isEmpty()) {
				employeeSuperProjectAndProjectTab.setRecordID(Integer.parseInt(params.get("recordID")));
			} else {
				employeeSuperProjectAndProjectTab.setCREATION_DATE(new Date());
			}
			String SUPER_PROJECT = params.get("SUPER_PROJECT");
			if (SUPER_PROJECT != null && !SUPER_PROJECT.trim().isEmpty()){
				employeeSuperProjectAndProjectTab.setSUPER_PROJECT(SUPER_PROJECT);
			}
			String PROJECT = params.get("PROJECT");
			if (PROJECT != null && !PROJECT.trim().isEmpty()){
				employeeSuperProjectAndProjectTab.setPROJECT(PROJECT);
			}
			
			String PROJECT_TYPE = params.get("PROJECT_TYPE");
			if (PROJECT_TYPE != null && !PROJECT_TYPE.trim().isEmpty()){
				employeeSuperProjectAndProjectTab.setPROJECT_TYPE(PROJECT_TYPE);
			}
			String DEPARTMENT = params.get("DEPARTMENT");
			if (DEPARTMENT != null && !DEPARTMENT.trim().isEmpty()){
				employeeSuperProjectAndProjectTab.setDEPARTMENT(DEPARTMENT);
			}
			String SUB_DEPARTMENT = params.get("SUB_DEPARTMENT");
			if (SUB_DEPARTMENT != null && !SUB_DEPARTMENT.trim().isEmpty()){
				employeeSuperProjectAndProjectTab.setSUB_DEPARTMENT(SUB_DEPARTMENT);
			}
			
			/*
			 * String UPDATED_BY = params.get("UPDATED_BY"); if (UPDATED_BY != null &&
			 * !UPDATED_BY.trim().isEmpty()){
			 * employeeSuperProjectAndProjectTab.setUPDATED_BY(UPDATED_BY); }
			 */
			
			CRMUser user = (CRMUser)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			//employeeUserMappingTab.setCreated_by(user.getUsername());
			employeeSuperProjectAndProjectTab.setUPDATED_BY(user.getUsername());
			
		    
			if (params.get("ENABLE") != null && !params.get("ENABLE").isEmpty()) {
				employeeSuperProjectAndProjectTab.setENABLE("1".equals(params.get("ENABLE")));
			}
		
			employeeSuperProjectAndProjectTab.setCREATION_DATE(new Date());
			employeeSuperProjectAndProjectTab.setMODIFIED_DATE(new Date());
			
			return employeeSuperProjectAndProjectTab;
		}

		@Override
		public List<EmployeeUserMappingTab> getUserMappingTab() {
			// TODO Auto-generated method stub
			return masterDAO.getUserMappingTab();
		}

		@Override
		public List<EmployeeSuperProjectAndProjectTab> getSuperProjectAndProjectTab() {
			// TODO Auto-generated method stub
			return masterDAO.getSuperProjectAndProjectTab();
		}
		private Object generateSumAutoObject(Map<String, String> params) {
			logger.info("Gene Record ID : " + params.get("record_id"));

			GeneSummaryAutoMasterDataPojo GeneSummaryAutoDataPojo = new GeneSummaryAutoMasterDataPojo();
			String record_id = params.get("record_id");
			if (record_id != null && !record_id.trim().isEmpty()) {
				GeneSummaryAutoDataPojo.setRecord_id(Integer.parseInt(record_id));
			}

			String trait = params.get("trait");
			if (trait != null && !trait.isEmpty()) {
				GeneSummaryAutoDataPojo.setTraits(trait);
			}

			String outcome = params.get("outcome");
			if (outcome != null && !outcome.isEmpty()) {
				GeneSummaryAutoDataPojo.setOutcome(outcome);
			}
			String result = params.get("result");
			if (result != null && !result.isEmpty()) {
				GeneSummaryAutoDataPojo.setResult(result);
			}
			String combination_code = params.get("combination_code");
			if (combination_code != null && !combination_code.trim().isEmpty()) {
				GeneSummaryAutoDataPojo.setCombination_code(combination_code);
			}
			String comb_code_details = params.get("comb_code_details");
			if (comb_code_details != null && !comb_code_details.trim().isEmpty()) {
				GeneSummaryAutoDataPojo.setComb_code_details(comb_code_details);
			}
			String bmi_normal = params.get("bmi_normal");
			if (bmi_normal != null && ! bmi_normal.trim().isEmpty()) {
				GeneSummaryAutoDataPojo.setBmi_normal(bmi_normal);
			}
			String bmi_overweight = params.get("bmi_overweight");
			if (bmi_overweight != null && !bmi_overweight.trim().isEmpty()) {
				GeneSummaryAutoDataPojo.setBmi_overweight(bmi_overweight);
			}
			String bmi_obese = params.get("bmi_obese");
			if (bmi_obese != null && !bmi_obese.isEmpty()) {
				GeneSummaryAutoDataPojo.setBmi_obese(bmi_obese);
			}
			String bmi_underweight = params.get("bmi_underweight");
			if (bmi_underweight != null && !bmi_underweight.isEmpty()) {
				GeneSummaryAutoDataPojo.setBmi_underweight(bmi_underweight);
			}
			String children_group = params.get("children_group");
			if (children_group != null && !children_group.isEmpty()) {
				GeneSummaryAutoDataPojo.setChildren_group(children_group);
			}
			String teenagers = params.get("teenagers");
			if (teenagers != null && !teenagers.isEmpty()) {
				GeneSummaryAutoDataPojo.setTeenagers(teenagers);
			}
			String priority = params.get("priority");
			if (priority != null && !priority.isEmpty()) {
	
				GeneSummaryAutoDataPojo.setPriority(Integer.parseInt(priority));
				
			}
			String report_version = params.get("report_version");
			if (report_version != null && !report_version.isEmpty()) {
				GeneSummaryAutoDataPojo.setReport_version(report_version);
			}
			GeneSummaryAutoDataPojo.setModified_date(new Date());
			GeneSummaryAutoDataPojo.setCreation_date(new Date());
			CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			GeneSummaryAutoDataPojo.setCreated_by(user.getUsername());
			GeneSummaryAutoDataPojo.setUpdated_by(user.getUsername());
			
			logger.info("GENE : " + GeneSummaryAutoDataPojo);
			return GeneSummaryAutoDataPojo;
		}
		

}