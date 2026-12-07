package com.learning.parser;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadDataExample {
    public static void main(String[] args) throws Exception{
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet();
        Row row = sheet.createRow(0);

        row.createCell(0).setCellValue("Saju");
        row.createCell(1).setCellValue(25);
        row.createCell(2).setCellValue(true);
        row.createCell(3).setCellValue("B1*2");

        for (Cell cell: row){
            Object value = readData(cell);

            System.out.println("Value =" + value + "| Java Type =" + value.getClass().getSimpleName());
        }
        workbook.close();
    }
    private static Object readData(Cell cell){
        switch(cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();

            case BOOLEAN:
                return cell.getBooleanCellValue();

            case NUMERIC:
                return cell.getNumericCellValue();

            default:
                System.out.println(cell.getCellType());
                return "";
        }
        
    }
}
