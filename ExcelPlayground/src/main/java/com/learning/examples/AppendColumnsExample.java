package com.learning.examples;
import com.learning.service.ExcelService;

import java.util.*;

public class AppendColumnsExample {
    public static void main(String[] args){
        ExcelService excelService = new ExcelService();

        Map<String, List<Object>> newColumns = new LinkedHashMap<>();
        newColumns.put("Salary", Arrays.asList(3500, 4200));
        newColumns.put("Active", Arrays.asList(true, false));
        try{
            excelService.appendColumns("employees-column-test.xlsx", "Employees", newColumns);
            System.out.println("Columns appended sucessfully!");
        } catch (Exception e) {
            System.err.println("Error appending columns:");
            e.printStackTrace();
        }
    }
}
