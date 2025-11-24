package com.sheet;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class uploaddata {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		String fruitName = "Apple";
		String updatedValue = "603";
		String fileName = "/Users/rahulshetty/downloads/download.xlsx";
		WebDriver driver = (WebDriver) new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		driver.get("https://rahulshettyacademy.com/upload-download-test/index.html");
		//download
		
		driver.findElement(By.cssSelector("#downloadButton")).click();
		
		//Edit excel - getColumnNumber of Price -getRownumber of APple-> update excel with row,col
			int col =getColumnNumber(fileName,"price");
			int row = getRowNumber(fileName,"Apple");
		//	Assert.assertTrue(updateCell(fileName,row,col,updatedValue));
		
		
		
		//upload
		WebElement upload =driver.findElement(By.cssSelector("input[type='file']"));
		upload.sendKeys("/Users/rahulshetty/downloads/download.xlsx");
		
		
		//wait for success message to show up and wait for disappear
		By toastLocator = By.cssSelector(".Toastify__toast-body div:nth-child(2");
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(toastLocator));
		String toastText = driver.findElement(toastLocator).getText();
		System.out.println(toastText);
		Assert.assertEquals("Updated Excel Data Successfully.",toastText);
		
		wait.until(ExpectedConditions.invisibilityOfElementLocated(toastLocator));
			
		//verify updated excel data showing in the web table
		String priceColumn= driver.findElement(By.xpath("//div[text()='Price']")).getAttribute("data-column-id");
		String actualPrice = driver.findElement(By.xpath("//div[text()='"+fruitName+"']/parent::div/parent::div/div[@id='cell-"+priceColumn+"-undefined']")).getText();
		System.out.println(actualPrice);
		Assert.assertEquals(updatedValue, actualPrice);
		


	}

	private static Object updateCell(String fileName, int row, int col, String updatedValue) {
		// TODO Auto-generated method stub
		return null;
	}

	private static int getRowNumber(String fileName, String string) throws IOException {
		// TODO Auto-generated method stub
		
		ArrayList<String> a=new ArrayList<String>();

		FileInputStream fis=new FileInputStream("C://Users//rahul//Documents//demodata.xlsx");
		XSSFWorkbook workbook=new XSSFWorkbook(fis);

		int sheets=workbook.getNumberOfSheets();
		for(int i=0;i<sheets;i++)
		{
		if(workbook.getSheetName(i).equalsIgnoreCase("Sheet1"))
		{
		XSSFSheet sheet=workbook.getSheetAt(i);
		//Identify Testcases coloum by scanning the entire 1st row

	/*	Iterator<Row>  rows= sheet.iterator();// sheet is collection of rows
		while(rows.hasNext()) {
			Row row= rows.next();
			Iterator<Cell> ce=row.cellIterator();	
			ce.equals(string)
		}
		Row firstrow= rows.next();
		Iterator<Cell> ce=firstrow.cellIterator();//row is collection of cells
		int k=0;
		int coloumn = 0;
		while(ce.hasNext())

		*/
		//sheet.get
		
		 for (int j = 0; i < sheet.getPhysicalNumberOfRows(); j++) {
	            Row row = sheet.getRow(i);

	            // Iterate through the cells of each row
	            for (int k = 0; j < row.getPhysicalNumberOfCells(); k++) {
	                Cell cell = row.getCell(j);

	                // Check if the cell value matches the target value
	                if (cell != null && cell.getCellType() == CellType.STRING && cell.getStringCellValue().equals(string)) {
	                    return i + 1;  // Return the row number (1-based index)
	                }
	            }
	        }

	        // Return -1 if the value is not found
	        return -1;
	    }
		
		}
		return sheets;
	}

	private static int getColumnNumber(String fileName, String string) {
		// TODO Auto-generated method stub
		return 0;
	}

}
