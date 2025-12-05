package com.indus.source.service;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.indus.source.dao.MobileDao;
import com.indus.source.form.GroupMessenger;
import com.indus.source.form.IndusBuddyNotificationConsole;
import com.indus.source.form.IndusOfferPage;
import com.indus.source.form.MaCheckupCenter;
import com.indus.source.form.MaUserTrack;
import com.indus.source.form.MaUserTrackIHP;
import com.indus.source.form.Messenger;
import com.indus.source.form.NotificationConsole;
import com.indus.source.form.SeminorTraining;
import com.indus.source.form.TrainingListCityStateBasis;
import com.indus.source.form.VideoConsole;
import com.indus.source.form.maEvent;

@Service
public class MobileServiceImpl implements MobileService{
	
	@Autowired
	private MobileDao mobileDao;
		
	@Override
	public List<Messenger> loadAllMessage(String startdate,String enddate,String msg_status,String type ) {
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		Date sDate = null;
		ArrayList<String> typelist = new ArrayList<String>();
		typelist.add("F");
		Calendar clr = Calendar.getInstance();
		
		try {
			 sDate = formatter.parse(startdate);
			 clr.setTime(formatter.parse(enddate));
			 clr.add(Calendar.DATE,1);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		List<Messenger> massenger = null;
		try {
			 massenger =  mobileDao.loadAllMessage(sDate,formatter.parse(formatter.format(clr.getTimeInMillis())),typelist,msg_status,type);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return massenger;
	}
	
	@Override
	public List loadGroupData() {
		return mobileDao.getLoadGroupData();
	}
	
	@Override
	public List loadIndividualData() {
		return mobileDao.getIndividualData();
	}

	@Override
	public void addNewMessage(Messenger messenger) {
		mobileDao.addNewMessage(messenger);
		
	}
	
	@Override
	public void addGroupMessage(GroupMessenger groupMessenger) {
		mobileDao.addGroupMessage(groupMessenger);
		
	}

	@Override
	public List<MaCheckupCenter> getCheckupCenterDetails() {
		return mobileDao.getCheckupCenterDetails();
	}

	@Override
	public List<maEvent> getAllMaEvent() {
		return mobileDao.getAllMaEvent();
		
	}

	@Override
	public List<MaUserTrack> getUserTrackInfo(String startDate, String endDate) {
		return mobileDao.getUserTrackInfo(startDate, endDate);
	}

	@Override
	public List<VideoConsole> getAllVideoConsoleList() {
		return mobileDao.getAllVideoConsoleList();
	}
	@Override
	public List<SeminorTraining> getAllSeminorTrainingList() {
		return mobileDao.getAllSeminorTrainingList();
	}
	@Override
	public List<SeminorTraining> getSeminarList(String state, String city) {
		return mobileDao.getSeminarList(state, city);
	}
	@Override
	public List<String> getSeminarStateList() {
		return mobileDao.getSeminarStateList();
	}
	@Override
	public List<String> getTrainingStateList() {
		return mobileDao.getTrainingStateList();
	}
	@Override
	public List<IndusOfferPage> getIndusiteOffer() {
		return mobileDao.getIndusiteOffer();
	}
	@Override
	public List<String> getSeminarStateToCityList(String state) {
		return mobileDao.getSeminarStateToCityList(state);
	}
	@Override
	public List<String> getTrainingStateToCityList(String state) {
		return mobileDao.getTrainingStateToCityList(state);
	}
	@Override
	public List<String> getSponsorList(String Sm_Seminar_Id) {
		return mobileDao.getSponsorList(Sm_Seminar_Id);
	}
	@Override
	public List<TrainingListCityStateBasis> getTrainingList(String state, String city) {
		return mobileDao.getTrainingList(state, city);
	}
	@Override
	public List<String> getTrainingMemberList(String Sm_Training_Id) {
		return mobileDao.getTrainingMemberList(Sm_Training_Id);
	}
	@Override
	public List<NotificationConsole> getAllnotifications() {
		return mobileDao.getAllnotifications();
	}
	@Override
	public List<NotificationConsole> insertIntonotificationTable(NotificationConsole info) {
		return mobileDao.insertIntonotificationTable(info);
	}
	@Override
	public List<IndusBuddyNotificationConsole> getAllIndusBuddynotifications() {
		return mobileDao.getAllIndusBuddynotifications();
	}
	@Override
	public List<IndusBuddyNotificationConsole> insertIntoIndusBuddynotificationTable(IndusBuddyNotificationConsole info) {
		return mobileDao.insertIntoIndusBuddynotificationTable(info);
	}

	@Override
	public List<MaUserTrack> getUserTrackInfoIHP(String startDate, String endDate) throws SQLException, ClassNotFoundException, ParseException {
		// TODO Auto-generated method stub
		return mobileDao.getUserTrackInfoIHP(startDate, endDate);
	}

	@Override
	public List<NotificationConsole> getnotifications() {
		return mobileDao.getNotifications();
	}
}
