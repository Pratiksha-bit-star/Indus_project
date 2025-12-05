package com.indus.source.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.indus.constant.UtilityClass;
import com.indus.source.dao.MswipeDao;
import com.indus.source.form.MswipeFollowup;
import com.indus.source.form.MswipeProduct;
import com.indus.source.form.MswipeRunner;
import com.indus.source.form.MswipeTransactionReport;

@Service
public class MswipeMasterServiceImpl implements MswipeMasterService 
{
	
	static final Logger logger = Logger.getLogger(MswipeMasterServiceImpl.class);
	
	@Autowired
	MswipeDao mswipedao;
	
	public List<MswipeTransactionReport> viewTransactionReport(Date startDate, Date endDate)
	{   
        if(UtilityClass.checkIfNull(startDate, endDate))
        {
           return new ArrayList<MswipeTransactionReport>();
        }
        
        if(endDate != null)
        {
        	endDate = UtilityClass.addDaysToDate(endDate, 1);
        }

     	return mswipedao.viewTransactionReport(startDate, endDate);
	}

	@Override
	public List<MswipeTransactionReport> getExport(Date startDate, Date endDate)
	{
        if(UtilityClass.checkIfNull(startDate, endDate))
        {
           return new ArrayList<MswipeTransactionReport>();
        }
        
        if(endDate != null)
        {
        	endDate = UtilityClass.addDaysToDate(endDate, 1);
        }
        return mswipedao.viewTransactionReport(startDate, endDate);
	}

	@Override
	public List<MswipeFollowup> viewFollowupReport(Date startDate, Date endDate, Integer mmid) 
	{ 
        if(UtilityClass.checkIfNull(startDate, endDate))
        {
           return new ArrayList<MswipeFollowup>();
        }
        
        if(endDate != null)
        {
        	endDate = UtilityClass.addDaysToDate(endDate, 1);
        }
        
		return mswipedao.viewFollowupReport(startDate, endDate, mmid) ;
	}

	@Override
	public List<MswipeRunner> listMswipeRunners() {
		
		return mswipedao.listMswipeRunners();
		
	}
	
	@Override
	public List<MswipeProduct> listMswipeProducts() 
	{    
	   return mswipedao.listMswipeProducts();	      
	}
}
