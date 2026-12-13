package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utility.ExplicitWaitUtility;

public class LoginPage {
	
	ExplicitWaitUtility ew= new ExplicitWaitUtility();
	public WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this );
}
	// test case 1
@FindBy(xpath="//input[@id='ap_email_login']") WebElement dataColum;
@FindBy(xpath="//input[@type='submit']") WebElement continueButton;
@FindBy(xpath="//input[@id='cvf-input-code']") WebElement otps;
@FindBy(xpath="//input[@aria-describedby='legalTextRow']") WebElement createButton;
@FindBy(xpath="//i[@aria-label='Amazon']") WebElement assertions;   //assertion	test case 1
@FindBy(xpath="//input[@type='submit']") WebElement proceedToCreat;  //assertion test case 2
@FindBy(xpath="//div[contains(text(),'Enter your mobile number or email')]") WebElement errormessage; //assertion test case 3
@FindBy(xpath="//div[contains(text(),'Invalid email address')]") WebElement invalidmessage; //assertion test case 3

public LoginPage enterData() {
	ew.waitUntilVisibilityOfAllElements(driver, dataColum);
	dataColum.sendKeys("7904613249");
		return this;
}
public LoginPage clickContinue() {
	continueButton.click();
	return this;
}

public LoginPage enterOTP() {
	otps.click();
	return this;
}
public LoginPage clickCreate() {
	createButton.click();
	return this;
}
// assertion 
public boolean buttonisDisplayed () {
	return assertions.isDisplayed();
}

//  test case 2

public LoginPage enterEmail(String useremail) {
	ew.waitUntilVisibilityOfAllElements(driver, dataColum);
	dataColum.sendKeys(useremail);
		return this;
}
// assertion
public boolean displayProceedToCreat() {
	ew.waitUntilVisibilityOfAllElements(driver, proceedToCreat);
   return proceedToCreat.isDisplayed();
}

//assertion test case 3
public boolean displayError() {
	ew.waitUntilVisibilityOfAllElements(driver, errormessage);
	return errormessage.isDisplayed();
}

//test case 4
public LoginPage enterInvalidEmail() {
	ew.waitUntilVisibilityOfAllElements(driver, dataColum);
	dataColum.sendKeys("anu#gmail");
		return this;
}

public boolean isInvaidIDdisplay() {
	ew.waitUntilVisibilityOfAllElements(driver, invalidmessage);
	return invalidmessage.isDisplayed();
}


}
