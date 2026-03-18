package mobileAutomation.appium;

import org.apache.poi.ss.usermodel.*;
import org.testng.annotations.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class datareader1 {
    static FileInputStream inputStream;
    static XSSFWorkbook workbook;
    static XSSFSheet excelSheet;
    XSSFRow row;
    static XSSFCell cell;

    public static String getCellValue(String excelfilePath, String sheetName, int rowNo, int cellNo) {
        try {
            inputStream = new FileInputStream(excelfilePath);
            workbook = new XSSFWorkbook(inputStream);
            excelSheet = workbook.getSheet(sheetName);
            cell = workbook.getSheet(sheetName).getRow(rowNo).getCell(cellNo);

            String cellValue = cell.getStringCellValue();
            workbook.close();
            return cellValue;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return "";
        }
    }

    public static int getRowCount(String excelfilePath, String sheetName) {
        try {
            inputStream = new FileInputStream(excelfilePath);
            workbook = new XSSFWorkbook(inputStream);
            excelSheet = workbook.getSheet(sheetName);

            int ttlRows = excelSheet.getLastRowNum() + 1;
            workbook.close();
            return ttlRows;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return 0;
        }
    }

    public static int getColCount(String excelfilePath, String sheetName) {
        try {
            inputStream = new FileInputStream(excelfilePath);
            workbook = new XSSFWorkbook(inputStream);
            excelSheet = workbook.getSheet(sheetName);

            int ttlCells = excelSheet.getRow(0).getLastCellNum();
            workbook.close();
            return ttlCells;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return 0;
        }
    }

    public static void printExcelData(String excelfilePath, String sheetName) {
        try {
            inputStream = new FileInputStream(excelfilePath);
            workbook = new XSSFWorkbook(inputStream);
            excelSheet = workbook.getSheet(sheetName);

            int rowCount = getRowCount(excelfilePath, sheetName);
            int colCount = getColCount(excelfilePath, sheetName);

            for (int i = 0; i < rowCount; i++) {
                for (int j = 0; j < colCount; j++) {
                    String cellValue = getCellValue(excelfilePath, sheetName, i, j);
                    System.out.print(cellValue + "\t");
                }
                System.out.println();
            }

            workbook.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
//        String excelFilePath = "/appium/Data/mydata.xlsx";
        String excelFilePath = System.getProperty("user.dir") + "/Data/mydata.xlsx";

        String sheetName = "Sheet1";
        printExcelData(excelFilePath, sheetName);
    }
}
