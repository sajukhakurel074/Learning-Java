package com.learning.service;

import org.apache.poi.ss.usermodel.*;

import java.io.File;
import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.usermodel.Sheet;

public class WorkbookReader {
    public Sheet getFirstSheet(String filePath) throws Exception{
        FileInputStream fis = new FileInputStream(filePath);
        Workbook workbook = WorkbookFactory.create(fis);
        Sheet sheet = workbook.getSheetAt(0);
        return workbook.getSheetAt(0);
    }

    public WorkbookContext openWorkbook(String filePath) throws Exception{
        try(FileInputStream fis = new FileInputStream(filePath)){
            Workbook workbook = WorkbookFactory.create(fis);
            try{
                Sheet sheet = workbook.getSheetAt(0);
                return new WorkbookContext(workbook, sheet);
            } catch (Exception e){
                workbook.close();
                throw e;
            }
        }
    }
}

