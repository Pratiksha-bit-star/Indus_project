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
public class ExcelGeneticsReport extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(Map<String, Object> model, WritableWorkbook workbook, HttpServletRequest request, HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<GeneReportDataPojo> geneDatalist = (List<GeneReportDataPojo>) model.get("dataGenetics");
		WritableSheet sheet = workbook.createSheet("Indus Genetics Report", 0);
		for (int i = 0; i <= 9; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "BARCODE"));  
		sheet.addCell(new Label(1, 0, "NAME"));
		sheet.addCell(new Label(2, 0, "AGE"));
		sheet.addCell(new Label(3, 0, "GENDER"));
		sheet.addCell(new Label(4, 0, "PHENOTYPE"));
		sheet.addCell(new Label(5, 0, "RISK CATEGORY"));
		sheet.addCell(new Label(6, 0, "YOUR RISK"));
		sheet.addCell(new Label(7, 0, "AVG POPULATION_RISK"));
		sheet.addCell(new Label(8, 0, "GENE TESTED"));
		sheet.addCell(new Label(9, 0, "DESCRIPTION"));
		sheet.addCell(new Label(10, 0, "GENE ENVIROMENT"));
		sheet.addCell(new Label(11, 0, "SUMMARY"));
		sheet.addCell(new Label(12, 0, "TYPE"));
		sheet.addCell(new Label(13, 0, "RECOMMENDATION"));
		sheet.addCell(new Label(14, 0, "POSSIBLE_OUTCOME"));
		int rowCount = 1;
		for (GeneReportDataPojo geneobj : geneDatalist) 
		{
			 if(geneobj.getBARCODE()!=null)
				{
					sheet.addCell(new Label(0, rowCount, new Integer(geneobj.getBARCODE()).toString()));
				}
				else
				{
					sheet.addCell(new Label(0, rowCount,"-"));
				}
			 if(geneobj.getNAME()!=null)
				{
					sheet.addCell(new Label(1, rowCount, geneobj.getNAME()));
				}
				else
				{
					sheet.addCell(new Label(1, rowCount,"-"));
				}
			 if(geneobj.getAGE()!=null)
				{
					sheet.addCell(new Label(2, rowCount, geneobj.getAGE()));
				}
				else
				{
					sheet.addCell(new Label(2, rowCount,"-"));
				}
			 if(geneobj.getGENDER()!=null)
				{
					sheet.addCell(new Label(3, rowCount, geneobj.getGENDER()));
				}
				else
				{
					sheet.addCell(new Label(3, rowCount,"-"));
				}
			 if(geneobj.getPHENOTYPE()!=null)
				{
					sheet.addCell(new Label(4, rowCount, geneobj.getPHENOTYPE()));
				}
				else
				{
					sheet.addCell(new Label(4, rowCount,"-"));
				} if(geneobj.getRISK_CATEGORY()!=null)
				{
					sheet.addCell(new Label(5, rowCount, geneobj.getRISK_CATEGORY()));
				}
				else
				{
					sheet.addCell(new Label(5, rowCount,"-"));
				}
				 if(geneobj.getYOUR_RISK()!=null)
					{
						sheet.addCell(new Label(6, rowCount, geneobj.getYOUR_RISK()));
					}
					else
					{
						sheet.addCell(new Label(6, rowCount,"-"));
					}
				 if(geneobj.getAVG_POPULATION_RISK()!=null)
					{
						sheet.addCell(new Label(7, rowCount, geneobj.getAVG_POPULATION_RISK()));
					}
					else
					{
						sheet.addCell(new Label(7, rowCount,"-"));
					}
				 if(geneobj.getGENE_TESTED()!=null)
					{
						sheet.addCell(new Label(8, rowCount, geneobj.getGENE_TESTED()));
					}
					else
					{
						sheet.addCell(new Label(8, rowCount,"-"));
					} 
				 if(geneobj.getDESCRIPTION()!=null)
					{
						sheet.addCell(new Label(9, rowCount, geneobj.getDESCRIPTION()));
					}
					else
					{
						sheet.addCell(new Label(9, rowCount,"-"));
					}
					 if(geneobj.getGENE_VS_ENVIROMENT()!=null)
						{
							sheet.addCell(new Label(10, rowCount, geneobj.getGENE_VS_ENVIROMENT()));
						}
						else
						{
							sheet.addCell(new Label(10, rowCount,"-"));
						} 
					 if(geneobj.getSUMMARY()!=null)
						{
							sheet.addCell(new Label(11, rowCount, geneobj.getSUMMARY()));
						}
						else
						{
							sheet.addCell(new Label(11, rowCount,"-"));
						}
						if(geneobj.getTYPE()!=null)
						{
							sheet.addCell(new Label(12, rowCount, geneobj.getTYPE()));
						}
						else
						{
							sheet.addCell(new Label(12, rowCount,"-"));
						} 
						if(geneobj.getRECOMMENDATION_HIGH_RISK()!=null)
						{
							sheet.addCell(new Label(13, rowCount, geneobj.getRECOMMENDATION_HIGH_RISK()));
						}
						else
						{
							sheet.addCell(new Label(13, rowCount,"-"));
						}
						if(geneobj.getPOSSIBLE_OUTCOME()!=null)
						{
							sheet.addCell(new Label(14, rowCount, geneobj.getPOSSIBLE_OUTCOME()));
						}
						else
						{
							sheet.addCell(new Label(14, rowCount,"-"));
						}
			rowCount++;
		}
	}
}