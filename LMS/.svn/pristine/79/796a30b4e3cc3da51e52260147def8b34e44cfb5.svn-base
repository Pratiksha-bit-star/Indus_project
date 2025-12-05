package com.indus.source.utils;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import com.indus.source.form.Mvt_Cost;
import com.indus.source.form.Mvt_Doctor;
import com.indus.source.form.Mvt_Hospital;

public class ImportMVTExcelData {
	static final Logger logger = Logger.getLogger("ImportMVTExcelData.class");
	
	static String[] Doctor_MVT_LIST = {"NAME", "EDUCATION",
			"IMAGE", "AWARDS", "SPECIALIZATION_TREATMENT", "SUBSPECIALITY", "LOCATION",
			"ENABLE", "POSITION", "DEGREE",	"CITY", "HOSPITALNAME",	"TREATMENT_LIST",
			"EXPERIENCE", "DOCTOR_URL", "DOCTOR_SENIOR_PRIORITY",
			"DOCTOR_COUNTRY"};
	
	static String[] HOSPITAL_MVT_LIST = { "HOSPITAL_NAME", "LOCATION",
		"HOSPITAL_ADDRESS", "CITY", "HOSPITAL_INFORMATION", "ACCREDIATIONS", "DEPARTMENT",
		"HOSPITAL_COUNTRY", "TREATEMENT", "ENABLE",	"STATE", "HOSPITAL_SPECIALITY",	"ESTABLISHED_YEAR",
		"URL", "HOSPITAL_PHOTOGRAPH", "NO_OF_ICU_BEDS",
		"HOSPITAL_LOGO","FACILITIES","HOS_CITY_PRIORITY","TERMS_AND_SPECIALITIES","HOSPITAL_PRIORITY","TOP_HOS_PRIORITY"};
	
	static String[] COST_MVT_LIST = { "TREATMENT_NAME",
		"TREATMENT_USD_COST", "DAYS_IN_HOSPITAL", "OUTSIDE_HOSPITAL", "ENABLE", "COUNTRY",
		"STAR_3_HOTEL_USD", "STAR_4_5_HOTEL_USD", "REGULAR_FOOD_USD",	"VARIETY_FOOD_USD", "DAILY_COMMUTE_USD"};
	
	// ----------FOR IHP EXCEL------------

	public static List<Mvt_Doctor> readMvtExcelFileContents(
			InputStream multipartInputStream) throws Exception {

		List<Mvt_Doctor> doctorInfoList = new ArrayList<Mvt_Doctor>(30);
		
		POIFSFileSystem fileSystem = null;
		fileSystem = new POIFSFileSystem(multipartInputStream);
		HSSFWorkbook workbook = new HSSFWorkbook(fileSystem);
		HSSFSheet sheet = workbook.getSheetAt(0);
		Row row;
		logger.info("Row nos: " + sheet.getPhysicalNumberOfRows());
		logger.info("Array list size : " + doctorInfoList.size());
	
		for (int rowNum = 1; rowNum <= sheet.getPhysicalNumberOfRows() - 1; rowNum++) {
			row = sheet.getRow(rowNum);
			Mvt_Doctor mvtInfo = new Mvt_Doctor();
			if (row != null) {
				mvtInfo = convertDOCTORColToSource(row);
			}
			doctorInfoList.add(mvtInfo);
		}

		return doctorInfoList;
	}
	
	
	private static Mvt_Doctor convertDOCTORColToSource(Row row) {
		int size = row.getLastCellNum();
		Map<String, String> map = new HashMap<String, String>();
		for (int colNum = 0; colNum < row.getLastCellNum() && colNum < 17; colNum++) {
			Cell cell = row.getCell(colNum);
			String val = null;
			if (cell != null) {
				val = null;
				val = new DataFormatter().formatCellValue(cell);
			}
			map.put(Doctor_MVT_LIST[colNum], val);
		}
		Mvt_Doctor MvtInfo = null;
		MvtInfo = generateMVTDoctorSource(map);
		
		return MvtInfo;
	}
	private static Mvt_Doctor generateMVTDoctorSource(Map<String, String> values) {

		Mvt_Doctor DoctorInfo = new Mvt_Doctor();
	
		DoctorInfo.setName(values.get("NAME"));
		DoctorInfo.setCITY(values.get("CITY"));
		DoctorInfo.setEDUCATION(values.get("EDUCATION"));
		DoctorInfo.setIMAGE(values.get("IMAGE"));
		DoctorInfo.setAWARDS(values.get("AWARDS"));
		DoctorInfo.setSPECIALIZATION_TREATMENT(values.get("SPECIALIZATION_TREATMENT"));
		DoctorInfo.setSUBSPECIALITY(values.get("SUBSPECIALITY"));
		DoctorInfo.setLOCATION(values.get("LOCATION"));

		if(values.get("ENABLE")==null||values.equals(null)){
			DoctorInfo.setENABLE(Integer.parseInt("0"));
		}else if((values.get("ENABLE")).trim()==""||((values.get("ENABLE")).trim()).equals("")){
			DoctorInfo.setENABLE(Integer.parseInt("0"));
		}else {
			DoctorInfo.setENABLE(Integer.parseInt(values.get("ENABLE")));
		}
		DoctorInfo.setPOSITION(values.get("POSITION"));
		DoctorInfo.setDEGREE(values.get("DEGREE"));
		DoctorInfo.setCITY(values.get("CITY"));
		DoctorInfo.setHOSPITALNAME(values.get("HOSPITALNAME"));
		DoctorInfo.setTREATEMENT(values.get("TREATMENT_LIST"));
		
		if(values.get("EXPERIENCE")!=null){
			DoctorInfo.setEXPERIENCE(Integer.parseInt(values.get("EXPERIENCE")));
		}else{
			DoctorInfo.setEXPERIENCE(Integer.parseInt("0"));
		}
		
		DoctorInfo.setDOCTOR_URL(values.get("DOCTOR_URL"));
		DoctorInfo.setDOCTOR_SENIOR_PRIORITY(values.get("DOCTOR_SENIOR_PRIORITY"));
		DoctorInfo.setDOCTOR_COUNTRY(values.get("DOCTOR_COUNTRY"));
	
		return DoctorInfo;
	}


	public static List<Mvt_Hospital> readHospiatlExcelFileContents(
			InputStream inputStream) throws IOException {
		List<Mvt_Hospital> doctorInfoList = new ArrayList<Mvt_Hospital>(30);
		
		POIFSFileSystem fileSystem = null;
		fileSystem = new POIFSFileSystem(inputStream);
		HSSFWorkbook workbook = new HSSFWorkbook(fileSystem);
		HSSFSheet sheet = workbook.getSheetAt(0);
		Row row;
		logger.info("Row nos: " + sheet.getPhysicalNumberOfRows());
		logger.info("Array list size : " + doctorInfoList.size());
		for (int rowNum = 1; rowNum <= sheet.getPhysicalNumberOfRows() - 1; rowNum++) {
			row = sheet.getRow(rowNum);
			Mvt_Hospital mvtInfo = new Mvt_Hospital();
			if (row != null) {
				mvtInfo = convertHOSPITALColToSource(row);
			}
			doctorInfoList.add(mvtInfo);
		}

		return doctorInfoList;
	}
	
	private static Mvt_Hospital convertHOSPITALColToSource(Row row) {
		int size = row.getLastCellNum();
		Map<String, String> map = new HashMap<String, String>();
		for (int colNum = 0; colNum < row.getLastCellNum() && colNum < 23; colNum++) {
			Cell cell = row.getCell(colNum);
			String val = null;
			if (cell != null) {
				val = null;
				val = new DataFormatter().formatCellValue(cell);
			}
			map.put(HOSPITAL_MVT_LIST[colNum], val);
		}
		Mvt_Hospital MvtInfo = null;
		MvtInfo = generateMVTHospitalSource(map);
		
		return MvtInfo;
	}

	private static Mvt_Hospital generateMVTHospitalSource(Map<String, String> values) {
	
			Mvt_Hospital HospitalInfo = new Mvt_Hospital();
			HospitalInfo.setHOSPITAL_NAME(values.get("HOSPITAL_NAME"));
			HospitalInfo.setCITY(values.get("LOCATION"));
			HospitalInfo.setHOSPITAL_ADDRESS(values.get("HOSPITAL_ADDRESS"));
			HospitalInfo.setCITY(values.get("CITY"));
			HospitalInfo.setHOSPITAL_INFORMATION(values.get("HOSPITAL_INFORMATION"));
			HospitalInfo.setACCREDIATIONS(values.get("ACCREDIATIONS"));
			HospitalInfo.setDEPARTMENT(values.get("DEPARTMENT"));
			HospitalInfo.setLOCATION(values.get("LOCATION"));
			HospitalInfo.setENABLE(Integer.parseInt(values.get("ENABLE")));
			
			HospitalInfo.setTREATEMENT(values.get("TREATEMENT"));
			HospitalInfo.setSTATE(values.get("STATE"));
			HospitalInfo.setHOSPITAL_SPECIALITY(values.get("HOSPITAL_SPECIALITY"));
			HospitalInfo.setESTABLISHED_YEAR(values.get("ESTABLISHED_YEAR"));
			HospitalInfo.setURL(values.get("URL"));
			HospitalInfo.setHOSPITAL_PHOTOGRAPH(values.get("HOSPITAL_PHOTOGRAPH"));
		
			HospitalInfo.setNO_OF_ICU_BEDS(values.get("NO_OF_ICU_BEDS"));
			HospitalInfo.setHOSPITAL_LOGO(values.get("HOSPITAL_LOGO"));
			HospitalInfo.setFACILITIES(values.get("FACILITIES"));
			
			HospitalInfo.setHOS_CITY_PRIORITY(values.get("HOS_CITY_PRIORITY"));
			HospitalInfo.setTERMS_AND_SPECIALITIES(values.get("TERMS_AND_SPECIALITIES"));
			HospitalInfo.setHOSPITAL_PRIORITY(values.get("HOSPITAL_PRIORITY"));
			HospitalInfo.setTOP_HOS_PRIORITY(values.get("TOP_HOS_PRIORITY"));
			return HospitalInfo;
		}


	public static List<Mvt_Cost> readCostExcelFileContents(
			InputStream inputStream) throws IOException {
List<Mvt_Cost> doctorInfoList = new ArrayList<Mvt_Cost>(30);
		
		POIFSFileSystem fileSystem = null;
		fileSystem = new POIFSFileSystem(inputStream);
		HSSFWorkbook workbook = new HSSFWorkbook(fileSystem);
		HSSFSheet sheet = workbook.getSheetAt(0);
		Row row;
		logger.info("Row nos: " + sheet.getPhysicalNumberOfRows());
		logger.info("Array list size : " + doctorInfoList.size());
	
		for (int rowNum = 1; rowNum <= sheet.getPhysicalNumberOfRows() - 1; rowNum++) {
			row = sheet.getRow(rowNum);
			Mvt_Cost mvtInfo = new Mvt_Cost();
			
			if (row != null) {
				mvtInfo = convertCostColToSource(row);
			}
			doctorInfoList.add(mvtInfo);
		}

		return doctorInfoList;
	}


	private static Mvt_Cost convertCostColToSource(Row row) {
		int size = row.getLastCellNum();
		Map<String, String> map = new HashMap<String, String>();
		for (int colNum = 0; colNum < row.getLastCellNum() && colNum < 12; colNum++) {
			Cell cell = row.getCell(colNum);
			String val = null;
			if (cell != null) {
				val = null;
				val = new DataFormatter().formatCellValue(cell);
			}
			map.put(COST_MVT_LIST[colNum], val);
		}
		Mvt_Cost MvtInfo = null;
		MvtInfo = generateMVTCostSource(map);
	
		return MvtInfo;
	}
	
	private static Mvt_Cost generateMVTCostSource(Map<String, String> values) {

		Mvt_Cost CostInfo = new Mvt_Cost();
			
			CostInfo.setTREATMENT_NAME(values.get("TREATMENT_NAME"));
			CostInfo.setTREATMENT_USD_COST(Integer.parseInt(values.get("TREATMENT_USD_COST")));
			CostInfo.setDAYS_IN_HOSPITAL(Integer.parseInt(values.get("DAYS_IN_HOSPITAL")));
			CostInfo.setOUTSIDE_HOSPITAL(Integer.parseInt(values.get("OUTSIDE_HOSPITAL")));
			CostInfo.setENABLE(Integer.parseInt(values.get("ENABLE")));
			CostInfo.setCOUNTRY(values.get("COUNTRY"));
			CostInfo.setSTAR_3_HOTEL_USD(values.get("STAR_3_HOTEL_USD"));
			CostInfo.setSTAR_4_5_HOTEL_USD(values.get("STAR_4_5_HOTEL_USD"));
			CostInfo.setREGULAR_FOOD_USD(values.get("REGULAR_FOOD_USD"));
			
			CostInfo.setVARIETY_FOOD_USD(values.get("VARIETY_FOOD_USD"));
			CostInfo.setDAILY_COMMUTE_USD(values.get("DAILY_COMMUTE_USD"));



			return CostInfo;
		}
	
}




