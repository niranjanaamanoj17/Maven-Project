package com.utility;

import java.io.File;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelData_2 {

	public static void getParticularCellData() {
	}	
		public static void getAllData() {
			
			
			try {
				File file = new File ("C:\\Users\\niru\\Downloads\\DataDriven_IPT.xlsx");
						
				Workbook book = new XSSFWorkbook(file);
				Sheet sheet = book.getSheet("Sheet1");
				int lastRowno = sheet.getLastRowNum();
				System.out.println("NO: OF ROWS : " + lastRowno);
				
				short lastCellno = sheet.getRow(0).getLastCellNum();
				System.out.println("No o Columns : " + lastCellno);
						
				for(int i = 0;i<lastRowno;i++) {
					Row row = sheet.getRow(i);
					for(int j=0;j<lastCellno;j++) {
						Cell cell = row.getCell(j);
						DataFormatter dataFormat = new DataFormatter();
						String data = dataFormat.formatCellValue(cell);
						System.out.println(data);
					}
				}
			}
						catch(Exception e){
							e.printStackTrace();
						}
						
					}
		
		public static void main(String[] args) {
			getAllData();
		}
		
	}
	
