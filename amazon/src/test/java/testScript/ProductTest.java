package testScript;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.Base;
import pages.HomePage;
import pages.ProductPage;
import utility.PageUtility;
import utility.RandomDataUtility;

public class ProductTest extends Base {
	
	ProductPage po;
	
	
	@Test
	public void verifyWhetherTheUserIsAbleToAddProductToCart() {
		HomePage hp= new HomePage(driver);
		
		hp.enterProductname();
		po= hp.clickitemSearch();
		
		/*PageUtility pu= new PageUtility();
		pu.javaScriptExecutorScrollByPixal(driver);*/
		
		po.clickaddtocart();
		po.clickagainaddtocart();
		
		boolean win= po.iswindowdisplayed();
		Assert.assertTrue(win, "unable to add");
		
	}

}
