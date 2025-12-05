package com.indus.source.export;
import java.sql.Timestamp;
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
import com.indus.phc.process.PhcLead;
public class PHCLeads extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			WritableWorkbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<PhcLead> listOfData = (List<PhcLead>) model
				.get("dataExportPHCLeads");
		WritableSheet sheet = workbook.createSheet("PHC Lead Report", 0);
		for (int i = 0; i <= 9; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(
				new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss a"));
		sheet.addCell(new Label(0, 0, "Sr No."));
		sheet.addCell(new Label(1, 0, "Record ID."));
		sheet.addCell(new Label(2, 0, "Next FollowUp Date"));
		sheet.addCell(new Label(3, 0, "Next FollowUp Type"));
		sheet.addCell(new Label(4, 0, "Employee ID"));
		sheet.addCell(new Label(5, 0, "Lead Name"));
		sheet.addCell(new Label(6, 0, "Contact No"));
		sheet.addCell(new Label(7, 0, "Alternate Ph no."));
		sheet.addCell(new Label(8, 0, "Email"));
		sheet.addCell(new Label(9, 0, "Pincode"));
		sheet.addCell(new Label(10, 0, "PHC Team Location"));
		sheet.addCell(new Label(11, 0, "Activity ID"));
		sheet.addCell(new Label(12, 0, "City"));
		sheet.addCell(new Label(13, 0, "Country"));
		sheet.addCell(new Label(14, 0, "Status"));
		sheet.addCell(new Label(15, 0, "Sale Type"));
		sheet.addCell(new Label(16, 0, "Package Amount"));
		sheet.addCell(new Label(17, 0, "Organiser PHC"));
		sheet.addCell(new Label(18, 0, "Package Taken"));
		sheet.addCell(new Label(19, 0, "Receipt No."));
		sheet.addCell(new Label(20, 0, "Receipt Date"));
		sheet.addCell(new Label(21, 0, "Member Id"));
		sheet.addCell(new Label(22, 0, "Mr Corp Id"));
		sheet.addCell(new Label(23, 0, "Join Date"));
		sheet.addCell(new Label(24, 0, "No Of FollowUps"));
		sheet.addCell(new Label(25, 0, "Closure Mark"));
		sheet.addCell(new Label(26, 0, "Creation Date"));
		sheet.addCell(new Label(27, 0, "Created By"));
		sheet.addCell(new Label(28, 0, "Updated By"));
		sheet.addCell(new Label(29, 0, "Modified Date"));
		int rowCount = 1;
		for (PhcLead phcLeads : listOfData) {
			sheet.addCell(new Label(0, rowCount, new Integer(rowCount)
					.toString()));
			if(phcLeads.getRecord_id() != null){
				sheet.addCell(new Label(1, rowCount, new Integer(phcLeads.getRecord_id()).toString()));
			}else{
				sheet.addCell(new Label(1,rowCount,"N/A"));
			}
			Date nextfollowupDate = phcLeads.getNext_followup_date();
			if (nextfollowupDate != null) {
				sheet.addCell(new jxl.write.DateTime(2, rowCount, nextfollowupDate,format));
			}else {
				sheet.addCell(new Label(2, rowCount, "N/A"));
			}
			if (phcLeads.getNext_followup_type() != null) {
				sheet.addCell(new Label(3, rowCount, phcLeads.getNext_followup_type()));
			} else {
				sheet.addCell(new Label(3, rowCount, "N/A"));
			}
			
			if(phcLeads.getEmployeeId() != null){
				sheet.addCell(new Label(4, rowCount, new Integer(phcLeads.getEmployeeId()).toString()));
			}else{
				sheet.addCell(new Label(4,rowCount,"N/A"));
			}
			sheet.addCell(new Label(5, rowCount, phcLeads.getLead_name()));
			
			sheet.addCell(new Label(6, rowCount, phcLeads.getMobile()));
			if (phcLeads.getAlternateNo() != null) {
				sheet.addCell(new Label(7, rowCount, phcLeads.getAlternateNo()));
			} else {
				sheet.addCell(new Label(7, rowCount, "N/A"));
			}
           if (phcLeads.getEmail() != null) {
				sheet.addCell(new Label(8, rowCount, phcLeads.getEmail()));
			} else {
				sheet.addCell(new Label(8, rowCount, "N/A"));
			}
			if (phcLeads.getPincode() != null) {
				sheet.addCell(new Label(9, rowCount, phcLeads.getPincode()));
			} else {
				sheet.addCell(new Label(9, rowCount, "N/A"));
			}
			if (phcLeads.getGroupLocation() != null) {
				sheet.addCell(new Label(10, rowCount, phcLeads
						.getGroupLocation()));
			} else {
				sheet.addCell(new Label(10, rowCount, "N/A"));
			}
			if (phcLeads.getActivityId() != null) {
				sheet.addCell(new Label(11, rowCount, phcLeads.getActivityId()));
			} else {
				sheet.addCell(new Label(11, rowCount, "N/A"));
			}
			if (phcLeads.getCityName() != null) {
				sheet.addCell(new Label(12, rowCount, phcLeads.getCityName()));
			} else {
				sheet.addCell(new Label(12, rowCount, "N/A"));
			}
			if (phcLeads.getCountry() != null) {
				sheet.addCell(new Label(13, rowCount, phcLeads.getCountry()));
			} else {
				sheet.addCell(new Label(13, rowCount, "N/A"));
			}
			if (phcLeads.getCurrentleadstatus() != null) {
				sheet.addCell(new Label(14, rowCount, phcLeads.getCurrentleadstatus()));
			} else {
				sheet.addCell(new Label(14, rowCount, "N/A"));
			}
			if (phcLeads.getSaletype() != null) {
				sheet.addCell(new Label(15, rowCount, phcLeads.getSaletype()));
			} else {
				sheet.addCell(new Label(15, rowCount, "N/A"));
			}
			if (phcLeads.getPackageamount() != null) {
				sheet.addCell(new Label(16, rowCount, new Integer(phcLeads.getPackageamount()).toString()));
			} else {
				sheet.addCell(new Label(16, rowCount, "N/A"));
			}
			if (phcLeads.getOrganiserphc() != null) {
				sheet.addCell(new Label(17, rowCount, phcLeads.getOrganiserphc()));
			} else {
				sheet.addCell(new Label(17, rowCount, "N/A"));
			}
			if (phcLeads.getPackagetaken() != null) {
				sheet.addCell(new Label(18, rowCount, phcLeads.getPackagetaken()));
			} else {
				sheet.addCell(new Label(18, rowCount, "N/A"));
			}
			if (phcLeads.getReceiptNo() != null) {
				sheet.addCell(new Label(19, rowCount, phcLeads.getReceiptNo()));
			} else {
				sheet.addCell(new Label(19, rowCount, "N/A"));
			}
			if (phcLeads.getReceiptDate() != null) {
				sheet.addCell(new Label(20, rowCount, phcLeads.getReceiptDate()));
			} else {
				sheet.addCell(new Label(20, rowCount, "N/A"));
			}
			if (phcLeads.getMember_id() != null) {
				sheet.addCell(new Label(21, rowCount, phcLeads.getMember_id()));
			} else {
				sheet.addCell(new Label(21, rowCount, "N/A"));
			}
			if (phcLeads.getMr_corp_Id() != null) {
				sheet.addCell(new Label(22, rowCount, phcLeads.getMr_corp_Id()));
			} else {
				sheet.addCell(new Label(22, rowCount, "N/A"));
			}
			if (phcLeads.getCd_join_Date() != null) {
				sheet.addCell(new Label(23, rowCount, phcLeads.getCd_join_Date()));
			} else {
				sheet.addCell(new Label(23, rowCount, "N/A"));
			}
			
			if (phcLeads.getNooffolowups() != null) {
				sheet.addCell(new Label(24, rowCount, new Integer(phcLeads.getNooffolowups()).toString()));
			} else {
				sheet.addCell(new Label(24, rowCount, "N/A"));
			}
			if (phcLeads.getComments() != null) {
				sheet.addCell(new Label(25, rowCount, phcLeads.getComments()));
			} else {
				sheet.addCell(new Label(25, rowCount, "N/A"));
			}
			Timestamp creationDate = (Timestamp) phcLeads.getCreationDate();
			if (creationDate != null) {
				sheet.addCell(new jxl.write.DateTime(26, rowCount,creationDate, format));
			}
			if (phcLeads.getCreatedBy() != null) {
				sheet.addCell(new Label(27, rowCount, phcLeads.getCreatedBy()));
			} else {
				sheet.addCell(new Label(27, rowCount, "N/A"));
			}
			if (phcLeads.getUpdatedBy() != null) {
				sheet.addCell(new Label(28, rowCount, phcLeads.getUpdatedBy()));
			} else {
				sheet.addCell(new Label(28, rowCount, "N/A"));
			}
			Timestamp Modifieddate = (Timestamp) phcLeads.getModifieddate();
			if (creationDate != null) {
				sheet.addCell(new jxl.write.DateTime(29, rowCount,Modifieddate, format));
			}
			rowCount++;
		}
	}
}