package mobileAutomation.appium;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class ReadExcleFile {

    public static String getCellValue(String excelFilePath, String sheetName, int rowNo, int cellNo) {
        FileInputStream inputStream = null;
        XSSFWorkbook workbook = null;

        try {
            File file = new File(excelFilePath);
            if (!file.exists()) {
                System.out.println("File not found at path: " + excelFilePath);
                return "";
            }

            inputStream = new FileInputStream(file);
            workbook = new XSSFWorkbook(inputStream);
            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                System.out.println("Sheet '" + sheetName + "' not found in the Excel file.");
                return "";
            }

            Row row = sheet.getRow(rowNo);
            if (row == null) {
                System.out.println("Row " + rowNo + " not found in the sheet '" + sheetName + "'.");
                return "";
            }

            Cell cell = row.getCell(cellNo);
            if (cell == null) {
                System.out.println("Cell " + cellNo + " not found in row " + rowNo + ".");
                return "";
            }

            return cell.getStringCellValue();
        } catch (IOException e) {
            System.out.println("Error reading cell value: " + e.getMessage());
            return "";
        } finally {
            try {
                if (workbook != null) {
                    workbook.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public static int getRowCount(String excelFilePath, String sheetName) {
        FileInputStream inputStream = null;
        XSSFWorkbook workbook = null;

        try {
            File file = new File(excelFilePath);
            if (!file.exists()) {
                System.out.println("File not found at path: " + excelFilePath);
                return 0;
            }

            inputStream = new FileInputStream(file);
            workbook = new XSSFWorkbook(inputStream);
            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                System.out.println("Sheet '" + sheetName + "' not found in the Excel file.");
                return 0;
            }

            return sheet.getLastRowNum() + 1;
        } catch (IOException e) {
            System.out.println("Error getting row count: " + e.getMessage());
            return 0;
        } finally {
            try {
                if (workbook != null) {
                    workbook.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public static int getColCount(String excelFilePath, String sheetName) {
        FileInputStream inputStream = null;
        XSSFWorkbook workbook = null;

        try {
            File file = new File(excelFilePath);
            if (!file.exists()) {
                System.out.println("File not found at path: " + excelFilePath);
                return 0;
            }

            inputStream = new FileInputStream(file);
            workbook = new XSSFWorkbook(inputStream);
            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                System.out.println("Sheet '" + sheetName + "' not found in the Excel file.");
                return 0;
            }

            Row firstRow = sheet.getRow(0);
            String firstRow1 = sheet.getSheetName();
            System.out.println(firstRow1);
            if (firstRow == null) {
                System.out.println("No rows found in sheet '" + sheetName + "'.");
                return 0;
            }

            return firstRow.getLastCellNum();
        } catch (IOException e) {
            System.out.println("Error getting column count: " + e.getMessage());
            return 0;
        } finally {
            try {
                if (workbook != null) {
                    workbook.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }
}
