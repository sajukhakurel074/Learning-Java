package com.learning.examples;

import com.learning.service.ExcelService;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileOutputStream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AppendRowsExample {
    public static void main(String[] args){
        ExcelService excelService = new ExcelService();
        List<List<Object>>  newRows = new ArrayList<>();
        newRows.add(Arrays.asList("David", null, "Germany", "IT", 35));
        newRows.add(Arrays.asList("Emma", 29, null, "HR", null));
        try{
            try(Workbook workbook = new XSSFWorkbook();
            FileOutputStream fos = new FileOutputStream("empty-append-test.xlsx")){
                workbook.createSheet("Employees");
                workbook.write(fos);
            }
            excelService.appendRows("empty-append-test.xlsx", "Employees", newRows);
            System.out.println("Rows appended successfully");
        }catch (Exception e){
            System.err.println("Error appending rows:");
            e.printStackTrace();
        }
    }
}
