package Utilis;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excel {
	
	
	  public static String[][] getExcelData(String filePath, String sheetName) throws IOException {
		  // Try-with-resources ensures both the file stream and Excel workbook are always closed.
		  try (FileInputStream fn = new FileInputStream(filePath);
		       XSSFWorkbook wb = new XSSFWorkbook(fn)) {
		    XSSFSheet ws = wb.getSheet(sheetName);
		    // Fail clearly if the sheet name is wrong instead of throwing a NullPointerException later.
		    if (ws == null) {
		        throw new IllegalArgumentException("Sheet not found: " + sheetName);
		    }
		    // Return an empty 2D array if the sheet has no header row yet.
		    if (ws.getRow(0) == null) {
		        return new String[0][0];
		    }

		    int rowCount = ws.getLastRowNum(); // exclude header row
		    int colCount = ws.getRow(0).getLastCellNum();
		    String[][] data = new String[rowCount][colCount]; // only rows after header

		    // Start from row index 1 (second row in Excel)
		    for (int i = 1; i <= rowCount; i++) {
		        for (int j = 0; j < colCount; j++) {
		            if (ws.getRow(i) != null && ws.getRow(i).getCell(j) != null) {
		                data[i - 1][j] = ws.getRow(i).getCell(j).toString();
		                // i-1 ensures array starts at index 0
		            } else {
		                data[i - 1][j] = "";
		            }
		        }
		    }
		    return data;
		  }
		}

}
