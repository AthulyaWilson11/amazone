package testScript;

import org.testng.annotations.Test;

import base.Base;
import pages.CartPage;
import pages.HomePage;


public class CheckOutTest extends Base{

	CartPage cp;
@Test(groups= {"regression"})
public void verifyWhetherUserIsAbleToCheckOut() {
		HomePage ho=new HomePage(driver);
		cp= ho.clickOption();
	}
}
