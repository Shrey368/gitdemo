package selenium;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class basetest {

	public void initialize() throws IOException {
		Properties prop=new Properties();
		FileInputStream ba=new FileInputStream("/selenium/src/test/java/selenium/basetest.java");
		prop.load(ba);
		WebDriver driver=new ChromeDriver();
		String browser=prop.getProperty("chrome");
	}

}
