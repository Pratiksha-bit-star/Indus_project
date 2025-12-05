package com.indus.source.service;
import java.util.List;
import com.indus.source.export.ExportData;
import com.indus.source.process.ClobAllLead;
public interface HistorySourceService {
	public List<ClobAllLead> getHistory(String emailid , String mobno , String recordId,String clientname);
	public List<ExportData> getExport(String statdate, String enddate, String callerName, String leadStatus, String source) ;
	public List<ExportData> getFollowUpExport(String statdate, String enddate, String callerName, String leadStatus, String source);
}
