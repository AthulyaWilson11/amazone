package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utility.ExplicitWaitUtility;
import utility.PageUtility;

public class HomePage {
	
	ExplicitWaitUtility ew= new ExplicitWaitUtility();
	

	public WebDriver driver;
	
	public HomePage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this );
}
@FindBy(xpath="//span[@id='nav-link-accountList-nav-line-1']") WebElement signIn;
@FindBy(xpath="//input[@id='twotabsearchtextbox']")	WebElement searchBar;
@FindBy(xpath="//input[@id='nav-search-submit-button']")	WebElement  searchIcon;
@FindBy(xpath="//span[@class='nav-cart-icon nav-sprite']") WebElement cart;

public LoginPage clickSignIn() {
	ew.waitUntilVisibilityOfAllElements(driver, signIn);
	signIn.click();
	return new LoginPage(driver);
}	

public HomePage enterProduct(String item) {		// for search any product
	searchBar.sendKeys(item);
	return this;
}

public ProductPage clickProductSearch() {
	searchIcon.click();
	return new ProductPage(driver);
			
}

// add to cart test case

public HomePage enterProductname() {   
	ew.waitUntilVisibilityOfAllElements(driver, searchBar);
	searchBar.sendKeys("Churidar");
	return this;
}

public ProductPage clickitemSearch() {
	searchIcon.click();
	return new ProductPage(driver);			
}
	
public CartPage clickOption() {
	ew.waitUntilVisibilityOfAllElements(driver, cart);
	cart.click();
	return new CartPage(driver);
	
}
}
