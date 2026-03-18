package mobileAutomation.appiumpageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import mobileAutomation.appiumtest.Basetest;

public class DashboardPage extends Basetest {
	
	public AppiumDriver<MobileElement> driver;

	public DashboardPage(AppiumDriver<MobileElement> driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}

	private By dashboardHeader = By.id("com.ipru.iciciprulife.advisor.release:id/toolbar_title");
	private By hamburgerOption = By.xpath("//android.widget.ImageButton[@content-desc='Navigate up']");
	
//	--------------------------------------------------------------------------------------------------
	
	public void clickOnHamburger() {
		driver.findElement(hamburgerOption).click();
		

	}
	

	
//	------------------------------------------------------------------------------------------------------
	public boolean verifyDashboardPage() {
		 return isElementVisible(dashboardHeader);

	}
	

}
