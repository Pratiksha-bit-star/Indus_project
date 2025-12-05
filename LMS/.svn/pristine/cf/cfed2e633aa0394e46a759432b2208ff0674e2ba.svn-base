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
public class UaeCorporateFollowupExport extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			WritableWorkbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<CorporateLead> listUaeCorporate = (List<CorporateLead>) model.get("UaeCorporateFollowupDataExport");
		WritableSheet sheet = workbook.createSheet("UAE Corporate followup Data Export",0);
		for (int i = 0; i <= 9; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "Record ID"));
		sheet.addCell(new Label(1, 0, "Update Date"));
		sheet.addCell(new Label(2, 0, "Next Followup Date"));
		sheet.addCell(new Label(3, 0, "Current Followup Type"));
		sheet.addCell(new Label(4, 0, "Next Followup Type"));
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
		sheet.addCell(new Label(38, 0, "Updated Date"));
		int rowCount = 1;
		for (CorporateLead UaeCorpoReport : listUaeCorporate) {
			sheet.addCell(new jxl.write.Number(0, rowCount, UaeCorpoReport.getLmsRecordId()));
			Date updatedDate = UaeCorpoReport.getUpdatedDate();
			if (updatedDate != null) {
				sheet.addCell(new jxl.write.DateTime(1, rowCount, updatedDate,format));
			}
			Date followupdate = UaeCorpoReport.getFollowupDate();
			if (followupdate != null) {
				sheet.addCell(new jxl.write.DateTime(2, rowCount, followupdate,format));
			}
			if (UaeCorpoReport.getFollowup_type() != null) {
				sheet.addCell(new Label(3, rowCount, UaeCorpoReport.getFollowup_type()));
			} else {
				sheet.addCell(new Label(3, rowCount, "N/A"));
			}
			if (UaeCorpoReport.getNext_followup_type() != null) {
				sheet.addCell(new Label(4, rowCount, UaeCorpoReport.getNext_followup_type()));
			} else {
				sheet.addCell(new Label(4, rowCount, "N/A"));
			}
			if (UaeCorpoReport.getNo_of_followups() != null) {
				sheet.addCell(new Label(5, rowCount, ""+ UaeCorpoReport.getNo_of_followups()));
			} else {
				sheet.addCell(new Label(5, rowCount, "N/A"));
			}
			sheet.addCell(new Label(6, rowCount, UaeCorpoReport.getCloserremark()));
			if (UaeCorpoReport.getFullName() != null) {
				sheet.addCell(new Label(7, rowCount, UaeCorpoReport.getFullName()));
			} else {
				sheet.addCell(new Label(7, rowCount, "N/A"));
			}
			sheet.addCell(new Label(8, rowCount, UaeCorpoReport.getContactNo()));
			if (UaeCorpoReport.getCompany_name() != null) {
				sheet.addCell(new Label(9, rowCount, UaeCorpoReport.getCompany_name()));
			} else {
				sheet.addCell(new Label(9, rowCount, "N/A"));
			}
			if (UaeCorpoReport.getDesignation() != null) {
				sheet.addCell(new Label(10, rowCount, UaeCorpoReport.getDesignation()));
			} else {
				sheet.addCell(new Label(10, rowCount, "N/A"));
			}
			sheet.addCell(new Label(11, rowCount, UaeCorpoReport.getEmailId()));
			sheet.addCell(new Label(12, rowCount, UaeCorpoReport.getCity()));
			if (UaeCorpoReport.getNo_of_emp() != null) {
				sheet.addCell(new Label(13, rowCount, UaeCorpoReport.getNo_of_emp()));
			} else {
				sheet.addCell(new Label(13, rowCount, "N/A"));
			}
			sheet.addCell(new Label(14, rowCount, UaeCorpoReport.getQuery()));
			if (UaeCorpoReport.getAssignto() != null) {
				sheet.addCell(new Label(15, rowCount, UaeCorpoReport.getAssignto()));
			} else {
				sheet.addCell(new Label(15, rowCount, "N/A"));
			}
			if (UaeCorpoReport.getCreatedby() != null) {
				sheet.addCell(new Label(16, rowCount, UaeCorpoReport.getCreatedby()));
			} else {
				sheet.addCell(new Label(16, rowCount, "N/A"));
			}
			if (UaeCorpoReport.getCoverage_location() != null) {
				sheet.addCell(new Label(17, rowCount, UaeCorpoReport.getCoverage_location()));
			} else {
				sheet.addCell(new Label(17, rowCount, "N/A"));
			}
			if (UaeCorpoReport.getProduct() != null) {
				sheet.addCell(new Label(18, rowCount, UaeCorpoReport.getProduct()));
			} else {
				sheet.addCell(new Label(18, rowCount, "N/A"));
			}
			if (UaeCorpoReport.getSubproduct() != null) {
				sheet.addCell(new Label(19, rowCount, UaeCorpoReport.getSubproduct()));
			} else {
				sheet.addCell(new Label(19, rowCount, "N/A"));
			}
			if (UaeCorpoReport.getContract_value() != null) {
				sheet.addCell(new Label(20, rowCount, new Integer(UaeCorpoReport.getContract_value()).toString()));
			} else {
				sheet.addCell(new Label(20, rowCount, "N/A"));
			}
			if (UaeCorpoReport.getEnquirystatus() != null) {
				sheet.addCell(new Label(21, rowCount, UaeCorpoReport.getEnquirystatus()));
			} else {
				sheet.addCell(new Label(21, rowCount, "N/A"));
			}
			if (UaeCorpoReport.getStatusreason() != null) {
				sheet.addCell(new Label(22, rowCount, UaeCorpoReport.getStatusreason()));
			} else {
				sheet.addCell(new Label(22, rowCount, "N/A"));
			}			
			sheet.addCell(new Label(23, rowCount, UaeCorpoReport.getSubstatus()));
			Date arrivalDate = UaeCorpoReport.getCreatedDate();
			if (arrivalDate != null) {
				sheet.addCell(new jxl.write.DateTime(24, rowCount, arrivalDate,format));
			}
			if (UaeCorpoReport.getMo_corporate_id() != null) {
				sheet.addCell(new Label(25, rowCount, ""+ UaeCorpoReport.getMo_corporate_id()));
			} else {
				sheet.addCell(new Label(25, rowCount, "N/A"));
			}
			sheet.addCell(new Label(26, rowCount, UaeCorpoReport.getInquiry_type()));
			sheet.addCell(new Label(27, rowCount, UaeCorpoReport.getSource()));
			sheet.addCell(new Label(28, rowCount, UaeCorpoReport.getSourceThrough()));
			if (UaeCorpoReport.getSourceSite() != null) {
				sheet.addCell(new Label(29, rowCount, UaeCorpoReport.getSourceSite()));
			} else {
				sheet.addCell(new Label(29, rowCount, "N/A"));
			}
			if (UaeCorpoReport.getReferer() != null) {
				sheet.addCell(new Label(30, rowCount, UaeCorpoReport.getReferer()));
			} else {
				sheet.addCell(new Label(30, rowCount, "N/A"));
			}

			if (UaeCorpoReport.getUtm_source() != null) {
				sheet.addCell(new Label(31, rowCount, UaeCorpoReport.getUtm_source()));
			} else {
				sheet.addCell(new Label(31, rowCount, "N/A"));
			}
			if (UaeCorpoReport.getUtm_medium() != null) {
				sheet.addCell(new Label(32, rowCount, UaeCorpoReport.getUtm_medium()));
			} else {
				sheet.addCell(new Label(32, rowCount, "N/A"));
			}
			if (UaeCorpoReport.getUtm_campaign() != null) {
				sheet.addCell(new Label(33, rowCount, UaeCorpoReport.getUtm_campaign()));
			} else {
				sheet.addCell(new Label(33, rowCount, "N/A"));
			}
			if (UaeCorpoReport.getUtm_term() != null) {
				sheet.addCell(new Label(34, rowCount, UaeCorpoReport.getUtm_term()));
			} else {
				sheet.addCell(new Label(34, rowCount, "N/A"));
			}
			if (UaeCorpoReport.getUtm_group() != null) {
				sheet.addCell(new Label(35, rowCount, UaeCorpoReport.getUtm_group()));
			} else {
				sheet.addCell(new Label(35, rowCount, "N/A"));
			}
			if (UaeCorpoReport.getUtm_device() != null) {
				sheet.addCell(new Label(36, rowCount, UaeCorpoReport.getUtm_device()));
			}
			if (UaeCorpoReport.getUpdatedBy() != null) {
				sheet.addCell(new Label(37, rowCount, UaeCorpoReport.getUpdatedBy()));
			} else {
				sheet.addCell(new Label(37, rowCount, "N/A"));
			}
			Date UpdateDate = UaeCorpoReport.getUpdatedDate();
			if (UpdateDate != null) {
				sheet.addCell(new jxl.write.DateTime(38, rowCount, UpdateDate,format));

			} else {
				sheet.addCell(new Label(38, rowCount, "N/A"));
			}
			rowCount++;
		}
	}
}
