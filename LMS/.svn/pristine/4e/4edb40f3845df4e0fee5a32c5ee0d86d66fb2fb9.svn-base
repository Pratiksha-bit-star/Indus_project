package com.indus.source.utils;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import org.apache.commons.mail.Email;
import org.apache.commons.mail.SimpleEmail;
import org.apache.log4j.Logger;

import com.indus.source.form.MailSettings;
import com.indus.source.form.Test_hdfc;
import com.indus.source.form.Test_hdfc_corporate;


public class SendMail {
	static final Logger logger = Logger.getLogger("SendMail.class");
	
	String username;
	String password;
	String host;
	public boolean MailAlert(Test_hdfc hdfc, String emailto, List<MailSettings> mailinfo){
		
		  Date currentDateTime = new Date();
		  DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");	  
		  if(hdfc!= null){
					  
		     logger.info("value "+ hdfc.getRecord_id());
			  			
			  int record = hdfc.getRecord_id();
			  String trackid = hdfc.getTrackid();
			  String result = hdfc.getResult();
			  String sourcesite = hdfc.getSource_site();
			  String bankcurr = hdfc.getBank_currency();
			  Integer mm_temp_id = hdfc.getMm_temp_id();
			  String tranid = hdfc.getTranid();	
			  Long ref = hdfc.getRef();
			  String udf1 = hdfc.getUdf1();	
			  String udf2 = hdfc.getUdf2();
			  String udf3 = hdfc.getUdf3();
			  String udf4 = hdfc.getUdf4();
			  String udf5 = hdfc.getUdf5();	
			  String city = hdfc.getCity();	
			  int amt = hdfc.getAmt();	
			  String error = hdfc.getErrortext();
			  String errorno = hdfc.getErrorno();
			  Timestamp trdatetime = hdfc.getTransactionDateTime();
			  String payopt = hdfc.getPayment_option();
			  String paymode = hdfc.getPaymode();
			  for(MailSettings info:mailinfo)
			  {
				  username = info.getFrom_mail(); 
				  password = info.getFrom_mail_pwd();
				  host = info.getHost();
				  logger.info("username "+username);
				  logger.info("password "+password);
			  }
			  
				String emailBody="";	
				String packagePurchased="";
				String errorText="";
				String source="";
				String status="";
				
				Email email = new SimpleEmail();
				//email.setHostName("webmail.indushealthplus.com");				
				
				Properties properties = System.getProperties();
				properties.setProperty("mail.smtp.host", host);
				properties.setProperty("mail.smtp.auth", "true");
				
				 Authenticator auth = new Authenticator() {
			            //override the getPasswordAuthentication method
			            protected PasswordAuthentication getPasswordAuthentication() {
			               /* return new PasswordAuthentication("digitalmktg2@indushealthplus.com", "TeamWork77117#");*/
			            	 return new PasswordAuthentication(username,password);
			            }
			        };
				
				   Session session = Session.getInstance(properties, auth);
				
				
					emailBody += "Unique ID : " + record + "\n";				
					emailBody += "Indus Order ID : " +trackid+"\n";
					status = result;
					source = sourcesite;
					String currencyType = bankcurr;
					try {
						
					MimeMessage message = new MimeMessage(session);					
						
						
					//email.addTo("telesales@indushealthplus.com");
				    //email.addTo("amit.saini@indushealthplus.com");
				
					if(source.equalsIgnoreCase("IHPJoining")){
						emailBody += "SOURCE WEBSITE : " +"www.indushealthplus.com" +"\n";					
						message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(emailto));										
					}
					if(source.equalsIgnoreCase("IHP_AE_Joining")){
						emailBody += "SOURCE WEBSITE : " +"www.indushealthplus.ae" +"\n";					
						message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(emailto));										
					}
					else if(source.equalsIgnoreCase("IHPRenewal")){
						emailBody += "SOURCE WEBSITE : " +"www.indushealthplus.com Corporate Renewal"+"\n";
						message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(emailto));						 
					}				
					else if(source.equalsIgnoreCase("OnlineJoining")){
						emailBody += "SOURCE WEBSITE : " +"www.memberindusites.com Online Joining"+"\n";
						emailBody += "TEMP Mem ID : " +mm_temp_id+"\n";	
						message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(emailto));					
					}	
					else if(source.equalsIgnoreCase("DistributorRenewal")){
						emailBody += "SOURCE WEBSITE : " +"www.memberindusites.com Distributor Renewal" +"\n";
						emailBody += "Member ID : " +mm_temp_id+"\n";	
						message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(emailto));							
					}				
					else if(source.equalsIgnoreCase("DistributorJoining")){
						emailBody += "SOURCE WEBSITE : " +"www.memberindusites.com Distributor Joining"+"\n";
						emailBody += "Member ID : " +mm_temp_id+"\n";	
						message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(emailto));							
					}
					else if(source.equalsIgnoreCase("MobileJoining")){
						emailBody += "SOURCE WEBSITE : " +"m.indushealthplus.com"+"\n";						
						message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(emailto));					
					}
					else if(source.equalsIgnoreCase("Dummy")){
						emailBody += "SOURCE WEBSITE : " +" DUMMY" +"\n";
						email.addTo("rohit.fulari@indushealthplus.com");
					}
			    	else if (source.equalsIgnoreCase("IHPAMZJoining")) {
					emailBody += "SOURCE WEBSITE : " + "www.indushealthplus.com" + "\n";
					message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(emailto));
					}			
					
					emailBody += "Status : " +status + "\n";
					emailBody += "Transaction ID : " + tranid + "       //Value is present only when the Successful transaction happens ie STATUS is CAPTURED" + "\n";
					emailBody += "Reference : "+ref+ "                 //Value is present only when the Successful transaction happens ie STATUS is CAPTURED" + "\n";;
					emailBody += "Name : " + udf1+"\n";
					emailBody += "Cell No : " + udf2+"\n";
					emailBody += "Email Id : " +udf3+"\n";
					emailBody += "Age : " +udf4+"\n";
					emailBody += "City : " +city+"\n";
					
					packagePurchased = udf5;
					if(packagePurchased.equalsIgnoreCase("RENEWAL")){
						emailBody += "PACKAGE : " + "RENEWAL" +"\n";
					}
					else{
						emailBody += "Pacakage-Qty : " +packagePurchased +"\n" ;
					}				
					
					if("HDFC_USD".equalsIgnoreCase(currencyType))
						emailBody += "AMOUNT : USD " +amt+"/-\n";
					else if("HDFC_AED".equalsIgnoreCase(currencyType))
						emailBody += "AMOUNT : AED " +amt+"/-\n";
					else
						emailBody += "AMOUNT : INR " +amt+"/-\n";
					
					errorText = error;
					
					if(errorText != null){
						emailBody += "Error Number : " +errorno+"\n";
						emailBody += "Error Message : " +error+"\n";
					}
					emailBody += "Date Time : " +trdatetime+"\n";		
					String payOption = payopt;
					if(payOption == null){
						payOption="hdfc_pg";
					}
					
					emailBody += "Payment Gateway : " +payOption+"\n";				
					emailBody += "Payment Mode : " +paymode+"\n";			
				
			
					String msg = "Following customer has just performed a transaction \n\n";
					message.setRecipients(Message.RecipientType.BCC, InternetAddress.parse("rohit.fulari@indushealthplus.com"));
					message.setFrom(new InternetAddress("info@indushealthplus.com","Online Transaction"));
					
					message.setSubject("Transaction Alert on " + dateFormat.format(currentDateTime)+", Status: "+status.toUpperCase());
					message.setText(msg + emailBody);
					Transport.send(message);
					
					
				}
				catch(Exception e){	
					e.printStackTrace();
					logger.info(dateFormat.format(currentDateTime) + "-"+ "SendAlert-Exception: " + e.getMessage() +" -- EX TYPE:"+e.toString());
					logger.warn("message", e);	
					return false;	
				}		
			}
		  
		return true;		  
	}
	public boolean CorpoMailAlert(Test_hdfc_corporate hdfc_corpo, String emailto,
			List<MailSettings> mailinfo) {
		
		  Date currentDateTime = new Date();
		  DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");	  
		  if(hdfc_corpo!= null){
					  
		     logger.info("value "+ hdfc_corpo.getRecord_id());
			  			
			  int record = hdfc_corpo.getRecord_id();
			  String trackid = hdfc_corpo.getTrackid();
			 
			  String result = hdfc_corpo.getResult();
			  String sourcesite = hdfc_corpo.getSource_site();
			  String bankcurr = hdfc_corpo.getBank_currency();
			  Integer mm_temp_id = hdfc_corpo.getMm_temp_id();
			  String tranid = hdfc_corpo.getTranid();	
			  Long ref = hdfc_corpo.getRef();
			  String udf1 = hdfc_corpo.getUdf1();	
			  String udf2 = hdfc_corpo.getUdf2();
			  String udf3 = hdfc_corpo.getUdf3();
			  String udf4 = hdfc_corpo.getUdf4();
			  String udf5 = hdfc_corpo.getUdf5();	
			  String city = hdfc_corpo.getCity();	
			  int amt = hdfc_corpo.getAmt();	
			  String error = hdfc_corpo.getErrortext();
			  String errorno = hdfc_corpo.getErrorno();
			  Timestamp trdatetime = hdfc_corpo.getTransactionDateTime();
			  String payopt = hdfc_corpo.getPayment_option();
			  String paymode = hdfc_corpo.getPaymode();
			  for(MailSettings info:mailinfo)
			  {
				  username = info.getFrom_mail(); 
				  password = info.getFrom_mail_pwd();
				  host = info.getHost();
				  logger.info("username "+username);
				  logger.info("password "+password);
			  }
			  
				String emailBody="";	
				String packagePurchased="";
				String errorText="";
				String source="";
				String status="";
				
				Email email = new SimpleEmail();
				//email.setHostName("webmail.indushealthplus.com");				
				
				Properties properties = System.getProperties();
				properties.setProperty("mail.smtp.host", host);
				properties.setProperty("mail.smtp.auth", "true");
				
				 Authenticator auth = new Authenticator() {
						
			            //override the getPasswordAuthentication method
			            protected PasswordAuthentication getPasswordAuthentication() {
			               /* return new PasswordAuthentication("digitalmktg2@indushealthplus.com", "TeamWork77117#");*/
			            	 return new PasswordAuthentication(username,password);
			            }
			        };
				
				   Session session = Session.getInstance(properties, auth);
					emailBody += "Unique ID : " + record + "\n";				
					emailBody += "Indus Order ID : " +trackid+"\n";
					status = result;
					source = sourcesite;
					String currencyType = bankcurr;
					try {
						
					MimeMessage message = new MimeMessage(session);					
						
					//email.addTo("telesales@indushealthplus.com");
				    //email.addTo("amit.saini@indushealthplus.com");
				
					 if(source.equalsIgnoreCase("Corporate_Joining")){
						emailBody += "SOURCE WEBSITE : " +"www.indushealthplus.com" +"\n";					
						message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(emailto));
					}
					else if(source.equalsIgnoreCase("Dummy")){
						emailBody += "SOURCE WEBSITE : " +" DUMMY" +"\n";
						email.addTo("rohit.fulari@indushealthplus.com");
					}
								
					emailBody += "Status : " +status + "\n";
					emailBody += "Transaction ID : " + tranid + "       //Value is present only when the Successful transaction happens ie STATUS is CAPTURED" + "\n";
					emailBody += "Reference : "+ref+ "                 //Value is present only when the Successful transaction happens ie STATUS is CAPTURED" + "\n";;
					emailBody += "Name : " + udf1+"\n";
					emailBody += "Cell No : " + udf2+"\n";
					emailBody += "Email Id : " +udf3+"\n";
					emailBody += "Age : " +udf4+"\n";
					emailBody += "City : " +city+"\n";
					
					packagePurchased = udf5;
					if(packagePurchased.equalsIgnoreCase("RENEWAL")){
						emailBody += "PACKAGE : " + "RENEWAL" +"\n";
					}
					else{
						emailBody += "Pacakage-Qty : " +packagePurchased +"\n" ;
					}				
					
					if("HDFC_USD".equalsIgnoreCase(currencyType))
						emailBody += "AMOUNT : USD " +amt+"/-\n";
					else if("HDFC_AED".equalsIgnoreCase(currencyType))
						emailBody += "AMOUNT : AED " +amt+"/-\n";
					else
						emailBody += "AMOUNT : INR " +amt+"/-\n";
					
					errorText = error;
					
					if(errorText != null){
						emailBody += "Error Number : " +errorno+"\n";
						emailBody += "Error Message : " +error+"\n";
					}
					emailBody += "Date Time : " +trdatetime+"\n";		
					String payOption = payopt;
					if(payOption == null){
						payOption="hdfc_pg";
					}
					
					emailBody += "Payment Gateway : " +payOption+"\n";				
					emailBody += "Payment Mode : " +paymode+"\n";			
				
			
					String msg = "Following customer has just performed a transaction \n\n";
					message.setRecipients(Message.RecipientType.BCC, InternetAddress.parse("amit.saini@indushealthplus1.com"));
					message.setFrom(new InternetAddress("rohit.fulari@indushealthplus.com","Online Transaction"));
					
					message.setSubject("Transaction Alert on " + dateFormat.format(currentDateTime)+", Status: "+status.toUpperCase());
					message.setText(msg + emailBody);
					
					Transport.send(message);
					
					
				}
				catch(Exception e){	
					e.printStackTrace();
					logger.info(dateFormat.format(currentDateTime) + "-"+ "SendAlert-Exception: " + e.getMessage() +" -- EX TYPE:"+e.toString());
					logger.warn("message", e);	
					return false;	
				}		
			}
		  
		return true;		  
	}
}
