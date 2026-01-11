package com.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.extractor.MainExtractorFactory;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;



public class ReadEXxcelData_3 {

	
	public static String getParticularCellData(int rowValue,int columnValue) {
	
		public static void getAllData() {
			
		public static void writeData() {
			
			try {
				File file = new File ("C:\\Users\\niru\\Downloads\\DataDriven_IPT.xlsx");
				FileInputStream fileInput = new FileInputStream(file);	
				Workbook book = new XSSFWorkbook(fileInput);
//				book.createSheet("JANIPT2026")book.createRow(0).createCell(0).setCellValue("Muthu");
			    book.getSheet("JANIPT2026").createRow(1).createCell(1).setCellValue("Java");
			    FileOutputStream fileOutput = new FileOutputStream(file);
			    book.write(fileOutput);
			    book.close();
			    System.out.println("---success---");
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			
		}
		
		public static void main(String[] args) {
			writeData();
		}
			
			
			
		}
	}
			
			
		}
			
			
			
	

