package com.indus.source.dao;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.log4j.Logger;
import org.hibernate.Criteria;
import org.hibernate.Hibernate;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.transform.Transformers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import com.indus.security.CRMUser;
import com.indus.source.form.EmployeeDSRMaster;
import com.indus.source.form.EmployeeSprintMaster;
import com.indus.source.form.EmployeeSprintSchedular;
import com.indus.source.form.EmployeeSuperProjectAndProjectTab;
import com.indus.source.form.EmployeeUserMappingTab;

@Repository
public class EmployeeMgmtDAOImpl implements EmployeeMgmtDAO {
	@Autowired
	private SessionFactory sessionFactory;
	private int aa;
	static final Logger logger = Logger.getLogger(EmployeeMgmtDAOImpl.class);

	@Override
	public List<EmployeeDSRMaster> getEmployeesList(String startdate, String enddate, String callername) {
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(1600);
		query.append(
				"select RECORD_ID,DEPARTMENT,SUB_DEPARTMENT,PROJECT,TYPE,SUB_TASK,PRIORITY,STATUS,STATUS_PERCENTAGE,STARTDATE,DELIVARYDATE,ENDDATE,ESTIMATED_HRS,SPENT_HRS,STARTDATES,DELIVARYDATES,ENDDATES from IHP_EMP_DSR_MST");
		Query sql = session.createSQLQuery(query.toString()).addScalar("RECORD_ID", Hibernate.INTEGER)
				.addScalar("DEPARTMENT", Hibernate.STRING).addScalar("SUB_DEPARTMENT", Hibernate.STRING)
				.addScalar("PROJECT", Hibernate.STRING).addScalar("TYPE", Hibernate.STRING)
				.addScalar("SUB_TASK", Hibernate.STRING).addScalar("PRIORITY", Hibernate.STRING)
				.addScalar("STATUS", Hibernate.STRING).addScalar("STATUS_PERCENTAGE", Hibernate.STRING)
				.addScalar("STARTDATE").addScalar("query", Hibernate.STRING).addScalar("DELIVARYDATE", Hibernate.STRING)
				.addScalar("ENDDATE", Hibernate.STRING).addScalar("ESTIMATED_HRS", Hibernate.STRING)
				.addScalar("SPENT_HRS", Hibernate.STRING).addScalar("STARTDATES").addScalar("query", Hibernate.DATE).addScalar("DELIVARYDATES", Hibernate.DATE)
				.addScalar("ENDDATES", Hibernate.DATE)
				.setResultTransformer(Transformers.aliasToBean(EmployeeDSRMaster.class));
		sql.setFetchSize(50);
		@SuppressWarnings("unchecked")
		List<EmployeeDSRMaster> query1 = (List<EmployeeDSRMaster>) sql.list();
		session.close();
		return query1;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<String> getEmployeeDSRProjectList() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query Sql = session.createSQLQuery("select distinct PROJECT from IHP_EMP_DSR_MASTER");
		@SuppressWarnings("rawtypes")
		List list = Sql.list();
		tx.commit();
		session.close();
		return list;
	}

	@SuppressWarnings("unchecked")
	@Override
	public String getEmployeeDSRDeptList() {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String Dept = user.getDepartment();
		return Dept;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<String> getEmployeeDSRSubDeptList() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query Sql = session.createSQLQuery("select distinct SUB_DEPARTMENT from IHP_EMP_DSR_MASTER");
		@SuppressWarnings("rawtypes")
		List subDeptList = Sql.list();
		tx.commit();
		session.close();
		return subDeptList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<String> getEmployeeDSRTypeList() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String Dept = user.getDepartment();
		String userName = user.getUsername();
		Query Sql = session.createSQLQuery("select distinct TYPE from IHP_EMP_DSR_MASTER where DEPARTMENT = '"+Dept+"' ");
		@SuppressWarnings("rawtypes")
		List typeList = Sql.list();
		tx.commit();
		session.close();
		return typeList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<String> getEmployeeDSRStatusPerList() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query Sql = session.createSQLQuery("select STATUS_PERCENTAGE from IHP_EMP_DSR_MST_STATUS_PER");
		@SuppressWarnings("rawtypes")
		List statusPerList = Sql.list();
		tx.commit();
		session.close();
		return statusPerList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<EmployeeDSRMaster> getOnloadEmployeeList() {
		List<EmployeeDSRMaster> employeeInfo = null;
		Session session = sessionFactory.openSession();
		EmployeeDSRMaster employeeDSRMaster = new EmployeeDSRMaster();
		String subDept = employeeDSRMaster.getSUB_DEPARTMENT();
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String Dept = user.getDepartment();
		String userName = user.getUsername();
		Query Sql = session.createSQLQuery("select DESIGNATION from IHP_EMPLOYEEPROFILE where EMP_USERNAME='" + userName
				+ "' AND DEPARTMENT='" + Dept + "'");
		@SuppressWarnings("rawtypes")
		List designation = Sql.list();
		Object desg = designation.get(0);
		Query SqlUname = session
				.createSQLQuery("select SUB_DEPARTMENT from IHP_EMP_DSR_USER_MAP where USERNAME='" + userName + "'");
		@SuppressWarnings("rawtypes")
		List empSubDept = SqlUname.list();
		Object deptsubdept = empSubDept.get(0);
		Query Sqlcombo = session
				.createSQLQuery("select DEPTCOMBINATION from IHP_EMP_DSR_USER_MAP where USERNAME='" + userName + "'");
		@SuppressWarnings("rawtypes")
		List empcombo = Sqlcombo.list();
		Object combo = empcombo.get(0);
		String dmDesignCombo = combo.toString();

		Query scheRecId = session.createSQLQuery("SELECT MAX(RECORD_ID)FROM IHP_EMP_SPRINT_SCHEDULAR where department='"+Dept+"'");
		@SuppressWarnings("rawtypes")
		List schedularRecordId = scheRecId.list();
		Object schRecordId = schedularRecordId.get(0);
		Query startDateGet = session.createSQLQuery(
				"Select STARTDATES from IHP_EMP_SPRINT_SCHEDULAR where RECORD_ID='" + schRecordId + "'  ");
		@SuppressWarnings("rawtypes")
		List startDateNew = startDateGet.list();
		Object sDate = startDateNew.get(0);
		Query Sql2 = session
				.createSQLQuery("Select ENDDATES from IHP_EMP_SPRINT_SCHEDULAR where RECORD_ID='" + schRecordId + "'");
		@SuppressWarnings("rawtypes")
		List endDateNew = Sql2.list();
		Object eDate = endDateNew.get(0);
			
			
		
		/*Query dsrAllSUPERPORJECT = session.createSQLQuery("Select SUPERPROJECT from IHP_EMP_DSR_MST where DEPARTMENT='" + Dept
				+ "' AND STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') AND USERNAME='" + userName + "'");
		@SuppressWarnings("rawtypes")
		List sprintAllsuper = dsrAllSUPERPORJECT.list();
		for (int sup = 0;sup < sprintAllsuper.size(); sup++) {*/
		
		
		Query dsrAllTask = session.createSQLQuery("Select TASK from IHP_EMP_SPRINT_MST where DEPARTMENT='" + Dept
					+ "' AND STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') AND ASSIGNTO='" + userName + "'  ");
			@SuppressWarnings("rawtypes")
			List sprintAllTask = dsrAllTask.list();
			for (int i = 0; i < sprintAllTask.size(); i++) {
				Query spentHrsQuery = session
						.createSQLQuery("Select (SPENT_HRS) as SPENT_HRS from IHP_EMP_DSR_MST where DEPARTMENT='" + Dept
								+ "' AND STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') AND USERNAME='" + userName
								+ "' AND TASK='" + sprintAllTask.get(i) + "'   "); 
				@SuppressWarnings("rawtypes")
				List spentHrsList0 = spentHrsQuery.list();
				
				for (int j = 0;  j < spentHrsList0.size(); j++) {			
					Query spentHrsQuery2= session
							.createSQLQuery("Select SUM(SPENT_HRS)*100/60 as SPENT_HRS from IHP_EMP_DSR_MST where DEPARTMENT='" + Dept
									+ "' AND STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') AND USERNAME='" + userName
									+ "' AND TASK='" + sprintAllTask.get(i) + "'    AND SPENT_HRS LIKE '%.%' "); 
					@SuppressWarnings("rawtypes")
					 List spentHrsList2 = spentHrsQuery2.list();
					Query spentHrsQuery3= session
							.createSQLQuery("Select SUM(SPENT_HRS) as SPENT_HRS from IHP_EMP_DSR_MST where DEPARTMENT='" + Dept
									+ "' AND STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') AND USERNAME='" + userName
									+ "' AND TASK='" + sprintAllTask.get(i) + "'    AND SPENT_HRS NOT LIKE '%.%' "); 
					@SuppressWarnings("rawtypes")
					List spentHrsList3= spentHrsQuery3.list();
					
				int spentHr = 0;
				if(spentHrsList0.contains(null))
				{
					spentHr = 0;
				}
				else if(spentHrsList2.contains(null) && !spentHrsList3.contains(null)){
					String spentHr2 = "0";
					String spentHr3 = spentHrsList3.get(0).toString();

					int spentHr2Round = Integer.parseInt(spentHr2);
					int spentHr3Round = Integer.parseInt(spentHr3);
					spentHr = spentHr2Round + spentHr3Round;
				}
				else if(!spentHrsList2.contains(null) && spentHrsList3.contains(null)){
					String spentHr2 = spentHrsList2.get(0).toString();
					String spentHr3 = "0";

					int spentHr2Round = (Math.round(Float.parseFloat(spentHr2)));
					int spentHr3Round = Integer.parseInt(spentHr3);
					spentHr = spentHr2Round + spentHr3Round;
				}
				else if(!spentHrsList2.contains(null) && !spentHrsList3.contains(null)){
					String spentHr2 = spentHrsList2.get(0).toString();
					String spentHr3 = spentHrsList3.get(0).toString();

					int spentHr2Round = (Math.round(Float.parseFloat(spentHr2)));
					int spentHr3Round = Integer.parseInt(spentHr3);
					spentHr = spentHr2Round + spentHr3Round;
				}
				
				float spentval = spentHr;
			
				
				int spentRound = (Math.round(spentval));
				
				if (spentHr == 0) {
					spentHr = 0;
				}
				
				String updateQuery = "UPDATE IHP_EMP_SPRINT_MST SET SPENT_HRS = '" + spentHr + "' WHERE STARTDATES BETWEEN to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') AND TASK = '" + sprintAllTask.get(i) + "' AND ASSIGNTO='"
						+ userName + "'  ";
				Query q = session.createSQLQuery(updateQuery);
				q.executeUpdate();

				Query estimatedHrsQuery = session.createSQLQuery(
						"Select SUM(ESTIMATED_HRS) as ESTIMATED_HRS from IHP_EMP_SPRINT_MST where DEPARTMENT='" + Dept
								+ "' AND STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') AND ASSIGNTO='" + userName
								+ "' AND TASK='" + sprintAllTask.get(i) + "'   ");
				@SuppressWarnings("rawtypes")
				List estimatedHrsList = estimatedHrsQuery.list();
				String estimatedHr = estimatedHrsList.get(0).toString();
				float estval = Float.parseFloat(estimatedHr);
				int estimatedRound = (Math.round(estval));
				Query taskStatusQuery = session.createSQLQuery("Select STATUS from IHP_EMP_DSR_MST where  DEPARTMENT='"
						+ Dept + "' AND STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') AND USERNAME='" + userName
						+ "' AND TASK='" + sprintAllTask.get(i) + "'   ");
				@SuppressWarnings("rawtypes")
				List taskStatusList = taskStatusQuery.list();
				
				Query flagremarks = session.createSQLQuery("Select UPDATEREMARKFLAG from IHP_EMP_SPRINT_MST where DEPARTMENT='" + Dept
						+ "' AND STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') AND ASSIGNTO='" + userName + "'  ");
				@SuppressWarnings("rawtypes")
				List flagremarkvalue = flagremarks.list();
				for (int kk = 0; kk < flagremarkvalue.size(); kk++) {
		        if (flagremarkvalue.get(kk) == null  ||  flagremarkvalue.get(kk).equals("0") ) {
				int statusPercent = 0;
				if(spentRound==0)
				{
					statusPercent = 0 ;
					int statusPercentage= statusPercent;
					String statusPending = "Pending";
					String StatusQuery = "UPDATE IHP_EMP_SPRINT_MST SET STATUS = '" + statusPending
							+ "' , STATUS_PERCENTAGE='" + statusPercentage + "' WHERE STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') AND TASK = '" + sprintAllTask.get(i) + "' AND ASSIGNTO='"
							+ userName + "'   ";
					Query st = session.createSQLQuery(StatusQuery);
					st.executeUpdate();
				}
				else{
					statusPercent = (spentRound * 100) /estimatedRound ;	
					int statusPercentage= statusPercent ;
					Set<String> setWithUniqueValues = new HashSet<String>(taskStatusList);
					for (int k = 0; k < setWithUniqueValues.size(); k++) {
					if (setWithUniqueValues.contains("Completed") && statusPercent >= 100 ) {
						String status = "Completed";
						statusPercentage= statusPercent;
						String updateStatusQuery = "UPDATE IHP_EMP_SPRINT_MST SET STATUS = '" + status
								+ "' , STATUS_PERCENTAGE='" + statusPercentage  + "' WHERE STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') AND TASK = '" + sprintAllTask.get(i) + "' AND ASSIGNTO='"
								+ userName + "'  ";
						Query stQuery = session.createSQLQuery(updateStatusQuery);
						stQuery.executeUpdate();
					}
					else if(estimatedRound > spentRound){
							String statusPending = "Pending";
							int percent = 100 - statusPercent;
						    statusPercentage= percent;
							String StatusQuery = "UPDATE IHP_EMP_SPRINT_MST SET STATUS = '" + statusPending
									+ "' , STATUS_PERCENTAGE='" + statusPercentage + "' WHERE STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') AND TASK = '" + sprintAllTask.get(i) + "' AND ASSIGNTO='"
									+ userName + "'  ";
							Query st = session.createSQLQuery(StatusQuery);
							st.executeUpdate();
					}
					else {
						String statusPending = "Completed";
						 statusPercentage= statusPercent;
						String StatusQuery = "UPDATE IHP_EMP_SPRINT_MST SET STATUS = '" + statusPending
								+ "' , STATUS_PERCENTAGE='" + statusPercentage + "' WHERE STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') AND TASK = '" + sprintAllTask.get(i) + "' AND ASSIGNTO='"
								+ userName + "'  ";
						Query st = session.createSQLQuery(StatusQuery);
						st.executeUpdate();
					}
				}
				}
				logger.info("flagremarkvalue  :: "+flagremarkvalue);
				}}
			}
	 }
    //}
			
	

		if (desg.equals("MD")) {
			StringBuffer query = new StringBuffer(250);
			query.append(
					"Select RECORD_ID,DEPARTMENT,SUB_DEPARTMENT,PROJECT,TYPE,TASK,SUB_TASK,PRIORITY,STATUS,STATUS_PERCENTAGE,STARTDATE,DELIVARYDATE,ENDDATE,ESTIMATED_HRS,SPENT_HRS,USERNAME,STARTDATES,DELIVARYDATES,ENDDATES,SUPERPROJECT from IHP_EMP_DSR_MST AND STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm')");
			query.append(" order by STARTDATES desc ");
			Query sql = session.createSQLQuery(query.toString()).addScalar("RECORD_ID", Hibernate.INTEGER)
					.addScalar("DEPARTMENT", Hibernate.STRING).addScalar("SUB_DEPARTMENT", Hibernate.STRING)
					.addScalar("PROJECT", Hibernate.STRING).addScalar("TYPE", Hibernate.STRING)
					.addScalar("TASK", Hibernate.STRING).addScalar("SUB_TASK", Hibernate.STRING)
					.addScalar("PRIORITY", Hibernate.STRING).addScalar("STATUS", Hibernate.STRING)
					.addScalar("STATUS_PERCENTAGE", Hibernate.STRING).addScalar("STARTDATE", Hibernate.STRING)
					.addScalar("DELIVARYDATE", Hibernate.STRING).addScalar("ENDDATE", Hibernate.STRING)
					.addScalar("ESTIMATED_HRS", Hibernate.STRING).addScalar("SPENT_HRS", Hibernate.STRING)
					.addScalar("USERNAME", Hibernate.STRING).addScalar("STARTDATES", Hibernate.DATE)
					.addScalar("DELIVARYDATES", Hibernate.DATE).addScalar("ENDDATES", Hibernate.DATE).addScalar("SUPERPROJECT", Hibernate.STRING)
					.setResultTransformer(Transformers.aliasToBean(EmployeeDSRMaster.class));
			employeeInfo = (List<EmployeeDSRMaster>) sql.list();
			session.close();
		} else if (desg.equals("HOD")) {
			StringBuffer query = new StringBuffer(250);
			query.append(
					"Select RECORD_ID,DEPARTMENT,SUB_DEPARTMENT,PROJECT,TYPE,TASK,SUB_TASK,PRIORITY,STATUS,STATUS_PERCENTAGE,STARTDATE,DELIVARYDATE,ENDDATE,ESTIMATED_HRS,SPENT_HRS,USERNAME,STARTDATES,DELIVARYDATES,ENDDATES,SUPERPROJECT from IHP_EMP_DSR_MST where DEPARTMENT='"
							+ Dept + "' AND STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm')");
			query.append(" order by STARTDATES desc ");
			Query sql = session.createSQLQuery(query.toString()).addScalar("RECORD_ID", Hibernate.INTEGER)
					.addScalar("DEPARTMENT", Hibernate.STRING).addScalar("SUB_DEPARTMENT", Hibernate.STRING)
					.addScalar("PROJECT", Hibernate.STRING).addScalar("TYPE", Hibernate.STRING)
					.addScalar("TASK", Hibernate.STRING).addScalar("SUB_TASK", Hibernate.STRING)
					.addScalar("PRIORITY", Hibernate.STRING).addScalar("STATUS", Hibernate.STRING)
					.addScalar("STATUS_PERCENTAGE", Hibernate.STRING).addScalar("STARTDATE", Hibernate.STRING)
					.addScalar("DELIVARYDATE", Hibernate.STRING).addScalar("ENDDATE", Hibernate.STRING)
					.addScalar("ESTIMATED_HRS", Hibernate.STRING).addScalar("SPENT_HRS", Hibernate.STRING)
					.addScalar("USERNAME", Hibernate.STRING).addScalar("STARTDATES", Hibernate.DATE)
					.addScalar("DELIVARYDATES", Hibernate.DATE).addScalar("ENDDATES", Hibernate.DATE).addScalar("SUPERPROJECT", Hibernate.STRING)
					.setResultTransformer(Transformers.aliasToBean(EmployeeDSRMaster.class));
			employeeInfo = (List<EmployeeDSRMaster>) sql.list();
			session.close();
		} else if (desg.equals("Manager")) {
			StringBuffer query = new StringBuffer(250);
			query.append(
					"Select RECORD_ID,DEPARTMENT,SUB_DEPARTMENT,PROJECT,TYPE,TASK,SUB_TASK,PRIORITY,STATUS,STATUS_PERCENTAGE,STARTDATE,DELIVARYDATE,ENDDATE,ESTIMATED_HRS,SPENT_HRS,USERNAME,STARTDATES,DELIVARYDATES,ENDDATES,SUPERPROJECT from IHP_EMP_DSR_MST where DEPARTMENT='"
							+ Dept + "' AND STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') ");
			query.append(" order by STARTDATES desc ");
			Query sql = session.createSQLQuery(query.toString()).addScalar("RECORD_ID", Hibernate.INTEGER)
					.addScalar("DEPARTMENT", Hibernate.STRING).addScalar("SUB_DEPARTMENT", Hibernate.STRING)
					.addScalar("PROJECT", Hibernate.STRING).addScalar("TYPE", Hibernate.STRING)
					.addScalar("TASK", Hibernate.STRING).addScalar("SUB_TASK", Hibernate.STRING)
					.addScalar("PRIORITY", Hibernate.STRING).addScalar("STATUS", Hibernate.STRING)
					.addScalar("STATUS_PERCENTAGE", Hibernate.STRING).addScalar("STARTDATE", Hibernate.STRING)
					.addScalar("DELIVARYDATE", Hibernate.STRING).addScalar("ENDDATE", Hibernate.STRING)
					.addScalar("ESTIMATED_HRS", Hibernate.STRING).addScalar("SPENT_HRS", Hibernate.STRING)
					.addScalar("USERNAME", Hibernate.STRING).addScalar("STARTDATES", Hibernate.DATE)
					.addScalar("DELIVARYDATES", Hibernate.DATE).addScalar("ENDDATES", Hibernate.DATE).addScalar("SUPERPROJECT", Hibernate.STRING)
					.setResultTransformer(Transformers.aliasToBean(EmployeeDSRMaster.class));
			employeeInfo = (List<EmployeeDSRMaster>) sql.list();
			session.close();
		} else if (desg.equals("TEAM LEAD")) {
			StringBuffer query = new StringBuffer(250);
			query.append(
					"Select RECORD_ID,DEPARTMENT,SUB_DEPARTMENT,PROJECT,TYPE,TASK,SUB_TASK,PRIORITY,STATUS,STATUS_PERCENTAGE,STARTDATE,DELIVARYDATE,ENDDATE,ESTIMATED_HRS,SPENT_HRS,USERNAME,STARTDATES,DELIVARYDATES,ENDDATES,SUPERPROJECT from IHP_EMP_DSR_MST where SUB_DEPARTMENT='"
							+ deptsubdept + "' AND USERNAME='" + userName + "' AND STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm')");
			query.append(" order by STARTDATES desc ");
			Query sql = session.createSQLQuery(query.toString()).addScalar("RECORD_ID", Hibernate.INTEGER)
					.addScalar("DEPARTMENT", Hibernate.STRING).addScalar("SUB_DEPARTMENT", Hibernate.STRING)
					.addScalar("PROJECT", Hibernate.STRING).addScalar("TYPE", Hibernate.STRING)
					.addScalar("TASK", Hibernate.STRING).addScalar("SUB_TASK", Hibernate.STRING)
					.addScalar("PRIORITY", Hibernate.STRING).addScalar("STATUS", Hibernate.STRING)
					.addScalar("STATUS_PERCENTAGE", Hibernate.STRING).addScalar("STARTDATE", Hibernate.STRING)
					.addScalar("DELIVARYDATE", Hibernate.STRING).addScalar("ENDDATE", Hibernate.STRING)
					.addScalar("ESTIMATED_HRS", Hibernate.STRING).addScalar("SPENT_HRS", Hibernate.STRING)
					.addScalar("USERNAME", Hibernate.STRING).addScalar("STARTDATES", Hibernate.DATE)
					.addScalar("DELIVARYDATES", Hibernate.DATE).addScalar("ENDDATES", Hibernate.DATE).addScalar("SUPERPROJECT", Hibernate.STRING)
					.setResultTransformer(Transformers.aliasToBean(EmployeeDSRMaster.class));
			employeeInfo = (List<EmployeeDSRMaster>) sql.list();
			session.close();
		} else {
			if (dmDesignCombo.equals("DMDESIGNCOMBO")) {
				StringBuffer query = new StringBuffer(250);
				query.append(
						"Select a.RECORD_ID,a.DEPARTMENT,a.SUB_DEPARTMENT,a.PROJECT,a.TYPE,a.TASK,a.SUB_TASK,a.PRIORITY,a.STATUS,a.STATUS_PERCENTAGE,a.STARTDATE,a.DELIVARYDATE,a.ENDDATE,a.ESTIMATED_HRS,a.SPENT_HRS,a.USERNAME,a.STARTDATES,a.DELIVARYDATES,a.ENDDATES,a.SUPERPROJECT from IHP_EMP_DSR_MST a where a.DEPARTMENT='"
								+ Dept + "' AND a.USERNAME='" + userName + "'AND STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') AND a.SUB_DEPARTMENT IN('Design','DM') ");
				query.append(" order by a.STARTDATES desc ");
				Query sql = session.createSQLQuery(query.toString()).addScalar("RECORD_ID", Hibernate.INTEGER) 
						.addScalar("DEPARTMENT", Hibernate.STRING).addScalar("SUB_DEPARTMENT", Hibernate.STRING)
						.addScalar("PROJECT", Hibernate.STRING).addScalar("TYPE", Hibernate.STRING)
						.addScalar("TASK", Hibernate.STRING).addScalar("SUB_TASK", Hibernate.STRING)
						.addScalar("PRIORITY", Hibernate.STRING).addScalar("STATUS", Hibernate.STRING)
						.addScalar("STATUS_PERCENTAGE", Hibernate.STRING).addScalar("STARTDATE", Hibernate.STRING)
						.addScalar("DELIVARYDATE", Hibernate.STRING).addScalar("ENDDATE", Hibernate.STRING)
						.addScalar("ESTIMATED_HRS", Hibernate.STRING).addScalar("SPENT_HRS", Hibernate.STRING)
						.addScalar("USERNAME", Hibernate.STRING).addScalar("STARTDATES", Hibernate.DATE)
						.addScalar("DELIVARYDATES", Hibernate.DATE).addScalar("ENDDATES", Hibernate.DATE).addScalar("SUPERPROJECT", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(EmployeeDSRMaster.class));
				employeeInfo = (List<EmployeeDSRMaster>) sql.list();
				session.close();
			} else {
				StringBuffer query = new StringBuffer(250);
				query.append(
						"Select a.RECORD_ID,a.DEPARTMENT,a.SUB_DEPARTMENT,a.PROJECT,a.TYPE,a.TASK,a.SUB_TASK,a.PRIORITY,a.STATUS,a.STATUS_PERCENTAGE,a.STARTDATE,a.DELIVARYDATE,a.ENDDATE,a.ESTIMATED_HRS,a.SPENT_HRS,a.USERNAME,a.STARTDATES,a.DELIVARYDATES,a.ENDDATES,a.SUPERPROJECT from IHP_EMP_DSR_MST a where a.DEPARTMENT='"
								+ Dept + "' AND a.USERNAME='" + userName + "' AND a.SUB_DEPARTMENT='" + deptsubdept + "' AND a.STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') ");
				query.append(" order by a.STARTDATES desc ");
				
				Query sql = session.createSQLQuery(query.toString()).addScalar("RECORD_ID", Hibernate.INTEGER)
						.addScalar("DEPARTMENT", Hibernate.STRING).addScalar("SUB_DEPARTMENT", Hibernate.STRING)
						.addScalar("PROJECT", Hibernate.STRING).addScalar("TYPE", Hibernate.STRING)
						.addScalar("TASK", Hibernate.STRING).addScalar("SUB_TASK", Hibernate.STRING)
						.addScalar("PRIORITY", Hibernate.STRING).addScalar("STATUS", Hibernate.STRING)
						.addScalar("STATUS_PERCENTAGE", Hibernate.STRING).addScalar("STARTDATE", Hibernate.STRING)
						.addScalar("DELIVARYDATE", Hibernate.STRING).addScalar("ENDDATE", Hibernate.STRING)
						.addScalar("ESTIMATED_HRS", Hibernate.STRING).addScalar("SPENT_HRS", Hibernate.STRING)
						.addScalar("USERNAME", Hibernate.STRING).addScalar("STARTDATES", Hibernate.DATE)
						.addScalar("DELIVARYDATES", Hibernate.DATE).addScalar("ENDDATES", Hibernate.DATE).addScalar("SUPERPROJECT", Hibernate.STRING)
						.setResultTransformer(Transformers.aliasToBean(EmployeeDSRMaster.class));
				employeeInfo = (List<EmployeeDSRMaster>) sql.list();
				session.close();
			}
		}
		return employeeInfo;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<String> getDeptToSubDeptList(String dept) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query Sql = session.createSQLQuery(
				"select distinct SUB_DEPARTMENT from IHP_EMP_SPRINT_DEPT_MST where DEPARTMENT = '" + dept + "' ");
		@SuppressWarnings("rawtypes")
		List statusPerList = Sql.list();
		tx.commit();
		session.close();
		return statusPerList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<EmployeeSprintMaster> getDsrReportData(String startDate, String endDate, String department,
			String subdepartment) {
		Session session = sessionFactory.openSession();
		StringBuffer sb = new StringBuffer(150);
		sb.append(
				"SELECT RECORD_ID,SUPERPROJECT,DEPARTMENT,SUB_DEPARTMENT,PROJECT,TASK,PRIORITY,STATUS,STATUS_PERCENTAGE,STARTDATE,DELIVARYDATE,ENDDATE,ESTIMATED_HRS,SPENT_HRS,ASSIGNTO,REMARK,DEPENDENCIES,STARTDATES,DELIVARYDATES,ENDDATES from IHP_EMP_SPRINT_MST where ");
		if (startDate != null && !startDate.trim().isEmpty() || endDate != null && !endDate.trim().isEmpty()) {
			sb.append(" STARTDATES BETWEEN to_date('" + startDate +" 12:00:00 AM','mm-dd-yyyy HH:MI:SS am') AND " + "to_date('" + endDate + " 11:59:59 PM', 'mm-dd-yyyy HH:MI:SS pm') ");
		}
		if (department != null && !department.trim().isEmpty() && (!department.equals("Select Department"))) {
			sb.append("AND (DEPARTMENT = '" + department + "') ");
		}
		if (subdepartment != null && !subdepartment.trim().isEmpty()
				&& (!subdepartment.equals("Select Sub-Department"))) {
			sb.append("AND (SUB_DEPARTMENT = '" + subdepartment + "') ");
		}
		sb.append(" order by RECORD_ID desc");
		@SuppressWarnings("unused")
		List<EmployeeSprintMaster> employeeInfo = null;
		Query sql = session.createSQLQuery(sb.toString()).addScalar("RECORD_ID", Hibernate.INTEGER).addScalar("SUPERPROJECT", Hibernate.STRING)
				.addScalar("DEPARTMENT", Hibernate.STRING).addScalar("SUB_DEPARTMENT", Hibernate.STRING)
				.addScalar("PROJECT", Hibernate.STRING).addScalar("TASK", Hibernate.STRING)
				.addScalar("PRIORITY", Hibernate.STRING).addScalar("STATUS", Hibernate.STRING)
				.addScalar("STATUS_PERCENTAGE", Hibernate.STRING).addScalar("STARTDATE", Hibernate.STRING)
				.addScalar("DELIVARYDATE", Hibernate.STRING).addScalar("ENDDATE", Hibernate.STRING)
				.addScalar("ESTIMATED_HRS", Hibernate.STRING).addScalar("SPENT_HRS", Hibernate.STRING)
				.addScalar("ASSIGNTO", Hibernate.STRING).addScalar("REMARK", Hibernate.STRING)
				.addScalar("DEPENDENCIES", Hibernate.STRING).addScalar("STARTDATES", Hibernate.DATE)
				.addScalar("DELIVARYDATES", Hibernate.DATE).addScalar("ENDDATES", Hibernate.DATE)
				.setResultTransformer(Transformers.aliasToBean(EmployeeSprintMaster.class));
		employeeInfo = (List<EmployeeSprintMaster>) sql.list();
		List<EmployeeSprintMaster> query = (List<EmployeeSprintMaster>) sql.list();
		session.close();
		logger.info("DSR Report data :: "+query);
		return query;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<EmployeeSprintMaster> getSprintDetailList() {
		int sum = 0;
		EmployeeSprintMaster employeeSprintMaster = new EmployeeSprintMaster();
		String subDept = employeeSprintMaster.getSUB_DEPARTMENT();
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String Dept = user.getDepartment();
		List<EmployeeSprintMaster> employeeInfo = null;
		Session session = sessionFactory.openSession();
		String userName = user.getUsername();
		Query Sql = session.createSQLQuery("select DESIGNATION from IHP_EMPLOYEEPROFILE where EMP_USERNAME='" + userName
				+ "' AND DEPARTMENT='" + Dept + "'");
		@SuppressWarnings("rawtypes")
		List designation = Sql.list();
		Object desg = designation.get(0);
		Query SqlUname = session
				.createSQLQuery("select SUB_DEPARTMENT from IHP_EMP_DSR_USER_MAP where USERNAME='" + userName + "'");
		@SuppressWarnings("rawtypes")
		List empSubDept = SqlUname.list();
		Object deptsubdept = empSubDept.get(0);
		Query scheRecId = session.createSQLQuery("SELECT MAX(RECORD_ID)FROM IHP_EMP_SPRINT_SCHEDULAR  where department='"+Dept+"'");
		@SuppressWarnings("rawtypes")
		List schedularRecordId = scheRecId.list();
		Object schRecordId = schedularRecordId.get(0);

		Query startDateGet = session.createSQLQuery(
				"Select STARTDATES from IHP_EMP_SPRINT_SCHEDULAR where RECORD_ID='" + schRecordId + "'  ");
		@SuppressWarnings("rawtypes")
		List startDateNew = startDateGet.list();
		Object sDate = startDateNew.get(0);

		Query Sql2 = session
				.createSQLQuery("Select ENDDATES from IHP_EMP_SPRINT_SCHEDULAR where RECORD_ID='" + schRecordId + "'");
		@SuppressWarnings("rawtypes")
		List endDateNew = Sql2.list();
		Object eDate = endDateNew.get(0);
		if (desg.equals("MD")) {
			StringBuffer query = new StringBuffer(250);
			query.append(
					"Select RECORD_ID,DEPARTMENT,SUB_DEPARTMENT,PROJECT,TASK,PRIORITY,STATUS,STATUS_PERCENTAGE,STARTDATE,DELIVARYDATE,ENDDATE,ESTIMATED_HRS,SPENT_HRS,ASSIGNTO,RMARK,DEPENDENCIES,SUPERPROJECT,STARTDATES,DELIVARYDATES,ENDDATES from IHP_EMP_SPRINT_MST where STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-ddHH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-ddHH:MI:SS pm')  ");
			Query sql = session.createSQLQuery(query.toString()).addScalar("RECORD_ID", Hibernate.INTEGER)
					.addScalar("DEPARTMENT", Hibernate.STRING).addScalar("SUB_DEPARTMENT", Hibernate.STRING)
					.addScalar("PROJECT", Hibernate.STRING).addScalar("TASK", Hibernate.STRING)
					.addScalar("PRIORITY", Hibernate.STRING).addScalar("STATUS", Hibernate.STRING)
					.addScalar("STATUS_PERCENTAGE", Hibernate.STRING).addScalar("STARTDATE", Hibernate.STRING)
					.addScalar("DELIVARYDATE", Hibernate.STRING).addScalar("ENDDATE", Hibernate.STRING)
					.addScalar("ESTIMATED_HRS", Hibernate.STRING).addScalar("SPENT_HRS", Hibernate.STRING)
					.addScalar("ASSIGNTO", Hibernate.STRING).addScalar("REMARK", Hibernate.STRING)
					.addScalar("DEPENDENCIES", Hibernate.STRING).addScalar("SUPERPROJECT", Hibernate.STRING).addScalar("STARTDATES", Hibernate.DATE)
					.addScalar("DELIVARYDATES", Hibernate.DATE).addScalar("ENDDATES", Hibernate.DATE)
					.setResultTransformer(Transformers.aliasToBean(EmployeeSprintMaster.class));
			employeeInfo = (List<EmployeeSprintMaster>) sql.list();
			session.close();
		} else if (desg.equals("HOD")) {
			StringBuffer query = new StringBuffer(250);
			query.append(
					"Select RECORD_ID,DEPARTMENT,SUB_DEPARTMENT,PROJECT,TASK,PRIORITY,STATUS,STATUS_PERCENTAGE,STARTDATE,DELIVARYDATE,ENDDATE,ESTIMATED_HRS,SPENT_HRS,ASSIGNTO,REMARK,DEPENDENCIES,SUPERPROJECT,STARTDATES,DELIVARYDATES,ENDDATES from IHP_EMP_SPRINT_MST where STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm')  ");
			Query sql = session.createSQLQuery(query.toString()).addScalar("RECORD_ID", Hibernate.INTEGER)
					.addScalar("DEPARTMENT", Hibernate.STRING).addScalar("SUB_DEPARTMENT", Hibernate.STRING)
					.addScalar("PROJECT", Hibernate.STRING).addScalar("TASK", Hibernate.STRING)
					.addScalar("PRIORITY", Hibernate.STRING).addScalar("STATUS", Hibernate.STRING)
					.addScalar("STATUS_PERCENTAGE", Hibernate.STRING).addScalar("STARTDATE", Hibernate.STRING)
					.addScalar("DELIVARYDATE", Hibernate.STRING).addScalar("ENDDATE", Hibernate.STRING)
					.addScalar("ESTIMATED_HRS", Hibernate.STRING).addScalar("SPENT_HRS", Hibernate.STRING)
					.addScalar("ASSIGNTO", Hibernate.STRING).addScalar("REMARK", Hibernate.STRING)
					.addScalar("DEPENDENCIES", Hibernate.STRING).addScalar("SUPERPROJECT", Hibernate.STRING).addScalar("STARTDATES", Hibernate.DATE)
					.addScalar("DELIVARYDATES", Hibernate.DATE).addScalar("ENDDATES", Hibernate.DATE)
					.setResultTransformer(Transformers.aliasToBean(EmployeeSprintMaster.class));
			employeeInfo = (List<EmployeeSprintMaster>) sql.list();
			session.close();
		} else if (desg.equals("Manager")) {
			StringBuffer query = new StringBuffer(250);
			query.append(
					"Select RECORD_ID,DEPARTMENT,SUB_DEPARTMENT,PROJECT,TASK,PRIORITY,STATUS,STATUS_PERCENTAGE,STARTDATE,DELIVARYDATE,ENDDATE,ESTIMATED_HRS,SPENT_HRS,ASSIGNTO,REMARK,DEPENDENCIES,SUPERPROJECT,STARTDATES,DELIVARYDATES,ENDDATES from IHP_EMP_SPRINT_MST where STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') AND DEPARTMENT='" + Dept + "' ");
			Query sql = session.createSQLQuery(query.toString()).addScalar("RECORD_ID", Hibernate.INTEGER)
					.addScalar("DEPARTMENT", Hibernate.STRING).addScalar("SUB_DEPARTMENT", Hibernate.STRING)
					.addScalar("PROJECT", Hibernate.STRING).addScalar("TASK", Hibernate.STRING)
					.addScalar("PRIORITY", Hibernate.STRING).addScalar("STATUS", Hibernate.STRING)
					.addScalar("STATUS_PERCENTAGE", Hibernate.STRING).addScalar("STARTDATE", Hibernate.STRING)
					.addScalar("DELIVARYDATE", Hibernate.STRING).addScalar("ENDDATE", Hibernate.STRING)
					.addScalar("ESTIMATED_HRS", Hibernate.STRING).addScalar("SPENT_HRS", Hibernate.STRING)
					.addScalar("ASSIGNTO", Hibernate.STRING).addScalar("REMARK", Hibernate.STRING)
					.addScalar("DEPENDENCIES", Hibernate.STRING).addScalar("SUPERPROJECT", Hibernate.STRING).addScalar("STARTDATES", Hibernate.DATE)
					.addScalar("DELIVARYDATES", Hibernate.DATE).addScalar("ENDDATES", Hibernate.DATE)
					.setResultTransformer(Transformers.aliasToBean(EmployeeSprintMaster.class));
			employeeInfo = (List<EmployeeSprintMaster>) sql.list();
			session.close();
		} else if (desg.equals("TEAM LEAD")) {

			if (deptsubdept.equals("Testing")) {
				StringBuffer query = new StringBuffer(250);
				query.append(
						"Select RECORD_ID,DEPARTMENT,SUB_DEPARTMENT,PROJECT,TASK,PRIORITY,STATUS,STATUS_PERCENTAGE,STARTDATE,DELIVARYDATE,ENDDATE,ESTIMATED_HRS,SPENT_HRS,ASSIGNTO,REMARK,DEPENDENCIES,SUPERPROJECT,STARTDATES,DELIVARYDATES,ENDDATES from IHP_EMP_SPRINT_MST where STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-ddHH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-ddHH:MI:SS pm') AND SUB_DEPARTMENT='" + deptsubdept
								+ "' OR FLAG=1 AND STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm')  AND SUB_DEPARTMENT='" + deptsubdept + "' AND ASSIGNTO='"+ userName + "' order by STARTDATES desc ");
				Query sql = session.createSQLQuery(query.toString()).addScalar("RECORD_ID", Hibernate.INTEGER)
						.addScalar("DEPARTMENT", Hibernate.STRING).addScalar("SUB_DEPARTMENT", Hibernate.STRING)
						.addScalar("PROJECT", Hibernate.STRING).addScalar("TASK", Hibernate.STRING)
						.addScalar("PRIORITY", Hibernate.STRING).addScalar("STATUS", Hibernate.STRING)
						.addScalar("STATUS_PERCENTAGE", Hibernate.STRING).addScalar("STARTDATE", Hibernate.STRING)
						.addScalar("DELIVARYDATE", Hibernate.STRING).addScalar("ENDDATE", Hibernate.STRING)
						.addScalar("ESTIMATED_HRS", Hibernate.STRING).addScalar("SPENT_HRS", Hibernate.STRING)
						.addScalar("ASSIGNTO", Hibernate.STRING).addScalar("REMARK", Hibernate.STRING)
						.addScalar("DEPENDENCIES", Hibernate.STRING).addScalar("SUPERPROJECT", Hibernate.STRING).addScalar("STARTDATES", Hibernate.DATE)
						.addScalar("DELIVARYDATES", Hibernate.DATE).addScalar("ENDDATES", Hibernate.DATE)
						.setResultTransformer(Transformers.aliasToBean(EmployeeSprintMaster.class));
				employeeInfo = (List<EmployeeSprintMaster>) sql.list();
				session.close();
			} else {
				StringBuffer query = new StringBuffer(250);
				query.append(
						"Select RECORD_ID,DEPARTMENT,SUB_DEPARTMENT,PROJECT,TASK,PRIORITY,STATUS,STATUS_PERCENTAGE,STARTDATE,DELIVARYDATE,ENDDATE,ESTIMATED_HRS,SPENT_HRS,ASSIGNTO,REMARK,DEPENDENCIES,SUPERPROJECT,STARTDATES,DELIVARYDATES,ENDDATES from IHP_EMP_SPRINT_MST where STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-ddHH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-ddHH:MI:SS pm') AND SUB_DEPARTMENT='" + deptsubdept
								+ "' OR FLAG=1 AND STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm')  AND SUB_DEPARTMENT='" + deptsubdept + "'  AND ASSIGNTO='"+ userName + "' order by STARTDATES desc");
				Query sql = session.createSQLQuery(query.toString()).addScalar("RECORD_ID", Hibernate.INTEGER)
						.addScalar("DEPARTMENT", Hibernate.STRING).addScalar("SUB_DEPARTMENT", Hibernate.STRING)
						.addScalar("PROJECT", Hibernate.STRING).addScalar("TASK", Hibernate.STRING)
						.addScalar("PRIORITY", Hibernate.STRING).addScalar("STATUS", Hibernate.STRING)
						.addScalar("STATUS_PERCENTAGE", Hibernate.STRING).addScalar("STARTDATE", Hibernate.STRING)
						.addScalar("DELIVARYDATE", Hibernate.STRING).addScalar("ENDDATE", Hibernate.STRING)
						.addScalar("ESTIMATED_HRS", Hibernate.STRING).addScalar("SPENT_HRS", Hibernate.STRING)
						.addScalar("ASSIGNTO", Hibernate.STRING).addScalar("REMARK", Hibernate.STRING)
						.addScalar("DEPENDENCIES", Hibernate.STRING).addScalar("SUPERPROJECT", Hibernate.STRING).addScalar("STARTDATES", Hibernate.DATE)
						.addScalar("DELIVARYDATES", Hibernate.DATE).addScalar("ENDDATES", Hibernate.DATE)
						.setResultTransformer(Transformers.aliasToBean(EmployeeSprintMaster.class));
				employeeInfo = (List<EmployeeSprintMaster>) sql.list();
				logger.info("Get getSprint DetailList :: "+employeeInfo);
				session.close();
			}
		} else {
			StringBuffer query = new StringBuffer(250);
			query.append(
					"Select a.RECORD_ID,a.DEPARTMENT,a.SUB_DEPARTMENT,a.PROJECT,a.TASK,a.PRIORITY,a.STATUS,a.STATUS_PERCENTAGE,a.STARTDATE,a.DELIVARYDATE,a.ENDDATE,a.ESTIMATED_HRS,a.SPENT_HRS,a.ASSIGNTO,a.REMARK,a.DEPENDENCIES,a.SUPERPROJECT,b.EMP_USERNAME, a.STARTDATES,a.DELIVARYDATES,a.ENDDATES from IHP_EMP_SPRINT_MST a,IHP_EMPLOYEEPROFILE b where a.STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') AND a.DEPARTMENT='" + Dept + "' AND b.EMP_USERNAME='"
							+ userName + "'");
			Query sql = session.createSQLQuery(query.toString()).addScalar("RECORD_ID", Hibernate.INTEGER)
					.addScalar("DEPARTMENT", Hibernate.STRING).addScalar("SUB_DEPARTMENT", Hibernate.STRING)
					.addScalar("PROJECT", Hibernate.STRING).addScalar("TASK", Hibernate.STRING)
					.addScalar("PRIORITY", Hibernate.STRING).addScalar("STATUS", Hibernate.STRING)
					.addScalar("STATUS_PERCENTAGE", Hibernate.STRING).addScalar("STARTDATE", Hibernate.STRING)
					.addScalar("DELIVARYDATE", Hibernate.STRING).addScalar("ENDDATE", Hibernate.STRING)
					.addScalar("ESTIMATED_HRS", Hibernate.STRING).addScalar("SPENT_HRS", Hibernate.STRING)
					.addScalar("ASSIGNTO", Hibernate.STRING).addScalar("REMARK", Hibernate.STRING)
					.addScalar("DEPENDENCIES", Hibernate.STRING).addScalar("SUPERPROJECT", Hibernate.STRING).addScalar("STARTDATES", Hibernate.DATE)
					.addScalar("DELIVARYDATES", Hibernate.DATE).addScalar("ENDDATES", Hibernate.DATE)
					.setResultTransformer(Transformers.aliasToBean(EmployeeSprintMaster.class));
			employeeInfo = (List<EmployeeSprintMaster>) sql.list();
			session.close();
		}
		return employeeInfo;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<EmployeeSprintSchedular> getSprintSchedular() {
		List<EmployeeSprintSchedular> employeeInfo = null;
		Session session = sessionFactory.openSession();
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String Dept = user.getDepartment();
		String userName = user.getUsername();
		StringBuffer query = new StringBuffer(250);
		query.append("Select RECORD_ID,DEPARTMENT,STARTDATE,ENDDATE,STARTDATES,ENDDATES from IHP_EMP_SPRINT_SCHEDULAR where DEPARTMENT = '"+Dept+"' order by STARTDATES desc ");
		Query sql = session.createSQLQuery(query.toString()).addScalar("RECORD_ID", Hibernate.INTEGER)
				.addScalar("DEPARTMENT", Hibernate.STRING).addScalar("STARTDATE", Hibernate.STRING)
				.addScalar("ENDDATE", Hibernate.STRING).addScalar("STARTDATES", Hibernate.DATE)
				.addScalar("ENDDATES", Hibernate.DATE)
				.setResultTransformer(Transformers.aliasToBean(EmployeeSprintSchedular.class));
		employeeInfo = (List<EmployeeSprintSchedular>) sql.list();
		session.close();
		return employeeInfo;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<EmployeeSprintSchedular> getDsrSprintSchedularDates() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String Dept = user.getDepartment();
		Query Sql = session.createSQLQuery("SELECT MAX(RECORD_ID)FROM IHP_EMP_SPRINT_SCHEDULAR where department='"+Dept+"'");
		@SuppressWarnings("rawtypes")
		List recordId = Sql.list();
		Object aa = recordId.get(0);
		Query Sql2 = session
				.createSQLQuery("Select STARTDATES from IHP_EMP_SPRINT_SCHEDULAR where RECORD_ID = " + aa + " ");
		@SuppressWarnings("rawtypes")
		List dateList = Sql2.list();
		tx.commit();
		session.close();
		return dateList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<EmployeeSprintSchedular> getDsrSprintSchEndDate() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String Dept = user.getDepartment();
		Query Sql = session.createSQLQuery("SELECT MAX(RECORD_ID)FROM IHP_EMP_SPRINT_SCHEDULAR where department='"+Dept+"'");
		@SuppressWarnings("rawtypes")
		List recordId = Sql.list();
		Object aa = recordId.get(0);
		Query Sql2 = session
				.createSQLQuery("Select ENDDATES from IHP_EMP_SPRINT_SCHEDULAR where RECORD_ID = " + aa + " ");
		@SuppressWarnings("rawtypes")
		List endDate = Sql2.list();
		tx.commit();
		session.close();
		return endDate;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<String> getDeptToEmpList(String dept) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query Sql = session.createSQLQuery(
				"select distinct EMP_USERNAME from IHP_EMPLOYEEPROFILE where ENABLED = 1 AND DEPARTMENT = '" + dept + "' ");
		@SuppressWarnings("rawtypes")
		List userName = Sql.list();
		tx.commit();
		session.close();
		return userName;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<String> getSuperProjectList() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String Dept = user.getDepartment();
		Query Sql = session.createSQLQuery("select distinct SUPER_PROJECT from IHP_EMP_DSR_PROJECT_MST where Department='"+Dept+"' order by SUPER_PROJECT asc");
		@SuppressWarnings("rawtypes")
		List superProjectList = Sql.list();
		tx.commit();
		session.close();
		return superProjectList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<String> getSuperProToProjectList(String superProject) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query Sql = session.createSQLQuery(
				"select PROJECT from IHP_EMP_DSR_PROJECT_MST where SUPER_PROJECT = '" + superProject + "' order by PROJECT asc");
		@SuppressWarnings("rawtypes")
		List project = Sql.list();
		tx.commit();
		session.close();
		return project;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<String> getSubdeptToMemberList(String subDepartment) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query Sql = session.createSQLQuery("select distinct USERNAME from IHP_EMP_DSR_USER_MAP where ENABLE = 1 AND SUB_DEPARTMENT = '" + subDepartment + "'");
		@SuppressWarnings("rawtypes")
		List assignTo = Sql.list();
		tx.commit();
		session.close();
		return assignTo;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<String> getSpentHrsFromDSR(String task, String startdate, String enddate) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		int sum = 0;
		Query Sql = session.createSQLQuery("select SPENT_HRS from IHP_EMP_DSR_MST where STARTDATES BETWEEN to_date('" + startdate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + enddate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') AND TASK = '" + task + "' ");
		@SuppressWarnings("rawtypes")
		List spentHrs = Sql.list();
		String[] hh = null;
		for (int i = 0; i < spentHrs.size(); i++) {
			hh = spentHrs.get(i).toString().split("00:");
		}
		tx.commit();
		session.close();
		logger.info("Get spentHrs of task :: "+spentHrs);
		return spentHrs;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<String> getProjectToSprintTask(String project, String superproject) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String Dept = user.getDepartment();
		String userName = user.getUsername();
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query scheRecId = session.createSQLQuery("SELECT MAX(RECORD_ID)FROM IHP_EMP_SPRINT_SCHEDULAR where department ='"+ Dept + "' ");
		@SuppressWarnings("rawtypes")
		List schedularRecordId = scheRecId.list();
		Object schRecordId = schedularRecordId.get(0);
		Query startDateGet = session.createSQLQuery(
				"Select STARTDATES from IHP_EMP_SPRINT_SCHEDULAR where RECORD_ID='" + schRecordId + "'  ");
		@SuppressWarnings("rawtypes")
		List startDateNew = startDateGet.list();
		Object sDate = startDateNew.get(0);
		Query Sql2 = session
				.createSQLQuery("Select ENDDATES from IHP_EMP_SPRINT_SCHEDULAR where RECORD_ID='" + schRecordId + "'");
		@SuppressWarnings("rawtypes")
		List endDateNew = Sql2.list();
		Object eDate = endDateNew.get(0);
		Query Sql = session.createSQLQuery("select DISTINCT a.TASK from IHP_EMP_SPRINT_MST a where a.DEPARTMENT = '"
				+ Dept + "' AND a.PROJECT = '" + project + "' AND a.SUPERPROJECT = '" + superproject + "' AND a.ASSIGNTO='" + userName
				+ "' AND a.STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm')");
		@SuppressWarnings("rawtypes")
		List task = Sql.list();
		tx.commit();
		session.close();
		return task;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<String> getSprintProjectList() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String Dept = user.getDepartment();
		Query Sql = session.createSQLQuery("SELECT MAX(RECORD_ID)FROM IHP_EMP_SPRINT_SCHEDULAR where department='"+Dept+"' ");
		@SuppressWarnings("rawtypes")
		List recordId = Sql.list();
		Object aa = recordId.get(0);
		Query sqlStartDate = session
				.createSQLQuery("Select STARTDATES from IHP_EMP_SPRINT_SCHEDULAR where RECORD_ID = " + aa + " ");
		@SuppressWarnings("rawtypes")
		List startDate = sqlStartDate.list();
		String sDate = "" + startDate.get(0);
		Query Sql2 = session.createSQLQuery("SELECT MAX(RECORD_ID)FROM IHP_EMP_SPRINT_SCHEDULAR where department='"+Dept+"'");
		@SuppressWarnings("rawtypes")
		List recordId2 = Sql2.list();
		Object aa2 = recordId2.get(0);
		Query sqlEndDate = session
				.createSQLQuery("Select ENDDATES from IHP_EMP_SPRINT_SCHEDULAR where RECORD_ID = " + aa2 + " ");
		@SuppressWarnings("rawtypes")
		List endDate = sqlEndDate.list();
		String eDate = "" + endDate.get(0);
		String userName = user.getUsername();
		Query SqlProject = session
				.createSQLQuery("select DISTINCT a.PROJECT from IHP_EMP_SPRINT_MST a where a.DEPARTMENT = '" + Dept
						+ "' AND a.ASSIGNTO = '" + userName + "' AND a.STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') ");
		@SuppressWarnings("rawtypes")
		List sprintProjectList = SqlProject.list();

		tx.commit();
		session.close();
		return sprintProjectList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<String> getAllOpenProjectList() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query Sql = session.createSQLQuery("select distinct PROJECT from IHP_EMP_DSR_PROJECT_MST");
		@SuppressWarnings("rawtypes")
		List openProjects = Sql.list();
		tx.commit();
		session.close();
		return openProjects;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<String> getSChedularDSRDeptList() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String Dept = user.getDepartment();
		String userName = user.getUsername();
	//	Query Sql = session.createSQLQuery("select distinct DEPARTMENT from IHP_DEPT where STATUS= 1 AND DEPARTMENT = '"+Dept+"'");
		Query Sql = session.createSQLQuery("select distinct DEPARTMENT from IHP_EMP_SPRINT_DEPT_MST where DEPARTMENT = '"+Dept+"'");
		@SuppressWarnings("rawtypes")
		List department = Sql.list();
		tx.commit();
		session.close();
		return department;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<String> getSChedularFreeze(String FREEZECOUNT) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query rowCount = session.createSQLQuery("SELECT count( * ) as  total_record FROM IHP_EMP_SPRINT_ACESS");
		@SuppressWarnings("rawtypes")
		List count = rowCount.list();
		String cc = count.get(0).toString();
		if (FREEZECOUNT.equals("0")) {
			String updatequery = "UPDATE IHP_EMP_SPRINT_ACESS SET FREEZECOUNT =? ";
			Query q = session.createSQLQuery(updatequery);
			q.setString(0, "0");
			q.executeUpdate();
		} else {
			String updatequery = "UPDATE IHP_EMP_SPRINT_ACESS SET FREEZECOUNT =? ";
			Query q = session.createSQLQuery(updatequery);
			q.setString(0, "1");
			q.executeUpdate();
		}
		Query Sql = session.createSQLQuery("select FREEZECOUNT from IHP_EMP_SPRINT_ACESS");
		@SuppressWarnings("rawtypes")
		List count11 = Sql.list();
		tx.commit();
		session.close();
		return count11;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<String> getOnloadFreeze() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query Sql = session.createSQLQuery("select FREEZECOUNT from IHP_EMP_SPRINT_ACESS");
		@SuppressWarnings("rawtypes")
		List freezeCount = Sql.list();
		tx.commit();
		session.close();
		return freezeCount;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<String> getSChedularClose(String closeCount) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query rowCount = session.createSQLQuery("SELECT count( * ) as  closeCount FROM IHP_EMP_SPRINT_CLOSE_ACCESS");
		@SuppressWarnings("rawtypes")
		List count = rowCount.list();
		String cc = count.get(0).toString();
		if (closeCount.equals("0")) {
			String updatequery = "UPDATE IHP_EMP_SPRINT_CLOSE_ACCESS SET CLOSECOUNT =? ";
			Query q = session.createSQLQuery(updatequery);
			q.setString(0, "0");
			q.executeUpdate();
		} else {
			String updatequery = "UPDATE IHP_EMP_SPRINT_CLOSE_ACCESS SET CLOSECOUNT =? ";
			Query q = session.createSQLQuery(updatequery);
			q.setString(0, "1");
			q.executeUpdate();
		}
		Query Sql = session.createSQLQuery("select CLOSECOUNT from IHP_EMP_SPRINT_CLOSE_ACCESS");
		@SuppressWarnings("rawtypes")
		List count11 = Sql.list();
		tx.commit();
		session.close();
		return count11;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<String> getOnloadClose() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query Sql = session.createSQLQuery("select CLOSECOUNT from IHP_EMP_SPRINT_CLOSE_ACCESS");
		@SuppressWarnings("rawtypes")
		List closeCount = Sql.list();
		tx.commit();
		session.close();
		return closeCount;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<String> getSprintStatusReport() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userName = user.getUsername();
		String Dept = user.getDepartment();
		Query Sql = session.createSQLQuery("SELECT MAX(RECORD_ID)FROM IHP_EMP_SPRINT_SCHEDULAR where department='"+Dept+"'");
		@SuppressWarnings("rawtypes")
		List recordId = Sql.list();
		Object aa = recordId.get(0);
		Query sqlStartDate = session
				.createSQLQuery("Select STARTDATES from IHP_EMP_SPRINT_SCHEDULAR where RECORD_ID = " + aa + " ");
		@SuppressWarnings("rawtypes")
		List startDate = sqlStartDate.list();
		String sDate = "" + startDate.get(0);
		Query sqlEndDate = session
				.createSQLQuery("Select ENDDATES from IHP_EMP_SPRINT_SCHEDULAR where RECORD_ID = " + aa + " ");
		@SuppressWarnings("rawtypes")
		List endDate = sqlEndDate.list();
		String eDate = "" + endDate.get(0);
		Query statusResult = session.createSQLQuery("Select STATUS from  IHP_EMP_DSR_MST where USERNAME = '" + userName
				+ "' AND STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') ");
		@SuppressWarnings("rawtypes")
		List statusRes = statusResult.list();
		String flag = "0";
		for (int k = 0; k < statusRes.size(); k++) {
			if (statusRes.get(k).equals("Pending")) {
				flag = "0";
			} else {
				flag = "1";
			}
		}
		tx.commit();
		session.close();
		return statusRes;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<EmployeeSprintMaster> getSprintReportData(String startdate, String enddate, String department,
			String subdepartment) {
		
		StringBuffer sb = new StringBuffer(150);
		sb.append("SELECT RECORD_ID,DEPARTMENT,SUB_DEPARTMENT,PROJECT,TASK,PRIORITY,STATUS,STATUS_PERCENTAGE,STARTDATE,DELIVARYDATE,ENDDATE,ESTIMATED_HRS,SPENT_HRS,ASSIGNTO,REMARK,DEPENDENCIES,SUPERPROJECT,STARTDATES,DELIVARYDATES,ENDDATES from IHP_EMP_SPRINT_MST where ");
		if (startdate != null && !startdate.trim().isEmpty() || enddate != null && !enddate.trim().isEmpty()) {
			sb.append(" STARTDATES BETWEEN to_date('" + startdate +" 12:00:00 AM','mm-dd-yyyy HH:MI:SS am') AND " + "to_date('" + enddate + " 11:59:59 PM', 'mm-dd-yyyy HH:MI:SS pm') ");
		}
		if (department != null && !department.trim().isEmpty() && (!department.equals("Select Department"))) {
			sb.append("AND (DEPARTMENT = '" + department + "') ");
		}
		if (subdepartment != null && !subdepartment.trim().isEmpty()
				&& (!subdepartment.equals("Select Sub-Department"))) {
			sb.append("AND (SUB_DEPARTMENT = '" + subdepartment + "') ");
		}
		sb.append(
				" AND STARTDATES BETWEEN to_date('" + startdate +" 12:00:00 AM','mm-dd-yyyy HH:MI:SS am') AND " + "to_date('" + enddate + " 11:59:59 PM', 'mm-dd-yyyy HH:MI:SS pm')  order by RECORD_ID desc");
		@SuppressWarnings("unused")
		List<EmployeeSprintMaster> employeeInfo = null;
		Session session = sessionFactory.openSession();
		Query sql = session.createSQLQuery(sb.toString()).addScalar("RECORD_ID", Hibernate.INTEGER)
				.addScalar("DEPARTMENT", Hibernate.STRING).addScalar("SUB_DEPARTMENT", Hibernate.STRING)
				.addScalar("PROJECT", Hibernate.STRING).addScalar("TASK", Hibernate.STRING)
				.addScalar("PRIORITY", Hibernate.STRING).addScalar("STATUS", Hibernate.STRING)
				.addScalar("STATUS_PERCENTAGE", Hibernate.STRING).addScalar("STARTDATE", Hibernate.STRING)
				.addScalar("DELIVARYDATE", Hibernate.STRING).addScalar("ENDDATE", Hibernate.STRING)
				.addScalar("ESTIMATED_HRS", Hibernate.STRING).addScalar("SPENT_HRS", Hibernate.STRING)
				.addScalar("ASSIGNTO", Hibernate.STRING).addScalar("REMARK", Hibernate.STRING)
				.addScalar("DEPENDENCIES", Hibernate.STRING).addScalar("SUPERPROJECT", Hibernate.STRING).addScalar("STARTDATES", Hibernate.DATE)
				.addScalar("DELIVARYDATES", Hibernate.DATE).addScalar("ENDDATES", Hibernate.DATE)
				.setResultTransformer(Transformers.aliasToBean(EmployeeSprintMaster.class));
		employeeInfo = (List<EmployeeSprintMaster>) sql.list();
		List<EmployeeSprintMaster> query = (List<EmployeeSprintMaster>) sql.list();
		session.close();
		logger.info("Get Sprint ReportData Data data :: "+query);
		return query;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<EmployeeSprintMaster> getSprintMasterData(String startdate, String enddate) {
		StringBuffer sb = new StringBuffer(150);
		sb.append("SELECT RECORD_ID,DEPARTMENT,SUB_DEPARTMENT,PROJECT,TASK,PRIORITY,STATUS,STATUS_PERCENTAGE,STARTDATE,DELIVARYDATE,ENDDATE,ESTIMATED_HRS,SPENT_HRS,ASSIGNTO,REMARK,DEPENDENCIES,SUPERPROJECT,STARTDATES,DELIVARYDATES,ENDDATES from IHP_EMP_SPRINT_MST where ");
		if (startdate != null && !startdate.trim().isEmpty() || enddate != null && !enddate.trim().isEmpty()) {
			sb.append(" STARTDATES BETWEEN to_date('" + startdate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + enddate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') ");
		}

		sb.append(" OR FLAG=1 order by RECORD_ID desc");
		@SuppressWarnings("unused")
		List<EmployeeSprintMaster> employeeInfo = null;
		Session session = sessionFactory.openSession();
		Query sql = session.createSQLQuery(sb.toString()).addScalar("RECORD_ID", Hibernate.INTEGER)
				.addScalar("DEPARTMENT", Hibernate.STRING).addScalar("SUB_DEPARTMENT", Hibernate.STRING)
				.addScalar("PROJECT", Hibernate.STRING).addScalar("TASK", Hibernate.STRING)
				.addScalar("PRIORITY", Hibernate.STRING).addScalar("STATUS", Hibernate.STRING)
				.addScalar("STATUS_PERCENTAGE", Hibernate.STRING).addScalar("STARTDATE", Hibernate.STRING)
				.addScalar("DELIVARYDATE", Hibernate.STRING).addScalar("ENDDATE", Hibernate.STRING)
				.addScalar("ESTIMATED_HRS", Hibernate.STRING).addScalar("SPENT_HRS", Hibernate.STRING)
				.addScalar("ASSIGNTO", Hibernate.STRING).addScalar("REMARK", Hibernate.STRING)
				.addScalar("DEPENDENCIES", Hibernate.STRING).addScalar("SUPERPROJECT", Hibernate.STRING)
				.addScalar("STARTDATES", Hibernate.DATE).addScalar("ENDDATES", Hibernate.DATE).addScalar("DELIVARYDATE", Hibernate.DATE)
				.setResultTransformer(Transformers.aliasToBean(EmployeeSprintMaster.class));
		employeeInfo = (List<EmployeeSprintMaster>) sql.list();
		List<EmployeeSprintMaster> query = (List<EmployeeSprintMaster>) sql.list();
		session.close();
		logger.info("Get SprintMaster Data data :: "+query);
		return query;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<EmployeeDSRMaster> getAdhocReportData(String startDate, String endDate, String department,
			String subdepartment) {
		Session session = sessionFactory.openSession();
		StringBuffer sb = new StringBuffer(150);
		sb.append(
				"select RECORD_ID,DEPARTMENT,SUB_DEPARTMENT,PROJECT,TASK,PRIORITY,STATUS,STATUS_PERCENTAGE,STARTDATE,DELIVARYDATE,ENDDATE,ESTIMATED_HRS,SPENT_HRS,USERNAME from IHP_EMP_DSR_MST where FLAG ='1' ");
		if (startDate != null && !startDate.trim().isEmpty() || endDate != null && !endDate.trim().isEmpty()) {
			sb.append(" AND STARTDATES BETWEEN to_date('" + startDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + endDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm')  ");
		}
		if (department != null && !department.trim().isEmpty() && (!department.equals("Select Department"))) {
			sb.append("AND (DEPARTMENT = '" + department + "') ");
		}
		if (subdepartment != null && !subdepartment.trim().isEmpty()
				&& (!subdepartment.equals("Select Sub-Department"))) {
			sb.append("AND (SUB_DEPARTMENT = '" + subdepartment + "') ");
		}
		sb.append(" order by USERNAME asc ");
		@SuppressWarnings("unused")
		List<EmployeeDSRMaster> employeeInfo = null;
		Query sql = session.createSQLQuery(sb.toString()).addScalar("RECORD_ID", Hibernate.INTEGER)
				.addScalar("DEPARTMENT", Hibernate.STRING).addScalar("SUB_DEPARTMENT", Hibernate.STRING)
				.addScalar("PROJECT", Hibernate.STRING).addScalar("TASK", Hibernate.STRING)
				.addScalar("PRIORITY", Hibernate.STRING).addScalar("STATUS", Hibernate.STRING)
				.addScalar("STATUS_PERCENTAGE", Hibernate.STRING).addScalar("STARTDATE", Hibernate.STRING)
				.addScalar("DELIVARYDATE", Hibernate.STRING).addScalar("ENDDATE", Hibernate.STRING)
				.addScalar("ESTIMATED_HRS", Hibernate.STRING).addScalar("SPENT_HRS", Hibernate.STRING)
				.addScalar("USERNAME", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(EmployeeDSRMaster.class));
		employeeInfo = (List<EmployeeDSRMaster>) sql.list();
		List<EmployeeDSRMaster> query = (List<EmployeeDSRMaster>) sql.list();
		session.close();
		return query;
	}
	
	@Override
	public List<String> getSprintReportList(String recordID) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		String query = "SELECT RECORD_ID,SUPERPROJECT,DEPARTMENT,SUB_DEPARTMENT,PROJECT,TASK,PRIORITY,STATUS,STATUS_PERCENTAGE,STARTDATES,DELIVARYDATES,ENDDATES,ESTIMATED_HRS,SPENT_HRS,ASSIGNTO,REMARK,DEPENDENCIES,FLAG from IHP_EMP_SPRINT_MST where record_id =" + recordID + " ";		
		@SuppressWarnings("unchecked")
		List<String> sponsorList = this.sessionFactory.getCurrentSession().createSQLQuery(query).list();
		tx.commit();
		session.close();
		if(sponsorList.size()>0)
			return sponsorList;
		return null;
	}
	
	 public void updateRemark(String record_id,String remark,String status,String statusperc)
	   { 
	      Session session = sessionFactory.openSession();
	      Transaction tx = session.beginTransaction();
	      CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		  String Dept = user.getDepartment();
		  String userName = user.getUsername();
			
	      String flag="1";
	      String updatequery = "update IHP_EMP_SPRINT_MST set REMARK = '"+remark+"',STATUS = '"+status+"', STATUS_PERCENTAGE = '"+statusperc+"', UPDATEREMARKFLAG = '"+flag+"' where RECORD_ID='"+record_id+"' ";
	      Query q = session.createSQLQuery(updatequery);
	      q.executeUpdate();
	      session.flush();
	      tx.commit();
	      session.close();
	      logger.info("Updated Remark");
	      
	   }
	 
		@SuppressWarnings("unchecked")
		@Override
		public List<EmployeeDSRMaster> getEmpDSRData(String recordID) {
			Session session = sessionFactory.openSession();
			String SUB_TASK;
			Query Sql1 = session
					.createSQLQuery("select ASSIGNTO from IHP_EMP_SPRINT_MST where RECORD_ID='" + recordID+ "'");
			@SuppressWarnings("rawtypes")
			List assignTo1 = Sql1.list();
			Object assignTo = assignTo1.get(0);
			
			Query Sql2 = session
					.createSQLQuery("select STARTDATES from IHP_EMP_SPRINT_MST where RECORD_ID='" + recordID+ "'");
			@SuppressWarnings("rawtypes")
			List STARTDATE1 = Sql2.list();
			Object STARTDATE = ((List<EmployeeDSRMaster>) STARTDATE1).get(0);
			
			Query Sql3 = session
					.createSQLQuery("select ENDDATES from IHP_EMP_SPRINT_MST where RECORD_ID='" + recordID+ "'");
			@SuppressWarnings("rawtypes")
			List ENDDATE1 = Sql3.list();
			Object ENDDATE = ((List<EmployeeDSRMaster>) ENDDATE1).get(0);
			
			Query SqlUname = session
					.createSQLQuery("select SUB_DEPARTMENT from IHP_EMP_DSR_USER_MAP where USERNAME='" + assignTo + "'");
			@SuppressWarnings("rawtypes")
			List empSubDept1 = SqlUname.list();
			Object empSubDept = empSubDept1.get(0);
			
			Query deptname= session
					.createSQLQuery("select distinct DEPARTMENT from IHP_EMP_DSR_MST where USERNAME='" + assignTo + "'");
			@SuppressWarnings("rawtypes")
			List deptnamelist = deptname.list();
			Object empDept = deptnamelist.get(0);
			
			
			List sprintAllTask = null;

			Query dsrAllSUPERPORJECT = session.createSQLQuery("Select SUPERPROJECT from IHP_EMP_DSR_MST where DEPARTMENT='" + empDept
					+ "' AND STARTDATES between to_date('" + STARTDATE +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + ENDDATE + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') AND USERNAME='" + assignTo + "'");
			@SuppressWarnings("rawtypes")
			List sprintAllsuper = dsrAllSUPERPORJECT.list();
			for (int sup = 0;sup < sprintAllsuper.size(); sup++) {
				
			for (int ii = 0; ii < empSubDept1.size(); ii++) {
			Query dsrAllTask = session.createSQLQuery("Select TASK from IHP_EMP_SPRINT_MST where SUB_DEPARTMENT='" + empSubDept1.get(ii)
					+ "' AND STARTDATES between to_date('" + STARTDATE +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + ENDDATE + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm')  AND ASSIGNTO='" + assignTo + "'   AND RECORD_ID='" + recordID+ "' ");
			@SuppressWarnings("rawtypes")
			List sprintAllTask1 = dsrAllTask.list();
			sprintAllTask= sprintAllTask1;
			for (int i = 0; i < sprintAllTask.size(); i++) {
				Query subtasklist = session
						.createSQLQuery("Select SUB_TASK as SUB_TASK from IHP_EMP_DSR_MST where DEPARTMENT='" + empSubDept1.get(ii)
								+ "' AND STARTDATES between to_date('" + STARTDATE +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + ENDDATE + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm')  AND  USERNAME='" + assignTo + "' AND TASK='" + sprintAllTask.get(i) + "'  "); 
				@SuppressWarnings("rawtypes")
				List subtaskList = subtasklist.list();
				
				if(subtaskList.contains(null))
				{
					 SUB_TASK = "NA";
				}
				
			StringBuffer sb = new StringBuffer(150);
			sb.append(
					"select RECORD_ID,DEPARTMENT,SUB_DEPARTMENT,PROJECT,TASK,SUB_TASK,PRIORITY,STARTDATE,DELIVARYDATE,ENDDATE,ESTIMATED_HRS,SPENT_HRS,STATUS,STATUS_PERCENTAGE,USERNAME,STARTDATES,DELIVARYDATES,ENDDATES from IHP_EMP_DSR_MST where USERNAME='" + assignTo + "' AND SUB_DEPARTMENT = '"+empSubDept1.get(ii)+"' AND STARTDATES between to_date('" + STARTDATE +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + ENDDATE + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm')  AND TASK='" + sprintAllTask.get(i) + "'   ");
			sb.append(" order by STARTDATES asc");
			@SuppressWarnings("unused")
			List<EmployeeDSRMaster> employeeInfo = null;
			Query sql = session.createSQLQuery(sb.toString()).addScalar("RECORD_ID", Hibernate.INTEGER)
					.addScalar("DEPARTMENT", Hibernate.STRING).addScalar("SUB_DEPARTMENT", Hibernate.STRING)
					.addScalar("PROJECT", Hibernate.STRING).addScalar("TASK", Hibernate.STRING).addScalar("SUB_TASK", Hibernate.STRING)
					.addScalar("PRIORITY", Hibernate.STRING).addScalar("STARTDATE", Hibernate.STRING).addScalar("DELIVARYDATE", Hibernate.STRING)
					.addScalar("ENDDATE", Hibernate.STRING).addScalar("ESTIMATED_HRS", Hibernate.STRING).addScalar("SPENT_HRS", Hibernate.STRING)
					.addScalar("STATUS", Hibernate.STRING).addScalar("STATUS_PERCENTAGE", Hibernate.STRING).addScalar("USERNAME", Hibernate.STRING).addScalar("STARTDATES", Hibernate.DATE).addScalar("DELIVARYDATES", Hibernate.DATE)
					.addScalar("ENDDATES", Hibernate.DATE)
					.setResultTransformer(Transformers.aliasToBean(EmployeeDSRMaster.class));
			employeeInfo = (List<EmployeeDSRMaster>) sql.list();
			List<EmployeeDSRMaster> query = (List<EmployeeDSRMaster>) sql.list();
			session.close();
			return query;
			}
			}
			
		}
			logger.info("DSR data of task :: "+sprintAllTask);
			return sprintAllTask;
		}
		
		@SuppressWarnings("unchecked")
		@Override
		public List<String> getSubDeptList(String dept) {
			CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userName = user.getUsername();
			Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			Query Sql = session.createSQLQuery(
					"select distinct SUB_DEPARTMENT from IHP_EMP_DSR_USER_MAP where DEPARTMENT = '" + dept + "' AND USERNAME= '" +userName+ "' ");
			@SuppressWarnings("rawtypes")
			List statusPerList = Sql.list();
			tx.commit();
			session.close();
			return statusPerList;
		}
		
		
		@SuppressWarnings("unchecked")
		@Override
		public List<String> getSubDeptToSuperProject(String subDepartment) {
		
			CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String Dept = user.getDepartment();
			String userName = user.getUsername();
			Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			Query scheRecId = session.createSQLQuery("SELECT MAX(RECORD_ID)FROM IHP_EMP_SPRINT_SCHEDULAR where department='"+Dept+"'");
			@SuppressWarnings("rawtypes")
			List schedularRecordId = scheRecId.list();
			Object schRecordId = schedularRecordId.get(0);
			Query startDateGet = session.createSQLQuery(
					"Select STARTDATES from IHP_EMP_SPRINT_SCHEDULAR where RECORD_ID='" + schRecordId + "'  ");
			@SuppressWarnings("rawtypes")
			List startDateNew = startDateGet.list();
			Object sDate = startDateNew.get(0);
			Query Sql2 = session
					.createSQLQuery("Select ENDDATES from IHP_EMP_SPRINT_SCHEDULAR where RECORD_ID='" + schRecordId + "'");
			@SuppressWarnings("rawtypes")
			List endDateNew = Sql2.list();
			Object eDate = endDateNew.get(0);
			Query Sql = session.createSQLQuery("select DISTINCT a.SUPERPROJECT from IHP_EMP_SPRINT_MST a where a.DEPARTMENT = '"
					+ Dept + "' AND a.SUB_DEPARTMENT = '" + subDepartment + "' AND a.ASSIGNTO='" + userName
					+ "' AND a.STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') ");
			@SuppressWarnings("rawtypes")
			List superproject = Sql.list();
			tx.commit();
			session.close();
			return superproject;
		}
		
		@SuppressWarnings("unchecked")
		@Override
		public List<String> getSubDeptToProject(String subDepartment, String superproject) {
		
			CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String Dept = user.getDepartment();
			String userName = user.getUsername();
			Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			Query scheRecId = session.createSQLQuery("SELECT MAX(RECORD_ID)FROM IHP_EMP_SPRINT_SCHEDULAR where department='"+Dept+"'");
			@SuppressWarnings("rawtypes")
			List schedularRecordId = scheRecId.list();
			Object schRecordId = schedularRecordId.get(0);
			Query startDateGet = session.createSQLQuery(
					"Select STARTDATES from IHP_EMP_SPRINT_SCHEDULAR where RECORD_ID='" + schRecordId + "'  ");
			@SuppressWarnings("rawtypes")
			List startDateNew = startDateGet.list();
			Object sDate = startDateNew.get(0);
			Query Sql2 = session
					.createSQLQuery("Select ENDDATES from IHP_EMP_SPRINT_SCHEDULAR where RECORD_ID='" + schRecordId + "'");
			@SuppressWarnings("rawtypes")
			List endDateNew = Sql2.list();
			Object eDate = endDateNew.get(0);
			Query Sql = session.createSQLQuery("select DISTINCT a.PROJECT from IHP_EMP_SPRINT_MST a where a.DEPARTMENT = '"
					+ Dept + "' AND a.SUB_DEPARTMENT = '" + subDepartment + "' AND a.ASSIGNTO='" + userName
					+ "' AND a.STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') ");
			@SuppressWarnings("rawtypes")
			List project = Sql.list();
			tx.commit();
			session.close();
			return project;
		}
		
		@SuppressWarnings("unchecked")
		@Override
		public List<String> getSprintTaskList() {
			Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String Dept = user.getDepartment();
			String userName = user.getUsername();
			Query Sql = session.createSQLQuery("SELECT MAX(RECORD_ID)FROM IHP_EMP_SPRINT_SCHEDULAR where department='"+Dept+"'");
			@SuppressWarnings("rawtypes")
			List recordId = Sql.list();
			Object aa = recordId.get(0);
			Query sqlStartDate = session
					.createSQLQuery("Select STARTDATES from IHP_EMP_SPRINT_SCHEDULAR where RECORD_ID = " + aa + " ");
			@SuppressWarnings("rawtypes")
			List startDate = sqlStartDate.list();
			String sDate = "" + startDate.get(0);
			Query Sql2 = session.createSQLQuery("SELECT MAX(RECORD_ID)FROM IHP_EMP_SPRINT_SCHEDULAR  where department='"+Dept+"'");
			@SuppressWarnings("rawtypes")
			List recordId2 = Sql2.list();
			Object aa2 = recordId2.get(0);
			Query sqlEndDate = session
					.createSQLQuery("Select ENDDATES from IHP_EMP_SPRINT_SCHEDULAR where RECORD_ID = " + aa2 + " ");
			@SuppressWarnings("rawtypes")
			List endDate = sqlEndDate.list();
			String eDate = "" + endDate.get(0);
			
			Query SqlProject = session
					.createSQLQuery("select TASK from IHP_EMP_SPRINT_MST a where a.DEPARTMENT = '" + Dept
							+ "' AND a.ASSIGNTO = '" + userName + "' AND a.STARTDATES between to_date('" + sDate +" 12:00:00 AM','yyyy-mm-dd HH:MI:SS am') AND " + "to_date('" + eDate + " 11:59:59 PM', 'yyyy-mm-dd HH:MI:SS pm') ");
			@SuppressWarnings("rawtypes")
			List sprintProjectList = SqlProject.list();
			tx.commit();
			session.close();
			logger.info("sprint SprintTaskList  :: "+sprintProjectList);
			return sprintProjectList;
		}
		
		@SuppressWarnings("unchecked")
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
		
		@SuppressWarnings("unchecked")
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
