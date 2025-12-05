package com.indus.resources;

import java.io.InputStream;
import java.util.Properties;

import org.apache.log4j.Logger;

public class LoadApplicationPropertiesFile {

	private static Logger logger = Logger.getLogger(LoadApplicationPropertiesFile.class);
	private static Properties prop;
	static {
		prop = new Properties();
		InputStream input = null;
		input = DatabaseConnection.class.getResourceAsStream("/com/indus/resources/production.properties");
		logger.info("Loading properties file : /com/indus/resources/production.properties");
		prop.clear();
		loadFile(input);
		logger.info("File loading complete..");
	}

	private static void loadFile(InputStream input) {
		try {
			prop.load(input);
		} catch (Exception e) {
			logger.info("Error occured while loading properties file", e);
		}
	}

	public static Properties getFile() {
		return prop;
	}
}
