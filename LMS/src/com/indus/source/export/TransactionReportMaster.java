package com.indus.source.export;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import jxl.write.Label;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import org.springframework.web.servlet.view.document.AbstractJExcelView;
import com.indus.source.beans.Test_HdfcviewBean;
public class TransactionReportMaster extends AbstractJExcelView {
	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			WritableWorkbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		List<Test_HdfcviewBean> getProductMaster = (List<Test_HdfcviewBean>) model
				.get("dataTransReport");
		WritableSheet sheet = workbook.createSheet("Transaction Report Data Export", 0);
		for (int i = 0; i <= 8; i++) {
			sheet.setColumnView(i, 9);
		}
		sheet.addCell(new Label(0, 0, "Transaction Date"));
		sheet.addCell(new Label(1, 0, "No. of Transaction"));
		sheet.addCell(new Label(2, 0, "Sucessful"));
		sheet.addCell(new Label(3, 0, "Not Processing"));
		sheet.addCell(new Label(4, 0, "Pending"));
		sheet.addCell(new Label(5, 0, "Not Catptured"));
		sheet.addCell(new Label(6, 0, "Authentication Error"));
		sheet.addCell(new Label(7, 0, "Denied by Risk"));
		sheet.addCell(new Label(8, 0, "Canceled"));
		sheet.addCell(new Label(9, 0, "Decline"));
		int rowCount = 1;
		for(int i=0; i<getProductMaster.size();i++){
			Date dateee = getProductMaster.get(i).getDatee();
			if(dateee != null) 
            {
             sheet.addCell(new Label(0, rowCount, getProductMaster.get(i).getDatee().toString()));
            }else{
            	sheet.addCell(new Label(0, rowCount, "N/A"));
            }
			int no_of_trans = getProductMaster.get(i).getNo_of_trans();
			if (no_of_trans !=0) {
				sheet.addCell(new Label(1, rowCount,new Integer(no_of_trans).toString()));
			} else {
				sheet.addCell(new Label(1, rowCount, "0"));
			}
			int captured = getProductMaster.get(i).getAuth();
			if (captured !=0) {
				sheet.addCell(new Label(2, rowCount,new Integer(captured).toString()));
			} else {
				sheet.addCell(new Label(2, rowCount, "0"));
			}
			int NP = getProductMaster.get(i).getAmt_sent();
			if (captured !=0) {
				sheet.addCell(new Label(3, rowCount,new Integer(NP).toString()));
			} else {
				sheet.addCell(new Label(3, rowCount, "0"));
			}
			int pending = getProductMaster.get(i).getMm_temp_id();
			if (captured !=0) {
				sheet.addCell(new Label(4, rowCount,new Integer(pending).toString()));
			} else {
				sheet.addCell(new Label(4, rowCount, "0"));
			}
			int not_captured = getProductMaster.get(i).getMember_id();
			if (captured !=0) {
				sheet.addCell(new Label(5, rowCount,new Integer(not_captured).toString()));
			} else {
				sheet.addCell(new Label(5, rowCount, "0"));
			}
			int authen_error = getProductMaster.get(i).getDc_age();
			if (captured !=0) {
				sheet.addCell(new Label(6, rowCount,new Integer(authen_error).toString()));
			} else {
				sheet.addCell(new Label(6, rowCount, "0"));
			}
			int denied = getProductMaster.get(i).getAppt_number();
			if (captured !=0) {
				sheet.addCell(new Label(7, rowCount,new Integer(denied).toString()));
			} else {
				sheet.addCell(new Label(7, rowCount, "0"));
			}
			int canceled = getProductMaster.get(i).getCanceled();
			if (captured !=0) {
				sheet.addCell(new Label(8, rowCount,new Integer(canceled).toString()));
			} else {
				sheet.addCell(new Label(8, rowCount, "0"));
			}
			int decline = getProductMaster.get(i).getDecline();
			if (captured !=0) {
				sheet.addCell(new Label(9, rowCount,new Integer(decline).toString()));
			} else {
				sheet.addCell(new Label(9, rowCount, "0"));
			}
			rowCount++;
		}
	}
}
