package com.indus.source.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.indus.source.dao.GraphDAO;
import com.indus.source.form.Source;
@Service
public class GraphHistoryServiceImpl implements GraphHistoryService
{
	@Autowired
	private GraphDAO graphdao;	
	
	@Override
	public List<Source> getExport(String startdate,String enddate, String query)
	{
	   return graphdao.getSourceThroughLeads(startdate, enddate,query);		
	}
	
	@Transactional
	public String getSourceThroughDataCount(String startdate, String enddate,String graphFor,String cityName)
	{
		 return graphdao.getSourceThroughDataCount(startdate,enddate,graphFor,cityName);	
	}
	
	@Transactional
	public String getTrDataCount(String startdate, String enddate,String status, String payOption, String sourceSite,String salestype, String leadFrom)
	{
		return graphdao.getTrDataCount(startdate,enddate,status,payOption,sourceSite,salestype,leadFrom);	
	}
	
	@Transactional
	public String getLMSBarGraphData(String startdate, String enddate,Integer checkBarvalue) 
	{
		return graphdao.getLMSBarGraphData(startdate, enddate,checkBarvalue);	
	}
	
	@Transactional
	public String getLMSPieGraphData(String startdate, String enddate) 
	{
		return graphdao.getLMSPieGraphData(startdate, enddate);	
	}
}
