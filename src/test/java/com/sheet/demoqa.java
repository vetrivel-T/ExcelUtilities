package com.sheet;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class demoqa {
	

		static WebDriver driver;
		String date ;
		String Time ;

		static WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Timeout: 15 seconds



		public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new  ChromeDriver();
		// driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoqa.com/");
		List<WebElement> elements = driver.findElements(By.cssSelector("div[class='card mt-4 top-card']"));
		WebElement specificElement = elements.get(0); // Access the first element (index starts from 0)
		specificElement.click();
		driver.findElement(By.xpath("//span[contains(text(),'Text Box')]")).click();
		WebElement username =driver.findElement(By.cssSelector("#userName"));
		username.sendKeys(Keys.SHIFT,"vetrivel");
		WebElement email = driver.findElement(By.xpath("//input[@type='email']"));
		email.sendKeys("vetrivel5889@gmail.com");
		WebElement address = driver.findElement(By.cssSelector("#currentAddress"));
		address.sendKeys("31,st cross street,india");
		WebElement permentaddress = driver.findElement(By.cssSelector("#permanentAddress"));
		permentaddress.sendKeys("31,st cross street,india");
		// WebElement verify = driver.findElement(By.className("border col-md-12 col-sm-12"));
		// String actualvalue = verify.getText();
		Actions actions = new Actions(driver);

		       // Perform a double-click on the element
		JavascriptExecutor js = (JavascriptExecutor) driver;
		// Scroll down by 500 pixels
		js.executeScript("window.scrollBy(0,500)");

		WebElement submit = driver.findElement(By.xpath("//button[@class='btn btn-primary']"));
		//submit.click();
		//  actions.doubleClick(submit).perform();

		 WebElement element = driver.findElement(By.xpath("//button[@class='btn btn-primary']"));
		 if (element.isEnabled()) {
		     element.click();
		 } else {
		     System.out.println("Element is disabled and cannot be clicked.");
		 }
		 
		 
		 
		// Expected values
		        String expectedName = "Name:VETRIVEL";
		        String expectedEmail = "Email:vetrivel5889@gmail.com";
		        String expectedCurrentAddress = "Current Address :31,st cross street,india";
		        String expectedPermanentAddress = "Permananet Address :31,st cross street,india";

		        // Locate the elements and retrieve actual values
		        WebElement nameElement = driver.findElement(By.xpath("//p[@id='name']"));
		        WebElement emailElement = driver.findElement(By.xpath("//p[@id='email']"));
		        WebElement currentAddressElement = driver.findElement(By.xpath("//p[@id='currentAddress']"));
		        WebElement permanentAddressElement = driver.findElement(By.xpath("//p[@id='permanentAddress']"));

		        String actualName = nameElement.getText();
		        String actualEmail = emailElement.getText();
		        String actualCurrentAddress = currentAddressElement.getText();
		        String actualPermanentAddress = permanentAddressElement.getText();
		       
		        //softassert
		       
		        SoftAssert softAssert = new SoftAssert();
		softAssert.assertEquals(actualName, expectedName, "Name verification failed");
		       
		        Assert.assertEquals(actualName, expectedName, "Name verification failed");
		        Assert.assertEquals(actualEmail, expectedEmail, "Email verification failed");
		        Assert.assertEquals(actualCurrentAddress, expectedCurrentAddress, "Current Address verification failed");
		        Assert.assertEquals(actualPermanentAddress, expectedPermanentAddress, "Permanent Address verification failed");

		        System.out.println("All assertions passed!");
		        //checkbox validation
		        WebElement checkbox = driver.findElement(By.xpath("//span[contains(text(),'Check Box')]")); // Access the first element (index starts from 0)
		        checkbox.click();
		driver.findElement(By.xpath("//span[@class='rct-checkbox']")).click();
		WebElement resultcheckbox = driver.findElement(By.cssSelector(".rct-checkbox"));
		        System.out.print("checkbox output" + resultcheckbox.getText());
		       
		       
		     //   try {
		          //webtables
		        WebElement webtables = driver.findElement(By.xpath("//span[contains(text(),'Web Tables')]")); // Access the first element (index starts from 0)
		        webtables.click();
		            // Locate the table
		            WebElement table = driver.findElement(By.cssSelector(".rt-table")); // Replace with your table's XPath

		            // Locate all rows of the table (excluding the header, if needed)
		            List<WebElement> rows = table.findElements(By.className("rt-tr-group"));

		            // Iterate through rows
		            for (WebElement row : rows) {
		                // Locate all columns (cells) in the current row
		                List<WebElement> columns = row.findElements(By.className("rt-td"));

		                // Iterate through columns and print the cell values
		                for (WebElement column : columns) {
		                    System.out.print(column.getText() + "\t"); // Print each cell value
		                }
		                System.out.println(); // New line after each row
		            }
		      //  } finally {
		           
		            //selecting the widgets
		            selectdate(driver, "19","13\\:30");
		   
		        driver.close();
		     
		}

		public static void selectdate ( WebDriver driver ,String date,String Time) {
		// List<WebElement> elements1 = driver.findElements(By.xpath("//div[@class='header-wrapper']"));
		  // WebElement specificElement1 = elements1.get(3); // Access the first element (index starts from 0)
		  //(//div[@class='header-wrapper'])[4]
		  WebElement specificElement1 =  driver.findElement(By.xpath("(//div[@class='header-wrapper'])[4]"));
		  specificElement1.click();
		 
		  WebElement datepicker = driver.findElement(By.xpath(
		  "//span[contains(text(),'Date Picker')]")); // Access the first element (index starts from 0)
		  datepicker.click();
		  // WebElement datebox = driver.findElement(By.cssSelector("#datePickerMonthYearInput"));
		  // datebox.click();
		  // Locate and click the date picker to open it
		  WebElement datePicker =  driver.findElement(By.cssSelector("#datePickerMonthYearInput")); // Replace with the actual locator
		  datePicker.click();

		  // Select a specific date from the calendar (use an appropriate locator)
		  WebElement selectdate = driver.findElement(By.xpath("//div[text()='"+ date +"']")); // Replace with actual logic for selecting date
		  selectdate.click();
		  //locate date & time picker
		  WebElement date_timepicker =  driver.findElement(By.cssSelector("#dateAndTimePickerInput")); // Replace with the actual locator
		  date_timepicker.click();
		  // WebElement selectdate1 = driver.findElement(By.xpath("//div[text()='"+ date +"']"));
		  WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='"+ date +"']")));
		  element.click();
		  // Similarly, locate and interact with time picker elements if present
		 
		  WebElement time = driver.findElement(By.xpath("//li[text()='"+ Time + "']")); // Replace with time-specific logic
		  time.click();

		}

		}


