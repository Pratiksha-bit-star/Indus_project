package com.indus.source.service;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.stereotype.Service;

import com.indus.source.beans.FileUploadBean;

@Service
public class AccountServiceImpl implements AccountService{
	
	static final Logger logger = Logger.getLogger("NavigationController.class");
	public void checkAndMoveFiles(List<String> filentries, String srcpath, String destpath, String ip) 
	  {
		         srcpath="\\\\"+ip+"\\"+srcpath;
		         logger.info("\\\\"+ip+"\\"+destpath);
		         File from = new File(srcpath);
		         InputStream in = null;
			     OutputStream out = null;
			     destpath="\\\\"+ip+"\\"+destpath;
			     logger.info("\\\\"+ip+"\\"+destpath);
			     File folder=new File(destpath+"/"+"SEPARATEDPANCARDS");
	    	     folder.mkdir();
		        File[] fList = from.listFiles();
		        nextfile:  for (File file : fList) 
		        {
		           if (file.isFile()) 
		        	{
		        	String filename=file.getName().toLowerCase();  
		        	for(int count=0;count<filentries.size();count++)
		        	{     	
	 	
	        		  if((filename.startsWith(filentries.get(count))))
	        		  {
	        			  continue nextfile;
	        		  }        		  
	        	
		        	}
		  
				    try { 
					
					     in = new FileInputStream(file);
				        } catch (FileNotFoundException e)
				        {
					e.printStackTrace();
				        }           
				try {
					
					out = new FileOutputStream(destpath+"/"+"SEPARATEDPANCARDS"+"/"+file.getName());
					
				    }
				    catch (FileNotFoundException e) 
				    {
					e.printStackTrace();
				    }

	                byte[] buf = new byte[1024];
	                int len;
	            
	                try {
	                	
					while ((len = in.read(buf)) > 0) 
					
					{
					    out.write(buf, 0, len);   	    
					
					}
				    }  
	                catch (IOException e) {
					e.printStackTrace();
				    }		
	    	        		
	                try {
					in.close();
				    } catch (IOException e) {
					 e.printStackTrace();
				    }
	               try {
					out.close();
				    } catch (IOException e) {
					e.printStackTrace();
				    }     
				  file.delete();
		
		            }
		    }
	    
	  }
  
  public String getClientAddress(HttpServletRequest request)
  {

  String ip= request.getHeader("X-Forwarded-For");  
  if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {  
  ip = request.getHeader("Proxy-Client-IP");  
          }  
      	    	        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {  
      	    	            ip = request.getHeader("WL-Proxy-Client-IP");  
      	    	        }  
      	    	        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {  
      	    	            ip = request.getHeader("HTTP_CLIENT_IP");  
      	    	        }  
      	    	        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {  
      	    	            ip = request.getHeader("HTTP_X_FORWARDED_FOR");  
      	    	        }  
      	    	        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {  
      	    	            ip = request.getRemoteAddr();  
      	    	        }  

  return ip;
  }
  
  public String checkFileNotExcel(FileUploadBean file)
  {
	  if(file==null)
  	{
  	  return "FILENULL";
  	}
      if(!(file.getFilename().endsWith("xls")||(file.getFilename().endsWith("xlsx")))) 
 	 {
 	 return "NOTEXCEL"; 
 	 }
      
      return "VALIDEXCEL";
  }

  
  
  public List<String> processExcelFile(POIFSFileSystem fileSystem)
  {
	  
	  List<String> parentfiles=new ArrayList<String>();
	  try
	  {
	  HSSFWorkbook workBook = new HSSFWorkbook (fileSystem);
   	 int totalsheets= workBook.getNumberOfSheets();
   	 logger.info(totalsheets);
   	 
        HSSFSheet sheet = workBook.getSheetAt (1);
        int rowcount=sheet.getPhysicalNumberOfRows();
        
        
Rows:    for(int i=4;i<rowcount;i++)//as per the format the Row Number . 
        {  
	      logger.info("\n reading Row Number:"+i);
        Row row=sheet.getRow(i);	
        if(row==null)
           break;   		 
        Cell cell=row.getCell(3);//column number for PAN Number value.
        if(cell==null)
         continue Rows;
 
        String fileentry=cell.getStringCellValue().trim().toLowerCase();
        if(!parentfiles.contains(fileentry))
          parentfiles.add(fileentry);
         }
        
	  }
	  catch(Exception ex)
	  {
		 ex.printStackTrace();  
		  return null;
	  }  
        
        return parentfiles;
  }
  
  public String separatePans(HttpServletRequest request, FileUploadBean file)
  {
	
  	 try {   
  		    String status=checkFileNotExcel(file);    	      
             if(status.equals("FILENULL"))
             {
      	         return "Please Select An Excel File To Upload";
             }
              if(status.equals("NOTEXCEL"))
             {
      	         return "Uploaded File is not an Excel File"; 	  
             }
  	    	  String ip=getClientAddress(request);	
  	    	  logger.info(ip);
  	    	  if (ip == null) {
  	    		 
  	    		 return "Failed to recognise the client machine";  
  	    		}    	    	
  	    	 String srcpath=request.getParameter("pancardretrievepath");
  	    	 String destpath=request.getParameter("pancardstorepath");
  	    	 String Blank="";
  	    	 if((srcpath.equals(Blank)||srcpath==null)||(destpath.equals(Blank)||destpath==null))
  	    	 {    	    		
  	    	 return "Please enter path for Home and Destination Folder"; 		 
  	    	 }
  	    	 srcpath=srcpath.replace("\\", "\\\\");
  	    	 srcpath=srcpath.replace(":", "$");    	    	 
  	    	 destpath=destpath.replace("\\", "\\\\");
  	    	 destpath=destpath.replace(":", "$");
  	    	 logger.info(srcpath);
  	    	 logger.info(destpath);   	    	 
  	         POIFSFileSystem fileSystem = null;          
  	         try
  	         {
  	            	 //get the excel document
  	         fileSystem = new POIFSFileSystem(new ByteArrayInputStream(file.getFile().getBytes()));
               }
  	         catch (Exception e) {
  	            	e.printStackTrace();
  	                 return "Please Select An Excel File";
  	         }  	         
  	         List<String> panlist=processExcelFile(fileSystem);
  	         if(panlist==null)
  	         {
  	        	 return "Error In Retrieving Records";
  	         }
  	         List<String> pannos = new ArrayList<String>(new HashSet<String>(panlist));
  	         checkAndMoveFiles(pannos,srcpath,destpath,ip); 
  	    	 }
  	        catch (Exception e) 
  	        {    	        	
  				e.printStackTrace();
  				return "Error In Retrieving Records "; 
  			}        

  	    	 return "PanCard Files Separated SucessFully"; 
  }
	
}