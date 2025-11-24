package com.sheet;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class datasheet {

	public static void main(String[] args) throws IOException {
		
		
		// TODO Auto-generated method stub

		FileInputStream file = new FileInputStream("C:\\Users\\vetri\\OneDrive\\Desktop\\exceldata\\datasheet.xlsx");
		XSSFWorkbook wb = new XSSFWorkbook(file);
		
		
		
	}

}
