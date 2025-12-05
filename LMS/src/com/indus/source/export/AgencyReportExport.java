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
import com.indus.source.model.AgencyLead;
public class AgencyReportExport extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(Map<String, Object> model, WritableWorkbook workbook, HttpServletRequest request, HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<AgencyLead> listLAgy = (List<AgencyLead>) model.get("dataExportAgency");
		WritableSheet sheet = workbook.createSheet("Agency Data Export", 0);
		for (int i = 0; i <= 9; i++) {
			sheet.setColumnView(i, 20);
		}
		WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "Record ID"));
		sheet.addCell(new Label(1, 0, "Name"));
		sheet.addCell(new Label(2, 0, "Age"));
		sheet.addCell(new Label(3, 0, "Gender"));
		sheet.addCell(new Label(4, 0, "Cell No"));
		sheet.addCell(new Label(5, 0, "Email"));
		sheet.addCell(new Label(6, 0, "Query"));
		sheet.addCell(new Label(7, 0, "Source"));
		sheet.addCell(new Label(8, 0, "Source Through"));
		sheet.addCell(new Label(9, 0, "City"));
		sheet.addCell(new Label(10, 0, "Creation Date"));
		sheet.addCell(new Label(11, 0, "Created By"));
		sheet.addCell(new Label(12, 0, "Sources Site"));
		sheet.addCell(new Label(13, 0, "Lead From"));
		sheet.addCell(new Label(14, 0, "UTM Source"));
		sheet.addCell(new Label(15, 0, "UTM Medium"));
		sheet.addCell(new Label(16, 0, "UTM Campaign"));
		sheet.addCell(new Label(17, 0, "UTM Term"));
		sheet.addCell(new Label(18, 0, "UTM Group"));
		sheet.addCell(new Label(19, 0, "UTM Device"));
		sheet.addCell(new Label(20, 0, "OTP Verified"));
		sheet.addCell(new Label(21, 0, "Lead Date"));
		sheet.addCell(new Label(22, 0, "Assign Date"));
		sheet.addCell(new Label(23, 0, "Sub Status"));
		sheet.addCell(new Label(24, 0, "Followup Date"));
		sheet.addCell(new Label(25, 0, "Status"));
		sheet.addCell(new Label(26, 0, "Lead Status"));
		sheet.addCell(new Label(27, 0, "Valid/Invalid"));
		sheet.addCell(new Label(28, 0, "Valid/Invalid Reason"));
		sheet.addCell(new Label(29, 0, "Package Pitched"));
		int rowCount = 1;
		for (AgencyLead agyReport : listLAgy)
		{
			sheet.addCell(new Label(0, rowCount, new Integer(rowCount).toString()));
			sheet.addCell(new Label(1, rowCount, agyReport.getFullName()));
			sheet.addCell(new Label(2, rowCount, agyReport.getAge()));
			sheet.addCell(new Label(3, rowCount, agyReport.getGender()));
			sheet.addCell(new Label(4, rowCount, agyReport.getContactNo()));
			sheet.addCell(new Label(5, rowCount, agyReport.getEmailId()));
			sheet.addCell(new Label(6, rowCount, agyReport.getQuery()));			
			sheet.addCell(new Label(7, rowCount, agyReport.getSource()));
			sheet.addCell(new Label(8, rowCount, agyReport.getSourceThrough()));
			sheet.addCell(new Label(9, rowCount, agyReport.getCity()));
			Date creationDate = agyReport.getCreatedDate();
			if(creationDate != null) 
			{
			   sheet.addCell(new jxl.write.DateTime(10, rowCount, creationDate, format));
			}
			sheet.addCell(new Label(11, rowCount, agyReport.getCreatedBy()));
			sheet.addCell(new Label(13, rowCount, agyReport.getReferer()));
			sheet.addCell(new Label(14, rowCount, agyReport.getUtm_source()));
			sheet.addCell(new Label(15, rowCount, agyReport.getUtm_medium()));
			sheet.addCell(new Label(16, rowCount, agyReport.getUtm_campaign()));
			sheet.addCell(new Label(17, rowCount, agyReport.getUtm_term()));
			sheet.addCell(new Label(18, rowCount, agyReport.getUtm_group()));
			sheet.addCell(new Label(19, rowCount, agyReport.getUtm_device()));
			sheet.addCell(new Label(20, rowCount, agyReport.getOtpv()));
			Date leadDate = agyReport.getLeadDate();
			if(leadDate != null) 
         {
            sheet.addCell(new jxl.write.DateTime(21, rowCount, leadDate, format));
         }
			Date assignDate = agyReport.getAssignDate();
			if(leadDate != null) 
         {
            sheet.addCell(new jxl.write.DateTime(22, rowCount, assignDate, format));
         }
			sheet.addCell(new Label(23, rowCount, agyReport.getSubstatus()));
			Date FollowupDate = agyReport.getFollowupDate();
			if(FollowupDate != null) 
			{
			     sheet.addCell(new jxl.write.DateTime(24, rowCount, FollowupDate, format));
			}
		    sheet.addCell(new Label(25, rowCount, agyReport.getStatus()));
			sheet.addCell(new Label(26, rowCount, agyReport.getLeadStatus()));
			sheet.addCell(new Label(27, rowCount, agyReport.getValidInvalid()));
			sheet.addCell(new Label(28, rowCount, agyReport.getValidInvalidReason()));
			sheet.addCell(new Label(29, rowCount, agyReport.getPkg_pitched()));
			rowCount++;
		}
	}
}