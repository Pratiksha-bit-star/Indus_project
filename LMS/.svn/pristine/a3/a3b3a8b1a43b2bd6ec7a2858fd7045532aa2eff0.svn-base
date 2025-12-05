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
import com.indus.phc.process.PhcLead;
public class phcFollowUpDataReports extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			WritableWorkbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<PhcLead> listOfData = (List<PhcLead>) model.get("dataExportPHCLeadsMaster");
		WritableSheet sheet = workbook.createSheet("Follow up data report", 0);
		WritableCellFormat format = new jxl.write.WritableCellFormat(
				new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss a"));
		for (int i = 0; i <= 9; i++) {
			sheet.setColumnView(i, 20);
		}
		sheet.addCell(new Label(0, 0, "Sr No."));
		sheet.addCell(new Label(1, 0, "Next FollowUp Date"));
		sheet.addCell(new Label(2, 0, "Next FollowUp Type"));
		sheet.addCell(new Label(3, 0, "Comments"));
		sheet.addCell(new Label(4, 0, "Lead Name"));
		sheet.addCell(new Label(5, 0, "Mobile"));
		sheet.addCell(new Label(6, 0, "Updated By"));
		int rowCount = 1;
		for (PhcLead phcLeads : listOfData) {
			sheet.addCell(new Label(0, rowCount, new Integer(rowCount)
					.toString()));
			Date nextfollowupDate = phcLeads.getNext_followup_date();
			if (nextfollowupDate != null) {
				sheet.addCell(new jxl.write.DateTime(1, rowCount, nextfollowupDate,format));
			}else {
				sheet.addCell(new Label(1, rowCount, "N/A"));
			}
			if (phcLeads.getNext_followup_type() != null) {
				sheet.addCell(new Label(2, rowCount, phcLeads.getNext_followup_type()));
			} else {
				sheet.addCell(new Label(2, rowCount, "N/A"));
			}
			sheet.addCell(new Label(3, rowCount, phcLeads.getComments()));
			sheet.addCell(new Label(4, rowCount, phcLeads.getLead_name()));
			sheet.addCell(new Label(5, rowCount, phcLeads.getMobile()));
			sheet.addCell(new Label(6, rowCount, phcLeads.getUpdatedBy()));
			rowCount++;
		}
	}
}