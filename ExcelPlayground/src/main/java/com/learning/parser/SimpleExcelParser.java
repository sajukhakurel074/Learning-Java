package com.learning.parser;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.util.*;

public class SimpleExcelParser {
    public static void main(String[] args) throws Exception{
        FileInputStream fis = new FileInputStream("employees.xlsx");
        Workbook workbook = WorkbookFactory.create(fis);
        Sheet sheet = workbook.getSheetAt(0);
        List<Map<String, Object>> rows = parseSheet(sheet);

        rows.forEach(System.out::println);
        workbook.close();
        fis.close();
    }

    private static List<Map<String, Object>> parseSheet(Sheet sheet){
        List<Map<String, Object>> result = new ArrayList<>();
        Iterator<Row> rowIterator = sheet.iterator();
        if(!rowIterator.hasNext()){
            return result;
        }

        Row headerRow = rowIterator.next();
        List<String> headers = new ArrayList<>();

        for(Cell cell : headerRow){
            headers.add(cell.toString());
        }
        while(rowIterator.hasNext()){
            Row row = rowIterator.next();

            Map<String, Object> record = new LinkedHashMap<>();

            for(int c = 0; c < headers.size();c++){
                Cell cell = row.getCell(c);

                Object value = "";

                if(cell !=null) {
                    value = cell.toString();
                }

                record.put(headers.get(c), value);
            }
            result.add(record);
        }
        return result;
    }
}
