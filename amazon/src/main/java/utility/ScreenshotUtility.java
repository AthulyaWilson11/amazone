package utility;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtility {

	public void getScreenshot(WebDriver driver, String failedTestCase) throws IOException {  //parameterized method  and passed driver and a variable , variable to store method name of failed test case 

		TakesScreenshot scrShot = (TakesScreenshot) driver;  // TakesScreenshot is a interface capture screenshot
	
		File screenShot = scrShot.getScreenshotAs(OutputType.FILE); // screenShot- file  to store screenshot

		String timeStamp = new SimpleDateFormat("dd_MM_yyyy_hh_mm_ss").format(new Date()); // current date and time with second and will store in variable 

		File f1 = new File(System.getProperty("user.dir") + "//OutputScreenShot");// create file folder in directory
		if (!f1.exists()) {

		f1.mkdirs();
		}
		String destination = System.getProperty("user.dir") + "//OutputScreenShot//" + failedTestCase + timeStamp
		+ ".png";
		
		File finalDestination = new File(destination);
		FileHandler.copy(screenShot, finalDestination);
		}
}
