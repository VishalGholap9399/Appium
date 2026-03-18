package mobileAutomation.appiumpageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.functions.ExpectedCondition;
import mobileAutomation.appiumtest.Basetest;

public class LandingPage extends Basetest{
	public AppiumDriver<MobileElement> driver;

	public LandingPage(AppiumDriver<MobileElement> driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}

	

	private By loginButton = By.xpath("//android.widget.Button[@text='LOGIN']");
	private By backButton = By.xpath("(//android.widget.Button)[1]");

	public void clickOnLoginButton() {
		wait.until(ExpectedConditions.elementToBeClickable(loginButton));
		driver.findElement(loginButton).click();

	}
	public void clickOnBackButton() {
		wait.until(ExpectedConditions.elementToBeClickable(backButton));
		driver.findElement(backButton).click();

	}
	 public boolean isLoginButtonVisible() {
	        return isElementVisible(loginButton);
	    }

}
