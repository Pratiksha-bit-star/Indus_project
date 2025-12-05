package com.indus.source.export;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import jxl.write.Label;
import jxl.write.WritableCellFormat;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import org.springframework.web.servlet.view.document.AbstractJExcelView;
import com.indus.phc.process.Activity;
public class ActivityReport extends AbstractJExcelView {

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			WritableWorkbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<Activity> listOfData = (List<Activity>) model
				.get("dataExportActivity");
		WritableSheet sheet = workbook.createSheet("Activity Report", 0);
		for (int i = 0; i <= 9; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(
				new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss a"));

		sheet.addCell(new Label(0, 0, "Record ID"));
		sheet.addCell(new Label(1, 0, "Activity Id"));
		sheet.addCell(new Label(2, 0, "Activity Date"));
		sheet.addCell(new Label(3, 0, "Activity Type"));
		sheet.addCell(new Label(4, 0, "Activity Name"));
		sheet.addCell(new Label(5, 0, "Venue"));
		sheet.addCell(new Label(6, 0, "PHC Team Location"));
		sheet.addCell(new Label(7, 0, "No Of Guests"));
		sheet.addCell(new Label(8, 0, "City"));
		sheet.addCell(new Label(9, 0, "Creation Date"));
		sheet.addCell(new Label(10, 0, "Created By"));

		int rowCount = 1;

		for (Activity act : listOfData) {
			sheet.addCell(new Label(0, rowCount, new Integer(rowCount).toString()));
			sheet.addCell(new Label(1, rowCount, act.getActivityid()));
            Timestamp Activity_date = (Timestamp) act.getActivity_date();
			if (Activity_date != null) {
				sheet.addCell(new jxl.write.DateTime(2, rowCount,Activity_date, format));
			}
            if (act.getActivitytype() != null) {
				sheet.addCell(new Label(3, rowCount, act.getActivitytype()));
			} else {
				sheet.addCell(new Label(3, rowCount, "N/A"));
			}
           if (act.getActivity_name() != null) {
				sheet.addCell(new Label(4, rowCount, act.getActivity_name()));
			} else {
				sheet.addCell(new Label(4, rowCount, "N/A"));
			}
			if (act.getLocation() != null) {
				sheet.addCell(new Label(5, rowCount, act.getLocation()));
			} else {
				sheet.addCell(new Label(5, rowCount, "N/A"));
			}
			if (act.getGroup_location() != null) {
				sheet.addCell(new Label(6, rowCount, act.getGroup_location()));
			} else {
				sheet.addCell(new Label(6, rowCount, "N/A"));
			}
			if (act.getGuestscount() != null) {
				sheet.addCell(new Label(7, rowCount, act.getGuestscount().toString()));
			} else {
				sheet.addCell(new Label(7, rowCount, "N/A"));
			}
			if (act.getCityname() != null) {
				sheet.addCell(new Label(8, rowCount, act.getCityname()));
			} else {
				sheet.addCell(new Label(8, rowCount, "N/A"));
			}
		      Timestamp Creation_datetime = (Timestamp) act.getCreation_datetime();
			if (Creation_datetime != null) {
				sheet.addCell(new jxl.write.DateTime(9, rowCount,Creation_datetime, format));
			}
			if (act.getCreated_by() != null) {
				sheet.addCell(new Label(10, rowCount, act.getCreated_by()));
			} else {
				sheet.addCell(new Label(10, rowCount, "N/A"));
			}

			rowCount++;
		}

	}

}