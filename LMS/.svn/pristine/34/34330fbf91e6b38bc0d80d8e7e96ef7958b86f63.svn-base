package com.indus.source.utils;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;

import com.indus.source.form.Source;

public class ImportExcelData {
	static final Logger logger = Logger.getLogger("ImportExcelData.class");
	static String[] COLUMN_LIST = {"contact", "email", "name", "query", "city"}; 
	
	public static List<Source> readExcelFileContents(InputStream multipartInputStream) throws Exception
	{
		List<Source> sourceList = new ArrayList<Source>(30);
		POIFSFileSystem fileSystem = null;
		fileSystem = new POIFSFileSystem(multipartInputStream);
		HSSFWorkbook workbook = new HSSFWorkbook(fileSystem);
		HSSFSheet sheet = workbook.getSheetAt(0);
		Row row;
		logger.info("Row nos: " + sheet.getPhysicalNumberOfRows());
		logger.info("Array list size : " + sourceList.size());
		for (int rowNum = 1; rowNum <= sheet.getPhysicalNumberOfRows(); rowNum++) 
		{
		  row = sheet.getRow(rowNum);
		  Source source = null;
		  logger.info("Row no : " + rowNum + " Row : " + row);
          if(row != null)
          {
		     logger.info("validation : "+validateRow(row));
		     if(!validateRow(row))
		     {
			     logger.info("Row no inside if: " + rowNum);
			     sourceList.add(null);
			     continue;
		     }
		     logger.info("column nos: " + row.getLastCellNum());
             source = convertColToSource(row);
		  }
          sourceList.add(source);
		}
		logger.info("sourceList : "+ sourceList.size());
		return sourceList;
	}
	
	private static Source convertColToSource(Row row)
	{
		int size  = row.getLastCellNum();	
		Map<String, String> map = new HashMap<String, String>();
		logger.info("row size : " + size);
		for(int colNum = 0; colNum < row.getLastCellNum() && colNum < 5; colNum++)
		{
			
			Cell cell = row.getCell(colNum);
			String val = null;
			if(cell != null)
			{	

			    val=new DataFormatter().formatCellValue(cell);
			     
			}
			map.put(COLUMN_LIST[colNum], val); 
		}
		Source source = generateSource(map);
		return source;
	}
	
	private static Source generateSource(Map<String, String> values)
	{
		Source source = new Source();
		
		if(values.get("contact") != null)
		{
			logger.info("mob : "+ values.get("contact"));
		   source.setCONTACT_NO(values.get("contact"));
		}
		source.setEMAIL_ID(values.get("email"));
		source.setFULL_NAME(values.get("name"));
		source.setQUERY(values.get("query"));
		source.setCITY(values.get("city"));
		source.setInquiryType("OFFLINE");
		source.setEnabled(true);
		source.setREQUESTDATETIME(new Date());
		return source;
	}
	private static boolean validateRow(Row row) {
			HSSFCell cellMobile = (HSSFCell) row.getCell(0);
			HSSFCell cellEmail = (HSSFCell) row.getCell(1);
				if((cellMobile != null && cellMobile.getCellType() != HSSFCell.CELL_TYPE_BLANK ) || (cellEmail != null && cellEmail.getCellType() != HSSFCell.CELL_TYPE_BLANK))
				{
					if(isValidEmailId(cellEmail) || isValidateMobileNumber(cellMobile))
					    return true;
				}			
		
		return false;
	}
	
	 private static boolean isValidateMobileNumber(HSSFCell phnNo) 
	 {
		String phoneNo=new DataFormatter().formatCellValue(phnNo);
		if(phoneNo != null)
		{
            if (phoneNo.toString().matches("\\d{10,15}")) return true;
		}
        return false;
	 }
	
	private static boolean isValidEmailId(HSSFCell email) 
	{		
		if(email != null)
		{
        String ePattern = "^[a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@((\\[[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\])|(([a-zA-Z\\-0-9]+\\.)+[a-zA-Z]{2,}))$";
        java.util.regex.Pattern p = java.util.regex.Pattern.compile(ePattern);
        java.util.regex.Matcher m = p.matcher(email.toString());
        return m.matches();
		}
		
        return false;
    }
	
	public static ArrayList<Integer> countInvalitRow(List<Source> fileContent) {
		logger.info("size file : "+fileContent.size());
		ArrayList<Integer> errorRow = new ArrayList<Integer>(fileContent.size());
		int i = 0;
		for (Source source:fileContent) 
		{
			
			if (source == null) 
			{
				errorRow.add(i + 2);
			}
			i++;
			if(i == fileContent.size())
			{
				break;
			}
		}
		return errorRow;		
	}
	public static void addParameters(List<Source> fileCnt , Map map) 
	{
		String sourceName = (String) map.get("source");
		for(Source s : fileCnt)
		{
			if(s != null)
			{
				s.setSource(sourceName);
			}
		}
			
	}
}
