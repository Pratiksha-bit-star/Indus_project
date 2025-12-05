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
import com.indus.source.form.OfflineTrans;
public class OfflineTxnRepExport extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(Map<String, Object> model, WritableWorkbook workbook, HttpServletRequest request, HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<OfflineTrans> listAtom = (List<OfflineTrans>) model.get("dataExportOffline");
		WritableSheet sheet = workbook.createSheet("Offline Data Export", 0);
		for (int i = 0; i <= 14; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "TRAN_ID"));
		sheet.addCell(new Label(1, 0, "NAME"));
		sheet.addCell(new Label(2, 0, "AMOUNT"));
		sheet.addCell(new Label(3, 0, "PAYMENT_MODE"));
		sheet.addCell(new Label(4, 0, "USER_REF"));
		sheet.addCell(new Label(5, 0, "MERCHANT_ID"));
		sheet.addCell(new Label(6, 0, "TXN_DATETIME"));
		sheet.addCell(new Label(7, 0, "CARD_NO"));
		sheet.addCell(new Label(8, 0, "REF_NO"));
		sheet.addCell(new Label(9, 0, "CHARGE_SLIP"));
		sheet.addCell(new Label(10, 0, "TERMINAL_ID"));
		sheet.addCell(new Label(11, 0, "RECEIPT_NO"));
		sheet.addCell(new Label(12, 0, "CUSTOMER_CONTACT"));
		sheet.addCell(new Label(13, 0, "AUTH_CODE"));
		sheet.addCell(new Label(14, 0, "STATUS"));
		int rowCount = 1;
		for (OfflineTrans offlineReport : listAtom) {
			sheet.addCell(new Label(0, rowCount, offlineReport.getTRAN_ID()));
			sheet.addCell(new Label(1, rowCount, offlineReport.getNAME()));
			sheet.addCell(new Label(2, rowCount, offlineReport.getAMOUNT()));
			sheet.addCell(new Label(3, rowCount, offlineReport.getPAYMENT_MODE()));
			sheet.addCell(new Label(4, rowCount, offlineReport.getUSER_REF()));
			sheet.addCell(new Label(5, rowCount, offlineReport.getMERCHANT_ID()));
			if(offlineReport.getTXN_DATETIME() != null) {
				sheet.addCell(new jxl.write.DateTime(6, rowCount, offlineReport.getTXN_DATETIME(), format));
			}
			sheet.addCell(new Label(7, rowCount, offlineReport.getCARD_NO()));
			sheet.addCell(new Label(8, rowCount, offlineReport.getREF_NO()));
			sheet.addCell(new Label(9, rowCount, offlineReport.getCHARGE_SLIP()));
			sheet.addCell(new Label(10, rowCount, offlineReport.getTERMINAL_ID()));
			sheet.addCell(new Label(11, rowCount, offlineReport.getRECEIPT_NO()));
			sheet.addCell(new Label(12, rowCount, offlineReport.getCUSTOMER_CONTACT()));
			sheet.addCell(new Label(13, rowCount, offlineReport.getAUTH_CODE()));
			sheet.addCell(new Label(14, rowCount, offlineReport.getSTATUS()));
			rowCount++;
		}
	}
}
