package mobileAutomation.appiumpageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import mobileAutomation.appiumtest.Basetest;

public class SetPinPage extends Basetest {
	
	public AppiumDriver<MobileElement> driver;

	public SetPinPage(AppiumDriver<MobileElement> driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}
	
	private By spin1 = By.id("com.ipru.iciciprulife.advisor.release:id/et_set_pin_one");
	private By spin2 = By.id("com.ipru.iciciprulife.advisor.release:id/et_set_pin_two");
	private By spin3 = By.id("com.ipru.iciciprulife.advisor.release:id/et_set_pin_three");
	private By spin4 = By.id("com.ipru.iciciprulife.advisor.release:id/et_set_pin_four");
	private By cpin1 = By.id("com.ipru.iciciprulife.advisor.release:id/et_confirm_pin_one");
	private By cpin2 = By.id("com.ipru.iciciprulife.advisor.release:id/et_confirm_pin_two");
	private By cpin3 = By.id("com.ipru.iciciprulife.advisor.release:id/et_confirm_pin_three");
	private By cpin4 = By.id("com.ipru.iciciprulife.advisor.release:id/et_confirm_pin_four");
	private By firstiButton = By.xpath("(//android.widget.RelativeLayout)[1]");
	private By secoundiButton = By.xpath("(//android.widget.RelativeLayout)[2]");
	private By continueButton = By.id("com.ipru.iciciprulife.advisor.release:id/actLoginPin_btnContinue");
	private	By closeButton = By.id("cccom.ipru.iciciprulife.advisor.release:id/iv_close");
	private By TpinPageTitle = By.xpath("//android.widget.TextView[@text=\"Set Pin\"]"); 
	
	
	public void setPinAction(String pin) {
		driver.findElement(spin1).sendKeys(pin);
		driver.findElement(spin2).sendKeys(pin);
		driver.findElement(spin3).sendKeys(pin);
		driver.findElement(spin4).sendKeys(pin);
		driver.findElement(firstiButton).click();
		driver.findElement(cpin1).sendKeys(pin);
		driver.findElement(cpin2).sendKeys(pin);
		driver.findElement(cpin3).sendKeys(pin);
		driver.findElement(cpin4).sendKeys(pin);
		driver.findElement(secoundiButton).click();

	}
	public void clickOnContinueButton() {
		// TODO Auto-generated method stub
//		System.out.println(driver.findElement(TpinPageTitle).getText());
		driver.findElement(continueButton).click();
	

	}
	public boolean verifyContinueButton() {
		 return isElementVisible(continueButton);

	}
	public boolean verifySetPinPage() {
		 return isElementVisible(TpinPageTitle);

	}
	public boolean verifyPinFieldIsEditable() {
		 return isElementVisible(spin1);

	}
	public boolean verifyBiomatrixscreen() {
		 return isElementVisible(closeButton);

	}

}
