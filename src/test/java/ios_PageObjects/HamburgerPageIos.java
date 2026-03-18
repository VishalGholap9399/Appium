package ios_PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.ios.IOSDriver;
import mobileAutomation.appiumtest.Basetest;

public class HamburgerPageIos extends Basetest{


	public IOSDriver<MobileElement> driver;

	public HamburgerPageIos(IOSDriver<MobileElement> driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}

	private By AgentName_ios = By.xpath("(//XCUIElementTypeStaticText[@name='AGENT COMPANY MUMBAI'])[1]");
	private By hamHome_ios = By.xpath("//*[@name='Home' and ./following-sibling::*[@type='XCUIElementTypeOther']]");
	private By myprofile_ios = By.xpath("//XCUIElementTypeStaticText[@name='My Profile']");
//	----------------------------------------------------------------------------------------------------
	public void clickOnHomeOptionIos() {
		wait.until(ExpectedConditions.elementToBeClickable(hamHome_ios));
		driver.findElement(hamHome_ios).click();

	}
	public void clickOnMyProfileOptionIos() {
		wait.until(ExpectedConditions.elementToBeClickable(myprofile_ios));
		driver.findElement(myprofile_ios).click();

	}
//	----------------------------------------------------------------------------------------------------
	public boolean verifyAgentNameIos() {
		 return isElementVisible(AgentName_ios);

	}
}

