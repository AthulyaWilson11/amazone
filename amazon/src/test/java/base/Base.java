package base;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import constants.Constant;
import utility.ScreenshotUtility;

public class Base {
	Properties prop;
	FileInputStream file;
	
public WebDriver driver;

@BeforeMethod (alwaysRun=true)
public void initializeBrowser() throws IOException {  
	
	prop= new Properties();
	file= new FileInputStream (Constant.CONFIG_FILE);
	
	prop.load(file);
	
		driver= new ChromeDriver(); 
		driver.get(prop.getProperty("APPURL"));
		//driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
	}

@AfterMethod (alwaysRun=true)
public void driverQuit(ITestResult iTestResult) throws IOException {

	if (iTestResult.getStatus() == ITestResult.FAILURE) {

	ScreenshotUtility screenShot = new ScreenshotUtility(); //object created for ScreenshotUtility class in utilities
	
	screenShot.getScreenshot(driver, iTestResult.getName()); // method in ScreenshotUtility
	}
	//driver.quit();

	}
}
