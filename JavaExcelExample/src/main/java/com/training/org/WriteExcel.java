package com.training.org;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteExcel {

	public static void main(String[] args) throws IOException {
		System.out.println("START"); // add this line
		Workbook wb = new XSSFWorkbook();
		Sheet sheet = wb.createSheet();
		
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue(1);
		header.createCell(1).setCellValue("John");
		header.createCell(2).setCellValue(5000);
		
		FileOutputStream fos = new FileOutputStream("employees.xlsx");
		wb.write(fos);
		wb.close();
		fos.close();
		
		System.out.println("Excel file created!");
		

	}

}
