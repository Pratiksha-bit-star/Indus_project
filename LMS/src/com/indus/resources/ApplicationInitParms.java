package com.indus.resources;

import java.util.Properties;

public class ApplicationInitParms {

	public static String DRIVER;
	public static String CLIENT;
	public static String BIOINFO_IP;
	public static String BIOINFO_PORT;
	public static String BIOINFO_SERVICE;
	public static String BIOINFO_LOGIN;
	public static String BIOINFO_PWD;


	private static Properties prop;

	static {
		if (prop == null) {
			prop = LoadApplicationPropertiesFile.getFile();
		}
		DRIVER = (String) prop.get("driver");
		CLIENT = (String) prop.get("client");
		BIOINFO_IP = (String) prop.get("bioinfo_ip");
		BIOINFO_PORT = (String) prop.get("bioinfo_port");
		BIOINFO_SERVICE = (String) prop.get("bioinfo_service");
		BIOINFO_LOGIN = (String) prop.get("bioinfo_loginid");
		BIOINFO_PWD = (String) prop.get("bioinfo_pwd");

	}
}
