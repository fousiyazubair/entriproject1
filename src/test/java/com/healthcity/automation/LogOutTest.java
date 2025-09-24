package com.healthcity.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class LogOutTest extends MakeAppointmentTest {
	@Test(priority=9)
	public void verifyLogoutfunctionality()
	
	{
		WebElement logoutButton=driver.findElement(By.xpath("//a[@href='/logout/']"));
		logoutButton.click();
	
	}

}
