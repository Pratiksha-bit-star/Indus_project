package com.indus.source.export;
import java.io.BufferedReader;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import jxl.write.Label;
import jxl.write.WritableCellFormat;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import org.springframework.web.servlet.view.document.AbstractJExcelView;
import com.indus.source.process.AllFeedback;
public class CorporateFollowUpReports extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			WritableWorkbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<AllFeedback> listFollowUp = (List<AllFeedback>) model
				.get("dataExportList");
		WritableSheet sheet = workbook.createSheet("Corporate Data Export", 0);
		for (int i = 0; i <= 9; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(
				new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "Record ID"));
		sheet.addCell(new Label(1, 0, "Feedback ID"));
		sheet.addCell(new Label(2, 0, "Updated Date"));
		sheet.addCell(new Label(3, 0, "Updated By"));
		sheet.addCell(new Label(4, 0, "Company Name"));
		sheet.addCell(new Label(5, 0, "Feedback"));
		sheet.addCell(new Label(6, 0, "FollowUp Type"));
		sheet.addCell(new Label(7, 0, "Next Followup Type"));
		sheet.addCell(new Label(8, 0, "Status"));
		sheet.addCell(new Label(9, 0, "Sub Status"));
		sheet.addCell(new Label(10, 0, "Source Through"));
		sheet.addCell(new Label(11, 0, "Area"));
		sheet.addCell(new Label(12, 0, "Open/Close"));
		sheet.addCell(new Label(13, 0, "Valid/Invalid Reason"));
		sheet.addCell(new Label(14, 0, "Package Pitched"));
		sheet.addCell(new Label(15, 0, "Department"));	
		sheet.addCell(new Label(16, 0, "Enquiry Status"));
		sheet.addCell(new Label(17, 0, "Status Reason"));
		sheet.addCell(new Label(18, 0, "Renewal Date"));
		sheet.addCell(new Label(19, 0, "Completion Percent"));
		sheet.addCell(new Label(20, 0, "Product"));
		sheet.addCell(new Label(21, 0, "Sub Product"));
		sheet.addCell(new Label(22, 0, "Contract Value"));
		sheet.addCell(new Label(23, 0, "Customer Rating"));

		int rowCount = 1;
		for (AllFeedback listFollReport : listFollowUp) {
			int record_id = listFollReport.getRecordid();
			if (record_id !=0) {
				sheet.addCell(new Label(0, rowCount,new Integer(record_id).toString()));
			} else {
				sheet.addCell(new Label(0, rowCount, "0"));
			}
			int Feedback_id = listFollReport.getFeedbackid();
			if (Feedback_id !=0) {
				sheet.addCell(new Label(1, rowCount,new Integer(Feedback_id).toString()));
			} else {
				sheet.addCell(new Label(1, rowCount, "0"));
			}
			if (listFollReport.getCreationdate() != null) {
				sheet.addCell(new jxl.write.DateTime(2, rowCount, listFollReport.getCreationdate(),format));
			} else {
				sheet.addCell(new Label(2, rowCount, "N/A"));
			}
			if (listFollReport.getUpdatedBy_list() != null) {
				sheet.addCell(new Label(3, rowCount, listFollReport.getUpdatedBy_list()));
			} else {
				sheet.addCell(new Label(3, rowCount, "N/A"));
			}
			if (listFollReport.getCompanyname() != null) {
				sheet.addCell(new Label(4, rowCount, listFollReport.getCompanyname()));
			} else {
				sheet.addCell(new Label(4, rowCount, "N/A"));
			}
			if(listFollReport.getCloserremark()!= null) {
				StringBuffer sb = new StringBuffer();
				String value ;
				BufferedReader bufferRead = new BufferedReader(listFollReport.getCloserremark().getCharacterStream());
				 while ((value = bufferRead .readLine())!=null)
					sb.append(value);
				 sheet.addCell(new Label(5, rowCount, sb.toString()));
			} else {
				sheet.addCell(new Label(5, rowCount, "N/A"));
			}	
			if (listFollReport.getFollowup_type() != null) {
				sheet.addCell(new Label(6, rowCount, listFollReport.getFollowup_type()));
			} else {
				sheet.addCell(new Label(6, rowCount, "N/A"));
			}
			if (listFollReport.getNext_followup_type() != null) {
				sheet.addCell(new Label(7, rowCount, listFollReport.getNext_followup_type()));
			} else {
				sheet.addCell(new Label(7, rowCount, "N/A"));
			}
			if (listFollReport.getEnquiryStatus() != null) {
				sheet.addCell(new Label(8, rowCount, listFollReport.getEnquiryStatus()));
			} else {
				sheet.addCell(new Label(8, rowCount, "N/A"));
			}
			if (listFollReport.getSubstatus() != null) {
				sheet.addCell(new Label(9, rowCount, listFollReport.getSubstatus()));
			} else {
				sheet.addCell(new Label(9, rowCount, "N/A"));
			}
			if (listFollReport.getSourth() != null) {
				sheet.addCell(new Label(10, rowCount, listFollReport.getSourth()));
			} else {
				sheet.addCell(new Label(10, rowCount, "N/A"));
			}
			if (listFollReport.getArea() != null) {
				sheet.addCell(new Label(11, rowCount, listFollReport.getArea()));
			} else {
				sheet.addCell(new Label(11, rowCount, "N/A"));
			}
			if (listFollReport.getOpenclosed() != null) {
				sheet.addCell(new Label(12, rowCount, listFollReport.getOpenclosed()));
			} else {
				sheet.addCell(new Label(12, rowCount, "N/A"));
			}
			if (listFollReport.getValidinreason() != null) {
				sheet.addCell(new Label(13, rowCount, listFollReport.getValidinreason()));
			} else {
				sheet.addCell(new Label(13, rowCount, "N/A"));
			}
			if (listFollReport.getPkg_pitched() != null) {
				sheet.addCell(new Label(14, rowCount, listFollReport.getPkg_pitched()));
			} else {
				sheet.addCell(new Label(14, rowCount, "N/A"));
			}
			if (listFollReport.getDepartment() != null) {
				sheet.addCell(new Label(15, rowCount, listFollReport.getDepartment()));
			} else {
				sheet.addCell(new Label(15, rowCount, "N/A"));
			}
			if (listFollReport.getEnquiryStatus() != null) {
				sheet.addCell(new Label(16, rowCount, listFollReport.getEnquiryStatus()));
			} else {
				sheet.addCell(new Label(16, rowCount, "N/A"));
			}
			if (listFollReport.getStatusreason() != null) {
				sheet.addCell(new Label(17, rowCount, listFollReport.getStatusreason()));
			} else {
				sheet.addCell(new Label(17, rowCount, "N/A"));
			}
			if (listFollReport.getRenewaldate() != null) {
				sheet.addCell(new jxl.write.DateTime(18, rowCount, listFollReport.getRenewaldate(),format));
			} else {
				sheet.addCell(new Label(18, rowCount, "N/A"));
			}
			if (listFollReport.getCompletion_percent() != null) {
				sheet.addCell(new Label(19, rowCount, new Integer(listFollReport.getCompletion_percent()).toString()));
			} else {
				sheet.addCell(new Label(19, rowCount, "N/A"));
			}
			if (listFollReport.getProduct() != null) {
				sheet.addCell(new Label(20, rowCount, listFollReport.getProduct()));
			} else {
				sheet.addCell(new Label(20, rowCount, "N/A"));
			}
			if (listFollReport.getSubproduct() != null) {
				sheet.addCell(new Label(21, rowCount, listFollReport.getSubproduct()));
			} else {
				sheet.addCell(new Label(21, rowCount, "N/A"));
			}
			if (listFollReport.getContract_value() != null) {
				sheet.addCell(new Label(22, rowCount, new Integer(listFollReport.getContract_value()).toString()));
			} else {
				sheet.addCell(new Label(22, rowCount, "N/A"));
			}
			if (listFollReport.getRateCust() != null) {
				sheet.addCell(new Label(23, rowCount, listFollReport.getRateCust()));
			} else {
				sheet.addCell(new Label(23, rowCount, "N/A"));
			}
			rowCount++;
		}
	}
}
