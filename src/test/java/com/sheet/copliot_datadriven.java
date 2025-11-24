package com.sheet;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class copliot_datadriven {
	private static final String FILE_PATH = "C:\\Users\\vetri\\Downloads\\download.xlsx";
	private static final String SHEET_NAME = "Sheet1";

	@DataProvider(name = "Exceldata")
	public Object[][] getdata() throws IOException {
		FileInputStream fis = new FileInputStream(FILE_PATH);
		XSSFWorkbook workbook = null;
		Object[][] data;

		try {
			workbook = new XSSFWorkbook(fis);
			XSSFSheet sheet = workbook.getSheet(SHEET_NAME);

			int rowcount = sheet.getPhysicalNumberOfRows(); // Get the number of rows
			int columncount = sheet.getRow(0).getLastCellNum(); // Get the number of columns
			data = new Object[rowcount - 1][columncount]; // Create a 2D array for the data

			System.out.println("The total no of rows: " + rowcount);
			System.out.println("The total no of columns: " + columncount);

			for (int i = 1; i < rowcount; i++) { // Skip the header row
				Row row = sheet.getRow(i);
				for (int j = 0; j < columncount; j++) {
					if (row != null) {
						Cell cell = row.getCell(j); // Get the cell
						if (cell != null) {
							switch (cell.getCellType()) {
							case STRING:
								data[i - 1][j] = cell.getStringCellValue(); // Read String
								break;
							case NUMERIC:
								data[i - 1][j] = cell.getNumericCellValue(); // Read Number
								break;
							case BOOLEAN:
								data[i - 1][j] = cell.getBooleanCellValue(); // Read Boolean
								break;
							case FORMULA:
								data[i - 1][j] = cell.getCellFormula(); // Read Formula
								break;
							case BLANK:
								data[i - 1][j] = ""; // Handle Blank Cells
								break;
							default:
								data[i - 1][j] = ""; // Default case for unsupported types
							}
						} else {
							data[i - 1][j] = ""; // Handle Null Cells
						}
					} else {
						data[i - 1][j] = ""; // Handle Null Rows
					}
				}
			}
		} finally {
			if (workbook != null) {
				workbook.close(); // Close the workbook
			}
		}
		return data; // Return the populated data array
	}

	@Test(dataProvider = "Exceldata")
	public void printExcelData(String... values) {
		for (String value : values) {
			System.out.print(value + " ");
		}
		System.out.println();
	}
}
