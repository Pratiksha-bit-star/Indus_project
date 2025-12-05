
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
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import com.indus.constant.SftpLogger;
import com.indus.source.form.GeneReportDataPojo;
import com.indus.source.form.GeneReportDataPojoComparatoer;
import com.indus.source.service.AccountService;
import com.indus.source.service.CorporateService;
import com.indus.source.service.CustomSessionRegistry;
import com.indus.source.service.GeneticService;
import com.indus.source.service.GraphHistoryService;
import com.indus.source.service.HIMSService;
import com.indus.source.service.HistorySourceService;
import com.indus.source.service.MIDCreationService;
import com.indus.source.service.MasterService;
import com.indus.source.service.Phcservices;
import com.indus.source.service.SourceService;
import com.indus.user.dao.UserDao;
import com.indus.user.service.RegisterServies;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPCellEvent;
import com.itextpdf.text.pdf.PdfPTable;
import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.SftpATTRS;
import com.itextpdf.text.Anchor;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.ColumnText;
import com.itextpdf.text.pdf.GrayColor;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfGState;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.draw.LineSeparator;

@Configuration
@ComponentScan({ "com.indus.controller" })
@EnableScheduling
@RequestMapping("/Genetics/getGeneticsReport.htm")
public class CronBulkProcessForCovid extends AbstractITextPdfView implements PdfPCellEvent {
	@Autowired
	private GeneticService geneticService;
	String your_risk_img = null;
	File fileval;

//@Scheduled(cron = "0 52 13 ? * *")
	public void ScheduledBulkProvessing() {

		String version_type = "v2.2";
		List<GeneReportDataPojo> ReportData = geneticService.getAllBarcodeDataForBulkReport(version_type,"English");
		for (GeneReportDataPojo barcodelistobj : ReportData) {
			String barcodeno = barcodelistobj.getBARCODE();

			if (barcodelistobj.getBARCODE() != null && barcodelistobj.getSTATUS() != null) {
				// List<GeneReportDataPojo> ListOfGeneReportDataPojo =
				// geneticService.getListOfGeneReportData(barcodeno,barcodelistobj.getSTATUS(),
				// barcodelistobj.getREPORT_VERSION());
				List<GeneReportDataPojo> ListOfGeneNutriReportDataPojo = geneticService
						.getListOfGenNutriReportData(barcodeno, "English", barcodelistobj.getREPORT_VERSION());
				@SuppressWarnings({ "unchecked", "rawtypes" })
				List<GeneReportDataPojo> SemiFinalReport = new ArrayList(ListOfGeneNutriReportDataPojo);
				/// SemiFinalReport.addAll(ListOfGeneNutriReportDataPojo);
				Collections.sort(SemiFinalReport, new GeneReportDataPojoComparatoer());
				List<GeneReportDataPojo> patientDatalist = (List<GeneReportDataPojo>) SemiFinalReport;
				List<GeneReportDataPojo> FoodSources = geneticService.getListOfFoodSourcesData("English",
						barcodelistobj.getREPORT_VERSION());
				List<GeneReportDataPojo> Glossary = geneticService.getListOfListOfGlossary("English",
						barcodelistobj.getREPORT_VERSION());

				Map<String, List<GeneReportDataPojo>> version2data = new HashMap<String, List<GeneReportDataPojo>>();
				version2data.put("dynamicdata", patientDatalist);
				version2data.put("foodsource", FoodSources);
				version2data.put("glossary", Glossary);

				String Barcode = patientDatalist.get(0).getBARCODE();
				String Name = patientDatalist.get(0).getNAME();
				FileOutputStream file = null;
				try {
					fileval = new File("E://" + Barcode + "_" + Name + ".Pdf");
					file = new FileOutputStream(fileval);
					com.itextpdf.text.Rectangle pagesize = new com.itextpdf.text.Rectangle(540, 760);
					Document document = new Document(pagesize);
					PdfWriter writer = PdfWriter.getInstance(document, file);
					Name = Name.trim().toUpperCase();
					String name_array[] = Name.split(" ", 2);
					String USER_PASS = name_array[0].toLowerCase();
					writer.setEncryption(USER_PASS.getBytes(), null, PdfWriter.ALLOW_PRINTING,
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
					List<GeneReportDataPojo> patienthealthDatalist14 = new ArrayList<GeneReportDataPojo>();
					List<GeneReportDataPojo> Fd0 = new ArrayList<GeneReportDataPojo>();
					List<GeneReportDataPojo> Fd1 = new ArrayList<GeneReportDataPojo>();
					Date date = new Date();
					SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
					String header_imgstring = "C:/Genetics_IMAGES/v2.2/first_page.jpg";
					Image header_img = Image.getInstance(header_imgstring);
					header_img.scaleToFit(
							document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), 5);
					header_img.scalePercent(10f);
					LineSeparator separator = new LineSeparator();
					separator.setPercentage(98);
					separator.setLineColor(BaseColor.LIGHT_GRAY);
					String IMG1 = "C:/Genetics_IMAGES/v2.2/first_page.jpg";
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
					PdfPTable Infotable = new PdfPTable(2);
					Infotable.setSpacingBefore(700);
					Infotable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					PdfPCell cell;
					Paragraph name = new Paragraph("Name:", fontoftable);
					cell = new PdfPCell(name);
					cell.setBorder(PdfPCell.NO_BORDER);
					Infotable.addCell(cell);
					Paragraph nameval = new Paragraph(
							WordUtils.capitalizeFully(patientDatalist.get(0).getNAME().trim()), fontoftable);
					// Paragraph nameval = new Paragraph("LastName
					// FirstName",fontoftable);
					cell = new PdfPCell(nameval);
					cell.setBorder(PdfPCell.NO_BORDER);
					Infotable.addCell(cell);
					Paragraph age = new Paragraph("Age:", fontoftable);
					cell = new PdfPCell(age);
					cell.setBorder(PdfPCell.NO_BORDER);
					Infotable.addCell(cell);
					Paragraph ageval = new Paragraph(patientDatalist.get(0).getAGE(), fontoftable);
					cell = new PdfPCell(ageval);
					cell.setBorder(PdfPCell.NO_BORDER);
					Infotable.addCell(cell);
					Paragraph gender = new Paragraph("Gender:", fontoftable);
					cell = new PdfPCell(gender);
					cell.setBorder(PdfPCell.NO_BORDER);
					Infotable.addCell(cell);
					Paragraph genderval = new Paragraph(patientDatalist.get(0).getGENDER(), fontoftable);
					cell = new PdfPCell(genderval);
					cell.setBorder(PdfPCell.NO_BORDER);
					Infotable.addCell(cell);
					Paragraph benf = new Paragraph("Beneficiary ID:", fontoftable);
					cell = new PdfPCell(benf);
					cell.setBorder(PdfPCell.NO_BORDER);
					Infotable.addCell(cell);
					String Beneficary_Id = null;
					for (GeneReportDataPojo patient : patientDatalist) {
						if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Covid")) {

							if (patient.getBENEFICARY_ID() != null && !patient.getBENEFICARY_ID().isEmpty()) {
								Beneficary_Id = patient.getBENEFICARY_ID().trim();
							} else {
								Beneficary_Id = "null";
							}
						}
					}
					Paragraph barval = new Paragraph(Beneficary_Id, fontoftable);
					// Paragraph barval = new Paragraph("-", fontoftable);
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
					Infotable.writeSelectedRows(0, 5, 0, -1, 300, 100, writer.getDirectContent());
					document.setMargins(30f, 30f, 20f, 18f);
					document.newPage();
					String IMG3 = "C:/Genetics_IMAGES/report Print/Und.png";
					Image img3 = Image.getInstance(IMG3);
					img3.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(),
							150);
					document.add(img3);
					String REPORT_VERSION = patientDatalist.get(0).getREPORT_VERSION();
					Paragraph paragraph = null;

					paragraph = new Paragraph(
							"The ongoing COVID-19 pandemic has affected the entire world in many ways making clinical, social, psychological, and financial impacts. Entire society is working together to fight this pandemic with all possible efforts from their end. Indus Health Plus also took an effort to put together all the available knowledge regarding the role of genetic factors in COVID-19 and has come forward with this COVID-19 genetic test report, COVIDNAwise.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(15);
					document.add(paragraph);
					paragraph = new Paragraph(
							"Like any other clinical condition or physiological traits, COVID-19 is also a result of complex interaction between genetic factors and environmental or lifestyle factors (mainly the exposure to SARS-Cov-2 virus). We still have a long way to go to understand this complex interplay between this virus and an individual’s response to it. Nevertheless, scientists have already identified some potential genetic factors that may impact an individual’s genetic predisposition to COVID-19 and its associated complications.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(15);
					document.add(paragraph);
					paragraph = new Paragraph(
							"In this report, a total of 18 parameters are reported under 3 categories. In the first category “Susceptibility and Severity of COVID-19”, 6 parameters are reported that talks about your genetic susceptibility for acquiring COVID-19 infection and your genetic risk for various complications like respiratory failure, acute respiratory distress syndrome and sepsis that are seen in severe COVID-19 cases. In the second category “Nutrition and COVID-19”, your genetic risk for vitamin (Vitamin C and Vitamin D) and mineral (Zinc and Selenium) deficiency and antioxidant requirement are reported (total 5 parameters). These nutrients have an important role in maintaining and boosting your immunity that helps in fighting against infections like COVID-19. In the third category “Comorbidities of COVID-19”, we report about 7 health parameters (e.g. Type 2 Diabetes, Obesity, etc.) that are known to increase the severity of outcomes in COVID-19 patients.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(15);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"It should be noted that out of the 18 parameters, 7 are new parameters and 11 are old parameters whose genetic risk was previously reported in DNAwise test report. We are now reporting these 11 old parameters again in this report in context of their relevance in COVID-19. First few pages of this report will give you a Summary of Results for all the 18 parameters. Detailed report and recommendations based on your genetic results are then elaborated in subsequent pages of the report.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(15);
					;
					document.add(paragraph);
					paragraph = new Paragraph(
							"This genetic testing report is based on SNP genotyping of your DNA (extracted through saliva and blood sample) using the microarray technology like in your DNAwise report and uses the same reporting algorithm as used for reporting of parameters in the Nutrition and Fitness section of DNAwise report. The results are clear and interpretation is direct. The results report your genetic tendencies for various parameters based on the genotype and are categorized into High, Medium, Low or Typical categories, which are color coded for the 7 new parameters (given in below table).",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(15);
					document.add(paragraph);

					document.setMargins(30f, 30f, 20f, 18f);
					document.newPage();
					String IMG5 = "C:/Genetics_IMAGES/report Print/Und.png";
					Image img5 = Image.getInstance(IMG5);
					img5.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(),
							150);
					document.add(img5);
					document.add(new Paragraph("\n"));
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
						Nutri_stat_cell.setFixedHeight(25);
						Nutri_stat_cell.setBorderColor(BaseColor.BLACK);
						Nutri_stat_cell.setUseAscender(true);
						Nutri_stat_cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Nutri_stat_table.addCell(Nutri_stat_cell);
					}

					PdfPCell Nutri_stat_cell11 = new PdfPCell();
					Nutri_stat_cell11 = new PdfPCell(
							new Phrase("High likelihood of zinc deficiency", fontofsecondpage));
					Nutri_stat_cell11.setUseAscender(true);
					Nutri_stat_cell11.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell11.setFixedHeight(25);
					Nutri_stat_table.addCell(Nutri_stat_cell11);

					PdfPCell Nutri_stat_cell13 = new PdfPCell();
					Nutri_stat_cell13 = new PdfPCell(new Phrase("Red", fontofsecondpageRed));
					Nutri_stat_cell13.setUseAscender(true);
					Nutri_stat_cell13.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell13.setFixedHeight(25);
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
					Nutri_stat_cell14 = new PdfPCell(new Phrase("High risk", fontofsecondpageRed));
					Nutri_stat_cell14.setUseAscender(true);
					Nutri_stat_cell14.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_cell14.setFixedHeight(25);
					Nutri_stat_table.addCell(Nutri_stat_cell14);
					PdfPCell Nutri_stat_cell21 = new PdfPCell();
					Nutri_stat_cell21 = new PdfPCell(
							new Phrase("Moderate likelihood of selenium deficiency", fontofsecondpage));
					Nutri_stat_cell21.setUseAscender(true);
					Nutri_stat_cell21.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell21.setFixedHeight(25);
					Nutri_stat_table.addCell(Nutri_stat_cell21);

					PdfPCell Nutri_stat_cell23 = new PdfPCell();
					Nutri_stat_cell23 = new PdfPCell(new Phrase("Orange", fontofsecondpageOrange));
					Nutri_stat_cell23.setUseAscender(true);
					Nutri_stat_cell23.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell23.setFixedHeight(25);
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
					Nutri_stat_cell24 = new PdfPCell(new Phrase("Medium risk", fontofsecondpageOrange));
					Nutri_stat_cell24.setUseAscender(true);
					Nutri_stat_cell24.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell24.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_cell24.setFixedHeight(25);
					Nutri_stat_table.addCell(Nutri_stat_cell24);
					PdfPCell Nutri_stat_cell31 = new PdfPCell();
					Nutri_stat_cell31 = new PdfPCell(
							new Phrase("Low genetic susceptibility of acquiring Covid-19 infection", fontofsecondpage));
					Nutri_stat_cell31.setUseAscender(true);
					Nutri_stat_cell31.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell31.setFixedHeight(25);
					Nutri_stat_table.addCell(Nutri_stat_cell31);
					PdfPCell Nutri_stat_cell33 = new PdfPCell();
					Nutri_stat_cell33 = new PdfPCell(new Phrase("Green", fontofsecondpageGreen));
					Nutri_stat_cell33.setUseAscender(true);
					Nutri_stat_cell33.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell33.setFixedHeight(25);
					Nutri_stat_cell33.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_table.addCell(Nutri_stat_cell33);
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
					PdfPCell Nutri_stat_cell34 = new PdfPCell();
					Nutri_stat_cell34 = new PdfPCell(new Phrase("Low risk", fontofsecondpageGreen));
					Nutri_stat_cell34.setUseAscender(true);
					Nutri_stat_cell34.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell34.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_cell34.setFixedHeight(25);
					Nutri_stat_table.addCell(Nutri_stat_cell34);
					PdfPCell Nutri_stat_cell41 = new PdfPCell();
					Nutri_stat_cell41 = new PdfPCell(new Phrase("Typical risk of sepsis", fontofsecondpage));
					Nutri_stat_cell41.setUseAscender(true);
					Nutri_stat_cell41.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell41.setFixedHeight(25);
					Nutri_stat_table.addCell(Nutri_stat_cell41);
					PdfPCell Nutri_stat_cell43 = new PdfPCell();
					Nutri_stat_cell43 = new PdfPCell(new Phrase("Grey", fontofsecondpageGray));
					Nutri_stat_cell43.setUseAscender(true);
					Nutri_stat_cell43.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell43.setFixedHeight(25);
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
					Nutri_stat_cell44 = new PdfPCell(new Phrase("Typical risk", fontofsecondpageGray));
					Nutri_stat_cell44.setUseAscender(true);
					Nutri_stat_cell44.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					Nutri_stat_cell44.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					Nutri_stat_cell44.setFixedHeight(25);
					Nutri_stat_table.addCell(Nutri_stat_cell44);
					document.add(Nutri_stat_table);

					paragraph = new Paragraph(
							"For the 11 old parameters, results are not coded in these colors and result is given in black color only, as your genetic risk for these parameters is already given in your DNAwise report.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(15);
					paragraph.setSpacingBefore(15);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph("Please note:", fontofsecondpagebold);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);

					paragraph = new Paragraph(
							"1. Environmental and lifestyle factors are also important apart from your genetics. A low risk given in the report implies low genetic risk and does not guarantee that the individual will not contract the infection, even upon exposure to virus. Similarly, a high genetic risk does not mean that the individual will certainly get the infection, even if he follows all the safety measures. Your exposure to SARS-Cov-2 virus is the most critical factor that influences your chances of acquiring COVID-19 infection.",
							fontofsecondpage);

					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"2. The data we have analyzed here is only a small part of your entire genetic makeup based on the current literature and evidence. You may carry many more genetic variations than the ones reported here that are not known (owing to limited studies) to be associated with COVID-19 as yet but may have a strong impact on your predisposition towards these parameters.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"3. This report is not diagnostic and any health concerns or significant lifestyle changes should always be discussed with a healthcare professional first. However, the combination of personalized genetic analysis and optimal lifestyle choices provides a new and powerful approach for taking steps to prevent COVID-19.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"4. This report is for informational purposes only. The COVID-19 pandemic is an ongoing crisis, and science is still at an early stage of understanding its effects. No effective or FDA-approved products are yet available to treat COVID-19.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"5. You must not make any changes in your treatment (if already taking medicines for some ailments) solely based on this report without the guidance of your healthcare provider. All the health recommendations and recommended tests suggested in this report must be done only after discussion with your physician.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"6. If you have any doubts about any part of this report or about genetic tests in general, please consult our genetic counselors or any other health personnel who are experts in Genetic Diagnosis or are Specialized Physicians.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					paragraph.setSpacingAfter(20);
					document.add(paragraph);

					paragraph = new Paragraph(
							"With these points in mind, you are now ready to understand about your genetic makeup, the impact it may have on your susceptibility to COVID-19 and its associated complications, and how you can use this information for taking measures against COVID-19!",
							fontofsecondpagebold);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					int npcount = 0;
					for (GeneReportDataPojo patient : patientDatalist) {
						if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Covid")) {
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
							}
						}
					}
					List<GeneReportDataPojo> nData = null;
					nData = patienthealthDatalist11;
					if (patientDatalist.get(0).getCATEGORIES()
							.equalsIgnoreCase("Susceptibility and Severity of COVID-19")) {
						page_count = 05;
					}
					document.setMargins(30f, 30f, 18f, 18f);
					document.newPage();
					PdfPTable report2 = new PdfPTable(3);
					report2.setWidths(new float[] { 3.0f, 5.0f, 1.0f });
					report2.setWidthPercentage(100);
					String[] report2header = new String[] { "covid", "Parameter", "Your Result", "PAGE No." };
					report2.setHeaderRows(2);
					report2.setTotalWidth(100);
					report2.getDefaultCell().setBorderWidth(1f);
					report2.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
					Phrase health_summaary = new Phrase(new Chunk("COVIDNAwise",
							FontFactory.getFont(FontFactory.HELVETICA, 25, Font.BOLD, BaseColor.WHITE)));
					health_summaary.add(new Phrase(new Chunk("\nSUMMARY",
							FontFactory.getFont(FontFactory.HELVETICA, 20, Font.BOLD, BaseColor.WHITE))));

					for (String columnreport2Header : report2header) {
						PdfPCell Report2headerCell = new PdfPCell();
						if (columnreport2Header.equalsIgnoreCase("covid")) {
							Paragraph helpara = new Paragraph();
							helpara.add(health_summaary);
							helpara.setIndentationLeft(300);
							Report2headerCell.addElement(helpara);
							Report2headerCell.setBackgroundColor(new BaseColor(232, 125, 73));
							Report2headerCell.setColspan(3);
							Report2headerCell.setFixedHeight(60);
							Report2headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Report2headerCell.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							// Report2headerCell.setRightIndent(150);
							// Report2headerCell.setLeft(140);
							Report2headerCell.setBorder(PdfPCell.NO_BORDER);

						} else {
							Report2headerCell = new PdfPCell(new Phrase(columnreport2Header, fontoftableboldheader));
							Report2headerCell.setBackgroundColor(new BaseColor(214, 186, 159));
							Report2headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Report2headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							Report2headerCell.setFixedHeight(35);
							Report2headerCell.setBorder(PdfPCell.NO_BORDER);
							if (columnreport2Header.equalsIgnoreCase("Parameter")
									|| columnreport2Header.equalsIgnoreCase("Your Result")) {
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
						if (nutri1.getTYPE() != null && nutri1.getTYPE().equalsIgnoreCase("Covid")
								&& !(nutri1.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))
								&& !(nutri1.getCATEGORIES().equalsIgnoreCase("Co-Morbidities of COVID-19"))) {
							if (nutri1.getSUB_PRI() != null && nutri1.getSUB_PRI() == 1) {
								Paragraph phe_cat = new Paragraph(10);
								phe_cat.add(new Chunk(nutri1.getCATEGORIES() + "", fontoftableboldheader));
								phe_cat.setAlignment(Element.ALIGN_CENTER);
								Report20Cell.addElement(phe_cat);
								if (nutri1.getCATEGORIES()
										.equalsIgnoreCase("Susceptibility and Severity of COVID-19")) {
									Report20Cell.setBackgroundColor(new BaseColor(236, 154, 76));
								}
								if (nutri1.getCATEGORIES().equalsIgnoreCase("Nutrition and COVID-19")) {
									Report20Cell.setBackgroundColor(new BaseColor(179, 163, 84));
								}

								Report20Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								Report20Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
								Report20Cell.setFixedHeight(35);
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
							Report21Cell.setFixedHeight(35);
							Report21Cell.setPaddingLeft(20);
							Report21Cell.setBorder(PdfPCell.NO_BORDER);
							Report21Cell.setBorder(PdfPCell.BOTTOM | PdfPCell.TOP | PdfPCell.RIGHT);
							report2.addCell(Report21Cell);
							Paragraph avg_rsk_para = new Paragraph();
							avg_rsk_para.add(new Chunk(nutri1.getPOSSIBLE_OUTCOME(), und));
							Report22Cell.addElement(avg_rsk_para);
							Report22Cell.setFixedHeight(35);
							Report22Cell.setUseAscender(true);
							Report22Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Report22Cell.setPaddingLeft(10f);
							Report22Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							Report22Cell.setBorder(PdfPCell.NO_BORDER);
							Report22Cell.setBorder(PdfPCell.BOTTOM | PdfPCell.TOP | PdfPCell.RIGHT | PdfPCell.LEFT);
							report2.addCell(Report22Cell);
							Paragraph page_no_nitri = new Paragraph();
							if (nutri1.getCATEGORIES().equalsIgnoreCase("Nutrition and COVID-19")
									&& nutri1.getPHENOTYPE().equalsIgnoreCase("Zinc Deficiency")) {
								page_count = 12;
							}
							page_count = page_count + 1;
							Anchor linkAnchorpageno = new Anchor("" + page_count, und);
							linkAnchorpageno.setReference("#" + nutri1.getPHENOTYPE());
							page_no_nitri.setAlignment(Element.ALIGN_CENTER);
							page_no_nitri.add(linkAnchorpageno);
							Report23Cell.addElement(page_no_nitri);
							Report23Cell.setFixedHeight(35);
							Report23Cell.setUseAscender(true);
							Report23Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Report23Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							Report23Cell.setBorder(PdfPCell.NO_BORDER);
							Report23Cell.setBorder(PdfPCell.BOTTOM | PdfPCell.TOP | PdfPCell.LEFT);
							report2.addCell(Report23Cell);
						}
					}
					document.add(report2);

					document.setMargins(30f, 30f, 18f, 18f);
					document.newPage();
					page_count = 18;
					PdfPTable report1 = new PdfPTable(3);
					report1.setWidths(new float[] { 3.0f, 5.0f, 1.0f });
					report1.setWidthPercentage(100);
					String[] report1header = new String[] { "covid", "Parameter", "Your Result", "PAGE No." };
					report1.setHeaderRows(2);
					report1.setTotalWidth(100);
					report1.getDefaultCell().setBorderWidth(1f);
					report1.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);

					for (String columnreport1Header : report1header) {
						PdfPCell report1headerCell = new PdfPCell();
						if (columnreport1Header.equalsIgnoreCase("covid")) {
							Paragraph helpara = new Paragraph();
							helpara.add(health_summaary);
							helpara.setIndentationLeft(300);
							report1headerCell.addElement(helpara);
							report1headerCell.setBackgroundColor(new BaseColor(232, 125, 73));
							report1headerCell.setColspan(3);
							report1headerCell.setFixedHeight(60);
							report1headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							report1headerCell.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							// report1headerCell.setRightIndent(110);
							// report1headerCell.setLeft(140);
							report1headerCell.setBorder(PdfPCell.NO_BORDER);

						} else {
							report1headerCell = new PdfPCell(new Phrase(columnreport1Header, fontoftableboldheader));
							report1headerCell.setBackgroundColor(new BaseColor(214, 186, 159));
							report1headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							report1headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							report1headerCell.setFixedHeight(35);
							report1headerCell.setBorder(PdfPCell.NO_BORDER);
							if (columnreport1Header.equalsIgnoreCase("Parameter")
									|| columnreport1Header.equalsIgnoreCase("Your Result")) {
								report1headerCell.setBorder(PdfPCell.RIGHT);
							}
						}
						report1.addCell(report1headerCell);
					}

					for (GeneReportDataPojo nutri1 : nData) {
						PdfPCell report10Cell = new PdfPCell();
						PdfPCell report11Cell = new PdfPCell();
						PdfPCell report12Cell = new PdfPCell();
						PdfPCell report13Cell = new PdfPCell();
						if (nutri1.getTYPE() != null && nutri1.getTYPE().equalsIgnoreCase("Covid")
								&& !(nutri1.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))
								&& (nutri1.getCATEGORIES().equalsIgnoreCase("Co-Morbidities of COVID-19"))) {
							if (nutri1.getSUB_PRI() != null && nutri1.getSUB_PRI() == 1) {
								Paragraph phe_cat = new Paragraph(10);
								phe_cat.add(new Chunk(nutri1.getCATEGORIES() + "", fontoftableboldheader));
								phe_cat.setAlignment(Element.ALIGN_CENTER);
								report10Cell.addElement(phe_cat);
								if (nutri1.getCATEGORIES().equalsIgnoreCase("Co-Morbidities of COVID-19")) {
									report10Cell.setBackgroundColor(new BaseColor(148, 171, 72));
								}
								report10Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								report10Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
								report10Cell.setFixedHeight(35);
								report10Cell.setColspan(3);
								report10Cell.setBorder(PdfPCell.NO_BORDER);
								report10Cell.setBorder(PdfPCell.BOTTOM);
								report1.addCell(report10Cell);
							}
							Anchor linkAnchorCoMorbi = new Anchor("" + nutri1.getPHENOTYPE(), und);
							linkAnchorCoMorbi.setReference("#" + nutri1.getPHENOTYPE());
							linkAnchorCoMorbi.setName(nutri1.getPHENOTYPE() + "return");
							Paragraph linkPara = new Paragraph(10);
							linkPara.add(linkAnchorCoMorbi);
							report11Cell.addElement(linkPara);
							report11Cell.setUseAscender(true);
							report11Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							report11Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							report11Cell.setFixedHeight(35);
							report11Cell.setPaddingLeft(20);
							report11Cell.setBorder(PdfPCell.NO_BORDER);
							report11Cell.setBorder(PdfPCell.BOTTOM | PdfPCell.TOP | PdfPCell.RIGHT);
							report1.addCell(report11Cell);
							Paragraph avg_rsk_para = new Paragraph();
							avg_rsk_para.add(new Chunk(nutri1.getPOSSIBLE_OUTCOME(), und));
							report12Cell.addElement(avg_rsk_para);
							report12Cell.setFixedHeight(35);
							report12Cell.setUseAscender(true);
							report12Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							report12Cell.setPaddingLeft(10f);
							report12Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							report12Cell.setBorder(PdfPCell.NO_BORDER);
							report12Cell.setBorder(PdfPCell.BOTTOM | PdfPCell.TOP | PdfPCell.RIGHT | PdfPCell.LEFT);
							report1.addCell(report12Cell);
							Paragraph page_no_nitri = new Paragraph();
							page_count = page_count + 1;
							Anchor linkAnchorpageno = new Anchor("" + page_count, und);
							linkAnchorpageno.setReference("#" + nutri1.getPHENOTYPE());
							page_no_nitri.setAlignment(Element.ALIGN_CENTER);
							page_no_nitri.add(linkAnchorpageno);
							report13Cell.addElement(page_no_nitri);
							report13Cell.setFixedHeight(35);
							report13Cell.setUseAscender(true);
							report13Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							report13Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							report13Cell.setBorder(PdfPCell.NO_BORDER);
							report13Cell.setBorder(PdfPCell.BOTTOM | PdfPCell.TOP | PdfPCell.LEFT);
							report1.addCell(report13Cell);
						}
					}
					document.add(report1);
					document.setMargins(30f, 30f, 18f, 18f);
					document.newPage();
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
					Phrase recmd = new Phrase(new Chunk("RECOMMENDATION",
							FontFactory.getFont(FontFactory.HELVETICA, 10, Font.BOLD, BaseColor.BLACK)));
					Phrase INTRODUCTION = new Phrase(new Chunk("INTRODUCTION",
							FontFactory.getFont(FontFactory.HELVETICA, 10, Font.BOLD, BaseColor.BLACK)));
					document.setMargins(30f, 30f, 18f, 18f);
					document.newPage();
					String sus_sep_img = "C:/Genetics_IMAGES/v2.2/Suscentibility.jpg";
					Image sus_sep = Image.getInstance(sus_sep_img);
					sus_sep.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
					sus_sep.setAbsolutePosition(0, 0);
					document.add(sus_sep);
					document.newPage();
					PdfPTable Suseport = new PdfPTable(4);
					Suseport.setWidths(new float[] { 0.5f, 4.0f, 3.5f, 1.0f });
					Suseport.setWidthPercentage(100);
					Suseport.setHeaderRows(0);
					Suseport.setSkipFirstHeader(true);
					Suseport.setTotalWidth(100);
					Suseport.getDefaultCell().setBorderWidth(1f);
					Suseport.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
					for (GeneReportDataPojo patient : patientDatalist) {
						if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Covid")
								&& !(patient.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA")) && patient.getCATEGORIES()
										.equalsIgnoreCase("Susceptibility and Severity of COVID-19")) {

							Anchor destAnchor = new Anchor(patient.getPHENOTYPE().toUpperCase(), phe_font_BLACK);
							destAnchor.setName(patient.getPHENOTYPE());
							destAnchor.setReference("#" + patient.getPHENOTYPE() + "return");
							PdfPCell SusReportcell1 = new PdfPCell();
							Paragraph destPara = new Paragraph();
							destPara.add(destAnchor);
							destPara.setIndentationLeft(15f);
							SusReportcell1.setPaddingLeft(15f);
							SusReportcell1.addElement(destPara);
							SusReportcell1.setRotation(0);
							SusReportcell1.setBackgroundColor(new BaseColor(236, 154, 76));
							SusReportcell1.setFixedHeight(40);
							SusReportcell1.setBorder(PdfPCell.NO_BORDER);
							SusReportcell1.setColspan(2);
							SusReportcell1.setPaddingTop(5f);
							Suseport.addCell(SusReportcell1);
							PdfPCell SusReportcell = new PdfPCell();
							Paragraph ncatPara = new Paragraph();
							ncatPara.add(new Chunk((patient.getCATEGORIES().toUpperCase()), phe_font_WHITE));
							SusReportcell.addElement(ncatPara);
							ncatPara.setIndentationRight(15f);
							ncatPara.setAlignment(Element.ALIGN_RIGHT);
							SusReportcell.setFixedHeight(40);
							SusReportcell.setBackgroundColor(new BaseColor(236, 154, 76));
							SusReportcell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							SusReportcell.setBorder(PdfPCell.NO_BORDER);
							SusReportcell.setPaddingLeft(15f);
							SusReportcell.setPaddingRight(15f);
							SusReportcell.setPaddingTop(5f);
							SusReportcell.setColspan(2);
							Suseport.addCell(SusReportcell);
							PdfPCell SusReportcell7 = new PdfPCell();
							SusReportcell7 = new PdfPCell(new Phrase(INTRODUCTION));
							SusReportcell7.setRotation(90);
							SusReportcell7.setBackgroundColor(new BaseColor(239, 190, 143));
							SusReportcell7.setFixedHeight(270);
							SusReportcell7.setPaddingLeft(5);
							SusReportcell7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							SusReportcell7.setBorder(PdfPCell.NO_BORDER);
							SusReportcell7.setBorder(PdfPCell.BOTTOM);
							Suseport.addCell(SusReportcell7);
							Paragraph nutri_desc = new Paragraph(12);
							nutri_desc.add(new Chunk(patient.getDESCRIPTION(), calibriregulartableblack));
							nutri_desc.setAlignment(Element.ALIGN_JUSTIFIED);
							nutri_desc.setIndentationLeft(5f);
							nutri_desc.setIndentationRight(5f);
							PdfPCell SusReportcell8 = new PdfPCell();
							SusReportcell8.addElement(nutri_desc);
							SusReportcell8.setRotation(0);
							SusReportcell8.setColspan(3);
							SusReportcell8.setUseBorderPadding(true);
							SusReportcell8.setFixedHeight(270);
							SusReportcell8.setBorder(PdfPCell.NO_BORDER);
							SusReportcell8.setBorder(PdfPCell.BOTTOM);
							Suseport.addCell(SusReportcell8);
							PdfPCell SusReportcell2 = new PdfPCell();
							SusReportcell2 = new PdfPCell(new Phrase(YOUR_RESULT));
							SusReportcell2.setRotation(90);
							SusReportcell2.setBackgroundColor(new BaseColor(239, 190, 143));
							SusReportcell2.setFixedHeight(40);
							SusReportcell2.setPaddingLeft(6);
							SusReportcell2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							SusReportcell2.setBorder(PdfPCell.NO_BORDER);
							SusReportcell2.setBorder(PdfPCell.BOTTOM);
							Suseport.addCell(SusReportcell2);
							PdfPCell SusReportcell3 = new PdfPCell();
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
							Paragraph nutri_para_po = new Paragraph(12);
							nutri_para_po.add(new Chunk(patient.getPOSSIBLE_OUTCOME(), fontofsecondpageRed));
							SusReportcell3.addElement(nutri_para_po);
							SusReportcell3.setRotation(0);
							nutri_para_po.setIndentationLeft(5f);
							SusReportcell3.setPaddingLeft(5);
							SusReportcell3.setUseAscender(true);
							SusReportcell3.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							SusReportcell3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							SusReportcell3.setBorder(PdfPCell.NO_BORDER);
							SusReportcell3.setBorder(PdfPCell.BOTTOM);
							SusReportcell3.setFixedHeight(40);
							SusReportcell3.setColspan(2);
							Suseport.addCell(SusReportcell3);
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
							Suseport.addCell(nutriReportResultSymbol);
							PdfPCell SusReportcell4 = new PdfPCell();
							SusReportcell4 = new PdfPCell(new Phrase(MEAN));
							SusReportcell4.setRotation(90);
							SusReportcell4.setBackgroundColor(new BaseColor(239, 190, 143));
							SusReportcell4.setFixedHeight(70);
							SusReportcell4.setPaddingLeft(6);
							SusReportcell4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							SusReportcell4.setBorder(PdfPCell.NO_BORDER);
							SusReportcell4.setBorder(PdfPCell.BOTTOM);
							Suseport.addCell(SusReportcell4);
							Paragraph nutri_hi_recm = new Paragraph();
							nutri_hi_recm.add(new Chunk(patient.getMEANING_OF_HIGH(), calibriregulartableblack));
							nutri_hi_recm.setAlignment(Element.ALIGN_JUSTIFIED);
							nutri_hi_recm.setIndentationLeft(5f);
							nutri_hi_recm.setIndentationRight(5f);
							PdfPCell SusReportcell5 = new PdfPCell();
							SusReportcell5.addElement(nutri_hi_recm);
							SusReportcell5.setRotation(0);
							SusReportcell5.setUseBorderPadding(true);
							SusReportcell5.setFixedHeight(70);
							SusReportcell5.setColspan(3);
							SusReportcell5.setBorder(PdfPCell.NO_BORDER);
							SusReportcell5.setBorder(PdfPCell.BOTTOM);
							SusReportcell5.setUseAscender(true);
							SusReportcell5.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							SusReportcell5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							Suseport.addCell(SusReportcell5);
							PdfPCell SusReportcell9 = new PdfPCell();
							SusReportcell9 = new PdfPCell(new Phrase(recmd));
							SusReportcell9.setRotation(90);
							SusReportcell9.setBackgroundColor(new BaseColor(239, 190, 143));
							SusReportcell9.setPaddingLeft(5);
							SusReportcell9.setFixedHeight(290);
							SusReportcell9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							SusReportcell9.setBorder(PdfPCell.NO_BORDER);
							SusReportcell9.setBorder(PdfPCell.TOP);
							Suseport.addCell(SusReportcell9);
							Paragraph nutri_recmd_para = new Paragraph(12);
							nutri_recmd_para
									.add(new Chunk(patient.getRECOMMENDATION_HIGH_RISK(), calibriregulartableblack));
							nutri_recmd_para.setAlignment(Element.ALIGN_JUSTIFIED);
							nutri_recmd_para.setIndentationLeft(5f);
							nutri_recmd_para.setIndentationRight(5f);
							PdfPCell SusReportcell6 = new PdfPCell();
							SusReportcell6.addElement(nutri_recmd_para);
							SusReportcell6.setRotation(0);
							SusReportcell6.setColspan(3);
							SusReportcell6.setUseBorderPadding(true);
							SusReportcell6.setFixedHeight(290);
							SusReportcell6.setBorder(PdfPCell.NO_BORDER);
							Suseport.addCell(SusReportcell6);

						}
					}
					document.add(Suseport);
					document.setMargins(30f, 30f, 18f, 18f);
					document.newPage();
					String nuti_sep_img = "C:/Genetics_IMAGES/v2.2/Nutrition and covid.jpg";
					Image nutri_sep = Image.getInstance(nuti_sep_img);
					nutri_sep.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
					nutri_sep.setAbsolutePosition(0, 0);
					document.add(nutri_sep);
					document.newPage();
					PdfPTable NutriCovReport = new PdfPTable(4);
					NutriCovReport.setWidths(new float[] { 0.5f, 4.0f, 3.5f, 1.0f });
					NutriCovReport.setWidthPercentage(100);
					NutriCovReport.setHeaderRows(0);
					NutriCovReport.setSkipFirstHeader(true);
					NutriCovReport.setTotalWidth(100);
					NutriCovReport.getDefaultCell().setBorderWidth(1f);
					NutriCovReport.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
					for (GeneReportDataPojo patient : patientDatalist) {
						if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Covid")
								&& !(patient.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))
								&& patient.getCATEGORIES().equalsIgnoreCase("Nutrition and COVID-19")) {

							Anchor destAnchor = new Anchor(patient.getPHENOTYPE().toUpperCase(), phe_font_BLACK);
							destAnchor.setName(patient.getPHENOTYPE());
							destAnchor.setReference("#" + patient.getPHENOTYPE() + "return");
							PdfPCell NutriCovReportcell1 = new PdfPCell();
							Paragraph destPara = new Paragraph();
							destPara.add(destAnchor);
							destPara.setIndentationLeft(15f);
							NutriCovReportcell1.setPaddingLeft(15f);
							NutriCovReportcell1.addElement(destPara);
							NutriCovReportcell1.setRotation(0);
							NutriCovReportcell1.setBackgroundColor(new BaseColor(179, 163, 84));
							NutriCovReportcell1.setFixedHeight(40);
							NutriCovReportcell1.setBorder(PdfPCell.NO_BORDER);
							NutriCovReportcell1.setColspan(2);
							NutriCovReportcell1.setPaddingTop(5f);
							NutriCovReport.addCell(NutriCovReportcell1);
							PdfPCell NutriCovReportcell = new PdfPCell();
							Paragraph ncatPara = new Paragraph();
							ncatPara.add(new Chunk((patient.getCATEGORIES().toUpperCase()), phe_font_WHITE));
							NutriCovReportcell.addElement(ncatPara);
							ncatPara.setIndentationRight(15f);
							ncatPara.setAlignment(Element.ALIGN_RIGHT);
							NutriCovReportcell.setFixedHeight(40);
							NutriCovReportcell.setBackgroundColor(new BaseColor(179, 163, 84));
							NutriCovReportcell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							NutriCovReportcell.setBorder(PdfPCell.NO_BORDER);
							NutriCovReportcell.setPaddingLeft(15f);
							NutriCovReportcell.setPaddingRight(15f);
							NutriCovReportcell.setPaddingTop(5f);
							NutriCovReportcell.setColspan(2);
							NutriCovReport.addCell(NutriCovReportcell);
							PdfPCell NutriCovReportcell7 = new PdfPCell();
							NutriCovReportcell7 = new PdfPCell(new Phrase(INTRODUCTION));
							NutriCovReportcell7.setRotation(90);
							NutriCovReportcell7.setBackgroundColor(new BaseColor(197, 181, 128));
							NutriCovReportcell7.setFixedHeight(270);
							NutriCovReportcell7.setPaddingLeft(5);
							NutriCovReportcell7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							NutriCovReportcell7.setBorder(PdfPCell.NO_BORDER);
							NutriCovReportcell7.setBorder(PdfPCell.BOTTOM);
							NutriCovReport.addCell(NutriCovReportcell7);
							Paragraph nutri_desc = new Paragraph(12);
							nutri_desc.add(new Chunk(patient.getDESCRIPTION(), calibriregulartableblack));
							nutri_desc.setAlignment(Element.ALIGN_JUSTIFIED);
							nutri_desc.setIndentationLeft(5f);
							nutri_desc.setIndentationRight(5f);
							PdfPCell NutriCovReportcell8 = new PdfPCell();
							NutriCovReportcell8.addElement(nutri_desc);
							NutriCovReportcell8.setRotation(0);
							NutriCovReportcell8.setColspan(3);
							NutriCovReportcell8.setUseBorderPadding(true);
							NutriCovReportcell8.setFixedHeight(270);
							NutriCovReportcell8.setBorder(PdfPCell.NO_BORDER);
							NutriCovReportcell8.setBorder(PdfPCell.BOTTOM);
							NutriCovReport.addCell(NutriCovReportcell8);
							PdfPCell NutriCovReportcell2 = new PdfPCell();
							NutriCovReportcell2 = new PdfPCell(new Phrase(YOUR_RESULT));
							NutriCovReportcell2.setRotation(90);
							NutriCovReportcell2.setBackgroundColor(new BaseColor(197, 181, 128));
							NutriCovReportcell2.setFixedHeight(40);
							NutriCovReportcell2.setPaddingLeft(6);
							NutriCovReportcell2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							NutriCovReportcell2.setBorder(PdfPCell.NO_BORDER);
							NutriCovReportcell2.setBorder(PdfPCell.BOTTOM);
							NutriCovReport.addCell(NutriCovReportcell2);
							PdfPCell NutriCovReportcell3 = new PdfPCell();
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
							Paragraph nutri_para_po = new Paragraph(12);
							nutri_para_po.add(new Chunk(patient.getPOSSIBLE_OUTCOME(), fontofsecondpageRed));
							NutriCovReportcell3.addElement(nutri_para_po);
							NutriCovReportcell3.setRotation(0);
							nutri_para_po.setIndentationLeft(5f);
							NutriCovReportcell3.setPaddingLeft(5);
							NutriCovReportcell3.setUseAscender(true);
							NutriCovReportcell3.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							NutriCovReportcell3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							NutriCovReportcell3.setBorder(PdfPCell.NO_BORDER);
							NutriCovReportcell3.setBorder(PdfPCell.BOTTOM);
							NutriCovReportcell3.setFixedHeight(40);
							NutriCovReportcell3.setColspan(2);
							NutriCovReport.addCell(NutriCovReportcell3);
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
							NutriCovReport.addCell(nutriReportResultSymbol);
							PdfPCell NutriCovReportcell4 = new PdfPCell();
							NutriCovReportcell4 = new PdfPCell(new Phrase(MEAN));
							NutriCovReportcell4.setRotation(90);
							NutriCovReportcell4.setBackgroundColor(new BaseColor(197, 181, 128));
							NutriCovReportcell4.setFixedHeight(70);
							NutriCovReportcell4.setPaddingLeft(6);
							NutriCovReportcell4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							NutriCovReportcell4.setBorder(PdfPCell.NO_BORDER);
							NutriCovReportcell4.setBorder(PdfPCell.BOTTOM);
							NutriCovReport.addCell(NutriCovReportcell4);
							Paragraph nutri_hi_recm = new Paragraph();
							nutri_hi_recm.add(new Chunk(patient.getMEANING_OF_HIGH(), calibriregulartableblack));
							nutri_hi_recm.setAlignment(Element.ALIGN_JUSTIFIED);
							nutri_hi_recm.setIndentationLeft(5f);
							nutri_hi_recm.setIndentationRight(5f);
							PdfPCell NutriCovReportcell5 = new PdfPCell();
							NutriCovReportcell5.addElement(nutri_hi_recm);
							NutriCovReportcell5.setRotation(0);
							NutriCovReportcell5.setUseBorderPadding(true);
							NutriCovReportcell5.setFixedHeight(70);
							NutriCovReportcell5.setColspan(3);
							NutriCovReportcell5.setBorder(PdfPCell.NO_BORDER);
							NutriCovReportcell5.setBorder(PdfPCell.BOTTOM);
							NutriCovReportcell5.setUseAscender(true);
							NutriCovReportcell5.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							NutriCovReportcell5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							NutriCovReport.addCell(NutriCovReportcell5);
							PdfPCell NutriCovReportcell9 = new PdfPCell();
							NutriCovReportcell9 = new PdfPCell(new Phrase(recmd));
							NutriCovReportcell9.setRotation(90);
							NutriCovReportcell9.setBackgroundColor(new BaseColor(197, 181, 128));
							NutriCovReportcell9.setPaddingLeft(5);
							NutriCovReportcell9.setFixedHeight(290);
							NutriCovReportcell9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							NutriCovReportcell9.setBorder(PdfPCell.NO_BORDER);
							NutriCovReportcell9.setBorder(PdfPCell.TOP);
							NutriCovReport.addCell(NutriCovReportcell9);
							Paragraph nutri_recmd_para = new Paragraph(12);
							nutri_recmd_para
									.add(new Chunk(patient.getRECOMMENDATION_HIGH_RISK(), calibriregulartableblack));
							nutri_recmd_para.setAlignment(Element.ALIGN_JUSTIFIED);
							nutri_recmd_para.setIndentationLeft(5f);
							nutri_recmd_para.setIndentationRight(5f);
							PdfPCell NutriCovReportcell6 = new PdfPCell();
							NutriCovReportcell6.addElement(nutri_recmd_para);
							NutriCovReportcell6.setRotation(0);
							NutriCovReportcell6.setColspan(3);
							NutriCovReportcell6.setUseBorderPadding(true);
							NutriCovReportcell6.setFixedHeight(290);
							NutriCovReportcell6.setBorder(PdfPCell.NO_BORDER);
							NutriCovReport.addCell(NutriCovReportcell6);

						}
					}
					document.add(NutriCovReport);
					document.setMargins(30f, 30f, 18f, 18f);
					document.newPage();
					String coMorbi_sep_img = "C:/Genetics_IMAGES/v2.2/Co-Morbiditions.jpg";
					Image coMorbi_sep = Image.getInstance(coMorbi_sep_img);
					coMorbi_sep.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
					coMorbi_sep.setAbsolutePosition(0, 0);
					document.add(coMorbi_sep);
					document.newPage();
					PdfPTable CoMorbiReport = new PdfPTable(4);
					CoMorbiReport.setWidths(new float[] { 0.5f, 4.0f, 3.5f, 1.0f });
					CoMorbiReport.setWidthPercentage(100);
					CoMorbiReport.setHeaderRows(0);
					CoMorbiReport.setSkipFirstHeader(true);
					CoMorbiReport.setTotalWidth(100);
					CoMorbiReport.getDefaultCell().setBorderWidth(1f);
					CoMorbiReport.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
					for (GeneReportDataPojo patient : patientDatalist) {
						if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Covid")
								&& !(patient.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))
								&& patient.getCATEGORIES().equalsIgnoreCase("Co-Morbidities of COVID-19")) {

							Anchor destAnchorCoMorbi = new Anchor(patient.getPHENOTYPE().toUpperCase(), phe_font_BLACK);
							destAnchorCoMorbi.setName(patient.getPHENOTYPE());
							destAnchorCoMorbi.setReference("#" + patient.getPHENOTYPE() + "return");
							PdfPCell CoMorbiReportcell1 = new PdfPCell();
							Paragraph destPara = new Paragraph();
							destPara.add(destAnchorCoMorbi);
							destPara.setIndentationLeft(15f);
							CoMorbiReportcell1.setPaddingLeft(15f);
							CoMorbiReportcell1.addElement(destPara);
							CoMorbiReportcell1.setRotation(0);
							CoMorbiReportcell1.setBackgroundColor(new BaseColor(148, 171, 72));
							CoMorbiReportcell1.setFixedHeight(40);
							CoMorbiReportcell1.setBorder(PdfPCell.NO_BORDER);
							CoMorbiReportcell1.setColspan(2);
							CoMorbiReportcell1.setPaddingTop(5f);
							CoMorbiReport.addCell(CoMorbiReportcell1);
							PdfPCell CoMorbiReportcell = new PdfPCell();
							Paragraph ncatPara = new Paragraph();
							ncatPara.add(new Chunk((patient.getCATEGORIES().toUpperCase()), phe_font_WHITE));
							CoMorbiReportcell.addElement(ncatPara);
							ncatPara.setIndentationRight(15f);
							ncatPara.setAlignment(Element.ALIGN_RIGHT);
							CoMorbiReportcell.setFixedHeight(40);
							CoMorbiReportcell.setBackgroundColor(new BaseColor(148, 171, 72));
							CoMorbiReportcell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							CoMorbiReportcell.setBorder(PdfPCell.NO_BORDER);
							CoMorbiReportcell.setPaddingLeft(15f);
							CoMorbiReportcell.setPaddingRight(15f);
							CoMorbiReportcell.setPaddingTop(5f);
							CoMorbiReportcell.setColspan(2);
							CoMorbiReport.addCell(CoMorbiReportcell);
							PdfPCell CoMorbiReportcell7 = new PdfPCell();
							CoMorbiReportcell7 = new PdfPCell(new Phrase(INTRODUCTION));
							CoMorbiReportcell7.setRotation(90);
							CoMorbiReportcell7.setBackgroundColor(new BaseColor(167, 185, 100));
							CoMorbiReportcell7.setFixedHeight(270);
							CoMorbiReportcell7.setPaddingLeft(5);
							CoMorbiReportcell7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							CoMorbiReportcell7.setBorder(PdfPCell.NO_BORDER);
							CoMorbiReportcell7.setBorder(PdfPCell.BOTTOM);
							CoMorbiReport.addCell(CoMorbiReportcell7);
							Paragraph nutri_desc = new Paragraph(12);
							nutri_desc.add(new Chunk(patient.getDESCRIPTION(), calibriregulartableblack));
							nutri_desc.setAlignment(Element.ALIGN_JUSTIFIED);
							nutri_desc.setIndentationLeft(5f);
							nutri_desc.setIndentationRight(5f);
							PdfPCell CoMorbiReportcell8 = new PdfPCell();
							CoMorbiReportcell8.addElement(nutri_desc);
							CoMorbiReportcell8.setRotation(0);
							CoMorbiReportcell8.setColspan(3);
							CoMorbiReportcell8.setUseBorderPadding(true);
							CoMorbiReportcell8.setFixedHeight(270);
							CoMorbiReportcell8.setBorder(PdfPCell.NO_BORDER);
							CoMorbiReportcell8.setBorder(PdfPCell.BOTTOM);
							CoMorbiReport.addCell(CoMorbiReportcell8);
							PdfPCell CoMorbiReportcell2 = new PdfPCell();
							CoMorbiReportcell2 = new PdfPCell(new Phrase(YOUR_RESULT));
							CoMorbiReportcell2.setRotation(90);
							CoMorbiReportcell2.setBackgroundColor(new BaseColor(167, 185, 100));
							CoMorbiReportcell2.setFixedHeight(40);
							CoMorbiReportcell2.setPaddingLeft(6);
							CoMorbiReportcell2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							CoMorbiReportcell2.setBorder(PdfPCell.NO_BORDER);
							CoMorbiReportcell2.setBorder(PdfPCell.BOTTOM);
							CoMorbiReport.addCell(CoMorbiReportcell2);
							PdfPCell CoMorbiReportcell3 = new PdfPCell();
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
							Paragraph nutri_para_po = new Paragraph(12);
							nutri_para_po.add(new Chunk(patient.getPOSSIBLE_OUTCOME(), fontofsecondpageRed));
							CoMorbiReportcell3.addElement(nutri_para_po);
							CoMorbiReportcell3.setRotation(0);
							nutri_para_po.setIndentationLeft(5f);
							CoMorbiReportcell3.setPaddingLeft(5);
							CoMorbiReportcell3.setUseAscender(true);
							CoMorbiReportcell3.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							CoMorbiReportcell3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							CoMorbiReportcell3.setBorder(PdfPCell.NO_BORDER);
							CoMorbiReportcell3.setBorder(PdfPCell.BOTTOM);
							CoMorbiReportcell3.setFixedHeight(40);
							CoMorbiReportcell3.setColspan(2);
							CoMorbiReport.addCell(CoMorbiReportcell3);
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
							CoMorbiReport.addCell(nutriReportResultSymbol);
							PdfPCell CoMorbiReportcell4 = new PdfPCell();
							CoMorbiReportcell4 = new PdfPCell(new Phrase(MEAN));
							CoMorbiReportcell4.setRotation(90);
							CoMorbiReportcell4.setBackgroundColor(new BaseColor(167, 185, 100));
							CoMorbiReportcell4.setFixedHeight(70);
							CoMorbiReportcell4.setPaddingLeft(6);
							CoMorbiReportcell4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							CoMorbiReportcell4.setBorder(PdfPCell.NO_BORDER);
							CoMorbiReportcell4.setBorder(PdfPCell.BOTTOM);
							CoMorbiReport.addCell(CoMorbiReportcell4);
							Paragraph nutri_hi_recm = new Paragraph();
							nutri_hi_recm.add(new Chunk(patient.getMEANING_OF_HIGH(), calibriregulartableblack));
							nutri_hi_recm.setAlignment(Element.ALIGN_JUSTIFIED);
							nutri_hi_recm.setIndentationLeft(5f);
							nutri_hi_recm.setIndentationRight(5f);
							PdfPCell CoMorbiReportcell5 = new PdfPCell();
							CoMorbiReportcell5.addElement(nutri_hi_recm);
							CoMorbiReportcell5.setRotation(0);
							CoMorbiReportcell5.setUseBorderPadding(true);
							CoMorbiReportcell5.setFixedHeight(70);
							CoMorbiReportcell5.setColspan(3);
							CoMorbiReportcell5.setBorder(PdfPCell.NO_BORDER);
							CoMorbiReportcell5.setBorder(PdfPCell.BOTTOM);
							CoMorbiReportcell5.setUseAscender(true);
							CoMorbiReportcell5.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							CoMorbiReportcell5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							CoMorbiReport.addCell(CoMorbiReportcell5);
							PdfPCell CoMorbiReportcell9 = new PdfPCell();
							CoMorbiReportcell9 = new PdfPCell(new Phrase(recmd));
							CoMorbiReportcell9.setRotation(90);
							CoMorbiReportcell9.setBackgroundColor(new BaseColor(167, 185, 100));
							CoMorbiReportcell9.setPaddingLeft(5);
							CoMorbiReportcell9.setFixedHeight(290);
							CoMorbiReportcell9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							CoMorbiReportcell9.setBorder(PdfPCell.NO_BORDER);
							CoMorbiReportcell9.setBorder(PdfPCell.TOP);
							CoMorbiReport.addCell(CoMorbiReportcell9);
							Paragraph nutri_recmd_para = new Paragraph(12);
							nutri_recmd_para
									.add(new Chunk(patient.getRECOMMENDATION_HIGH_RISK(), calibriregulartableblack));
							nutri_recmd_para.setAlignment(Element.ALIGN_JUSTIFIED);
							nutri_recmd_para.setIndentationLeft(5f);
							nutri_recmd_para.setIndentationRight(5f);
							PdfPCell CoMorbiReportcell6 = new PdfPCell();
							CoMorbiReportcell6.addElement(nutri_recmd_para);
							CoMorbiReportcell6.setRotation(0);
							CoMorbiReportcell6.setColspan(3);
							CoMorbiReportcell6.setUseBorderPadding(true);
							CoMorbiReportcell6.setFixedHeight(290);
							CoMorbiReportcell6.setBorder(PdfPCell.NO_BORDER);
							CoMorbiReport.addCell(CoMorbiReportcell6);

						}
					}
					document.add(CoMorbiReport);
					document.newPage();
					String food_sep_img = "C:/Genetics_IMAGES/v2.2/Food.jpg";
					Image food_sep = Image.getInstance(food_sep_img);
					food_sep.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
					food_sep.setAbsolutePosition(0, 0);
					document.add(food_sep);
					int fdcount = 0;
					for (GeneReportDataPojo patient : FoodSources) {

						if (patient.getNAME() != null) {
							if (fdcount < 26) {
								GeneReportDataPojo fd40 = new GeneReportDataPojo();
								fd40.setCATEGORIES(patient.getCATEGORIES());
								fd40.setNAME(patient.getNAME());
								fd40.setSUMMARY(patient.getSUMMARY());
								fd40.setSUB_PRI(patient.getSUB_PRI());
								fd40.setREPORT_STATUS(patient.getREPORT_STATUS());
								Fd0.add(fd40);
								fdcount = fdcount + 1;
							} else {
								GeneReportDataPojo fd = new GeneReportDataPojo();
								fd.setCATEGORIES(patient.getCATEGORIES());
								fd.setNAME(patient.getNAME());
								fd.setSUMMARY(patient.getSUMMARY());
								fd.setSUB_PRI(patient.getSUB_PRI());
								fd.setREPORT_STATUS(patient.getREPORT_STATUS());
								Fd1.add(fd);
								fdcount = fdcount + 1;
							}
						}
					}
					List<GeneReportDataPojo> fdData = null;
					for (int i = 0; i < 2; i++) {
						if (i == 0) {
							fdData = Fd0;
						} else {
							fdData = Fd1;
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
								if ((foodobj.getNAME().equalsIgnoreCase("Cod liver oil (5 ml)"))
										&& (foodobj.getSUMMARY().contains("427 IU**"))) {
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
					document.setMargins(30f, 30f, 18f, 18f);
					document.newPage();
					String genearlrecmd = "C:/Genetics_IMAGES/v2.2/general_recmd.jpg";
					Image genearl = Image.getInstance(genearlrecmd);
					genearl.scaleToFit(
							document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), 90);
					document.add(genearl);
					document.add(new Paragraph("\n"));
					paragraph = new Paragraph("Protect yourself and others from COVID-19", fontofsecondpagebold);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);

					paragraph = new Paragraph(
							"- Maintain social distancing which means keeping at least a 1-metre distance between yourself and others to reduce your risk of infection. Maintain an even greater distance between yourself and others when indoors. The further away, the better.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph("- Adjust to the new normal of wearing a mask when around other people.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Clean/Sanitize your hands before you put your mask on, as well as before and after you take it off.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Use a mask with a good fit and of the correct size and make sure it covers your nose, mouth and chin.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- You may wear a fabric mask unless you’re in a particular risk group. Wear a medical/surgical mask if you are feeling any symptoms or if you have any associated co-morbidities. For health workers, medical masks are essential personal protective equipment.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- While visiting hospitals, extra precautions must be taken. You must wear N95 masks, face shield and gloves. Carry your own sanitizer and keep sanitizing your hands. Try to avoid touching any surface as much as possible.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					paragraph.setSpacingAfter(15);
					document.add(paragraph);

					paragraph = new Paragraph("Make your environment safer", fontofsecondpagebold);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Avoid the 3Cs: spaces that are Closed, Crowded or involve Close contact.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Outdoor gatherings are safer than indoor ones, particularly if indoor spaces are small and without outdoor air coming in. So, meet people outside.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Avoid crowded or indoor settings but if you can’t, then take precautions. Avoid crowded places like restaurants, markets, shopping malls, theatres etc. Visit public places only if essential.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph("- Avoid all non-essential and casual travel.", fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					paragraph.setSpacingAfter(15);
					document.add(paragraph);

					paragraph = new Paragraph("Follow the basics of good hygiene", fontofsecondpagebold);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Regularly and thoroughly clean your hands with an alcohol-based hand rub or wash them with soap and water. ",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Avoid touching your eyes, nose and mouth without sanitizing your hands.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Cover your mouth and nose with your bent elbow or tissue when you cough or sneeze. Then dispose of the used tissue immediately into a closed bin and wash your hands. By following good ‘respiratory hygiene’, you protect the people around you from viruses, which cause cold, flu and COVID-19.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Clean and disinfect surfaces frequently especially those which are regularly touched, such as door handles, faucets and phone screens.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					paragraph.setSpacingAfter(15);
					document.add(paragraph);

					paragraph = new Paragraph("Know this to manage COVID-19 effectively", fontofsecondpagebold);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph("- Know the full range of symptoms of COVID-19.", fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- If you are suffering from any co-morbidities of COVID-19, then be in touch with your healthcare provider for medicines and regular checkups.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Be informed about emergency services available nearby and keep emergency contact details ready.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Stay home and self-isolate even if you have minor symptoms until you recover.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- If you have a fever, cough and difficulty breathing, seek medical attention immediately. Call by telephone first, if you can and follow the directions of your local health authority.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Be updated about the latest information and guidelines about the condition and the safety measures from trusted sources, such as MOHFW, ICMR, WHO or your local and national health authorities.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph("- Refrain from self-medication and self-diagnosis ", fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Do not take vitamins and mineral supplements on your own without guidance of doctor as over-consumption of these may lead to unwanted side effects.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Over-consumption of natural remedies and self-made Ayurvedic preparation like home-made syrups (kadha), ginger extracts, taking hot water steam etc. can produce undesirable effects like gastrointestinal problems, acidity, abdominal discomfort etc.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);

					document.setMargins(30f, 30f, 18f, 18f);
					document.newPage();
					document.add(genearl);
					document.add(new Paragraph("\n"));
					paragraph = new Paragraph("Take care of your mental and physical health", fontofsecondpagebold);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph("- Be physically active. Exercise regularly but preferably at home.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph("- Eat a nutritious and well balanced diet.", fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Listen to advice and recommendations from trusted sources only like your national and local authorities.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Have a routine for your daily activities and try to keep up with it as far as possible. Make time for doing things you enjoy.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Social contact is important. If your movements are restricted, keep in regular contact with people close to you by telephone and online channels.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Limit the amount of alcohol you drink or don’t drink alcohol at all. Avoid using alcohol, tobacco and drugs as a way of dealing with fear, anxiety, boredom and social isolation.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Be aware of how much time you spend in front of a screen every day. Make sure that you take regular breaks from on-screen activities.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Avoid being affected by rumors and also spreading them and validate the information received on social media before believing it.",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					paragraph.setSpacingAfter(15);
					document.add(paragraph);

					paragraph = new Paragraph("Some Myth busters:", fontofsecondpagebold);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph("- Antibiotics CANNOT prevent or treat COVID-19", fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph("- People of all ages can be infected by the COVID-19 virus",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph("- Eating garlic does NOT prevent COVID-19", fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph("- Rinsing your nose with saline does NOT prevent COVID-19",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph("- Vaccines against pneumonia DO NOT protect against the COVID-19 virus",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Ultra-violet (UV) lamps should NOT be used to disinfect hands or other areas of your skin",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph("- Hand dryers are NOT effective in killing the COVID-19 virus",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph("- The COVID-19 virus CANNOT be spread through mosquito bites",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph("- Cold weather and snow CANNOT kill the COVID-19 virus",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph("- The COVID-19 virus can also spread in hot and humid climates",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Exposing yourself to sun or temperatures higher than 25°C DOES NOT protect you from COVID-19",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Being able to hold your breath for 10 seconds or more without coughing or feeling discomfort DOES NOT mean you are free from COVID-19",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Drinking methanol, ethanol or bleach DOES NOT prevent or cure COVID-19 and can be extremely dangerous",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Spraying and introducing bleach or another disinfectant into your body WILL NOT protect you against COVID-19 and can be dangerous",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph("- COVID-19 is NOT transmitted through houseflies", fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph("- Thermal scanners CANNOT detect COVID-19", fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- Drinking alcohol does not protect you against COVID-19 and can be dangerous",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"- The prolonged use of medical masks when properly worn, DOES NOT cause CO2 intoxication nor oxygen deficiency",
							fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph("- People should NOT wear masks while exercising", fontofsecondpage);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					document.newPage();
					String gls_img = "C:/Genetics_IMAGES/v2.2/Glossarypage.jpg";
					Image gls = Image.getInstance(gls_img);
					gls.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
					gls.setAbsolutePosition(0, 0);
					document.add(gls);
					int glocount = 0;
					for (GeneReportDataPojo patient : Glossary) {

						if (patient.getNAME() != null) {
							if (glocount < 20) {
								GeneReportDataPojo gloss1 = new GeneReportDataPojo();
								gloss1.setNAME(patient.getNAME());
								gloss1.setSUMMARY(patient.getSUMMARY());
								patienthealthDatalist14.add(gloss1);
								glocount = glocount + 1;
							}

						}
					}
					List<GeneReportDataPojo> glossaryGeneData = null;
					glossaryGeneData = patienthealthDatalist14;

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
						glossary_headerCell.setBackgroundColor(new BaseColor(212, 184, 156));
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
						glossary_gene_cell = new PdfPCell(new Phrase(gloobj.getNAME(), calibriregulartableoutcomebold));
						glossary_gene_cell.setPaddingLeft(5);
						glossary_gene_cell.setUseAscender(true);
						glossary_gene_cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						glossary_gene_cell.setBorder(PdfPCell.NO_BORDER);
						glossary_gene_cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM | PdfPCell.RIGHT);
						glossaryTable.addCell(glossary_gene_cell);
						PdfPCell glossary_gene_cell_desc = new PdfPCell();
						Paragraph glossary_gene_cell_desc_para = new Paragraph(12);
						glossary_gene_cell_desc_para.setAlignment(Element.ALIGN_JUSTIFIED);
						glossary_gene_cell_desc_para.add(new Chunk(gloobj.getSUMMARY(), calibriregulartableoutcome));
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

					List<GeneReportDataPojo> patientNutriGeneData = null;
					patientNutriGeneData = patienthealthDatalist11;

					document.setMargins(30f, 30f, 18f, 18f);
					document.newPage();
					PdfPTable nutri_gene_table = new PdfPTable(2);
					nutri_gene_table.setWidths(new float[] { 4.0f, 5.0f });
					nutri_gene_table.setHeaderRows(1);
					nutri_gene_table.setWidthPercentage(100);
					nutri_gene_table.getDefaultCell().setBorderWidth(1f);
					nutri_gene_table.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
					String[] nutri_gene_header = new String[] { "GENE LIST", "PARAMETER NAME",
							"GENES/ GENETIC LOCUS TESTED" };
					nutri_gene_table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
					nutri_gene_table.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
					nutri_gene_table.setSplitLate(false);
					for (String columnfitness_gene_header : nutri_gene_header) {
						PdfPCell nutri_gene_headerCell = new PdfPCell();
						if (columnfitness_gene_header.equalsIgnoreCase("GENE LIST")) {
							nutri_gene_headerCell = new PdfPCell(new Phrase("GENE LIST", Pageboldheader));
							nutri_gene_headerCell.setBackgroundColor(new BaseColor(254, 220, 115));
							nutri_gene_headerCell.setColspan(2);
							nutri_gene_headerCell.setFixedHeight(45);
							nutri_gene_headerCell.setUseAscender(true);
							nutri_gene_headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							nutri_gene_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							nutri_gene_headerCell.setBorder(PdfPCell.NO_BORDER);
							nutri_gene_headerCell.setBorder(PdfPCell.BOTTOM);
						} else {
							nutri_gene_headerCell = new PdfPCell(
									new Phrase(columnfitness_gene_header, fontoftableboldheader));
							nutri_gene_headerCell.setBackgroundColor(new BaseColor(252, 213, 180));
							nutri_gene_headerCell.setUseAscender(true);
							nutri_gene_headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							nutri_gene_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							nutri_gene_headerCell.setFixedHeight(45);
							if (columnfitness_gene_header.equalsIgnoreCase("PARAMETER NAME")) {
								nutri_gene_headerCell.setBorder(PdfPCell.BOTTOM | PdfPCell.RIGHT);
							} else {
								nutri_gene_headerCell.setBorder(PdfPCell.BOTTOM);
							}
						}
						nutri_gene_table.addCell(nutri_gene_headerCell);
					}
					for (GeneReportDataPojo patient : patientNutriGeneData) {
						PdfPCell nutri_gene_cell = new PdfPCell();
						if (!(patient.getCATEGORIES().equalsIgnoreCase("Co-Morbidities of COVID-19"))) {
							nutri_gene_cell = new PdfPCell(
									new Phrase(patient.getPHENOTYPE(), calibriregulartableoutcomebold));
							nutri_gene_cell.setUseAscender(true);
							nutri_gene_cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							nutri_gene_cell.setFixedHeight(45);
							nutri_gene_cell.setPaddingLeft(5);
							nutri_gene_cell.setBorder(PdfPCell.NO_BORDER);
							nutri_gene_cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM | PdfPCell.RIGHT);
							nutri_gene_table.addCell(nutri_gene_cell);
							nutri_gene_cell = new PdfPCell(
									new Phrase(patient.getGENE_TESTED(), calibriregulartableoutcome));
							nutri_gene_cell.setUseAscender(true);
							nutri_gene_cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							nutri_gene_cell.setPaddingLeft(5);
							nutri_gene_cell.setFixedHeight(45);
							nutri_gene_cell.setBorder(PdfPCell.NO_BORDER);
							nutri_gene_cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
							nutri_gene_table.addCell(nutri_gene_cell);
						}

					}
					document.add(nutri_gene_table);

					document.setMargins(30f, 30f, 18f, 18f);
					document.newPage();
					PdfPTable fitness_gene_table = new PdfPTable(2);
					fitness_gene_table.setWidths(new float[] { 4.0f, 5.0f });
					fitness_gene_table.setWidthPercentage(100);
					String[] fitness_gene_header = new String[] { "GENE LIST", "PARAMETER NAME",
							"GENES/ GENETIC LOCUS TESTED" };
					fitness_gene_table.setHeaderRows(2);
					fitness_gene_table.setTotalWidth(100);
					fitness_gene_table.getDefaultCell().setBorderWidth(1f);
					fitness_gene_table.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
					fitness_gene_table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
					fitness_gene_table.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
					for (String columnfitness_gene_header : fitness_gene_header) {
						PdfPCell fit_gene_headerCell = new PdfPCell();
						if (columnfitness_gene_header.equalsIgnoreCase("GENE LIST")) {
							fit_gene_headerCell = new PdfPCell(new Phrase("GENE LIST", Pageboldheader));
							fit_gene_headerCell.setBackgroundColor(new BaseColor(254, 220, 115));
							fit_gene_headerCell.setColspan(2);
							fit_gene_headerCell.setFixedHeight(45);
							fit_gene_headerCell.setUseAscender(true);
							fit_gene_headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							fit_gene_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							fit_gene_headerCell.setBorder(PdfPCell.NO_BORDER);
							fit_gene_headerCell.setBorder(PdfPCell.BOTTOM);
						} else {
							fit_gene_headerCell = new PdfPCell(
									new Phrase(columnfitness_gene_header, fontoftableboldheader));
							fit_gene_headerCell.setBackgroundColor(new BaseColor(252, 213, 180));
							fit_gene_headerCell.setUseAscender(true);
							fit_gene_headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							fit_gene_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							fit_gene_headerCell.setFixedHeight(45);
							if (columnfitness_gene_header.equalsIgnoreCase("PARAMETER NAME")) {
								fit_gene_headerCell.setBorder(PdfPCell.BOTTOM | PdfPCell.RIGHT);
							} else {
								fit_gene_headerCell.setBorder(PdfPCell.BOTTOM);
							}
						}
						fitness_gene_table.addCell(fit_gene_headerCell);
					}
					for (GeneReportDataPojo patientdata : patientDatalist) {
						PdfPCell fitness_gene_cell = new PdfPCell();
						if ((patientdata.getCATEGORIES().equalsIgnoreCase("Co-Morbidities of COVID-19"))) {
							fitness_gene_cell = new PdfPCell(
									new Phrase(patientdata.getPHENOTYPE(), calibriregulartableoutcomebold));
							fitness_gene_cell.setUseAscender(true);
							fitness_gene_cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							fitness_gene_cell.setFixedHeight(45);
							fitness_gene_cell.setPaddingLeft(5);
							fitness_gene_cell.setBorder(PdfPCell.NO_BORDER);
							fitness_gene_cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM | PdfPCell.RIGHT);
							fitness_gene_table.addCell(fitness_gene_cell);
							PdfPCell fitness_gene_cell_val = new PdfPCell(
									new Phrase(patientdata.getGENE_TESTED(), calibriregulartableoutcome));
							fitness_gene_cell_val.setUseAscender(true);
							fitness_gene_cell_val.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							fitness_gene_cell_val.setPaddingLeft(5);
							fitness_gene_cell_val.setFixedHeight(45);
							fitness_gene_cell_val.setBorder(PdfPCell.NO_BORDER);
							fitness_gene_cell_val.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
							fitness_gene_table.addCell(fitness_gene_cell_val);
						}
					}

					document.add(fitness_gene_table);
					document.setMargins(30f, 30f, 18f, 18f);
					document.newPage();
					String disclaim = "C:/Genetics_IMAGES/v2.2/disclaimer.jpg";
					Image disc = Image.getInstance(disclaim);
					disc.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(),
							90);
					document.add(disc);
					document.add(new Paragraph("\n"));
					Paragraph discliamerpara = null;
					discliamerpara = new Paragraph(
							"These Tests screen for select clinically relevant genetic variations in human genomic DNA to assess genetic risk or predisposition to various health conditions and/or traits. These Tests may require further confirmatory tests and advice of a qualified medical practitioner before any action is taken and Indus shall not be responsible for the same. Genetic risks are merely indicators of the genetic condition of the individual. If data indicates no substantial genetic risk for a particular health condition, it does not imply complete protection of that individual from that particular health condition. Similarly, if data indicates a substantial genetic risk for a particular health condition, it does not imply certainty to develop the health condition. The likelihood of an individual developing a particular health condition is substantially dependent on his/her lifestyle and other factors. Genetics is only part of the picture of any individual's state of being. Also, the understanding of genetic information is rapidly evolving and at any given time Indus can only comprehend part of the picture of the role of genetics, and only a trained physician or other health care provider can assess current state of health or health conditions, taking into account all the factors. Further, Indus’s services are largely dependent on the assistance provided by Indus’s partners depending upon their expertise in the relevant areas which shall cause certain variations in the Test results. Indus shall not be responsible for such variations or for the loss of your Samples or any information, due to malfunction or destruction of data servers or other catastrophic events beyond our control. The individual taking the test shall continue seeking any advice or treatment that he/she has been availing from any other qualified healthcare provider or qualified medical practitioner for any previously diagnosed ailments or health conditions. No part of Indus’s services including but not limited to the reports, instructions call, genetic counselling call are intended as a substitute for, nor does it replace, professional medical advice, diagnosis, or treatment. To the maximum extent permitted by applicable law, the services of Indus are provided without warranties of any kind, whether express or implied, including, but not limited to, implied warranties of merchantability, fitness for a purpose, or non-infringement.",
							calibrifonttablelight);

					discliamerpara.setSpacingAfter(10);
					discliamerpara.setAlignment(Element.ALIGN_JUSTIFIED);
					discliamerpara.setIndentationLeft(20f);
					discliamerpara.setIndentationRight(20f);
					document.add(discliamerpara);
					document.newPage();
					String lastimg = "C:/Genetics_IMAGES/v2.2/Last page.jpg";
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
				String SFTPWORKINGDIR = "/Genetic_SFTP/V2.2/ENGLISH/";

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

				if (result.equalsIgnoreCase("Sucess")) {
					SFTPWORKINGDIR = "//172.16.1.252" + SFTPWORKINGDIR + "/" + Barcode + "_" + Name + ".Pdf";
					if (geneticService.updatreportstatus(barcodeno, "Approvedbulk", "English",
							barcodelistobj.getREPORT_VERSION(), SFTPWORKINGDIR)) {
						if (geneticService.updatreportstatusfollowupmaster(barcodeno, "Approvedbulk", "Bulk Proceed",
								"English", barcodelistobj.getREPORT_VERSION())) {
							geneticService.UpdateFileSendStatus(barcodeno, "English",
									barcodelistobj.getREPORT_VERSION());
						}
					} else {
						logger.info("something wrong  status");
					}
				}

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
