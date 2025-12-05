package com.indus.source.export;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.servlet.view.document.AbstractJExcelView;

import com.indus.source.form.MedGeneExportPojo;

import jxl.write.Label;
import jxl.write.WritableCellFormat;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;

public class MedGeneExportData extends AbstractJExcelView{

	
	@Override
	protected void buildExcelDocument(	Map<String, Object> model, WritableWorkbook workbook, HttpServletRequest request, HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<MedGeneExportPojo> listMessgerData = (List<MedGeneExportPojo>) model.get("userTrackExportList");
		WritableSheet sheet = workbook.createSheet("Agency Data Export", 0);
		for (int i = 0; i <= 9; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "BARCODE_ID"));
		sheet.addCell(new Label(1, 0, "BENEFICIARY_ID"));
		sheet.addCell(new Label(2, 0, "BENEFICIARY_NAME"));
		sheet.addCell(new Label(3, 0, "SEX"));
		sheet.addCell(new Label(4, 0, "AGE"));
		sheet.addCell(new Label(5, 0, "CATEGORY"));
		sheet.addCell(new Label(6, 0, "GENE"));
		sheet.addCell(new Label(7, 0, "DRUG_NAME"));
		sheet.addCell(new Label(8, 0, "DRUG_RESPONSE"));
		sheet.addCell(new Label(9, 0, "SYMBOL"));
		sheet.addCell(new Label(10, 0, "PHENOTYPE"));
		sheet.addCell(new Label(11, 0, "RECOMENDATION"));
		sheet.addCell(new Label(12, 0, "MEMBER_ID"));
		
		int rowCount = 1;
		for (MedGeneExportPojo userInfo : listMessgerData) 
		{
			sheet.addCell(new Label(0, rowCount, ""+userInfo.getBARCODE_ID()));
			sheet.addCell(new Label(1, rowCount, ""+userInfo.getBENEFICIARY_ID()));
			sheet.addCell(new Label(2, rowCount, ""+userInfo.getBENEFICIARY_NAME()));
			sheet.addCell(new Label(3, rowCount, ""+userInfo.getSEX()));
			sheet.addCell(new Label(4, rowCount, ""+userInfo.getAGE()));
			sheet.addCell(new Label(5, rowCount, ""+userInfo.getCATOGERY()));
			sheet.addCell(new Label(6, rowCount, ""+userInfo.getGENE()));
			sheet.addCell(new Label(7, rowCount, ""+userInfo.getDRUG_NAME()));
			sheet.addCell(new Label(8, rowCount, ""+userInfo.getDRUG_RESPONSE()));
			sheet.addCell(new Label(9, rowCount, ""+userInfo.getSYMBOL()));
			sheet.addCell(new Label(10, rowCount, ""+userInfo.getPHENOTYPE()));
			sheet.addCell(new Label(11, rowCount, ""+userInfo.getRECOMENDATION()));
			sheet.addCell(new Label(12, rowCount, ""+userInfo.getMEMBER_ID()));
			/*Timestamp loggedIntime = userInfo.getLOGGEDIN_TIME();
			if(loggedIntime != null) {
			   sheet.addCell(new jxl.write.DateTime(6, rowCount, loggedIntime, format));
			} else {
				sheet.addCell(new Label(6, rowCount, ""));
			}*/
			rowCount++;
		}
	}
	
	
}
