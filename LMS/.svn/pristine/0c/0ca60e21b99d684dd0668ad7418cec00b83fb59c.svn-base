package com.indus.source.export;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import jxl.write.Label;
import jxl.write.WritableCellFormat;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import org.springframework.web.servlet.view.document.AbstractJExcelView;
import com.indus.source.model.LMSReport;
public class LMSReportExport extends AbstractJExcelView {

	@Override
	protected void buildExcelDocument(Map<String, Object> model, WritableWorkbook workbook, HttpServletRequest request, HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<LMSReport> listLMS = (List<LMSReport>) model.get("dataExportLMS");
		WritableSheet sheet = workbook.createSheet("LMS Data Export", 0);
		for (int i = 0; i <= 9; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "Record ID"));
		sheet.addCell(new Label(1, 0, "Name"));
		sheet.addCell(new Label(2, 0, "Age"));
		sheet.addCell(new Label(3, 0, "Gender"));
		sheet.addCell(new Label(4, 0, "Cell No"));
		sheet.addCell(new Label(5, 0, "Email"));
		sheet.addCell(new Label(6, 0, "Query"));
		sheet.addCell(new Label(7, 0, "Source"));
		sheet.addCell(new Label(8, 0, "Source Through"));
		sheet.addCell(new Label(9, 0, "City"));
		sheet.addCell(new Label(10, 0, "Created By"));
		sheet.addCell(new Label(11, 0, "Updated By"));
		sheet.addCell(new Label(12, 0, "Sources Site"));
		sheet.addCell(new Label(13, 0, "Page Type"));
		sheet.addCell(new Label(14, 0, "Lead From"));
		sheet.addCell(new Label(15, 0, "UTM Source"));
		sheet.addCell(new Label(16, 0, "UTM Medium"));
		sheet.addCell(new Label(17, 0, "UTM Campaign"));
		sheet.addCell(new Label(18, 0, "UTM Term"));
		sheet.addCell(new Label(19, 0, "UTM Group"));
		sheet.addCell(new Label(20, 0, "UTM Device"));
		sheet.addCell(new Label(21, 0, "OTP Verified"));
		sheet.addCell(new Label(22, 0, "Lead Creation Date"));
		sheet.addCell(new Label(23, 0, "Lead Assigned Date"));
		sheet.addCell(new Label(24, 0, "Lead FollowUp Date"));
		sheet.addCell(new Label(25, 0, "Duration for First FollowUp"));
		sheet.addCell(new Label(26, 0, "Sub Status"));
		sheet.addCell(new Label(27, 0, "Status"));
		sheet.addCell(new Label(28, 0, "Lead Status"));
		sheet.addCell(new Label(29, 0, "Valid/Invalid"));
		sheet.addCell(new Label(30, 0, "Valid/Invalid Reason"));
		sheet.addCell(new Label(31, 0, "Pacakge Pitched"));
		sheet.addCell(new Label(32, 0, "Customer Rating"));
		sheet.addCell(new Label(33, 0, "Covid-19 Status"));
		sheet.addCell(new Label(34, 0, "s_100_ML"));
		sheet.addCell(new Label(35, 0, "s_200_ML"));
		sheet.addCell(new Label(36, 0, "s_500_ML"));
		sheet.addCell(new Label(37, 0, "s_1_LTS"));
		sheet.addCell(new Label(38, 0, "s_5_LTS"));
		sheet.addCell(new Label(39, 0, "s_10_LTS"));
		sheet.addCell(new Label(40, 0, "MemberId"));

		int rowCount = 1;

		for (LMSReport lmsReport : listLMS) {
			sheet.addCell(new Label(0, rowCount, new Integer(lmsReport.getRecordId()).toString()));
			if(lmsReport.getFullName() != null)
			{
				sheet.addCell(new Label(1, rowCount, lmsReport.getFullName()));
			} 
			else 
			{
				sheet.addCell(new Label(1, rowCount, "N/A")); 
			}
			if(lmsReport.getAge() != null)
			{
				sheet.addCell(new Label(2, rowCount, lmsReport.getAge()));
			} 
			else 
			{
				sheet.addCell(new Label(2, rowCount, "N/A")); 
			}
			if(lmsReport.getGender() != null)
			{
				sheet.addCell(new Label(3, rowCount, lmsReport.getGender()));
			} 
			else 
			{
				sheet.addCell(new Label(3, rowCount, "N/A")); 
			}
			if(lmsReport.getContactNo() != null)
			{
				sheet.addCell(new Label(4, rowCount, lmsReport.getContactNo()));
			} 
			else 
			{
				sheet.addCell(new Label(4, rowCount, "N/A")); 
			}
			if(lmsReport.getEmailId() != null)
			{
				sheet.addCell(new Label(5, rowCount, lmsReport.getEmailId()));
			} 
			else 
			{
				sheet.addCell(new Label(5, rowCount, "N/A")); 
			}
			if(lmsReport.getQuery() != null)
			{
				sheet.addCell(new Label(6, rowCount, lmsReport.getQuery()));
			} 
			else 
			{
				sheet.addCell(new Label(6, rowCount, "N/A")); 
			}
			if(lmsReport.getSource() != null)
			{
				sheet.addCell(new Label(7, rowCount, lmsReport.getSource()));
			} 
			else 
			{
				sheet.addCell(new Label(7, rowCount, "N/A")); 
			}			
			if(lmsReport.getSourceThrough() != null)
			{
				sheet.addCell(new Label(8, rowCount, lmsReport.getSourceThrough()));
			} 
			else 
			{
				sheet.addCell(new Label(8, rowCount, "N/A")); 
			}
			if(lmsReport.getCity() != null)
			{
				sheet.addCell(new Label(9, rowCount, lmsReport.getCity()));
			} 
			else 
			{
				sheet.addCell(new Label(9, rowCount, "N/A")); 
			}
			if(lmsReport.getCreatedBy() != null)
			{
				sheet.addCell(new Label(10, rowCount, lmsReport.getCreatedBy()));
			} 
			else 
			{
				sheet.addCell(new Label(10, rowCount, "N/A")); 
			}
			if(lmsReport.getUpdatedBy() != null)
			{
				sheet.addCell(new Label(11, rowCount, lmsReport.getUpdatedBy()));
			} 
			else 
			{
				sheet.addCell(new Label(11, rowCount, "N/A")); 
			}
			if(lmsReport.getSourceSite() != null)
			{
				sheet.addCell(new Label(12, rowCount, lmsReport.getSourceSite()));
			} 
			else 
			{
				sheet.addCell(new Label(12, rowCount, "N/A")); 
			}
			if(lmsReport.getPage_type() != null)
			{
				sheet.addCell(new Label(13, rowCount, lmsReport.getPage_type()));
			} 
			else 
			{
				sheet.addCell(new Label(13, rowCount, "N/A")); 
			}
			if(lmsReport.getReferer() != null)
			{
				sheet.addCell(new Label(14, rowCount, lmsReport.getReferer()));
			} 
			else 
			{
				sheet.addCell(new Label(14, rowCount, "N/A"));
			}
			if(lmsReport.getUtm_source() != null)
			{
				sheet.addCell(new Label(15, rowCount, lmsReport.getUtm_source()));
			} 
			else 
			{
				sheet.addCell(new Label(15, rowCount, "N/A"));
			}
			if(lmsReport.getUtm_medium() != null)
			{
				sheet.addCell(new Label(16, rowCount, lmsReport.getUtm_medium()));
			} 
			else 
			{
				sheet.addCell(new Label(16, rowCount, "N/A"));
			}
			if(lmsReport.getUtm_campaign() != null)
			{
				sheet.addCell(new Label(17, rowCount, lmsReport.getUtm_campaign()));
			} 
			else 
			{
				sheet.addCell(new Label(17, rowCount, "N/A"));
			}
			if(lmsReport.getUtm_term() != null)
			{
				sheet.addCell(new Label(18, rowCount, lmsReport.getUtm_term()));
			} 
			else 
			{
				sheet.addCell(new Label(18, rowCount, "N/A"));
			}
			if(lmsReport.getUtm_group() != null)
			{
				sheet.addCell(new Label(19, rowCount, lmsReport.getUtm_group()));
			} 
			else 
			{
				sheet.addCell(new Label(19, rowCount, "N/A"));
			}
			if(lmsReport.getUtm_device() != null)
			{
				sheet.addCell(new Label(20, rowCount, lmsReport.getUtm_device()));
			} 
			else 
			{
				sheet.addCell(new Label(20, rowCount, "N/A"));
			}
			if(lmsReport.getOtpv() != null)
			{
				sheet.addCell(new Label(21, rowCount, lmsReport.getOtpv()));
			} 
			else 
			{
				sheet.addCell(new Label(21, rowCount, "N/A"));
			}
			if(lmsReport.getLeadDate() != null) 
            {
             sheet.addCell(new Label(22, rowCount, lmsReport.getLeadDate()));
            }
			if(lmsReport.getAssignDate() != null) 
            {
            sheet.addCell(new Label(23, rowCount, lmsReport.getAssignDate()));
            }
			if(lmsReport.getFollowupDate() != null)
			{
				sheet.addCell(new Label(24, rowCount, lmsReport.getFollowupDate()));
			} 
			else 
			{
				sheet.addCell(new Label(24, rowCount, "N/A"));
			}
			if(lmsReport.getFollowCreDate() != null)
			{
				sheet.addCell(new Label(25, rowCount, lmsReport.getFollowCreDate()));
			} 
			else 
			{
				sheet.addCell(new Label(25, rowCount, "N/A"));
			}
			if(lmsReport.getSubstatus() != null)
			{
				sheet.addCell(new Label(26, rowCount, lmsReport.getSubstatus()));
			} 
			else 
			{
				sheet.addCell(new Label(26, rowCount, "N/A"));
			}
			if(lmsReport.getStatus() != null)
			{
				sheet.addCell(new Label(27, rowCount, lmsReport.getStatus()));
			} 
			else 
			{
				sheet.addCell(new Label(27, rowCount, "N/A"));
			}
			if(lmsReport.getLeadStatus() != null)
			{
				sheet.addCell(new Label(28, rowCount, lmsReport.getLeadStatus()));
			} 
			else 
			{
				sheet.addCell(new Label(28, rowCount, "N/A"));
			}
			if(lmsReport.getValidInvalid() != null)
			{
				sheet.addCell(new Label(29, rowCount, lmsReport.getValidInvalid()));
			} 
			else 
			{
				sheet.addCell(new Label(29, rowCount, "N/A"));
			}
			if(lmsReport.getValidInvalidReason() != null)
			{
				sheet.addCell(new Label(30, rowCount, lmsReport.getValidInvalidReason()));
			} 
			else 
			{
				sheet.addCell(new Label(30, rowCount, "N/A"));
			}
			if(lmsReport.getPkg_pitched() != null)
			{
				sheet.addCell(new Label(31, rowCount, lmsReport.getPkg_pitched()));
			} 
			else 
			{
				sheet.addCell(new Label(31, rowCount, "N/A"));
			}	
			if(lmsReport.getRate_Cust() != null)
			{
				sheet.addCell(new Label(32, rowCount, lmsReport.getRate_Cust()));
			} 
			else 
			{
				sheet.addCell(new Label(32, rowCount, "N/A"));
			}
			if(lmsReport.getCovid_19_result() != null)
			{
				sheet.addCell(new Label(33, rowCount, lmsReport.getCovid_19_result()));
			} 
			else 
			{
				sheet.addCell(new Label(33, rowCount, "N/A"));
			}
			if(lmsReport.getS_100_ML()!= null){
				sheet.addCell(new Label(34, rowCount, lmsReport.getS_100_ML().toString()));
			} else {
				sheet.addCell(new Label(34, rowCount, "N/A"));
			}
			if(lmsReport.getS_200_ML()!= null){
				sheet.addCell(new Label(35, rowCount, lmsReport.getS_200_ML().toString()));
			} else {
				sheet.addCell(new Label(35, rowCount, "N/A"));
			}
			if(lmsReport.getS_500_ML()!= null){
				sheet.addCell(new Label(36, rowCount, lmsReport.getS_500_ML().toString()));
			} else {
				sheet.addCell(new Label(36, rowCount, "N/A"));
			}
			if(lmsReport.getS_1_LTS()!= null){
				sheet.addCell(new Label(37, rowCount, lmsReport.getS_1_LTS().toString()));
			} else {
				sheet.addCell(new Label(37, rowCount, "N/A"));
			}
			if(lmsReport.getS_5_LTS()!= null){
				sheet.addCell(new Label(38, rowCount, lmsReport.getS_5_LTS().toString()));
			} else {
				sheet.addCell(new Label(38, rowCount, "N/A"));
			}
			if(lmsReport.getS_10_LTS()!= null){
				sheet.addCell(new Label(39, rowCount, lmsReport.getS_10_LTS().toString()));
			} else {
				sheet.addCell(new Label(39, rowCount, "N/A"));
			}
			if(lmsReport.getMEMBER_ID()!= null){
				sheet.addCell(new Label(40, rowCount, lmsReport.getMEMBER_ID().toString()));
			} else {
				sheet.addCell(new Label(40, rowCount, "N/A"));
			}
			rowCount++;
		}
		
	}

}
