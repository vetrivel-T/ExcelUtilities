package com.sheet;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
@Test()
public class Add_Data_from_UI {
	
	public void data() throws IOException {
	WebDriver driver = new ChromeDriver();
	XSSFWorkbook book = new XSSFWorkbook();
	XSSFSheet sheet = book.createSheet("Sheet1");
	
	driver.get("https://testautomationpractice.blogspot.com/");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	JavascriptExecutor js = (JavascriptExecutor) driver;
			WebElement static_ele = driver.findElement(By.xpath("//table[@name='BookTable']"));
	wait.until(ExpectedConditions.visibilityOf(static_ele));
	js.executeScript("arguments[0].scrollIntoView(true);", static_ele);
			WebElement table_row = driver.findElement(By.xpath("//table[@name='BookTable']"));
			List<WebElement>Rows =table_row.findElements(By.tagName("tr"));
		//	List<WebElement> head = rows.findElements(By.tagName("th"));
		for(WebElement rows : Rows) {
		List<WebElement> head = rows.findElements(By.tagName("th"));
		for(WebElement Header : head) {
		System.out.printf("%-20s" , Header.getText());
		}
		for(int i =0;i<Rows.size()-1;i++) {
			XSSFRow row = sheet.createRow(0);
			row.createCell(0).setCellValue(head.get(i).getText());

		}
	}
	System.out.println(" ");
			for(WebElement rows : Rows) {
		List<WebElement> head = rows.findElements(By.tagName("td"));
		for(WebElement Header : head) {
		System.out.printf("%-20s",Header.getText());
		int cellcount =0;
		for(int i =0;i<head.size();i++) {
			XSSFRow row = sheet.createRow(cellcount);
		//	List<WebElement> Header = Rows.findElements(By.tagName("td"));
			for(int j =0;j<head.size();j++) {
			row.createCell(i).setCellValue(head.get(i).getText());

			}
		}
		System.out.println(" ");
	}
			
			
			}
			FileOutputStream fos = new FileOutputStream(System.getProperty("user.dir") + "\\datafiles\\UIData_toExcel.xlsx");
			book.write(fos);
			fos.close();
			book.close();
	}
	
}
