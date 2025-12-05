package com.indus.source.export;
import java.math.BigDecimal;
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
import com.indus.source.model.LMSReport;
public class DashboardDataExport extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(Map<String, Object> model, WritableWorkbook workbook, HttpServletRequest request, HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<LMSReport> DashdataList = (List<LMSReport>) model.get("DashboardDataExport");
		WritableSheet sheet = workbook.createSheet("Dashboard Report", 0);
		for (int i = 0; i <= 9; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "Source Through"));
		sheet.addCell(new Label(1, 0, "Group 1"));
		sheet.addCell(new Label(2, 0, "Group 2"));
		sheet.addCell(new Label(3, 0, "Blank"));
		sheet.addCell(new Label(4, 0, "Invalid"));
		sheet.addCell(new Label(5, 0, "Valid"));
		sheet.addCell(new Label(6, 0, "Total"));
		sheet.addCell(new Label(7, 0, "Blank(%)"));
		sheet.addCell(new Label(8, 0, "Invalid(%)"));
		sheet.addCell(new Label(9, 0, "Valid(%)"));
		sheet.addCell(new Label(10, 0, "Sale Count"));
		sheet.addCell(new Label(11, 0, "Sale Count(%)"));
		sheet.addCell(new Label(12, 0, "Clicks"));
		sheet.addCell(new Label(13, 0, "Cost"));
	
		int rowCount = 1;
		for (LMSReport dashObj : DashdataList) 
		{
			if (dashObj.getSourth() != null){
	            sheet.addCell(new Label(0, rowCount, dashObj.getSourth()));
	         } else {
	        	sheet.addCell(new Label(0, rowCount, "N/A")); 
	         }
			if (dashObj.getGroupBy() != null){
	            sheet.addCell(new Label(1, rowCount, dashObj.getGroupBy()));
	         } else {
	        	sheet.addCell(new Label(1, rowCount, "N/A")); 
	         }
			if (dashObj.getUtm_group() != null){
	            sheet.addCell(new Label(2, rowCount, dashObj.getUtm_group()));
	         } else {
	        	sheet.addCell(new Label(2, rowCount, "N/A")); 
	         }
			if (dashObj.getBlank() != null){
	            sheet.addCell(new Label(3, rowCount,String.valueOf(dashObj.getBlank())));
	         } else {
	        	sheet.addCell(new Label(3, rowCount, "N/A")); 
	         }
			if (dashObj.getInvalid() != null){
	            sheet.addCell(new Label(4, rowCount,String.valueOf(dashObj.getInvalid())));
	         } else {
	        	sheet.addCell(new Label(4, rowCount, "N/A")); 
	         }
			if (dashObj.getValid() != null){
	            sheet.addCell(new Label(5, rowCount,String.valueOf(dashObj.getValid())));
	         } else {
	        	sheet.addCell(new Label(5, rowCount, "N/A")); 
	         }
			if (dashObj.getTotal() != null){
	            sheet.addCell(new Label(6, rowCount,String.valueOf(dashObj.getTotal())));
	         } else {
	        	sheet.addCell(new Label(6, rowCount, "N/A")); 
	         }
			if (dashObj.getBlank_Percent() != null){
	            sheet.addCell(new Label(7, rowCount,String.valueOf(dashObj.getBlank_Percent())));
	         } else {
	        	sheet.addCell(new Label(7, rowCount, "N/A")); 
	         }
			if (dashObj.getInvalid_Percent() != null){
	            sheet.addCell(new Label(8, rowCount,String.valueOf(dashObj.getInvalid_Percent())));
	         } else {
	        	sheet.addCell(new Label(8, rowCount, "N/A")); 
	         }
			if (dashObj.getValid_Percent() != null){
	            sheet.addCell(new Label(9, rowCount,String.valueOf(dashObj.getValid_Percent())));
	         } else {
	        	sheet.addCell(new Label(9, rowCount, "N/A")); 
	         }
			if (dashObj.getConversion() != null){
	            sheet.addCell(new Label(10, rowCount,String.valueOf(dashObj.getConversion())));
	         } else {
	        	sheet.addCell(new Label(10, rowCount, "N/A")); 
	         }
			if (dashObj.getSaleDone_Percent() != null){
	            sheet.addCell(new Label(11, rowCount,String.valueOf(dashObj.getSaleDone_Percent())));
	         } else {
	        	sheet.addCell(new Label(11, rowCount, "N/A")); 
	         }
			if (dashObj.getClicks() != null){
	            sheet.addCell(new Label(12, rowCount,String.valueOf(dashObj.getClicks())));
	         } else {
	        	sheet.addCell(new Label(12, rowCount, "N/A")); 
	         }
			if (dashObj.getCost() != null){
	            sheet.addCell(new Label(13, rowCount,String.valueOf(dashObj.getCost())));
	         } else {
	        	sheet.addCell(new Label(13, rowCount, "N/A")); 
	         }
			rowCount++;
		}
	}
}