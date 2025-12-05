package com.indus.source.export;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import jxl.write.Label;
import jxl.write.WritableCellFormat;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import org.springframework.web.servlet.view.document.AbstractJExcelView;
public class AutoMailerReport extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(Map<String, Object> model, WritableWorkbook workbook, HttpServletRequest request, HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<String> autoMailerdata = (List<String>) model.get("dataExportAutoMailer");
		WritableSheet sheet = workbook.createSheet("Auto Mailer Report", 0);
		for (int i = 0; i <= 9; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "EMAIL  ID"));  
		sheet.addCell(new Label(1, 0, "MAIL SUBJECT"));
		sheet.addCell(new Label(2, 0, "STATUS"));
		int rowCount = 1;
		String subject = null;
		String MailId = null;
		if(autoMailerdata.size()<=0)
		{
			sheet.addCell(new Label(0, rowCount, "" ));
			sheet.addCell(new Label(1, rowCount, "" ));
			sheet.addCell(new Label(2, rowCount, ""));
		}
		else
		{
		for (int i = 0; i < autoMailerdata.size(); i++) {
			MailId = autoMailerdata.get(0);
			subject = autoMailerdata.get(1);
		}
		@SuppressWarnings({ "rawtypes", "unchecked" })
		ArrayList aList= new ArrayList(Arrays.asList(MailId.split(",")));
		if(MailId != null && !MailId.isEmpty() && subject != null){
		   for (int i=0;i<aList.size();i++) 
		   {   
			  sheet.addCell(new Label(0, rowCount, aList.get(i).toString().trim()));
			  sheet.addCell(new Label(1, rowCount, subject));
			  sheet.addCell(new Label(2, rowCount, "1"));
			  rowCount++;
		   }
		} 
		else
		{
			sheet.addCell(new Label(0, rowCount, "N/A" ));
			sheet.addCell(new Label(1, rowCount, "N/A" ));
			sheet.addCell(new Label(2, rowCount, "N/A"));
		}
		}
	}
}