package com.indus.source.export;

import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.servlet.view.document.AbstractJExcelView;

import com.indus.source.model.CorporateLead;

import jxl.write.Label;
import jxl.write.WritableCellFormat;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;

public class FoodHandlerLeadFollowup extends AbstractJExcelView {

    private static final String[] HEADERS = {
        "Record ID", "Update Date", "Next Followup Date", "Next Followup Type", 
        "Current Followup Type", "No Of Followups", "Feedback", "Contact Person", 
        "Contact No", "Email id", "City", "Query", "Current Assignee", 
        "Updated By","Checkup_Type"
    };
    private static final int COLUMN_WIDTH = 20;
    private static final String DATE_FORMAT = "MM/dd/yyyy HH:mm:ss";
    private static final String NA = "N/A";

    @Override
    protected void buildExcelDocument(Map<String, Object> model, WritableWorkbook workbook,
                                      HttpServletRequest request, HttpServletResponse response) throws Exception {
        @SuppressWarnings("unchecked")
        List<CorporateLead> listCorp = (List<CorporateLead>) model.get("dataExportFollowUpfssai");
        WritableSheet sheet = workbook.createSheet("Corporate FollowUp Data Export", 0);

        // Set column widths
        for (int i = 0; i < HEADERS.length; i++) {
            sheet.setColumnView(i, COLUMN_WIDTH);
        }

        // Add headers
        for (int i = 0; i < HEADERS.length; i++) {
            sheet.addCell(new Label(i, 0, HEADERS[i]));
        }

        WritableCellFormat dateFormat = new WritableCellFormat(new jxl.write.DateFormat(DATE_FORMAT));
        int rowCount = 1;

        for (CorporateLead corpReport : listCorp) {
            sheet.addCell(new jxl.write.Number(0, rowCount, corpReport.getLmsRecordId()));
            addDateCell(sheet, 1, rowCount, corpReport.getUpdatedDate(), dateFormat);
            addDateCell(sheet, 2, rowCount, corpReport.getFollowupDate(), dateFormat);
            addLabelCell(sheet, 3, rowCount, corpReport.getNext_followup_type());
            addLabelCell(sheet, 4, rowCount, corpReport.getFollowup_type());
            addLabelCell(sheet, 5, rowCount, corpReport.getNo_of_followups() != null ? String.valueOf(corpReport.getNo_of_followups()) : NA);
            addLabelCell(sheet, 6, rowCount, corpReport.getCloserremark());
            addLabelCell(sheet, 7, rowCount, corpReport.getFullName());
            addLabelCell(sheet, 8, rowCount, corpReport.getContactNo());
            addLabelCell(sheet, 9, rowCount, corpReport.getEmailId());
            addLabelCell(sheet, 10, rowCount, corpReport.getCity());
            addLabelCell(sheet, 11, rowCount, corpReport.getQuery());
            addLabelCell(sheet, 12, rowCount, corpReport.getAssignto());
            addLabelCell(sheet, 13, rowCount, corpReport.getUpdatedBy());
            addLabelCell(sheet, 14, rowCount, corpReport.getCheckup_type());
            //addLabelCell(sheet, 15, rowCount, corpReport.getNo_of_emp());
            
            rowCount++;
        }
    }

    private void addDateCell(WritableSheet sheet, int col, int row, Date date, WritableCellFormat format) throws Exception {
        if (date != null) {
            sheet.addCell(new jxl.write.DateTime(col, row, date, format));
        } else {
            sheet.addCell(new Label(col, row, NA));
        }
    }

    private void addLabelCell(WritableSheet sheet, int col, int row, String value) throws Exception {
        sheet.addCell(new Label(col, row, value != null ? value : NA));
    }
}
