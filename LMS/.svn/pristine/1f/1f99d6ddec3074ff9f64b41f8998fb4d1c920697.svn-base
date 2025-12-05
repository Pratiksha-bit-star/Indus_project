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
import com.indus.source.form.Source;
public class GraphReportExport extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			WritableWorkbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<Source> listdata = (List<Source>) model.get("dataexport");
		WritableSheet sheet = workbook.createSheet("Data Export", 0);
		WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "Record ID"));
		sheet.addCell(new Label(1, 0, "Source"));
		sheet.addCell(new Label(2, 0, "SourceThrough"));
		sheet.addCell(new Label(3, 0, "City"));
		sheet.addCell(new Label(4, 0, "Transaction Date&Time"));	
		sheet.addCell(new Label(5, 0, "Name"));
		sheet.addCell(new Label(6, 0, "Cell No"));
		sheet.addCell(new Label(7, 0, "Enquiry Type"));
		sheet.addCell(new Label(8, 0, "Email"));
		sheet.addCell(new Label(9, 0, "Query"));	
		sheet.addCell(new Label(10, 0, "Source Site"));
		sheet.addCell(new Label(11, 0, "Lead From"));
		int rowCount = 1;
		for (Source exportData : listdata) 
		{
			sheet.addCell(new jxl.write.Number(0, rowCount, exportData.getRECORDID()));
			sheet.addCell(new Label(1, rowCount, exportData.getSource() ));
			sheet.addCell(new Label(2, rowCount, exportData.getSourceThrough()));
			sheet.addCell(new Label(3, rowCount, exportData.getCITY()));
			if(exportData.getREQUESTDATETIME() != null) {
				sheet.addCell(new jxl.write.DateTime(4, rowCount, exportData.getREQUESTDATETIME(),format));
			}
			sheet.addCell(new Label(5, rowCount, exportData.getFULL_NAME()));			
			sheet.addCell(new Label(6, rowCount, exportData.getCONTACT_NO()));
			sheet.addCell(new Label(7, rowCount, exportData.getInquiryType()));
			sheet.addCell(new Label(8, rowCount, exportData.getEMAIL_ID()));
			sheet.addCell(new Label(9, rowCount, exportData.getQUERY()));					
			sheet.addCell(new Label(10, rowCount, exportData.getSOURCE_LANDINGPAGE()));			
			sheet.addCell(new Label(11, rowCount, exportData.getREFERER()));
			rowCount++;
		}
	}
}