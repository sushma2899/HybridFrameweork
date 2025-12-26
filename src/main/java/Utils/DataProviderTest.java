package Utils;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderTest{

	
	@DataProvider(name="logindata")
	public Object[][] loginInfo(){
		return new Object[][] {
				{"Admin","admin123"},
				{"Admin","admin123"}
		};
	}
}

