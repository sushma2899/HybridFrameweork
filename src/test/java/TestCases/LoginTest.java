package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import BasePage.LoginPage;
import Utils.DataProviderTest;
import Utils.ExcelUtils;
import Utils.RetryAnalyzer;
import tests.BaseTest;

public class LoginTest extends BaseTest {
	
	
	
	@Test
	
	public void verifyLogin() {
		LoginPage login=new LoginPage(driver);
		
		//String path = System.getProperty("user.dir") + "\\testdata.xlsx";
		  ExcelUtils.loadExcel("C:\\Users\\windows\\Downloads\\testdata.xlsx", "Login");
		String username=ExcelUtils.getCellData(1, 0);
		String password=ExcelUtils.getCellData(1, 1);
		
		login.loginPage(username, password);
		
		Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"),"login failed");
		
	}

}
