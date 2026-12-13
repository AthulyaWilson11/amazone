package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utility.ExplicitWaitUtility;
import utility.PageUtility;

public class ProductPage {
	
	ExplicitWaitUtility ew= new ExplicitWaitUtility();
	PageUtility pu= new PageUtility();

	public WebDriver driver;
	
	public ProductPage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this );
}
@FindBy(xpath="//span[@class='a-dropdown-label']") WebElement sortElement; //assertion for search
@FindBy(xpath="//button[@id='a-autoid-4-announce']") WebElement addtocart;
@FindBy(xpath="//div[@id='a-popover-content-2']") WebElement confirmwindow;
@FindBy(xpath="//button[contains(text(),'Add to cart')]") WebElement adcart;

public boolean isSortDisplayed() {
	return sortElement.isDisplayed();
}

public ProductPage clickaddtocart() {
	addtocart.click();
	return this;
}

public ProductPage clickagainaddtocart() {
	ew.waitUntilVisibilityOfAllElements(driver, adcart);
	pu.javaScriptExecutorClick(driver, adcart);
	//adcart.click();
	return this;
}

public boolean iswindowdisplayed() {
	return confirmwindow.isDisplayed();
}

}
