package com.learning.examples;

import com.learning.service.ExcelService;
import java.util.LinkedHashMap;
import java.util.Map;

public class ModifyCellsByIndexExample {
    public static void main(String[] args){
        ExcelService excelService = new ExcelService();
        Map<String, Object> changes = new LinkedHashMap<>();

        changes.put("0:1", "David");
        changes.put("1:1", 35);
        changes.put("2:1", "France");

        try{
            excelService.modifyCellsByIndex("employees-modify-test.xlsx", "Employees", changes);
            System.out.println("Cells modified using indexes!");
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
