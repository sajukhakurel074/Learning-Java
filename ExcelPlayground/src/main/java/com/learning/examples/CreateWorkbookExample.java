package com.learning.examples;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;

public class CreateWorkbookExample {
    public static void main(String[] args) throws Exception {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Employees");
        Row header = sheet.createRow(0);

        header.createCell(0).setCellValue("Name");
        header.createCell(1).setCellValue("Age");
        header.createCell(2).setCellValue("Country");
        header.createCell(3).setCellValue("Department");
        header.createCell(4).setCellValue("Age");
        header.createCell(5).setCellValue("");

        Row row1 = sheet.createRow(1);

        row1.createCell(0).setCellValue("John");
        row1.createCell(1).setCellValue(25);
        row1.createCell(2).setCellValue("France");
        row1.createCell(3).setCellValue("Sales");


        Row row2 = sheet.createRow(2);

        row2.createCell(0).setCellValue("Sara");
        row2.createCell(1).setCellValue(23);
        row2.createCell(2).setCellValue("Germany");
        row2.createCell(3).setCellValue("Finance");

        FileOutputStream out = new FileOutputStream("employees.xlsx");

        workbook.write(out);
        out.close();
        workbook.close();

        System.out.println("Excel File Created");

    }
}
