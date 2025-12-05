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
import com.indus.source.form.AtomReport;
public class AtomReportExport extends AbstractJExcelView
{
	@Override
	protected void buildExcelDocument(Map<String, Object> model,	WritableWorkbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception 
	{
		List<AtomReport> listAtom = (List<AtomReport>) model.get("dataExportAtom");
		WritableSheet sheet = workbook.createSheet("Atom Data Export", 0);
		for(int i=0; i<=14; i++)
	   	  {
	         sheet.setColumnView(i, 20);
	   	  }
		WritableCellFormat format = new jxl.write.WritableCellFormat(new jxl.write.DateFormat("MM/dd/yyyy HH:mm:ss"));
		sheet.addCell(new Label(0, 0, "TXN_ID"));
		sheet.addCell(new Label(1, 0, "ATOM_TXN_ID"));	
		sheet.addCell(new Label(2, 0, "RESERVATION_ID"));
		sheet.addCell(new Label(3, 0, "HOTEL_ID"));
		sheet.addCell(new Label(4, 0, "CALLER_ID"));
		sheet.addCell(new Label(5, 0, "CALL_TYPE"));
		sheet.addCell(new Label(6, 0, "PAYMENT_TYPE"));
		sheet.addCell(new Label(7, 0, "CARD_NUMBER"));
		sheet.addCell(new Label(8, 0, "AMOUNT"));
		sheet.addCell(new Label(9, 0, "TXN_DATETIME"));
		sheet.addCell(new Label(10, 0, "TXN_STATUS"));
		sheet.addCell(new Label(11, 0, "REASON"));
		sheet.addCell(new Label(12, 0, "CHANNEL_TYPE"));
		sheet.addCell(new Label(13, 0, "PG_TXN_ID"));
		sheet.addCell(new Label(14, 0, "AUTH_CODE"));
		int rowCount = 1;
		for(AtomReport atomReport : listAtom)
		{
			sheet.addCell(new Label(0, rowCount, atomReport.getTXN_ID()));
			sheet.addCell(new Label(1, rowCount, atomReport.getATOM_TXN_ID()));
			sheet.addCell(new Label(2, rowCount, atomReport.getRESERVATION_ID()));
			sheet.addCell(new Label(3, rowCount, atomReport.getHOTEL_ID()));
			sheet.addCell(new Label(4, rowCount, atomReport.getCALLER_ID()));
			sheet.addCell(new Label(5, rowCount, atomReport.getCALL_TYPE()));
			sheet.addCell(new Label(6, rowCount, atomReport.getPAYMENT_TYPE()));
			sheet.addCell(new Label(7, rowCount, atomReport.getCARD_NUMBER()));
			sheet.addCell(new Label(8, rowCount, atomReport.getAMOUNT()));
			if(atomReport.getTXN_DATETIME() != null) {
				sheet.addCell(new jxl.write.DateTime(9, rowCount, atomReport.getTXN_DATETIME(),format));
			}
			sheet.addCell(new Label(10, rowCount, atomReport.getTXN_STATUS()));
			sheet.addCell(new Label(11, rowCount, atomReport.getREASON()));
			sheet.addCell(new Label(12, rowCount,  atomReport.getCHANNEL_TYPE()));	
			sheet.addCell(new Label(13, rowCount,  atomReport.getPG_TXN_ID()));
			sheet.addCell(new Label(14, rowCount,  atomReport.getAUTH_CODE()));
			rowCount++;
		}
	}
}
