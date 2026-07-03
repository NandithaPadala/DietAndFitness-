package util;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.IOException;

public class ExcelReader {

    public static Object[][] readExcelData(String filePath, String sheetName) throws IOException {
        FileInputStream file = new FileInputStream(filePath);
        XSSFWorkbook workbook = new XSSFWorkbook(file);
        XSSFSheet sheet = workbook.getSheet(sheetName);

        int rowCount = sheet.getPhysicalNumberOfRows();
        int colCount = sheet.getRow(0).getLastCellNum();
        Object[][] data = new Object[rowCount - 1][colCount];

        DataFormatter formatter = new DataFormatter();

        for (int r = 1; r < rowCount; r++) {
            for (int c = 0; c < colCount; c++) {
                data[r - 1][c] = formatter.formatCellValue(sheet.getRow(r).getCell(c));
            }
        }

        workbook.close();
        file.close();
        return data;
    }
}