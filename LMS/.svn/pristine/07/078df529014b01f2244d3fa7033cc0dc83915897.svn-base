package com.indus.source.export;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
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

public class GeneticsPdfReportHindi extends AbstractITextPdfView implements PdfPCellEvent {

	public String Report_name = "C:\\Genetics.pdf";
	String healthpopulationimage = "C:/Genetics_IMAGES/greendoll.jpg";
	Font fontoftable = new Font(FontFamily.HELVETICA, 7.0f, Font.NORMAL, BaseColor.BLACK);
	Font intro = new Font(FontFamily.HELVETICA, 9.0f, Font.NORMAL, BaseColor.BLACK);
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
			BaseFont.EMBEDDED, 10);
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
	Font krutidev_bold_diseasename = FontFactory.getFont("C:/Windows/Fonts/Kruti_Dev_100__Bold.ttf", BaseFont.IDENTITY_H,
			BaseFont.EMBEDDED, 15, 0, BaseColor.BLACK);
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
	Paragraph name = new Paragraph("uke%", krutidev_reg_big);
	cell = new PdfPCell(name);
	cell.setBorder(PdfPCell.NO_BORDER);
	Infotable.addCell(cell);
	Paragraph nameval = new Paragraph(WordUtils.capitalizeFully(patientDatalist.get(0).getNAME().trim()),
			intro);
	// Paragraph nameval = new Paragraph("LastName FirstName",fontoftable);
	cell = new PdfPCell(nameval);
	cell.setBorder(PdfPCell.NO_BORDER);
	Infotable.addCell(cell);
	Paragraph age = new Paragraph("vk;q%", krutidev_reg_big);
	cell = new PdfPCell(age);
	cell.setBorder(PdfPCell.NO_BORDER);
	Infotable.addCell(cell);
	Paragraph ageval = new Paragraph(patientDatalist.get(0).getAGE(), intro);
	//Paragraph ageval = new Paragraph("00", fontoftable);
	cell = new PdfPCell(ageval);
	cell.setBorder(PdfPCell.NO_BORDER);
	Infotable.addCell(cell);
	Paragraph gender = new Paragraph("«yx%", krutidev_reg_big);
	cell = new PdfPCell(gender);
	cell.setBorder(PdfPCell.NO_BORDER);
	Infotable.addCell(cell);
	Paragraph genderval = new Paragraph(patientDatalist.get(0).getGENDER(), intro);
	//Paragraph genderval = new Paragraph("-", fontoftable);
	cell = new PdfPCell(genderval);
	cell.setBorder(PdfPCell.NO_BORDER);
	Infotable.addCell(cell);
	Paragraph benf = new Paragraph("csfufQf'k;jh ºykHkkFk Ω vk;Mh%", krutidev_reg_big);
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
	Paragraph barval = new Paragraph(Beneficary_Id, intro);
	cell = new PdfPCell(barval);
	cell.setBorder(PdfPCell.NO_BORDER);
	Infotable.addCell(cell);
	Paragraph dates = new Paragraph("rkjh[k%", krutidev_reg_big);
	cell = new PdfPCell(dates);
	cell.setBorder(PdfPCell.NO_BORDER);
	Infotable.addCell(cell);
	Paragraph datesval = new Paragraph(formatter.format(date), intro);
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
	String IMG3 = "C:/Genetics_IMAGES/Hindi/understanding-report.png";
	Image img3 = Image.getInstance(IMG3);
	img3.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), 150);
	document.add(img3);

	 
 

	Paragraph paragraph = new Paragraph("vkidk LokLF; vkid¢ vkuqoaf'kdh vkSj thou 'kSyhdk la;®tu gS A vkids thUl vkid® vkuqoaf'kd t®f[ke d¢ dkj.k g®us okyh fcekfj;®a rFkk xq.k fo'ks\"krkvksa dh lwpuk nsrs gSa tc fd vkidh thou'kSyh crkrh gS dh D;k vki ,sls vkuqoaf'kd t®f[ke d¢ vkid¢ 'kjhj esa ÁdV g®us dh laHkkouk c<k jgs gaS A Mh,u,okbZt esa geus vkid¢ vkuqoaf'kdh dh O;k[;k dh gS ftlds vk/kkjij vkidh O;f‰xr fji®VZ rS;kj dh xbZ gS ftl esa vkids LokLF;] ranq#Lrh vkSj vkgkj bu rhu Áeq[k rüo®a ls lacaf/kr tkudkjh nh x;h gSA uhps fn;s x, dqN o.kZu ls vkid® vkidh Mh,u,okbZt tsusfVd fji®VZ le>us esa enn g®xhA",krutidev_reg_big);
	paragraph.setAlignment(Element.ALIGN_LEFT);
	paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
	paragraph.setSpacingAfter(8);
	paragraph.setLeading(15);
	document.add(paragraph);
	paragraph = new Paragraph("esjs Mh,u, esa fLFkr tkudkjh esjk LokLF; le>us d¢ fy;s dSls enn djrh gS \\",
			krutidev__small);
	paragraph.setAlignment(Element.ALIGN_LEFT);
	paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
	paragraph.setLeading(15);
	document.add(paragraph);
	Paragraph Com_para = new Paragraph(10);
	Com_para.add(new Chunk("vkidk Mh,u, vWMsfuu] Fkk;feu] Xokuk√u vkSj lk;V®flu],sls pkj U;wfDy;®Vk√M ls cuk gqvk g®rk gSA ;s pkj U;wfDy;®Vk√Ml vkid¢ Mh,u, d¢ o.kZekyk d¢ v{kj g®rs gSA bu pkj v{kj®a d¢ lewg ls thUl curs gS vkSj ,sls thUl d¢ lewg d® ftu®Vk√i dgrs gSaA ftu®Vk√i ds N®Vs N®Vs varj gh ge lcd® vf}rh; cukrs gSA mnkgj.k d¢ r©j ij " , krutidev_reg_big));
	Com_para.add(new Chunk(" CAT, BAT ", calibry));
	Com_para.add(new Chunk("vkSj", krutidev_reg_big));
	Com_para.add(new Chunk(" RAT ", calibry));
	Com_para.add(new Chunk("bu 'kCn®a dh rqyuk dhft;sA igyk ,d v{kj N®M+ d¢ rhu®a 'kCn®a esa 'ks\"k v{kj fcydqy leku gS ysdhu flQZ igys v{kj ds varj ds dkj.k rhu®a 'kCn®a dk vFkZ cny tkrk gSA Mh,u,ok√t tsusfVd tk°p esa ge vkid® tsusfVd ñ\"Vh ls vf}rh; cukus okys ,sls N®Vs N®Vs varj dh igpku djrs gaSA vkids thUl esa ;g ,d v{kj d¢@U;wfDy;®Vk√M d¢ varj gh vkuqoaf'kd fu'kku ºekdZjΩ g®rs gaS ftUgsa «lxy U;wfDy;®Vk√M iÇfyeÇQ >e º,l,uihΩ dgrs gSaA ,sls N®Vs varj ;k vyx ,l,uiht igpkuus d¢ rduhd d® ftu®Vk;«ix dgrs gSA geus vkidk Mh,u, ftu®Vk√i djd¢ mu ,l,uiht dh igpku dh gS t® vki esa fofHkÈ fcekfj;®a rFkk ranq#Lrh vkSj i®\"k.k lEcaf/kr fo'ks\"krkvksa ds vkuqoaf'kd t®f[ke dks ¡Hkkfor djrs gaSA", krutidev_reg_big));
	Com_para.setAlignment(Element.ALIGN_LEFT);
	Com_para.setAlignment(Element.ALIGN_JUSTIFIED);
	Com_para.setSpacingAfter(8);
	Com_para.setLeading(15);
	document.add(Com_para);
	paragraph = new Paragraph("eSa viuh LokLF; fji®VZ dSls le>w° \\", krutidev__small);
	paragraph.setAlignment(Element.ALIGN_LEFT);
	paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
	paragraph.setLeading(15);
	document.add(paragraph);
	paragraph = new Paragraph("LokLF; fji®VZ esa] ge vkid¢ fofHkUu ,l,uiht dk fo'ys\"k.k djrs gS vkSj vkid® vkuqoaf'kd t®f[ke ls g®us okys fofHkUu j®x®a dk ewY;ekiu djrs gSaAge us rhu rüo®a ij lwpuk nh gSA", krutidev_reg_big);
	paragraph.setAlignment(Element.ALIGN_LEFT);
	paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
	paragraph.setLeading(15);
	document.add(paragraph);
	Paragraph Com_para1 = new Paragraph(10);
	Com_para1.add(new Chunk("É- O;f‰xr t®[ke ºiÇfytsfud fjLd Ld®vjΩ dk eryc gS vkid¢ Mh,u, esa e©twn g®us okys fofHkUu Ádkj d¢ ,d ls vf/kd tsusfVd t®[ke dk lkjka'k vk°dM+kA O;f‰xr t®[ke vkid® crkrk gS dh fof'k\"V la[;k d¢ y®dlewg ls vkid¢ tSls ftu®VkbZi okys fdrus O;f‰;®a d® d®bZ fof'k\"V LokLF; voLFkk iSnk g®xh ;k fdlh xq.kfo'ks\"k dh laHkkouk g®xh A O;f‰xr t®[ke fof'k\"V :i ls vkid¢ thu®VkbZi ds vk/kkj ij vkid® g®us okyh fcekfj;ksa dh laHkkouk d¢ ckjs esa crkrk gSA mnkgj.k d¢ r©j% VkbZi Ñ e/kqesgdk Öå Áfr'kr O;f‰xr t®[ke bldk eryc gS dh vkid¢ tSls thu®VkbZi okys dqy Éåå esa ls Öå O;‰h;®a d® VkbZi Ñ e/kqesg O;k/kh gqbZ gS vkSj D;wafd vkidk thu®VkbZi Hkh ,slk gS blfy;s vkid® Hkh VkbZi Ñ e/kqesgdk [krjk gSA" , krutidev_reg_big));
	Com_para1.setAlignment(Element.ALIGN_LEFT);
			Com_para1.setAlignment(Element.ALIGN_JUSTIFIED);
			Com_para1.setLeading(16);
	document.add(Com_para1);
	Paragraph Com_para2 = new Paragraph(10);
	Com_para2.add(new Chunk("Ñ- y®dlewg t®[ke ;s ,d lkaf[;d lkjka'k gS vkSj o® crkrk gS dh fdlh j®x uss dqy loZlk/kkj.k y®dla[;k dh rqyuk esa fdrus y®x®a d® ÁHkkfor fd;k gqvk gSA y®dlewg t®[ke dk eryc gS dh fn;s gq, y®dla[;k d¢ rqyuk eas fdruh Áfr'kr turk j®x ls ÁHkkfor g®rh gSA mnkgj.k d¢ r©j % vxj e/kqesgdk y®dlewg t®[ke Ñâ Áfr'kr gS] r® Éåå O;‰h;®aesa ls Ñâ d® mud¢ thou dky esa e/kqesg g®us dh laHkkouk gSA" , krutidev_reg_big));
	Com_para2.setAlignment(Element.ALIGN_LEFT);
	Com_para2.setAlignment(Element.ALIGN_JUSTIFIED);
	Com_para2.setLeading(15);
	Com_para2.setSpacingBefore(8);
	document.add(Com_para2);
	Paragraph Com_para3 = new Paragraph(10);
	Com_para3.add(new Chunk("Ö- thu" , krutidev_reg_big));
	Com_para3.add(new Chunk(" X ", calibry));
	Com_para3.add(new Chunk(",uok;juesaV dk eryc d®√ fof'k\"V j®x g®us esa vkids vkuqoaf'kdh ºtsusfVDlΩ vkSj okrkoj.k d¢ chp dk lEcaa/k vkSj lgHkkxA mnkgj.k d¢ fy;s] Vk√i Ñ e/kqesg d¢ fy;s tsusfVDl vkSj ,uok;juesaV dk ºokrkoj.kΩ lgHkkx ÿe'k% Ñà vkSj âÜ gSA blls ;s lwfpr g®rk gS dh Vk√i Ñ e/kqesg esa ,uok;juesaV eryc okrkoj.k d¢ ƒVd®adk lgHkkx vf/kd gS vkSj blfy;s thou'kSyh esa t#jh cnyko ykdj ,sls O;k/kh dk O;oLFkkiu@j®d djuk laHko gSA", krutidev_reg_big));
	Com_para3.setAlignment(Element.ALIGN_LEFT);
	Com_para3.setAlignment(Element.ALIGN_JUSTIFIED);
	Com_para3.setLeading(15);
	Com_para3.setSpacingBefore(8);
	document.add(Com_para3);
	document.setMargins(45f,45f,18f,18f);
	document.newPage();
	document.add(img3);
	Paragraph Com_para4 = new Paragraph(10);
	Com_para4.add(new Chunk("O;f‰xr vkSj y®d lewg t®[ke ij vk/kkfjr vkid¢ t®[ke dk de] e/;e] mPp vkSj loZlkekU; ,slk ox dj.k fd;k tk ldrk gSA vkids t®[ke d® fn;s Ld®vj ls vkid® le> vk,xk fd vkid® fdlh j®xkoLFkk ds g®us dh laHkkouk gS ;k ughaA mnkgj.k d¢ r©j ij vxj Vk√i Ñ e/kqesg d¢ fy;s y®d lewg t®[ke Ñâ izfrîkr gS vkSj vkidk O;f‰xr t®[ke áÜ izfrîkr gS r® bldk vFkZ gS dh vkidks y®dlewg dh rqyuk esa bl j®x dk nqxuk t®[ke gSA blls lwfpr g®rk gS dh vkid® Vk√i Ñ e/kqesg dk mPp vkuqoaf'kd t®[ke gSA bl ifjfLFkrh esa vkid® dqN y{k.k®a ij /;ku nsus dh lykg nh tk;sxh ftl esa] ckj ckj is'kkc yxuk] otu esa c<©rh@ƒV©rh] /khjs Hkjus okys t[e@ƒko vkfn dk lekos'k g®rk gSA bld¢ vykok vkid® Vk√i Ñ e/kqesg d¢ y{k.k®a dk fujh{k.k djus d¢ fy;s fu;fer :Ik ls j‰ dh tk°p djokus d® dgk tk;sxkA mnkgj.k d¢ r©j ij % [kkus ls igys Hkw[ks isV ls dh gq√ vkSj [kkus d¢ ckn dh gq√ j‰ esa 'kÙj dh ek=k dk ¡ek.k crkus okyh tk°pA" , krutidev_reg_big));
	Com_para4.setAlignment(Element.ALIGN_LEFT);
	Com_para4.setAlignment(Element.ALIGN_JUSTIFIED);
	Com_para4.setLeading(15);
	Com_para4.setSpacingAfter(10);
	document.add(Com_para4);
	Paragraph paragraph1;
	paragraph1 = new Paragraph("eaS vius vkgkj vkSj ranq#Lrh dh fji®VZ dSls le>w° \\", krutidev__small);
	paragraph1.setAlignment(Element.ALIGN_LEFT);
	paragraph1.setAlignment(Element.ALIGN_JUSTIFIED);
	paragraph.setLeading(15);
	document.add(paragraph1);
	paragraph1 = new Paragraph("vkgkj vkSj ranq#Lrh foHkkx esa geus fofHkUu 'kkjhfjd xq.kfo'ks\"k®a dh rjQ vkidk #>ku fn[kkus okys ftu®VkbZi <w°< fudkys gSA vkid¢ ftu®VkbZi ij vk/kkfjr vkid¢ tsusfVd ifj.kke vkid® de] e/;e] mPp ;k lk/kkj.k ,sls pkj ox®aZ esa crk;s tk,axsA mnkgj.k d¢ r©j % vxj vkidk ftu®VkbZi ,slk lq>ko ns jgk g® dh vkid® Qk;cj d¢ lsou ls otu ?kVkus esa de Qk;nk g®us okyk gS] r® bldk vFkZ gS fd vki Qk;cj ls le`) vkgkj dk lsou vxj c<krs Hkh gS fQj Hkh vkid® vkidk otu vljnkj <ax ls de djus es enn ugh g®xhA ,slh ifjfLFkrh esa vkid® vkidk otu de djus d¢ dk;Zÿe esa Qk;cj lsou dk vkgkj tSlk gS oSlk gh j[kus dh lykg nh tk;sxhA mlh Ádkj vkid¢ ranq#Lrh fji®VZ esa vkidk ftu®VkbZi] ^vf/kd 'kkjhfjd xfrfo/kh;k° djus ls vkid¢ 'kjhj d® mPp ,j®fcd {kerk gS *,slk lq>ko ns jgk gS] r® vkid¢ ,j®fcd O;k;ke l=®a esa c<©rh djus ls vkid® Qk;nk g® ldrk gSA",krutidev_reg_big);
	paragraph1.setAlignment(Element.ALIGN_LEFT);
	paragraph1.setAlignment(Element.ALIGN_JUSTIFIED);
	paragraph1.setSpacingAfter(10);
	paragraph.setLeading(15);
	document.add(paragraph1);
	paragraph1 = new Paragraph("D;k d®√ bl fji®VZ d¢ ifj.kke eq>s le>k,xk\\", krutidev__small);
	paragraph1.setAlignment(Element.ALIGN_LEFT);
	paragraph1.setAlignment(Element.ALIGN_JUSTIFIED);
	document.add(paragraph1);
	paragraph1 = new Paragraph("th gk°A gekjs fo'ks\"kK tsusfVd dk≈fUlyj vkidh tk°p g®us d¢ ckn igys r; fd;s gq, ,d dk≈fUl«yx viÇb±VesaV esa vkid® vkid¢ fji®VZl d¢ lc ifj.kke foLrkj ls le>k,°xsA blesa vkidh vk;q] LokLF;] ifjokj dh oSn;d i`\"BHkweh vkSj thou'kSyh budh laiw.kZ ijh{kk djd¢ ml ij vk/kkfjr vkid® fofo/k O;k/kh;®a ls g®us okys [krj®a dk v/;;u djsaxs vkSj ml ij vk/kkfjr lykg nsaxsA ≈ij fn;s x, Vk√i Ñ e/kqesg d¢ mnkgj.k esa vxj vkidk tsusfVd t®[khe mPp gS] ysfdu vkidh thou'kSyh LokLF;iw.kZ gS vkSj@ ;k vkid¢ ifjokj esa fdlh d® vuqokaf'kd :i ls ;s O;k/kh ug» gq√ gS r® tsusfVd dk≈fUlyj vkidks e/;e ;k deoxZ t®[ke ds vuqlkj lykg nsaxs A",krutidev_reg_big);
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
	

	
	String repor1img = "C:/Genetics_IMAGES/Hindi/health_summary.png";
	Image repor1imgs = Image.getInstance(repor1img);
	repor1imgs.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), 150);
	document.add(repor1imgs);
	document.add(new Paragraph("\n"));
	PdfPTable report1 = new PdfPTable(6);
	report1.setWidths(new float[] { 4.3f, 1.0f, 1.0f, 0.8f, 1.1f, 1.5f });
	report1.setWidthPercentage(100);
	String[] report1header = new String[] { "Ckhekjh", "vkidk ifj.kke", "laHko ifj.kke" };
	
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
		if (columnreport1Header.equalsIgnoreCase("vkidk ifj.kke")) {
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
			String population_risk = "tula[;k" + "\n" + "dk tksf[ke";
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
			String your_risk = "vkidk ifj.kke";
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
				risk="Hkkjh tksf[ke";
				kruti_black = kruti_red;
			} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Medium Risk")) {
				healthdoll = "C:/Genetics_IMAGES/genetics/orange-mank.png";
				risk="e/;e tksf[ke";
				kruti_black = kruti_orange;
			} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Low Risk")) {
				healthdoll = "C:/Genetics_IMAGES/genetics/green-mank.png";
				risk="de tksf[ke";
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
	
	String[] report1subheader = new String[] { "Ckhekjh", "vkidk ifj.kke", "laHko ifj.kke" };
	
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
		if (columnreportsub1Header.equalsIgnoreCase("vkidk ifj.kke")) {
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
			String population_risk = "tula[;k" + "\n" + "dk tksf[ke";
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
			String your_risk = "vkidk ifj.kke";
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
					risk="Hkkjh tksf[ke";
					kruti_black = kruti_red;
				} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Medium Risk")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/orange-mank.png";
					risk="e/;e tksf[ke";
					kruti_black = kruti_orange;
				} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Low Risk")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/green-mank.png";
					risk="de tksf[ke";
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
	
	String[] report11subheader = new String[] { "vktkj", "vkidk ifj.kke", "laHkkO; ifj.kke" };
	
	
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
		if (columnreportsub11Header.equalsIgnoreCase("vkidk ifj.kke")) {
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
			String population_risk = "tula[;k" + "\n" + "dk tksf[ke";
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
			String your_risk = "vkidk ifj.kke";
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
					risk="Hkkjh tksf[ke";
					kruti_black = kruti_red;
				} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Medium Risk")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/orange-mank.png";
					risk="e/;e tksf[ke";
					kruti_black = kruti_orange;
				} else if (health1.getRISK_CATEGORY().equalsIgnoreCase("Low Risk")) {
					healthdoll = "C:/Genetics_IMAGES/genetics/green-mank.png";
					risk="de tksf[ke";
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
	String report2img = "C:/Genetics_IMAGES/Hindi/nutrition_summary.png";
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
	String[] report2header = new String[] { "xq.kfo'ks\"k", "vkidk ifj.kke", "laHko ifj.kke" };
	
	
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
	String[] reportsub2header = new String[] { "xq.kfo'ks\"k", "vkidk tk√Ç¬°p urhtk", "laHko ifj.kke" };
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
	String[] reportsub3header = new String[] { "xq.kfo'ks\"k", "vkidk ifj.kke", "eqedhu ifj.kke" };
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
	String report3img = "C:/Genetics_IMAGES/Hindi/fitness_summary.png";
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
	String[] report3header = new String[] { "xq.kfo'ks\"k ", "vkidk ifj.kke", "laHko ifj.kke" };
	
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
	String[] reportsub5header = new String[] { "xq.kfo'ks\"k ", "vkidk tk√Ç¬°p urhtk", "laHko ifj.kke" };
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
	Phrase DISEASE_DESCRIPTION = new Phrase(new Chunk("fooj.k", krutidev_bold));
	Phrase YOUR_RESULT = new Phrase(
			new Chunk("vkidk ", krutidev_reg));
	YOUR_RESULT.add(new Phrase(
			new Chunk("\n"+ "ifj.kke", krutidev_bold)));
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
			HealthReportcellimg1.addElement(new Chunk("tula[;k dk tksf[ke", krutidev_reg));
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
			HealthReportcellimg2.addElement(new Chunk("vkidk ifj.kke", krutidev_reg));
			HealthReport.addCell(HealthReportcellimg2);
			HealthReportcell = new PdfPCell(new Phrase("lykg", krutidev_bold));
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
	Phrase TRAIT_DESCRIPTION = new Phrase(new Chunk("fooj.k", krutidev_bold));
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
			Phrase POSSIBLE_OUTCOME_FIT = new Phrase(new Chunk("laHko ifj.kke",krutidev_bold));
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
			NutritionReportcell = new PdfPCell(new Phrase("lykg", krutidev_bold));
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
			Phrase POSSIBLE_OUTCOME_FIT = new Phrase(new Chunk("laHko ifj.kke",krutidev_bold));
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
			FitnessReportCell = new PdfPCell(new Phrase("lykg", krutidev_bold));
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
	String fitnesstrait = "C:/Genetics_IMAGES/Hindi/Health.png";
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
	String[] health_gene_header = new String[] { "jksx", "thu ijh{k.k fd;k x;k" };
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
	String[] health_gene_header1 = new String[] { "jksx", "thu ijh{k.k fd;k x;k" };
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
	String[] health_gene_table2 = new String[] { "jksx", "thu ijh{k.k fd;k x;k" };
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
	String nutitrait = "C:/Genetics_IMAGES/Hindi/nutrition.png";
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
	String[] nutri_gene_header = new String[] { "xq.k/keZ", "thu ijh{k.k fd;k x;k" };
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
	String[] nutri_gene_header1 = new String[] { "xq.k/keZ", "thu ijh{k.k fd;k x;k" };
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
	String fitnesstraitimg = "C:/Genetics_IMAGES/Hindi/fitness.png";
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
	String[] fitness_gene_header = new String[] {"xq.k/keZ","thu ijh{k.k fd;k x;k"};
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
	String disclaim = "C:/Genetics_IMAGES/Hindi/disclaimer.png";
	Image disc = Image.getInstance(disclaim);
	disc.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), 90);
	document.add(disc);
	document.add(new Paragraph("\n"));
	Paragraph discliamerpara = new Paragraph(
			"\r\n" + 
			"ekuoh thu®fed Mh,u, d¢ oS|d ñ\"Vh ls egüoiw.kZ tsusfVd varj <w°< d¢ vuqokaf'kd [krjk ;k fofHkÈ j®x®a d¢ rjQ jgusokyk 'kjhj dk #>ku@;k mld¢ xq.kfo'ks\"k bldh O;k[;k djus d¢ gsrw ls bu tk°p® d® fd;k tkrk gSA ,slh tk°p®a d¢ ifj.kke®a d® ¡ekf.kr djd¢ mldh iq\"Vh djusd¢ fy;s vxyh tk°p® dh vko';drk g®rh gS rFkk mlij d®√ Hkh d`rh djus ls igys oS|d fo'ks\"kK®a d¢ lyk∫ dh t:jr g®rh gS ftld¢ fy, baMl ftEesnkj ugh g®xkA tsusfVd t®[ke d¢oy fdlh O;‰hd¢ tsusfVd voLFkkd¢ lwpd g®rs gSA feyh gq√ tkudkjh vxj fdlh fof'k\"V j®x ls ;k voLFkk ls B®l [krjk g®us dk lad¢r ugh nsrh gS r® Hkh mldk vFkZ ,slk ugh g®rk dh  o® O;‰h ml fof'k\"V j®x ls laiw.kZ :i ls lqjf{kr gSA mlh ¡dkj ;fn ¡kIr tkudkjh ls fdlh fof'k\"V j®x ls ;k voLFkk ls B®l [krjk g® ,slk fu\"iÈ gqvk fQj Hkh o® j®x ;k voLFkk fuekZ.k g®us dk iqf\"Vdj.k gqvk ,slk ugh dg ldrsA fdlh Hkh O;‰h d¢ 'kjhj esa fdlh fof'k\"V LokLF; voLFkk fuekZ.k g®us dh laHkkouk mld¢ thou 'kSyh ij vkSj vU; ƒVd®a ij fuHkZj g®rh gSA tsusfVDl ;s fdlh Hkh O;‰h d¢ vfLrRo dk d¢oy ,d vkaf'kd fp= g®rk gSA rFkk tsusfVd tkudkjh dk fujarj fodkl g®rk jgrk gS vkSj fdlh Hkh le; tsusfVDl dh LokLFk esa g®us okyh Hkwfedk dk flQZ Fk®Mk lk va'k baMl le> ldrk gS vkSj LokLF; ;k j®x®a dh orZeku voLFkk flQZ ¡f'kf{kr MÇDVj ;k vU; d®√ Hkh LokLF; ¡nkrkgh vU; lc ƒVd®a dk lanHkZ ysd¢ le>k ldrk gSA bld¢ vykok baMl dh lsok,° mld¢ lgk∏;d laLFkkav®a d¢ vius vius fof'k\"V {ks= d¢ fo'ks\"kKrk ij ¡eq[k :i ls fuHkZj g®us d¢ dkj.k tk°p® d¢ ifj.kke®a esa dqN varj vk ldrs gSA ,sls varj®ad¢ fy;s baMl ftEesnkj ugh g®xk( bld¢ flok MsVk lOgZj esa g®us okyh [kjkch rFkk gkuh rFkk gekjs fu;a=.k d¢ ckgj g®us okys fdlh Hkh vkiükh ls vkidk uewuk ;k tkudkjh [k® tkrh gS r® baMl ftEesnkj ugh g®xk A tk°p djokus okyk O;‰h mls igys ls jgus okys fdlh O;k/kh ;k j®x d¢ fy;s ftl rK LokLF; lsok ¡nkrk dh ;k fo'ks\"kK MÇDVj dh lykg ys jgk gS o® mls pkyw gh j[ks A baMl d¢ lsok dk d®√ Hkh va'k vFkkZr fji®VZl] tkudkjh dÇy] tsusfVd dk≈fUl«yx dÇy vkSj bld¢ vykok vU; d®√ Hkh lsok bu lcd® O;olkf;d LokLF; lykg] funku vkSj √ykt dk fodYi vFkok cnyh fodYi ugh ekuk tk ldrk A ,sls lsokv®a d® ykxw g®us okys d+kuwu d¢ varxZr eq[; :Ik ls baMl dh lsok,° fdlh Hkh ¡dkj d¢ oÇjaVh d¢ fcuk nh tkrh gS A blesa O;‰ dh gq√] v¡R;{k :i ls lq>k√ gq√ ;k bEIyk√M oÇjaVh vkWQ ep±VWfcfyVh] lsokdk vkSfpR; ºfQVusl QÇj v iiZtΩ vkSj vuqYyaƒu ºuÇu bU›»tesaVΩ bu vkSj ;gk° ugh fn;s x, lHkh oÇjaVht dk lanHkZ gSA",krutidev_reg);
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
	String lastimg = "C:/Genetics_IMAGES/Hindi/Last_Page.jpg";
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
