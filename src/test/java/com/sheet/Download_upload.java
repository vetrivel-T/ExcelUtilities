package com.sheet;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



public class Download_upload {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new  ChromeDriver();
		// driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoqa.com/");
		List<WebElement> elements = driver.findElements(By.cssSelector("div[class='card mt-4 top-card']"));
		WebElement specificElement = elements.get(0); // Access the first element (index starts from 0)
		specificElement.click();
		//upload&download click
		driver.findElement(By.xpath("//span[contains(text(),'Upload and Download')]")).click();
		
		driver.findElement(By.linkText("Download")).click();
		WebElement upload =driver.findElement(By.cssSelector("input[type='file']"));
		upload.sendKeys("C:\\Users\\vetri\\Downloads\\sampleFile.jpeg");

	}

}
