package org.dietAndFitness.base.utility;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.IOException;

public class ExcelUtility {

    public static Object[][] readExcelData(String filePath, String sheetName) throws IOException {
        // 1. Open the file
        FileInputStream file = new FileInputStream(filePath);
        XSSFWorkbook workbook = new XSSFWorkbook(file);
        XSSFSheet sheet = workbook.getSheet(sheetName);

        // 2. Get row and column counts
        int rowCount = sheet.getPhysicalNumberOfRows();
        int colCount = sheet.getRow(0).getLastCellNum();

        // 3. Create a 2D array to hold the data
        // We do rowCount - 1 because we usually skip the header row (Row 0)
        Object[][] data = new Object[rowCount - 1][colCount];

        // 4. Loop through the Excel file and fill the array
        for (int r = 1; r < rowCount; r++) { // Start at 1 to skip headers
            for (int c = 0; c < colCount; c++) {
                // Formatting to string prevents errors with numeric zip codes/phone numbers
                data[r - 1][c] = sheet.getRow(r).getCell(c).getStringCellValue();
            }
        }

        workbook.close();
        file.close();
        return data;
    }
}