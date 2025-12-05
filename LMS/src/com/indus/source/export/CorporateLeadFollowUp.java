package com.indus.source.export;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import jxl.write.Label;
import jxl.write.WritableCellFormat;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import org.springframework.web.servlet.view.document.AbstractJExcelView;
import com.indus.source.model.CorporateLead;
public class CorporateLeadFollowUp extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			WritableWorkbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<CorporateLead> listCorp = (List<CorporateLead>) model
				.get("dataExportFollowUp");
		WritableSheet sheet = workbook.createSheet(
				"Corporate FollowUp Data Export", 0);
		for (int i = 0; i <= 9; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(
				new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "Record ID"));
		sheet.addCell(new Label(1, 0, "Update Date"));
		sheet.addCell(new Label(2, 0, "Next Followup Date"));
		sheet.addCell(new Label(3, 0, "Next Followup Type"));
		sheet.addCell(new Label(4, 0, "Current Followup Type"));
		sheet.addCell(new Label(5, 0, "No Of Followups"));
		sheet.addCell(new Label(6, 0, "Feedback"));
		sheet.addCell(new Label(7, 0, "Contact Person"));
		sheet.addCell(new Label(8, 0, "Contact No"));
		sheet.addCell(new Label(9, 0, "Company Name"));
		sheet.addCell(new Label(10, 0, "Designation"));
		sheet.addCell(new Label(11, 0, "Email id"));
		sheet.addCell(new Label(12, 0, "City"));
		sheet.addCell(new Label(13, 0, "No. of Employees"));
		sheet.addCell(new Label(14, 0, "Query"));
		sheet.addCell(new Label(15, 0, "Current Assignee"));
		sheet.addCell(new Label(16, 0, "Assignee Name"));
		sheet.addCell(new Label(17, 0, "Coverage Location"));
		sheet.addCell(new Label(18, 0, "Product Name"));
		sheet.addCell(new Label(19, 0, "SubProduct Name"));
		sheet.addCell(new Label(20, 0, "Contract Value"));
		sheet.addCell(new Label(21, 0, "Status of Enquiry"));
		sheet.addCell(new Label(22, 0, "Reason for Status of Enquiry"));
		sheet.addCell(new Label(23, 0, "Substatus"));
		sheet.addCell(new Label(24, 0, "Lead Arrival Date"));
		sheet.addCell(new Label(25, 0, "MO Corporate ID"));
		sheet.addCell(new Label(26, 0, "Inquiry Type"));
		sheet.addCell(new Label(27, 0, "Source"));
		sheet.addCell(new Label(28, 0, "Source Through"));
		sheet.addCell(new Label(29, 0, "Sources Site"));
		sheet.addCell(new Label(30, 0, "Lead From"));
		sheet.addCell(new Label(31, 0, "UTM Source"));
		sheet.addCell(new Label(32, 0, "UTM Medium"));
		sheet.addCell(new Label(33, 0, "UTM Campaign"));
		sheet.addCell(new Label(34, 0, "UTM Term"));
		sheet.addCell(new Label(35, 0, "UTM Group"));
		sheet.addCell(new Label(36, 0, "UTM Device"));
		sheet.addCell(new Label(37, 0, "Updated By"));
		sheet.addCell(new Label(38, 0, "To"));
		sheet.addCell(new Label(39, 0, "CC"));
		sheet.addCell(new Label(40, 0, "Subject"));
		sheet.addCell(new Label(41, 0, "Body"));
	      int rowCount = 1;
	      for (CorporateLead corpReport : listCorp)
	      {
	         sheet.addCell(new jxl.write.Number(0, rowCount, corpReport.getLmsRecordId()));
	         Date UpdateDate = corpReport.getUpdatedDate();
	         if(UpdateDate!=null)
	         {
	        	 sheet.addCell(new jxl.write.DateTime(1, rowCount, UpdateDate, format));
	         }
	         else
	         {
	        	 sheet.addCell(new Label(1, rowCount, "N/A")); 
	         }
	         Date followupdate = corpReport.getFollowupDate();
	         if (followupdate != null)
	         {            
	            sheet.addCell(new jxl.write.DateTime(2, rowCount, followupdate, format));
	         }
	         if (corpReport.getFollowup_type() != null)
	         {
	            sheet.addCell(new Label(3, rowCount, corpReport.getFollowup_type()));
	         }
	         else
	         {
	        	sheet.addCell(new Label(3, rowCount, "N/A")); 
	         }
	         if (corpReport.getNext_followup_type() != null)
	         {
	            sheet.addCell(new Label(4, rowCount, corpReport.getNext_followup_type()));
	         }
	         else
	         {
	        	sheet.addCell(new Label(4, rowCount, "N/A")); 
	         }
	         if (corpReport.getNo_of_followups() != null)
	         {
	            sheet.addCell(new Label(5, rowCount, ""+corpReport.getNo_of_followups()));
	         }
	         else
	         {
	        	sheet.addCell(new Label(5, rowCount, "N/A")); 
	         }
	         sheet.addCell(new Label(6, rowCount, corpReport.getCloserremark()));
	         
	         if(corpReport.getFullName()!=null)
	         {
	        	 sheet.addCell(new Label(7, rowCount, corpReport.getFullName()));
	         }
	         else
	         {
	        	 sheet.addCell(new Label(7, rowCount, "N/A")); 
	         }
	         sheet.addCell(new Label(8, rowCount, corpReport.getContactNo()));
	         
	         if(corpReport.getCompany_name()!=null)
	         {
	        	 sheet.addCell(new Label(9, rowCount, corpReport.getCompany_name()));
	         }
	         else
	         {
	        	 sheet.addCell(new Label(9, rowCount, "N/A")); 
	         }
	         if(corpReport.getDesignation()!=null)
	         {
	        	 sheet.addCell(new Label(10, rowCount, corpReport.getDesignation()));
	         }
	         else
	         {
	        	 sheet.addCell(new Label(10, rowCount, "N/A")); 
	         }
	         if(corpReport.getEmailId()!=null)
	         {
	        	  sheet.addCell(new Label(11, rowCount, corpReport.getEmailId()));
	         }
	         else
	         {
	        	 sheet.addCell(new Label(11, rowCount, "N/A")); 
	         }
	         if(corpReport.getCity()!=null)
	         {
	        	    sheet.addCell(new Label(12, rowCount, corpReport.getCity()));
	         }
	         else
	         {
	        	 sheet.addCell(new Label(12, rowCount, "N/A")); 
	         }
	         if(corpReport.getNo_of_emp()!=null)
	         {
	        	 sheet.addCell(new Label(13, rowCount, corpReport.getNo_of_emp())); 
	         }
	         else
	         {
	        	 sheet.addCell(new Label(13, rowCount, "N/A")); 
	         }
	         if(corpReport.getQuery()!=null)
	         {
	        	 sheet.addCell(new Label(14, rowCount, corpReport.getQuery()));
	         }
	         else
	         {
	        	 sheet.addCell(new Label(14, rowCount, "N/A")); 
	         }
	         if(corpReport.getAssignto()!=null)
	         {
	        	 sheet.addCell(new Label(15, rowCount, corpReport.getAssignto()));
	         }
	         else
	         {
	        	 sheet.addCell(new Label(15, rowCount, "N/A")); 
	         }
	         if(corpReport.getCreatedby()!=null)
	         {
	        	 sheet.addCell(new Label(16, rowCount, corpReport.getCreatedby())); 
	         }
	         else
	         {
	        	 sheet.addCell(new Label(16, rowCount, "N/A")); 
	         }
	         if(corpReport.getCoverage_location()!=null)
	         {
	        	 sheet.addCell(new Label(17, rowCount, corpReport.getCoverage_location())); 
	         }
	         else
	         {
	        	 sheet.addCell(new Label(17, rowCount, "N/A")); 
	         }
	         if(corpReport.getProduct()!=null)
	         {
	        	 sheet.addCell(new Label(18, rowCount, corpReport.getProduct())); 
	         }
	         else
	         {
	        	 sheet.addCell(new Label(18, rowCount, "N/A")); 
	         }
	         if(corpReport.getSubproduct()!=null)
	         {
	        	 sheet.addCell(new Label(19, rowCount, corpReport.getSubproduct())); 
	         }
	         else
	         {
	        	 sheet.addCell(new Label(19, rowCount, "N/A")); 
	         }
	         
	         if(corpReport.getContract_value()!=null)
	         {
	        	 sheet.addCell(new Label(20, rowCount,  new Integer(corpReport.getContract_value()).toString()));
	         }
	         else
	         {
	        	 sheet.addCell(new Label(20, rowCount, "N/A")); 
	         }
	         if(corpReport.getEnquirystatus() != null)
	         { 
	            sheet.addCell(new Label(21, rowCount, corpReport.getEnquirystatus()));
	         }
	         else
	         {
	        	sheet.addCell(new Label(21, rowCount, "N/A"));
	         }
	         if(corpReport.getStatusreason() != null)
	         { 
	            sheet.addCell(new Label(22, rowCount, corpReport.getStatusreason()));
	         }
	         else
	         {
	        	sheet.addCell(new Label(22, rowCount, "N/A"));
	         }
	         sheet.addCell(new Label(23, rowCount,  corpReport.getSubstatus()));
	         Date arrivalDate = corpReport.getCreatedDate();
	         if (arrivalDate != null)
	         {
	            sheet.addCell(new jxl.write.DateTime(24, rowCount, arrivalDate,format));
	         }
	         if(corpReport.getMo_corporate_id()!=null)
	         {
	        	 sheet.addCell(new Label(25, rowCount, ""+corpReport.getMo_corporate_id()));
	         }
	         else
	         {
	        	 sheet.addCell(new Label(25, rowCount, "N/A")); 
	         }
	         sheet.addCell(new Label(26, rowCount, corpReport.getInquiry_type()));
	         sheet.addCell(new Label(27, rowCount, corpReport.getSource()));
	         sheet.addCell(new Label(28, rowCount, corpReport.getSourceThrough()));
	         if(corpReport.getSourceSite()!=null)
	         {
	        	 sheet.addCell(new Label(29, rowCount, corpReport.getSourceSite()));
	         }
	         else
	         {
	        	 sheet.addCell(new Label(29, rowCount, "N/A")); 
	         }
	         if(corpReport.getReferer()!=null)
	         {
	        	 sheet.addCell(new Label(30, rowCount, corpReport.getReferer()));
	         }
	         else
	         {
	        	 sheet.addCell(new Label(30, rowCount, "N/A")); 
	         }
	         if(corpReport.getUtm_source()!=null)
	         {
	        	 sheet.addCell(new Label(31, rowCount, corpReport.getUtm_source()));
	         }
	         else
	         {
	        	 sheet.addCell(new Label(31, rowCount, "N/A")); 
	         }
	         
	         if(corpReport.getUtm_medium()!=null)
	         {
	        	  sheet.addCell(new Label(32, rowCount, corpReport.getUtm_medium()));
	         }
	         else
	         {
	        	 sheet.addCell(new Label(32, rowCount, "N/A")); 
	         }
	         if(corpReport.getUtm_campaign()!=null)
	         {
	        	 sheet.addCell(new Label(33, rowCount, corpReport.getUtm_campaign()));
	         }
	         else
	         {
	        	 sheet.addCell(new Label(33, rowCount, "N/A")); 
	         }
	         if(corpReport.getUtm_term()!=null)
	         {
	        	 sheet.addCell(new Label(34, rowCount, corpReport.getUtm_term()));
	         }
	         else
	         {
	        	 sheet.addCell(new Label(34, rowCount, "N/A")); 
	         }
	         if(corpReport.getUtm_group()!=null)
	         {
	        	 sheet.addCell(new Label(35, rowCount, corpReport.getUtm_group()));
	         }
	         else
	         {
	        	 sheet.addCell(new Label(35, rowCount, "N/A")); 
	         }
	         
	         if(corpReport.getUtm_device()!=null)
	         {
	        	 sheet.addCell(new Label(36, rowCount, corpReport.getUtm_device()));
	         }
	         if(corpReport.getUpdatedBy()!=null)
	         {
	        	 sheet.addCell(new Label(37, rowCount, corpReport.getUpdatedBy()));
	         }
	         
	         if(corpReport.getUtm_group()!=null)
	         {
	        	 sheet.addCell(new Label(38, rowCount, corpReport.getSendTo()));
	         }
	         else
	         {
	        	 sheet.addCell(new Label(38, rowCount, "N/A")); 
	         }
	         
	         if(corpReport.getUtm_group()!=null)
	         {
	        	 sheet.addCell(new Label(39, rowCount, corpReport.getCc()));
	         }
	         else
	         {
	        	 sheet.addCell(new Label(39, rowCount, "N/A")); 
	         }
	         
	         if(corpReport.getUtm_group()!=null)
	         {
	        	 sheet.addCell(new Label(40, rowCount, corpReport.getSubject()));
	         }
	         else
	         {
	        	 sheet.addCell(new Label(40, rowCount, "N/A")); 
	         }
	         
	         if(corpReport.getUtm_group()!=null)
	         {
	        	 sheet.addCell(new Label(41, rowCount, corpReport.getBody()));
	         }
	         else
	         {
	        	 sheet.addCell(new Label(41, rowCount, "N/A")); 
	         }
	         
			rowCount++;
		}
	}
}
