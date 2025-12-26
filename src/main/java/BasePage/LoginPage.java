package BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	WebDriver driver;
	
	private By userName=By.xpath("//input[@name='username']");
	private By password=By.xpath("//input[@name='password']");
	private By login=By.xpath("//button[@type='submit']");
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		
	}
	
	public void loginPage(String username,String Password) {
		driver.findElement(userName).sendKeys(username);
		driver.findElement(password).sendKeys(Password);
		driver.findElement(login).click();
	}
	
	
	
}
