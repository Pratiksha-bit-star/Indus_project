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

import com.indus.source.form.MEDNAwiseSumaryReportPojo;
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

public abstract class AbstractITextPdfViewForMed extends AbstractView{
	
	String PrintStatus = "inactive";
	String gender = "na";
	String Report_type = "mednawise";
	
	public AbstractITextPdfViewForMed() {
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
	   
	   System.out.println("abstract file");
	   
	   List<MEDNAwiseSumaryReportPojo> patientDatalist = null;
		try {
			patientDatalist = (List<MEDNAwiseSumaryReportPojo>) model.get("MedSummaryData");
			System.out.println("patientDatalist : "+patientDatalist);
		}catch (Exception e) {
			logger.info("Exception while converting data" + e);
			e.printStackTrace();
		}
		if (patientDatalist == null) {
			patientDatalist = (List<MEDNAwiseSumaryReportPojo>) model.get("MedSummaryDataprintable");
			if (patientDatalist != null) {
				PrintStatus = "active";
				gender = patientDatalist.get(0).getSEX();
			}
		}
		
		if(patientDatalist != null) {
			
			Report_type = "summary";
			PrintStatus = "inactive";
			List<MEDNAwiseSumaryReportPojo> FinalReport = null;
			FinalReport = (List<MEDNAwiseSumaryReportPojo>) model.get("MedSummaryData");
			if (FinalReport == null) {
				FinalReport = (List<MEDNAwiseSumaryReportPojo>) model.get("MedSummaryDataprintable");
				PrintStatus = "active";
			}
			String ehr_id_of_cust = null;
			try {
				if ((FinalReport.get(0).getEHR_ID() != null) || !(FinalReport.get(0).getEHR_ID().isEmpty())) {
					ehr_id_of_cust = FinalReport.get(0).getEHR_ID();
				} else {
					ehr_id_of_cust = "null";
				}
			} catch (Exception e) {
				logger.info(e);
			}
			String Barcode = FinalReport.get(0).getBARCODE_ID();
			String name_of_cust = FinalReport.get(0).getBENEFICIARY_NAME();
			name_of_cust = name_of_cust.trim().toUpperCase();
			Date mdDate = new Date();
			SimpleDateFormat mdyFormat = new SimpleDateFormat("MM-dd-yyyy");
			String mdy = mdyFormat.format(mdDate);
			String name_array[] = name_of_cust.split(" ", 2);
			String USER_PASS = name_array[0].toLowerCase();
			FileOutputStream file = new FileOutputStream(
				//	new File("D://" + Barcode + "_" + name_of_cust + "_Summary.Pdf"));
			new File("D://" + Barcode + "_" + name_of_cust + "_MedSummary.Pdf"));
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

		}
	}
	
	private static void addMetaData(Document document) {
		document.addTitle("Mednawise Report");
		document.addSubject("Mednawise Report");
		document.addAuthor("Indus Health Plus");
		document.addCreator("Indus Health Plus");
	}

	public void onCloseDocument(PdfWriter writer, Document document) {
		Font font = new Font(FontFamily.HELVETICA, 18, Font.NORMAL, GrayColor.GRAYBLACK);
		ColumnText.showTextAligned(writer.getDirectContent(), Element.ALIGN_RIGHT,new Phrase(String.format("%d", writer.getPageNumber()), font), 2, 4, 0);
	}

}
