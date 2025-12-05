package com.indus.source.export;
import java.io.BufferedReader;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.view.document.AbstractJExcelView;
import com.indus.source.process.AllFeedback;
import jxl.write.Label;
import jxl.write.WritableCellFormat;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
public class AllLeadsFollowupReports extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			WritableWorkbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<AllFeedback> listFollowUp = (List<AllFeedback>) model
				.get("dataExportList");
		WritableSheet sheet = workbook.createSheet("Indus Data Export", 0);
		for (int i = 0; i <= 9; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(
				new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "FEEDBACK_ID"));
		sheet.addCell(new Label(1, 0, "RECORD_ID"));
		sheet.addCell(new Label(2, 0, "STATUS"));
		sheet.addCell(new Label(3, 0, "CURRENT_STATUS"));
		sheet.addCell(new Label(4, 0, "SOURCE_THROUGH"));
		sheet.addCell(new Label(5, 0, "AREA"));
		sheet.addCell(new Label(6, 0, "FEEDBACK"));
		sheet.addCell(new Label(7, 0, "FOLLOWUP_DATES"));
		sheet.addCell(new Label(8, 0, "OPENCLOSED"));
		sheet.addCell(new Label(9, 0, "VALID_INVALID"));
		sheet.addCell(new Label(10, 0, "CURRENT_DATE"));
		sheet.addCell(new Label(11, 0, "UPDATED_BY"));
		sheet.addCell(new Label(12, 0, "VALID_REASON"));
		sheet.addCell(new Label(13, 0, "PKG_PITCHED"));
		sheet.addCell(new Label(14, 0, "DEPARTMENT"));	
		sheet.addCell(new Label(15, 0, "CREATE_DATE"));
		sheet.addCell(new Label(16, 0, "FOLLOWUP_TYPE"));
		sheet.addCell(new Label(17, 0, "ENQUIRYSTATUS"));
		sheet.addCell(new Label(18, 0, "COMPLETION_PERCENT"));
		sheet.addCell(new Label(19, 0, "STATUS_REASON"));
		sheet.addCell(new Label(20, 0, "RENEWAL_DATE"));
		sheet.addCell(new Label(21, 0, "PRODUCT"));
		sheet.addCell(new Label(22, 0, "SUB PRODUCT"));
		sheet.addCell(new Label(23, 0, "CONTRACT_VALUE"));
		sheet.addCell(new Label(24, 0, "NEXT_FOLLOWUP_TYPE"));
		sheet.addCell(new Label(25, 0, "CC"));
		sheet.addCell(new Label(26, 0, "SENDTO"));
		sheet.addCell(new Label(27, 0, "SUBJECT"));
		sheet.addCell(new Label(28, 0, "UPDATEDBY_LIST"));
		sheet.addCell(new Label(29, 0, "COMPANY_NAME"));
		sheet.addCell(new Label(30, 0, "CALLER_NAME"));
		sheet.addCell(new Label(31, 0, "CONTACT_NUMBER"));
		sheet.addCell(new Label(32, 0, "CORPORATE LEAD TYPE"));
		sheet.addCell(new Label(33, 0, "CURRENT ASSIGNEE"));
		sheet.addCell(new Label(34, 0, "ASSIGNEE NAME"));
		sheet.addCell(new Label(35, 0,  "QUOTE_SEND_DATE"));
		int rowCount = 1;
		for (AllFeedback listFollReport : listFollowUp) {
			int Feedback_id = listFollReport.getFeedbackid();
			if (Feedback_id !=0) {
				sheet.addCell(new Label(0, rowCount,new Integer(Feedback_id).toString()));
			} else {
				sheet.addCell(new Label(0, rowCount, "0"));
			}
			int record_id = listFollReport.getRecordid();
			if (record_id !=0) {
				sheet.addCell(new Label(1, rowCount,new Integer(record_id).toString()));
			} else {
				sheet.addCell(new Label(1, rowCount, "0"));
			}
			if (listFollReport.getStatus() != null) {
				sheet.addCell(new Label(2, rowCount, listFollReport.getStatus()));
			} else {
				sheet.addCell(new Label(2, rowCount, "NA"));
			}
			if (listFollReport.getSubstatus() != null) {
				sheet.addCell(new Label(3, rowCount, listFollReport.getSubstatus()));
			} else {
				sheet.addCell(new Label(3, rowCount, "NA"));
			}
			if (listFollReport.getSourth() != null) {
				sheet.addCell(new Label(4, rowCount, listFollReport.getSourth()));
			} else {
				sheet.addCell(new Label(4, rowCount, "NA"));
			}
			if (listFollReport.getArea() != null) {
				sheet.addCell(new Label(5, rowCount, listFollReport.getArea()));
			} else {
				sheet.addCell(new Label(5, rowCount, "NA"));
			}
			if(listFollReport.getCloserremark()!= null) {
				StringBuffer sb = new StringBuffer();
				String value ;
				BufferedReader bufferRead = new BufferedReader(listFollReport.getCloserremark().getCharacterStream());
				 while ((value = bufferRead .readLine())!=null)
					sb.append(value);
				 String feed=sb.toString();
				 sheet.addCell(new Label(6, rowCount, feed));
				
			} else {
				sheet.addCell(new Label(6, rowCount, "NA"));
			}
			if (listFollReport.getFollowdate() != null) {
				sheet.addCell(new jxl.write.DateTime(7, rowCount, listFollReport.getFollowdate(),format));
			} else {
				sheet.addCell(new Label(7, rowCount, "NA"));
			}
			if (listFollReport.getOpenclosed() != null) {
				sheet.addCell(new Label(8, rowCount, listFollReport.getOpenclosed()));
			} else {
				sheet.addCell(new Label(8, rowCount, "NA"));
			}
			if (listFollReport.getValidinvalid() != null) {
				sheet.addCell(new Label(9, rowCount, listFollReport.getValidinvalid()));
			} else {
				sheet.addCell(new Label(9, rowCount, "NA"));
			}
			if (listFollReport.getCurrentdate() != null) {
				sheet.addCell(new jxl.write.DateTime(10, rowCount, listFollReport.getCurrentdate(),format));
			} else {
				sheet.addCell(new Label(10, rowCount, "NA"));
			}
			if (listFollReport.getUpdatedBy() != null) {
				sheet.addCell(new Label(11, rowCount, listFollReport.getUpdatedBy()));
			} else {
				sheet.addCell(new Label(11, rowCount, "NA"));
			}
			if (listFollReport.getValidinreason() != null) {
				sheet.addCell(new Label(12, rowCount, listFollReport.getValidinreason()));
			} else {
				sheet.addCell(new Label(12, rowCount, "NA"));
			}
			if (listFollReport.getPkg_pitched() != null) {
				sheet.addCell(new Label(13, rowCount, listFollReport.getPkg_pitched()));
			} else {
				sheet.addCell(new Label(13, rowCount, "NA"));
			}
			if (listFollReport.getDepartment() != null) {
				sheet.addCell(new Label(14, rowCount, listFollReport.getDepartment()));
			} else {
				sheet.addCell(new Label(14, rowCount, "NA"));
			}
			if (listFollReport.getCreationdate() != null) {
				sheet.addCell(new jxl.write.DateTime(15, rowCount, listFollReport.getCreationdate(),format));
			} else {
				sheet.addCell(new Label(15, rowCount, "NA"));
			}
			if (listFollReport.getFollowup_type() != null) {
				sheet.addCell(new Label(16, rowCount, listFollReport.getFollowup_type()));
			} else {
				sheet.addCell(new Label(16, rowCount, "NA"));
			}
			if (listFollReport.getEnquiryStatus() != null) {
				sheet.addCell(new Label(17, rowCount, listFollReport.getEnquiryStatus()));
			} else {
				sheet.addCell(new Label(17, rowCount, "NA"));
			}
			if (listFollReport.getCompletion_percent() != null) {
				sheet.addCell(new Label(18, rowCount, new Integer(listFollReport.getCompletion_percent()).toString()));
			} else {
				sheet.addCell(new Label(18, rowCount, "NA"));
			}
			if (listFollReport.getStatusreason() != null) {
				sheet.addCell(new Label(19, rowCount, listFollReport.getStatusreason()));
			} else {
				sheet.addCell(new Label(19, rowCount, "NA"));
			}
			if (listFollReport.getRenewaldate() != null) {
				sheet.addCell(new jxl.write.DateTime(20, rowCount, listFollReport.getRenewaldate(),format));
			} else {
				sheet.addCell(new Label(20, rowCount, "NA"));
			}
			if (listFollReport.getProduct() != null) {
				sheet.addCell(new Label(21, rowCount, listFollReport.getProduct()));
			} else {
				sheet.addCell(new Label(21, rowCount, "NA"));
			}
			if (listFollReport.getSubproduct() != null) {
				sheet.addCell(new Label(22, rowCount, listFollReport.getSubproduct()));
			} else {
				sheet.addCell(new Label(22, rowCount, "NA"));
			}
			if (listFollReport.getContract_value() != null) {
				sheet.addCell(new Label(23, rowCount, new Integer(listFollReport.getContract_value()).toString()));
			} else {
				sheet.addCell(new Label(23, rowCount, "NA"));
			}
			if (listFollReport.getNext_followup_type() != null) {
				sheet.addCell(new Label(24, rowCount, listFollReport.getNext_followup_type()));
			} else {
				sheet.addCell(new Label(24, rowCount, "NA"));
			}
			if (listFollReport.getCc() != null) {
				sheet.addCell(new Label(25, rowCount, listFollReport.getCc()));
			} else {
				sheet.addCell(new Label(25, rowCount, "NA"));
			}
			if (listFollReport.getSendTo() != null) {
				sheet.addCell(new Label(26, rowCount, listFollReport.getSendTo()));
			} else {
				sheet.addCell(new Label(26, rowCount, "NA"));
			}
			if (listFollReport.getSubject() != null) {
				sheet.addCell(new Label(27, rowCount, listFollReport.getSubject()));
			} else {
				sheet.addCell(new Label(27, rowCount, "NA"));
			}
			if (listFollReport.getUpdatedBy_list() != null) {
				sheet.addCell(new Label(28, rowCount, listFollReport.getUpdatedBy_list()));
			} else {
				sheet.addCell(new Label(28, rowCount, "NA"));
			}
			
			if (listFollReport.getCompanyname() != null) {
				sheet.addCell(new Label(29, rowCount, listFollReport.getCompanyname()));
			} else {
				sheet.addCell(new Label(29, rowCount, "NA"));
			}
			if (listFollReport.getBody() != null) {
				sheet.addCell(new Label(30, rowCount, listFollReport.getBody()));
			} else {
				sheet.addCell(new Label(30, rowCount, "NA"));
			}
			if (listFollReport.getContno() != null) {
				sheet.addCell(new Label(31, rowCount, listFollReport.getContno()));
			} else {
				sheet.addCell(new Label(31, rowCount, "NA"));
			}
			if (listFollReport.getCorporate_lead_type() != null) {
				sheet.addCell(new Label(32, rowCount, listFollReport.getCorporate_lead_type()));
			} else {
				sheet.addCell(new Label(32, rowCount, "NA"));
			}
			if (listFollReport.getAssignto() != null) {
				sheet.addCell(new Label(33, rowCount, listFollReport.getAssignto()));
			} else {
				sheet.addCell(new Label(33, rowCount, "NA"));
			}
			if (listFollReport.getCreatedby() != null) {
				sheet.addCell(new Label(34, rowCount, listFollReport.getCreatedby()));
			} else {
				sheet.addCell(new Label(34, rowCount, "NA"));
			}
			if (listFollReport.getQuote_send_date() != null) {
				sheet.addCell(new jxl.write.DateTime(35, rowCount, listFollReport.getQuote_send_date(),format));
			} else {
				sheet.addCell(new Label(35, rowCount, "NA"));
			}
			
			rowCount++;
		}
	}
}