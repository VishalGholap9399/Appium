package ios_PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.ios.IOSDriver;
import mobileAutomation.appiumtest.Basetest;

public class LoginPageIos extends Basetest {

	public IOSDriver<MobileElement> driver;

	public LoginPageIos(IOSDriver<MobileElement> driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}

	private By agentCodeField_ios = By.xpath("//XCUIElementTypeTextField");
	private By agentPaswoardField_ios = By.xpath("//XCUIElementTypeSecureTextField");
	private By submitButton_ios = By.xpath("//XCUIElementTypeButton[@name='Submit']");
	private By agentCodeErrormasg_ios = By.xpath("//XCUIElementTypeStaticText[@name='Please enter agent code']");
	private By passwordErrormasg_ios = By.xpath("//XCUIElementTypeStaticText[@name='Please enter Password']");

	
	
	public void loginActionIos(String agentCode, String agentPassword) {
		//driver.findElement(agentCodeField_ios).sendKeys(agentCode);
		sendKeys(agentCodeField_ios, agentCode);
		//driver.findElement(agentPaswoardField_ios).sendKeys(agentPassword);
		sendKeys(agentPaswoardField_ios, agentPassword);
	}

	public void enterAgentCodeIos(String agentCode) {
		//driver.findElement(agentCodeField_ios).sendKeys(agentCode);
		sendKeys(agentCodeField_ios, agentCode);
	}

	public void enterPasswordIos(String agentPassword) {
		//driver.findElement(agentPaswoardField_ios).sendKeys(agentPassword);
		sendKeys(agentPaswoardField_ios, agentPassword);
	}

	public void clickOnSubmitButtonIos() {
		//driver.findElement(submitButton_ios).click();
		clickMe(submitButton_ios);
	}

	public boolean verifyAgentTextFieldIos() {
		return isElementVisible(agentCodeField_ios);

	}

	public boolean verifyPasswordFieldIos() {
		return isElementVisible(agentPaswoardField_ios);

	}

	public boolean verifySubmitButtonIos() {
		return isElementVisible(submitButton_ios);

	}
	public boolean verifyAgentErrorMsgIos() {
		return isElementVisible(agentCodeErrormasg_ios);

	}
	public boolean verifyPasswordErrorMsgIos() {
		return isElementVisible(passwordErrormasg_ios);

	}

}
