package com.indus.source.service;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.indus.source.dao.QueueDataFetchingDao;
import com.indus.source.form.IhpInfomail;

@Service
public class QueueDataFetchingServiceImpl implements QueueDataFetchingService
{
	
	@Autowired
	private QueueDataFetchingDao datafecthdao; 
	

	@Override
	public List<IhpInfomail> getMailData(Date startdate, Date enddate, String source, String mailType) {
		return datafecthdao.getDataFetchDao(startdate,enddate,source,mailType);
	}
	
	

}
