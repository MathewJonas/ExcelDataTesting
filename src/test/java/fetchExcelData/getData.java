package fetchExcelData;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class getData {

    public static String[][] testData(String filename, String sheetname) throws IOException {

        // ✅ Use the filename parameter, not hardcoded
        File f = new File("C://SDET Tools//" + filename + ".xlsx");

        if (!f.exists()) {
            throw new IOException("File not found: " + f.getAbsolutePath());
        }

        FileInputStream fis = new FileInputStream(f);

        Workbook wb = new XSSFWorkbook(fis);

        // ✅ Use the sheetname parameter, not hardcoded
        Sheet sh = wb.getSheet(sheetname);

        if (sh == null) {
            wb.close();
            throw new IOException("Sheet '" + sheetname + "' not found in " + filename);
        }

        int rowNum = sh.getPhysicalNumberOfRows();
        int colNum = sh.getRow(0).getLastCellNum();

        System.out.println("Total Rows are " + rowNum);
        System.out.println("Total Columns are " + colNum);

        String[][] data = new String[rowNum][colNum];

        for (int i = 1; i < rowNum; i++) {
            Row r = sh.getRow(i);
            for (int j = 0; j < colNum; j++) {
                data[i][j] = r.getCell(j).getStringCellValue();
            }
        }

        wb.close(); // ✅ Always close workbook
        fis.close();
        return data;
    }
}