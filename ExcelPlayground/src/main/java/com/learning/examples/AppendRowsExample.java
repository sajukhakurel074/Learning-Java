package com.learning.examples;

import com.learning.service.ExcelService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AppendRowsExample {
    public static void main(String[] args){
        ExcelService excelService = new ExcelService();
        List<List<Object>>  newRows = new ArrayList<>();
        newRows.add(Arrays.asList("Mike", 35, "Germany", "IT", 40));
        newRows.add(Arrays.asList("Anna", 28, "Spain", "HR", 32));
        try{
            excelService.appendRows("employees-append-test.xlsx", "Employees", newRows);
            System.out.println("Rows appended successfully");
        }catch (Exception e){
            System.err.println("Error appending rows:");
            e.printStackTrace();
        }
    }
}
