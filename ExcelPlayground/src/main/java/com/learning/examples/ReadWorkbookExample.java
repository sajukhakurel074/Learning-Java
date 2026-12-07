package com.learning.examples;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.awt.desktop.SystemEventListener;
import java.io.FileInputStream;

public class ReadWorkbookExample {
    public static void main(String[] args) throws Exception{
        FileInputStream fis = new FileInputStream("employees.xlsx");

        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheetAt(0);

        for(Row row: sheet){
            for(Cell cell: row){
                System.out.print(cell.toString() + "\t");
            }
            System.out.println();
        }
        workbook.close();
        fis.close();
    }
}
