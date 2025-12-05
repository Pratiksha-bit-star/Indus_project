package com.indus.source.export;

import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.servlet.view.document.AbstractJExcelView;

import com.indus.source.form.CorporateCustomerFeedback;
import com.indus.source.form.HctCreateLead;

import jxl.write.Label;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

public class ExportCorporateFeedbackData extends AbstractJExcelView{
	 @Override
	    protected void buildExcelDocument(Map<String, Object> model, WritableWorkbook workbook,
	                                      HttpServletRequest request, HttpServletResponse response) throws Exception {
	        @SuppressWarnings("unchecked")
	        List<CorporateCustomerFeedback> listEmpl = (List<CorporateCustomerFeedback>) model.get("dataExportFeedbackData");
	        WritableSheet sheet = workbook.createSheet("Empanelment Data Export", 0);
	        setColumnWidths(sheet);

	        // Define headers
	        String[] headers = {
	            "Name", "Corporate Name", "Mobile ", "How would you rate the checkup process? ", 
	            "How were the facilities provided at the center? ", "How would you rate the overall service experience?",
	            "updated_at", "created_at"
	        };
	        addHeaders(sheet, headers);

	        int rowCount = 1;
	        for (CorporateCustomerFeedback emplReport : listEmpl) {
	            addRow(sheet, emplReport, rowCount);
	            rowCount++;
	        }
	    }

	    private void setColumnWidths(WritableSheet sheet) {
	        for (int i = 0; i <= 25; i++) {
	            sheet.setColumnView(i, 20);
	        }
	    }

	    private void addHeaders(WritableSheet sheet, String[] headers) throws WriteException {
	        for (int i = 0; i < headers.length; i++) {
	            sheet.addCell(new Label(i, 0, headers[i]));
	        }
	    }

	    private void addRow(WritableSheet sheet, CorporateCustomerFeedback emplReport, int rowCount) throws WriteException {
	        addCell(sheet, 0, rowCount, emplReport.getName());
	        addCell(sheet, 1, rowCount, emplReport.getCorporate_name());
	        addCell(sheet, 2, rowCount, emplReport.getPhone(), "N/A");
	        addCell(sheet, 3, rowCount, emplReport.getCheckup(), "N/A");
	        addCell(sheet, 4, rowCount, emplReport.getFacilities(), "N/A");
	        addCell(sheet, 5, rowCount, emplReport.getExperience(), "N/A");
	        addCell(sheet, 6, rowCount, emplReport.getUpdated_at());
	        addCell(sheet, 7, rowCount, emplReport.getCreated_at());
	    }

	    private void addCell(WritableSheet sheet, int column, int row, Timestamp timestamp) throws WriteException {
	        String value = (timestamp != null) ? timestamp.toString() : "N/A";
	        sheet.addCell(new Label(column, row, value));
	    }

	    private void addCell(WritableSheet sheet, int column, int row, String value) throws WriteException {
	        sheet.addCell(new Label(column, row, value != null ? value : "N/A"));
	    }
	    private void addCell(WritableSheet sheet, int column, int row, String value, String defaultValue) throws WriteException {
	        sheet.addCell(new Label(column, row, value != null ? value : defaultValue));
	    }
	    
	}


