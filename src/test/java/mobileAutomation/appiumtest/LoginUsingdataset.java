package mobileAutomation.appiumtest;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import mobileAutomation.appium.ReadExcleFile;
import mobileAutomation.appiumpageobjects.LandingPage;
import mobileAutomation.appiumpageobjects.LoginPage;

public class LoginUsingdataset extends Basetest {


	@Test(enabled = true, dataProvider = "mylogindata")
	public void logintestdata(String Username, String Password) {
	    System.out.println("test started");
	    LandingPage landp = new LandingPage(driver, wait);
	    landp.clickOnLoginButton();
	    System.out.println("clicked on login");
	    LoginPage loginp = new LoginPage(driver, wait);
	    loginp.enterAgentCode(Username);
	    loginp.enterPassword(Password);
	    loginp.clickOnSubmitButton();
	    loginp.verifyAgentTextField();
	    landp.clickOnBackButton();
	    logger.info("login done");
	}

	
	
	@DataProvider(name = "mylogindata")
	public Object[][] loginDataProvider() {
	    String fileName = System.getProperty("user.dir") + "\\Data\\mydata.xlsx";
	    System.out.println(fileName);
	    Object[][] data = null;

	    try {
	        int ttlRows = ReadExcleFile.getRowCount(fileName, "Ram");
	        int ttCells = ReadExcleFile.getColCount(fileName, "Ram");

	        data = new Object[ttlRows][ttCells];

	        for (int i = 0; i < ttlRows; i++) {
	            for (int j = 0; j < ttCells; j++) {
	                data[i][j] = ReadExcleFile.getCellValue(fileName, "Ram", i, j);
	                System.out.println(i+j);
	            }
	        }
	    } catch (Exception e) {
	        // Handle exceptions if any
	        e.printStackTrace();
	    }

	    return data;
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

//	@DataProvider(name = "mylogindata")
//	public Object[][] loginDataProvider() {
//		System.out.println("This is dataprovider");
//		String fileName = System.getProperty("user.dir") + "/appium/Data/mydata.xlsx";
//System.out.println(fileName);
//		// Adjusting the count logic
//		int ttlRows = ReadExcleFile.getRowCount(fileName, "Sheet1");
//		int ttCells = ReadExcleFile.getColCount(fileName, "Sheet1");
//System.out.println("ttlRows");
//		Object data[][] = new String[ttlRows][ttCells]; // Removing -1
//		System.out.println("Before loop");
//
//		for (int i = 0; i < ttlRows; i++) { // Adjusting loop index
//			System.out.println("inside loop");
//			for (int j = 0; j < ttCells; j++) {
//				data[i][j] = ReadExcleFile.getCellValue(fileName, "Sheet1", i, j); // Correcting sheet name
//			}
//		}
//		System.out.println("outside loop");
//		return data;
//	}
}
