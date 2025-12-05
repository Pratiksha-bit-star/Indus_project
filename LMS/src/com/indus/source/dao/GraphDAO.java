package com.indus.source.dao;
import java.util.List;
import com.indus.source.form.Source;
public interface GraphDAO 
{
	public String getSourceThroughDataCount(String startdate, String enddate,String graphFor,String cityName);
	public List<Source> getSourceThroughLeads(String startdate, String enddate, String query);
	public String getTrDataCount(String startdate, String enddate,String status, String payOption, String sourceSite,String salestype, String leadFrom); 
	public String getLMSBarGraphData(String startDate, String endDate,Integer checkBarvalue);
	public String getLMSPieGraphData(String startDate, String endDate);
}