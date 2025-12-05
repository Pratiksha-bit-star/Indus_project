package com.indus.source.export;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.text.WordUtils;

import jxl.common.Logger;

import com.indus.source.form.GeneReportDataPojo;
import com.indus.source.form.GeneReportDataPojoComparatoer;
import com.indus.source.form.GeneReportDataPojoComparatoerDisease;
import com.indus.source.form.HIMS_ALLHIR;
import com.itextpdf.awt.geom.Rectangle;
import com.itextpdf.text.Anchor;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chapter;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.Font;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.TabStop.Alignment;
import com.itextpdf.text.log.SysoCounter;
import com.itextpdf.text.pdf.Barcode128;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.CMYKColor;
import com.itextpdf.text.pdf.ColumnText;
import com.itextpdf.text.pdf.GrayColor;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfGState;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPCellEvent;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfTemplate;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.draw.LineSeparator;

public class GeneticsPdfReport extends AbstractITextPdfView implements PdfPCellEvent {

	public String Report_name = "C:\\Genetics.pdf";
	String healthpopulationimage = "C:/Genetics_IMAGES/greendoll.jpg";
	public static final Font FONT = new Font(FontFamily.HELVETICA, 18, Font.NORMAL, GrayColor.GRAYBLACK);
	Font calibrifonttablelight = FontFactory.getFont("C:/Windows/Fonts/Calibri Light.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 8);
	Font calibrifonttablelightsmall = FontFactory.getFont("C:/Windows/Fonts/Calibri Light.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 1);
	Font calibribolditalictititle = FontFactory.getFont("C:/Windows/Fonts/calibriz.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 15);
	Font calibribolditalic = FontFactory.getFont("C:/Windows/Fonts/calibriz.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 11);
	Font calibribolditalicsmall = FontFactory.getFont("C:/Windows/Fonts/calibriz.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 9);
	Font calibriregulartable = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 8);
	Font calibriregulartableoutcome = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 10);
	Font calibriregulartableoutcomeval = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 9);
	Font calibriregulartableSUM = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 9);
	Font calibriregulartablered = FontFactory.getFont("C:/Windows/Fonts/calibriz.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 10, 0, new BaseColor(209, 35, 42));
	Font calibriregulartablegreen = FontFactory.getFont("C:/Windows/Fonts/calibriz.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 10, 0, new BaseColor(152, 188, 60));
	Font calibriregulartableorange = FontFactory.getFont("C:/Windows/Fonts/calibriz.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 10, 0, new BaseColor(245, 131, 69));
	Font calibriregulartableblack = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 8, 0, BaseColor.BLACK);
	Font calibriregulartableblacksmall = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 9, 0, BaseColor.BLACK);
	Font calibriregulartableblackfordesc_disc = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 10, 0, BaseColor.BLACK);
	Font helvetica_conden = FontFactory.getFont("C:/Windows/Fonts/HelveticaNeueLTStd-BlkEx.otf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 25, 0, BaseColor.WHITE);
	Font calibrifontoftableboldheader = FontFactory.getFont("C:/Windows/Fonts/calibrib_0.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 15, 0, BaseColor.WHITE);

	@SuppressWarnings("unchecked")
	protected void buildPdfDocument(Map<String, Object> model, Document document, PdfWriter writer,
			HttpServletRequest req, HttpServletResponse response) throws Exception {
		Font fontoftablebolDVerysmall = new Font(FontFamily.HELVETICA, 7.0f, Font.BOLD, BaseColor.BLACK);
		Font fontoftableboldbig = new Font(FontFamily.HELVETICA, 12.0f, Font.BOLD, BaseColor.BLACK);
		Font fontoftableboldheader = new Font(FontFamily.HELVETICA, 11.0f, Font.BOLD, BaseColor.BLACK);
		Font fontoftable = new Font(FontFamily.HELVETICA, 9.0f, Font.NORMAL, BaseColor.BLACK);
		Font fontoftablesmall = new Font(FontFamily.HELVETICA, 7.0f, Font.NORMAL, BaseColor.BLACK);
		Font fontoftablecolredsmall = new Font(FontFamily.HELVETICA, 9.0f, Font.NORMAL, BaseColor.BLACK);
		Font phe_font = new Font(FontFamily.HELVETICA, 12, Font.BOLD, BaseColor.BLACK);
		@SuppressWarnings("unchecked")
		List<GeneReportDataPojo> patientDatalist = (List<GeneReportDataPojo>) model.get("GeneticspatientData");
		String PrintStatus="inactive";
		if(patientDatalist==null) {
			PrintStatus="active";
			patientDatalist = (List<GeneReportDataPojo>) model.get("GeneticspatientDataPrint");
		}
		List<GeneReportDataPojo> patienthealthDatalist2 = new ArrayList<GeneReportDataPojo>();
		List<GeneReportDataPojo> patienthealthDatalist1 = new ArrayList<GeneReportDataPojo>();
		List<GeneReportDataPojo> patienthealthDatalist3 = new ArrayList<GeneReportDataPojo>();
		List<GeneReportDataPojo> patienthealthDatalist4 = new ArrayList<GeneReportDataPojo>();
		List<GeneReportDataPojo> patienthealthDatalist5 = new ArrayList<GeneReportDataPojo>();
		List<GeneReportDataPojo> patienthealthDatalist6 = new ArrayList<GeneReportDataPojo>();
		List<GeneReportDataPojo> patienthealthDatalist7 = new ArrayList<GeneReportDataPojo>();
		List<GeneReportDataPojo> patienthealthDatalist8 = new ArrayList<GeneReportDataPojo>();
		List<GeneReportDataPojo> patienthealthDatalist9 = new ArrayList<GeneReportDataPojo>();
		List<GeneReportDataPojo> patienthealthDatalist10 = new ArrayList<GeneReportDataPojo>();
		List<GeneReportDataPojo> patienthealthDatalist11 = new ArrayList<GeneReportDataPojo>();
		List<GeneReportDataPojo> patienthealthDatalist12 = new ArrayList<GeneReportDataPojo>();
		List<GeneReportDataPojo> patienthealthDatalist13 = new ArrayList<GeneReportDataPojo>();
		
		Date date = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		document.open();
		String header_imgstring = "C:/Genetics_IMAGES/report Print/demo-img.jpg";
		Image header_img = Image.getInstance(header_imgstring);
		header_img.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), 5);
		header_img.scalePercent(10f);
		String greendoll = "C:/Genetics_IMAGES/greendoll.jpg";
		Image doll1 = Image.getInstance(greendoll);
		LineSeparator separator = new LineSeparator();
		separator.setPercentage(98);
		separator.setLineColor(BaseColor.LIGHT_GRAY);
		Chunk linebreak = new Chunk(separator);
		String IMG1 = "C:/Genetics_IMAGES/report Print/1st page.jpg";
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
		Paragraph nameval = new Paragraph(WordUtils.capitalizeFully(patientDatalist.get(0).getNAME().trim()),
				fontoftable);
		 //Paragraph nameval = new Paragraph("LastName FirstName",fontoftable);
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
			if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Disease")
					&& !(patient.getYOUR_RISK().equalsIgnoreCase("NA"))) {

				if (patient.getBENEFICARY_ID() != null && !patient.getBENEFICARY_ID().isEmpty()) {
					Beneficary_Id = patient.getBENEFICARY_ID().trim();
				} else {
					Beneficary_Id = "null";
				}
			}
		}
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
		Infotable.writeSelectedRows(0, 5, 0, -1, 300, 100, writer.getDirectContent());
		document.setMargins(45f,45f,18f,18f);
		document.newPage();
		document.add(header_img);
		  if(PrintStatus.equalsIgnoreCase("active"))
	        {
		     document.setMargins(45f,45f,20f,18f);
		       document.newPage();
	          }
		String IMG3 = "C:/Genetics_IMAGES/report Print/understanding-report.jpg";
		Image img3 = Image.getInstance(IMG3);
		img3.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), 150);
		document.add(img3);

		Font fontofsecondpage = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 11);

		Font fontofsecondpagebold = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 11);
		Paragraph paragraph = new Paragraph(
				"Your health is the product of your genetics and lifestyle. Genes tell you about your genetic risk/predisposition to certain diseases and traits and your lifestyle tells you whether you are increasing the physical manifestation of the genetic risk. In DNAwise, we have decoded your genetics to generate your personalized report on certain health, fitness and nutrition components. Following tips will help you understand your DNAwise genetic report:",
				fontofsecondpage);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setSpacingAfter(8);
		paragraph.setLeading(15);
		document.add(paragraph);
		paragraph = new Paragraph("How is the information in my DNA helping me understand my health?",
				fontofsecondpagebold);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setLeading(15);
		document.add(paragraph);
		paragraph = new Paragraph(
				" Your DNA is made up of four nucleotides Adenine (A), Thymine (T), Guanine (G), and Cytosine (C). These four nucleotides are the alphabet of our DNA. A combination of these letters form genes and a set of genes is called as a genotype. Small differences in your genotype make you unique. For example, compare the words CAT, RAT and BAT. Except for one letter, these words have identical letters but that one letter changes the meaning of the words. In DNAwise genetic testing, we identify such small differences that make you genetically unique. Such single letter/nucleotide differences in your genes are genetic markers called single nucleotide polymorphisms (SNPs). The technique of identifying such small differences or variant SNPs is called as genotyping. In this report, we have genotyped your DNA to identify SNPs, which influence your genetic predisposition/risk to various diseases and nutrition/fitness traits",
				fontofsecondpage);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setSpacingAfter(8);
		paragraph.setLeading(15);
		document.add(paragraph);
		paragraph = new Paragraph("How can I understand my health report?", fontofsecondpagebold);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setLeading(15);
		document.add(paragraph);
		paragraph = new Paragraph(
				"How can I understand my health report? In health report, we have analysed various SNPs to calculate your individual predisposition or genetic risk to various diseases. There are three components that we have reported:",
				fontofsecondpage);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setLeading(16);
		document.add(paragraph);
		paragraph = new Paragraph(
				"1.Individual risk (also called as polygenic risk score), is a summary statistic based on multiple genetic risk variants present in your DNA. Individual risk means that in a given population how many people who have genotype which is similar to yours will develop a particular condition or will have a likelihood of that trait. Individual risk specifically indicates your likelihood of developing a particular health condition based on the genotype. e.g. Individual risk of 30% for Type 2 Diabetes means that 30 out of 100 individuals with the same genotype like yours have developed Type 2 Diabetes. Therefore, since you also have the same genotype like theirs, you are at a risk for diabetes",
				fontofsecondpage);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setLeading(15);
		paragraph.setSpacingBefore(8);
		document.add(paragraph);
		paragraph = new Paragraph(
				"2.Population risk is a summary statistic describing proportion of individuals affected with disease/disorder in general population. Population risk is the percentage of disease affected individuals in a given population. e.g. if population risk for Type 2 diabetes is 27%, which means that 27 out of 100 people are likely to develop diabetes",
				fontofsecondpage);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setSpacingBefore(8);
		paragraph.setLeading(15);
		document.add(paragraph);
		paragraph = new Paragraph(
				"3.Gene x Environment is the interaction of your genetics and environmental factors in the occurrence of a particular disease. For example, for Type 2 Diabetes the genetics and environmental contribution is 26% and 74% respectively. This indicates for diseases like Type 2 Diabetes, with a high environmental contribution, it is possible to manage/prevent them by appropriate lifestyle modifications.",
				fontofsecondpage);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setLeading(15);
		paragraph.setSpacingBefore(8);
		document.add(paragraph);
		document.setMargins(45f,45f,18f,18f);
		document.newPage();
		document.add(img3);
		Paragraph paragraph1 = new Paragraph(
				"Based on individual and population risk, your risk can be categorized as low, medium, high or typical. A risk score is assigned which will indicate whether or not you have a likely predisposition to the condition. For example, for Type 2 Diabetes that has a population risk of 27%, if you are assessed with 54% individual risk then it implies ~2 fold increase in your risk as compared to the population. This indicates you have high genetic risk for Type 2 Diabetes. In such situation, you could be recommended to watch for symptoms like frequent urination, weight loss/gain, slow healing cuts/sores etc. Furthermore, you would be recommended to monitor Type 2 Diabetes by routine blood tests e.g. fasting blood and post-lunch blood sugar levels.",
				fontofsecondpage);
		paragraph1.setAlignment(Element.ALIGN_LEFT);
		paragraph1.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph1.setSpacingAfter(10);
		paragraph1.setSpacingBefore(10);
		paragraph.setLeading(15);
		document.add(paragraph1);
		paragraph1 = new Paragraph("How do I understand my nutrition and fitness report?", fontofsecondpagebold);
		paragraph1.setAlignment(Element.ALIGN_LEFT);
		paragraph1.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setLeading(15);
		document.add(paragraph1);
		paragraph1 = new Paragraph(
				"In nutrition and fitness section, we have identified your genotype that predisposes you to various traits. Based on the genotype, you may be assessed with low, medium, high or typical genetic outcomes. For instance, if your genotype suggests a low benefit on fibre intake and weight loss tendency, then it means you may not benefit from increasing fibre rich sources in your diet for achieving effective weight loss. In such situation, you would be recommended to maintain normal fibre intake in your weight loss program. Similarly for your fitness report, if your genotype suggests high aerobic capacity with increase in physical activity, then you may benefit by increasing aerobic workout modules.",
				fontofsecondpage);
		paragraph1.setAlignment(Element.ALIGN_LEFT);
		paragraph1.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph1.setSpacingAfter(10);
		paragraph.setLeading(15);
		document.add(paragraph1);
		paragraph1 = new Paragraph("Will there be someone to explain the results?", fontofsecondpagebold);
		paragraph1.setAlignment(Element.ALIGN_LEFT);
		paragraph1.setAlignment(Element.ALIGN_JUSTIFIED);
		document.add(paragraph1);
		paragraph1 = new Paragraph(
				"Yes. We have expert genetic counsellors who will schedule a post-test counselling appointment wherein you will be explained in detailed about your results. Here the genetic counsellor may re-assign your risk based on a thorough assessment of your age, health, family medical history and lifestyle and give recommendations accordingly. For Type 2 Diabetes example above, if you are assigned a high genetic risk then the genetic counsellor could reassign the risk to moderate or low if you have a healthy lifestyle and/or have no family history for the disease.",
				fontofsecondpage);
		paragraph1.setAlignment(Element.ALIGN_LEFT);
		paragraph1.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setLeading(15);
		document.add(paragraph1);
		document.setMargins(45f,45f,18f,18f);
		document.newPage();
		int count=0;
		for (GeneReportDataPojo patient : patientDatalist) {
			
			if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Disease")
					&& !(patient.getYOUR_RISK().equalsIgnoreCase("NA"))) {
				if(count<9) {
				GeneReportDataPojo health10 = new GeneReportDataPojo();
				health10.setTYPE(patient.getTYPE());
				health10.setPHENOTYPE(patient.getPHENOTYPE());
				health10.setSUMMARY(patient.getSUMMARY());
				health10.setAVG_POPULATION_RISK(patient.getAVG_POPULATION_RISK());
				health10.setYOUR_RISK(patient.getYOUR_RISK());
				health10.setRISK_CATEGORY(patient.getRISK_CATEGORY());
				
				patienthealthDatalist1.add(health10);
				count=count+1;
			}
			else {
				if(count<20) {
					GeneReportDataPojo health19 = new GeneReportDataPojo();
					health19.setDISEASE_M(patient.getDISEASE_M());
					health19.setTYPE(patient.getTYPE());
					health19.setPHENOTYPE(patient.getPHENOTYPE());
					health19.setSUMMARY(patient.getSUMMARY());
					health19.setAVG_POPULATION_RISK(patient.getAVG_POPULATION_RISK());
					health19.setYOUR_RISK(patient.getYOUR_RISK());
					health19.setRISK_CATEGORY(patient.getRISK_CATEGORY());
					
					patienthealthDatalist2.add(health19);
					count=count+1;
				}else {
					GeneReportDataPojo health23 = new GeneReportDataPojo();
					health23.setDISEASE_M(patient.getDISEASE_M());
					health23.setTYPE(patient.getTYPE());
					health23.setPHENOTYPE(patient.getPHENOTYPE());
					health23.setSUMMARY(patient.getSUMMARY());
					health23.setAVG_POPULATION_RISK(patient.getAVG_POPULATION_RISK());
					health23.setYOUR_RISK(patient.getYOUR_RISK());
					health23.setRISK_CATEGORY(patient.getRISK_CATEGORY());
					
					patienthealthDatalist13.add(health23);
					
				}
			}
			}
		}

		
		String repor1img = "C:/Genetics_IMAGES/report Print/health_summary.jpg";
		Image repor1imgs = Image.getInstance(repor1img);
		repor1imgs.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), 150);
		document.add(repor1imgs);
		document.add(new Paragraph("\n"));
		PdfPTable report1 = new PdfPTable(6);
		report1.setWidths(new float[] { 4.3f, 1.0f, 1.0f, 0.8f, 1.1f, 1.5f });
		report1.setWidthPercentage(100);
		String[] report1header = new String[] { "DISEASE", "YOUR RESULT", "POSSIBLE OUTCOMES" };
		report1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		report1.getDefaultCell().setBorderColor(BaseColor.BLACK);
		report1.setHeaderRows(1);
		report1.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		report1.getDefaultCell().setBorderWidth(0f);
		//report1.getDefaultCell().setFixedHeight(50);
		report1.setTotalWidth(100);
		for (String columnreport1Header : report1header) {
			PdfPCell Report1headerCell = new PdfPCell();
			Report1headerCell = new PdfPCell(new Phrase(columnreport1Header, fontoftableboldheader));
			Report1headerCell.setBackgroundColor(new BaseColor(252, 223, 148));
			Report1headerCell.setBorderColorBottom(new BaseColor(255, 252, 243));
			Report1headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
			Report1headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			Report1headerCell.setUseBorderPadding(true);
			Report1headerCell.setBorderWidth(1f);
			Report1headerCell.setFixedHeight(55);
			if (columnreport1Header.equalsIgnoreCase("YOUR RESULT")) {
				Report1headerCell.setColspan(4);
			}
			report1.addCell(Report1headerCell);
		}
		String healthdoll = "";
		for (GeneReportDataPojo health1 : patienthealthDatalist1) {
			PdfPCell Report11Cell = new PdfPCell();
			if (health1.getTYPE() != null && health1.getTYPE().equalsIgnoreCase("Disease")
					&& !(health1.getYOUR_RISK().equalsIgnoreCase("NA"))) {
				Paragraph phe_dis = new Paragraph(10);
				phe_dis.add(new Chunk(health1.getPHENOTYPE() + "\n\n", calibribolditalic));
				phe_dis.add(new Chunk(health1.getSUMMARY(), calibriregulartableSUM));
				Report11Cell.addElement(phe_dis);
				Report11Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report11Cell.setFixedHeight(55);
				Report11Cell.setBorderWidth(1f);
				//Report11Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				//Report11Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				report1.addCell(Report11Cell);
				String population_risk = "Population" + "\n" + "Risk";
				Report11Cell = new PdfPCell(new Phrase(population_risk, calibribolditalicsmall));
				Report11Cell.setVerticalAlignment(Element.ALIGN_TOP);
				Report11Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report11Cell.setFixedHeight(55);
				Report11Cell.setBorder(PdfPCell.NO_BORDER);
				Report11Cell.setBorderWidth(1f);
				Report11Cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				Report11Cell.setPaddingTop(16);
				report1.addCell(Report11Cell);
				String healthCommondoll = "C:/Genetics_IMAGES/genetics/grey-mank.png";
				Image healthCommondolls = Image.getInstance(healthCommondoll);
				healthCommondolls.scaleToFit(40, 40);
				Report11Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				//Report11Cell.setFixedHeight(50);
				Report11Cell.setBorder(PdfPCell.NO_BORDER);
				Report11Cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				Report11Cell.setBorderWidth(1f);
				Paragraph avg_rsk_para = new Paragraph();
				healthCommondolls.scalePercent(40);
				avg_rsk_para.add(new Chunk(healthCommondolls, 0, 0, true));
				avg_rsk_para.add(new Chunk(health1.getAVG_POPULATION_RISK() + "%", fontoftablesmall));
				Report11Cell.addElement(avg_rsk_para);
				Report11Cell.setPaddingTop(5);
				report1.addCell(Report11Cell);
				String your_risk = "Your Risk";
				Report11Cell = new PdfPCell(new Phrase(your_risk, calibribolditalicsmall));
				Report11Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report11Cell.setFixedHeight(55);
				Report11Cell.setBorder(PdfPCell.NO_BORDER);
				Report11Cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				Report11Cell.setBorderWidth(1f);
				Report11Cell.setPaddingTop(16);
				report1.addCell(Report11Cell);

				if (health1.getRISK_CATEGORY().equalsIgnoreCase("High Risk")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/red-mank.png";
				} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Medium Risk")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/orange-mank.png";
				} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Low Risk")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/green-mank.png";
				} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Typical Risk")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/grey-mank.png";

				} else {
					// Logger.info("fault in data");
				}
				Image healthdolls = Image.getInstance(healthdoll);
				healthdolls.scaleToFit(40, 40);
				Report11Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report11Cell.setFixedHeight(55);
				Report11Cell.setBorder(PdfPCell.NO_BORDER);
				Report11Cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				Report11Cell.setBorderWidth(1f);
				Paragraph your_rsk_para = new Paragraph();
				healthdolls.scalePercent(40);
				your_rsk_para.add(new Chunk(healthdolls, 0, 0, true));
				your_rsk_para.add(new Chunk(health1.getYOUR_RISK() + "%", fontoftablesmall));
				Report11Cell.addElement(your_rsk_para);
				Report11Cell.setPaddingTop(5);
				Report11Cell.setBorderWidth(1f);
				report1.addCell(Report11Cell);

				if (health1.getRISK_CATEGORY().equalsIgnoreCase("High Risk")) {
					fontoftablecolredsmall = calibriregulartablered;
				} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Medium Risk")) {
					fontoftablecolredsmall = calibriregulartableorange;
				} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Low Risk")) {
					fontoftablecolredsmall = calibriregulartablegreen;
				} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Typical Risk")) {
					fontoftablecolredsmall = calibriregulartablegreen;
				} else {
					fontoftablecolredsmall = calibriregulartableblack;
				}
				Report11Cell = new PdfPCell(new Phrase(health1.getRISK_CATEGORY(), fontoftablecolredsmall));
				Report11Cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
				Report11Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report11Cell.setUseBorderPadding(true);
				Report11Cell.setFixedHeight(55);
				Report11Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				Report11Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				Report11Cell.setBorderWidth(1f);
				report1.addCell(Report11Cell);
			}
		}
		document.add(report1);
		document.setMargins(45f,45f,18f,18f);
		document.newPage();
		document.add(header_img);
		//document.add(new Paragraph("\n"));
		PdfPTable reportsub1 = new PdfPTable(6);
		reportsub1.setWidths(new float[] { 4.3f, 1.0f, 1.0f, 0.8f, 1.1f, 1.5f });
		reportsub1.setWidthPercentage(100);
		String[] report1subheader = new String[] { "DISEASE", "YOUR RESULT", "POSSIBLE OUTCOMES" };
		reportsub1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		reportsub1.getDefaultCell().setBorderColor(BaseColor.BLACK);
		reportsub1.setHeaderRows(1);
		reportsub1.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		reportsub1.getDefaultCell().setBorderWidth(0f);
		reportsub1.getDefaultCell().setFixedHeight(55);
		reportsub1.setTotalWidth(100);
		for (String columnreportsub1Header : report1subheader) {
			PdfPCell Report1subheaderCell = new PdfPCell();
			Report1subheaderCell = new PdfPCell(new Phrase(columnreportsub1Header, fontoftableboldheader));
			Report1subheaderCell.setBackgroundColor(new BaseColor(252, 223, 148));
			Report1subheaderCell.setBorderColorBottom(new BaseColor(255, 252, 243));
			Report1subheaderCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
			Report1subheaderCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			Report1subheaderCell.setUseBorderPadding(true);
			Report1subheaderCell.setBorderWidth(1f);
			Report1subheaderCell.setFixedHeight(55);
			if (columnreportsub1Header.equalsIgnoreCase("YOUR RESULT")) {
				Report1subheaderCell.setColspan(4);
			}
			reportsub1.addCell(Report1subheaderCell);
		}
		
		for (GeneReportDataPojo health1 : patienthealthDatalist2) {
			PdfPCell Report11Cell = new PdfPCell();
			if (health1.getTYPE() != null && health1.getTYPE().equalsIgnoreCase("Disease")
					&& !(health1.getYOUR_RISK().equalsIgnoreCase("NA"))) {
				Paragraph phe_dis = new Paragraph(10);
				phe_dis.add(new Chunk(health1.getPHENOTYPE() + "\n\n", calibribolditalic));
				phe_dis.add(new Chunk(health1.getSUMMARY(), calibriregulartableSUM));
				Report11Cell.addElement(phe_dis);
				Report11Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				//Report11Celht(50);
				Report11Cell.setBorderWidth(1f);
				//Report11Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				//Report11Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				Report11Cell.setFixedHeight(55);
				reportsub1.addCell(Report11Cell);
				String population_risk = "Population" + "\n" + "Risk";
				Report11Cell = new PdfPCell(new Phrase(population_risk, calibribolditalicsmall));
				Report11Cell.setVerticalAlignment(Element.ALIGN_TOP);
				Report11Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report11Cell.setFixedHeight(55);
				Report11Cell.setBorder(PdfPCell.NO_BORDER);
				Report11Cell.setBorderWidth(1f);
				Report11Cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				Report11Cell.setPaddingTop(16);
				reportsub1.addCell(Report11Cell);
				String healthCommondoll = "C:/Genetics_IMAGES/genetics/grey-mank.png";
				Image healthCommondolls = Image.getInstance(healthCommondoll);
				healthCommondolls.scaleToFit(40, 40);
				Report11Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report11Cell.setFixedHeight(55);
				Report11Cell.setBorder(PdfPCell.NO_BORDER);
				Report11Cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				Report11Cell.setBorderWidth(1f);
				Paragraph avg_rsk_para = new Paragraph();
				healthCommondolls.scalePercent(40);
				avg_rsk_para.add(new Chunk(healthCommondolls, 0, 0, true));
				avg_rsk_para.add(new Chunk(health1.getAVG_POPULATION_RISK() + "%", fontoftablesmall));
				Report11Cell.addElement(avg_rsk_para);
				Report11Cell.setPaddingTop(5);
				Report11Cell.setFixedHeight(55);
				reportsub1.addCell(Report11Cell);
				String your_risk = "Your Risk";
				Report11Cell = new PdfPCell(new Phrase(your_risk, calibribolditalicsmall));
				Report11Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report11Cell.setFixedHeight(55);
				Report11Cell.setBorder(PdfPCell.NO_BORDER);
				Report11Cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				Report11Cell.setBorderWidth(1f);
				Report11Cell.setPaddingTop(16);
				reportsub1.addCell(Report11Cell);

				if (health1.getRISK_CATEGORY().equalsIgnoreCase("High Risk")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/red-mank.png";
				} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Medium Risk")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/orange-mank.png";
				} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Low Risk")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/green-mank.png";
				} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Typical Risk")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/grey-mank.png";

				} else {
					// Logger.info("fault in data");
				}
				Image healthdolls = Image.getInstance(healthdoll);
				healthdolls.scaleToFit(40, 40);
				Report11Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report11Cell.setFixedHeight(55);
				Report11Cell.setBorder(PdfPCell.NO_BORDER);
				Report11Cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				Report11Cell.setBorderWidth(1f);
				Paragraph your_rsk_para = new Paragraph();
				healthdolls.scalePercent(40);
				your_rsk_para.add(new Chunk(healthdolls, 0, 0, true));
				your_rsk_para.add(new Chunk(health1.getYOUR_RISK() + "%", fontoftablesmall));
				Report11Cell.addElement(your_rsk_para);
				Report11Cell.setPaddingTop(5);
				Report11Cell.setBorderWidth(1f);
				Report11Cell.setFixedHeight(55);
				reportsub1.addCell(Report11Cell);

				if (health1.getRISK_CATEGORY().equalsIgnoreCase("High Risk")) {
					fontoftablecolredsmall = calibriregulartablered;
				} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Medium Risk")) {
					fontoftablecolredsmall = calibriregulartableorange;
				} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Low Risk")) {
					fontoftablecolredsmall = calibriregulartablegreen;
				} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Typical Risk")) {
					fontoftablecolredsmall = calibriregulartablegreen;
				} else {
					fontoftablecolredsmall = calibriregulartableblack;
				}
				Report11Cell = new PdfPCell(new Phrase(health1.getRISK_CATEGORY(), fontoftablecolredsmall));
				Report11Cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
				Report11Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report11Cell.setUseBorderPadding(true);
				Report11Cell.setFixedHeight(55);
				Report11Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				Report11Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				Report11Cell.setBorderWidth(1f);
				reportsub1.addCell(Report11Cell);
			}
		}
		document.add(reportsub1);
		if(patientDatalist.get(0).getGENDER().equalsIgnoreCase("Female")){
		document.setMargins(45f,45f,18f,18f);
		document.newPage();
		document.add(header_img);
		//document.add(new Paragraph("\n"));
		PdfPTable reportsub11 = new PdfPTable(6);
		reportsub11.setWidths(new float[] { 4.3f, 1.0f, 1.0f, 0.8f, 1.1f, 1.5f });
		reportsub11.setWidthPercentage(100);
		String[] report11subheader = new String[] { "DISEASE", "YOUR RESULT", "POSSIBLE OUTCOMES" };
		reportsub11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		reportsub11.getDefaultCell().setBorderColor(BaseColor.BLACK);
		reportsub11.setHeaderRows(1);
		reportsub11.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		reportsub11.getDefaultCell().setBorderWidth(0f);
		reportsub11.getDefaultCell().setFixedHeight(55);
		reportsub11.setTotalWidth(100);
		for (String columnreportsub1Header : report11subheader) {
			PdfPCell Report1subheaderCell = new PdfPCell();
			Report1subheaderCell = new PdfPCell(new Phrase(columnreportsub1Header, fontoftableboldheader));
			Report1subheaderCell.setBackgroundColor(new BaseColor(252, 223, 148));
			Report1subheaderCell.setBorderColorBottom(new BaseColor(255, 252, 243));
			Report1subheaderCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
			Report1subheaderCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			Report1subheaderCell.setUseBorderPadding(true);
			Report1subheaderCell.setBorderWidth(1f);
			Report1subheaderCell.setFixedHeight(55);
			if (columnreportsub1Header.equalsIgnoreCase("YOUR RESULT")) {
				Report1subheaderCell.setColspan(4);
			}
			reportsub11.addCell(Report1subheaderCell);
		}
		
		for (GeneReportDataPojo health1 : patienthealthDatalist13) {
			PdfPCell Report11Cell = new PdfPCell();
			if (health1.getTYPE() != null && health1.getTYPE().equalsIgnoreCase("Disease")
					&& !(health1.getYOUR_RISK().equalsIgnoreCase("NA"))) {
				Paragraph phe_dis = new Paragraph(10);
				phe_dis.add(new Chunk(health1.getPHENOTYPE() + "\n\n", calibribolditalic));
				phe_dis.add(new Chunk(health1.getSUMMARY(), calibriregulartableSUM));
				Report11Cell.addElement(phe_dis);
				Report11Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				//Report11Celht(50);
				Report11Cell.setBorderWidth(1f);
				//Report11Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				//Report11Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				Report11Cell.setFixedHeight(55);
				reportsub11.addCell(Report11Cell);
				String population_risk = "Population" + "\n" + "Risk";
				Report11Cell = new PdfPCell(new Phrase(population_risk, calibribolditalicsmall));
				Report11Cell.setVerticalAlignment(Element.ALIGN_TOP);
				Report11Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report11Cell.setFixedHeight(55);
				Report11Cell.setBorder(PdfPCell.NO_BORDER);
				Report11Cell.setBorderWidth(1f);
				Report11Cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				Report11Cell.setPaddingTop(16);
				reportsub11.addCell(Report11Cell);
				String healthCommondoll = "C:/Genetics_IMAGES/genetics/grey-mank.png";
				Image healthCommondolls = Image.getInstance(healthCommondoll);
				healthCommondolls.scaleToFit(40, 40);
				Report11Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report11Cell.setFixedHeight(55);
				Report11Cell.setBorder(PdfPCell.NO_BORDER);
				Report11Cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				Report11Cell.setBorderWidth(1f);
				Paragraph avg_rsk_para = new Paragraph();
				healthCommondolls.scalePercent(40);
				avg_rsk_para.add(new Chunk(healthCommondolls, 0, 0, true));
				avg_rsk_para.add(new Chunk(health1.getAVG_POPULATION_RISK() + "%", fontoftablesmall));
				Report11Cell.addElement(avg_rsk_para);
				Report11Cell.setPaddingTop(5);
				Report11Cell.setFixedHeight(55);
				reportsub11.addCell(Report11Cell);
				String your_risk = "Your Risk";
				Report11Cell = new PdfPCell(new Phrase(your_risk, calibribolditalicsmall));
				Report11Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report11Cell.setFixedHeight(55);
				Report11Cell.setBorder(PdfPCell.NO_BORDER);
				Report11Cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				Report11Cell.setBorderWidth(1f);
				Report11Cell.setPaddingTop(16);
				reportsub11.addCell(Report11Cell);

				if (health1.getRISK_CATEGORY().equalsIgnoreCase("High Risk")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/red-mank.png";
				} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Medium Risk")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/orange-mank.png";
				} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Low Risk")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/green-mank.png";
				} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Typical Risk")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/grey-mank.png";

				} else {
					// Logger.info("fault in data");
				}
				Image healthdolls = Image.getInstance(healthdoll);
				healthdolls.scaleToFit(40, 40);
				Report11Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report11Cell.setFixedHeight(55);
				Report11Cell.setBorder(PdfPCell.NO_BORDER);
				Report11Cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				Report11Cell.setBorderWidth(1f);
				Paragraph your_rsk_para = new Paragraph();
				healthdolls.scalePercent(40);
				your_rsk_para.add(new Chunk(healthdolls, 0, 0, true));
				your_rsk_para.add(new Chunk(health1.getYOUR_RISK() + "%", fontoftablesmall));
				Report11Cell.addElement(your_rsk_para);
				Report11Cell.setPaddingTop(5);
				Report11Cell.setBorderWidth(1f);
				Report11Cell.setFixedHeight(55);
				reportsub11.addCell(Report11Cell);

				if (health1.getRISK_CATEGORY().equalsIgnoreCase("High Risk")) {
					fontoftablecolredsmall = calibriregulartablered;
				} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Medium Risk")) {
					fontoftablecolredsmall = calibriregulartableorange;
				} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Low Risk")) {
					fontoftablecolredsmall = calibriregulartablegreen;
				} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Typical Risk")) {
					fontoftablecolredsmall = calibriregulartablegreen;
				} else {
					fontoftablecolredsmall = calibriregulartableblack;
				}
				Report11Cell = new PdfPCell(new Phrase(health1.getRISK_CATEGORY(), fontoftablecolredsmall));
				Report11Cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
				Report11Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report11Cell.setUseBorderPadding(true);
				Report11Cell.setFixedHeight(55);
				Report11Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				Report11Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				Report11Cell.setBorderWidth(1f);
				reportsub11.addCell(Report11Cell);
			}
		}
		document.add(reportsub11);
		}
	    document.setMargins(45f,45f,18f,18f);
		document.newPage();
		int ncount=0;
		for (GeneReportDataPojo patient : patientDatalist) {

			if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Nutrition")
					&& !(patient.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))) {
				if(ncount<9) {
					GeneReportDataPojo nutri10 = new GeneReportDataPojo();
					nutri10.setDISEASE_M(patient.getDISEASE_M());
					nutri10.setTYPE(patient.getTYPE());
					nutri10.setPHENOTYPE(patient.getPHENOTYPE());
					nutri10.setSUMMARY(patient.getSUMMARY());
					nutri10.setRISK_CATEGORY(patient.getRISK_CATEGORY());
					nutri10.setPOSSIBLE_OUTCOME(patient.getPOSSIBLE_OUTCOME());
			
					
					patienthealthDatalist3.add(nutri10);
					ncount=ncount+1;
				}else {
					if(ncount<19) {
						GeneReportDataPojo nutri11 = new GeneReportDataPojo();
						nutri11.setDISEASE_M(patient.getDISEASE_M());
						nutri11.setTYPE(patient.getTYPE());
						nutri11.setPHENOTYPE(patient.getPHENOTYPE());
						nutri11.setSUMMARY(patient.getSUMMARY());
						nutri11.setRISK_CATEGORY(patient.getRISK_CATEGORY());
						nutri11.setPOSSIBLE_OUTCOME(patient.getPOSSIBLE_OUTCOME());
				
						
						patienthealthDatalist4.add(nutri11);
						ncount=ncount+1;
					}else {
					GeneReportDataPojo nutri14 = new GeneReportDataPojo();
					nutri14.setDISEASE_M(patient.getDISEASE_M());
					nutri14.setTYPE(patient.getTYPE());
					nutri14.setPHENOTYPE(patient.getPHENOTYPE());
					nutri14.setSUMMARY(patient.getSUMMARY());
					nutri14.setRISK_CATEGORY(patient.getRISK_CATEGORY());
					nutri14.setPOSSIBLE_OUTCOME(patient.getPOSSIBLE_OUTCOME());
					
					patienthealthDatalist5.add(nutri14);
					}
				}
			}
			}
		String report2img = "C:/Genetics_IMAGES/report Print/nutrition_summary.jpg";
		Image report2imgs = Image.getInstance(report2img);
		report2imgs.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), 150);
		document.add(report2imgs);
		document.add(new Paragraph("\n"));
		PdfPTable report2 = new PdfPTable(3);
		report2.setWidths(new int[] { 5, 2, 3 });
		report2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		report2.getDefaultCell().setBorderColor(BaseColor.BLACK);
		report2.setHeaderRows(1);
		report2.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		report2.getDefaultCell().setBorderWidth(0f);
		report2.getDefaultCell().setFixedHeight(55);
		report2.setWidthPercentage(100);
		String[] report2header = new String[] { "TRAIT", "YOUR RESULT", "POSSIBLE OUTCOMES" };
		report2.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		report2.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
		report2.setSplitLate(false);
		for (String columnHeaderreport2 : report2header) {
			PdfPCell Report2headerCell = new PdfPCell();
	
			Report2headerCell = new PdfPCell(new Phrase(columnHeaderreport2, fontoftableboldheader));
			Report2headerCell.setBackgroundColor(new BaseColor(213, 185, 157));
			Report2headerCell.setBorderColorBottom(new BaseColor(255, 252, 243));
			Report2headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
			Report2headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			Report2headerCell.setBorderWidth(1f);
			Report2headerCell.setFixedHeight(55);
			report2.addCell(Report2headerCell);
		}
		for (GeneReportDataPojo nutri1 : patienthealthDatalist3) {
			PdfPCell Report2Cell = new PdfPCell();
			PdfPCell Report21Cell = new PdfPCell();
			if (nutri1.getTYPE() != null && nutri1.getTYPE().equalsIgnoreCase("Nutrition")
					&& !(nutri1.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))) {
				Paragraph phe_dis_nutri = new Paragraph(10);
				phe_dis_nutri.add(new Chunk(nutri1.getPHENOTYPE() + "\n\n", calibribolditalic));
				phe_dis_nutri.add(new Chunk(nutri1.getSUMMARY(), calibriregulartableSUM));
				phe_dis_nutri.setAlignment(Element.ALIGN_JUSTIFIED);
				Report2Cell.addElement(phe_dis_nutri);
				Report2Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report2Cell.setFixedHeight(55);
				//Report2Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				//Report2Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				Report2Cell.setBorderWidth(1f);
				report2.addCell(Report2Cell);

				if (nutri1.getRISK_CATEGORY().contains("High")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/red-mank.png";
				} else if (nutri1.getRISK_CATEGORY().contains("Medium")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/orange-mank.png";
				} else if (nutri1.getRISK_CATEGORY().contains("Low")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/green-mank.png";
				} else if (nutri1.getRISK_CATEGORY().contains("Typical")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/grey-mank.png";
				} else {
					healthdoll = "C:/Genetics_IMAGES/genetics/orange-mank.png";
				}
				Image healthdolls = Image.getInstance(healthdoll);
				healthdolls.scaleToFit(40, 40);
				Report21Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report21Cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				Report21Cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
				Report21Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				Report21Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				Report21Cell.addElement(healthdolls);
				Report21Cell.setPaddingLeft(35);
				Report21Cell.setPaddingTop(5);
				Report21Cell.setPaddingBottom(4);
				Report21Cell.setFixedHeight(55);
				Report21Cell.setBorderWidth(1f);
				report2.addCell(Report21Cell);
				Report2Cell = new PdfPCell(new Phrase(nutri1.getPOSSIBLE_OUTCOME(), calibriregulartableoutcome));
				Report2Cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
				Report2Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report2Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				Report2Cell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				Report2Cell.setBorderWidth(1f);
				Report2Cell.setFixedHeight(55);
				report2.addCell(Report2Cell);
			}
		}
		document.add(report2);
		document.newPage();
		document.setMargins(45f,45f,18f,18f);
		document.add(header_img);
		PdfPTable reportsub2 = new PdfPTable(3);
		reportsub2.setWidths(new int[] { 5, 2, 3 });
		reportsub2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		reportsub2.getDefaultCell().setBorderColor(BaseColor.BLACK);
		reportsub2.setHeaderRows(1);
		reportsub2.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		reportsub2.getDefaultCell().setBorderWidth(0f);
		reportsub2.getDefaultCell().setFixedHeight(55);
		reportsub2.setWidthPercentage(100);
		String[] reportsub2header = new String[] { "TRAIT", "YOUR RESULT", "POSSIBLE OUTCOMES" };
		reportsub2.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		reportsub2.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
		reportsub2.setSplitLate(false);
		for (String columnHeadersubreport2 : reportsub2header) {
			PdfPCell Report2headerCell = new PdfPCell();
	
			Report2headerCell = new PdfPCell(new Phrase(columnHeadersubreport2, fontoftableboldheader));
			Report2headerCell.setBackgroundColor(new BaseColor(213, 185, 157));
			Report2headerCell.setBorderColorBottom(new BaseColor(255, 252, 243));
			Report2headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
			Report2headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			Report2headerCell.setBorderWidth(1f);
			Report2headerCell.setFixedHeight(55);
			reportsub2.addCell(Report2headerCell);
		}
		for (GeneReportDataPojo nutri1 : patienthealthDatalist4) {
			PdfPCell Report2Cell = new PdfPCell();
			PdfPCell Report21Cell = new PdfPCell();
			if (nutri1.getTYPE() != null && nutri1.getTYPE().equalsIgnoreCase("Nutrition")
					&& !(nutri1.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))) {
				Paragraph phe_dis_nutri = new Paragraph(10);
				phe_dis_nutri.add(new Chunk(nutri1.getPHENOTYPE() + "\n\n", calibribolditalic));
				phe_dis_nutri.add(new Chunk(nutri1.getSUMMARY(), calibriregulartableSUM));
				phe_dis_nutri.setAlignment(Element.ALIGN_JUSTIFIED);
				Report2Cell.addElement(phe_dis_nutri);
				Report2Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report2Cell.setFixedHeight(55);
				Report2Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				Report2Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				Report2Cell.setBorderWidth(1f);
				reportsub2.addCell(Report2Cell);

				if (nutri1.getRISK_CATEGORY().contains("High")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/red-mank.png";
				} else if (nutri1.getRISK_CATEGORY().contains("Medium")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/orange-mank.png";
				} else if (nutri1.getRISK_CATEGORY().contains("Low")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/green-mank.png";
				} else if (nutri1.getRISK_CATEGORY().contains("Typical")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/grey-mank.png";
				} else {
					healthdoll = "C:/Genetics_IMAGES/genetics/orange-mank.png";
				}
				Image healthdolls = Image.getInstance(healthdoll);
				healthdolls.scaleToFit(40, 40);
				Report21Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report21Cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				Report21Cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
				Report21Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				Report21Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				Report21Cell.addElement(healthdolls);
				Report21Cell.setPaddingLeft(35);
				Report21Cell.setPaddingTop(5);
				Report21Cell.setPaddingBottom(4);
				Report21Cell.setFixedHeight(55);
				Report21Cell.setBorderWidth(1f);
				reportsub2.addCell(Report21Cell);
				Report2Cell = new PdfPCell(new Phrase(nutri1.getPOSSIBLE_OUTCOME(), calibriregulartableoutcome));
				Report2Cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
				Report2Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report2Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				Report2Cell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				Report2Cell.setBorderWidth(1f);
				Report2Cell.setFixedHeight(55);
				reportsub2.addCell(Report2Cell);
			}
		}
		document.add(reportsub2);
		document.newPage();
		document.setMargins(45f,45f,18f,18f);
		document.add(header_img);
		PdfPTable reportsub21 = new PdfPTable(3);
		reportsub21.setWidths(new int[] { 5, 2, 3 });
		reportsub21.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		reportsub21.getDefaultCell().setBorderColor(BaseColor.BLACK);
		reportsub21.setHeaderRows(1);
		reportsub21.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		reportsub21.getDefaultCell().setBorderWidth(0f);
		reportsub2.getDefaultCell().setFixedHeight(55);
		reportsub21.setWidthPercentage(100);
		String[] reportsub21header = new String[] { "TRAIT", "YOUR RESULT", "POSSIBLE OUTCOMES" };
		reportsub21.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		reportsub21.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
		reportsub21.setSplitLate(false);
		for (String columnHeadersubreport2 : reportsub21header) {
			PdfPCell Report2headerCell = new PdfPCell();
	
			Report2headerCell = new PdfPCell(new Phrase(columnHeadersubreport2, fontoftableboldheader));
			Report2headerCell.setBackgroundColor(new BaseColor(213, 185, 157));
			Report2headerCell.setBorderColorBottom(new BaseColor(255, 252, 243));
			Report2headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
			Report2headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			Report2headerCell.setBorderWidth(1f);
			Report2headerCell.setFixedHeight(55);
			reportsub21.addCell(Report2headerCell);
		}
		for (GeneReportDataPojo nutri1 : patienthealthDatalist5) {
			PdfPCell Report2Cell = new PdfPCell();
			PdfPCell Report21Cell = new PdfPCell();
			if (nutri1.getTYPE() != null && nutri1.getTYPE().equalsIgnoreCase("Nutrition")
					&& !(nutri1.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))) {
				Paragraph phe_dis_nutri = new Paragraph(10);
				phe_dis_nutri.add(new Chunk(nutri1.getPHENOTYPE() + "\n\n", calibribolditalic));
				phe_dis_nutri.add(new Chunk(nutri1.getSUMMARY(), calibriregulartableSUM));
				phe_dis_nutri.setAlignment(Element.ALIGN_JUSTIFIED);
				Report2Cell.addElement(phe_dis_nutri);
				Report2Cell.setBackgroundColor(new BaseColor(254, 252, 239));
			    Report2Cell.setFixedHeight(55);
				//Report2Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				//Report2Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				Report2Cell.setBorderWidth(1f);
				reportsub21.addCell(Report2Cell);

				if (nutri1.getRISK_CATEGORY().contains("High")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/red-mank.png";
				} else if (nutri1.getRISK_CATEGORY().contains("Medium")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/orange-mank.png";
				} else if (nutri1.getRISK_CATEGORY().contains("Low")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/green-mank.png";
				} else if (nutri1.getRISK_CATEGORY().contains("Typical")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/grey-mank.png";
				} else {
					healthdoll = "C:/Genetics_IMAGES/genetics/orange-mank.png";
				}
				Image healthdolls = Image.getInstance(healthdoll);
				healthdolls.scaleToFit(40, 40);
				Report21Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report21Cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				Report21Cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
				Report21Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				Report21Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				Report21Cell.addElement(healthdolls);
				Report21Cell.setPaddingLeft(35);
				Report21Cell.setPaddingTop(5);
				Report21Cell.setPaddingBottom(4);
				Report21Cell.setFixedHeight(55);
				Report21Cell.setBorderWidth(1f);
				reportsub21.addCell(Report21Cell);
				Report2Cell = new PdfPCell(new Phrase(nutri1.getPOSSIBLE_OUTCOME(), calibriregulartableoutcome));
				Report2Cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
				Report2Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report2Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				Report2Cell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				Report2Cell.setBorderWidth(1f);
				Report2Cell.setFixedHeight(55);
				reportsub21.addCell(Report2Cell);
			}
		}
		document.add(reportsub21);
		document.newPage();
		document.setMargins(45f,45f,18f,18f);
		int fcount=0;
		for (GeneReportDataPojo patient : patientDatalist) {
			
			if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Fitness")
					&& !(patient.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA")) ) {
				if(fcount<9) {
					GeneReportDataPojo fit10 = new GeneReportDataPojo();
					fit10.setTYPE(patient.getTYPE());
					fit10.setPHENOTYPE(patient.getPHENOTYPE());
					fit10.setSUMMARY(patient.getSUMMARY());
					fit10.setRISK_CATEGORY(patient.getRISK_CATEGORY());
					fit10.setPOSSIBLE_OUTCOME(patient.getPOSSIBLE_OUTCOME());
			
					
					patienthealthDatalist6.add(fit10);
					fcount=fcount+1;
				}
				else {
					GeneReportDataPojo fit3 = new GeneReportDataPojo();
					fit3.setTYPE(patient.getTYPE());
					fit3.setPHENOTYPE(patient.getPHENOTYPE());
					fit3.setSUMMARY(patient.getSUMMARY());
					fit3.setRISK_CATEGORY(patient.getRISK_CATEGORY());
					fit3.setPOSSIBLE_OUTCOME(patient.getPOSSIBLE_OUTCOME());
					
					patienthealthDatalist7.add(fit3);
				}
				}
			}
		String report3img = "C:/Genetics_IMAGES/report Print/fitness_summary.jpg";
		Image report3imgs = Image.getInstance(report3img);
		report3imgs.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), 150);
		document.add(report3imgs);
		document.add(new Paragraph("\n"));
		PdfPTable report3 = new PdfPTable(3);
		report3.setWidths(new int[] { 5, 2, 3 });
		report3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		report3.getDefaultCell().setBorderColor(BaseColor.BLACK);
		report3.setHeaderRows(1);
		report3.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		report3.getDefaultCell().setBorderWidth(0f);
		report3.getDefaultCell().setFixedHeight(55);
		report3.setWidthPercentage(100);
		String[] report3header = new String[] { "TRAIT", "YOUR RESULT", "POSSIBLE OUTCOMES" };
		report3.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		report3.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
		report3.setSplitLate(false);
		for (String columnHeaderreport3 : report3header) {
			PdfPCell Report3headerCell = new PdfPCell();
			Report3headerCell = new PdfPCell(new Phrase(columnHeaderreport3, fontoftableboldheader));
			Report3headerCell.setBackgroundColor(new BaseColor(214, 202, 171));
			Report3headerCell.setBorderColorBottom(new BaseColor(255, 252, 243));
			Report3headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
			Report3headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			Report3headerCell.setBorderWidth(1f);
		    Report3headerCell.setFixedHeight(55);
			report3.addCell(Report3headerCell);
		}
		for (GeneReportDataPojo fit10 : patienthealthDatalist6) {
			PdfPCell Report3Cell = new PdfPCell();
			PdfPCell Report31Cell = new PdfPCell();
			if (fit10.getTYPE() != null && fit10.getTYPE().equalsIgnoreCase("Fitness")
					&& !(fit10.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))) {
				Paragraph phe_dis_fit = new Paragraph(10);
				phe_dis_fit.add(new Chunk(fit10.getPHENOTYPE() + "\n\n", calibribolditalic));
				phe_dis_fit.add(new Chunk(fit10.getSUMMARY(), calibriregulartableSUM));
				phe_dis_fit.setAlignment(Element.ALIGN_JUSTIFIED);
				Report3Cell.setBorderColor(BaseColor.BLACK);
				Report3Cell.addElement(phe_dis_fit);
				Report3Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report3Cell.setFixedHeight(55);
				//Report3Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
			//	Report3Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				Report3Cell.setBorderWidth(1f);
				report3.addCell(Report3Cell);
				if (fit10.getRISK_CATEGORY().contains("High")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/red-mank.png";
				} else if (fit10.getRISK_CATEGORY().contains("Medium")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/orange-mank.png";
				} else if (fit10.getRISK_CATEGORY().contains("Low")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/green-mank.png";
				} else if (fit10.getRISK_CATEGORY().contains("Typical")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/grey-mank.png";
				} else {
					healthdoll = "C:/Genetics_IMAGES/genetics/orange-mank.png";
				}
				Image healthdolls = Image.getInstance(healthdoll);
				healthdolls.scaleToFit(40, 40);
				Report31Cell.setBorderColorBottom(new BaseColor(117, 113, 109));
				Report31Cell.setBorderColorTop(new BaseColor(117, 113, 109));
				Report31Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report31Cell.setBorderColor(BaseColor.BLACK);
				Report31Cell.addElement(healthdolls);
				Report31Cell.setPaddingLeft(35);
				Report31Cell.setPaddingTop(4);
				Report31Cell.setPaddingBottom(4);
				Report31Cell.setFixedHeight(55);
				Report31Cell.setBorderWidth(1f);
				report3.addCell(Report31Cell);
				Report3Cell = new PdfPCell(new Phrase(fit10.getPOSSIBLE_OUTCOME(), calibriregulartableoutcome));
				Report3Cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
				Report3Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report3Cell.setBorderColor(new BaseColor(117, 113, 109));
				Report3Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				Report3Cell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				Report3Cell.setBorderColor(BaseColor.BLACK);
				Report3Cell.setFixedHeight(55);
				Report3Cell.setBorderWidth(1f);
				report3.addCell(Report3Cell);
			}
		}
		document.add(report3);
		document.setMargins(45f,45f,18f,18f);
		document.newPage();
		document.add(header_img);
		PdfPTable reportsub3 = new PdfPTable(3);
		reportsub3.setWidths(new int[] { 5, 2, 3 });
		reportsub3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		reportsub3.getDefaultCell().setBorderColor(BaseColor.BLACK);
		reportsub3.setHeaderRows(1);
		reportsub3.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		reportsub3.getDefaultCell().setBorderWidth(0f);
		reportsub3.getDefaultCell().setFixedHeight(55);
		reportsub3.setWidthPercentage(100);
		String[] reportsub3header = new String[] { "TRAIT", "YOUR RESULT", "POSSIBLE OUTCOMES" };
		reportsub3.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		reportsub3.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
		reportsub3.setSplitLate(false);
		for (String columnHeaderreportsub3 : reportsub3header) {
			PdfPCell Report3headerCell = new PdfPCell();
			Report3headerCell = new PdfPCell(new Phrase(columnHeaderreportsub3, fontoftableboldheader));
			Report3headerCell.setBackgroundColor(new BaseColor(214, 202, 171));
			Report3headerCell.setBorderColorBottom(new BaseColor(255, 252, 243));
			Report3headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
			Report3headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			Report3headerCell.setBorderWidth(1f);
			Report3headerCell.setFixedHeight(55);
			reportsub3.addCell(Report3headerCell);
		}
		for (GeneReportDataPojo fit10 : patienthealthDatalist7) {
			PdfPCell Report3Cell = new PdfPCell();
			PdfPCell Report31Cell = new PdfPCell();
			if (fit10.getTYPE() != null && fit10.getTYPE().equalsIgnoreCase("Fitness")
					&& !(fit10.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))) {
				Paragraph phe_dis_fit = new Paragraph(10);
				phe_dis_fit.add(new Chunk(fit10.getPHENOTYPE() + "\n\n", calibribolditalic));
				phe_dis_fit.add(new Chunk(fit10.getSUMMARY(), calibriregulartableSUM));
				phe_dis_fit.setAlignment(Element.ALIGN_JUSTIFIED);
				Report3Cell.setBorderColor(BaseColor.BLACK);
				Report3Cell.addElement(phe_dis_fit);
				Report3Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report3Cell.setFixedHeight(55);
				//Report3Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				//Report3Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				Report3Cell.setBorderWidth(1f);
				reportsub3.addCell(Report3Cell);
				if (fit10.getRISK_CATEGORY().contains("High")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/red-mank.png";
				} else if (fit10.getRISK_CATEGORY().contains("Medium")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/orange-mank.png";
				} else if (fit10.getRISK_CATEGORY().contains("Low")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/green-mank.png";
				} else if (fit10.getRISK_CATEGORY().contains("Typical")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/grey-mank.png";
				} else {
					healthdoll = "C:/Genetics_IMAGES/genetics/orange-mank.png";
				}
				Image healthdolls = Image.getInstance(healthdoll);
				healthdolls.scaleToFit(40, 40);
				Report31Cell.setBorderColorBottom(new BaseColor(117, 113, 109));
				Report31Cell.setBorderColorTop(new BaseColor(117, 113, 109));
				Report31Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report31Cell.setBorderColor(BaseColor.BLACK);
				Report31Cell.addElement(healthdolls);
				Report31Cell.setPaddingLeft(35);
				Report31Cell.setPaddingTop(4);
				Report31Cell.setPaddingBottom(4);
				Report31Cell.setFixedHeight(55);
				Report31Cell.setBorderWidth(1f);
				reportsub3.addCell(Report31Cell);
				Report3Cell = new PdfPCell(new Phrase(fit10.getPOSSIBLE_OUTCOME(), calibriregulartableoutcome));
				Report3Cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
				Report3Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report3Cell.setBorderColor(new BaseColor(117, 113, 109));
				Report3Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				Report3Cell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				Report3Cell.setBorderColor(BaseColor.BLACK);
				Report3Cell.setFixedHeight(55);
				Report3Cell.setBorderWidth(1f);
				reportsub3.addCell(Report3Cell);
			}
		}
		document.add(reportsub3);
		document.setMargins(45f,45f,18f,18f);
		document.newPage();
		Phrase DISEASE_DESCRIPTION = new Phrase(new Chunk("DESCRIPTION", fontoftableboldbig));
		Phrase YOUR_RESULT = new Phrase(
				new Chunk("YOUR", FontFactory.getFont(FontFactory.HELVETICA, 11, Font.NORMAL, BaseColor.BLACK)));
		YOUR_RESULT.add(new Phrase(
				new Chunk("\nRESULT", FontFactory.getFont(FontFactory.HELVETICA, 12, Font.BOLD, BaseColor.BLACK))));
		PdfPTable HealthReport = new PdfPTable(6);
		HealthReport.setWidths(new float[] { 0.50f, 3.9f, 1.7f, 0.54f, 1.1f, 0.8f });
		HealthReport.setWidthPercentage(100);
		String[] HealthReportheader = new String[] { "HEALTH REPORT" };
		HealthReport.setHeaderRows(1);
		HealthReport.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		HealthReport.getDefaultCell().setBorderWidth(0f);
		for (String columnHeaderhealth : HealthReportheader) {
			PdfPCell helthheaderCell = new PdfPCell();
			Paragraph health_hrad_para = new Paragraph(columnHeaderhealth, helvetica_conden);
			health_hrad_para.setIndentationRight(5);
			helthheaderCell = new PdfPCell(health_hrad_para);
			helthheaderCell.setBorderColor(new BaseColor(233, 119, 61));
			helthheaderCell.setBorderWidthTop(2f);
			helthheaderCell.setBackgroundColor(new BaseColor(233, 119, 61));
			helthheaderCell.setPaddingLeft(232);
			helthheaderCell.setFixedHeight(35);
			helthheaderCell.setColspan(6);
			helthheaderCell.setPaddingTop(2);
			HealthReport.addCell(helthheaderCell);
		}
		PdfPCell HealthReportcell;
		String your_risk_img = null;
		for (GeneReportDataPojo patient : patientDatalist) {
			if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Disease")
					&& !(patient.getYOUR_RISK().equalsIgnoreCase("NA"))) {
				String phenotype = (patient.getPHENOTYPE().toUpperCase());
				HealthReportcell = new PdfPCell(new Phrase(phenotype, phe_font));
				HealthReportcell.setBorderWidthTop(7f);
				HealthReportcell.setFixedHeight(38);
				HealthReportcell.setColspan(6);
				HealthReportcell.setBackgroundColor(new BaseColor(254, 242, 202));
				HealthReportcell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				HealthReportcell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				HealthReportcell.setBorderColor(BaseColor.WHITE);
				HealthReportcell.setBorderWidth(2f);
				HealthReportcell.setBorder(PdfPCell.NO_BORDER);
				HealthReportcell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				HealthReportcell.setPaddingTop(5);
				HealthReport.addCell(HealthReportcell);
				HealthReportcell = new PdfPCell(DISEASE_DESCRIPTION);
				HealthReportcell.setRotation(90);
				HealthReportcell.setBackgroundColor(new BaseColor(254, 242, 202));
				HealthReportcell.setBorderColor(BaseColor.WHITE);
				HealthReportcell.setBorderWidth(2f);
				HealthReportcell.setFixedHeight(120);
				HealthReportcell.setPaddingLeft(6);
				HealthReportcell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				HealthReportcell.setBorder(PdfPCell.NO_BORDER);
				HealthReportcell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				HealthReport.addCell(HealthReportcell);
				PdfPCell HealthReportcellDESC = new PdfPCell();
				HealthReportcellDESC.setBackgroundColor(new BaseColor(254, 242, 202));
				Paragraph health_desc_para = new Paragraph(12);
				health_desc_para.setAlignment(Element.ALIGN_JUSTIFIED);
				health_desc_para.add(new Chunk(patient.getDESCRIPTION(), calibriregulartableblack));
				HealthReportcellDESC.addElement(health_desc_para);
				HealthReportcellDESC.setRotation(0);
				HealthReportcellDESC.setFixedHeight(123);
				HealthReportcellDESC.setBorderColor(BaseColor.WHITE);
				HealthReportcellDESC.setBorderWidth(2f);
				HealthReportcellDESC.setBorder(PdfPCell.NO_BORDER);
				HealthReportcellDESC.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM | PdfPCell.LEFT | PdfPCell.RIGHT);
				HealthReport.addCell(HealthReportcellDESC);
				PdfPCell HealthReportcellimg3 = new PdfPCell();
				String gene_env = "C:/Genetics_IMAGES/pie chart/" + patient.getPHENOTYPE() + ".png";
				Image gene_env_img = Image.getInstance(gene_env);
				gene_env_img.scaleToFit(55, 90);
				gene_env_img.scalePercent(55);
				HealthReportcellimg3.setBackgroundColor(new BaseColor(254, 242, 202));
				HealthReportcellimg3.setFixedHeight(123);
				HealthReportcellimg3.setBorderColor(BaseColor.WHITE);
				HealthReportcellimg3.setBorderWidth(2f);
				HealthReportcellimg3.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				HealthReportcellimg3.addElement(gene_env_img);
				HealthReport.addCell(HealthReportcellimg3);
				HealthReportcell = new PdfPCell(YOUR_RESULT);
				HealthReportcell.setRotation(90);
				HealthReportcell.setBackgroundColor(new BaseColor(254, 242, 202));
				HealthReportcell.setBorderColor(BaseColor.WHITE);
				HealthReportcell.setBorderWidth(2f);
				HealthReportcell.setFixedHeight(123);
				HealthReport.addCell(HealthReportcell);
				String poulation_image = "C:/Genetics_IMAGES/genetics/grey 100 x 180.png";
				Image poulation_images = Image.getInstance(poulation_image);
				poulation_images.scaleToFit(35, 75);
				PdfPCell HealthReportcellimg1 = new PdfPCell();
				HealthReportcellimg1.setBackgroundColor(new BaseColor(254, 242, 202));
				HealthReportcellimg1.setFixedHeight(123);
				HealthReportcellimg1.setBorderColor(BaseColor.WHITE);
				HealthReportcellimg1.setBorder(PdfPCell.NO_BORDER);
				HealthReportcellimg1.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				HealthReportcellimg1.setBorderWidth(2f);
				poulation_images.scalePercent(35);
				HealthReportcellimg1.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				HealthReportcellimg1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				HealthReportcellimg1.setPadding(10);
				HealthReportcellimg1.addElement(
						new Chunk("   " + patient.getAVG_POPULATION_RISK() + "%", fontoftablebolDVerysmall));
				HealthReportcellimg1.addElement(poulation_images);
				HealthReportcellimg1.addElement(new Chunk("Population Risk", fontoftablebolDVerysmall));
				HealthReport.addCell(HealthReportcellimg1);
				if (patient.getRISK_CATEGORY().equalsIgnoreCase("High Risk")) {
					your_risk_img = "C:/Genetics_IMAGES/genetics/red 100 x 180.png";
				} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Medium Risk")) {
					your_risk_img = "C:/Genetics_IMAGES/genetics/orange 100 x 180.png";
				} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Low Risk")) {
					your_risk_img = "C:/Genetics_IMAGES/genetics/green 100 x 180.png";
				} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Typical Risk")) {
					your_risk_img = "C:/Genetics_IMAGES/genetics/grey 100 x 180.png";
				} else {
					your_risk_img = "C:/Genetics_IMAGES/genetics/orange 100 x 180.png";
				}
				Image your_risk_imgs = Image.getInstance(your_risk_img);
				your_risk_imgs.scaleToFit(35, 75);
				your_risk_imgs.scalePercent(35);
				PdfPCell HealthReportcellimg2 = new PdfPCell();
				HealthReportcellimg2.setBackgroundColor(new BaseColor(254, 242, 202));
				HealthReportcellimg2.setFixedHeight(123);
				HealthReportcellimg2.setBorderColor(BaseColor.WHITE);
				HealthReportcellimg2.setBorder(PdfPCell.NO_BORDER);
				HealthReportcellimg2.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				HealthReportcellimg2.setBorderWidth(2f);
				HealthReportcellimg2.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				HealthReportcellimg2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				HealthReportcellimg2.setPadding(6);
				HealthReportcellimg2
						.addElement(new Chunk("   " + patient.getYOUR_RISK() + "%", fontoftablebolDVerysmall));
				HealthReportcellimg2.addElement(your_risk_imgs);
				HealthReportcellimg2.addElement(new Chunk("Your Risk", fontoftablebolDVerysmall));
				HealthReport.addCell(HealthReportcellimg2);
				HealthReportcell = new PdfPCell(new Phrase("RECOMMENDATION", fontoftableboldbig));
				HealthReportcell.setBorderColorBottom(BaseColor.WHITE);
				HealthReportcell.setRotation(90);
				HealthReportcell.setBackgroundColor(new BaseColor(254, 242, 202));
				HealthReportcell.setBorderColor(BaseColor.WHITE);
				HealthReportcell.setBorderWidth(2f);
				HealthReportcell.setFixedHeight(180);
				HealthReportcell.setPaddingLeft(6);
				HealthReportcell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				HealthReportcell.setBorderColor(BaseColor.WHITE);
				HealthReportcell.setBorder(PdfPCell.NO_BORDER);
				HealthReportcell.setBorder(PdfPCell.TOP | PdfPCell.RIGHT);
				HealthReport.addCell(HealthReportcell);
				PdfPCell HealthReportcellEND = new PdfPCell();
				Paragraph health_recmd_para = new Paragraph(12);
				health_recmd_para.add(new Chunk(patient.getRECOMMENDATION_HIGH_RISK(), calibriregulartableblack));
				health_recmd_para.setAlignment(Element.ALIGN_JUSTIFIED);
				HealthReportcellEND.addElement(health_recmd_para);
				HealthReportcellEND.setRotation(0);
				HealthReportcellEND.setColspan(5);
				HealthReportcellEND.setBackgroundColor(new BaseColor(254, 242, 202));
				HealthReportcellEND.setUseBorderPadding(true);
				HealthReportcellEND.setFixedHeight(180);
				HealthReportcellEND.setBorderWidth(2f);
				HealthReportcellEND.setBorderColor(BaseColor.WHITE);
				HealthReportcellEND.setBorder(PdfPCell.NO_BORDER);
				HealthReportcellEND.setBorder(PdfPCell.TOP);
				HealthReport.addCell(HealthReportcellEND);
			}
		}
		document.add(HealthReport);
		Phrase TRAIT_DESCRIPTION = new Phrase(new Chunk("DESCRIPTION", fontoftableboldbig));
		document.newPage();
		document.setMargins(45f,45f,18f,18f);
		PdfPTable NutritionReport = new PdfPTable(5);
		NutritionReport.setWidths(new float[] { 0.5f, 4.0f, 0.5f, 1.0f, 2.0f });
		NutritionReport.setWidthPercentage(100);
		String[] NutritionReportheader = new String[] { "NUTRITION REPORT" };
		NutritionReport.setHeaderRows(1);
		NutritionReport.setTotalWidth(100);
		NutritionReport.setSplitLate(false);
		for (String columnHeader_Nutri : NutritionReportheader) {
			PdfPCell NutritionheaderCell = new PdfPCell();
			Paragraph nutri_hrad_para = new Paragraph(columnHeader_Nutri, helvetica_conden);
			nutri_hrad_para.setIndentationRight(5);
			NutritionheaderCell = new PdfPCell(nutri_hrad_para);
			NutritionheaderCell.setBorderColor(new BaseColor(237, 161, 65));
			NutritionheaderCell.setBackgroundColor(new BaseColor(237, 161, 65));
			NutritionheaderCell.setPaddingLeft(200);
			NutritionheaderCell.setFixedHeight(35);
			NutritionheaderCell.setColspan(5);
			NutritionheaderCell.setPaddingTop(2);
			NutritionReport.addCell(NutritionheaderCell);
		}
		PdfPCell NutritionReportcell;
		for (GeneReportDataPojo patient : patientDatalist) {
			if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Nutrition")
					&& !(patient.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))) {
				String phenotype = (patient.getPHENOTYPE().toUpperCase());
				NutritionReportcell = new PdfPCell(new Phrase(phenotype, phe_font));
				NutritionReportcell.setBorderWidthTop(7f);
				NutritionReportcell.setFixedHeight(38);
				NutritionReportcell.setColspan(5);
				NutritionReportcell.setBackgroundColor(new BaseColor(253, 218, 185));
				NutritionReportcell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				NutritionReportcell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				NutritionReportcell.setBorderColor(BaseColor.WHITE);
				NutritionReportcell.setBorderWidth(2f);
				NutritionReportcell.setBorder(PdfPCell.NO_BORDER);
				NutritionReportcell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				NutritionReportcell.setPaddingTop(5);
				NutritionReport.addCell(NutritionReportcell);
				NutritionReportcell = new PdfPCell(TRAIT_DESCRIPTION);
				NutritionReportcell.setRotation(90);
				NutritionReportcell.setBackgroundColor(new BaseColor(253, 218, 185));
				NutritionReportcell.setBorderColor(BaseColor.WHITE);
				NutritionReportcell.setFixedHeight(102);
				NutritionReportcell.setPaddingLeft(6);
				NutritionReportcell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				NutritionReportcell.setBorderColorTop(BaseColor.WHITE);
				NutritionReportcell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				NutritionReportcell.setBorderWidth(2f);
				NutritionReport.addCell(NutritionReportcell);
				PdfPCell Nutrition_Desc_cell = new PdfPCell();
				Paragraph nutri_desc_para = new Paragraph(12);
				nutri_desc_para.add(new Chunk(patient.getDESCRIPTION(), calibriregulartableblack));
				nutri_desc_para.setAlignment(Element.ALIGN_JUSTIFIED);
				Nutrition_Desc_cell.addElement(nutri_desc_para);
				Nutrition_Desc_cell.setRotation(0);
				Nutrition_Desc_cell.setBackgroundColor(new BaseColor(253, 218, 185));
				Nutrition_Desc_cell.setBorderColor(BaseColor.WHITE);
				Nutrition_Desc_cell.setBorderWidth(2f);
				Nutrition_Desc_cell.setFixedHeight(102);
				NutritionReport.addCell(Nutrition_Desc_cell);
				NutritionReportcell = new PdfPCell(YOUR_RESULT);
				NutritionReportcell.setBorderColorBottom(BaseColor.WHITE);
				NutritionReportcell.setRotation(90);
				NutritionReportcell.setBackgroundColor(new BaseColor(253, 218, 185));
				NutritionReportcell.setBorderColor(BaseColor.WHITE);
				NutritionReportcell.setBorderWidth(2f);
				NutritionReportcell.setFixedHeight(102);
				NutritionReport.addCell(NutritionReportcell);
				if (patient.getRISK_CATEGORY().contains("High")) {
					your_risk_img = "C:/Genetics_IMAGES/genetics/man3.png";
				} else if (patient.getRISK_CATEGORY().contains("Medium")) {
					your_risk_img = "C:/Genetics_IMAGES/genetics/man1.png";
				} else if (patient.getRISK_CATEGORY().contains("Low")) {
					your_risk_img = "C:/Genetics_IMAGES/genetics/man2.png";
				} else if (patient.getRISK_CATEGORY().contains("Typical")) {
					your_risk_img = "C:/Genetics_IMAGES/genetics/man5.png";
				} else {
					your_risk_img = "C:/Genetics_IMAGES/genetics/man1.png";
				}
				Image your_risk_imgs = Image.getInstance(your_risk_img);
				Paragraph para_of_fitness_your_risk = new Paragraph();
				your_risk_imgs.scalePercent(70);
				your_risk_imgs.setAbsolutePosition(0, 0);
				your_risk_imgs.scaleToFit(70, 70);
				para_of_fitness_your_risk.add(new Chunk(your_risk_imgs, 0, 0, true));
				NutritionReportcell = new PdfPCell();
				NutritionReportcell.setPaddingTop(20);
				NutritionReportcell.setPaddingLeft(10);
				NutritionReportcell.setPaddingBottom(20);
				NutritionReportcell.addElement(para_of_fitness_your_risk);
				NutritionReportcell.setUseBorderPadding(true);
				NutritionReportcell.setBorderColor(BaseColor.WHITE);
				NutritionReportcell.setBorderWidth(2f);
				NutritionReportcell.setBackgroundColor(new BaseColor(253, 218, 185));
				NutritionReportcell.setFixedHeight(102);
				NutritionReportcell.setBorder(PdfPCell.NO_BORDER);
				NutritionReportcell.setBorderColor(BaseColor.WHITE);
				NutritionReportcell.setBorderWidth(2f);
				NutritionReportcell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM | PdfPCell.LEFT);
				NutritionReport.addCell(NutritionReportcell);
				Phrase POSSIBLE_OUTCOME_FIT = new Phrase(new Chunk("POSSIBLE OUTCOMES",
						FontFactory.getFont(FontFactory.HELVETICA, 10, Font.BOLD, BaseColor.BLACK)));
				POSSIBLE_OUTCOME_FIT.add(new Phrase(new Chunk("\n\n" + patient.getPOSSIBLE_OUTCOME(),
						FontFactory.getFont(FontFactory.HELVETICA, 9, Font.BOLD, BaseColor.BLACK))));
				NutritionReportcell = new PdfPCell(POSSIBLE_OUTCOME_FIT);
				NutritionReportcell.setBackgroundColor(new BaseColor(253, 218, 185));
				NutritionReportcell.setBorderWidth(2f);
				NutritionReportcell.setPaddingTop(20);
				NutritionReportcell.setFixedHeight(102);
				NutritionReportcell.setBorderColor(BaseColor.WHITE);
				NutritionReportcell.setBorderWidth(2f);
				NutritionReportcell.setBorder(PdfPCell.NO_BORDER);
				NutritionReportcell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				NutritionReport.addCell(NutritionReportcell);
				NutritionReportcell = new PdfPCell(new Phrase("RECOMMENDATION", fontoftableboldbig));
				NutritionReportcell.setBorderColorBottom(BaseColor.WHITE);
				NutritionReportcell.setRotation(90);
				NutritionReportcell.setBackgroundColor(new BaseColor(253, 218, 185));
				NutritionReportcell.setBorderWidth(2f);
				NutritionReportcell.setFixedHeight(195);
				NutritionReportcell.setPaddingLeft(6);
				NutritionReportcell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				NutritionReportcell.setBorderColor(BaseColor.WHITE);
				NutritionReportcell.setBorder(PdfPCell.NO_BORDER);
				NutritionReportcell.setBorder(PdfPCell.TOP | PdfPCell.RIGHT);
				NutritionReport.addCell(NutritionReportcell);
				PdfPCell Nutrition_End_cell = new PdfPCell();
				Paragraph nutri_recmd_para = new Paragraph(12);
				nutri_recmd_para.add(new Chunk(patient.getRECOMMENDATION_HIGH_RISK(), calibriregulartableblack));
				nutri_recmd_para.setAlignment(Element.ALIGN_JUSTIFIED);
				Nutrition_End_cell.addElement(nutri_recmd_para);
				Nutrition_End_cell.setRotation(0);
				Nutrition_End_cell.setColspan(4);
				Nutrition_End_cell.setBackgroundColor(new BaseColor(253, 218, 185));
				Nutrition_End_cell.setUseBorderPadding(true);
				Nutrition_End_cell.setFixedHeight(195);
				Nutrition_End_cell.setBorderWidth(2f);
				Nutrition_End_cell.setBorderColor(BaseColor.WHITE);
				Nutrition_End_cell.setBorder(PdfPCell.NO_BORDER);
				Nutrition_End_cell.setBorder(PdfPCell.TOP);
				NutritionReport.addCell(Nutrition_End_cell);
			}
		}
		document.add(NutritionReport);
		document.setMargins(45f,45f,18f,18f);
		document.newPage();
		PdfPTable FitnessReport = new PdfPTable(5);
		FitnessReport.setWidths(new float[] { 0.5f, 4.0f, 0.5f, 1.0f, 2.0f });
		FitnessReport.setWidthPercentage(100);
		String[] FitnessReportheader = new String[] { "FITNESS REPORT" };
		FitnessReport.setHeaderRows(1);
		FitnessReport.setTotalWidth(100);
		FitnessReport.setSplitLate(false);
		for (String columnHeader : FitnessReportheader) {
			PdfPCell FitnessReportheaderCell = new PdfPCell();
			Paragraph fitness_hrad_para = new Paragraph(columnHeader, helvetica_conden);
			fitness_hrad_para.setIndentationRight(5);
			FitnessReportheaderCell = new PdfPCell(fitness_hrad_para);
			FitnessReportheaderCell.setBorderColor(new BaseColor(178, 161, 75));
			FitnessReportheaderCell.setBackgroundColor(new BaseColor(178, 161, 75));
			FitnessReportheaderCell.setPaddingLeft(230);
			FitnessReportheaderCell.setFixedHeight(35);
			FitnessReportheaderCell.setColspan(5);
			FitnessReportheaderCell.setPaddingTop(2);
			FitnessReport.addCell(FitnessReportheaderCell);
		}
		PdfPCell FitnessReportCell;
		for (GeneReportDataPojo patient : patientDatalist) {
			if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Fitness")
					&& !(patient.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))) {
				String phenotype = (patient.getPHENOTYPE().toUpperCase());
				FitnessReportCell = new PdfPCell(new Phrase(phenotype, phe_font));
				FitnessReportCell.setBorderWidthTop(7f);
				FitnessReportCell.setFixedHeight(38);
				FitnessReportCell.setColspan(5);
				FitnessReportCell.setBackgroundColor(new BaseColor(235, 224, 190));
				FitnessReportCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				FitnessReportCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				FitnessReportCell.setPaddingTop(5);
				FitnessReportCell.setBorderColor(BaseColor.WHITE);
				FitnessReportCell.setBorderWidth(2f);
				FitnessReportCell.setBorder(PdfPCell.NO_BORDER);
				FitnessReportCell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				FitnessReport.addCell(FitnessReportCell);
				FitnessReportCell = new PdfPCell(TRAIT_DESCRIPTION);
				FitnessReportCell.setRotation(90);
				FitnessReportCell.setBackgroundColor(new BaseColor(235, 224, 190));
				FitnessReportCell.setPaddingLeft(6);
				FitnessReportCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				FitnessReportCell.setFixedHeight(97);
				FitnessReportCell.setBorderColor(BaseColor.WHITE);
				FitnessReportCell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				FitnessReportCell.setBorderWidth(2f);
				FitnessReport.addCell(FitnessReportCell);
				Paragraph fit_desc_para = new Paragraph(12);
				PdfPCell FitnessReport_Desc_Cell = new PdfPCell();
				fit_desc_para.add(new Chunk(patient.getDESCRIPTION(), calibriregulartableblack));
				fit_desc_para.setAlignment(Element.ALIGN_JUSTIFIED);
				FitnessReport_Desc_Cell.addElement(fit_desc_para);
				FitnessReport_Desc_Cell.setRotation(0);
				FitnessReport_Desc_Cell.setBackgroundColor(new BaseColor(235, 224, 190));
				FitnessReport_Desc_Cell.setBorderColor(BaseColor.WHITE);
				FitnessReport_Desc_Cell.setBorderWidth(2f);
				FitnessReport_Desc_Cell.setFixedHeight(97);
				FitnessReport.addCell(FitnessReport_Desc_Cell);
				FitnessReportCell = new PdfPCell(YOUR_RESULT);
				FitnessReportCell.setBorderColorBottom(BaseColor.WHITE);
				FitnessReportCell.setRotation(90);
				FitnessReportCell.setBackgroundColor(new BaseColor(235, 224, 190));
				FitnessReportCell.setBorderColor(BaseColor.WHITE);
				FitnessReportCell.setBorderWidth(2f);
				FitnessReportCell.setFixedHeight(97);
				FitnessReport.addCell(FitnessReportCell);
				if (patient.getRISK_CATEGORY().contains("High")) {
					your_risk_img = "C:/Genetics_IMAGES/genetics/man3.png";
				} else if (patient.getRISK_CATEGORY().contains("Medium")) {
					your_risk_img = "C:/Genetics_IMAGES/genetics/man1.png";
				} else if (patient.getRISK_CATEGORY().contains("Low")) {
					your_risk_img = "C:/Genetics_IMAGES/genetics/man2.png";
				} else if (patient.getRISK_CATEGORY().contains("Typical")) {
					your_risk_img = "C:/Genetics_IMAGES/genetics/man5.png";
				} else {
					your_risk_img = "C:/Genetics_IMAGES/genetics/man1.png";
				}
				Image your_risk_imgs = Image.getInstance(your_risk_img);
				Paragraph para_of_fitness_your_risk = new Paragraph();
				your_risk_imgs.scalePercent(70);
				your_risk_imgs.setAbsolutePosition(0, 0);
				your_risk_imgs.scaleToFit(70, 70);
				para_of_fitness_your_risk.add(new Chunk(your_risk_imgs, 0, 0, true));
				FitnessReportCell = new PdfPCell();
				FitnessReportCell.setPaddingTop(20);
				FitnessReportCell.setPaddingLeft(10);
				FitnessReportCell.setPaddingBottom(20);
				FitnessReportCell.addElement(para_of_fitness_your_risk);
				FitnessReportCell.setUseBorderPadding(true);
				FitnessReportCell.setBorderColor(BaseColor.WHITE);
				FitnessReportCell.setBorderWidth(2f);
				FitnessReportCell.setBackgroundColor(new BaseColor(235, 224, 190));
				FitnessReportCell.setFixedHeight(97);
				FitnessReportCell.setBorder(PdfPCell.NO_BORDER);
				FitnessReportCell.setBorderColor(BaseColor.WHITE);
				FitnessReportCell.setBorderWidth(2f);
				FitnessReportCell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM | PdfPCell.LEFT);
				FitnessReport.addCell(FitnessReportCell);
				Phrase POSSIBLE_OUTCOME_FIT = new Phrase(new Chunk("POSSIBLE OUTCOMES",
						FontFactory.getFont(FontFactory.HELVETICA, 10, Font.BOLD, BaseColor.BLACK)));
				POSSIBLE_OUTCOME_FIT.add(new Phrase(new Chunk("\n\n" + patient.getPOSSIBLE_OUTCOME(),
						FontFactory.getFont(FontFactory.HELVETICA, 9, Font.BOLD, BaseColor.BLACK))));
				FitnessReportCell = new PdfPCell(POSSIBLE_OUTCOME_FIT);
				FitnessReportCell.setBackgroundColor(new BaseColor(235, 224, 190));
				FitnessReportCell.setVerticalAlignment(Element.ALIGN_TOP);
				FitnessReportCell.setBorderWidth(2f);
				FitnessReportCell.setPaddingTop(20);
				FitnessReportCell.setFixedHeight(97);
				FitnessReportCell.setBorderColor(BaseColor.WHITE);
				FitnessReportCell.setBorderWidth(2f);
				FitnessReportCell.setBorder(PdfPCell.NO_BORDER);
				FitnessReportCell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				FitnessReport.addCell(FitnessReportCell);
				FitnessReportCell = new PdfPCell(new Phrase("RECOMMENDATION", fontoftableboldbig));
				FitnessReportCell.setBorderColorBottom(BaseColor.WHITE);
				FitnessReportCell.setRotation(90);
				FitnessReportCell.setBackgroundColor(new BaseColor(235, 224, 190));
				FitnessReportCell.setPaddingLeft(6);
				FitnessReportCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				FitnessReportCell.setFixedHeight(200);
				FitnessReportCell.setBorderColor(BaseColor.WHITE);
				FitnessReportCell.setBorder(PdfPCell.NO_BORDER);
				FitnessReportCell.setBorder(PdfPCell.TOP | PdfPCell.RIGHT);
				FitnessReportCell.setBorderWidth(2f);
				FitnessReport.addCell(FitnessReportCell);
				PdfPCell FitnessReport_End_Cell = new PdfPCell();
				Paragraph fitness_recmd_para = new Paragraph(12);
				fitness_recmd_para.add(new Chunk(patient.getRECOMMENDATION_HIGH_RISK(), calibriregulartableblack));
				fitness_recmd_para.setAlignment(Element.ALIGN_JUSTIFIED);
				FitnessReport_End_Cell.addElement(fitness_recmd_para);
				FitnessReport_End_Cell.setRotation(0);
				FitnessReport_End_Cell.setColspan(4);
				FitnessReport_End_Cell.setBorderWidth(2f);
				FitnessReport_End_Cell.setBorderColor(BaseColor.WHITE);
				FitnessReport_End_Cell.setBorder(PdfPCell.NO_BORDER);
				FitnessReport_End_Cell.setBorder(PdfPCell.TOP);
				FitnessReport_End_Cell.setFixedHeight(200);
				FitnessReport_End_Cell.setBackgroundColor(new BaseColor(235, 224, 190));
				FitnessReportCell.setFixedHeight(185);
				FitnessReport.addCell(FitnessReport_End_Cell);
			}
		}
		document.add(FitnessReport);
		document.setMargins(45f,45f,18f,18f);
		document.newPage();
		int hcount=0;
		 Collections.sort(patientDatalist, new GeneReportDataPojoComparatoerDisease());
		
		for (GeneReportDataPojo patient : patientDatalist) {
			
			if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Disease")
					&& !(patient.getYOUR_RISK().equalsIgnoreCase("NA"))) {
				if(hcount<7) {
				GeneReportDataPojo health8 = new GeneReportDataPojo();
				health8.setPHENOTYPE(patient.getPHENOTYPE());
				health8.setGENE_TESTED(patient.getGENE_TESTED());
				
				patienthealthDatalist8.add(health8);
				hcount=hcount+1;
			}
			else {
				if(hcount<14) {
					GeneReportDataPojo healt16 = new GeneReportDataPojo();
					healt16.setPHENOTYPE(patient.getPHENOTYPE());
					healt16.setGENE_TESTED(patient.getGENE_TESTED());
					
					patienthealthDatalist9.add(healt16);
					hcount=hcount+1;
				}else {
					GeneReportDataPojo health23 = new GeneReportDataPojo();
					health23.setPHENOTYPE(patient.getPHENOTYPE());
					health23.setGENE_TESTED(patient.getGENE_TESTED());
					
					patienthealthDatalist10.add(health23);
					
				
			
				}
			}
			
		}
		}
		String fitnesstrait = "C:/Genetics_IMAGES/report Print/Health.jpg";
		Image fit = Image.getInstance(fitnesstrait);
		fit.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), 90);
		document.add(fit);
		document.add(new Paragraph("\n"));
		PdfPTable health_gene_table = new PdfPTable(2);
		health_gene_table.setWidths(new float[] { 4.0f, 5.0f });
		health_gene_table.getDefaultCell().setBorderColor(BaseColor.BLACK);
		health_gene_table.setHeaderRows(1);
		health_gene_table.setWidthPercentage(100);
		health_gene_table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		health_gene_table.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
		String[] health_gene_header = new String[] { "DISEASE", "GENES TESTED" };
		report3.setSplitLate(false);
		for (String column_health_gene_header : health_gene_header) {
			PdfPCell health_gene_headerCell = new PdfPCell();
			health_gene_headerCell = new PdfPCell(new Phrase(column_health_gene_header, calibrifontoftableboldheader));
			health_gene_headerCell.setBackgroundColor(new BaseColor(179, 145, 47));
			health_gene_headerCell.setBorderColor(new BaseColor(72, 69, 67));
			health_gene_headerCell.setBorderColorBottom(new BaseColor(255, 252, 243));
			health_gene_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			health_gene_headerCell.setBorderWidth(1f);
			health_gene_headerCell.setFixedHeight(35);
			health_gene_headerCell.setPaddingTop(8);
			health_gene_table.addCell(health_gene_headerCell);
		}
		for (GeneReportDataPojo patient : patienthealthDatalist8) {
			PdfPCell health_gene_cell = new PdfPCell();
				health_gene_cell = new PdfPCell(new Phrase(patient.getPHENOTYPE(), calibriregulartableoutcome));
				health_gene_cell.setBackgroundColor(new BaseColor(254, 252, 239));
				health_gene_cell.setBorderColor(new BaseColor(117, 113, 109));
				health_gene_cell.setBorderColor(new BaseColor(72, 69, 67));
				health_gene_cell.setPadding(5f);
				health_gene_cell.setBorderWidth(1f);
				health_gene_table.addCell(health_gene_cell);
				PdfPCell health_gene_cell_VAL = new PdfPCell();
				health_gene_cell_VAL.setBackgroundColor(new BaseColor(254, 252, 239));
				health_gene_cell_VAL.setBorderColor(new BaseColor(72, 69, 67));
				Paragraph health_gene_cell_VAL_para = new Paragraph(12);
				health_gene_cell_VAL_para.setAlignment(Element.ALIGN_JUSTIFIED);
				health_gene_cell_VAL_para.add(new Chunk(patient.getGENE_TESTED(), calibriregulartableoutcome));
				health_gene_cell_VAL.addElement(health_gene_cell_VAL_para);
				health_gene_cell_VAL.setBorderWidth(1f);
				health_gene_cell_VAL.setPadding(5f);
				health_gene_table.addCell(health_gene_cell_VAL);
			
		}
		document.add(health_gene_table);
		document.setMargins(45f,45f,27f,18f);
		document.newPage();
		PdfPTable health_gene_table1 = new PdfPTable(2);
		health_gene_table1.setWidths(new float[] { 4.0f, 5.0f });
		health_gene_table1.getDefaultCell().setBorderColor(BaseColor.BLACK);
		health_gene_table1.setHeaderRows(1);
		health_gene_table1.setWidthPercentage(100);
		health_gene_table1.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		health_gene_table1.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
		String[] health_gene_header1 = new String[] { "DISEASE", "GENES TESTED" };
		report3.setSplitLate(false);
		for (String column_health_gene_header : health_gene_header1) {
			PdfPCell health_gene_headerCell = new PdfPCell();
			health_gene_headerCell = new PdfPCell(new Phrase(column_health_gene_header, calibrifontoftableboldheader));
			health_gene_headerCell.setBackgroundColor(new BaseColor(179, 145, 47));
			health_gene_headerCell.setBorderColor(new BaseColor(72, 69, 67));
			health_gene_headerCell.setBorderColorBottom(new BaseColor(255, 252, 243));
			health_gene_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			health_gene_headerCell.setBorderWidth(1f);
			health_gene_headerCell.setFixedHeight(35);
			health_gene_headerCell.setPaddingTop(8);
			health_gene_table1.addCell(health_gene_headerCell);
		}
		for (GeneReportDataPojo patient : patienthealthDatalist9) {
			PdfPCell health_gene_cell = new PdfPCell();
			
				health_gene_cell = new PdfPCell(new Phrase(patient.getPHENOTYPE(), calibriregulartableoutcome));
				health_gene_cell.setBackgroundColor(new BaseColor(254, 252, 239));
				health_gene_cell.setBorderColor(new BaseColor(117, 113, 109));
				health_gene_cell.setBorderColor(new BaseColor(72, 69, 67));
				health_gene_cell.setPadding(5f);
				health_gene_cell.setBorderWidth(1f);
				health_gene_table1.addCell(health_gene_cell);
				PdfPCell health_gene_cell_VAL = new PdfPCell();
				health_gene_cell_VAL.setBackgroundColor(new BaseColor(254, 252, 239));
				health_gene_cell_VAL.setBorderColor(new BaseColor(72, 69, 67));
				Paragraph health_gene_cell_VAL_para = new Paragraph(12);
				health_gene_cell_VAL_para.setAlignment(Element.ALIGN_JUSTIFIED);
				health_gene_cell_VAL_para.add(new Chunk(patient.getGENE_TESTED(), calibriregulartableoutcome));
				health_gene_cell_VAL.addElement(health_gene_cell_VAL_para);
				health_gene_cell_VAL.setBorderWidth(1f);
				health_gene_cell_VAL.setPadding(5f);
				health_gene_table1.addCell(health_gene_cell_VAL);
			}
		document.add(health_gene_table1);
		document.setMargins(45f,45f,27f,18f);
		document.newPage();
		PdfPTable health_gene_table21 = new PdfPTable(2);
		health_gene_table21.setWidths(new float[] { 4.0f, 5.0f });
		health_gene_table21.getDefaultCell().setBorderColor(BaseColor.BLACK);
		health_gene_table21.setHeaderRows(1);
		health_gene_table21.setWidthPercentage(100);
		health_gene_table21.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		health_gene_table21.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
		String[] health_gene_table2 = new String[] { "DISEASE", "GENES TESTED" };
		report3.setSplitLate(false);
		for (String column_health_gene_header : health_gene_table2) {
			PdfPCell health_gene_headerCell = new PdfPCell();
			health_gene_headerCell = new PdfPCell(new Phrase(column_health_gene_header, calibrifontoftableboldheader));
			health_gene_headerCell.setBackgroundColor(new BaseColor(179, 145, 47));
			health_gene_headerCell.setBorderColor(new BaseColor(72, 69, 67));
			health_gene_headerCell.setBorderColorBottom(new BaseColor(255, 252, 243));
			health_gene_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			health_gene_headerCell.setBorderWidth(1f);
			health_gene_headerCell.setFixedHeight(35);
			health_gene_headerCell.setPaddingTop(8);
			health_gene_table21.addCell(health_gene_headerCell);
		}
		for (GeneReportDataPojo patient : patienthealthDatalist10) {
			PdfPCell health_gene_cell = new PdfPCell();
			
				health_gene_cell = new PdfPCell(new Phrase(patient.getPHENOTYPE(), calibriregulartableoutcome));
				health_gene_cell.setBackgroundColor(new BaseColor(254, 252, 239));
				health_gene_cell.setBorderColor(new BaseColor(117, 113, 109));
				health_gene_cell.setBorderColor(new BaseColor(72, 69, 67));
				health_gene_cell.setPadding(5f);
				health_gene_cell.setBorderWidth(1f);
				health_gene_table21.addCell(health_gene_cell);
				PdfPCell health_gene_cell_VAL = new PdfPCell();
				health_gene_cell_VAL.setBackgroundColor(new BaseColor(254, 252, 239));
				health_gene_cell_VAL.setBorderColor(new BaseColor(72, 69, 67));
				Paragraph health_gene_cell_VAL_para = new Paragraph(12);
				health_gene_cell_VAL_para.setAlignment(Element.ALIGN_JUSTIFIED);
				health_gene_cell_VAL_para.add(new Chunk(patient.getGENE_TESTED(), calibriregulartableoutcome));
				health_gene_cell_VAL.addElement(health_gene_cell_VAL_para);
				health_gene_cell_VAL.setBorderWidth(1f);
				health_gene_cell_VAL.setPadding(5f);
				health_gene_table21.addCell(health_gene_cell_VAL);
			
		}
		document.add(health_gene_table21);
		document.setMargins(45f,45f,18f,18f);
		document.newPage();
		int npcount=0;
		for (GeneReportDataPojo patient : patientDatalist) {
			
			if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Nutrition")) {
				if(npcount<9) {
				GeneReportDataPojo nutri8 = new GeneReportDataPojo();
				nutri8.setPHENOTYPE(patient.getPHENOTYPE());
				nutri8.setGENE_TESTED(patient.getGENE_TESTED());
				
				patienthealthDatalist11.add(nutri8);
				npcount=npcount+1;
			}
			else {
				
					GeneReportDataPojo nutri14 = new GeneReportDataPojo();
					nutri14.setPHENOTYPE(patient.getPHENOTYPE());
					nutri14.setGENE_TESTED(patient.getGENE_TESTED());
					
					patienthealthDatalist12.add(nutri14);
					
				
			
				
			}
			
		}
		}
		String nutitrait = "C:/Genetics_IMAGES/report Print/nutrition.jpg";
		Image nutri = Image.getInstance(nutitrait);
		nutri.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), 90);
		document.add(nutri);
		document.add(new Paragraph("\n"));
		PdfPTable nutri_gene_table = new PdfPTable(2);
		nutri_gene_table.setWidths(new float[] { 4.0f, 5.0f });
		nutri_gene_table.getDefaultCell().setBorderColor(BaseColor.BLACK);
		nutri_gene_table.setHeaderRows(1);
		nutri_gene_table.getDefaultCell().setBorderWidth(0f);
		nutri_gene_table.getDefaultCell().setFixedHeight(61);
		nutri_gene_table.setWidthPercentage(100);
		String[] nutri_gene_header = new String[] { "TRAIT", "GENES TESTED" };
		nutri_gene_table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		nutri_gene_table.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
		report3.setSplitLate(false);
		for (String columnfitness_gene_header : nutri_gene_header) {
			PdfPCell nutri_gene_headerCell = new PdfPCell();
			nutri_gene_headerCell = new PdfPCell(new Phrase(columnfitness_gene_header, calibrifontoftableboldheader));
			nutri_gene_headerCell.setBackgroundColor(new BaseColor(179, 145, 47));
			nutri_gene_headerCell.setBorderColor(new BaseColor(72, 69, 67));
			nutri_gene_headerCell.setBorderColorBottom(new BaseColor(255, 252, 243));
			nutri_gene_headerCell.setBorderColor(BaseColor.BLACK);
			nutri_gene_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			nutri_gene_headerCell.setBorderWidth(1f);
			nutri_gene_headerCell.setFixedHeight(35);
			nutri_gene_headerCell.setPaddingTop(8);
			nutri_gene_table.addCell(nutri_gene_headerCell);
		}
		for (GeneReportDataPojo patient : patienthealthDatalist11) {
			PdfPCell nutri_gene_cell = new PdfPCell();
			
				nutri_gene_cell = new PdfPCell(new Phrase(patient.getPHENOTYPE(), calibriregulartableoutcome));
				nutri_gene_cell.setBackgroundColor(new BaseColor(254, 252, 239));
				nutri_gene_cell.setBorderColor(new BaseColor(117, 113, 109));
				nutri_gene_cell.setBorderColor(new BaseColor(72, 69, 67));
				nutri_gene_cell.setPadding(5f);
				nutri_gene_cell.setBorderWidth(1f);
				nutri_gene_table.addCell(nutri_gene_cell);
				nutri_gene_cell = new PdfPCell(new Phrase(patient.getGENE_TESTED(), calibriregulartableoutcome));
				nutri_gene_cell.setBackgroundColor(new BaseColor(254, 252, 239));
				nutri_gene_cell.setBorderColor(new BaseColor(117, 113, 109));
				nutri_gene_cell.setBorderColor(new BaseColor(72, 69, 67));
				nutri_gene_cell.setBorderWidth(1f);
				nutri_gene_cell.setPadding(5f);
				nutri_gene_table.addCell(nutri_gene_cell);
			
		}
		document.add(nutri_gene_table);
		document.setMargins(45f,45f,27f,18f);
		document.newPage();
		PdfPTable nutri_gene_table1 = new PdfPTable(2);
		nutri_gene_table1.setWidths(new float[] { 4.0f, 5.0f });
		nutri_gene_table1.getDefaultCell().setBorderColor(BaseColor.BLACK);
		nutri_gene_table1.setHeaderRows(1);
		nutri_gene_table1.getDefaultCell().setBorderWidth(0f);
		nutri_gene_table1.getDefaultCell().setFixedHeight(61);
		nutri_gene_table1.setWidthPercentage(100);
		String[] nutri_gene_header1 = new String[] { "TRAIT", "GENES TESTED" };
		nutri_gene_table1.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		nutri_gene_table1.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
		report3.setSplitLate(false);
		for (String columnfitness_gene_header : nutri_gene_header1) {
			PdfPCell nutri_gene_headerCell = new PdfPCell();
			nutri_gene_headerCell = new PdfPCell(new Phrase(columnfitness_gene_header, calibrifontoftableboldheader));
			nutri_gene_headerCell.setBackgroundColor(new BaseColor(179, 145, 47));
			nutri_gene_headerCell.setBorderColor(new BaseColor(72, 69, 67));
			nutri_gene_headerCell.setBorderColorBottom(new BaseColor(255, 252, 243));
			nutri_gene_headerCell.setBorderColor(BaseColor.BLACK);
			nutri_gene_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			nutri_gene_headerCell.setBorderWidth(1f);
			nutri_gene_headerCell.setFixedHeight(35);
			nutri_gene_headerCell.setPaddingTop(8);
			nutri_gene_table1.addCell(nutri_gene_headerCell);
		}
		for (GeneReportDataPojo patient : patienthealthDatalist12) {
			PdfPCell nutri_gene_cell = new PdfPCell();
			
				nutri_gene_cell = new PdfPCell(new Phrase(patient.getPHENOTYPE(), calibriregulartableoutcome));
				nutri_gene_cell.setBackgroundColor(new BaseColor(254, 252, 239));
				nutri_gene_cell.setBorderColor(new BaseColor(117, 113, 109));
				nutri_gene_cell.setBorderColor(new BaseColor(72, 69, 67));
				nutri_gene_cell.setPadding(5f);
				nutri_gene_cell.setBorderWidth(1f);
				nutri_gene_table1.addCell(nutri_gene_cell);
				nutri_gene_cell = new PdfPCell(new Phrase(patient.getGENE_TESTED(), calibriregulartableoutcome));
				nutri_gene_cell.setBackgroundColor(new BaseColor(254, 252, 239));
				nutri_gene_cell.setBorderColor(new BaseColor(117, 113, 109));
				nutri_gene_cell.setBorderColor(new BaseColor(72, 69, 67));
				nutri_gene_cell.setBorderWidth(1f);
				nutri_gene_cell.setPadding(5f);
				nutri_gene_table1.addCell(nutri_gene_cell);
			
		}
		document.add(nutri_gene_table1);
		document.setMargins(45f,45f,18f,18f);
		document.newPage();
		String fitnesstraitimg = "C:/Genetics_IMAGES/report Print/fitness.jpg";
		Image fitnesstraitimgs = Image.getInstance(fitnesstraitimg);
		fitnesstraitimgs.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(),
				90);
		document.add(fitnesstraitimgs);
		document.add(new Paragraph("\n"));
		PdfPTable fitness_gene_table = new PdfPTable(2);
		fitness_gene_table.setWidths(new float[] { 4.0f, 5.0f });
		fitness_gene_table.getDefaultCell().setBorderColor(BaseColor.BLACK);
		fitness_gene_table.setHeaderRows(1);
		fitness_gene_table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		fitness_gene_table.getDefaultCell().setBorderWidth(0f);
		fitness_gene_table.getDefaultCell().setFixedHeight(61);
		fitness_gene_table.setWidthPercentage(100);
		String[] fitness_gene_header = new String[] {"TRAIT","GENES TESTED"};
		fitness_gene_table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		fitness_gene_table.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
		fitness_gene_table.setSplitLate(false);
		for (String columnfitness_gene_header : fitness_gene_header) {
			PdfPCell fitness_gene_headerCell = new PdfPCell();
			fitness_gene_headerCell = new PdfPCell(new Phrase(columnfitness_gene_header, calibrifontoftableboldheader));
			fitness_gene_headerCell.setBackgroundColor(new BaseColor(179, 145, 47));
			fitness_gene_headerCell.setBorderColor(new BaseColor(72, 69, 67));
			fitness_gene_headerCell.setBorderColorBottom(new BaseColor(255, 252, 243));
			fitness_gene_headerCell.setBorderColor(BaseColor.BLACK);
			fitness_gene_headerCell.setBorderWidth(1f);
			fitness_gene_headerCell.setFixedHeight(35);
			fitness_gene_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			fitness_gene_headerCell.setPaddingTop(8);
			fitness_gene_table.addCell(fitness_gene_headerCell);
		}
		for (GeneReportDataPojo patient : patientDatalist) {
			PdfPCell fitness_gene_cell = new PdfPCell();
			if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Fitness")
					&& !(patient.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))) {
				fitness_gene_cell = new PdfPCell(new Phrase(patient.getPHENOTYPE(), calibriregulartableoutcome));
				fitness_gene_cell.setBackgroundColor(new BaseColor(254, 252, 239));
				fitness_gene_cell.setBorderColor(new BaseColor(117, 113, 109));
				fitness_gene_cell.setBorderColor(new BaseColor(72, 69, 67));
				fitness_gene_cell.setPadding(5f);
				fitness_gene_cell.setBorderWidth(1f);
				fitness_gene_table.addCell(fitness_gene_cell);
				fitness_gene_cell = new PdfPCell(new Phrase(patient.getGENE_TESTED(), calibriregulartableoutcome));
				fitness_gene_cell.setBackgroundColor(new BaseColor(254, 252, 239));
				fitness_gene_cell.setBorderColor(new BaseColor(117, 113, 109));
				fitness_gene_cell.setBorderColor(new BaseColor(72, 69, 67));
				fitness_gene_cell.setBorderWidth(1f);
				fitness_gene_cell.setPadding(5f);
				fitness_gene_table.addCell(fitness_gene_cell);
			}
		}
		document.add(fitness_gene_table);
		
		document.newPage();
		document.setMargins(45f,45f,18f,18f);
		String disclaim = "C:/Genetics_IMAGES/report Print/disclaimer.jpg";
		Image disc = Image.getInstance(disclaim);
		disc.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), 90);
		document.add(disc);
		document.add(new Paragraph("\n"));
		Paragraph discliamerpara = new Paragraph(
				"These Tests screen for select clinically relevant genetic variations in human genomic DNA to assess genetic risk or predisposition to various diseases and/or traits. These Tests may require further confirmatory tests and advice of a qualified medical practitioner before any action is taken and Indus shall not be responsible for the same. Genetic risks are merely indicators of the genetic condition of the individual. If data indicates no substantial genetic risk for a particular disease or condition, it does not imply complete protection of that individual from that particular disease. Similarly, if data indicates a substantial genetic risk for a particular disease or condition, it does not imply certainty to develop the disease or condition. The likelihood of an individual developing a particular health condition is substantially dependent on his/her lifestyle and other factors. Genetics is only part of the picture of any individual's state of being. Also, the understanding of genetic information is rapidly evolving and at any given time Indus can only comprehend part of the picture of the role of genetics, and only a trained physician or other health care provider can assess current state of health or disease, taking into account all the factors. Further, Indus's services are largely dependent on the assistance provided by Indus's partners depending upon their expertise in the relevant areas which shall cause certain variations in the Test results. Indus shall not be responsible for such variations or for the loss of your Samples or any information, due to malfunction or destruction of data servers or other catastrophic events beyond our control. The individual taking the test shall continue seeking any advice or treatment that he/she has been availing from any other qualified healthcare provider or qualified medical practitioner for any previously diagnosed ailments or disease. No part of Indus's Services including but not limited to the reports, instructions call, genetic counselling call are intended as a substitute for, nor does it replace, professional medical advice, diagnosis, or treatment. To the maximum extent permitted by applicable law, the services of Indus are provided without warranties of any kind, whether express or implied, including, but not limited to, implied warranties of merchantability, fitness for a purpose, or non-infringement.",
				calibrifonttablelight);
		discliamerpara.setAlignment(Element.ALIGN_LEFT);
		discliamerpara.setSpacingAfter(10);
		discliamerpara.setAlignment(Element.ALIGN_JUSTIFIED);
		document.add(discliamerpara);
		 if(PrintStatus.equalsIgnoreCase("active")) {
				
				document.newPage();
				document.setMargins(45f,45f,18f,18f);
				Paragraph blanpage = new Paragraph("-",calibrifonttablelightsmall);
				document.add(blanpage);
					 
			     }
		   document.newPage();
		   document.setMargins(45f,45f,20f,18f);
		document.newPage();
		String lastimg = "C:/Genetics_IMAGES/genetics/last page.jpg";
		Image thanksimg = Image.getInstance(lastimg);
		thanksimg.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
		thanksimg.setAbsolutePosition(0, 0);
		document.add(thanksimg);
		document.close();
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
		ColumnText.showTextAligned(template, Element.ALIGN_TOP, new Phrase(watermark, FONT), width / 2, height / 2, 30);
		return Image.getInstance(template);
	}
}
