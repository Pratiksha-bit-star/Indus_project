package com.indus.source.controller;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.log4j.Logger;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.indus.constant.UtilityClass;
import com.indus.source.form.GroupMessenger;
import com.indus.source.form.IndusBuddyNotificationConsole;
import com.indus.source.form.IndusOfferPage;
import com.indus.source.form.MaCheckupCenter;
import com.indus.source.form.MaUserTrack;
import com.indus.source.form.Messenger;
import com.indus.source.form.NotificationConsole;
import com.indus.source.form.SeminorTraining;
import com.indus.source.form.TrainingListCityStateBasis;
import com.indus.source.form.VideoConsole;
import com.indus.source.form.maEvent;
import com.indus.source.service.MobileService;

@Controller
public class MobileController {
	static final Logger logger = Logger.getLogger("MobileController.class");
	@Autowired
	private MobileService mobileService;

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/mobileApp/messenger", "/mobileApp/maCheckupCenter", "/mobileApp/maEvent",
			"/mobileApp/mobileUserTracking", "/mobileApp/videoConsole", "/mobileApp/SeminorTraining",
			"/mobileApp/DateManageOnIndusite", "/mobileApp/NotificationConsole",
			"/mobileApp/IndusBuddyNotificationConsole", "/mobileApp/MobileUserTrackingIHP",
			"/mobileApp/upsellingIHPNotifi" }, method = RequestMethod.GET)
	public String returnView(HttpServletRequest request, Model model) {
		String path = request.getServletPath();
		if (path.contains("/mobileApp/messenger")) {
			return "/mobileApp/Messenger";
		} else if (path.contains("/mobileApp/maEvent")) {
			return "/mobileApp/maEvent";
		} else if (path.contains("/mobileApp/maCheckupCenter")) {
			return "/mobileApp/maCheckupCenter";
		} else if (path.contains("/mobileApp/mobileUserTracking")) {
			return "/mobileApp/mobileUserTracking";
		} else if (path.contains("/mobileApp/videoConsole")) {
			return "/mobileApp/videoConsole";
		} else if (path.contains("/mobileApp/SeminorTraining")) {
			return "/mobileApp/SeminorTraining";
		} else if (path.contains("/mobileApp/DateManageOnIndusite")) {
			return "/mobileApp/DateManageOnIndusite";
		} else if (path.contains("/mobileApp/NotificationConsole")) {
			return "/mobileApp/NotificationConsole";
		} else if (path.contains("/mobileApp/IndusBuddyNotificationConsole")) {
			return "/mobileApp/IndusBuddyNotificationConsole";
		} else if (path.contains("/mobileApp/MobileUserTrackingIHP")) {
			return "/mobileApp/MobileUserTrackingIHP";
		} else if (path.contains("/mobileApp/upsellingIHPNotifi")) {
			return "/mobileApp/upsellingIHPNotifi";
		} else {
			return null;
		}
	}

	@RequestMapping(value = { "/mobileApp/groupData" }, method = RequestMethod.POST)
	@ResponseBody
	public String groupData(Model model) {
		@SuppressWarnings("unchecked")
		List<Object> result = mobileService.loadGroupData();
		JSONObject status = new JSONObject();
		if (!result.equals("") && !result.equals(null)) {
			try {
				status.put("data", result);
			} catch (JSONException e) {
				e.printStackTrace();
			}
			return status.toString();
		} else {
			try {
				status.put("data", result);
			} catch (JSONException e) {
				e.printStackTrace();
			}
			return status.toString();
		}
	}

	@RequestMapping(value = { "/mobileApp/individualData" }, method = RequestMethod.POST)
	@ResponseBody
	public String individualData(Model model) {
		@SuppressWarnings("unchecked")
		List<Object> result = mobileService.loadIndividualData();
		JSONObject status = new JSONObject();
		if (!result.equals("") && !result.equals(null)) {
			try {
				status.put("data", result);
			} catch (JSONException e) {
				e.printStackTrace();
			}
			return status.toString();
		} else {
			try {
				status.put("data", result);
			} catch (JSONException e) {
				e.printStackTrace();
			}
			return status.toString();
		}
	}

	@RequestMapping(value = { "/mobileApp/loadAllMessage" }, method = RequestMethod.GET)
	@ResponseBody
	public String loadMessage(@RequestParam(value = "startdate") String startdate,
			@RequestParam(value = "enddate") String enddate, @RequestParam(value = "msg_status") String msg_status,
			@RequestParam(value = "type") String type) {
		List<Messenger> listMessengerData = mobileService.loadAllMessage(startdate, enddate, msg_status, type);
		return UtilityClass.convertToJsonSerializeNulls(listMessengerData);
	}

	@RequestMapping(value = { "/mobileApp/excelMessengerSheet" }, method = RequestMethod.POST)
	@ResponseBody
	public ModelAndView loadExcelMessage(@RequestParam(value = "startdate") String startdate,
			@RequestParam(value = "enddate") String enddate, @RequestParam(value = "msg_status") String msg_status) {
		List<Messenger> listMessengerData = mobileService.loadAllMessage(startdate, enddate, msg_status, "Inbox");
		return new ModelAndView("excelMessengerSheet", "exportMessengerData", listMessengerData);
	}

	@SuppressWarnings("unchecked")
	@RequestMapping(value = { "/mobileApp/addNewBroadcastMessage" }, method = RequestMethod.POST)
	@ResponseBody
	public void saveNewBroadcast(@RequestParam(value = "Content") String content,
			@RequestParam(value = "MessageType") String messageType,
			@RequestParam(value = "IndividualMsgId") Integer individualMsgId,
			@RequestParam(value = "level") String level, @RequestParam(value = "city") String city,
			@RequestParam(value = "year") String year, @RequestParam(value = "month") String month,
			@RequestParam(value = "fourthnight") String fourthnight) {
		Messenger messenger = new Messenger();
		GroupMessenger groupMessenger = new GroupMessenger();
		messenger.setEnable(true);
		messenger.setMsg_content(content);
		messenger.setMsg_createdby(0);
		messenger.setMsg_createddt(new Date());
		messenger.setRelationalId(null);
		messenger.setReminder_yn("Y");
		messenger.setReplied(false);
		if (level.contains("All")) {
			level = "All";
		}
		if (city.contains("All")) {
			city = "All";
		}
		if (year.contains("All")) {
			year = "All";
		}
		if (month.contains("All")) {
			month = "All";
		}
		if (fourthnight.contains("All")) {
			fourthnight = "All";
		}
		// =========all values is All====//
		if ("G".equalsIgnoreCase(messageType) && level.equalsIgnoreCase("All") && city.equalsIgnoreCase("All")
				&& year.equalsIgnoreCase("All") && month.equalsIgnoreCase("All")
				&& fourthnight.equalsIgnoreCase("All")) {
			messenger.setSendto_memberid(0);
			messenger.setType("M");
			mobileService.addNewMessage(messenger);
			return;
		}
		// *=========all condition ended======*//
		if ("N".equalsIgnoreCase(messageType)) {
			messenger.setSendto_memberid(individualMsgId);
			messenger.setType("N");
			mobileService.addNewMessage(messenger);
		} else if ("M".equalsIgnoreCase(messageType)) {
			messenger.setSendto_memberid(0);
			messenger.setType("M");
			mobileService.addNewMessage(messenger);
		} else if ("G".equalsIgnoreCase(messageType)) {
			List<Object> resultData = null;
			List<Object> cityData = null;
			List<Object> yearData = null;
			// *=========All condition started======*//
			if (level.equalsIgnoreCase("All") || city.equalsIgnoreCase("All") && year.equalsIgnoreCase("All")
					|| month.equalsIgnoreCase("All") || fourthnight.equalsIgnoreCase("All")) {
				resultData = mobileService.loadGroupData();
			}
			if (level.equalsIgnoreCase("All")) {
				level = "";
				level = "0,1,2,3,4,5,6,7,8";
			}
			if (city.equalsIgnoreCase("All")) {
				cityData = Arrays.asList(resultData.get(0));
				city = "";
				StringBuffer buff = new StringBuffer();
				String space = ",";
				for (int i = 0; i < cityData.size(); ++i) {
					{
						if (cityData.size() == i + 1) {
							space = "";
						}
						buff = buff.append(cityData.get(i)).append(space);
					}
					city = buff.toString();
					city = city.replace("[", "").replace("]", "");
				}
			}
			if (year.equalsIgnoreCase("All")) {
				yearData = Arrays.asList(resultData.get(1));
				year = "";
				StringBuffer buff = new StringBuffer();
				String space = ",";
				for (int i = 0; i < yearData.size(); ++i) {
					{
						if (yearData.size() == i + 1) {
							space = "";
						}
						buff = buff.append(yearData.get(i)).append(space);
					}
					year = buff.toString();
					year = year.replace("[", "").replace("]", "");
				}
			}
			if (month.equalsIgnoreCase("All")) {
				month = "";
				month = "1,2,3,4,5,6,7,8,9,10,11,12";
			}
			if (fourthnight.equalsIgnoreCase("All")) {
				fourthnight = "";
				fourthnight = "1,2";
			}
			int levelVal = 0;
			int cityVal = 0;
			int yearVal = 0;
			int monthVal = 0;
			int fourthnightVal = 0;
			String[] levelList = level.split(",");
			String[] cityList = city.split(",");
			String[] yearList = year.split(",");
			String[] monthList = month.split(",");
			String[] fourthnightList = fourthnight.split(",");
			messenger.setSendto_memberid(1);
			messenger.setType("G");
			if (!level.contains(",")) {
				messenger.setMm_level(level);
			} else {
				messenger.setMm_level("all");
			}
			mobileService.addNewMessage(messenger);
			for (levelVal = 0; levelVal < levelList.length; levelVal++) {
				groupMessenger.setMessenger_fk(messenger.getMsgId());
				for (cityVal = 0; cityVal < cityList.length; cityVal++) {
					for (yearVal = 0; yearVal < yearList.length; yearVal++) {
						for (monthVal = 0; monthVal < monthList.length; monthVal++) {
							for (fourthnightVal = 0; fourthnightVal < fourthnightList.length; fourthnightVal++) {
								groupMessenger.setCd_level(levelList[levelVal].trim());
								groupMessenger.setCity(cityList[cityVal]);
								groupMessenger.setYear(yearList[yearVal].trim());
								groupMessenger.setMonth(monthList[monthVal].trim());
								groupMessenger.setFourthnight(fourthnightList[fourthnightVal].trim());
								mobileService.addGroupMessage(groupMessenger);
							}
						}
					}
				}
			}
		}
	}

	@RequestMapping(value = { "/mobileApp/addNewReplayedMessage" }, method = RequestMethod.POST)
	@ResponseBody
	public void saveNewReplayedMessage(@RequestParam(value = "inquiry_text") String inquiry_text,
			@RequestParam(value = "send_to") String send_to, @RequestParam(value = "new_recordID") String recordID,
			@RequestParam(value = "replay_text") String replay_text,
			@RequestParam(value = "replay_type") String msg_type) {
		Messenger messenger = new Messenger();
		messenger.setEnable(true);
		messenger.setMsg_content(replay_text);
		messenger.setMsg_createdby(0);
		messenger.setMsg_createddt(new Date());
		messenger.setRelationalId(Integer.parseInt(recordID));
		messenger.setReminder_yn("Y");
		messenger.setReplied(false);
		messenger.setSendto_memberid(Integer.parseInt(send_to));
		messenger.setType(msg_type);
		mobileService.addNewMessage(messenger);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/mobileApp/getCheckupCenter")
	@ResponseBody
	public String getCheckupCentersDetail() {
		List<MaCheckupCenter> maCheckupCenters = new ArrayList<MaCheckupCenter>();
		maCheckupCenters = mobileService.getCheckupCenterDetails();
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(maCheckupCenters);
	}

	@RequestMapping(value = { "/mobileApp/getAllMaEvent" }, method = RequestMethod.GET)
	@ResponseBody
	public String getAllMaEvent() {
		List<maEvent> listEventData = mobileService.getAllMaEvent();
		return UtilityClass.convertToJsonSerializeNulls(listEventData);
	}

	@RequestMapping(value = { "/mobileApp/getAllVideoConsoleList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getAllVideoConsoleList() {
		List<VideoConsole> listVideoConsoleData = mobileService.getAllVideoConsoleList();
		return UtilityClass.convertToJsonSerializeNulls(listVideoConsoleData);
	}

	@RequestMapping(value = { "/mobileApp/getAllSeminorTrainingList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getAllSeminorTrainingList() {
		List<SeminorTraining> listSeminorTrainingData = mobileService.getAllSeminorTrainingList();
		return UtilityClass.convertToJsonSerializeNulls(listSeminorTrainingData);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/mobileApp/getUserTrackInfo")
	@ResponseBody
	public String getUserTrackInfo(@RequestParam("START_DATE") String startDate,
			@RequestParam("END_DATE") String endDate, HttpServletRequest request) throws JSONException {
		List<MaUserTrack> userInfo = mobileService.getUserTrackInfo(startDate, endDate);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(userInfo);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "**/exportUserTrackingReports" }, method = RequestMethod.GET)
	public ModelAndView exportCorporateFollowupReports(@RequestParam("START_DATE") String startDate,
			@RequestParam("END_DATE") String endDate, HttpServletRequest request) throws JSONException {
		List<MaUserTrack> userInfo = mobileService.getUserTrackInfo(startDate, endDate);
		return new ModelAndView("exportUserTrackReports", "userTrackExportList", userInfo);

	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/mobileApp/getSeminarList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getSeminarList(@RequestParam("State") String State, @RequestParam("City") String City) {
		List<SeminorTraining> seminarList = mobileService.getSeminarList(State, City);
		String aaData = UtilityClass.convertToJsonSerializeNulls(seminarList);
		return aaData;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/mobileApp/getTrainingList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getTrainingList(@RequestParam("State") String State, @RequestParam("City") String City) {
		List<TrainingListCityStateBasis> trainingList = mobileService.getTrainingList(State, City);
		String aaData = UtilityClass.convertToJsonSerializeNulls(trainingList);
		return aaData;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("mobileApp/getSeminarStateList")
	@ResponseBody
	public String getSeminarStateList() {
		List<String> stateList = mobileService.getSeminarStateList();
		return UtilityClass.convertorJson(stateList);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("mobileApp/getTrainingStateList")
	@ResponseBody
	public String getTrainingStateList() {
		List<String> stateList = mobileService.getTrainingStateList();
		return UtilityClass.convertorJson(stateList);
	}

	@RequestMapping(value = { "/mobileApp/getIndusiteOffer" }, method = RequestMethod.GET)
	@ResponseBody
	public String getIndusiteOffer() {
		List<IndusOfferPage> listOfferDetailData = mobileService.getIndusiteOffer();
		return UtilityClass.convertToJsonSerializeNulls(listOfferDetailData);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/mobileApp/getSeminarStateToCityList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getSeminarStateToCityList(@RequestParam("State") String State) {
		List<String> stateToCity = mobileService.getSeminarStateToCityList(State);
		return UtilityClass.convertorJson(stateToCity);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/mobileApp/getTrainingStateToCityList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getTrainingStateToCityList(@RequestParam("State") String State) {
		List<String> stateToCity = mobileService.getTrainingStateToCityList(State);
		return UtilityClass.convertorJson(stateToCity);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/mobileApp/getSponsorList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getSponsorList(@RequestParam("Sm_Seminar_Id") String Sm_Seminar_Id) {
		List<String> sponsorList = mobileService.getSponsorList(Sm_Seminar_Id);
		return UtilityClass.convertorJson(sponsorList);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "/mobileApp/getTrainingMemberList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getTrainingMemberList(@RequestParam("Sm_Training_Id") String Sm_Training_Id) {
		List<String> sponsorList = mobileService.getTrainingMemberList(Sm_Training_Id);
		return UtilityClass.convertorJson(sponsorList);
	}

	@RequestMapping(value = { "/mobileApp/getAllNotificationList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getAllNotificationList() {
		List<NotificationConsole> notificationConsole = mobileService.getAllnotifications();
		return UtilityClass.convertToJsonSerializeNulls(notificationConsole);
	}

	@RequestMapping(value = { "/mobileApp/insertIntonotificationTable" }, method = RequestMethod.POST)
	@ResponseBody
	public String insertIntonotificationTable(@ModelAttribute("notificationForm") NotificationConsole info) {
		List<NotificationConsole> notificationConsole = mobileService.insertIntonotificationTable(info);
		return null;
	}

	@RequestMapping(value = { "/mobileApp/getAllIndusBuddyNotificationList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getAllIndusBuddyNotificationList() {
		List<IndusBuddyNotificationConsole> notificationConsole = mobileService.getAllIndusBuddynotifications();
		return UtilityClass.convertToJsonSerializeNulls(notificationConsole);
	}

	@RequestMapping(value = { "/mobileApp/insertIntoIndusBuddynotificationTable" }, method = RequestMethod.POST)
	@ResponseBody
	public String insertIntoIndusBuddynotificationTable(
			@ModelAttribute("notificationForm") IndusBuddyNotificationConsole info) {
		List<IndusBuddyNotificationConsole> notificationConsole = mobileService
				.insertIntoIndusBuddynotificationTable(info);
		return null;
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping("/mobileApp/getUserTrackInfoIHP")
	@ResponseBody
	public String getUserTrackInfoIHP(@RequestParam("START_DATE") String startDate,
			@RequestParam("END_DATE") String endDate, HttpServletRequest request)
			throws JSONException, SQLException, ClassNotFoundException, ParseException {
		List<MaUserTrack> userInfoIHP = mobileService.getUserTrackInfoIHP(startDate, endDate);
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(userInfoIHP);
	}

	@PreAuthorize("isFullyAuthenticated()")
	@RequestMapping(value = { "**/exportUserTrackingReportsIHP" }, method = RequestMethod.GET)
	public ModelAndView exportCorporateFollowupReportsIHP(@RequestParam("START_DATE") String startDate,
			@RequestParam("END_DATE") String endDate, HttpServletRequest request)
			throws JSONException, SQLException, ClassNotFoundException, ParseException {
		List<MaUserTrack> userInfoIHP = mobileService.getUserTrackInfoIHP(startDate, endDate);
		return new ModelAndView("exportUserTrackReportsIHP", "userTrackExportListIHP", userInfoIHP);

	}

	// get notification list for indus messaging
	@RequestMapping(value = { "/mobileApp/getNotificationList" }, method = RequestMethod.GET)
	@ResponseBody
	public String getNotificationList() {
		List<NotificationConsole> notificationConsole = mobileService.getnotifications();
		return UtilityClass.convertToJsonSerializeNulls(notificationConsole);
	}

	@ResponseBody
	@RequestMapping(value = { "/mobileApp/sendWhatsAppNotificationForUpselling" }, method = RequestMethod.POST)
	public String sendWhatsAppNotificationForUpselling() {
		boolean result = false;
		try {
			URI uri = new URI("https", "staging.indushealthplus.com", "/IhpApp/UpsellwhatsappMsg",
		               null, null);
			 URL obj = uri.toURL();
	         HttpURLConnection con = (HttpURLConnection) obj.openConnection();
	         con.setRequestMethod("POST");
	         con.setDoOutput(true);
	         JSONObject jsonObj = new JSONObject(receiveResponse(con));
	         jsonObj.get("result");
	         if (con.getResponseCode() == 200
	               && jsonObj.get("result").equals("success")) {
	            result = true;
	         }
		}catch(Exception e){
			
		}
		
		return "Success";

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

}