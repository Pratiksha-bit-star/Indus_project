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
public class PhcReportExport extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			WritableWorkbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<PhcLead> listOfData = (List<PhcLead>) model
				.get("PhcReportExportList");
		WritableSheet sheet = workbook.createSheet("PHC Lead Report", 0);
		for (int i = 0; i <= 9; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(
				new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "Sr No."));
		sheet.addCell(new Label(1, 0, "Record ID"));
		sheet.addCell(new Label(2, 0, "Lead Name"));
		sheet.addCell(new Label(3, 0, "Status"));
		sheet.addCell(new Label(4, 0, "Mobile No."));
		sheet.addCell(new Label(5, 0, "Email Id"));
		sheet.addCell(new Label(6, 0, "Comments"));
		sheet.addCell(new Label(7, 0, "FollowUp Type"));
		sheet.addCell(new Label(8, 0, "Creation Date"));
		sheet.addCell(new Label(9, 0, "Created By"));
		int rowCount = 1;
		for (PhcLead listReport : listOfData) {
			sheet.addCell(new Label(0, rowCount, new Integer(rowCount)
					.toString()));
			int record_id = listReport.getRecord_id();
			if (record_id !=0) {
				sheet.addCell(new Label(1, rowCount,new Integer(record_id).toString()));
			} else {
				sheet.addCell(new Label(1, rowCount, "0"));
			}
			sheet.addCell(new Label(2, rowCount, listReport.getLead_name()));
			sheet.addCell(new Label(3, rowCount, listReport.getStatus()));
			sheet.addCell(new Label(4, rowCount, listReport.getMobile()));
			if (listReport.getEmail() != null) {
				sheet.addCell(new Label(5, rowCount, listReport.getEmail()));
			} else {
				sheet.addCell(new Label(5, rowCount, "N/A"));
			}
			sheet.addCell(new Label(6, rowCount, listReport.getComments()));
			sheet.addCell(new Label(7, rowCount, listReport.getFollowuptype()));
			Date CreationDate = listReport.getCreationDate();
			if (CreationDate != null) {
				sheet.addCell(new jxl.write.DateTime(8, rowCount, CreationDate,format));
			}else {
				sheet.addCell(new Label(8, rowCount, "N/A"));
			}
			sheet.addCell(new Label(9, rowCount, listReport.getCreatedBy()));
			rowCount++;
		}
	}
}