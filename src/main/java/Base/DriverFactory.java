package Base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import Utilities.configReader; 

public class DriverFactory {
	 private static WebDriver driver;

	    public static WebDriver getDriver() {

	        if (driver == null) {

	            String browser = configReader.getProperty("browser");

	            switch(browser){

	            case "chrome": driver= new ChromeDriver(); break;
	            
	            case "edge":driver= new EdgeDriver();break;

	            case "firefox":driver= new FirefoxDriver();break;

	            }
	            driver.manage().window().maximize();

	            driver.manage().timeouts().implicitlyWait(
	                    Duration.ofSeconds(
	                            Long.parseLong(
	                                    configReader.getProperty("implicitWait"))));

	            driver.get(configReader.getProperty("url"));
	        }

	        return driver;
	    }

	    public static void quitDriver() {

	        if (driver != null) {

	            driver.quit();

	            driver = null;
	        }
	    }
	}

