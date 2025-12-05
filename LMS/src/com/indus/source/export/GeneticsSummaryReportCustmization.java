package com.indus.source.export;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.text.WordUtils;
import org.springframework.security.core.context.SecurityContextHolder;

import com.indus.source.form.GeneSummaryReportPojo;
import com.indus.security.CRMUser;
import com.indus.source.form.GeneReportDataPojo;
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
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

public class GeneticsSummaryReportCustmization extends AbstractITextPdfView {
	Font fontoftable = new Font(FontFamily.HELVETICA, 9.0f, Font.NORMAL, BaseColor.BLACK);
	Font fontofsecondpage = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED,
			11);
	Font termsfont = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 7);
	Font fontoftableboldheader = new Font(FontFamily.HELVETICA, 11.0f, Font.BOLD, BaseColor.BLACK);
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

	@SuppressWarnings("unchecked")
	@Override
	protected void buildPdfDocument(Map<String, Object> model, Document document, PdfWriter writer,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		List<GeneSummaryReportPojo> FinalReport = (List<GeneSummaryReportPojo>) model.get("SummaryData");
		String PrintStatus = "inactive";
		if (FinalReport == null) {
			PrintStatus = "active";
			FinalReport = (List<GeneSummaryReportPojo>) model.get("SummaryDataprintable");
		}
		
	/*	String brand = (String) model.get("brand");
		if (brand == null || brand.trim().isEmpty()) {
		    brand = "Indus"; // fallback default
		}
		document.open();
		String IMG1;
		String version_type = null;
		version_type = FinalReport.get(0).getReport_version();
		if (version_type.equalsIgnoreCase("v2.3")) {
			IMG1 = "C:/Genetics_IMAGES/Summary/Dna_Wellness_Summary.jpg";
		} else {
			IMG1 = "C:/Genetics_IMAGES/Summary/Dna_First_Page.jpg";
		}
		Image img1 = Image.getInstance(IMG1);
		img1.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
		img1.setAbsolutePosition(0, 5);
		document.add(img1);*/
		
		String brand = (String) model.get("brand");
		System.out.println("Brand Name="+brand);
		if (brand == null || brand.trim().isEmpty()) {
		    brand = "Indus"; // fallback default
		}

		document.open();

		String version_type = null;
		version_type = FinalReport.get(0).getReport_version();

		String IMG1;

		// Choose image based on version and brand
		if (version_type != null && version_type.equalsIgnoreCase("v2.3")) {
		    switch (brand.toLowerCase()) {
		        case "gsi":
		            IMG1 = "C:/Genetics_IMAGES/Summary/GSI_Wellness_Summary.jpg";
		            break;
		        case "novo":
		            IMG1 = "C:/Genetics_IMAGES/Summary/NOVO_Wellness_Summary.jpg";
		            break;
		        case "avisa":
		            IMG1 = "C:/Genetics_IMAGES/Summary/AVISA_Wellness_Summary.jpg";
		            break;
		        default:
		            IMG1 = "C:/Genetics_IMAGES/Summary/Dna_Wellness_Summary.jpg";
		            break;
		    }
		} else {
		    switch (brand.toLowerCase()) {
		        case "gsi":
		            IMG1 = "C:/Genetics_IMAGES/Summary/Dna_GSI_First_Page.jpg";
		            break;
		        case "novo":
		            IMG1 = "C:/Genetics_IMAGES/Summary/Dna_NOVO_First_Page.jpg";
		            break;
		        case "avisa":
		            IMG1 = "C:/Genetics_IMAGES/Summary/Dna_AVISA_First_Page.jpg";
		            break;
		        default:
		            IMG1 = "C:/Genetics_IMAGES/Summary/Dna_First_Page.jpg";
		            break;
		    }
		}

		// Add the selected image
		Image img1 = Image.getInstance(IMG1);
		img1.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
		img1.setAbsolutePosition(0, 5);
		document.add(img1);

		
		
		String name_of_cust = null;
		String age_of_cust = null;
		String gender_of_cust = null;
		String bene_id_of_cust = null;
		String created_by = null;
		String examine_by = null;
		name_of_cust = FinalReport.get(0).getName();
		age_of_cust = Integer.toString(FinalReport.get(0).getAge());
		gender_of_cust = FinalReport.get(0).getGender();
		bene_id_of_cust = FinalReport.get(0).getBeneficary_id();
		String Significant_clinical_history = FinalReport.get(0).getSignificant_clinical_history();
		String Nutrition_and_fitness_old = FinalReport.get(0).getNutrition_and_fitness();
		String Addtional_remarks = FinalReport.get(0).getAddtional_remarks();
		created_by = FinalReport.get(0).getCreated_by();
		version_type = FinalReport.get(0).getReport_version();
		String Nutrition_and_fitness_add = FinalReport.get(0).getNutrition_and_fitness_add();
		String Nutrition_and_fitness;
		if (Nutrition_and_fitness_add != null) {
			Nutrition_and_fitness = Nutrition_and_fitness_old.concat("\n").concat(Nutrition_and_fitness_add);
		} else {
			Nutrition_and_fitness = Nutrition_and_fitness_old;
		}
		if (FinalReport.get(0).getExamine_by() != null) {
			examine_by = FinalReport.get(0).getExamine_by();
		} else {
			examine_by = "not_examine";
		}
		if (PrintStatus.equalsIgnoreCase("active")) {
			document.setMargins(45f, 45f, 25f, 25f);
			document.newPage();
			Paragraph blanpage = new Paragraph("-", calibrifonttablelightsmall);
			document.add(blanpage);
		}
		document.setMargins(45f, 45f, 25f, 25f);
		document.newPage();
		String personal_details = "C:/Genetics_IMAGES/Summary/personal_details.jpg";
		Image personal_details_img = Image.getInstance(personal_details);
		personal_details_img.scaleToFit(450, 182);
		document.add(personal_details_img);
		document.add(new Paragraph("\n"));
		Date date = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		PdfPTable Infotable = new PdfPTable(2);
		Infotable.setTotalWidth(100);
		Infotable.getDefaultCell().setHorizontalAlignment(Element.ALIGN_LEFT);
		Infotable.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
		Infotable.setSplitLate(false);
		PdfPCell infocell;

		Paragraph name = new Paragraph("Name:", fontoftable);
		infocell = new PdfPCell(name);
		infocell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(infocell);
		Paragraph nameval = new Paragraph(WordUtils.capitalizeFully(name_of_cust), fontoftable);
		infocell = new PdfPCell(nameval);
		infocell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(infocell);

		Paragraph age = new Paragraph("Age:", fontoftable);
		age.setIndentationLeft(30);
		infocell = new PdfPCell(age);
		infocell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(infocell);
		Paragraph ageval = new Paragraph(age_of_cust, fontoftable);
		infocell = new PdfPCell(ageval);
		infocell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(infocell);

		Paragraph gender = new Paragraph("Gender:", fontoftable);
		infocell = new PdfPCell(gender);
		infocell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(infocell);
		Paragraph genderval = new Paragraph(gender_of_cust, fontoftable);
		infocell = new PdfPCell(genderval);
		infocell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(infocell);

		Paragraph benf = new Paragraph("Beneficiary ID:", fontoftable);
		infocell = new PdfPCell(benf);
		infocell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(infocell);
		Paragraph barval = new Paragraph(bene_id_of_cust, fontoftable);
		infocell = new PdfPCell(barval);
		infocell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(infocell);

		Paragraph dates = new Paragraph("Date:", fontoftable);
		infocell = new PdfPCell(dates);
		infocell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(infocell);
		Paragraph datesval = new Paragraph(formatter.format(date), fontoftable);
		infocell = new PdfPCell(datesval);
		infocell.setBorder(PdfPCell.NO_BORDER);
		Infotable.addCell(infocell);

		Paragraph p = new Paragraph();
		p.add(Infotable);
		p.setIndentationLeft(-40);
		document.add(p);
		String Significant_clinical_history_imgstr = "C:/Genetics_IMAGES/Summary/Significant_clinical_history.jpg";
		Image Significant_clinical_history_img = Image.getInstance(Significant_clinical_history_imgstr);
		Significant_clinical_history_img.scaleToFit(450, 182);
		document.add(Significant_clinical_history_img);
		Paragraph paragraph_Significant_clinical_history = new Paragraph(Significant_clinical_history,
				fontofsecondpage);
		paragraph_Significant_clinical_history.setAlignment(Element.ALIGN_LEFT);
		paragraph_Significant_clinical_history.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph_Significant_clinical_history.setIndentationLeft(10);
		paragraph_Significant_clinical_history.setSpacingBefore(5);
		paragraph_Significant_clinical_history.setSpacingAfter(10);
		document.add(paragraph_Significant_clinical_history);
		String family_history_imgstr = "C:/Genetics_IMAGES/Summary/family_history.jpg";
		Image family_history_img = Image.getInstance(family_history_imgstr);
		family_history_img.scaleToFit(450, 182);
		document.add(family_history_img);
		document.add(new Paragraph("\n"));
		PdfPTable family_history = new PdfPTable(3);
		family_history.setWidths(new int[] { 1, 2, 1 });
		family_history.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		family_history.getDefaultCell().setBorderColor(BaseColor.BLACK);
		family_history.setHeaderRows(1);
		family_history.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		family_history.getDefaultCell().setBorderWidth(0f);
		family_history.getDefaultCell().setFixedHeight(55);
		family_history.setWidthPercentage(100);
		String[] faimlyheader = new String[] { "Relation", "Disease", "Age at Diagnosis" };
		family_history.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		family_history.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
		family_history.setSplitLate(false);
		for (String columnHeaderfamily_history : faimlyheader) {
			PdfPCell family_historyheaderCell = new PdfPCell();
			family_historyheaderCell = new PdfPCell(new Phrase(columnHeaderfamily_history, fontoftableboldheader));
			family_historyheaderCell.setBackgroundColor(new BaseColor(155, 178, 59));
			family_historyheaderCell.setBorderColor(new BaseColor(101, 97, 94));
			family_historyheaderCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
			family_historyheaderCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			family_historyheaderCell.setBorderWidth(1f);
			family_historyheaderCell.setFixedHeight(20);
			family_history.addCell(family_historyheaderCell);
		}
		HashSet<String> setrelcval = new HashSet<String>();
		for (GeneSummaryReportPojo sumaaryobject : FinalReport) {
			if (sumaaryobject.getRelation() != null && sumaaryobject.getDiseaselist() != null
					&& Integer.toString(sumaaryobject.getAge_of_relative()) != null
					&& !sumaaryobject.getRelation().equalsIgnoreCase("No significant family history")) {
				setrelcval.add(sumaaryobject.getRelation());
			}
		}
		String agevalue;
		if (setrelcval.size() != 0 && !setrelcval.contains("No significant family history")) {
			for (String rel : setrelcval) {
				final StringBuilder appenddisesaelist = new StringBuilder();
				final StringBuilder appendagelist = new StringBuilder();
				for (GeneSummaryReportPojo sumaaryobject : FinalReport) {
					if (sumaaryobject.getRelation() != null && sumaaryobject.getDiseaselist() != null
							&& Integer.toString(sumaaryobject.getAge_of_relative()) != null) {
						if (rel.equalsIgnoreCase(sumaaryobject.getRelation())) {
							appenddisesaelist.append(sumaaryobject.getDiseaselist() + "\n\n");
							if (sumaaryobject.getAge_of_relative() == 0) {
								agevalue = "Not known";
							} else {
								agevalue = sumaaryobject.getAge_of_relative().toString();
							}
							appendagelist.append(agevalue + "\n\n");
						}
					}
				}
				String disesaelist = appenddisesaelist.toString();
				String agelist = appendagelist.toString();
				PdfPCell family_gene_cell = new PdfPCell();
				family_gene_cell = new PdfPCell(new Phrase(rel, calibriregulartableoutcome));
				family_gene_cell.setBorderColor(new BaseColor(101, 97, 94));
				family_gene_cell.setBorderWidth(1f);
				family_gene_cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				family_gene_cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				family_history.addCell(family_gene_cell);
				family_gene_cell = new PdfPCell(new Phrase(disesaelist, calibriregulartableoutcome));

				family_gene_cell.setBorderColor(new BaseColor(101, 97, 94));
				family_gene_cell.setBorderWidth(1f);
				family_gene_cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				family_gene_cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				family_history.addCell(family_gene_cell);
				family_gene_cell = new PdfPCell(new Phrase(agelist, calibriregulartableoutcome));

				family_gene_cell.setBorderColor(new BaseColor(101, 97, 94));
				family_gene_cell.setBorderWidth(1f);
				family_gene_cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				family_gene_cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				family_history.addCell(family_gene_cell);
			}
			document.add(family_history);
			Paragraph terms = new Paragraph("* Age is in years", termsfont);
			terms.setAlignment(Element.ALIGN_LEFT);
			terms.setAlignment(Element.ALIGN_JUSTIFIED);
			document.add(terms);
		} else {
			Paragraph paragraph = new Paragraph("No significant family history", fontofsecondpage);
			paragraph.setAlignment(Element.ALIGN_LEFT);
			paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
			document.add(paragraph);
		}
		if (version_type.equalsIgnoreCase("v1")) {
			document.setMargins(45f, 45f, 25f, 25f);
			document.newPage();
			String counseling_summary_high_imgstr = "C:/Genetics_IMAGES/Summary/counseling_summary_high.jpg";
			Image counseling_summary_high_img = Image.getInstance(counseling_summary_high_imgstr);
			counseling_summary_high_img.scaleToFit(450, 182);
			document.add(counseling_summary_high_img);
			document.add(new Paragraph("\n"));
			PdfPTable high_risk_disease = new PdfPTable(3);
			high_risk_disease.setWidths(new int[] { 2, 3, 3 });
			high_risk_disease.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			high_risk_disease.getDefaultCell().setBorderColor(BaseColor.BLACK);
			high_risk_disease.setHeaderRows(1);
			high_risk_disease.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
			high_risk_disease.getDefaultCell().setBorderWidth(0f);
			high_risk_disease.getDefaultCell().setFixedHeight(55);
			high_risk_disease.setWidthPercentage(100);
			String[] high_risk_disease_header = new String[] { "Disease", "Associated Factors", "Recommended Tests" };
			high_risk_disease.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
			high_risk_disease.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
			high_risk_disease.setSplitLate(false);
			for (String columnHeaderhigh_risk_disease : high_risk_disease_header) {
				PdfPCell high_risk_diseaseheaderCell = new PdfPCell();
				high_risk_diseaseheaderCell = new PdfPCell(
						new Phrase(columnHeaderhigh_risk_disease, fontoftableboldheader));
				high_risk_diseaseheaderCell.setBackgroundColor(new BaseColor(214, 208, 86));
				high_risk_diseaseheaderCell.setBorderColor(new BaseColor(101, 97, 94));
				high_risk_diseaseheaderCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				high_risk_diseaseheaderCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				high_risk_diseaseheaderCell.setBorderWidth(1f);
				high_risk_diseaseheaderCell.setFixedHeight(55);
				high_risk_disease.addCell(high_risk_diseaseheaderCell);
			}
			for (GeneSummaryReportPojo sumaaryobject : FinalReport) {
				if (sumaaryobject.getDisease() != null && sumaaryobject.getAssociated_risk_factors() != null
						&& sumaaryobject.getSurvelliance_strategey() != null
						&& sumaaryobject.getRisk_level().equalsIgnoreCase("High Risk")) {
					PdfPCell high_risk_disease_gene_cell = new PdfPCell();
					high_risk_disease_gene_cell = new PdfPCell(
							new Phrase(sumaaryobject.getDisease(), calibriregulartableoutcome));
					high_risk_disease_gene_cell.setBorderColor(new BaseColor(101, 97, 94));
					high_risk_disease_gene_cell.setBorderWidth(1f);
					high_risk_disease_gene_cell.setFixedHeight(55);
					high_risk_disease.addCell(high_risk_disease_gene_cell);
					high_risk_disease_gene_cell = new PdfPCell(
							new Phrase(sumaaryobject.getAssociated_risk_factors(), calibriregulartableoutcome));
					high_risk_disease_gene_cell.setBorderColor(new BaseColor(101, 97, 94));
					high_risk_disease_gene_cell.setBorderWidth(1f);
					high_risk_disease_gene_cell.setFixedHeight(55);
					high_risk_disease.addCell(high_risk_disease_gene_cell);
					high_risk_disease_gene_cell = new PdfPCell(
							new Phrase(sumaaryobject.getSurvelliance_strategey(), calibriregulartableoutcome));
					high_risk_disease_gene_cell.setBorderColor(new BaseColor(101, 97, 94));
					high_risk_disease_gene_cell.setBorderWidth(1f);
					high_risk_disease_gene_cell.setFixedHeight(55);
					high_risk_disease.addCell(high_risk_disease_gene_cell);
				}
			}
			document.add(high_risk_disease);
		} else {
			document.setMargins(45f, 45f, 25f, 25f);
			document.newPage();
			PdfPTable high_risk_disease = new PdfPTable(3);
			high_risk_disease.setWidths(new int[] { 2, 3, 3 });
			high_risk_disease.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			high_risk_disease.getDefaultCell().setBorderColor(BaseColor.BLACK);
			high_risk_disease.setHeaderRows(1);
			high_risk_disease.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
			high_risk_disease.getDefaultCell().setBorderWidth(0f);
			high_risk_disease.getDefaultCell().setFixedHeight(55);
			high_risk_disease.setWidthPercentage(100);
			String[] high_risk_disease_header = new String[] { "img", "Disease", "Associated Factors",
					"Recommended Tests" };
			high_risk_disease.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
			high_risk_disease.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
			high_risk_disease.setHeaderRows(2);
			high_risk_disease.setSplitLate(false);
			for (String columnHeaderhigh_risk_disease : high_risk_disease_header) {

				if (columnHeaderhigh_risk_disease.equalsIgnoreCase("img")) {
					PdfPCell high_risk_diseaseheaderimg = new PdfPCell();
					Paragraph headerimg = new Paragraph();
					String counseling_summary_high_imgstr = "C:/Genetics_IMAGES/Summary/counseling_summary_high 2.0.jpg";
					Image counseling_summary_high_img = Image.getInstance(counseling_summary_high_imgstr);
					counseling_summary_high_img.scaleToFit(450, 182);
					headerimg.add(new Chunk(counseling_summary_high_img, 0, 0, true));
					headerimg.add(counseling_summary_high_img);
					high_risk_diseaseheaderimg.addElement(headerimg);
					high_risk_diseaseheaderimg.setColspan(3);
					high_risk_diseaseheaderimg.setFixedHeight(65);
					high_risk_diseaseheaderimg.setBorder(PdfPCell.NO_BORDER);
					high_risk_disease.addCell(high_risk_diseaseheaderimg);

				} else {
					PdfPCell high_risk_diseaseheaderCell = new PdfPCell();
					high_risk_diseaseheaderCell = new PdfPCell(
							new Phrase(columnHeaderhigh_risk_disease, fontoftableboldheader));
					high_risk_diseaseheaderCell.setBackgroundColor(new BaseColor(214, 208, 86));
					high_risk_diseaseheaderCell.setBorderColor(new BaseColor(101, 97, 94));
					high_risk_diseaseheaderCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
					high_risk_diseaseheaderCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					high_risk_diseaseheaderCell.setBorderWidth(1f);
					high_risk_diseaseheaderCell.setFixedHeight(55);
					high_risk_disease.addCell(high_risk_diseaseheaderCell);
				}
			}
			for (GeneSummaryReportPojo sumaaryobject : FinalReport) {
				if (sumaaryobject.getDisease() != null && sumaaryobject.getAssociated_risk_factors() != null
						&& sumaaryobject.getSurvelliance_strategey() != null
						&& sumaaryobject.getRisk_level().equalsIgnoreCase("High")
						&& !sumaaryobject.getDisease().equalsIgnoreCase("Susceptibility to COVID-19")) {
					PdfPCell high_risk_disease_gene_cell = new PdfPCell();
					high_risk_disease_gene_cell = new PdfPCell(
							new Phrase(sumaaryobject.getDisease(), calibriregulartableoutcome));
					high_risk_disease_gene_cell.setBorderColor(new BaseColor(101, 97, 94));
					high_risk_disease_gene_cell.setBorderWidth(1f);
					high_risk_disease_gene_cell.setFixedHeight(117);
					high_risk_disease.addCell(high_risk_disease_gene_cell);
					high_risk_disease_gene_cell = new PdfPCell(
							new Phrase(sumaaryobject.getAssociated_risk_factors(), calibriregulartableoutcome));
					high_risk_disease_gene_cell.setBorderColor(new BaseColor(101, 97, 94));
					high_risk_disease_gene_cell.setBorderWidth(1f);
					high_risk_disease_gene_cell.setFixedHeight(117);
					high_risk_disease.addCell(high_risk_disease_gene_cell);
					high_risk_disease_gene_cell = new PdfPCell(
							new Phrase(sumaaryobject.getSurvelliance_strategey(), calibriregulartableoutcome));
					high_risk_disease_gene_cell.setBorderColor(new BaseColor(101, 97, 94));
					high_risk_disease_gene_cell.setBorderWidth(1f);
					high_risk_disease_gene_cell.setFixedHeight(117);
					high_risk_disease.addCell(high_risk_disease_gene_cell);
				}
			}
			document.add(high_risk_disease);
		}
		if (version_type.equalsIgnoreCase("v1")) {
			document.setMargins(45f, 45f, 25f, 25f);
			document.newPage();
			String counseling_summary_medium_imgstr = "C:/Genetics_IMAGES/Summary/counseling_summary_medium.jpg";
			Image counseling_summary_medium_img = Image.getInstance(counseling_summary_medium_imgstr);
			counseling_summary_medium_img.scaleToFit(450, 282);
			document.add(counseling_summary_medium_img);
			document.add(new Paragraph("\n"));
			PdfPTable medium_risk_disease = new PdfPTable(3);
			medium_risk_disease.setWidths(new int[] { 2, 3, 3 });
			medium_risk_disease.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			medium_risk_disease.getDefaultCell().setBorderColor(BaseColor.BLACK);
			medium_risk_disease.setHeaderRows(1);
			medium_risk_disease.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
			medium_risk_disease.getDefaultCell().setBorderWidth(0f);
			medium_risk_disease.getDefaultCell().setFixedHeight(30);
			medium_risk_disease.setWidthPercentage(100);
			String[] medium_risk_disease_header = new String[] { "Disease", "Associated Factors", "Recommended Tests" };
			medium_risk_disease.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
			medium_risk_disease.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
			medium_risk_disease.setSplitLate(false);
			for (String columnHeadermedium_risk_disease : medium_risk_disease_header) {
				PdfPCell medium_risk_diseaseheaderCell = new PdfPCell();
				medium_risk_diseaseheaderCell = new PdfPCell(
						new Phrase(columnHeadermedium_risk_disease, fontoftableboldheader));
				medium_risk_diseaseheaderCell.setBackgroundColor(new BaseColor(214, 208, 86));
				medium_risk_diseaseheaderCell.setBorderColor(new BaseColor(101, 97, 94));
				medium_risk_diseaseheaderCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				medium_risk_diseaseheaderCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				medium_risk_diseaseheaderCell.setBorderWidth(1f);
				medium_risk_diseaseheaderCell.setFixedHeight(60);
				medium_risk_disease.addCell(medium_risk_diseaseheaderCell);
			}
			for (GeneSummaryReportPojo sumaaryobject : FinalReport) {
				if (sumaaryobject.getDisease() != null && sumaaryobject.getAssociated_risk_factors() != null
						&& sumaaryobject.getSurvelliance_strategey() != null
						&& sumaaryobject.getRisk_level().equalsIgnoreCase("Medium Risk")) {
					PdfPCell medium_risk_disease_gene_cell = new PdfPCell();
					medium_risk_disease_gene_cell = new PdfPCell(
							new Phrase(sumaaryobject.getDisease(), calibriregulartableoutcome));
					medium_risk_disease_gene_cell.setBorderColor(new BaseColor(101, 97, 94));
					medium_risk_disease_gene_cell.setBorderWidth(1f);
					medium_risk_disease_gene_cell.setFixedHeight(60);
					medium_risk_disease.addCell(medium_risk_disease_gene_cell);
					medium_risk_disease_gene_cell = new PdfPCell(
							new Phrase(sumaaryobject.getAssociated_risk_factors(), calibriregulartableoutcome));
					medium_risk_disease_gene_cell.setBorderColor(new BaseColor(101, 97, 94));
					medium_risk_disease_gene_cell.setBorderWidth(1f);
					medium_risk_disease_gene_cell.setFixedHeight(60);
					medium_risk_disease.addCell(medium_risk_disease_gene_cell);
					medium_risk_disease_gene_cell = new PdfPCell(
							new Phrase(sumaaryobject.getSurvelliance_strategey(), calibriregulartableoutcome));
					medium_risk_disease_gene_cell.setBorderColor(new BaseColor(101, 97, 94));
					medium_risk_disease_gene_cell.setBorderWidth(1f);
					medium_risk_disease_gene_cell.setFixedHeight(60);
					medium_risk_disease.addCell(medium_risk_disease_gene_cell);
				}
			}
			document.add(medium_risk_disease);
		}

		if (version_type.equalsIgnoreCase("v2.2")) {
			document.setMargins(45f, 45f, 25f, 25f);
			document.newPage();
			String counseling_summary_medium_imgstr = "C:/Genetics_IMAGES/Summary/counseling_summary_covid.jpg";
			Image counseling_summary_medium_img = Image.getInstance(counseling_summary_medium_imgstr);
			counseling_summary_medium_img.scaleToFit(450, 282);
			document.add(counseling_summary_medium_img);
			document.add(new Paragraph("\n"));
			PdfPTable covid_risk_disease = new PdfPTable(3);
			covid_risk_disease.setWidths(new int[] { 2, 3, 3 });
			covid_risk_disease.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			covid_risk_disease.getDefaultCell().setBorderColor(BaseColor.BLACK);
			covid_risk_disease.setHeaderRows(1);
			covid_risk_disease.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
			covid_risk_disease.getDefaultCell().setBorderWidth(0f);
			covid_risk_disease.getDefaultCell().setFixedHeight(30);
			covid_risk_disease.setWidthPercentage(100);
			String[] covid_risk_disease_header = new String[] { "COVID-19 Risk", "Possible Outcome", "Recommendation" };
			covid_risk_disease.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
			covid_risk_disease.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
			covid_risk_disease.setSplitLate(false);
			for (String columnHeadermedium_risk_disease : covid_risk_disease_header) {
				PdfPCell covid_risk_diseaseheaderCell = new PdfPCell();
				covid_risk_diseaseheaderCell = new PdfPCell(
						new Phrase(columnHeadermedium_risk_disease, fontoftableboldheader));
				covid_risk_diseaseheaderCell.setBackgroundColor(new BaseColor(214, 208, 86));
				covid_risk_diseaseheaderCell.setBorderColor(new BaseColor(101, 97, 94));
				covid_risk_diseaseheaderCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				covid_risk_diseaseheaderCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				covid_risk_diseaseheaderCell.setBorderWidth(1f);
				covid_risk_diseaseheaderCell.setFixedHeight(60);
				covid_risk_disease.addCell(covid_risk_diseaseheaderCell);
			}
			for (GeneSummaryReportPojo sumaaryobject : FinalReport) {
				if (sumaaryobject.getDisease() != null && sumaaryobject.getAssociated_risk_factors() != null
						&& sumaaryobject.getSurvelliance_strategey() != null
						&& sumaaryobject.getDisease().equalsIgnoreCase("Susceptibility to COVID-19")) {
					PdfPCell covid_risk_disease_gene_cell = new PdfPCell();
					covid_risk_disease_gene_cell = new PdfPCell(
							new Phrase(sumaaryobject.getDisease(), calibriregulartableoutcome));
					covid_risk_disease_gene_cell.setBorderColor(new BaseColor(101, 97, 94));
					covid_risk_disease_gene_cell.setBorderWidth(1f);
					covid_risk_disease_gene_cell.setFixedHeight(400);
					covid_risk_disease.addCell(covid_risk_disease_gene_cell);
					covid_risk_disease_gene_cell = new PdfPCell(
							new Phrase(sumaaryobject.getAssociated_risk_factors(), calibriregulartableoutcome));
					covid_risk_disease_gene_cell.setBorderColor(new BaseColor(101, 97, 94));
					covid_risk_disease_gene_cell.setBorderWidth(1f);
					covid_risk_disease_gene_cell.setFixedHeight(400);
					covid_risk_disease.addCell(covid_risk_disease_gene_cell);
					covid_risk_disease_gene_cell = new PdfPCell(
							new Phrase(sumaaryobject.getSurvelliance_strategey(), calibriregulartableoutcome));
					covid_risk_disease_gene_cell.setBorderColor(new BaseColor(101, 97, 94));
					covid_risk_disease_gene_cell.setBorderWidth(1f);
					covid_risk_disease_gene_cell.setFixedHeight(400);
					covid_risk_disease.addCell(covid_risk_disease_gene_cell);
				}
			}
			document.add(covid_risk_disease);
		}

		document.setMargins(45f, 45f, 25f, 25f);
		document.newPage();
		String Nutrition_and_fitness_imgstr = null;
		if (version_type.equalsIgnoreCase("v1")) {
			Nutrition_and_fitness_imgstr = "C:/Genetics_IMAGES/Summary/Counseling_summary_for_nutrition_and_fitness.jpg";
		} else {
			Nutrition_and_fitness_imgstr = "C:/Genetics_IMAGES/Summary/Counseling_summary_for_fitness 2.0.jpg";

		}
		Image Nutrition_and_fitness_img = Image.getInstance(Nutrition_and_fitness_imgstr);
		Nutrition_and_fitness_img.scaleToFit(450, 182);
		document.add(Nutrition_and_fitness_img);
		Paragraph paragraph_Nutrition_and_fitness = new Paragraph(Nutrition_and_fitness, fontofsecondpage);
		paragraph_Nutrition_and_fitness.setAlignment(Element.ALIGN_LEFT);
		paragraph_Nutrition_and_fitness.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph_Nutrition_and_fitness.setSpacingAfter(20);
		paragraph_Nutrition_and_fitness.setSpacingBefore(10);
		document.add(paragraph_Nutrition_and_fitness);
		String Addtional_remarks_imgstr = "C:/Genetics_IMAGES/Summary/Addtional_remarks.jpg";
		Image Addtional_remarks_img = Image.getInstance(Addtional_remarks_imgstr);
		Addtional_remarks_img.scaleToFit(450, 182);
		document.add(Addtional_remarks_img);
		Paragraph paragraph_Addtional_remarks = new Paragraph(Addtional_remarks, fontofsecondpage);
		paragraph_Addtional_remarks.setAlignment(Element.ALIGN_LEFT);
		paragraph_Addtional_remarks.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph_Addtional_remarks.setSpacingAfter(40);
		paragraph_Addtional_remarks.setSpacingBefore(10);
		document.add(paragraph_Addtional_remarks);
		CRMUser user = (CRMUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = user.getUsername();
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
		/*Paragraph discliamerpara = new Paragraph(
				"These tests screen for select clinically relevant genetic variations in human genomic DNA to assess genetic risk or predisposition to various diseases and/or traits. These tests may require further confirmatory tests and advice of a qualified medical practitioner before any action is taken and Indus shall not be responsible for the same. Genetic risks are merely indicators of the genetic condition of the individual. If data indicates no substantial genetic risk for a particular disease or condition, it does not imply complete protection of that individual from that particular disease. Similarly, if data indicates a substantial genetic risk for a particular disease or condition, it does not imply certainty to develop the disease or condition. The likelihood of an individual developing a particular health condition is substantially dependent on his/her lifestyle and other factors. Genetics is only part of the picture of any individual's state of being. Also, the understanding of genetic information is rapidly evolving and at any given time Indus can only comprehend part of the picture of the role of genetics, and only a trained physician or other health care provider can assess current state of health or disease, taking into account all the factors.  Further, Indus services are largely dependent on the assistance provided by Indus partners depending upon their expertise in the relevant areas which shall cause certain variations in the Test results. Indus shall not be responsible for such variations or for the loss of your Samples or any information, due to malfunction or destruction of data servers or other catastrophic events beyond our control. The individual taking the test shall continue seeking any advice or treatment that he/she has been availing from any other qualified healthcare provider or qualified medical practitioner for any previously diagnosed ailments or disease. No part of Indus Services including but not limited to the reports, instructions call, genetic counselling call are intended as a substitute for, nor does it replace, professional medical advice, diagnosis, or treatment. To the maximum extent permitted by applicable law, the services of Indus are provided without warranties of any kind, whether express or implied, including, but not limited to, implied warranties of merchantability, fitness for a purpose, or non-infringement.",
				calibrifonttablelight);
		discliamerpara.setAlignment(Element.ALIGN_LEFT);
		discliamerpara.setSpacingAfter(10);
		discliamerpara.setAlignment(Element.ALIGN_JUSTIFIED);
		document.add(discliamerpara);*/
		String disclaimerText = "These tests screen for select clinically relevant genetic variations in human genomic DNA to assess genetic risk or predisposition to various diseases and/or traits. These tests may require further confirmatory tests and advice of a qualified medical practitioner before any action is taken and Indus shall not be responsible for the same. Genetic risks are merely indicators of the genetic condition of the individual. If data indicates no substantial genetic risk for a particular disease or condition, it does not imply complete protection of that individual from that particular disease. Similarly, if data indicates a substantial genetic risk for a particular disease or condition, it does not imply certainty to develop the disease or condition. The likelihood of an individual developing a particular health condition is substantially dependent on his/her lifestyle and other factors. Genetics is only part of the picture of any individual's state of being. Also, the understanding of genetic information is rapidly evolving and at any given time Indus can only comprehend part of the picture of the role of genetics, and only a trained physician or other health care provider can assess current state of health or disease, taking into account all the factors. Further, Indus services are largely dependent on the assistance provided by Indus partners depending upon their expertise in the relevant areas which shall cause certain variations in the Test results. Indus shall not be responsible for such variations or for the loss of your Samples or any information, due to malfunction or destruction of data servers or other catastrophic events beyond our control. The individual taking the test shall continue seeking any advice or treatment that he/she has been availing from any other qualified healthcare provider or qualified medical practitioner for any previously diagnosed ailments or disease. No part of Indus Services including but not limited to the reports, instructions call, genetic counselling call are intended as a substitute for, nor does it replace, professional medical advice, diagnosis, or treatment. To the maximum extent permitted by applicable law, the services of Indus are provided without warranties of any kind, whether express or implied, including, but not limited to, implied warranties of merchantability, fitness for a purpose, or non-infringement.";

		// Replace all whole-word instances of "Indus" with the brand name
		disclaimerText = disclaimerText.replaceAll("\\bIndus\\b", brand);

		// Create the paragraph using the updated text
		Paragraph disclaimerPara = new Paragraph(disclaimerText, calibrifonttablelight);
		disclaimerPara.setAlignment(Element.ALIGN_JUSTIFIED);
		disclaimerPara.setSpacingAfter(10);

		// Add the paragraph to the document
		document.add(disclaimerPara);

		if (PrintStatus.equalsIgnoreCase("active")) {
			document.setMargins(45f, 45f, 25f, 25f);
			document.newPage();
			Paragraph blanpage = new Paragraph("-", calibrifonttablelightsmall);
			document.add(blanpage);
		}
		document.newPage();
		document.setMargins(45f, 45f, 20f, 18f);

		/*String lastimg = "C:/Genetics_IMAGES/Summary/Dna_Last_Page.jpg";
		Image thanksimg = Image.getInstance(lastimg);
		thanksimg.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
		thanksimg.setAbsolutePosition(0, 0);
		document.add(thanksimg);
		document.close();*/
		
		
		String lastimg;

		// Choose last page image based on brand
		switch (brand.toLowerCase()) {
		    case "gsi":
		        lastimg = "C:/Genetics_IMAGES/Summary/Dna_GSI_Last_Page.jpg";
		        break;
		    case "novo":
		        lastimg = "C:/Genetics_IMAGES/Summary/Dna_NOVO_Last_Page.jpg";
		        break;
		    case "avisa":
		        lastimg = "C:/Genetics_IMAGES/Summary/Dna_AVISA_Last_Page.jpg";
		        break;
		    default:
		        lastimg = "C:/Genetics_IMAGES/Summary/Dna_Last_Page.jpg"; // fallback
		        break;
		}

		// Optional: create a new page before the last page image
		document.newPage();

		Image thanksimg = Image.getInstance(lastimg);
		thanksimg.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
		thanksimg.setAbsolutePosition(0, 0);
		document.add(thanksimg);

		document.close();
		document.close();
	}

}
