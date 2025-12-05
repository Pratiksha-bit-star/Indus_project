package com.indus.source.service;

import java.sql.SQLException;
import java.text.ParseException;
import java.util.List;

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

public interface MobileService {
	public List<Messenger> loadAllMessage(String startdate, String enddate,String msg_status,String type);
	public List loadGroupData();
	public List loadIndividualData();
	public void addNewMessage(Messenger messenger);
	public void addGroupMessage(GroupMessenger groupMessenger);
	public List<MaCheckupCenter> getCheckupCenterDetails();
	public List<maEvent> getAllMaEvent();
	public List<MaUserTrack> getUserTrackInfo(String startDate, String endDate);
	public List<VideoConsole> getAllVideoConsoleList();
	public List<SeminorTraining> getAllSeminorTrainingList();
	public List<SeminorTraining> getSeminarList(String state,String city);
	public List<String> getSeminarStateList();
	public List<String> getTrainingStateList();
	public List<IndusOfferPage> getIndusiteOffer();
	public List<String> getSeminarStateToCityList(String state);
	public List<String> getTrainingStateToCityList(String state);
	public List<String> getSponsorList(String Sm_Seminar_Id);
	public List<TrainingListCityStateBasis> getTrainingList(String state,String city);
	public List<String> getTrainingMemberList(String Sm_Training_Id);
	public List<NotificationConsole> getAllnotifications();
	public List<NotificationConsole> insertIntonotificationTable(NotificationConsole info);
	public List<IndusBuddyNotificationConsole> getAllIndusBuddynotifications();
	public List<IndusBuddyNotificationConsole> insertIntoIndusBuddynotificationTable(IndusBuddyNotificationConsole info);
	public List<MaUserTrack> getUserTrackInfoIHP(String startDate, String endDate) throws SQLException, ClassNotFoundException, ParseException;
	public List<NotificationConsole> getnotifications();

}
