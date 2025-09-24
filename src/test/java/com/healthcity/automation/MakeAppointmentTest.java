package com.healthcity.automation;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MakeAppointmentTest extends LoginTest {
	@Test(priority=3)
	public void verifyMakingAppointmentWithDoctors() throws InterruptedException
	{
		WebElement makeAppointmentLink=UtilityTest.waitForClickable(driver,By.xpath("//a[@href='#appointment']"));
		makeAppointmentLink.click();
		WebElement selectDoctorDrpDown=UtilityTest.waitForVisible(driver, By.xpath("//select[@id='doctor']"));
		Select selectobj=new Select(selectDoctorDrpDown);
		selectobj.selectByIndex(1);
		WebElement makeAppointmentLink1=UtilityTest.waitForClickable(driver,By.xpath("//a[@href='#appointment']"));
		makeAppointmentLink1.click();
		WebElement dateOfBooking=UtilityTest.waitForVisible(driver, By.xpath("//input[@name='appointment_date']"));
		dateOfBooking.sendKeys("05-09-2025");
		WebElement getSlotButton=UtilityTest.waitForClickable(driver, By.xpath("//button[@name='get_slots']"));
		getSlotButton.click();
		WebElement makeAppointmentLink2=UtilityTest.waitForClickable(driver,By.xpath("//a[@href='#appointment']"));
		makeAppointmentLink2.click();
		WebElement selectSlot = UtilityTest.waitForVisible(driver, By.xpath("//select[@name='slot_time']"));
	    Select slots = new Select(selectSlot);
	    List<WebElement> options = slots.getOptions();
        Random random = new Random();
        int randomIndex = 1 + random.nextInt(options.size() ); // skip index 0
        slots.selectByIndex(randomIndex);
        WebElement makeAppointmentLink3=UtilityTest.waitForClickable(driver,By.xpath("//a[@href='#appointment']"));
		makeAppointmentLink3.click();
		Thread.sleep(2000);
		WebElement bookAppointment=UtilityTest.waitForClickable(driver, By.xpath("//button[@id='cf-submit']"));
		bookAppointment.click();
		 WebElement makeAppointmentLink4=UtilityTest.waitForClickable(driver,By.xpath("//a[@href='#appointment']"));
		makeAppointmentLink4.click();
		Thread.sleep(1000);
		UtilityTest.takeScreenshot(driver, "C:\\Users\\hp\\eclipse-workspace\\com.healthcity.automation\\src\\test\\resources\\screenshot1.png" ); 
		
		WebElement appointmentDetails = driver.findElement(By.xpath("//h3[contains(text(),'Your Upcoming Appointments')]"));
		String msgTextinappointmentDetails = appointmentDetails.getText();
		Assert.assertTrue(msgTextinappointmentDetails.contains("Your Upcoming Appointments"));
		System.out.println("Appointment taken for the Dr");

		
	}
	@Test(priority=4)
	public void verifyAboutUsLink()
	{
		WebElement aboutUsLink=UtilityTest.waitForVisible(driver, By.xpath("//a[text()='About Us']"));
		aboutUsLink.click();
		 Assert.assertFalse(driver.getCurrentUrl().toLowerCase().contains("about"),
		            "URL does not indicate About page: " + driver.getCurrentUrl());
	}
	@Test(priority=5)
	public void verifyDoctorsLink()
	{
		WebElement doctorsLink=UtilityTest.waitForVisible(driver, By.xpath("//a[text()='Doctors']"));
		doctorsLink.click();
		WebElement doctorslist=UtilityTest.waitForVisible(driver, By.xpath("//a[text()='Doctors']"));
		Assert.assertTrue(doctorslist.isDisplayed(),"Doctors list should be visible after clicking the link");
	}
	@Test(priority=6)
	public void verifyNewsLink()
	{
		WebElement newsLink=UtilityTest.waitForVisible(driver, By.xpath("//a[text()='News']"));
		newsLink.click();
		WebElement latestnews=UtilityTest.waitForVisible(driver, By.xpath("//h2[text()='Latest News']"));
		Assert.assertTrue(latestnews.isDisplayed(), "News section should be visible after clicking the link");
		
	}
	@Test(priority=7)
	public void verifyContactLink()

{
		WebElement contactLink=UtilityTest.waitForVisible(driver, By.xpath("//a[text()='Contact']"));
		contactLink.click();
		
				}
	@Test(priority=8)
	public void verifyCareerLink()
	{
		WebElement careerLink=UtilityTest.waitForVisible(driver, By.xpath("//a[@href='/careers/']"));
		careerLink.click();
		driver.navigate().back();
	}
}