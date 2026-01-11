package com.utility;

import java.io.File;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelData {
	
	public static String getParticularCellData(int rowValue, int columnValue) {
		String data = null;
		try {
		File file = new File("C:\\Users\\niru\\Downloads\\DataDriven_IPT.xlsx");
		
		// Syntex
		// Workwork refname = new XSSFworkbook();
		
		
		Workbook book = new XSSFWorkbook(file);
		Sheet sheet = book.getSheet("Sheet1");
		Row row = sheet.getRow(3);
		Cell cell = row.getCell(1);
		
		//Dataformatter --> convert the cell into string data type
		DataFormatter dataFormate = new DataFormatter();
		 data = dataFormate.formatCellValue(cell);
		System.out.println(data);
		
}
		catch (Exception e) {
			e.printStackTrace();
		}
		return data;
}
	
	}
