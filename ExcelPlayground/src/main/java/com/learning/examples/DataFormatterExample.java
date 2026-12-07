package com.learning.examples;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DataFormatterExample {
    public static void main(String[] args){
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet();
        Row row = sheet.createRow(0);
        row.createCell(0).setCellValue(12345.678);
        Cell cell = row.getCell(0);
        System.out.println(cell.getNumericCellValue());
        DataFormatter formatter = new DataFormatter();
        System.out.println(formatter.formatCellValue(cell));
    }
}
