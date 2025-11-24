package com.sheet;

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

public class writing_data_from_UI_Excel {
	@Test()
	
	public void data() throws IOException {

	    WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("https://testautomationpractice.blogspot.com/");
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    // Excel Setup
	    XSSFWorkbook book = new XSSFWorkbook();
	    XSSFSheet sheet = book.createSheet("Sheet1");

	    // Locate table
	    WebElement table = driver.findElement(By.xpath("//table[@name='BookTable']"));
	    wait.until(ExpectedConditions.visibilityOf(table));
	    js.executeScript("arguments[0].scrollIntoView(true);", table);

	    List<WebElement> allRows = table.findElements(By.tagName("tr"));

	    int excelRow = 0; // Excel row counter

	    for (WebElement row : allRows) {

 	        List<WebElement> headerCells = row.findElements(By.tagName("th"));
	        List<WebElement> dataCells = row.findElements(By.tagName("td"));

	        XSSFRow excelSheetRow = sheet.createRow(excelRow++);
	        int excelCol = 0;

	        // Write header cells if present
	        for (WebElement cell : headerCells) {
	            excelSheetRow.createCell(excelCol++).setCellValue(cell.getText());
	            System.out.printf("%-20s", cell.getText());
	        }

	        // Write data cells
	        for (WebElement cell : dataCells) {
	            excelSheetRow.createCell(excelCol++).setCellValue(cell.getText());
	            System.out.printf("%-20s", cell.getText());
	        }

	        System.out.println();
	    }

	    // Write to Excel file
	    FileOutputStream fos = new FileOutputStream(
	            System.getProperty("user.dir") + "/datafiles/UIData_toExcel.xlsx");
	    book.write(fos);
	    fos.close();
	    book.close();

	    System.out.println("Excel file created successfully!");

	    driver.quit();
	}


}
