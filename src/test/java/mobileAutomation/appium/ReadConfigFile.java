package mobileAutomation.appium;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ReadConfigFile {

	Properties prop;

	public ReadConfigFile() {

		prop = new Properties();
		try (FileInputStream fileInput = new FileInputStream(
				System.getProperty("user.dir") + "\\src\\test\\java\\resources11\\config.properties")) {
			prop.load(fileInput);
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	public String getUsernameLambda() {
	
		String uName = prop.getProperty("userName");

		if (uName != null) {
			return uName;
		} else {
			
			throw new RuntimeException("Username not found");
		}
		
	}

	public String getAccessKeyLambda() {
	
		String accessKeyL = prop.getProperty("accessKey");
		if (accessKeyL != null)
			return accessKeyL;
		else
			
			throw new RuntimeException("accessKey not found");

	}

	public String getDevicePlatform() {

		String platform = prop.getProperty("platformName");
		if (platform != null) {
			return platform;
		}
		else {
			
			throw new RuntimeException("plaform not found");
		}
		
	}

}
