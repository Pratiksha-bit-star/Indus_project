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
import com.indus.source.form.HIMS_DLPL;
public class HimsDLPLReport extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(Map<String, Object> model, WritableWorkbook workbook, HttpServletRequest request, HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<HIMS_DLPL> himsdlpldata = (List<HIMS_DLPL>) model.get("dataExportHims");
		WritableSheet sheet = workbook.createSheet("Hims DLPL Report", 0);
		for (int i = 0; i <= 9; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		 sheet.addCell(new Label(0, 0, "Registration Date"));
		sheet.addCell(new Label(1, 0, "Lab Number"));
		sheet.addCell(new Label(2, 0, "First Name"));
		sheet.addCell(new Label(3, 0, "Middle Name"));
		sheet.addCell(new Label(4, 0, "Last Name"));
		sheet.addCell(new Label(5, 0, "Age"));
		sheet.addCell(new Label(6, 0, "Sex"));
		sheet.addCell(new Label(7, 0, "Random Blood Sugar"));
		sheet.addCell(new Label(8, 0, "RBS Range"));
		sheet.addCell(new Label(9, 0, "RBS Unit"));
		sheet.addCell(new Label(10, 0, "Cholesterol Result"));
		sheet.addCell(new Label(11, 0, "Cholesterol Range"));
		sheet.addCell(new Label(12, 0, "Cholesterol Unit"));
		sheet.addCell(new Label(13, 0, "R Random Blood Sugar"));
		sheet.addCell(new Label(14, 0, "R Serum Cholestrol"));	
		int rowCount = 1;
		for (HIMS_DLPL himsdlplobj : himsdlpldata) 
		{
		   Date checkupdate = himsdlplobj.getP_RECORD_DATE();
         if(checkupdate != null) 
         {
            sheet.addCell(new jxl.write.DateTime(0, rowCount, checkupdate, format));
         }
			sheet.addCell(new Label(1, rowCount, himsdlplobj.getLAB_NUMBER()));
			sheet.addCell(new Label(2, rowCount, himsdlplobj.getP_FIRST_NAME()));
			sheet.addCell(new Label(3, rowCount, himsdlplobj.getP_MID_NAME()));
			sheet.addCell(new Label(4, rowCount, himsdlplobj.getP_LAST_NAME()));
			sheet.addCell(new Label(5, rowCount, himsdlplobj.getAGE()));
			sheet.addCell(new Label(6, rowCount, himsdlplobj.getSEX()));
			if(himsdlplobj.getRANDOM_BLOOD_SUGAR()!=null)
			{
				sheet.addCell(new Label(7, rowCount, new Integer(himsdlplobj.getRANDOM_BLOOD_SUGAR()).toString()));
			}
			else
			{
				sheet.addCell(new Label(7, rowCount,"-"));
			}
		    sheet.addCell(new Label(8, rowCount, himsdlplobj.getRBS_RANGE()));
			sheet.addCell(new Label(9, rowCount, himsdlplobj.getRBS_UNIT()));
			if(himsdlplobj.getCHOLESTEROL_RESULT()!=null)
			{
				sheet.addCell(new Label(10, rowCount,new Integer(himsdlplobj.getCHOLESTEROL_RESULT()).toString()));
			}
			else
			{
				sheet.addCell(new Label(10, rowCount,"-"));
			}
			if(himsdlplobj.getCHOLESTEROL_RANGE()!=null)
			{
				sheet.addCell(new Label(11, rowCount, himsdlplobj.getCHOLESTEROL_RANGE()));
			}
			else
			{
				sheet.addCell(new Label(11, rowCount,"-"));
			}
			if(himsdlplobj.getCHOLESREROL_UNIT()!=null)
			{
				sheet.addCell(new Label(12, rowCount, himsdlplobj.getCHOLESREROL_UNIT()));
			}
			else
			{
				sheet.addCell(new Label(12, rowCount,"-"));
			}
			if(himsdlplobj.getR_RANDOM_BLOOD_SUGAR()!=null)
			{
				sheet.addCell(new Label(13, rowCount, himsdlplobj.getR_RANDOM_BLOOD_SUGAR()));
			}
			else
			{
				sheet.addCell(new Label(13, rowCount,"-"));
			}
			if(himsdlplobj.getR_SERUM_CHOLESTROL()!=null)
			{
				sheet.addCell(new Label(14, rowCount, himsdlplobj.getR_SERUM_CHOLESTROL()));
			}
			else
			{
				sheet.addCell(new Label(14, rowCount,"-"));
			}
			rowCount++;
		}
	}
}