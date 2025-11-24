package com.sheet;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class Write_Data_Excel {
	@Test()
	
	public static void Data_Write() throws IOException {
		XSSFWorkbook book = new XSSFWorkbook();
		XSSFSheet sheet = book.createSheet("Sheet1");
		XSSFRow row = sheet.createRow(0);
		row.createCell(0).setCellValue("S.No");
		row.createCell(1).setCellValue("Name");
		row.createCell(2).setCellValue("Title");
		row.createCell(3).setCellValue("Address");
		row.createCell(4).setCellValue("City");
		FileOutputStream fos = new FileOutputStream(System.getProperty("user.dir") + "\\datafiles\\UIData.xlsx");
		book.write(fos);
		fos.close();
		book.close();
	}

}
