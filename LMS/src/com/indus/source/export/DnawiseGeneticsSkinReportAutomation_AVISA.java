
package com.indus.source.export;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.text.WordUtils;
import org.springframework.security.core.context.SecurityContextHolder;

import com.indus.security.CRMUser;
import com.indus.source.form.GeneticsSkinAndSleepSummaryPojo;
import com.indus.source.form.SkinFamilyHistory;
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

public class DnawiseGeneticsSkinReportAutomation_AVISA extends AbstractITextPdfViewForSkinAndSleep {

	Font fontoftable = new Font(FontFamily.HELVETICA, 9.0f, Font.NORMAL, BaseColor.BLACK);
	Font fontofsecondpage = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED,
			11);
	Font termsfont = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 7);
	Font fontoftableboldheader = new Font(FontFamily.HELVETICA, 11.0f, Font.BOLD, BaseColor.WHITE);
	
	Font nutritionRecommendationFontoftableboldheader = new Font(FontFamily.HELVETICA, 11.0f, Font.BOLD, BaseColor.WHITE);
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

		GeneticsSkinAndSleepSummaryPojo FinalReport = (GeneticsSkinAndSleepSummaryPojo) model
				.get("skinSleepSummaryData");
		String PrintStatus = "inactive";
		if (FinalReport == null) {
			PrintStatus = "active";
			FinalReport = (GeneticsSkinAndSleepSummaryPojo) model.get("skinSleepSummaryData");
		}
		Date date = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");

		document.open();
		String IMG1 = "C:/Genetics_IMAGES/Summary/Skin_First_Page.jpg";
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
		Paragraph nameval = new Paragraph(WordUtils.capitalizeFully(FinalReport.getClientName().toString()),
				fontoftable);
		cell = new PdfPCell(nameval);
		cell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(cell);
		Paragraph age = new Paragraph("Age:", fontoftable);
		cell = new PdfPCell(age);
		cell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(cell);
		Paragraph ageval = new Paragraph(FinalReport.getClientAge().toString(), fontoftable);
		cell = new PdfPCell(ageval);
		cell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(cell);
		Paragraph gender = new Paragraph("Gender:", fontoftable);
		cell = new PdfPCell(gender);
		cell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(cell);
		Paragraph genderval = new Paragraph(FinalReport.getClientGender(), fontoftable);
		cell = new PdfPCell(genderval);
		cell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(cell);
		Paragraph benf = new Paragraph("Beneficiary ID:", fontoftable);
		cell = new PdfPCell(benf);
		cell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(cell);
		Paragraph barval = new Paragraph(FinalReport.getClientBeneficaryId(), fontoftable);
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
		
		String skinCareRecommendatationsImg = "C:/Genetics_IMAGES/Summary/skin_care_recommendation.jpg";
		Image skinCareRecommendatations = Image.getInstance(skinCareRecommendatationsImg);
		skinCareRecommendatations.scaleToFit(450, 182);
		document.add(skinCareRecommendatations);
		Paragraph paragraphSkinCareRecommendatations = new Paragraph(FinalReport.getSkinCareWithDescrption(),
				fontofsecondpage);
		paragraphSkinCareRecommendatations.setAlignment(Element.ALIGN_LEFT);
		paragraphSkinCareRecommendatations.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraphSkinCareRecommendatations.setSpacingAfter(40);
		paragraphSkinCareRecommendatations.setSpacingBefore(10);
		document.add(paragraphSkinCareRecommendatations);
		
		String clinicalHistoryImg = "C:/Genetics_IMAGES/Summary/skin-clinical-history.jpg";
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
		
	/*	String familyHistoryImg = "C:/Genetics_IMAGES/Summary/skin-family-history.jpg";
		Image familyHistory = Image.getInstance(familyHistoryImg);
		familyHistory.scaleToFit(450, 182);
		document.add(familyHistory);
		Paragraph paragraphFamilyHistory = new Paragraph(FinalReport.getFamilyHistory(),
				fontofsecondpage);
		paragraphFamilyHistory.setAlignment(Element.ALIGN_LEFT);
		paragraphFamilyHistory.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraphFamilyHistory.setSpacingAfter(40);
		paragraphFamilyHistory.setSpacingBefore(10);
		document.add(paragraphFamilyHistory);
		*/
		String brand = (String) model.get("brandName");
		System.out.println("Brand Name="+brand);
		if (brand == null || brand.trim().isEmpty()) {
		    brand = "Indus"; // fallback default
		}
		String product = (String) model.get("productName");
		System.out.println("product_Name="+ product);
		if (product == null || product.trim().isEmpty()) {
			product = "Indus"; // fallback default
		}
		String familyHistoryImg = "C:/Genetics_IMAGES/Summary/skin-family-history.jpg";
		Image familyHistory = Image.getInstance(familyHistoryImg);
		familyHistory.scaleToFit(450, 182);
		document.add(familyHistory);
		document.add(new Paragraph("\n"));

	// Table Setup
		PdfPTable familyHistoryTable = new PdfPTable(3);
		familyHistoryTable.setWidths(new int[]{1, 2, 1});
		familyHistoryTable.setWidthPercentage(100);
		familyHistoryTable.setHeaderRows(1);
		familyHistoryTable.setSplitLate(false);

		// Header Titles
		String[] headers = new String[]{"Relation", "Disease", "Age at Diagnosis"};
		for (String header : headers) {
		    cell = new PdfPCell(new Phrase(header, fontoftableboldheader)); 
		    cell.setBackgroundColor(new BaseColor(167, 107, 171));
		    cell.setBorderColor(new BaseColor(101, 97, 94));
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
		    cell.setFixedHeight(20);
		    familyHistoryTable.addCell(cell); 
		}

		// Process Data
		HashMap<String, List<SkinFamilyHistory>> grouped = new HashMap<>();
		for (SkinFamilyHistory pojo : FinalReport.getClinicalSkinFamilyHistory()) {
		    String rel = pojo.getRelation();
		    if (rel == null || rel.equalsIgnoreCase("No significant family history")) continue;
		    grouped.computeIfAbsent(rel, k -> new ArrayList<>()).add(pojo);
		}


		if (!grouped.isEmpty()) {
		    for (Map.Entry<String, List<SkinFamilyHistory>> entry : grouped.entrySet()) {
		        String relation = entry.getKey();
		        List<SkinFamilyHistory> list = entry.getValue();

		        StringBuilder diseaseBuilder = new StringBuilder();
		        StringBuilder ageBuilder = new StringBuilder();

		        for (SkinFamilyHistory item : list) {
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
		document.add(new Paragraph("\n"));
		
		
		

		String nutritionRecommendationImage = "C:/Genetics_IMAGES/Summary/nutrition_recommendation.jpg";
		Image nutritionRecommendation = Image.getInstance(nutritionRecommendationImage);
		nutritionRecommendation.scaleToFit(450, 182);
		document.add(nutritionRecommendation);
		document.add(new Paragraph("\n"));

		PdfPTable nutritionRecommendationTable = new PdfPTable(4);
		nutritionRecommendationTable.setWidths(new int[] { 1, 1, 1, 1 });
		nutritionRecommendationTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		nutritionRecommendationTable.getDefaultCell().setBorderColor(BaseColor.BLACK);
		nutritionRecommendationTable.setHeaderRows(1);
		nutritionRecommendationTable.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		nutritionRecommendationTable.getDefaultCell().setBorderWidth(0f);
		nutritionRecommendationTable.getDefaultCell().setFixedHeight(55);
		nutritionRecommendationTable.setWidthPercentage(100);
		String[] nutritionRecommendationTableHeader = new String[] { "Conditions", "Recommendations", "Skincare Based",
				"Consultations" };
		nutritionRecommendationTable.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		nutritionRecommendationTable.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
		nutritionRecommendationTable.setSplitLate(false);
		for (String nutritionRecommendationTableHeaderColumn : nutritionRecommendationTableHeader) {
			PdfPCell nutritionRecommendationTableHeaderCell = new PdfPCell();
			nutritionRecommendationTableHeaderCell = new PdfPCell(
					new Phrase(nutritionRecommendationTableHeaderColumn, nutritionRecommendationFontoftableboldheader));
			nutritionRecommendationTableHeaderCell.setBackgroundColor(new BaseColor(167, 107, 171));
			nutritionRecommendationTableHeaderCell.setBorderColor(new BaseColor(101, 97, 94));
			nutritionRecommendationTableHeaderCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
			nutritionRecommendationTableHeaderCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			nutritionRecommendationTableHeaderCell.setBorderWidth(1f);
			nutritionRecommendationTableHeaderCell.setFixedHeight(20);
			nutritionRecommendationTable.addCell(nutritionRecommendationTableHeaderCell);
		}

		PdfPCell nutritionRecommendationCell = new PdfPCell();
		nutritionRecommendationCell = new PdfPCell(new Phrase(FinalReport.getConditions(), fontofsecondpage));
		nutritionRecommendationCell.setBorderColor(new BaseColor(101, 97, 94));
		nutritionRecommendationCell.setBorderWidth(1f);
		nutritionRecommendationCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
		nutritionRecommendationCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
		nutritionRecommendationTable.addCell(nutritionRecommendationCell);
		nutritionRecommendationCell = new PdfPCell(
				new Phrase(FinalReport.getDietaryRecommendations(), fontofsecondpage));

		nutritionRecommendationCell.setBorderColor(new BaseColor(101, 97, 94));
		nutritionRecommendationCell.setBorderWidth(1f);
		nutritionRecommendationCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
		nutritionRecommendationCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
		nutritionRecommendationTable.addCell(nutritionRecommendationCell);
		nutritionRecommendationCell = new PdfPCell(
				new Phrase(FinalReport.getSkinCareBased(), fontofsecondpage));

		nutritionRecommendationCell.setBorderColor(new BaseColor(101, 97, 94));
		nutritionRecommendationCell.setBorderWidth(1f);
		nutritionRecommendationCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
		nutritionRecommendationCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
		nutritionRecommendationTable.addCell(nutritionRecommendationCell);
		nutritionRecommendationCell = new PdfPCell(
				new Phrase(FinalReport.getConditionConsultations(), fontofsecondpage));

		nutritionRecommendationCell.setBorderColor(new BaseColor(101, 97, 94));
		nutritionRecommendationCell.setBorderWidth(1f);
		nutritionRecommendationCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
		nutritionRecommendationCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
		nutritionRecommendationTable.addCell(nutritionRecommendationCell);

		document.add(nutritionRecommendationTable);
		document.add(new Paragraph("\n"));

		String generalSkincareTipsimg = "C:/Genetics_IMAGES/Summary/skin_general_recommendation.jpg";
		Image generalSkinCareTips = Image.getInstance(generalSkincareTipsimg);
		generalSkinCareTips.scaleToFit(450, 182);
		document.add(generalSkinCareTips);

		Paragraph generalSkinCareTipsHeading = new Paragraph("General Skincare Tips : ", fontoftableboldheader);
		generalSkinCareTipsHeading.setAlignment(Element.ALIGN_LEFT);
		generalSkinCareTipsHeading.setSpacingAfter(2);
		generalSkinCareTipsHeading.setSpacingBefore(10);
		generalSkinCareTipsHeading.setAlignment(Element.ALIGN_JUSTIFIED);
		document.add(generalSkinCareTipsHeading);
		Paragraph paragraphGeneralSkinCareTips = new Paragraph(FinalReport.getGeneralSkincareTips(), fontofsecondpage);
		paragraphGeneralSkinCareTips.setAlignment(Element.ALIGN_LEFT);
		paragraphGeneralSkinCareTips.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraphGeneralSkinCareTips.setSpacingAfter(15);
		paragraphGeneralSkinCareTips.setSpacingBefore(10);
		document.add(paragraphGeneralSkinCareTips);

		Paragraph integratedActionPlanHeading = new Paragraph("Integrated Action Plan : ", fontoftableboldheader);
		integratedActionPlanHeading.setAlignment(Element.ALIGN_LEFT);
		integratedActionPlanHeading.setSpacingAfter(2);
		integratedActionPlanHeading.setSpacingBefore(10);
		integratedActionPlanHeading.setAlignment(Element.ALIGN_JUSTIFIED);
		document.add(integratedActionPlanHeading);
		Paragraph paragraphIntegratedActionPlan = new Paragraph(FinalReport.getIntegratedActionPlanForRiskConditions(),
				fontofsecondpage);
		paragraphIntegratedActionPlan.setAlignment(Element.ALIGN_LEFT);
		paragraphIntegratedActionPlan.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraphIntegratedActionPlan.setSpacingAfter(15);
		paragraphIntegratedActionPlan.setSpacingBefore(10);
		document.add(paragraphIntegratedActionPlan);
		Paragraph additionalRemarkHeading = new Paragraph("Additional Remarks : ", fontoftableboldheader);
		additionalRemarkHeading.setAlignment(Element.ALIGN_LEFT);
		additionalRemarkHeading.setSpacingAfter(2);
		additionalRemarkHeading.setSpacingBefore(10);
		additionalRemarkHeading.setAlignment(Element.ALIGN_JUSTIFIED);
		document.add(additionalRemarkHeading);
		Paragraph paragraph_Addtional_remarks = new Paragraph(FinalReport.getAdditionalRemarks(), fontofsecondpage);
		paragraph_Addtional_remarks.setAlignment(Element.ALIGN_LEFT);
		paragraph_Addtional_remarks.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph_Addtional_remarks.setSpacingAfter(15);
		paragraph_Addtional_remarks.setSpacingBefore(10);
		document.add(paragraph_Addtional_remarks);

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
		Paragraph discliamerpara = new Paragraph(
				"These tests screen for select clinically relevant genetic variations in human genomic DNA to assess genetic risk or predisposition to various diseases and/or traits. These tests may require further confirmatory tests and advice of a qualified medical practitioner before any action is taken and Indus shall not be responsible for the same. Genetic risks are merely indicators of the genetic condition of the individual. If data indicates no substantial genetic risk for a particular disease or condition, it does not imply complete protection of that individual from that particular disease. Similarly, if data indicates a substantial genetic risk for a particular disease or condition, it does not imply certainty to develop the disease or condition. The likelihood of an individual developing a particular health condition is substantially dependent on his/her lifestyle and other factors. Genetics is only part of the picture of any individual's state of being. Also, the understanding of genetic information is rapidly evolving and at any given time Indus can only comprehend part of the picture of the role of genetics, and only a trained physician or other health care provider can assess current state of health or disease, taking into account all the factors.  Further, Indus services are largely dependent on the assistance provided by Indus partners depending upon their expertise in the relevant areas which shall cause certain variations in the Test results. Indus shall not be responsible for such variations or for the loss of your Samples or any information, due to malfunction or destruction of data servers or other catastrophic events beyond our control. The individual taking the test shall continue seeking any advice or treatment that he/she has been availing from any other qualified healthcare provider or qualified medical practitioner for any previously diagnosed ailments or disease. No part of Indus Services including but not limited to the reports, instructions call, genetic counselling call are intended as a substitute for, nor does it replace, professional medical advice, diagnosis, or treatment. To the maximum extent permitted by applicable law, the services of Indus are provided without warranties of any kind, whether express or implied, including, but not limited to, implied warranties of merchantability, fitness for a purpose, or non-infringement.",
				calibrifonttablelight);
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

		String lastimg = "C:/Genetics_IMAGES/Summary/Skin_Last_Page.jpg";
		Image thanksimg = Image.getInstance(lastimg);
		thanksimg.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
		thanksimg.setAbsolutePosition(0, 0);
		document.add(thanksimg);

		document.close();

	}
}
