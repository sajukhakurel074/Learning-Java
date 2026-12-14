package com.learning.service;
import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.util.*;

public class ExcelService {
    public List<Map<String,Object>> parseSheet(Sheet sheet){
        List<Map<String, Object>> result = new ArrayList<>();
        Iterator<Row> rowIterator = sheet.iterator();
        if(!rowIterator.hasNext()){ return result;}
        Row headerRow = rowIterator.next();

//        List<String> headers = new ArrayList<>();
//        for(Cell cell: headerRow){
//            headers.add(cell.toString());
//        }

        HeaderBuilder headerBuilder = new HeaderBuilder();
        List<String> headers = headerBuilder.buildHeaders(headerRow);

        while(rowIterator.hasNext()){
            Row row = rowIterator.next();
            Map<String,Object> record = new LinkedHashMap<>();
            for(int c=0;c<headers.size();c++) {
                Cell cell = row.getCell(c);
                Object value = cellReader.readcell(cell);
                record.put(headers.get(c), value);
            }
            result.add(record);
        }
        return result;
    }

    public List<Map<String, Object>>
    readWorkbook(String filePath) throws Exception{
        FileInputStream fis = new FileInputStream(filePath);
        Workbook workbook = WorkbookFactory.create(fis);
        Sheet sheet = workbook.getSheetAt(0);
        List<Map<String, Object>> result = parseSheet(sheet);
        workbook.close();
        fis.close();
        return result;
    }

    private final CellReader cellReader = new CellReader();
}
