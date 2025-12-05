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
import com.indus.source.form.GeneReportDataPojo;
import com.indus.source.form.GeneSummaryReportPojo;


public class ExportGeneticsSummaryReportsData extends AbstractJExcelView {

	@Override
	protected void buildExcelDocument(Map<String, Object> model, WritableWorkbook workbook, HttpServletRequest request, HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<GeneSummaryReportPojo> ListOfGeneReportDataPojo = (List<GeneSummaryReportPojo>) model.get("dataSummary");
		WritableSheet sheet = workbook.createSheet("Indus Genetics Report", 0);
		for (int i = 0; i <= 9; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "NAME"));  
		sheet.addCell(new Label(1, 0, "BARCODE"));
		sheet.addCell(new Label(2, 0, "BENEFICARY_ID"));
		sheet.addCell(new Label(3, 0, "PHYSICIAN_COMMENT"));
		sheet.addCell(new Label(4, 0, "PHYSICIAN_COMMENT_DATE"));
		sheet.addCell(new Label(5, 0, "SUMMARY_REPORT_SEND_STATUS"));
		sheet.addCell(new Label(6, 0, "DATE_OF_FILE_SEND_STATUS"));
		sheet.addCell(new Label(7, 0, "REPORT APPROVED/REJECT REASON"));
		sheet.addCell(new Label(8, 0, "DATE_OF_APPROVED/REJECT_REASON"));
		sheet.addCell(new Label(9, 0, "PHYSICIAN_STATUS"));
		sheet.addCell(new Label(10, 0, "SEND_TO_PHYSICIAN_STATUS"));
		sheet.addCell(new Label(11, 0, "DATE_OF_SEND_TO_PHYSICIAN"));
		sheet.addCell(new Label(12, 0, "COUNSELLOR NAME"));
		sheet.addCell(new Label(13, 0, "PHYSICIAN NAME"));
		sheet.addCell(new Label(14, 0, "RECORD ID"));
		sheet.addCell(new Label(15, 0, "MEMBER ID"));
		
		int rowCount = 1;
		for (GeneSummaryReportPojo genesumaaryobj : ListOfGeneReportDataPojo) 
		{
		
			 if(genesumaaryobj.getName()!=null)
				{
					sheet.addCell(new Label(0, rowCount,  genesumaaryobj.getName()));
				}
				else
				{
					sheet.addCell(new Label(0, rowCount,"-"));
				}
			 if(genesumaaryobj.getBarcode()!=null)
				{
					sheet.addCell(new Label(1, rowCount, genesumaaryobj.getBarcode()));
				}
				else
				{
					sheet.addCell(new Label(1, rowCount,"-"));
				}
			 if(genesumaaryobj.getBeneficary_id()!=null)
				{
					sheet.addCell(new Label(2, rowCount, genesumaaryobj.getBeneficary_id()));
				}
				else
				{
					sheet.addCell(new Label(2, rowCount,"-"));
				}
			 if(genesumaaryobj.getPhysician_comment()!=null)
				{
					sheet.addCell(new Label(3, rowCount,genesumaaryobj.getPhysician_comment()));
				}
				else
				{
					sheet.addCell(new Label(3, rowCount,"-"));
				}
				Date Physician_comment_date = genesumaaryobj.getPhysician_comment_date();
				if (Physician_comment_date != null) {
					sheet.addCell(new jxl.write.DateTime(4, rowCount, Physician_comment_date,format));
				}else {
					sheet.addCell(new Label(4, rowCount, "N/A"));
				}
			 if(genesumaaryobj.getSummary_report_send_status()!=null)
				{
					sheet.addCell(new Label(5, rowCount, genesumaaryobj.getSummary_report_send_status()));
				}
				else
				{
					sheet.addCell(new Label(5, rowCount,"-"));
				}
				Date Date_of_file_send_status = genesumaaryobj.getDate_of_file_send_status();
				if (Date_of_file_send_status != null) {
					sheet.addCell(new jxl.write.DateTime(6, rowCount, Date_of_file_send_status,format));
				}else {
					sheet.addCell(new Label(6, rowCount, "N/A"));
				}
				 if(genesumaaryobj.getReport_approvedreject_reason()!=null)
					{
						sheet.addCell(new Label(7, rowCount, genesumaaryobj.getReport_approvedreject_reason()));
					}
					else
					{
						sheet.addCell(new Label(7, rowCount,"-"));
					}
					Date Date_approvedreject_reason = genesumaaryobj.getDate_approvedreject_reason();
					if (Date_approvedreject_reason != null) {
						sheet.addCell(new jxl.write.DateTime(8, rowCount, Date_approvedreject_reason,format));
					}else {
						sheet.addCell(new Label(8, rowCount, "N/A"));
					}
				 if(genesumaaryobj.getPhysician_status()!=null)
					{
						sheet.addCell(new Label(9, rowCount, genesumaaryobj.getPhysician_status()));
					}
					else
					{
						sheet.addCell(new Label(9, rowCount,"-"));
					} 
				 if(genesumaaryobj.getSend_to_physician_status()!=null)
					{
						sheet.addCell(new Label(10, rowCount, genesumaaryobj.getSend_to_physician_status()));
					}
					else
					{
						sheet.addCell(new Label(10, rowCount,"-"));
					} 
				 Date Date_of_send_to_physician = genesumaaryobj.getDate_of_send_to_physician();
					if (Date_of_send_to_physician != null) {
						sheet.addCell(new jxl.write.DateTime(11, rowCount, Date_of_send_to_physician,format));
					}else {
						sheet.addCell(new Label(11, rowCount, "N/A"));
					}
					if(genesumaaryobj.getCreated_by()!=null)
					{
						sheet.addCell(new Label(12, rowCount, genesumaaryobj.getCreated_by()));
					}
					else
					{
						sheet.addCell(new Label(12, rowCount,"-"));
					} 
					if(genesumaaryobj.getExamine_by()!=null)
					{
						sheet.addCell(new Label(13, rowCount, genesumaaryobj.getExamine_by()));
					}
					else
					{
						sheet.addCell(new Label(13, rowCount,"-"));
					} 
					if(genesumaaryobj.getRecord_id()!=null)
					{
						sheet.addCell(new Label(14, rowCount, genesumaaryobj.getRecord_id()));
					}
					else
					{
						sheet.addCell(new Label(14, rowCount,"-"));
					}
					if(genesumaaryobj.getMember_id()!=null)
					{
						sheet.addCell(new Label(15, rowCount, genesumaaryobj.getMember_id()));
					}
					else
					{
						sheet.addCell(new Label(15, rowCount,"-"));
					}
			rowCount++;
		}
		
	}

}