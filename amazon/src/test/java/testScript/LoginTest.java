package testScript;

import java.io.IOException;
import java.util.Scanner;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.Base;
import pages.HomePage;
import pages.LoginPage;
import utility.ExcelUtility;
import utility.RandomDataUtility;

// flaky

public class LoginTest extends Base{
	
	LoginPage lp;
	
@Test(groups= {"regression"})
	public void verifyWhetherTheUserIsAbleToLoginUsingRegisteredMobileNumberOrEmailId() throws IOException  { 
	
	HomePage hp= new HomePage(driver);	// object for home page class
	
		lp= hp.clickSignIn();			//chaning
			
	    ExcelUtility eu=new ExcelUtility();
		
		String userName= eu.readStringData(	1, 1, "LoginPage");
			
		lp.enterData().clickContinue();
		
		//assertion
		
		boolean expected= lp.buttonisDisplayed();
		Assert.assertTrue(expected, "failed");
		
				/* lp.enterOTP(); */
		   
	}
@Test
public void verifyWhetherTheUserIsAbleToLoginUsingUnRegisteredMobileNumberOrEmailId() {
	
	HomePage hp= new HomePage(driver);
	lp= hp.clickSignIn();
	
	RandomDataUtility rd= new RandomDataUtility();  // for random email
	String useremail =rd.randomEmailid();
	
	lp.enterEmail(useremail).clickContinue();
	
	//assertion
	boolean display= lp.displayProceedToCreat();
	Assert.assertTrue(display, "failed to recoganise new number");
	
}
@Test
public void verifyWhetherTheUserIsAbleToLoginWithEmptyFieldForEmailOrNumber() {
	
	HomePage hp= new HomePage(driver);
	lp= hp.clickSignIn().clickContinue();
	
	//assertion
	boolean message= lp.displayError();
	Assert.assertTrue(message, "failed to recoganise empty space");
	
}
@Test (groups= {"regression"})
public void verifyWhetherTheUserIsAbleToLoginWithInvalidEmail() {
	
	HomePage hp= new HomePage(driver);
	lp= hp.clickSignIn().enterInvalidEmail().clickContinue();
	
	//assertion
	boolean invalid= lp.isInvaidIDdisplay();
	Assert.assertTrue(invalid, "failed to recoganise empty space");
	
}

}
 