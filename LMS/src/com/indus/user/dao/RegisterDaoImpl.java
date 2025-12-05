package com.indus.user.dao;
import java.util.List;
import org.apache.log4j.Logger;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.indus.security.Cache;
import com.indus.source.form.Relation;
import com.indus.user.model.Department;
import com.indus.user.model.Designation;
import com.indus.user.model.User;
@Repository
public class RegisterDaoImpl implements RegisterDao {
	@Autowired
	private SessionFactory sessionFactory;
	@Autowired
   private Cache cache;	
	static Logger logger = Logger.getLogger(RegisterDaoImpl.class);
	@Override
	public List<Designation> getDesignation() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = session.createQuery("select designation from Designation as designation where designation.status = 1");
		@SuppressWarnings("unchecked")
		List<Designation> desiglist = (List<Designation>) query.list();
		session.flush();
		tx.commit();
		session.close();
		return desiglist;
	}
	@Override
	public List<Department> getDept( int enabled ) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria cr = session.createCriteria(Department.class);
		if( enabled == 1)
		{
		   cr.add(Restrictions.eq("status", enabled)); 
		}
		cr.addOrder(Order.asc("dept"));
		@SuppressWarnings("unchecked")
		List<Department> deptList = (List<Department>) cr.list();
		session.flush();
		tx.commit(); 
		session.close();
		return deptList;
	}
	@Override
	public List<User> listUser() 
	{
	   List<User> userList = cache.getUserList();
	   if(userList != null)
	   {
	      return userList;
	   }
		Session session = sessionFactory.openSession();
		logger.info("Class : " + User.class);
		Criteria cr = session.createCriteria(User.class);
		@SuppressWarnings("unchecked")
		List<User> usersList = cr.list();
		session.close();
		cache.setUserList(usersList);
		return usersList;
	}
	@Override
	public List<String> getUserList() 
	{
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query query = session.createSQLQuery("SELECT DISTINCT EMP_USERNAME from IHP_EMPLOYEEPROFILE where DEPARTMENT = 'PHC' UNION ALL select DISTINCT EMP_FIRSTNAME from IHP_EMPLOYEEPROFILE where DEPARTMENT = 'CORPORATE'");
		@SuppressWarnings("unchecked")
		List<String> usersList =  query.list();
		session.flush();
		tx.commit();
		session.close();
		return usersList;
	}

	@Override
	public List<Relation> getRelation(int enabled) {
			Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		
		Criteria cr = session.createCriteria(Relation.class);
		if( enabled == 1)
		{
		   cr.add(Restrictions.eq("enabled", true)); 
		}
		cr.addOrder(Order.asc("relation"));

		@SuppressWarnings("unchecked")
		List<Relation> relationtList = (List<Relation>) cr.list();

		session.flush();
		tx.commit(); 
		session.close();
		return relationtList;
	}
	@Override
	public List<Relation> getAllRelation() {
		 Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			Query Sql = session.createSQLQuery("SELECT RELATION FROM IHP_RELATION_MASTER");
			@SuppressWarnings("rawtypes")
			List relationlist =  Sql.list();
			tx.commit();
			session.close();
			System.out.println("relationlist="+relationlist);
		    return relationlist;
	}
}
