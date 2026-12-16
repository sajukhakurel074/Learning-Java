package com.learning.examples;

import com.learning.service.WorkbookReader;
import com.learning.service.WorkbookContext;
import com.learning.service.ExcelService;
import com.learning.mapper.InfoTableMapper;

import org.json.JSONObject;

import java.util.List;
import java.util.Map;

public class ExcelReadPipelineExample {
    public static void main(String[] args) {
        WorkbookReader workbookReader = new WorkbookReader();
        try {
            WorkbookContext context = workbookReader.openWorkbook("employees.xlsx");
            try {
                ExcelService excelService = new ExcelService();
                List<Map<String, Object>> rows = excelService.parseSheet(context.getSheet(), "B20:D20", false, true);
                InfoTableMapper mapper = new InfoTableMapper();
                JSONObject result = mapper.mapToJson(rows);
                System.out.println("Excel parsing successful");
                System.out.println(result.toString(2));
            } finally {
                context.getWorkbook().close();
            }
        } catch (Exception e) {
            System.err.println("Error reading Excel file:");
            e.printStackTrace();
        }
    }

}
