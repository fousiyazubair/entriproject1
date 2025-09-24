package com.healthcity.automation;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegisterTest extends BaseTest {
@Test(priority=1)
	public void verifyRegistrationWithAllFields() throws IOException
	{
	WebElement registerButton=driver.findElement(By.xpath("//a[text()='Register Me']"));
	registerButton.click();
	
	WebElement firstName=driver.findElement(By.xpath("//input[@id='id_first_name']"));
	firstName.clear();
	firstName.sendKeys("Fousiya");
	
	WebElement secondName=driver.findElement(By.xpath("//input[@id='id_last_name']"));
	secondName.clear();
	secondName.sendKeys("Habeeb");
	
	WebElement dateOfBirth=driver.findElement(By.xpath("//input[@id='id_date_of_birth']"));
	dateOfBirth.sendKeys("01-01-1993");
	
	WebElement gender=driver.findElement(By.xpath("//select[@id='id_gender']"));
	Select genderSelect=new Select(gender);
	genderSelect.selectByIndex(1);
	
	WebElement email=driver.findElement(By.xpath("//input[@id='id_email']"));
	email.sendKeys("fousiyazubair15@gmail.com");
	
	WebElement phonenumber=driver.findElement(By.xpath("//input[@id='id_phone_number']"));
	phonenumber.sendKeys("9567810803");
	
	WebElement address=driver.findElement(By.xpath("//textarea[@id='id_address']"));
	address.sendKeys("Kayamkulam");
	
	WebElement previousHospitalHistory=driver.findElement(By.xpath("//textarea[@id='id_previous_hospital_history']"));
	previousHospitalHistory.sendKeys("Patient diagonised with cough and cold");
	
	WebElement medicalReport=driver.findElement(By.xpath("//input[@id='id_medical_report_pdf']"));
	medicalReport.sendKeys("C:\\Users\\hp\\eclipse-workspace\\com.healthcity.automation\\src\\test\\resources\\download (1).jpg");
	
	WebElement profileImage=driver.findElement(By.xpath("//input[@id='id_profile_image']"));
	profileImage.sendKeys("C:\\Users\\hp\\eclipse-workspace\\com.healthcity.automation\\src\\test\\resources\\photo1.jpg");
	
	WebElement registerNow=driver.findElement(By.xpath("//button[@type='submit']"));
	UtilityTest.takeScreenshot(driver,"C:\\Users\\hp\\eclipse-workspace\\com.healthcity.automation\\src\\test\\resources\\screenshotAppointment\\screenshot.png" );
	registerNow.click();
	
	
	Assert.assertTrue(driver.getCurrentUrl().contains("login"));
	
	System.out.println("Patient registration successfull");
	
	
	
	}
}
