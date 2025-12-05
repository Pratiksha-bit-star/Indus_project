package com.indus.source.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.indus.source.dao.HistoryDAO;
import com.indus.source.export.ExportData;
import com.indus.source.process.ClobAllLead;
@Service
public class HistoryServiceImpl implements HistorySourceService{
	
	@Autowired
	private HistoryDAO historyDAO;

	
	@Transactional
	public List<ClobAllLead> getHistory(String emailid, String mobno , String recordId,String clientname) {
		
		return historyDAO.getHistory(emailid, mobno, recordId,clientname);
	}
	@Transactional
	public List<ExportData> getExport(String statdate, String enddate, String callerName, String leadStatus, String source)  {
		
		return historyDAO.getExport(statdate, enddate, callerName, leadStatus, source) ;
	}
	@Transactional
	public List<ExportData> getFollowUpExport(String statdate, String enddate, String callerName, String leadStatus, String source) {
		
		return historyDAO.getFollowUpExport(statdate, enddate, callerName, leadStatus, source);
	}
	
	
}
