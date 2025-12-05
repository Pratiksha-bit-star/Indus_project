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
import com.indus.source.process.DeliveryPartner;
public class dataExportDeliveryPartner extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(Map<String, Object> model, WritableWorkbook workbook, HttpServletRequest request, HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<DeliveryPartner> listdp = (List<DeliveryPartner>) model.get("dataExportDeliveryPartner");
		WritableSheet sheet = workbook.createSheet("Offline Data Export", 0);
		for (int i = 0; i <= 14; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "RCORD_ID"));
		sheet.addCell(new Label(1, 0, "STATE"));
		sheet.addCell(new Label(2, 0, "CITY"));
		sheet.addCell(new Label(3, 0, "CENTER NAME"));
		sheet.addCell(new Label(4, 0, "CENTER ADDRESS"));
		sheet.addCell(new Label(5, 0, "CONTACT PERSON"));
		sheet.addCell(new Label(6, 0, "EMAIL"));
		sheet.addCell(new Label(7, 0, "CONTACT_NO"));
		sheet.addCell(new Label(8, 0, "PACKAGE PRICE"));
		sheet.addCell(new Label(9, 0, "MODIFIED BY USER"));
		sheet.addCell(new Label(10, 0, "CREATION DATE"));
		sheet.addCell(new Label(11, 0, "MODIFIED DATE"));
		int rowCount = 1;
		for (DeliveryPartner dpreport : listdp) {
			sheet.addCell(new jxl.write.Number(0, rowCount, dpreport.getRecord_id()));
			sheet.addCell(new Label(1, rowCount, dpreport.getState()));
			sheet.addCell(new Label(2, rowCount, dpreport.getCity()));
			sheet.addCell(new Label(3, rowCount, dpreport.getCentername()));
			sheet.addCell(new Label(4, rowCount, dpreport.getCenteraddress()));
			sheet.addCell(new Label(5, rowCount, dpreport.getContactperson()));
			sheet.addCell(new Label(6, rowCount, dpreport.getEmail()));
			sheet.addCell(new Label(7, rowCount, dpreport.getContact()));
			sheet.addCell(new Label(8, rowCount, dpreport.getPackageper()));
			sheet.addCell(new Label(9, rowCount,dpreport.getUsername()));
			if(dpreport.getCreationDate() != null) {
				sheet.addCell(new jxl.write.DateTime(10, rowCount, dpreport.getCreationDate(), format));
			}
			if(dpreport.getModifiedDate() != null) {
				sheet.addCell(new jxl.write.DateTime(11, rowCount, dpreport.getModifiedDate(), format));
			}
			rowCount++;
		}
	}
}