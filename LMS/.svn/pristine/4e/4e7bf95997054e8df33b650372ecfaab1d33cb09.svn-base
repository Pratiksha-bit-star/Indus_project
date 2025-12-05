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
public class MVTReportExport extends AbstractJExcelView {

	@Override
	protected void buildExcelDocument(Map<String, Object> model, WritableWorkbook workbook, HttpServletRequest arg2,
			HttpServletResponse arg3) throws Exception {
	
		   @SuppressWarnings("unchecked")
		      List<CorporateLead> listEmpl = (List<CorporateLead>) model.get("dataExportMVT");
		      WritableSheet sheet = workbook.createSheet("MVT Data Export", 0);
		      for (int i = 0; i <= 9; i++)
		      {
		         sheet.setColumnView(i, 20);
		      }
		      WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat(
		               "MM/dd/yyyy HH:mm:ss"));
				sheet.addCell(new Label(0,0, "Record ID"));
				sheet.addCell(new Label(1,0, "Next Followup Date"));
				sheet.addCell(new Label(2,0, "Followup Type"));
				sheet.addCell(new Label(3,0, "Next Followup Type"));
				sheet.addCell(new Label(4, 0, "No Of Followups"));
				sheet.addCell(new Label(5,0, "Feedback"));
				sheet.addCell(new Label(6,0, "Contact Person"));
				sheet.addCell(new Label(7,0, "Contact No"));
				sheet.addCell(new Label(8,0, "Company Name"));
				sheet.addCell(new Label(9,0, "Designation"));
				sheet.addCell(new Label(10,0, "Email id"));
				sheet.addCell(new Label(11,0, "City"));
				sheet.addCell(new Label(12,0, "No. of Employees"));
				sheet.addCell(new Label(13,0, "Query"));
				sheet.addCell(new Label(14,0, "Current Assignee"));
				sheet.addCell(new Label(15,0, "Assignee Name"));
				sheet.addCell(new Label(16,0, "Coverage Location"));
				sheet.addCell(new Label(17,0, "Product Name"));
				sheet.addCell(new Label(18,0, "SubProduct Name"));
				sheet.addCell(new Label(19,0, "Contract Value"));
				sheet.addCell(new Label(20,0, "Substatus"));
				sheet.addCell(new Label(21,0, "Status of Enquiry"));
				sheet.addCell(new Label(22,0, "Reason for Status of Enquiry"));
				sheet.addCell(new Label(23,0, "Lead Arrival Date"));
				sheet.addCell(new Label(24,0, "MO Corporate ID"));
				sheet.addCell(new Label(25,0, "Inquiry Type"));
				sheet.addCell(new Label(26,0, "Source"));
				sheet.addCell(new Label(27,0, "Source Through"));
				sheet.addCell(new Label(28,0, "Sources Site"));
				sheet.addCell(new Label(29,0, "Lead From"));
				sheet.addCell(new Label(30,0, "UTM Source"));
				sheet.addCell(new Label(31,0, "UTM Medium"));
				sheet.addCell(new Label(32,0, "UTM Campaign"));
				sheet.addCell(new Label(33,0, "UTM Term"));
				sheet.addCell(new Label(34,0, "UTM Group"));
				sheet.addCell(new Label(35,0, "UTM Device"));
				sheet.addCell(new Label(36,0, "Updated By"));
				sheet.addCell(new Label(37,0, "Updated Date"));
		      int rowCount = 1;
		      for (CorporateLead emplReport : listEmpl)
		      {
		     	 sheet.addCell(new jxl.write.Number(0, rowCount, emplReport.getLmsRecordId()));
		         Date followupdate = emplReport.getFollowupDate();
		         if (followupdate != null)
		         {            
		            sheet.addCell(new jxl.write.DateTime(1, rowCount, followupdate, format));
		         }
		         if (emplReport.getFollowup_type() != null)
		         {
		            sheet.addCell(new Label(2, rowCount, emplReport.getFollowup_type()));
		         }
		         else
		         {
		        	sheet.addCell(new Label(2, rowCount, "N/A")); 
		         }
		         if (emplReport.getNext_followup_type() != null)
		         {
		            sheet.addCell(new Label(3, rowCount, emplReport.getNext_followup_type()));
		         }
		         else
		         {
		        	sheet.addCell(new Label(3, rowCount, "N/A")); 
		         }
		         if (emplReport.getNo_of_followups() != null)
		         {
		            sheet.addCell(new Label(4, rowCount, ""+emplReport.getNo_of_followups()));
		         }
		         else
		         {
		        	sheet.addCell(new Label(4, rowCount, "N/A")); 
		         }
		         sheet.addCell(new Label(5, rowCount, emplReport.getCloserremark()));
		         if(emplReport.getFullName()!=null)
		         {
		        	 sheet.addCell(new Label(6, rowCount, emplReport.getFullName()));
		         }
		         else
		         {
		        	 sheet.addCell(new Label(6, rowCount, "N/A")); 
		         }
		         sheet.addCell(new Label(7, rowCount, emplReport.getContactNo()));
		         if(emplReport.getCompany_name()!=null)
		         {
		        	 sheet.addCell(new Label(8, rowCount, emplReport.getCompany_name()));
		         }
		         else
		         {
		        	 sheet.addCell(new Label(8, rowCount, "N/A")); 
		         }
		         if(emplReport.getDesignation()!=null)
		         {
		        	 sheet.addCell(new Label(9, rowCount, emplReport.getDesignation()));
		         }
		         else
		         {
		        	 sheet.addCell(new Label(9, rowCount, "N/A")); 
		         }
		         sheet.addCell(new Label(10, rowCount, emplReport.getEmailId()));
		         sheet.addCell(new Label(11, rowCount, emplReport.getCity()));
		         if(emplReport.getNo_of_emp()!=null)
		         {
		        	 sheet.addCell(new Label(12, rowCount, emplReport.getNo_of_emp())); 
		         }
		         else
		         {
		        	 sheet.addCell(new Label(12, rowCount, "N/A")); 
		         }
		         sheet.addCell(new Label(13, rowCount, emplReport.getQuery()));
		         if(emplReport.getAssignto()!=null)
		         {
		        	 sheet.addCell(new Label(14, rowCount, emplReport.getAssignto()));
		         }
		         else
		         {
		        	 sheet.addCell(new Label(14, rowCount, "N/A")); 
		         }
		         if(emplReport.getCreatedby()!=null)
		         {
		        	 sheet.addCell(new Label(15, rowCount, emplReport.getCreatedby())); 
		         }
		         else
		         {
		        	 sheet.addCell(new Label(15, rowCount, "N/A")); 
		         }
		         if(emplReport.getCoverage_location()!=null)
		         {
		        	 sheet.addCell(new Label(16, rowCount, emplReport.getCoverage_location())); 
		         }
		         else
		         {
		        	 sheet.addCell(new Label(16, rowCount, "N/A")); 
		         }
		         if(emplReport.getProduct()!=null)
		         {
		        	 sheet.addCell(new Label(17, rowCount, emplReport.getProduct())); 
		         }
		         else
		         {
		        	 sheet.addCell(new Label(17, rowCount, "N/A")); 
		         }
		         if(emplReport.getSubproduct()!=null)
		         {
		        	 sheet.addCell(new Label(18, rowCount, emplReport.getSubproduct())); 
		         }
		         else
		         {
		        	 sheet.addCell(new Label(18, rowCount, "N/A")); 
		         }
		         if(emplReport.getContract_value()!=null)
		         {
		        	 sheet.addCell(new Label(19, rowCount,  new Integer(emplReport.getContract_value()).toString()));
		         }
		         else
		         {
		        	 sheet.addCell(new Label(19, rowCount, "N/A")); 
		         }
		         sheet.addCell(new Label(20, rowCount,  emplReport.getSubstatus()));
		         if(emplReport.getEnquirystatus() != null)
		         { 
		            sheet.addCell(new Label(21, rowCount, emplReport.getEnquirystatus()));
		         }
		         else
		         {
		        	sheet.addCell(new Label(21, rowCount, "N/A"));
		         }
		         if(emplReport.getStatusreason() != null)
		         { 
		            sheet.addCell(new Label(22, rowCount, emplReport.getStatusreason()));
		         }
		         else
		         {
		        	sheet.addCell(new Label(22, rowCount, "N/A"));
		         }
		         
		         Date arrivalDate = emplReport.getCreatedDate();
		         if (arrivalDate != null)
		         {
		            sheet.addCell(new jxl.write.DateTime(23, rowCount, arrivalDate,format));
		         }
		         if(emplReport.getMo_corporate_id()!=null)
		         {
		        	 sheet.addCell(new Label(24, rowCount, ""+emplReport.getMo_corporate_id()));
		         }
		         else
		         {
		        	 sheet.addCell(new Label(24, rowCount, "N/A")); 
		         }
		         sheet.addCell(new Label(25, rowCount, emplReport.getInquiry_type()));
		         sheet.addCell(new Label(26, rowCount, emplReport.getSource()));
		         sheet.addCell(new Label(27, rowCount, emplReport.getSourceThrough()));
		         if(emplReport.getSourceSite()!=null)
		         {
		        	 sheet.addCell(new Label(28, rowCount, emplReport.getSourceSite()));
		         }
		         else
		         {
		        	 sheet.addCell(new Label(28, rowCount, "N/A")); 
		         }
		         if(emplReport.getReferer()!=null)
		         {
		        	 sheet.addCell(new Label(29, rowCount, emplReport.getReferer()));
		         }
		         else
		         {
		        	 sheet.addCell(new Label(29, rowCount, "N/A")); 
		         }

		         if(emplReport.getUtm_source()!=null)
		         {
		        	 sheet.addCell(new Label(30, rowCount, emplReport.getUtm_source()));
		         }
		         else
		         {
		        	 sheet.addCell(new Label(30, rowCount, "N/A")); 
		         }
		         if(emplReport.getUtm_medium()!=null)
		         {
		        	  sheet.addCell(new Label(31, rowCount, emplReport.getUtm_medium()));
		         }
		         else
		         {
		        	 sheet.addCell(new Label(31, rowCount, "N/A")); 
		         }
		         if(emplReport.getUtm_campaign()!=null)
		         {
		        	 sheet.addCell(new Label(32, rowCount, emplReport.getUtm_campaign()));
		         }
		         else
		         {
		        	 sheet.addCell(new Label(32, rowCount, "N/A")); 
		         }
		         if(emplReport.getUtm_term()!=null)
		         {
		        	 sheet.addCell(new Label(33, rowCount, emplReport.getUtm_term()));
		         }
		         else
		         {
		        	 sheet.addCell(new Label(33, rowCount, "N/A")); 
		         }
		         if(emplReport.getUtm_group()!=null)
		         {
		        	 sheet.addCell(new Label(34, rowCount, emplReport.getUtm_group()));
		         }
		         else
		         {
		        	 sheet.addCell(new Label(34, rowCount, "N/A")); 
		         }
		         if(emplReport.getUtm_device()!=null)
		         {
		        	 sheet.addCell(new Label(35, rowCount, emplReport.getUtm_device()));
		         }
		         if(emplReport.getUpdatedBy()!=null)
		         {
		        	 sheet.addCell(new Label(36, rowCount, emplReport.getUpdatedBy()));
		         }
		         else
		         {
		        	 sheet.addCell(new Label(36, rowCount, "N/A")); 
		         }
		         Date UpdateDate = emplReport.getUpdatedDate();
		         if(UpdateDate!=null)
		         {
		        	 sheet.addCell(new jxl.write.DateTime(37, rowCount, UpdateDate, format));
		        	
		         }
		         else
		         {
		        	 sheet.addCell(new Label(37, rowCount, "N/A"));
		         }
		         rowCount++;   
		      }
		   }
	
	
	

}
