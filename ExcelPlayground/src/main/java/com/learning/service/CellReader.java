package com.learning.service;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.usermodel.DateUtil;

public class CellReader {
    private static final DataFormatter formatter = new DataFormatter();

    public Object readcell(Cell cell){
        if(cell == null){
            return null;
        }

        switch (cell.getCellType()){
            case STRING:
                return cell.getStringCellValue();
            case BOOLEAN:
                return cell.getBooleanCellValue();
            case NUMERIC:
                if(DateUtil.isCellDateFormatted(cell)){
                    return cell.getDateCellValue();
                }
            case FORMULA:
                return formatter.formatCellValue(cell);
            case BLANK:
                return null;
            case ERROR:
                return "ERROR";
            default:
                return null;
        }
    }
}
