/*package com.indus.source.export;

import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.servlet.view.AbstractView;

import com.indus.source.form.GeneticsSkinAndSleepSummaryPojo;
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

public abstract class AbstractITextPdfViewForSkinAndSleep extends AbstractView {

	String PrintStatus = "inactive";
	String gender = "na";
	String Report_type = "genetics";
	String Report_version = "v1";

	public AbstractITextPdfViewForSkinAndSleep() {
		setContentType("application/pdf");
	}

	@Override
	protected void renderMergedOutputModel(Map<String, Object> model, HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		Report_type = "summary";
		PrintStatus = "inactive";

		GeneticsSkinAndSleepSummaryPojo FinalReport = (GeneticsSkinAndSleepSummaryPojo) model
				.get("skinSleepSummaryData");
		String PrintStatus = "inactive";
		if (FinalReport == null) {
			PrintStatus = "active";
			FinalReport = (GeneticsSkinAndSleepSummaryPojo) model.get("skinSleepSummaryData");
			PrintStatus = "active";
		}
		String ehr_id_of_cust = null;
		try {
			if ((FinalReport.getClientEhrId() != null) || !(FinalReport.getClientEhrId().isEmpty())) {
				ehr_id_of_cust = FinalReport.getClientEhrId();
			} else {
				ehr_id_of_cust = "null";
			}
		} catch (Exception e) {
			logger.info(e);
		}
		String Barcode = FinalReport.getClientBarcodeNo();
		String name_of_cust = FinalReport.getClientName();
		name_of_cust = name_of_cust.trim().toUpperCase();
		Date mdDate = new Date();
		SimpleDateFormat mdyFormat = new SimpleDateFormat("MM-dd-yyyy");
		String mdy = mdyFormat.format(mdDate);
		String name_array[] = name_of_cust.split(" ", 2);
		// String USER_PASS = name_array[0].toLowerCase();
		FileOutputStream file = null;
		if (FinalReport.getClientReportType().equalsIgnoreCase("skin"))
			file = new FileOutputStream(new File("D://" + Barcode + "_" + name_of_cust + "_SkinSummary.Pdf"));
		else
			file = new FileOutputStream(new File("D://" + Barcode + "_" + name_of_cust + "_SleepSummary.Pdf"));
		com.itextpdf.text.Rectangle pagesize = new com.itextpdf.text.Rectangle(540, 760);
		Document document = new Document(pagesize);
		PdfWriter writer = PdfWriter.getInstance(document, file);
		Background event = new Background();
		writer.setPageEvent(event);
		prepareWriter(model, writer, request);
		buildPdfMetadata(model, document, request);
		addMetaData(document);
		writer.setEncryption(null, null, PdfWriter.ALLOW_PRINTING, PdfWriter.ENCRYPTION_AES_128);
		document.open();
		buildPdfDocument(model, document, writer, request, response);
		document.close();
		response.setContentType("application/pdf");
		response.setHeader("Content-Disposition", "attachment; filename=" + file + ";");
		FileOutputStream fileOut = new FileOutputStream("file");
		fileOut.close();
		file.close();
	}

	@Override
	protected boolean generatesDownloadContent() {
		return true;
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

			if (PrintStatus.equalsIgnoreCase("inactive")) {
				ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER,
						new Phrase(String.format("%d", real_pageno - 1), font), 260, 9, 0);
			} else {
				if (PrintStatus.equalsIgnoreCase("active") && real_pageno > 2 && real_pageno < 8) {
					ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER,
							new Phrase(String.format("%d", real_pageno - 2), font), 260, 9, 0);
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
		ColumnText.showTextAligned(writer.getDirectContent(), Element.ALIGN_RIGHT,
				new Phrase(String.format("%d", writer.getPageNumber()), font), 2, 4, 0);
	}

}
*/



package com.indus.source.export;

import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.servlet.view.AbstractView;

import com.indus.source.form.GeneticsSkinAndSleepSummaryPojo;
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

public abstract class AbstractITextPdfViewForSkinAndSleep extends AbstractView {

	String PrintStatus = "inactive";
	String gender = "na";
	String Report_type = "genetics";
	String Report_version = "v1";

	public AbstractITextPdfViewForSkinAndSleep() {
		setContentType("application/pdf");
	}

	@Override
	protected void renderMergedOutputModel(Map<String, Object> model, HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		Report_type = "summary";
		PrintStatus = "inactive";

		// GET FINAL REPORT FROM MODEL
		GeneticsSkinAndSleepSummaryPojo FinalReport =
				(GeneticsSkinAndSleepSummaryPojo) model.get("skinSleepSummaryData");

		// ---- SAFETY CHECK ----
		if (FinalReport == null) {
			throw new RuntimeException("skinSleepSummaryData is NULL in model. Cannot generate PDF.");
		}

		// -------------------------------
		//  SAFE EHR ID CHECK
		// -------------------------------
		String ehr_id_of_cust = "null";
		try {
			String ehr = FinalReport.getClientEhrId();
			if (ehr != null && !ehr.isEmpty()) {
				ehr_id_of_cust = ehr;
			}
		} catch (Exception e) {
			logger.info(e);
		}

		// -------------------------------
		//  BASIC DATA
		// -------------------------------
		String Barcode = FinalReport.getClientBarcodeNo() == null ? "NA" : FinalReport.getClientBarcodeNo();
		String name_of_cust = FinalReport.getClientName() == null ? "CLIENT" : FinalReport.getClientName();
		name_of_cust = name_of_cust.trim().toUpperCase();

		String reportType = FinalReport.getClientReportType();
		if (reportType == null) reportType = "";

		// -------------------------------
		//  PDF FILE PATH CREATION
		// -------------------------------
		String outputFileName;

		if ("skin".equalsIgnoreCase(reportType))
			outputFileName = "D://" + Barcode + "_" + name_of_cust + "_SkinSummary.pdf";
		else
			outputFileName = "D://" + Barcode + "_" + name_of_cust + "_SleepSummary.pdf";

		FileOutputStream file = new FileOutputStream(new File(outputFileName));

		// -------------------------------
		//  PREPARE DOCUMENT
		// -------------------------------
		com.itextpdf.text.Rectangle pagesize = new com.itextpdf.text.Rectangle(540, 760);
		Document document = new Document(pagesize);

		PdfWriter writer = PdfWriter.getInstance(document, file);
		writer.setPageEvent(new Background());

		addMetaData(document);
		document.open();

		// BUILD CONTENT
		buildPdfDocument(model, document, writer, request, response);

		document.close();
		file.close();

		// -------------------------------
		//  SEND PDF IN RESPONSE
		// -------------------------------
		response.setContentType("application/pdf");
		response.setHeader("Content-Disposition", "attachment; filename=" + new File(outputFileName).getName());
	}

	@Override
	protected boolean generatesDownloadContent() {
		return true;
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

	// ===============================
	// HEADER/FOOTER EVENT HANDLER
	// ===============================
	public class Background extends PdfPageEventHelper {
		@Override
		public void onEndPage(PdfWriter writer, Document document) {

			int real_pageno = writer.getPageNumber() - 1;

			PdfContentByte canvas = writer.getDirectContentUnder();
			com.itextpdf.text.Rectangle rect = document.getPageSize();

			canvas.setColorFill(BaseColor.WHITE);
			canvas.rectangle(rect.getLeft(), rect.getBottom(), rect.getWidth(), rect.getHeight());
			canvas.fill();

			Font font = new Font(FontFamily.HELVETICA, 9, Font.NORMAL, GrayColor.GRAYBLACK);

			int pageToShow = PrintStatus.equalsIgnoreCase("inactive") ?
					(real_pageno - 1) :
					(real_pageno - 2);

			if (pageToShow > 0) {
				ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER,
						new Phrase(String.valueOf(pageToShow), font), 260, 9, 0);
			}
		}
	}

	private static void addMetaData(Document document) {
		document.addTitle("Genetic Report");
		document.addSubject("Genetic Report");
		document.addAuthor("Indus Health Plus");
		document.addCreator("Indus Health Plus");
	}
}
