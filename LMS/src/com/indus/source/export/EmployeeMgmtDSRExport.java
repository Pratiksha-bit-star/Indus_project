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
import com.indus.source.form.EmployeeSprintMaster;
public class EmployeeMgmtDSRExport extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			WritableWorkbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<EmployeeSprintMaster> listdata = (List<EmployeeSprintMaster>) model.get("employeeMgmtDSRExport");
		WritableSheet sheet = workbook.createSheet("Data Export", 0);
		@SuppressWarnings("unused")
		WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		
		sheet.addCell(new Label(0, 0, "RECORD_ID"));
		sheet.addCell(new Label(1, 0, "DEPARTMENT"));
		sheet.addCell(new Label(2, 0, "SUB_DEPARTMENT"));
		sheet.addCell(new Label(3, 0, "PROJECT"));
		sheet.addCell(new Label(4, 0, "TASK"));
		sheet.addCell(new Label(5, 0, "PRIORITY"));
		sheet.addCell(new Label(6, 0, "STATUS"));
		sheet.addCell(new Label(7, 0, "STATUS_PERCENTAGE"));
		sheet.addCell(new Label(8, 0, "STARTDATES"));
		sheet.addCell(new Label(9, 0, "DELIVARYDATES"));
		sheet.addCell(new Label(10, 0, "ENDDATES"));
		sheet.addCell(new Label(11, 0, "ESTIMATED_HRS"));
		sheet.addCell(new Label(12, 0, "SPENT_HRS"));
		sheet.addCell(new Label(13, 0, "ASSIGNTO"));
		sheet.addCell(new Label(14, 0, "REMARK"));
		sheet.addCell(new Label(15, 0, "DEPENDENCIES"));
		int rowCount = 1;
		for (EmployeeSprintMaster exportData : listdata) {
			sheet.addCell(new jxl.write.Number(0, rowCount, exportData.getRECORD_ID()));
			sheet.addCell(new Label(1, rowCount, exportData.getDEPARTMENT()));
			sheet.addCell(new Label(2, rowCount, exportData.getSUB_DEPARTMENT()));
			sheet.addCell(new Label(3, rowCount, exportData.getPROJECT()));
			sheet.addCell(new Label(4, rowCount, exportData.getTASK()));
			sheet.addCell(new Label(5, rowCount, exportData.getPRIORITY()));
			sheet.addCell(new Label(6, rowCount, exportData.getSTATUS()));
			sheet.addCell(new Label(7, rowCount, exportData.getSTATUS_PERCENTAGE()));
			
			
			if(exportData.getSTARTDATES() != null) {
				sheet.addCell(new jxl.write.DateTime(8, rowCount, exportData.getSTARTDATES(),format));
			}
			if(exportData.getDELIVARYDATES() != null) {
				sheet.addCell(new jxl.write.DateTime(9, rowCount, exportData.getDELIVARYDATES(), format));
			}
			if(exportData.getENDDATES() != null) {
				sheet.addCell(new jxl.write.DateTime(10, rowCount, exportData.getENDDATES(), format));
			}
			
			
			/*sheet.addCell(new Label(8, rowCount, exportData.getSTARTDATES()));
			sheet.addCell(new Label(9, rowCount, exportData.getDELIVARYDATES()));
			sheet.addCell(new Label(10, rowCount, exportData.getENDDATES()));*/
			sheet.addCell(new Label(11, rowCount, exportData.getESTIMATED_HRS()));
			sheet.addCell(new Label(12, rowCount, exportData.getSPENT_HRS()));
			sheet.addCell(new Label(13, rowCount, exportData.getASSIGNTO()));
			sheet.addCell(new Label(14, rowCount, exportData.getREMARK()));
			sheet.addCell(new Label(15, rowCount, exportData.getDEPENDENCIES()));
		   rowCount++;
		}
	}
}