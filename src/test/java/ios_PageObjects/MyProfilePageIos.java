package ios_PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.ios.IOSDriver;
import mobileAutomation.appiumtest.Basetest;

public class MyProfilePageIos extends Basetest {

	public IOSDriver<MobileElement> driver;

	public MyProfilePageIos(IOSDriver<MobileElement> driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}

	private By profileName_ios = By.xpath("//XCUIElementTypeStaticText[@name='Agent Company Mumbai']");
	private By address_ios = By.xpath("//*[@name='Communication Address']");
	private By myprofile_ios = By.xpath("//XCUIElementTypeStaticText[@name='My Profile']");
	private By backButton_ios = By.xpath("(//XCUIElementTypeButton)[1]");
	private By hamHome_ios = By.xpath("//*[@name='Home' and ./following-sibling::*[@type='XCUIElementTypeOther']]");

//	----------------------------------------------------------------------------------------------------
	public void scrollDownTillAddressIos() {

		swipeDown(driver);
		swipeDown(driver);

	}

	public void clickOnMyProfileOptionIos() {
		wait.until(ExpectedConditions.elementToBeClickable(myprofile_ios));
		driver.findElement(myprofile_ios).click();

	}

	
	
	
//	----------------------------------------------------------------------------------------------------
	public boolean verifyProfileNameIos() {
		return isElementVisible(profileName_ios);

	}

	public boolean verifyAddressIos() {
		return isElementVisible(address_ios);

	}
}
