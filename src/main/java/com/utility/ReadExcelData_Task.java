package com.utility;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
public class ReadExcelData_Task {

	
	public static String getParticularCellData(int rowValue,int columnValue) {

        String value = null;

        try {
            File file = new File("C:\\Users\\niru\\Downloads\\DataDriven_IPT.xlsx");
           FileInputStream excelfile = new FileInputStream(file);
            Workbook book = new XSSFWorkbook(excelfile);
            Sheet sheet = book.getSheet("Sheet1");

           Row row = sheet.getRow(5);
           Cell cell = row.getCell(0);
           DataFormatter dataFormat = new DataFormatter();
           
           value = dataFormat.formatCellValue(cell);
           book.close();
           System.out.println(value);
                
            }

           catch(Exception e) {
        	  e.printStackTrace();
           }
        return value;
    }
}
