package com.indus.resources;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.apache.log4j.Logger;

public class DatabaseConnection {

	private static Logger logger = Logger.getLogger(DatabaseConnection.class);
	public static String driver, client, ip, port, service, loginid, pwd;

	static {
		try {
			Class.forName(ApplicationInitParms.DRIVER);
		} catch (ClassNotFoundException e) {
			logger.info("Error occured while loading driver class - ", e);
			e.printStackTrace();
		}
	}

	public static Connection bioinfoDbCon() throws SQLException {
		Connection connection = null;
		try {
			connection = DriverManager.getConnection(
					ApplicationInitParms.CLIENT + ApplicationInitParms.BIOINFO_IP + ApplicationInitParms.BIOINFO_PORT
							+ ApplicationInitParms.BIOINFO_SERVICE,
					ApplicationInitParms.BIOINFO_LOGIN, ApplicationInitParms.BIOINFO_PWD);
		} catch (SQLException e) {
			logger.info("Error occured while creating connection - ", e);
			throw e;
		}
		return connection;
	}
}
