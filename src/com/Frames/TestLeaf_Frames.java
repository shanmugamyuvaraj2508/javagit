package com.Frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestLeaf_Frames {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		driver.get("https://www.leafground.com/");

		driver.findElement(By.xpath("//i[@class='pi pi-globe layout-menuitem-icon']")).click();

		driver.findElement(By.xpath("//span[text()='Frame']")).click();

		driver.switchTo().frame(0);
		
		driver.findElement(By.id("click")).click();
		

		WebElement colour = driver.findElement(By.xpath("//button[text()='Hurray! You Clicked Me.']"));
		
		System.out.println(colour.getText());
		
		//driver.quit();

	}

}
