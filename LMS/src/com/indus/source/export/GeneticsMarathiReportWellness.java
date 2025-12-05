package com.indus.source.export;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.text.WordUtils;
import org.hibernate.Session;
import com.indus.source.form.GeneReportDataPojo;
import com.itextpdf.text.Anchor;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfGState;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPCellEvent;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.draw.LineSeparator;

public class GeneticsMarathiReportWellness extends AbstractITextPdfView implements PdfPCellEvent {



	protected void buildPdfDocument(Map<String, Object> model, Document document, PdfWriter writer,
			HttpServletRequest req, HttpServletResponse response) throws Exception {

		Font calibrifonttablelight = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 9);
		Font fontoftable = new Font(FontFamily.HELVETICA, 9f, Font.NORMAL, BaseColor.BLACK);
		Font fontoftable_small = new Font(FontFamily.HELVETICA, 7f, Font.NORMAL, BaseColor.BLACK);
		Font fontofsecondpage = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 10);
		Font result = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 13);
		Font calibriregulartableoutcome = FontFactory.getFont("C:/Windows/Fonts/calibri.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 10);
		Font krutidev_reg = FontFactory.getFont("C:/Windows/Fonts/Kruti_Dev_100__Bold.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 10, 0, BaseColor.BLACK);
		Font fontofsecondpagebold = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 10);
		Font krutidev_reg_dis = FontFactory.getFont("C:/Windows/Fonts/K010.TTF", BaseFont.IDENTITY_H, BaseFont.EMBEDDED,
				9);
		Font krutidev_reg_big = FontFactory.getFont("C:/Windows/Fonts/K010.TTF", BaseFont.IDENTITY_H, BaseFont.EMBEDDED,
				9);
		Font krutidev_reg_medium = FontFactory.getFont("C:/Windows/Fonts/Kruti_Dev_100__Bold.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 11);
		Font krutidev_reg_header = FontFactory.getFont("C:/Windows/Fonts/Krutidev_060_bold.TTF", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 25);
		Font krutidev_bold_WHITE = FontFactory.getFont("C:/Windows/Fonts/Krutidev_060_bold.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 25, 0, BaseColor.WHITE);
		Font krutidev__small = FontFactory.getFont("C:/Windows/Fonts/Kruti Dev 501 Bold.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 12, 0, BaseColor.BLACK);
		Font krutidev_bold_BLACK = FontFactory.getFont("C:/Windows/Fonts/Kruti Dev 501 Bold.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 15, 0, BaseColor.BLACK);
		Font krutidev_bold_header = FontFactory.getFont("C:/Windows/Fonts/Kruti_Dev_100__Bold.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 15, 0, BaseColor.BLACK);
		Font krutidev_bold_title_black = FontFactory.getFont("C:/Windows/Fonts/K010.ttf",
				BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 20, 0, BaseColor.BLACK);
		Font krutidev_bold_title_white = FontFactory.getFont("C:/Windows/Fonts/K010.ttf",
				BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 20, 0, BaseColor.WHITE);
		Font krutidev_reg_bold = FontFactory.getFont("C:/Windows/Fonts/K010.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 13);
		Font fontofsecondpageRed = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 10, 0, new BaseColor(243, 67, 54));
		Font fontofsecondpageGreen = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 10, 0, new BaseColor(0, 168, 89));
		Font fontofsecondpageGray = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 10, 0, new BaseColor(77, 77, 77));
		Font fontofsecondpageOrange = FontFactory.getFont("C:/Windows/Fonts/calibrib.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 10, 0, new BaseColor(245, 134, 52));

		Font resultRed = FontFactory.getFont("C:/Windows/Fonts/Kruti_Dev_100__Bold.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 15, 0, new BaseColor(243, 67, 54));
		Font resultOrange = FontFactory.getFont("C:/Windows/Fonts/Kruti_Dev_100__Bold.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 15, 0, new BaseColor(245, 134, 52));
		Font resultGreen = FontFactory.getFont("C:/Windows/Fonts/Kruti_Dev_100__Bold.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 15, 0, new BaseColor(0, 168, 89));
		Font resultGray = FontFactory.getFont("C:/Windows/Fonts/Kruti_Dev_100__Bold.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 15, 0, new BaseColor(77, 77, 77));
		Font krutidev_bold_header_sub = FontFactory.getFont("C:/Windows/Fonts/Kruti_Dev_100__Bold.ttf",
				BaseFont.IDENTITY_H, BaseFont.EMBEDDED, 11, 0, BaseColor.BLACK);
		Font fontofsecondpageRedkruti = FontFactory.getFont("C:/Windows/Fonts/K010.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 11, 0, new BaseColor(243, 67, 54));
		Font fontofsecondpageGreenkruti = FontFactory.getFont("C:/Windows/Fonts/K010.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 11, 0, new BaseColor(0, 168, 89));
		Font fontofsecondpageGraykruti = FontFactory.getFont("C:/Windows/Fonts/K010.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 11, 0, new BaseColor(77, 77, 77));
		Font fontofsecondpageOrangekruti = FontFactory.getFont("C:/Windows/Fonts/K010.ttf", BaseFont.IDENTITY_H,
				BaseFont.EMBEDDED, 11, 0, new BaseColor(245, 134, 52));
		String red_arrow_img = "C:/Genetics_IMAGES/v2/red-arrow.png";
		Image red_arrow = Image.getInstance(red_arrow_img);
		String med_arrow_img = "C:/Genetics_IMAGES/v2/orange_arrow.png";
		Image med_arrow = Image.getInstance(med_arrow_img);
		String low_arrow_img = "C:/Genetics_IMAGES/v2/green_arrow.png";
		Image low_arrow = Image.getInstance(low_arrow_img);
		String typ_arrow_img = "C:/Genetics_IMAGES/v2/Gray.png";
		Image typ_arrow = Image.getInstance(typ_arrow_img);
		@SuppressWarnings("unchecked")
		Map<String, List<GeneReportDataPojo>> version2data = (Map<String, List<GeneReportDataPojo>>) model
				.get("GeneticspatientData");
		String your_risk_img = null;
		List<GeneReportDataPojo> patientDatalist = version2data.get("dynamicdata");
		List<GeneReportDataPojo> FoodSources = version2data.get("foodsource");
		List<GeneReportDataPojo> Glossary = version2data.get("glossary");
		List<GeneReportDataPojo> HindiRef = version2data.get("hindiRef");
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
		Paragraph nameval = new Paragraph(WordUtils.capitalizeFully(patientDatalist.get(0).getNAME().trim()),
				fontoftable);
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
			if (patient.getTYPE() != null && patient.getTYPE().equalsIgnoreCase("Nutri")) {
				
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
		img3.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), 150);
		document.add(img3);
		String REPORT_VERSION = patientDatalist.get(0).getREPORT_VERSION();
		Paragraph paragraph = null;

			paragraph = new Paragraph(
					"ekuoh vkjksX; gs tuqdh;ss o i;kZoj.k ;kaP;krhy tVhy laidkZrwu r;kj >kys vkgs- ¼;ke/;s thou'kSyh] vkgkjkP;k lo;h] dk;Z{kerk]rk.k&r.kko vkf.k lalxZ ;k loZ xks\"Vhapk varHkkZo vlrks-½dsoG vkjksX; uOgs] rj ekuokP;k çR;sd LoHkko oSf'k\"Vîke/;s tuqdh;ss ?kVd vlrks- Eg.kwup tuqdh;s ekfgrh gk ekuoh vkjksX;krhy ,d vlk tVhy ?kVd vkgs T;ko:u rqeP;k MksG~;kapk jax]rqEgkyk dks.krs vUu vkoMsy]rqEgkyk vkjksX;kP;k useD;k dqBY;k leL;k laHkorkr o ,[kk|k i;kZoj.kh; cnykyk fdaok O;k;keklkj[;k 'kkjhfjd gkypkyhyk rqeps 'kjhj d'kkçdkjs çfrlkn nsrkr v'kk vusd xks\"Vh Bjrkr- rqeP;krhy tuqds] thoulRo o çf'k{k.k ;kapk ,df=r ifj.kke gksÅu rqeps lq–< O;fäeRo r;kj gksrs-",krutidev_reg_big);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setSpacingAfter(10);
		document.add(paragraph);
		paragraph = new Paragraph("tuqd'kkL= Eg.kts dk; \\", krutidev__small);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setLeading(10);
		document.add(paragraph);
		paragraph = new Paragraph(
				"tuqds d'kkçdkjs dke djrkr] vkf.k MksG~;kaP;k jaxkalkj[kh O;fäeRokrhy oSf'k\"Vîs ikydkadMwu eqykae/;s d'kkçdkjs ;srkr ;kpk vH;kl Eg.kts tuqd'kkL= gks;- ¼R;kykp tuqd'kkL= vlsgh Eg.krkr½",krutidev_reg_big);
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
				"vkiys 'kjhj vla[; is'khauh cuysys vkgs- ;k is'khaP;k ygku ygku lewgkusp çR;sd ltho cuysyk vkgs- çR;sd is'khP;k vkr ,d U;qDyhvl vlrks] T;ke/;s Mh,u, ¼Mhv‚DlhfjcksU;qDysbd vWflM½ ekQZr r;kj dj.;kr vkysyh tuqfd;s ekfgrh lkBowu Bsoysyh vlrs- „… Økseks>ksEl e/;s laiw.kZ Mh,u, lkBoysyk vlrks- tuqd gk Økseks>kse oj vlysyk Mh,u, pk ,d Hkkx vlrks T;ke/;s rqeP;k 'kjhjkph oSf'k\"Vîs vlrkr o rqeps 'kjhj gtkjks iks\"kdæO;s d'kh]d/kh o dqBs r;kj djrs ;klanHkkZrhy lwpuk vlrkr- tx.;klkBh iks\"kdæO;s xjtsph vlrkr vkf.k rh vkiY;k 'kjhjkrhy vusd çdkjph dkes djrkr- çR;sd tuqdke/;s ,]Vh]lh vkf.k th ;k pkj dksMP;k gtkjks tksMîk vlrkr T;krwu rqepk tuqfd; ladsrkad r;kj gksrks-çR;sd tuqdke/;s gh pkj dksM vusd çdkjs xqaQysyh vlrkr] rqeP;k 'kjhjkP;k fodklklkBh o dk;Z{kerk fuekZ.k dj.;klkBh ykx.kkjh iks\"kdæO;s r;kj dj.;klkBh ykx.kkjk ladsrkad fuekZ.k dj.;klkBh vko';d vfeuks vWflM r;kj djrkuk ;k v{kjkapk vusd ekxkaZuh mi;ksx dsyk tkrks- "
				,krutidev_reg_big);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setSpacingAfter(10);
		paragraph.setLeading(14);
		document.add(paragraph);
		paragraph = new Paragraph("tuqd'kkL=krhy oSfo/; Eg.kts dk; \\", krutidev__small);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setLeading(14);
		document.add(paragraph);
			Paragraph vari_para = new Paragraph(10);
			vari_para.add(new Chunk(
					"Mh,u,P;k Øekrhy oSfo/;kps o.kZu dj.;klkBh tuqfd; oSfo/; gh laKk okijyh tkrs- vkiY;k lokaZpk totoG",krutidev_reg_big));
			vari_para.add(new Chunk(" 99% ", fontoftable_small));
			vari_para.add(new Chunk("Mh,u, leku vlrks- i.k] R;kr vlysy ", krutidev_reg_big));
			vari_para.add(new Chunk("1% ", fontoftable_small));
			vari_para.add(new Chunk(
					"oSfo/; vkiY;kyk fof'k\"Vîiw.kZ cuors- tuqfd; oSfo/;kus tuqdkaps vusd Lo#i r;kj gksrkr R;kauk ^,yhy* vls Eg.krkr- vkiY;k çR;sd tuqfd; yksdl ¼Økseks>kseP;k fLFkrh½toG nksu ,yhy vlrkr- R;krhy ,yhyph çR;sdh ,d tksMh çR;sd ikydkdMwu vkysyh vlrs- ,yhyph çR;sd tksMh fof'k\"V yksdlP;k tuqdkps çfrfuf/kRo djr vlrs-",
					krutidev_reg_big));
			vari_para.setAlignment(Element.ALIGN_LEFT);
			vari_para.setAlignment(Element.ALIGN_JUSTIFIED);
			vari_para.setSpacingAfter(10);
			vari_para.setLeading(14);
			document.add(vari_para);
		
	
			paragraph = new Paragraph(
					"fdeku ,d VDdk lq–< yksdla[;sr vk<Gwu ;s.kkj~;k tuqdh; oSfo/;kyk ^i‚yheksQhZte* vls Eg.krkr- tuqdh; oSfo/;kps vusd çdkj vkgsr ijarq ,d U;wDyhvksVkbZM i‚yheksQhZtEl ¼,l,uih½ gk tuqdh; oSfo/;krhy vR;ar egRokpk oxZ vkgs- ,l,uih e/khy U;wDyhvksVkbZM gs flaxy tuqdh; v{kj ¼,]Vh]lh fdaok th½ vkikilkr tkxk cnyw 'kdrkr- T;kçek.ks ,dk v{kjkph tkxk cnyY;kus 'kCnkpk vFkZ cnyrks R;kpçek.ks  Mh,u, e/khy gk ,dk U;wDyhvksVkbZMpk cny vkiY;k 'kjhjkr veqykxz cny ?kMow 'kdrks- mnk- xksV / dksV ;k 'kCnkr th ;k v{kjk,soth lh gs v{kj vkY;kl nksUgh 'kCnkarhy  brj v{kjs rhp vlwuns[khy 'kCnkpk vFkZ cnyrks- dkgh fof'k\"V yksdkae/;s vusd tuqds leku vlrkr R;keqGs v'kk yksdkaph LoHkkooSf'k\"Vîs fdaok vkjksX;fo\"k;d ifjfLFkrh ns[khy lkj[;kp vlrkr] fdaok v'kk yksdkae/;s dkgh oSf'k\"Vîs BGdi.ks fnlwu ;srkr-",
					krutidev_reg_big);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setSpacingAfter(10);
		paragraph.setLeading(14);
		document.add(paragraph);
		paragraph = new Paragraph("tuqdh; oSfo/; usgehp ÞokbZVß vlrs dk\\", krutidev__small);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setLeading(14);
		document.add(paragraph);
			paragraph = new Paragraph(
					"tuqdh; oSfo/;kyk ljldV Þpkaxysß fdaok ÞokbZVß Eg.krk ;sr ukgh- myV tuqdh; oSfo/; Eg.kts ,dkp tuqdkps fujfujkGs çdkj vlrkr- dkgh tuqdh; oSfo/;s vkiY;kyk vkjksX;kP;k dkgh fof'k\"V leL;k fuekZ.k dj.;kl lgdk;Z djrkr- ¼/kksD;kP;k xzaFkh½ rj dkgh oSfo/;s vkjksX;kyk gks.kkj~;k dkgh vktkjkaiklwu vkiys j{k.k djrkr ¼laj{k.k xzaFkh½- gs loZ tuqdkP;k çdkjkoj voyacwu vlrs ¼tuqdkP;k ,yhyph dqByh tksMh miyC/k vkgs R;kçek.ks½- çR;sdkP;k oSf'k\"Vîkrhy oSfo/;kçek.ks tuqdh; ço`Ùkh osxosxG~;k vlrkr-",krutidev_reg_big);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setLeading(14);
		document.add(paragraph);

		document.setMargins(30f, 30f, 20f, 18f);
		document.newPage();
		String IMG4 = "C:/Genetics_IMAGES/v2 Marathi/Und.jpg";
		Image img4 = Image.getInstance(IMG4);
		img4.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), 150);
		document.add(img4);
		paragraph = new Paragraph("Mh,u,okbt+ Eg.kts dk;\\ ", krutidev__small);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setLeading(14);
		document.add(paragraph);
			paragraph = new Paragraph(
					"Mh,u,okbZt gs ,dk xzkgdklkBh FksV tuqfd; pkp.kh vkgs- ;k pkp.kheqGs rqeP;k 'kjhjkr vlysyh fofo/k iks\"k.k ok ranq#LrhP;k ifjek.kkaph ekfgrh ?ksrk ;srs-vkjksX;kP;k o LokLF;kP;k –\"Vhus ;ksX; xks\"Vhaph fuoM dj.;klkBh gh pkp.kh egRokph vkgs- ;ksX; vkgkj] vkjksX;iw.kZ fnup;kZ o ,dw.k LokLF;kP;k –\"Vhus dkgh lYys ?;k;ps vlY;kl rqEgh Mh,u,okbZt vkjksX; gh pkp.kh d: 'kdrk- Mh,u,okbZt vkjksX; pkp.kh dsY;kus dcksZnds] thoulRos o çfFkuklkj[;k ?kVdkauk rqeps 'kjhj nsr vlysyk çfrlkn tk.kwu ?ksÅ 'kdrk] R;kpk rqEgkyk vkgkj Bjorkuk [kwi Qk;nk gksbZy- rqeph tuqds rqeph f[kykMwo`Ùkh ns[khy Bjorkr- rqeP;k 'kjhjkyk btk gks.;kph {kerk o O;k;kekpk rqeP;k 'kjhjkoj gks.kkjk ldkjkRed ifj.kke ns[khy Bjorkr- ;k ifj.kkekuqlkj rqEgh rqeP;k 'kjhjkyk dks.kR;k çdkjP;k O;k;kekpk Qk;nk gksrks vkf.k rqEgkyk dkgh fof'k\"V çdkjph btk gks.;kiklwu 'kjhjkpk cpko djk;pk vlsy rj rqEgkyk dks.krh dkGth ?;k;yk goh ;klaca/kh fu.kZ; ?ksrk ;sbZy- rqeph eqyHkwr tuqdh; ekfgrh vkf.k rqEgkyk vko';d vlysyh eqyHkwr vkgkj vkf.k ranq#Lrh ;kapk ;ksX; la;ksx ?kMowu vk.kY;kl rqEgkyk rqeP;k vkjksX;klaca/kh vlysyh /;s;s lgt xkBrk ;srhy- vkf.k ÞMh,u,okbZt vkjksX;ß gh tuqdh; pkp.kh rqeP;k ;k /;s;oknh çoklkrhy egRokpk ekxZn'kZd o lkscrh vlw 'kdrs-",krutidev_reg_big);

		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setLeading(14);
		paragraph.setSpacingAfter(15);
		document.add(paragraph);
		
		paragraph = new Paragraph(
				"Mh,u,okbZt vkjksX; fjiksVZe/;s ek÷;k 'kjhjkrhy tuqdh; /kksds nk[ko.kkjh tuqdh; ekfgrh d'kkçdkjs ekaMysyh vlrs\\",
				krutidev__small);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setLeading(14);
		document.add(paragraph);
			paragraph = new Paragraph(
					"rqeP;kr dks.kR;k çdkjph tuqds vkgsr gs let.ks egRokps vkgs] ts.ksd:u rqEgkyk rqeP;k 'kjhjkrhy vusdkfo/k fLFkrhaph o oSf'k\"Vîkaph dYiuk ns.kkj~;k tuqdh; tks[khek o ço`Ùkhaph dYiuk ;sbZy- osxosxG~;k tuqdh; fLFkrh vksG[k.;kP;k çfØ;syk tuqdkaps oxhZdj.k vls Eg.krkr- Mh,u,okbZt pkp.khe/;s oSf'k\"Vîk'kh layXu vlysyh çdkf'kr >kysY;k 'kkL=h; vH;klko:u fl) >kysyh ,d fdaok vusd oSfo/;iw.kZ tuqds ¼fo?kkrd vkf.k laj{kd v'kh nksUghgh çdkjph tuqfd; :is½ fuoMyh tkrkr vkf.k rqeP;k Mh,u, ps oxhZdj.k gksÅu rqEgh ,yhyP;k dqBY;k tksMîk /kkj.k djrk rs letrs- vkEgh ykGsP;k ueqU;ke/kwu dk<wu ?ksrysY;k rqeP;k Mh,u, ps oxhZdj.k dj.;klkBh vR;k/kqfud tuqdh; pkp.;kapk voyac djrks- T;k ç;ksx'kkGsr ;k pkp.;k ?ksrY;k tkrkr R;ke/;s v|;kor ra=kapk okij dsysyk vlrks o ç;ksx'kkGsps loZ fu;e ikGwup rsFks dke dsys tkrs- xq.koÙkk pkp.kh o xq.koÙksph [kk=h d:u ?ks.;klkBh çR;sd VII;koj pkp.kh dsyh tkrs- ç;ksx'kkGsr r;kj >kysY;k tuqdkaP;k oxhZdj.kkP;k ekfgrhpk iq<sgh ¼baMlP;k rK ck;ksbUQeWZfVDl 'kkL=Kkauh r;kj dsysY;k½ jkscLV ck;ksbUQeWZfVDl ikbZiykbupk okij d:u ikBiqjkok dsyk tkrks- tuqdkaP;k oSf'k\"Vîk'kh layXu vlysY;k rqeP;k fofo/k tuqdkaP;k oxhZdj.kkoj rqeps fudky voyacwu vlrkr- ",krutidev_reg_big);
		
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setSpacingAfter(15);
		paragraph.setLeading(14);
		document.add(paragraph);
		paragraph = new Paragraph("Mh,u,okbZt vkjksX; fjiksVZe/;s dks.krs fofo/k foHkkx vlrkr\\", krutidev__small);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setLeading(14);
		document.add(paragraph);
			Paragraph Com_para = new Paragraph(10);
			Com_para.add(new Chunk(
					"rqeP;k Mh,u,okbZt vkjksX; fjiksVZe/;s 2 foHkkxkr ,dw.k 44 ekuds vlrkr- R;ke/;s iks\"k.k 31 o ranq#Lrh laca/kh 13 ekuds vlrkr- ;kaiSdh çR;sd foHkkxkps osxosxG~;k 'kkjhfjd çfØ;kaoj gks.kkj~;k ifj.kkekauqlkj fofo/k mi 'kk[kkae/;s oxhZdj.k gksrs- ¼mnk- vkgkj vkf.k otu½- ;k vgokykph ifgyh dkgh ikus rqEgkyk ,dw.k 44 ekudkaP;k fudkykapk lkjka'k nsrkr- iq<hy ikukaoj rqEgkyk ri'khyokj vgoky vkf.k rqeP;k tuqdh; ifj.kkekaoj vk/kkfjr lYys fnysys vlrkr- "					
					,krutidev_reg_big));
			Com_para.setSpacingAfter(3);
			Com_para.setLeading(14);
			document.add(Com_para);
		document.setMargins(30f, 30f, 20f, 18f);
		document.newPage();
		String IMG5 = "C:/Genetics_IMAGES/v2 Marathi/Und.jpg";
		Image img5 = Image.getInstance(IMG5);
		img5.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), 150);
		document.add(img5);
		paragraph = new Paragraph(";k vgokykrhy ifj.kke d'kkçdkjs letwu ?;kos\\", krutidev__small);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setLeading(14);
		document.add(paragraph);
		paragraph = new Paragraph(
				"ifj.kke Li\"V vkf.k FksV fnysys vlrkr- rqeP;k tuqdkaP;k çdkjkuqlkj rqeP;k fofo/k tuqdh; oSf'k\"Vîkaph ekfgrh ;k vgokykr fnysyh vlrs- ifj.kke lgti.ks letwu ?ksrk ;kosr ;klkBh R;kauk fofo/k jax fnysys vlrkr-",
				krutidev_reg_big);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setSpacingAfter(15);
		paragraph.setLeading(14);
		document.add(paragraph);
	

		if (REPORT_VERSION.equalsIgnoreCase("v2.3")) {
			PdfPTable Nutri_stat_table = new PdfPTable(4);
			Nutri_stat_table.setWidths(new float[] { 4.0f, 1.5f, 2.5f, 2.5f });
			String[] nutri_header = new String[] { "fu\"d\"kZ", "jax ladsr", "fpUg","vgokykr fu\"d\"kkZpk vFkZ" };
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
			Nutri_stat_cell11 = new PdfPCell(new Phrase("fOgVWfeu ch12 derjrsph mPp 'kD;rk", krutidev_reg_big));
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
			Nutri_stat_cell14 = new PdfPCell(new Phrase("dehrdeh vuqdwy ifj.kke", fontofsecondpageRedkruti));
			Nutri_stat_cell14.setUseAscender(true);
			Nutri_stat_cell14.setVerticalAlignment(PdfPCell.ALIGN_MIDDLE);
			Nutri_stat_cell14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			Nutri_stat_cell14.setFixedHeight(40);
			Nutri_stat_table.addCell(Nutri_stat_cell14);
			PdfPCell Nutri_stat_cell21 = new PdfPCell();
			Nutri_stat_cell21 = new PdfPCell(new Phrase("e�;e ,j�fcd {kersph 'kD;rk", krutidev_reg_big));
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
			Nutri_stat_cell31 = new PdfPCell(new Phrase("mPp ,j�fcd {kersph 'kD;rk", krutidev_reg_big));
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
			Nutri_stat_cell41 = new PdfPCell(new Phrase("O;k;ke dj.;klkBh fof'k\"V �sj.kk", krutidev_reg_big));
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
		} 
		
		
	
		document.setMargins(30f,30f,20f,18f);
		document.newPage();
		String IMG6 = "C:/Genetics_IMAGES/v2 Marathi/Und.jpg";
		Image img6 = Image.getInstance(IMG6);
		img6.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), 150);
		document.add(img6);
			
	
		paragraph = new Paragraph("ek>k tuqdh; vgoky letwu ?ks.;kl eyk baMl e/khy dks.kh enr djsy dk\\",
				krutidev__small);
		paragraph.setAlignment(Element.ALIGN_LEFT);
		paragraph.setAlignment(Element.ALIGN_JUSTIFIED);
		paragraph.setLeading(14);
		document.add(paragraph);
			paragraph = new Paragraph(
					"gks;- vkeP;kdMs rK tuqdh; leqins'kdkapk o M‚DVjkapk lewg vkgs- tks rqEgkyk rqepk tuqdh; vgoky lksI;k i)rhus letkowu lkaxrhy- vkeP;k vusd leqins'kd o M‚DVjkaiSdh ,dklkscr rqeps leqins'ku l= fuf'pr dj.;kr ;sbZy- ts.ksd:u rqeP;k fjiksVZoj ppkZ gksÅ 'kdsy- ;k l=ke/;s rqEgkyk Mh,u,okbZt pkp.khe/;s rqeP;k useD;k dqBY;k ueqU;kph pkp.kh ?ksryh xsyh vkgs vkf.k pkp.khpk ifj.kke dk; >kyk vkgs gs letkowu lkax.;kr ;sbZy- rqeP;k tuqdh; ifj.kkekauqlkj rqEgkyk lYys fnys tkrhy o rqeP;k 'kjhjkr lkiMysY;k leL;kaps çfrca/k o O;oLFkkiu d'kkçdkjs djrk ;sbZy gs Li\"V dsys tkbZy-",
					krutidev_reg_big);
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
			Paragraph one_para = new Paragraph(10);
			one_para.add(new Chunk("� ", fontoftable));
			one_para.add(new Chunk(
					"Mh,u,okbZt osyusl rqeP;k 'kkjhfjd fLFkrhps funku djr ukgh- ;k vgokykr n'kZoysY;k tuqdh; ço`Ùkh ftuksfeDl 'kkL=ke/;s miyC/k vlysY;k v|;kor ra=Kkukoj vk/kkfjr vlwu gk vgoky Eg.kts dsoG ,d lkaf[;dh ekaM.kh vkgs o mÙke vkjksX;klaca/khps fu.kZ; ?ks.;klkBh ;k vgokykpk okij dsyk tkrks- "
					,krutidev_reg_big));
			one_para.setAlignment(Element.ALIGN_LEFT);
			one_para.setAlignment(Element.ALIGN_JUSTIFIED);
			one_para.setLeading(14);
			document.add(one_para);
		Paragraph two_para = new Paragraph(10);
		two_para.add(new Chunk("� ", fontoftable));
		two_para.add(new Chunk(
				";k vgokyke/;s uewn dsysys loZ lYys o lqpoysY;k loZ pkp.;k rqeP;k M‚DVjka'kh ppkZ dsY;kf'kok; vkeykr vk.kw udk-"
				,krutidev_reg_big));
		two_para.setAlignment(Element.ALIGN_LEFT);
		two_para.setAlignment(Element.ALIGN_JUSTIFIED);
		two_para.setLeading(14);
		document.add(two_para);
		Paragraph three_para = new Paragraph(10);
		three_para.add(new Chunk("� ", fontoftable));
		three_para.add(new Chunk(
				"vkEgh ;sFks fo'ks\"kRokus uewn d: bfPNrks dh] dks.krsgh vkjksX;fo\"k;d mipkj o iks\"kd vkgkj fdaok LokLF;kfo\"k;hps fu.kZ; mnk- iqjoBk vUu lsou dj.ks bR;knh xks\"Vh dsoG vkjksX; rKkaP;k lYY;kusp Ogk;yk gO;kr- vkeP;k lanHkZ;knhe/;s vkEgh rqeP;klkBh iks\"kd vUuinkFkkaZpk ns[khy lekos'k dsyk vkgs-"
				,krutidev_reg_big));
		three_para.setAlignment(Element.ALIGN_LEFT);
		three_para.setAlignment(Element.ALIGN_JUSTIFIED);
		three_para.setLeading(14);
		document.add(three_para);
		Paragraph four_para = new Paragraph(10);
		four_para.add(new Chunk("� ", fontoftable));
		four_para.add(new Chunk(
				"rqEgkyk ;k vgokykckcr fdaok ,dw.kp tuqdh; pkp.;kafo\"k;h dkgh 'kadk vlY;kl —i;k vkeP;k tuqdh; leqins'kdkph fdaok brj dqBY;kgh tuqdh; funku rKkph HksV ?;k-"
				,krutidev_reg_big));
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
			if (REPORT_VERSION.equalsIgnoreCase("v2.3")) {
				if (i == 0) {
					nData = patienthealthDatalist11;
					if (patientDatalist.get(0).getGENDER().equalsIgnoreCase("Female")) {
						page_count = 9;
					} else {
						page_count = 9;
					}
				} else {
					nData = patienthealthDatalist12;
					if (patientDatalist.get(0).getGENDER().equalsIgnoreCase("Female")) {
						page_count = 27;
					} else {
						page_count = 27;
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
			String[] report2header = new String[] { "NutiSum", "VªsV", "rqepk vgoky", "iku ua" };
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
					if (columnreport2Header.equalsIgnoreCase("V�sV")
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
		String[] report3header = new String[] { "FitSum", "VªsV", "rqepk vgoky", "iku ua" };
		report3.setHeaderRows(2);
		report3.setTotalWidth(100);
		report3.getDefaultCell().setBorderWidth(1f);
		report3.getDefaultCell().setBorderColor(BaseColor.LIGHT_GRAY);

			if (patientDatalist.get(0).getGENDER().equalsIgnoreCase("Female")) {
				page_count = 41;
			} else {
				page_count = 41;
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
				if (columnreport3Header.equalsIgnoreCase("V�sV")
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

		Phrase YOUR_RESULT = new Phrase(new Chunk("rqepk", krutidev_reg));
		YOUR_RESULT.add(new Phrase(new Chunk("\n" + "fudky", krutidev_bold_BLACK)));
		Phrase DISEASE_DESCRIPTION = new Phrase(new Chunk("vktkj", krutidev_bold_BLACK));
		DISEASE_DESCRIPTION.add(new Phrase(new Chunk(" o.kZu", krutidev_bold_BLACK)));
		Phrase MEAN = new Phrase(new Chunk(";kpk vFkZ", krutidev_reg));
		MEAN.add(new Phrase(new Chunk("\n" + "dk; vkgs\\", krutidev_bold_BLACK)));
		Phrase recmd = new Phrase(new Chunk("f'kQkjl", krutidev_bold_BLACK));
		Phrase INTRODUCTION = new Phrase(new Chunk("çkLrkfod", krutidev_bold_BLACK));
		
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
				
				if(REPORT_VERSION.equalsIgnoreCase("v2.1")) {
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
				}else {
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
				if(REPORT_VERSION.equalsIgnoreCase("v2.1")) {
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
				}else {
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
				} else if (fdcount < 228) {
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
					if ((foodobj.getNAME().equalsIgnoreCase("vkbZLM Vh ¼350 feyh½"))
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
						table_para.add(new Chunk("\n ,elhth % ek;�ksxzke �� ,eth � ���� ,elhth�", krutidev_reg_big));
						table_para.add(new Chunk(
								"\n vk;;w % vkarjjk\"V�h; ;qfuV �tSfod f�;kdykikaps ,d mik; vkf.k �R;sd inkFkkZlkBh osxGs vkgs-�",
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
		String[] HindiRef_header = new String[] { "dkgh 'kCnkaph lkekU; ejkBh ukos", "vgokykr okijysyk 'kCn",
				"lkekU; uko" };
		for (String hinhead : HindiRef_header) {
			PdfPCell hindiRef_headerCell = new PdfPCell();
			if (hinhead.equalsIgnoreCase("dkgh 'kCnkaph lkekU; ejkBh ukos")) {
				hindiRef_headerCell = new PdfPCell(new Phrase("dkgh 'kCnkaph lkekU; ejkBh ukos", krutidev_reg_header));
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
					nutri_gene_headerCell = new PdfPCell(new Phrase(columnfitness_gene_header, krutidev_bold_header));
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
				nutri_gene_cell = new PdfPCell(new Phrase(patient.getGENE_TESTED(), calibriregulartableoutcome));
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
				fitness_gene_headerCell = new PdfPCell(new Phrase(columnfitness_gene_header, krutidev_bold_header));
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
				habit_gene_headerCell = new PdfPCell(new Phrase(columnfitness_gene_header, krutidev_bold_header));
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
				habit_gene_cell = new PdfPCell(new Phrase(patient.getGENE_TESTED(), calibriregulartableoutcome));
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
		disc.scaleToFit(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin(), 90);
		document.add(disc);
		document.add(new Paragraph("\n"));
		Paragraph discliamerpara = null;
	
			discliamerpara = new Paragraph(
					"ekuoh ftuksfed Mh,u, e/khy tuqdh; cny@Qjd fdaok fofo/k iks\"k.keqY;s o ranq#Lrh lacaf/kr ekuds tk.kwu ?ksÅu oS|dh; –\"Vîk ;ksX; tuqdh; oSfo/; fuoM.;klkBh ;k pkp.;k dsY;k tkrkr- ;k pkp.;kaP;k ifj.kkekaph [kk=h d:u ?ks.;klkBh iq<s vk.k[kh dkgh pkp.;k djkO;k ykxw 'kdrkr rlsp R;koj vk/kkfjr dqBysgh mipkj ?ks.;kiwohZ oS|dh; rKkph enr ?;koh ykxw 'kdrs- ;k loZ çfØ;slkBh ^baMl gsYFk Iyl çk- fyehVsM* tckcnkj jkg.kkj ukgh- tuqdh; /kksds gs O;ähP;k tuqdh; fLFkrhps n'kZd vkgsr- tj feGkysY;k ekfgrhuqlkj ,dk fof'k\"V ekudkfo\"k;hph tuqdh; fLFkrh lokZr [kkyP;k Lrjkoj vlsy rj ;kpk vFkZ R;k fof'k\"V ekudkiklwu rh O;äh iw.kZr% lqjf{kr vkgs vls gksr ukgh- rlsp] ,[kk|k fof'k\"V ekudkfo\"k;hph tuqdh; fLFkrh lokZf/kd ojP;k Lrjkoj vlsy rj rs fof'k\"V ekud fuf'pri.ks vfLrRokr vlsyp vls ukgh- O;ähP;k 'kjhjkrhy ekudkapk fodkl gk iw.kZr% R;kP;k vFkok frP;k thou'kSyhoj o brj ?kVdkaoj voyacwu vlrks- R;kpcjkscj] tuqdh; ekfgrh letwu ?ks.;kr osxkus fodkl gksr vkgs vkf.k dks.kR;kgh osGh] baMl tuqdh; ekfgrhlanHkkZr dsoG va'kr% tkx:d vlsy vkf.k tuqdh; ekfgrhfo\"k;h laiw.kZi.ks tkx:d gks.;klkBh vkiY;kyk tuqdh; leqins'kd o rKkapkp lYyk ?;kok ykxsy- baMlph lsok vf/kdka'kkus vkeP;k rK HkkxhnkjkaP;k R;kaP;k fo\"k;krhy Kkukoj voyacwu vkgs- lcc]pkp.khP;k ifj.kkekae/;s fofo/krk vk<Gwu ;sÅ 'kdrs- v'kh fofo/krk vk<GY;kl fdaok rqeps uequs xgkG >kY;kl vFkok rqeph ekfgrh loZj e/kwu iqlyh xsY;kl fdaok ekuoh ifj?kkckgsjhy dks.krhgh ?kVuk ?kMY;kl R;kyk baMl tckcnkj jkg.kkj ukgh- gh pkp.kh d:u ?ks.kkj~;k O;ähus brj dqBY;kgh rK M‚DVjdMwu ?ksr vlysyh vk/khph lYys@vkS\"k/ks pkywp Bsokohr- baMlph dks.krhgh lsok] vgoky] lwpukalkBh dsysys nwj/ouh] tuqdh; leqins'kukps nwj/ouh Eg.kts rK oS|dh; lY;kyk] funkukyk fdaok mipkjkauk feGkysyk i;kZ; ukgh] fdacgquk ;k loZ lsok rK oS|dh; lYY;kph tkxk ?ksÅ 'kdr ukghr- dk;|kpk loZrksijh mi;ksx djr fu;ekaP;k v/khu jkgwu baMl vkiY;kyk dqByhgh çR;{k& vçR;{k [kk=h u nsrk dsoG O;kikjh –\"Vhdksukiqjrs e;kZfnr u jkgrk] dsoG LokLF;kP;k –\"Vhdksukrwu] dks.kR;kgh fu;ekps mYya?ku u djrk lsok iqjor vkgs-",krutidev_reg_dis);
		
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
	}

	@Override
	public void cellLayout(PdfPCell arg0, com.itextpdf.text.Rectangle arg1, PdfContentByte[] arg2) {
		// TODO Auto-generated method stub

	}

}
