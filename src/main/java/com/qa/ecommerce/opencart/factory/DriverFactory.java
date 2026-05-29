package com.qa.ecommerce.opencart.factory;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import com.qa.ecommerce.opencart.exception.BrowserException;

public class DriverFactory {

	WebDriver driver;
	Properties prop;

	public static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<WebDriver>();

	public WebDriver initDriver(Properties prop) {
		String browserName = prop.getProperty("browser");
		System.out.println("Browser Name is: " + browserName);

		OptionManager op = new OptionManager(prop);
		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			tlDriver.set(new ChromeDriver(op.getChromeOption()));
//			driver = new ChromeDriver(op.getChromeOption());
//			driver = new ChromeDriver();
			break;

		case "firefox":
			tlDriver.set(new FirefoxDriver(op.getFirefoxOption()));
//			driver = new FirefoxDriver(op.getFirefoxOption());
//			driver = new FirefoxDriver();
			break;

		case "edge":
			tlDriver.set(new EdgeDriver(op.getEdgeOption()));
//			driver = new EdgeDriver(op.getEdgeOption());
//			driver = new EdgeDriver();
			break;

		case "safari":
			driver = new SafariDriver();
			break;

		default:
			throw new BrowserException("=====INVALID BROWSER=====");
		}

		getDriver().get(prop.getProperty("url"));
		getDriver().manage().window().maximize();
		getDriver().manage().deleteAllCookies();
		return driver;
	}

	public static WebDriver getDriver() {
		return tlDriver.get();
	}

	public static File getScreenshot() {
		File srcfile = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE);
		return srcfile;
	}

	public Properties initProp() {
		prop = new Properties();
		FileInputStream ip = null;
		String envName = System.getProperty("env");

		try {

			if (envName == null) {
				ip = new FileInputStream("./src/test/resources/config/sit.config.properties");
			} else {
				switch (envName.toLowerCase().trim()) {
				case "sit":
					ip = new FileInputStream("./src/test/resources/config/sit.config.properties");
					break;
				case "uat":
					ip = new FileInputStream("./src/test/resources/config/uat.config.properties");
					break;

				case "production":
					ip = new FileInputStream("./src/test/resources/config/productipn.config.properties");
					break;

				default:
					throw new BrowserException("=====INVALID ENVIRONMENT=====");
				}
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		try {
			prop.load(ip);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return prop;
	}

}
