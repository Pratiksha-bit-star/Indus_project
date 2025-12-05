package com.indus.source.export;

import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.view.AbstractView;
import com.indus.source.form.GeneReportDataPojo;
import com.indus.source.form.GeneSummaryReportPojo;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.pdf.ColumnText;
import com.itextpdf.text.pdf.GrayColor;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfPageEventHelper;
import com.itextpdf.text.pdf.PdfWriter;

public abstract class AbstractITextPdfView extends AbstractView {
	String PrintStatus = "inactive";
	String gender = "na";
	String Report_type = "genetics";
	String Report_version = "v1";

	public AbstractITextPdfView() {
		setContentType("application/pdf");
	}
   @Override
	protected boolean generatesDownloadContent() {
		return true;
	}
  @SuppressWarnings({ "unused", "unchecked" })
	@Override
	protected void renderMergedOutputModel(Map<String, Object> model, HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		List<GeneReportDataPojo> patientDatalist = null;
		try {
			patientDatalist = (List<GeneReportDataPojo>) model.get("GeneticspatientData");
		} catch (ClassCastException Exception) {
			@SuppressWarnings("unchecked")
			Map<String, List<GeneReportDataPojo>> version2data = (Map<String, List<GeneReportDataPojo>>) model.get("GeneticspatientData");
			List<GeneReportDataPojo> patientDatalist4 = version2data.get("dynamicdata");
			patientDatalist = patientDatalist4;
			Report_version = "v2";
		} catch (Exception e) {
			logger.info("Exception while converting data" + e);
		}
		if (patientDatalist == null) {
			patientDatalist = (List<GeneReportDataPojo>) model.get("GeneticspatientDataPrint");
			if (patientDatalist != null) {
				PrintStatus = "active";
				gender = patientDatalist.get(0).getGENDER();
			}

		}

		if (patientDatalist != null) {
			Report_type = "genetics";
			String drive = "D://";
			String Barcode = patientDatalist.get(0).getBARCODE();
			String Name = patientDatalist.get(0).getNAME();
			Name = Name.trim().toUpperCase();
			String EHR_ID = null;
			try {
				for (GeneReportDataPojo patient : patientDatalist) {
					if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Disease")
							&& !(patient.getYOUR_RISK().equalsIgnoreCase("NA"))) {
						if (patient.getEHR_ID() != null || !patient.getEHR_ID().isEmpty()) {
							EHR_ID = patient.getEHR_ID().trim();
						} else {
							EHR_ID = "null";
						}
					}
				}
			} catch (Exception e) {
				logger.info(e);
			}
			Date mdDate = new Date();
			SimpleDateFormat mdyFormat = new SimpleDateFormat("MM-dd-yyyy");
			String mdy = mdyFormat.format(mdDate);
			String name_array[] = Name.split(" ", 2);
			String Report_type = "Genetics_Report.pdf";
			String USER_PASS = name_array[0].toLowerCase();
			//String USER_PASS = "indus";
		     FileOutputStream file = new FileOutputStream(new File("D://" + Barcode + "_" + Name + ".Pdf"));
			//FileOutputStream file = new FileOutputStream(new File("D://DNAWISE_Reports//" + Barcode + "_" + Name + ".Pdf"));
			
			com.itextpdf.text.Rectangle pagesize = new com.itextpdf.text.Rectangle(540, 760);
			Document document = new Document(pagesize);
			PdfWriter writer = PdfWriter.getInstance(document, file);
			Background event = new Background();
			writer.setPageEvent(event);
			prepareWriter(model, writer, request);
			buildPdfMetadata(model, document, request);
			addMetaData(document);
			writer.setEncryption(USER_PASS.getBytes(), null, PdfWriter.ALLOW_PRINTING, PdfWriter.ENCRYPTION_AES_128);
			document.open();
			buildPdfDocument(model, document, writer, request, response);
			document.close();
			response.setContentType("application/pdf");
			response.setHeader("Content-Disposition", "attachment; filename=" + file + ";");
			FileOutputStream fileOut = new FileOutputStream("file");
			fileOut.close();
			file.close();
		} else {
			Report_type = "summary";
			PrintStatus = "inactive";
			List<GeneSummaryReportPojo> FinalReport = null;
			FinalReport = (List<GeneSummaryReportPojo>) model.get("SummaryData");
			if (FinalReport == null) {
				FinalReport = (List<GeneSummaryReportPojo>) model.get("SummaryDataprintable");
				PrintStatus = "active";
			}
			String ehr_id_of_cust = null;
			try {
				if ((FinalReport.get(0).getEhr_id() != null) || !(FinalReport.get(0).getEhr_id().isEmpty())) {
					ehr_id_of_cust = FinalReport.get(0).getEhr_id();
				} else {
					ehr_id_of_cust = "null";
				}
			} catch (Exception e) {
				logger.info(e);
			}
			String Barcode = FinalReport.get(0).getBarcode();
			String name_of_cust = FinalReport.get(0).getName();
			name_of_cust = name_of_cust.trim().toUpperCase();
			Date mdDate = new Date();
			SimpleDateFormat mdyFormat = new SimpleDateFormat("MM-dd-yyyy");
			String mdy = mdyFormat.format(mdDate);
			String name_array[] = name_of_cust.split(" ", 2);
			String USER_PASS = name_array[0].toLowerCase();
			FileOutputStream file = new FileOutputStream(
		    new File("D://" + Barcode + "_" + name_of_cust + "_Summary.Pdf"));
			//new File("D://DNAWISE_Reports//" + Barcode + "_" + name_of_cust + "_Summary.Pdf"));
			com.itextpdf.text.Rectangle pagesize = new com.itextpdf.text.Rectangle(540, 760);
			Document document = new Document(pagesize);
			PdfWriter writer = PdfWriter.getInstance(document, file);
			Background event = new Background();
			writer.setPageEvent(event);
			prepareWriter(model, writer, request);
			buildPdfMetadata(model, document, request);
			addMetaData(document);
			writer.setEncryption(USER_PASS.getBytes(), null, PdfWriter.ALLOW_PRINTING, PdfWriter.ENCRYPTION_AES_128);
			document.open();
			buildPdfDocument(model, document, writer, request, response);
			document.close();
			response.setContentType("application/pdf");
			response.setHeader("Content-Disposition", "attachment; filename=" + file + ";");
			FileOutputStream fileOut = new FileOutputStream("file");
			fileOut.close();
			file.close();
		}
	}

	protected void prepareWriter(Map<String, Object> model, PdfWriter writer, HttpServletRequest request)
			throws DocumentException {
		writer.setViewerPreferences(getViewerPreferences());
	}

	protected int getViewerPreferences() {
		return PdfWriter.PageLayoutSinglePage;
	}

	protected void buildPdfMetadata(Map<String, Object> model, Document document, HttpServletRequest request) {
	}

	protected abstract void buildPdfDocument(Map<String, Object> model, Document document, PdfWriter writer,
			HttpServletRequest request, HttpServletResponse response) throws Exception;

	public class Background extends PdfPageEventHelper {
		@Override
		public void onEndPage(PdfWriter writer, Document document) {
			int real_pageno = writer.getPageNumber() - 1;

			PdfContentByte canvas = writer.getDirectContentUnder();
			com.itextpdf.text.Rectangle rect = document.getPageSize();
			canvas.setColorFill(real_pageno > 0 ? BaseColor.WHITE : BaseColor.WHITE);
			canvas.rectangle(rect.getLeft(), rect.getBottom(), rect.getWidth(), rect.getHeight());
			canvas.fill();
			Font font = new Font(FontFamily.HELVETICA, 9, Font.NORMAL, GrayColor.GRAYBLACK);

			if (Report_type.contentEquals("genetics")) {
				if (Report_version.equalsIgnoreCase("v1")) {
					if (real_pageno > 1 && PrintStatus.equalsIgnoreCase("inactive") ) {
						ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER,
								new Phrase(String.format("%d", real_pageno - 1), font), 260, 9, 0);
					} else {
						if (real_pageno > 2 && PrintStatus.equalsIgnoreCase("active") && gender.equalsIgnoreCase("male") && real_pageno < 49 ) {
							ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER,
									new Phrase(String.format("%d", real_pageno - 2), font), 260, 9, 0);
						} 
						if (real_pageno > 2 && PrintStatus.equalsIgnoreCase("active") && gender.equalsIgnoreCase("Female") && real_pageno < 50 ) {
							ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER,
									new Phrase(String.format("%d", real_pageno - 2), font), 260, 9, 0);
						}
					}
				} else {
					ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER,
							new Phrase(String.format("%d", real_pageno), font), 510, 9, 0);
				}
			} else {
				if ( PrintStatus.equalsIgnoreCase("inactive")  ) {
				ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER,
						new Phrase(String.format("%d", real_pageno - 1), font), 260, 9, 0);
				}else {
					if ( PrintStatus.equalsIgnoreCase("active")&& real_pageno > 2 && real_pageno < 8) {
						ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER,
								new Phrase(String.format("%d", real_pageno - 2), font), 260, 9, 0);
						}
				}
				
			}
		}
	}

	private static void addMetaData(Document document) {
		document.addTitle("Genetic Report");
		document.addSubject("Genetic Report");
		document.addAuthor("Indus Health Plus");
		document.addCreator("Indus Health Plus");
	}

	public void onCloseDocument(PdfWriter writer, Document document) {
		Font font = new Font(FontFamily.HELVETICA, 18, Font.NORMAL, GrayColor.GRAYBLACK);
		ColumnText.showTextAligned(writer.getDirectContent(), Element.ALIGN_RIGHT,new Phrase(String.format("%d", writer.getPageNumber()), font), 2, 4, 0);
	}
}