package utility;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class PageUtility {
	// Select class- dropdown
		public void selectDropDownWithValue(WebElement element, String value) {
			Select object=new Select(element);
			object.selectByValue(value);
		}
		
		public void selectDropDownWithIndex(WebElement element, int value) {
			Select object=new Select(element);
			object.selectByIndex(value);
		}
		
		public void selectDropDownVisibleText(WebElement element, String value) {
			Select object=new Select(element);
			object.selectByVisibleText(value);
		}
		
		// java script executor- click, scroll
		public void javaScriptExecutorClick( WebDriver driver, WebElement element ) {
			
			JavascriptExecutor js= (JavascriptExecutor)driver;
			js.executeScript("arguments[0].click()", element);
			
		}
		
		public void javaScriptExecutorScrollByPixal(WebDriver driver) {
			JavascriptExecutor js= (JavascriptExecutor)driver;
			js.executeScript("window.scrollBy(0,730)", "");
		}
}
