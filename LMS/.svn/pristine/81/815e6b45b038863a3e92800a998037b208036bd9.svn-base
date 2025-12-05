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
import com.indus.source.form.MaUserTrack;
public class UserTrackExportData extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(	Map<String, Object> model, WritableWorkbook workbook, HttpServletRequest request, HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<MaUserTrack> listMessgerData = (List<MaUserTrack>) model.get("userTrackExportList");
		WritableSheet sheet = workbook.createSheet("Agency Data Export", 0);
		for (int i = 0; i <= 9; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "Record ID"));
		sheet.addCell(new Label(1, 0, "UserName"));
		sheet.addCell(new Label(2, 0, "First Name"));
		sheet.addCell(new Label(3, 0, "Middle Name"));
		sheet.addCell(new Label(4, 0, "Last Name"));
		sheet.addCell(new Label(5, 0, "Mobile No."));
		sheet.addCell(new Label(6, 0, "Logged In Time"));
		sheet.addCell(new Label(7, 0, "Status"));
		int rowCount = 1;
		for (MaUserTrack userInfo : listMessgerData) 
		{
			sheet.addCell(new Label(0, rowCount, new Integer(rowCount).toString()));
			sheet.addCell(new Label(1, rowCount, ""+userInfo.getMEMBER_ID()));
			sheet.addCell(new Label(2, rowCount, ""+userInfo.getMM_FIRST_NAME()));
			sheet.addCell(new Label(3, rowCount, ""+userInfo.getMM_MIDDLE_NAME()));
			sheet.addCell(new Label(4, rowCount, ""+userInfo.getMM_LAST_NAME()));
			sheet.addCell(new Label(5, rowCount, ""+userInfo.getPHONE_NO()));
			Timestamp loggedIntime = userInfo.getLOGGEDIN_TIME();
			if(loggedIntime != null) {
			   sheet.addCell(new jxl.write.DateTime(6, rowCount, loggedIntime, format));
			} else {
				sheet.addCell(new Label(6, rowCount, ""));
			}
			sheet.addCell(new Label(7, rowCount, ""+userInfo.getSTATUS()));
			rowCount++;
		}
	}
}
