package ios_PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.functions.ExpectedCondition;
import io.appium.java_client.ios.IOSDriver;
import mobileAutomation.appiumtest.Basetest;

public class LandingPageIos extends Basetest{
	public IOSDriver<MobileElement> driver;

	public LandingPageIos(IOSDriver<MobileElement> driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}



	private By loginButton_ios = By.xpath("(//XCUIElementTypeButton)[1]");
	private By backButton_ios = By.xpath("(//XCUIElementTypeButton)[1]");

	public void clickOnLoginButtonIos() {
		wait.until(ExpectedConditions.elementToBeClickable(loginButton_ios));
		clickMe(loginButton_ios);
		//driver.findElement(loginButton_ios).click();

	}
	public void clickOnBackButtonIos() {
		wait.until(ExpectedConditions.elementToBeClickable(backButton_ios));
		//driver.findElement(backButton_ios).click();
		clickMe(backButton_ios);

	}
	 public boolean isLoginButtonVisibleIos() {
	        return isElementVisible(loginButton_ios);
	    }

}
