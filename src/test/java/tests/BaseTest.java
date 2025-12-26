package tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import Utils.ConfigReader;
import Utils.ExcelUtils;
import io.github.bonigarcia.wdm.WebDriverManager;



public class BaseTest {
	
	protected WebDriver driver;
	
	@Parameters("browser")
	@BeforeMethod
	public  void setDriver(@Optional("chrome") String browser,ITestContext context) {
		
		// ExcelUtils.loadExcel("testdata.xlsx", "Login");
		
		if(browser.equalsIgnoreCase("chrome")) {
			driver=WebDriverManager.chromedriver().create();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			driver=WebDriverManager.edgedriver().create();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(ConfigReader.getProperties("url"));
		context.setAttribute("driver", driver);
		
	}

	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
}
