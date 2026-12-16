package com.learning.examples;

import com.learning.service.ExcelService;
import java.util.LinkedHashMap;
import java.util.Map;

public class ModifyCellsExample {
    public static void main(String[] args){
    ExcelService excelService = new ExcelService();
    Map<String, Object> changes = new LinkedHashMap<>();
//    changes.put("INVALID_CELL", 100);
    changes.put("A2", null);
    changes.put("B2", null);
//    changes.put("C2", "Germany");
//    changes.put("A3", "Anna");
//    changes.put("B3", "29");
     try{
         excelService.modifyCells("employees-modify-test.xlsx", "Employees", changes);
         System.out.println("Cells modified successfully!");
    }catch(Exception e)

    {
        System.err.println("Error modifying cells:");
        e.printStackTrace();
    }
    }

}
