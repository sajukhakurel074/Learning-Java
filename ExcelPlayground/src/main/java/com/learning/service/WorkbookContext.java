package com.learning.service;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.Sheet;

public class WorkbookContext {
    private final Workbook workbook;
    private final Sheet sheet;
    public WorkbookContext(Workbook workbook, Sheet sheet){
        this.workbook = workbook;
        this.sheet = sheet;
    }
    public Workbook getWorkbook(){
        return workbook;
    }

    public Sheet getSheet(){
        return sheet;
    }
}
