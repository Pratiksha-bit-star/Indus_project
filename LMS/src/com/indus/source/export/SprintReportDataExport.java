package com.indus.source.export;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.view.document.AbstractJExcelView;
import com.indus.source.form.EmployeeSprintMaster;
import jxl.write.Label;
import jxl.write.WritableCellFormat;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
public class SprintReportDataExport extends AbstractJExcelView
{
	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			WritableWorkbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<EmployeeSprintMaster> listEmpanelment = (List<EmployeeSprintMaster>) model.get("SprintReportDataExport");
		WritableSheet sheet = workbook.createSheet("Sprint Report Data Export",0);
		for (int i = 0; i <= 9; i++) {
			sheet.setColumnView(i, 20);
		}
		
		WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MMM d, yyyy"));
		sheet.addCell(new Label(0, 0, "Record ID"));
		sheet.addCell(new Label(1, 0, "SUPERPROJECT"));
		sheet.addCell(new Label(2, 0, "SUB_DEPARTMENT"));
		sheet.addCell(new Label(3, 0, "PROJECT"));
		sheet.addCell(new Label(4, 0, "TASK"));
		sheet.addCell(new Label(5, 0, "PRIORITY"));
		sheet.addCell(new Label(6, 0, "STARTDATE"));
		sheet.addCell(new Label(7, 0, "DELIVARYDATE"));
		sheet.addCell(new Label(8, 0, "ENDDATE"));
		sheet.addCell(new Label(9, 0, "ESTIMATED_HRS"));
		sheet.addCell(new Label(10, 0, "SPENT_HRS"));
		sheet.addCell(new Label(11, 0, "STATUS"));
		sheet.addCell(new Label(12, 0, "STATUS_PERCENTAGE"));
		sheet.addCell(new Label(13, 0, "ASSIGNTO"));
		sheet.addCell(new Label(14, 0, "REMARK"));
		sheet.addCell(new Label(15, 0, "DEPENDENCIES"));
		
		int rowCount = 1;
		for (EmployeeSprintMaster EmpanelmentReport : listEmpanelment) {
			sheet.addCell(new jxl.write.Number(0, rowCount, EmpanelmentReport.getRECORD_ID()));
			if (EmpanelmentReport.getSUPERPROJECT() != null) {
				sheet.addCell(new Label(1, rowCount, EmpanelmentReport.getSUPERPROJECT()));
			} else {
				sheet.addCell(new Label(1, rowCount, "N/A"));
			}
			if (EmpanelmentReport.getSUB_DEPARTMENT() != null) {
				sheet.addCell(new Label(2, rowCount, EmpanelmentReport.getSUB_DEPARTMENT()));
			} else {
				sheet.addCell(new Label(2, rowCount, "N/A"));
			}
			if (EmpanelmentReport.getPROJECT() != null) {
				sheet.addCell(new Label(3, rowCount, EmpanelmentReport.getPROJECT()));
			} else {
				sheet.addCell(new Label(3, rowCount, "N/A"));
			}
			
			if (EmpanelmentReport.getTASK() != null) {
				sheet.addCell(new Label(4, rowCount, EmpanelmentReport.getTASK()));
			} else {
				sheet.addCell(new Label(4, rowCount, "N/A"));
			}
		
			if (EmpanelmentReport.getPRIORITY() != null) {
				sheet.addCell(new Label(5, rowCount, EmpanelmentReport.getPRIORITY()));
			} else {
				sheet.addCell(new Label(5, rowCount, "N/A"));
			}
			
			
			
			if (EmpanelmentReport.getSTARTDATES() != null) {
				sheet.addCell(new jxl.write.DateTime(6, rowCount, EmpanelmentReport.getSTARTDATES(),format));
			} else {
				sheet.addCell(new Label(6, rowCount, "N/A"));
			}
			if (EmpanelmentReport.getDELIVARYDATES() != null) {
				sheet.addCell(new jxl.write.DateTime(7, rowCount, EmpanelmentReport.getDELIVARYDATES(),format));
			} else {
				sheet.addCell(new Label(7, rowCount, "N/A"));
			}
			if (EmpanelmentReport.getENDDATES() != null) {
				sheet.addCell(new jxl.write.DateTime(8, rowCount, EmpanelmentReport.getDELIVARYDATES(),format));
			} else {
				sheet.addCell(new Label(8, rowCount, "N/A"));
			}
			
			
			if (EmpanelmentReport.getESTIMATED_HRS() != null) {
				sheet.addCell(new Label(9, rowCount, EmpanelmentReport.getESTIMATED_HRS()));
			} else {
				sheet.addCell(new Label(9, rowCount, "N/A"));
			}
			if (EmpanelmentReport.getSPENT_HRS() != null) {
				sheet.addCell(new Label(10, rowCount, EmpanelmentReport.getSPENT_HRS()));
			} else {
				sheet.addCell(new Label(10, rowCount, "N/A"));
			}
			if (EmpanelmentReport.getSTATUS() != null) {
				sheet.addCell(new Label(11, rowCount, EmpanelmentReport.getSTATUS()));
			} else {
				sheet.addCell(new Label(11, rowCount, "N/A"));
			}
			if (EmpanelmentReport.getSTATUS_PERCENTAGE() != null) {
				sheet.addCell(new Label(12, rowCount, EmpanelmentReport.getSTATUS_PERCENTAGE()));
			} else {
				sheet.addCell(new Label(12, rowCount, "N/A"));
			}
			if (EmpanelmentReport.getASSIGNTO() != null) {
				sheet.addCell(new Label(13, rowCount, EmpanelmentReport.getASSIGNTO()));
			} else {
				sheet.addCell(new Label(13, rowCount, "N/A"));
			}	
			if (EmpanelmentReport.getREMARK() != null) {
				sheet.addCell(new Label(14, rowCount, EmpanelmentReport.getREMARK()));
			} else {
				sheet.addCell(new Label(14, rowCount, "N/A"));
			}
			if (EmpanelmentReport.getDEPENDENCIES() != null) {
				sheet.addCell(new Label(15, rowCount, EmpanelmentReport.getDEPENDENCIES()));
			} else {
				sheet.addCell(new Label(15, rowCount, "N/A"));
			}
			rowCount++;
		}
	}
}