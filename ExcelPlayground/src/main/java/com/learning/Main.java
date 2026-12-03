package com.learning;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.JSONObject;

public class Main {

    public static void main(String[] args){
        XSSFWorkbook workbook = new XSSFWorkbook();
        JSONObject json = new JSONObject();

        json.put("name", "Saju");
        json.put("technology", "Apache POI");

        System.out.println(workbook.getClass().getName());

    }
}
