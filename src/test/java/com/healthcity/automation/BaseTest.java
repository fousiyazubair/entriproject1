package com.healthcity.automation;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class BaseTest {
	 WebDriver driver;
	@Parameters("browser")
	@BeforeClass
	
	public void initialiseBrowser(String browser)
	{
		if(browser.equalsIgnoreCase("chrome"))
		{
		driver=new ChromeDriver();
		
	}
		else if(browser.equalsIgnoreCase("firefox"))
		{
		driver=new FirefoxDriver();	
		
		}
		else if(browser.equalsIgnoreCase("edge"))
		{
				System.setProperty("webdriver.edge.driver", "C:\\Program Files\\edgedriver_win64\\msedgedriver.exe");
			driver=new EdgeDriver();
			
			
		}
		else 
		{
			throw new IllegalArgumentException("Browser not supported");
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		driver.get("https://healthcityhospital.pythonanywhere.com/");
		driver.manage().window().maximize();
		
	}
	
	
	@AfterClass
	public void quitBrowser()
	{
		driver.quit();
	}

}
