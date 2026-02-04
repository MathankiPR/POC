package dataproviders;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

import java.io.File;
import java.io.FileInputStream;

public class ExcelDataProvider {

    public static String[][] getExcelData(String filePath, String sheetName) {
        String[][] data = null;
        try {
            FileInputStream file = new FileInputStream(new File(filePath));
            Workbook workbook = new XSSFWorkbook(file);
            Sheet sheet = workbook.getSheet(sheetName);

            int rowCount = sheet.getPhysicalNumberOfRows(); // only rows with content
            int colCount = sheet.getRow(0).getLastCellNum();

            // Count only rows that are not empty
            int actualRows = 0;
            for (int i = 1; i < rowCount; i++) {
                Row row = sheet.getRow(i);
                if (row != null && row.getCell(0) != null && !row.getCell(0).toString().trim().isEmpty()) {
                    actualRows++;
                }
            }

            data = new String[actualRows][colCount];
            DataFormatter formatter = new DataFormatter(); // ensures numbers read as strings

            int dataIndex = 0;
            for (int i = 1; i < rowCount; i++) { // skip header
                Row row = sheet.getRow(i);
                if (row == null || row.getCell(0) == null || row.getCell(0).toString().trim().isEmpty()) {
                    continue; // skip empty rows
                }
                for (int j = 0; j < colCount; j++) {
                    Cell cell = row.getCell(j);
                    if (cell != null) {
                        String value = formatter.formatCellValue(cell) // always string
                                .trim()
                                .replace("\n", "")
                                .replace("\r", "")
                                .replace("\u00A0", "");
                        data[dataIndex][j] = value;
                    } else {
                        data[dataIndex][j] = "";
                    }
                }
                dataIndex++;
            }

            workbook.close();
            file.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return data;
    }

    @DataProvider(name = "loginData")
    public static Object[][] getLoginData() {
        return getExcelData("src/main/resources/TestData.xlsx", "Sheet1"); // your path & sheet
    }
}
