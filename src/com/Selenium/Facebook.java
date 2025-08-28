package com.Selenium;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://www.facebook.com/");

		WebElement email = driver.findElement(By.name("email"));

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].setAttribute('value','shanmugam123@gmail.com')", email);

		WebElement pass = driver.findElement(By.name("pass"));
		js.executeScript("arguments[0].setAttribute('value','shanmugam123')", pass);

		@Nullable
		Object executeScript = js.executeScript("return arguments[0].getAttribute('value')", email);

		Object executeScript1 = js.executeScript("return arguments[0].getAttribute('value')", pass);

		String s = (String) executeScript;
		System.out.println(s);

		String s1 = (String) executeScript1;
		System.out.println(s1);

		WebElement login = driver.findElement(By.name("login"));
		js.executeScript("arguments[0].click()", login);

		driver.quit();

	}

}
