package mobileAutomation.appiumpageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import mobileAutomation.appiumtest.Basetest;

public class HamburgerPage extends Basetest{


	public AppiumDriver<MobileElement> driver;

	public HamburgerPage(AppiumDriver<MobileElement> driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}

	private By AgentName = By.xpath("//android.widget.TextView[@text='Agent Company Mumbai']");
	private By hamHome = By.xpath("(//android.widget.TextView[@text='Home'])[2]");
	private By myprofile = By.xpath("//android.widget.TextView[@text='My Profile']");
//	----------------------------------------------------------------------------------------------------
	public void clickOnHomeOption() {
		wait.until(ExpectedConditions.elementToBeClickable(hamHome));
		driver.findElement(hamHome).click();

	}
	public void clickOnMyProfileOption() {
		wait.until(ExpectedConditions.elementToBeClickable(myprofile));
		driver.findElement(myprofile).click();

	}
//	----------------------------------------------------------------------------------------------------
	public boolean verifyAgentName() {
		 return isElementVisible(AgentName);

	}
}

