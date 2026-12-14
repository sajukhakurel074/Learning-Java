package com.learning.service;

import org.apache.poi.ss.usermodel.*;
import java.util.*;

public class HeaderBuilder {
    private final DataFormatter formatter = new DataFormatter();
    public List<String> buildHeaders(Row row){
        List<String> headers = new ArrayList<>();
        Set<String> usedNames = new HashSet<>();

        if(row == null){
            return headers;
        }

        int lastColumn = row.getLastCellNum();
        for (int c = 0; c< lastColumn; c++){
            Cell cell = row.getCell(c);
            String name = cell == null ? "" : formatter.formatCellValue(cell);
            name = normalizeHeader(name);
            if(name.isEmpty()){
                name = "Value" + (c+1);
            }
            if(Character.isDigit(name.charAt(0))){
                name = "_" + name;
            }

            String originalName = name;
            int counter = 2;

            while(usedNames.contains(name)){
                name = originalName + "_" + counter;
                counter++;
            }

            usedNames.add(name);
            headers.add(name);
        }
        return headers;
    }

    private String normalizeHeader(String value){
        if(value == null){
            return "";
        }
        return value.trim().replaceAll("\\s+","_");
    }
}
