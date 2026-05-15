package util;

import java.io.FileOutputStream;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import model.Customer;

public class ExcelUtil {
	public static void generate(List<Customer> list) {

        try (XSSFWorkbook wb = new XSSFWorkbook()) {

            XSSFSheet sheet = wb.createSheet("Report");

            int rowNum = 0;

            for (Customer c : list) {
                XSSFRow row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(c.custId);
                row.createCell(1).setCellValue(c.custName);
                row.createCell(2).setCellValue(c.getTotalAmount());
            }

            FileOutputStream fos = new FileOutputStream("report.xlsx");
            wb.write(fos);

            System.out.println("Excel Generated!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
