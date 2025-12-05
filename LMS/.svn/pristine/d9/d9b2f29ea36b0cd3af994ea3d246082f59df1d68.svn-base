
package com.indus.source.export;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.text.WordUtils;

import com.indus.source.form.ConditionRecommedations;
import com.indus.source.form.GeneSummaryReportPojo;
import com.indus.source.form.GeneticsSkinAndSleepSummaryPojo;
import com.indus.source.form.SleepFamilyHistory;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfGState;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

public class DnawiseGeneticsSleepReportAutomation_Aqua extends AbstractITextPdfViewForSkinAndSleep {

	Font fontoftable = new Font(FontFamily.HELVETICA, 9.0f, Font.NORMAL, BaseColor.BLACK);
	Font fontofsecondpage = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED,
			11);
	Font termsfont = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 7);
	Font fontoftableboldheader = new Font(FontFamily.HELVETICA, 11.0f, Font.BOLD, BaseColor.BLACK);
	Font chronotypebasedfontoftableboldheader = new Font(FontFamily.HELVETICA, 11.0f, Font.BOLD, BaseColor.WHITE);
	Font fontoftablebold = new Font(FontFamily.HELVETICA, 12.0f, Font.BOLD, BaseColor.BLACK);
	Font calibriregulartableoutcome = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 10);
	Font calibrifonttablelight = FontFactory.getFont("C:/Windows/Fonts/Calibri Light.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 8);
	Font calibrifonttablebold = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 8);
	Font fontofsecondpagebold = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 11);
	Font calibrifonttablelightsmall = FontFactory.getFont("C:/Windows/Fonts/Calibri Light.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 1);

	@Override
	protected void buildPdfDocument(Map<String, Object> model, Document document, PdfWriter writer,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
        System.out.println("inside DnawiseGeneticsSleepReportAutomation_Aqua");
		GeneticsSkinAndSleepSummaryPojo FinalReport = (GeneticsSkinAndSleepSummaryPojo) model
				.get("skinSleepSummaryData");
		String brand = (String) model.get("brandName");
		System.out.println("Brand Name=" + brand);
		if (brand == null || brand.trim().isEmpty()) {
			brand = "Indus"; // fallback default
		}
		String product = (String) model.get("productName");
		System.out.println("product_Name=" + product);
		if (product == null || product.trim().isEmpty()) {
			product = "DNAWise"; // fallback default
		}
		String PrintStatus = "inactive";
		if (FinalReport == null) {
			PrintStatus = "active";
			FinalReport = (GeneticsSkinAndSleepSummaryPojo) model.get("skinSleepSummaryData");
		}
		Date date = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");

		document.open();
		String IMG1 = "C:/Genetics_IMAGES/Summary/Deep Sleep-Front.jpg";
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
		/*Paragraph nameval = new Paragraph(WordUtils.capitalizeFully("Xxx xxx xxx"),
				fontoftable);*/
		Paragraph nameval = new Paragraph(WordUtils.capitalizeFully(FinalReport.getClientName()),
				fontoftable);
		cell = new PdfPCell(nameval);
		cell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(cell);
		Paragraph age = new Paragraph("Age:", fontoftable);
		cell = new PdfPCell(age);
		cell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(cell);
		Paragraph ageval = new Paragraph(String.valueOf(FinalReport.getClientAge()), fontoftable);

		/*Paragraph ageval = new Paragraph("xx", fontoftable);*/
		cell = new PdfPCell(ageval);
		cell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(cell);
		Paragraph gender = new Paragraph("Gender:", fontoftable);
		cell = new PdfPCell(gender);
		cell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(cell);
		Paragraph genderval = new Paragraph(WordUtils.capitalizeFully(FinalReport.getClientGender()),
				fontoftable);
		/*Paragraph genderval = new Paragraph("xxxx", fontoftable);*/
		cell = new PdfPCell(genderval);
		cell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(cell);
		Paragraph benf = new Paragraph("Beneficiary ID:", fontoftable);
		cell = new PdfPCell(benf);
		cell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(cell);
		Paragraph barval = new Paragraph(WordUtils.capitalizeFully(FinalReport.getClientBeneficaryId()),
				fontoftable);
	/*	Paragraph barval = new Paragraph("xx-xxxxx", fontoftable);*/
		cell = new PdfPCell(barval);
		cell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(cell);
		/*Paragraph dates = new Paragraph("Date:", fontoftable);
		cell = new PdfPCell(dates);
		cell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(cell);
		Paragraph datesval = new Paragraph(formatter.format(date), fontoftable);
		cell = new PdfPCell(datesval);
		cell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(cell);*/
		Infotable.setTotalWidth(200f);
		Infotable.writeSelectedRows(0, 5, 0, -1, 300, 100, writer.getDirectContent());
		document.setMargins(30f, 30f, 20f, 18f);
		document.newPage();

		String created_by = "apekshas";
		//String examine_by = "kala";
		String examine_by = "sayali";
		if (PrintStatus.equalsIgnoreCase("active")) {
			document.setMargins(45f, 45f, 25f, 25f);
			document.newPage();
			Paragraph blanpage = new Paragraph("-", calibrifonttablelightsmall);
			document.add(blanpage);
		}
		document.setMargins(45f, 45f, 25f, 25f);
		document.newPage();

	/*	Paragraph clinicalHistoryHeading = new Paragraph("CLINICAL HISTORY : ", fontoftableboldheader);
		clinicalHistoryHeading.setAlignment(Element.ALIGN_LEFT);
		clinicalHistoryHeading.setSpacingAfter(2);
		clinicalHistoryHeading.setSpacingBefore(10);
		clinicalHistoryHeading.setAlignment(Element.ALIGN_JUSTIFIED);
		document.add(clinicalHistoryHeading);
		// document.add(new Paragraph("\n"));
		Paragraph paragraphClinicalHistory = new Paragraph(FinalReport.getClinicalHistory(), fontofsecondpage);
		paragraphClinicalHistory.setAlignment(Element.ALIGN_LEFT);
		paragraphClinicalHistory.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraphClinicalHistory.setSpacingAfter(15);
		paragraphClinicalHistory.setSpacingBefore(10);
		document.add(paragraphClinicalHistory);
		document.add(new Paragraph("\n"));*/
		
		String clinicalHistoryImg = "C:/Genetics_IMAGES/Summary/sleep-clinical-history.jpg";
		Image clinicalHistory = Image.getInstance(clinicalHistoryImg);
		clinicalHistory.scaleToFit(450, 182);
		document.add(clinicalHistory);
		Paragraph paragraphClinicalHistory = new Paragraph(FinalReport.getClinicalHistory(),
				fontofsecondpage);
		paragraphClinicalHistory.setAlignment(Element.ALIGN_LEFT);
		paragraphClinicalHistory.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraphClinicalHistory.setSpacingAfter(40);
		paragraphClinicalHistory.setSpacingBefore(10);
		document.add(paragraphClinicalHistory);
		
		String familyHistoryImg = "C:/Genetics_IMAGES/Summary/sleep-family-history.jpg";
		Image familyHistory = Image.getInstance(familyHistoryImg);
		familyHistory.scaleToFit(450, 182);
		document.add(familyHistory);

	// Table Setup
		PdfPTable familyHistoryTable = new PdfPTable(3);
		familyHistoryTable.setWidths(new int[]{1, 2, 1});
		familyHistoryTable.setWidthPercentage(100);
		familyHistoryTable.setHeaderRows(1);
		familyHistoryTable.setSplitLate(false);

		// Header Titles
		String[] headers = new String[]{"Relation", "Disease", "Age at Diagnosis"};
		for (String header : headers) {
		    cell = new PdfPCell(new Phrase(header, fontoftableboldheader)); // ✅ use 'cell' consistently
		    cell.setBackgroundColor(new BaseColor(155, 178, 59));
		    cell.setBorderColor(new BaseColor(101, 97, 94));
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
		    cell.setFixedHeight(20);
		    familyHistoryTable.addCell(cell); // ✅ same variable
		}

		// Process Data
		HashMap<String, List<SleepFamilyHistory>> grouped = new HashMap<>();
		for (SleepFamilyHistory pojo : FinalReport.getClinicalFamilyHistory()) {
		    String rel = pojo.getRelation();
		    if (rel == null || rel.equalsIgnoreCase("No significant family history")) continue;
		    grouped.computeIfAbsent(rel, k -> new ArrayList<>()).add(pojo);
		}


		if (!grouped.isEmpty()) {
		    for (Map.Entry<String, List<SleepFamilyHistory>> entry : grouped.entrySet()) {
		        String relation = entry.getKey();
		        List<SleepFamilyHistory> list = entry.getValue();

		        StringBuilder diseaseBuilder = new StringBuilder();
		        StringBuilder ageBuilder = new StringBuilder();

		        for (SleepFamilyHistory item : list) {
		            diseaseBuilder.append(item.getDisease()).append("\n");
		            ageBuilder.append(item.getAge_of_onset()).append("\n");
		        }


		        // Add Relation Cell
		        PdfPCell relCell = new PdfPCell(new Phrase(relation, calibriregulartableoutcome));
		        relCell.setBorderColor(new BaseColor(101, 97, 94));
		        relCell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        relCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
		        familyHistoryTable.addCell(relCell);

		        // Add Disease Cell
		        PdfPCell diseaseCell = new PdfPCell(new Phrase(diseaseBuilder.toString(), calibriregulartableoutcome));
		        diseaseCell.setBorderColor(new BaseColor(101, 97, 94));
		        diseaseCell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        diseaseCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
		        familyHistoryTable.addCell(diseaseCell);

		        // Add Age Cell
		        PdfPCell ageCell = new PdfPCell(new Phrase(ageBuilder.toString(), calibriregulartableoutcome));
		        ageCell.setBorderColor(new BaseColor(101, 97, 94));
		        ageCell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        ageCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
		        familyHistoryTable.addCell(ageCell);
		    }

		    document.add(familyHistoryTable);

		   

		} else {
		    Paragraph noHistory = new Paragraph("No significant family history", fontofsecondpage);
		    noHistory.setAlignment(Element.ALIGN_LEFT);
		    document.add(noHistory);
		}

		
		

		
		
		
		
		
		
		
		
		
		
		/*Paragraph familyHistoryHeading = new Paragraph("FAMILY HISTORY : ", fontoftableboldheader);
		familyHistoryHeading.setAlignment(Element.ALIGN_LEFT);
		familyHistoryHeading.setSpacingAfter(2);
		familyHistoryHeading.setSpacingBefore(10);
		familyHistoryHeading.setAlignment(Element.ALIGN_JUSTIFIED);
		document.add(familyHistoryHeading);
		// document.add(new Paragraph("\n"));
		Paragraph paragraphFamilyHistory = new Paragraph(FinalReport.getFamilyHistory(), fontofsecondpage);
		paragraphFamilyHistory.setAlignment(Element.ALIGN_LEFT);
		paragraphFamilyHistory.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraphFamilyHistory.setSpacingAfter(15);
		paragraphFamilyHistory.setSpacingBefore(10);
		document.add(paragraphFamilyHistory);*/
		
		
		document.add(new Paragraph("\n"));

		String chronotypeBasedRecommendationImage = "C:/Genetics_IMAGES/Summary/chronotype_recommendation.jpg";
		Image chronotypeBasedRecommendation = Image.getInstance(chronotypeBasedRecommendationImage);
		chronotypeBasedRecommendation.scaleToFit(450, 182);
		document.add(chronotypeBasedRecommendation);

		
		
	
		/*Paragraph chronotypeHeading = new Paragraph("Chronotype : " + FinalReport.getChronotype(), fontoftableboldheader);
		chronotypeHeading.setAlignment(Element.ALIGN_JUSTIFIED);
		chronotypeHeading.setSpacingAfter(2);
		chronotypeHeading.setSpacingBefore(10);

		// Add the heading to the document
		document.add(chronotypeHeading);

		// Add a little spacing
		document.add(new Paragraph("\n"));*/

		// Determine the image path based on the chronotype
		try {
		   
		    String chronotype = FinalReport.getChronotype();
		   
		    String imagePath;
		    if ("Morning".equalsIgnoreCase(chronotype)) {
		        imagePath = "C:/Genetics_IMAGES/Summary/chronotype_morning.png";
		    } else if ("Evening".equalsIgnoreCase(chronotype)) {
		        imagePath = "C:/Genetics_IMAGES/Summary/chronotype_evening.png";
		    } else {
		        imagePath = "C:/Genetics_IMAGES/Summary/chronotype_intermediate.png"; // fallback image
		    }

		
		    System.out.println("Image path: " + imagePath);

		 
		    File imageFile = new File(imagePath);
		    if (!imageFile.exists()) {
		        System.err.println("Image file not found: " + imagePath);
		    }
		  
		    Image chronotypeImage = Image.getInstance(imagePath);
		    chronotypeImage.scaleToFit(15, 15); // Resize for inline display

		    Chunk imageChunk = new Chunk(chronotypeImage, 0, -3, true); // x=0, y=-2 for alignment

		    // Create a Phrase with both the text and the image
		    Phrase chronotypePhrase = new Phrase();
		    chronotypePhrase.add(new Chunk("Chronotype: " + chronotype + " ", fontoftableboldheader));
		    chronotypePhrase.add(imageChunk); // Add image next to the text

		    // Create a Paragraph with the combined Phrase
		    Paragraph chronotypeParagraph = new Paragraph(chronotypePhrase);
		    chronotypeParagraph.setAlignment(Element.ALIGN_JUSTIFIED);
		    chronotypeParagraph.setSpacingBefore(10);  // Space before the paragraph
		    chronotypeParagraph.setSpacingAfter(2);  // Space after the paragraph

		    // Add the final paragraph to the document
		    document.add(chronotypeParagraph);

		} catch (Exception e) {
		    e.printStackTrace();
		    System.err.println("Error generating PDF with image.");
		}

		document.add(new Paragraph("\n"));

		PdfPTable chronotypeBasedRecommendationTable = new PdfPTable(3);
		chronotypeBasedRecommendationTable.setWidths(new int[] { 1, 1, 1 });
		chronotypeBasedRecommendationTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		chronotypeBasedRecommendationTable.getDefaultCell().setBorderColor(BaseColor.BLACK);
		chronotypeBasedRecommendationTable.setHeaderRows(1);
		chronotypeBasedRecommendationTable.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		chronotypeBasedRecommendationTable.getDefaultCell().setBorderWidth(0f);
		chronotypeBasedRecommendationTable.getDefaultCell().setFixedHeight(55);
		chronotypeBasedRecommendationTable.setWidthPercentage(100);
		String[] chronotypeBasedRecommendationTableHeader = new String[] { "Lifestyle", "Sleep", "Diet" };
		chronotypeBasedRecommendationTable.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		chronotypeBasedRecommendationTable.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
		chronotypeBasedRecommendationTable.setSplitLate(false);
		for (String chronotypeBasedRecommendationTableHeaderColumn : chronotypeBasedRecommendationTableHeader) {
			PdfPCell chronotypeBasedRecommendationTableHeaderCell = new PdfPCell();
			chronotypeBasedRecommendationTableHeaderCell = new PdfPCell(
					new Phrase(chronotypeBasedRecommendationTableHeaderColumn, chronotypebasedfontoftableboldheader));
			chronotypeBasedRecommendationTableHeaderCell.setBackgroundColor(new BaseColor(0, 175, 239));
			chronotypeBasedRecommendationTableHeaderCell.setBorderColor(new BaseColor(101, 97, 94));
			chronotypeBasedRecommendationTableHeaderCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
			chronotypeBasedRecommendationTableHeaderCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			chronotypeBasedRecommendationTableHeaderCell.setBorderWidth(1f);
			chronotypeBasedRecommendationTableHeaderCell.setFixedHeight(20);
			chronotypeBasedRecommendationTable.addCell(chronotypeBasedRecommendationTableHeaderCell);
		}

		PdfPCell chronotypeBasedRecommendationCell = new PdfPCell();
		chronotypeBasedRecommendationCell = new PdfPCell(
				new Phrase(FinalReport.getLifeStyleRecommendations(), fontofsecondpage));
		chronotypeBasedRecommendationCell.setBorderColor(new BaseColor(101, 97, 94));
		chronotypeBasedRecommendationCell.setBorderWidth(1f);
		chronotypeBasedRecommendationCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
		chronotypeBasedRecommendationCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
		chronotypeBasedRecommendationTable.addCell(chronotypeBasedRecommendationCell);
		chronotypeBasedRecommendationCell = new PdfPCell(
				new Phrase(FinalReport.getSleepRecommendtions(), fontofsecondpage));

		chronotypeBasedRecommendationCell.setBorderColor(new BaseColor(101, 97, 94));
		chronotypeBasedRecommendationCell.setBorderWidth(1f);
		chronotypeBasedRecommendationCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
		chronotypeBasedRecommendationCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
		chronotypeBasedRecommendationTable.addCell(chronotypeBasedRecommendationCell);
		chronotypeBasedRecommendationCell = new PdfPCell(
				new Phrase(FinalReport.getDietRecommendations(), fontofsecondpage));

		chronotypeBasedRecommendationCell.setBorderColor(new BaseColor(101, 97, 94));
		chronotypeBasedRecommendationCell.setBorderWidth(1f);
		chronotypeBasedRecommendationCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
		chronotypeBasedRecommendationCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
		chronotypeBasedRecommendationTable.addCell(chronotypeBasedRecommendationCell);

		document.add(chronotypeBasedRecommendationTable);
		document.add(new Paragraph("\n"));

		String conditionBasedRecommendationImg = "C:/Genetics_IMAGES/Summary/condition_recommendation.jpg";
		Image conditionBasedRecommendation = Image.getInstance(conditionBasedRecommendationImg);
		conditionBasedRecommendation.scaleToFit(450, 182);
		document.add(conditionBasedRecommendation);
		document.add(new Paragraph("\n"));

		PdfPTable conditionBasedRecommendationTable = new PdfPTable(3);
		conditionBasedRecommendationTable.setWidths(new int[] { 1, 1, 1 });
		conditionBasedRecommendationTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		conditionBasedRecommendationTable.getDefaultCell().setBorderColor(BaseColor.BLACK);
		conditionBasedRecommendationTable.setHeaderRows(1);
		conditionBasedRecommendationTable.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		conditionBasedRecommendationTable.getDefaultCell().setBorderWidth(0f);
		conditionBasedRecommendationTable.getDefaultCell().setFixedHeight(55);
		conditionBasedRecommendationTable.setWidthPercentage(100);
		String[] conditionBasedRecommendationTableHeader = new String[] { "Conditions", "Dos", "Don'ts" };
		conditionBasedRecommendationTable.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		conditionBasedRecommendationTable.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
		conditionBasedRecommendationTable.setSplitLate(false);
		for (String conditionBasedRecommendationTableHeaderColumn : conditionBasedRecommendationTableHeader) {
			PdfPCell conditionBasedRecommendationTableHeaderCell = new PdfPCell();
			conditionBasedRecommendationTableHeaderCell = new PdfPCell(
					new Phrase(conditionBasedRecommendationTableHeaderColumn, chronotypebasedfontoftableboldheader));
			conditionBasedRecommendationTableHeaderCell.setBackgroundColor(new BaseColor(0, 175, 239));
			conditionBasedRecommendationTableHeaderCell.setBorderColor(new BaseColor(101, 97, 94));
			conditionBasedRecommendationTableHeaderCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
			conditionBasedRecommendationTableHeaderCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			conditionBasedRecommendationTableHeaderCell.setBorderWidth(1f);
			conditionBasedRecommendationTableHeaderCell.setFixedHeight(20);
			conditionBasedRecommendationTable.addCell(conditionBasedRecommendationTableHeaderCell);
		}

		HashSet<String> conditionsValues = new HashSet<String>();

		List<ConditionRecommedations> conditionsRecommendations = FinalReport.getConditionsRecommendations();
		for (ConditionRecommedations conditionValue : conditionsRecommendations) {
			PdfPCell conditionBasedRecommendationCell = new PdfPCell();
			conditionBasedRecommendationCell = new PdfPCell(
					new Phrase(conditionValue.getConditons(), fontofsecondpage));
			conditionBasedRecommendationCell.setBorderColor(new BaseColor(101, 97, 94));
			conditionBasedRecommendationCell.setBorderWidth(1f);
			conditionBasedRecommendationCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
			conditionBasedRecommendationCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			conditionBasedRecommendationTable.addCell(conditionBasedRecommendationCell);
			conditionBasedRecommendationCell = new PdfPCell(
					new Phrase(conditionValue.getDos(), fontofsecondpage));

			conditionBasedRecommendationCell.setBorderColor(new BaseColor(101, 97, 94));
			conditionBasedRecommendationCell.setBorderWidth(1f);
			conditionBasedRecommendationCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
			conditionBasedRecommendationCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			conditionBasedRecommendationTable.addCell(conditionBasedRecommendationCell);
			conditionBasedRecommendationCell = new PdfPCell(
					new Phrase(conditionValue.getDonts(), fontofsecondpage));

			conditionBasedRecommendationCell.setBorderColor(new BaseColor(101, 97, 94));
			conditionBasedRecommendationCell.setBorderWidth(1f);
			conditionBasedRecommendationCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
			conditionBasedRecommendationCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			conditionBasedRecommendationTable.addCell(conditionBasedRecommendationCell);
		}

		document.add(conditionBasedRecommendationTable);
		document.add(new Paragraph("\n"));

		String generalSleepcareTipsimg = "C:/Genetics_IMAGES/Summary/sleep_general_recommendation.jpg";
		Image generalSleepCareTips = Image.getInstance(generalSleepcareTipsimg);
		generalSleepCareTips.scaleToFit(450, 182);
		document.add(generalSleepCareTips);

		Paragraph paragraphGeneralSkinCareTips = new Paragraph(FinalReport.getGeneralRecommendtions(),
				fontofsecondpage);
		paragraphGeneralSkinCareTips.setAlignment(Element.ALIGN_LEFT);
		paragraphGeneralSkinCareTips.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraphGeneralSkinCareTips.setSpacingAfter(15);
		paragraphGeneralSkinCareTips.setSpacingBefore(10);
		document.add(paragraphGeneralSkinCareTips);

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
		Paragraph discliaerword = new Paragraph("Disclaimer:", fontoftableboldheader);
		discliaerword.setAlignment(Element.ALIGN_LEFT);
		discliaerword.setSpacingAfter(2);
		discliaerword.setSpacingBefore(10);
		discliaerword.setAlignment(Element.ALIGN_JUSTIFIED);
		document.add(discliaerword);
		String disclaimerText=
				"These tests screen for select clinically relevant genetic variations in human genomic DNA to assess genetic risk or predisposition to various diseases and/or traits. These tests may require further confirmatory tests and advice of a qualified medical practitioner before any action is taken and Indus shall not be responsible for the same. Genetic risks are merely indicators of the genetic condition of the individual. If data indicates no substantial genetic risk for a particular disease or condition, it does not imply complete protection of that individual from that particular disease. Similarly, if data indicates a substantial genetic risk for a particular disease or condition, it does not imply certainty to develop the disease or condition. The likelihood of an individual developing a particular health condition is substantially dependent on his/her lifestyle and other factors. Genetics is only part of the picture of any individual's state of being. Also, the understanding of genetic information is rapidly evolving and at any given time Indus can only comprehend part of the picture of the role of genetics, and only a trained physician or other health care provider can assess current state of health or disease, taking into account all the factors.  Further, Indus services are largely dependent on the assistance provided by Indus partners depending upon their expertise in the relevant areas which shall cause certain variations in the Test results. Indus shall not be responsible for such variations or for the loss of your Samples or any information, due to malfunction or destruction of data servers or other catastrophic events beyond our control. The individual taking the test shall continue seeking any advice or treatment that he/she has been availing from any other qualified healthcare provider or qualified medical practitioner for any previously diagnosed ailments or disease. No part of Indus Services including but not limited to the reports, instructions call, genetic counselling call are intended as a substitute for, nor does it replace, professional medical advice, diagnosis, or treatment. To the maximum extent permitted by applicable law, the services of Indus are provided without warranties of any kind, whether express or implied, including, but not limited to, implied warranties of merchantability, fitness for a purpose, or non-infringement.";
		disclaimerText = disclaimerText.replaceAll("\\bIndus\\b", brand);
		Paragraph discliamerpara = new Paragraph(disclaimerText, calibrifonttablelight);
		discliamerpara.setAlignment(Element.ALIGN_LEFT);
		discliamerpara.setSpacingAfter(10);
		discliamerpara.setAlignment(Element.ALIGN_JUSTIFIED);
		document.add(discliamerpara);
		if (PrintStatus.equalsIgnoreCase("active")) {
			document.setMargins(45f, 45f, 25f, 25f);
			document.newPage();
			Paragraph blanpage = new Paragraph("-", calibrifonttablelightsmall);
			document.add(blanpage);
		}
		document.newPage();
		document.setMargins(45f, 45f, 20f, 18f);

		String lastimg = "C:/Genetics_IMAGES/Summary/Deep Sleep-Back.jpg";
		Image thanksimg = Image.getInstance(lastimg);
		thanksimg.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
		thanksimg.setAbsolutePosition(0, 0);
		document.add(thanksimg);

		document.close();

	}

}
