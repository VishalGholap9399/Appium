package mobileAutomation.appiumtest;

import org.testng.annotations.Test;

import mobileAutomation.appiumtest.Basetest;
import mobileAutomation.appiumpageobjects.LandingPage;
import mobileAutomation.appiumpageobjects.LoginPage;

public class ErrorValidation extends Basetest {

	@Test(description = "Verify that Error msg for agentCode is displayed")
	public void TC_001_enterValidAgentCode() {
		// TODO Auto-generated method stub
		LandingPage landp = new LandingPage(driver, wait);
		landp.clickOnLoginButton(); 
		LoginPage loginp = new LoginPage(driver, wait);
		loginp.enterAgentCode("");
		loginp.enterPassword("123456789");
		loginp.clickOnSubmitButton();
		loginp.verifyAgentTextField();
		System.out.println("This is login without Agent code");
	}

	@Test(description = "Verify that Error msg for Password is displayed")
	public void TC_002_enterValidPassword() {
		// TODO Auto-generated method stub
		LoginPage loginp = new LoginPage(driver, wait);
		loginp.enterAgentCode("00000046");
		loginp.enterPassword("");
		loginp.clickOnSubmitButton();
		loginp.verifyPasswordErrorMsg();
		System.out.println("This is login without password	");
	}

}
