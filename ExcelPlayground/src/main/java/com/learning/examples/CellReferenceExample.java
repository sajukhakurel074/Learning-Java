package com.learning.examples;

import org.apache.poi.ss.util.CellReference;

public class CellReferenceExample {
    public static void main(String[] args){
        CellReference ref = new CellReference("D43");

        System.out.println("Row: " + ref.getRow());
        System.out.println("Column: " + ref.getCol());

        System.out.println("Sheet Ref: D43");

    }
}
