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
public class ExcelBuilder extends AbstractJExcelView {

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			WritableWorkbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<ExportData> listdata = (List<ExportData>) model.get("dataexport");
		WritableSheet sheet = workbook.createSheet("Data Export", 0);
		WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "RECORD_ID"));
		sheet.addCell(new Label(1, 0, "LEAD DATE"));
		sheet.addCell(new Label(2, 0, "ASSIGN DATE"));
		sheet.addCell(new Label(3, 0, "SOURCE"));
		sheet.addCell(new Label(4, 0, "CALLER_NAME"));
		sheet.addCell(new Label(5, 0, "CLIENT_NAME"));
		sheet.addCell(new Label(6, 0, "CONTACT_NO"));
		sheet.addCell(new Label(7, 0, "ALTERNATE_NO"));
		sheet.addCell(new Label(8, 0, "EMAIL"));
		sheet.addCell(new Label(9, 0, "CITY"));
		sheet.addCell(new Label(10, 0, "QUERY"));
		sheet.addCell(new Label(11, 0, "AGE"));
		sheet.addCell(new Label(12, 0, "GENDER"));
		sheet.addCell(new Label(13, 0, "DISTRIBUTEDBY"));
		sheet.addCell(new Label(14, 0, "FEEDBACK"));
		sheet.addCell(new Label(15, 0, "CURRENT STATUS"));
		sheet.addCell(new Label(16, 0, "CURRENT DATE"));
		sheet.addCell(new Label(17, 0, "SOURCE_THROUGH"));	
		sheet.addCell(new Label(18, 0, "FOLLOW UP DATE"));
		sheet.addCell(new Label(19, 0, "STATUS"));
		sheet.addCell(new Label(20, 0, "OPEN CLOSED"));
		sheet.addCell(new Label(21, 0, "Valid/Invalid"));
		sheet.addCell(new Label(22, 0, "Valid/Invalid Reason"));
		sheet.addCell(new Label(23, 0, "AREA"));
		sheet.addCell(new Label(24, 0, "UTM SOURCE "));
		sheet.addCell(new Label(25, 0, "UTM MEDIUM"));
		sheet.addCell(new Label(26, 0, "UTM CAMPAIGN"));
		sheet.addCell(new Label(27, 0, "UTM TERM"));
		sheet.addCell(new Label(28, 0, "UTM GROUP"));
		sheet.addCell(new Label(29, 0, "SOURCE LANDING PAGE"));
		sheet.addCell(new Label(30, 0, "OTP Verified"));
		sheet.addCell(new Label(31, 0, "Package Pitched"));
		sheet.addCell(new Label(32, 0, "Family Package Pitched"));
		sheet.addCell(new Label(33, 0, "Count"));
		sheet.addCell(new Label(34, 0, "Customer Rating"));
		sheet.addCell(new Label(35, 0, "Covid-19 Result"));
		sheet.addCell(new Label(36, 0, "s_100_ML"));
		sheet.addCell(new Label(37, 0, "s_200_ML"));
		sheet.addCell(new Label(38, 0, "s_500_ML"));
		sheet.addCell(new Label(39, 0, "s_1_LTS"));
		sheet.addCell(new Label(40, 0, "s_5_LTS"));
		sheet.addCell(new Label(41, 0, "S_10_LTS"));
		sheet.addCell(new Label(42, 0, "Sale Done Amount"));
		sheet.addCell(new Label(43, 0, "Receipt No"));
		sheet.addCell(new Label(44, 0, "Old Member Id"));
		sheet.addCell(new Label(45, 0, "New Member Id"));
		sheet.addCell(new Label(46, 0, "Package Type"));
		sheet.addCell(new Label(47, 0, "Total Price"));
		sheet.addCell(new Label(48, 0, "Additional Test Price"));
		sheet.addCell(new Label(49, 0, "Discounted / Non Discounted"));
		sheet.addCell(new Label(50, 0, "Collect by"));
		sheet.addCell(new Label(51, 0, "PAY MODE"));
		sheet.addCell(new Label(52, 0, "Bank Offer"));
		sheet.addCell(new Label(53, 0, "Fresh/Callable"));
		sheet.addCell(new Label(54, 0, "DM/Regular"));

		int rowCount = 1;
		for (ExportData exportData : listdata) {

			sheet.addCell(new jxl.write.Number(0, rowCount, exportData.getRecord_id()));
			if(exportData.getLdate() != null) {
				sheet.addCell(new jxl.write.DateTime(1, rowCount, exportData.getLdate(),format));
			}
			if(exportData.getAssigndate() != null) {
				sheet.addCell(new jxl.write.DateTime(2, rowCount, exportData.getAssigndate(), format));
			}
			sheet.addCell(new Label(3, rowCount, exportData.getSource()));
			sheet.addCell(new Label(4, rowCount, exportData.getCallername()));
			sheet.addCell(new Label(5, rowCount, exportData.getClientname()));
			sheet.addCell(new Label(6, rowCount, exportData.getContno()));
			sheet.addCell(new Label(7, rowCount, exportData.getAlternateno()));
			sheet.addCell(new Label(8, rowCount, exportData.getEmail()));			
			sheet.addCell(new Label(9, rowCount, exportData.getCity()));
			sheet.addCell(new Label(10, rowCount, exportData.getQuery()));
			sheet.addCell(new Label(11, rowCount, exportData.getAge()));
			sheet.addCell(new Label(12, rowCount, exportData.getGender()));
			sheet.addCell(new Label(13, rowCount, exportData.getDistruby()));
			sheet.addCell(new Label(14, rowCount, exportData.getToDataString()));
			sheet.addCell(new Label(15, rowCount,  exportData.getSubstatus()));
			if(exportData.getCurrentdate()!= null){
				sheet.addCell(new jxl.write.DateTime(16, rowCount, exportData.getCurrentdate(), format));	
			}
			sheet.addCell(new Label(17, rowCount, exportData.getSourth()));
			if(exportData.getFollowdate()!= null){
				sheet.addCell(new jxl.write.DateTime(18, rowCount,  exportData.getFollowdate(),format));	
			}
			sheet.addCell(new Label(19, rowCount, exportData.getStatus()));
			sheet.addCell(new Label(20, rowCount, exportData.getOpenclosed() ));
			sheet.addCell(new Label(21, rowCount, exportData.getValidinvalid()));
			sheet.addCell(new Label(22, rowCount, exportData.getValidinreason()));
			sheet.addCell(new Label(23, rowCount, exportData.getArea()));
			sheet.addCell(new Label(24, rowCount, exportData.getUtmSource()));
			sheet.addCell(new Label(25, rowCount, exportData.getUtmMedium()));
			sheet.addCell(new Label(26, rowCount, exportData.getUtmCampaign()));
			sheet.addCell(new Label(27, rowCount, exportData.getUtmTerm()));
			sheet.addCell(new Label(28, rowCount, exportData.getUtmGroup()));
			sheet.addCell(new Label(29, rowCount, exportData.getSourceLandingPage()));
			sheet.addCell(new Label(30, rowCount, exportData.getOtpv()));
			sheet.addCell(new Label(31, rowCount, exportData.getPkg_pitched()));
			if(exportData.getPkg_pitched_status()!= null){
				sheet.addCell(new Label(32, rowCount, exportData.getPkg_pitched_status()));
			} else {
				sheet.addCell(new Label(32, rowCount, "N/A"));
			}
			sheet.addCell(new Label(33, rowCount, ""+exportData.getPkg_pitched_count()));
			
			if(exportData.getRate_customer()!= null){
				sheet.addCell(new Label(34, rowCount, exportData.getRate_customer()));
			} else {
				sheet.addCell(new Label(34, rowCount, "N/A"));
			}
			if(exportData.getCovid_19_result()!= null){
				sheet.addCell(new Label(35, rowCount, exportData.getCovid_19_result()));
			} else {
				sheet.addCell(new Label(35, rowCount, "N/A"));
			}
			if(exportData.getS_100_ML()!= null){
				sheet.addCell(new Label(36, rowCount, exportData.getS_100_ML().toString()));
			} else {
				sheet.addCell(new Label(36, rowCount, "N/A"));
			}
			if(exportData.getS_200_ML()!= null){
				sheet.addCell(new Label(37, rowCount, exportData.getS_200_ML().toString()));
			} else {
				sheet.addCell(new Label(37, rowCount, "N/A"));
			}
			if(exportData.getS_500_ML()!= null){
				sheet.addCell(new Label(38, rowCount, exportData.getS_500_ML().toString()));
			} else {
				sheet.addCell(new Label(38, rowCount, "N/A"));
			}
			if(exportData.getS_1_LTS()!= null){
				sheet.addCell(new Label(39, rowCount, exportData.getS_1_LTS().toString()));
			} else {
				sheet.addCell(new Label(39, rowCount, "N/A"));
			}
			if(exportData.getS_5_LTS()!= null){
				sheet.addCell(new Label(40, rowCount, exportData.getS_5_LTS().toString()));
			} else {
				sheet.addCell(new Label(40, rowCount, "N/A"));
			}
			if(exportData.getS_10_LTS()!= null){
				sheet.addCell(new Label(41, rowCount, exportData.getS_10_LTS().toString()));
			} else {
				sheet.addCell(new Label(41, rowCount, "N/A"));
			}
			if (exportData.getSale_Done_Amount() != null) {
			    // Convert to integer
			    int saleDoneAmount = exportData.getSale_Done_Amount().intValue();
			    System.out.println("saleDoneAmount="+saleDoneAmount);
			    // Add the cell with the integer value converted to a string (since Label expects a String)
			    sheet.addCell(new Label(42, rowCount, String.valueOf(saleDoneAmount)));
			} else {
			    // Handle null case with a default value (e.g., 0 or empty string)
			    sheet.addCell(new Label(42, rowCount, "0")); // or "" for an empty cell
			}			sheet.addCell(new Label(43, rowCount, exportData.getReceipt_no()));
			sheet.addCell(new Label(44, rowCount, exportData.getOld_member_id()));
			sheet.addCell(new Label(45, rowCount, exportData.getNew_member_id()));
			sheet.addCell(new Label(46, rowCount, exportData.getPackage_type()));
			if (exportData.getTotal_price() != null) {
			    // Convert to integer
			    int TotalPrice = exportData.getTotal_price().intValue();
			    // Add the cell with the integer value converted to a string (since Label expects a String)
			    sheet.addCell(new Label(47, rowCount, String.valueOf(TotalPrice)));
			} else {
			    // Handle null case with a default value (e.g., 0 or empty string)
			    sheet.addCell(new Label(47, rowCount, "0")); // or "" for an empty cell
			}	
			if (exportData.getAdditional_test_price() != null) {
			    // Convert to integer
			    int additionalTestPrice = exportData.getAdditional_test_price().intValue();
			    // Add the cell with the integer value converted to a string (since Label expects a String)
			    sheet.addCell(new Label(48, rowCount, String.valueOf(additionalTestPrice)));
			} else {
			    // Handle null case with a default value (e.g., 0 or empty string)
			    sheet.addCell(new Label(48, rowCount, "0")); // or "" for an empty cell
			}
			sheet.addCell(new Label(49, rowCount, exportData.getDiscounted_non_discounted()));
			sheet.addCell(new Label(50, rowCount, exportData.getCollect_by()));
			sheet.addCell(new Label(51, rowCount, exportData.getPay_mode()));
			sheet.addCell(new Label(52, rowCount, exportData.getBank_offer()));
			sheet.addCell(new Label(53, rowCount, exportData.getFresh_callable()));
			sheet.addCell(new Label(54, rowCount, exportData.getDm_regular()));
			rowCount++;
		}
	}
}