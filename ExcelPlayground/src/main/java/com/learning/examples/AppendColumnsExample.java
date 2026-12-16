package com.learning.examples;
import com.learning.service.ExcelService;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileOutputStream;

import java.util.*;

public class AppendColumnsExample {
    public static void main(String[] args){
        ExcelService excelService = new ExcelService();

        Map<String, List<Object>> newColumns = new LinkedHashMap<>();
        newColumns.put("Salary", Arrays.asList(3500, 4200, 3800));
        newColumns.put("Active", Arrays.asList(true, null));
        newColumns.put("DepartmentCode", Arrays.asList("IT-01"));

        try{
            try(Workbook workbook = new XSSFWorkbook()){
                workbook.createSheet("Employees");
                try(FileOutputStream fos = new FileOutputStream("empty-columns-test.xlsx")){
                    workbook.write(fos);
                }
            }catch (Exception e){
                e.printStackTrace();
                return;
            }
            excelService.appendColumns("empty-columns-test.xlsx", "Employees", newColumns);
            System.out.println("Columns appended sucessfully!");
        } catch (Exception e) {
            System.err.println("Error appending columns:");
            e.printStackTrace();
        }
    }
}
