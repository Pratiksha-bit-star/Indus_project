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
import com.indus.source.form.GeneReportDataPojo;
import com.indus.source.form.GeneSummaryReportPojo;


public class ExcelSummaryReport extends AbstractJExcelView {

	@Override
	protected void buildExcelDocument(Map<String, Object> model, WritableWorkbook workbook, HttpServletRequest request, HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<GeneSummaryReportPojo> ListOfGeneReportDataPojo = (List<GeneSummaryReportPojo>) model.get("dataSummaryForm");
		WritableSheet sheet = workbook.createSheet("Indus Genetics Report", 0);
		for (int i = 0; i <= 9; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "BARCODE"));  
		sheet.addCell(new Label(1, 0, "BENEFICARY_ID"));
		sheet.addCell(new Label(2, 0, "NAME"));
		sheet.addCell(new Label(3, 0, "AGE"));
		sheet.addCell(new Label(4, 0, "GENDER"));
		sheet.addCell(new Label(5, 0, "NUTRITION AND FITNESS"));
		sheet.addCell(new Label(6, 0, "COUNSELING SUMMARY FOR FITNESS"));
		sheet.addCell(new Label(7, 0, "ADDITIONAL REMARKS"));
		sheet.addCell(new Label(8, 0, "SIGNIFICANT CLINICAL HISTORY"));
		int rowCount = 1;

		for (GeneSummaryReportPojo genesumaaryobj : ListOfGeneReportDataPojo) 
		{
		
			 if(genesumaaryobj.getBarcode()!=null)
				{
					sheet.addCell(new Label(0, rowCount, new Integer(genesumaaryobj.getBarcode()).toString()));
				}
				else
				{
					sheet.addCell(new Label(0, rowCount,"-"));
				}
			 if(genesumaaryobj.getBeneficary_id()!=null)
				{
					sheet.addCell(new Label(1, rowCount, genesumaaryobj.getBeneficary_id()));
				}
				else
				{
					sheet.addCell(new Label(1, rowCount,"-"));
				}
			 if(genesumaaryobj.getName()!=null)
				{
					sheet.addCell(new Label(2, rowCount, genesumaaryobj.getName()));
				}
				else
				{
					sheet.addCell(new Label(2, rowCount,"-"));
				}
			 if(Integer.toString(genesumaaryobj.getAge())!=null)
				{
					sheet.addCell(new Label(3, rowCount,Integer.toString(genesumaaryobj.getAge())));
				}
				else
				{
					sheet.addCell(new Label(3, rowCount,"-"));
				}
			 if(genesumaaryobj.getGender()!=null)
				{
					sheet.addCell(new Label(4, rowCount, genesumaaryobj.getGender()));
				}
				else
				{
					sheet.addCell(new Label(4, rowCount,"-"));
				} if(genesumaaryobj.getNutrition_and_fitness()!=null)
				{
					sheet.addCell(new Label(5, rowCount, genesumaaryobj.getNutrition_and_fitness()));
				}
				else
				{
					sheet.addCell(new Label(5, rowCount,"-"));
				}
				 if(genesumaaryobj.getAddtional_remarks()!=null)
					{
						sheet.addCell(new Label(7, rowCount, genesumaaryobj.getAddtional_remarks()));
					}
					else
					{
						sheet.addCell(new Label(7, rowCount,"-"));
					}
				 if(genesumaaryobj.getSignificant_clinical_history()!=null)
					{
						sheet.addCell(new Label(8, rowCount, genesumaaryobj.getSignificant_clinical_history()));
					}
					else
					{
						sheet.addCell(new Label(8, rowCount,"-"));
					} 
				 
			rowCount++;
		}
		
	}

}