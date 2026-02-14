package base;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.WebDriver;

public class Base {

public static WebDriver driver;
	
	public String getUrl() throws Exception{
		Properties prop = new Properties();
		prop.load(new FileInputStream("C:\\Users\\Nikhita.Choudhury\\eclipse-workspace\\MyCucumberProject\\src\\main\\java\\base\\data.properties"));
		return prop.getProperty("url");
	}
}
