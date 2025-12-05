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
import com.indus.source.process.AllLead;
public class DisabledLeadsExport extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			WritableWorkbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<AllLead> listdata = (List<AllLead>) model.get("dataexport");
		WritableSheet sheet = workbook.createSheet("Data Export", 0);
		WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "Record ID"));
		sheet.addCell(new Label(1, 0, "Status"));
		sheet.addCell(new Label(2, 0, "SubStatus"));		
		sheet.addCell(new Label(3, 0, "FollowUp Date"));	
		sheet.addCell(new Label(4, 0, "Lead Date"));
		sheet.addCell(new Label(5, 0, "Source"));
		sheet.addCell(new Label(6, 0, "Client name"));
		sheet.addCell(new Label(7, 0, "Contact No"));
		sheet.addCell(new Label(8, 0, "Alternate No"));	
		sheet.addCell(new Label(9, 0, "City"));
		sheet.addCell(new Label(10, 0, "Email"));
		sheet.addCell(new Label(11, 0, "Query"));
		sheet.addCell(new Label(12, 0, "Age"));
		sheet.addCell(new Label(13, 0, "Gender"));
		sheet.addCell(new Label(14, 0, "Caller Name"));
		sheet.addCell(new Label(15, 0, "Assigned Date"));
		sheet.addCell(new Label(16, 0, "Source Through"));
		sheet.addCell(new Label(17, 0, "Open/Close"));
		sheet.addCell(new Label(18	, 0, "Closure Remark"));
		sheet.addCell(new Label(19, 0, "Distributed By"));
		sheet.addCell(new Label(20, 0, "Package Pitched"));
		sheet.addCell(new Label(21, 0, "Covid-19 Status"));
		int rowCount = 1;
		for (AllLead exportData : listdata) 
		{
			sheet.addCell(new jxl.write.Number(0, rowCount, exportData.getRecord_id()));
			sheet.addCell(new Label(1, rowCount, exportData.getStatus() ));
			sheet.addCell(new Label(2, rowCount, exportData.getSubstatus()));
			if(exportData.getFollowdate() != null) {
				sheet.addCell(new jxl.write.DateTime(3, rowCount, exportData.getFollowdate(),format));
			}
			if(exportData.getLdate() != null) {
				sheet.addCell(new jxl.write.DateTime(4, rowCount, exportData.getLdate(),format));
			}
			sheet.addCell(new Label(5, rowCount, exportData.getSource()));
			sheet.addCell(new Label(6, rowCount, exportData.getClientname()));
			sheet.addCell(new Label(7, rowCount, exportData.getContno()));
			sheet.addCell(new Label(8, rowCount, exportData.getAlternateno()));
			sheet.addCell(new Label(9, rowCount, exportData.getCity()));
			sheet.addCell(new Label(10, rowCount, exportData.getEmail()));
			sheet.addCell(new Label(11, rowCount, exportData.getQuery()));
			sheet.addCell(new Label(12, rowCount, exportData.getAge()));
			sheet.addCell(new Label(13, rowCount, exportData.getGender()));
			sheet.addCell(new Label(14, rowCount, exportData.getCallername()));
			if(exportData.getAssigndate() != null) {
				sheet.addCell(new jxl.write.DateTime(15, rowCount, exportData.getAssigndate(),format));
			}
			sheet.addCell(new Label(16, rowCount, exportData.getSourth()));
			sheet.addCell(new Label(17, rowCount, exportData.getOpenclosed()));
			sheet.addCell(new Label(18, rowCount, exportData.getClosure_remark()));
			sheet.addCell(new Label(19, rowCount, exportData.getDistruby()));
			sheet.addCell(new Label(20, rowCount, exportData.getPkg_pitched()));
			sheet.addCell(new Label(21, rowCount, exportData.getCovid_19_result() ));
			rowCount++;
		}
	}
}
