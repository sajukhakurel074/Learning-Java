package com.learning.service;
import org.apache.poi.ss.usermodel.*;

import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.ss.util.AreaReference;

//import org.apache.poi.ss.usermodel.Sheet;
//import org.apache.poi.ss.usermodel.Row;
//import org.apache.poi.ss.usermodel.Cell;

import java.io.FileInputStream;
import java.util.*;

public class ExcelService {

    public List<Map<String,Object>> parseSheet(Sheet sheet, String dataRange, boolean hasHeader, boolean
                                               skipEmptyRows){
        if(sheet == null){
            throw new IllegalArgumentException("Sheet cannot be null");
        }
        if(dataRange == null || dataRange.trim().isEmpty()){
            throw new IllegalArgumentException("Data range cannot be empty");
        }

        AreaReference area = new AreaReference(dataRange, SpreadsheetVersion.EXCEL2007);

        int startRow = area.getFirstCell().getRow();
        int endRow = area.getLastCell().getRow();

        int startCol = area.getFirstCell().getCol();
        int endCol = area.getLastCell().getCol();

//        return result;
//    }

//    public List<Map<String,Object>> parseSheet(Sheet sheet){
        List<Map<String, Object>> result = new ArrayList<>();
//        Iterator<Row> rowIterator = sheet.iterator();
//        if(!rowIterator.hasNext()){ return result;}
//        Row headerRow = rowIterator.next();

        List<String> headers = new ArrayList<>();
//        for(Cell cell: headerRow){
//            headers.add(cell.toString());
//        }

        if(hasHeader){
            Row headerRow = sheet.getRow(startRow);
            HeaderBuilder headerBuilder = new HeaderBuilder();

            headers = headerBuilder.buildHeaders(headerRow, startCol, endCol);
            startRow++;
        }else{
            for(int c = startCol;c<=endCol;c++){
                headers.add("Value" + (c - startCol + 1));
            }
        }

        for(int r = startRow ; r <= endRow; r++){
            Row row = sheet.getRow(r);
            Map<String, Object> record = new LinkedHashMap<>();

            boolean isEmpty = true;

            for (int c = startCol; c <= endCol; c++){
                Cell cell = row == null ? null : row.getCell(c);
                Object value = cellReader.readcell(cell);
                String columnName = headers.get(c - startCol);
                record.put(columnName, value);
                if(value != null){
                    if(!(value instanceof String) || !((String) value).trim().isEmpty()){
                        isEmpty = false;
                    }
                }
            }
            if(skipEmptyRows && isEmpty){
                continue;
            }
            result.add(record);
        }

//        HeaderBuilder headerBuilder = new HeaderBuilder();
//        List<String> headers = headerBuilder.buildHeaders(headerRow);
//
//        while(rowIterator.hasNext()){
//            Row row = rowIterator.next();
//            Map<String,Object> record = new LinkedHashMap<>();
//            for(int c=0;c<headers.size();c++) {
//                Cell cell = row.getCell(c);
//                Object value = cellReader.readcell(cell);
//                record.put(headers.get(c), value);
//            }
//            result.add(record);
//        }
//        System.out.println("Headers: "+ headers);
        return result;
    }

//    public List<Map<String, Object>>
//    readWorkbook(String filePath) throws Exception{
//        FileInputStream fis = new FileInputStream(filePath);
//        Workbook workbook = WorkbookFactory.create(fis);
//        Sheet sheet = workbook.getSheetAt(0);
//        List<Map<String, Object>> result = parseSheet(sheet);
//        workbook.close();
//        fis.close();
//        return result;
//    }

    private final CellReader cellReader = new CellReader();
}
