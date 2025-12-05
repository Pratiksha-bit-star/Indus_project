
package com.indus.source.export;

import java.io.IOException;
import java.net.MalformedURLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.text.WordUtils;
import org.springframework.security.core.context.SecurityContextHolder;

import com.indus.security.CRMUser;
import com.indus.source.form.MEDNAwiseSumaryReportPojo;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.ColumnText;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfGState;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPCellEvent;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfTemplate;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.draw.LineSeparator;

public class MednawiseSummaryReportCustmization extends AbstractITextPdfViewForMed implements PdfPCellEvent {

	String healthpopulationimage = "C:/Genetics_IMAGES/greendoll.jpg";
	Font fontoftable = new Font(FontFamily.HELVETICA, 10.0f, Font.NORMAL, BaseColor.BLACK);
	Font fontofsecondpage = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED,
			11);
	Font termsfont = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 7);
	Font fontoftableboldheader = new Font(FontFamily.HELVETICA, 11.0f, Font.BOLD, BaseColor.BLACK);
	Font fontoftablebold = new Font(FontFamily.HELVETICA, 12.0f, Font.BOLD, BaseColor.BLACK);
	Font calibriregulartableoutcome = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 10);
	Font calibriregulartableoutcomebold = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 10);
	Font calibrifonttablelight = FontFactory.getFont("C:/Windows/Fonts/Calibri Light.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 8);
	Font calibrifonttablebold = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 8);
	Font fontofsecondpagebold = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 11);
	Font calibrifonttablelightsmall = FontFactory.getFont("C:/Windows/Fonts/Calibri Light.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 1);

	@SuppressWarnings("unchecked")
	@Override
	protected void buildPdfDocument(Map<String, Object> model, Document document, PdfWriter writer,
			HttpServletRequest request, HttpServletResponse response) throws Exception {

		List<MEDNAwiseSumaryReportPojo> FinalReport = (List<MEDNAwiseSumaryReportPojo>) model.get("MedSummaryData");
		System.out.println("FinalReport : " + FinalReport);

		if (FinalReport == null) {
			PrintStatus = "active";
			FinalReport = (List<MEDNAwiseSumaryReportPojo>) model.get("MedSummaryDataprintable");
		}

		String created_by = null;
		String examine_by = null;
		created_by = FinalReport.get(0).getCREATED_BY();
		if (FinalReport.get(0).getEXAMINE_BY() != null) {
			examine_by = FinalReport.get(0).getEXAMINE_BY();
		} else {
			examine_by = "not_examine";
		}

		String brand = (String) model.get("brand");
		System.out.println("Brand Name: " + brand);

		String header_imgstring;
		switch (brand != null ? brand.toLowerCase() : "") {
		    case "gsi":
		        header_imgstring = "C:/Genetics_IMAGES/Summary/Med_GSI_First_Page.jpg";
		        break;
		    case "novo":
		        header_imgstring = "C:/Genetics_IMAGES/Summary/Med_NOVO_First_Page.jpg";
		        break;
		    case "avisa":
		        header_imgstring = "C:/Genetics_IMAGES/Summary/Med_AVISA_First_Page.jpg";
		        break;
		    default:
		        header_imgstring = "C:/Genetics_IMAGES/Summary/Med_First_Page.jpg"; // fallback
		        break;
		}

		Date date = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");

		document.open();

		// Load and scale brand-specific image
		Image header_img = Image.getInstance(header_imgstring);
		header_img.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), 5);
		header_img.scalePercent(10f);

		LineSeparator separator = new LineSeparator();
		separator.setPercentage(98);
		separator.setLineColor(BaseColor.LIGHT_GRAY);

		// Use the same image as full-page background
		Image img1 = Image.getInstance(header_imgstring);
		img1.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());

		PdfContentByte canvas = writer.getDirectContentUnder();
		img1.setAbsolutePosition(0, 0);

		canvas.saveState();
		PdfGState state = new PdfGState();
		state.setFillOpacity(0.7f);  
		canvas.setGState(state);
		canvas.addImage(img1);       // <- You missed this line
		canvas.restoreState();

		document.add(img1);          // Adds to document content layer (optional if already drawn on canvas)

		
/*		Date date = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		document.open();
		String header_imgstring = "C:/Genetics_IMAGES/Summary/Med_First_Page.jpg";
		Image header_img = Image.getInstance(header_imgstring);
		header_img.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), 5);
		header_img.scalePercent(10f);
		LineSeparator separator = new LineSeparator();
		separator.setPercentage(98);
		separator.setLineColor(BaseColor.LIGHT_GRAY);
		String IMG1 = "C:/Genetics_IMAGES/Summary/Med_First_Page.jpg";
		Image img1 = Image.getInstance(IMG1);
		img1.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
		PdfContentByte canvas = writer.getDirectContentUnder();
		img1.setAbsolutePosition(0, 0);
		canvas.saveState();
		PdfGState state = new PdfGState();
		state.setFillOpacity(0.7f);
		canvas.setGState(state);
		canvas.restoreState();
		document.add(img1);*/
		
		PdfPTable Infotable = new PdfPTable(2);
		Infotable.setSpacingBefore(700);
		Infotable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		PdfPCell cell;
		Paragraph name = new Paragraph("Name:", fontoftable);
		cell = new PdfPCell(name);
		cell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(cell);
		Paragraph nameval = new Paragraph(WordUtils.capitalizeFully(FinalReport.get(0).getBENEFICIARY_NAME().trim()),
				fontoftable);
		cell = new PdfPCell(nameval);
		cell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(cell);
		Paragraph age = new Paragraph("Age:", fontoftable);
		cell = new PdfPCell(age);
		cell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(cell);
		Paragraph ageval = new Paragraph(Integer.toString(FinalReport.get(0).getAGE()), fontoftable);
		cell = new PdfPCell(ageval);
		cell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(cell);
		Paragraph gender = new Paragraph("Gender:", fontoftable);
		cell = new PdfPCell(gender);
		cell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(cell);
		Paragraph genderval = new Paragraph(FinalReport.get(0).getSEX(), fontoftable);
		cell = new PdfPCell(genderval);
		cell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(cell);
		Paragraph benf = new Paragraph("Beneficiary ID:", fontoftable);
		cell = new PdfPCell(benf);
		cell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(cell);
		String Beneficary_Id = FinalReport.get(0).getBENEFICIARY_ID().trim();
		Paragraph barval = new Paragraph(Beneficary_Id, fontoftable);
		cell = new PdfPCell(barval);
		cell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(cell);
		Paragraph dates = new Paragraph("Date:", fontoftable);
		cell = new PdfPCell(dates);
		cell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(cell);
		Paragraph datesval = new Paragraph(formatter.format(date), fontoftable);
		cell = new PdfPCell(datesval);
		cell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(cell);
		Infotable.setTotalWidth(200f);
		Infotable.writeSelectedRows(0, 5, 0, -1, 300, 110, writer.getDirectContent());
		document.setMargins(45f, 45f, 35f, 18f);
		document.newPage();
		Font fontofsecondpage = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 11);

		/*Font fontofsecondpagebold = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 11);*/

		Paragraph medicalSurgicalheading = new Paragraph("Present Medical & Surgical History :", fontoftableboldheader);
		medicalSurgicalheading.setAlignment(Element.ALIGN_LEFT);
		medicalSurgicalheading.setSpacingAfter(5);
		medicalSurgicalheading.setSpacingBefore(10);
		medicalSurgicalheading.setAlignment(Element.ALIGN_JUSTIFIED);
		document.add(medicalSurgicalheading);
		Paragraph paragraph = new Paragraph(FinalReport.get(0).getMEDICAL_SURGICAL_HISTORY(), fontofsecondpage);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setSpacingAfter(8);
		paragraph.setLeading(15);
		document.add(paragraph);
		document.add(new Paragraph("\n"));
		Paragraph Present_Medications = new Paragraph("Present Medications :", fontoftableboldheader);
		Present_Medications.setAlignment(Element.ALIGN_LEFT);
		Present_Medications.setSpacingAfter(8);
		Present_Medications.setSpacingBefore(10);
		Present_Medications.setAlignment(Element.ALIGN_JUSTIFIED);
		document.add(Present_Medications);

		PdfPTable presentMedications = new PdfPTable(2);
		presentMedications.setWidths(new float[] { 4.5f, 4.5f });
		presentMedications.getDefaultCell().setBorderColor(BaseColor.WHITE);
		presentMedications.setHeaderRows(1);
		presentMedications.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		presentMedications.getDefaultCell().setBorderWidth(0f);
		presentMedications.getDefaultCell().setFixedHeight(61);
		presentMedications.setWidthPercentage(100);
		String[] fitness_gene_header = new String[] { "TRADE NAME", "GENERIC NAME" };
		presentMedications.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		presentMedications.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
		presentMedications.setSplitLate(false);
		for (String columnfitness_gene_header : fitness_gene_header) {
			PdfPCell fitness_gene_headerCell = new PdfPCell();
			fitness_gene_headerCell = new PdfPCell(new Phrase(columnfitness_gene_header, calibriregulartableoutcomebold));
			fitness_gene_headerCell.setBackgroundColor(new BaseColor(8, 186, 187));
			fitness_gene_headerCell.setBorderColor(new BaseColor(72, 69, 67));
			fitness_gene_headerCell.setBorderColorBottom(new BaseColor(255, 252, 243));
			fitness_gene_headerCell.setBorderColor(BaseColor.WHITE);
			fitness_gene_headerCell.setBorderWidth(1f);
			fitness_gene_headerCell.setFixedHeight(35);
			fitness_gene_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			fitness_gene_headerCell.setPaddingTop(8);
			presentMedications.addCell(fitness_gene_headerCell);
		}
		for (MEDNAwiseSumaryReportPojo patient : FinalReport) {
			PdfPCell fitness_gene_cell = new PdfPCell();
			if (patient.getTRADE_NAME() != null) {
				fitness_gene_cell = new PdfPCell(new Phrase(patient.getTRADE_NAME(), calibriregulartableoutcome));
				fitness_gene_cell.setBackgroundColor(new BaseColor(230, 230, 230));
				
				fitness_gene_cell.setBorderColor(new BaseColor(255, 255, 255));
				fitness_gene_cell.setPadding(5f);
				fitness_gene_cell.setBorderWidth(1f);
				presentMedications.addCell(fitness_gene_cell);
				fitness_gene_cell = new PdfPCell(new Phrase(patient.getGENERIC_NAME(), calibriregulartableoutcome));
				fitness_gene_cell.setBackgroundColor(new BaseColor(230, 230, 230));
				
				fitness_gene_cell.setBorderColor(new BaseColor(255, 255, 255));
				fitness_gene_cell.setBorderWidth(1f);
				fitness_gene_cell.setPadding(5f);
				presentMedications.addCell(fitness_gene_cell);
			}
		}
		document.add(presentMedications);

		document.add(new Paragraph("\n"));

		Paragraph counselingNotesHeading = new Paragraph("Genetic Counseling notes :", fontoftableboldheader);
		counselingNotesHeading.setAlignment(Element.ALIGN_LEFT);
		counselingNotesHeading.setSpacingAfter(2);
		counselingNotesHeading.setSpacingBefore(10);
		counselingNotesHeading.setAlignment(Element.ALIGN_JUSTIFIED);
		document.add(counselingNotesHeading);
		Paragraph paragraph1 = new Paragraph(FinalReport.get(0).getGENETIC_COUNSELING_NOTES(), fontofsecondpage);
		paragraph1.setAlignment(Element.ALIGN_LEFT);
		paragraph1.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph1.setSpacingAfter(8);
		paragraph1.setLeading(15);
		document.add(paragraph1);

		Font font1 = new Font(FontFamily.TIMES_ROMAN, 10, Font.BOLD);
		document.add(new Paragraph("\n"));
		Paragraph paragraph2 = new Paragraph();
		paragraph2.add(new Chunk("Note : ", font1));
		paragraph2.add(new Chunk(
				"You are strictly advised not to make any changes in present or future medical treatment on your own. All the recommendations given in your MEDNAwise report are to be followed only after discussion with your treating physician",
				new Font(FontFamily.TIMES_ROMAN, 10, Font.ITALIC)));
		paragraph2.setAlignment(Element.ALIGN_LEFT);
		paragraph2.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph2.setSpacingAfter(8);
		paragraph2.setLeading(15);
		document.add(paragraph2);

		String sign1_imgstr = "C:/Genetics_IMAGES/Summary/" + created_by + ".jpg";
		Image sign1_img = Image.getInstance(sign1_imgstr);
		sign1_img.scaleToFit(250, 120);
		String sign2_imgstr = "C:/Genetics_IMAGES/Summary/" + examine_by + ".jpg";
		Image sign2_img = Image.getInstance(sign2_imgstr);
		sign2_img.scaleToFit(250, 120);
		PdfPTable signtable = new PdfPTable(1);
		signtable.setWidthPercentage(100);
		PdfPCell cellsign = new PdfPCell();
		Paragraph signp = new Paragraph();
		signp.add(new Chunk(sign1_img, 0, 0, true));
		signp.add(new Chunk(sign2_img, 130, 0, true));
		cellsign = new PdfPCell();
		cellsign.addElement(signp);
		cellsign.setBorderColor(BaseColor.WHITE);
		signtable.addCell(cellsign);
		document.add(signtable);

		document.newPage();
		Paragraph discliaerword = new Paragraph("Disclaimer:", fontoftableboldheader);
		discliaerword.setAlignment(Element.ALIGN_LEFT);
		discliaerword.setSpacingAfter(2);
		discliaerword.setSpacingBefore(10);
		discliaerword.setAlignment(Element.ALIGN_JUSTIFIED);
		document.add(discliaerword);
		document.add(new Paragraph("\n"));
		Paragraph discliamerpara = new Paragraph(
				"Indus Health Plus intends that the test result present in this report will be helpful for healthcare professionals to assist them in prescribing suitable dosage and drugs to the patients. This pharmacogenetic testing was done after taking written informed consent from the client. The drug response information provided in this report is based on the genotype of the individuals and the recommendations given are referred from standard international pharmacogenetics organizations and databases like CPIC, PharmGKB and DPWG. Please note that genetics is only one part of the picture guiding any individual's response to drugs. Also, the understanding of genetic information is rapidly evolving and at any given time. Indus Health Plus can only comprehend a part of the picture and role of genetics in that. The current Interpretation of variants and recommendations given in this report are based on the knowledge and information available at the time of reporting. Based on further research on the association between genetic variants and drug response for the drug-gene pair reported here, the recommendations or the inferences drawn may or may not change in future. MEDNAwise reports about possible drug response solely on the basis of the individual's genotype assayed here. Indus Health Plus does not rule out the possibility that an individual’s drug responses could be different from the MEDNAwise report, as drug response also depends on other factors like age, gender, co-morbid conditions and other medications being taken together. MEDNAwise shouldn’t be considered as a prescription or treatment procedure and can’t be used for diagnosis of any medical condition. No part of Indus Health Plus Services including but not limited to the reports, instructions call, genetic counselling call are intended as a substitute for, nor does it replace, professional medical advice, diagnosis, or treatment. Indus Health Plus strictly advises its customers not to change the drug or dosage without the right prescription or physician consultation. This test was performed at a laboratory that follows standard genetic testing procedures and has good laboratory practices in place to protect against technical and operational problems. However, a few issues may still occur. Indus Health Plus shall not be responsible for the loss of your samples or any information, due to malfunction or destruction of data servers or other catastrophic events beyond our control. Also, in very few cases, genetic test results may have some errors, because of certain unknown or unforeseeable reasons. Indus Health Plus shall not be responsible for potentially misleading, or even wrong result of any testing if such could not be recognized by us in advance. To the maximum extent permitted by applicable law, the services of Indus Health Plus are provided without warranties of any kind, whether express or implied, including, but not limited to, implied warranties of merchantability, fitness for a purpose, or non-infringement.",
				calibrifonttablelight);
		discliamerpara.setAlignment(Element.ALIGN_LEFT);
		discliamerpara.setSpacingAfter(10);
		discliamerpara.setAlignment(Element.ALIGN_JUSTIFIED);
		document.add(discliamerpara);

		document.newPage();
		
		String lastimgPath;
		switch (brand != null ? brand.toLowerCase() : "") {
		    case "gsi":
		        lastimgPath = "C:/Genetics_IMAGES/Summary/Med_GSI_Last_Page.jpg";
		        break;
		    case "novo":
		        lastimgPath = "C:/Genetics_IMAGES/Summary/Med_NOVO_Last_Page.jpg";
		        break;
		    case "avisa":
		        lastimgPath = "C:/Genetics_IMAGES/Summary/Med_AVISA_Last_Page.jpg";
		        break;
		    default:
		        lastimgPath = "C:/Genetics_IMAGES/Summary/Med_Last_Page.jpg"; // fallback
		        break;
		}

		Image thanksimg = Image.getInstance(lastimgPath);
		thanksimg.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
		thanksimg.setAbsolutePosition(0, 0);
		document.add(thanksimg);

		document.close();
		
		
		
		/*String lastimg = "C:/Genetics_IMAGES/Summary/Med_Last_Page.jpg";
		Image thanksimg = Image.getInstance(lastimg);
		thanksimg.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
		thanksimg.setAbsolutePosition(0, 0);
		document.add(thanksimg);

		document.close();*/

	}

	public void cellLayout(PdfPCell cell, com.itextpdf.text.Rectangle position, PdfContentByte[] canvases) {
		try {
			Image healthpopulationimages;
			try {
				healthpopulationimages = Image.getInstance(healthpopulationimage);
				PdfContentByte cb = canvases[PdfPTable.BACKGROUNDCANVAS];
				healthpopulationimages.scaleAbsolute(10, 10);
				healthpopulationimages.setAbsolutePosition(0, 0);
				cb.addImage(healthpopulationimages);
			} catch (MalformedURLException e) {
				e.printStackTrace();
			} catch (IOException e) {

				e.printStackTrace();
			}
		} catch (DocumentException e) {
			throw new ExceptionConverter(e);
		}
	}

	public Image getWatermarkedImage(PdfContentByte cb, Image img, String watermark) throws DocumentException {
		float width = img.getScaledWidth();
		float height = img.getScaledHeight();
		width = (float) 30.0;
		height = (float) 60.0;
		PdfTemplate template = cb.createTemplate(width, height);
		template.addImage(img, width, 0, 0, height, 0, 0);
		ColumnText.showTextAligned(template, Element.ALIGN_TOP, new Phrase(watermark, fontoftable), width / 2,
				height / 2, 30);
		return Image.getInstance(template);
	}

}
