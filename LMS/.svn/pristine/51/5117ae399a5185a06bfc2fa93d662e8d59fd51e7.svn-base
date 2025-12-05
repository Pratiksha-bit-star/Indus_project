package com.indus.source.export;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.text.WordUtils;

import jxl.common.Logger;

import com.indus.source.form.GeneReportDataPojo;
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

public class GeneticsPdfReportMarathi extends AbstractITextPdfView implements PdfPCellEvent {

	public String Report_name = "C:\\Genetics.pdf";
	String healthpopulationimage = "C:/Genetics_IMAGES/greendoll.jpg";
	Font fontoftable = new Font(FontFamily.HELVETICA, 7.0f, Font.NORMAL, BaseColor.BLACK);
	Font calibry = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 10);
	Font calibry_small = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 8);
	Font krutidev_reg = FontFactory.getFont("C:/Windows/Fonts/K010.TTF", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 9);
	Font krutidev_small_bold= FontFactory.getFont("C:/Windows/Fonts/Krutidev_040_bold.TTF", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 9);
	Font krutidev_reg_big = FontFactory.getFont("C:/Windows/Fonts/K010.TTF", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 12);
	Font krutidev_reg_medium = FontFactory.getFont("C:/Windows/Fonts/K010.TTF", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 11);
	Font krutidev_40italic_bold = FontFactory.getFont(
			"C:/Windows/Fonts/Kruti Dev 010 Bold Italic.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 12, 0, BaseColor.BLACK);
	
	Font krutidev_reg_header = FontFactory.getFont("C:/Windows/Fonts/Krutidev_060_bold.TTF", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 28);
	Font krutidev_bold = FontFactory.getFont("C:/Windows/Fonts/Krutidev_060_bold.TTF", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 16, 0, BaseColor.BLACK);
	Font krutidev_bold_WHITE = FontFactory.getFont("C:/Windows/Fonts/Krutidev_060_bold.TTF", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 16, 0, BaseColor.WHITE);
	Font krutidev_bold_small = FontFactory.getFont("C:/Windows/Fonts/K010.TTF", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 10);
	Font krutidev_bold_diseasename = FontFactory.getFont("C:/Windows/Fonts/Kruti Dev 501 Bold.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 20, 0, BaseColor.BLACK);
	Font krutidev__small = FontFactory.getFont("C:/Windows/Fonts/Kruti Dev 501 Bold.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 12, 0, BaseColor.BLACK);
	Font kruti_red = FontFactory.getFont(
			"C:/Windows/Fonts/Krutidev_060_bold.TTF", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 12, 0, new BaseColor(209, 35, 42));
	Font kruti_green = FontFactory.getFont(
			"C:/Windows/Fonts/Krutidev_060_bold.TTF", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 12, 0, new BaseColor(152, 188, 60));
	Font kruti_orange = FontFactory.getFont(
			"C:/Windows/Fonts/Krutidev_060_bold.TTF", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 12, 0, new BaseColor(245, 131, 69));
	Font kruti_black = FontFactory.getFont(
			"C:/Windows/Fonts/Krutidev_060_bold.TTF", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 12, 0, BaseColor.BLACK);
	Font calibrifontoftableboldheader = FontFactory.getFont("C:/Windows/Fonts/calibrib_0.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 15, 0, BaseColor.WHITE);
	Font calibriregulartableoutcome = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 10);
	protected void buildPdfDocument(Map<String, Object> model, Document document, PdfWriter writer,
			HttpServletRequest req, HttpServletResponse response) throws Exception {

		@SuppressWarnings("unchecked")
		String PrintStatus="inactive";
		List<GeneReportDataPojo> patientDatalist = (List<GeneReportDataPojo>) model.get("GeneticspatientData");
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
		String IMG1 = "C:/Genetics_IMAGES/Marathi/report.png";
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
		Paragraph nameval = new Paragraph(WordUtils.capitalizeFully(patientDatalist.get(0).getNAME().trim()),
				fontoftable);
		// Paragraph nameval = new Paragraph("LastName FirstName",fontoftable);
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
		document.setMargins(45f,45f,20f,18f);
		document.newPage();
		document.add(header_img);
        if(PrintStatus.equalsIgnoreCase("active"))
        {
	     document.setMargins(45f,45f,20f,18f);
	       document.newPage();
          }
		String IMG3 = "C:/Genetics_IMAGES/Marathi/understanding-report.png";
		Image img3 = Image.getInstance(IMG3);
		img3.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), 150);
		document.add(img3);

		 
	 

		Paragraph paragraph = new Paragraph("rqeps vkjksX; gk rqeph thou'kSyh vkf.k thUlP;k jpuspk xq.kkdkj vlrks- thUl rqEgkyk fof'k\"V jksxkaiklwu vlysyk /kksdk@rqeP;k 'kjhjkpk R;kdMs vlysyk dy vkf.k xq.k/keZ lkaxrkr rj thou'kSyh rqEgkyk vlysY;k vkuqokaf'kd /kksD;kaph çdV y{k.ks rqEgh ok<or vkgkr dk ;kfo\"k;h lkaxrs- Mh,u, okbZt e/;s vkEgh rqeps tsusfVDl fpUgkafdr dsys vkgsr T;krwu rqeP;k 'kjhjkps vkjksX;] vkgkj vkf.k ranq#Lrh rhu eq[; Hkkxkaoj vk/kkfjr O;fäxr fjiksVZ r;kj dsyk tkrks- [kkyh fnysY;k dkgh fVik rqEgkyk rqepk Mh,u,okbZt tsusfVd fjiksVZ letwu ?ks.;kr enr djsy-",krutidev_reg_big);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setSpacingAfter(8);
		paragraph.setLeading(15);
		document.add(paragraph);
		paragraph = new Paragraph("ek>s vkjksX; letwu ?ks.;klkBh eyk ek÷;k Mh,u,fo\"k;hph ekfgrh d'kh mi;qä Bjrs\\",
				krutidev__small);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setLeading(15);
		document.add(paragraph);
		Paragraph Com_para = new Paragraph(10);
		Com_para.add(new Chunk("rqepk Mh,u, vWMsfuu ¼,½] Fkk;feu ¼Vh½] XokukbZu ¼th½] lk;Vksflu ¼lh½ v'kk pkj U;wfDy;ksVkbZMlus cuysyk vlrks- gs pkj U;wfDy;ksVkbZMl rqeP;k Mh,u,ph ewGk{kjs vlrkr- ák pkj v{kjkaP;k lewgkrwu thUl r;kj gksrkr vkf.k v'kk thUlP;k lapkyk ftuksVkbZi Eg.krkr- ftuksVkbZi U;wfDy;ksVkbZMl e/khy@v{kjkae/khy NksVs NksVs Qjd rqEgkyk ,desokfnOrh; cuorkr- mnkgj.kkFkZ" , krutidev_reg_big));
		Com_para.add(new Chunk(" CAT, BAT ", calibry));
		Com_para.add(new Chunk("vkf.k", krutidev_reg_big));
		Com_para.add(new Chunk(" RAT ", calibry));
		Com_para.add(new Chunk(";k 'kCnkaph rqyuk djk- ,d v{kj lksMys rj ;k rhu 'kCnkarhy ckdhph v{kjs leku vkgsr i.k R;k ,dk v{kjkus 'kCnkapk vFkZ cnyrks- Mh,u,okbZt tsusfVd rikl.khr] rqEgkyk tsusfVDl–\"Vîk vf}rh; cuo.kkjs vls NksVs Qjd vkEgh 'kks/kwu dk<rks- ,dk v{kjkps@U;wfDy;ksVkbZMps gs Qjd rqeP;k 'kjhjkr fpUgkafdr dsysys vlrkr T;kauk flaxy U;wfDy;ksVkbZM i‚fye‚QhZ>e ¼,l,uih½ vls Eg.krkr- gs NksVs Qjd fdaok osxGs ,l,uiht vksG[kwu dk<.;kP;k ra=kyk ftuksVk;fiax Eg.krkr- ák fjiksVZe/;s vkEgh rqepk Mh,u, ftuksVkbZi d:u ,l,uiht vksG[kwu dk<ys vkgsr ts rqepk tuqdh; dy@fofo/k jksxkadMwu rqEgkyk mn~Hkow 'kd.kkjk /kksdk vkf.k rqeP;k 'kjhjkps iks\"k.k@ranq#Lrhps xq.k/keZ bR;knh ?kVdkaoj çHkko ikMrs-", krutidev_reg_big));
		Com_para.setAlignment(Element.ALIGN_LEFT);
		Com_para.setAlignment(Element.ALIGN_JUSTIFIED);
		Com_para.setSpacingAfter(8);
		Com_para.setLeading(15);
		document.add(Com_para);
		paragraph = new Paragraph("eh ek>k vkjksX; fjiksVZ dlk letwu ?;kok\\", krutidev__small);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setLeading(15);
		document.add(paragraph);
		paragraph = new Paragraph("vkjksX; fjiksVZe/;s] vkEgh rqeP;k fofo/k ,l,uiht ps fo'ys\"k.k dsys vkgs vkf.k fofo/k jksxkadMs vlysyk dy fdaok R;kiklwu rqEgkyk vlysyk tsusfVd /kksdk ;kaps ekstekiu ;k fjiksVZe/kwu dsys vkgs- vkEgh rhu ?kVdkaps fjiksVZl fnys vkgsr- ", krutidev_reg_big);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setLeading(15);
		document.add(paragraph);
		Paragraph Com_para1 = new Paragraph(10);
		Com_para1.add(new Chunk("1- oS;fäd tks[khe ¼i‚fytsfud fjLd Ldksvj Eg.kwugh vksG[kyh tk.kkjh½ Eg.kts rqeP;k Mh,u, e/;s mifLFkr vlysY;k fujfujkG~;k rgsZP;k ,dkgwu vf/kd tsusfVd tks[keh gksr- oS;fäd tks[khe Eg.kts fof'k\"V la[ksP;k tula[;srwu rqeP;k lkj[ks ftuksVkbZi vlysY;k fdrh t.kkauk ,[kknh fof'k\"V vkjksX; voLFkk fuekZ.k gksbZy fdaok R;k ,[kkn;k xq.k/kekZph 'kD;rk vlsy- rqeP;k thuksVkbZioj vk/kkfjr ,[kknh vkjksX;O;k/kh rqEgkyk gks.;kph 'kD;rk oS;fäd tks[kehP;k ?kVdkrwu [kkl d:u lwfpr dsyh tkrs- mnkgj.kkFkZ% VkbZi 2 e/kqesgkph 30 VDds oS;fäd tks[khe Eg.kts rqeP;klkj[ksp thuksVkbZi vlysY;k ,dw.k 100 iSdh 30 O;ähauk e/kqesg gh O;k/kh >kysyh vkgs- vkf.k rqepkgh thuksVkbZi rlkp vkgs Eg.kwu rqEgkyk e/kqesgkpk /kksdk vkgs-" , krutidev_reg_big));
		Com_para1.setAlignment(Element.ALIGN_LEFT);
				Com_para1.setAlignment(Element.ALIGN_JUSTIFIED);
				Com_para1.setLeading(16);
		document.add(Com_para1);
		Paragraph Com_para2 = new Paragraph(10);
		Com_para2.add(new Chunk("2- tula[;k tks[khe gh ,d lkaf[;d lkjka'k vlwu rh ,dw.k loZlk/kkj.k tula[;ssP;k rqyusr fdrh t.kkauk ,[kkn;k jksxkus@O;k/khus çHkkfor dsys vkgs gs lkaxrs-  tula[;k tks[khe Eg.kts fnysY;k tula[;ssP;k rqyusr jksxkus ckf/kr >kysY;k tursph VDdsokjh gks;- mnkgj.kkFkZ% tj e/kqesgkph tula[;k tks[khe „‰ VDds vkgss] rj 100 O;ähae/khy 27 t.kkauk e/kqesg gks.;kph 'kD;rk vkgs-" , krutidev_reg_big));
		Com_para2.setAlignment(Element.ALIGN_LEFT);
		Com_para2.setAlignment(Element.ALIGN_JUSTIFIED);
		Com_para2.setLeading(15);
		Com_para2.setSpacingBefore(8);
		document.add(Com_para2);
		Paragraph Com_para3 = new Paragraph(10);
		Com_para3.add(new Chunk("3- thu ,Dl ,UOgk;uZesaV Eg.kts rqeP;k tsusfVDlpk vkf.k okrkoj.kh; ?kVdkapk fof'k\"V vktkj gks.;kekxhy ijLijlaca/k gks;- mnkgj.k Eg.kwu] VkbZi 2 e/kqesgklkBh tsusfVDl vkf.k ,UOgk;uZesaVpk lgHkkx vuqØes 26 VDds  vkf.k 74 VDds vkgs-  ákus vls lwfpr gksrs dh VkbZi 2 e/kqesgklkj[;k vktkjkr ,UOgk;uZesaVy Eg.kts vktwcktwP;k ?kVdkapk lgHkkx vf/kd vlY;kus thou'kSyhr vko';d rs cny d:u v'kk vktkjkps O;oLFkkiu@vVdko dj.ks 'kD; vkgs-" , krutidev_reg_big));
		Com_para3.setAlignment(Element.ALIGN_LEFT);
		Com_para3.setAlignment(Element.ALIGN_JUSTIFIED);
		Com_para3.setLeading(15);
		Com_para3.setSpacingBefore(8);
		document.add(Com_para3);
		document.setMargins(45f,45f,18f,18f);
		document.newPage();
		document.add(img3);
		Paragraph Com_para4 = new Paragraph(10);
		Com_para4.add(new Chunk("oS;fäd vkf.k tula[;k tks[kehoj vk/kkfjr rqeP;k tks[kehps fdaok /kksD;kps vYi] e/;e] rhoz vkf.k loZlkekU; vls oxhZdj.k djrk ;srs- gh tks[kehph x.kuk fdaok Ldksvj v'kk i)rhus fnyk tkrks T;kus rqEgkyk ,[kkn;k jksxkoLFksdMs rqepk dy vkgs dh ukgh gs dGwu ;sbZy- mnkgj.kkFkZ tj VkbZi 2 e/kqesgklkBh 27 VDds tula[;k tks[khe vkgs vkf.k rqEgkyk 54 VDds oS;fäd tks[kehps funku >kys rj ;kpk vFkZ rqeph ;k jksxkph tks[khe tula[;sP;k rqyusr nqiVhus ok<yh vkgs- ákus lwfpr gksrs dh rqEgkyk VkbZi „ e/kqesgkph mPp tsusfVd tks[khe vkgs- ;k ifjfLFkrhr rqEgkyk dkgh y{k.kkaoj y{k Bso.;kpk lYyk fnyk tkrks] T;kr okjaokj y?kohyk tkos ykx.ks] otu ok<@?kV] gGw cÚ;k gks.kkÚ;k t[kek@?kko bR;knhpk lekos'k gksrks- ák O;frfjä rqEgkyk VkbZi 2 e/kqesgkP;k y{k.kkaps fujh{k.k dj.;klkBh fu;fer jäkP;k rikl.;k djk;yk lkafxrY;k tkrhy- mnkgj.kkFkZ% tso.kkvk/khph mik'kh iksVh dsysyh vkf.k tso.kkuarj dsysyh jäkrhy lk[kjsps çek.k lkax.kkjh rikl.kh-" , krutidev_reg_big));
		Com_para4.setAlignment(Element.ALIGN_LEFT);
		Com_para4.setAlignment(Element.ALIGN_JUSTIFIED);
		Com_para4.setLeading(15);
		Com_para4.setSpacingAfter(10);
		document.add(Com_para4);
		Paragraph paragraph1;
		paragraph1 = new Paragraph("eh ek>k vkgkj vkf.k ranq#Lrhpk fjiksVZ dlk letwu ?;kok\\", krutidev__small);
		paragraph1.setAlignment(Element.ALIGN_LEFT);
		paragraph1.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setLeading(15);
		document.add(paragraph1);
		paragraph1 = new Paragraph("vkgkj vkf.k ranq#Lrh foHkkxkr vkEgh fofo/k 'kkjhfjd xq.k/kekaZdMs rqepk dy nk[ko.kkjs ftuksVkbZi 'kks/kwu dk<ys vkgsr- rqeP;k ftuksVkbZioj vk/kkfjr rqeps tsusfVd fudky rqEgkyk vYi] e/;e] rhoz fdaok loZlkekU; v'kk oxZokjhr lkafxrys tkrhy-mnkgj.kp |k;pa >kya rj rqepk ftuksVkbZi vls lqpor vlsy dh rqEgkyk Qk;cjP;k lsoukus otukr ?kV dj.;klkBh deh Qk;nk gks.kkj vkgs] rj ;kpk vFkZ rqEgh Qk;cjus le`) vlysyk vkgkj ok<owugh rqEgkyk rqeps otu ifj.kkedkjdfjR;k deh dj.;kr enr gks.kkj ukgh- v'kk ifjfLFkrhr rqEgkyk rqeP;k otukr ?kV dj.;kP;k dk;ZØekr Qk;cj lsoukpk vkgkj vkgs rlkp Bsok;pk lYyk fnyk tkbZy- r'kkp çdkjs rqeP;k ranq#Lrh fjiksVZ e/;s rqepk ftuksVkbZi] ^vf/kd 'kkjhfjd gkypkyh dsY;kl rqeP;k 'kjhjkyk mPp ,jksfcd {kerk vkgs* vls lqpor vlsy] rj rqeP;k ,jksfcd O;k;ke l=kae/;s ok< d:u rqEgkyk Qk;nk gksÅ 'kdrks-",krutidev_reg_big);
		paragraph1.setAlignment(Element.ALIGN_LEFT);
		paragraph1.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph1.setSpacingAfter(10);
		paragraph.setLeading(15);
		document.add(paragraph1);
		paragraph1 = new Paragraph("ák fjiksVZe/khy fudky dq.kh letwu |k;yk vlsy dk\\", krutidev__small);
		paragraph1.setAlignment(Element.ALIGN_LEFT);
		paragraph1.setAlignment(Element.ALIGN_JUSTIFIED);
		document.add(paragraph1);
		paragraph1 = new Paragraph(
				"gks;- vkeps rK tsusfVd dkÅfUlyj rqeph rikl.kh >kY;kuarj BjoysY;k ,dk dkÅfUlfyax vi‚bZaVesaVe/;s rqEgkyk rqeP;k fjiksVZl e/khy loZ fudky lfoLrj letkowu lkaxrhy- ;kr rqeps o;] vkjksX;] dqVqackph oSn;dh; ik\"oZHkweh vkf.k thou'kSyh ;kph i)r'khj ijh{kk d:u R;koj vk/kkfjr rqEgkyk fofo/k O;k/khaiklwu vlysyk /kksD;kaps uO;kus ewY;kadu djrhy- oj fnY;k xsysY;k VkbZi „ e/kqesgkP;k mnkgj.kkr tj rqeph tsusfVd tks[khe rhoz vlsy] i.k rqeph thou'kSyh vkjksX;nk;h vlsy vkf.k@fdaok rqeP;k dqVqackr dq.kkyk vkuqokaf'kd fjR;k gh O;k/kh >kysyh ulsy rj tsusfVd dkÅfUlyj rqeph tks[khe e/;e fdaok vYi v'kk oxZokjhr Bsow 'kdrks-",krutidev_reg_big);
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
				health10.setDISEASE_M(patient.getDISEASE_M());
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
		

		
		String repor1img = "C:/Genetics_IMAGES/Marathi/health_summary.png";
		Image repor1imgs = Image.getInstance(repor1img);
		repor1imgs.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), 150);
		document.add(repor1imgs);
		document.add(new Paragraph("\n"));
		PdfPTable report1 = new PdfPTable(6);
		report1.setWidths(new float[] { 4.3f, 1.0f, 1.0f, 0.8f, 1.1f, 1.5f });
		report1.setWidthPercentage(100);
		String[] report1header = new String[] { "vktkj", "rqepk fudky", "laHkkO; ifj.kke" };
		
		report1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		report1.getDefaultCell().setBorderColor(BaseColor.BLACK);
		report1.setHeaderRows(1);
		report1.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		report1.getDefaultCell().setBorderWidth(0f);
		report1.getDefaultCell().setFixedHeight(55);
		report1.setTotalWidth(100);
		for (String columnreport1Header : report1header) {
			PdfPCell Report1headerCell = new PdfPCell();
			Report1headerCell = new PdfPCell(new Phrase(columnreport1Header, krutidev_bold));
			Report1headerCell.setBackgroundColor(new BaseColor(252, 223, 148));
			Report1headerCell.setBorderColorBottom(new BaseColor(255, 252, 243));
			Report1headerCell.setUseBorderPadding(true);
			Report1headerCell.setBorderWidth(1f);
			Report1headerCell.setFixedHeight(55);
			if (columnreport1Header.equalsIgnoreCase("rqepk fudky")) {
				Report1headerCell.setColspan(4);
			}
			Report1headerCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
			Report1headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			report1.addCell(Report1headerCell);
		}
		String healthdoll = "";
		for (GeneReportDataPojo health1 : patienthealthDatalist1) {
			PdfPCell Report11Cell = new PdfPCell();
			if (health1.getTYPE() != null && health1.getTYPE().equalsIgnoreCase("Disease")
					&& !(health1.getYOUR_RISK().equalsIgnoreCase("NA"))) {
				Paragraph phe_dis = new Paragraph(10);
				phe_dis.add(new Chunk(health1.getDISEASE_M() + "\n\n", krutidev_40italic_bold));
				phe_dis.add(new Chunk(health1.getSUMMARY(), krutidev_reg_medium));
				Report11Cell.addElement(phe_dis);
				Report11Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report11Cell.setFixedHeight(55);
				Report11Cell.setBorderWidth(1f);
				//Report11Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				//Report11Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				report1.addCell(Report11Cell);
				String population_risk = "tula[;k" + "\n" + "/kksdk";
				Report11Cell = new PdfPCell(new Phrase(population_risk, krutidev_small_bold));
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
				Report11Cell.setFixedHeight(55);
				Report11Cell.setBorder(PdfPCell.NO_BORDER);
				Report11Cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				Report11Cell.setBorderWidth(1f);
				Paragraph avg_rsk_para = new Paragraph();
				healthCommondolls.scalePercent(40);
				avg_rsk_para.add(new Chunk(healthCommondolls, 0, 0, true));
				avg_rsk_para.add(new Chunk(health1.getAVG_POPULATION_RISK() + "%", fontoftable));
				Report11Cell.addElement(avg_rsk_para);
				Report11Cell.setPaddingTop(5);
				report1.addCell(Report11Cell);
				String your_risk = "rqepk /kksdk";
				Report11Cell = new PdfPCell(new Phrase(your_risk, krutidev_small_bold));
				Report11Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report11Cell.setFixedHeight(55);
				Report11Cell.setBorder(PdfPCell.NO_BORDER);
				Report11Cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				Report11Cell.setBorderWidth(1f);
				Report11Cell.setPaddingTop(16);
				report1.addCell(Report11Cell);
               String risk=null;
				if (health1.getRISK_CATEGORY().equalsIgnoreCase("High Risk")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/red-mank.png";
					risk="rhoz /kksdk";
					kruti_black = kruti_red;
				} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Medium Risk")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/orange-mank.png";
					risk="e/;e /kksdk";
					kruti_black = kruti_orange;
				} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Low Risk")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/green-mank.png";
					risk="vYi /kksdk";
					kruti_black = kruti_green;
				} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Typical Risk")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/grey-mank.png";
					risk="lkekU; /kksdk";
					kruti_black = krutidev_reg;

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
				your_rsk_para.add(new Chunk(health1.getYOUR_RISK() + "%", fontoftable));
				Report11Cell.addElement(your_rsk_para);
				Report11Cell.setPaddingTop(5);
				Report11Cell.setBorderWidth(1f);
				Report11Cell.setFixedHeight(55);
				report1.addCell(Report11Cell);
				Report11Cell = new PdfPCell(new Phrase(risk, kruti_black));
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
		
		String[] report1subheader = new String[] { "vktkj", "rqepk fudky", "laHkkO; ifj.kke" };
		
		
		reportsub1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		reportsub1.getDefaultCell().setBorderColor(BaseColor.BLACK);
		reportsub1.setHeaderRows(1);
		reportsub1.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		reportsub1.getDefaultCell().setBorderWidth(0f);
		reportsub1.getDefaultCell().setFixedHeight(55);
		reportsub1.setTotalWidth(100);
		for (String columnreportsub1Header : report1subheader) {
			PdfPCell Report1subheaderCell = new PdfPCell();
			Report1subheaderCell = new PdfPCell(new Phrase(columnreportsub1Header, krutidev_bold));
			Report1subheaderCell.setBackgroundColor(new BaseColor(252, 223, 148));
			Report1subheaderCell.setBorderColorBottom(new BaseColor(255, 252, 243));
			Report1subheaderCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
			Report1subheaderCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			Report1subheaderCell.setUseBorderPadding(true);
			Report1subheaderCell.setBorderWidth(1f);
			Report1subheaderCell.setFixedHeight(55);
			if (columnreportsub1Header.equalsIgnoreCase("rqepk fudky")) {
				Report1subheaderCell.setColspan(4);
			}
			reportsub1.addCell(Report1subheaderCell);
		}
		
		for (GeneReportDataPojo health1 : patienthealthDatalist2) {
			PdfPCell Report11Cell = new PdfPCell();
			if (health1.getTYPE() != null && health1.getTYPE().equalsIgnoreCase("Disease")
					&& !(health1.getYOUR_RISK().equalsIgnoreCase("NA"))) {
				Paragraph phe_dis = new Paragraph(10);
				phe_dis.add(new Chunk(health1.getDISEASE_M() + "\n\n", krutidev_40italic_bold));
				phe_dis.add(new Chunk(health1.getSUMMARY(), krutidev_reg_medium));
				Report11Cell.addElement(phe_dis);
				Report11Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				//Report11Celht(50);
				Report11Cell.setBorderWidth(1f);
				Report11Cell.setFixedHeight(55);
				//Report11Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				//Report11Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				reportsub1.addCell(Report11Cell);
				String population_risk = "tula[;k" + "\n" + "/kksdk";
				Report11Cell = new PdfPCell(new Phrase(population_risk, krutidev_small_bold));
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
				avg_rsk_para.add(new Chunk(health1.getAVG_POPULATION_RISK() + "%", fontoftable));
				Report11Cell.addElement(avg_rsk_para);
				Report11Cell.setPaddingTop(5);
				reportsub1.addCell(Report11Cell);
				String your_risk = "rqepk /kksdk";
				Report11Cell = new PdfPCell(new Phrase(your_risk, krutidev_small_bold));
				Report11Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report11Cell.setFixedHeight(55);
				Report11Cell.setBorder(PdfPCell.NO_BORDER);
				Report11Cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				Report11Cell.setBorderWidth(1f);
				Report11Cell.setPaddingTop(16);
				reportsub1.addCell(Report11Cell);
				  String risk=null;
					if (health1.getRISK_CATEGORY().equalsIgnoreCase("High Risk")) {
						healthdoll = "C:/Genetics_IMAGES/genetics/red-mank.png";
						risk="rhoz /kksdk";
						kruti_black = kruti_red;
					} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Medium Risk")) {
						healthdoll = "C:/Genetics_IMAGES/genetics/orange-mank.png";
						risk="e/;e /kksdk";
						kruti_black = kruti_orange;
					} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Low Risk")) {
						healthdoll = "C:/Genetics_IMAGES/genetics/green-mank.png";
						risk="vYi /kksdk";
						kruti_black = kruti_green;
					} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Typical Risk")) {
						healthdoll = "C:/Genetics_IMAGES/genetics/grey-mank.png";
						risk="lkekU; /kksdk";
						kruti_black = krutidev_reg;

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
				your_rsk_para.add(new Chunk(health1.getYOUR_RISK() + "%", fontoftable));
				Report11Cell.addElement(your_rsk_para);
				Report11Cell.setPaddingTop(5);
				Report11Cell.setBorderWidth(1f);
				reportsub1.addCell(Report11Cell);
				Report11Cell = new PdfPCell(new Phrase(risk, kruti_black));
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
		
		String[] report11subheader = new String[] { "vktkj", "rqepk fudky", "laHkkO; ifj.kke" };
		
		
		reportsub11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		reportsub11.getDefaultCell().setBorderColor(BaseColor.BLACK);
		reportsub11.setHeaderRows(1);
		reportsub11.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		reportsub11.getDefaultCell().setBorderWidth(0f);
		reportsub11.getDefaultCell().setFixedHeight(55);
		reportsub11.setTotalWidth(100);
		for (String columnreportsub11Header : report11subheader) {
			PdfPCell Report11subheaderCell = new PdfPCell();
			Report11subheaderCell = new PdfPCell(new Phrase(columnreportsub11Header, krutidev_bold));
			Report11subheaderCell.setBackgroundColor(new BaseColor(252, 223, 148));
			Report11subheaderCell.setBorderColorBottom(new BaseColor(255, 252, 243));
			Report11subheaderCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
			Report11subheaderCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			Report11subheaderCell.setUseBorderPadding(true);
			Report11subheaderCell.setBorderWidth(1f);
			Report11subheaderCell.setFixedHeight(55);
			if (columnreportsub11Header.equalsIgnoreCase("rqepk fudky")) {
				Report11subheaderCell.setColspan(4);
			}
			reportsub11.addCell(Report11subheaderCell);
		}
		
		for (GeneReportDataPojo health1 : patienthealthDatalist13) {
			PdfPCell Report11Cell = new PdfPCell();
			if (health1.getTYPE() != null && health1.getTYPE().equalsIgnoreCase("Disease")
					&& !(health1.getYOUR_RISK().equalsIgnoreCase("NA"))) {
				Paragraph phe_dis = new Paragraph(10);
				phe_dis.add(new Chunk(health1.getDISEASE_M() + "\n\n", krutidev_40italic_bold));
				phe_dis.add(new Chunk(health1.getSUMMARY(), krutidev_reg_medium));
				Report11Cell.addElement(phe_dis);
				Report11Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				//Report11Celht(50);
				Report11Cell.setBorderWidth(1f);
				Report11Cell.setFixedHeight(55);
				//Report11Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				//Report11Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				reportsub11.addCell(Report11Cell);
				String population_risk = "tula[;k" + "\n" + "/kksdk";
				Report11Cell = new PdfPCell(new Phrase(population_risk, krutidev_small_bold));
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
				avg_rsk_para.add(new Chunk(health1.getAVG_POPULATION_RISK() + "%", fontoftable));
				Report11Cell.addElement(avg_rsk_para);
				Report11Cell.setPaddingTop(5);
				reportsub11.addCell(Report11Cell);
				String your_risk = "rqepk fudky";
				Report11Cell = new PdfPCell(new Phrase(your_risk, krutidev_small_bold));
				Report11Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report11Cell.setFixedHeight(55);
				Report11Cell.setBorder(PdfPCell.NO_BORDER);
				Report11Cell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				Report11Cell.setBorderWidth(1f);
				Report11Cell.setPaddingTop(16);
				reportsub11.addCell(Report11Cell);
				  String risk=null;
					if (health1.getRISK_CATEGORY().equalsIgnoreCase("High Risk")) {
						healthdoll = "C:/Genetics_IMAGES/genetics/red-mank.png";
						risk="rhoz /kksdk";
						kruti_black = kruti_red;
					} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Medium Risk")) {
						healthdoll = "C:/Genetics_IMAGES/genetics/orange-mank.png";
						risk="e/;e /kksdk";
						kruti_black = kruti_orange;
					} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Low Risk")) {
						healthdoll = "C:/Genetics_IMAGES/genetics/green-mank.png";
						risk="vYi /kksdk";
						kruti_black = kruti_green;
					} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Typical Risk")) {
						healthdoll = "C:/Genetics_IMAGES/genetics/grey-mank.png";
						risk="lkekU; /kksdk";
						kruti_black = krutidev_reg;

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
				your_rsk_para.add(new Chunk(health1.getYOUR_RISK() + "%", fontoftable));
				Report11Cell.addElement(your_rsk_para);
				Report11Cell.setPaddingTop(5);
				Report11Cell.setBorderWidth(1f);
				reportsub11.addCell(Report11Cell);
				Report11Cell = new PdfPCell(new Phrase(risk, kruti_black));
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
		String report2img = "C:/Genetics_IMAGES/Marathi/nutrition_summary.png";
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
		String[] report2header = new String[] { "xq.k/keZ", "rqepk fudky", "laHkkO; ifj.kke" };
		
		
		report2.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		report2.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
		report2.setSplitLate(false);
		for (String columnHeaderreport2 : report2header) {
			PdfPCell Report2headerCell = new PdfPCell();
	
			Report2headerCell = new PdfPCell(new Phrase(columnHeaderreport2, krutidev_bold));
			Report2headerCell.setBackgroundColor(new BaseColor(213, 185, 157));
			Report2headerCell.setBorderColorBottom(new BaseColor(255, 252, 243));
			Report2headerCell.setPaddingTop(17f);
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
				phe_dis_nutri.add(new Chunk(nutri1.getDISEASE_M() + "\n\n", krutidev_40italic_bold));
				phe_dis_nutri.add(new Chunk(nutri1.getSUMMARY(), krutidev_reg_medium));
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
				Report2Cell = new PdfPCell(new Phrase(nutri1.getPOSSIBLE_OUTCOME(), krutidev_reg_medium));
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
		String[] reportsub2header = new String[] { "xq.k/keZ", "rqepk fudky", "laHkkO; ifj.kke" };
		reportsub2.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		reportsub2.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
		reportsub2.setSplitLate(false);
		for (String columnHeadersubreport2 : reportsub2header) {
			PdfPCell Report2headerCell = new PdfPCell();
	
			Report2headerCell = new PdfPCell(new Phrase(columnHeadersubreport2, krutidev_bold));
			Report2headerCell.setBackgroundColor(new BaseColor(213, 185, 157));
			Report2headerCell.setBorderColorBottom(new BaseColor(255, 252, 243));
			Report2headerCell.setPaddingTop(17f);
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
				phe_dis_nutri.add(new Chunk(nutri1.getDISEASE_M() + "\n\n", krutidev_40italic_bold));
				phe_dis_nutri.add(new Chunk(nutri1.getSUMMARY(), krutidev_reg_medium));
				phe_dis_nutri.setAlignment(Element.ALIGN_JUSTIFIED);
				Report2Cell.addElement(phe_dis_nutri);
				Report2Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report2Cell.setFixedHeight(55);
				//Report2Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				//Report2Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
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
				Report2Cell = new PdfPCell(new Phrase(nutri1.getPOSSIBLE_OUTCOME(), krutidev_reg_medium));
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
		PdfPTable reportsub3 = new PdfPTable(3);
		reportsub3.setWidths(new int[] { 5, 2, 3 });
		reportsub3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		reportsub3.getDefaultCell().setBorderColor(BaseColor.BLACK);
		reportsub3.setHeaderRows(1);
		reportsub3.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		reportsub3.getDefaultCell().setBorderWidth(0f);
		//reportsub2.getDefaultCell().setFixedHeight(50);
		reportsub3.setWidthPercentage(100);
		String[] reportsub3header = new String[] { "xq.k/keZ", "rqepk fudky", "laHkkO; ifj.kke" };
		reportsub3.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		reportsub3.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
		reportsub3.setSplitLate(false);
		for (String columnHeadersubreport2 : reportsub3header) {
			PdfPCell Report3headerCell = new PdfPCell();
	
			Report3headerCell = new PdfPCell(new Phrase(columnHeadersubreport2, krutidev_bold));
			Report3headerCell.setBackgroundColor(new BaseColor(213, 185, 157));
			Report3headerCell.setBorderColorBottom(new BaseColor(255, 252, 243));
			Report3headerCell.setPaddingTop(17f);
			Report3headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			Report3headerCell.setBorderWidth(1f);
			Report3headerCell.setFixedHeight(55);
			reportsub3.addCell(Report3headerCell);
		}
		for (GeneReportDataPojo nutri1 : patienthealthDatalist5) {
			PdfPCell Report2Cell = new PdfPCell();
			PdfPCell Report21Cell = new PdfPCell();
			if (nutri1.getTYPE() != null && nutri1.getTYPE().equalsIgnoreCase("Nutrition")
					&& !(nutri1.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))) {
				Paragraph phe_dis_nutri = new Paragraph(10);
				phe_dis_nutri.add(new Chunk(nutri1.getDISEASE_M() + "\n\n", krutidev_40italic_bold));
				phe_dis_nutri.add(new Chunk(nutri1.getSUMMARY(), krutidev_reg_medium));
				phe_dis_nutri.setAlignment(Element.ALIGN_JUSTIFIED);
				Report2Cell.addElement(phe_dis_nutri);
				Report2Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report2Cell.setFixedHeight(55);
				//Report2Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				//Report2Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				Report2Cell.setBorderWidth(1f);
				reportsub3.addCell(Report2Cell);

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
				reportsub3.addCell(Report21Cell);
				Report2Cell = new PdfPCell(new Phrase(nutri1.getPOSSIBLE_OUTCOME(), krutidev_reg_medium));
				Report2Cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
				Report2Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report2Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				Report2Cell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				Report2Cell.setBorderWidth(1f);
				Report2Cell.setFixedHeight(55);
				reportsub3.addCell(Report2Cell);
			}
		}
		document.add(reportsub3);
		document.newPage();
		document.setMargins(45f,45f,18f,18f);
		int fcount=0;
		for (GeneReportDataPojo patient : patientDatalist) {
			
			if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Fitness")
					&& !(patient.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA")) ) {
				if(fcount<9) {
					GeneReportDataPojo fit10 = new GeneReportDataPojo();
					fit10.setDISEASE_M(patient.getDISEASE_M());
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
					fit3.setDISEASE_M(patient.getDISEASE_M());
					fit3.setTYPE(patient.getTYPE());
					fit3.setPHENOTYPE(patient.getPHENOTYPE());
					fit3.setSUMMARY(patient.getSUMMARY());
					fit3.setRISK_CATEGORY(patient.getRISK_CATEGORY());
					fit3.setPOSSIBLE_OUTCOME(patient.getPOSSIBLE_OUTCOME());
					
					patienthealthDatalist7.add(fit3);
				}
				}
			}
		String report3img = "C:/Genetics_IMAGES/Marathi/fitness_summary.png";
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
		//report3.getDefaultCell().setFixedHeight(50);
		report3.setWidthPercentage(100);
		String[] report3header = new String[] { "xq.k/keZ", "rqepk fudky", "laHkkO; ifj.kke" };
		
		report3.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		report3.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
		report3.setSplitLate(false);
		for (String columnHeaderreport3 : report3header) {
			PdfPCell Report3headerCell = new PdfPCell();
			Report3headerCell = new PdfPCell(new Phrase(columnHeaderreport3, krutidev_bold));
			Report3headerCell.setBackgroundColor(new BaseColor(214, 202, 171));
			Report3headerCell.setBorderColorBottom(new BaseColor(255, 252, 243));
			Report3headerCell.setPaddingTop(17f);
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
				phe_dis_fit.add(new Chunk(fit10.getDISEASE_M() + "\n\n", krutidev_40italic_bold));
				phe_dis_fit.add(new Chunk(fit10.getSUMMARY(), krutidev_reg_medium));
				phe_dis_fit.setAlignment(Element.ALIGN_JUSTIFIED);
				Report3Cell.setBorderColor(BaseColor.BLACK);
				Report3Cell.addElement(phe_dis_fit);
				Report3Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report3Cell.setFixedHeight(55);
				//Report3Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				//Report3Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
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
				Report3Cell = new PdfPCell(new Phrase(fit10.getPOSSIBLE_OUTCOME(), krutidev_reg_medium));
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
		PdfPTable reportsub5 = new PdfPTable(3);
		reportsub5.setWidths(new int[] { 5, 2, 3 });
		reportsub5.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		reportsub5.getDefaultCell().setBorderColor(BaseColor.BLACK);
		reportsub5.setHeaderRows(1);
		reportsub5.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		reportsub5.getDefaultCell().setBorderWidth(0f);
		reportsub5.getDefaultCell().setFixedHeight(55);
		reportsub5.setWidthPercentage(100);
		String[] reportsub5header = new String[] { "xq.k/keZ", "rqepk fudky", "laHkkO; ifj.kke" };
		reportsub3.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		reportsub3.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
		reportsub3.setSplitLate(false);
		for (String columnHeaderreportsub3 : reportsub5header) {
			PdfPCell Report3headerCell = new PdfPCell();
			Report3headerCell = new PdfPCell(new Phrase(columnHeaderreportsub3, krutidev_bold));
			Report3headerCell.setBackgroundColor(new BaseColor(214, 202, 171));
			Report3headerCell.setBorderColorBottom(new BaseColor(255, 252, 243));
			Report3headerCell.setPaddingTop(17f);
			Report3headerCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			Report3headerCell.setBorderWidth(1f);
			Report3headerCell.setFixedHeight(55);
			reportsub5.addCell(Report3headerCell);
		}
		for (GeneReportDataPojo fit10 : patienthealthDatalist7) {
			PdfPCell Report3Cell = new PdfPCell();
			PdfPCell Report31Cell = new PdfPCell();
			if (fit10.getTYPE() != null && fit10.getTYPE().equalsIgnoreCase("Fitness")
					&& !(fit10.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))) {
				Paragraph phe_dis_fit = new Paragraph(10);
				phe_dis_fit.add(new Chunk(fit10.getDISEASE_M() + "\n\n", krutidev_40italic_bold));
				phe_dis_fit.add(new Chunk(fit10.getSUMMARY(), krutidev_reg_medium));
				phe_dis_fit.setAlignment(Element.ALIGN_JUSTIFIED);
				Report3Cell.setBorderColor(BaseColor.BLACK);
				Report3Cell.addElement(phe_dis_fit);
				Report3Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report3Cell.setFixedHeight(55);
				//Report3Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				//Report3Cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				Report3Cell.setBorderWidth(1f);
				reportsub5.addCell(Report3Cell);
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
				reportsub5.addCell(Report31Cell);
				Report3Cell = new PdfPCell(new Phrase(fit10.getPOSSIBLE_OUTCOME(), krutidev_reg_medium));
				Report3Cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
				Report3Cell.setBackgroundColor(new BaseColor(254, 252, 239));
				Report3Cell.setBorderColor(new BaseColor(117, 113, 109));
				Report3Cell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				Report3Cell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				Report3Cell.setBorderColor(BaseColor.BLACK);
				Report3Cell.setFixedHeight(55);
				Report3Cell.setBorderWidth(1f);
				reportsub5.addCell(Report3Cell);
			}
		}
		document.add(reportsub5);
		document.setMargins(45f,45f,18f,18f);
		document.newPage();
		Phrase DISEASE_DESCRIPTION = new Phrase(new Chunk("o.kZu", krutidev_bold));
		Phrase YOUR_RESULT = new Phrase(
				new Chunk("rqepk", krutidev_reg));
		YOUR_RESULT.add(new Phrase(
				new Chunk("\n"+ "fudky", krutidev_bold)));
		PdfPTable HealthReport = new PdfPTable(6);
		HealthReport.setWidths(new float[] { 0.50f, 4.1f, 1.6f, 0.56f, 0.90f, 0.8f });
		HealthReport.setWidthPercentage(100);
		String[] HealthReportheader = new String[] { "vkjksX; fjiksVZ" };
		HealthReport.setHeaderRows(1);
		HealthReport.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		HealthReport.getDefaultCell().setBorderWidth(0f);
		for (String columnHeaderhealth : HealthReportheader) {
			PdfPCell helthheaderCell ;
            helthheaderCell = new PdfPCell(new Phrase(columnHeaderhealth, krutidev_reg_header));
		    helthheaderCell.setFixedHeight(35);
		    helthheaderCell.setColspan(6);
		    helthheaderCell.setBackgroundColor(new BaseColor(233, 119, 61));
		    helthheaderCell.setBorderColor(new BaseColor(233, 119, 61));
		    //helthheaderCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
		    //helthheaderCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		    helthheaderCell.setBorderColor(BaseColor.WHITE);
		    helthheaderCell.setPaddingTop(-1);
		    helthheaderCell.setPaddingLeft(300);
			HealthReport.addCell(helthheaderCell);
		}
		PdfPCell HealthReportcell;
		String your_risk_img = null;
		for (GeneReportDataPojo patient : patientDatalist) {
			if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Disease")
					&& !(patient.getYOUR_RISK().equalsIgnoreCase("NA"))) {
				String phenotype = (patient.getDISEASE_M());
				HealthReportcell = new PdfPCell(new Phrase(phenotype, krutidev_bold_diseasename));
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
				HealthReportcell.setPaddingBottom(6f);
				HealthReport.addCell(HealthReportcell);
				HealthReportcell = new PdfPCell(DISEASE_DESCRIPTION);
				HealthReportcell.setRotation(90);
				HealthReportcell.setBackgroundColor(new BaseColor(254, 242, 202));
				HealthReportcell.setBorderColor(BaseColor.WHITE);
				HealthReportcell.setBorderWidth(2f);
				HealthReportcell.setFixedHeight(120);
				//HealthReportcell.setPaddingLeft(3);
				HealthReportcell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				HealthReportcell.setBorder(PdfPCell.NO_BORDER);
				HealthReportcell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				HealthReport.addCell(HealthReportcell);
				PdfPCell HealthReportcellDESC = new PdfPCell();
				HealthReportcellDESC.setBackgroundColor(new BaseColor(254, 242, 202));
				Paragraph health_desc_para = new Paragraph(12);
				health_desc_para.add(new Chunk(patient.getDESCRIPTION(), krutidev_reg));
				health_desc_para.setAlignment(Element.ALIGN_JUSTIFIED);
				HealthReportcellDESC.addElement(health_desc_para);
				HealthReportcellDESC.setRotation(0);
				HealthReportcellDESC.setFixedHeight(123);
				HealthReportcellDESC.setBorderColor(BaseColor.WHITE);
				HealthReportcellDESC.setBorderWidth(2f);
				HealthReportcellDESC.setBorder(PdfPCell.NO_BORDER);
				HealthReportcellDESC.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM | PdfPCell.LEFT | PdfPCell.RIGHT);
				HealthReport.addCell(HealthReportcellDESC);
				PdfPCell HealthReportcellimg3 = new PdfPCell();
				String gene_env = "C:/Genetics_IMAGES/Marathi/" + patient.getPHENOTYPE() + ".png";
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
				HealthReportcell.setPaddingBottom(5f);
				HealthReportcell.setBackgroundColor(new BaseColor(254, 242, 202));
				HealthReportcell.setBorderColor(BaseColor.WHITE);
				HealthReportcell.setBorderWidth(2f);
				HealthReportcell.setFixedHeight(123);
				HealthReport.addCell(HealthReportcell);
				String poulation_image = "C:/Genetics_IMAGES/genetics/grey 100 x 180.png";
				Image poulation_images = Image.getInstance(poulation_image);
				poulation_images.scaleToFit(30, 70);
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
				//HealthReportcellimg1.setPaddingTop(13);
				HealthReportcellimg1.addElement(new Chunk("  "+patient.getAVG_POPULATION_RISK() + "%", fontoftable));
				HealthReportcellimg1.addElement(poulation_images);
				HealthReportcellimg1.addElement(new Chunk("tula[;k /kksdk", krutidev_reg));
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
				your_risk_imgs.scaleToFit(30, 70);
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
				//HealthReportcellimg2.setPadding(6);
				HealthReportcellimg2
						.addElement(new Chunk("  "+patient.getYOUR_RISK() + "%", fontoftable));
				HealthReportcellimg2.addElement(your_risk_imgs);
				HealthReportcellimg2.addElement(new Chunk("rqepk /kksdk", krutidev_reg));
				HealthReport.addCell(HealthReportcellimg2);
				HealthReportcell = new PdfPCell(new Phrase("lYyk", krutidev_bold));
				HealthReportcell.setBorderColorBottom(BaseColor.WHITE);
				HealthReportcell.setRotation(90);
				HealthReportcell.setBackgroundColor(new BaseColor(254, 242, 202));
				HealthReportcell.setBorderColor(BaseColor.WHITE);
				HealthReportcell.setBorderWidth(2f);
				HealthReportcell.setFixedHeight(123);
				//HealthReportcell.setPaddingLeft(6);
				HealthReportcell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				HealthReportcell.setBorderColor(BaseColor.WHITE);
				HealthReportcell.setBorder(PdfPCell.NO_BORDER);
				HealthReportcell.setBorder(PdfPCell.TOP | PdfPCell.RIGHT);
				HealthReport.addCell(HealthReportcell);
				PdfPCell HealthReportcellEND = new PdfPCell();
				Paragraph health_recmd_para = new Paragraph(12);
				health_recmd_para.add(new Chunk(patient.getRECOMMENDATION_HIGH_RISK(), krutidev_reg));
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
		Phrase TRAIT_DESCRIPTION = new Phrase(new Chunk("o.kZu", krutidev_bold));
		document.newPage();
		document.setMargins(45f,45f,18f,18f);
		PdfPTable NutritionReport = new PdfPTable(5);
		NutritionReport.setWidths(new float[] { 0.5f, 4.5f, 0.6f, 0.8f, 1.8f });
		NutritionReport.setWidthPercentage(100);
		String[] NutritionReportheader = new String[] { "iks\"k.k fjiksVZ" };
		NutritionReport.setHeaderRows(1);
		NutritionReport.setTotalWidth(100);
		NutritionReport.setSplitLate(false);
		for (String columnHeader_Nutri : NutritionReportheader) {
			PdfPCell NutritionheaderCell = new PdfPCell();
			Paragraph nutri_hrad_para = new Paragraph(columnHeader_Nutri, krutidev_reg_header);
			nutri_hrad_para.setIndentationRight(5);
			NutritionheaderCell = new PdfPCell(nutri_hrad_para);
			NutritionheaderCell.setBorderColor(new BaseColor(237, 161, 65));
			NutritionheaderCell.setBackgroundColor(new BaseColor(237, 161, 65));
			NutritionheaderCell.setPaddingLeft(320);
			NutritionheaderCell.setFixedHeight(35);
			NutritionheaderCell.setColspan(5);
			NutritionheaderCell.setPaddingTop(-1);
			NutritionReport.addCell(NutritionheaderCell);
		}
		PdfPCell NutritionReportcell;
		for (GeneReportDataPojo patient : patientDatalist) {
			if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Nutrition")
					&& !(patient.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))) {
				String phenotype = (patient.getDISEASE_M());
				NutritionReportcell = new PdfPCell(new Phrase(phenotype, krutidev_bold_diseasename));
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
				NutritionReportcell.setPaddingBottom(6f);
				NutritionReport.addCell(NutritionReportcell);
				NutritionReportcell = new PdfPCell(TRAIT_DESCRIPTION);
				NutritionReportcell.setRotation(90);
				NutritionReportcell.setBackgroundColor(new BaseColor(253, 218, 185));
				NutritionReportcell.setBorderColor(BaseColor.WHITE);
				NutritionReportcell.setFixedHeight(102);
				//NutritionReportcell.setPaddingLeft(6);
				NutritionReportcell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				NutritionReportcell.setBorderColorTop(BaseColor.WHITE);
				NutritionReportcell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				NutritionReportcell.setBorderWidth(2f);
				NutritionReport.addCell(NutritionReportcell);
				PdfPCell Nutrition_Desc_cell = new PdfPCell();
				Paragraph nutri_desc_para = new Paragraph(12);
				nutri_desc_para.add(new Chunk(patient.getDESCRIPTION(), krutidev_reg));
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
				NutritionReportcell.setPaddingBottom(5f);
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
				Phrase POSSIBLE_OUTCOME_FIT = new Phrase(new Chunk("laHkkO; ifj.kke",krutidev_bold));
				POSSIBLE_OUTCOME_FIT.add(new Phrase(new Chunk("\n\n" + patient.getPOSSIBLE_OUTCOME(),krutidev_reg)));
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
				NutritionReportcell = new PdfPCell(new Phrase("lYyk", krutidev_bold));
				NutritionReportcell.setBorderColorBottom(BaseColor.WHITE);
				NutritionReportcell.setRotation(90);
				NutritionReportcell.setBackgroundColor(new BaseColor(253, 218, 185));
				NutritionReportcell.setBorderWidth(2f);
				NutritionReportcell.setFixedHeight(197);
				//NutritionReportcell.setPaddingLeft(6);
				NutritionReportcell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				NutritionReportcell.setBorderColor(BaseColor.WHITE);
				NutritionReportcell.setBorder(PdfPCell.NO_BORDER);
				NutritionReportcell.setBorder(PdfPCell.TOP | PdfPCell.RIGHT);
				NutritionReport.addCell(NutritionReportcell);
				PdfPCell Nutrition_End_cell = new PdfPCell();
				Paragraph nutri_recmd_para = new Paragraph(12);
				nutri_recmd_para.add(new Chunk(patient.getRECOMMENDATION_HIGH_RISK(), krutidev_reg));
				nutri_recmd_para.setAlignment(Element.ALIGN_JUSTIFIED);
				Nutrition_End_cell.addElement(nutri_recmd_para);
				Nutrition_End_cell.setRotation(0);
				Nutrition_End_cell.setColspan(4);
				Nutrition_End_cell.setBackgroundColor(new BaseColor(253, 218, 185));
				Nutrition_End_cell.setUseBorderPadding(true);
				Nutrition_End_cell.setFixedHeight(197);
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
		FitnessReport.setWidths(new float[] { 0.5f, 4.5f, 0.6f, 0.8f, 1.8f });
		FitnessReport.setWidthPercentage(100);
		String[] FitnessReportheader = new String[] { "fQVusl fjiksVZ" };
		FitnessReport.setHeaderRows(1);
		FitnessReport.setTotalWidth(100);
		FitnessReport.setSplitLate(false);
		for (String columnHeader : FitnessReportheader) {
			PdfPCell FitnessReportheaderCell = new PdfPCell();
			Paragraph fitness_hrad_para = new Paragraph(columnHeader, krutidev_reg_header);
			fitness_hrad_para.setIndentationRight(5);
			FitnessReportheaderCell = new PdfPCell(fitness_hrad_para);
			FitnessReportheaderCell.setBorderColor(new BaseColor(178, 161, 75));
			FitnessReportheaderCell.setBackgroundColor(new BaseColor(178, 161, 75));
			FitnessReportheaderCell.setPaddingLeft(300);
			FitnessReportheaderCell.setFixedHeight(35);
			FitnessReportheaderCell.setColspan(5);
			FitnessReportheaderCell.setPaddingTop(-1);
			FitnessReport.addCell(FitnessReportheaderCell);
		}
		PdfPCell FitnessReportCell;
		for (GeneReportDataPojo patient : patientDatalist) {
			if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Fitness")
					&& !(patient.getPOSSIBLE_OUTCOME().equalsIgnoreCase("NA"))) {
				String phenotype = (patient.getDISEASE_M());
				FitnessReportCell = new PdfPCell(new Phrase(phenotype, krutidev_bold_diseasename));
				FitnessReportCell.setBorderWidthTop(7f);
				FitnessReportCell.setFixedHeight(38);
				FitnessReportCell.setColspan(5);
				FitnessReportCell.setBackgroundColor(new BaseColor(235, 224, 190));
				FitnessReportCell.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
				FitnessReportCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				FitnessReportCell.setBorderColor(BaseColor.WHITE);
				FitnessReportCell.setBorderWidth(2f);
				FitnessReportCell.setBorder(PdfPCell.NO_BORDER);
				FitnessReportCell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				FitnessReportCell.setPaddingBottom(6f);
				FitnessReport.addCell(FitnessReportCell);
				FitnessReportCell = new PdfPCell(TRAIT_DESCRIPTION);
				FitnessReportCell.setRotation(90);
				FitnessReportCell.setBackgroundColor(new BaseColor(235, 224, 190));
				//FitnessReportCell.setPaddingLeft(6);
				FitnessReportCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				FitnessReportCell.setFixedHeight(97);
				FitnessReportCell.setBorderColor(BaseColor.WHITE);
				FitnessReportCell.setBorder(PdfPCell.TOP | PdfPCell.BOTTOM);
				FitnessReportCell.setBorderWidth(2f);
				FitnessReport.addCell(FitnessReportCell);
				Paragraph fit_desc_para = new Paragraph(12);
				PdfPCell FitnessReport_Desc_Cell = new PdfPCell();
				fit_desc_para.add(new Chunk(patient.getDESCRIPTION(), krutidev_reg));
				fit_desc_para.setAlignment(Element.ALIGN_JUSTIFIED);
				FitnessReport_Desc_Cell.addElement(fit_desc_para);
				FitnessReport_Desc_Cell.setRotation(0);
				FitnessReport_Desc_Cell.setBackgroundColor(new BaseColor(235, 224, 190));
				FitnessReport_Desc_Cell.setBorderColor(BaseColor.WHITE);
				FitnessReport_Desc_Cell.setBorderWidth(2f);
				FitnessReport_Desc_Cell.setFixedHeight(97);
				FitnessReport.addCell(FitnessReport_Desc_Cell);
				FitnessReportCell = new PdfPCell(YOUR_RESULT);
				FitnessReportCell.setPaddingBottom(5f);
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
				Phrase POSSIBLE_OUTCOME_FIT = new Phrase(new Chunk("laHkkO; ifj.kke",krutidev_bold));
				POSSIBLE_OUTCOME_FIT.add(new Phrase(new Chunk("\n\n" + patient.getPOSSIBLE_OUTCOME(),
						krutidev_reg)));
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
				FitnessReportCell = new PdfPCell(new Phrase("lYyk", krutidev_bold));
				FitnessReportCell.setBorderColorBottom(BaseColor.WHITE);
				FitnessReportCell.setRotation(90);
				FitnessReportCell.setBackgroundColor(new BaseColor(235, 224, 190));
				//FitnessReportCell.setPaddingLeft(6);
				FitnessReportCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				FitnessReportCell.setFixedHeight(202);
				FitnessReportCell.setBorderColor(BaseColor.WHITE);
				FitnessReportCell.setBorder(PdfPCell.NO_BORDER);
				FitnessReportCell.setBorder(PdfPCell.TOP | PdfPCell.RIGHT);
				FitnessReportCell.setBorderWidth(2f);
				FitnessReport.addCell(FitnessReportCell);
				PdfPCell FitnessReport_End_Cell = new PdfPCell();
				Paragraph fitness_recmd_para = new Paragraph(12);
				fitness_recmd_para.add(new Chunk(patient.getRECOMMENDATION_HIGH_RISK(), krutidev_reg));
				fitness_recmd_para.setAlignment(Element.ALIGN_JUSTIFIED);
				FitnessReport_End_Cell.addElement(fitness_recmd_para);
				FitnessReport_End_Cell.setRotation(0);
				FitnessReport_End_Cell.setColspan(4);
				FitnessReport_End_Cell.setBorderWidth(2f);
				FitnessReport_End_Cell.setBorderColor(BaseColor.WHITE);
				FitnessReport_End_Cell.setBorder(PdfPCell.NO_BORDER);
				FitnessReport_End_Cell.setBorder(PdfPCell.TOP);
				FitnessReport_End_Cell.setFixedHeight(202);
				FitnessReport_End_Cell.setBackgroundColor(new BaseColor(235, 224, 190));
				FitnessReportCell.setFixedHeight(185);
				FitnessReport.addCell(FitnessReport_End_Cell);
			}
		}
		document.add(FitnessReport);
		
		//divide data to three list ff
		int hcount=0;
		 Collections.sort(patientDatalist, new GeneReportDataPojoComparatoerDisease());
		for (GeneReportDataPojo patient : patientDatalist) {
			
			if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Disease")
					&& !(patient.getYOUR_RISK().equalsIgnoreCase("NA"))) {
				if(hcount<7) {
				GeneReportDataPojo health8 = new GeneReportDataPojo();
				health8.setPHENOTYPE(patient.getDISEASE_M());
				health8.setGENE_TESTED(patient.getGENE_TESTED());
				
				patienthealthDatalist8.add(health8);
				hcount=hcount+1;
			}
			else {
				if(hcount<14) {
					GeneReportDataPojo healt16 = new GeneReportDataPojo();
					healt16.setPHENOTYPE(patient.getDISEASE_M());
					healt16.setGENE_TESTED(patient.getGENE_TESTED());
					
					patienthealthDatalist9.add(healt16);
					hcount=hcount+1;
				}else {
					GeneReportDataPojo health23 = new GeneReportDataPojo();
					health23.setPHENOTYPE(patient.getDISEASE_M());
					health23.setGENE_TESTED(patient.getGENE_TESTED());
					
					patienthealthDatalist10.add(health23);
					
				
			
				}
			}
			
		}
		}
		document.setMargins(45f,45f,18f,18f);
		document.newPage();
		String fitnesstrait = "C:/Genetics_IMAGES/Marathi/Health.png";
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
		String[] health_gene_header = new String[] { "vktkj", "pkp.kh dsysys thUl" };
		report3.setSplitLate(false);
		for (String column_health_gene_header : health_gene_header) {
			PdfPCell health_gene_headerCell = new PdfPCell();
			health_gene_headerCell = new PdfPCell(new Phrase(column_health_gene_header, krutidev_bold_WHITE));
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
				health_gene_cell = new PdfPCell(new Phrase(patient.getPHENOTYPE(), krutidev_reg_big));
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
				health_gene_cell_VAL.setPadding(5f);
				health_gene_cell_VAL.setBorderWidth(1f);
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
		String[] health_gene_header1 = new String[] { "vktkj", "pkp.kh dsysys thUl" };
		report3.setSplitLate(false);
		for (String column_health_gene_header : health_gene_header1) {
			PdfPCell health_gene_headerCell = new PdfPCell();
			health_gene_headerCell = new PdfPCell(new Phrase(column_health_gene_header, krutidev_bold_WHITE));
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
			
				health_gene_cell = new PdfPCell(new Phrase(patient.getPHENOTYPE(), krutidev_reg_big));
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
				health_gene_cell_VAL.setPadding(5f);
				health_gene_cell_VAL.setBorderWidth(1f);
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
		String[] health_gene_table2 = new String[] { "vktkj", "pkp.kh dsysys thUl" };
		report3.setSplitLate(false);
		for (String column_health_gene_header : health_gene_table2) {
			PdfPCell health_gene_headerCell = new PdfPCell();
			health_gene_headerCell = new PdfPCell(new Phrase(column_health_gene_header, krutidev_bold_WHITE));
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
			
				health_gene_cell = new PdfPCell(new Phrase(patient.getPHENOTYPE(), krutidev_reg_big));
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
				nutri8.setPHENOTYPE(patient.getDISEASE_M());
				nutri8.setGENE_TESTED(patient.getGENE_TESTED());
				
				patienthealthDatalist11.add(nutri8);
				npcount=npcount+1;
			}
			else {
				
					GeneReportDataPojo nutri14 = new GeneReportDataPojo();
					nutri14.setPHENOTYPE(patient.getDISEASE_M());
					nutri14.setGENE_TESTED(patient.getGENE_TESTED());
					
					patienthealthDatalist12.add(nutri14);
					
				
			
				
			}
			
		}
		}
		String nutitrait = "C:/Genetics_IMAGES/Marathi/nutrition.png";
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
		String[] nutri_gene_header = new String[] { "xq.k/keZ", "pkp.kh dsysys thUl" };
		nutri_gene_table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		nutri_gene_table.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
		report3.setSplitLate(false);
		for (String columnfitness_gene_header : nutri_gene_header) {
			PdfPCell nutri_gene_headerCell = new PdfPCell();
			nutri_gene_headerCell = new PdfPCell(new Phrase(columnfitness_gene_header, krutidev_bold_WHITE));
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
			
				nutri_gene_cell = new PdfPCell(new Phrase(patient.getPHENOTYPE(), krutidev_reg_big));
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
		String[] nutri_gene_header1 = new String[] { "xq.k/keZ", "pkp.kh dsysys thUl" };
		nutri_gene_table1.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		nutri_gene_table1.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
		report3.setSplitLate(false);
		for (String columnfitness_gene_header : nutri_gene_header1) {
			PdfPCell nutri_gene_headerCell = new PdfPCell();
			nutri_gene_headerCell = new PdfPCell(new Phrase(columnfitness_gene_header, krutidev_bold_WHITE));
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
			
				nutri_gene_cell = new PdfPCell(new Phrase(patient.getPHENOTYPE(), krutidev_reg_big));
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
		document.setMargins(45f,45f,10f,18f);
		document.newPage();
		String fitnesstraitimg = "C:/Genetics_IMAGES/Marathi/fitness.png";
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
		String[] fitness_gene_header = new String[] {"xq.k/keZ","pkp.kh dsysys thUl"};
		fitness_gene_table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
		fitness_gene_table.getDefaultCell().setVerticalAlignment(Element.ALIGN_MIDDLE);
		fitness_gene_table.setSplitLate(false);
		for (String columnfitness_gene_header : fitness_gene_header) {
			PdfPCell fitness_gene_headerCell = new PdfPCell();
			fitness_gene_headerCell = new PdfPCell(new Phrase(columnfitness_gene_header, krutidev_bold_WHITE));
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
				fitness_gene_cell = new PdfPCell(new Phrase(patient.getDISEASE_M(), krutidev_reg_big));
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
		String disclaim = "C:/Genetics_IMAGES/Marathi/disclaimer.png";
		Image disc = Image.getInstance(disclaim);
		disc.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), 90);
		document.add(disc);
		document.add(new Paragraph("\n"));
		Paragraph discliamerpara = new Paragraph(
				"ekuoh thuksfed Mh,u, e/khy oS|dh;–\"V;k egRokps tsusfVd Qjd 'kks/kwu tsusfVd /kksdk fdaok fofo/k vktkjkadMs vlysyk 'kjhjkpk dy@fdaok R;kps xq.k/keZ ákph iMrkG.kh Ogkoh ;k gsrwus ák rikl.;k djrkr- v'kk rikl.;kaP;k fudkykauk çekf.kr d:u oSn;dh;  –\"V;k R;kph iq\"Vh dj.kkj~;k iq<hy rikl.;kaph vko';drk vlrs rlsp R;koj dkghgh —rh dj.;kvk/kh oS|d rTKkaP;k lYY;kph xjt vlrs T;klkBh baMl tckcnkj jkg.kkj ukgh- tsusfVd tks[keh ;k dsoG ,[kkn;k O;ähP;k lwpd tsusfVd voLFksfo\"k;h lkaxrkr- feGkysyh ekfgrh tj ,[kk|k fof'k\"V jksxkiklwu fdaok voLFksiklwu Hkjho /kksdk vlY;kps lwfpr djr ulsy rjh R;kpk vFkZ rh O;äh R;k fof'k\"V jksxkiklwu laiw.kZi.ks lqjf{kr vkgs vlk gksr ukgh- R;kpçek.ks tj ekfgrhe/kwu tj ,[kk|k fof'k\"V jksxkiklwu fdaok voLFksiklwu Hkjho /kksdk vlY;kps fu\"iUu >kys rjh rks jksx fdaok voLFkk mRiUu gks.;kph fuf'prh >kyh vls Eg.krk ;sr ukgh- dks.kR;kgh O;ähP;k 'kjhjke/;s ,[kknh fof'k\"V vkjksX; voLFkk fuekZ.k gks.;kph 'kD;rk R;kP;k@frP;k thou'kSyhoj vkf.k brj ?kVdkaoj voyacwu vlrs- tsusfVDl gs ,[kkn;k O;ähP;k vfLrRokps ,d Qä vkaf'kd fp= vlrs- rlsp tsusfVd ekfgrhps vkdyu lrr mRØkar gksr vlrs vkf.k dks.kR;kgh osGh tsusfVDlpk vkjksX;krhy Hkwfedsryk Qä FkksMklk Hkkx baMlyk letwu ?ksrk ;srks vkf.k vkjksX; fdaok jksxkcíyph rRdkyhu voLFkk Qä çf'kf{kr M‚DVj fdaok brj dks.krkgh vkjksX; lsoknkj gkp brj loZ ?kVdkauk x`fgr /k:u letkowu nsÅ 'kdrks- ;kO;frfjä baMlP;k lsok lgk¸;d laLFkkaP;k R;k R;k fof'k\"V {ks=krhy çkoh.;koj cgqrka'kh voyacwu vlY;kus rikl.;kaP;k fudkykae/;s dkgh Qjd ;sÅ 'kdrkr- v'kk QjdkalkBh baMl tckcnkj ulsy; ;k[ksjht MsVk loZ~gje/khy rkaf=d fc?kkM fdaok gkuh rlsp vkeP;k fu;a=.kkr ulysY;k dks.kR;kgh vkiÙkheqGs rqepk uequk fdaok ekfgrh xgkG >kY;kl R;klkBh baMl tckcnkj jkg.kkj ukgh- rikl.kh d:u ?ks.kkjh O;äh vk/kh funku >kysY;k O;k/khalkBh fdaok jksxkalkBh T;k rTK vkjksX;lsok ns.kkj~;kpk fdaok rTK M‚DVjpk lYyk ?ksr vlsy rks ?ks.ks R;kus@frus pkyw Bsokos- baMlP;k lsokapk dqBykgh Hkkx Eg.kts fjiksVZl] lwpuk d‚y] tsusfVd dkÅfUlfyax d‚y vkf.k ;k[ksjht brj dqByhgh lsok ák O;kolkf;d vkjksX; lYyk] funku vkf.k mipkjkpk i;kZ; fdaok cnyh i;kZ; Eg.kwu ekurk ;s.kkj ukgh- v'kk lsokauk ykxw gks.kkj~;k dk;n;kvarxZr eq[;Ros baMlP;k lsok dks.kR;kgh çdkjP;k o‚jaVhf'kok; iqjoY;k tkrkr- ;ke/;s O;ä dsysyh] vçR;{k lqpoysyh fdaok bEIykbZM o‚jaVh v‚Q epaZVWfcfyVh ] lsospa vkSfpR; ¼fQVusl Q‚j v iiZt½ vkf.k vuqYya?ku ¼u‚u bUÝhatesaV½ ;k vkf.k bFks m/k`r u dsysY;k loZ o‚jaVhtpk lanHkZ vkgs- ",krutidev_reg);
		discliamerpara.setAlignment(Element.ALIGN_LEFT);
		discliamerpara.setSpacingAfter(10);
		discliamerpara.setAlignment(Element.ALIGN_JUSTIFIED);
		document.add(discliamerpara);
		 if(PrintStatus.equalsIgnoreCase("active")) {
			
		document.newPage();
		document.setMargins(45f,45f,18f,18f);
		Paragraph blanpage = new Paragraph("-",krutidev_reg);
		document.add(blanpage);
			 
	     }
		 document.newPage();
		String lastimg = "C:/Genetics_IMAGES/Marathi/5.jpg";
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

}
