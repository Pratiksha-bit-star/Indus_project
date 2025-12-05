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
import com.indus.source.form.HIMS_IHP;
public class HimsIHPReport extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(Map<String, Object> model, WritableWorkbook workbook, HttpServletRequest request, HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<HIMS_IHP> himsihpdata = (List<HIMS_IHP>) model.get("dataExportHims");
		WritableSheet sheet = workbook.createSheet("Hims DLPL Report", 0);
		for (int i = 0; i <= 9; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "Registration Date"));  
		sheet.addCell(new Label(1, 0, "Name"));
		sheet.addCell(new Label(2, 0, "Adhar ID"));
		sheet.addCell(new Label(3, 0, "Patient ID"));
		sheet.addCell(new Label(4, 0, "Village Name"));
		sheet.addCell(new Label(5, 0, "Tahsil"));
		sheet.addCell(new Label(6, 0, "Age"));
		sheet.addCell(new Label(7, 0, "Sex"));
		sheet.addCell(new Label(8, 0, "Behavioral Risk factor-1(Tobacco)"));
		sheet.addCell(new Label(9, 0, "Behavioral Risk factor-2(Alcohol)"));
		sheet.addCell(new Label(10, 0, "Behavioral Risk factor-3(oil & Salt intake)"));
		sheet.addCell(new Label(11, 0, "Behavioral Risk factor-4(exercise)"));
		sheet.addCell(new Label(12, 0, "Height in cm"));
		sheet.addCell(new Label(13, 0, "Weight"));
		sheet.addCell(new Label(14, 0, "BMI"));
		sheet.addCell(new Label(15, 0, "Systolic BP"));
		sheet.addCell(new Label(16, 0, "Diasystolic BP"));
		sheet.addCell(new Label(17, 0, "City"));
		sheet.addCell(new Label(18, 0, "Age Range"));
		sheet.addCell(new Label(19, 0, "R BMI"));
		sheet.addCell(new Label(20, 0, "R Systolic BP"));
		sheet.addCell(new Label(21, 0, "R Diasystolic BP"));
		int rowCount = 1;
		for (HIMS_IHP himsihpobj : himsihpdata) 
		{
		   Date checkupdate = himsihpobj.getP_RECORD_DATE();
         if(checkupdate != null) 
         {
            sheet.addCell(new jxl.write.DateTime(0, rowCount, checkupdate, format));
         }
			sheet.addCell(new Label(1, rowCount, himsihpobj.getP_NAME()));
			if(himsihpobj.getP_ADHAR_ID()!=null)
		     {
					sheet.addCell(new Label(2, rowCount, new Integer(himsihpobj.getP_ADHAR_ID()).toString()));
			}
		    else
			{
					sheet.addCell(new Label(2, rowCount,"-"));
		    }
			sheet.addCell(new Label(3, rowCount, himsihpobj.getP_ID()));
			sheet.addCell(new Label(4, rowCount, himsihpobj.getP_VILLAGE_NAME()));
			sheet.addCell(new Label(5, rowCount, himsihpobj.getP_TAHSIL()));
		    if(himsihpobj.getP_AGE()!=null)
			{
				sheet.addCell(new Label(6, rowCount, new Integer(himsihpobj.getP_AGE()).toString()));
			}
			else
			{
				sheet.addCell(new Label(6, rowCount,"-"));
			}
			sheet.addCell(new Label(7, rowCount, himsihpobj.getP_SEX()));
			sheet.addCell(new Label(8, rowCount, himsihpobj.getP_BEHAVE_RISK_FACTOR_ONE()));
			sheet.addCell(new Label(9, rowCount, himsihpobj.getP_BEHAVE_RISK_FACTOR_TWO()));
			sheet.addCell(new Label(10, rowCount, himsihpobj.getP_BEHAVE_RISK_FACTOR_OIL_SALT()));
			sheet.addCell(new Label(11, rowCount, himsihpobj.getP_BEHAVE_RISK_FACTOR_FOUR()));
			sheet.addCell(new Label(12, rowCount, new Float(himsihpobj.getP_HEIGHT()).toString()));
		    if(himsihpobj.getP_WEIGHT()!=null)
			{
				 sheet.addCell(new Label(13, rowCount, new Integer(himsihpobj.getP_WEIGHT()).toString()));
			}
			else
			{
					sheet.addCell(new Label(13, rowCount,"-"));
			}
			
			if(himsihpobj.getP_BMI()!=null)
			 {
				sheet.addCell(new Label(14, rowCount, new Float(himsihpobj.getP_BMI()).toString()));
			}
			else
			{
				sheet.addCell(new Label(14, rowCount,"-"));
			}
		
			if(himsihpobj.getP_SYSTOLIC_BP()!=null)
			 {
				sheet.addCell(new Label(15, rowCount, new Integer(himsihpobj.getP_SYSTOLIC_BP()).toString()));
			}
			else
			{
				sheet.addCell(new Label(15, rowCount,"-"));
			}
			
			if(himsihpobj.getP_DIASYSTOLIC_BP()!=null)
			 {
				sheet.addCell(new Label(16, rowCount, new Integer(himsihpobj.getP_DIASYSTOLIC_BP()).toString()));
			}
			else
			{
				sheet.addCell(new Label(16, rowCount,"-"));
			}
			if(himsihpobj.getP_CITY()!=null)
			{
				sheet.addCell(new Label(17, rowCount, himsihpobj.getP_CITY()));
			}
			else
			{
				sheet.addCell(new Label(17, rowCount,"-"));
			}
			if(himsihpobj.getR_AGE_RANGE()!=null)
			{
				sheet.addCell(new Label(18, rowCount, himsihpobj.getR_AGE_RANGE()));
			}
			else
			{
				sheet.addCell(new Label(18, rowCount,"-"));
			}
			if(himsihpobj.getR_BMI()!=null)
			{
				sheet.addCell(new Label(19, rowCount, himsihpobj.getR_BMI()));
			}
			else
			{
				sheet.addCell(new Label(19, rowCount,"-"));
			}
			if(himsihpobj.getR_SYSTOLIC_BP()!=null)
			{
				sheet.addCell(new Label(20, rowCount, himsihpobj.getR_SYSTOLIC_BP()));
			}
			else
			{
				sheet.addCell(new Label(20, rowCount,"-"));
			}
			if(himsihpobj.getR_DIASYSTOLIC_BP()!=null)
			{
				sheet.addCell(new Label(21, rowCount, himsihpobj.getR_DIASYSTOLIC_BP()));
			}
			else
			{
				sheet.addCell(new Label(21, rowCount,"-"));
			}
			rowCount++;
		}
	}
}