package com.indus.source.utils;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFDateUtil;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.security.core.context.SecurityContextHolder;
import com.indus.security.CRMUser;
import com.indus.source.form.HIMS_DLPL;
import com.indus.source.form.HIMS_IHP;
import com.indus.source.form.IHP_OFFER_MAILER;
import com.indus.source.form.MetaTag;
import com.indus.source.form.PromocodeDetails;
import com.indus.source.form.Source;
public class ImportHIMSIHPExcelData {
	static final Logger logger = Logger.getLogger("ImportHIMSIHPExcelData.class");
	static String[] COLUMN_DLPL_LIST = { "P_RECORD_DATE", "LAB_NUMBER",
			"P_FIRST_NAME", "P_LAST_NAME", "P_MID_NAME", "AGE", "SEX",
			"RANDOM_BLOOD_SUGAR", "RBS_RANGE", "RBS_UNIT",
			"CHOLESTEROL_RESULT", "CHOLESTEROL_RANGE", "CHOLESREROL_UNIT" };
	static String[] COLUMN_IHP_LIST = { "P_RECORD_DATE", "P_NAME",
			"P_ADHAR_ID", "P_ID", "P_VILLAGE_NAME", "P_TAHSIL", "P_AGE",
			"P_SEX", "P_BEHAVE_RISK_FACTOR_ONE", "P_BEHAVE_RISK_FACTOR_TWO",
			"P_BEHAVE_RISK_FACTOR_OIL_SALT", "P_BEHAVE_RISK_FACTOR_FOUR",
			"P_HEIGHT", "P_WEIGHT", "P_BMI", "P_SYSTOLIC_BP",
			"P_DIASYSTOLIC_BP","P_CITY" };
	static String[] COLUMN_METATAG_LIST = {"COUNTRY","RECORD_ID", "PAGE_URL",
		"CANONICAL_URL", "META_TITLE", "META_DESC", "META_KEYWORDS", "TWITTER_CARD",
		"TWITTER_DATA1", "TWITTER_LABEL1", "FACEBOOK_IMAGE",
		"OG_TYPE", "ENABLE",
		"PAGE_TYPE", "IMAGE","CREATION_DATE","MODIFY_DATE" };
	static String[] COLUMN_FACEBOOK_LIST = { "SNO", "FULL_NAME", "EMAIL_ID",
			"CONTACT_NO", "QUERY", "CITY", "SOURCE_LANDINGPAGE" };
	static String[] COLUMN_PROMO_LIST = { "PROMOCODE"};
	static String[] COLUMN_MAILER_LIST = {"GROUP_ID","EMAIL_ID","ENABLED"};
	public static List<HIMS_DLPL> readExcelFileContents(
			InputStream multipartInputStream) throws Exception {
		List<HIMS_DLPL> HIMSInfoList = new ArrayList<HIMS_DLPL>(30);
		POIFSFileSystem fileSystem = null;
		fileSystem = new POIFSFileSystem(multipartInputStream);
		HSSFWorkbook workbook = new HSSFWorkbook(fileSystem);
		HSSFSheet sheet = workbook.getSheetAt(0);
		Row row;
		logger.info("Row nos: " + sheet.getPhysicalNumberOfRows());
		logger.info("Array list size : " + HIMSInfoList.size());
		for (int rowNum = 1; rowNum <= sheet.getPhysicalNumberOfRows(); rowNum++)
		{
			row = sheet.getRow(rowNum);
			HIMS_DLPL HIMSInfo =new HIMS_DLPL();
			if (row != null) {
				 if(!validateRow1(row))
				 {
					HIMSInfo.setLAB_NUMBER(new DataFormatter().formatCellValue((HSSFCell)row.getCell(1)));
				 	HIMSInfoList.add(HIMSInfo); 
				  continue; 
				  }
				logger.info("column nos: " + row.getLastCellNum());
				HIMSInfo = convertColToSource(row);
			}
			HIMSInfoList.add(HIMSInfo);
		}		
		return HIMSInfoList;
	}
	private static HIMS_DLPL convertColToSource(Row row) {
		int size = row.getLastCellNum();
		Map<String, String> map = new HashMap<String, String>();
		for (int colNum = 0; colNum  < row.getLastCellNum()-1 && colNum < 13; colNum++) {
			Cell cell = row.getCell(colNum);
			String val = null;
			if (cell != null) {
				if (colNum == 0) {
					val = ""+cell;
					if (row.getCell(0).getCellType() == HSSFCell.CELL_TYPE_NUMERIC) {
						if (HSSFDateUtil.isCellDateFormatted(row.getCell(0))) {
							val = "" + row.getCell(0).getDateCellValue();
						}
					}
				} else {
					val = null;
					val = new DataFormatter().formatCellValue(cell);
				}
			}
			map.put(COLUMN_DLPL_LIST[colNum], val);
		}
		HIMS_DLPL HIMSInfo = null;
		if (map.get("LAB_NUMBER") != null && map.get("LAB_NUMBER") != "") {
			HIMSInfo = generateSource(map);
		}
		return HIMSInfo;
	}
	private static HIMS_DLPL generateSource(Map<String, String> values) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext()
				.getAuthentication().getPrincipal();
		HIMS_DLPL HIMSInfo = new HIMS_DLPL();
		HIMSInfo.setLAB_NUMBER(values.get("LAB_NUMBER"));
		DateFormat formatter = new SimpleDateFormat("E MMM dd HH:mm:ss Z yyyy");
		Date date = null;
		try {
			Calendar cal = Calendar.getInstance();
			date = (Date) formatter.parse(values.get("P_RECORD_DATE"));
			String d = ""+date;
			cal.setTime(date);
			SimpleDateFormat dateformatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			Date date1 = dateformatter.parse(cal.get(Calendar.DATE) + "/"
					+ (cal.get(Calendar.MONTH) + 1) + "/"
					+ cal.get(Calendar.YEAR) +" "+ d.substring(11,20));
			HIMSInfo.setP_RECORD_DATE(date1);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		HIMSInfo.setP_FIRST_NAME(values.get("P_FIRST_NAME"));
		HIMSInfo.setP_LAST_NAME(values.get("P_LAST_NAME"));
		HIMSInfo.setP_MID_NAME(values.get("P_MID_NAME"));
		HIMSInfo.setAGE(values.get("AGE"));
		HIMSInfo.setSEX(values.get("SEX"));
		if (values.get("RANDOM_BLOOD_SUGAR") != null
				&& values.get("RANDOM_BLOOD_SUGAR") != "") {
			HIMSInfo.setRANDOM_BLOOD_SUGAR(Integer.parseInt(values
					.get("RANDOM_BLOOD_SUGAR")));
		}
		HIMSInfo.setRBS_RANGE(values.get("RBS_RANGE"));
		HIMSInfo.setRBS_UNIT((values.get("RBS_UNIT")));
		if (values.get("CHOLESTEROL_RESULT") != null
				&& values.get("CHOLESTEROL_RESULT") != "") {
			HIMSInfo.setCHOLESTEROL_RESULT(Integer.parseInt(values
					.get("CHOLESTEROL_RESULT")));
		}
		HIMSInfo.setCHOLESTEROL_RANGE(values.get("CHOLESTEROL_RANGE"));
		HIMSInfo.setCHOLESREROL_UNIT(values.get("CHOLESREROL_UNIT"));
		HIMSInfo.setENABLED(true);
		HIMSInfo.setCREATIONDATE(new Date());
		HIMSInfo.setMODIFIEDDATE(new Date());
		HIMSInfo.setCREATEDBY(user.getUsername());
		HIMSInfo.setUPDATEDBY(null);
		return HIMSInfo;
	}
	private static boolean validateRow1(Row row) {
		HSSFCell Random_Blood_Sugar = (HSSFCell) row.getCell(7);
		HSSFCell Cholesterol_Result= (HSSFCell) row.getCell(10);
		if ((Random_Blood_Sugar != null && Random_Blood_Sugar.getCellType() != HSSFCell.CELL_TYPE_BLANK)|| (Cholesterol_Result!= null && Cholesterol_Result.getCellType() != HSSFCell.CELL_TYPE_BLANK)) {
			if ((isValidRBS(Random_Blood_Sugar))&&(isValidCR(Cholesterol_Result)))
				return true;
		}
		return false;
	}
	private static boolean isValidRBS(HSSFCell Random_Blood_Sugar) {
		String RBS = new DataFormatter().formatCellValue(Random_Blood_Sugar);
		if (RBS != null) {
			if (RBS.toString().matches( "[0-9]+"))
				return true;
		}
		return false;
	}
	private static boolean isValidCR(HSSFCell Cholesterol_Result) {
		String CR = new DataFormatter().formatCellValue(Cholesterol_Result);
		if (CR != null) {
			if (CR.toString().matches( "[0-9]+"))
				return true;
		}
		return false;
	}
	private static boolean validateRow(Row row) {
		HSSFCell age = (HSSFCell) row.getCell(6);
		HSSFCell BMI = (HSSFCell) row.getCell(14);
		HSSFCell Systolic_BP  = (HSSFCell) row.getCell(15);
		HSSFCell Diastolic_BP  = (HSSFCell) row.getCell(16);
		if ((age != null && age.getCellType() != HSSFCell.CELL_TYPE_BLANK)|| (Systolic_BP!= null && Systolic_BP.getCellType() != HSSFCell.CELL_TYPE_BLANK)||(BMI!= null && BMI.getCellType() != HSSFCell.CELL_TYPE_BLANK)||(Diastolic_BP!= null && BMI.getCellType() != HSSFCell.CELL_TYPE_BLANK)) {
			if ((isValidAge(age))&&(isValidBMI(BMI))&&(isValidDiastolic_BP(Diastolic_BP))&&(isValidSystolic_BP(Systolic_BP)))
				return true;
		}
		return false;
	}
	private static boolean isValidAge(HSSFCell age) {
		String Age = new DataFormatter().formatCellValue(age);
		if (Age != null) {
			if (Age.toString().matches( "[0-9]+"))
				return true;
		}
		return false;
	}
	private static boolean isValidBMI(HSSFCell BMI) {
		String BMI1 = new DataFormatter().formatCellValue(BMI);
		if (BMI1 != null) {
			if (BMI1.toString().matches( "[0-9]*\\.?[0-9]+"))
				return true;
		}
		return false;
	}
	private static boolean isValidDiastolic_BP(HSSFCell Diastolic_BP) {
		String Diastolic_BP1 = new DataFormatter().formatCellValue(Diastolic_BP);
		if (Diastolic_BP1 != null) {
			if (Diastolic_BP1.toString().matches( "[0-9]+"))
				return true;
		}
		return false;
	}
	private static boolean isValidSystolic_BP(HSSFCell Diastolic_BP) {
		String Diastolic_BP1 = new DataFormatter().formatCellValue(Diastolic_BP);
		if (Diastolic_BP1 != null) {
			if (Diastolic_BP1.toString().matches( "[0-9]+"))
				return true;
		}
		return false;
	}
	// ----------FOR IHP EXCEL------------
	public static List<HIMS_IHP> readIHPExcelFileContents(
			InputStream multipartInputStream) throws Exception {
		List<HIMS_IHP> HIMSInfoList = new ArrayList<HIMS_IHP>(30);
		POIFSFileSystem fileSystem = null;
		fileSystem = new POIFSFileSystem(multipartInputStream);
		HSSFWorkbook workbook = new HSSFWorkbook(fileSystem);
		HSSFSheet sheet = workbook.getSheetAt(0);
		Row row;
		logger.info("Row nos: " + sheet.getPhysicalNumberOfRows());
		logger.info("Array list size : " + HIMSInfoList.size());
		for (int rowNum = 1; rowNum <= sheet.getPhysicalNumberOfRows(); rowNum++) {
			row = sheet.getRow(rowNum);
			HIMS_IHP HIMSInfo = new HIMS_IHP();
			if (row != null) {
				 if(!validateRow(row))
				 {
					HIMSInfo.setP_ID( new DataFormatter().formatCellValue((HSSFCell)row.getCell(3)));
				 	HIMSInfoList.add(HIMSInfo); 
				  continue; 
				  }
				logger.info("column nos: " + row.getLastCellNum());
				HIMSInfo = convertIHPColToSource(row);
			}
			HIMSInfoList.add(HIMSInfo);
		}
		return HIMSInfoList;
	}
	private static HIMS_IHP convertIHPColToSource(Row row) {
		int size = row.getLastCellNum();
		Map<String, String> map = new HashMap<String, String>();
		for (int colNum = 0; colNum < row.getLastCellNum() && colNum < 18; colNum++) {
			Cell cell = row.getCell(colNum);
			String val = null;
			if (cell != null) {
				if (colNum == 0) {
					if (row.getCell(0).getCellType() == HSSFCell.CELL_TYPE_NUMERIC) {
						if (HSSFDateUtil.isCellDateFormatted(row.getCell(0))) {
							val = "" + row.getCell(0).getDateCellValue();
						}
					}
				} else {
					val = null;
					val = new DataFormatter().formatCellValue(cell);

				}
			}
			map.put(COLUMN_IHP_LIST[colNum], val);
		}
		HIMS_IHP HIMSInfo = null;
		if (map.get("P_ID") != null && map.get("P_ID") != "") {
			HIMSInfo = generateIHPSource(map);
		}
		return HIMSInfo;
	}
	private static HIMS_IHP generateIHPSource(Map<String, String> values) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext()
				.getAuthentication().getPrincipal();
		HIMS_IHP HIMSInfo = new HIMS_IHP();
		HIMSInfo.setP_ID(values.get("P_ID"));
		DateFormat formatter = new SimpleDateFormat("E MMM dd HH:mm:ss Z yyyy");
		Date date = null;
		try {
			Calendar cal = Calendar.getInstance();
			date = (Date) formatter.parse(values.get("P_RECORD_DATE"));
			cal.setTime(date);
			SimpleDateFormat dateformatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date1 = dateformatter.parse(cal.get(Calendar.DATE) + "/"
					+ (cal.get(Calendar.MONTH) + 1) + "/"
					+ cal.get(Calendar.YEAR));		
			Date datem=(Date)new SimpleDateFormat("dd-MM-yyyy").parse("08-06-2016");
			HIMSInfo.setP_RECORD_DATE(date1);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		HIMSInfo.setP_NAME(values.get("P_NAME"));
        if (values.get("P_ADHAR_ID") != null && values.get("P_ADHAR_ID")!= "" && !values.get("P_ADHAR_ID").isEmpty()) {
			
			String aadherid = values.get("P_ADHAR_ID").trim();
			if(aadherid.length()>1){
				HIMSInfo.setP_ADHAR_ID(Integer.parseInt(aadherid));
			}
		}
		HIMSInfo.setP_VILLAGE_NAME(values.get("P_VILLAGE_NAME"));
		HIMSInfo.setP_TAHSIL(values.get("P_TAHSIL"));
		if (values.get("P_AGE") != null && values.get("P_AGE") != "") {
			HIMSInfo.setP_AGE(Integer.parseInt(values.get("P_AGE")));
		}
		HIMSInfo.setP_SEX(values.get("P_SEX"));
		HIMSInfo.setP_BEHAVE_RISK_FACTOR_ONE(values
				.get("P_BEHAVE_RISK_FACTOR_ONE"));
		HIMSInfo.setP_BEHAVE_RISK_FACTOR_TWO(values
				.get("P_BEHAVE_RISK_FACTOR_TWO"));
		HIMSInfo.setP_BEHAVE_RISK_FACTOR_OIL_SALT(values
				.get("P_BEHAVE_RISK_FACTOR_OIL_SALT"));
		HIMSInfo.setP_BEHAVE_RISK_FACTOR_FOUR(values
				.get("P_BEHAVE_RISK_FACTOR_FOUR"));
		if (values.get("P_HEIGHT") != null && values.get("P_HEIGHT") != "") {
			String height = values.get("P_HEIGHT").trim();
			if (height.length()>1){
			HIMSInfo.setP_HEIGHT(Float.parseFloat(values.get("P_HEIGHT")));
			}
		}
		if (values.get("P_WEIGHT") != null && values.get("P_WEIGHT") != "") {
			String weight = values.get("P_WEIGHT").trim();
			if (weight.length()>1){
			HIMSInfo.setP_WEIGHT(Integer.parseInt(values.get("P_WEIGHT")));
			}
		}
		if (values.get("P_BMI") != null && values.get("P_BMI") != "") {
			HIMSInfo.setP_BMI(Float.parseFloat(values.get("P_BMI")));
		}
		if (values.get("P_SYSTOLIC_BP") != null
				&& values.get("P_SYSTOLIC_BP") != "") {
			HIMSInfo.setP_SYSTOLIC_BP(Integer.parseInt(values
					.get("P_SYSTOLIC_BP")));
		}
		if (values.get("P_DIASYSTOLIC_BP") != null
				&& values.get("P_DIASYSTOLIC_BP") != "") {
			HIMSInfo.setP_DIASYSTOLIC_BP(Integer.parseInt(values
					.get("P_DIASYSTOLIC_BP")));
		}
		if (values.get("P_CITY") != null
				&& values.get("P_CITY") != "") {
			HIMSInfo.setP_CITY(values
					.get("P_CITY"));
		}
		HIMSInfo.setCREATE_DATE(new Date());
		HIMSInfo.setMODIFIED_DATE(new Date());
		HIMSInfo.setCREATED_BY(user.getUsername());
		HIMSInfo.setUPDATED_BY(null);
		return HIMSInfo;
	}
	//=======METATAG===============//
	public static List<MetaTag> readMetaTagExcelFileContents(
			InputStream multipartInputStream) throws Exception {
		List<MetaTag> HIMSInfoList = new ArrayList<MetaTag>(30);
		POIFSFileSystem fileSystem = null;
		fileSystem = new POIFSFileSystem(multipartInputStream);
		HSSFWorkbook workbook = new HSSFWorkbook(fileSystem);
		HSSFSheet sheet = workbook.getSheetAt(0);
		Row row;
		logger.info("Row nos: " + sheet.getPhysicalNumberOfRows());
		logger.info("Array list size : " + HIMSInfoList.size());
		for (int rowNum = 1; rowNum <= sheet.getPhysicalNumberOfRows()-1; rowNum++) {
			row = sheet.getRow(rowNum);
			MetaTag HIMSInfo = new MetaTag();
			if (row != null) {
				HIMSInfo = convertMetaTagColToSource(row);
			}
			HIMSInfoList.add(HIMSInfo);
		}
		return HIMSInfoList;
	}
	private static MetaTag convertMetaTagColToSource(Row row) {
		int size = row.getLastCellNum();
		Map<String, String> map = new HashMap<String, String>();
		for (int colNum = 0; colNum < row.getLastCellNum() && colNum < 17; colNum++) {
			Cell cell = row.getCell(colNum);
			String val = null;
			if (cell != null) {
				val = null;
				val = new DataFormatter().formatCellValue(cell);
			}
			map.put(COLUMN_METATAG_LIST[colNum], val);
		}
		MetaTag HIMSInfo = null;
		if (map.get("RECORD_ID") != null && map.get("RECORD_ID") != "") {
			HIMSInfo = generateMetaTagSource(map);
		}
		return HIMSInfo;
	}
	private static Source convertFacebookColToSource(Row row) {
		int size = row.getLastCellNum();
		Map<String, String> map = new HashMap<String, String>();
		for (int colNum = 0; colNum < row.getLastCellNum() && colNum < 7; colNum++) {
			Cell cell = row.getCell(colNum);
			String val = null;
			if (cell != null) {
				val = null;
				val = new DataFormatter().formatCellValue(cell);
			}
			map.put(COLUMN_FACEBOOK_LIST[colNum], val);
		}
		Source FacebookInfo = null;
		if (map.get("SNO") != null && map.get("SNO") != "") {
			FacebookInfo = generateFacebookSource(map);
		}
		return FacebookInfo;
	}
	private static MetaTag generateMetaTagSource(Map<String, String> values) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext()
				.getAuthentication().getPrincipal();
		MetaTag HIMSInfo = new MetaTag();
		HIMSInfo.setPage_url(values.get("PAGE_URL").trim());
		HIMSInfo.setMeta_keywords(values.get("META_KEYWORDS"));
		HIMSInfo.setTwitter_card(values.get("TWITTER_CARD"));
		HIMSInfo.setTwitter_label1(values.get("TWITTER_LABEL1"));
		HIMSInfo.setFacebook_image(values.get("FACEBOOK_IMAGE"));	
		HIMSInfo.setOg_type(values.get("OG_TYPE"));
		HIMSInfo.setEnable("1".equals(values.get("ENABLE")));
		HIMSInfo.setPage_type(values.get("PAGE_TYPE"));
		HIMSInfo.setImages(values.get("IMAGE"));
		HIMSInfo.setCreation_date(new Date());
		HIMSInfo.setModified_date(new Date());
		HIMSInfo.setCreated_by(user.getUsername());
		HIMSInfo.setUpdated_by(null);
		HIMSInfo.setTwitter_data1(Integer.parseInt(values.get("TWITTER_DATA1")));
		HIMSInfo.setMeta_desc(values.get("META_DESC"));
		HIMSInfo.setMeta_title(values.get("META_TITLE"));
		HIMSInfo.setCanonical_url(values.get("CANONICAL_URL"));
		HIMSInfo.setCanonical_url(values.get("CANONICAL_URL"));
		HIMSInfo.setCountry(values.get("COUNTRY").trim());
		return HIMSInfo;
	}

	private static Source generateFacebookSource(Map<String, String> values) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext()
				.getAuthentication().getPrincipal();
		Source FacebookInfo = new Source();
		FacebookInfo.setREQUESTDATETIME(new Date());
		FacebookInfo.setCITY(values.get("CITY"));
		FacebookInfo.setInquiryType("NORMAL");
		FacebookInfo.setCONTACT_NO(values.get("CONTACT_NO"));
		FacebookInfo.setQUERY(values.get("QUERY"));
		FacebookInfo.setEMAIL_ID(values.get("EMAIL_ID"));
		FacebookInfo.setFULL_NAME(values.get("FULL_NAME"));
		FacebookInfo.setSOURCE_LANDINGPAGE(values.get("SOURCE_LANDINGPAGE"));
		FacebookInfo.setREFERER(values.get("SOURCE_LANDINGPAGE"));
		FacebookInfo.setEnabled(true);
		FacebookInfo.setSource("Quick Assistance");
		FacebookInfo.setSourceThrough("Quick Assistance_SEO");
		FacebookInfo.setUtm_source(values.get("SOURCE_LANDINGPAGE"));
		FacebookInfo.setUtm_campaign("Lead generated from "+values.get("SOURCE_LANDINGPAGE"));
		FacebookInfo.setCompanyname(user.getUsername());
		FacebookInfo.setNo_emp("0");
		return FacebookInfo;
	}
	
	//===================PROMODE=============//
	public static List<PromocodeDetails> readPromoExcelFileContents(
			InputStream multipartInputStream) throws Exception {
		
		List<PromocodeDetails> HIMSInfoList = new ArrayList<PromocodeDetails>(30);
		POIFSFileSystem fileSystem = null;
		fileSystem = new POIFSFileSystem(multipartInputStream);
		HSSFWorkbook workbook = new HSSFWorkbook(fileSystem);
		HSSFSheet sheet = workbook.getSheetAt(0);
		Row row;
		logger.info("Row nos: " + sheet.getPhysicalNumberOfRows());
		logger.info("Array list size : " + HIMSInfoList.size());
		for (int rowNum = 1; rowNum <= sheet.getPhysicalNumberOfRows()-1; rowNum++) {
			row = sheet.getRow(rowNum);
			PromocodeDetails HIMSInfo = new PromocodeDetails();
			if (row != null) {
				HIMSInfo = convertPromoColToSource(row);
			}
			HIMSInfoList.add(HIMSInfo);
		}
		return HIMSInfoList;
	}
	
	private static PromocodeDetails convertPromoColToSource(Row row) {
		int size = row.getLastCellNum();
		Map<String, String> map = new HashMap<String, String>();
		for (int colNum = 0; colNum < row.getLastCellNum() && colNum < 1; colNum++) {
			Cell cell = row.getCell(colNum);
			String val = null;
			if (cell != null) {
				val = null;
				val = new DataFormatter().formatCellValue(cell);
			}
			map.put(COLUMN_PROMO_LIST[colNum], val);
		}
		PromocodeDetails HIMSInfo = null;
			HIMSInfo = generatePromoSource(map);
		return HIMSInfo;
	}
	private static PromocodeDetails generatePromoSource(Map<String, String> values) {
		PromocodeDetails HIMSInfo = new PromocodeDetails();
		HIMSInfo.setEventcode("e234");
		HIMSInfo.setPromocode(values.get("PROMOCODE"));
		HIMSInfo.setType("NR");
		HIMSInfo.setUsedbefore("Unused");
		HIMSInfo.setTodate(new Date());
		HIMSInfo.setStatus("A");
		HIMSInfo.setUsagecount("0");
		HIMSInfo.setSpecialpromo("");
		HIMSInfo.setFromdate(new Date());
		return HIMSInfo;
	}
	public static List<IHP_OFFER_MAILER> readMailerExcelFileContents(
			InputStream multipartInputStream) throws Exception {
		List<IHP_OFFER_MAILER> HIMSInfoList = new ArrayList<IHP_OFFER_MAILER>(30);
		POIFSFileSystem fileSystem = null;
		fileSystem = new POIFSFileSystem(multipartInputStream);
		HSSFWorkbook workbook = new HSSFWorkbook(fileSystem);
		HSSFSheet sheet = workbook.getSheetAt(0);
		Row row;
		logger.info("Row nos: " + sheet.getPhysicalNumberOfRows());
		logger.info("Array list size : " + HIMSInfoList.size());
		
		for (int rowNum = 1; rowNum <= sheet.getPhysicalNumberOfRows()-1; rowNum++) {
			row = sheet.getRow(rowNum);
			IHP_OFFER_MAILER MailerInfo = new IHP_OFFER_MAILER();
			if (row != null) {
				MailerInfo = convertMailerColToSource(row);
			}
			HIMSInfoList.add(MailerInfo);
		}
		return HIMSInfoList;
	}
	
	private static IHP_OFFER_MAILER convertMailerColToSource(Row row) {
		int size = row.getLastCellNum();
		Map<String, String> map = new HashMap<String, String>();
		for (int colNum = 0; colNum < row.getLastCellNum() && colNum < 3; colNum++) {
			Cell cell = row.getCell(colNum);
			String val = null;
			if (cell != null) {
				val = null;
				val = new DataFormatter().formatCellValue(cell);
			}
			map.put(COLUMN_MAILER_LIST[colNum], val);
		}
		IHP_OFFER_MAILER HIMSInfo = null;
			HIMSInfo = generateMailerSource(map);
		return HIMSInfo;
	}
	private static IHP_OFFER_MAILER generateMailerSource(
			Map<String, String> values) {
		CRMUser user = (CRMUser) SecurityContextHolder.getContext()
				.getAuthentication().getPrincipal();
		IHP_OFFER_MAILER MailInfo = new IHP_OFFER_MAILER();
		MailInfo.setGROUP_ID(Integer.parseInt(values.get("GROUP_ID").trim()));
		MailInfo.setEMAIL_ID(values.get("EMAIL_ID").trim());
		MailInfo.setENABLED("1".equals(values.get("ENABLED").trim()));
		MailInfo.setCREATED_BY(user.getUsername());
		MailInfo.setUPDATED_BY(null);
		return MailInfo;
	}
	public static List<Source> readFacebookExcelFileContents(
			InputStream multipartInputStream) throws Exception {
		List<Source> FacebookInfoList = new ArrayList<Source>(30);
		POIFSFileSystem fileSystem = null;
		fileSystem = new POIFSFileSystem(multipartInputStream);
		HSSFWorkbook workbook = new HSSFWorkbook(fileSystem);
		HSSFSheet sheet = workbook.getSheetAt(0);
		Row row;
		logger.info("Row nos: " + sheet.getPhysicalNumberOfRows());
		logger.info("Array list size : " + FacebookInfoList.size());
		for (int rowNum = 1; rowNum <= sheet.getPhysicalNumberOfRows() - 1; rowNum++) {
			row = sheet.getRow(rowNum);
			Source FacebookInfo = new Source();
			if (row != null) {
				FacebookInfo = convertFacebookColToSource(row);
			}
			FacebookInfoList.add(FacebookInfo);
		}
		return FacebookInfoList;
	}
}
