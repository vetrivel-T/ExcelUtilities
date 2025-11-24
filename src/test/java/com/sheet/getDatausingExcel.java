package com.sheet;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class getDatausingExcel {
/*	private static final String STRING = null;
	private static final String NUMERIC = null;
	private static final String BOOLEAN = null;
	private static final String FORMULA = null;
	private static final String BLANK = null; */

	private static final String FILE_PATH =  "C:\\Users\\vetri\\Downloads\\download.xlsx";
	String Sheet_Name = "Sheet3";
	@DataProvider(name ="Exceldata")
	public Object[][] getdata() throws IOException{
DataFormatter formatter = new DataFormatter();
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
            	
            	 if (rows != null) {
            		 Cell cell = rows.getCell(j); // Get the cell
            
            	 data[i-1 ][j] = 	formatter.formatCellValue(cell);	
            //	data[i -1 ][j] = cell.toString();

}
            }
            workbook.close();
            fis.close();

        
        }
        return data;
	}
        @Test(dataProvider = "Exceldata")
        
        public void printExcelData (String value,String name, String colour,String price,String season) {
	       
	        System.out.println(value + name + colour +price +season);
	    }
	}

