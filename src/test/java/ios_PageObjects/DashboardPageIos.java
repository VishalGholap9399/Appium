package ios_PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.appium.java_client.MobileElement;
import io.appium.java_client.ios.IOSDriver;
import mobileAutomation.appiumtest.Basetest;

public class DashboardPageIos extends Basetest {
	
	public IOSDriver<MobileElement> driver;

	public DashboardPageIos(IOSDriver<MobileElement> driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}

	private By dashboardHeader_ios = By.xpath("//XCUIElementTypeStaticText[@name='IPRU EDGE']");
	private By hamburgerOption_ios = By.xpath("(//XCUIElementTypeButton)[1]");
	
//	--------------------------------------------------------------------------------------------------
	
	public void clickOnHamburgerIos() {
		driver.findElement(hamburgerOption_ios).click();
		

	}
	

	
//	------------------------------------------------------------------------------------------------------
	public boolean verifyDashboardPageIos() {
		 return isElementVisible(dashboardHeader_ios);

	}
	

}
