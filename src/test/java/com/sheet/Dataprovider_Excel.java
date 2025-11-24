package com.sheet;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Dataprovider_Excel {
	 private static final String FILE_PATH =  "C:\\Users\\vetri\\Downloads\\download.xlsx";
	private static final String STRING = null;
	private static final String NUMERIC = null;
	private static final String BOOLEAN = null;
	private static final String FORMULA = null;
	private static final String BLANK = null;
	String Sheet_Name = "Sheet1";
	 //intergating dataprovider with excel to get data
	 
	@DataProvider(name ="Exceldata")
	public Object[][] getdata() throws IOException{

		FileInputStream fis=new FileInputStream(FILE_PATH);
		XSSFWorkbook workbook=new XSSFWorkbook(fis);
		XSSFSheet sheet = workbook.getSheet(Sheet_Name);
		int rowcount = sheet.getPhysicalNumberOfRows();
		//XSSFRow row = sheet.getRow(0);
		//int columncount = sheet.getLastRowNum();
		int columncount = sheet.getRow(0).getLastCellNum();
		Object data [] [] = new Object[rowcount -1][columncount];
		System.out.println( "The total no of rows :" +rowcount);
		System.out.println( "The total no of column :" + columncount);
        for (int i = 1; i < rowcount; i++) { // Skip header row
            Row rows = sheet.getRow(i);
            for (int j = 0; j < columncount; j++) {
             /*   XSSFCell cell = row.getCell(j);
                data[i - 1][j] = cell.toString();
            }
        }
        workbook.close();*/
            	
            	 if (rows != null) {
            		 Cell cell = rows.getCell(j); // Get the cell
            		 data[i -1 ][j] = cell.toString(); // Use cell.toString() for String representation 
            		 //if we did not convert it to string we need to follow the below switch case to handle the errors 
                  /*   if (cell != null) {
                         switch (cell.getCellType()) {
                         
                             case STRING:
                                 data[i - 1][j] = cell.getStringCellValue(); // Read String
                                 break;
                             case NUMERIC:
                                 data[i  - 1 ][j] = cell.getNumericCellValue(); // Read Number
                                 break;
                                case BOOLEAN:
                                 data[i - 1 ][j] = cell.getBooleanCellValue(); // Read Boolean
                                 break;
                             case FORMULA:
                                 data[i - 1 ][j] = cell.getCellFormula(); // Read Formula
                                 break;
                             case BLANK:
                                 data[i  - 1][j] = ""; // Handle Blank Cells
                                 break;
                             default:
                                 data[i - 1 ][j] = ""; // Default case for unsupported types
                         }
                     } else {
                         data[i - 1 ][j] = ""; // Handle Null Cells
                     }
                 } else {
                     data[i - 1 ][j] = ""; // Handle Null Rows
                 }*/
             }
         }
            workbook.close();
            fis.close();

        
        }
        return data;

		
		
	}
	
	 @Test(dataProvider = "Exceldata")
	   /* public void printExcelData(Object... values) {
	        for (Object value : values) {
	            System.out.print(value + " ");
	        }
	        System.out.println();
	    }
*/
	 public void printExcelData(String... values) {
	        for (String value : values) {
	            System.out.print(value + " ");
	        }
	        System.out.println();
	    }


}
