package mobileAutomation.appiumpageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import mobileAutomation.appiumtest.Basetest;

public class LoginPage extends Basetest {

	public AppiumDriver<MobileElement> driver;

	public LoginPage(AppiumDriver<MobileElement> driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}

	private By agentCodeField = By.id("com.ipru.iciciprulife.advisor.release:id/edt_agent_code");
	private By agentPaswoardField = By.id("com.ipru.iciciprulife.advisor.release:id/edt_password");
	private By submitButton = By.id("com.ipru.iciciprulife.advisor.release:id/btn_submit");
	private By agentCodeErrormasg = By.xpath("//android.widget.TextView[@Text='Please enter agent code']");
	private By passwordErrormasg = By.xpath("//android.widget.TextView[@Text='Please enter password']");

	
	
	public void loginAction(String agentCode, String agentPassword) {
		driver.findElement(agentCodeField).sendKeys(agentCode);
		driver.findElement(agentPaswoardField).sendKeys(agentPassword);

	}

	public void enterAgentCode(String agentCode) {
		driver.findElement(agentCodeField).sendKeys(agentCode);

	}

	public void enterPassword(String agentPassword) {
		driver.findElement(agentPaswoardField).sendKeys(agentPassword);

	}

	public void clickOnSubmitButton() {
		driver.findElement(submitButton).click();

	}

	public boolean verifyAgentTextField() {
		return isElementVisible(agentCodeField);

	}

	public boolean verifyPasswordField() {
		return isElementVisible(agentPaswoardField);

	}

	public boolean verifySubmitButton() {
		return isElementVisible(submitButton);

	}
	public boolean verifyAgentErrorMsg() {
		return isElementVisible(agentCodeErrormasg);

	}
	public boolean verifyPasswordErrorMsg() {
		return isElementVisible(passwordErrormasg);

	}

}
