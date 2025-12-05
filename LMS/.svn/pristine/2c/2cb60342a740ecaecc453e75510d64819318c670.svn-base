package com.indus.source.dao;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.time.DateUtils;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.indus.source.form.IhpInfomail;

@Repository
public class QueueDataFetchingDaoImpl implements QueueDataFetchingDao{
		
	@Autowired
	private SessionFactory sessionFactory; 

	@Override
	public List<IhpInfomail> getDataFetchDao(Date startdate, Date enddate, String source, String mailType) 
	{
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Date nendDate = DateUtils.addDays(enddate, +1);
		Criteria criteria = session.createCriteria(IhpInfomail.class);
		criteria.add(Restrictions.between("currentDate", startdate, nendDate));	
		if( source != null && !source.trim().isEmpty())
		{
			criteria.add(Restrictions.eq("source", source));
		}
		
		if( mailType != null && !mailType.trim().isEmpty())
		{
			criteria.add(Restrictions.eq("mailType", mailType));
		}

		@SuppressWarnings("unchecked")
		List<IhpInfomail> listmail = (List<IhpInfomail>)criteria.list();
		
      session.flush();
		tx.commit();
		session.close();
		return listmail;
	}


	

	
}
