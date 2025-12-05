package com.indus.source.dao;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.log4j.Logger;
import org.hibernate.Criteria;
import org.hibernate.Hibernate;
import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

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
import com.itextpdf.text.log.SysoCounter;

@Repository
public class MobileDaoImpl implements MobileDao 
{
	static final Logger logger = Logger.getLogger("MobileDaoImpl.class");
	

	@Autowired
	private SessionFactory sessionFactory;
	
	@Override
	public List<Messenger> loadAllMessage(Date startdate, Date enddate,ArrayList<String> typelist,String msg_status,String type) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Criteria messengerCriteria = session.createCriteria(Messenger.class);
		if ("Sent".equalsIgnoreCase(type)) {
			messengerCriteria.add(Restrictions.eq("msg_createdby", 0));
			typelist.add("M");
			typelist.add("N");
			typelist.add("G");
			typelist.add("E");
			messengerCriteria.add(Restrictions.in("type", typelist));
		} else {
			messengerCriteria.add(Restrictions.eq("sendto_memberid", 0));
			messengerCriteria.add(Restrictions.in("type", typelist));
		}		
		messengerCriteria.add(Restrictions.ge("msg_createddt", startdate));
		messengerCriteria.add(Restrictions.lt("msg_createddt", enddate));
		if(msg_status.equalsIgnoreCase("0")){
			messengerCriteria.add(Restrictions.eq("replied", false));
		} else if(msg_status.equalsIgnoreCase("1") ){
			messengerCriteria.add(Restrictions.eq("replied", true));
		}
		
		@SuppressWarnings("unchecked")		
		List<Messenger> listMessenger = messengerCriteria.list();
		tx.commit();
		session.close();
		return listMessenger;
	}
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public List getLoadGroupData()
	{
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Query levelSql = session.createSQLQuery("SELECT DISTINCT MM_CITY,(to_char(MM_JOIN_DATE,'YYYY'))AS YEAR from ID_MEMBERMST where MM_CITY  IS NOT NULL ORDER BY MM_CITY");
		List queryForLevel =  levelSql.list();
		List<Object> city = new ArrayList<Object>();
		List<Object> year = new ArrayList<Object>();
		for (Iterator<Object> it = queryForLevel.iterator(); it.hasNext();) 
		{
		    Object[] myResult = (Object[]) it.next();
		    city.add(myResult[0]);
		    year.add(myResult[1]);   
		}
		List<Object> uniqueCity = removeDuplicate(city);
		List<Object> uniqueYear = removeDuplicateNumbers(year);
		ArrayList<ArrayList<Object>> finalData = new ArrayList<ArrayList<Object>>();
		finalData.add(new ArrayList<Object>(uniqueCity));	
		finalData.add(new ArrayList<Object>(uniqueYear));
		session.flush();
		tx.commit();
		session.close();
		return finalData;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List getIndividualData()
	{
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		
		Query idSql = session.createSQLQuery("SELECT DISTINCT MEMBER_ID FROM VIEW_MEMBER_DETAIL ORDER BY MEMBER_ID");
		List<Object> queryForId =  idSql.list();
		session.flush();
		tx.commit();
		session.close();
		return queryForId;
		
	}

	public static List<Object> removeDuplicate(List<Object> data) {
		List<Object> result = new ArrayList<Object>();
		Set<String> titles = new HashSet<String>();

		for( Object value : data ) {
		    String local = (String) value;
		    local = local.trim();
			if( titles.add(local)) {
		        result.add(local);
		    }
		}
		return result;
	}
	
	public static List<Object> removeDuplicateNumbers(List<Object> data) {
		List<Object> result = new ArrayList<Object>();
		Set<String> titles = new HashSet<String>();

		for( Object value : data ) {
			String local =  (String) value;
			if( titles.add(local)) {
		        result.add(local);
		    }
		}
		return result;
	}

	@Override
	public void addNewMessage(Messenger messenger) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		session.save(messenger);
		if(messenger.getRelationalId() != null) {
			Messenger updatedMessenger =(Messenger) session.get(Messenger.class, messenger.getRelationalId());
			updatedMessenger.setReplied(true);
		}
		session.flush();
		tx.commit();
		session.close();
	}
	
	@Override
	public void addGroupMessage(GroupMessenger groupMessenger){
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		session.save(groupMessenger);
		session.flush();
		tx.commit();
		session.close();
	}

	@Override
	public List<MaCheckupCenter> getCheckupCenterDetails() {
		Session session = sessionFactory.getCurrentSession();
		Criteria centerCriteria = session.createCriteria(MaCheckupCenter.class);
		@SuppressWarnings("unchecked")
		List<MaCheckupCenter> chechupCenterMaster = centerCriteria.list();
		return chechupCenterMaster;
	}
	
	@Override
	public List<maEvent> getAllMaEvent() {
		Session session = sessionFactory.getCurrentSession();
		Criteria eventCriteria = session.createCriteria(maEvent.class);
	     @SuppressWarnings("unchecked")
		List<maEvent> maEvent = eventCriteria.list();
	return maEvent;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<MaUserTrack> getUserTrackInfo(String startDate, String endDate) {
	    List<MaUserTrack> userInfo = null;
	    Session session = sessionFactory.openSession();
	    StringBuffer query = new StringBuffer(250);
	    query.append("select  RECORD_ID as RECORD_ID,"
	            + " PHONE_NO as PHONE_NO, "
	            + "MM_FIRST_NAME as MM_FIRST_NAME,"
	            + " MM_MIDDLE_NAME as MM_MIDDLE_NAME,"
	            + " MM_LAST_NAME as MM_LAST_NAME,  "
	            + "MEMBER_ID as MEMBER_ID,  "
	            + "LOGGEDIN_TIME as LOGGEDIN_TIME, "
	            + "STATUS as STATUS from  IHP_MA_USER_TRACKING MaUserTrack");
	    query.append(" where LOGGEDIN_TIME between To_timestamp('"+startDate+" 00:00:00', 'dd-mm-yyyy HH24:MI:SS') and To_timestamp('"+endDate+" 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");
	    
	    // Print query to verify correctness
	    System.out.println("Executing query: " + query.toString());
	    
	    Query sql = session.createSQLQuery(query.toString())
	             .addScalar("RECORD_ID", Hibernate.INTEGER)
	             .addScalar("PHONE_NO", Hibernate.STRING)
	             .addScalar("MM_FIRST_NAME", Hibernate.STRING)
	             .addScalar("MM_MIDDLE_NAME", Hibernate.STRING)
	             .addScalar("MM_LAST_NAME", Hibernate.STRING)
	             .addScalar("MEMBER_ID", Hibernate.INTEGER)
	             .addScalar("LOGGEDIN_TIME", Hibernate.TIMESTAMP)
	             .addScalar("STATUS", Hibernate.STRING)
	            .setResultTransformer(Transformers.aliasToBean(MaUserTrack.class));
	    userInfo = (List<MaUserTrack>) sql.list();
	    session.close();
	    System.out.println("userInfo=" + userInfo);
	    return userInfo;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<VideoConsole> getAllVideoConsoleList() {
		List<VideoConsole> userInfo = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		query.append("Select Video_Id ,Video_Url,Video_Date,Video_Speaker,video_Title,Enabled,Curr_Level from ihp_ma_semi_videos where Enabled = '1' ");
		Query sql = session.createSQLQuery(query.toString())
				.addScalar("Video_Id", Hibernate.INTEGER)
				.addScalar("Video_Url", Hibernate.STRING)
				.addScalar("Video_Date", Hibernate.DATE)
				.addScalar("Video_Speaker", Hibernate.STRING)
				.addScalar("video_Title", Hibernate.STRING)
				.addScalar("Enabled", Hibernate.INTEGER)
				.addScalar("Curr_Level", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(VideoConsole.class));
		userInfo = (List<VideoConsole>) sql.list();
	    session.close();
		return userInfo;
	}
	@SuppressWarnings("unchecked")
	@Override
	public List<SeminorTraining> getAllSeminorTrainingList() {
		List<SeminorTraining> userInfo = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		query.append(" Select Ma_Req_Id,Ma_Slip_No,Ma_Sem_Guest_Name,Ma_Guest_Cellno,Ma_Guest_Addr,Ma_Guest_Pincode,Ma_Guest_Emailid,Ma_Sponsor_Id,Ma_Member_Id,Ma_Guest_First_Name,Ma_Guest_Middle_Name,Ma_Guest_Last_Name,Ma_Sem_Attended,Ma_Guest_Status,Ma_Source,Ma_Update_Source,Ma_Next_Followup_Time from ID_MKT_ATTENDEES_VIEW ");
		Query sql = session.createSQLQuery(query.toString())
				.addScalar("Ma_Req_Id", Hibernate.INTEGER)
				.addScalar("Ma_Slip_No", Hibernate.STRING)
				.addScalar("Ma_Sem_Guest_Name", Hibernate.STRING)
				.addScalar("Ma_Guest_Cellno", Hibernate.STRING)
				.addScalar("Ma_Guest_Addr", Hibernate.STRING)
				.addScalar("Ma_Guest_Pincode", Hibernate.INTEGER)
				.addScalar("Ma_Guest_Emailid", Hibernate.STRING)
				.addScalar("Ma_Sponsor_Id", Hibernate.INTEGER)
				.addScalar("Ma_Member_Id", Hibernate.INTEGER)
				.addScalar("Ma_Guest_First_Name", Hibernate.STRING)
				.addScalar("Ma_Guest_Middle_Name", Hibernate.STRING)
				.addScalar("Ma_Guest_Last_Name", Hibernate.STRING)
				.addScalar("Ma_Sem_Attended", Hibernate.STRING)
				.addScalar("Ma_Guest_Status", Hibernate.STRING)
				.addScalar("Ma_Source", Hibernate.STRING)
				.addScalar("Ma_Update_Source", Hibernate.STRING)
				.addScalar("Ma_Next_Followup_Time", Hibernate.DATE)
				.setResultTransformer(Transformers.aliasToBean(SeminorTraining.class));
		userInfo = (List<SeminorTraining>) sql.list();
		session.flush();
		return userInfo;
	}
	@SuppressWarnings("unchecked")
	@Override
	public List<SeminorTraining> getSeminarList(String state, String city) {
		List<SeminorTraining> userInfo = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		query.append(" select Sm_Seminar_Id,Sm_Subcity,Subcity,City,Sm_Date,State,Sm_Time,Seminar_Type,Sm_Venue from MA_SEMINAR_CALENDAR_VIEW where State='"+state+"' AND City='"+city+"' order by Sm_Date desc  ");
		Query sql = session.createSQLQuery(query.toString())
				.addScalar("Sm_Seminar_Id", Hibernate.INTEGER)
				.addScalar("Sm_Subcity", Hibernate.INTEGER)
				.addScalar("Subcity", Hibernate.STRING)
				.addScalar("City", Hibernate.STRING)
				.addScalar("Sm_Date", Hibernate.DATE)
				.addScalar("State", Hibernate.STRING)
				.addScalar("Sm_Time", Hibernate.TIME)
				.addScalar("Seminar_Type", Hibernate.STRING)
				.addScalar("Sm_Venue", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(SeminorTraining.class));
		userInfo = (List<SeminorTraining>) sql.list();
		session.flush();
		return userInfo;
	}
	@Override
	public List<String> getSeminarStateList() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		String query = "select distinct STATE From MA_SEMINAR_CALENDAR_VIEW";
		@SuppressWarnings("unchecked")
		List<String> semStateList = this.sessionFactory.getCurrentSession().createSQLQuery(query).list();
		tx.commit();
		session.close();
		if(semStateList.size()>0)
			return semStateList;
		return null;
	}
	@Override
	public List<String> getTrainingStateList() {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		String query = "select distinct STATE From MA_TRAINING_CALENDAR_VIEW";
		@SuppressWarnings("unchecked")
		List<String> semStateList = this.sessionFactory.getCurrentSession().createSQLQuery(query).list();
		tx.commit();
		session.close();
		if(semStateList.size()>0)
			return semStateList;
		return null;
	}
	@SuppressWarnings("unchecked")
	@Override
	public List<IndusOfferPage> getIndusiteOffer() {
		List<IndusOfferPage> userInfo = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		query.append("Select offer_Id ,First_Start_Date,First_End_Date,Small_Description from IHP_INDUS_OFFER_MASTER ");
		Query sql = session.createSQLQuery(query.toString())
				.addScalar("offer_Id", Hibernate.INTEGER)
				.addScalar("First_Start_Date", Hibernate.DATE)
				.addScalar("First_End_Date", Hibernate.DATE)
				.addScalar("Small_Description", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(IndusOfferPage.class));
		userInfo = (List<IndusOfferPage>) sql.list();
	    session.close();
		return userInfo;
	}
	@SuppressWarnings("unchecked")
	@Override
	public List<String> getSeminarStateToCityList(String state) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		String query = "select City from MA_SEMINAR_CALENDAR_VIEW where State='"+state+"' group by City";
		List<String> semStateList = this.sessionFactory.getCurrentSession().createSQLQuery(query).list();
		tx.commit();
		session.close();
		if(semStateList.size()>0)
			return semStateList;
		return null;
	}
	@Override
	public List<String> getTrainingStateToCityList(String state) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		String query = "select City from MA_TRAINING_CALENDAR_VIEW where State='"+state+"' group by City";
		@SuppressWarnings("unchecked")
		List<String> trainStateList = this.sessionFactory.getCurrentSession().createSQLQuery(query).list();
		tx.commit();
		session.close();
		if(trainStateList.size()>0)
			return trainStateList;
		return null;
	}
	@Override
	public List<String> getSponsorList(String Sm_Seminar_Id) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		String query = "select Ma_Req_Id,Ma_Slip_No,Ma_Sem_Guest_Name,Ma_Guest_Cellno,Ma_Guest_Addr,Ma_Guest_Pincode,Ma_Guest_Emailid,Ma_Sponsor_Id,Ma_Member_Id,Ma_Guest_First_Name,Ma_Guest_Middle_Name,Ma_Guest_Last_Name,Ma_Sem_Attended,Ma_Guest_Status,Ma_Source,Ma_Update_Source,Ma_Next_Followup_Time from ID_MKT_ATTENDEES_VIEW where Ma_Req_Id='"+Sm_Seminar_Id+"' ";
		@SuppressWarnings("unchecked")
		List<String> sponsorList = this.sessionFactory.getCurrentSession().createSQLQuery(query).list();
		tx.commit();
		session.close();
		if(sponsorList.size()>0)
			return sponsorList;
		return null;
	}
	@SuppressWarnings("unchecked")
	@Override
	public List<TrainingListCityStateBasis> getTrainingList(String state, String city) {
		List<TrainingListCityStateBasis> userInfo = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		query.append(" select Sm_Training_Id,Sm_Subcity,Subcity,City,State,Sm_Date,Sm_Time_From,Sm_Time_To,Incharge_Member,Training_Topic,Sm_Venue from MA_TRAINING_CALENDAR_VIEW where State='"+state+"' AND City='"+city+"' ");
		Query sql = session.createSQLQuery(query.toString())
				.addScalar("Sm_Training_Id", Hibernate.INTEGER)
				.addScalar("Sm_Subcity", Hibernate.INTEGER)
				.addScalar("Subcity", Hibernate.STRING)
				.addScalar("City", Hibernate.STRING)
				.addScalar("State", Hibernate.STRING)
				.addScalar("Sm_Date", Hibernate.DATE)
				.addScalar("Sm_Time_From", Hibernate.TIME)
				.addScalar("Sm_Time_To", Hibernate.TIME)
				.addScalar("Incharge_Member", Hibernate.INTEGER)
				.addScalar("Training_Topic", Hibernate.STRING)
				.addScalar("Sm_Venue", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(TrainingListCityStateBasis.class));
		userInfo = (List<TrainingListCityStateBasis>) sql.list();
		session.flush();
		return userInfo;
	}
	@Override
	public List<String> getTrainingMemberList(String Sm_Training_Id) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		String query = "select Mst_Training_Id,Mst_Entered_Date,Mst_Entered_By,Mst_Member_Id,Mst_Participants,Mst_Topic_Name,Mst_Date,Mst_Venue,Mst_Subcity  from MA_MEMBER_SPONS_TRAIN_VIEW where Mst_Training_Id='"+Sm_Training_Id+"' ";
		@SuppressWarnings("unchecked")
		List<String> trainingMemberList = this.sessionFactory.getCurrentSession().createSQLQuery(query).list();
		tx.commit();
		session.close();
		if(trainingMemberList.size()>0)
			return trainingMemberList;
		return null;
	}
	@SuppressWarnings("unchecked")
	@Override
	public List<NotificationConsole> getAllnotifications() {
		List<NotificationConsole> notificationInfo = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		query.append("Select Ndetail.RECORD_ID as recordId, Ndetail.DEVICE_PLATFORM as device_platform, Ndetail.TITLE as title, Ndetail.DETAIL as detail, Ndetail.APP_REDIRECTION as appRedirection, Ndetail.SEND_TO as sendTo, Ndetail.MEMBER_ID as member_id, Ndetail.MEMBER_LEVEL as memberlevel, Ndetail.PACKAGE as packageName,Ndetail.DEVICE_TOKEN_ID as deviceToken, Ndetail.NOTIFY_DATE as notifyDate, Ndetail.NOTIFICATION_REDIRECTION as redirect_to from IHP_MA_NOTIFICATION_DETAIL Ndetail ORDER BY recordId ASC");
		Query sql = session.createSQLQuery(query.toString())
				.addScalar("recordId", Hibernate.INTEGER)
				.addScalar("device_platform", Hibernate.STRING)
				.addScalar("title", Hibernate.STRING)
				.addScalar("detail", Hibernate.STRING)
				.addScalar("appRedirection", Hibernate.STRING)
				.addScalar("sendTo", Hibernate.STRING)
				.addScalar("member_id", Hibernate.STRING)
				.addScalar("memberlevel", Hibernate.STRING)
				.addScalar("packageName", Hibernate.STRING)
				.addScalar("deviceToken", Hibernate.STRING)
				.addScalar("notifyDate", Hibernate.TIMESTAMP)
				.addScalar("redirect_to", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(NotificationConsole.class));
		notificationInfo = (List<NotificationConsole>) sql.list();
	    session.close();
		return notificationInfo;
	}
	@Override
	public List<NotificationConsole> insertIntonotificationTable(NotificationConsole info) {
		Session session = sessionFactory.getCurrentSession();
		Transaction tx = session.beginTransaction();
		Timestamp timestamp1 = new Timestamp(System.currentTimeMillis());
		info.setNotifyDate(timestamp1);
		if(info.getSendTo().contains("All")){
			info.setPackageName("com.indus.cord");
		}
		session.save(info);
		session.flush();
		tx.commit();
		Boolean notificationResult =UtilityClass.callNotificationApi(info.getDevice_platform(), info.getTitle(), info.getDetail(), info.getSendTo(), info.getMember_id(), info.getMemberlevel(), info.getPackageName(), info.getRedirect_to());
		return null;
	}
	
	@Override
	public List<IndusBuddyNotificationConsole> getAllIndusBuddynotifications() {
		List<IndusBuddyNotificationConsole> notificationInfo = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		query.append("Select Ndetail.RECORD_ID as recordId, Ndetail.DEVICE_PLATFORM as device_platform,Ndetail.TITLE as title, Ndetail.MESSAGE as detail, Ndetail.APP_REDIRECTION as appRedirection, Ndetail.SEND_TO as sendTo, Ndetail.EHR_ID as ehr_id, Ndetail.DEVICE_TOKEN as deviceToken, Ndetail.SYS_DATE as notifyDate, Ndetail.NOTIFICATION_REDIRECTION as redirect_to from IHP_IB_NOTIFICATION_DETAILS Ndetail ORDER BY recordId ASC");
		Query sql = session.createSQLQuery(query.toString())
				.addScalar("recordId", Hibernate.INTEGER)
				.addScalar("device_platform", Hibernate.STRING)
				.addScalar("title", Hibernate.STRING)
				.addScalar("detail", Hibernate.STRING)
				.addScalar("appRedirection", Hibernate.STRING)
				.addScalar("sendTo", Hibernate.STRING)
				.addScalar("ehr_id", Hibernate.STRING)
				.addScalar("deviceToken", Hibernate.STRING)
				.addScalar("notifyDate", Hibernate.TIMESTAMP)
				.addScalar("redirect_to", Hibernate.STRING)
				.setResultTransformer(Transformers.aliasToBean(IndusBuddyNotificationConsole.class));
		notificationInfo = (List<IndusBuddyNotificationConsole>) sql.list();
	    session.close();
		return notificationInfo;
	}
	
	@Override
	public List<IndusBuddyNotificationConsole> insertIntoIndusBuddynotificationTable(IndusBuddyNotificationConsole info) {
		Session session = sessionFactory.getCurrentSession();
		Transaction tx = session.beginTransaction();
		Timestamp timestamp1 = new Timestamp(System.currentTimeMillis());
		info.setNotifyDate(timestamp1);
		session.save(info);
		session.flush();
		tx.commit();
		Boolean notificationResult =UtilityClass.callIndusBuddyNotificationApi(info.getDevice_platform(), info.getTitle(), info.getDetail(), info.getSendTo(), info.getEhr_id(), info.getRedirect_to());
		return null;
	}

	/*@Override
	public List<MaUserTrack> getUserTrackInfoIHP(String startDate, String endDate)
			throws SQLException, ClassNotFoundException, ParseException
	{
		
		List<MaUserTrack> list=new ArrayList<MaUserTrack>();
		Connection connect=MobileDaoImpl.connectDB();
		PreparedStatement ps=connect.prepareStatement("SELECT client_id as record_id, client_mob_no as PHONE_NO, client_first_name as MM_FIRST_NAME, " +
                                                      "client_middle_name as MM_MIDDLE_NAME, client_last_name as MM_LAST_NAME, " +
                                                      "otp_send_at as LOGGEDIN_TIME FROM clients WHERE otp_send_at BETWEEN ? AND ?");
		
		
		SimpleDateFormat inputFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
        SimpleDateFormat outputFormat = new SimpleDateFormat("yy-MM-dd");
        
        Date parsedStartDate = inputFormat.parse(startDate + " 00:00:00");
        Date parsedEndDate = inputFormat.parse(endDate + " 23:59:59");
        
        String formattedStartDate = outputFormat.format(parsedStartDate);
        String formattedEndDate = outputFormat.format(parsedEndDate);

        ps.setString(1, formattedStartDate);
        ps.setString(2, formattedEndDate);
       
        
         logger.info("Start Datetttt::"+startDate+":: End Date::"+endDate);
		ResultSet rs=ps.executeQuery();
			
			while(rs.next())
			{
				 logger.info("in while loop");
				 MaUserTrack userTrackIHP = new MaUserTrack();
		       
				 userTrackIHP.setRECORD_ID(rs.getInt("record_id"));
		         logger.info("record_id=" + rs.getInt("record_id"));
	               
		         userTrackIHP.setPHONE_NO(rs.getString("PHONE_NO"));
		         logger.info("PHONE_NO=" + rs.getString("PHONE_NO"));
	            
	             userTrackIHP.setMM_FIRST_NAME(rs.getString("MM_FIRST_NAME"));
	             logger.info("MM_FIRST_NAME=" + rs.getString("MM_FIRST_NAME"));
	             
	             userTrackIHP.setMM_MIDDLE_NAME(rs.getString("MM_MIDDLE_NAME"));
	             logger.info("MM_MIDDLE_NAME=" + rs.getString("MM_MIDDLE_NAME"));
	             
	             userTrackIHP.setMM_LAST_NAME(rs.getString("MM_LAST_NAME"));
	             logger.info("MM_LAST_NAME=" + rs.getString("MM_LAST_NAME"));
	            
	             userTrackIHP.setLOGGEDIN_TIME(rs.getTimestamp("LOGGEDIN_TIME"));
	             logger.info("LOGGEDIN_TIME=" + rs.getDate("LOGGEDIN_TIME"));
	             logger.info("LOGGEDIN_TIME1=" + outputFormat.format(rs.getTimestamp("LOGGEDIN_TIME")));

	             list.add(userTrackIHP);
	
			}
			connect.close();
			ps.close();
			rs.close();
		    return list;


	}

	*/

	@SuppressWarnings("unchecked")
	@Override
	public List<MaUserTrack> getUserTrackInfoIHP(String startDate, String endDate){
		List<MaUserTrack> userInfo = null;
		Session session = sessionFactory.openSession();
		StringBuffer query = new StringBuffer(250);
		query.append("select  client_id  as RECORD_ID,client_mob_no as PHONE_NO, client_first_name as MM_FIRST_NAME,  client_last_name as MM_LAST_NAME,  otp_send_at as LOGGEDIN_TIME from client");
		query.append(" where otp_send_at between To_timestamp('"+startDate+" 00:00:00', 'dd-mm-yyyy HH24:MI:SS') and To_timestamp('"+endDate+" 23:59:59', 'dd-mm-yyyy HH24:MI:SS')");
		
		Query sql = session.createSQLQuery(query.toString())
				 .addScalar("RECORD_ID", Hibernate.INTEGER)
				 .addScalar("PHONE_NO", Hibernate.STRING)
				 .addScalar("MM_FIRST_NAME", Hibernate.STRING)
				 //.addScalar("MM_MIDDLE_NAME", Hibernate.STRING)
				 .addScalar("MM_LAST_NAME", Hibernate.STRING)
				 .addScalar("LOGGEDIN_TIME", Hibernate.TIMESTAMP)
				.setResultTransformer(Transformers.aliasToBean(MaUserTrack.class));
		userInfo = (List<MaUserTrack>) sql.list();
	    session.close();
		return userInfo;
	}

	@Override
	public List<NotificationConsole> getNotifications() {
		  List<NotificationConsole> notificationInfo = null;
		    Session session = sessionFactory.openSession();
		    StringBuffer query = new StringBuffer(250);
		    query.append("Select Ndetail.DEVICEPLATFORM as device_platform, Ndetail.TITLE as title, Ndetail.DETAIL as detail, Ndetail.SENDTO as sendTo, Ndetail.MEMBERID as member_id, Ndetail.NOTIFYDATE as notifyDate ,Ndetail.DELIVERYSTATUSES as deliveryStatuses from INDUS_MESSAGING_DETAIL Ndetail ");
		    query.append("WHERE Ndetail.NOTIFYDATE >= ADD_MONTHS(SYSDATE, -1) ORDER BY NOTIFYDATE DESC");
		    Query sql = session.createSQLQuery(query.toString())
		            .addScalar("device_platform", Hibernate.STRING)
		            .addScalar("title", Hibernate.STRING)
		            .addScalar("detail", Hibernate.STRING)
		            .addScalar("sendTo", Hibernate.STRING)
		            .addScalar("member_id", Hibernate.STRING)		            
		            .addScalar("notifyDate", Hibernate.TIMESTAMP)
		            .addScalar("deliveryStatuses", Hibernate.STRING)
		            .setResultTransformer(Transformers.aliasToBean(NotificationConsole.class));
		    notificationInfo = (List<NotificationConsole>) sql.list();
		    session.close();
		    return notificationInfo;
		}
}