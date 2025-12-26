package Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	private static Properties prop;
	
static {
	try {
		FileInputStream fis=new FileInputStream("config.properties");
		prop=new Properties();
		prop.load(fis);	
		}
	catch(Exception e) {
		e.printStackTrace();
	}
}
	public static String getProperties(String key) {
		return prop.getProperty(key);
	}

}
