package com.indus.source.export;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jxl.write.DateTime;
import jxl.write.Label;
import jxl.write.WritableCellFormat;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import org.springframework.web.servlet.view.document.AbstractJExcelView;
import com.indus.source.form.MaUserTrack;
public class UserTrackExportDataIHP extends AbstractJExcelView
{

	@Override
	protected void buildExcelDocument(	Map<String, Object> model, WritableWorkbook workbook, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
			@SuppressWarnings("unchecked")
			List<MaUserTrack> listMessgerData = (List<MaUserTrack>) model.get("userTrackExportListIHP");
			WritableSheet sheet = workbook.createSheet("Agency Data Export", 0);
			for (int i = 0; i <= 9; i++) {
				sheet.setColumnView(i, 20);
			}
			WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
			sheet.addCell(new Label(0, 0, "Sr_No"));
			sheet.addCell(new Label(1, 0, "Ehr_Id"));
			sheet.addCell(new Label(2, 0, "First Name"));
			sheet.addCell(new Label(3, 0, "Middle Name"));
			sheet.addCell(new Label(4, 0, "Last Name"));
			sheet.addCell(new Label(5, 0, "Mobile No."));
			sheet.addCell(new Label(6, 0, "Logged In Time"));
			int rowCount = 1;
			for (MaUserTrack userInfoIHP : listMessgerData) 
			{
				sheet.addCell(new Label(0, rowCount, new Integer(rowCount).toString()));
				sheet.addCell(new Label(1, rowCount, ""+userInfoIHP.getRECORD_ID()));
				sheet.addCell(new Label(2, rowCount, ""+userInfoIHP.getMM_FIRST_NAME()));
				sheet.addCell(new Label(3, rowCount, ""+userInfoIHP.getMM_MIDDLE_NAME()));
				sheet.addCell(new Label(4, rowCount, ""+userInfoIHP.getMM_LAST_NAME()));
				sheet.addCell(new Label(5, rowCount, ""+userInfoIHP.getPHONE_NO()));
				Timestamp loggedIntime = userInfoIHP.getLOGGEDIN_TIME();
				if(loggedIntime != null) {
				   sheet.addCell(new jxl.write.DateTime(6, rowCount, loggedIntime, format));
				} else {
					sheet.addCell(new Label(4, rowCount, ""));
				}
				rowCount++;
			}
	}
}
