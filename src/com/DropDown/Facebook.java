package com.DropDown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Facebook {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		driver.get("https://www.facebook.com/");

		driver.findElement(By.xpath("//a[text()='Create new account']")).click();

		driver.findElement(By.name("firstname")).sendKeys("Shanmugam");

		driver.findElement(By.name("lastname")).sendKeys("Yuvaraj");

		WebElement dropdown = driver.findElement(By.id("day"));

		Select s = new Select(dropdown);

		if (s.isMultiple()) {
			System.out.println("This is single date");
		} else {
			System.out.println("This is multiple date's");
		}

		s.selectByIndex(0);
		s.selectByVisibleText("25");
		s.selectByValue("13");

		WebElement month = driver.findElement(By.id("month"));

		Select s1 = new Select(month);
		if (s1.isMultiple()) {
			System.out.println("This is single month");
		} else {
			System.out.println("This is Multiple Months");
		}

		s1.selectByIndex(7);
		s1.selectByVisibleText("Aug");
		s1.selectByValue("5");

		WebElement year = driver.findElement(By.id("year"));

		Select s2 = new Select(year);

		if (s2.isMultiple()) {
			System.out.println("This is single year");
		} else {
			System.out.println("This is Multiple year");
		}

		s2.selectByIndex(0);
		s2.selectByVisibleText("1991");
		s2.selectByValue("1994");

		driver.findElement(By.xpath("//label[text()='Male']")).click();

		driver.findElement(By.name("reg_email__")).sendKeys("shanmugamyuvaraj2508@gmail.com");

		driver.findElement(By.id("password_step_input")).sendKeys("SaMsCeTsHuN30@#");
		
		driver.findElement(By.xpath("//button[text()='Sign Up']/parent::div[@class='_1lch']")).click();

		driver.quit();

	}

}
