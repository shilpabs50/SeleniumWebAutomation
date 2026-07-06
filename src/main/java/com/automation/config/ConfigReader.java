package com.automation.config;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

	
	private static final Properties properties;
	
	
	static {
		
		try(InputStream inputStream = ConfigReader.class
				.getClassLoader()
				.getResourceAsStream("config.properties")){
			
			if(inputStream == null) {
				throw new RuntimeException("config.properties file is not found in the classpath");
			}
			
			//FileInputStream file = new FileInputStream("src/test/resources/config.properties");
			properties = new Properties();
			properties.load(inputStream);
			
		}catch(Exception e) {
			
			throw new RuntimeException("Unable to load the file",e);
			
		}
		
	
	}
	
	public static String getProperty(String key) {
		return properties.getProperty(key);
		
	}
	
	
	
	
}
