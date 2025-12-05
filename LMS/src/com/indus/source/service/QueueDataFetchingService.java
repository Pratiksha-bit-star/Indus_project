package com.indus.source.service;

import java.util.Date;
import java.util.List;

import com.indus.source.form.IhpInfomail;

public interface QueueDataFetchingService 
{	
   List<IhpInfomail> getMailData(Date startdate, Date enddate, String source, String mailType);		
}
