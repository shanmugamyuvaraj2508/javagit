package com.WindowHandling;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartWindowsHandling {

	public static void main(String[] args) throws AWTException {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://www.flipkart.com/");

		WebElement search = driver.findElement(By.name("q"));
		search.sendKeys("Iphone's");

		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Teal, 128 GB)']")).click();

		String parentwindow = driver.getWindowHandle();
		System.out.println(parentwindow);

		Set<String> childwindow = driver.getWindowHandles();
		System.out.println(childwindow);

		List<String> list = new ArrayList<>();
		list.addAll(childwindow);

		driver.switchTo().window(list.get(1));

		driver.findElement(By.xpath("//button[text()='Buy Now']")).click();

		driver.quit();

	}

}
