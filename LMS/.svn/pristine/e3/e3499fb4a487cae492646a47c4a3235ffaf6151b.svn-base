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
public class CronBulkProcessMarathiV2 extends AbstractITextPdfView implements PdfPCellEvent {
	@Autowired
	private GeneticService geneticService;
	String your_risk_img = null;
	File fileval;

	//@Scheduled(cron = "0 55 19 ? * *")
	public void ScheduledBulkProvessing() {
		// System.out.println("report bulk");

		List<GeneReportDataPojo> ReportData = geneticService.getAllBarcodeDataForBulkReport("v2", "Marathi");
		for (GeneReportDataPojo barcodelistobj : ReportData) {
			// System.out.println("barcodes" + barcodelistobj.getBARCODE());
			String barcodeno = barcodelistobj.getBARCODE();

			if (barcodelistobj.getBARCODE() != null && barcodelistobj.getSTATUS() != null) {
				List<GeneReportDataPojo> ListOfGeneReportDataPojo = geneticService.getListOfGeneReportData(barcodeno,
						"Marathi", barcodelistobj.getREPORT_VERSION());
				List<GeneReportDataPojo> ListOfGeneNutriReportDataPojo = geneticService
						.getListOfGenNutriReportData(barcodeno, "Marathi", barcodelistobj.getREPORT_VERSION());
				@SuppressWarnings({ "unchecked", "rawtypes" })
				List<GeneReportDataPojo> SemiFinalReport = new ArrayList(ListOfGeneReportDataPojo);
				SemiFinalReport.addAll(ListOfGeneNutriReportDataPojo);
				Collections.sort(SemiFinalReport, new GeneReportDataPojoComparatoer());
				List<GeneReportDataPojo> patientDatalist = (List<GeneReportDataPojo>) SemiFinalReport;
				List<GeneReportDataPojo> FoodSources = geneticService.getListOfFoodSourcesData("Marathi", "v2");
				List<GeneReportDataPojo> Glossary = geneticService.getListOfListOfGlossary("Marathi", "v2");
				List<GeneReportDataPojo> HindiRef = geneticService.getListOfHindiRef("Marathi", "v2");
				Map<String, List<GeneReportDataPojo>> version2data = new HashMap<String, List<GeneReportDataPojo>>();
				version2data.put("dynamicdata", patientDatalist);
				version2data.put("foodsource", FoodSources);
				version2data.put("glossary", Glossary);
				version2data.put("hindiRef", HindiRef);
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
					Font calibrifonttablelight = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 9);
					Font fontoftable = new Font(FontFamily.HELVETICA, 9f, Font.NORMAL, BaseColor.BLACK);
					Font fontoftable_small = new Font(FontFamily.HELVETICA, 7f, Font.NORMAL, BaseColor.BLACK);
					Font fontofsecondpage = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H,
							BaseFont.EMBEDDED, 10);
					Font result = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf", BaseFont.IDENTITY_H,
							BaseFont.EMBEDDED, 13);
					Font calibriregulartableoutcome = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 10);
					Font krutidev_reg = FontFactory.getFont("C:/Windows/Fonts/Kruti_Dev_100__Bold.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 10, 0, BaseColor.BLACK);
					Font fontofsecondpagebold = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 10);
					Font krutidev_reg_dis = FontFactory.getFont("C:/Windows/Fonts/K010.TTF", BaseFont.IDENTITY_H,
							BaseFont.EMBEDDED, 9);
					Font krutidev_reg_big = FontFactory.getFont("C:/Windows/Fonts/K010.TTF", BaseFont.IDENTITY_H,
							BaseFont.EMBEDDED, 9);
					Font krutidev_reg_medium = FontFactory.getFont("C:/Windows/Fonts/Kruti_Dev_100__Bold.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 11);
					Font krutidev_reg_header = FontFactory.getFont("C:/Windows/Fonts/Krutidev_060_bold.TTF",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 25);
					Font krutidev_bold_WHITE = FontFactory.getFont("C:/Windows/Fonts/Krutidev_060_bold.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 25, 0, BaseColor.WHITE);
					Font krutidev__small = FontFactory.getFont("C:/Windows/Fonts/Kruti Dev 501 Bold.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 12, 0, BaseColor.BLACK);
					Font krutidev_bold_BLACK = FontFactory.getFont("C:/Windows/Fonts/Kruti Dev 501 Bold.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 15, 0, BaseColor.BLACK);
					Font krutidev_bold_header = FontFactory.getFont("C:/Windows/Fonts/Kruti_Dev_100__Bold.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 15, 0, BaseColor.BLACK);
					Font krutidev_bold_title_black = FontFactory.getFont("C:/Windows/Fonts/K010.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 20, 0, BaseColor.BLACK);
					Font krutidev_bold_title_white = FontFactory.getFont("C:/Windows/Fonts/K010.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 20, 0, BaseColor.WHITE);
					Font krutidev_reg_bold = FontFactory.getFont("C:/Windows/Fonts/K010.ttf", BaseFont.IDENTITY_H,
							BaseFont.EMBEDDED, 13);
					Font fontofsecondpageRed = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf", BaseFont.IDENTITY_H,
							BaseFont.EMBEDDED, 10, 0, new BaseColor(243, 67, 54));
					Font fontofsecondpageGreen = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 10, 0, new BaseColor(0, 168, 89));
					Font fontofsecondpageGray = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 10, 0, new BaseColor(77, 77, 77));
					Font fontofsecondpageOrange = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 10, 0, new BaseColor(245, 134, 52));

					Font resultRed = FontFactory.getFont("C:/Windows/Fonts/Kruti_Dev_100__Bold.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 15, 0, new BaseColor(243, 67, 54));
					Font resultOrange = FontFactory.getFont("C:/Windows/Fonts/Kruti_Dev_100__Bold.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 15, 0, new BaseColor(245, 134, 52));
					Font resultGreen = FontFactory.getFont("C:/Windows/Fonts/Kruti_Dev_100__Bold.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 15, 0, new BaseColor(0, 168, 89));
					Font resultGray = FontFactory.getFont("C:/Windows/Fonts/Kruti_Dev_100__Bold.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 15, 0, new BaseColor(77, 77, 77));
					Font krutidev_bold_header_sub = FontFactory.getFont("C:/Windows/Fonts/Kruti_Dev_100__Bold.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 11, 0, BaseColor.BLACK);
					Font fontofsecondpageRedkruti = FontFactory.getFont("C:/Windows/Fonts/K010.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 11, 0, new BaseColor(243, 67, 54));
					Font fontofsecondpageGreenkruti = FontFactory.getFont("C:/Windows/Fonts/K010.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 11, 0, new BaseColor(0, 168, 89));
					Font fontofsecondpageGraykruti = FontFactory.getFont("C:/Windows/Fonts/K010.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 11, 0, new BaseColor(77, 77, 77));
					Font fontofsecondpageOrangekruti = FontFactory.getFont("C:/Windows/Fonts/K010.ttf",
							BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 11, 0, new BaseColor(245, 134, 52));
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
					SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
					LineSeparator separator = new LineSeparator();
					separator.setPercentage(98);
					separator.setLineColor(BaseColor.LIGHT_GRAY);
					String IMG1 = "C:/Genetics_IMAGES/v2 Marathi/first_page.jpg";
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
					Paragraph name = new Paragraph("uko%", krutidev_reg_big);
					cell = new PdfPCell(name);
					cell.setBorder(PdfPCell.NO_BORDER);
					Infotable.addCell(cell);
					Paragraph nameval = new Paragraph(
							WordUtils.capitalizeFully(patientDatalist.get(0).getNAME().trim()), fontoftable);
					cell = new PdfPCell(nameval);
					cell.setBorder(PdfPCell.NO_BORDER);
					Infotable.addCell(cell);
					Paragraph age = new Paragraph("o;%", krutidev_reg_big);
					cell = new PdfPCell(age);
					cell.setBorder(PdfPCell.NO_BORDER);
					Infotable.addCell(cell);
					Paragraph ageval = new Paragraph(patientDatalist.get(0).getAGE(), fontoftable);
					cell = new PdfPCell(ageval);
					cell.setBorder(PdfPCell.NO_BORDER);
					Infotable.addCell(cell);
					Paragraph gender = new Paragraph("fyax%", krutidev_reg_big);
					cell = new PdfPCell(gender);
					cell.setBorder(PdfPCell.NO_BORDER);
					Infotable.addCell(cell);
					Paragraph genderval = new Paragraph(patientDatalist.get(0).getGENDER(), fontoftable);
					cell = new PdfPCell(genderval);
					cell.setBorder(PdfPCell.NO_BORDER);
					Infotable.addCell(cell);
					Paragraph benf = new Paragraph("csfufQf'k;jh vk;Mh %", krutidev_reg_big);
					cell = new PdfPCell(benf);
					cell.setBorder(PdfPCell.NO_BORDER);
					Infotable.addCell(cell);
					String Beneficary_Id = null;
					for (GeneReportDataPojo patient : patientDatalist) {
						if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Health")) {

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
					Paragraph dates = new Paragraph("rkjh[k %", krutidev_reg_big);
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
					String IMG3 = "C:/Genetics_IMAGES/v2 Marathi/Und.jpg";
					Image img3 = Image.getInstance(IMG3);
					img3.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(),
							150);
					document.add(img3);
					String REPORT_VERSION = patientDatalist.get(0).getREPORT_VERSION();
					Paragraph paragraph = null;
					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						paragraph = new Paragraph(
								"ekuoh vkjksX; tuqd'kkL= vkf.k i;kZoj.k ;kaP;k xqarkxqarhP;k vkarjfØ;spk ifjikd vlrks ¼;ke/;s thou'kSyh] vkgkj] lo;h] dk;Z Lrj] rk.k] laidZ@çHkko b- lekfo\"V vlrkr½- dsoG vkjksX;krp uOgs] rj toGikl çR;sd ekuoh xq.kèkekZaeè;s ,d tuqdh; ?kVd vlrks- ;kpk vFkZ vkiY;k MksG~;kapk jax dlk vlsy] vkiY;kyk dks.krs vUuinkFkZ vkoMrhy] vkiY;kyk dks.kR;k vkjksX; fLFkrhaph tksf[ke vkgs vkf.k fo\"kkjh ?kVdkalkj[;k i;kZoj.kkRed ?kVdkauk fdaok O;k;keklkj[;k orZukRed ?kVdkauk vkiys 'kjhj dlk çfrlkn nsbZy rs Bjfo.kkjs tuqd'kkL= gk ,d lokZr egRokpk ?kVd vkgs- vkiyh tuqds] iks\"k.k] vkf.k çf'k{k.k] gs loZ ,df=ri.ks vkiY;k mÙke vkjksX;ke/;s ,d egRokph Hkwfedk ctkorkr-",
								krutidev_reg_big);
					} else {
						paragraph = new Paragraph(
								"Human health is the result of a complex interaction between Genetics and the Environment (which comprise of lifestyle, diet, habits, activity level, stress, exposures etc.). Not only health, almost every human trait has a genetic component. Genetics is thus one of the most critical factors that will determine what will be the color of your eye, which foods you will like, which diseases you are at risk for and how your body will respond to environmental or behavioral factors like exercise. Your genes, nutrition, and training, together play a vital role in your well-being.",
								fontofsecondpage);

					}
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(10);
					document.add(paragraph);
					paragraph = new Paragraph("tuqd'kkL= Eg.kts dk;\\", krutidev__small);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(10);
					document.add(paragraph);
					paragraph = new Paragraph(
							"tuqd'kkL= Eg.kts tuqda] rs dls dke djrkr] vkf.k fof'k\"V xq.kèkeZ ¼tls M¨G~;kapk jax½ ikydkadMwu eqykadMs d'kkÁdkjs ;sr¨ ¼;kyk vuqokaf'kdrk Eg.krkr½ R;kpk vH;kl g¨;-",
							krutidev_reg_big);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(15);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph("tuqds Eg.kts dk;\\", krutidev__small);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(15);
					document.add(paragraph);
					paragraph = new Paragraph(
							"vkiys 'kjhj y{kko/kh is'khaiklwu cuysys vlrs T;k ygku ?kVdkaleku vlrkr vkf.k loZ ltho R;kaP;kiklwup cuysys vlrkr- çR;sd is'khP;k vkr] ,d dsaæd vlrs] ;ke/;s  Mh,u, ¼Mhv‚Dlhjk;cksU;qfDyd vWflM½ }kjs lkadsfrd Hkk\"ksr fyfgysyh tuqdh; ekfgrh lekfo\"V vlrs- laiw.kZ Mh,u, xq.klw=kaP;k 23 tksMîkae/;s yisVysyk vlrks- ,d tuqd Eg.kts xq.klw=koj vlysY;k Mh,u, eksysD;wypk ¼js.kw½ ,d rqdMk vlrks vkf.k R;koj vkiys 'kjhj gtkjksaiSdh çR;sd çfFku dls] dsOgk vkf.k dksBs r;kj djrkr R;klkBh lwpuk lekfo\"V vlrkr- çfFkus gh thouklkBh vR;ko';d vlrkr vkf.k rh [kwi fofo/k çdkjph dkes djrkr- tuqdkaoj vkiys xq.k/keZ fuf'pr dj.kkjh ekfgrh vlrs- çR;sd tuqdke/;s vkiyk tuqdh; dksM r;kj dj.kkj~;k pkj v{kjkaps gtkjks la;ksx lekfo\"V vlrkr] gh pkj v{kjs Eg.kts% ,] Vh] lh] vkf.k th- çR;sd tuqdkP;k dksMe/;s gh Þv{kjsß fofo/k çdkjs vlrkr] rh vls Þ'kCnß cuforkr ts vkiY;k 'kjhjkyk fodkl vkf.k dk;Z dj.;klkBh vko';d çfFkukaP;k fufeZrhP;k çfØ;srhy çR;sd VII;koj dks.krs vfeuks vWflM ¼esnkEy½ vko';d vkgs rs Bjowu nsrkr-",
							krutidev_reg_big);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(10);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph("tuqdh; oSfoè; Eg.kts dk;\\", krutidev__small);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						Paragraph vari_para = new Paragraph(10);
						vari_para.add(new Chunk(
								"tuqdh; oSfo/; ¼tsusfVd osfj,'ku½ gk 'kCnç;ksx vkiY;k ftuksEliSdh çR;sdkrhy Mh,u, Øekrhy fofo/krsps o.kZu dj.;klkBh dsyk tkrks- vkiY;k lokaZe/;s vfr'k; ,dleku Mh,u, vlrkr] oLrqr%]",
								krutidev_reg_big));
						vari_para.add(new Chunk(" 99% ", fontoftable_small));
						vari_para.add(new Chunk(",dleku- ijarq ;krhy ", krutidev_reg_big));
						vari_para.add(new Chunk("1% ", fontoftable_small));
						vari_para.add(new Chunk(
								"oSfo/;keqGs vkiY;kiSdh çR;sdt.k osxGk curks- tuqdh; oSfo/;keqGs ,dk tuqdkph fHkUu Lo#ia curkr T;kauk vysYl Eg.krkr- mnkgj.kkFkZ] vki.k MksG~;kapk jax ikfgyk rj] fuGs MksGs vlysY;k yksdkae/;s MksG~;kP;k jaxklkBhP;k tuqdkpk ,d vysy vlrks] rj rifdjh jaxkps MksGs vlysY;k yksdkae/;s tuqdkpk ,d fHkUu vysy vlrks- vkiY;ke/;s çR;sd tuqdh; yksdloj ¼xq.klw=kojhy LFkku½ nksu vysYl vlrkr] ;krhy ,dsd vysy çR;sd ikydkdMwu vkysyk vlrks- vysYlph çR;sd tksMh R;k ftuksVkbZips ,d fof'k\"V LFkku n'kZfors-  ",
								krutidev_reg_big));
						vari_para.setAlignment(Element.ALIGN_LEFT);
						vari_para.setAlignment(Element.ALIGN_JUSTIFIED);
						vari_para.setSpacingAfter(10);
						vari_para.setLeading(14);
						document.add(vari_para);
					} else {
						paragraph = new Paragraph(
								"Genetic variation is a term used to describe the variation in the DNA sequence. We all share very similar DNA with one another, 99% in fact. But itâ€™s the 1% of variations that makes each of us unique. Genetic variation results in different forms of a gene that are called as alleles. We have two alleles at each genetic locus (position on a chromosome), with one allele inherited from each parent. Each pair of alleles represents the genotype of a specific gene.",
								fontofsecondpage);

						paragraph.setAlignment(Element.ALIGN_LEFT);
						paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
						paragraph.setSpacingAfter(3);
						paragraph.setLeading(14);
						document.add(paragraph);
					}
					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						paragraph = new Paragraph(
								"lq–< yksdla[ksP;k fdeku ,d VDdk yksdkae/;s mifLFkr vlysY;k tuqdh; fofo/krsyk ^i‚yheksQhZte* Eg.krkr- tuqdh; fofo/krsps vusd çdkj vkgsr ijarq flaxy U;qfDyvksVkbZM i‚yheksQhZtEl ¼,l,uihs½ gs tuqdh; fofo/krse/khy lokZr egRokpk oxZ vkgsr- ,l,uihe/;s] U;qfDyvksVkbZM~l ukokps ¼,] Vh] lh fdaok th½] ,d tuqdh; Þv{kjß nqlj~;k v{kjkph tkxk ?ksÅ 'kdrs- Mh,u, e/khy ;k ,dkp U;qfDyvksVkbZM cnykeqGs 'kjhjke/khy çfØ;k cnyY;k tkÅ 'kdrkr] tls ,[kk|k 'kCnkrhy ,d eqGk{kj cnyY;kus R;kpk vFkZ iw.kZi.ks cnyyk tkÅ 'kdrks- mnkgj.kkFkZ xksV@dksV ;k nksUgh 'kCnkae/;s ^th* ;k v{kjkP;k tkxh ^lh* dsY;kus R;kapk vFkZ iw.kZi.ks cnyrks ek= moZfjr frUgh v{kjs vkgs r'khp vkgsr- Bjkfod yksdla[;se/;s Bjkfod tuqdh; fofo/krk vf/kd lkekf;d vlrs vkf.k Eg.kwu R;k yksdkae/;s leku xq.k/keZ fdaok Bjkfod vkjksX; fLFkrh vf/kd vk<Gwu ;sÅ 'kdrkr-",
								krutidev_reg_big);
					} else {
						paragraph = new Paragraph(
								"Gene variation that is present in at least one percent of the healthy population is called as polymorphism. There are many types of genetic variations but Single Nucleotide Polymorphisms (SNPs) are the most important class of genetic variants. In SNPs, one genetic â€œletterâ€� called nucleotides (A, T, C, or G) may be replaced by another. This single nucleotide change in DNA may lead to altered processes in the body, just like changing one alphabet in a word can completely change its meaning. For example as in the GOAT/COAT example, the meaning completely changes when â€˜Gâ€™ is replaced by â€˜Câ€™ though the other three alphabets remain the same in both words. Certain genetic variants are more common in specific populations and therefore people there may have similar traits or certain diseases are more common in those populations.",
								fontofsecondpage);

					}
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(10);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph("tuqdh; fofoèkrk usgeh ßokÃVÞ vlrs dk\\", krutidev__small);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						paragraph = new Paragraph(
								"tuqdh; fofo/krk Þpkaxyhß fdaok ÞokbZVß v'kh Eg.krk ;sr ukgh] myV tuqdh; fofo/krk Eg.kts dsoG vkiY;k 'kjhjkae/;s vlysY;k leku tuqdkph fHkUu :is vlrkr- dkgh tuqdh; fofo/krkaeqGs vik;dkjd çHkko fuekZ.k gksrkr tls Bjkfod vkjksX; fLFkrh gks.;kph tks[khe ok<rs ¼tks[khe oSfo/;½ rj vU; tuqdh; çdkj dkgh vkjksX; fLFkrhfo#) ykHknk;d çHkko fuekZ.k d# 'kdrkr ¼laj{k.kkRed çdkj½- ;kpa dkj.k tuqdh; fofo/krk vlY;keqGs ,d vlkekU; çfFku r;kj gksrks vkf.k rks lkekU; çfFkukP;k dk;kZe/;s gLr{ksi djrks- ;kpçek.ks] Bjkfod v'khgh tuqdh; fofo/krk vlrs ftP;keqGs ykHknk;d ifj.kke fuekZ.k gksrkr tls ,[kk|k jksxkfo#) laj{k.k feG.ks ¼lqj{kkRed oSfo/;½- ftuksVkbZiP;k çdkjkuqlkj ¼tuqdkps dks.krs vysYl mifLFkr vkgsr R;kuqlkj½] ,[kk|k O;fäe/;s fofo/k xq.k/kekaZlkBh fHkUu tuqdh; ço`Ùkh vlw 'kdrkr-",
								krutidev_reg_big);
					} else {
						paragraph = new Paragraph(
								"Genetic variants should not be thought of as â€œgoodâ€� or â€œbad,â€� rather genetic variants are simply the different forms of the same genes. Some genetic variants produce unfavorable effects like increasing the risk of certain diseases (risk variants) while the others may produce favorable effects like protecting against a disease (protective variants). Depending upon the genotype (which alleles of the gene is present), an individual can have different genetic tendencies for various traits.",
								fontofsecondpage);

					}
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);

					document.setMargins(30f, 30f, 20f, 18f);
					document.newPage();
					String IMG4 = "C:/Genetics_IMAGES/v2 Marathi/Und.jpg";
					Image img4 = Image.getInstance(IMG4);
					img4.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(),
							150);
					document.add(img4);
					paragraph = new Paragraph("Mh,u,okbt+ Eg.kts dk;\\ ", krutidev__small);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						paragraph = new Paragraph(
								"Mh,u,okbt gh ,d xzkgdkalkBh FksV ¼MkbjsDV&Vw&dUt~;wej½ tuqdh; pkp.kh vkgs th rqeP;k 'kjhjkrhy tuqdh; ço`Ùkhackcr vkiY;kyk ekfgrh nsrs- gh tuqdh; ekfgrh vkiyh thou'kSyh vkf.k vkjksX; ;kaP;kckcr ;ksX; fuoM dj.;klkBh egRokph vlrs- vki.k osGhp —rh dsyh rj vki.k dkgh vkjksX; fLFkrh VkGw 'kdrk vkf.k vls jksx 'kks/k.;kr vkiyh tuqdh; ekfgrh ¼tsusfVd MsVk½ vkiyh enr d# 'kdrks- vkiyk Mh,u,okbt vgoky çfrca/k vkf.k fuxjk.khP;k –f\"Vus vki.k dks.kR;k xks\"Vhoj y{k dsafær dsys ikfgts rs lkaxrks dkj.k R;ke/;s fofo/k vkjksX; fLFkrhaojhy vkiY;k tuqdh; tksf[kekapk vgoky fnysyk vlrks- vkiY;k Mh,u,okbt vgokyk}kjs] pjch] dcksZnds] thoulRos vkf.k [kfuts ¼QWV~l] dkcksZgk;MªsV~l] fOgVWfeUl vkf.k feujYl½ ;kalkj[;k iks\"k.k ?kVdkauk vkiys 'kjhj nsbZy rks çfrlkn ns[khy vkiY;kyk dGw 'kdsy] vkiyk vkgkj vkiY;kuqlkj Bjforkuk ;kph eksBh enr gksrs- e|ikuklkj[kh Bjkfod lo; ns[khy tuqd'kkL=kpk çHkko vlrks- Mh,u,okbt vgokykr fofo/k lo;halkBh vkiY;k ço`Ùkh çd\"kkZus fnlrhy ts.ksd#u vki.k Lor%yk lko/k d# 'kdky vkf.k dks.kR;kgh çdkjps O;lu VkG.;klk;h ;ksX; rs mik; ;kstw 'kdky-",
								krutidev_reg_big);
					} else {
						paragraph = new Paragraph(
								"DNAwise is a direct-to-consumer genetic test which informs about genetic tendencies of your body. This genetic information is important for making right health and wellness choices. There are some diseases which you can prevent, if you act in time. Your DNAwise report will tell you where you should focus from prevention and surveillance point of view as it reports your genetic risks on various complex diseases. Through DNAwise report, you can also know the response that your body may give to nutrients such as fats, carbohydrates, vitamins and minerals, which is a great help when personalizing your diet. Certain habit like alcohol consumption is also influenced by genetics. DNAwise report will highlight your tendencies for various habits so that you can alert yourself and take proper measures to avoid any type of addiction.",
								fontofsecondpage);

					}
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"vkiyh tuqds vkiys fØMkfo\"k;d fooj.k ¼Li¨VZ Á¨Qkby½] p;kikpf;d ¼esVkc¨fyd½ vkf.k O;k;kekpk vkiY;k 'kjhjkyk g¨.kkjk ,danj ykHk ;kfo\"k;h ns[khy vkiY;k vgokykr ekfgrh feGw 'kdsy- ;k fu\"d\"kk±P;k vkèkkjs] vki.k vkiY;k O;k;kekpk vfèkdre ykHk ÄsÅ 'kdky] vkiys 'kjhj d¨.kR;k ÁdkjP;k O;k;keklkBh cuysys vkgs vkf.k vkiY;kyk Bjkfod btk g¨.ks VkGk;ps vlsy rj d¨.kR;k O;k;kekr vki.k fo'ks\"k dkGth Äsryh ikfgts rs 'k¨èkw 'kdky- v'kkÁdkjs Mh,u,okbt+ pkp.khrwu laiw.kZ vkj¨X; lkè; dj.;kP;k fn'ksus vkiY;k Áoklkr vki.k d¨Bs vkgkr rs tk.kwu Äs.;kph {kerk vkiY;kyk feGrss-",
							krutidev_reg_big);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(15);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"Mh,u,okbt+ eè;s ek÷;k tuqdh; t¨f[keh tk.kwu Äs.;klkBh ek÷;k tuqdh; ekfgrhph mdy d'kh dsyh tkrs\\",
							krutidev__small);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						paragraph = new Paragraph(
								";krhy eq[; xks\"V Eg.kts vkiY;k 'kjhjkr dks.kR;k Lo#ikrhy tuqds vkgsr rs tk.kwu ?ks.ks] ts.ksd#u fofo/k jksx vkf.k xq.k/keZ ;kaP;klkBh vkiY;k tuqdh; tksf[keh vkf.k ço`Ùkh ;kaP;kcíy vki.k tk.kwu ?ksÅ 'kdky- fofo/k tuqdh; voLFkkae/;s ftuksVkbZi 'kks/k.;kP;k çfØ;syk ftuksVk;fiax vls Eg.krkr- Mh,u,okbt pkp.khe/;s] çdkf'kr 'kkL=h; vH;klka}kjs ,[kknh vkjksX; fLFkrh fdaok xq.k/keZ ;kaP;klkscr fuxMhr vlY;kps fl) >kysyk ,d fdaok vf/kd tuqdh; çdkj ¼tksf[ke rlsp laj{k.kkRed nksUgh çdkj½ fuoMys tkrkr vkf.k vki.k dks.krs vyYl ogu djr vkgkr rs tk.kwu ?ks.;klkBh vkiyk Mh,u, ftuksVkbZi dsyk tkrks- ;klkBh vkEgh vR;k/kqfud tuqdh; pkp.kh çfØ;kapk okij d#u vkiY;k ykGsP;k ueqU;krwu dk<ysY;k Mh,u, pk ftuksVkbZi djrks- ;k pkp.;k T;k ç;ksx'kkGsr dsY;k tkrkr rh çxr ra=Kkukpk okij djrs vkf.k frFks mÙke ç;ksx'kkys; çFkkaps ikyu dsys tkrs- çR;sd VII;koj xq.koÙkk fu;a=.k vkf.k xq.koÙkk geh jk[kyh tkrs- ;k ç;ksx'kkGsr fufeZr ftuksVkbZi MkVkoj ,d HkO; ck;ksbUQesZfVDl ikbZiykbZu ¼rK ck;ksbUQesZfVDl 'kkL=Kk}kjs fodflr vkf.k oS/k dsysyh½ oki#u vk.k[kh fo'ys\"k.k dsys tkrs- vkjksX; foHkkxkrhy çR;sd çpyklkBh ,d tuqdh; tks[khe xq.k ¼tsusfVd fjLd Ldksvj½ r;kj dj.;klkBh ,d lkaf[;dh; i)r okijyh tkrs- iks\"k.k] lo; vkf.k ranq:Lrh ¼U;qVªh'ku] gWfcV vkf.k fQVusl½ foHkkxklkBh] lacaf/kr xq.k/kekZlkscr fuxMhr fHkUu tuqdkaoj vkiY;k ftuksVkbZioj vk/kkfjr fu\"d\"kZ dk<ys tkrkr- ;kuarj ,d tuqdh; pkp.kh vgoky let.;kl lksI;k Lo:ikr r;kj dsyk tkrks tks vkiY;k mÙke vkjksX;klkBh ,d tuqdh; ekxZn'kZd Eg.kwu mi;qä Bjrks- ",
								krutidev_reg_big);
					} else {
						paragraph = new Paragraph(
								"The key is to know which form of the genes you carry, so that you can come to know about your genetic risks and tendencies for various health conditions and traits. The process of identifying the genotype at various genetic positions is known as genotyping. In DNAwise test, one or more genetic variants (both risk variants and protective variants) which have been proved to be associated with a disease or trait through published scientific studies are selected and your DNA is genotyped to know which alleles you carry. We use state-of-the-art genetic testing procedures to genotype the DNA extracted from your saliva sample. The lab in which the tests are conducted is Clinical Laboratory Improvement Amendments (CLIA) accredited and follows the good lab practices. Quality control and quality assurance is performed at each step. The genotype data generated in the lab is further analyzed using a robust bioinformatics pipeline (developed and validated at Indus through expert bioinformatics scientist). A statistical method is used to generate a genetic risk score for each disease in the health section. For the nutrition, habit and fitness section, results are inferred based on your genotype at different genes associated with that trait. A genetic test report is then generated in an easy to understand format which serves as a genetic guide for your well-being. ",
								fontofsecondpage);
					}
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(15);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph("ek÷;k Mh,u,okbt+ vgokykrhy fofoèk foHkkx d¨.krs vkgsr\\",
							krutidev__small);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						Paragraph Com_para = new Paragraph(10);
						Com_para.add(new Chunk(
								" vkiyk Mh,u,okbt vgoky vkiY;kyk ,danj 80 çpykackcr ¼iWjkehVlZ½ 4 foHkkxkae/;s vkiys tuqdh; fu\"d\"kZ nsrks R;ke/;s vkjksX;fo\"k;d çpy ¼33½ ( iks\"k.kkps çpy ¼31½] lo;hps çpy ¼3½ vkf.k ranq:Lrhps çpy ¼13½ lekfo\"V vkgsr vkf.k R;kuqlkj gk vgoky vkjksX;] iks\"k.k] lo; vkf.k ranq:Lrh v'kk foHkkxkae/;s foHkkftr dsysyk vkgs- ;kiSdh çR;sd foHkkx ckf/kr vkjksX; ;a=.ksP;k çdkjkuqlkj fofo/k mi&Js.khae/;s mifoHkkftr dsysyk vkgs ¼vkjksX; foHkkxkr; mnk-] ÞMksG~;ka'kh fuxMhr jksxß½ fdaok ;k xq.k/kekaZpk çHkko iM.kkj~;k fofo/k 'kkjhfjd çfØ;kaoj vk/kkfjr ¼iks\"k.k] lo; vkf.k ranq:Lrh foHkkxkr; mnk- Þvkgkj vkf.k otuß½- ;k vgokykP;k ifgY;k dkgh ikukaoj vkiY;kyk loZ 80 xq.k/kekaZlkBh fu\"d\"kkaZpk lkjka'k fnyk tkbZy- ;kuarj vkiY;k tuqdh; fu\"d\"kkaZoj vk/kkfjr ri'khyokj vgoky vkf.k f'kQkj'kh ;k vgokykP;k uarjP;k ikukaoj lfoLrj fnysY;k vkgsr-",
								krutidev_reg_big));
						Com_para.setSpacingAfter(3);
						Com_para.setLeading(14);
						document.add(Com_para);
					} else {
						Paragraph Com_para = new Paragraph(10);
						Com_para.add(new Chunk(
								"Your DNAwise report gives your genetic results on a total of 28 (for females) or 27 (for males) parameters which includes Health risks (14 for females, 13 for males); Nutrition traits (9), Habit traits (3) and Fitness traits (2) and accordingly the report is divided into Health, Nutrition, Habit and Fitness Sections. Each of these sections are further subdivided into various categories depending on the type of organ systems affected (in health section; e.g. â€œNeurological Disordersâ€�) or based on the various body processes these traits are affecting (in Nutrition, Habit and Fitness section; e.g. â€œDiet and Weightâ€�). First few pages of this report will give you a ",
								fontofsecondpage));
						Com_para.add(new Chunk("Summary of Results ", fontofsecondpagebold));
						Com_para.add(new Chunk(
								"for all the parameters mentioned above. Detailed report and recommendations based on your genetic results are then elaborated in subsequent pages of the report.",
								fontofsecondpage));
						Com_para.setSpacingAfter(3);
						Com_para.setLeading(14);
						document.add(Com_para);
					}

					document.setMargins(30f, 30f, 20f, 18f);
					document.newPage();
					String IMG5 = "C:/Genetics_IMAGES/v2 Marathi/Und.jpg";
					Image img5 = Image.getInstance(IMG5);
					img5.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(),
							150);
					document.add(img5);
					paragraph = new Paragraph(";k vgokykrhy fu\"d\"kZ d'kk Ádkjs letwu ?;kosr\\", krutidev__small);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					paragraph = new Paragraph(
							"i¨\"k.k] lo; vkf.k ranq:Lr foHkkxkaeè;s] fu\"d\"kZ Li\"V vkgsr vkf.k R;kapk vFkZ FksV vkgs- gs fu\"d\"kZ ftu¨VkÃioj vkèkkfjr fofoèk xq.kèkek±lkBh vkiY;k Áo`ÙkÈpk vgoky nsrkr- lgti.ks let.;klkBh ;k fu\"d\"kk±uk jax ladsr fnys vkgsr- ",
							krutidev_reg_big);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(15);
					paragraph.setLeading(14);
					document.add(paragraph);

					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						PdfPTable Nutri_stat_table = new PdfPTable(4);
						Nutri_stat_table.setWidths(new float[] { 4.0f, 1.5f, 2.5f, 2.5f });
						String[] nutri_header = new String[] { "fu\"d\"kZ", "jax ladsr", "fpUg",
								"vgokykr fu\"d\"kkZapk vFkZ" };
						Nutri_stat_table.setHeaderRows(1);
						Nutri_stat_table.setTotalWidth(100);
						Nutri_stat_table.getDefaultCell().setBorderWidth(1f);
						Nutri_stat_table.getDefaultCell().setBorderColor(BaseColor.BLACK);
						Nutri_stat_table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
						Nutri_stat_table.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
						for (String header : nutri_header) {
							PdfPCell Nutri_stat_cell = new PdfPCell();
							Nutri_stat_cell = new PdfPCell(new Phrase(header, krutidev__small));
							Nutri_stat_cell.setFixedHeight(40);
							Nutri_stat_cell.setBorderColor(BaseColor.BLACK);
							Nutri_stat_cell.setUseAscender(true);
							Nutri_stat_cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Nutri_stat_cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							Nutri_stat_table.addCell(Nutri_stat_cell);
						}

						PdfPCell Nutri_stat_cell11 = new PdfPCell();
						Nutri_stat_cell11 = new PdfPCell(
								new Phrase("fOgVWfeu ch12 derjrsph mPp 'kD;rk", krutidev_reg_big));
						Nutri_stat_cell11.setUseAscender(true);
						Nutri_stat_cell11.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell11.setFixedHeight(40);
						Nutri_stat_table.addCell(Nutri_stat_cell11);

						PdfPCell Nutri_stat_cell13 = new PdfPCell();
						Nutri_stat_cell13 = new PdfPCell(new Phrase("yky", fontofsecondpageRedkruti));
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
						Nutri_stat_cell14 = new PdfPCell(
								new Phrase("dehrdeh vuqdwy ifj.kke", fontofsecondpageRedkruti));
						Nutri_stat_cell14.setUseAscender(true);
						Nutri_stat_cell14.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Nutri_stat_cell14.setFixedHeight(40);
						Nutri_stat_table.addCell(Nutri_stat_cell14);
						PdfPCell Nutri_stat_cell21 = new PdfPCell();
						Nutri_stat_cell21 = new PdfPCell(new Phrase("eè;e ,j¨fcd {kersph 'kD;rk", krutidev_reg_big));
						Nutri_stat_cell21.setUseAscender(true);
						Nutri_stat_cell21.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell21.setFixedHeight(40);
						Nutri_stat_table.addCell(Nutri_stat_cell21);

						PdfPCell Nutri_stat_cell23 = new PdfPCell();
						Nutri_stat_cell23 = new PdfPCell(new Phrase("ukjaxh", fontofsecondpageOrangekruti));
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
						Nutri_stat_cell24 = new PdfPCell(new Phrase("deh vuqdwy ifj.kke", fontofsecondpageOrangekruti));
						Nutri_stat_cell24.setUseAscender(true);
						Nutri_stat_cell24.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell24.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Nutri_stat_cell24.setFixedHeight(40);
						Nutri_stat_table.addCell(Nutri_stat_cell24);
						PdfPCell Nutri_stat_cell31 = new PdfPCell();
						Nutri_stat_cell31 = new PdfPCell(new Phrase("mPp ,j¨fcd {kersph 'kD;rk", krutidev_reg_big));
						Nutri_stat_cell31.setUseAscender(true);
						Nutri_stat_cell31.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell31.setFixedHeight(40);
						Nutri_stat_table.addCell(Nutri_stat_cell31);
						PdfPCell Nutri_stat_cell33 = new PdfPCell();
						Nutri_stat_cell33 = new PdfPCell(new Phrase("fgjok ", fontofsecondpageGreenkruti));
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
						Nutri_stat_cell34 = new PdfPCell(new Phrase("vuqdwy ifj.kke", fontofsecondpageGreenkruti));
						Nutri_stat_cell34.setUseAscender(true);
						Nutri_stat_cell34.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell34.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Nutri_stat_cell34.setFixedHeight(40);
						Nutri_stat_table.addCell(Nutri_stat_cell34);
						PdfPCell Nutri_stat_cell41 = new PdfPCell();
						Nutri_stat_cell41 = new PdfPCell(
								new Phrase("O;k;ke dj.;klkBh fof'k\"V Ásj.kk", krutidev_reg_big));
						Nutri_stat_cell41.setUseAscender(true);
						Nutri_stat_cell41.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell41.setFixedHeight(40);
						Nutri_stat_table.addCell(Nutri_stat_cell41);
						PdfPCell Nutri_stat_cell43 = new PdfPCell();
						Nutri_stat_cell43 = new PdfPCell(new Phrase("djMk ", fontofsecondpageGraykruti));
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
						Nutri_stat_cell44 = new PdfPCell(new Phrase("fof'k\"V ifj.kke", fontofsecondpageGraykruti));
						Nutri_stat_cell44.setUseAscender(true);
						Nutri_stat_cell44.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell44.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Nutri_stat_cell44.setFixedHeight(40);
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
								new Phrase("High likelihood of vitamin B12 deficiency", fontofsecondpage));
						Nutri_stat_cell11.setUseAscender(true);
						Nutri_stat_cell11.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell11.setFixedHeight(30);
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
								new Phrase("High likelihood of vitamin B12 deficiency", fontofsecondpageRed));
						Nutri_stat_cell14.setUseAscender(true);
						Nutri_stat_cell14.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell14.setFixedHeight(30);
						Nutri_stat_table.addCell(Nutri_stat_cell14);
						PdfPCell Nutri_stat_cell21 = new PdfPCell();
						Nutri_stat_cell21 = new PdfPCell(
								new Phrase("Likelihood of moderate aerobic capacity", fontofsecondpage));
						Nutri_stat_cell21.setUseAscender(true);
						Nutri_stat_cell21.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell21.setFixedHeight(30);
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
								new Phrase("Likelihood of moderate aerobic capacity", fontofsecondpageOrange));
						Nutri_stat_cell24.setUseAscender(true);
						Nutri_stat_cell24.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell24.setFixedHeight(30);
						Nutri_stat_table.addCell(Nutri_stat_cell24);
						PdfPCell Nutri_stat_cell31 = new PdfPCell();
						Nutri_stat_cell31 = new PdfPCell(
								new Phrase("Likelihood of high aerobic capacity", fontofsecondpage));
						Nutri_stat_cell31.setUseAscender(true);
						Nutri_stat_cell31.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell31.setFixedHeight(30);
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
								new Phrase("Likelihood of high aerobic capacity", fontofsecondpageGreen));
						Nutri_stat_cell34.setUseAscender(true);
						Nutri_stat_cell34.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell34.setFixedHeight(30);
						Nutri_stat_table.addCell(Nutri_stat_cell34);
						PdfPCell Nutri_stat_cell41 = new PdfPCell();
						Nutri_stat_cell41 = new PdfPCell(
								new Phrase("Typical motivation to exercise", fontofsecondpage));
						Nutri_stat_cell41.setUseAscender(true);
						Nutri_stat_cell41.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell41.setFixedHeight(30);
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
								new Phrase("Typical motivation to exercise", fontofsecondpageGray));
						Nutri_stat_cell44.setUseAscender(true);
						Nutri_stat_cell44.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Nutri_stat_cell44.setFixedHeight(30);
						Nutri_stat_table.addCell(Nutri_stat_cell44);
						document.add(Nutri_stat_table);
					}
					paragraph = new Paragraph(
							"vkj¨X; foHkkxkr] fu\"d\"kZ tuqdh; t¨[khe xq.kkaP;k Lo#ikr fnysys vkgsr- ;k fu\"d\"kk±uk ns[khy jax ladsr fnysys vkgsr T;kapk vFkZ [kkyhyÁek.ks ykork ;sr¨%  ",
							krutidev_reg_big);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setSpacingAfter(15);
					paragraph.setSpacingBefore(15);
					paragraph.setLeading(14);
					document.add(paragraph);

					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						PdfPTable health_stat_table = new PdfPTable(5);
						health_stat_table.setWidths(new float[] { 4.0f, 2.5f, 2.5f, 3f, 3f });
						String[] health_header = new String[] { "fu\"d\"kZ", "Ldksvj", "jax ladsr", "fpUg",
								"vUo;kFkZ" };
						health_stat_table.setHeaderRows(1);
						health_stat_table.setTotalWidth(100);
						health_stat_table.getDefaultCell().setBorderWidth(1f);
						health_stat_table.getDefaultCell().setBorderColor(BaseColor.BLACK);
						health_stat_table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
						health_stat_table.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
						for (String header : health_header) {
							PdfPCell Health_stat_cell = new PdfPCell();
							Health_stat_cell = new PdfPCell(new Phrase(header, krutidev__small));
							Health_stat_cell.setFixedHeight(25);
							Health_stat_cell.setBorderColor(BaseColor.BLACK);
							Health_stat_cell.setUseAscender(true);
							Health_stat_cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Health_stat_cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							health_stat_table.addCell(Health_stat_cell);
						}

						PdfPCell Health_stat_cell11 = new PdfPCell();
						Paragraph red_con0 = new Paragraph();
						red_con0.add(new Chunk("XXX", fontoftable));
						if (REPORT_VERSION.equalsIgnoreCase("v2")) {
							red_con0.add(new Chunk(" çpy g¨.;klkBh vkiyk tuqdh; t¨[khe xq.kkad", krutidev_reg_big));
						} else {
							red_con0.add(new Chunk(" çpy g¨.;klkBh vkiyk tuqdh; t¨[khe xq.kkad", krutidev_reg_big));
						}
						red_con0.add(new Chunk(" 0.8", fontoftable));
						red_con0.add(new Chunk(" vkgs", krutidev_reg_big));

						red_con0.setLeading(14);
						Health_stat_cell11.addElement(red_con0);
						Health_stat_cell11.setUseAscender(true);
						Health_stat_cell11.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell11.setFixedHeight(55);
						health_stat_table.addCell(Health_stat_cell11);
						PdfPCell Health_stat_cell12 = new PdfPCell();
						Health_stat_cell12 = new PdfPCell(new Phrase("ldkjkRed ¼i‚f>VhOg½ Ldksvj", krutidev_reg_big));
						Health_stat_cell12.setUseAscender(true);
						Health_stat_cell12.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell12.setFixedHeight(55);
						health_stat_table.addCell(Health_stat_cell12);
						PdfPCell Health_stat_cell13 = new PdfPCell();
						Health_stat_cell13 = new PdfPCell(new Phrase("yky", fontofsecondpageRedkruti));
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
						Paragraph onestar = new Paragraph();
						onestar.add(new Chunk("ok<ysyh ", fontofsecondpageRedkruti));
						onestar.add(new Chunk("** ", fontofsecondpageRed));
						onestar.add(new Chunk("tks[khe", fontofsecondpageRedkruti));
						onestar.setLeading(14);
						Health_stat_cell15.addElement(onestar);
						Health_stat_cell15.setUseAscender(true);
						Health_stat_cell15.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell15.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell15.setFixedHeight(55);
						health_stat_table.addCell(Health_stat_cell15);
						PdfPCell Health_stat_cell21 = new PdfPCell();
						Paragraph grey_con0 = new Paragraph();
						grey_con0.add(new Chunk("XXX", fontoftable));
						if (REPORT_VERSION.equalsIgnoreCase("v2")) {
							grey_con0.add(new Chunk(" çpy g¨.;klkBh vkiyk tuqdh; t¨[khe xq.kkad", krutidev_reg_big));
						} else {
							grey_con0.add(new Chunk(" çpy g¨.;klkBh vkiyk tuqdh; t¨[khe xq.kkad", krutidev_reg_big));
						}
						grey_con0.add(new Chunk(" 0.0", fontoftable));
						grey_con0.add(new Chunk(" vkgs", krutidev_reg_big));
						grey_con0.setLeading(14);
						Health_stat_cell21.addElement(grey_con0);
						Health_stat_cell21.setUseAscender(true);
						Health_stat_cell21.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell21.setFixedHeight(55);
						health_stat_table.addCell(Health_stat_cell21);
						PdfPCell Health_stat_cell22 = new PdfPCell();
						Health_stat_cell22 = new PdfPCell(new Phrase("'kwU;", krutidev_reg_big));
						Health_stat_cell22.setUseAscender(true);
						Health_stat_cell22.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell22.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell22.setFixedHeight(55);
						health_stat_table.addCell(Health_stat_cell22);
						PdfPCell Health_stat_cell23 = new PdfPCell();
						Health_stat_cell23 = new PdfPCell(new Phrase("djMk", fontofsecondpageGraykruti));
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
						Health_stat_cell25 = new PdfPCell(new Phrase("fof'k\"V ifj.kke", fontofsecondpageGraykruti));
						Health_stat_cell25.setUseAscender(true);
						Health_stat_cell25.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell25.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell25.setFixedHeight(55);
						health_stat_table.addCell(Health_stat_cell25);
						PdfPCell Health_stat_cell31 = new PdfPCell();
						Paragraph green_con0 = new Paragraph();
						green_con0.add(new Chunk("XXX", fontoftable));
						if (REPORT_VERSION.equalsIgnoreCase("v2")) {
							green_con0.add(new Chunk(" çpy g¨.;klkBh vkiyk tuqdh; t¨[khe xq.kkad", krutidev_reg_big));
						} else {
							green_con0.add(new Chunk(" çpy g¨.;klkBh vkiyk tuqdh; t¨[khe xq.kkad ", krutidev_reg_big));
						}
						green_con0.add(new Chunk("-0.9", fontoftable));
						green_con0.add(new Chunk(" vkgs", krutidev_reg_big));
						green_con0.setLeading(14);
						Health_stat_cell31.addElement(green_con0);

						Health_stat_cell31.setUseAscender(true);
						Health_stat_cell31.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell31.setFixedHeight(55);
						health_stat_table.addCell(Health_stat_cell31);
						PdfPCell Health_stat_cell32 = new PdfPCell();
						Health_stat_cell32 = new PdfPCell(new Phrase("udkjkRed ¼fuxsVhOg½ Ldksvj", krutidev_reg_big));
						Health_stat_cell32.setUseAscender(true);
						Health_stat_cell32.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						Health_stat_cell32.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						Health_stat_cell32.setFixedHeight(55);
						health_stat_table.addCell(Health_stat_cell32);
						PdfPCell Health_stat_cell33 = new PdfPCell();

						Health_stat_cell33 = new PdfPCell(new Phrase("fgjok", fontofsecondpageGreenkruti));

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
						Paragraph threestar = new Paragraph();
						threestar.add(new Chunk("deh >kysyh ", fontofsecondpageGreenkruti));
						threestar.add(new Chunk("*** ", fontofsecondpageGreen));
						threestar.add(new Chunk("tks[khe", fontofsecondpageGreenkruti));
						threestar.setLeading(14);
						Health_stat_cell35.addElement(threestar);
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
									"of developing XXX parameter. This means that you have no risk of developing XXX parameter based on the genetic variants tested in DNAwise. But, you may develop this same parameter either due to lifestyle factors or due to other genetic variants which were not included in this test",
									fontofsecondpage));
						} else {
							greay_con1.add(new Chunk(
									"of developing XXX disease. This means that you have no risk of developing XXX disease based on the genetic variants tested in DNAwise. But, you may develop this disease either due to lifestyle factors or due to other genetic variants which were not included in this test",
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
					String IMG6 = "C:/Genetics_IMAGES/v2 Marathi/Und.jpg";
					Image img6 = Image.getInstance(IMG6);
					img6.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(),
							150);
					document.add(img6);
					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						Paragraph onestar_para = new Paragraph(10);
						onestar_para.add(new Chunk("** ", fontoftable));
						onestar_para.add(new Chunk(
								";kpa dkj.k vkiY;k Mh,u, e/;s tks[khe oSfo/; mifLFkr vkgsr T;keqGs gk çpy gks.;kph vkiY;kyk vf/kd 'kD;rk vkgs- ",
								krutidev_reg_big));
						onestar_para.setAlignment(Element.ALIGN_LEFT);
						onestar_para.setAlignment(Element.ALIGN_JUSTIFIED);
						onestar_para.setLeading(14);
						document.add(onestar_para);
					} else {
						paragraph = new Paragraph(
								"* This is because of the presence of risk variants in your DNA that increases your chances of developing that disease. More the number of risk variants present, more is your genetic risk score.",
								fontofsecondpage);

						paragraph.setAlignment(Element.ALIGN_LEFT);
						paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
						paragraph.setLeading(14);
						document.add(paragraph);
					}
					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						Paragraph threestar_para = new Paragraph(10);
						threestar_para.add(new Chunk("*** ", fontoftable));
						threestar_para.add(new Chunk(
								";kpa dkj.k vkiY;k Mh,u, e/;s laj{k.kkRed oSfo/; mifLFkr vkgs ifj.kkeh gk çpy vkiY;kyk gks.;kph 'kD;rk deh vkgs-",
								krutidev_reg_big));
						threestar_para.setAlignment(Element.ALIGN_LEFT);
						threestar_para.setAlignment(Element.ALIGN_JUSTIFIED);
						threestar_para.setLeading(14);
						document.add(threestar_para);
					} else {
						paragraph = new Paragraph(
								"** This is because of the presence of protective variants in your DNA that lowers your chances of developing that disease. More the number of protective variants present, lesser is your genetic risk score.",
								fontofsecondpage);

						paragraph.setAlignment(Element.ALIGN_LEFT);
						paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
						paragraph.setSpacingAfter(8);
						paragraph.setLeading(14);
						document.add(paragraph);
					}
					Paragraph Code_para = new Paragraph(10);
					Code_para.add(new Chunk("# ", fontoftable));
					Code_para.add(new Chunk(
							"jax dksM vkf.k Eg.kwu tks[khe Ldksvjps Li\"Vhdj.k gsYFk iWjkehVlZP;k vuq\"kaxkus ÞmPp ,pMh,y ¼pkaxys½ dksysLVªy ysOgyß iWjkehVjlkBh myV vkgs- ;kpk vFkZ vlk dh ldkjkRed ¼i‚f>VhOg½ Ldksvj ,pMh,y dksysLVªyP;k ok<ho ikrGh'kh lacaf/kr vkgs ¼tks ,d pkaxyk ifj.kke vkgs & fgjO;k jaxkr dksfMr vkgs½ rj udkjkRed ¼fuxsVhOg½ Ldksvj deh ,pMh,y dksysLVªyP;k ikrGh'kh fuxMhr vkgs ¼tks ,d okbZV ifj.kke vkgs & yky jaxkr dksfMr vkgs½- 0 ph tks[khe Ldksvj fVfidy ,pMh,y dksysLVªy ikrGh'kh ¼jk[kkMh jaxkr dksM dsysyh½ lac) vkgs-",
							krutidev_reg_big));
					Code_para.setAlignment(Element.ALIGN_LEFT);
					Code_para.setAlignment(Element.ALIGN_JUSTIFIED);
					Code_para.setSpacingAfter(8);
					Code_para.setLeading(14);
					document.add(Code_para);
					paragraph = new Paragraph("ek>k tuqdh; vgoky letkowu ns.;klkBh baMldMwu d¨.kh eyk enr djsy dk\\",
							krutidev__small);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						paragraph = new Paragraph(
								"gks- baMle/;s vkeP;kdMs rK tuqdh; leqins'kd vkf.k M‚DVjkaph ,d pew vkgs ts rqepk vgoky rqEgkyk let.;kl lksI;k i)rhus letkowu lkaxrhy- vkiY;klkscr vkiY;k vgokykoj ppkZ dj.;klkBh ,d tuqdh; leqins'kd fdaok ,d M‚DVjkalkscr vkiyh HksV Bjowu fnyh tkbZy- ;k HksVhnjE;ku] vkiY;k ueqU;krhy Mh,u, okbt e/;s dk; rikl.;kr vkys vkf.k R;kps fu\"d\"kZ ;kaP;kcíy vkiY;kyk letkowu lkafxrys tkbZy- vkiY;ke/;s 'kks/k.;kr vkysY;k fofo/k tksf[kekaP;k çfrca/k vkf.k O;oLFkkiuklkBh vkiY;k tuqdh; fu\"d\"kkaZoj vk/kkfjr f'kQkj'kh vkiY;kyk dsY;k tkrhy-",
								krutidev_reg_big);
					} else {
						paragraph = new Paragraph(
								"Yes. We have team of expert genetic counselors and doctors at Indus who explains your report to you in an easy to understand manner. A counseling session with one of the genetic counselors will be scheduled to discuss your report with you. During this session, you are explained about what was tested in DNAwise in your sample and the results. You will be given the recommendations based on your genetic results for prevention and management of various risks identified in you.",
								fontofsecondpage);
					}
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					paragraph.setSpacingAfter(15);
					document.add(paragraph);
					paragraph = new Paragraph("y{kkr Bsok!!!!", krutidev__small);
					paragraph.setAlignment(Element.ALIGN_LEFT);
					paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
					paragraph.setLeading(14);
					document.add(paragraph);
					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						Paragraph one_para = new Paragraph(10);
						one_para.add(new Chunk("â€¢ ", fontoftable));
						one_para.add(new Chunk(
								"Mh,u, okbt ,[kk|k vkj¨X; fLFkrhps funku djr ukgh- ;k vgokykr fnysys tuqdh; t¨[khe xq.k fdaok 'kD;rk Eg.kts thuksfeDl foKkukrhy uouohu Áxrhoj vkèkkfjr ,d lkaf[;dh; e¨teki vkgs vkf.k mÙke vkj¨X;kckcr fu.kZ; Äs.;klkBh ekfgrh Eg.kwu rs ns.;kr vkys vkgs-",
								krutidev_reg_big));
						one_para.setAlignment(Element.ALIGN_LEFT);
						one_para.setAlignment(Element.ALIGN_JUSTIFIED);
						one_para.setLeading(14);
						document.add(one_para);
					} else {
						paragraph = new Paragraph(
								"â€¢  DNAwise does NOT give a diagnosis of a disease or condition. The genetic risk scores or likelihood given in this report is a statistical measure based on the latest advances in genomics science and is provided as information for wellness decision-making.",
								fontofsecondpage);
						paragraph.setAlignment(Element.ALIGN_LEFT);
						paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
						paragraph.setLeading(14);
						document.add(paragraph);
					}

					Paragraph two_para = new Paragraph(10);
					two_para.add(new Chunk("- ", fontoftable));
					two_para.add(new Chunk(
							";k vgokykrhy loZ vkj¨X;fo\"k;d f'kQkj'kh vkf.k lwfpr pkp.;k dsoG vkiY;k MkWDVjkal¨cr ppkZ dsY;kuarj dj.;kr ;kO;kr-",
							krutidev_reg_big));
					two_para.setAlignment(Element.ALIGN_LEFT);
					two_para.setAlignment(Element.ALIGN_JUSTIFIED);
					two_para.setLeading(14);
					document.add(two_para);
					Paragraph three_para = new Paragraph(10);
					three_para.add(new Chunk("- ", fontoftable));
					three_para.add(new Chunk(
							"vkEgh vkxzgiwoZd lkaxw bfPNr¨ dh vkiys vkj¨X;fo\"k;d mipkj vkf.k i¨\"k.k vkf.k lfIyesaV~l Äs.;klkj[;k ranq:LrhP;k ;¨tukaeè;s vki.k d# bfPNr vlysys cny vkj¨X; rKkaP;k ekxZn'kZukus djkosr- vkiY;k lanHkkZlkBh vkEgh ifjf'k\"Vkr vé lz¨r fnysys vkgsr-",
							krutidev_reg_big));
					three_para.setAlignment(Element.ALIGN_LEFT);
					three_para.setAlignment(Element.ALIGN_JUSTIFIED);
					three_para.setLeading(14);
					document.add(three_para);
					Paragraph four_para = new Paragraph(10);
					four_para.add(new Chunk("- ", fontoftable));
					four_para.add(new Chunk(
							";k vgokykP;k d¨.kR;kgh HkkxkcÌy fdaok ,danjhr vkiY;k tuqdh; pkp.;kackcr vkiY;kyk d¨.krhgh 'kadk vlY;kl] d`i;k tuqdh; funkukeèkhy ¼tsusfVd MkbXuksfll½ rK fdaok fo'ks\"k¨ipkj MkWDVjkapk lYyk ?;kok-",
							krutidev_reg_big));
					four_para.setAlignment(Element.ALIGN_LEFT);
					four_para.setAlignment(Element.ALIGN_JUSTIFIED);
					four_para.setLeading(14);
					document.add(four_para);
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
						document.setMargins(30f, 30f, 20f, 18f);
						document.newPage();
						PdfPTable report1 = new PdfPTable(3);
						report1.setWidths(new float[] { 3.0f, 3.0f, 2.0f });
						report1.setWidthPercentage(100);
						String[] report1header = new String[] { "healthsum", "vkjksX;", "tuqdh; fjLd Ldksvj",
								"iku Ø-" };
						report1.setHeaderRows(2);
						report1.setTotalWidth(100);
						report1.getDefaultCell().setBorderWidth(1f);
						report1.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
						Phrase health_summaary = new Phrase(new Chunk("vkjksX;", krutidev_bold_WHITE));
						health_summaary.add(new Phrase(new Chunk("\n lkjka'k", krutidev_bold_WHITE)));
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
										&& columnreport1Header.equalsIgnoreCase("vkjksX;")) {
									Report1headerCell = new PdfPCell(new Phrase("iWjkehVj", krutidev_bold_header));
								} else {
									Report1headerCell = new PdfPCell(
											new Phrase(columnreport1Header, krutidev_bold_header));
								}

								Report1headerCell.setBackgroundColor(new BaseColor(214, 186, 159));
								Report1headerCell.setUseAscender(true);
								Report1headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
								Report1headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								Report1headerCell.setFixedHeight(30);
								Report1headerCell.setBorder(PdfPCell.NO_BORDER);
								if (columnreport1Header.equalsIgnoreCase("vkjksX;")
										|| columnreport1Header.equalsIgnoreCase("tuqdh; fjLd Ldksvj")) {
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
									phe_cat.add(new Chunk(health1.getCATEGORIES(), krutidev_reg_bold));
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
								Anchor linkAnchorHealth = new Anchor("" + health1.getPHENOTYPE(), krutidev_reg_big);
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
								String resultv = null;
								Paragraph avg_rsk_para = new Paragraph();
								resultv = health1.getYOUR_RISK();

								avg_rsk_para.add(new Chunk(resultv, fontoftable));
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
									linkAnchorpageno = new Anchor("-", fontoftable);
								} else {
									page_count = page_count + 2;
									linkAnchorpageno = new Anchor("" + page_count, fontoftable);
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
						if (REPORT_VERSION.equalsIgnoreCase("v2.1")) {
							if (i == 0) {
								nData = patienthealthDatalist11;
								if (patientDatalist.get(0).getGENDER().equalsIgnoreCase("Female")) {
									page_count = 38;
								} else {
									page_count = 36;
								}
							} else {
								nData = patienthealthDatalist12;
								if (patientDatalist.get(0).getGENDER().equalsIgnoreCase("Female")) {
									page_count = 94;
								} else {
									page_count = 92;
								}
							}

						} else {
							if (i == 0) {
								nData = patienthealthDatalist11;
								if (patientDatalist.get(0).getGENDER().equalsIgnoreCase("Female")) {
									page_count = 76;
								} else {
									page_count = 70;
								}
							} else {
								nData = patienthealthDatalist12;
								if (patientDatalist.get(0).getGENDER().equalsIgnoreCase("Female")) {
									page_count = 94;
								} else {
									page_count = 88;
								}
							}
						}
						document.setMargins(30f, 30f, 20f, 18f);
						document.newPage();

						Phrase nutri_summaary = new Phrase(new Chunk("iks\"k.k", krutidev_bold_WHITE));
						nutri_summaary.add(new Phrase(new Chunk("\nlkjka'k", krutidev_bold_WHITE)));
						PdfPTable report2 = new PdfPTable(3);
						report2.setWidths(new float[] { 3.0f, 5.0f, 1.0f });
						report2.setWidthPercentage(100);
						String[] report2header = new String[] { "NutiSum", "VªsV", "rqepk vgoky", "iku Ø-" };
						report2.setHeaderRows(2);
						report2.setTotalWidth(100);
						report2.getDefaultCell().setBorderWidth(1f);
						report2.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
						for (String columnreport2Header : report2header) {
							PdfPCell Report2headerCell = new PdfPCell();
							if (columnreport2Header.equalsIgnoreCase("NutiSum")) {
								Paragraph nuripara = new Paragraph();
								nuripara.add(nutri_summaary);
								nuripara.setIndentationLeft(330);
								Report2headerCell.addElement(nuripara);
								Report2headerCell.setBackgroundColor(new BaseColor(236, 154, 76));
								Report2headerCell.setColspan(3);
								Report2headerCell.setFixedHeight(50);
								Report2headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
								Report2headerCell.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								Report2headerCell.setBorder(PdfPCell.NO_BORDER);

							} else {
								Report2headerCell = new PdfPCell(new Phrase(columnreport2Header, krutidev_bold_header));
								Report2headerCell.setBackgroundColor(new BaseColor(214, 186, 159));
								Report2headerCell.setUseAscender(true);
								Report2headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
								Report2headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								Report2headerCell.setFixedHeight(30);
								Report2headerCell.setBorder(PdfPCell.NO_BORDER);
								if (columnreport2Header.equalsIgnoreCase("VªsV")
										|| columnreport2Header.equalsIgnoreCase("rqepk vgoky")) {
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
									phe_cat.add(new Chunk(nutri1.getCATEGORIES() + "", krutidev_reg_bold));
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
								Anchor linkAnchor = new Anchor("" + nutri1.getPHENOTYPE(), krutidev_reg_big);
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
								avg_rsk_para.add(new Chunk(nutri1.getPOSSIBLE_OUTCOME(), krutidev_reg_big));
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
								Anchor linkAnchorpageno = new Anchor("" + page_count, krutidev_reg_big);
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
					document.setMargins(30f, 30f, 20f, 18f);
					document.newPage();
					Phrase fit_summaary = new Phrase(new Chunk("fQVusl", krutidev_bold_WHITE));
					fit_summaary.add(new Phrase(new Chunk("\n lkjka'k", krutidev_bold_WHITE)));
					PdfPTable report3 = new PdfPTable(3);
					report3.setWidths(new float[] { 4.0f, 4.0f, 1.0f });
					report3.setWidthPercentage(100);
					String[] report3header = new String[] { "FitSum", "VªsV", "rqepk vgoky", "iku Ø-" };
					report3.setHeaderRows(2);
					report3.setTotalWidth(100);
					report3.getDefaultCell().setBorderWidth(1f);
					report3.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
					if (REPORT_VERSION.equalsIgnoreCase("v2.1")) {
						if (patientDatalist.get(0).getGENDER().equalsIgnoreCase("Female")) {
							page_count = 48;
						} else {
							page_count = 46;
						}

					} else {
						if (patientDatalist.get(0).getGENDER().equalsIgnoreCase("Female")) {
							page_count = 108;
						} else {
							page_count = 102;
						}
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
							Report3headerCell = new PdfPCell(new Phrase(columnreport3Header, krutidev_bold_header));
							Report3headerCell.setBackgroundColor(new BaseColor(214, 186, 159));
							Report3headerCell.setUseAscender(true);
							Report3headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Report3headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							Report3headerCell.setFixedHeight(30);
							Report3headerCell.setBorder(PdfPCell.NO_BORDER);
							if (columnreport3Header.equalsIgnoreCase("VªsV")
									|| columnreport3Header.equalsIgnoreCase("rqepk vgoky")) {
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
								phe_cat.add(new Chunk(fit1.getCATEGORIES() + "", krutidev_reg_bold));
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
							Anchor linkAnchorfit = new Anchor("" + fit1.getPHENOTYPE(), krutidev_reg_big);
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
							Paragraph avg_rsk_para = new Paragraph();
							avg_rsk_para.add(new Chunk(fit1.getPOSSIBLE_OUTCOME(), krutidev_reg_big));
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
							Anchor linkAnchorpageno = new Anchor("" + page_count, krutidev_reg_big);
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
					document.setMargins(30f, 30f, 20f, 18f);
					document.newPage();
					document.add(new Paragraph("\n"));
					Phrase habit_summaary = new Phrase(new Chunk("lo;hpk", krutidev_bold_WHITE));
					habit_summaary.add(new Phrase(new Chunk("\n lkjka'k", krutidev_bold_WHITE)));
					PdfPTable report4 = new PdfPTable(3);
					report4.setWidths(new float[] { 4.0f, 4.0f, 1.0f });
					report4.setWidthPercentage(100);
					String[] report4header = new String[] { "habitsum", "VªsV", "rqepk vgoky", "iku Ø-" };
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
							Report4headerCell = new PdfPCell(new Phrase(columnreport4Header, krutidev_bold_header));
							Report4headerCell.setBackgroundColor(new BaseColor(214, 186, 159));
							Report4headerCell.setUseAscender(true);
							Report4headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Report4headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							Report4headerCell.setFixedHeight(30);
							Report4headerCell.setBorder(PdfPCell.NO_BORDER);
							if (columnreport4Header.equalsIgnoreCase("VªsV")
									|| columnreport4Header.equalsIgnoreCase("rqepk vgoky")) {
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
							Anchor linkAnchorhabit = new Anchor("" + habit1.getPHENOTYPE(), krutidev_reg_big);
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
							Paragraph avg_rsk_para = new Paragraph();
							avg_rsk_para.add(new Chunk(habit1.getPOSSIBLE_OUTCOME(), krutidev_reg_big));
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
							Anchor linkAnchorpageno = new Anchor("" + page_count, krutidev_reg_big);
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
					document.setMargins(30f, 30f, 20f, 18f);
					document.newPage();
					String Health_sep_img = "C:/Genetics_IMAGES/v2 Marathi/Health.jpg";
					Image Health_sep = Image.getInstance(Health_sep_img);
					Health_sep.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
					Health_sep.setAbsolutePosition(0, 0);
					document.add(Health_sep);
					document.newPage();
					Phrase YOUR_RESULT = new Phrase(new Chunk("rqepk", krutidev_reg));
					YOUR_RESULT.add(new Phrase(new Chunk("\n" + "fudky", krutidev_bold_BLACK)));
					Phrase DISEASE_DESCRIPTION = new Phrase(new Chunk("vktkj", krutidev_bold_BLACK));
					DISEASE_DESCRIPTION.add(new Phrase(new Chunk(" o.kZu", krutidev_bold_BLACK)));
					Phrase MEAN = new Phrase(new Chunk(";kpk vFkZ", krutidev_reg));
					MEAN.add(new Phrase(new Chunk("\n" + "dk; vkgs\\", krutidev_bold_BLACK)));
					Phrase management = new Phrase(new Chunk("O;oLFkkiu", krutidev_bold_BLACK));
					Phrase risk_factors = new Phrase(new Chunk("tks[khe ?kVd", krutidev_bold_BLACK));
					Phrase doS = new Phrase(new Chunk("dk; djkos", krutidev_bold_BLACK));
					Phrase dont = new Phrase(new Chunk("dk; d: u;s", krutidev_bold_BLACK));
					Phrase recmd = new Phrase(new Chunk("f'kQkjl", krutidev_bold_BLACK));
					Phrase INTRODUCTION = new Phrase(new Chunk("çkLrkfod", krutidev_bold_BLACK));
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
							Anchor staticdestAnchorHealth = new Anchor(patient.getPHENOTYPE(),
									krutidev_bold_title_black);
							staticdestAnchorHealth.setName(patient.getPHENOTYPE());
							staticdestAnchorHealth.setReference("#" + patient.getPHENOTYPE() + "return");
							PdfPCell staticHealthReportcell1 = new PdfPCell();
							Paragraph staticdestParahealth = new Paragraph();
							staticdestParahealth.add(staticdestAnchorHealth);
							staticdestParahealth.setIndentationLeft(10f);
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
							Stat_cat_para.add(new Chunk(patient.getCATEGORIES(), krutidev_bold_title_white));
							StaticHealthReportcell.addElement(Stat_cat_para);
							Stat_cat_para.setIndentationRight(15f);
							StaticHealthReportcell.setFixedHeight(40);
							StaticHealthReportcell.setColspan(3);
							StaticHealthReportcell.setBackgroundColor(new BaseColor(232, 125, 73));
							StaticHealthReportcell.setBorder(PdfPCell.NO_BORDER);
							StaticHealthReportcell.setPaddingLeft(25f);
							StaticHealthReportcell.setPaddingRight(25f);
							StaticHealthReportcell.setPaddingTop(5f);
							HealthReport.addCell(StaticHealthReportcell);
							PdfPCell static_desc_HealthReportce = new PdfPCell();
							static_desc_HealthReportce = new PdfPCell(new Phrase(INTRODUCTION));
							static_desc_HealthReportce.setBorderColorBottom(BaseColor.BLACK);
							static_desc_HealthReportce.setRotation(90);
							static_desc_HealthReportce.setBackgroundColor(new BaseColor(254, 251, 247));
							static_desc_HealthReportce.setFixedHeight(230);
							static_desc_HealthReportce.setPaddingLeft(6);
							static_desc_HealthReportce.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							static_desc_HealthReportce.setBorder(PdfPCell.NO_BORDER);
							HealthReport.addCell(static_desc_HealthReportce);
							PdfPCell staticdescHealthReportcell = new PdfPCell();
							Paragraph health_desc = new Paragraph();
							health_desc.add(new Chunk(patient.getDESCRIPTION(), krutidev_reg_big));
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
							intr_fact = new PdfPCell(new Phrase("vaxHkwr ?kVd", krutidev_bold_header_sub));
							intr_fact.setBorderColorBottom(BaseColor.BLACK);
							intr_fact.setRotation(0);
							intr_fact.setBackgroundColor(new BaseColor(255, 246, 223));
							intr_fact.setFixedHeight(25);
							intr_fact.setPaddingLeft(5);
							intr_fact.setUseAscender(true);
							intr_fact.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							intr_fact.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							intr_fact.setBorder(PdfPCell.NO_BORDER);
							intr_fact.setBorder(PdfPCell.RIGHT);
							HealthReport.addCell(intr_fact);
							PdfPCell Life_fact = new PdfPCell();
							Life_fact = new PdfPCell(new Phrase("thou'kSyh ?kVd", krutidev_bold_header_sub));
							Life_fact.setBorderColorBottom(BaseColor.BLACK);
							Life_fact.setRotation(0);
							Life_fact.setBackgroundColor(new BaseColor(255, 246, 223));
							Life_fact.setFixedHeight(25);
							Life_fact.setPaddingLeft(5);
							Life_fact.setUseAscender(true);
							Life_fact.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Life_fact.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							Life_fact.setBorder(PdfPCell.NO_BORDER);
							Life_fact.setBorder(PdfPCell.RIGHT);
							HealthReport.addCell(Life_fact);
							PdfPCell Ass_Cond = new PdfPCell();
							Ass_Cond = new PdfPCell(new Phrase("lacaf/kr oS|dh; fLFkrh", krutidev_bold_header_sub));
							Ass_Cond.setRotation(0);
							Ass_Cond.setBackgroundColor(new BaseColor(255, 246, 223));
							Ass_Cond.setFixedHeight(25);
							Ass_Cond.setPaddingLeft(5);
							Ass_Cond.setUseAscender(true);
							Ass_Cond.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Ass_Cond.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							Ass_Cond.setBorder(PdfPCell.NO_BORDER);
							Ass_Cond.setBorder(PdfPCell.RIGHT);
							HealthReport.addCell(Ass_Cond);
							PdfPCell Genetic = new PdfPCell();
							Genetic = new PdfPCell(new Phrase("tuqd'kkL=", krutidev_bold_header_sub));
							Genetic.setRotation(0);
							Genetic.setBackgroundColor(new BaseColor(255, 246, 223));
							Genetic.setFixedHeight(25);
							Genetic.setPaddingLeft(5);
							Genetic.setUseAscender(true);
							Genetic.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							Genetic.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							Genetic.setBorder(PdfPCell.NO_BORDER);
							Genetic.setColspan(2);
							HealthReport.addCell(Genetic);
							PdfPCell intr_fact_val = new PdfPCell();
							Paragraph intr_fact_para = new Paragraph();
							intr_fact_para.add(new Chunk(patient.getINTRINSIC_FACTORS(), krutidev_reg_big));
							intr_fact_para.setIndentationLeft(5f);
							intr_fact_para.setIndentationRight(5f);
							intr_fact_val.addElement(intr_fact_para);
							intr_fact_val.setRotation(0);
							intr_fact_val.setIndent(Element.ALIGN_JUSTIFIED);
							intr_fact_val.setFixedHeight(200);
							intr_fact_val.setPaddingLeft(5);
							intr_fact_val.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							intr_fact_val.setBorder(PdfPCell.NO_BORDER);
							intr_fact_val.setBorder(PdfPCell.RIGHT);
							HealthReport.addCell(intr_fact_val);
							PdfPCell Life_fact_val = new PdfPCell();
							Paragraph Life_fact_para = new Paragraph();
							Life_fact_para.add(new Chunk(patient.getLIFESTYLE_FACTORS(), krutidev_reg_big));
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
							Ass_Cond_para.add(new Chunk(patient.getASSOCIATED_MEDICAL_CONDITIONS(), krutidev_reg_big));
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
							Genetic_para.add(new Chunk(patient.getGENETICS(), krutidev_reg_big));
							Genetic_para.setIndentationLeft(5f);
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
							sign_sym = new PdfPCell(new Phrase("fpUgs vkf.k y{k.ks", krutidev_bold_header_sub));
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
							rec_test = new PdfPCell(new Phrase("f'kQkjl dsysY;k pkp.;k", krutidev_bold_header_sub));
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
							sign_sym_para.add(new Chunk(patient.getSIGNS_AND_SYMPTOMS(), krutidev_reg_big));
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
							rec_test_para.add(new Chunk(patient.getRECOMMENDED_TESTS(), krutidev_reg_big));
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
							Anchor destAnchorHealth = new Anchor(patient.getPHENOTYPE(), krutidev_bold_title_black);
							destAnchorHealth.setName(patient.getPHENOTYPE());
							destAnchorHealth.setReference("#" + patient.getPHENOTYPE() + "return");
							PdfPCell HealthReportcell1 = new PdfPCell();
							Paragraph destParahealth = new Paragraph();
							destParahealth.add(destAnchorHealth);
							destParahealth.setAlignment(Element.ALIGN_LEFT);
							destParahealth.setIndentationLeft(10f);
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
							cat_para.add(new Chunk(patient.getCATEGORIES(), krutidev_bold_title_white));
							HealthReportcell.addElement(cat_para);
							cat_para.setIndentationRight(15f);
							cat_para.setAlignment(Element.ALIGN_CENTER);
							HealthReportcell.setFixedHeight(40);
							HealthReportcell.setPaddingTop(5f);
							HealthReportcell.setColspan(3);
							HealthReportcell.setPaddingLeft(25f);
							HealthReportcell.setPaddingRight(25f);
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
									result = fontofsecondpageRed;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/Red.png";
								} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Typical")) {
									result = fontofsecondpageGray;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/Gray.png";
								} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Low")) {
									result = fontofsecondpageGreen;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/Green.png";
								} else {
									result = fontofsecondpageGray;
								}
							} else {
								if (patient.getRISK_CATEGORY().equalsIgnoreCase("High")) {
									result = fontofsecondpageRed;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/red-arrow.png";
								} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Typical")) {
									result = fontofsecondpageGray;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/Gray.png";
								} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Low")) {
									result = fontofsecondpageGreen;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/green_arrow.png";
								} else {
									result = fontofsecondpageGray;
								}
							}
							Image your_risk_imgs = Image.getInstance(your_risk_img);
							your_risk_imgs.scaleToFit(15, 15);
							your_risk_imgs.scalePercent(15);
							health_yourrisk
									.add(new Chunk("vkiyh " + patient.getPHENOTYPE() + " gks.;kph tuqfd; tks[khe ",
											krutidev_reg_medium));
							health_yourrisk.add(new Chunk(patient.getYOUR_RISK(), result));
							health_yourrisk.add(new Chunk(" vkgs", krutidev_reg_medium));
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
								HealthReportcell5.setFixedHeight(30);
								HealthReportcell5.setPaddingLeft(6);
								HealthReportcell5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								HealthReportcell5.setBorder(PdfPCell.NO_BORDER);
								HealthReportcell5.setBorder(PdfPCell.BOTTOM);
								HealthReport.addCell(HealthReportcell5);
								PdfPCell HealthReportcell6 = new PdfPCell();
								Paragraph health_do = new Paragraph();
								String dos = null;
								if (patient.getDO_ACTION() == null) {
									dos = "ykxw ukgh";
								} else {
									dos = patient.getDO_ACTION();
								}
								health_do.add(new Chunk(dos, krutidev_reg_big));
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
								HealthReportcell7.setPaddingLeft(6);
								HealthReportcell7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								HealthReportcell7.setBorder(PdfPCell.NO_BORDER);
								HealthReport.addCell(HealthReportcell7);
								PdfPCell HealthReportcell8 = new PdfPCell();
								Paragraph health_donot = new Paragraph();
								String donts = null;
								if (patient.getDO_NOT_ACTION() == null) {
									donts = "ykxw ukgh";
								} else {
									donts = patient.getDO_NOT_ACTION();
								}
								health_donot.add(new Chunk(donts, krutidev_reg_big));
								health_donot.setAlignment(Element.ALIGN_JUSTIFIED);
								health_donot.setIndentationLeft(5f);
								health_donot.setIndentationRight(5f);
								HealthReportcell8.addElement(health_donot);
								HealthReportcell8.setRotation(0);
								HealthReportcell8.setColspan(5);
								HealthReportcell8.setUseBorderPadding(true);
								HealthReportcell8.setFixedHeight(310);
								HealthReportcell8.setBorder(PdfPCell.NO_BORDER);
								HealthReportcell8.setBorder(PdfPCell.TOP);
								HealthReport.addCell(HealthReportcell8);

							} else {
								PdfPCell HealthReportcell5 = new PdfPCell();
								HealthReportcell5 = new PdfPCell(new Phrase(recmd));
								HealthReportcell5.setRotation(90);
								HealthReportcell5.setBackgroundColor(new BaseColor(232, 139, 110));
								HealthReportcell5.setFixedHeight(630);
								HealthReportcell5.setPaddingLeft(6);
								HealthReportcell5.setBorder(PdfPCell.NO_BORDER);
								HealthReportcell5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								HealthReport.addCell(HealthReportcell5);
								PdfPCell HealthReportcell6 = new PdfPCell();
								Paragraph health_do = new Paragraph(12);
								health_do.add(new Chunk(patient.getDO_ACTION(), krutidev_reg_big));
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
					document.setMargins(30f, 30f, 20f, 18f);
					document.newPage();
					String Nutri_sep_img = "C:/Genetics_IMAGES/v2 Marathi/Nutrition.jpg";
					Image Nutri_sep = Image.getInstance(Nutri_sep_img);
					Nutri_sep.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
					Nutri_sep.setAbsolutePosition(0, 0);
					document.add(Nutri_sep);
					document.newPage();
					PdfPTable NutritionReport = new PdfPTable(4);
					NutritionReport.setWidths(new float[] { 0.7f, 4.0f, 3.5f, 1.0f });
					NutritionReport.setWidthPercentage(100);
					NutritionReport.setHeaderRows(0);
					NutritionReport.setSkipFirstHeader(true);
					NutritionReport.setTotalWidth(100);
					NutritionReport.getDefaultCell().setBorderWidth(1f);
					NutritionReport.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
					for (GeneReportDataPojo patient : patientDatalist) {
						if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Nutri")
								&& !(patient.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))) {
							Anchor destAnchor = new Anchor(patient.getPHENOTYPE(), krutidev_bold_title_black);
							destAnchor.setName(patient.getPHENOTYPE());
							destAnchor.setReference("#" + patient.getPHENOTYPE() + "return");
							PdfPCell NutritionReportcell1 = new PdfPCell();
							Paragraph destPara = new Paragraph();
							destPara.add(destAnchor);
							destPara.setIndentationLeft(15f);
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
							ncatPara.add(new Chunk(patient.getCATEGORIES(), krutidev_bold_title_white));
							NutritionReportcell.addElement(ncatPara);
							ncatPara.setIndentationRight(15f);
							ncatPara.setAlignment(Element.ALIGN_RIGHT);
							NutritionReportcell.setFixedHeight(40);
							NutritionReportcell.setBackgroundColor(new BaseColor(236, 154, 76));
							NutritionReportcell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							NutritionReportcell.setBorder(PdfPCell.NO_BORDER);
							NutritionReportcell.setPaddingLeft(5f);
							NutritionReportcell.setPaddingRight(5f);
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
							nutri_desc.add(new Chunk(patient.getDESCRIPTION(), krutidev_reg_big));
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

							if (REPORT_VERSION.equalsIgnoreCase("v2.1")) {
								if (patient.getRISK_CATEGORY().equalsIgnoreCase("High")) {
									fontofsecondpageRed = resultRed;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/Red.png";
								} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Medium")) {
									fontofsecondpageRed = resultOrange;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/Typical.png";
								} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Low")) {
									fontofsecondpageRed = resultGreen;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/Green.png";
								} else {
									fontofsecondpageRed = resultGray;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/Gray.png";
								}
							} else {
								if (patient.getRISK_CATEGORY().equalsIgnoreCase("High")) {
									fontofsecondpageRed = resultRed;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/red-arrow.png";
								} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Medium")) {
									fontofsecondpageRed = resultOrange;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/orange_arrow.png";
								} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Low")) {
									fontofsecondpageRed = resultGreen;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/green_arrow.png";
								} else {
									fontofsecondpageRed = resultGray;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/Gray.png";
								}
							}
							Image your_risk_imgs = Image.getInstance(your_risk_img);
							your_risk_imgs.scaleToFit(15, 15);
							your_risk_imgs.scalePercent(15);
							Paragraph nutri_para_po = new Paragraph(12);
							nutri_para_po.add(new Chunk(patient.getPOSSIBLE_OUTCOME(), fontofsecondpageRed));
							NutritionReportcell3.addElement(nutri_para_po);
							NutritionReportcell3.setRotation(0);
							nutri_para_po.setIndentationLeft(50f);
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
							nutri_hi_recm.add(new Chunk(patient.getMEANING_OF_HIGH(), krutidev_reg_big));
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
							NutritionReport.addCell(NutritionReportcell5);
							PdfPCell NutritionReportcell9 = new PdfPCell();
							NutritionReportcell9 = new PdfPCell(new Phrase(recmd));
							NutritionReportcell9.setRotation(90);
							NutritionReportcell9.setBackgroundColor(new BaseColor(239, 190, 143));
							NutritionReportcell9.setFixedHeight(60);
							NutritionReportcell9.setPaddingLeft(6);
							NutritionReportcell9.setFixedHeight(290);
							NutritionReportcell9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							NutritionReportcell9.setBorder(PdfPCell.NO_BORDER);
							NutritionReportcell9.setBorder(PdfPCell.TOP);
							NutritionReport.addCell(NutritionReportcell9);
							Paragraph nutri_recmd_para = new Paragraph(12);
							nutri_recmd_para.add(new Chunk(patient.getRECOMMENDATION_HIGH_RISK(), krutidev_reg_big));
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
					document.setMargins(30f, 30f, 20f, 18f);
					document.newPage();
					String Fit_sep_img = "C:/Genetics_IMAGES/v2 Marathi/Fitness.jpg";
					Image Fit_sep = Image.getInstance(Fit_sep_img);
					Fit_sep.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
					Fit_sep.setAbsolutePosition(0, 0);
					document.add(Fit_sep);
					document.newPage();
					PdfPTable FitnessReport = new PdfPTable(4);
					FitnessReport.setWidths(new float[] { 0.7f, 4.0f, 3.5f, 1.0f });
					FitnessReport.setWidthPercentage(100);
					FitnessReport.setHeaderRows(0);
					FitnessReport.setSkipFirstHeader(true);
					FitnessReport.setTotalWidth(100);
					FitnessReport.getDefaultCell().setBorderWidth(1f);
					FitnessReport.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
					for (GeneReportDataPojo patient : patientDatalist) {
						if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Fit")
								&& !(patient.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))) {
							Anchor destAnchor = new Anchor(patient.getPHENOTYPE(), krutidev_bold_title_black);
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
							fcatPara.add(new Chunk(patient.getCATEGORIES(), krutidev_bold_title_white));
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
							FitReportcell7.setFixedHeight(280);
							FitReportcell7.setPaddingLeft(6);
							FitReportcell7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							FitReportcell7.setBorder(PdfPCell.NO_BORDER);
							FitReportcell7.setBorder(PdfPCell.BOTTOM);
							FitnessReport.addCell(FitReportcell7);
							PdfPCell FitReportcell8 = new PdfPCell();
							Paragraph fit_desc_VAL = new Paragraph();
							fit_desc_VAL.add(new Chunk(patient.getDESCRIPTION(), krutidev_reg_big));
							fit_desc_VAL.setAlignment(Element.ALIGN_JUSTIFIED);
							fit_desc_VAL.setIndentationLeft(5f);
							fit_desc_VAL.setIndentationRight(5f);
							FitReportcell8.addElement(fit_desc_VAL);
							FitReportcell8.setRotation(0);
							FitReportcell8.setColspan(3);
							FitReportcell8.setFixedHeight(280);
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
							if (REPORT_VERSION.equalsIgnoreCase("v2.1")) {
								if (patient.getRISK_CATEGORY().equalsIgnoreCase("High")) {
									fontofsecondpageRed = resultRed;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/Red.png";
								} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Medium")) {
									fontofsecondpageRed = resultOrange;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/Typical.png";
								} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Low")) {
									fontofsecondpageRed = resultGreen;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/Green.png";
								} else {
									fontofsecondpageRed = resultGray;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/Gray.png";
								}
							} else {
								if (patient.getRISK_CATEGORY().equalsIgnoreCase("High")) {
									fontofsecondpageRed = resultRed;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/red-arrow.png";
								} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Medium")) {
									fontofsecondpageRed = resultOrange;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/orange_arrow.png";
								} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Low")) {
									fontofsecondpageRed = resultGreen;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/green_arrow.png";
								} else {
									fontofsecondpageRed = resultGray;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/Gray.png";
								}
							}
							Image your_risk_imgs = Image.getInstance(your_risk_img);
							your_risk_imgs.scaleToFit(15, 15);
							your_risk_imgs.scalePercent(15);
							PdfPCell FitReportcell3 = new PdfPCell();
							Paragraph fit_para_po = new Paragraph(12);
							fit_para_po.add(new Chunk(patient.getPOSSIBLE_OUTCOME(), fontofsecondpageRed));
							FitReportcell3.addElement(fit_para_po);
							FitReportcell3.setRotation(0);
							// fit_para_po.setIndentationLeft(40f);
							FitReportcell3.setPaddingLeft(7);
							FitReportcell3.setUseAscender(true);
							FitReportcell3.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							FitReportcell3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							FitReportcell3.setBorder(PdfPCell.NO_BORDER);
							FitReportcell3.setBorder(PdfPCell.BOTTOM);
							FitReportcell3.setFixedHeight(50);
							FitReportcell3.setColspan(2);
							FitnessReport.addCell(FitReportcell3);
							PdfPCell FitReportResultSymbol = new PdfPCell();
							Paragraph po_img_fit = new Paragraph(12);
							po_img_fit.add(new Chunk(your_risk_imgs, 0, 0, true));
							po_img_fit.setIndentationRight(25f);
							po_img_fit.setIndentationLeft(10f);
							FitReportResultSymbol.addElement(po_img_fit);
							FitReportResultSymbol.setRotation(0);
							FitReportResultSymbol.setUseAscender(true);
							FitReportResultSymbol.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							FitReportResultSymbol.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							FitReportResultSymbol.setBorder(PdfPCell.NO_BORDER);
							FitReportResultSymbol.setBorder(PdfPCell.BOTTOM);
							FitReportResultSymbol.setFixedHeight(40);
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
							Fit_mean_para.add(new Chunk(patient.getMEANING_OF_HIGH(), krutidev_reg_big));
							Fit_mean_para.setAlignment(Element.ALIGN_JUSTIFIED);
							Fit_mean_para.setIndentationLeft(5f);
							Fit_mean_para.setIndentationRight(5f);
							FitReportcell5.addElement(Fit_mean_para);
							FitReportcell5.setRotation(0);
							FitReportcell5.setUseBorderPadding(true);
							FitReportcell5.setFixedHeight(50);
							FitReportcell5.setColspan(3);
							FitReportcell5.setBorder(PdfPCell.NO_BORDER);
							FitReportcell5.setBorder(PdfPCell.BOTTOM);
							FitnessReport.addCell(FitReportcell5);
							PdfPCell FitReportcell9 = new PdfPCell();
							FitReportcell9 = new PdfPCell(new Phrase(recmd));
							FitReportcell9.setRotation(90);
							FitReportcell9.setBackgroundColor(new BaseColor(219, 205, 147));
							FitReportcell9.setPaddingLeft(6);
							FitReportcell9.setFixedHeight(300);
							FitReportcell9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							FitReportcell9.setBorder(PdfPCell.NO_BORDER);
							FitReportcell9.setBorder(PdfPCell.TOP);
							FitnessReport.addCell(FitReportcell9);
							PdfPCell FitReportcell6 = new PdfPCell();
							Paragraph Fit_remd_para = new Paragraph();
							Fit_remd_para.add(new Chunk(patient.getRECOMMENDATION_HIGH_RISK(), krutidev_reg_big));
							Fit_remd_para.setAlignment(Element.ALIGN_JUSTIFIED);
							Fit_remd_para.setIndentationLeft(5f);
							Fit_remd_para.setIndentationRight(5f);
							FitReportcell6.addElement(Fit_remd_para);
							FitReportcell6.setRotation(0);
							FitReportcell6.setColspan(3);
							FitReportcell6.setUseBorderPadding(true);
							FitReportcell6.setFixedHeight(300);
							FitReportcell6.setBorder(PdfPCell.NO_BORDER);
							FitReportcell6.setBorder(PdfPCell.TOP);
							FitnessReport.addCell(FitReportcell6);
						}
					}
					document.add(FitnessReport);
					document.setMargins(30f, 30f, 20f, 18f);
					document.newPage();
					String Habit_sep_img = "C:/Genetics_IMAGES/v2 Marathi/Habits.jpg";
					Image Habit_sep = Image.getInstance(Habit_sep_img);
					Habit_sep.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
					Habit_sep.setAbsolutePosition(0, 0);
					document.add(Habit_sep);
					document.newPage();
					PdfPTable HabitReport = new PdfPTable(4);
					HabitReport.setWidths(new float[] { 0.7f, 4.0f, 3.5f, 1.0f });
					HabitReport.setWidthPercentage(100);
					HabitReport.setHeaderRows(0);
					HabitReport.setSkipFirstHeader(true);
					HabitReport.setTotalWidth(100);
					HabitReport.getDefaultCell().setBorderWidth(1f);
					HabitReport.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
					for (GeneReportDataPojo patient : patientDatalist) {
						if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Habit")
								&& !(patient.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))) {
							Anchor destAnchorhabit = new Anchor(patient.getPHENOTYPE(), krutidev_bold_title_black);
							destAnchorhabit.setName(patient.getPHENOTYPE());
							destAnchorhabit.setReference("#" + patient.getPHENOTYPE() + "return");
							PdfPCell HabitReportcell1 = new PdfPCell();
							Paragraph destParahabit = new Paragraph();
							destParahabit.add(destAnchorhabit);
							destParahabit.setIndentationLeft(15f);
							HabitReportcell1.addElement(destParahabit);
							HabitReportcell1.setRotation(0);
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
							HabitReportcell7.setFixedHeight(280);
							HabitReportcell7.setPaddingLeft(6);
							HabitReportcell7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							HabitReportcell7.setBorder(PdfPCell.NO_BORDER);
							HabitReportcell7.setBorder(PdfPCell.BOTTOM);
							HabitReportcell7.setPaddingTop(13f);
							HabitReport.addCell(HabitReportcell7);
							PdfPCell HabitReportcell8 = new PdfPCell();
							Paragraph fit_desc = new Paragraph();
							fit_desc.add(new Chunk(patient.getDESCRIPTION(), krutidev_reg_big));
							fit_desc.setAlignment(Element.ALIGN_JUSTIFIED);
							fit_desc.setIndentationLeft(5f);
							fit_desc.setIndentationRight(5f);
							HabitReportcell8.addElement(fit_desc);
							HabitReportcell8.setRotation(0);
							HabitReportcell8.setColspan(3);
							HabitReportcell8.setUseBorderPadding(true);
							HabitReportcell8.setFixedHeight(280);
							HabitReportcell8.setBorder(PdfPCell.NO_BORDER);
							HabitReportcell8.setBorder(PdfPCell.BOTTOM);
							HabitReport.addCell(HabitReportcell8);
							PdfPCell HabitReportcell2 = new PdfPCell();
							HabitReportcell2 = new PdfPCell(new Phrase(YOUR_RESULT));
							HabitReportcell2.setRotation(90);
							HabitReportcell2.setBackgroundColor(new BaseColor(188, 204, 110));
							HabitReportcell2.setFixedHeight(40);
							HabitReportcell2.setPaddingLeft(6);
							HabitReportcell2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							HabitReportcell2.setBorder(PdfPCell.NO_BORDER);
							HabitReportcell2.setBorder(PdfPCell.BOTTOM);
							PdfPCell HabitReportcell3 = new PdfPCell();
							HabitReport.addCell(HabitReportcell2);
							if (REPORT_VERSION.equalsIgnoreCase("v2.1")) {
								if (patient.getRISK_CATEGORY().equalsIgnoreCase("High")) {
									fontofsecondpageRed = resultRed;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/Red.png";
								} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Medium")) {
									fontofsecondpageRed = resultOrange;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/Typical.png";
								} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Low")) {
									fontofsecondpageRed = resultGreen;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/Green.png";
								} else {
									fontofsecondpageRed = resultGray;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/Gray.png";
								}
							} else {
								if (patient.getRISK_CATEGORY().equalsIgnoreCase("High")) {
									fontofsecondpageRed = resultRed;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/red-arrow.png";
								} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Medium")) {
									fontofsecondpageRed = resultOrange;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/orange_arrow.png";
								} else if (patient.getRISK_CATEGORY().equalsIgnoreCase("Low")) {
									fontofsecondpageRed = resultGreen;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/green_arrow.png";
								} else {
									fontofsecondpageRed = resultGray;
									your_risk_img = "C:/Genetics_IMAGES/v2 Marathi/Gray.png";
								}
							}
							Image your_risk_imgs = Image.getInstance(your_risk_img);
							your_risk_imgs.scaleToFit(15, 15);
							your_risk_imgs.scalePercent(15);
							Paragraph habit_op_para = new Paragraph();
							habit_op_para.add(new Chunk(patient.getPOSSIBLE_OUTCOME(), fontofsecondpageRed));
							HabitReportcell3.addElement(habit_op_para);
							HabitReportcell3.setRotation(0);
							habit_op_para.setIndentationLeft(40f);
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
							HabReportResultSymbol.setFixedHeight(50);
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
							Habit_mean_para.add(new Chunk(patient.getMEANING_OF_HIGH(), krutidev_reg_big));
							Habit_mean_para.setAlignment(Element.ALIGN_JUSTIFIED);
							Habit_mean_para.setIndentationLeft(5f);
							Habit_mean_para.setIndentationRight(5f);
							HabitReportcell5.addElement(Habit_mean_para);
							HabitReportcell5.setRotation(0);
							HabitReportcell5.setUseBorderPadding(true);
							HabitReportcell5.setFixedHeight(50);
							HabitReportcell5.setBorder(PdfPCell.NO_BORDER);
							HabitReportcell5.setBorder(PdfPCell.BOTTOM | PdfPCell.TOP);
							HabitReportcell5.setColspan(3);
							HabitReport.addCell(HabitReportcell5);
							PdfPCell HabitReportcell9 = new PdfPCell();
							HabitReportcell9 = new PdfPCell(new Phrase(recmd));
							HabitReportcell9.setRotation(90);
							HabitReportcell9.setBackgroundColor(new BaseColor(188, 204, 110));
							HabitReportcell9.setFixedHeight(50);
							HabitReportcell9.setPaddingLeft(6);
							HabitReportcell9.setFixedHeight(300);
							HabitReportcell9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							HabitReportcell9.setBorder(PdfPCell.NO_BORDER);
							HabitReportcell9.setBorder(PdfPCell.TOP);
							HabitReport.addCell(HabitReportcell9);
							PdfPCell HabitReportcell6 = new PdfPCell();
							Paragraph Habit_recmd_para = new Paragraph();
							Habit_recmd_para.add(new Chunk(patient.getRECOMMENDATION_HIGH_RISK(), krutidev_reg_big));
							Habit_recmd_para.setAlignment(Element.ALIGN_JUSTIFIED);
							Habit_recmd_para.setIndentationLeft(5f);
							Habit_recmd_para.setIndentationRight(5f);
							HabitReportcell6.addElement(Habit_recmd_para);
							HabitReportcell6.setRotation(0);
							HabitReportcell6.setColspan(3);
							HabitReportcell6.setUseBorderPadding(true);
							HabitReportcell6.setFixedHeight(300);
							HabitReportcell6.setBorder(PdfPCell.NO_BORDER);
							HabitReportcell6.setBorder(PdfPCell.TOP);
							HabitReport.addCell(HabitReportcell6);

						}
					}
					document.add(HabitReport);
					document.newPage();
					String food_sep_img = "C:/Genetics_IMAGES/v2 Marathi/Food.jpg";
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
							} else if (fdcount < 88) {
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
							} else if (fdcount < 202) {
								GeneReportDataPojo fd280 = new GeneReportDataPojo();
								fd280.setCATEGORIES(patient.getCATEGORIES());
								fd280.setNAME(patient.getNAME());
								fd280.setSUMMARY(patient.getSUMMARY());
								fd280.setSUB_PRI(patient.getSUB_PRI());
								fd280.setREPORT_STATUS(patient.getREPORT_STATUS());
								Fd6.add(fd280);
								fdcount = fdcount + 1;
							} else if (fdcount < 230) {
								GeneReportDataPojo fd320 = new GeneReportDataPojo();
								fd320.setCATEGORIES(patient.getCATEGORIES());
								fd320.setNAME(patient.getNAME());
								fd320.setSUMMARY(patient.getSUMMARY());
								fd320.setSUB_PRI(patient.getSUB_PRI());
								fd320.setREPORT_STATUS(patient.getREPORT_STATUS());
								Fd7.add(fd320);
								fdcount = fdcount + 1;
							} else if (fdcount < 253) {
								GeneReportDataPojo fd360 = new GeneReportDataPojo();
								fd360.setCATEGORIES(patient.getCATEGORIES());
								fd360.setNAME(patient.getNAME());
								fd360.setSUMMARY(patient.getSUMMARY());
								fd360.setSUB_PRI(patient.getSUB_PRI());
								fd360.setREPORT_STATUS(patient.getREPORT_STATUS());
								Fd8.add(fd360);
								fdcount = fdcount + 1;
							} else if (fdcount < 278) {
								GeneReportDataPojo fd400 = new GeneReportDataPojo();
								fd400.setCATEGORIES(patient.getCATEGORIES());
								fd400.setNAME(patient.getNAME());
								fd400.setSUMMARY(patient.getSUMMARY());
								fd400.setSUB_PRI(patient.getSUB_PRI());
								fd400.setREPORT_STATUS(patient.getREPORT_STATUS());
								Fd9.add(fd400);
								fdcount = fdcount + 1;
							} else if (fdcount < 306) {
								GeneReportDataPojo fd440 = new GeneReportDataPojo();
								fd440.setCATEGORIES(patient.getCATEGORIES());
								fd440.setNAME(patient.getNAME());
								fd440.setSUMMARY(patient.getSUMMARY());
								fd440.setSUB_PRI(patient.getSUB_PRI());
								fd440.setREPORT_STATUS(patient.getREPORT_STATUS());
								Fd10.add(fd440);
								fdcount = fdcount + 1;
							} else if (fdcount < 338) {
								GeneReportDataPojo fd480 = new GeneReportDataPojo();
								fd480.setCATEGORIES(patient.getCATEGORIES());
								fd480.setNAME(patient.getNAME());
								fd480.setSUMMARY(patient.getSUMMARY());
								fd480.setSUB_PRI(patient.getSUB_PRI());
								fd480.setREPORT_STATUS(patient.getREPORT_STATUS());
								Fd11.add(fd480);
								fdcount = fdcount + 1;
							} else if (fdcount > 352) {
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
						document.setMargins(30f, 30f, 20f, 18f);
						document.newPage();
						PdfPTable FoodSourcesReport = new PdfPTable(2);
						FoodSourcesReport.setWidths(new float[] { 5.0f, 4.0f });
						FoodSourcesReport.setWidthPercentage(100);
						FoodSourcesReport.setHeaderRows(1);
						FoodSourcesReport.setTotalWidth(100);
						FoodSourcesReport.getDefaultCell().setBorderWidth(1f);
						FoodSourcesReport.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
						String[] FoodSourcesReport_header = new String[] { "vUu inkFkkZps L=ksr" };
						FoodSourcesReport.setSplitLate(false);
						for (String foodhead : FoodSourcesReport_header) {
							PdfPCell food_headerCell = new PdfPCell();
							food_headerCell = new PdfPCell(new Phrase(foodhead, krutidev_reg_header));
							food_headerCell.setBackgroundColor(new BaseColor(214, 186, 159));
							food_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							food_headerCell.setFixedHeight(35);
							food_headerCell.setColspan(2);
							food_headerCell.setBorder(PdfPCell.NO_BORDER);
							food_headerCell.setBorder(PdfPCell.BOTTOM);
							FoodSourcesReport.addCell(food_headerCell);
						}
						for (GeneReportDataPojo foodobj : fdData) {
							if (foodobj.getSUB_PRI() != null && foodobj.getSUB_PRI() == 1) {
								if (!foodobj.getSUMMARY().equalsIgnoreCase("ykxw ukgh")) {
									PdfPCell FoodSourcesReportCell1 = new PdfPCell();
									Paragraph FD_cat = new Paragraph();
									FD_cat.add(new Chunk(foodobj.getCATEGORIES(), krutidev_reg_big));
									FD_cat.setAlignment(Element.ALIGN_MIDDLE);
									FoodSourcesReportCell1.addElement(FD_cat);
									FoodSourcesReportCell1.setBackgroundColor(new BaseColor(252, 213, 180));
									FoodSourcesReportCell1.setPaddingLeft(5);
									FoodSourcesReportCell1.setUseAscender(true);
									FoodSourcesReportCell1.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
									FoodSourcesReportCell1.setFixedHeight(20);
									FoodSourcesReportCell1.setBorder(PdfPCell.NO_BORDER);
									FoodSourcesReportCell1.setBorder(PdfPCell.BOTTOM | PdfPCell.RIGHT | PdfPCell.TOP);
									FoodSourcesReport.addCell(FoodSourcesReportCell1);
									PdfPCell FoodSourcesReportCell2 = new PdfPCell();
									Paragraph SUB_cat = new Paragraph();
									SUB_cat.add(new Chunk(foodobj.getREPORT_STATUS(), krutidev_reg_big));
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
									phe_cat.add(new Chunk(foodobj.getCATEGORIES(), krutidev_reg_big));
									phe_cat.setAlignment(Element.ALIGN_MIDDLE);
									FoodSourcesReportCell1.addElement(phe_cat);
									FoodSourcesReportCell1.setBackgroundColor(new BaseColor(252, 213, 180));
									FoodSourcesReportCell1.setPaddingLeft(20);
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
							if (!foodobj.getSUMMARY().equalsIgnoreCase("ykxw ukgh")) {
								if ((foodobj.getNAME().equalsIgnoreCase("vkbZLM Vh ¼å feyh½"))
										&& (foodobj.getSUMMARY().contains("33 xzW"))) {
									PdfPCell FoodSourcesReportCell3 = new PdfPCell();
									Paragraph src_name_para = new Paragraph();
									src_name_para.add(new Chunk(foodobj.getNAME(), krutidev_reg_big));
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
									amt_para.add(new Chunk(foodobj.getSUMMARY(), krutidev_reg_big));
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
									table_para.add(new Chunk("fVi % ", krutidev_reg_big));
									table_para.add(new Chunk("\n ,elhth % ek;Øksxzke ¼ ,eth ¾ ååå ,elhth½",
											krutidev_reg_big));
									table_para.add(new Chunk(
											"\n vk;;w % vkarjjk\"Vªh; ;qfuV ¼tSfod fØ;kdykikaps ,d mik; vkf.k çR;sd inkFkkZlkBh osxGs vkgs-½",
											krutidev_reg_big));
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
									src_name_para.add(new Chunk(foodobj.getNAME(), krutidev_reg_big));
									src_name_para.setAlignment(Element.ALIGN_MIDDLE);
									FoodSourcesReportCell3.addElement(src_name_para);
									FoodSourcesReportCell3.setPaddingLeft(5);
									FoodSourcesReportCell3.setUseAscender(true);
									FoodSourcesReportCell3.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
									FoodSourcesReportCell3.setFixedHeight(5);
									FoodSourcesReportCell3.setBorder(PdfPCell.NO_BORDER);
									FoodSourcesReportCell3.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM | PdfPCell.RIGHT);
									FoodSourcesReport.addCell(FoodSourcesReportCell3);
									PdfPCell FoodSourcesReportCell4 = new PdfPCell();
									Paragraph amt_para = new Paragraph();
									amt_para.add(new Chunk(foodobj.getSUMMARY(), krutidev_reg_big));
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
								src_name_para.add(new Chunk(foodobj.getNAME(), krutidev_reg_big));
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
					String gloss_sep_img = "C:/Genetics_IMAGES/v2 Marathi/Gloss.jpg";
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
						document.setMargins(30f, 30f, 20f, 18f);
						document.newPage();
						PdfPTable glossaryTable = new PdfPTable(2);
						glossaryTable.setWidths(new float[] { 3.0f, 6.0f });
						glossaryTable.setHeaderRows(1);
						glossaryTable.setWidthPercentage(100);
						glossaryTable.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
						glossaryTable.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
						glossaryTable.getDefaultCell().setBorderWidth(1f);
						glossaryTable.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
						String[] glossary_header = new String[] { "'kCnkFkZ" };
						glossaryTable.setSplitLate(false);
						for (String gloshead : glossary_header) {
							PdfPCell glossary_headerCell = new PdfPCell();
							glossary_headerCell = new PdfPCell(new Phrase(gloshead, krutidev_reg_header));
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
							glossary_gene_cell = new PdfPCell(new Phrase(gloobj.getNAME(), krutidev_reg_big));
							glossary_gene_cell.setPaddingLeft(20);
							glossary_gene_cell.setUseAscender(true);
							glossary_gene_cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							glossary_gene_cell.setBorder(PdfPCell.NO_BORDER);
							glossary_gene_cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM | PdfPCell.RIGHT);
							glossaryTable.addCell(glossary_gene_cell);
							PdfPCell glossary_gene_cell_desc = new PdfPCell();
							Paragraph glossary_gene_cell_desc_para = new Paragraph(12);
							glossary_gene_cell_desc_para.setAlignment(Element.ALIGN_JUSTIFIED);
							glossary_gene_cell_desc_para.add(new Chunk(gloobj.getSUMMARY(), krutidev_reg_big));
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
					document.setMargins(30f, 30f, 20f, 18f);
					document.newPage();
					PdfPTable HindiRefTable = new PdfPTable(2);
					HindiRefTable.setWidths(new float[] { 5.0f, 4.0f });
					HindiRefTable.setHeaderRows(1);
					HindiRefTable.setWidthPercentage(100);
					HindiRefTable.getDefaultCell().setBorderWidth(1f);
					HindiRefTable.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
					HindiRefTable.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
					HindiRefTable.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
					String[] HindiRef_header = new String[] { "dkgh 'kCnkaph lkekU; ejkBh ukos",
							"vgokykr okijysyk 'kCn", "lkekU; uko" };
					for (String hinhead : HindiRef_header) {
						PdfPCell hindiRef_headerCell = new PdfPCell();
						if (hinhead.equalsIgnoreCase("dkgh 'kCnkaph lkekU; ejkBh ukos")) {
							hindiRef_headerCell = new PdfPCell(
									new Phrase("dkgh 'kCnkaph lkekU; ejkBh ukos", krutidev_reg_header));
							hindiRef_headerCell.setBackgroundColor(new BaseColor(214, 186, 159));
							hindiRef_headerCell.setUseAscender(true);
							hindiRef_headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							;
							hindiRef_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							hindiRef_headerCell.setColspan(2);
							hindiRef_headerCell.setFixedHeight(35);
							hindiRef_headerCell.setBorder(PdfPCell.NO_BORDER);
							hindiRef_headerCell.setBorder(PdfPCell.BOTTOM);
						} else {
							hindiRef_headerCell = new PdfPCell(new Phrase(hinhead, krutidev_bold_header));
							hindiRef_headerCell.setBackgroundColor(new BaseColor(251, 223, 151));
							hindiRef_headerCell.setUseAscender(true);
							hindiRef_headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							hindiRef_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							hindiRef_headerCell.setFixedHeight(25);
							hindiRef_headerCell.setBorder(PdfPCell.NO_BORDER);
							if (hinhead.equalsIgnoreCase("vgokykr okijysyk 'kCn")) {
								hindiRef_headerCell.setBorder(PdfPCell.BOTTOM | PdfPCell.RIGHT);
							} else {
								hindiRef_headerCell.setBorder(PdfPCell.BOTTOM);
							}
						}
						HindiRefTable.addCell(hindiRef_headerCell);
					}
					for (GeneReportDataPojo hrbj : HindiRef) {
						PdfPCell hindiRef_gene_cell = new PdfPCell();
						hindiRef_gene_cell = new PdfPCell(new Phrase(hrbj.getNAME(), krutidev_reg_big));
						hindiRef_gene_cell.setUseAscender(true);
						hindiRef_gene_cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						hindiRef_gene_cell.setPaddingLeft(20);
						hindiRef_gene_cell.setFixedHeight(25);
						hindiRef_gene_cell.setBorder(PdfPCell.NO_BORDER);
						hindiRef_gene_cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM | PdfPCell.RIGHT);
						HindiRefTable.addCell(hindiRef_gene_cell);
						PdfPCell hindiRef_gene_cell_desc = new PdfPCell();
						Paragraph hindi_gene_cell_desc_para = new Paragraph(12);
						hindi_gene_cell_desc_para.add(new Chunk(hrbj.getSUMMARY(), krutidev_reg_big));
						hindiRef_gene_cell_desc.addElement(hindi_gene_cell_desc_para);
						hindiRef_gene_cell_desc.setPaddingLeft(5);
						hindiRef_gene_cell_desc.setUseAscender(true);
						hindiRef_gene_cell_desc.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
						hindiRef_gene_cell_desc.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						hindiRef_gene_cell_desc.setFixedHeight(25);
						hindiRef_gene_cell_desc.setBorder(PdfPCell.NO_BORDER);
						hindiRef_gene_cell_desc.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
						HindiRefTable.addCell(hindiRef_gene_cell_desc);
					}
					document.add(HindiRefTable);
					List<GeneReportDataPojo> patientHealthGeneData = null;
					for (int i = 0; i < 2; i++) {
						if (i == 0) {
							patientHealthGeneData = patienthealthDatalist8;
						} else if (i == 1) {
							if (i == 1 && patienthealthDatalist12.size() > 1 && REPORT_VERSION.equalsIgnoreCase("v2")) {
								patientHealthGeneData = patienthealthDatalist9;
								// break ;
							} else {
								System.out.println("should exist");
								break;
							}
						}
						document.setMargins(30f, 30f, 20f, 18f);
						document.newPage();
						PdfPTable health_gene_table = new PdfPTable(2);
						health_gene_table.setWidths(new float[] { 4.0f, 5.0f });
						health_gene_table.setHeaderRows(1);
						health_gene_table.setWidthPercentage(100);
						health_gene_table.getDefaultCell().setBorderWidth(1f);
						health_gene_table.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
						health_gene_table.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
						String[] health_gene_header = new String[] { "vkjksX;", "vktkj", "pkp.kh dsysys thUl" };
						report3.setSplitLate(false);
						for (String column_health_gene_header : health_gene_header) {
							PdfPCell health_gene_headerCell = new PdfPCell();
							if (column_health_gene_header.equalsIgnoreCase("vkjksX;")) {
								health_gene_headerCell = new PdfPCell(new Phrase("vkjksX;", krutidev_reg_header));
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
										&& column_health_gene_header.equalsIgnoreCase("vktkj")) {
									health_gene_headerCell = new PdfPCell(new Phrase("iWjkehVj", krutidev_bold_header));
								} else {
									health_gene_headerCell = new PdfPCell(
											new Phrase(column_health_gene_header, krutidev_bold_header));
								}
								health_gene_headerCell.setBackgroundColor(new BaseColor(251, 223, 151));
								health_gene_headerCell.setUseAscender(true);
								health_gene_headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
								health_gene_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								health_gene_headerCell.setFixedHeight(35);
								if (column_health_gene_header.equalsIgnoreCase("vktkj")) {
									health_gene_headerCell.setBorder(PdfPCell.BOTTOM | PdfPCell.RIGHT);
								} else {
									health_gene_headerCell.setBorder(PdfPCell.BOTTOM);
								}
							}
							health_gene_table.addCell(health_gene_headerCell);
						}
						for (GeneReportDataPojo patient : patientHealthGeneData) {
							PdfPCell health_gene_cell = new PdfPCell();
							health_gene_cell = new PdfPCell(new Phrase(patient.getPHENOTYPE(), krutidev_reg_big));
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
							health_gene_cell_VAL.setPaddingRight(5f);
							health_gene_cell_VAL.setUseAscender(true);
							health_gene_cell_VAL.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							health_gene_cell_VAL.setBorder(PdfPCell.NO_BORDER);
							health_gene_cell_VAL.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
							health_gene_table.addCell(health_gene_cell_VAL);
						}
						document.add(health_gene_table);
					}
					List<GeneReportDataPojo> patientNutriGeneData = null;
					for (int i = 0; i < 2; i++) {
						if (i == 0) {
							patientNutriGeneData = patienthealthDatalist11;
						} else if (i == 1) {
							if (i == 1 && patienthealthDatalist12.size() > 1 && REPORT_VERSION.equalsIgnoreCase("v2")) {
								patientNutriGeneData = patienthealthDatalist12;
								// break ;
							} else {
								System.out.println("should exist");
								break;
							}
						}
						document.setMargins(30f, 30f, 20f, 18f);
						document.newPage();
						PdfPTable nutri_gene_table = new PdfPTable(2);
						nutri_gene_table.setWidths(new float[] { 4.0f, 5.0f });
						nutri_gene_table.setHeaderRows(1);
						nutri_gene_table.setWidthPercentage(100);
						nutri_gene_table.getDefaultCell().setBorderWidth(1f);
						nutri_gene_table.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
						String[] nutri_gene_header = new String[] { "iks\"k.k", "xq.k/keZ", "pkp.kh dsysys thUl" };
						nutri_gene_table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
						nutri_gene_table.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
						report3.setSplitLate(false);
						for (String columnfitness_gene_header : nutri_gene_header) {
							PdfPCell nutri_gene_headerCell = new PdfPCell();
							if (columnfitness_gene_header.equalsIgnoreCase("iks\"k.k")) {
								nutri_gene_headerCell = new PdfPCell(new Phrase("iks\"k.k", krutidev_reg_header));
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
										new Phrase(columnfitness_gene_header, krutidev_bold_header));
								nutri_gene_headerCell.setBackgroundColor(new BaseColor(251, 223, 151));
								nutri_gene_headerCell.setUseAscender(true);
								nutri_gene_headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
								nutri_gene_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								nutri_gene_headerCell.setFixedHeight(35);
								if (columnfitness_gene_header.equalsIgnoreCase("xq.k/keZ")) {
									nutri_gene_headerCell.setBorder(PdfPCell.BOTTOM | PdfPCell.RIGHT);
								} else {
									nutri_gene_headerCell.setBorder(PdfPCell.BOTTOM);
								}
							}
							nutri_gene_table.addCell(nutri_gene_headerCell);
						}
						for (GeneReportDataPojo patient : patientNutriGeneData) {
							PdfPCell nutri_gene_cell = new PdfPCell();
							nutri_gene_cell = new PdfPCell(new Phrase(patient.getPHENOTYPE(), krutidev_reg_big));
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
					document.setMargins(30f, 30f, 20f, 18f);
					document.newPage();
					PdfPTable fitness_gene_table = new PdfPTable(2);
					fitness_gene_table.setWidths(new float[] { 4.0f, 5.0f });
					fitness_gene_table.setWidthPercentage(100);
					String[] fitness_gene_header = new String[] { "fQVusl", "xq.k/keZ", "pkp.kh dsysys thUl" };
					fitness_gene_table.setHeaderRows(2);
					fitness_gene_table.setTotalWidth(100);
					fitness_gene_table.getDefaultCell().setBorderWidth(1f);
					fitness_gene_table.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
					fitness_gene_table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
					fitness_gene_table.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
					for (String columnfitness_gene_header : fitness_gene_header) {
						PdfPCell fitness_gene_headerCell = new PdfPCell();
						if (columnfitness_gene_header.equalsIgnoreCase("fQVusl")) {
							fitness_gene_headerCell = new PdfPCell(new Phrase("fQVusl", krutidev_reg_header));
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
									new Phrase(columnfitness_gene_header, krutidev_bold_header));
							fitness_gene_headerCell.setBackgroundColor(new BaseColor(251, 223, 151));
							fitness_gene_headerCell.setUseAscender(true);
							fitness_gene_headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							fitness_gene_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							fitness_gene_headerCell.setFixedHeight(35);
							if (columnfitness_gene_header.equalsIgnoreCase("xq.k/keZ")) {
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
							fitness_gene_cell = new PdfPCell(new Phrase(patient.getPHENOTYPE(), krutidev_reg_big));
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
					document.setMargins(30f, 30f, 20f, 18f);
					document.newPage();
					PdfPTable Habit_gene_table = new PdfPTable(2);
					Habit_gene_table.setWidths(new float[] { 4.0f, 5.0f });
					Habit_gene_table.setWidthPercentage(100);
					String[] Habit_gene_header = new String[] { "lo;h", "xq.k/keZ", "pkp.kh dsysys thUl" };
					Habit_gene_table.setHeaderRows(2);
					Habit_gene_table.setTotalWidth(100);
					Habit_gene_table.getDefaultCell().setBorderWidth(1f);
					Habit_gene_table.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);
					Habit_gene_table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
					Habit_gene_table.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
					for (String columnfitness_gene_header : Habit_gene_header) {
						PdfPCell habit_gene_headerCell = new PdfPCell();
						if (columnfitness_gene_header.equalsIgnoreCase("lo;h")) {
							habit_gene_headerCell = new PdfPCell(new Phrase("lo;h", krutidev_reg_header));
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
									new Phrase(columnfitness_gene_header, krutidev_bold_header));
							habit_gene_headerCell.setBackgroundColor(new BaseColor(251, 223, 151));
							habit_gene_headerCell.setUseAscender(true);
							habit_gene_headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
							habit_gene_headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							habit_gene_headerCell.setFixedHeight(35);
							if (columnfitness_gene_header.equalsIgnoreCase("xq.k/keZ")) {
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
							habit_gene_cell = new PdfPCell(new Phrase(patient.getPHENOTYPE(), krutidev_reg_big));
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
					document.setMargins(30f, 30f, 20f, 18f);
					document.newPage();
					String disclaim = "C:/Genetics_IMAGES/v2 Marathi/disclaimer.png";
					Image disc = Image.getInstance(disclaim);
					disc.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(),
							90);
					document.add(disc);
					document.add(new Paragraph("\n"));
					Paragraph discliamerpara = null;
					if (REPORT_VERSION.equalsIgnoreCase("v2")) {
						discliamerpara = new Paragraph(
								"ekuoh ftukseP;k Mh,u,eèkhy tuqdh; èkksds fdaok fofoèk vktkj vkf.k@fdaok xq.kèkekZauqlkj vlysys çfrfØ;kRed Qjdkph rikl.kh dj.;klkBh ;k pkp.;k oS|dh;jhR;k lacafèkr fuoMd vls tuqdh; Qjd n'kZorkr- ;k pkp.;kaph iq\"Vh dj.;klkBh vk.k[kh pkp.;k vkf.k dks.krhgh —rh dj.;kiwoÊ M‚DVjkapk lYyk ?ks.ks vko';d vlrs vkf.k baMl R;klkBh tckcnkj vl.kkj ukgh- tuqdh; ifjfLFkrho:u O;ähP;k tuqdh; èkksD;kaph dYiuk ;s.;kph 'kD;rk Qkjp deh vlrs- ,[kk|k fof'k\"V vktkjkeè;s tuqdh; èkksds vftckr ulY;kps MsVko:u fnlr vlY;kl R;kpk vFkZ rh O;äh R;k fof'k\"V vktkjkiklwu iw.kZr% lqjf{kr vkgs vlk gksr ukgh- R;kpçek.ks tj MsVkeè;s ,[kk|k fof'k\"V vktkjkyk tuqdh; èkksdk vlY;kl R;kpk vFkZ rks vktkj fuf'pri.ks gksbZyp vlk ns[khy gksr ukgh- ,[kk|k O;ähyk ,[kknk fof'k\"V vktkj gks.;kph 'kD;rk gh cgqrsdnk R;kP;k@frP;k thou'kSyh vkf.k brj ?kVdkaoj vkèkkfjr vlrs- tuqdh; ekfgrh gh O;ähP;k dsoG vfLrÙokckcr fp=.k dj.;kpk ,d ?kVd vlrs- tuqdh; ekfgrh letwu ?ks.;kph tkx:drk ok<hl ykxysyh vkgs vkf.k baMl tuqdh; ?kVdkaP;k lgHkkxkiSdh FkksMîkQkj ?kVdkaP;k lgHkkxkpk vFkZ ykow 'kdrs vkf.k loZ ?kVd y{kkr ?ksÅu vkjksX; vFkok vktkjkph l|fLFkrh dk; vkgs rs dsoG çf'kf{kr M‚DVj fdaok brj oS|dh; lsok ns.kkjs lkaxw 'kdrhy- R;kuarj  baMl P;k lsok baMl P;k Hkkxhnkjkaps fof'k\"V {ks=kaeè;s vlysY;k R;kaP;k çkfo.;koj eksBîk çek.kkr voyacwu vkgsr T;keqGs pkp.khP;k ifj.kkekaeè;s dkgh Qjd vk<Gwu ;sÅ 'kdrhy- v'kk QjdkalkBh fdaok lOgZlZeè;s >kysY;k fc?kkMkeqGs fdaok MsVk u\"V gks.;keqGs vFkok v'kk çdkjP;k dks.kR;kgh fu;a=.kkckgsj vlysY;k nq?kZVuseqGs rqeP;k ueqU;kaps vFkok brj dks.kR;kgh ekfgrhP;k >kysY;k uqdlkuklkBh baMl tckcnkj vl.kkj ukgh- pkp.kh ?ks.kkjh O;äh R;kyk@fryk brj dqBY;kgh oS|dh; lsok çnkrk fdaok M‚DVjdMwu ;kvkèkh bykt dj.;kr vkysY;k nq[k.;kalkBh fdaok vktkji.kkalkBh feGr vlysyk lYyk iq<sgh ?ksr jkghy- baMlpk vgoky] lwpuk d‚y] tuqdh; leqins'ku d‚y gs vkf.k brj baMllsok i;kZ;h mís'kklkBh vlwu R;keqGs O;kolkf;d oS|dh; lYyk] funku fdaok mipkj ;k ?kVdka,soth dsys tkÅ 'kdr ukgh- ykxw vlysY;k dk;|kP;k 'kD; frrD;k vfèkd çek.kkr baMl iqjor vlysY;k lsok dks.kR;kgh O;ä fdaok vO;ä Lo:ikrhy gehaf'kok;] T;keè;s O;kikjkfèkf\"Br geh] ,[kk|k mís'kklkBh ;ksX; Bj.kkjs fdaok mYya?ku u djrk ;s.;kP;k Lo:ikrhy vkgs-",
								krutidev_reg_dis);
					} else {
						discliamerpara = new Paragraph(
								"These Tests screen for select clinically relevant genetic variations in human genomic DNA to assess genetic risk or predisposition to various diseases and/or traits. These Tests may require further confirmatory tests and advice of a qualified medical practitioner before any action is taken and Indus shall not be responsible for the same. Genetic risks are merely indicators of the genetic condition of the individual. If data indicates no substantial genetic risk for a particular disease or condition, it does not imply complete protection of that individual from that particular disease. Similarly, if data indicates a substantial genetic risk for a particular disease or condition, it does not imply certainty to develop the disease or condition. The likelihood of an individual developing a particular health condition is substantially dependent on his/her lifestyle and other factors. Genetics is only part of the picture of any individual's state of being. Also, the understanding of genetic information is rapidly evolving and at any given time Indus can only comprehend part of the picture of the role of genetics, and only a trained physician or other health care provider can assess current state of health or disease, taking into account all the factors. Further, Indusâ€™s services are largely dependent on the assistance provided by Indusâ€™s partners depending upon their expertise in the relevant areas which shall cause certain variations in the Test results. Indus shall not be responsible for such variations or for the loss of your Samples or any information, due to malfunction or destruction of data servers or other catastrophic events beyond our control. The individual taking the test shall continue seeking any advice or treatment that he/she has been availing from any other qualified healthcare provider or qualified medical practitioner for any previously diagnosed ailments or disease. No part of Indusâ€™s services including but not limited to the reports, instructions call, genetic counselling call are intended as a substitute for, nor does it replace, professional medical advice, diagnosis, or treatment. To the maximum extent permitted by applicable law, the services of Indus are provided without warranties of any kind, whether express or implied, including, but not limited to, implied warranties of merchantability, fitness for a purpose, or non-infringement.",
								calibrifonttablelight);
					}
					discliamerpara.setSpacingAfter(10);
					discliamerpara.setAlignment(Element.ALIGN_JUSTIFIED);
					discliamerpara.setIndentationLeft(20f);
					discliamerpara.setIndentationRight(20f);
					document.add(discliamerpara);
					document.newPage();
					String lastimg = "C:/Genetics_IMAGES/v2 Marathi/Last Page.jpg";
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
				String SFTPWORKINGDIR = "/Genetic_SFTP/";

				if (barcodelistobj.getREPORT_VERSION().equalsIgnoreCase("v2")) {
					SFTPWORKINGDIR = "/Genetic_SFTP/V2/MARATHI/";
				} else {
					SFTPWORKINGDIR = "/Genetic_SFTP/V2.1/ENGLISH/";
				}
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
							// System.out.println("dir" + SFTPWORKINGDIR + dir);
							attrs = channelSftp.stat(SFTPWORKINGDIR + dir);

						} catch (Exception e) {
							System.out.println(SFTPWORKINGDIR + dir + " not found");
							e.printStackTrace();
						}

						if (attrs != null) {
							System.out.println("Directory exists IsDir=" + attrs.isDir());

							SFTPWORKINGDIR = SFTPWORKINGDIR + dir + "/";
							channelSftp.cd(SFTPWORKINGDIR);
							String fileoffinalreport = fileval.getAbsolutePath();
							channelSftp.put(fileoffinalreport, SFTPWORKINGDIR, ChannelSftp.OVERWRITE);
							result = "Sucess";

						} else {
							channelSftp.cd(SFTPWORKINGDIR);
							System.out.println("Creating dir " + dir);
							channelSftp.mkdir(dir);
							System.out.println("SFTPWORKINGDIR" + SFTPWORKINGDIR);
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

				System.out.println("result" + result);

				if (result.equalsIgnoreCase("Sucess")) {
					SFTPWORKINGDIR = "//172.16.1.252" + SFTPWORKINGDIR + "/" + Barcode + "_" + Name + ".Pdf";
					if (geneticService.updatreportstatus(barcodeno, "Approvedbulk", "English",
							barcodelistobj.getREPORT_VERSION(), SFTPWORKINGDIR)) {
						if (geneticService.updatreportstatusfollowupmaster(barcodeno, "Approvedbulk", "Bulk Proceed",
								"Marathi", barcodelistobj.getREPORT_VERSION())) {
							geneticService.UpdateFileSendStatus(barcodeno, "English",
									barcodelistobj.getREPORT_VERSION());
						}
					}
				} else {
					System.out.println("something wrong  status");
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
