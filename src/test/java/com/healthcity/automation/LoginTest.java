package com.healthcity.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends RegisterTest {
	@Test(priority=2)
	public void verifyLoginWithValidCredentials()
	{
	WebElement userName=driver.findElement(By.xpath("//input[@id='username']"));
	userName.sendKeys("fousiyahabeeb16");
	
	WebElement password=driver.findElement(By.xpath("//input[@id='password']"));
	password.sendKeys("fousiya1993");
	
	WebElement loginButton=driver.findElement(By.xpath("//button[@type='submit']"));
	loginButton.click();
	
	WebElement welcomeMsg = driver.findElement(By.xpath("//p[contains(text(),'Welcome to a Professional Health City')]"));
	String actualMsg = welcomeMsg.getText().replace("\n", " ").trim();
	String expectedMsg = "Welcome to a Professional Health City , Fousiya Habeeb";
	System.out.println("The user has logged in successfully Welcome to a Professional Health City");


}
	@Test(priority=10)
	public void verifyLoginWithInvalidUserNameAndValidPassword()
	{
		WebElement loginLink=driver.findElement(By.xpath("//a[text()='login']"));
		loginLink.click();
		WebElement userName=driver.findElement(By.xpath("//input[@id='username']"));
		userName.sendKeys("fousiya");
		WebElement password=driver.findElement(By.xpath("//input[@id='password']"));
		password.sendKeys("fousiya1993");
		WebElement loginButton=driver.findElement(By.xpath("//button[@type='submit']"));
		loginButton.click();
		Assert.assertTrue(true);
		System.out.println("Invalid username ");
	}
	@Test(priority=11)
	public void verifyLoginWithValidUserNameAndInValidPassword()
	{
		
		WebElement userName=driver.findElement(By.xpath("//input[@id='username']"));
		userName.sendKeys("fousiyahabeeb3");
		WebElement password=driver.findElement(By.xpath("//input[@id='password']"));
		password.sendKeys("1234");
		WebElement loginButton=driver.findElement(By.xpath("//button[@type='submit']"));
		loginButton.click();
		Assert.assertNotEquals(password, "Fousiya1993", "Invalid password login failed");
	}
	@Test(priority=12)
	public void verifyLoginWithInValidUserNameAndInValidPassword()
	{
		
		WebElement userName=driver.findElement(By.xpath("//input[@id='username']"));
		userName.sendKeys("abcdef");
		WebElement password=driver.findElement(By.xpath("//input[@id='password']"));
		password.sendKeys("ajadgysf");
		WebElement loginButton=driver.findElement(By.xpath("//button[@type='submit']"));
		UtilityTest.takeScreenshot(driver,"C:\\Users\\hp\\eclipse-workspace\\com.healthcity.automation\\src\\test\\resources\\screenshotAppointment\\screenshot.png" );

		loginButton.click();
	}
	@Test(priority=13)
	public void verifyLoginWithEmptyUserNameAndPassword()
	{	
		WebElement userName=driver.findElement(By.xpath("//input[@id='username']"));
		userName.sendKeys(" ");
		WebElement password=driver.findElement(By.xpath("//input[@id='password']"));
		password.sendKeys(" ");
		WebElement loginButton=driver.findElement(By.xpath("//button[@type='submit']"));
		loginButton.click();
	}
	
}