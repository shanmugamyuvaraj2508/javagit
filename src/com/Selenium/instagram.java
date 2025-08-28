package com.Selenium;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class instagram {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://www.instagram.com/?hl=en");

		WebElement email = driver.findElement(By.xpath("//span[text()='Phone number, username, or email']"));

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].setAttribute('value','shanmugam123@gmail.com')", email);

		WebElement password = driver.findElement(By.xpath("//span[text()='Password']"));

		js.executeScript("arguments[0].setAttribute('value','shanmugam123')", password);

		@Nullable
		Object o2 = js.executeScript("return arguments[0].getAttribute('value')", email);

		String s = (String) o2;
		System.out.println(s);

		WebElement submit = driver.findElement(By.xpath("//div[text()='Log in']"));

		js.executeScript("arguments[0].click()", submit);

		driver.quit();
	}

}
