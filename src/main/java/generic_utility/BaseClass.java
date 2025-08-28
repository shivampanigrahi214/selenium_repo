package generic_utility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import boject_repository.HomePage;
import boject_repository.LoginPage;



public class BaseClass {
	
	public static WebDriver driver;
	public WebDriverUtility wUtility=new WebDriverUtility();
	public FileUtility fUtility=new FileUtility();
	
	@BeforeClass
	public void openBrowser() throws IOException {
		driver=new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get(fUtility.getDataFromProperty("url"));
	}
	
	@BeforeMethod
	public void login() throws IOException {
		String name=fUtility.getDataFromProperty("userName");
		String password=fUtility.getDataFromProperty("password");
		LoginPage login=new LoginPage(driver);
		login.performLogin(name, password);	
	}
	
	@AfterMethod
	public void logOut() {
		/*HomePage hp=new HomePage(driver);
		WebElement ele = hp.getLogout();
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(ele));
		ele.click();*/
	}
	
	@AfterClass
	public void closeBrowser() {
		driver.quit();
	}
	
	@AfterSuite
	public void reporteBckup() {
		
	}


}
