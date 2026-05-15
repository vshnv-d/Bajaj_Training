package com.training.org;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class UpdateExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("StudentData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		
		Sheet sheet = wb.getSheetAt(0);
		Row row = sheet.getRow(1);
		row.getCell(2).setCellValue("Deshmukh");
		
		FileOutputStream fos = new FileOutputStream("StudentData.xlsx");
		wb.write(fos);
		
		wb.close();
		fos.close();
		
		System.out.println("Excel Updated!");
		
		
		

	}

}
