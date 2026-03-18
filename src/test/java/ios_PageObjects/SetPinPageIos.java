package ios_PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.ios.IOSDriver;
import mobileAutomation.appiumtest.Basetest;

public class SetPinPageIos extends Basetest {
	
	public AppiumDriver<MobileElement> driver;

	public SetPinPageIos(IOSDriver<MobileElement> driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}
	
	private By spin1_ios = By.xpath("(//XCUIElementTypeSecureTextField)[1]");
	private By spin2_ios = By.xpath("(//XCUIElementTypeSecureTextField)[2]");
	private By spin3_ios = By.xpath("(//XCUIElementTypeSecureTextField)[3]");
	private By spin4_ios = By.xpath("(//XCUIElementTypeSecureTextField)[4]");
	private By cpin1_ios = By.xpath("(//XCUIElementTypeSecureTextField)[5]");
	private By cpin2_ios = By.xpath("(//XCUIElementTypeSecureTextField)[6]");
	private By cpin3_ios = By.xpath("(//XCUIElementTypeSecureTextField)[7]");
	private By cpin4_ios = By.xpath("(//XCUIElementTypeSecureTextField)[8]");
	private By firstiButton_ios = By.xpath("(//XCUIElementTypeImage)[2]");
	private By secoundiButton_ios = By.xpath("(//XCUIElementTypeImage)[3]");
	private By continueButton_ios = By.xpath("//XCUIElementTypeButton[@name='Continue']");
	private	By closeButton_ios = By.xpath("//XCUIElementTypeStaticText[@value=\"x\"]");
	private By TpinPageTitle_ios = By.xpath("//XCUIElementTypeStaticText[@name='Set Pin']"); 
	
	
	public void setPinAction(String pin) {
//		driver.findElement(spin1_ios).sendKeys(pin);
//		driver.findElement(spin2_ios).sendKeys(pin);
//		driver.findElement(spin3_ios).sendKeys(pin);
//		driver.findElement(spin4_ios).sendKeys(pin);
//		driver.findElement(cpin1_ios).sendKeys(pin);
//		driver.findElement(cpin2_ios).sendKeys(pin);
//		driver.findElement(cpin3_ios).sendKeys(pin);
//		driver.findElement(cpin4_ios).sendKeys(pin);
//		driver.findElement(firstiButton_ios).click();
//		driver.findElement(secoundiButton_ios).click();
		sendKeys(spin1_ios, pin);
		sendKeys(spin2_ios, pin);
		sendKeys(spin3_ios, pin);
		sendKeys(spin4_ios, pin);
		sendKeys(cpin1_ios, pin);
		sendKeys(cpin2_ios, pin);
		sendKeys(cpin3_ios, pin);
		sendKeys(cpin4_ios, pin);
		clickMe(firstiButton_ios);
		clickMe(secoundiButton_ios);
		

	}
	public void clickOnContinueButtonIos() {
		// TODO Auto-generated method stub
		//System.out.println(driver.findElement(TpinPageTitle).getText());
		//driver.findElement(continueButton_ios).click();
		clickMe(continueButton_ios);

	}
	
	public void clickOnCloseButtonIos() {
		//driver.findElement(closeButton_ios).click();
		clickMe(closeButton_ios);
	}
	public boolean verifyContinueButtonIos() {
		 return isElementVisible(continueButton_ios);

	}
	public boolean verifySetPinPagesIos() {
		 return isElementVisible(TpinPageTitle_ios);

	}
	public boolean verifyPinFieldIsEditableIos() {
		 return isElementVisible(spin1_ios);

	}
	public boolean verifyBiomatrixscreenIos() {
		 return isElementVisible(closeButton_ios);

	}

}
