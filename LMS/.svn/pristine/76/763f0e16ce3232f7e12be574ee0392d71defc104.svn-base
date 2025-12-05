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

@Configuration
@ComponentScan({ "com.indus.controller" })
@EnableScheduling
public class CronBulkProcess_HealthHabit_AquaLab_Factor_X extends AbstractITextPdfView implements PdfPCellEvent {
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

	//@Scheduled(cron = "0 37 14 ? * *")
	public void ScheduledBulkProvessing() {

		List<GeneReportDataPojo> ReportData = geneticService.getAllBarcodeForBulkReportOfAquaLab("v2", "English");

		for (GeneReportDataPojo barcodelistobj : ReportData) {
			String barcodeno = barcodelistobj.getBARCODE();

			if (barcodelistobj.getBARCODE() != null && barcodelistobj.getSTATUS() != null) {
				List<GeneReportDataPojo> ListOfGeneReportDataPojo = geneticService
						.getListOfGeneReportDataForAquaLab(barcodeno, "English", barcodelistobj.getREPORT_VERSION());
				List<GeneReportDataPojo> ListOfGeneNutriReportDataPojo = geneticService
						.getListOfGenNutriReportDataForAquaLab(barcodeno, "English",
								barcodelistobj.getREPORT_VERSION());
				@SuppressWarnings({ "unchecked", "rawtypes" })
				List<GeneReportDataPojo> SemiFinalReport = new ArrayList(ListOfGeneReportDataPojo);
				SemiFinalReport.addAll(ListOfGeneNutriReportDataPojo);
				Collections.sort(SemiFinalReport, new GeneReportDataPojoComparatoer());
				List<GeneReportDataPojo> patientDatalist = (List<GeneReportDataPojo>) SemiFinalReport;
				List<GeneReportDataPojo> FoodSources = geneticService.getListOfFoodSourcesDataForGlobalForHealthAndHabit("English",
						"v2");
				List<GeneReportDataPojo> Glossary = geneticService.getListOfListOfGlossaryForGlobalForHealthAndHabit("English", "v2");
				List<GeneReportDataPojo> HindiRef = geneticService.getListOfHindiRefForGlobal("English", "v2");
				Map<String, List<GeneReportDataPojo>> version2data = new HashMap<String, List<GeneReportDataPojo>>();
				version2data.put("dynamicdata", patientDatalist);
				version2data.put("foodsource", FoodSources);
				version2data.put("glossary", Glossary);
				version2data.put("hindiRef", HindiRef);
				String Barcode = patientDatalist.get(0).getBARCODE();
				String Name = patientDatalist.get(0).getNAME();
				FileOutputStream file = null;

				try {

					fileval = new File("D://AQUALAB//" + "IHP00000000" + "_" + "XXX XXX XXX" + ".Pdf");
					file = new FileOutputStream(fileval);
					com.itextpdf.text.Rectangle pagesize = new com.itextpdf.text.Rectangle(540, 760);
					Document document = new Document(pagesize);
					PdfWriter writer = PdfWriter.getInstance(document, file);
					Name = Name.trim().toUpperCase();
					String name_array[] = Name.split(" ", 2);
					String USER_PASS = "indus";

					//String USER_PASS = barcodeno.toLowerCase();
					System.out.println("USER_PASS=" + USER_PASS);
					writer.setEncryption(null, null, PdfWriter.ALLOW_PRINTING,
							PdfWriter.ENCRYPTION_AES_128);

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
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 10);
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
					List<GeneReportDataPojo> patienthealthDatalist8 = new ArrayList<GeneReportDataPojo>();
					List<GeneReportDataPojo> patienthealthDatalist9 = new ArrayList<GeneReportDataPojo>();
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
					String header_imgstring = "C:/Genetics_IMAGES/b2b/AQUALAB/Aqua_Lab_Factor_X.jpg";
					Image header_img = Image.getInstance(header_imgstring);
					header_img.scaleToFit(
							document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), 5);
					header_img.scalePercent(10f);
					LineSeparator separator = new LineSeparator();
					separator.setPercentage(98);
					separator.setLineColor(BaseColor.LIGHT_GRAY);

					String IMG1 = "C:/Genetics_IMAGES/b2b/AQUALAB/Aqua_Lab_Factor_X.jpg";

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
							WordUtils.capitalizeFully("Xxx xxx xxx"), boldFontofTable)); //patientDatalist.get(0).getNAME().trim())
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

					Infotable.addCell(getCell("Male", boldFontofTable)); //patientDatalist.get(0).getGENDER()
					Infotable.addCell(getCell("00", boldFontofTable)); //patientDatalist.get(0).getAGE()
					Infotable.addCell(getCell("IHP00000000", boldFontofTable)); //barcodelistobj.getBARCODE()
					Infotable.addCell(getCell(formatter.format(date), boldFontofTable));

					Infotable.setTotalWidth(500f);
					Infotable.writeSelectedRows(0, -1, 50, 100, writer.getDirectContent());
					document.setMargins(30f, 30f, 24f, 18f);

					document.newPage();
					String IMG3 = "C:/Genetics_IMAGES/v2/Und.png";
					Image img3 = Image.getInstance(IMG3);
					img3.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(),
							150);
					document.add(img3);
					String REPORT_VERSION = patientDatalist.get(0).getREPORT_VERSION();
					Paragraph paragraph = null;
					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						paragraph = new Paragraph(
								"Human health is the result of a complex interaction between Genetics and the Environment (which comprises lifestyle, diet, habits, activity level, stress, exposures etc.). Not only health, almost every human trait has a genetic component. Genetics is thus one of the most critical factors that will determine what will be the color of your eye, which foods you will like, which health conditions you are at risk for and how your body will respond to environmental or behavioral factors like exercise. Your genes, nutrition, and training, together play a vital role in your well-being.",
								fontofsecondpage);
					} else {
						paragraph = new Paragraph(
								"Human health is the result of a complex interaction between Genetics and the Environment (which comprises lifestyle, diet, habits, activity level, stress, exposures etc.). Not only health, almost every human trait has a genetic component. Genetics is thus one of the most critical factors that will determine what will be the color of your eye, which foods you will like, which diseases you are at risk for and how your body will respond to environmental or behavioral factors like exercise. Your genes, nutrition, and training, together play a vital role in your well-being.",
								fontofsecondpage);

					}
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
							"Our body is made up of trillions of cells which are the small units that make up all living things. Inside each cell, there is a nucleus, which contains the genetic information encoded by DNA (deoxyribonucleic acid). Entire DNA is folded into 23 pairs of chromosomes. A gene is segment of DNA molecule present on chromosome that determines your traits and contains the instructions for how, when and where your body makes each of the thousands of proteins. Proteins are essential for life and perform a huge variety of jobs. Each gene comprises thousands of combinations of four letters that make up your genetic code: A, T, C, and G. Each gene's code combines these  “letters” in various ways, spelling out the  “words” that specify which amino acid is needed at every step in the process of making the proteins required for your body to develop and function.",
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
					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						paragraph = new Paragraph(
								"Genetic variation is a term used to describe the variation in the DNA sequence. We all share very similar DNA with one another, 99% in fact. But it's the 1% of variations that makes each of us unique. Genetic variation results in different forms of a gene that are called as alleles. We have two alleles at each genetic locus (position on a chromosome), with one allele inherited from each parent. Each pair of alleles represents the genotype at a particular locus.",
								fontofsecondpage);
					} else {
						paragraph = new Paragraph(
								"Genetic variation is a term used to describe the variation in the DNA sequence. We all share very similar DNA with one another, 99% in fact. But it's the 1% of variations that makes each of us unique. Genetic variation results in different forms of a gene that are called as alleles. We have two alleles at each genetic locus (position on a chromosome), with one allele inherited from each parent. Each pair of alleles represents the genotype of a specific gene.",
								fontofsecondpage);
					}
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(3);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						paragraph = new Paragraph(
								"Genetic variation that is present in at least one percent of the healthy population is called as polymorphism. There are many types of genetic variations but Single Nucleotide Polymorphisms (SNPs) are the most important class of genetic variants. In SNPs, one genetic  “letter” called nucleotides (A, T, C, or G) may be replaced by another. This single nucleotide change in DNA may lead to altered processes in the body, just like changing one alphabet in a word can completely change its meaning. For example as in the GOAT/COAT example, the meaning completely changes when ‘G’ is replaced by ‘C’ though the other three alphabets remain the same in both words. Certain genetic variants are more common in specific populations and therefore people there may have similar traits or certain health conditions or traits are more prevalent in those populations.",
								fontofsecondpage);
					} else {
						paragraph = new Paragraph(
								"Gene variation that is present in at least one percent of the healthy population is called as polymorphism. There are many types of genetic variations but Single Nucleotide Polymorphisms (SNPs) are the most important class of genetic variants. In SNPs, one genetic  “letter” called nucleotides (A, T, C, or G) may be replaced by another. This single nucleotide change in DNA may lead to altered processes in the body, just like changing one alphabet in a word can completely change its meaning. For example as in the GOAT/COAT example, the meaning completely changes when ‘G’ is replaced by ‘C’ though the other three alphabets remain the same in both words. Certain genetic variants are more common in specific populations and therefore people there may have similar traits or certain diseases are more common in those populations.",
								fontofsecondpage);

					}
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(15);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					paragraph = new Paragraph("Are genetic variations always  “Bad”?", fontofsecondpagebold);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						paragraph = new Paragraph(
								"Genetic variants should not be thought of as  “good ” or  “bad,” rather genetic variants are simply the different forms of the same gene. Some genetic variants produce unfavorable effects like increasing the risk of certain health conditions (risk variants) while the others may produce favorable effects like protecting against some health condition (protective variants). Depending upon the genotype (which alleles of the gene is present), an individual can have different genetic tendencies for various traits.",
								fontofsecondpage);
					} else {
						paragraph = new Paragraph(
								"Genetic variants should not be thought of as  “good” or  “bad,” rather genetic variants are simply the different forms of the same genes. Some genetic variants produce unfavorable effects like increasing the risk of certain diseases (risk variants) while the others may produce favorable effects like protecting against a disease (protective variants). Depending upon the genotype (which alleles of the gene is present), an individual can have different genetic tendencies for various traits.",
								fontofsecondpage);

					}
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					paragraph.setLeading(14);
					document.add(paragraph);

					document.setMargins(30f, 30f, 20f, 18f);
					document.newPage();
					String IMG4 = "C:/Genetics_IMAGES/v2/Und.png";
					Image img4 = Image.getInstance(IMG4);
					img4.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(),
							150);
					document.add(img4);
					paragraph = new Paragraph("What is Factor X ?", fontofsecondpagebold);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						paragraph = new Paragraph(
								"Factor X is a direct-to-consumer genetic test which informs about genetic tendencies of your body. This genetic information is important for making right health and wellness choices. There are some health conditions which you can prevent, if you act in time. Your Factor X report will tell you where you should focus from prevention and surveillance point of view as it reports your genetic risks on various health conditions. Certain habit like alcohol consumption is also influenced by genetics. Factor X report will highlight your tendencies for various habits so that you can alert yourself and take proper measures to avoid any type of addiction.",
								fontofsecondpage);
					}
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(15);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					/*paragraph = new Paragraph(
							"Your genes also determine your sport profile, the metabolic and even the overall benefit of the exercise for your body. Based on these results, you can optimize your workouts, discovering what types of exercise your body is best prepared for and in which you have to take special care if you want to avoid certain injuries. Factor X testing thus empowers you to identify where you are on your journey towards achieving optimal health.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(15);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);*/
					paragraph = new Paragraph(
							"How is my genetic information decoded to know my genetic risks in Factor X ?",
							fontofsecondpagebold);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						paragraph = new Paragraph(
								"The key is to know which form of the genes you carry, so that you can come to know about your genetic risks and tendencies for various health conditions and traits. The process of identifying the genotype at various genetic positions is known as genotyping. In Factor X test, one or more genetic variants (both risk variants and protective variants) which have been proved to be associated with a health condition or trait through published scientific studies are selected and your DNA is genotyped to know which alleles you carry. We use state-of-the-art genetic testing procedures to genotype the DNA extracted from your saliva sample. The lab in which the tests are conducted uses advanced technology and follows the good lab practices. Quality control and quality assurance is performed at each step. The genotype data generated in the lab is further analyzed using a robust bioinformatics pipeline (developed and validated at Aqua Medical Laboratories through expert bioinformatics scientist). A statistical method is used to generate a genetic risk score for each parameter in the health section. For the habit section, results are inferred based on your genotype at different genes associated with that trait. A genetic test report is then generated in an easy to understand format which serves as a genetic guide for your well-being. ",
								fontofsecondpage);
					} 
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(15);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					paragraph = new Paragraph("What are different sections in my Factor X report?",
							fontofsecondpagebold);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						Paragraph Com_para = new Paragraph(10);
						Com_para.add(new Chunk(
								"Your Factor X report gives your genetic results on a total of 36 parameters in 2 sections which includes Health parameters (33) and Habit parameters (3). Each of these sections are further subdivided into various sub-categories depending on the type of organ systems affected (in Health Section; e.g. “Neurological Disorders”). First few pages of this report will give you a ",
								fontofsecondpage));
						Com_para.add(new Chunk("Summary of Results ", fontofsecondpagebold));
						Com_para.add(new Chunk(
								"for all the 36 parameters. Detailed report and recommendations based on your genetic results are then elaborated in subsequent pages of the report.",
								fontofsecondpage));
						Com_para.setSpacingAfter(3);
						// Com_para.setIndentationLeft(25f);
						// Com_para.setIndentationRight(25f);
						Com_para.setLeading(14);
						document.add(Com_para);
					} 
					document.setMargins(30f, 30f, 20f, 18f);
					document.newPage();
					String IMG5 = "C:/Genetics_IMAGES/report Print/Und.png";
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
							"In the Habit sections, the results are clear and interpretation is direct. The results report your genetic tendencies for various traits based on the genotype. The results are color coded for ease of understanding.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(15);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);

					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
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
								new Phrase("High risk of Nicotine Dependence", fontofsecondpage));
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
								new Phrase("Moderate risk of Nicotine Dependence", fontofsecondpage));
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
								new Phrase("Low risk of alcohol dependence", fontofsecondpage));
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
						Nutri_stat_cell41 = new PdfPCell(
								new Phrase("Likely to be normal coffee consumer", fontofsecondpage));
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
					} else {
						PdfPTable Nutri_stat_table = new PdfPTable(4);
						Nutri_stat_table.setWidths(new float[] { 3.0f, 1.0f, 1.0f, 3.0f });
						String[] nutri_header = new String[] { "Result", "Result category", "Color code",
								"Result representation in report" };
						Nutri_stat_table.setHeaderRows(1);
						Nutri_stat_table.setTotalWidth(90);
						Nutri_stat_table.getDefaultCell().setBorderWidth(1f);
						Nutri_stat_table.getDefaultCell().setBorderColor(BaseColor.BLACK);
						Nutri_stat_table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
						Nutri_stat_table.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
						for (String header : nutri_header) {
							PdfPCell Nutri_stat_cell = new PdfPCell();
							Nutri_stat_cell = new PdfPCell(new Phrase(header, fontofsecondpagebold));
							Nutri_stat_cell.setFixedHeight(30);
							Nutri_stat_cell.setBorderColor(BaseColor.BLACK);
							Nutri_stat_cell.setUseAscender(true);
							Nutri_stat_cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Nutri_stat_cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							Nutri_stat_table.addCell(Nutri_stat_cell);
						}

						PdfPCell Nutri_stat_cell11 = new PdfPCell();
						Nutri_stat_cell11 = new PdfPCell(
								new Phrase("High risk of Nicotine Dependence", fontofsecondpage));
						Nutri_stat_cell11.setUseAscender(true);
						Nutri_stat_cell11.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell11.setFixedHeight(30);
						// Nutri_stat_cell11.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Nutri_stat_table.addCell(Nutri_stat_cell11);
						PdfPCell Nutri_stat_cell12 = new PdfPCell();
						Nutri_stat_cell12 = new PdfPCell(new Phrase("High", fontofsecondpage));
						Nutri_stat_cell12.setUseAscender(true);
						Nutri_stat_cell12.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Nutri_stat_cell12.setFixedHeight(30);
						Nutri_stat_cell12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Nutri_stat_table.addCell(Nutri_stat_cell12);
						PdfPCell Nutri_stat_cell13 = new PdfPCell();
						Nutri_stat_cell13 = new PdfPCell(new Phrase("Red", fontofsecondpageRed));
						Nutri_stat_cell13.setUseAscender(true);
						Nutri_stat_cell13.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell13.setFixedHeight(30);
						Nutri_stat_cell13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Nutri_stat_table.addCell(Nutri_stat_cell13);
						PdfPCell Nutri_stat_cell14 = new PdfPCell();
						Nutri_stat_cell14 = new PdfPCell(
								new Phrase("High risk of Nicotine Dependence", fontofsecondpageRed));
						Nutri_stat_cell14.setUseAscender(true);
						Nutri_stat_cell14.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						// Nutri_stat_cell14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Nutri_stat_cell14.setFixedHeight(30);
						Nutri_stat_table.addCell(Nutri_stat_cell14);
						PdfPCell Nutri_stat_cell21 = new PdfPCell();
						Nutri_stat_cell21 = new PdfPCell(
								new Phrase("Moderate risk of Nicotine Dependence", fontofsecondpage));
						Nutri_stat_cell21.setUseAscender(true);
						Nutri_stat_cell21.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell21.setFixedHeight(30);
						// Nutri_stat_cell21.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Nutri_stat_table.addCell(Nutri_stat_cell21);
						PdfPCell Nutri_stat_cell22 = new PdfPCell();
						Nutri_stat_cell22 = new PdfPCell(new Phrase("Medium", fontofsecondpage));
						Nutri_stat_cell22.setUseAscender(true);
						Nutri_stat_cell22.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell22.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Nutri_stat_cell22.setFixedHeight(30);
						Nutri_stat_cell22.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Nutri_stat_table.addCell(Nutri_stat_cell22);
						PdfPCell Nutri_stat_cell23 = new PdfPCell();
						Nutri_stat_cell23 = new PdfPCell(new Phrase("Orange", fontofsecondpageOrange));
						Nutri_stat_cell23.setUseAscender(true);
						Nutri_stat_cell23.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell23.setFixedHeight(30);
						Nutri_stat_cell23.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Nutri_stat_table.addCell(Nutri_stat_cell23);
						PdfPCell Nutri_stat_cell24 = new PdfPCell();
						Nutri_stat_cell24 = new PdfPCell(
								new Phrase("Moderate risk of Nicotine Dependence", fontofsecondpageOrange));
						Nutri_stat_cell24.setUseAscender(true);
						Nutri_stat_cell24.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell24.setFixedHeight(30);
						// Nutri_stat_cell24.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Nutri_stat_table.addCell(Nutri_stat_cell24);
						PdfPCell Nutri_stat_cell31 = new PdfPCell();
						Nutri_stat_cell31 = new PdfPCell(
								new Phrase("Low risk of alcohol dependence", fontofsecondpage));
						Nutri_stat_cell31.setUseAscender(true);
						Nutri_stat_cell31.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell31.setFixedHeight(30);
						// Nutri_stat_cell31.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Nutri_stat_table.addCell(Nutri_stat_cell31);
						PdfPCell Nutri_stat_cell32 = new PdfPCell();
						Nutri_stat_cell32 = new PdfPCell(new Phrase("Low", fontofsecondpage));
						Nutri_stat_cell32.setUseAscender(true);
						Nutri_stat_cell32.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell32.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Nutri_stat_cell32.setFixedHeight(30);
						Nutri_stat_cell32.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Nutri_stat_table.addCell(Nutri_stat_cell32);
						PdfPCell Nutri_stat_cell33 = new PdfPCell();
						Nutri_stat_cell33 = new PdfPCell(new Phrase("Green", fontofsecondpageGreen));
						Nutri_stat_cell33.setUseAscender(true);
						Nutri_stat_cell33.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell33.setFixedHeight(30);
						Nutri_stat_cell33.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Nutri_stat_table.addCell(Nutri_stat_cell33);
						PdfPCell Nutri_stat_cell34 = new PdfPCell();
						Nutri_stat_cell34 = new PdfPCell(
								new Phrase("Low risk of alcohol dependence", fontofsecondpageGreen));
						Nutri_stat_cell34.setUseAscender(true);
						Nutri_stat_cell34.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell34.setFixedHeight(30);
						// Nutri_stat_cell34.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Nutri_stat_table.addCell(Nutri_stat_cell34);
						PdfPCell Nutri_stat_cell41 = new PdfPCell();
						Nutri_stat_cell41 = new PdfPCell(
								new Phrase("Likely to be normal coffee consumer", fontofsecondpage));
						Nutri_stat_cell41.setUseAscender(true);
						Nutri_stat_cell41.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell41.setFixedHeight(30);
						// Nutri_stat_cell34.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Nutri_stat_table.addCell(Nutri_stat_cell41);
						PdfPCell Nutri_stat_cell42 = new PdfPCell();
						Nutri_stat_cell42 = new PdfPCell(new Phrase("Typical", fontofsecondpage));
						Nutri_stat_cell42.setUseAscender(true);
						Nutri_stat_cell42.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell42.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Nutri_stat_cell42.setFixedHeight(30);
						Nutri_stat_table.addCell(Nutri_stat_cell42);
						PdfPCell Nutri_stat_cell43 = new PdfPCell();
						Nutri_stat_cell43 = new PdfPCell(new Phrase("Grey", fontofsecondpageGray));
						Nutri_stat_cell43.setUseAscender(true);
						Nutri_stat_cell43.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell43.setFixedHeight(30);
						Nutri_stat_cell43.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Nutri_stat_table.addCell(Nutri_stat_cell43);
						PdfPCell Nutri_stat_cell44 = new PdfPCell();
						Nutri_stat_cell44 = new PdfPCell(
								new Phrase("Likely to be normal coffee consumer", fontofsecondpageGray));
						Nutri_stat_cell44.setUseAscender(true);
						Nutri_stat_cell44.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell44.setFixedHeight(30);
						// Nutri_stat_cell44.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Nutri_stat_table.addCell(Nutri_stat_cell44);
						document.add(Nutri_stat_table);
					}
					paragraph = new Paragraph(
							"In the Health section, results are given in the form of genetic risk scores. These results are also color coded which can be interpreted as: ",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(15);
					paragraph.setSpacingBefore(15);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						PdfPTable health_stat_table = new PdfPTable(5);
						health_stat_table.setWidths(new float[] { 4.0f, 2.5f, 2.5f, 3f, 3f });
						String[] health_header = new String[] { "Result", "Score value", "Color code#",
								"Symbolic representation", "Result interpretation" };
						health_stat_table.setHeaderRows(1);
						health_stat_table.setTotalWidth(100);
						health_stat_table.getDefaultCell().setBorderWidth(1f);
						health_stat_table.getDefaultCell().setBorderColor(BaseColor.BLACK);
						health_stat_table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
						health_stat_table.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
						for (String header : health_header) {
							PdfPCell Health_stat_cell = new PdfPCell();
							Health_stat_cell = new PdfPCell(new Phrase(header, fontofsecondpagebold));
							Health_stat_cell.setFixedHeight(25);
							Health_stat_cell.setBorderColor(BaseColor.BLACK);
							Health_stat_cell.setUseAscender(true);
							Health_stat_cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Health_stat_cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							health_stat_table.addCell(Health_stat_cell);
						}

						PdfPCell Health_stat_cell11 = new PdfPCell();
						Health_stat_cell11 = new PdfPCell(new Phrase(
								"Your genetic risk score for developing XXX parameter is 0.8", fontofsecondpage));
						Health_stat_cell11.setUseAscender(true);
						Health_stat_cell11.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell11.setFixedHeight(55);
						health_stat_table.addCell(Health_stat_cell11);
						PdfPCell Health_stat_cell12 = new PdfPCell();
						Health_stat_cell12 = new PdfPCell(new Phrase("Positive score", fontofsecondpage));
						Health_stat_cell12.setUseAscender(true);
						Health_stat_cell12.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell12.setFixedHeight(55);
						health_stat_table.addCell(Health_stat_cell12);
						PdfPCell Health_stat_cell13 = new PdfPCell();
						Health_stat_cell13 = new PdfPCell(new Phrase("Red", fontofsecondpageRed));
						Health_stat_cell13.setUseAscender(true);
						Health_stat_cell13.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell13.setFixedHeight(55);
						health_stat_table.addCell(Health_stat_cell13);
						PdfPCell Health_stat_cell14 = new PdfPCell();
						Paragraph health_redpara = new Paragraph();
						health_redpara.add(new Chunk(red_arrow, 0, 0, true));
						red_arrow.scaleToFit(15, 15);
						red_arrow.scalePercent(15);
						health_redpara.setIndentationLeft(30f);
						Health_stat_cell14.addElement(health_redpara);
						Health_stat_cell14.setUseAscender(true);
						Health_stat_cell14.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell14.setFixedHeight(55);
						health_stat_table.addCell(Health_stat_cell14);
						PdfPCell Health_stat_cell15 = new PdfPCell();
						Health_stat_cell15 = new PdfPCell(new Phrase("Increased** Risk", fontofsecondpageRed));
						Health_stat_cell15.setUseAscender(true);
						Health_stat_cell15.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell15.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell15.setFixedHeight(55);
						health_stat_table.addCell(Health_stat_cell15);
						PdfPCell Health_stat_cell21 = new PdfPCell();
						Health_stat_cell21 = new PdfPCell(new Phrase(
								"Your genetic risk score for developing XXX parameter is 0.0", fontofsecondpage));
						Health_stat_cell21.setUseAscender(true);
						Health_stat_cell21.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell21.setFixedHeight(55);
						health_stat_table.addCell(Health_stat_cell21);
						PdfPCell Health_stat_cell22 = new PdfPCell();
						Health_stat_cell22 = new PdfPCell(new Phrase("Zero", fontofsecondpage));
						Health_stat_cell22.setUseAscender(true);
						Health_stat_cell22.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell22.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell22.setFixedHeight(55);
						health_stat_table.addCell(Health_stat_cell22);
						PdfPCell Health_stat_cell23 = new PdfPCell();
						Health_stat_cell23 = new PdfPCell(new Phrase("Grey", fontofsecondpageGray));
						Health_stat_cell23.setUseAscender(true);
						Health_stat_cell23.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell23.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell23.setFixedHeight(55);
						health_stat_table.addCell(Health_stat_cell23);
						PdfPCell Health_stat_cell24 = new PdfPCell();
						Paragraph health_typpara = new Paragraph();
						health_typpara.add(new Chunk(typ_arrow, 0, 0, true));
						typ_arrow.scaleToFit(15, 15);
						typ_arrow.scalePercent(15);
						health_typpara.setIndentationLeft(30f);
						Health_stat_cell24.addElement(health_typpara);
						Health_stat_cell24.setUseAscender(true);
						Health_stat_cell24.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell24.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell24.setFixedHeight(55);
						health_stat_table.addCell(Health_stat_cell24);
						PdfPCell Health_stat_cell25 = new PdfPCell();
						Health_stat_cell25 = new PdfPCell(new Phrase("Typical Risk", fontofsecondpageGray));
						Health_stat_cell25.setUseAscender(true);
						Health_stat_cell25.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell25.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell25.setFixedHeight(55);
						health_stat_table.addCell(Health_stat_cell25);
						PdfPCell Health_stat_cell31 = new PdfPCell();
						Health_stat_cell31 = new PdfPCell(new Phrase(
								"Your genetic risk score for developing XXX parameter is -0.9", fontofsecondpage));

						Health_stat_cell31.setUseAscender(true);
						Health_stat_cell31.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell31.setFixedHeight(55);
						health_stat_table.addCell(Health_stat_cell31);
						PdfPCell Health_stat_cell32 = new PdfPCell();
						Health_stat_cell32 = new PdfPCell(new Phrase("Negative score", fontofsecondpage));
						Health_stat_cell32.setUseAscender(true);
						Health_stat_cell32.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell32.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell32.setFixedHeight(55);
						health_stat_table.addCell(Health_stat_cell32);
						PdfPCell Health_stat_cell33 = new PdfPCell();

						Health_stat_cell33 = new PdfPCell(new Phrase("Green", fontofsecondpageGreen));

						Health_stat_cell33.setUseAscender(true);
						Health_stat_cell33.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell33.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell33.setFixedHeight(55);
						health_stat_table.addCell(Health_stat_cell33);

						PdfPCell Health_stat_cell34 = new PdfPCell();
						Paragraph health_lowpara = new Paragraph();
						health_lowpara.add(new Chunk(low_arrow, 0, 0, true));
						low_arrow.scaleToFit(15, 15);
						low_arrow.scalePercent(15);
						health_lowpara.setIndentationLeft(30f);
						Health_stat_cell34.addElement(health_lowpara);
						Health_stat_cell34.setUseAscender(true);
						Health_stat_cell34.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell34.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell34.setFixedHeight(55);
						health_stat_table.addCell(Health_stat_cell34);
						PdfPCell Health_stat_cell35 = new PdfPCell();
						Health_stat_cell35 = new PdfPCell(new Phrase("Decreased*** Risk", fontofsecondpageGreen));

						Health_stat_cell35.setUseAscender(true);
						Health_stat_cell35.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell35.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell35.setFixedHeight(55);
						health_stat_table.addCell(Health_stat_cell35);

						document.add(health_stat_table);
					} else {
						PdfPTable health_stat_table = new PdfPTable(4);
						health_stat_table.setWidths(new float[] { 4.0f, 1.5f, 3.5f, 6f });
						String[] health_header = new String[] { "Result", "Color code#",
								"Result representation in report", "Interpretation#" };
						health_stat_table.setHeaderRows(1);
						health_stat_table.setTotalWidth(100);
						health_stat_table.getDefaultCell().setBorderWidth(1f);
						health_stat_table.getDefaultCell().setBorderColor(BaseColor.BLACK);
						health_stat_table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
						health_stat_table.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
						for (String header : health_header) {
							PdfPCell Health_stat_cell = new PdfPCell();
							Health_stat_cell = new PdfPCell(new Phrase(header, fontofsecondpagebold));
							Health_stat_cell.setFixedHeight(25);
							Health_stat_cell.setBorderColor(BaseColor.BLACK);
							Health_stat_cell.setUseAscender(true);
							Health_stat_cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Health_stat_cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							health_stat_table.addCell(Health_stat_cell);
						}

						PdfPCell Health_stat_cell11 = new PdfPCell();
						if (REPORT_VERSION.equalsIgnoreCase("v2")) {
							Health_stat_cell11 = new PdfPCell(new Phrase(
									"Your genetic risk score for developing XXX parameter is 1.2", fontofsecondpage));
						} else {
							Health_stat_cell11 = new PdfPCell(new Phrase(
									"Your genetic risk score for developing XXX disease is 1.2", fontofsecondpage));

						}
						Health_stat_cell11.setUseAscender(true);
						Health_stat_cell11.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell11.setFixedHeight(70);
						health_stat_table.addCell(Health_stat_cell11);
						PdfPCell Health_stat_cell12 = new PdfPCell();
						Health_stat_cell12 = new PdfPCell(new Phrase("Red", fontofsecondpageRed));
						Health_stat_cell12.setUseAscender(true);
						Health_stat_cell12.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell12.setFixedHeight(70);
						health_stat_table.addCell(Health_stat_cell12);
						PdfPCell Health_stat_cell13 = new PdfPCell();
						Paragraph red_con = new Paragraph();
						if (REPORT_VERSION.equalsIgnoreCase("v2")) {
							red_con.add(new Chunk("Your genetic risk score for developing XXX parameter is ",
									fontofsecondpage));
						} else {
							red_con.add(new Chunk("Your genetic risk score for developing XXX disease is ",
									fontofsecondpage));
						}
						red_con.add(new Chunk("1.2", fontofsecondpageRed));
						red_con.setLeading(14);
						Health_stat_cell13.addElement(red_con);
						Health_stat_cell13.setUseAscender(true);
						Health_stat_cell13.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell13.setFixedHeight(70);
						health_stat_table.addCell(Health_stat_cell13);
						Paragraph red_con1 = new Paragraph();
						PdfPCell Health_stat_cell14 = new PdfPCell();
						red_con1.add(new Chunk("You have 0.2 times ", fontofsecondpage));
						red_con1.add(new Chunk("increased* risk ", fontofsecondpageRed));
						if (REPORT_VERSION.equalsIgnoreCase("v2")) {
							red_con1.add(new Chunk(
									"of developing XXX parameter in your lifetime as compared to someone with typical risk.",
									fontofsecondpage));
						} else {
							red_con1.add(new Chunk(
									"of developing XXX disease in your lifetime as compared to someone with typical risk.",
									fontofsecondpage));
						}
						red_con1.setLeading(14);
						Health_stat_cell14.addElement(red_con1);
						Health_stat_cell14.setUseAscender(true);
						Health_stat_cell14.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell14.setFixedHeight(70);
						health_stat_table.addCell(Health_stat_cell14);
						PdfPCell Health_stat_cell21 = new PdfPCell();
						if (REPORT_VERSION.equalsIgnoreCase("v2")) {
							Health_stat_cell21 = new PdfPCell(new Phrase(
									"Your genetic risk score for developing XXX parameter is 0.7", fontofsecondpage));
						} else {
							Health_stat_cell21 = new PdfPCell(new Phrase(
									"Your genetic risk score for developing XXX disease is 0.7", fontofsecondpage));

						}
						Health_stat_cell21.setUseAscender(true);
						Health_stat_cell21.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell21.setFixedHeight(80);
						health_stat_table.addCell(Health_stat_cell21);
						PdfPCell Health_stat_cell22 = new PdfPCell();
						Health_stat_cell22 = new PdfPCell(new Phrase("Green", fontofsecondpageGreen));
						Health_stat_cell22.setUseAscender(true);
						Health_stat_cell22.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell22.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell22.setFixedHeight(80);
						health_stat_table.addCell(Health_stat_cell22);
						PdfPCell Health_stat_cell23 = new PdfPCell();
						Paragraph green_con = new Paragraph();
						if (REPORT_VERSION.equalsIgnoreCase("v2")) {
							green_con.add(new Chunk("Your genetic risk score for developing XXX parameter is ",
									fontofsecondpage));
						} else {
							green_con.add(new Chunk("Your genetic risk score for developing XXX disease is ",
									fontofsecondpage));
						}
						green_con.add(new Chunk("0.7", fontofsecondpageGreen));
						green_con.setLeading(14);
						Health_stat_cell23.addElement(green_con);
						Health_stat_cell23.setUseAscender(true);
						Health_stat_cell23.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell23.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell23.setFixedHeight(80);
						health_stat_table.addCell(Health_stat_cell23);
						Paragraph green_con1 = new Paragraph();
						PdfPCell Health_stat_cell24 = new PdfPCell();
						green_con1.add(new Chunk("You have 0.3 times ", fontofsecondpage));
						green_con1.add(new Chunk("decreased** risk ", fontofsecondpageGreen));
						if (REPORT_VERSION.equalsIgnoreCase("v2")) {
							green_con1.add(new Chunk(
									"of developing XXX parameter in your lifetime as compared to someone with typical risk.",
									fontofsecondpage));
						} else {
							green_con1.add(new Chunk(
									"of developing XXX disease in your lifetime as compared to someone with typical risk.",
									fontofsecondpage));
						}
						green_con1.setLeading(14);
						Health_stat_cell24.addElement(green_con1);
						Health_stat_cell24.setUseAscender(true);
						Health_stat_cell24.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell24.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell24.setFixedHeight(80);
						health_stat_table.addCell(Health_stat_cell24);
						PdfPCell Health_stat_cell31 = new PdfPCell();
						if (REPORT_VERSION.equalsIgnoreCase("v2")) {
							Health_stat_cell31 = new PdfPCell(new Phrase(
									"Your genetic risk score for developing XXX parameter is 1.0", fontofsecondpage));
						} else {
							Health_stat_cell31 = new PdfPCell(new Phrase(
									"Your genetic risk score for developing XXX disease is 1.0", fontofsecondpage));
						}
						Health_stat_cell31.setUseAscender(true);
						Health_stat_cell31.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell31.setFixedHeight(160);
						health_stat_table.addCell(Health_stat_cell31);
						PdfPCell Health_stat_cell32 = new PdfPCell();
						Health_stat_cell32 = new PdfPCell(new Phrase("Grey", fontofsecondpageGray));
						Health_stat_cell32.setUseAscender(true);
						Health_stat_cell32.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell32.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell32.setFixedHeight(160);
						health_stat_table.addCell(Health_stat_cell32);
						PdfPCell Health_stat_cell33 = new PdfPCell();
						Paragraph greay_con = new Paragraph();
						if (REPORT_VERSION.equalsIgnoreCase("v2")) {
							greay_con.add(new Chunk("Your genetic risk score for developing XXX parameter is ",
									fontofsecondpage));
						} else {
							greay_con.add(new Chunk("Your genetic risk score for developing XXX disease is ",
									fontofsecondpage));
						}
						greay_con.add(new Chunk("1.0", fontofsecondpageGray));
						greay_con.setLeading(14);
						Health_stat_cell33.addElement(greay_con);
						Health_stat_cell33.setUseAscender(true);
						Health_stat_cell33.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell33.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell33.setFixedHeight(160);
						health_stat_table.addCell(Health_stat_cell33);
						Paragraph greay_con1 = new Paragraph();
						PdfPCell Health_stat_cell34 = new PdfPCell();
						greay_con1.add(new Chunk("You have ", fontofsecondpage));
						greay_con1.add(new Chunk("typical risk ", fontofsecondpageGray));
						if (REPORT_VERSION.equalsIgnoreCase("v2")) {
							greay_con1.add(new Chunk(
									"of developing XXX parameter. This means that you have no risk of developing XXX parameter based on the genetic variants tested in Factor X. But, you may develop this same parameter either due to lifestyle factors or due to other genetic variants which were not included in this test",
									fontofsecondpage));
						} else {
							greay_con1.add(new Chunk(
									"of developing XXX disease. This means that you have no risk of developing XXX disease based on the genetic variants tested in Factor X. But, you may develop this disease either due to lifestyle factors or due to other genetic variants which were not included in this test",
									fontofsecondpage));
						}
						green_con1.setLeading(14);
						Health_stat_cell34.addElement(greay_con1);
						Health_stat_cell34.setUseAscender(true);
						Health_stat_cell34.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell34.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell34.setFixedHeight(160);
						health_stat_table.addCell(Health_stat_cell34);

						document.add(health_stat_table);
					}
					document.setMargins(30f, 30f, 20f, 18f);
					document.newPage();
					String IMG6 = "C:/Genetics_IMAGES/v2/Und.png";
					Image img6 = Image.getInstance(IMG6);
					img6.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(),
							150);
					document.add(img6);
					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						paragraph = new Paragraph(
								"** This is because of the presence of risk variants in your DNA that increases your chances of developing that parameter.",
								fontofsecondpage);
					} else {
						paragraph = new Paragraph(
								"* This is because of the presence of risk variants in your DNA that increases your chances of developing that disease. More the number of risk variants present, more is your genetic risk score.",
								fontofsecondpage);
					}
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					if (REPORT_VERSION.equalsIgnoreCase("v2.1")) {
						paragraph = new Paragraph(
								"** This is because of the presence of protective variants in your DNA that lowers your chances of developing that disease. More the number of protective variants present, lesser is your genetic risk score.",
								fontofsecondpage);
					} else {
						paragraph = new Paragraph(
								"*** This is because of the presence of protective variants in your DNA that decreases your chances of developing that parameter.",
								fontofsecondpage);
					}
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(8);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);

					Paragraph Code_para = new Paragraph(10);
					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						Code_para.add(new Chunk("# Color code and hence interpretation of risk score are reverse for ",
								fontofsecondpage));
						Code_para.add(new Chunk("“High HDL (Good) Cholesterol Level”", fontofsecondpageGreen));
						Code_para.add(new Chunk(
								"parameter as compared with other health parameters. This means that a positive risk score is associated with increased HDL cholesterol levels (which is a good outcome - coded in green color) whereas a negative risk score is associated with decreased HDL cholesterol levels (which is a bad outcome - coded in red color). A risk score of 0 is associated with typical HDL cholesterol levels (coded in grey color).",
								fontofsecondpage));
					} else {
						Code_para.add(new Chunk(
								"# Color code and hence interpretation of risk score are reverse for “High HDL (Good) Cholesterol Level” ",
								fontofsecondpage));
						Code_para.add(new Chunk(
								"parameter as compared with other health parameters. This means that a risk score of more than 1 is associated with increased HDL cholesterol levels (which is a good outcome - coded in green color) whereas risk score of less than 1 is associated with decreased HDL cholesterol levels (which is a bad outcome - coded in red color). A risk score of 1 is associated with typical HDL cholesterol levels (coded in grey color).",
								fontofsecondpage));

					}
					Code_para.setAlignment(Element.ALIGN_LEFT);
					Code_para.setAlignment(Element.ALIGN_JUSTIFIED);
					Code_para.setSpacingAfter(15);
					Code_para.setLeading(14);
					// Code_para.setIndentationLeft(25f);
					// Code_para.setIndentationRight(25f);
					document.add(Code_para);
					paragraph = new Paragraph(
							"Will someone from Aqua Medical Laboratories help me understand my genetics report?",
							fontofsecondpagebold);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						paragraph = new Paragraph(
								"Yes. We have team of expert genetic counselors and doctors at Aqua Medical Laboratories who explains your report to you in an easy to understand manner. A counseling session with one of the genetic counselors or a doctor will be scheduled to discuss your report with you. During this session, you are explained about what was tested in Factor X in your sample and the results. You will be given the recommendations based on your genetic results for prevention and management of various risks identified in you.",
								fontofsecondpage);
					} else {
						paragraph = new Paragraph(
								"Yes. We have team of expert genetic counselors and doctors at Indus who explains your report to you in an easy to understand manner. A counseling session with one of the genetic counselors will be scheduled to discuss your report with you. During this session, you are explained about what was tested in Factor X in your sample and the results. You will be given the recommendations based on your genetic results for prevention and management of various risks identified in you.",
								fontofsecondpage);
					}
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
					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						paragraph = new Paragraph(
								"- Factor X does NOT give a diagnosis of a health condition. The genetic risk scores or likelihood given in this report is a statistical measure based on the latest advances in genomics science and is provided as information for wellness decision-making.",
								fontofsecondpage);
					} else {
						paragraph = new Paragraph(
								"- Factor X does NOT give a diagnosis of a disease or condition. The genetic risk scores or likelihood given in this report is a statistical measure based on the latest advances in genomics science and is provided as information for wellness decision-making.",
								fontofsecondpage);

					}
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- All the health recommendations and recommended tests suggested in this report must be done only after discussion with your physician.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- We would like to emphasize that any changes you want to make in your health treatments plans like taking supplements etc. should be guided by health professionals. We also have provided Food Sources in Annexure for your reference.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- If you have any doubts about any part of this report or about genetic tests in general, please consult health personnel who are experts in Genetic Diagnosis or are Specialized Physicians.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					// paragraph.setIndentationLeft(25f);
					// paragraph.setIndentationRight(25f);
					document.add(paragraph);
					int hcount = 0;
					for (GeneReportDataPojo patient : patientDatalist) {
						if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Health")) {
							if (hcount < 19) {
								GeneReportDataPojo health8 = new GeneReportDataPojo();
								health8.setPHENOTYPE(patient.getPHENOTYPE());
								health8.setGENE_TESTED(patient.getGENE_TESTED());
								health8.setTYPE(patient.getTYPE());
								health8.setSUB_PRI(patient.getSUB_PRI());
								health8.setCATEGORIES(patient.getCATEGORIES());
								health8.setPHENOTYPE(patient.getPHENOTYPE());
								health8.setYOUR_RISK(patient.getYOUR_RISK());
								patienthealthDatalist8.add(health8);
								hcount = hcount + 1;
							} else {
								GeneReportDataPojo healt16 = new GeneReportDataPojo();
								healt16.setPHENOTYPE(patient.getPHENOTYPE());
								healt16.setGENE_TESTED(patient.getGENE_TESTED());
								healt16.setTYPE(patient.getTYPE());
								healt16.setSUB_PRI(patient.getSUB_PRI());
								healt16.setCATEGORIES(patient.getCATEGORIES());
								healt16.setPHENOTYPE(patient.getPHENOTYPE());
								healt16.setYOUR_RISK(patient.getYOUR_RISK());
								patienthealthDatalist9.add(healt16);
								hcount = hcount + 1;
							}

						}
					}
					List<GeneReportDataPojo> hData = null;
					for (int i = 0; i < 2; i++) {
						if (REPORT_VERSION.equalsIgnoreCase("v2.1")) {
							if (i == 0) {
								hData = patienthealthDatalist8;
								page_count = 8;
							} else {
								hData = patienthealthDatalist9;
								page_count = 8;
							}

						} else {
							if (i == 0) {
								hData = patienthealthDatalist8;
								page_count = 10;
							} else {
								hData = patienthealthDatalist9;
								if (patientDatalist.get(0).getGENDER().equalsIgnoreCase("Female")) {
									page_count = 46;
								} else {
									page_count = 44;
								}

							}
						}
						document.setMargins(30f, 30f, 18f, 18f);
						document.newPage();
						PdfPTable report1 = new PdfPTable(3);
						report1.setWidths(new float[] { 4.0f, 2.0f, 2.0f });
						report1.setWidthPercentage(100);
						String[] report1header = new String[] { "healthsum", "DISEASE", "GENETIC RISK SCORE",
								"PAGE No." };
						report1.setHeaderRows(2);
						report1.setTotalWidth(100);
						report1.getDefaultCell().setBorderWidth(1f);
						report1.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
						Phrase health_summaary = new Phrase(new Chunk("HEALTH",
								FontFactory.getFont(FontFactory.HELVETICA, 25, Font.BOLD, BaseColor.WHITE)));
						health_summaary.add(new Phrase(new Chunk("\nSUMMARY",
								FontFactory.getFont(FontFactory.HELVETICA, 20, Font.BOLD, BaseColor.WHITE))));
						for (String columnreport1Header : report1header) {
							PdfPCell Report1headerCell = new PdfPCell();
							if (columnreport1Header.equalsIgnoreCase("healthsum")) {
								Paragraph helpara = new Paragraph();
								helpara.add(health_summaary);
								helpara.setIndentationLeft(330);
								Report1headerCell.addElement(helpara);
								Report1headerCell.setBackgroundColor(new BaseColor(232, 125, 73));
								Report1headerCell.setColspan(3);
								Report1headerCell.setFixedHeight(50);
								Report1headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
								Report1headerCell.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								Report1headerCell.setRightIndent(25f);
								Report1headerCell.setLeft(200);
								Report1headerCell.setBorder(PdfPCell.NO_BORDER);

							} else {
								if (REPORT_VERSION.equalsIgnoreCase("v2")
										&& columnreport1Header.equalsIgnoreCase("DISEASE")) {
									Report1headerCell = new PdfPCell(new Phrase("PARAMETER", fontoftableboldheader));
								} else {
									Report1headerCell = new PdfPCell(
											new Phrase(columnreport1Header, fontoftableboldheader));
								}

								Report1headerCell.setBackgroundColor(new BaseColor(214, 186, 159));
								Report1headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
								Report1headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								Report1headerCell.setFixedHeight(30);
								Report1headerCell.setBorder(PdfPCell.NO_BORDER);
								if (columnreport1Header.equalsIgnoreCase("DISEASE")
										|| columnreport1Header.equalsIgnoreCase("GENETIC RISK SCORE")) {
									Report1headerCell.setBorder(PdfPCell.RIGHT);
								}
							}
							report1.addCell(Report1headerCell);
						}

						for (GeneReportDataPojo health1 : hData) {
							PdfPCell Report11Cell = new PdfPCell();
							PdfPCell Report12Cell = new PdfPCell();
							PdfPCell Report13Cell = new PdfPCell();
							if (health1.getTYPE() != null && health1.getTYPE().equalsIgnoreCase("Health")) {
								if (health1.getSUB_PRI() != null && health1.getSUB_PRI() == 1) {
									PdfPCell Report10Cell = new PdfPCell();
									Paragraph phe_cat = new Paragraph(10);
									phe_cat.add(new Chunk(health1.getCATEGORIES().toUpperCase() + "",
											fontoftableboldheader));
									phe_cat.setAlignment(Element.ALIGN_CENTER);
									Report10Cell.addElement(phe_cat);
									Report10Cell.setBackgroundColor(new BaseColor(251, 233, 182));
									Report10Cell.setUseAscender(true);
									Report10Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
									Report10Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
									Report10Cell.setColspan(3);
									Report10Cell.setFixedHeight(25);
									Report10Cell.setBorder(PdfPCell.NO_BORDER);
									Report10Cell.setBorder(PdfPCell.BOTTOM);
									report1.addCell(Report10Cell);
								}
								Anchor linkAnchorHealth = new Anchor("" + health1.getPHENOTYPE(), und);
								linkAnchorHealth.setReference("#" + health1.getPHENOTYPE());
								linkAnchorHealth.setName(health1.getPHENOTYPE() + "return");
								Paragraph linkParahealth = new Paragraph();
								linkParahealth.add(linkAnchorHealth);
								Report11Cell.addElement(linkParahealth);
								Report11Cell.setFixedHeight(25);
								Report11Cell.setBorder(PdfPCell.NO_BORDER);
								Report11Cell.setBorder(PdfPCell.BOTTOM | PdfPCell.TOP | PdfPCell.RIGHT);
								Report11Cell.setUseAscender(true);
								Report11Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
								Report11Cell.setPaddingLeft(20);
								report1.addCell(Report11Cell);
								Paragraph avg_rsk_para = new Paragraph();
								avg_rsk_para.add(new Chunk(health1.getYOUR_RISK(), und));
								avg_rsk_para.setAlignment(Element.ALIGN_CENTER);
								Report12Cell.addElement(avg_rsk_para);
								Report12Cell.setFixedHeight(25);
								Report12Cell.setBorder(PdfPCell.NO_BORDER);
								Report12Cell.setBorder(PdfPCell.BOTTOM | PdfPCell.TOP | PdfPCell.RIGHT | PdfPCell.LEFT);
								Report12Cell.setUseAscender(true);
								Report12Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
								Report12Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								report1.addCell(Report12Cell);
								Paragraph page_no = new Paragraph();
								Anchor linkAnchorpageno = null;
								if (health1.getYOUR_RISK().equalsIgnoreCase("NA")) {
									page_count = page_count + 0;
									linkAnchorpageno = new Anchor("-", und);
								} else {
									page_count = page_count + 2;
									linkAnchorpageno = new Anchor("" + page_count, und);
								}

								linkAnchorpageno.setReference("#" + health1.getPHENOTYPE());
								page_no.add(linkAnchorpageno);
								page_no.setAlignment(Element.ALIGN_CENTER);
								Report13Cell.addElement(page_no);
								Report13Cell.setFixedHeight(25);
								Report13Cell.setUseAscender(true);
								Report13Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
								Report13Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								Report13Cell.setBorder(PdfPCell.NO_BORDER);
								Report13Cell.setBorder(PdfPCell.BOTTOM | PdfPCell.TOP | PdfPCell.LEFT);
								report1.addCell(Report13Cell);
							}
						}
						document.add(report1);
					}
					PdfPTable report3 = new PdfPTable(3);
					document.newPage();
					document.add(new Paragraph("\n"));
					Phrase habit_summaary = new Phrase(new Chunk("HABITS",
							FontFactory.getFont(FontFactory.HELVETICA, 25, Font.BOLD, BaseColor.WHITE)));
					habit_summaary.add(new Phrase(new Chunk("\nSUMMARY",
							FontFactory.getFont(FontFactory.HELVETICA, 20, Font.BOLD, BaseColor.WHITE))));
					PdfPTable report4 = new PdfPTable(3);
					report4.setWidths(new float[] { 4.0f, 4.0f, 1.0f });
					report4.setWidthPercentage(100);
					String[] report4header = new String[] { "habitsum", "TRAIT", "YOUR RESULTS", "PAGE No." };
					report4.setHeaderRows(1);
					report4.setTotalWidth(100);
					report4.getDefaultCell().setBorderWidth(1f);
					report4.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
					if (REPORT_VERSION.equalsIgnoreCase("v2.1")) {
						if (patientDatalist.get(0).getGENDER().equalsIgnoreCase("Female")) {
							page_count = 51;
						} else {
							page_count = 49;
						}

					} else {
						if (patientDatalist.get(0).getGENDER().equalsIgnoreCase("Female")) {
							page_count = 122;
						} else {
							page_count = 116;
						}
					}
					for (String columnreport4Header : report4header) {
						PdfPCell Report4headerCell = new PdfPCell();

						if (columnreport4Header.equalsIgnoreCase("habitsum")) {
							Paragraph habitpara = new Paragraph();
							habitpara.add(habit_summaary);
							habitpara.setIndentationLeft(330);
							Report4headerCell.addElement(habitpara);
							Report4headerCell.setBackgroundColor(new BaseColor(148, 171, 72));
							Report4headerCell.setColspan(3);
							Report4headerCell.setFixedHeight(50);
							Report4headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Report4headerCell.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							Report4headerCell.setBorder(PdfPCell.NO_BORDER);

						} else {
							Report4headerCell = new PdfPCell(new Phrase(columnreport4Header, fontoftableboldheader));
							Report4headerCell.setBackgroundColor(new BaseColor(214, 186, 159));
							Report4headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Report4headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							Report4headerCell.setFixedHeight(30);
							Report4headerCell.setBorder(PdfPCell.NO_BORDER);
							if (columnreport4Header.equalsIgnoreCase("TRAIT")
									|| columnreport4Header.equalsIgnoreCase("YOUR RESULTS")) {
								Report4headerCell.setBorder(PdfPCell.RIGHT);
							}
						}
						report4.addCell(Report4headerCell);
					}

					for (GeneReportDataPojo habit1 : patientDatalist) {
						PdfPCell Report41Cell = new PdfPCell();
						PdfPCell Report42Cell = new PdfPCell();
						PdfPCell Report43Cell = new PdfPCell();
						if (habit1.getTYPE() != null && habit1.getTYPE().equalsIgnoreCase("Habit")
								&& !(habit1.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))) {
							Paragraph phe_dis = new Paragraph(10);
							Anchor linkAnchorhabit = new Anchor("" + habit1.getPHENOTYPE(), und);
							linkAnchorhabit.setReference("#" + habit1.getPHENOTYPE());
							linkAnchorhabit.setName(habit1.getPHENOTYPE() + "return");
							Paragraph linkParahabit = new Paragraph(10);
							linkParahabit.add(linkAnchorhabit);
							Report41Cell.addElement(linkParahabit);
							Report41Cell.addElement(phe_dis);
							Report41Cell.setUseAscender(true);
							Report41Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Report41Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							Report41Cell.setFixedHeight(30);
							Report41Cell.setPaddingLeft(20);
							Report41Cell.setBorder(PdfPCell.NO_BORDER);
							Report41Cell.setBorder(PdfPCell.BOTTOM | PdfPCell.TOP | PdfPCell.RIGHT);
							report4.addCell(Report41Cell);
							Paragraph avg_rsk_para = new Paragraph(10);
							avg_rsk_para.add(new Chunk(habit1.getPOSSIBLE_OUTCOME(), und));
							Report42Cell.addElement(avg_rsk_para);
							Report42Cell.setFixedHeight(30);
							Report42Cell.setUseAscender(true);
							Report42Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Report42Cell.setPaddingLeft(10f);
							Report42Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							Report42Cell.setBorder(PdfPCell.NO_BORDER);
							Report42Cell.setBorder(PdfPCell.BOTTOM | PdfPCell.TOP | PdfPCell.RIGHT | PdfPCell.LEFT);
							report4.addCell(Report42Cell);
							Paragraph page_no_habit = new Paragraph();
							page_count = page_count + 1;
							Anchor linkAnchorpageno = new Anchor("" + page_count, und);
							linkAnchorpageno.setReference("#" + habit1.getPHENOTYPE());
							page_no_habit.add(linkAnchorpageno);
							page_no_habit.setAlignment(Element.ALIGN_CENTER);
							Report43Cell.addElement(page_no_habit);
							Report43Cell.setFixedHeight(30);
							Report43Cell.setUseAscender(true);
							Report43Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Report43Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							Report43Cell.setBorder(PdfPCell.NO_BORDER);
							Report43Cell.setBorder(PdfPCell.BOTTOM | PdfPCell.TOP | PdfPCell.LEFT);
							report4.addCell(Report43Cell);
						}
					}
					document.add(report4);
					document.setMargins(30f, 30f, 18f, 18f);
					document.newPage();
					String Health_sep_img = "C:/Genetics_IMAGES/v2/Health.jpg";
					Image Health_sep = Image.getInstance(Health_sep_img);
					Health_sep.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
					Health_sep.setAbsolutePosition(0, 0);
					document.add(Health_sep);
					document.newPage();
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
					PdfPTable HealthReport = new PdfPTable(6);
					HealthReport.setWidths(new float[] { 0.7f, 2.3f, 2.5f, 2.5f, 1.0f, 1.0f });
					HealthReport.setWidthPercentage(100);
					HealthReport.setHeaderRows(0);
					HealthReport.setSkipFirstHeader(true);
					HealthReport.setTotalWidth(100);
					HealthReport.getDefaultCell().setBorderWidth(1f);
					HealthReport.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
					for (GeneReportDataPojo patient : patientDatalist) {
						if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Health")
								&& !(patient.getYOUR_RISK().equalsIgnoreCase("NA"))) {
							Anchor staticdestAnchorHealth = new Anchor(patient.getPHENOTYPE().toUpperCase(),
									phe_font_BLACK);
							staticdestAnchorHealth.setName(patient.getPHENOTYPE());
							staticdestAnchorHealth.setReference("#" + patient.getPHENOTYPE() + "return");
							PdfPCell staticHealthReportcell1 = new PdfPCell();
							Paragraph staticdestParahealth = new Paragraph();
							staticdestParahealth.add(staticdestAnchorHealth);
							staticdestParahealth.setIndentationLeft(15f);
							staticHealthReportcell1.addElement(staticdestParahealth);
							staticHealthReportcell1.setRotation(0);
							staticHealthReportcell1.setBackgroundColor(new BaseColor(232, 125, 73));
							staticHealthReportcell1.setFixedHeight(40);
							staticHealthReportcell1.setBorder(PdfPCell.NO_BORDER);
							staticHealthReportcell1.setColspan(3);
							staticHealthReportcell1.setPaddingTop(5f);
							HealthReport.addCell(staticHealthReportcell1);
							PdfPCell StaticHealthReportcell = new PdfPCell();
							Paragraph Stat_cat_para = new Paragraph();
							Stat_cat_para.add(new Chunk((patient.getCATEGORIES().toUpperCase()), phe_font_WHITE));
							StaticHealthReportcell.addElement(Stat_cat_para);
							Stat_cat_para.setIndentationRight(15f);
							// Stat_cat_para.setAlignment(Element.ALIGN_RIGHT);
							StaticHealthReportcell.setFixedHeight(40);
							StaticHealthReportcell.setColspan(3);
							StaticHealthReportcell.setBackgroundColor(new BaseColor(232, 125, 73));
							// StaticHealthReportcell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							StaticHealthReportcell.setBorder(PdfPCell.NO_BORDER);
							StaticHealthReportcell.setPaddingLeft(15f);
							StaticHealthReportcell.setPaddingRight(15f);
							StaticHealthReportcell.setPaddingTop(5f);
							HealthReport.addCell(StaticHealthReportcell);
							PdfPCell static_desc_HealthReportce = new PdfPCell();
							static_desc_HealthReportce = new PdfPCell(new Phrase(INTRODUCTION));
							static_desc_HealthReportce.setBorderColorBottom(BaseColor.BLACK);
							static_desc_HealthReportce.setRotation(90);
							static_desc_HealthReportce.setBackgroundColor(new BaseColor(254, 251, 247));
							static_desc_HealthReportce.setFixedHeight(230);
							static_desc_HealthReportce.setPaddingLeft(5);
							static_desc_HealthReportce.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							static_desc_HealthReportce.setBorder(PdfPCell.NO_BORDER);
							HealthReport.addCell(static_desc_HealthReportce);
							PdfPCell staticdescHealthReportcell = new PdfPCell();
							Paragraph health_desc = new Paragraph();
							health_desc.add(new Chunk(patient.getDESCRIPTION(), calibriregulartableblack));
							health_desc.setAlignment(Element.ALIGN_JUSTIFIED);
							health_desc.setIndentationLeft(5f);
							health_desc.setIndentationRight(5f);
							staticdescHealthReportcell.addElement(health_desc);
							staticdescHealthReportcell.setRotation(0);
							staticdescHealthReportcell.setColspan(5);
							staticdescHealthReportcell.setUseBorderPadding(true);
							staticdescHealthReportcell.setFixedHeight(230);
							staticdescHealthReportcell.setBorder(PdfPCell.NO_BORDER);
							HealthReport.addCell(staticdescHealthReportcell);
							PdfPCell static_riskfact_HealthReportce = new PdfPCell();
							static_riskfact_HealthReportce = new PdfPCell(new Phrase(risk_factors));
							static_riskfact_HealthReportce.setRotation(90);
							static_riskfact_HealthReportce.setBackgroundColor(new BaseColor(255, 250, 236));
							static_riskfact_HealthReportce.setRowspan(2);
							static_riskfact_HealthReportce.setFixedHeight(225);
							static_riskfact_HealthReportce.setPaddingLeft(6);
							static_riskfact_HealthReportce.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							static_riskfact_HealthReportce.setBorder(PdfPCell.NO_BORDER);
							HealthReport.addCell(static_riskfact_HealthReportce);
							PdfPCell intr_fact = new PdfPCell();
							intr_fact = new PdfPCell(new Phrase("Intrinsic Factors", phe_font_BLACK));
							intr_fact.setBorderColorBottom(BaseColor.BLACK);
							intr_fact.setRotation(0);
							intr_fact.setBackgroundColor(new BaseColor(255, 246, 223));
							intr_fact.setFixedHeight(25);
							intr_fact.setPaddingLeft(6);
							intr_fact.setUseAscender(true);
							intr_fact.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							intr_fact.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							intr_fact.setBorder(PdfPCell.NO_BORDER);
							intr_fact.setBorder(PdfPCell.RIGHT);
							HealthReport.addCell(intr_fact);
							PdfPCell Life_fact = new PdfPCell();
							Life_fact = new PdfPCell(new Phrase("Lifestyle Factors", phe_font_BLACK));
							Life_fact.setBorderColorBottom(BaseColor.BLACK);
							Life_fact.setRotation(0);
							Life_fact.setBackgroundColor(new BaseColor(255, 246, 223));
							Life_fact.setFixedHeight(25);
							Life_fact.setPaddingLeft(6);
							Life_fact.setUseAscender(true);
							Life_fact.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Life_fact.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							Life_fact.setBorder(PdfPCell.NO_BORDER);
							Life_fact.setBorder(PdfPCell.RIGHT);
							HealthReport.addCell(Life_fact);
							PdfPCell Ass_Cond = new PdfPCell();
							Ass_Cond = new PdfPCell(new Phrase("Associated Medical Conditions", phe_font_BLACK));
							Ass_Cond.setRotation(0);
							Ass_Cond.setBackgroundColor(new BaseColor(255, 246, 223));
							Ass_Cond.setFixedHeight(25);
							Ass_Cond.setPaddingLeft(6);
							Ass_Cond.setUseAscender(true);
							Ass_Cond.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Ass_Cond.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							Ass_Cond.setBorder(PdfPCell.NO_BORDER);
							Ass_Cond.setBorder(PdfPCell.RIGHT);
							HealthReport.addCell(Ass_Cond);
							PdfPCell Genetic = new PdfPCell();
							Genetic = new PdfPCell(new Phrase("Genetics", phe_font_BLACK));
							Genetic.setRotation(0);
							Genetic.setBackgroundColor(new BaseColor(255, 246, 223));
							Genetic.setFixedHeight(25);
							Genetic.setPaddingLeft(6);
							Genetic.setUseAscender(true);
							Genetic.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Genetic.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							Genetic.setBorder(PdfPCell.NO_BORDER);
							Genetic.setColspan(2);
							HealthReport.addCell(Genetic);
							PdfPCell intr_fact_val = new PdfPCell();
							Paragraph intr_fact_para = new Paragraph();
							intr_fact_para.add(new Chunk(patient.getINTRINSIC_FACTORS(), calibriregulartableblack));
							intr_fact_para.setIndentationLeft(5f);
							intr_fact_para.setIndentationRight(5f);
							intr_fact_val.addElement(intr_fact_para);
							intr_fact_val.setRotation(0);
							intr_fact_val.setIndent(Element.ALIGN_JUSTIFIED);
							intr_fact_val.setFixedHeight(200);
							intr_fact_val.setPaddingLeft(6);
							intr_fact_val.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							intr_fact_val.setBorder(PdfPCell.NO_BORDER);
							intr_fact_val.setBorder(PdfPCell.RIGHT);
							HealthReport.addCell(intr_fact_val);
							PdfPCell Life_fact_val = new PdfPCell();
							Paragraph Life_fact_para = new Paragraph();
							Life_fact_para.add(new Chunk(patient.getLIFESTYLE_FACTORS(), calibriregulartableblack));
							Life_fact_para.setIndentationLeft(5f);
							Life_fact_para.setIndentationRight(5f);
							Life_fact_val.addElement(Life_fact_para);
							Life_fact_val.setRotation(0);
							Life_fact_val.setFixedHeight(200);
							Life_fact_val.setPaddingLeft(6);
							Life_fact_val.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							Life_fact_val.setBorder(PdfPCell.NO_BORDER);
							Life_fact_val.setBorder(PdfPCell.RIGHT);
							HealthReport.addCell(Life_fact_val);
							PdfPCell Ass_Cond_val = new PdfPCell();
							Paragraph Ass_Cond_para = new Paragraph();
							Ass_Cond_para.add(
									new Chunk(patient.getASSOCIATED_MEDICAL_CONDITIONS(), calibriregulartableblack));
							Ass_Cond_para.setIndentationLeft(5f);
							Ass_Cond_para.setIndentationRight(5f);
							Ass_Cond_val.addElement(Ass_Cond_para);
							Ass_Cond_val.setRotation(0);
							Ass_Cond_val.setFixedHeight(200);
							Ass_Cond_val.setPaddingLeft(6);
							Ass_Cond_val.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							Ass_Cond_val.setBorder(PdfPCell.NO_BORDER);
							Ass_Cond_val.setBorder(PdfPCell.RIGHT);
							HealthReport.addCell(Ass_Cond_val);
							PdfPCell Genetic_val = new PdfPCell();
							Paragraph Genetic_para = new Paragraph();
							Genetic_para.add(new Chunk(patient.getGENETICS(), calibriregulartableblack));
							Genetic_para.setIndentationLeft(5f);
							Genetic_para.setIndentationRight(5f);
							Genetic_val.addElement(Genetic_para);
							Genetic_val.setRotation(0);
							Genetic_val.setFixedHeight(200);
							Genetic_val.setPaddingLeft(6);
							Genetic_val.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							Genetic_val.setBorder(PdfPCell.NO_BORDER);
							Genetic_val.setColspan(2);
							HealthReport.addCell(Genetic_val);
							PdfPCell static_manage_HealthReportce = new PdfPCell();
							static_manage_HealthReportce = new PdfPCell(new Phrase(management));
							static_manage_HealthReportce.setRotation(90);
							static_manage_HealthReportce.setBackgroundColor(new BaseColor(255, 246, 223));
							static_manage_HealthReportce.setRowspan(2);
							static_manage_HealthReportce.setFixedHeight(215);
							static_manage_HealthReportce.setPaddingLeft(6);
							static_manage_HealthReportce.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							static_manage_HealthReportce.setBorder(PdfPCell.NO_BORDER);
							HealthReport.addCell(static_manage_HealthReportce);
							PdfPCell sign_sym = new PdfPCell();
							sign_sym = new PdfPCell(new Phrase("Signs and Symptoms", phe_font_BLACK));
							sign_sym.setRotation(0);
							sign_sym.setBackgroundColor(new BaseColor(255, 246, 223));
							sign_sym.setFixedHeight(25);
							sign_sym.setColspan(2);
							sign_sym.setPaddingLeft(6);
							sign_sym.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							sign_sym.setUseAscender(true);
							sign_sym.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							sign_sym.setBorder(PdfPCell.NO_BORDER);
							sign_sym.setBorder(PdfPCell.RIGHT);
							HealthReport.addCell(sign_sym);
							PdfPCell rec_test = new PdfPCell();
							rec_test = new PdfPCell(new Phrase("Recommended Tests", phe_font_BLACK));
							rec_test.setRotation(0);
							rec_test.setBackgroundColor(new BaseColor(255, 246, 223));
							rec_test.setColspan(3);
							rec_test.setFixedHeight(25);
							rec_test.setPaddingLeft(6);
							rec_test.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							rec_test.setUseAscender(true);
							rec_test.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							rec_test.setBorder(PdfPCell.NO_BORDER);
							HealthReport.addCell(rec_test);
							PdfPCell sign_sym_val = new PdfPCell();
							Paragraph sign_sym_para = new Paragraph();
							sign_sym_para.add(new Chunk(patient.getSIGNS_AND_SYMPTOMS(), calibriregulartableblack));
							sign_sym_para.setIndentationLeft(5f);
							sign_sym_para.setIndentationRight(5f);
							sign_sym_val.addElement(sign_sym_para);
							sign_sym_val.setRotation(0);
							sign_sym_val.setIndent(Element.ALIGN_JUSTIFIED);
							sign_sym_val.setColspan(2);
							sign_sym_val.setFixedHeight(202);
							sign_sym_val.setBorder(PdfPCell.NO_BORDER);
							sign_sym_val.setBorder(PdfPCell.RIGHT);
							HealthReport.addCell(sign_sym_val);
							PdfPCell rec_test_val = new PdfPCell();
							Paragraph rec_test_para = new Paragraph();
							rec_test_para.add(new Chunk(patient.getRECOMMENDED_TESTS(), calibriregulartableblack));
							rec_test_para.setIndentationLeft(5f);
							rec_test_para.setIndentationRight(5f);
							rec_test_val.addElement(rec_test_para);
							rec_test_val.setRotation(0);
							rec_test_val.setIndent(Element.ALIGN_JUSTIFIED);
							rec_test_val.setFixedHeight(202);
							rec_test_val.setColspan(3);
							rec_test_val.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							rec_test_val.setBorder(PdfPCell.NO_BORDER);
							HealthReport.addCell(rec_test_val);
							Anchor destAnchorHealth = new Anchor(patient.getPHENOTYPE().toUpperCase(), phe_font_BLACK);
							destAnchorHealth.setName(patient.getPHENOTYPE());
							destAnchorHealth.setReference("#" + patient.getPHENOTYPE() + "return");
							PdfPCell HealthReportcell1 = new PdfPCell();
							Paragraph destParahealth = new Paragraph();
							destParahealth.add(destAnchorHealth);
							destParahealth.setAlignment(Element.ALIGN_LEFT);
							destParahealth.setIndentationLeft(15f);
							HealthReportcell1.addElement(destParahealth);
							HealthReportcell1.setRotation(0);
							HealthReportcell1.setPaddingTop(5f);
							HealthReportcell1.setBackgroundColor(new BaseColor(232, 125, 73));
							HealthReportcell1.setFixedHeight(40);
							HealthReportcell1.setColspan(3);
							HealthReportcell1.setBorder(PdfPCell.NO_BORDER);
							HealthReport.addCell(HealthReportcell1);
							PdfPCell HealthReportcell = new PdfPCell();
							Paragraph cat_para = new Paragraph();
							cat_para.add(new Chunk((patient.getCATEGORIES().toUpperCase()), phe_font_WHITE));
							HealthReportcell.addElement(cat_para);
							cat_para.setIndentationRight(15f);
							cat_para.setAlignment(Element.ALIGN_CENTER);
							HealthReportcell.setFixedHeight(40);
							HealthReportcell.setPaddingTop(5f);
							HealthReportcell.setColspan(3);
							HealthReportcell.setPaddingLeft(15f);
							HealthReportcell.setPaddingRight(15f);
							HealthReportcell.setBackgroundColor(new BaseColor(232, 125, 73));
							HealthReportcell.setBorder(PdfPCell.NO_BORDER);
							HealthReport.addCell(HealthReportcell);
							PdfPCell HealthReportcell2 = new PdfPCell();
							HealthReportcell2 = new PdfPCell(new Phrase(YOUR_RESULT));
							HealthReportcell2.setRotation(90);
							HealthReportcell2.setBackgroundColor(new BaseColor(255, 255, 255));
							HealthReportcell2.setFixedHeight(50);
							HealthReportcell2.setPaddingLeft(6);
							HealthReportcell2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							HealthReportcell2.setBorder(PdfPCell.NO_BORDER);
							HealthReportcell2.setBorder(PdfPCell.BOTTOM | PdfPCell.RIGHT);
							HealthReport.addCell(HealthReportcell2);
							PdfPCell HealthReportcell3 = new PdfPCell();
							Paragraph health_yourrisk = new Paragraph();
							Paragraph yourriskimg = new Paragraph();
							if (REPORT_VERSION.equalsIgnoreCase("v2.1")) {
								if (patient.getRISK_CATEGORY().equalsIgnoreCase("High")) {
									fontofsecondpageRed = resultRed;
									your_risk_img = "C:/Genetics_IMAGES/v2/Red.png";
								} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Typical")) {
									fontofsecondpageRed = resultGray;
									your_risk_img = "C:/Genetics_IMAGES/v2/Gray.png";
								} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Low")) {
									fontofsecondpageRed = resultGreen;
									your_risk_img = "C:/Genetics_IMAGES/v2/Green.png";
								} else {
									fontofsecondpageRed = resultGray;
								}
							} else {
								if (patient.getRISK_CATEGORY().equalsIgnoreCase("High")) {
									fontofsecondpageRed = resultRed;
									your_risk_img = "C:/Genetics_IMAGES/v2/red-arrow.png";
								} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Typical")) {
									fontofsecondpageRed = resultGray;
									your_risk_img = "C:/Genetics_IMAGES/v2/Gray.png";
								} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Low")) {
									fontofsecondpageRed = resultGreen;
									your_risk_img = "C:/Genetics_IMAGES/v2/green_arrow.png";
								} else {
									fontofsecondpageRed = resultGray;
								}
							}
							Image your_risk_imgs = Image.getInstance(your_risk_img);
							your_risk_imgs.scaleToFit(15, 15);
							your_risk_imgs.scalePercent(15);
							health_yourrisk.add(new Chunk(
									"Your genetic risk score for developing " + patient.getPHENOTYPE() + " is  ",
									result));
							health_yourrisk.add(new Chunk(patient.getYOUR_RISK(), fontofsecondpageRed));
							HealthReportcell3.addElement(health_yourrisk);
							HealthReportcell3.setRotation(0);
							health_yourrisk.setIndentationLeft(50f);
							HealthReportcell3.setPaddingLeft(25);
							HealthReportcell3.setUseAscender(true);
							HealthReportcell3.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							HealthReportcell3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							HealthReportcell3.setBorder(PdfPCell.NO_BORDER);
							HealthReportcell3.setBorder(PdfPCell.BOTTOM);
							HealthReportcell3.setFixedHeight(50);
							HealthReportcell3.setColspan(4);
							HealthReport.addCell(HealthReportcell3);
							PdfPCell HealthReportResultSymbol = new PdfPCell();
							yourriskimg.add(new Chunk(your_risk_imgs, 0, 0, true));
							yourriskimg.setIndentationRight(25f);
							yourriskimg.setIndentationLeft(10f);
							HealthReportResultSymbol.addElement(yourriskimg);
							HealthReportResultSymbol.setRotation(0);
							HealthReportResultSymbol.setUseAscender(true);
							HealthReportResultSymbol.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							HealthReportResultSymbol.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							HealthReportResultSymbol.setBorder(PdfPCell.NO_BORDER);
							HealthReportResultSymbol.setBorder(PdfPCell.BOTTOM);
							HealthReportResultSymbol.setFixedHeight(50);
							HealthReport.addCell(HealthReportResultSymbol);
							if (patient.getRISK_CATEGORY().equalsIgnoreCase("High")) {
								PdfPCell HealthReportcell5 = new PdfPCell();
								HealthReportcell5 = new PdfPCell(new Phrase(doS));
								HealthReportcell5.setRotation(90);
								HealthReportcell5.setBackgroundColor(new BaseColor(232, 139, 110));
								HealthReportcell5.setFixedHeight(320);
								HealthReportcell5.setPaddingLeft(6);
								HealthReportcell5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								HealthReportcell5.setBorder(PdfPCell.NO_BORDER);
								HealthReportcell5.setBorder(PdfPCell.BOTTOM);
								HealthReport.addCell(HealthReportcell5);
								PdfPCell HealthReportcell6 = new PdfPCell();
								Paragraph health_do = new Paragraph();
								health_do.add(new Chunk(patient.getDO_ACTION(), calibriregulartableblack));
								health_do.setAlignment(Element.ALIGN_JUSTIFIED);
								health_do.setIndentationLeft(5f);
								health_do.setIndentationRight(5f);
								HealthReportcell6.addElement(health_do);
								HealthReportcell6.setRotation(0);
								HealthReportcell6.setColspan(5);
								HealthReportcell6.setUseBorderPadding(true);
								HealthReportcell6.setFixedHeight(320);
								HealthReportcell6.setBorder(PdfPCell.NO_BORDER);
								HealthReportcell6.setBorder(PdfPCell.BOTTOM);
								HealthReport.addCell(HealthReportcell6);
								PdfPCell HealthReportcell7 = new PdfPCell();
								HealthReportcell7 = new PdfPCell(new Phrase(dont));
								HealthReportcell7.setRotation(90);
								HealthReportcell7.setBackgroundColor(new BaseColor(236, 157, 134));
								HealthReportcell7.setFixedHeight(300);
								HealthReportcell7.setPaddingLeft(5);
								HealthReportcell7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								HealthReportcell7.setBorder(PdfPCell.NO_BORDER);
								HealthReport.addCell(HealthReportcell7);
								PdfPCell HealthReportcell8 = new PdfPCell();
								Paragraph health_donot = new Paragraph();
								health_donot.add(new Chunk(patient.getDO_NOT_ACTION(), calibriregulartableblack));
								health_donot.setAlignment(Element.ALIGN_JUSTIFIED);
								health_donot.setIndentationLeft(5f);
								health_donot.setIndentationRight(5f);
								HealthReportcell8.addElement(health_donot);
								HealthReportcell8.setRotation(0);
								HealthReportcell8.setColspan(5);
								HealthReportcell8.setUseBorderPadding(true);
								HealthReportcell8.setFixedHeight(300);
								HealthReportcell8.setBorder(PdfPCell.NO_BORDER);
								HealthReportcell8.setBorder(PdfPCell.TOP);
								HealthReport.addCell(HealthReportcell8);

							} else {
								PdfPCell HealthReportcell5 = new PdfPCell();
								HealthReportcell5 = new PdfPCell(new Phrase(recmd));
								HealthReportcell5.setRotation(90);
								HealthReportcell5.setBackgroundColor(new BaseColor(232, 139, 110));
								HealthReportcell5.setFixedHeight(620);
								HealthReportcell5.setPaddingLeft(6);
								HealthReportcell5.setBorder(PdfPCell.NO_BORDER);
								HealthReportcell5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								HealthReport.addCell(HealthReportcell5);
								PdfPCell HealthReportcell6 = new PdfPCell();
								Paragraph health_do = new Paragraph(12);
								health_do.add(new Chunk(patient.getDO_ACTION(), calibriregulartableblack));
								health_do.setAlignment(Element.ALIGN_JUSTIFIED);
								health_do.setIndentationLeft(5f);
								health_do.setIndentationRight(5f);
								HealthReportcell6.addElement(health_do);
								HealthReportcell6.setRotation(0);
								HealthReportcell6.setColspan(5);
								HealthReportcell6.setUseBorderPadding(true);
								HealthReportcell6.setFixedHeight(620);
								HealthReportcell6.setBorder(PdfPCell.NO_BORDER);
								HealthReportcell6.setBorder(PdfPCell.TOP);
								HealthReport.addCell(HealthReportcell6);
							}

						}
					}
					document.add(HealthReport);
					document.setMargins(30f, 30f, 18f, 18f);
					document.newPage();
					String Habit_sep_img = "C:/Genetics_IMAGES/v2/Habits.jpg";
					Image Habit_sep = Image.getInstance(Habit_sep_img);
					Habit_sep.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
					Habit_sep.setAbsolutePosition(0, 0);
					document.add(Habit_sep);
					document.newPage();
					PdfPTable HabitReport = new PdfPTable(4);
					HabitReport.setWidths(new float[] { 0.5f, 4.0f, 3.5f, 1.0f });
					HabitReport.setWidthPercentage(100);
					HabitReport.setHeaderRows(0);
					HabitReport.setSkipFirstHeader(true);
					HabitReport.setTotalWidth(100);
					HabitReport.getDefaultCell().setBorderWidth(1f);
					HabitReport.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
					for (GeneReportDataPojo patient : patientDatalist) {
						if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Habit")
								&& !(patient.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))) {
							Anchor destAnchorhabit = new Anchor(patient.getPHENOTYPE().toUpperCase(), phe_font_BLACK);
							destAnchorhabit.setName(patient.getPHENOTYPE());
							destAnchorhabit.setReference("#" + patient.getPHENOTYPE() + "return");
							PdfPCell HabitReportcell1 = new PdfPCell();
							Paragraph destParahabit = new Paragraph();
							destParahabit.add(destAnchorhabit);
							destParahabit.setIndentationLeft(15f);
							HabitReportcell1.addElement(destParahabit);
							HabitReportcell1.setRotation(0);
							HabitReportcell1.setPaddingLeft(15f);
							HabitReportcell1.setBackgroundColor(new BaseColor(148, 171, 72));
							HabitReportcell1.setColspan(4);
							HabitReportcell1.setFixedHeight(40);
							HabitReportcell1.setVerticalAlignment(PdfPCell.ALIGN_CENTER);
							HabitReportcell1.setBorder(PdfPCell.NO_BORDER);
							HabitReportcell1.setPaddingTop(5f);
							HabitReport.addCell(HabitReportcell1);
							PdfPCell HabitReportcell7 = new PdfPCell();
							HabitReportcell7 = new PdfPCell(new Phrase(INTRODUCTION));
							HabitReportcell7.setRotation(90);
							HabitReportcell7.setBackgroundColor(new BaseColor(167, 185, 100));
							HabitReportcell7.setFixedHeight(270);
							HabitReportcell7.setPaddingLeft(6);
							HabitReportcell7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							HabitReportcell7.setBorder(PdfPCell.NO_BORDER);
							HabitReportcell7.setBorder(PdfPCell.BOTTOM);
							HabitReportcell7.setPaddingTop(13f);
							HabitReport.addCell(HabitReportcell7);
							PdfPCell HabitReportcell8 = new PdfPCell();
							Paragraph fit_desc = new Paragraph();
							fit_desc.add(new Chunk(patient.getDESCRIPTION(), calibriregulartableblack));
							fit_desc.setAlignment(Element.ALIGN_JUSTIFIED);
							fit_desc.setIndentationLeft(5f);
							fit_desc.setIndentationRight(5f);
							HabitReportcell8.addElement(fit_desc);
							HabitReportcell8.setRotation(0);
							HabitReportcell8.setColspan(3);
							HabitReportcell8.setUseBorderPadding(true);
							HabitReportcell8.setFixedHeight(270);
							HabitReportcell8.setBorder(PdfPCell.NO_BORDER);
							HabitReportcell8.setBorder(PdfPCell.BOTTOM);
							HabitReport.addCell(HabitReportcell8);
							PdfPCell HabitReportcell2 = new PdfPCell();
							HabitReportcell2 = new PdfPCell(new Phrase(YOUR_RESULT));
							HabitReportcell2.setRotation(90);
							HabitReportcell2.setBackgroundColor(new BaseColor(188, 204, 110));
							HabitReportcell2.setFixedHeight(50);
							HabitReportcell2.setPaddingLeft(6);
							HabitReportcell2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							HabitReportcell2.setBorder(PdfPCell.NO_BORDER);
							HabitReportcell2.setBorder(PdfPCell.BOTTOM);
							PdfPCell HabitReportcell3 = new PdfPCell();
							HabitReport.addCell(HabitReportcell2);
							if (REPORT_VERSION.equalsIgnoreCase("v2.1")) {
								if (patient.getRISK_CATEGORY().equalsIgnoreCase("High")) {
									fontofsecondpageRed = resultRed;
									your_risk_img = "C:/Genetics_IMAGES/v2/Red.png";
								} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Medium")) {
									fontofsecondpageRed = resultOrange;
									your_risk_img = "C:/Genetics_IMAGES/v2/Typical.png";
								} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Low")) {
									fontofsecondpageRed = resultGreen;
									your_risk_img = "C:/Genetics_IMAGES/v2/Green.png";
								} else {
									fontofsecondpageRed = resultGray;
									your_risk_img = "C:/Genetics_IMAGES/v2/Gray.png";
								}
							} else {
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
							}
							Image your_risk_imgs = Image.getInstance(your_risk_img);
							your_risk_imgs.scaleToFit(15, 15);
							your_risk_imgs.scalePercent(15);
							Paragraph habit_op_para = new Paragraph();
							habit_op_para.add(new Chunk(patient.getPOSSIBLE_OUTCOME(), fontofsecondpageRed));
							HabitReportcell3.addElement(habit_op_para);
							HabitReportcell3.setRotation(0);
							habit_op_para.setIndentationLeft(5f);
							HabitReportcell3.setPaddingLeft(5);
							HabitReportcell3.setUseAscender(true);
							HabitReportcell3.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							HabitReportcell3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							HabitReportcell3.setBorder(PdfPCell.NO_BORDER);
							HabitReportcell3.setBorder(PdfPCell.BOTTOM);
							HabitReportcell3.setFixedHeight(40);
							HabitReportcell3.setColspan(2);
							HabitReport.addCell(HabitReportcell3);
							PdfPCell HabReportResultSymbol = new PdfPCell();
							Paragraph po_img_hab = new Paragraph(12);
							po_img_hab.add(new Chunk(your_risk_imgs, 0, 0, true));
							po_img_hab.setIndentationRight(5f);
							po_img_hab.setIndentationLeft(10f);
							HabReportResultSymbol.addElement(po_img_hab);
							HabReportResultSymbol.setRotation(0);
							HabReportResultSymbol.setUseAscender(true);
							HabReportResultSymbol.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							HabReportResultSymbol.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							HabReportResultSymbol.setBorder(PdfPCell.NO_BORDER);
							HabReportResultSymbol.setBorder(PdfPCell.BOTTOM);
							HabReportResultSymbol.setFixedHeight(40);
							HabitReport.addCell(HabReportResultSymbol);
							PdfPCell HabitReportcell4 = new PdfPCell();
							HabitReportcell4 = new PdfPCell(new Phrase(MEAN));
							HabitReportcell4.setRotation(90);
							HabitReportcell4.setBackgroundColor(new BaseColor(188, 204, 110));
							HabitReportcell4.setFixedHeight(50);
							HabitReportcell4.setPaddingLeft(6);
							HabitReportcell4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							HabitReportcell4.setBorder(PdfPCell.NO_BORDER);
							HabitReportcell4.setBorder(PdfPCell.BOTTOM | PdfPCell.TOP);
							HabitReport.addCell(HabitReportcell4);
							PdfPCell HabitReportcell5 = new PdfPCell();
							Paragraph Habit_mean_para = new Paragraph();
							Habit_mean_para.add(new Chunk(patient.getMEANING_OF_HIGH(), calibriregulartableblack));
							Habit_mean_para.setAlignment(Element.ALIGN_JUSTIFIED);
							Habit_mean_para.setIndentationLeft(5f);
							Habit_mean_para.setIndentationRight(5f);
							HabitReportcell5.addElement(Habit_mean_para);
							HabitReportcell5.setRotation(0);
							HabitReportcell5.setUseBorderPadding(true);
							HabitReportcell5.setFixedHeight(70);
							HabitReportcell5.setBorder(PdfPCell.NO_BORDER);
							HabitReportcell5.setBorder(PdfPCell.BOTTOM | PdfPCell.TOP);
							HabitReportcell5.setUseAscender(true);
							HabitReportcell5.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							HabitReportcell5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							HabitReportcell5.setColspan(3);
							HabitReport.addCell(HabitReportcell5);
							PdfPCell HabitReportcell9 = new PdfPCell();
							HabitReportcell9 = new PdfPCell(new Phrase(recmd));
							HabitReportcell9.setRotation(90);
							HabitReportcell9.setBackgroundColor(new BaseColor(188, 204, 110));
							HabitReportcell9.setFixedHeight(60);
							HabitReportcell9.setPaddingLeft(5);
							HabitReportcell9.setFixedHeight(290);
							HabitReportcell9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							HabitReportcell9.setBorder(PdfPCell.NO_BORDER);
							HabitReportcell9.setBorder(PdfPCell.TOP);
							HabitReport.addCell(HabitReportcell9);
							PdfPCell HabitReportcell6 = new PdfPCell();
							Paragraph Habit_recmd_para = new Paragraph();
							Habit_recmd_para
									.add(new Chunk(patient.getRECOMMENDATION_HIGH_RISK(), calibriregulartableblack));
							Habit_recmd_para.setAlignment(Element.ALIGN_JUSTIFIED);
							Habit_recmd_para.setIndentationLeft(5f);
							Habit_recmd_para.setIndentationRight(5f);
							HabitReportcell6.addElement(Habit_recmd_para);
							HabitReportcell6.setRotation(0);
							HabitReportcell6.setColspan(3);
							HabitReportcell6.setUseBorderPadding(true);
							HabitReportcell6.setFixedHeight(290);
							HabitReportcell6.setBorder(PdfPCell.NO_BORDER);
							HabitReportcell6.setBorder(PdfPCell.TOP);
							HabitReport.addCell(HabitReportcell6);

						}
					}
					document.add(HabitReport);
					document.newPage();
					String food_sep_img = "C:/Genetics_IMAGES/v2/Food.jpg";
					Image food_sep = Image.getInstance(food_sep_img);
					food_sep.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
					food_sep.setAbsolutePosition(0, 0);
					document.add(food_sep);
					int fdcount = 0;
					if (REPORT_VERSION.equalsIgnoreCase("v2.1")) {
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
								} else if (fdcount < 175) {
									GeneReportDataPojo fd240 = new GeneReportDataPojo();
									fd240.setCATEGORIES(patient.getCATEGORIES());
									fd240.setNAME(patient.getNAME());
									fd240.setSUMMARY(patient.getSUMMARY());
									fd240.setSUB_PRI(patient.getSUB_PRI());
									fd240.setREPORT_STATUS(patient.getREPORT_STATUS());
									Fd5.add(fd240);
									fdcount = fdcount + 1;
								} else if (fdcount < 203) {
									GeneReportDataPojo fd280 = new GeneReportDataPojo();
									fd280.setCATEGORIES(patient.getCATEGORIES());
									fd280.setNAME(patient.getNAME());
									fd280.setSUMMARY(patient.getSUMMARY());
									fd280.setSUB_PRI(patient.getSUB_PRI());
									fd280.setREPORT_STATUS(patient.getREPORT_STATUS());
									Fd6.add(fd280);
									fdcount = fdcount + 1;
								} else if (fdcount < 232) {
									GeneReportDataPojo fd320 = new GeneReportDataPojo();
									fd320.setCATEGORIES(patient.getCATEGORIES());
									fd320.setNAME(patient.getNAME());
									fd320.setSUMMARY(patient.getSUMMARY());
									fd320.setSUB_PRI(patient.getSUB_PRI());
									fd320.setREPORT_STATUS(patient.getREPORT_STATUS());
									Fd7.add(fd320);
									fdcount = fdcount + 1;
								} else if (fdcount < 255) {
									GeneReportDataPojo fd360 = new GeneReportDataPojo();
									fd360.setCATEGORIES(patient.getCATEGORIES());
									fd360.setNAME(patient.getNAME());
									fd360.setSUMMARY(patient.getSUMMARY());
									fd360.setSUB_PRI(patient.getSUB_PRI());
									fd360.setREPORT_STATUS(patient.getREPORT_STATUS());
									Fd8.add(fd360);
									fdcount = fdcount + 1;
								} else if (fdcount < 274) {
									GeneReportDataPojo fd400 = new GeneReportDataPojo();
									fd400.setCATEGORIES(patient.getCATEGORIES());
									fd400.setNAME(patient.getNAME());
									fd400.setSUMMARY(patient.getSUMMARY());
									fd400.setSUB_PRI(patient.getSUB_PRI());
									fd400.setREPORT_STATUS(patient.getREPORT_STATUS());
									Fd9.add(fd400);
									fdcount = fdcount + 1;
								} else if (fdcount < 301) {
									GeneReportDataPojo fd440 = new GeneReportDataPojo();
									fd440.setCATEGORIES(patient.getCATEGORIES());
									fd440.setNAME(patient.getNAME());
									fd440.setSUMMARY(patient.getSUMMARY());
									fd440.setSUB_PRI(patient.getSUB_PRI());
									fd440.setREPORT_STATUS(patient.getREPORT_STATUS());
									Fd10.add(fd440);
									fdcount = fdcount + 1;
								} else if (fdcount < 327) {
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

					} else {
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
								} else if (fdcount < 175) {
									GeneReportDataPojo fd240 = new GeneReportDataPojo();
									fd240.setCATEGORIES(patient.getCATEGORIES());
									fd240.setNAME(patient.getNAME());
									fd240.setSUMMARY(patient.getSUMMARY());
									fd240.setSUB_PRI(patient.getSUB_PRI());
									fd240.setREPORT_STATUS(patient.getREPORT_STATUS());
									Fd5.add(fd240);
									fdcount = fdcount + 1;
								} else if (fdcount < 203) {
									GeneReportDataPojo fd280 = new GeneReportDataPojo();
									fd280.setCATEGORIES(patient.getCATEGORIES());
									fd280.setNAME(patient.getNAME());
									fd280.setSUMMARY(patient.getSUMMARY());
									fd280.setSUB_PRI(patient.getSUB_PRI());
									fd280.setREPORT_STATUS(patient.getREPORT_STATUS());
									Fd6.add(fd280);
									fdcount = fdcount + 1;
								} else if (fdcount < 232) {
									GeneReportDataPojo fd320 = new GeneReportDataPojo();
									fd320.setCATEGORIES(patient.getCATEGORIES());
									fd320.setNAME(patient.getNAME());
									fd320.setSUMMARY(patient.getSUMMARY());
									fd320.setSUB_PRI(patient.getSUB_PRI());
									fd320.setREPORT_STATUS(patient.getREPORT_STATUS());
									Fd7.add(fd320);
									fdcount = fdcount + 1;
								} else if (fdcount < 255) {
									GeneReportDataPojo fd360 = new GeneReportDataPojo();
									fd360.setCATEGORIES(patient.getCATEGORIES());
									fd360.setNAME(patient.getNAME());
									fd360.setSUMMARY(patient.getSUMMARY());
									fd360.setSUB_PRI(patient.getSUB_PRI());
									fd360.setREPORT_STATUS(patient.getREPORT_STATUS());
									Fd8.add(fd360);
									fdcount = fdcount + 1;
								} else if (fdcount < 280) {
									GeneReportDataPojo fd400 = new GeneReportDataPojo();
									fd400.setCATEGORIES(patient.getCATEGORIES());
									fd400.setNAME(patient.getNAME());
									fd400.setSUMMARY(patient.getSUMMARY());
									fd400.setSUB_PRI(patient.getSUB_PRI());
									fd400.setREPORT_STATUS(patient.getREPORT_STATUS());
									Fd9.add(fd400);
									fdcount = fdcount + 1;
								} else if (fdcount < 303) {
									GeneReportDataPojo fd440 = new GeneReportDataPojo();
									fd440.setCATEGORIES(patient.getCATEGORIES());
									fd440.setNAME(patient.getNAME());
									fd440.setSUMMARY(patient.getSUMMARY());
									fd440.setSUB_PRI(patient.getSUB_PRI());
									fd440.setREPORT_STATUS(patient.getREPORT_STATUS());
									Fd10.add(fd440);
									fdcount = fdcount + 1;
								} else if (fdcount < 325) {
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
					String gloss_sep_img = "C:/Genetics_IMAGES/v2/Gloss.jpg";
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
					List<GeneReportDataPojo> patientHealthGeneData = null;
					for (int i = 0; i < 2; i++) {
						if (i == 0) {
							patientHealthGeneData = patienthealthDatalist8;
						} else if (i == 1) {
							if (i == 1 && patienthealthDatalist12.size() > 1 && REPORT_VERSION.equalsIgnoreCase("v2")) {
								patientHealthGeneData = patienthealthDatalist9;
								// break ;
							} else {
								logger.info("should exist");
								break;
							}
						}
						document.setMargins(30f, 30f, 18f, 18f);
						document.newPage();
						PdfPTable health_gene_table = new PdfPTable(2);
						health_gene_table.setWidths(new float[] { 4.0f, 5.0f });
						health_gene_table.setHeaderRows(1);
						health_gene_table.setWidthPercentage(100);
						health_gene_table.getDefaultCell().setBorderWidth(1f);
						health_gene_table.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
						health_gene_table.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
						String[] health_gene_header = new String[] { "HEALTH", "DISEASE", "GENE LIST" };
						report3.setSplitLate(false);
						for (String column_health_gene_header : health_gene_header) {
							PdfPCell health_gene_headerCell = new PdfPCell();
							if (column_health_gene_header.equalsIgnoreCase("HEALTH")) {
								health_gene_headerCell = new PdfPCell(new Phrase("HEALTH", Pageboldheader));
								health_gene_headerCell.setBackgroundColor(new BaseColor(214, 186, 159));
								health_gene_headerCell.setColspan(2);
								health_gene_headerCell.setFixedHeight(35);
								health_gene_headerCell.setUseAscender(true);
								health_gene_headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
								health_gene_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								health_gene_headerCell.setBorder(PdfPCell.NO_BORDER);
								health_gene_headerCell.setBorder(PdfPCell.BOTTOM);
							} else {
								if (REPORT_VERSION.equalsIgnoreCase("v2")
										&& column_health_gene_header.equalsIgnoreCase("DISEASE")) {
									health_gene_headerCell = new PdfPCell(
											new Phrase("PARAMETER", fontoftableboldheader));
								} else {
									health_gene_headerCell = new PdfPCell(
											new Phrase(column_health_gene_header, fontoftableboldheader));
								}
								health_gene_headerCell.setBackgroundColor(new BaseColor(251, 223, 151));
								health_gene_headerCell.setUseAscender(true);
								health_gene_headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
								health_gene_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								health_gene_headerCell.setFixedHeight(35);
								if (column_health_gene_header.equalsIgnoreCase("DISEASE")) {
									health_gene_headerCell.setBorder(PdfPCell.BOTTOM | PdfPCell.RIGHT);
								} else {
									health_gene_headerCell.setBorder(PdfPCell.BOTTOM);
								}
							}
							health_gene_table.addCell(health_gene_headerCell);
						}
						for (GeneReportDataPojo patient : patientHealthGeneData) {
							PdfPCell health_gene_cell = new PdfPCell();
							health_gene_cell = new PdfPCell(
									new Phrase(patient.getPHENOTYPE(), calibriregulartableoutcomebold));
							health_gene_cell.setPaddingLeft(5);
							health_gene_cell.setUseAscender(true);
							health_gene_cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							health_gene_cell.setBorder(PdfPCell.NO_BORDER);
							health_gene_cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM | PdfPCell.RIGHT);
							health_gene_table.addCell(health_gene_cell);
							PdfPCell health_gene_cell_VAL = new PdfPCell();
							Paragraph health_gene_cell_VAL_para = new Paragraph();
							health_gene_cell_VAL_para
									.add(new Chunk(patient.getGENE_TESTED(), calibriregulartableoutcome));
							health_gene_cell_VAL.addElement(health_gene_cell_VAL_para);
							health_gene_cell_VAL.setPaddingLeft(5);
							health_gene_cell_VAL.setPaddingTop(7);
							health_gene_cell_VAL.setPaddingBottom(7);
							health_gene_cell_VAL.setPaddingRight(25f);
							health_gene_cell_VAL.setUseAscender(true);
							health_gene_cell_VAL.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							health_gene_cell_VAL.setBorder(PdfPCell.NO_BORDER);
							health_gene_cell_VAL.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
							health_gene_table.addCell(health_gene_cell_VAL);
						}
						document.add(health_gene_table);
					}
					
					document.setMargins(30f, 30f, 18f, 18f);
					document.newPage();
					PdfPTable Habit_gene_table = new PdfPTable(2);
					Habit_gene_table.setWidths(new float[] { 4.0f, 5.0f });
					Habit_gene_table.setWidthPercentage(100);
					String[] Habit_gene_header = new String[] { "HABITS", "TRAIT", "GENE LIST" };
					Habit_gene_table.setHeaderRows(2);
					Habit_gene_table.setTotalWidth(100);
					Habit_gene_table.getDefaultCell().setBorderWidth(1f);
					Habit_gene_table.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
					Habit_gene_table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
					Habit_gene_table.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
					for (String columnfitness_gene_header : Habit_gene_header) {
						PdfPCell habit_gene_headerCell = new PdfPCell();
						if (columnfitness_gene_header.equalsIgnoreCase("HABITS")) {
							habit_gene_headerCell = new PdfPCell(new Phrase("HABITS", Pageboldheader));
							habit_gene_headerCell.setBackgroundColor(new BaseColor(214, 186, 159));
							habit_gene_headerCell.setColspan(2);
							habit_gene_headerCell.setFixedHeight(35);
							habit_gene_headerCell.setUseAscender(true);
							habit_gene_headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							habit_gene_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							habit_gene_headerCell.setBorder(PdfPCell.NO_BORDER);
							habit_gene_headerCell.setBorder(PdfPCell.BOTTOM);

						} else {
							habit_gene_headerCell = new PdfPCell(
									new Phrase(columnfitness_gene_header, fontoftableboldheader));
							habit_gene_headerCell.setBackgroundColor(new BaseColor(251, 223, 151));
							habit_gene_headerCell.setUseAscender(true);
							habit_gene_headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							habit_gene_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							habit_gene_headerCell.setFixedHeight(35);
							if (columnfitness_gene_header.equalsIgnoreCase("TRAIT")) {
								habit_gene_headerCell.setBorder(PdfPCell.BOTTOM | PdfPCell.RIGHT);
							} else {
								habit_gene_headerCell.setBorder(PdfPCell.BOTTOM);
							}
						}
						Habit_gene_table.addCell(habit_gene_headerCell);
					}
					for (GeneReportDataPojo patient : patientDatalist) {
						PdfPCell habit_gene_cell = new PdfPCell();
						if (patient.getTYPE() != null && (patient.getTYPE().equalsIgnoreCase("Habit"))) {
							habit_gene_cell = new PdfPCell(
									new Phrase(patient.getPHENOTYPE(), calibriregulartableoutcomebold));
							habit_gene_cell.setUseAscender(true);
							habit_gene_cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							habit_gene_cell.setFixedHeight(35);
							habit_gene_cell.setPaddingLeft(5);
							habit_gene_cell.setBorder(PdfPCell.NO_BORDER);
							habit_gene_cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM | PdfPCell.RIGHT);
							Habit_gene_table.addCell(habit_gene_cell);
							habit_gene_cell = new PdfPCell(
									new Phrase(patient.getGENE_TESTED(), calibriregulartableoutcome));
							habit_gene_cell.setUseAscender(true);
							habit_gene_cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							habit_gene_cell.setPaddingLeft(5);
							habit_gene_cell.setFixedHeight(35);
							habit_gene_cell.setBorder(PdfPCell.NO_BORDER);
							habit_gene_cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
							Habit_gene_table.addCell(habit_gene_cell);
						}
					}
					document.add(Habit_gene_table);
					document.setMargins(30f, 30f, 18f, 18f);
					document.newPage();
					String disclaim = "C:/Genetics_IMAGES/v2/disclaimer.jpg";
					Image disc = Image.getInstance(disclaim);
					disc.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(),
							90);
					document.add(disc);
					document.add(new Paragraph("\n"));
					Paragraph discliamerpara = null;
					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						discliamerpara = new Paragraph(
								"These Tests screen for select clinically relevant genetic variations in human genomic DNA to assess genetic risk or predisposition to various health conditions and/or traits. These Tests may require further confirmatory tests and advice of a qualified medical practitioner before any action is taken and Aqua Medical Laboratories shall not be responsible for the same. Genetic risks are merely indicators of the genetic condition of the individual. If data indicates no substantial genetic risk for a particular health condition, it does not imply complete protection of that individual from that particular health condition. Similarly, if data indicates a substantial genetic risk for a particular health condition, it does not imply certainty to develop the health condition. The likelihood of an individual developing a particular health condition is substantially dependent on his/her lifestyle and other factors. Genetics is only part of the picture of any individual's state of being. Also, the understanding of genetic information is rapidly evolving and at any given time Aqua Medical Laboratories can only comprehend part of the picture of the role of genetics, and only a trained physician or other health care provider can assess current state of health or health conditions, taking into account all the factors. Further, Aqua Medical Laboratories's services are largely dependent on the assistance provided by Aqua Medical Laboratories's partners depending upon their expertise in the relevant areas which shall cause certain variations in the Test results. Aqua Medical Laboratories shall not be responsible for such variations or for the loss of your Samples or any information, due to malfunction or destruction of data servers or other catastrophic events beyond our control. The individual taking the test shall continue seeking any advice or treatment that he/she has been availing from any other qualified healthcare provider or qualified medical practitioner for any previously diagnosed ailments or health conditions. No part of Aqua Medical Laboratories's services including but not limited to the reports, instructions call, genetic counselling call are intended as a substitute for, nor does it replace, professional medical advice, diagnosis, or treatment. To the maximum extent permitted by applicable law, the services of Aqua Medical Laboratories are provided without warranties of any kind, whether express or implied, including, but not limited to, implied warranties of merchantability, fitness for a purpose, or non-infringement.",
								calibrifonttablelight);
					} else {
						discliamerpara = new Paragraph(
								"These Tests screen for select clinically relevant genetic variations in human genomic DNA to assess genetic risk or predisposition to various health conditions and/or traits. These Tests may require further confirmatory tests and advice of a qualified medical practitioner before any action is taken and Aqua Medical Laboratories shall not be responsible for the same. Genetic risks are merely indicators of the genetic condition of the individual. If data indicates no substantial genetic risk for a particular health condition, it does not imply complete protection of that individual from that particular health condition. Similarly, if data indicates a substantial genetic risk for a particular health condition, it does not imply certainty to develop the health condition. The likelihood of an individual developing a particular health condition is substantially dependent on his/her lifestyle and other factors. Genetics is only part of the picture of any individual's state of being. Also, the understanding of genetic information is rapidly evolving and at any given time Aqua Medical Laboratories can only comprehend part of the picture of the role of genetics, and only a trained physician or other health care provider can assess current state of health or health conditions, taking into account all the factors. Further, Aqua Medical Laboratories's services are largely dependent on the assistance provided by Aqua Medical Laboratories's partners depending upon their expertise in the relevant areas which shall cause certain variations in the Test results. Aqua Medical Laboratories shall not be responsible for such variations or for the loss of your Samples or any information, due to malfunction or destruction of data servers or other catastrophic events beyond our control. The individual taking the test shall continue seeking any advice or treatment that he/she has been availing from any other qualified healthcare provider or qualified medical practitioner for any previously diagnosed ailments or health conditions. No part of Aqua Medical Laboratories's services including but not limited to the reports, instructions call, genetic counselling call are intended as a substitute for, nor does it replace, professional medical advice, diagnosis, or treatment. To the maximum extent permitted by applicable law, the services of Aqua Medical Laboratories are provided without warranties of any kind, whether express or implied, including, but not limited to, implied warranties of merchantability, fitness for a purpose, or non-infringement.",
								calibrifonttablelight);
					}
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
			}
		}

	}

	@Override
	public void cellLayout(PdfPCell arg0, Rectangle arg1, PdfContentByte[] arg2) {

	}

	@Override
	protected void buildPdfDocument(Map<String, Object> model, Document document, PdfWriter writer,
			HttpServletRequest request, HttpServletResponse response) throws Exception {

	}

}
