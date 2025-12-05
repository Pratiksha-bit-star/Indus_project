package com.indus.source.export;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.text.WordUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import com.indus.constant.SftpLogger;
import com.indus.source.form.GeneReportDataPojo;
import com.indus.source.form.GeneReportDataPojoComparatoer;
import com.indus.source.service.GeneticService;
import com.itextpdf.text.Anchor;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.ColumnText;
import com.itextpdf.text.pdf.GrayColor;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfGState;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPCellEvent;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.draw.LineSeparator;
import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.SftpATTRS;

@Configuration
@ComponentScan({ "com.indus.controller" })
@EnableScheduling
// @RequestMapping("/Genetics/getGeneticsReport.htm")
public class CronBulkProcessForWellness_AquaLab_Factor_Y extends AbstractITextPdfView implements PdfPCellEvent {

	@Autowired
	private GeneticService geneticService;
	String your_risk_img = null;
	File fileval;

	private PdfPCell getCell(String text, Font font) {
		PdfPCell cell = new PdfPCell(new Paragraph(text, font));
		cell.setBorder(PdfPCell.NO_BORDER);
		cell.setPadding(5f);
		cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		return cell;
	}

	@Scheduled(cron = "0 04 11 ? * *")
	public void ScheduledBulkProvessing() {
		String version_type = "v2.3";
		List<GeneReportDataPojo> ReportData = geneticService.getAllBarcodeForBulkReportOfAquaLab(version_type,
				"English");
		for (GeneReportDataPojo barcodelistobj : ReportData) {
			String barcodeno = barcodelistobj.getBARCODE();

			if (barcodelistobj.getBARCODE() != null && barcodelistobj.getSTATUS() != null) {

				List<GeneReportDataPojo> ListOfGeneNutriReportDataPojo = geneticService
						.getListOfGenNutriReportDataForAquaLab(barcodeno, "English",
								barcodelistobj.getREPORT_VERSION());
				@SuppressWarnings({ "unchecked", "rawtypes" })
				List<GeneReportDataPojo> SemiFinalReport = new ArrayList(ListOfGeneNutriReportDataPojo);
				/// SemiFinalReport.addAll(ListOfGeneNutriReportDataPojo);
				Collections.sort(SemiFinalReport, new GeneReportDataPojoComparatoer());
				List<GeneReportDataPojo> patientDatalist = (List<GeneReportDataPojo>) SemiFinalReport;
				List<GeneReportDataPojo> FoodSources = geneticService.getListOfFoodSourcesDataForGlobal("English",
						"v2.3");
				List<GeneReportDataPojo> Glossary = geneticService.getListOfListOfGlossaryForGlobal("English", "v2.3");
				List<GeneReportDataPojo> HindiRef = geneticService.getListOfHindiRefForGlobal("English", "v2.3");
				Map<String, List<GeneReportDataPojo>> version2data = new HashMap<String, List<GeneReportDataPojo>>();
				version2data.put("dynamicdata", patientDatalist);
				version2data.put("foodsource", FoodSources);
				version2data.put("glossary", Glossary);
				version2data.put("hindiRef", HindiRef);

				String Barcode = patientDatalist.get(0).getBARCODE();
				String Name = patientDatalist.get(0).getNAME();
				FileOutputStream file = null;
				try {
					fileval = new File("D://AQUALAB//v2.3//" + Barcode + "_" + Name + ".Pdf");
					file = new FileOutputStream(fileval);
					com.itextpdf.text.Rectangle pagesize = new com.itextpdf.text.Rectangle(540, 760);
					Document document = new Document(pagesize);
					PdfWriter writer = PdfWriter.getInstance(document, file);
					Name = Name.trim().toUpperCase();
					String name_array[] = Name.split(" ", 2);
					//String USER_PASS = "indus";
					/*String USER_PASS = barcodeno.toLowerCase();
					System.out.println("USER_PASS="+USER_PASS);
					writer.setEncryption(USER_PASS.getBytes(), null, PdfWriter.ALLOW_PRINTING,
							PdfWriter.ENCRYPTION_AES_128);*/
					Background event = new Background() {

						public void onEndPage(PdfWriter writer, Document document) {
							int real_pageno = writer.getPageNumber() - 1;
							PdfContentByte canvas = writer.getDirectContentUnder();
							com.itextpdf.text.Rectangle rect = document.getPageSize();
							canvas.setColorFill(real_pageno > 0 ? BaseColor.WHITE : BaseColor.WHITE);
							canvas.rectangle(rect.getLeft(), rect.getBottom(), rect.getWidth(), rect.getHeight());
							canvas.fill();
							Font font = new Font(FontFamily.HELVETICA, 9, Font.NORMAL, GrayColor.GRAYBLACK);
							if (real_pageno > 0) {
								ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER,
										new Phrase(String.format("%d", real_pageno), font), 510, 9, 0);
							}

						}

					};
					writer.setPageEvent(event);
					writer.setViewerPreferences(getViewerPreferences());
					document.addTitle("Genetic Report");
					document.addSubject("Genetic Report");
					document.addAuthor("Indus Health Plus");
					document.addCreator("Indus Health Plus");
					document.open();
					Font boldFontofTable = new Font(FontFamily.HELVETICA, 9.0f, Font.BOLD, BaseColor.BLACK);
					Font fontoftableboldheader = new Font(FontFamily.HELVETICA, 11.0f, Font.BOLD, BaseColor.BLACK);
					Font Pageboldheader = new Font(FontFamily.HELVETICA, 15.0f, Font.BOLD, BaseColor.BLACK);
					Font calibrifonttablelight = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 9);
					Font fontoftable = new Font(FontFamily.HELVETICA, 9.0f, Font.NORMAL, BaseColor.BLACK);
					Font phe_font_BLACK = new Font(FontFamily.HELVETICA, 9, Font.BOLD, BaseColor.BLACK);
					Font phe_font_WHITE = new Font(FontFamily.HELVETICA, 11, Font.BOLD, BaseColor.WHITE);
					Font fontofsecondpage = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H,
							BaseFont.EMBEDDED, 10);
					Font result = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf", BaseFont.IDENTITY_H,
							BaseFont.EMBEDDED, 13);
					Font calibriregulartableoutcome = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 10);
					Font calibriregulartableoutcomebold = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 10);
					Font calibriregulartableblack = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 9, 0, BaseColor.BLACK);
					Font fontofsecondpagebold = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 12);
					Font fontofsecondpageRed = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf", BaseFont.IDENTITY_H,
							BaseFont.EMBEDDED, 10, 0, new BaseColor(243, 67, 54));
					Font fontofsecondpageOrange = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 10, 0, new BaseColor(245, 134, 52));
					Font fontofsecondpageGreen = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 10, 0, new BaseColor(0, 168, 89));
					Font fontofsecondpageGray = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 10, 0, new BaseColor(77, 77, 77));
					Font resultRed = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf", BaseFont.IDENTITY_H,
							BaseFont.EMBEDDED, 13, 0, new BaseColor(243, 67, 54));
					Font resultOrange = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf", BaseFont.IDENTITY_H,
							BaseFont.EMBEDDED, 13, 0, new BaseColor(245, 134, 52));
					Font resultGreen = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf", BaseFont.IDENTITY_H,
							BaseFont.EMBEDDED, 13, 0, new BaseColor(0, 168, 89));
					Font resultGray = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf", BaseFont.IDENTITY_H,
							BaseFont.EMBEDDED, 13, 0, new BaseColor(77, 77, 77));
					String red_arrow_img = "C:/Genetics_IMAGES/v2/red-arrow.png";
					Image red_arrow = Image.getInstance(red_arrow_img);
					String med_arrow_img = "C:/Genetics_IMAGES/v2/orange_arrow.png";
					Image med_arrow = Image.getInstance(med_arrow_img);
					String low_arrow_img = "C:/Genetics_IMAGES/v2/green_arrow.png";
					Image low_arrow = Image.getInstance(low_arrow_img);
					String typ_arrow_img = "C:/Genetics_IMAGES/v2/Gray.png";
					Image typ_arrow = Image.getInstance(typ_arrow_img);
					Font und = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, BaseColor.BLACK);

					String your_risk_img = null;
					int page_count = 0;

					List<GeneReportDataPojo> patienthealthDatalist11 = new ArrayList<GeneReportDataPojo>();
					List<GeneReportDataPojo> patienthealthDatalist12 = new ArrayList<GeneReportDataPojo>();
					List<GeneReportDataPojo> patienthealthDatalist14 = new ArrayList<GeneReportDataPojo>();
					List<GeneReportDataPojo> patienthealthDatalist15 = new ArrayList<GeneReportDataPojo>();
					List<GeneReportDataPojo> Fd0 = new ArrayList<GeneReportDataPojo>();
					List<GeneReportDataPojo> Fd1 = new ArrayList<GeneReportDataPojo>();
					List<GeneReportDataPojo> Fd2 = new ArrayList<GeneReportDataPojo>();
					List<GeneReportDataPojo> Fd3 = new ArrayList<GeneReportDataPojo>();
					List<GeneReportDataPojo> Fd4 = new ArrayList<GeneReportDataPojo>();
					List<GeneReportDataPojo> Fd5 = new ArrayList<GeneReportDataPojo>();
					List<GeneReportDataPojo> Fd6 = new ArrayList<GeneReportDataPojo>();
					List<GeneReportDataPojo> Fd7 = new ArrayList<GeneReportDataPojo>();
					List<GeneReportDataPojo> Fd8 = new ArrayList<GeneReportDataPojo>();
					List<GeneReportDataPojo> Fd9 = new ArrayList<GeneReportDataPojo>();
					List<GeneReportDataPojo> Fd10 = new ArrayList<GeneReportDataPojo>();
					List<GeneReportDataPojo> Fd11 = new ArrayList<GeneReportDataPojo>();
					List<GeneReportDataPojo> Fd12 = new ArrayList<GeneReportDataPojo>();
					Date date = new Date();
					SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy");
					String header_imgstring = "C:/Genetics_IMAGES/b2b/AQUALAB/Aqua_Lab_Factor_Y.jpg";
					Image header_img = Image.getInstance(header_imgstring);
					header_img.scaleToFit(
							document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), 5);
					header_img.scalePercent(10f);
					LineSeparator separator = new LineSeparator();
					separator.setPercentage(98);
					separator.setLineColor(BaseColor.LIGHT_GRAY);
					String IMG1 = "C:/Genetics_IMAGES/b2b/AQUALAB/Aqua_Lab_Factor_Y.jpg";
					/*
					 * Image img1 = Image.getInstance(IMG1);
					 * img1.scaleToFit(document.getPageSize().getWidth(),
					 * document.getPageSize().getHeight()); PdfContentByte canvas =
					 * writer.getDirectContentUnder(); img1.setAbsolutePosition(0, 0);
					 * canvas.saveState(); PdfGState state = new PdfGState();
					 * state.setFillOpacity(0.7f); canvas.setGState(state); canvas.restoreState();
					 * document.add(img1); PdfPTable Infotable = new PdfPTable(2);
					 * Infotable.setSpacingBefore(700);
					 * Infotable.getDefaultCell().setBorder(PdfPCell.NO_BORDER); PdfPCell cell;
					 * Paragraph name = new Paragraph("Name:", fontoftable); cell = new
					 * PdfPCell(name); cell.setBorder(PdfPCell.NO_BORDER); Infotable.addCell(cell);
					 * Paragraph nameval = new Paragraph(
					 * WordUtils.capitalizeFully(patientDatalist.get(0).getNAME().trim()),
					 * fontoftable); // Paragraph nameval = new Paragraph("LastName //
					 * FirstName",fontoftable); cell = new PdfPCell(nameval);
					 * cell.setBorder(PdfPCell.NO_BORDER); Infotable.addCell(cell);
					 */
					/*
					 * Image img1 = Image.getInstance(IMG1);
					 * img1.scaleToFit(document.getPageSize().getWidth(),
					 * document.getPageSize().getHeight()); PdfContentByte canvas =
					 * writer.getDirectContentUnder(); img1.setAbsolutePosition(0, 0);
					 * canvas.saveState(); PdfGState state = new PdfGState();
					 * state.setFillOpacity(0.7f); canvas.setGState(state); canvas.restoreState();
					 * document.add(img1);
					 * 
					 * PdfPTable Infotable = new PdfPTable(4); Infotable.setSpacingBefore(700);
					 * Infotable.setWidthPercentage(80);
					 * Infotable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					 * 
					 * PdfPCell cell;
					 * 
					 * cell = new PdfPCell(new Paragraph("Name", fontoftable));
					 * cell.setBorder(PdfPCell.NO_BORDER); cell.setColspan(4); cell.setPadding(5f);
					 * cell.setHorizontalAlignment(Element.ALIGN_LEFT); Infotable.addCell(cell);
					 * 
					 * cell = new PdfPCell(new Paragraph(
					 * WordUtils.capitalizeFully(patientDatalist.get(0).getNAME().trim()),
					 * boldFontofTable)); // Name spans all columns
					 * cell.setBorder(PdfPCell.NO_BORDER); cell.setColspan(4); cell.setPadding(5f);
					 * cell.setHorizontalAlignment(Element.ALIGN_LEFT); Infotable.addCell(cell);
					 * Paragraph age = new Paragraph("Age:", fontoftable); cell = new PdfPCell(age);
					 * cell.setBorder(PdfPCell.NO_BORDER); Infotable.addCell(cell); Paragraph ageval
					 * = new Paragraph(patientDatalist.get(0).getAGE(), fontoftable); cell = new
					 * PdfPCell(ageval); cell.setBorder(PdfPCell.NO_BORDER);
					 * Infotable.addCell(cell); Paragraph gender = new Paragraph("Gender:",
					 * fontoftable); cell = new PdfPCell(gender);
					 * cell.setBorder(PdfPCell.NO_BORDER); Infotable.addCell(cell); Paragraph
					 * genderval = new Paragraph(patientDatalist.get(0).getGENDER(), fontoftable);
					 * cell = new PdfPCell(genderval); cell.setBorder(PdfPCell.NO_BORDER);
					 * Infotable.addCell(cell); Paragraph benf = new Paragraph("Beneficiary ID:",
					 * fontoftable); cell = new PdfPCell(benf); cell.setBorder(PdfPCell.NO_BORDER);
					 * Infotable.addCell(cell); String Beneficary_Id = null; for (GeneReportDataPojo
					 * patient : patientDatalist) { if (patient.getTYPE() != null &&
					 * patient.getTYPE().equalsIgnoreCase("Nutri")) {
					 * 
					 * if (patient.getBENEFICARY_ID() != null &&
					 * !patient.getBENEFICARY_ID().isEmpty()) { Beneficary_Id =
					 * patient.getBENEFICARY_ID().trim(); } else { Beneficary_Id = "null"; } } }
					 * Paragraph barval = new Paragraph(Beneficary_Id, fontoftable); // Paragraph
					 * barval = new Paragraph("-", fontoftable); cell = new PdfPCell(barval);
					 * cell.setBorder(PdfPCell.NO_BORDER); Infotable.addCell(cell); Paragraph dates
					 * = new Paragraph("Date:", fontoftable); cell = new PdfPCell(dates);
					 * cell.setBorder(PdfPCell.NO_BORDER); Infotable.addCell(cell); Paragraph
					 * datesval = new Paragraph(formatter.format(date), fontoftable); cell = new
					 * PdfPCell(datesval); cell.setBorder(PdfPCell.NO_BORDER);
					 * Infotable.addCell(cell); Infotable.setTotalWidth(200f);
					 * Infotable.writeSelectedRows(0, 5, 0, -1, 300, 100,
					 * writer.getDirectContent()); document.setMargins(30f, 30f, 20f, 18f);
					 */

					Image img1 = Image.getInstance(IMG1);
					img1.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
					PdfContentByte canvas = writer.getDirectContentUnder();
					img1.setAbsolutePosition(0, 0);
					canvas.saveState();
					PdfGState state = new PdfGState();
					state.setFillOpacity(0.7f);
					canvas.setGState(state);
					canvas.restoreState();
					document.add(img1);

					PdfPTable Infotable = new PdfPTable(4);
					Infotable.setSpacingBefore(700);
					Infotable.setWidthPercentage(80);
					Infotable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);

					PdfPCell cell;

					cell = new PdfPCell(new Paragraph("Name", fontoftable));
					cell.setBorder(PdfPCell.NO_BORDER);
					cell.setColspan(4);
					cell.setPadding(5f);
					cell.setHorizontalAlignment(Element.ALIGN_LEFT);
					Infotable.addCell(cell);

					cell = new PdfPCell(new Paragraph(
							WordUtils.capitalizeFully(patientDatalist.get(0).getNAME().trim()), boldFontofTable));
					// Name spans all columns
					cell.setBorder(PdfPCell.NO_BORDER);
					cell.setColspan(4);
					cell.setPadding(5f);
					cell.setHorizontalAlignment(Element.ALIGN_LEFT);
					Infotable.addCell(cell);

					Infotable.addCell(getCell("Gender", fontoftable));
					Infotable.addCell(getCell("Age", fontoftable));
					Infotable.addCell(getCell("Sample ID", fontoftable));
					Infotable.addCell(getCell("Date", fontoftable));

					Infotable.addCell(getCell(patientDatalist.get(0).getGENDER(), boldFontofTable));
					Infotable.addCell(getCell(patientDatalist.get(0).getAGE(), boldFontofTable));
					Infotable.addCell(getCell(barcodelistobj.getBARCODE(), boldFontofTable));
					Infotable.addCell(getCell(formatter.format(date), boldFontofTable));

					Infotable.setTotalWidth(500f);
					Infotable.writeSelectedRows(0, -1, 50, 100, writer.getDirectContent());
					document.setMargins(30f, 30f, 20f, 18f);
					
					document.newPage();
					String IMG3 = "C:/Genetics_IMAGES/v2.3/Und.png";
					Image img3 = Image.getInstance(IMG3);
					img3.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(),
							150);
					document.add(img3);
					Paragraph paragraph = null;
					paragraph = new Paragraph(
							"Human health is the result of a complex interaction between Genetics and the Environment (which comprises lifestyle, diet, habits, activity level, stress, exposures etc.). Not only health, almost every human trait has a genetic component. Genetics is thus one of the most critical factors that will determine what will be the color of your eye, which foods you will like, which health conditions you are at risk for and how your body will respond to environmental or behavioral factors like exercise. Your genes, nutrition, and training, together play a vital role in your well-being.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(15);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					// paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph("What is Genetics?", fontofsecondpagebold);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					paragraph = new Paragraph(
							"Genetics is the study of genes, how they work, and how particular traits (such as eye color) are passed from parent to offspring (known as heredity).",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(15);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph("What are Genes?", fontofsecondpagebold);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					/// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					paragraph = new Paragraph(
							"Our body is made up of trillions of cells which are the small units that make up all living things. Inside each cell, there is a nucleus, which contains the genetic information encoded by DNA (deoxyribonucleic acid). Entire DNA is folded into 23 pairs of chromosomes. A gene is segment of DNA molecule present on chromosome that determines your traits and contains the instructions for how, when and where your body makes each of the thousands of proteins. Proteins are essential for life and perform a huge variety of jobs. Each gene is comprises  thousands of combinations of four letters that make up your genetic code: A, T, C, and G. Each gene's code combines these “letters” in various ways, spelling out the “words” that specify which amino acid is needed at every step in the process of making the proteins required for your body to develop and function.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(15);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					paragraph = new Paragraph("What are Genetic Variations?", fontofsecondpagebold);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					paragraph = new Paragraph(
							"Genetic variation is a term used to describe the variation in the DNA sequence. We all share very similar DNA with one another, 99% in fact. But it's the 1% of variations that makes each of us unique. Genetic variation results in different forms of a gene that are called as alleles. We have two alleles at each genetic locus (position on a chromosome), with one allele inherited from each parent. Each pair of alleles represents the genotype at a particular locus.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(3);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					paragraph = new Paragraph(
							"Genetic variation that is present in at least one percent of the healthy population is called as polymorphism. There are many types of genetic variations but Single Nucleotide Polymorphisms (SNPs) are the most important class of genetic variants. In SNPs, one genetic “letters” called nucleotides (A, T, C, or G) may be replaced by another. This single nucleotide change in DNA may lead to altered processes in the body, just like changing one alphabet in a word can completely change its meaning. For example as in the GOAT/COAT example, the meaning completely changes when 'G' is replaced by 'C' though the other three alphabets remain the same in both words. Certain genetic variants are more common in specific populations and therefore people there may have similar traits or certain health conditions or traits are more prevalent in those populations.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(15);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					paragraph = new Paragraph("Are genetic variations always “Bad”?", fontofsecondpagebold);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					paragraph = new Paragraph(
							"Genetic variants should not be thought of as  “good” or “bad,” rather genetic variants are simply the different forms of the same gene. Some genetic variants produce unfavorable effects like increasing the risk of certain health conditions (risk variants) while the others may produce favorable effects like protecting against some health condition (protective variants). Depending upon the genotype (which alleles of the gene is present), an individual can have different genetic tendencies for various traits.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					paragraph.setLeading(14);
					document.add(paragraph);

					document.setMargins(30f, 30f, 20f, 18f);
					document.newPage();
					String IMG4 = "C:/Genetics_IMAGES/v2.3/Und.png";
					Image img4 = Image.getInstance(IMG4);
					img4.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(),
							150);
					document.add(img4);
					paragraph = new Paragraph("What is Factor Y ?", fontofsecondpagebold);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					paragraph = new Paragraph(
							"Factor Y is a direct-to-consumer genetic test which informs about genetic tendencies of your body for various Nutrition and Fitness related parameters. This genetic information is important for making right health and wellness choices. Factor Y is an empowering test that you can do to know ideal diet, fitness routines and overall wellness recommendation. Through Factor Y report, you can know the response that your body may give to nutrients such as fats, carbohydrates, vitamins and minerals, which is a great help when personalizing your diet. Your genes also determine your sport profile, the metabolic and even the overall benefit of the exercise for your body. Based on these results, you can optimize your workouts, discovering what types of exercise your body is best prepared for and in which you have to take special care if you want to avoid certain injuries. Combining your genetic information with the basics of nutrition and fitness is the way forward to achieve your various wellness goals and the  “Factor Y” genetic test report can be your guide and companion in this journey.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(15);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					paragraph = new Paragraph(
							"How is my genetic information decoded to know my genetic risks in Factor Y ?",
							fontofsecondpagebold);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					paragraph = new Paragraph(
							"The key is to know which form of the genes you carry, so that you can come to know about your genetic risks and tendencies for various health conditions and traits. The process of identifying the genotype at various genetic positions is known as genotyping. In test, one or more genetic variants (both risk variants and protective variants) which have been proved to be associated with a trait through published scientific studies are selected and your DNA is genotyped to know which alleles you carry. We use state-of-the-art genetic testing procedures to genotype the DNA extracted from your saliva sample. The lab in which the tests are conducted uses advanced technology and follows the good lab practices. Quality control and quality assurance is performed at each step. The genotype data generated in the lab is further analyzed using a robust bioinformatics pipeline (developed and validated at Aqua Medical Laboratories through expert bioinformatics scientist). Results are inferred based on your genotype at different genes associated with that trait. A genetic test report is then generated in an easy to understand format which serves as a genetic guide for your well-being.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(15);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					paragraph = new Paragraph("What are different sections in my Factor Y report?",
							fontofsecondpagebold);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					Paragraph Com_para = new Paragraph(10);
					Com_para.add(new Chunk(
							"Your Factor Y report gives your genetic results on a total of 44 parameters in 2 sections which includes 31 Nutrition parameters and 13 Fitness parameters. Each of these sections are further subdivided into various sub-categories based on the various body processes these traits are affecting (in Nutrition section; e.g. ”Diet and Weight”). First few pages of this report will give you a ",
							fontofsecondpage));
					Com_para.add(new Chunk("Summary of Results ", fontofsecondpagebold));
					Com_para.add(new Chunk(
							"for all the 44 parameters. Detailed report and recommendations based on your genetic results are then elaborated in subsequent pages of the report.",
							fontofsecondpage));
					Com_para.setSpacingAfter(3);
					// Com_para.setIndentationLeft(25f);
					// Com_para.setIndentationRight(25f);
					Com_para.setLeading(14);
					document.add(Com_para);
					document.setMargins(30f, 30f, 20f, 18f);
					document.newPage();
					String IMG5 = "C:/Genetics_IMAGES/v2.3/Und.png";
					Image img5 = Image.getInstance(IMG5);
					img5.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(),
							150);
					document.add(img5);
					paragraph = new Paragraph("How to understand the results in this report?", fontofsecondpagebold);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);

					paragraph = new Paragraph(
							"The results are clear and interpretation is direct. The results report your genetic tendencies for various traits based on the genotype. The results are color coded for ease of understanding.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(15);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					PdfPTable Nutri_stat_table = new PdfPTable(4);
					Nutri_stat_table.setWidths(new float[] { 4.0f, 1.5f, 2.5f, 2.5f });
					String[] nutri_header = new String[] { "Result", "Color code", "Symbolic representation",
							"Result interpretation" };
					Nutri_stat_table.setHeaderRows(1);
					Nutri_stat_table.setTotalWidth(100);
					Nutri_stat_table.getDefaultCell().setBorderWidth(1f);
					Nutri_stat_table.getDefaultCell().setBorderColor(BaseColor.BLACK);
					Nutri_stat_table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
					Nutri_stat_table.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
					for (String header : nutri_header) {
						PdfPCell Nutri_stat_cell = new PdfPCell();
						Nutri_stat_cell = new PdfPCell(new Phrase(header, fontofsecondpagebold));
						Nutri_stat_cell.setFixedHeight(40);
						Nutri_stat_cell.setBorderColor(BaseColor.BLACK);
						Nutri_stat_cell.setUseAscender(true);
						Nutri_stat_cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Nutri_stat_table.addCell(Nutri_stat_cell);
					}

					PdfPCell Nutri_stat_cell11 = new PdfPCell();
					Nutri_stat_cell11 = new PdfPCell(
							new Phrase("High likelihood of vitamin B12 deficiency", fontofsecondpage));
					Nutri_stat_cell11.setUseAscender(true);
					Nutri_stat_cell11.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell11.setFixedHeight(40);
					// Nutri_stat_cell11.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_table.addCell(Nutri_stat_cell11);

					PdfPCell Nutri_stat_cell13 = new PdfPCell();
					Nutri_stat_cell13 = new PdfPCell(new Phrase("Red", fontofsecondpageRed));
					Nutri_stat_cell13.setUseAscender(true);
					Nutri_stat_cell13.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell13.setFixedHeight(40);
					Nutri_stat_cell13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_table.addCell(Nutri_stat_cell13);
					PdfPCell Nutri_stat_cell12 = new PdfPCell();
					Paragraph redpara = new Paragraph();
					redpara.add(new Chunk(red_arrow, 0, 0, true));
					red_arrow.scaleToFit(15, 15);
					red_arrow.scalePercent(15);
					redpara.setIndentationLeft(40f);
					Nutri_stat_cell12.addElement(redpara);
					Nutri_stat_cell12.setUseAscender(true);
					Nutri_stat_cell12.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_cell12.setFixedHeight(40);
					Nutri_stat_cell12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_table.addCell(Nutri_stat_cell12);
					PdfPCell Nutri_stat_cell14 = new PdfPCell();
					Nutri_stat_cell14 = new PdfPCell(new Phrase("Least favorable outcome", fontofsecondpageRed));
					Nutri_stat_cell14.setUseAscender(true);
					Nutri_stat_cell14.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_cell14.setFixedHeight(40);
					Nutri_stat_table.addCell(Nutri_stat_cell14);
					PdfPCell Nutri_stat_cell21 = new PdfPCell();
					Nutri_stat_cell21 = new PdfPCell(
							new Phrase("Likelihood of moderate aerobic capacity", fontofsecondpage));
					Nutri_stat_cell21.setUseAscender(true);
					Nutri_stat_cell21.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell21.setFixedHeight(40);
					// Nutri_stat_cell21.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_table.addCell(Nutri_stat_cell21);

					PdfPCell Nutri_stat_cell23 = new PdfPCell();
					Nutri_stat_cell23 = new PdfPCell(new Phrase("Orange", fontofsecondpageOrange));
					Nutri_stat_cell23.setUseAscender(true);
					Nutri_stat_cell23.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell23.setFixedHeight(40);
					Nutri_stat_cell23.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_table.addCell(Nutri_stat_cell23);
					PdfPCell Nutri_stat_cell22 = new PdfPCell();
					Paragraph medpara = new Paragraph();
					medpara.add(new Chunk(med_arrow, 0, 0, true));
					med_arrow.scaleToFit(15, 15);
					med_arrow.scalePercent(15);
					medpara.setIndentationLeft(40f);
					Nutri_stat_cell22.addElement(medpara);
					Nutri_stat_cell22.setUseAscender(true);
					Nutri_stat_cell22.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell22.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_cell22.setFixedHeight(40);
					Nutri_stat_cell22.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_table.addCell(Nutri_stat_cell22);
					PdfPCell Nutri_stat_cell24 = new PdfPCell();
					Nutri_stat_cell24 = new PdfPCell(new Phrase("Less favorable outcome", fontofsecondpageOrange));
					Nutri_stat_cell24.setUseAscender(true);
					Nutri_stat_cell24.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell24.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_cell24.setFixedHeight(40);
					// Nutri_stat_cell24.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_table.addCell(Nutri_stat_cell24);
					PdfPCell Nutri_stat_cell31 = new PdfPCell();
					Nutri_stat_cell31 = new PdfPCell(
							new Phrase("Likelihood of high aerobic capacity", fontofsecondpage));
					Nutri_stat_cell31.setUseAscender(true);
					Nutri_stat_cell31.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell31.setFixedHeight(40);
					// Nutri_stat_cell31.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_table.addCell(Nutri_stat_cell31);
					PdfPCell Nutri_stat_cell33 = new PdfPCell();
					Nutri_stat_cell33 = new PdfPCell(new Phrase("Green", fontofsecondpageGreen));
					Nutri_stat_cell33.setUseAscender(true);
					Nutri_stat_cell33.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell33.setFixedHeight(40);
					Nutri_stat_cell33.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_table.addCell(Nutri_stat_cell33);
					PdfPCell Nutri_stat_cell34 = new PdfPCell();
					PdfPCell Nutri_stat_cell32 = new PdfPCell();
					Paragraph lowpara = new Paragraph();
					lowpara.add(new Chunk(low_arrow, 0, 0, true));
					low_arrow.scaleToFit(15, 15);
					low_arrow.scalePercent(15);
					lowpara.setIndentationLeft(40f);
					Nutri_stat_cell32.addElement(lowpara);
					Nutri_stat_cell32.setUseAscender(true);
					Nutri_stat_cell32.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell32.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_cell32.setFixedHeight(40);
					Nutri_stat_cell32.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_table.addCell(Nutri_stat_cell32);
					Nutri_stat_cell34 = new PdfPCell(new Phrase("Favorable outcome", fontofsecondpageGreen));
					Nutri_stat_cell34.setUseAscender(true);
					Nutri_stat_cell34.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell34.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_cell34.setFixedHeight(40);
					// Nutri_stat_cell34.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_table.addCell(Nutri_stat_cell34);
					PdfPCell Nutri_stat_cell41 = new PdfPCell();
					Nutri_stat_cell41 = new PdfPCell(new Phrase("Typical motivation to exercise", fontofsecondpage));
					Nutri_stat_cell41.setUseAscender(true);
					Nutri_stat_cell41.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell41.setFixedHeight(40);
					// Nutri_stat_cell34.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_table.addCell(Nutri_stat_cell41);
					PdfPCell Nutri_stat_cell43 = new PdfPCell();
					Nutri_stat_cell43 = new PdfPCell(new Phrase("Grey", fontofsecondpageGray));
					Nutri_stat_cell43.setUseAscender(true);
					Nutri_stat_cell43.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell43.setFixedHeight(40);
					Nutri_stat_cell43.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_table.addCell(Nutri_stat_cell43);
					PdfPCell Nutri_stat_cell42 = new PdfPCell();
					Paragraph typpara = new Paragraph();

					typpara.add(new Chunk(typ_arrow, 0, 0, true));
					typ_arrow.scaleToFit(15, 15);
					typ_arrow.scalePercent(15);
					typpara.setIndentationLeft(40f);
					Nutri_stat_cell42.addElement(typpara);
					Nutri_stat_cell42.setUseAscender(true);
					Nutri_stat_cell42.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell42.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_cell42.setFixedHeight(40);
					Nutri_stat_table.addCell(Nutri_stat_cell42);
					PdfPCell Nutri_stat_cell44 = new PdfPCell();
					Nutri_stat_cell44 = new PdfPCell(new Phrase("Typical outcome", fontofsecondpageGray));
					Nutri_stat_cell44.setUseAscender(true);
					Nutri_stat_cell44.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell44.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_cell44.setFixedHeight(40);
					// Nutri_stat_cell44.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_table.addCell(Nutri_stat_cell44);
					document.add(Nutri_stat_table);

					paragraph = new Paragraph(
							"Will someone from Aqua Medical Laboratories help me understand my genetics report?",
							fontofsecondpagebold);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					paragraph = new Paragraph(
							"Yes. We have team of expert genetic counselors and doctors at Aqua Medical Laboratories who explains your report to you in an easy to understand manner. A counseling session with one of the genetic counselors or a doctor will be scheduled to discuss your report with you. During this session, you are explained about what was tested in Factor Y in your sample and the results. You will be given the recommendations based on your genetic results for prevention and management of various risks identified in you.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					paragraph.setSpacingAfter(15);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					paragraph = new Paragraph("Just Remember!!!!", fontofsecondpagebold);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Factor Y does NOT give a diagnosis of a health condition. The genetic tendencies given in this report is a statistical measure based on the latest advances in genomics science and is provided as information for wellness decision-making.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- All the given recommendations and recommended tests suggested in this report must be done only after discussion with your physician. ",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- We would like to emphasize that any changes you want to make in your health treatments and nutrition and fitness plans like taking supplements etc. should be guided by health professionals. We also have provided Food Sources in Annexure for your reference.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- If you have any doubts about any part of this report or about genetic tests in general, please consult our genetic counselors or any other health personnel who are experts in Genetic Diagnosis or are Specialized Physicians.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);

					int npcount = 0;
					for (GeneReportDataPojo patient : patientDatalist) {
						if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Nutri")) {
							if (npcount < 18) {
								GeneReportDataPojo nutri8 = new GeneReportDataPojo();
								nutri8.setPHENOTYPE(patient.getPHENOTYPE());
								nutri8.setGENE_TESTED(patient.getGENE_TESTED());
								nutri8.setTYPE(patient.getTYPE());
								nutri8.setSUB_PRI(patient.getSUB_PRI());
								nutri8.setCATEGORIES(patient.getCATEGORIES());
								nutri8.setPHENOTYPE(patient.getPHENOTYPE());
								nutri8.setYOUR_RISK(patient.getYOUR_RISK());
								nutri8.setPOSSIBLE_OUTCOME(patient.getPOSSIBLE_OUTCOME());

								patienthealthDatalist11.add(nutri8);
								npcount = npcount + 1;
							} else {
								GeneReportDataPojo nutri14 = new GeneReportDataPojo();
								nutri14.setPHENOTYPE(patient.getPHENOTYPE());
								nutri14.setGENE_TESTED(patient.getGENE_TESTED());
								nutri14.setTYPE(patient.getTYPE());
								nutri14.setSUB_PRI(patient.getSUB_PRI());
								nutri14.setCATEGORIES(patient.getCATEGORIES());
								nutri14.setPHENOTYPE(patient.getPHENOTYPE());
								nutri14.setYOUR_RISK(patient.getYOUR_RISK());
								nutri14.setPOSSIBLE_OUTCOME(patient.getPOSSIBLE_OUTCOME());
								patienthealthDatalist12.add(nutri14);
							}
						}
					}
					List<GeneReportDataPojo> nData = null;
					for (int i = 0; i < 2; i++) {

						if (i == 0) {
							nData = patienthealthDatalist11;
							if (patientDatalist.get(0).getGENDER().equalsIgnoreCase("Female")) {
								page_count = 7;
							} else {
								page_count = 7;
							}
						} else {
							nData = patienthealthDatalist12;
							if (patientDatalist.get(0).getGENDER().equalsIgnoreCase("Female")) {
								page_count = 25;
							} else {
								page_count = 25;
							}
						}

						document.setMargins(30f, 30f, 18f, 18f);
						document.newPage();
						Phrase nutri_summaary = new Phrase(new Chunk("NUTRITION",
								FontFactory.getFont(FontFactory.HELVETICA, 25, Font.BOLD, BaseColor.WHITE)));
						nutri_summaary.add(new Phrase(new Chunk("\nSUMMARY",
								FontFactory.getFont(FontFactory.HELVETICA, 20, Font.BOLD, BaseColor.WHITE))));
						PdfPTable report2 = new PdfPTable(3);
						report2.setWidths(new float[] { 3.0f, 5.0f, 1.0f });
						report2.setWidthPercentage(100);
						String[] report2header = new String[] { "NutiSum", "TRAIT", "YOUR RESULTS", "PAGE No." };
						report2.setHeaderRows(2);
						report2.setTotalWidth(100);
						report2.getDefaultCell().setBorderWidth(1f);
						report2.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
						for (String columnreport2Header : report2header) {
							PdfPCell Report2headerCell = new PdfPCell();
							if (columnreport2Header.equalsIgnoreCase("NutiSum")) {
								Paragraph nuripara = new Paragraph();
								nuripara.add(nutri_summaary);
								nuripara.setIndentationLeft(300);
								Report2headerCell.addElement(nuripara);
								Report2headerCell.setBackgroundColor(new BaseColor(236, 154, 76));
								Report2headerCell.setColspan(3);
								Report2headerCell.setFixedHeight(50);
								Report2headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
								Report2headerCell.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								Report2headerCell.setBorder(PdfPCell.NO_BORDER);

							} else {
								Report2headerCell = new PdfPCell(
										new Phrase(columnreport2Header, fontoftableboldheader));
								Report2headerCell.setBackgroundColor(new BaseColor(214, 186, 159));
								Report2headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
								Report2headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								Report2headerCell.setFixedHeight(30);
								Report2headerCell.setBorder(PdfPCell.NO_BORDER);
								if (columnreport2Header.equalsIgnoreCase("TRAIT")
										|| columnreport2Header.equalsIgnoreCase("YOUR RESULTS")) {
									Report2headerCell.setBorder(PdfPCell.RIGHT);
								}
							}
							report2.addCell(Report2headerCell);
						}

						for (GeneReportDataPojo nutri1 : nData) {
							PdfPCell Report20Cell = new PdfPCell();
							PdfPCell Report21Cell = new PdfPCell();
							PdfPCell Report22Cell = new PdfPCell();
							PdfPCell Report23Cell = new PdfPCell();
							if (nutri1.getTYPE() != null && nutri1.getTYPE().equalsIgnoreCase("Nutri")
									&& !(nutri1.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))) {
								if (nutri1.getSUB_PRI() != null && nutri1.getSUB_PRI() == 1) {
									Paragraph phe_cat = new Paragraph(10);
									phe_cat.add(new Chunk(nutri1.getCATEGORIES() + "", fontoftableboldheader));
									phe_cat.setAlignment(Element.ALIGN_CENTER);
									Report20Cell.addElement(phe_cat);
									Report20Cell.setBackgroundColor(new BaseColor(251, 233, 182));
									Report20Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
									Report20Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
									Report20Cell.setFixedHeight(25);
									Report20Cell.setColspan(3);
									Report20Cell.setBorder(PdfPCell.NO_BORDER);
									Report20Cell.setBorder(PdfPCell.BOTTOM);
									report2.addCell(Report20Cell);
								}
								Anchor linkAnchor = new Anchor("" + nutri1.getPHENOTYPE(), und);
								linkAnchor.setReference("#" + nutri1.getPHENOTYPE());
								linkAnchor.setName(nutri1.getPHENOTYPE() + "return");
								Paragraph linkPara = new Paragraph(10);
								linkPara.add(linkAnchor);
								Report21Cell.addElement(linkPara);
								Report21Cell.setUseAscender(true);
								Report21Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
								Report21Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								Report21Cell.setFixedHeight(30);
								Report21Cell.setPaddingLeft(20);
								Report21Cell.setBorder(PdfPCell.NO_BORDER);
								Report21Cell.setBorder(PdfPCell.BOTTOM | PdfPCell.TOP | PdfPCell.RIGHT);
								report2.addCell(Report21Cell);
								Paragraph avg_rsk_para = new Paragraph();
								avg_rsk_para.add(new Chunk(nutri1.getPOSSIBLE_OUTCOME(), und));
								Report22Cell.addElement(avg_rsk_para);
								Report22Cell.setFixedHeight(30);
								Report22Cell.setUseAscender(true);
								Report22Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
								Report22Cell.setPaddingLeft(10f);
								Report22Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								Report22Cell.setBorder(PdfPCell.NO_BORDER);
								Report22Cell.setBorder(PdfPCell.BOTTOM | PdfPCell.TOP | PdfPCell.RIGHT | PdfPCell.LEFT);
								report2.addCell(Report22Cell);
								Paragraph page_no_nitri = new Paragraph();
								page_count = page_count + 1;
								Anchor linkAnchorpageno = new Anchor("" + page_count, und);
								linkAnchorpageno.setReference("#" + nutri1.getPHENOTYPE());
								page_no_nitri.setAlignment(Element.ALIGN_CENTER);
								page_no_nitri.add(linkAnchorpageno);
								Report23Cell.addElement(page_no_nitri);
								Report23Cell.setFixedHeight(30);
								Report23Cell.setUseAscender(true);
								Report23Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
								Report23Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								Report23Cell.setBorder(PdfPCell.NO_BORDER);
								Report23Cell.setBorder(PdfPCell.BOTTOM | PdfPCell.TOP | PdfPCell.LEFT);
								report2.addCell(Report23Cell);
							}
						}
						document.add(report2);
					}
					document.setMargins(30f, 30f, 18f, 18f);
					document.newPage();
					Phrase fit_summaary = new Phrase(new Chunk("SPORTS",
							FontFactory.getFont(FontFactory.HELVETICA, 25, Font.BOLD, BaseColor.WHITE)));
					fit_summaary.add(new Phrase(new Chunk("\nSUMMARY",
							FontFactory.getFont(FontFactory.HELVETICA, 20, Font.BOLD, BaseColor.WHITE))));
					PdfPTable report3 = new PdfPTable(3);
					report3.setWidths(new float[] { 4.0f, 4.0f, 1.0f });
					report3.setWidthPercentage(100);
					String[] report3header = new String[] { "FitSum", "TRAIT", "YOUR RESULTS", "PAGE No." };
					report3.setHeaderRows(2);
					report3.setTotalWidth(100);
					report3.getDefaultCell().setBorderWidth(1f);
					report3.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);

					if (patientDatalist.get(0).getGENDER().equalsIgnoreCase("Female")) {
						page_count = 39;
					} else {
						page_count = 39;
					}

					for (String columnreport3Header : report3header) {
						PdfPCell Report3headerCell = new PdfPCell();
						if (columnreport3Header.equalsIgnoreCase("FitSum")) {
							Paragraph fitpara = new Paragraph();
							fitpara.add(fit_summaary);
							fitpara.setIndentationLeft(330);
							Report3headerCell.addElement(fitpara);
							Report3headerCell.setBackgroundColor(new BaseColor(179, 163, 84));
							Report3headerCell.setColspan(3);
							Report3headerCell.setFixedHeight(50);
							Report3headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Report3headerCell.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							Report3headerCell.setBorder(PdfPCell.NO_BORDER);
						} else {
							Report3headerCell = new PdfPCell(new Phrase(columnreport3Header, fontoftableboldheader));
							Report3headerCell.setBackgroundColor(new BaseColor(214, 186, 159));
							Report3headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Report3headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							Report3headerCell.setFixedHeight(30);
							Report3headerCell.setBorder(PdfPCell.NO_BORDER);
							if (columnreport3Header.equalsIgnoreCase("TRAIT")
									|| columnreport3Header.equalsIgnoreCase("YOUR RESULTS")) {
								Report3headerCell.setBorder(PdfPCell.RIGHT);
							}
						}
						report3.addCell(Report3headerCell);
					}

					for (GeneReportDataPojo fit1 : patientDatalist) {
						PdfPCell Report30Cell = new PdfPCell();
						PdfPCell Report31Cell = new PdfPCell();
						PdfPCell Report32Cell = new PdfPCell();
						PdfPCell Report33Cell = new PdfPCell();
						if (fit1.getTYPE() != null && fit1.getTYPE().equalsIgnoreCase("Fit")
								&& !(fit1.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))) {
							if (fit1.getSUB_PRI() != null && fit1.getSUB_PRI() == 1) {
								Paragraph phe_cat = new Paragraph(10);
								phe_cat.add(new Chunk(fit1.getCATEGORIES() + "", fontoftableboldheader));
								phe_cat.setAlignment(Element.ALIGN_CENTER);
								Report30Cell.addElement(phe_cat);
								Report30Cell.setBackgroundColor(new BaseColor(251, 233, 182));
								Report30Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								Report30Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
								Report30Cell.setFixedHeight(25);
								Report30Cell.setColspan(3);
								Report30Cell.setBorder(PdfPCell.NO_BORDER);
								Report30Cell.setBorder(PdfPCell.BOTTOM);
								report3.addCell(Report30Cell);
							}
							Anchor linkAnchorfit = new Anchor("" + fit1.getPHENOTYPE(), und);
							linkAnchorfit.setReference("#" + fit1.getPHENOTYPE());
							linkAnchorfit.setName(fit1.getPHENOTYPE() + "return");
							Paragraph linkParahabit = new Paragraph(10);
							linkParahabit.add(linkAnchorfit);
							Report31Cell.addElement(linkParahabit);
							Report31Cell.setUseAscender(true);
							Report31Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Report31Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							Report31Cell.setFixedHeight(30);
							Report31Cell.setPaddingLeft(20);
							Report31Cell.setBorder(PdfPCell.NO_BORDER);
							Report31Cell.setBorder(PdfPCell.BOTTOM | PdfPCell.TOP | PdfPCell.RIGHT);
							report3.addCell(Report31Cell);
							Paragraph avg_rsk_para = new Paragraph(10);
							avg_rsk_para.add(new Chunk(fit1.getPOSSIBLE_OUTCOME(), und));
							Report32Cell.addElement(avg_rsk_para);
							Report32Cell.setFixedHeight(30);
							Report32Cell.setUseAscender(true);
							Report32Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Report32Cell.setPaddingLeft(10f);
							Report32Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							Report32Cell.setBorder(PdfPCell.NO_BORDER);
							Report32Cell.setBorder(PdfPCell.BOTTOM | PdfPCell.TOP | PdfPCell.RIGHT | PdfPCell.LEFT);
							report3.addCell(Report32Cell);
							Paragraph page_no_fit = new Paragraph();
							page_count = page_count + 1;
							Anchor linkAnchorpageno = new Anchor("" + page_count, und);
							linkAnchorpageno.setReference("#" + fit1.getPHENOTYPE());
							page_no_fit.setAlignment(Element.ALIGN_CENTER);
							page_no_fit.add(linkAnchorpageno);
							Report33Cell.addElement(page_no_fit);
							Report33Cell.setFixedHeight(30);
							Report33Cell.setUseAscender(true);
							Report33Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Report33Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							Report33Cell.setBorder(PdfPCell.NO_BORDER);
							Report33Cell.setBorder(PdfPCell.BOTTOM | PdfPCell.TOP | PdfPCell.LEFT);
							report3.addCell(Report33Cell);
						}
					}
					document.add(report3);

					Phrase YOUR_RESULT = new Phrase(new Chunk("YOUR",
							FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, BaseColor.BLACK)));
					YOUR_RESULT.add(new Phrase(new Chunk("\nRESULT",
							FontFactory.getFont(FontFactory.HELVETICA, 10, Font.BOLD, BaseColor.BLACK))));
					Phrase DISEASE_DESCRIPTION = new Phrase(new Chunk("DISEASE",
							FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, BaseColor.BLACK)));
					DISEASE_DESCRIPTION.add(new Phrase(new Chunk(" DESCRIPTION",
							FontFactory.getFont(FontFactory.HELVETICA, 10, Font.BOLD, BaseColor.BLACK))));
					Phrase MEAN = new Phrase(new Chunk("WHAT DOES",
							FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, BaseColor.BLACK)));
					MEAN.add(new Phrase(new Chunk("\nIT MEAN?",
							FontFactory.getFont(FontFactory.HELVETICA, 10, Font.BOLD, BaseColor.BLACK))));
					Phrase management = new Phrase(new Chunk("MANAGEMENT",
							FontFactory.getFont(FontFactory.HELVETICA, 10, Font.BOLD, BaseColor.BLACK)));
					Phrase risk_factors = new Phrase(new Chunk("RISK FACTORS",
							FontFactory.getFont(FontFactory.HELVETICA, 10, Font.BOLD, BaseColor.BLACK)));
					Phrase doS = new Phrase(new Chunk("DO'S",
							FontFactory.getFont(FontFactory.HELVETICA, 10, Font.BOLD, BaseColor.BLACK)));
					Phrase dont = new Phrase(new Chunk("DON'T'S",
							FontFactory.getFont(FontFactory.HELVETICA, 10, Font.BOLD, BaseColor.BLACK)));
					Phrase recmd = new Phrase(new Chunk("RECOMMENDATION",
							FontFactory.getFont(FontFactory.HELVETICA, 10, Font.BOLD, BaseColor.BLACK)));
					Phrase INTRODUCTION = new Phrase(new Chunk("INTRODUCTION",
							FontFactory.getFont(FontFactory.HELVETICA, 10, Font.BOLD, BaseColor.BLACK)));

					document.setMargins(30f, 30f, 18f, 18f);
					document.newPage();
					String Nutri_sep_img = "C:/Genetics_IMAGES/v2.3/Nutrition.jpg";
					Image Nutri_sep = Image.getInstance(Nutri_sep_img);
					Nutri_sep.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
					Nutri_sep.setAbsolutePosition(0, 0);
					document.add(Nutri_sep);
					document.newPage();
					PdfPTable NutritionReport = new PdfPTable(4);
					NutritionReport.setWidths(new float[] { 0.5f, 4.0f, 3.5f, 1.0f });
					NutritionReport.setWidthPercentage(100);
					NutritionReport.setHeaderRows(0);
					NutritionReport.setSkipFirstHeader(true);
					NutritionReport.setTotalWidth(100);
					NutritionReport.getDefaultCell().setBorderWidth(1f);
					NutritionReport.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
					for (GeneReportDataPojo patient : patientDatalist) {
						if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Nutri")
								&& !(patient.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))) {
							Anchor destAnchor = new Anchor(patient.getPHENOTYPE().toUpperCase(), phe_font_BLACK);
							destAnchor.setName(patient.getPHENOTYPE());
							destAnchor.setReference("#" + patient.getPHENOTYPE() + "return");
							PdfPCell NutritionReportcell1 = new PdfPCell();
							Paragraph destPara = new Paragraph();
							destPara.add(destAnchor);
							destPara.setIndentationLeft(15f);
							NutritionReportcell1.setPaddingLeft(15f);
							NutritionReportcell1.addElement(destPara);
							NutritionReportcell1.setRotation(0);
							NutritionReportcell1.setBackgroundColor(new BaseColor(236, 154, 76));
							NutritionReportcell1.setFixedHeight(40);
							NutritionReportcell1.setBorder(PdfPCell.NO_BORDER);
							NutritionReportcell1.setColspan(2);
							NutritionReportcell1.setPaddingTop(5f);
							NutritionReport.addCell(NutritionReportcell1);
							PdfPCell NutritionReportcell = new PdfPCell();
							Paragraph ncatPara = new Paragraph();
							ncatPara.add(new Chunk((patient.getCATEGORIES().toUpperCase()), phe_font_WHITE));
							NutritionReportcell.addElement(ncatPara);
							ncatPara.setIndentationRight(15f);
							ncatPara.setAlignment(Element.ALIGN_RIGHT);
							NutritionReportcell.setFixedHeight(40);
							NutritionReportcell.setBackgroundColor(new BaseColor(236, 154, 76));
							NutritionReportcell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							NutritionReportcell.setBorder(PdfPCell.NO_BORDER);
							NutritionReportcell.setPaddingLeft(15f);
							NutritionReportcell.setPaddingRight(15f);
							NutritionReportcell.setPaddingTop(5f);
							NutritionReportcell.setColspan(2);
							NutritionReport.addCell(NutritionReportcell);
							PdfPCell NutritionReportcell7 = new PdfPCell();
							NutritionReportcell7 = new PdfPCell(new Phrase(INTRODUCTION));
							NutritionReportcell7.setRotation(90);
							NutritionReportcell7.setBackgroundColor(new BaseColor(240, 172, 108));
							NutritionReportcell7.setFixedHeight(270);
							NutritionReportcell7.setPaddingLeft(5);
							NutritionReportcell7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							NutritionReportcell7.setBorder(PdfPCell.NO_BORDER);
							NutritionReportcell7.setBorder(PdfPCell.BOTTOM);
							NutritionReport.addCell(NutritionReportcell7);
							Paragraph nutri_desc = new Paragraph(12);
							nutri_desc.add(new Chunk(patient.getDESCRIPTION(), calibriregulartableblack));
							nutri_desc.setAlignment(Element.ALIGN_JUSTIFIED);
							nutri_desc.setIndentationLeft(5f);
							nutri_desc.setIndentationRight(5f);
							PdfPCell NutritionReportcell8 = new PdfPCell();
							NutritionReportcell8.addElement(nutri_desc);
							NutritionReportcell8.setRotation(0);
							NutritionReportcell8.setColspan(3);
							NutritionReportcell8.setUseBorderPadding(true);
							NutritionReportcell8.setFixedHeight(270);
							NutritionReportcell8.setBorder(PdfPCell.NO_BORDER);
							NutritionReportcell8.setBorder(PdfPCell.BOTTOM);
							NutritionReport.addCell(NutritionReportcell8);
							PdfPCell NutritionReportcell2 = new PdfPCell();
							NutritionReportcell2 = new PdfPCell(new Phrase(YOUR_RESULT));
							NutritionReportcell2.setRotation(90);
							NutritionReportcell2.setBackgroundColor(new BaseColor(239, 190, 143));
							NutritionReportcell2.setFixedHeight(40);
							NutritionReportcell2.setPaddingLeft(6);
							NutritionReportcell2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							NutritionReportcell2.setBorder(PdfPCell.NO_BORDER);
							NutritionReportcell2.setBorder(PdfPCell.BOTTOM);
							NutritionReport.addCell(NutritionReportcell2);
							PdfPCell NutritionReportcell3 = new PdfPCell();
							if (patient.getRISK_CATEGORY().equalsIgnoreCase("High")) {
								fontofsecondpageRed = resultRed;
								your_risk_img = "C:/Genetics_IMAGES/v2/red-arrow.png";
							} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Medium")) {
								fontofsecondpageRed = resultOrange;
								your_risk_img = "C:/Genetics_IMAGES/v2/orange_arrow.png";
							} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Low")) {
								fontofsecondpageRed = resultGreen;
								your_risk_img = "C:/Genetics_IMAGES/v2/green_arrow.png";
							} else {
								fontofsecondpageRed = resultGray;
								your_risk_img = "C:/Genetics_IMAGES/v2/Gray.png";
							}

							Image your_risk_imgs = Image.getInstance(your_risk_img);
							your_risk_imgs.scaleToFit(15, 15);
							your_risk_imgs.scalePercent(15);
							Paragraph nutri_para_po = new Paragraph(12);
							nutri_para_po.add(new Chunk(patient.getPOSSIBLE_OUTCOME(), fontofsecondpageRed));
							NutritionReportcell3.addElement(nutri_para_po);
							NutritionReportcell3.setRotation(0);
							nutri_para_po.setIndentationLeft(5f);
							NutritionReportcell3.setPaddingLeft(5);
							NutritionReportcell3.setUseAscender(true);
							NutritionReportcell3.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							NutritionReportcell3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							NutritionReportcell3.setBorder(PdfPCell.NO_BORDER);
							NutritionReportcell3.setBorder(PdfPCell.BOTTOM);
							NutritionReportcell3.setFixedHeight(40);
							NutritionReportcell3.setColspan(2);
							NutritionReport.addCell(NutritionReportcell3);
							PdfPCell nutriReportResultSymbol = new PdfPCell();
							Paragraph po_img_nutri = new Paragraph(12);
							po_img_nutri.add(new Chunk(your_risk_imgs, 0, 0, true));
							po_img_nutri.setIndentationRight(5f);
							po_img_nutri.setIndentationLeft(10f);
							nutriReportResultSymbol.addElement(po_img_nutri);
							nutriReportResultSymbol.setRotation(0);
							nutriReportResultSymbol.setUseAscender(true);
							nutriReportResultSymbol.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							nutriReportResultSymbol.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							nutriReportResultSymbol.setBorder(PdfPCell.NO_BORDER);
							nutriReportResultSymbol.setBorder(PdfPCell.BOTTOM);
							nutriReportResultSymbol.setFixedHeight(50);
							NutritionReport.addCell(nutriReportResultSymbol);
							PdfPCell NutritionReportcell4 = new PdfPCell();
							NutritionReportcell4 = new PdfPCell(new Phrase(MEAN));
							NutritionReportcell4.setRotation(90);
							NutritionReportcell4.setBackgroundColor(new BaseColor(239, 190, 143));
							NutritionReportcell4.setFixedHeight(70);
							NutritionReportcell4.setPaddingLeft(6);
							NutritionReportcell4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							NutritionReportcell4.setBorder(PdfPCell.NO_BORDER);
							NutritionReportcell4.setBorder(PdfPCell.BOTTOM);
							NutritionReport.addCell(NutritionReportcell4);
							Paragraph nutri_hi_recm = new Paragraph();
							nutri_hi_recm.add(new Chunk(patient.getMEANING_OF_HIGH(), calibriregulartableblack));
							nutri_hi_recm.setAlignment(Element.ALIGN_JUSTIFIED);
							nutri_hi_recm.setIndentationLeft(5f);
							nutri_hi_recm.setIndentationRight(5f);
							PdfPCell NutritionReportcell5 = new PdfPCell();
							NutritionReportcell5.addElement(nutri_hi_recm);
							NutritionReportcell5.setRotation(0);
							NutritionReportcell5.setUseBorderPadding(true);
							NutritionReportcell5.setFixedHeight(70);
							NutritionReportcell5.setColspan(3);
							NutritionReportcell5.setBorder(PdfPCell.NO_BORDER);
							NutritionReportcell5.setBorder(PdfPCell.BOTTOM);
							NutritionReportcell5.setUseAscender(true);
							NutritionReportcell5.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							NutritionReportcell5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							NutritionReport.addCell(NutritionReportcell5);
							PdfPCell NutritionReportcell9 = new PdfPCell();
							NutritionReportcell9 = new PdfPCell(new Phrase(recmd));
							NutritionReportcell9.setRotation(90);
							NutritionReportcell9.setBackgroundColor(new BaseColor(239, 190, 143));
							NutritionReportcell9.setPaddingLeft(5);
							NutritionReportcell9.setFixedHeight(290);
							NutritionReportcell9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							NutritionReportcell9.setBorder(PdfPCell.NO_BORDER);
							NutritionReportcell9.setBorder(PdfPCell.TOP);
							NutritionReport.addCell(NutritionReportcell9);
							Paragraph nutri_recmd_para = new Paragraph(12);
							nutri_recmd_para
									.add(new Chunk(patient.getRECOMMENDATION_HIGH_RISK(), calibriregulartableblack));
							nutri_recmd_para.setAlignment(Element.ALIGN_JUSTIFIED);
							nutri_recmd_para.setIndentationLeft(5f);
							nutri_recmd_para.setIndentationRight(5f);
							PdfPCell NutritionReportcell6 = new PdfPCell();
							NutritionReportcell6.addElement(nutri_recmd_para);
							NutritionReportcell6.setRotation(0);
							NutritionReportcell6.setColspan(3);
							NutritionReportcell6.setUseBorderPadding(true);
							NutritionReportcell6.setFixedHeight(290);
							NutritionReportcell6.setBorder(PdfPCell.NO_BORDER);
							NutritionReport.addCell(NutritionReportcell6);

						}
					}
					document.add(NutritionReport);
					document.setMargins(30f, 30f, 18f, 18f);
					document.newPage();
					String Fit_sep_img = "C:/Genetics_IMAGES/b2b/AQUALAB/Sports.jpg";
					Image Fit_sep = Image.getInstance(Fit_sep_img);
					Fit_sep.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
					Fit_sep.setAbsolutePosition(0, 0);
					document.add(Fit_sep);
					document.newPage();
					PdfPTable FitnessReport = new PdfPTable(4);
					FitnessReport.setWidths(new float[] { 0.5f, 4.0f, 3.5f, 1.0f });
					FitnessReport.setWidthPercentage(100);
					FitnessReport.setHeaderRows(0);
					FitnessReport.setSkipFirstHeader(true);
					FitnessReport.setTotalWidth(100);
					FitnessReport.getDefaultCell().setBorderWidth(1f);
					FitnessReport.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
					for (GeneReportDataPojo patient : patientDatalist) {
						if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Fit")
								&& !(patient.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))) {
							Anchor destAnchor = new Anchor(patient.getPHENOTYPE().toUpperCase(), phe_font_BLACK);
							destAnchor.setName(patient.getPHENOTYPE());
							destAnchor.setReference("#" + patient.getPHENOTYPE() + "return");
							PdfPCell FitReportcell1 = new PdfPCell();
							Paragraph destPara = new Paragraph();
							destPara.add(destAnchor);
							destPara.setPaddingTop(5);
							destPara.setIndentationLeft(15f);
							FitReportcell1.addElement(destPara);
							FitReportcell1.setRotation(0);
							FitReportcell1.setBackgroundColor(new BaseColor(179, 163, 84));
							FitReportcell1.setFixedHeight(40);
							FitReportcell1.setColspan(2);
							FitReportcell1.setPaddingTop(5f);
							FitReportcell1.setVerticalAlignment(PdfPCell.ALIGN_CENTER);
							FitReportcell1.setBorder(PdfPCell.NO_BORDER);
							FitnessReport.addCell(FitReportcell1);
							PdfPCell FitnessReportcell = new PdfPCell();
							Paragraph fcatPara = new Paragraph();
							fcatPara.add(new Chunk((patient.getCATEGORIES().toUpperCase()), phe_font_WHITE));
							FitnessReportcell.addElement(fcatPara);
							fcatPara.setIndentationRight(15f);
							fcatPara.setPaddingTop(5);
							FitnessReportcell.setFixedHeight(40);
							FitnessReportcell.setBackgroundColor(new BaseColor(179, 163, 84));
							FitnessReportcell.setVerticalAlignment(PdfPCell.ALIGN_CENTER);
							FitnessReportcell.setBorder(PdfPCell.NO_BORDER);
							FitnessReportcell.setPaddingTop(5f);
							FitnessReportcell.setColspan(2);
							FitnessReport.addCell(FitnessReportcell);
							PdfPCell FitReportcell7 = new PdfPCell();
							FitReportcell7 = new PdfPCell(new Phrase(INTRODUCTION));
							FitReportcell7.setRotation(90);
							FitReportcell7.setBackgroundColor(new BaseColor(197, 181, 128));
							FitReportcell7.setFixedHeight(20);
							FitReportcell7.setPaddingLeft(5);
							FitReportcell7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							FitReportcell7.setBorder(PdfPCell.NO_BORDER);
							FitReportcell7.setBorder(PdfPCell.BOTTOM);
							FitnessReport.addCell(FitReportcell7);
							PdfPCell FitReportcell8 = new PdfPCell();
							Paragraph fit_desc_VAL = new Paragraph();
							fit_desc_VAL.add(new Chunk(patient.getDESCRIPTION(), calibriregulartableblack));
							fit_desc_VAL.setAlignment(Element.ALIGN_JUSTIFIED);
							fit_desc_VAL.setIndentationLeft(5f);
							fit_desc_VAL.setIndentationRight(5f);
							FitReportcell8.addElement(fit_desc_VAL);
							FitReportcell8.setRotation(0);
							FitReportcell8.setColspan(3);
							FitReportcell8.setFixedHeight(270);
							FitReportcell8.setBorder(PdfPCell.NO_BORDER);
							FitReportcell8.setBorder(PdfPCell.BOTTOM);
							FitnessReport.addCell(FitReportcell8);
							PdfPCell FitReportcell2 = new PdfPCell();
							FitReportcell2 = new PdfPCell(new Phrase(YOUR_RESULT));
							FitReportcell2.setRotation(90);
							FitReportcell2.setBackgroundColor(new BaseColor(219, 205, 147));
							FitReportcell2.setFixedHeight(40);
							FitReportcell2.setPaddingLeft(5);
							FitReportcell2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							FitReportcell2.setBorder(PdfPCell.NO_BORDER);
							FitReportcell2.setBorder(PdfPCell.BOTTOM);
							FitnessReport.addCell(FitReportcell2);
							if (patient.getRISK_CATEGORY().equalsIgnoreCase("High")) {
								fontofsecondpageRed = resultRed;
								your_risk_img = "C:/Genetics_IMAGES/v2/red-arrow.png";
							} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Medium")) {
								fontofsecondpageRed = resultOrange;
								your_risk_img = "C:/Genetics_IMAGES/v2/orange_arrow.png";
							} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Low")) {
								fontofsecondpageRed = resultGreen;
								your_risk_img = "C:/Genetics_IMAGES/v2/green_arrow.png";
							} else {
								fontofsecondpageRed = resultGray;
								your_risk_img = "C:/Genetics_IMAGES/v2/Gray.png";
							}

							Image your_risk_imgs = Image.getInstance(your_risk_img);
							your_risk_imgs.scaleToFit(15, 15);
							your_risk_imgs.scalePercent(15);
							PdfPCell FitReportcell3 = new PdfPCell();
							Paragraph fit_para_po = new Paragraph(12);
							fit_para_po.add(new Chunk(patient.getPOSSIBLE_OUTCOME(), fontofsecondpageRed));
							FitReportcell3.addElement(fit_para_po);
							FitReportcell3.setRotation(0);
							fit_para_po.setIndentationLeft(5f);
							FitReportcell3.setPaddingLeft(5);
							FitReportcell3.setUseAscender(true);
							FitReportcell3.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							FitReportcell3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							FitReportcell3.setBorder(PdfPCell.NO_BORDER);
							FitReportcell3.setBorder(PdfPCell.BOTTOM);
							FitReportcell3.setFixedHeight(40);
							FitReportcell3.setColspan(2);
							FitnessReport.addCell(FitReportcell3);
							PdfPCell FitReportResultSymbol = new PdfPCell();
							Paragraph po_img_fit = new Paragraph(12);
							po_img_fit.add(new Chunk(your_risk_imgs, 0, 0, true));
							po_img_fit.setIndentationRight(5f);
							po_img_fit.setIndentationLeft(10f);
							FitReportResultSymbol.addElement(po_img_fit);
							FitReportResultSymbol.setRotation(0);
							FitReportResultSymbol.setUseAscender(true);
							FitReportResultSymbol.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							FitReportResultSymbol.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							FitReportResultSymbol.setBorder(PdfPCell.NO_BORDER);
							FitReportResultSymbol.setBorder(PdfPCell.BOTTOM);
							FitReportResultSymbol.setFixedHeight(50);
							FitnessReport.addCell(FitReportResultSymbol);
							PdfPCell FitReportcell4 = new PdfPCell();
							FitReportcell4 = new PdfPCell(new Phrase(MEAN));
							FitReportcell4.setRotation(90);
							FitReportcell4.setBackgroundColor(new BaseColor(219, 205, 147));
							FitReportcell4.setFixedHeight(50);
							FitReportcell4.setPaddingLeft(6);
							FitReportcell4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							FitReportcell4.setBorder(PdfPCell.NO_BORDER);
							FitReportcell4.setBorder(PdfPCell.BOTTOM | PdfPCell.TOP);
							FitnessReport.addCell(FitReportcell4);
							PdfPCell FitReportcell5 = new PdfPCell();
							Paragraph Fit_mean_para = new Paragraph(12);
							Fit_mean_para.add(new Chunk(patient.getMEANING_OF_HIGH(), calibriregulartableblack));
							Fit_mean_para.setAlignment(Element.ALIGN_JUSTIFIED);
							Fit_mean_para.setIndentationLeft(5f);
							Fit_mean_para.setIndentationRight(5f);
							FitReportcell5.addElement(Fit_mean_para);
							FitReportcell5.setRotation(0);
							FitReportcell5.setUseBorderPadding(true);
							FitReportcell5.setFixedHeight(70);
							FitReportcell5.setColspan(3);
							FitReportcell5.setBorder(PdfPCell.NO_BORDER);
							FitReportcell5.setBorder(PdfPCell.BOTTOM);
							FitReportcell5.setUseAscender(true);
							FitReportcell5.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							FitReportcell5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							FitnessReport.addCell(FitReportcell5);
							PdfPCell FitReportcell9 = new PdfPCell();
							FitReportcell9 = new PdfPCell(new Phrase(recmd));
							FitReportcell9.setRotation(90);
							FitReportcell9.setBackgroundColor(new BaseColor(219, 205, 147));
							FitReportcell9.setPaddingLeft(5);
							FitReportcell9.setFixedHeight(290);
							FitReportcell9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							FitReportcell9.setBorder(PdfPCell.NO_BORDER);
							FitReportcell9.setBorder(PdfPCell.TOP);
							FitnessReport.addCell(FitReportcell9);
							PdfPCell FitReportcell6 = new PdfPCell();
							Paragraph Fit_remd_para = new Paragraph();
							Fit_remd_para
									.add(new Chunk(patient.getRECOMMENDATION_HIGH_RISK(), calibriregulartableblack));
							Fit_remd_para.setAlignment(Element.ALIGN_JUSTIFIED);
							Fit_remd_para.setIndentationLeft(5f);
							Fit_remd_para.setIndentationRight(5f);
							FitReportcell6.addElement(Fit_remd_para);
							FitReportcell6.setRotation(0);
							FitReportcell6.setColspan(3);
							FitReportcell6.setUseBorderPadding(true);
							FitReportcell6.setFixedHeight(290);
							FitReportcell6.setBorder(PdfPCell.NO_BORDER);
							FitReportcell6.setBorder(PdfPCell.TOP);
							FitnessReport.addCell(FitReportcell6);
						}
					}
					document.add(FitnessReport);
					document.newPage();
					String food_sep_img = "C:/Genetics_IMAGES/v2.3/Food.jpg";
					Image food_sep = Image.getInstance(food_sep_img);
					food_sep.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
					food_sep.setAbsolutePosition(0, 0);
					document.add(food_sep);
					int fdcount = 0;
					for (GeneReportDataPojo patient : FoodSources) {

						if (patient.getNAME() != null) {
							if (fdcount < 29) {
								GeneReportDataPojo fd40 = new GeneReportDataPojo();
								fd40.setCATEGORIES(patient.getCATEGORIES());
								fd40.setNAME(patient.getNAME());
								fd40.setSUMMARY(patient.getSUMMARY());
								fd40.setSUB_PRI(patient.getSUB_PRI());
								fd40.setREPORT_STATUS(patient.getREPORT_STATUS());
								Fd0.add(fd40);
								fdcount = fdcount + 1;
							} else if (fdcount < 59) {
								GeneReportDataPojo fd80 = new GeneReportDataPojo();
								fd80.setCATEGORIES(patient.getCATEGORIES());
								fd80.setNAME(patient.getNAME());
								fd80.setSUMMARY(patient.getSUMMARY());
								fd80.setSUB_PRI(patient.getSUB_PRI());
								fd80.setREPORT_STATUS(patient.getREPORT_STATUS());

								Fd1.add(fd80);
								fdcount = fdcount + 1;
							} else if (fdcount < 89) {
								GeneReportDataPojo fd120 = new GeneReportDataPojo();
								fd120.setCATEGORIES(patient.getCATEGORIES());
								fd120.setNAME(patient.getNAME());
								fd120.setSUMMARY(patient.getSUMMARY());
								fd120.setSUB_PRI(patient.getSUB_PRI());
								fd120.setREPORT_STATUS(patient.getREPORT_STATUS());
								Fd2.add(fd120);
								fdcount = fdcount + 1;
							} else if (fdcount < 118) {
								GeneReportDataPojo fd160 = new GeneReportDataPojo();
								fd160.setCATEGORIES(patient.getCATEGORIES());
								fd160.setNAME(patient.getNAME());
								fd160.setSUMMARY(patient.getSUMMARY());
								fd160.setSUB_PRI(patient.getSUB_PRI());
								fd160.setREPORT_STATUS(patient.getREPORT_STATUS());
								Fd3.add(fd160);
								fdcount = fdcount + 1;
							} else if (fdcount < 148) {
								GeneReportDataPojo fd200 = new GeneReportDataPojo();
								fd200.setCATEGORIES(patient.getCATEGORIES());
								fd200.setNAME(patient.getNAME());
								fd200.setSUMMARY(patient.getSUMMARY());
								fd200.setSUB_PRI(patient.getSUB_PRI());
								fd200.setREPORT_STATUS(patient.getREPORT_STATUS());
								Fd4.add(fd200);
								fdcount = fdcount + 1;
							} else if (fdcount < 176) {
								GeneReportDataPojo fd240 = new GeneReportDataPojo();
								fd240.setCATEGORIES(patient.getCATEGORIES());
								fd240.setNAME(patient.getNAME());
								fd240.setSUMMARY(patient.getSUMMARY());
								fd240.setSUB_PRI(patient.getSUB_PRI());
								fd240.setREPORT_STATUS(patient.getREPORT_STATUS());
								Fd5.add(fd240);
								fdcount = fdcount + 1;
							} else if (fdcount < 200) {
								GeneReportDataPojo fd280 = new GeneReportDataPojo();
								fd280.setCATEGORIES(patient.getCATEGORIES());
								fd280.setNAME(patient.getNAME());
								fd280.setSUMMARY(patient.getSUMMARY());
								fd280.setSUB_PRI(patient.getSUB_PRI());
								fd280.setREPORT_STATUS(patient.getREPORT_STATUS());
								Fd6.add(fd280);
								fdcount = fdcount + 1;
							} else if (fdcount < 225) {
								GeneReportDataPojo fd320 = new GeneReportDataPojo();
								fd320.setCATEGORIES(patient.getCATEGORIES());
								fd320.setNAME(patient.getNAME());
								fd320.setSUMMARY(patient.getSUMMARY());
								fd320.setSUB_PRI(patient.getSUB_PRI());
								fd320.setREPORT_STATUS(patient.getREPORT_STATUS());
								Fd7.add(fd320);
								fdcount = fdcount + 1;
							} else if (fdcount < 250) {
								GeneReportDataPojo fd360 = new GeneReportDataPojo();
								fd360.setCATEGORIES(patient.getCATEGORIES());
								fd360.setNAME(patient.getNAME());
								fd360.setSUMMARY(patient.getSUMMARY());
								fd360.setSUB_PRI(patient.getSUB_PRI());
								fd360.setREPORT_STATUS(patient.getREPORT_STATUS());
								Fd8.add(fd360);
								fdcount = fdcount + 1;
							} else if (fdcount < 270) {
								GeneReportDataPojo fd400 = new GeneReportDataPojo();
								fd400.setCATEGORIES(patient.getCATEGORIES());
								fd400.setNAME(patient.getNAME());
								fd400.setSUMMARY(patient.getSUMMARY());
								fd400.setSUB_PRI(patient.getSUB_PRI());
								fd400.setREPORT_STATUS(patient.getREPORT_STATUS());
								Fd9.add(fd400);
								fdcount = fdcount + 1;
							} else if (fdcount < 292) {
								GeneReportDataPojo fd440 = new GeneReportDataPojo();
								fd440.setCATEGORIES(patient.getCATEGORIES());
								fd440.setNAME(patient.getNAME());
								fd440.setSUMMARY(patient.getSUMMARY());
								fd440.setSUB_PRI(patient.getSUB_PRI());
								fd440.setREPORT_STATUS(patient.getREPORT_STATUS());
								Fd10.add(fd440);
								fdcount = fdcount + 1;
							} else if (fdcount < 320) {
								GeneReportDataPojo fd480 = new GeneReportDataPojo();
								fd480.setCATEGORIES(patient.getCATEGORIES());
								fd480.setNAME(patient.getNAME());
								fd480.setSUMMARY(patient.getSUMMARY());
								fd480.setSUB_PRI(patient.getSUB_PRI());
								fd480.setREPORT_STATUS(patient.getREPORT_STATUS());
								Fd11.add(fd480);
								fdcount = fdcount + 1;
							} else if (fdcount > 340) {
								GeneReportDataPojo fd = new GeneReportDataPojo();
								fd.setCATEGORIES(patient.getCATEGORIES());
								fd.setNAME(patient.getNAME());
								fd.setSUMMARY(patient.getSUMMARY());
								fd.setSUB_PRI(patient.getSUB_PRI());
								fd.setREPORT_STATUS(patient.getREPORT_STATUS());
								Fd12.add(fd);
							}
						}
					}
					List<GeneReportDataPojo> fdData = null;
					for (int i = 0; i < 14; i++) {
						if (i == 0) {
							fdData = Fd0;
						} else if (i == 1) {
							fdData = Fd1;
						} else if (i == 2) {
							fdData = Fd2;
						} else if (i == 3) {
							fdData = Fd3;
						} else if (i == 4) {
							fdData = Fd4;
						} else if (i == 5) {
							fdData = Fd5;
						} else if (i == 6) {
							fdData = Fd6;
						} else if (i == 7) {
							fdData = Fd7;
						} else if (i == 8) {
							fdData = Fd8;
						} else if (i == 9) {
							fdData = Fd9;
						} else if (i == 10) {
							fdData = Fd10;
						} else if (i == 11) {
							fdData = Fd11;
						} else {
							fdData = Fd12;
						}
						document.setMargins(30f, 30f, 18f, 18f);
						document.newPage();
						PdfPTable FoodSourcesReport = new PdfPTable(2);
						FoodSourcesReport.setWidths(new float[] { 6.0f, 3.0f });
						FoodSourcesReport.setWidthPercentage(100);
						FoodSourcesReport.setHeaderRows(1);
						FoodSourcesReport.setTotalWidth(100);
						FoodSourcesReport.getDefaultCell().setBorderWidth(1f);
						FoodSourcesReport.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
						String[] FoodSourcesReport_header = new String[] { "FOOD SOURCES" };
						FoodSourcesReport.setSplitLate(false);
						for (String foodhead : FoodSourcesReport_header) {
							PdfPCell food_headerCell = new PdfPCell();
							food_headerCell = new PdfPCell(new Phrase(foodhead, Pageboldheader));
							food_headerCell.setBackgroundColor(new BaseColor(214, 186, 159));
							food_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							food_headerCell.setFixedHeight(35);
							food_headerCell.setPaddingTop(8);
							food_headerCell.setColspan(2);
							food_headerCell.setBorder(PdfPCell.NO_BORDER);
							food_headerCell.setBorder(PdfPCell.BOTTOM);
							FoodSourcesReport.addCell(food_headerCell);
						}
						for (GeneReportDataPojo foodobj : fdData) {
							if (foodobj.getSUB_PRI() != null && foodobj.getSUB_PRI() == 1) {
								if (!foodobj.getSUMMARY().equalsIgnoreCase("NA")) {
									PdfPCell FoodSourcesReportCell1 = new PdfPCell();
									Paragraph FD_cat = new Paragraph();
									FD_cat.add(new Chunk(foodobj.getCATEGORIES(), calibriregulartableoutcomebold));
									FD_cat.setAlignment(Element.ALIGN_MIDDLE);
									FoodSourcesReportCell1.addElement(FD_cat);
									FoodSourcesReportCell1.setBackgroundColor(new BaseColor(252, 213, 180));
									FoodSourcesReportCell1.setPaddingLeft(20);
									FoodSourcesReportCell1.setUseAscender(true);
									FoodSourcesReportCell1.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
									FoodSourcesReportCell1.setFixedHeight(20);
									FoodSourcesReportCell1.setBorder(PdfPCell.NO_BORDER);
									FoodSourcesReportCell1.setBorder(PdfPCell.BOTTOM | PdfPCell.RIGHT | PdfPCell.TOP);
									FoodSourcesReport.addCell(FoodSourcesReportCell1);
									PdfPCell FoodSourcesReportCell2 = new PdfPCell();
									Paragraph SUB_cat = new Paragraph();
									SUB_cat.add(new Chunk(foodobj.getREPORT_STATUS(), calibriregulartableoutcomebold));
									FoodSourcesReportCell2.addElement(SUB_cat);
									FoodSourcesReportCell2.setBackgroundColor(new BaseColor(252, 213, 180));
									FoodSourcesReportCell2.setUseAscender(true);
									FoodSourcesReportCell2.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
									FoodSourcesReportCell2.setFixedHeight(20);
									FoodSourcesReportCell2.setPaddingLeft(5);
									FoodSourcesReportCell2.setBorder(PdfPCell.NO_BORDER);
									FoodSourcesReportCell2.setBorder(PdfPCell.BOTTOM | PdfPCell.TOP);
									FoodSourcesReport.addCell(FoodSourcesReportCell2);
								} else {
									PdfPCell FoodSourcesReportCell1 = new PdfPCell();
									Paragraph phe_cat = new Paragraph();
									phe_cat.add(new Chunk(foodobj.getCATEGORIES(), calibriregulartableoutcomebold));
									phe_cat.setAlignment(Element.ALIGN_MIDDLE);
									FoodSourcesReportCell1.addElement(phe_cat);
									FoodSourcesReportCell1.setBackgroundColor(new BaseColor(252, 213, 180));
									FoodSourcesReportCell1.setPaddingLeft(5);
									FoodSourcesReportCell1.setHorizontalAlignment((PdfPCell.ALIGN_CENTER));
									FoodSourcesReportCell1.setFixedHeight(20);
									FoodSourcesReportCell1.setColspan(2);
									FoodSourcesReportCell1.setUseAscender(true);
									FoodSourcesReportCell1.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
									FoodSourcesReportCell1.setBorder(PdfPCell.NO_BORDER);
									FoodSourcesReportCell1.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
									FoodSourcesReport.addCell(FoodSourcesReportCell1);
								}
							}
							if (!foodobj.getSUMMARY().equalsIgnoreCase("NA")) {
								if ((foodobj.getNAME().equalsIgnoreCase("Iced tea (350 ml)"))
										&& (foodobj.getSUMMARY().contains("33 g"))) {
									PdfPCell FoodSourcesReportCell3 = new PdfPCell();
									Paragraph src_name_para = new Paragraph();
									src_name_para.add(new Chunk(foodobj.getNAME(), calibriregulartableoutcome));
									src_name_para.setAlignment(Element.ALIGN_MIDDLE);
									FoodSourcesReportCell3.addElement(src_name_para);
									FoodSourcesReportCell3.setPaddingLeft(5);
									FoodSourcesReportCell3.setUseAscender(true);
									FoodSourcesReportCell3.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
									FoodSourcesReportCell3.setFixedHeight(20);
									FoodSourcesReportCell3.setBorder(PdfPCell.NO_BORDER);
									FoodSourcesReportCell3.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM | PdfPCell.RIGHT);
									FoodSourcesReport.addCell(FoodSourcesReportCell3);
									PdfPCell FoodSourcesReportCell4 = new PdfPCell();
									Paragraph amt_para = new Paragraph();
									amt_para.add(new Chunk(foodobj.getSUMMARY(), calibriregulartableoutcome));
									FoodSourcesReportCell4.addElement(amt_para);
									FoodSourcesReportCell4.setUseAscender(true);
									FoodSourcesReportCell4.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
									FoodSourcesReportCell4.setPaddingLeft(5);
									FoodSourcesReportCell4.setFixedHeight(20);
									FoodSourcesReportCell4.setBorder(PdfPCell.NO_BORDER);
									FoodSourcesReportCell4.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
									FoodSourcesReport.addCell(FoodSourcesReportCell4);
									PdfPCell addFoodSourcesReportCell3 = new PdfPCell();
									Paragraph table_para = new Paragraph();
									table_para.add(new Chunk("Note:", calibriregulartableoutcome));
									table_para.add(
											new Chunk("\n * mcg: microgram (1mg=1000mcg)", calibriregulartableoutcome));
									table_para.add(new Chunk(
											"\n ** IU: International unit (a measure of biological activity and is different for each substance)",
											calibriregulartableoutcome));
									table_para.setAlignment(Element.ALIGN_MIDDLE);
									addFoodSourcesReportCell3.addElement(table_para);
									addFoodSourcesReportCell3.setPaddingLeft(20);
									addFoodSourcesReportCell3.setUseAscender(true);
									addFoodSourcesReportCell3.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
									addFoodSourcesReportCell3.setFixedHeight(50);
									addFoodSourcesReportCell3.setColspan(2);
									addFoodSourcesReportCell3.setBorder(PdfPCell.NO_BORDER);
									addFoodSourcesReportCell3.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
									FoodSourcesReport.addCell(addFoodSourcesReportCell3);
								} else {
									PdfPCell FoodSourcesReportCell3 = new PdfPCell();
									Paragraph src_name_para = new Paragraph();
									src_name_para.add(new Chunk(foodobj.getNAME(), calibriregulartableoutcome));
									src_name_para.setAlignment(Element.ALIGN_MIDDLE);
									FoodSourcesReportCell3.addElement(src_name_para);
									FoodSourcesReportCell3.setPaddingLeft(5);
									FoodSourcesReportCell3.setUseAscender(true);
									FoodSourcesReportCell3.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
									FoodSourcesReportCell3.setFixedHeight(20);
									FoodSourcesReportCell3.setBorder(PdfPCell.NO_BORDER);
									FoodSourcesReportCell3.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM | PdfPCell.RIGHT);
									FoodSourcesReport.addCell(FoodSourcesReportCell3);
									PdfPCell FoodSourcesReportCell4 = new PdfPCell();
									Paragraph amt_para = new Paragraph();
									amt_para.add(new Chunk(foodobj.getSUMMARY(), calibriregulartableoutcome));
									FoodSourcesReportCell4.addElement(amt_para);
									FoodSourcesReportCell4.setPaddingLeft(5);
									FoodSourcesReportCell4.setUseAscender(true);
									FoodSourcesReportCell4.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
									FoodSourcesReportCell4.setFixedHeight(20);
									FoodSourcesReportCell4.setBorder(PdfPCell.NO_BORDER);
									FoodSourcesReportCell4.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
									FoodSourcesReport.addCell(FoodSourcesReportCell4);
								}
							} else {
								PdfPCell FoodSourcesReportCell3 = new PdfPCell();
								Paragraph src_name_para = new Paragraph(10);
								src_name_para.add(new Chunk(foodobj.getNAME(), calibriregulartableoutcome));
								src_name_para.setIndentationRight(5f);
								FoodSourcesReportCell3.addElement(src_name_para);
								FoodSourcesReportCell3.setColspan(2);
								FoodSourcesReportCell3.setPadding(5f);
								FoodSourcesReportCell3.setUseAscender(true);
								FoodSourcesReportCell3.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
								FoodSourcesReportCell3.setPaddingLeft(5);
								FoodSourcesReportCell3.setBorder(PdfPCell.NO_BORDER);
								FoodSourcesReportCell3.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
								FoodSourcesReport.addCell(FoodSourcesReportCell3);
							}
						}
						document.add(FoodSourcesReport);
					}

					document.newPage();
					String gloss_sep_img = "C:/Genetics_IMAGES/v2.3/Gloss.jpg";
					Image gloss_sep = Image.getInstance(gloss_sep_img);
					gloss_sep.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
					gloss_sep.setAbsolutePosition(0, 0);
					document.add(gloss_sep);
					int glocount = 0;
					for (GeneReportDataPojo patient : Glossary) {

						if (patient.getNAME() != null) {
							if (glocount < 20) {
								GeneReportDataPojo gloss1 = new GeneReportDataPojo();
								gloss1.setNAME(patient.getNAME());
								gloss1.setSUMMARY(patient.getSUMMARY());
								patienthealthDatalist14.add(gloss1);
								glocount = glocount + 1;
							} else {
								GeneReportDataPojo gloss2 = new GeneReportDataPojo();
								gloss2.setNAME(patient.getNAME());
								gloss2.setSUMMARY(patient.getSUMMARY());
								patienthealthDatalist15.add(gloss2);
								glocount = glocount + 1;
							}

						}
					}
					List<GeneReportDataPojo> glossaryGeneData = null;
					for (int i = 0; i < 2; i++) {
						if (i == 0) {
							glossaryGeneData = patienthealthDatalist14;
						} else if (i == 1) {
							glossaryGeneData = patienthealthDatalist15;
						}
						document.setMargins(30f, 30f, 18f, 18f);
						document.newPage();
						PdfPTable glossaryTable = new PdfPTable(2);
						glossaryTable.setWidths(new float[] { 3.0f, 6.0f });
						glossaryTable.setHeaderRows(1);
						glossaryTable.setWidthPercentage(100);
						glossaryTable.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
						glossaryTable.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
						glossaryTable.getDefaultCell().setBorderWidth(1f);
						glossaryTable.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
						String[] glossary_header = new String[] { "GLOSSARY" };
						glossaryTable.setSplitLate(false);
						for (String gloshead : glossary_header) {
							PdfPCell glossary_headerCell = new PdfPCell();
							glossary_headerCell = new PdfPCell(new Phrase(gloshead, Pageboldheader));
							glossary_headerCell.setBackgroundColor(new BaseColor(214, 186, 159));
							glossary_headerCell.setUseAscender(true);
							glossary_headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							glossary_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							glossary_headerCell.setFixedHeight(35);
							glossary_headerCell.setColspan(2);
							glossary_headerCell.setBorder(PdfPCell.NO_BORDER);
							glossary_headerCell.setBorder(PdfPCell.BOTTOM);
							glossaryTable.addCell(glossary_headerCell);
						}
						for (GeneReportDataPojo gloobj : glossaryGeneData) {
							PdfPCell glossary_gene_cell = new PdfPCell();
							glossary_gene_cell = new PdfPCell(
									new Phrase(gloobj.getNAME(), calibriregulartableoutcomebold));
							glossary_gene_cell.setPaddingLeft(5);
							glossary_gene_cell.setUseAscender(true);
							glossary_gene_cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							glossary_gene_cell.setBorder(PdfPCell.NO_BORDER);
							glossary_gene_cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM | PdfPCell.RIGHT);
							glossaryTable.addCell(glossary_gene_cell);
							PdfPCell glossary_gene_cell_desc = new PdfPCell();
							Paragraph glossary_gene_cell_desc_para = new Paragraph(12);
							glossary_gene_cell_desc_para.setAlignment(Element.ALIGN_JUSTIFIED);
							glossary_gene_cell_desc_para
									.add(new Chunk(gloobj.getSUMMARY(), calibriregulartableoutcome));
							glossary_gene_cell_desc_para.setIndentationRight(25f);
							glossary_gene_cell_desc.addElement(glossary_gene_cell_desc_para);
							glossary_gene_cell_desc.setPaddingTop(7);
							glossary_gene_cell_desc.setPaddingBottom(7);
							glossary_gene_cell_desc.setPaddingLeft(5);
							glossary_gene_cell_desc.setUseAscender(true);
							glossary_gene_cell_desc.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							glossary_gene_cell_desc.setBorder(PdfPCell.TOP | PdfPCell.NO_BORDER);
							glossary_gene_cell_desc.setBorder(PdfPCell.BOTTOM);
							glossaryTable.addCell(glossary_gene_cell_desc);
						}
						document.add(glossaryTable);
					}
					/*
					 * document.newPage(); PdfPTable HindiRefTable = new PdfPTable(2);
					 * HindiRefTable.setWidths(new float[] { 5.0f, 4.0f });
					 * HindiRefTable.setHeaderRows(1); HindiRefTable.setWidthPercentage(100);
					 * HindiRefTable.getDefaultCell().setBorderWidth(1f);
					 * HindiRefTable.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
					 * HindiRefTable.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
					 * HindiRefTable.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
					 * String[] HindiRef_header = new String[] {
					 * "COMMON HINDI NAMES OF SOME OF THE TERMS", "TERM USED IN REPORT",
					 * "COMMON NAME" }; for (String hinhead : HindiRef_header) { PdfPCell
					 * hindiRef_headerCell = new PdfPCell(); if
					 * (hinhead.equalsIgnoreCase("COMMON HINDI NAMES OF SOME OF THE TERMS")) {
					 * hindiRef_headerCell = new PdfPCell( new
					 * Phrase("COMMON HINDI NAMES OF SOME OF THE TERMS", Pageboldheader));
					 * hindiRef_headerCell.setBackgroundColor(new BaseColor(214, 186, 159));
					 * hindiRef_headerCell.setUseAscender(true);
					 * hindiRef_headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE); ;
					 * hindiRef_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					 * hindiRef_headerCell.setColspan(2); hindiRef_headerCell.setFixedHeight(35);
					 * hindiRef_headerCell.setBorder(PdfPCell.NO_BORDER);
					 * hindiRef_headerCell.setBorder(PdfPCell.BOTTOM); } else { hindiRef_headerCell
					 * = new PdfPCell(new Phrase(hinhead, fontoftableboldheader));
					 * hindiRef_headerCell.setBackgroundColor(new BaseColor(251, 223, 151));
					 * hindiRef_headerCell.setUseAscender(true);
					 * hindiRef_headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					 * hindiRef_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					 * hindiRef_headerCell.setFixedHeight(25);
					 * hindiRef_headerCell.setBorder(PdfPCell.NO_BORDER); if
					 * (hinhead.equalsIgnoreCase("TERM USED IN REPORT")) {
					 * hindiRef_headerCell.setBorder(PdfPCell.BOTTOM | PdfPCell.RIGHT); } else {
					 * hindiRef_headerCell.setBorder(PdfPCell.BOTTOM); } }
					 * HindiRefTable.addCell(hindiRef_headerCell); } for (GeneReportDataPojo hrbj :
					 * HindiRef) { PdfPCell hindiRef_gene_cell = new PdfPCell(); hindiRef_gene_cell
					 * = new PdfPCell(new Phrase(hrbj.getNAME(), calibriregulartableoutcomebold));
					 * hindiRef_gene_cell.setUseAscender(true);
					 * hindiRef_gene_cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					 * hindiRef_gene_cell.setPaddingLeft(5); hindiRef_gene_cell.setFixedHeight(25);
					 * hindiRef_gene_cell.setBorder(PdfPCell.NO_BORDER);
					 * hindiRef_gene_cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM |
					 * PdfPCell.RIGHT); HindiRefTable.addCell(hindiRef_gene_cell); PdfPCell
					 * hindiRef_gene_cell_desc = new PdfPCell(); Paragraph hindi_gene_cell_desc_para
					 * = new Paragraph(12); hindi_gene_cell_desc_para.add(new
					 * Chunk(hrbj.getSUMMARY(), calibriregulartableoutcome));
					 * hindiRef_gene_cell_desc.addElement(hindi_gene_cell_desc_para);
					 * hindiRef_gene_cell_desc.setPaddingLeft(5);
					 * hindiRef_gene_cell_desc.setUseAscender(true);
					 * hindiRef_gene_cell_desc.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					 * hindiRef_gene_cell_desc.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					 * hindiRef_gene_cell_desc.setFixedHeight(25);
					 * hindiRef_gene_cell_desc.setBorder(PdfPCell.NO_BORDER);
					 * hindiRef_gene_cell_desc.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
					 * HindiRefTable.addCell(hindiRef_gene_cell_desc); }
					 * document.add(HindiRefTable);
					 */
					List<GeneReportDataPojo> patientNutriGeneData = null;
					for (int i = 0; i < 2; i++) {
						if (i == 0) {
							patientNutriGeneData = patienthealthDatalist11;
						} else if (i == 1) {
							if (i == 1 && patienthealthDatalist12.size() > 1) {
								patientNutriGeneData = patienthealthDatalist12;
								// break ;
							} else {
								logger.info("should exist");
								break;
							}
						}
						document.setMargins(30f, 30f, 18f, 18f);
						document.newPage();
						PdfPTable nutri_gene_table = new PdfPTable(2);
						nutri_gene_table.setWidths(new float[] { 4.0f, 5.0f });
						nutri_gene_table.setHeaderRows(1);
						nutri_gene_table.setWidthPercentage(100);
						nutri_gene_table.getDefaultCell().setBorderWidth(1f);
						nutri_gene_table.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
						String[] nutri_gene_header = new String[] { "NUTRITION", "TRAIT", "GENE LIST" };
						nutri_gene_table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
						nutri_gene_table.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
						report3.setSplitLate(false);
						for (String columnfitness_gene_header : nutri_gene_header) {
							PdfPCell nutri_gene_headerCell = new PdfPCell();
							if (columnfitness_gene_header.equalsIgnoreCase("NUTRITION")) {
								nutri_gene_headerCell = new PdfPCell(new Phrase("NUTRITION", Pageboldheader));
								nutri_gene_headerCell.setBackgroundColor(new BaseColor(214, 186, 159));
								nutri_gene_headerCell.setColspan(2);
								nutri_gene_headerCell.setFixedHeight(35);
								nutri_gene_headerCell.setUseAscender(true);
								nutri_gene_headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
								nutri_gene_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								nutri_gene_headerCell.setBorder(PdfPCell.NO_BORDER);
								nutri_gene_headerCell.setBorder(PdfPCell.BOTTOM);
							} else {
								nutri_gene_headerCell = new PdfPCell(
										new Phrase(columnfitness_gene_header, fontoftableboldheader));
								nutri_gene_headerCell.setBackgroundColor(new BaseColor(251, 223, 151));
								nutri_gene_headerCell.setUseAscender(true);
								nutri_gene_headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
								nutri_gene_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								nutri_gene_headerCell.setFixedHeight(35);
								if (columnfitness_gene_header.equalsIgnoreCase("TRAIT")) {
									nutri_gene_headerCell.setBorder(PdfPCell.BOTTOM | PdfPCell.RIGHT);
								} else {
									nutri_gene_headerCell.setBorder(PdfPCell.BOTTOM);
								}
							}
							nutri_gene_table.addCell(nutri_gene_headerCell);
						}
						for (GeneReportDataPojo patient : patientNutriGeneData) {
							PdfPCell nutri_gene_cell = new PdfPCell();
							nutri_gene_cell = new PdfPCell(
									new Phrase(patient.getPHENOTYPE(), calibriregulartableoutcomebold));
							nutri_gene_cell.setUseAscender(true);
							nutri_gene_cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							nutri_gene_cell.setFixedHeight(35);
							nutri_gene_cell.setPaddingLeft(5);
							nutri_gene_cell.setBorder(PdfPCell.NO_BORDER);
							nutri_gene_cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM | PdfPCell.RIGHT);
							nutri_gene_table.addCell(nutri_gene_cell);
							nutri_gene_cell = new PdfPCell(
									new Phrase(patient.getGENE_TESTED(), calibriregulartableoutcome));
							nutri_gene_cell.setUseAscender(true);
							nutri_gene_cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							nutri_gene_cell.setPaddingLeft(5);
							nutri_gene_cell.setFixedHeight(35);
							nutri_gene_cell.setBorder(PdfPCell.NO_BORDER);
							nutri_gene_cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
							nutri_gene_table.addCell(nutri_gene_cell);

						}
						document.add(nutri_gene_table);
					}
					document.setMargins(30f, 30f, 18f, 18f);
					document.newPage();
					PdfPTable fitness_gene_table = new PdfPTable(2);
					fitness_gene_table.setWidths(new float[] { 4.0f, 5.0f });
					fitness_gene_table.setWidthPercentage(100);
					String[] fitness_gene_header = new String[] { "SPORTS", "TRAIT", "GENE LIST" };
					fitness_gene_table.setHeaderRows(2);
					fitness_gene_table.setTotalWidth(100);
					fitness_gene_table.getDefaultCell().setBorderWidth(1f);
					fitness_gene_table.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
					fitness_gene_table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
					fitness_gene_table.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
					for (String columnfitness_gene_header : fitness_gene_header) {
						PdfPCell fitness_gene_headerCell = new PdfPCell();
						if (columnfitness_gene_header.equalsIgnoreCase("SPORTS")) {
							fitness_gene_headerCell = new PdfPCell(new Phrase("SPORTS", Pageboldheader));
							fitness_gene_headerCell.setBackgroundColor(new BaseColor(214, 186, 159));
							fitness_gene_headerCell.setColspan(2);
							fitness_gene_headerCell.setFixedHeight(35);
							fitness_gene_headerCell.setUseAscender(true);
							fitness_gene_headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							fitness_gene_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							fitness_gene_headerCell.setBorder(PdfPCell.NO_BORDER);
							fitness_gene_headerCell.setBorder(PdfPCell.BOTTOM);

						} else {
							fitness_gene_headerCell = new PdfPCell(
									new Phrase(columnfitness_gene_header, fontoftableboldheader));
							fitness_gene_headerCell.setBackgroundColor(new BaseColor(251, 223, 151));
							fitness_gene_headerCell.setUseAscender(true);
							fitness_gene_headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							fitness_gene_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							fitness_gene_headerCell.setFixedHeight(35);
							if (columnfitness_gene_header.equalsIgnoreCase("TRAIT")) {
								fitness_gene_headerCell.setBorder(PdfPCell.BOTTOM | PdfPCell.RIGHT);
							} else {
								fitness_gene_headerCell.setBorder(PdfPCell.BOTTOM);
							}
						}
						fitness_gene_table.addCell(fitness_gene_headerCell);
					}
					for (GeneReportDataPojo patient : patientDatalist) {
						PdfPCell fitness_gene_cell = new PdfPCell();
						if (patient.getTYPE() != null && (patient.getTYPE().equalsIgnoreCase("Fit")
								&& !(patient.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA")))) {
							fitness_gene_cell = new PdfPCell(
									new Phrase(patient.getPHENOTYPE(), calibriregulartableoutcomebold));
							fitness_gene_cell.setUseAscender(true);
							fitness_gene_cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							fitness_gene_cell.setFixedHeight(35);
							fitness_gene_cell.setPaddingLeft(5);
							fitness_gene_cell.setBorder(PdfPCell.NO_BORDER);
							fitness_gene_cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM | PdfPCell.RIGHT);
							fitness_gene_table.addCell(fitness_gene_cell);
							PdfPCell fitness_gene_cell_val = new PdfPCell(
									new Phrase(patient.getGENE_TESTED(), calibriregulartableoutcome));
							fitness_gene_cell_val.setUseAscender(true);
							fitness_gene_cell_val.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							fitness_gene_cell_val.setPaddingLeft(5);
							fitness_gene_cell_val.setFixedHeight(35);
							fitness_gene_cell_val.setBorder(PdfPCell.NO_BORDER);
							fitness_gene_cell_val.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
							fitness_gene_table.addCell(fitness_gene_cell_val);
						}
					}
					document.add(fitness_gene_table);
					document.setMargins(30f, 30f, 18f, 18f);
					document.newPage();
					String disclaim = "C:/Genetics_IMAGES/v2.3/disclaimer.jpg";
					Image disc = Image.getInstance(disclaim);
					disc.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(),
							90);
					document.add(disc);
					document.add(new Paragraph("\n"));
					Paragraph discliamerpara = null;
					discliamerpara = new Paragraph(
							"These Tests screen for select clinically relevant genetic variations in human genomic DNA to assess genetic predisposition or tendency for various nutrition and fitness related parameters. These Tests may require further confirmatory tests and advice of a qualified medical practitioner before any action is taken and Aqua Medical Laboratories shall not be responsible for the same. Genetic risks are merely indicators of the genetic condition of the individual. If data indicates low genetic likelihood for a particular parameter, it does not imply complete protection of that individual from that particular parameter. Similarly, if data indicates a high genetic tendency for a particular parameter, it does not imply certainty to develop that parameter. The likelihood of an individual developing a parameter is substantially dependent on his/her lifestyle and other factors. Genetics is only part of the picture of any individual's state of being. Also, the understanding of genetic information is rapidly evolving and at any given time Aqua Medical Laboratories can only comprehend part of the picture of the role of genetics, and only a trained physician or other health care provider can assess current state of health or health conditions, taking into account all the factors. Further, Aqua Medical Laboratories's services are largely dependent on the assistance provided by Aqua Medical Laboratories's partners depending upon their expertise in the relevant areas which shall cause certain variations in the Test results. Aqua Medical Laboratories shall not be responsible for such variations or for the loss of your Samples or any information, due to malfunction or destruction of data servers or other catastrophic events beyond our control. The individual taking the test shall continue seeking any advice or treatment that he/she has been availing from any other qualified healthcare provider or qualified medical practitioner for any previously diagnosed ailments or health conditions. No part of Aqua Medical Laboratories's services including but not limited to the reports, instructions call, genetic counselling call are intended as a substitute for, nor does it replace, professional medical advice, diagnosis, or treatment. To the maximum extent permitted by applicable law, the services of Aqua Medical Laboratories are provided without warranties of any kind, whether express or implied, including, but not limited to, implied warranties of merchantability, fitness for a purpose, or non-infringement.",
							calibrifonttablelight);
					discliamerpara.setSpacingAfter(10);
					discliamerpara.setAlignment(Element.ALIGN_JUSTIFIED);
					discliamerpara.setIndentationLeft(20f);
					discliamerpara.setIndentationRight(20f);
					document.add(discliamerpara);
					document.newPage();
					String lastimg = "C:/Genetics_IMAGES/b2b/AQUALAB/Aqua_Lab_Last_Page.jpg";
					Image thanksimg = Image.getInstance(lastimg);
					thanksimg.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
					thanksimg.setAbsolutePosition(0, 0);
					document.add(thanksimg);
					document.close();
				} catch (Exception e) {
					e.printStackTrace();
				} finally {
					try {
						file.close();
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
				String result = "failure";

				com.jcraft.jsch.Session session_of_sftp = null;
				Channel channel = null;
				ChannelSftp channelSftp = null;
				String SFTPWORKINGDIR = "/Genetic_SFTP/V2.3/ENGLISH/";

				String SFTPHOST = "172.16.1.252";
				int SFTPPORT = 8711;
				String SFTPUSER = "Ops_Gen";
				String SFTPPASS = "industig@123";

				try {
					if (fileval.exists()) {
						JSch.setLogger(new SftpLogger());
						JSch jsch = new JSch();
						session_of_sftp = jsch.getSession(SFTPUSER, SFTPHOST, SFTPPORT);
						session_of_sftp.setPassword(SFTPPASS);
						java.util.Properties config = new java.util.Properties();
						config.put("StrictHostKeyChecking", "no");
						session_of_sftp.setConfig(config);
						session_of_sftp.connect();
						channel = session_of_sftp.openChannel("sftp");
						channel.connect();
						channelSftp = (ChannelSftp) channel;
						SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
						String dir = simpleDateFormat.format(new Date());
						SftpATTRS attrs = null;
						try {
							attrs = channelSftp.stat(SFTPWORKINGDIR + dir);

						} catch (Exception e) {
							logger.info(SFTPWORKINGDIR + dir + " not found");
						}

						if (attrs != null) {
							SFTPWORKINGDIR = SFTPWORKINGDIR + dir + "/";
							channelSftp.cd(SFTPWORKINGDIR);
							String fileoffinalreport = fileval.getAbsolutePath();
							channelSftp.put(fileoffinalreport, SFTPWORKINGDIR, ChannelSftp.OVERWRITE);
							result = "Sucess";

						} else {
							channelSftp.cd(SFTPWORKINGDIR);
							channelSftp.mkdir(dir);
							SFTPWORKINGDIR = SFTPWORKINGDIR + dir + "/";

							String fileoffinalreport = fileval.getAbsolutePath();
							channelSftp.put(fileoffinalreport, SFTPWORKINGDIR, ChannelSftp.OVERWRITE);
							result = "Sucess";
						}

					} else {
						result = "fail";
					}
				} catch (Exception ex) {
					result = "fail";
					ex.printStackTrace();
				} finally {
					channelSftp.exit();
					channel.disconnect();
					session_of_sftp.disconnect();
				}

				/*
				 * if (result.equalsIgnoreCase("Sucess")) { SFTPWORKINGDIR = "//172.16.1.252" +
				 * SFTPWORKINGDIR + "/" + Barcode + "_" + Name + ".Pdf"; if
				 * (geneticService.updatreportstatus(barcodeno, "Approvedbulk", "English",
				 * barcodelistobj.getREPORT_VERSION(), SFTPWORKINGDIR)) { if
				 * (geneticService.updatreportstatusfollowupmaster(barcodeno, "Approvedbulk",
				 * "Bulk Proceed", "English", barcodelistobj.getREPORT_VERSION())) {
				 * geneticService.UpdateFileSendStatus(barcodeno, "English",
				 * barcodelistobj.getREPORT_VERSION()); } } else {
				 * logger.info("something wrong  status"); } }
				 */

			}

			// send all report and update the same

		}
	}

	@Override
	public void cellLayout(PdfPCell arg0, Rectangle arg1, PdfContentByte[] arg2) {
		// TODO Auto-generated method stub

	}

	@Override
	protected void buildPdfDocument(Map<String, Object> model, Document document, PdfWriter writer,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub

	}

}
