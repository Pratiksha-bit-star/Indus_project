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
import com.indus.source.form.MswipeTransactionReport;
public class MswipeTransaction extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			WritableWorkbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<MswipeTransactionReport> listdata = (List<MswipeTransactionReport>) model
				.get("dataexport");
		WritableSheet sheet = workbook.createSheet("Data Export", 0);
		WritableCellFormat format = new jxl.write.WritableCellFormat(
				new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "RECORD_ID"));
		sheet.addCell(new Label(1, 0, "TRANSACTION DATETIME"));
		sheet.addCell(new Label(2, 0, "MID"));
		sheet.addCell(new Label(3, 0, "RUNNER_NAME"));
		sheet.addCell(new Label(4, 0, "PRODUCT_TYPE"));
		sheet.addCell(new Label(5, 0, "CUSTOMER NAME"));
		sheet.addCell(new Label(6, 0, "TRANSACTION TYPE"));
		sheet.addCell(new Label(7, 0, "APPLICATION NO"));
		sheet.addCell(new Label(8, 0, "MERCHANT NAME"));
		sheet.addCell(new Label(9, 0, "MERCHANT CITY"));
		sheet.addCell(new Label(10, 0, "MERCHANT MOBILE"));
		sheet.addCell(new Label(11, 0, "TID"));
		sheet.addCell(new Label(12, 0, "AMT"));
		sheet.addCell(new Label(13, 0, "CARD NUMBER"));
		sheet.addCell(new Label(14, 0, "MESSAGE"));
		sheet.addCell(new Label(15, 0, "AUTH NO"));
		sheet.addCell(new Label(16, 0, "SALES TYPE"));
		sheet.addCell(new Label(17, 0, "RR NO"));
		sheet.addCell(new Label(18, 0, "BATCH NO"));
		sheet.addCell(new Label(19, 0, "CC DD"));
		sheet.addCell(new Label(20, 0, "TYPE"));
		sheet.addCell(new Label(21, 0, "TOTAL TRANSACTION"));
		sheet.addCell(new Label(22, 0, "NOTES"));
		sheet.addCell(new Label(23, 0, "CREATION DATE"));
		sheet.addCell(new Label(24, 0, "RID"));
		sheet.addCell(new Label(25, 0, "LONGITUDE"));
		sheet.addCell(new Label(26, 0, "LATITUDE"));
		sheet.addCell(new Label(27, 0, "ADDRESS"));
		sheet.addCell(new Label(28, 0, "AREA"));
	    sheet.addCell(new Label(29, 0, "CITY"));
		sheet.addCell(new Label(30, 0, "STATE"));
		sheet.addCell(new Label(31, 0, "COUNTRY"));
		sheet.addCell(new Label(32, 0, "PINCODE"));
		sheet.addCell(new Label(33, 0, "EMP_ID"));
		int rowCount = 1;
		for (MswipeTransactionReport exportData : listdata) {
			sheet.addCell(new jxl.write.Number(0, rowCount, exportData
					.getRecord_id()));
			if (exportData.getTransaction_date() != null) {
				sheet.addCell(new jxl.write.DateTime(1, rowCount, exportData
						.getTransaction_date(), format));
			}
			sheet.addCell(new Label(2, rowCount, exportData.getMid()));
			if(exportData.getRunner_name() != null){
				sheet.addCell(new Label(3, rowCount, exportData.getRunner_name()));
			} else {
				sheet.addCell(new Label(3, rowCount, "N/A"));
			}
			sheet.addCell(new Label(4, rowCount, exportData.getProduct_type()));
			sheet.addCell(new Label(5, rowCount, exportData.getCustomer_name()));
			sheet.addCell(new Label(6, rowCount, exportData
					.getTransaction_type()));
			sheet.addCell(new Label(7, rowCount, exportData.getApplication_no()));
			sheet.addCell(new Label(8, rowCount, exportData.getMerchant_name()));
			sheet.addCell(new Label(9, rowCount, exportData.getMerchant_city()));
			sheet.addCell(new Label(10, rowCount, exportData
					.getMerchant_mobile()));
			sheet.addCell(new Label(11, rowCount, exportData.getTid()));
			sheet.addCell(new jxl.write.Number(12, rowCount, exportData
					.getAmt()));
			sheet.addCell(new Label(13, rowCount, exportData.getCard_number()));
			sheet.addCell(new Label(14, rowCount, exportData.getMessage()));
			sheet.addCell(new Label(15, rowCount, exportData.getAuth_no()));
			sheet.addCell(new Label(16, rowCount, exportData.getSale_type()));
			sheet.addCell(new Label(17, rowCount, exportData.getRr_no()));
			sheet.addCell(new Label(18, rowCount, exportData.getBatch_no()));
			sheet.addCell(new Label(19, rowCount, exportData.getCc_dd()));
			sheet.addCell(new Label(20, rowCount, exportData.getType()));
			sheet.addCell(new Label(21, rowCount, exportData
					.getTotal_transaction()));
			sheet.addCell(new Label(22, rowCount, exportData.getNotes()));
			sheet.addCell(new jxl.write.DateTime(23, rowCount, exportData
					.getCreation_date(), format));
			sheet.addCell(new Label(24, rowCount, exportData.getRid()));
			sheet.addCell(new Label(25, rowCount, exportData.getLongitude()));
			sheet.addCell(new Label(26, rowCount, exportData.getLatitude()));
			sheet.addCell(new Label(27, rowCount, exportData.getAddress()));
			sheet.addCell(new Label(28, rowCount, exportData.getArea()));
			sheet.addCell(new Label(29, rowCount, exportData.getCity()));
			sheet.addCell(new Label(30, rowCount, exportData.getState()));
			sheet.addCell(new Label(31, rowCount, exportData.getCountry()));
			sheet.addCell(new Label(32, rowCount, exportData.getPincode()));
			if(exportData.getEmpID() != null)
				sheet.addCell(new jxl.write.Number(33, rowCount, exportData.getEmpID())); 
			else
				sheet.addCell(new Label(33, rowCount, "null"));
			    rowCount++;
		}
	}
}