package utility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWaitUtility {

	public static int EXPLICITWAIT= 5;
	
	// Element To Be Clickable
		public void waitUntilElementToBeClickable(WebDriver driver, WebElement element) {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT)); //time assigned into a variable
			
			wait.until(ExpectedConditions.elementToBeClickable(element));
		}
		
		//Alert Is Present
		public void waitUntilAlertIsPresent(WebDriver driver, WebElement element) {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT)); //time assigned into a variable
			
			wait.until(ExpectedConditions.alertIsPresent());
		}
		
		//Visibility Of All Elements
		public void waitUntilVisibilityOfAllElements(WebDriver driver, WebElement element) {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT)); //time assigned into a variable
			
			wait.until(ExpectedConditions.visibilityOfAllElements(element));
		}
		
		//Element To Be Selected
		public void waitUntilElementToBeSelected(WebDriver driver, WebElement element) {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT)); //time assigned into a variable
			
			wait.until(ExpectedConditions.elementToBeSelected(element));
		}
		
		//Frame To BeAvailable And Switch To It
		public void waitUntilFrameToBeAvailableAndSwitchToIt(WebDriver driver, WebElement element) {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT)); //time assigned into a variable
			
			wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(element));
		}
		
		// linvisibility Of
		public void waitIUntillinvisibilityOf(WebDriver driver, WebElement element) {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT)); //time assigned into a variable
			
			wait.until(ExpectedConditions.invisibilityOf(element));
		}
}
