package com.indus.source.export;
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
import com.indus.source.form.Messenger;
public class MessangerExportReport extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(	Map<String, Object> model, WritableWorkbook workbook, HttpServletRequest request, HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<Messenger> listMessgerData = (List<Messenger>) model.get("exportMessengerData");
		WritableSheet sheet = workbook.createSheet("Agency Data Export", 0);
		for (int i = 0; i <= 9; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "Record ID"));
		sheet.addCell(new Label(1, 0, "Created By"));
		sheet.addCell(new Label(2, 0, "Send To"));
		sheet.addCell(new Label(3, 0, "Created Date"));
		sheet.addCell(new Label(4, 0, "Remainder Y/N"));
		sheet.addCell(new Label(5, 0, "Remainder On"));
		sheet.addCell(new Label(6, 0, "Content"));
		sheet.addCell(new Label(7, 0, "Type"));
		sheet.addCell(new Label(8, 0, "Replied"));
		sheet.addCell(new Label(9, 0, "Enabled"));
		sheet.addCell(new Label(10, 0, "Relataional ID"));
		int rowCount = 1;
		for (Messenger messenger : listMessgerData) 
		{
			sheet.addCell(new Label(0, rowCount, new Integer(rowCount).toString()));
			sheet.addCell(new Label(1, rowCount, ""+messenger.getMsg_createdby()));
			sheet.addCell(new Label(2, rowCount, ""+messenger.getSendto_memberid()));
			Date creationDate = messenger.getMsg_createddt();
			if(creationDate != null) {
			   sheet.addCell(new jxl.write.DateTime(3, rowCount, creationDate, format));
			}
			sheet.addCell(new Label(4, rowCount, messenger.getReminder_yn()));
			Date remainderDate = messenger.getReminder_on();
			if(remainderDate != null) {
			   sheet.addCell(new jxl.write.DateTime(5, rowCount, remainderDate, format));
			} else {
				sheet.addCell(new Label(5, rowCount, ""));
			}
			sheet.addCell(new Label(6, rowCount, messenger.getMsg_content()));
			sheet.addCell(new Label(7, rowCount, messenger.getType()));
			sheet.addCell(new Label(8, rowCount, ""+messenger.getReplied()));
			sheet.addCell(new Label(9, rowCount, ""+messenger.getEnable()));
			sheet.addCell(new Label(10, rowCount, ""+messenger.getRelationalId()));
			rowCount++;
		}
	}
}
