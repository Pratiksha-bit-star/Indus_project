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
import com.indus.source.form.Test_hdfc;
public class ExcelBuilderTransaction extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			WritableWorkbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<Test_hdfc> listdata = (List<Test_hdfc>) model.get("dataexport");
		WritableSheet sheet = workbook.createSheet("Data Export", 0);
		WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "RECORD_ID"));
		sheet.addCell(new Label(1, 0, "TRANSACTION DATETIME"));	
		sheet.addCell(new Label(2, 0, "RESULT"));
		sheet.addCell(new Label(3, 0, "FULL NAME"));
		sheet.addCell(new Label(4, 0, "CONTACT NO"));
		sheet.addCell(new Label(5, 0, "EMAIL ID"));
		sheet.addCell(new Label(6, 0, "AGE"));
		sheet.addCell(new Label(7, 0, "HEALTH PACKAGE"));
		sheet.addCell(new Label(8, 0, "TOTAL SALE PRICE"));
		sheet.addCell(new Label(9, 0, "REFERER"));
		sheet.addCell(new Label(10, 0, "PAYMENT OPTION"));
		sheet.addCell(new Label(11, 0, "PAY MODE"));
		sheet.addCell(new Label(12, 0, "SOURCE SITE"));
		sheet.addCell(new Label(13, 0, "LEAD FROM"));
		sheet.addCell(new Label(14, 0, "TRANCID"));
		sheet.addCell(new Label(15, 0, "SALES TYPE"));
		sheet.addCell(new Label(16, 0, "CITY"));	
		sheet.addCell(new Label(17, 0, "REMARKS"));
		sheet.addCell(new Label(18, 0, "PRODUCT TYPE"));
		sheet.addCell(new Label(19, 0, "PROMOCODE"));
		sheet.addCell(new Label(20, 0, "LEAD RECORD ID"));
		sheet.addCell(new Label(21, 0, "SOURCE THROUGH"));
		sheet.addCell(new Label(22, 0, "LEAD ARRIVAL DATE"));
		sheet.addCell(new Label(23, 0, "CONVINCED BY"));
		sheet.addCell(new Label(24, 0, "ORDER ID"));
		sheet.addCell(new Label(25, 0, "SOURCETH"));
		sheet.addCell(new Label(26, 0, "UTM_SOURCE"));
		sheet.addCell(new Label(27, 0, "UTM_MEDIUM"));
		sheet.addCell(new Label(28, 0, "UTM_CAMPAIGN"));
		int rowCount = 1;
		for (Test_hdfc exportData : listdata) {
			sheet.addCell(new jxl.write.Number(0, rowCount, exportData.getRecord_id()));
			if(exportData.getTransactionDateTime() != null) {
				sheet.addCell(new jxl.write.DateTime(1, rowCount, exportData.getTransactionDateTime(),format));
			}
			sheet.addCell(new Label(2, rowCount, exportData.getResult()));
			sheet.addCell(new Label(3, rowCount, exportData.getUdf1()));
			sheet.addCell(new Label(4, rowCount, exportData.getUdf2()));
			sheet.addCell(new Label(5, rowCount, exportData.getUdf3()));
			if(exportData.getUdf4()!= null)
			{
				sheet.addCell(new Label(6, rowCount, exportData.getUdf4()));
			}
			else
			{
				sheet.addCell(new Label(6, rowCount, "NA"));
			}
			sheet.addCell(new Label(7, rowCount, exportData.getUdf5()));
			sheet.addCell(new jxl.write.Number(8, rowCount, exportData.getAmt()));
			if(exportData.getReferer()!= null)
			{
				sheet.addCell(new Label(9, rowCount, exportData.getReferer()));
			}
			else
			{
				sheet.addCell(new Label(9, rowCount, "NA"));
			}
			
			if(exportData.getPayment_option()!= null)
			{
				sheet.addCell(new Label(10, rowCount, exportData.getPayment_option()));
			}
			else
			{
				sheet.addCell(new Label(10, rowCount, "NA"));
			}
			sheet.addCell(new Label(11, rowCount, exportData.getPaymode()));
			sheet.addCell(new Label(12, rowCount, exportData.getSource_site()));
			sheet.addCell(new Label(13, rowCount,  exportData.getLead_from()));
			if(exportData.getTranid()!= null)
			{
				sheet.addCell(new Label(14, rowCount,  exportData.getTranid()));
			}
			else
			{
				sheet.addCell(new Label(14, rowCount, "NA"));
			}
			sheet.addCell(new Label(15, rowCount, exportData.getSalestype()));
			sheet.addCell(new Label(16, rowCount, exportData.getCity()));
			if(exportData.getAvr()!= null)
			{
				sheet.addCell(new Label(17, rowCount, exportData.getAvr()));
			}
			else
			{
				sheet.addCell(new Label(17, rowCount, "NA"));
			}
			if(exportData.getProduct_type()!= null)
			{
			 sheet.addCell(new Label(18, rowCount, exportData.getProduct_type()));
			}
			else
			{
				sheet.addCell(new Label(18, rowCount, "NA"));
			}
			if(exportData.getPromocode()!= null)
			{
			 sheet.addCell(new Label(19, rowCount, exportData.getPromocode()));
			}
			else
			{
				sheet.addCell(new Label(19, rowCount, "NA"));
			}
			
			if(exportData.getMm_temp_id()!= null)
			{
			 sheet.addCell(new Label(20, rowCount, ""+exportData.getMm_temp_id()));
			}
			else
			{
				sheet.addCell(new Label(20, rowCount, "NA"));
			}
			if(exportData.getTel_res()!= null)
			{
			 sheet.addCell(new Label(21, rowCount, exportData.getTel_res()));
			}
			else
			{
				sheet.addCell(new Label(21, rowCount, "NA"));
			}
			if(exportData.getLead_arrival_date()!= null)
			{
				sheet.addCell(new jxl.write.DateTime(22, rowCount, exportData.getLead_arrival_date(),format));
			}
			else
			{
				sheet.addCell(new Label(22, rowCount, "NA"));
			}
			if(exportData.getRelation()!= null)
			{
			    sheet.addCell(new Label(23, rowCount, exportData.getRelation()));
			}
			else
			{
				sheet.addCell(new Label(23, rowCount, "NA"));
			}
			if(exportData.getTrackid()!= null)
			{
			    sheet.addCell(new Label(24, rowCount, exportData.getTrackid()));
			}
			else
			{
				sheet.addCell(new Label(24, rowCount, "NA"));
			}
			if(exportData.getSourceth()!=null)
			{
				sheet.addCell(new Label(25, rowCount, exportData.getSourceth()));
			}
			else
			{
				sheet.addCell(new Label(25, rowCount, "NA"));
			}
			if(exportData.getUtm_source()!=null)
			{
				sheet.addCell(new Label(26, rowCount, exportData.getUtm_source()));
			}
			else
			{
				sheet.addCell(new Label(26, rowCount, "NA"));
			}
			if(exportData.getUtm_medium()!=null)
			{
				sheet.addCell(new Label(27, rowCount, exportData.getUtm_medium()));
			}
			else
			{
				sheet.addCell(new Label(27, rowCount, "NA"));
			}
			if(exportData.getUtm_campaign()!=null)
			{
				sheet.addCell(new Label(28, rowCount, exportData.getUtm_campaign()));
			}
			else
			{
				sheet.addCell(new Label(28, rowCount, "NA"));
			}
			
			rowCount++;
		}
	}
}