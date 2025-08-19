package excel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DP {

	public static Object[][] learns(String xpath, String sheetname) throws IOException {

	//	String excelpath = "C:\\SDFS_workspace\\seleniumtest\\ExcelData\\WriteToExcel.xlsx";
		FileInputStream input = new FileInputStream(xpath);

		XSSFWorkbook book = new XSSFWorkbook(input);
		XSSFSheet sheet = book.getSheet(sheetname);

		/*
		 * int row = sheet.getLastRowNum(); System.out.println(row);
		 * 
		 * int column = sheet.getRow(1).getLastCellNum(); System.out.println(column);
		 * 
		 * Object[][] data = new Object[row][column];
		 * System.out.println("===================="); System.out.println(data.length);
		 * System.out.println(data[0].length);
		 * System.out.println("===================="); 
		 * 
		 * for (int i = 1; i < row; i++) {
		 * 
		 * XSSFRow rows = sheet.getRow(i);
		 * 
		 * for (int j = 0; j < column; j++) {
		 * 
		 * data[i-1][j] = rows.getCell(j).toString();
		 * System.out.println("****"+rows.getCell(j).toString());
		 * 
		 * }
		 * 
		 * } book.close(); input.close(); return data;
		 */
		
		int row = sheet.getLastRowNum(); // returns last row index (0-based), so total data rows = row
		System.out.println("Row Count: " + row);

		int column = sheet.getRow(0).getLastCellNum(); // use row 0 for header or first data row
		System.out.println("Column Count: " + column);

		Object[][] data = new Object[row][column]; // we assume row 0 is header, so skip it
		System.out.println("====================");
		System.out.println(data.length);          // Should be row
		System.out.println(data[0].length);       // Should be column
		System.out.println("====================");

		// Loop should run from i = 1 to i <= row
		for (int i = 1; i <= row; i++) { // ✅ FIXED (loop inclusive)

		    XSSFRow rows = sheet.getRow(i);

		    for (int j = 0; j < column; j++) {

		        if (rows != null && rows.getCell(j) != null) {
		            data[i - 1][j] = rows.getCell(j).toString();
		            System.out.println("**** " + rows.getCell(j).toString());
		            
		         //  XSSFCell cell =   rows.getCell(j);
                 //   data[i - 1][j] = getCellValue(cell);
		        } else {
		            data[i - 1][j] = "";
		        }
		    }
		}

		book.close();
		input.close();
		return data;
		
		
		/*
		
		 private static Object getCellValue(Cell cell) {
    if (cell == null) {
        return "";
    }

    if (cell.getCellType() == CellType.STRING) {
        return cell.getStringCellValue();
    } 
    else if (cell.getCellType() == CellType.NUMERIC) {
        if (DateUtil.isCellDateFormatted(cell)) {
            return cell.getDateCellValue().toString(); // you can format the date if needed
        } else {
            return String.valueOf((int) cell.getNumericCellValue());
        }
    } 
    else if (cell.getCellType() == CellType.BOOLEAN) {
        return cell.getBooleanCellValue();
    } 
    else if (cell.getCellType() == CellType.FORMULA) {
        return cell.getCellFormula();
    } 
    else if (cell.getCellType() == CellType.BLANK) {
        return "";
    } 
    else {
        return "";
    }
}
		    
		    */
	}

	private static Object getCellValue(XSSFCell cell) {
		// TODO Auto-generated method stub
		return null;
	}
}
