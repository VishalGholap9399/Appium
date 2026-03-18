package mobileAutomation.appiumtest;

import org.testng.Assert;
import org.testng.annotations.Test;

import mobileAutomation.appiumtest.Basetest;
import mobileAutomation.appiumpageobjects.DashboardPage;
import mobileAutomation.appiumpageobjects.HamburgerPage;
import mobileAutomation.appiumpageobjects.LandingPage;
import mobileAutomation.appiumpageobjects.LoginPage;
import mobileAutomation.appiumpageobjects.MyProfilePage;
import mobileAutomation.appiumpageobjects.SetPinPage;

public class Logintest extends Basetest {

	@Test(enabled = true, description = "Verify that the login button is visible and can be clicked")
	public void TC_001() throws InterruptedException {

		LandingPage landp = new LandingPage(driver, wait);

		if (landp.isLoginButtonVisible()) {
			logger.info("Test Passed: Login Button is visible");
		} else {
			logger.info("Test Failed:Login Button is Not visible");
		}
		Assert.assertEquals(landp.isLoginButtonVisible(), true);

	}

	@Test(enabled = true, description = "Verify that the Agentcode Field is visible")
	public void TC_002() throws InterruptedException {
		LandingPage landp = new LandingPage(driver, wait);
		LoginPage loginp = new LoginPage(driver, wait);
		Thread.sleep(2000);
		landp.clickOnLoginButton();
		if (loginp.verifyAgentTextField()) {
			logger.info("Test Passed: The Agentcode Field is visible");
		} else {
			logger.info("Test Failed:The Agentcode Field is Not visible");
		}
		Assert.assertTrue(loginp.verifyAgentTextField());

	}

	@Test(enabled = true, description = "Verify that the Password Field is visible")
	public void TC_003() throws InterruptedException {

		LoginPage loginp = new LoginPage(driver, wait);
		Thread.sleep(2000);
		if (loginp.verifyPasswordField()) {
			logger.info("Test Passed: The Password Field is visible");
		} else {
			logger.info("Test Failed:The Password Field is Not visible");
		}

		Assert.assertTrue(loginp.verifyPasswordField());

	}

	@Test(enabled = true, description = "Verify that the AgentCode and Password Field is are Editable")
	public void TC_004() throws InterruptedException {
		LoginPage loginp = new LoginPage(driver, wait);
		loginp.loginAction("00000046", "Raja@2024");
		Thread.sleep(2000);
		if (loginp.verifyAgentTextField() && loginp.verifyPasswordField()) {
			logger.info("Test Passed: the AgentCode and Password Field is are Editable");
		} else {
			logger.info("Test Failed:the AgentCode and Password Field is are Not Editable");
		}
		Assert.assertTrue(loginp.verifyAgentTextField());
		Assert.assertTrue(loginp.verifyPasswordField());
	}

	@Test(enabled = true, description = "Verify that the Submit Button is visible")
	public void TC_005() throws InterruptedException {
		LoginPage loginp = new LoginPage(driver, wait);
		Thread.sleep(2000);
		if (loginp.verifySubmitButton()) {
			logger.info("Test Passed: The Submit Button is visible");
		} else {
			logger.info("Test Failed:The Submit Button is Not visible");
		}
		Assert.assertTrue(loginp.verifySubmitButton());

	}

	@Test(enabled = true, description = "Verify that the Set T-Pin page is visible")
	public void TC_006() throws InterruptedException {
		SetPinPage setpinp = new SetPinPage(driver, wait);
		LoginPage loginp = new LoginPage(driver, wait);
		loginp.clickOnSubmitButton();
		Thread.sleep(2000);
		if (setpinp.verifySetPinPage()) {
			logger.info("Test Passed: The Set T-Pin page is visible");
		} else {
			logger.info("Test Failed:TheSet T-Pin page is Not visible");
		}
		Assert.assertTrue(setpinp.verifySetPinPage());

	}

	@Test(enabled = true, description = "Verify that the T-Pin Field should be Editable")
	public void TC_007() throws InterruptedException {
		SetPinPage setpinp = new SetPinPage(driver, wait);
		setpinp.setPinAction("0");
		Thread.sleep(2000);
		if (setpinp.verifyPinFieldIsEditable()) {
			logger.info("Test Passed: The T-Pin Field should be Editable");
		} else {
			logger.info("Test Failed: The T-Pin Field is Editable");
		}
		Assert.assertTrue(setpinp.verifyPinFieldIsEditable());

	}

	@Test(enabled = true, description = "Verify that the Continue Button is visible")
	public void TC_008() throws InterruptedException {
		SetPinPage setpinp = new SetPinPage(driver, wait);
		Thread.sleep(2000);
		if (setpinp.verifyContinueButton()) {
			logger.info("Test Passed: The Continue Button is visible");
		} else {
			logger.info("Test Failed: The Continue Button is Not visible");
		}
		Assert.assertTrue(setpinp.verifyContinueButton());

	}

	@Test(enabled = true, description = "Verify that the Close Button should be clickable")
	public void TC_009() {
		SetPinPage setpinp = new SetPinPage(driver, wait);
		setpinp.clickOnContinueButton();

		if (setpinp.verifyBiomatrixscreen()) {
			logger.info("Test Passed: Close Button is clickable");
		} else {
			logger.info("Test Failed: Close Button is not clickable");
		}
		Assert.assertTrue(setpinp.verifyBiomatrixscreen());

	}

	@Test(enabled = true, description = "Verify that the Dashboard Page should be visible")
	public void TC_010() throws InterruptedException {
		DashboardPage dashbp = new DashboardPage(driver, wait);
		Thread.sleep(2000);
		if (dashbp.verifyDashboardPage()) {
			logger.info("Test Passed: The Dashboard Page should be visible");
		} else {
			logger.info("Test Failed: The Dashboard Page should Not be visible");
		}
		Assert.assertTrue(dashbp.verifyDashboardPage());
	}

	@Test(enabled = true, description = "Verify that the Hamburger Tab should be visible")
	public void TC_011() throws InterruptedException {
		DashboardPage dashbp = new DashboardPage(driver, wait);
		HamburgerPage hampage = new HamburgerPage(driver, wait);
		dashbp.clickOnHamburger();

		
		if (hampage.verifyAgentName()) {
			logger.info("Test Passed: The agent Name is visible");
		} else {
			logger.info("Test Failed: The agent Name is Not visible");
		}
		Assert.assertTrue(hampage.verifyAgentName());
	}

	@Test(enabled = true, description = "Verify that the Profile Name should be visible")
	public void TC_012() throws InterruptedException {
		HamburgerPage hampage = new HamburgerPage(driver, wait);
		MyProfilePage profilePage = new MyProfilePage(driver, wait);
		hampage.clickOnMyProfileOption();
		
		if (profilePage.verifyProfileName()) {
			logger.info("Test Passed: The profile Name is visible");
		} else {
			logger.info("Test Failed: The Profile Name is Not visible");
		}
		Assert.assertTrue(profilePage.verifyProfileName());
	}

	@Test(enabled = true, description = "Verify that the Address on profile should be visible")
	public void TC_013() {
		try {
			HamburgerPage hampage = new HamburgerPage(driver, wait);
			MyProfilePage profilePage = new MyProfilePage(driver, wait);
			hampage.clickOnMyProfileOption();
			profilePage.scrollDownTillAddress();
			if (profilePage.verifyAddress()) {
				logger.info("Test Passed: The Address on profile should be visible");
			} else {
				logger.info("Test Failed: The Address on profile is Not visible");
			}
			Assert.assertTrue(profilePage.verifyAddress());

		} catch (Exception e) {
			System.out.println("the exception is" + e);
		}

	}
}
