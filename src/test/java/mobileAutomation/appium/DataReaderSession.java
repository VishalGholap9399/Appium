package mobileAutomation.appium;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.streaming.SXSSFRow;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DataReaderSession {
	public static void main(String[] args) throws IOException {
		XSSFWorkbook ExcelWorkbook = null;
		XSSFSheet ExcelSheet;

		File ExcelFile = new File("C:\\Users\\visha\\eclipse-workspace\\appium\\Data\\mydata.xlsx");
		FileInputStream fis = null;
		try {
			fis = new FileInputStream(ExcelFile);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}

		ExcelWorkbook = new XSSFWorkbook(fis);
		ExcelSheet = ExcelWorkbook.getSheetAt(0);
		int ExcelRownumber = ExcelSheet.getLastRowNum() + 1;
		int totalcellsnumber = 0;

		for (int currentrow = 1; currentrow < ExcelRownumber; currentrow++) {
			XSSFRow row = ExcelSheet.getRow(currentrow);
			if (row != null) { // Check if row exists
				totalcellsnumber = row.getLastCellNum();
				for (int currentcell = 0; currentcell < totalcellsnumber; currentcell++) {
					XSSFCell cell = row.getCell(currentcell);
					if (cell != null) { // Check if cell exists
						System.out.print(cell.toString());
						System.out.print("\t");
					}
				}
				System.out.println(); // Add a new line after printing each row
			}
		}

		ExcelWorkbook.close();
	}
}
