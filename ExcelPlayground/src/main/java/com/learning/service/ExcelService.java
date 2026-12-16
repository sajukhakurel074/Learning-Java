package com.learning.service;
import org.apache.poi.ss.usermodel.*;

import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.ss.util.AreaReference;
import org.apache.poi.ss.util.CellReference;

//import org.apache.poi.ss.usermodel.Sheet;
//import org.apache.poi.ss.usermodel.Row;
//import org.apache.poi.ss.usermodel.Cell;

import java.io.FileInputStream;
import java.io.FileOutputStream;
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

        AreaReference area;
        try{
            area = new AreaReference(dataRange, SpreadsheetVersion.EXCEL2007);

            if(!AreaReference.isContiguous(dataRange)){
                throw new IllegalArgumentException("Only one continuous Excel range is supported.");
            }
        }catch(IllegalArgumentException e){
            throw new IllegalArgumentException("Invalid Excel range: " + dataRange, e);
        }

        int firstRow = area.getFirstCell().getRow();
        int lastRow = area.getLastCell().getRow();

        int firstCol = area.getFirstCell().getCol();
        int lastCol = area.getLastCell().getCol();

        if(firstRow < 0 || firstCol < 0 || lastRow < firstRow || lastCol < firstCol){
            throw new IllegalArgumentException("Invalid range between boundries:" + dataRange);
        }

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

    public void appendRows(String filePath, String sheetName, List<List<Object>> newRows) throws Exception{
        if (filePath == null || filePath.trim().isEmpty()){
            throw new IllegalArgumentException("File path cannot be empty!");
        }
        if (sheetName == null || sheetName.trim().isEmpty()){
            throw new IllegalArgumentException("Sheet name cannot be empty!");
        }
        if (newRows == null || newRows.isEmpty()){
            throw new IllegalArgumentException("No Rows provided to append!");
        }
        try(
                FileInputStream fis = new FileInputStream(filePath);
                Workbook workbook = WorkbookFactory.create(fis)){
            Sheet sheet = workbook.getSheet(sheetName);

            if(sheet == null){
                throw new IllegalArgumentException("Sheet not found:" + sheetName);
            }

            int nextRow = sheet.getPhysicalNumberOfRows() == 0 ? 0 : sheet.getLastRowNum() + 1;

            for (List<Object> rowData : newRows){
                Row row = sheet.createRow(nextRow++);
                if(rowData == null){
                    continue;
                }
                for(int c = 0; c < rowData.size(); c++){
                    Cell cell = row.createCell(c);
                    Object value = rowData.get(c);
                    if(value == null){
                        cell.setBlank();
                    } else if (value instanceof Number) {
                        cell.setCellValue(((Number) value).doubleValue());
                    } else if (value instanceof Boolean) {
                        cell.setCellValue((Boolean) value);
                    }else{
                        cell.setCellValue(value.toString());
                    }
                }
            }

            try(FileOutputStream fos = new FileOutputStream(filePath)){
                workbook.write(fos);
            }
        }

    }
    public void appendColumns(String filePath, String sheetName, Map<String, List<Object>> newColumns)
            throws Exception{
        if (filePath == null || filePath.trim().isEmpty()){
            throw new IllegalArgumentException("File path cannot be empty!");
        }
        if (sheetName == null || sheetName.trim().isEmpty()){
            throw new IllegalArgumentException("Sheet name cannot be empty!");
        }
        if (newColumns == null || newColumns.isEmpty()){
            throw new IllegalArgumentException("No Columns provided to append!");
        }

        try(
                FileInputStream fis = new FileInputStream(filePath);
                Workbook workbook = WorkbookFactory.create(fis)){
            Sheet sheet = workbook.getSheet(sheetName);

            if(sheet == null){
                throw new IllegalArgumentException("Sheet not found:" + sheetName);
            }

            int maxColumn = -1;
            for(Row row: sheet){
                int lastCell = row.getLastCellNum();
                if(lastCell > 0){
                    maxColumn = Math.max(maxColumn, lastCell - 1);
                }
            }

            int startColumn = maxColumn + 1;
            System.out.println("Last column index:" + maxColumn);
            System.out.println("appending starts at index:" + startColumn);
            Row headerRow = sheet.getRow(0);
            if(headerRow == null){
                headerRow = sheet.createRow(0);
            }

            int columnOffset = 0;
            for(String columnName : newColumns.keySet()){
                Cell cell = headerRow.createCell(startColumn+columnOffset);
                cell.setCellValue(columnName);
                columnOffset++;
            }
            columnOffset = 0;
            for(Map.Entry<String, List<Object>> entry : newColumns.entrySet()){
                List<Object> values = entry.getValue();
                if(values != null){
                    for (int r = 0; r<values.size();r++){
                        Row row = sheet.getRow(r+1);
                        if(row == null){
                            row = sheet.createRow(r+1);
                        }
                        Cell cell = row.createCell(startColumn+columnOffset);
                        Object value = values.get(r);
                        if(value == null){
                            cell.setBlank();
                        } else if (value instanceof Number) {
                            cell.setCellValue(((Number) value).doubleValue());
                        }else if (value instanceof Boolean) {
                            cell.setCellValue(((Boolean) value));
                        }else{
                            cell.setCellValue(value.toString());
                        }

                        }
                    }
                columnOffset++;
                }
            try(FileOutputStream fos = new FileOutputStream(filePath)) {
                workbook.write(fos);
            }
        }

    }
    public void modifyCells(String filePath, String sheetName, Map<String, Object> changes) throws Exception{
        if (filePath == null || filePath.trim().isEmpty()){
            throw new IllegalArgumentException("File path cannot be empty!");
        }
        if (sheetName == null || sheetName.trim().isEmpty()){
            throw new IllegalArgumentException("Sheet name cannot be empty!");
        }
        if (changes == null || changes.isEmpty()){
            throw new IllegalArgumentException("No cell provided to append!");
        }

        Map<CellReference, Object> validatedChanges = new LinkedHashMap<>();
        for (Map.Entry<String, Object> entry : changes.entrySet()) {
            String reference = entry.getKey();
            if (reference == null || !reference.matches("\\$?[A-Za-z]{1,3}\\$?[1-9][0-9]*")) {
                throw new IllegalArgumentException("Invalid cell reference:" + reference);
            }
            CellReference cellReference = new CellReference(reference);
            if (cellReference.getRow() >= 1048576 || cellReference.getCol() >= 16384) {
                throw new IllegalArgumentException("Cell reference exceeds XLSX limits:" + reference);
            }
            validatedChanges.put(cellReference, entry.getValue());
        }

            try(FileInputStream fis = new FileInputStream(filePath);
            Workbook workbook = WorkbookFactory.create(fis)){
                Sheet sheet = workbook.getSheet(sheetName);

                if(sheet == null){
                    throw new IllegalArgumentException("Sheet not found:" + sheetName);
                }

                for(Map.Entry<CellReference, Object> entry : validatedChanges.entrySet()){
                    CellReference reference = entry.getKey();
                    int rowIndex = reference.getRow();
                    int columnIndex = reference.getCol();

                    Row row = sheet.getRow(rowIndex);

                    if(row == null){
                        row = sheet.createRow(rowIndex);
                    }

                    Cell cell = row.getCell(columnIndex);

                    if(cell == null){
                        cell = row.createCell(columnIndex);
                    }

                    Object value = entry.getValue();

                    if(value == null){
                        cell.setBlank();
                    } else if (value instanceof Number) {
                        cell.setCellValue(((Number) value).doubleValue());
                    } else if (value instanceof Boolean) {
                        cell.setCellValue((Boolean) value);
                    }else{
                        cell.setCellValue(value.toString());
                    }
                }
                try(FileOutputStream fos = new FileOutputStream(filePath)){
                    workbook.write(fos);
                }
            }
        }

        public void modifyCellsByIndex(String filePath, String sheetName, Map<String, Object> changes) throws Exception{
        if(changes == null || changes.isEmpty()){
            throw new IllegalArgumentException("No cell changes provided");
        }
        Map<String, Object> convertedChanges = new LinkedHashMap<>();
        for (Map.Entry<String, Object> entry : changes.entrySet()){
            String key = entry.getKey();
            if(key == null || !key.matches("\\d+:\\d+")){
                throw new IllegalArgumentException("Invalid coordinate:" + key);
            }
            String[] parts = key.split(":");

            int columnIndex;
            int rowIndex;

            try{
                columnIndex = Integer.parseInt(parts[0]);
                rowIndex = Integer.parseInt(parts[1]);
            }catch(NumberFormatException e){
                throw new IllegalArgumentException("Invalid coordinate:" + key, e);
            }
            if(columnIndex >= 16384 || rowIndex >= 1048576){
                throw new IllegalArgumentException("Coordinate exceeds XLSX limits:" + key);
            }
            CellReference reference = new CellReference(rowIndex, columnIndex);

            convertedChanges.put(reference.formatAsString(), entry.getValue());
        }
        modifyCells(filePath, sheetName, convertedChanges);
        }
}
