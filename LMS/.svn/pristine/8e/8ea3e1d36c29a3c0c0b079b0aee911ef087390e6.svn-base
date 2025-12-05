package com.indus.source.export;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import jxl.write.Label;
import jxl.write.WritableCellFormat;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import org.springframework.web.servlet.view.document.AbstractJExcelView;
import com.indus.source.form.MswipeFollowup;
public class MswipeFollowupReport extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			WritableWorkbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<MswipeFollowup> listdata = (List<MswipeFollowup>) model.get("mswipfollowupexport");
		WritableSheet sheet = workbook.createSheet("Data Export", 0);
		WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "RECORD_ID"));
		sheet.addCell(new Label(1, 0, "Creation Date"));
		sheet.addCell(new Label(2, 0, "Member Id"));
		sheet.addCell(new Label(3, 0, "Followup_Status"));
		sheet.addCell(new Label(4, 0, "Remarks"));
		sheet.addCell(new Label(5, 0, "RID"));
		sheet.addCell(new Label(6, 0, "LONGITUDE"));
		sheet.addCell(new Label(7, 0, "LATITUDE"));
		sheet.addCell(new Label(8, 0, "ADDRESS"));
		sheet.addCell(new Label(9, 0, "AREA"));
		sheet.addCell(new Label(10, 0, "CITY"));
		sheet.addCell(new Label(11, 0, "STATE"));
		sheet.addCell(new Label(12, 0, "COUNTRY"));
		sheet.addCell(new Label(13, 0, "PINCODE"));
		sheet.addCell(new Label(14, 0, "NAME"));
		sheet.addCell(new Label(15, 0, "EmpID"));
		int rowCount = 1;
		for (MswipeFollowup exportData : listdata) {
			sheet.addCell(new jxl.write.Number(0, rowCount, exportData.getRecord_id()));
			if(exportData.getCreation_date() != null) {
				sheet.addCell(new jxl.write.DateTime(1, rowCount, exportData.getCreation_date(),format));
			}
			sheet.addCell(new jxl.write.Number(2, rowCount, exportData.getMember_id()));
			sheet.addCell(new Label(3, rowCount, exportData.getFollowup_status()));
			sheet.addCell(new Label(4, rowCount, exportData.getRemarks()));
			sheet.addCell(new Label(5, rowCount, exportData.getR_id()));
			sheet.addCell(new Label(6, rowCount, exportData.getLongitude()));
			sheet.addCell(new Label(7, rowCount, exportData.getLatitude()));
			sheet.addCell(new Label(8, rowCount, exportData.getAddress()));
			sheet.addCell(new Label(9, rowCount, exportData.getArea()));
			sheet.addCell(new Label(10, rowCount, exportData.getCity()));
			sheet.addCell(new Label(11, rowCount, exportData.getState()));
			sheet.addCell(new Label(12, rowCount, exportData.getCountry()));
			sheet.addCell(new Label(13, rowCount, exportData.getPincode()));
			sheet.addCell(new Label(14, rowCount, exportData.getName()));
		   if(exportData.getEmpID() != null)
				 sheet.addCell(new jxl.write.Number(15, rowCount, exportData.getEmpID()));
			else
				sheet.addCell(new Label(15, rowCount, "null"));
		   rowCount++;
		}
	}
}