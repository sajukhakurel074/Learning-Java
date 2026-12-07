package com.learning.examples;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class CellTypeExample {
    public static void main(String[] args) throws Exception{
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet();

        Row row = sheet.createRow(0);
        row.createCell(0).setCellValue("Saju");

        row.createCell(1).setCellValue(25);
        row.createCell(2).setCellValue(true);

        for(Cell cell: row) {
            System.out.println("Value:" + cell.toString());
            System.out.println("Type:" + cell.getCellType());

            System.out.println("-----");
        }
        workbook.close();
    }
}
