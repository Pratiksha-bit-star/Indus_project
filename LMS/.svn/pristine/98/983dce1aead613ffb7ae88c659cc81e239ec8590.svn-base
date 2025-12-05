package com.indus.source.export;

import java.util.ArrayList;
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
public class ActiveUserReport extends AbstractJExcelView {

	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			WritableWorkbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		List<ArrayList<String>> usersdata = (List<ArrayList<String>>) model
				.get("dataExportUser");
		List adddata = new ArrayList();
		List querydata = new ArrayList();
		
		adddata = usersdata.get(0);
		querydata	 =usersdata.get(1);
		
		WritableSheet sheet = workbook.createSheet("Active Users Report", 0);
		for (int i = 0; i <= 9; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(
				new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		if((adddata.get(2).equals("Lead Update")) && (adddata.get(0).equals("CORPORATE"))){
    		sheet.addCell(new Label(0, 0, "USER NAME"));
    		sheet.addCell(new Label(1, 0, "DEPARTMENT"));
    		sheet.addCell(new Label(2, 0, "FOLLOWUPDATE"));
    		sheet.addCell(new Label(3, 0, "FEEDBACK"));
    	}
    	if((adddata.get(2).equals("Lead Update")) && (adddata.get(0).equals("PHC"))) {
    		sheet.addCell(new Label(0, 0, "USER NAME"));
    		sheet.addCell(new Label(1, 0, "FOLLOWUP TYPE"));
    		sheet.addCell(new Label(2, 0, "FOLLOWUPDATE"));
    		sheet.addCell(new Label(3, 0, "FEEDBACK"));
    	}
    	if((adddata.get(2).equals("Lead Insert")) && (adddata.get(0).equals("CORPORATE"))) {
    		sheet.addCell(new Label(0, 0, "USER NAME"));
    		sheet.addCell(new Label(1, 0, "COMPANY NAME"));
    		sheet.addCell(new Label(2, 0, "CREATION_DATE"));
    		sheet.addCell(new Label(3, 0, "LEAD NAME"));
    	}
    	if((adddata.get(2).equals("Lead Insert")) && (adddata.get(0).equals("PHC"))) {
    		sheet.addCell(new Label(0, 0, "USER NAME"));
    		sheet.addCell(new Label(1, 0, "FOLLOWUP TYPE"));
    		sheet.addCell(new Label(2, 0, "CREATION_DATE"));
    		sheet.addCell(new Label(3, 0, "LEAD NAME"));
    	} 

		int rowCount = 1;
		String username = null;
		String department = null;
		Date followupdate = null;
		String feedback = null;
		
		
	Object [][] array=new Object[querydata.size()][];
		int j = 0;
		for (j = 0; j < querydata.size(); j++) {
			array[j] = (Object[]) querydata.get(j);
			for (int k = 0; k <= array[j].length; k++) {
				if (k == 0) {
					username = (String) array[j][k];
				}
				if (k == 1) {
					department = (String) array[j][k];
				}
				if (k == 2) {
					followupdate =  (Date)array[j][k];
					
				}
				if (k == 3) {
					feedback =  (String) array[j][k];
				}
				if (username != null) {
					sheet.addCell(new Label(0, rowCount, username));
				} else {
					sheet.addCell(new Label(0, rowCount, "N/A"));
				}
				if (department != null) {
					sheet.addCell(new Label(1, rowCount, department));
				} else {
					sheet.addCell(new Label(1, rowCount, "N/A"));
				}
				if (followupdate != null) {
					sheet.addCell(new jxl.write.DateTime(2, rowCount,followupdate,format));
				} else {
					sheet.addCell(new Label(2, rowCount, "N/A"));
				}
				if (feedback != null) {
					sheet.addCell(new Label(3, rowCount, feedback));
				} else {
					sheet.addCell(new Label(3, rowCount, "N/A"));
				}
			}
			rowCount++;
		}
	}
}