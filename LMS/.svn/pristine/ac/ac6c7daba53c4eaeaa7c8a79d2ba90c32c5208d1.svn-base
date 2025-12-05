package com.indus.source.export;

import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.servlet.view.document.AbstractJExcelView;

import com.indus.source.model.CorporateLead;

import jxl.write.Label;
import jxl.write.WritableCellFormat;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;

public class B2BLeadFollowup  extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			WritableWorkbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<CorporateLead> listMarketing = (List<CorporateLead>) model
				.get("B2BFollowupDataExport");
		WritableSheet sheet = workbook.createSheet(
				"B2B FollowUp Data Export", 0);
		for (int i = 0; i <= 9; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(
				new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "Record ID"));
		sheet.addCell(new Label(1, 0, "Update Date"));
		sheet.addCell(new Label(2, 0, "Next Followup Date"));
		sheet.addCell(new Label(3, 0, "No Of Followups"));
		sheet.addCell(new Label(4, 0, "Feedback"));
		sheet.addCell(new Label(5, 0, "Contact Person"));
		sheet.addCell(new Label(6, 0, "Contact No"));
		sheet.addCell(new Label(7, 0, "Email id"));
		sheet.addCell(new Label(8, 0, "City"));
		sheet.addCell(new Label(9, 0, "How Can We Help"));
		sheet.addCell(new Label(10, 0, "Current Assignee"));
		sheet.addCell(new Label(11, 0, "Substatus"));
		sheet.addCell(new Label(12, 0, "Lead Arrival Date"));
		sheet.addCell(new Label(13, 0, "Inquiry Type"));
		sheet.addCell(new Label(14, 0, "Updated By"));
		sheet.addCell(new Label(15, 0, "Updated Date"));
		sheet.addCell(new Label(16, 0, "leadStatus"));
		sheet.addCell(new Label(17, 0, "HEALTH_CARE_TYPE"));
		sheet.addCell(new Label(18, 0, "Orgnization Name"));
		sheet.addCell(new Label(19, 0, "Country"));
		sheet.addCell(new Label(20, 0, "CME / Doctor Ref /Personal Ref"));
		int rowCount = 1;
		for (CorporateLead EmpanelmentReport : listMarketing) {
			sheet.addCell(new jxl.write.Number(0, rowCount, EmpanelmentReport.getLmsRecordId()));
			Date updatedDate = EmpanelmentReport.getUpdatedDate();
			if (updatedDate != null) {
				sheet.addCell(new jxl.write.DateTime(1, rowCount, updatedDate,format));
			}
			Date followupdate = EmpanelmentReport.getFollowupDate();
			if (followupdate != null) {
				sheet.addCell(new jxl.write.DateTime(2, rowCount, followupdate,format));
			}
			if (EmpanelmentReport.getNo_of_followups() != null) {
				sheet.addCell(new Label(3, rowCount, ""+ EmpanelmentReport.getNo_of_followups()));
			} else {
				sheet.addCell(new Label(3, rowCount, "N/A"));
			}
			sheet.addCell(new Label(4, rowCount, EmpanelmentReport.getCloserremark()));
			if (EmpanelmentReport.getFullName() != null) {
				sheet.addCell(new Label(5, rowCount, EmpanelmentReport.getFullName()));
			} else {
				sheet.addCell(new Label(5, rowCount, "N/A"));
			}
			sheet.addCell(new Label(6, rowCount, EmpanelmentReport.getContactNo()));
			sheet.addCell(new Label(7, rowCount, EmpanelmentReport.getEmailId()));
			sheet.addCell(new Label(8, rowCount, EmpanelmentReport.getCity()));
			sheet.addCell(new Label(9, rowCount, EmpanelmentReport.getQuery()));
			if (EmpanelmentReport.getAssignto() != null) {
				sheet.addCell(new Label(10, rowCount, EmpanelmentReport.getAssignto()));
			} else {
				sheet.addCell(new Label(10, rowCount, "N/A"));
			}
			sheet.addCell(new Label(11, rowCount, EmpanelmentReport.getSubstatus()));
			Date arrivalDate = EmpanelmentReport.getCreatedDate();
			if (arrivalDate != null) {
				sheet.addCell(new jxl.write.DateTime(12, rowCount, arrivalDate,format));
			}
			sheet.addCell(new Label(13, rowCount, EmpanelmentReport.getInquiry_type()));
			
			if (EmpanelmentReport.getUpdatedBy() != null) {
				sheet.addCell(new Label(14, rowCount, EmpanelmentReport.getUpdatedBy()));
			} else {
				sheet.addCell(new Label(14, rowCount, "N/A"));
			}
			Date UpdateDate = EmpanelmentReport.getUpdatedDate();
			if (UpdateDate != null) {
				sheet.addCell(new jxl.write.DateTime(15, rowCount, UpdateDate,format));
			} else {
				sheet.addCell(new Label(15, rowCount, "N/A"));
			}
			if (EmpanelmentReport.getLeadStatus() != null) {
				sheet.addCell(new Label(16, rowCount, EmpanelmentReport.getLeadStatus()));
			} else {
				sheet.addCell(new Label(16, rowCount, "N/A"));
			}
			if (EmpanelmentReport.getHEALTH_CARE_TYPE() != null) {
				sheet.addCell(new Label(17, rowCount, EmpanelmentReport.getHEALTH_CARE_TYPE()));
			} else {
				sheet.addCell(new Label(17, rowCount, "N/A"));
			}
			if (EmpanelmentReport.getHEALTH_CARE_TYPE() != null) {
				sheet.addCell(new Label(18, rowCount, EmpanelmentReport.getCompany_name()));
			} else {
				sheet.addCell(new Label(18, rowCount, "N/A"));
			}
			if (EmpanelmentReport.getCountry() != null) {
				sheet.addCell(new Label(19, rowCount, EmpanelmentReport.getCountry()));
			} else {
				sheet.addCell(new Label(19, rowCount, "N/A"));
			}
			if (EmpanelmentReport.getCmename() != null) {
				sheet.addCell(new Label(20, rowCount, EmpanelmentReport.getCmename()));
			} else {
				sheet.addCell(new Label(20, rowCount, "N/A"));
			}
			rowCount++;
	}
	}

}
