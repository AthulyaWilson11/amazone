package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class CheckOutPage {
public WebDriver driver;
	
	public CheckOutPage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this );
}
}
