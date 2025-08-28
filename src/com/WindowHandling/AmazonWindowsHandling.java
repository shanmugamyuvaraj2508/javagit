package com.WindowHandling;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonWindowsHandling {

	public static void main(String[] args) throws AWTException, InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://www.amazon.in/");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();

		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("samsung s24 ultra 5g mobile");

		Thread.sleep(3000);

		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		driver.findElement(
				By.xpath("//span[text()='Samsung Galaxy S24 5G AI Smartphone (Amber Yellow, 8GB, 128GB Storage)']"))
				.click();

		driver.quit();

	}

}
