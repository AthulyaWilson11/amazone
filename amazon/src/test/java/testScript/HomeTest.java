package testScript;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.Base;
import pages.HomePage;
import pages.ProductPage;
import utility.RandomDataUtility;

public class HomeTest extends Base {
	
	ProductPage pp;
@Test(groups= {"regression"})
	public void verifyWhetherTheUseIsAbleToSearchAProduct() {
		
	HomePage hp= new HomePage(driver);
	
	RandomDataUtility rd= new RandomDataUtility(); // random product name used
	String item= rd.randomProduct();
	
	hp.enterProduct(item);
	pp= hp.clickProductSearch();
	
	//assertion
	boolean sortoption= pp.isSortDisplayed();
	Assert.assertTrue(sortoption, "not redirected to product page");
	
	}
}