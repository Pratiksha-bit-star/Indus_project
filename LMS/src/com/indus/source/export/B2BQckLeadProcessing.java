package com.indus.source.export;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.servlet.view.document.AbstractJExcelView;

import com.indus.source.form.Source;

import jxl.write.Label;
import jxl.write.WritableCellFormat;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;

public class B2BQckLeadProcessing  extends AbstractJExcelView {
	protected void buildExcelDocument(Map<String, Object> model, WritableWorkbook workbook, HttpServletRequest request, HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<Source> listQuick = (List<Source>) model.get("b2bdataExportQuickLead");
		WritableSheet sheet = workbook.createSheet("Quick Lead Data Export", 0);
		for (int i = 0; i <= 11; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "RECORD ID"));
		sheet.addCell(new Label(1, 0, "SOURCE"));
		sheet.addCell(new Label(2, 0, "SOURCE THROUGH"));
		sheet.addCell(new Label(3, 0, "CITY"));
		sheet.addCell(new Label(4, 0, "TXN DATE & TIME"));
		sheet.addCell(new Label(5, 0, "NAME"));
		sheet.addCell(new Label(6, 0, "CELL NO."));
		sheet.addCell(new Label(7, 0, "EMAIL-ID"));
		sheet.addCell(new Label(8, 0, "QUERY"));
		sheet.addCell(new Label(9, 0, "ENQUIRY TYPE"));
		sheet.addCell(new Label(10, 0, "SOURCE SITE"));
		sheet.addCell(new Label(11, 0, "LEAD FROM"));
		int rowCount = 1;
		for (Source qckLdReport : listQuick) {
			sheet.addCell(new jxl.write.Number(0, rowCount, qckLdReport.getRECORDID()));
			sheet.addCell(new Label(1, rowCount, qckLdReport.getSource()));
			sheet.addCell(new Label(2, rowCount, qckLdReport.getSourceThrough()));
			sheet.addCell(new Label(3, rowCount, qckLdReport.getCITY()));
			if(qckLdReport.getREQUESTDATETIME() != null) {
				sheet.addCell(new jxl.write.DateTime(4, rowCount, qckLdReport.getREQUESTDATETIME(), format));
			}
			sheet.addCell(new Label(5, rowCount, qckLdReport.getFULL_NAME()));
			sheet.addCell(new Label(6, rowCount, qckLdReport.getCONTACT_NO()));
			sheet.addCell(new Label(7, rowCount, qckLdReport.getEMAIL_ID()));
			sheet.addCell(new Label(8, rowCount, qckLdReport.getQUERY()));
			sheet.addCell(new Label(9, rowCount, qckLdReport.getInquiryType()));
			sheet.addCell(new Label(10, rowCount, qckLdReport.getSOURCE_LANDINGPAGE()));
			sheet.addCell(new Label(11, rowCount, qckLdReport.getREFERER()));
			rowCount++;
		}
	}
}
