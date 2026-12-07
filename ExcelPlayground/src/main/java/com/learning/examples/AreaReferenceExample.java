package com.learning.examples;

import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.ss.util.AreaReference;

public class AreaReferenceExample {
    public static void main(String[] args){
        AreaReference range = new AreaReference("A1:D10", SpreadsheetVersion.EXCEL2007);
        System.out.println("First Cell: " + range.getFirstCell());
        System.out.println("Last Cell: " + range.getLastCell());
    }
}
