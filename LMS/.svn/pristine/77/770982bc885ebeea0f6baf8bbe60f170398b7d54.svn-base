package com.indus.source.utils;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.apache.log4j.Logger;
import org.json.JSONObject;
import com.indus.constant.UtilityClass;
import com.indus.source.beans.Centre;
import com.indus.source.beans.CentreDetail;
public class MmidUrlConnection
{
   static final Logger logger = Logger.getLogger(MmidUrlConnection.class);
   private static final String PROTOCOL = "http";
   private static final String DOMAIN_NAME = "iconnect.indushealthplus.com";
   public static int getProductInfo(String pschno, String psrno)
   {
      int procodeindus = 0;
      try
      {
         String paramkeyvalue = "schemeId=" + pschno + "&schemeSrNo=" + psrno;
         URI uri = new URI(PROTOCOL, DOMAIN_NAME, "/WCFWS/GetProductInfo", paramkeyvalue, null);
         URL obj = uri.toURL();
         HttpURLConnection con = (HttpURLConnection) obj.openConnection();
         con.setDoOutput(true);
         logger.info("\nSending 'POST' request to URL : " + uri.toASCIIString());
         int reponseCode = con.getResponseCode();
         if(reponseCode == 200)
         {
            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            String inputLine = "";
            inputLine = in.readLine();
            logger.info("value get r " + in.readLine());
            JSONObject jsonObject2 = new JSONObject(inputLine);
            JSONObject locs = jsonObject2.getJSONObject("productDetail");
            logger.info("object " + locs);
            procodeindus = locs.getInt("productcode");
         }
      }
      catch (Exception e)
      { 
         e.printStackTrace();
         logger.info("Exception occured while retrieving product code " + e);
      }
      return procodeindus;
   }
   public static Map<String, Centre[]> centerAvailblity(int procode)
   {
      Map<String, Centre[]> centers = new HashMap<String, Centre[]>();
      try
      {
         String paramkeyvalue = "productCode=" + procode;
         URI uri = new URI(PROTOCOL, DOMAIN_NAME, "/WCFWS/ShowCentresAvailability",
                  paramkeyvalue, null);
         URL obj = uri.toURL();
         HttpURLConnection con = (HttpURLConnection) obj.openConnection();
         con.setDoOutput(true);
         logger.info("\nSending 'GET' request to URL : " + uri.toASCIIString());
         int reponseCode = con.getResponseCode();
         if(reponseCode == 200)
         {
            String inputLine = "";
            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            inputLine = in.readLine();
            in.close();
            ArrayList<Object> objectList = UtilityClass.JsonMapper(inputLine, "centreDetailList", CentreDetail.class);
            for(Object o : objectList)
            {   
               centers.put(((CentreDetail)o).getCityName(), ((CentreDetail)o).getCentres());
            } 
         }
      }
      catch (Exception e)
      {
         e.printStackTrace();
         logger.info("Exception occured while retrieving Center Availblity " + e);
      }
      return centers;
   }
   public static int getCity(String cityname)
   {
      int cityCode = 0;
      try
      {
         String paramkeyvalue = "cityName=" + cityname;
         URI uri = new URI(PROTOCOL, DOMAIN_NAME, "/WCFWS/GetCity", paramkeyvalue, null);
         URL obj = uri.toURL();
         HttpURLConnection con = (HttpURLConnection) obj.openConnection();
         con.setDoOutput(true);
         logger.info("\nSending 'GET' request to URL : " + uri.toASCIIString());
         int reponseCode = con.getResponseCode();
         if(reponseCode == 200)
         {
            String inputLine = "";
            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            inputLine = in.readLine();
            in.close();
            try
            {
               cityCode = Integer.parseInt(UtilityClass.splitFunction(inputLine, "cityCode"));
            }
            catch(NumberFormatException ne)
            {
               ne.printStackTrace();
               logger.info("Exception in parsing City Code ", ne);
            }
         }
      }
      catch (Exception e)
      {
         e.printStackTrace();
         logger.info("Exception occured while retrieving City Code " + e);
      }
      return cityCode;
   }
   public static int generateMemberId(String trackid, String citycode, String pschid,
            String pschsrno)
   {
      int memberId = 0;
      try
      {
         String paramkeyvalue = "trackId=" + trackid + "&cityCode=" + citycode + "&schemeNo="
                  + pschid + "&schemeSrNo=" + pschsrno;
         URI uri = new URI(PROTOCOL, DOMAIN_NAME, "/WCFWS/GenerateMemberId", paramkeyvalue, null);
         URL obj = uri.toURL();
         HttpURLConnection con = (HttpURLConnection) obj.openConnection();
         con.setDoOutput(true);
         logger.info("\nSending 'GET' request to URL : " + uri.toASCIIString());
         String inputLine = "";
         BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
         inputLine = in.readLine();
         in.close();
         try
         {
            memberId = Integer.parseInt(UtilityClass.splitFunction(inputLine, "memberId"));
         }
         catch(NumberFormatException ne)
         {
            ne.printStackTrace();
            logger.info("Exception in parsing Member ID ", ne);
         }
      }
      catch (Exception e)
      {
         e.printStackTrace();
         logger.info("Exception occured while retrieving Member ID " + e);
      }
      return memberId;
   }
   public static int getAppointmentDetail(String centercode, int procode, String date,
            int midcreate, String beneficiary, int age, String gender, String dobconver,
            String cellno, String email)
   {
      int appointmentNo = 0;
      String inputLine = "";
      try
      {
         String paramkeyvalue = "centre=" + centercode + "&product=" + procode + "&apptDate="
                  + date + "&memberId=" + midcreate + "&beneficiary=" + beneficiary + "&age=" + age
                  + "&gender=" + gender + "&dob=" + dobconver + "&email=" + email + "&contact="
                  + cellno;
         URI uri = new URI(PROTOCOL, DOMAIN_NAME, "/WCFWS/GetAppointmentDetail", paramkeyvalue,
                  null);
         URL obj = uri.toURL();
         HttpURLConnection con = (HttpURLConnection) obj.openConnection();
         con.setDoOutput(true);
         logger.info("\nSending 'GET' request to URL : " + uri.toASCIIString());
         BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
         inputLine = in.readLine();
         in.close();
         try
         {
            appointmentNo = Integer.parseInt(UtilityClass.splitFunction(inputLine, "apptNo"));
         }
         catch(NumberFormatException ne)
         {
            ne.printStackTrace();
            logger.info("Exception in parsing Appointment Number ", ne);
         }
      }
      catch (Exception e)
      {
         e.printStackTrace();
         logger.info("Exception occured while retrieving Appointment No. " + e);
      }
      return appointmentNo;
   }
}
