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
import com.indus.phc.process.RegistrationPhc;
public class PreRegistrationProcess extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			WritableWorkbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<RegistrationPhc> listOfData = (List<RegistrationPhc>) model
				.get("dataExportPreRegistr");
		WritableSheet sheet = workbook.createSheet(
				"PreRegistration Process Report", 0);
		for (int i = 0; i <= 9; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(
				new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss a"));
		sheet.addCell(new Label(0, 0, "Sr No."));
		sheet.addCell(new Label(1, 0, "Record ID"));
		sheet.addCell(new Label(2, 0, "Next FollowUp Date"));
		sheet.addCell(new Label(3, 0, "Next FollowUp Type"));
		sheet.addCell(new Label(4, 0, "Employee ID"));
		sheet.addCell(new Label(5, 0, "PHC ID"));
		sheet.addCell(new Label(6, 0, "Creation Date"));
		sheet.addCell(new Label(7, 0, "PHC Team Location"));
		sheet.addCell(new Label(8, 0, "First Name"));
		sheet.addCell(new Label(9, 0, "Last Name"));
		sheet.addCell(new Label(10, 0, "Email"));
		sheet.addCell(new Label(11, 0, "Contact No"));
		sheet.addCell(new Label(12, 0, "Occupation"));
		sheet.addCell(new Label(13, 0, "Comment"));
		sheet.addCell(new Label(14, 0, "Activity Id"));
		sheet.addCell(new Label(15, 0, "PHC Status"));
		sheet.addCell(new Label(16, 0, "Created By"));
		sheet.addCell(new Label(17, 0, "Updated By"));
		int rowCount = 1;
		for (RegistrationPhc preRegReport : listOfData) {
			sheet.addCell(new Label(0, rowCount, new Integer(rowCount).toString()));
			 if(preRegReport.getRecord_id()!=null)
	         {
	        	 sheet.addCell(new Label(1, rowCount,  new Integer(preRegReport.getRecord_id()).toString()));
	         }
	         else
	         {
	        	 sheet.addCell(new Label(1, rowCount, "N/A")); 
	         }
			Date nextfollowupDate = preRegReport.getNext_followup_date();
			if (nextfollowupDate != null) {
				sheet.addCell(new jxl.write.DateTime(2, rowCount, nextfollowupDate,format));
			}else {
				sheet.addCell(new Label(2, rowCount, "N/A"));
			}
			
			if (preRegReport.getNext_followup_type() != null) {
				sheet.addCell(new Label(3, rowCount, preRegReport.getNext_followup_type()));
			} else {
				sheet.addCell(new Label(3, rowCount, "N/A"));
			}
			
			 if(preRegReport.getEmployeeId()!=null)
	         {
	        	 sheet.addCell(new Label(4, rowCount,  new Integer(preRegReport.getEmployeeId()).toString()));
	         }
	         else
	         {
	        	 sheet.addCell(new Label(4, rowCount, "N/A")); 
	         }

				if (preRegReport.getPhcid() != null) {
					sheet.addCell(new Label(5, rowCount, preRegReport.getPhcid()));
				} else {
					sheet.addCell(new Label(5, rowCount, "N/A"));
				}
			Date creationDate = preRegReport.getCreationDate();
			if (creationDate != null) {
				sheet.addCell(new jxl.write.DateTime(6, rowCount, creationDate,format));
			}else {
				sheet.addCell(new Label(6, rowCount, "N/A"));
			}
			
			if (preRegReport.getGroup_location() != null) {
				sheet.addCell(new Label(7, rowCount, preRegReport.getGroup_location()));
			} else {
				sheet.addCell(new Label(7, rowCount, "N/A"));
			}
			sheet.addCell(new Label(8, rowCount, preRegReport.getFirst_name()));
			sheet.addCell(new Label(9, rowCount, preRegReport.getLast_name()));
			if (preRegReport.getEmail() != null) {
				sheet.addCell(new Label(10, rowCount, preRegReport.getEmail()));
			} else {
				sheet.addCell(new Label(10, rowCount, "N/A"));
			}
			if (preRegReport.getMobile() != null) {
				sheet.addCell(new Label(11, rowCount, preRegReport.getMobile()));
			} else {
				sheet.addCell(new Label(11, rowCount, "N/A"));
			}
			if (preRegReport.getOccupation() != null) {
				sheet.addCell(new Label(12, rowCount, preRegReport.getOccupation()));
			} else {
				sheet.addCell(new Label(12, rowCount, "N/A"));
			}
			if (preRegReport.getCloserremark() != null) {
				sheet.addCell(new Label(13, rowCount, preRegReport.getCloserremark()));
			} else {
				sheet.addCell(new Label(13, rowCount, "N/A"));
			}
			if (preRegReport.getActivityid() != null) {
				sheet.addCell(new Label(14, rowCount, preRegReport.getActivityid()));
			} else {
				sheet.addCell(new Label(14, rowCount, "N/A"));
			}
			if (preRegReport.getStatus() != null) {
				sheet.addCell(new Label(15, rowCount, preRegReport.getStatus()));
			} else {
				sheet.addCell(new Label(15, rowCount, "N/A"));
			}
			if (preRegReport.getCreatedby() != null) {
				sheet.addCell(new Label(16, rowCount, preRegReport.getCreatedby()));
			} else {
				sheet.addCell(new Label(16, rowCount, "N/A"));
			}
			if (preRegReport.getUpdatedBy() != null) {
				sheet.addCell(new Label(17, rowCount, preRegReport.getUpdatedBy()));
			} else {
				sheet.addCell(new Label(17, rowCount, "N/A"));
			}
			rowCount++;
		}
	}
}