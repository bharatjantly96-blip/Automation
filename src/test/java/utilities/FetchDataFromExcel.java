package utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.*;

import constantsData.Constants;

public class FetchDataFromExcel {
    
    public static String getURL(int x, int y) throws IOException {
        FileInputStream fs = new FileInputStream(Constants.EXCEL_PATH);
        XSSFWorkbook wb = new XSSFWorkbook(fs);
        XSSFSheet sheet = wb.getSheetAt(0);
        XSSFCell value = sheet.getRow(x).getCell(y);
        String url = value.toString();
        wb.close();
        return url;
    }
    
    public static void writeCustomerIDFirstSheet(String customerID) throws IOException {

        FileInputStream fs = new FileInputStream(Constants.EXCEL_PATH);
        XSSFWorkbook wb = new XSSFWorkbook(fs);
        XSSFSheet sheet = wb.getSheetAt(0);   // ✅ First sheet

        XSSFRow headerRow = sheet.getRow(0);
        int columnIndex = -1;

        // Find "Customer ID" column
        for (int i = 0; i < headerRow.getLastCellNum(); i++) {
            if (headerRow.getCell(i).getStringCellValue().trim().equals("Customer ID")) {
                columnIndex = i;
                break;
            }
        }

        // Create row if not present
        XSSFRow row = sheet.getRow(1);
        if (row == null) {
            row = sheet.createRow(1);
        }

        // Create cell if not present
        if (row.getCell(columnIndex) == null) {
            row.createCell(columnIndex);
        }

        row.getCell(columnIndex).setCellValue(customerID);

        fs.close();

        FileOutputStream fos = new FileOutputStream(Constants.EXCEL_PATH);
        wb.write(fos);

        fos.close();
        wb.close();
    }

    public static String getCustomerIDFromFirstSheet() throws IOException {

        FileInputStream fs = new FileInputStream(Constants.EXCEL_PATH);
        XSSFWorkbook wb = new XSSFWorkbook(fs);
        XSSFSheet sheet = wb.getSheetAt(0);   // ✅ First sheet

        XSSFRow headerRow = sheet.getRow(0);
        int columnIndex = -1;

        // Find "Customer ID" column
        for (int i = 0; i < headerRow.getLastCellNum(); i++) {
            String header = headerRow.getCell(i).getStringCellValue().trim();
            if (header.equalsIgnoreCase("Customer ID")) {
                columnIndex = i;
                break;
            }
        }

        // Get value from Row 1
        XSSFRow row = sheet.getRow(1);
        String customerID = row.getCell(columnIndex).toString();

        wb.close();
        fs.close();

        return customerID;
    }
    
    public static void writeAccountNo(String accountNo) throws IOException {

        FileInputStream fs = new FileInputStream(Constants.EXCEL_PATH);
        XSSFWorkbook wb = new XSSFWorkbook(fs);
        XSSFSheet sheet = wb.getSheetAt(0);   // First sheet

        XSSFRow headerRow = sheet.getRow(0);
        int columnIndex = -1;

        // Find "Customer ID" column
        for (int i = 0; i < headerRow.getLastCellNum(); i++) {
            String header = headerRow.getCell(i).getStringCellValue().trim();
            if (header.equalsIgnoreCase("Customer ID")) {
                columnIndex = i;
                break;
            }
        }

        // Next column index
        int nextColumnIndex = columnIndex + 1;

        // Optional: Set header for next column as "Account No"
        if (headerRow.getCell(nextColumnIndex) == null) {
            headerRow.createCell(nextColumnIndex).setCellValue("Account No");
        }

        // Write Account No in Row 1
        XSSFRow row = sheet.getRow(1);
        if (row == null) {
            row = sheet.createRow(1);
        }

        if (row.getCell(nextColumnIndex) == null) {
            row.createCell(nextColumnIndex);
        }

        row.getCell(nextColumnIndex).setCellValue(accountNo);

        fs.close();

        FileOutputStream fos = new FileOutputStream(Constants.EXCEL_PATH);
        wb.write(fos);

        fos.close();
        wb.close();
    }
    
    
  
}