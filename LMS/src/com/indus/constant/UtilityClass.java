package com.indus.constant; 

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.time.DateUtils;
import org.apache.log4j.Logger;
import org.codehaus.jackson.JsonParseException;
import org.codehaus.jackson.map.JsonMappingException;
import org.codehaus.jackson.map.ObjectMapper;
import org.codehaus.jackson.type.JavaType;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonPrimitive;

public class UtilityClass {
	
   static final Logger logger = Logger.getLogger(UtilityClass.class);
	
	public static String convertorJson(Object object){
		
		Gson gson = new Gson();
		String aaData = gson.toJson(object);		
		
		return aaData;	
	}

	public static Query HibernateSession(SessionFactory sessionFactory, String hql){
		
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		
		Query query = session.createQuery(hql);	
		
		
		return query;
		
	}
	
	public static String replaceAngularTags( String value )
	{
		if( value != null )
		{
			value = value.replace("<", "");
			value = value.replace(">", "");
		}
		return value;
	}
	
   public static String convertToJsonSerializeNulls(Object object)
	{
	   Gson gson = new GsonBuilder().serializeNulls().disableHtmlEscaping().create();
	   String aaData = gson.toJson(object);      
	   return aaData; 
	}
   
   public static String getListAsCommaSepValues(List<String> list)
   {
      StringBuffer content = new StringBuffer();
      for( String s : list )
      {
         content.append("'" + s + "',");  
      }
      if( !content.toString().isEmpty() )
      {
         content.replace(content.length()-1, content.length(), "");
      }
      return content.toString();
   }
   
   public static  ArrayList<Object> JsonMapper(String jsonObjectString, String lineItemName, Class mapToClass) throws JSONException, JsonParseException, JsonMappingException, IOException
   {	   
	   JSONObject jsonObject = new JSONObject(jsonObjectString);
      JSONArray lineItems = jsonObject.getJSONArray(lineItemName);
            	  	  
      logger.info("lineItems " + lineItems);
       	
	   ObjectMapper objectMapper = new ObjectMapper();
	   JavaType type = objectMapper.getTypeFactory().constructCollectionType(ArrayList.class, mapToClass);
	   ArrayList<Object> objectList = (ArrayList<Object>)objectMapper.readValue(lineItems.toString(), type);
      
	   return objectList;
   }
   


	
	public static String splitFunction(String citynamecode, String key){
		
		String value = "";
		String[] entries = citynamecode.split(",");
		for (String entry : entries) {
		  String[] keyValue = entry.split(":");
		  
		  if(keyValue[0].contains(key)){
			  
			  logger.info("splitFunction value "+keyValue[0] + "  "+ keyValue[1]);			  
			  value = keyValue[1];			  
		  }	  
		}	
	   
		return value;		
	}
	
	
	public static int calculateAge(Date dob){
		
		//Calculate age
		Calendar now = Calendar.getInstance();
		Calendar dob1 = Calendar.getInstance();

		dob1.setTime(dob);
		int year1 = now.get(Calendar.YEAR);
		int year2 = dob1.get(Calendar.YEAR);
		int age = year1 - year2;
		int month1 = now.get(Calendar.MONTH);
		int month2 = dob1.get(Calendar.MONTH);
		if (month2 > month1) {
		  age--;
		} else if (month1 == month2) {
		  int day1 = now.get(Calendar.DAY_OF_MONTH);
		  int day2 = dob1.get(Calendar.DAY_OF_MONTH);
		  if (day2 > day1) {
		    age--;
		  }
		}
		return age;
	}
	
   public static double calculatePercent(int i, int j) 
   {
      double y = 0.0;
      if( i!=0 && j!=0)
      {
         y = (double)i/(double)j * 100.0;
         y = (double)Math.round(y * 10) / 10;
      }
      return y;
   }
   
   public static JsonArray convertStringSetToJsonArray(Set<String> set)
   {
      JsonArray jsonArray = new JsonArray();
      if( set != null && set.size() > 0)
      {
         for(String s : set)
         {
            jsonArray.add(new JsonPrimitive(s));
         }
      }
      return jsonArray;
   }
   
   public static Date addDaysToDate(Date date, int noOfDays)
   {
	  return date == null ? null : DateUtils.addDays(date, noOfDays);
   }
   public static Date addHrsToDay(Date date, int noofHrs)
   {
	  return date == null ? null : DateUtils.addHours(date, noofHrs);
   }
   
   public static Date parseStringToDate(String date, SimpleDateFormat simpleDateFormat)
   {
	  DateFormat dateFormater = simpleDateFormat == null ? new SimpleDateFormat("dd-MM-yyyy") : simpleDateFormat;
	  Date parsedDate = null;
	  try 
	  {
		 parsedDate = dateFormater.parse(date);
	  } 
	  catch (ParseException e) 
	  {
		 e.printStackTrace();
	  }
	  
	  return parsedDate;
   }
   
   public static boolean checkIfNull(Object... objects)
   {
	   boolean isNull = false;
	   for(Object o : objects)
	   {
		   if(o == null)
		   {
			   isNull = true;
		   }
	   }
	   return isNull;
   }
   
   public static String createActivityId(String name, String type, Date date) {
	   
		 Calendar calendar = Calendar.getInstance();
			
		 calendar.setTime(date);
			
		 int year = calendar.get(Calendar.YEAR); 	   
			
		 String actid = type.substring(0, 3) + "-" + name.replaceAll("\\s","").substring(0, 6)+year+"-"+(date.getMonth()+1)+"-"+date.getDate();
		   
		 return actid;
	   }
      
   public static boolean callToSendEmail(String mailType, String trackID,
	         String sendTo,String homeUrl, String mailShortCode,String subMailType) {
	      boolean result = false;
	     try {
	       logger.info("GatewayUtility--- mailType ---- " + mailType + " -trackID-  " +
	    		   		trackID + " --sendTo-- " + sendTo + " --homeUrl - " + homeUrl + 
	    		   		" --mailShortCode- " + mailShortCode + " --subMailType- " + subMailType);
	         String paramkeyvalue = "mailType=" + mailType + "&trackID="
	        		 + trackID + "&sendTo=" + sendTo+ "&homeUrl=" + homeUrl +"&shortCode=" + mailShortCode+"&subMailType="+subMailType;
				
				  /*URI uri = new URI("http", "172.16.4.21", "/Utils/SendEmail",
			  paramkeyvalue, null);*/
			 
			  URI uri = new URI("https", "iconnect.indushealthplus.com",
			  "/Utils/SendEmail", paramkeyvalue, null);
			 
	         URL obj = uri.toURL();
	         HttpURLConnection con = (HttpURLConnection) obj.openConnection();
	         con.setRequestMethod("POST");
	         con.setDoOutput(true);
	         JSONObject jsonObj = new JSONObject(receiveResponse(con));
	        if (con.getResponseCode() == 200 && "success".equalsIgnoreCase(""+jsonObj.get("result"))) {
	        	 logger.info("class : UtilityClass - " +mailType + " mail send succesfully for " + trackID + " is true");
	             result = true;
	         }else {
	        	 result=false;
	        	 logger.info("mail is not sent");
	         }
	      } catch (Exception e) {
	         result = false;
	        // e.printStackTrace();
	         logger.info("Exception occured callToSendEmail in UtilityClass for track id "+ trackID + " exception " + e);
	      }
	    return result;
	   }

   public static boolean callNotificationApi(String device_platform, String title, String detail, String sendTo, String member_id, String memberlevel, String packageName, String redirect_to) {
	      boolean result = false;
	     try {
	         String paramkeyvalue = "device_platform=" + device_platform + "&title=" + title + "&detail=" + detail + "&sendTo=" + sendTo + "&member_id=" + member_id + "&memberlevel=" + memberlevel + "&packageName=" + packageName +"&redirect_to=" +redirect_to; 
	         /* URI uri = new URI("http", "localhost:4548", "/IMAAPIS/IndusNotification",
	               paramkeyvalue, null);*/
	         URI uri = new URI("https", "iconnect.indushealthplus.com", "/SIMAAPIS/IndusNotification",
		               paramkeyvalue, null);
	         URL obj = uri.toURL();
	         HttpURLConnection con = (HttpURLConnection) obj.openConnection();
	         con.setRequestMethod("POST");
	         con.setDoOutput(true);
	        if (con.getResponseCode() == 200) {
	        	logger.info("Notification send successfully");
	             result = true;
	         }
	      } catch (Exception e) {
	    	  logger.info("Exception occurred while sending Notification");
	         result = false;
	      }
	    return result;
	   }
   
	   public static String receiveResponse(HttpURLConnection conn)
	         throws IOException {
	      conn.setConnectTimeout(90000);
	      conn.setReadTimeout(90000);
	      // retrieve the response from server
	      InputStream is = null;
	      try {
	         is = conn.getInputStream();
	         int ch;
	         StringBuffer sb = new StringBuffer();
	         while ((ch = is.read()) != -1) {
	            sb.append((char) ch);
	         }
	         return sb.toString();
	      } catch (IOException e) {
	         throw e;
	      } finally {
	         if (is != null) {
	            is.close();
	         }
	      }
	   }
	   
	   public static boolean callIndusBuddyNotificationApi(String device_platform, String title, String detail, String sendTo, String ehr_id, String redirect_to) {
		      boolean result = false;
		     try {
		         String paramkeyvalue = "device_platform=" + device_platform + "&title=" + title + "&detail=" + detail + "&sendTo=" + sendTo + "&ehr_id=" + ehr_id + "&redirect_to=" +redirect_to; 
			/*
			 * URI uri = new URI("http", "localhost:8080",
			 * "/IndusBuddyProject/IndusBuddyNotification", paramkeyvalue,
			 * null);
			 */
			
			  URI uri = new URI("https", "iconnect.indushealthplus.com",
			  "/IndusBuddyProject/IndusBuddyNotification", paramkeyvalue,
			  null);
			 
		         URL obj = uri.toURL();
		         HttpURLConnection con = (HttpURLConnection) obj.openConnection();
		         con.setRequestMethod("POST");
		         con.setDoOutput(true);
		        if (con.getResponseCode() == 200) {
		        	logger.info("Indusbuddy notification send successfully");
		             result = true;
		         }
		      } catch (Exception e) {
		    	  logger.info("Exception occurred while sending Notification");
		         result = false;
		      }
		    return result;
		   }

}
