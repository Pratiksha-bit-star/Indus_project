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
import com.indus.source.form.HIMS_ALLHIR;
public class HimsAllReport extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(Map<String, Object> model, WritableWorkbook workbook, HttpServletRequest request, HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<HIMS_ALLHIR> himsalldata = (List<HIMS_ALLHIR>) model.get("dataExportHims");
		WritableSheet sheet = workbook.createSheet("Hims ALL Report", 0);
		for (int i = 0; i <= 9; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "Patient CheckUpDate IHP"));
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
		sheet.addCell(new Label(18, 0, "Random Blood Sugar"));		
		sheet.addCell(new Label(19, 0, "Cholesterol Result"));
		sheet.addCell(new Label(20, 0, "R BMI"));
		sheet.addCell(new Label(21, 0, "Age Range"));
		sheet.addCell(new Label(22, 0, "R Systolic BP"));
		sheet.addCell(new Label(23, 0, "R Diasystolic BP"));
		sheet.addCell(new Label(24, 0, "R Random Blood Sugar"));	
		sheet.addCell(new Label(25, 0, "R Serum Cholestrol"));	
		int rowCount = 1;
		for (HIMS_ALLHIR himsallobj : himsalldata) 
		{
		  Date ihpcheckupdate = himsallobj.getP_RECORD_DATE_IHP();
          if(ihpcheckupdate != null) 
          {
             sheet.addCell(new jxl.write.DateTime(0, rowCount, ihpcheckupdate, format));
          }
		  sheet.addCell(new Label(1, rowCount, himsallobj.getP_NAME()));
		  if(himsallobj.getP_ADHAR_ID()!=null)
			{
				sheet.addCell(new Label(2, rowCount, new Integer(himsallobj.getP_ADHAR_ID()).toString()));
			}
			else
			{
				sheet.addCell(new Label(2, rowCount,"-"));
			}
			sheet.addCell(new Label(3, rowCount, himsallobj.getP_ID()));
			sheet.addCell(new Label(4, rowCount, himsallobj.getP_VILLAGE_NAME()));
			sheet.addCell(new Label(5, rowCount, himsallobj.getP_TAHSIL()));
			if(himsallobj.getP_AGE()!=null)
			{
				sheet.addCell(new Label(6, rowCount, new Integer(himsallobj.getP_AGE()).toString()));
			}
			else
			{
				sheet.addCell(new Label(6, rowCount,"-"));
			}
			sheet.addCell(new Label(7, rowCount, himsallobj.getP_SEX()));
			sheet.addCell(new Label(8, rowCount, himsallobj.getP_BEHAVE_RISK_FACTOR_ONE()));
			sheet.addCell(new Label(9, rowCount, himsallobj.getP_BEHAVE_RISK_FACTOR_TWO()));
			sheet.addCell(new Label(10, rowCount, himsallobj.getP_BEHAVE_RISK_FACTOR_OIL_SALT()));
			sheet.addCell(new Label(11, rowCount, himsallobj.getP_BEHAVE_RISK_FACTOR_FOUR()));
			sheet.addCell(new Label(12, rowCount, new Float(himsallobj.getP_HEIGHT()).toString()));
		    if(himsallobj.getP_WEIGHT()!=null)
			{
				 sheet.addCell(new Label(13, rowCount, new Integer(himsallobj.getP_WEIGHT()).toString()));
			}
			else
			{
					sheet.addCell(new Label(13, rowCount,"-"));
			}
		    if(himsallobj.getP_BMI()!=null)
			 {
				sheet.addCell(new Label(14, rowCount, new Float(himsallobj.getP_BMI()).toString()));
			}
			else
			{
				sheet.addCell(new Label(14, rowCount,"-"));
			}
		    if(himsallobj.getP_SYSTOLIC_BP()!=null)
			 {
				sheet.addCell(new Label(15, rowCount, new Integer(himsallobj.getP_SYSTOLIC_BP()).toString()));
			}
			else
			{
				sheet.addCell(new Label(15, rowCount,"-"));
			}
			if(himsallobj.getP_DIASYSTOLIC_BP()!=null)
			 {
				sheet.addCell(new Label(16, rowCount, new Integer(himsallobj.getP_DIASYSTOLIC_BP()).toString()));
			}
			else
			{
				sheet.addCell(new Label(16, rowCount,"-"));
			}
			if(himsallobj.getP_CITY()!=null)
			 {
				sheet.addCell(new Label(17, rowCount, himsallobj.getP_CITY().toString()));
			}
			else
			{
				sheet.addCell(new Label(17, rowCount,"-"));
			}
			 if(himsallobj.getRANDOM_BLOOD_SUGAR()!=null)
			{
				sheet.addCell(new Label(18, rowCount, new Integer(himsallobj.getRANDOM_BLOOD_SUGAR()).toString()));
			}
			else
			{
				sheet.addCell(new Label(18, rowCount,"-"));
			}
			
			if(himsallobj.getCHOLESTEROL_RESULT()!=null)
			{
				sheet.addCell(new Label(19, rowCount,new Integer(himsallobj.getCHOLESTEROL_RESULT()).toString()));
			}
			else
			{
				sheet.addCell(new Label(19, rowCount,"-"));
			}   
			if(himsallobj.getR_BMI()!=null)
			{
				sheet.addCell(new Label(20, rowCount, himsallobj.getR_BMI().toString()));
			}
			else
			{
				sheet.addCell(new Label(20, rowCount,"-"));
			} 
			if(himsallobj.getR_AGE_RANGE()!=null)
			{
				sheet.addCell(new Label(21, rowCount, himsallobj.getR_AGE_RANGE().toString()));
			}
			else
			{
				sheet.addCell(new Label(21, rowCount,"-"));
			} 
			if(himsallobj.getR_SYSTOLIC_BP()!=null)
			{
				sheet.addCell(new Label(22, rowCount, himsallobj.getR_SYSTOLIC_BP().toString()));
			}
			else
			{
				sheet.addCell(new Label(22, rowCount,"-"));
			} 
			if(himsallobj.getR_DIASYSTOLIC_BP()!=null)
			{
				sheet.addCell(new Label(23, rowCount, himsallobj.getR_DIASYSTOLIC_BP().toString()));
			}
			else
			{
				sheet.addCell(new Label(23, rowCount,"-"));
			} 
			if(himsallobj.getR_RANDOM_BLOOD_SUGAR()!=null)
			{
				sheet.addCell(new Label(24, rowCount, himsallobj.getR_RANDOM_BLOOD_SUGAR().toString()));
			}
			else
			{
				sheet.addCell(new Label(24, rowCount,"-"));
			} 
			
			if(himsallobj.getR_SERUM_CHOLESTROL()!=null)
			{
				sheet.addCell(new Label(25, rowCount, himsallobj.getR_SERUM_CHOLESTROL().toString()));
			}
			else
			{
				sheet.addCell(new Label(25, rowCount,"-"));
			} 		
			rowCount++;
		}
	}
}