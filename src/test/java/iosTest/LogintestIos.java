package iosTest;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.MobileElement;
import io.appium.java_client.ios.IOSDriver;
import ios_PageObjects.DashboardPageIos;
import ios_PageObjects.HamburgerPageIos;
import ios_PageObjects.LandingPageIos;
import ios_PageObjects.LoginPageIos;
import ios_PageObjects.MyProfilePageIos;
import ios_PageObjects.SetPinPageIos;
import mobileAutomation.appiumtest.Basetest;

public class LogintestIos extends Basetest {

	@Test(enabled = true, description = "Verify that the login button is visible and can be clicked")
	public void TC_001() throws InterruptedException {

		LandingPageIos landp = new LandingPageIos((IOSDriver<MobileElement>) driver, wait);

		if (landp.isLoginButtonVisibleIos()) {
			logger.info("Test Passed: Login Button is visible");
		} else {
			logger.info("Test Failed:Login Button is Not visible");
		}
		Assert.assertEquals(landp.isLoginButtonVisibleIos(), true);

	}

	@Test(enabled = false, description = "Verify that the Agentcode Field is visible")
	public void TC_002() throws InterruptedException {
		LandingPageIos landp = new LandingPageIos((IOSDriver<MobileElement>) driver, wait);
		LoginPageIos loginp = new LoginPageIos((IOSDriver<MobileElement>) driver, wait);
		Thread.sleep(2000);
		landp.clickOnLoginButtonIos();
		if (loginp.verifyAgentTextFieldIos()) {
			logger.info("Test Passed: The Agentcode Field is visible");
		} else {
			logger.info("Test Failed:The Agentcode Field is Not visible");
		}
		Assert.assertTrue(loginp.verifyAgentTextFieldIos());

	}

	@Test(enabled = false, description = "Verify that the Password Field is visible")
	public void TC_003() throws InterruptedException {

		LoginPageIos loginp = new LoginPageIos((IOSDriver<MobileElement>) driver, wait);
		Thread.sleep(2000);
		if (loginp.verifyPasswordFieldIos()) {
			logger.info("Test Passed: The Password Field is visible");
		} else {
			logger.info("Test Failed:The Password Field is Not visible");
		}

		Assert.assertTrue(loginp.verifyPasswordFieldIos());

	}

	@Test(enabled = false, description = "Verify that the AgentCode and Password Field is are Editable")
	public void TC_004() throws InterruptedException {
		LoginPageIos loginp = new LoginPageIos((IOSDriver<MobileElement>) driver, wait);
		loginp.loginActionIos("00000046", "Raja@2024");
		Thread.sleep(2000);
		if (loginp.verifyAgentTextFieldIos() && loginp.verifyPasswordFieldIos()) {
			logger.info("Test Passed: the AgentCode and Password Field is are Editable");
		} else {
			logger.info("Test Failed:the AgentCode and Password Field is are Not Editable");
		}
		Assert.assertTrue(loginp.verifyAgentTextFieldIos());
		Assert.assertTrue(loginp.verifyPasswordFieldIos());
	}

	@Test(enabled = false, description = "Verify that the Submit Button is visible")
	public void TC_005() throws InterruptedException {
		LoginPageIos loginp = new LoginPageIos((IOSDriver<MobileElement>) driver, wait);
		Thread.sleep(2000);
		if (loginp.verifySubmitButtonIos()) {
			logger.info("Test Passed: The Submit Button is visible");
		} else {
			logger.info("Test Failed:The Submit Button is Not visible");
		}
		Assert.assertTrue(loginp.verifySubmitButtonIos());

	}

	@Test(enabled = false, description = "Verify that the Set T-Pin page is visible")
	public void TC_006() throws InterruptedException {
		SetPinPageIos setpinp = new SetPinPageIos((IOSDriver<MobileElement>) driver, wait);
		LoginPageIos loginp = new LoginPageIos((IOSDriver<MobileElement>) driver, wait);
		loginp.clickOnSubmitButtonIos();
		Thread.sleep(2000);
		if (setpinp.verifySetPinPagesIos()) {
			logger.info("Test Passed: The Set T-Pin page is visible");
		} else {
			logger.info("Test Failed:TheSet T-Pin page is Not visible");
		}
		Assert.assertTrue(setpinp.verifySetPinPagesIos());

	}

	@Test(enabled = false, description = "Verify that the T-Pin Field should be Editable")
	public void TC_007() throws InterruptedException {
		SetPinPageIos setpinp = new SetPinPageIos((IOSDriver<MobileElement>) driver, wait);
		setpinp.setPinAction("0");
		Thread.sleep(2000);
		if (setpinp.verifyPinFieldIsEditableIos()) {
			logger.info("Test Passed: The T-Pin Field should be Editable");
		} else {
			logger.info("Test Failed: The T-Pin Field is Editable");
		}
		Assert.assertTrue(setpinp.verifyPinFieldIsEditableIos());

	}

	@Test(enabled = false, description = "Verify that the Continue Button is visible")
	public void TC_008() throws InterruptedException {
		SetPinPageIos setpinp = new SetPinPageIos((IOSDriver<MobileElement>) driver, wait);
		Thread.sleep(2000);
		if (setpinp.verifyContinueButtonIos()) {
			logger.info("Test Passed: The Continue Button is visible");
		} else {
			logger.info("Test Failed: The Continue Button is Not visible");
		}
		Assert.assertTrue(setpinp.verifyContinueButtonIos());

	}

	@Test(enabled = false, description = "Verify that the Close Button should be clickable")
	public void TC_009() {
		SetPinPageIos setpinp = new SetPinPageIos((IOSDriver<MobileElement>) driver, wait);
		setpinp.clickOnContinueButtonIos();

		if (setpinp.verifyBiomatrixscreenIos()) {
			logger.info("Test Passed: Close Button is clickable");
		} else {
			logger.info("Test Failed: Close Button is not clickable");
		}
		Assert.assertTrue(setpinp.verifyBiomatrixscreenIos());

	}

	@Test(enabled = false, description = "Verify that the Dashboard Page should be visible")
	public void TC_010()  {
		SetPinPageIos setpinp = new SetPinPageIos((IOSDriver<MobileElement>) driver, wait);
		DashboardPageIos dashbp = new DashboardPageIos((IOSDriver<MobileElement>) driver, wait);
		setpinp.clickOnCloseButtonIos();
		if (dashbp.verifyDashboardPageIos()) {
			logger.info("Test Passed: The Dashboard Page should be visible");
		} else {
			logger.info("Test Failed: The Dashboard Page should Not be visible");
		}
		Assert.assertTrue(dashbp.verifyDashboardPageIos());
	}

	@Test(enabled = false, description = "Verify that the Hamburger Tab should be visible")
	public void TC_011() throws InterruptedException {
		DashboardPageIos dashbp = new DashboardPageIos((IOSDriver<MobileElement>) driver, wait);
		HamburgerPageIos hampage = new HamburgerPageIos((IOSDriver<MobileElement>) driver, wait);
		dashbp.clickOnHamburgerIos();

		
		if (hampage.verifyAgentNameIos()) {
			logger.info("Test Passed: The agent Name is visible");
		} else {
			logger.info("Test Failed: The agent Name is Not visible");
		}
		Assert.assertTrue(hampage.verifyAgentNameIos());
	}

	@Test(enabled = false, description = "Verify that the Profile Name should be visible")
	public void TC_012() throws InterruptedException {
		HamburgerPageIos hampage = new HamburgerPageIos((IOSDriver<MobileElement>) driver, wait);
		MyProfilePageIos profilePage = new MyProfilePageIos((IOSDriver<MobileElement>) driver, wait);
		hampage.clickOnMyProfileOptionIos();
		
		if (profilePage.verifyProfileNameIos()) {
			logger.info("Test Passed: The profile Name is visible");
		} else {
			logger.info("Test Failed: The Profile Name is Not visible");
		}
		Assert.assertTrue(profilePage.verifyProfileNameIos());
	}

	@Test(enabled = false, description = "Verify that the Address on profile should be visible")
	public void TC_013() {
		try {
			HamburgerPageIos hampage = new HamburgerPageIos((IOSDriver<MobileElement>) driver, wait);
			MyProfilePageIos profilePage = new MyProfilePageIos((IOSDriver<MobileElement>) driver, wait);
			hampage.clickOnMyProfileOptionIos();
			profilePage.scrollDownTillAddressIos();
			if (profilePage.verifyAddressIos()) {
				logger.info("Test Passed: The Address on profile should be visible");
			} else {
				logger.info("Test Failed: The Address on profile is Not visible");
			}
			Assert.assertTrue(profilePage.verifyAddressIos());

		} catch (Exception e) {
			System.out.println("the exception is" + e);
		}

	}
	
}
