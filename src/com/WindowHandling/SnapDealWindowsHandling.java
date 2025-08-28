package com.WindowHandling;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class SnapDealWindowsHandling {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		driver.get("https://www.snapdeal.com/");

		driver.findElement(By.id("inputValEnter")).sendKeys("samsung Tv's");

		driver.findElement(By.xpath("//span[text()='Search']")).click();
		
		driver.findElement(By.xpath("//p[text()='MILLIMAX RM1612 TV Remote Compatible with Samsung Led Remote Control']")).click();
		
		String parentWindow = driver.getWindowHandle();
		System.out.println(parentWindow);
		
		Set<String> allWindows = driver.getWindowHandles();
		System.out.println(allWindows);
		
	    List<String> li = new ArrayList<>();
	    li.addAll(allWindows);
	    
	    driver.switchTo().window(li.get(1));
	    
	    driver.findElement(By.xpath("//span[text()='add to cart']")).click();

		driver.quit();

	}

}
