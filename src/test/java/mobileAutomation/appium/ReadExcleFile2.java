package mobileAutomation.appium;

import org.apache.poi.ss.usermodel.*;
import org.testng.annotations.Test;

import mobileAutomation.appiumtest.Basetest;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class ReadExcleFile2  {
	static FileInputStream inputStream;
	static XSSFWorkbook work_book;
	static XSSFSheet excelSheet;
	XSSFRow row;
	static XSSFCell cell;

	public static String getCellValue(String excelfilePath,String sheetName,int rowNo, int cellNo) {
		try {
			
			 inputStream = new FileInputStream(excelfilePath);
			 work_book = new XSSFWorkbook(inputStream);
			 excelSheet = work_book.getSheet(sheetName);
			 cell = work_book.getSheet(sheetName).getRow(rowNo).getCell(cellNo);
			 
			 work_book.close();
			 return cell.getStringCellValue();
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return"";
		}
	}

	public static int getRowCount(String excelfilePath, String sheetName) {
		try {
			
			inputStream = new FileInputStream(excelfilePath);
			work_book = new XSSFWorkbook(inputStream);
			excelSheet = work_book.getSheet(sheetName);
			
			int ttlRows = excelSheet.getLastRowNum()+1;
			work_book.close();
			return ttlRows;
			
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("this is get Row count");
			return 0;
		}
	}

	public static int getColCount(String excelfilePath, String sheetName) {
		
try {
			
			inputStream = new FileInputStream(excelfilePath);
			work_book = new XSSFWorkbook(inputStream);
			excelSheet = work_book.getSheet(sheetName);
			
			int ttCells = excelSheet.getRow(0).getLastCellNum();
			work_book.close();
			return ttCells;
			
			
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("this is get col count");
			return 0;
		}
		
	}

	


}