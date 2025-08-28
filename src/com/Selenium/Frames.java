package com.Selenium;

import java.awt.AWTException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {

	public static void main(String[] args) throws AWTException {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		driver.get("https://www.facebook.com/");

		driver.findElement(By.name("email")).sendKeys("shanmugam123@gmail.com");

		driver.findElement(By.name("pass")).sendKeys("shanmugam123");

		driver.findElement(By.name("login")).click();

		driver.quit();
	}

}
