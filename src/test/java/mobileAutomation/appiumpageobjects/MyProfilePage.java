package mobileAutomation.appiumpageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import mobileAutomation.appiumtest.Basetest;

public class MyProfilePage extends Basetest {

	public AppiumDriver<MobileElement> driver;

	public MyProfilePage(AppiumDriver<MobileElement> driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}

	private By profileName = By.xpath("//android.widget.TextView[@text='AGENT COMPANY MUMBAI']");
	private By hamHome = By.xpath("//android.widget.TextView[@text='Communication Address']");
	private By address = By.xpath("//android.widget.TextView[@text='Communication Address']");
	private By myprofile = By.xpath("//android.widget.TextView[@text='My Profile']");

//	----------------------------------------------------------------------------------------------------
	public void scrollDownTillAddress() {

		swipeDown(driver);

	}

	public void clickOnMyProfileOption() {
		wait.until(ExpectedConditions.elementToBeClickable(myprofile));
		driver.findElement(myprofile).click();

	}

//	----------------------------------------------------------------------------------------------------
	public boolean verifyProfileName() {
		return isElementVisible(profileName);

	}

	public boolean verifyAddress() {
		return isElementVisible(address);

	}
}
