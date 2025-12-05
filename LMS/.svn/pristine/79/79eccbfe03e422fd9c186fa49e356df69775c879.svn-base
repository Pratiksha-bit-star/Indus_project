package com.indus.source.export;

import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import jxl.write.Label;
import jxl.write.WritableCellFormat;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;
import org.springframework.web.servlet.view.document.AbstractJExcelView;
import com.indus.source.form.HctCreateLead;

public class EmplamentReportExportForHct extends AbstractJExcelView {

    @Override
    protected void buildExcelDocument(Map<String, Object> model, WritableWorkbook workbook,
                                      HttpServletRequest request, HttpServletResponse response) throws Exception {
        @SuppressWarnings("unchecked")
        List<HctCreateLead> listEmpl = (List<HctCreateLead>) model.get("dataExportEmpanelmentHtc");
        WritableSheet sheet = workbook.createSheet("Empanelment Data Export", 0);
        setColumnWidths(sheet);

        // Define headers
        String[] headers = {
            "Record ID", "First Name", "Middle Name", "Last Name", "Treatment Requirement",
            "EDD", "Country", "State", "City", "Create Lead Date", "Insurance Name",
            "Hospital Name", "Main Status", "Sub Status", "Patient Interaction",
            "Insurance Interaction", "Hospital Interaction", "FollowUP Done On Date",
            "Next followup Date", "FollowUp Date", "Not Valid Reason", "Admission Count",
            "No_Of_Followups", "Probability", "Approximate_Cost", "Contact_No"
        };
        addHeaders(sheet, headers);

        int rowCount = 1;
        for (HctCreateLead emplReport : listEmpl) {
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

    private void addRow(WritableSheet sheet, HctCreateLead emplReport, int rowCount) throws WriteException {
        addCell(sheet, 0, rowCount, emplReport.getRecord_id());
        addCell(sheet, 1, rowCount, emplReport.getPatient_Name());
        addCell(sheet, 2, rowCount, emplReport.getMiddle_Name(), "N/A");
        addCell(sheet, 3, rowCount, emplReport.getLast_Name(), "N/A");
        addCell(sheet, 4, rowCount, emplReport.getTreatment_Requirement(), "N/A");
        addCell(sheet, 5, rowCount, emplReport.getEDD(), "N/A");
        addCell(sheet, 6, rowCount, emplReport.getCountry(), "N/A");
        addCell(sheet, 7, rowCount, emplReport.getState_Name(), "N/A");
        addCell(sheet, 8, rowCount, emplReport.getCity(), "N/A");
        addCell(sheet, 9, rowCount, emplReport.getLead_datename(), "N/A");
        addCell(sheet, 10, rowCount, emplReport.getInsurance_Name(), "N/A");
        addCell(sheet, 11, rowCount, emplReport.getHospital_Name(), "N/A");
        addCell(sheet, 12, rowCount, emplReport.getStatus(), "N/A");
        addCell(sheet, 13, rowCount, emplReport.getSub_Status(), "N/A");
        addCell(sheet, 14, rowCount, emplReport.getPatient(), "N/A");
        addCell(sheet, 15, rowCount, emplReport.getInsurance(), "N/A");
        addCell(sheet, 16, rowCount, emplReport.getHospital(), "N/A");
        addCell(sheet, 17, rowCount, emplReport.getAdmissionDate(), "N/A");
        addCell(sheet, 18, rowCount, emplReport.getFollowupDate(), "N/A");
        addCell(sheet, 19, rowCount, emplReport.getFolloup_Sub_Date(), "N/A");
        addCell(sheet, 20, rowCount, emplReport.getReason(), "N/A");
        addCell(sheet, 21, rowCount, emplReport.getAdmission_Count(), "N/A");
        addCell(sheet, 22, rowCount, emplReport.getNo_Of_Followups(), "N/A");
        addCell(sheet, 23, rowCount, emplReport.getProbability(), "N/A");
        addCell(sheet, 24, rowCount, emplReport.getApproximate_Cost() != null ? emplReport.getApproximate_Cost().toString() : "N/A");
        addCell(sheet, 25, rowCount, emplReport.getContact_No(), "N/A");
    }

    private void addCell(WritableSheet sheet, int column, int row, String value) throws WriteException {
        sheet.addCell(new Label(column, row, value != null ? value : "N/A"));
    }

    private void addCell(WritableSheet sheet, int column, int row, String value, String defaultValue) throws WriteException {
        sheet.addCell(new Label(column, row, value != null ? value : defaultValue));
    }
}
