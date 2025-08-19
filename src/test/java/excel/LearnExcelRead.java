package excel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class LearnExcelRead {

	@Test
	public static void learn() throws IOException {
		
		String excelpath = "C:\\SDFS_workspace\\seleniumtest\\ExcelData\\LearnExcel.xlsx";
		FileInputStream input = new FileInputStream(excelpath);
		
		XSSFWorkbook book = new XSSFWorkbook(input);
		XSSFSheet sheet = book.getSheet("Sheet1");
		
		int row = sheet.getLastRowNum();
		System.out.println(row);
		int roww = sheet.getPhysicalNumberOfRows();
		System.out.println(roww);
		int column = sheet.getRow(1).getLastCellNum();
		System.out.println(column);
		
		for(int i=1; i<=row; i++) {
			
			XSSFRow rows = sheet.getRow(i);
			
			for(int j=0; j<column; j++) {
				
				XSSFCell columns = rows.getCell(j);
				
				switch(columns.getCellType()) {
				
				case STRING:
					System.out.println(columns.getStringCellValue());
					break;
				case NUMERIC:
					System.out.println(columns.getNumericCellValue());
					break;
				case BOOLEAN:
					System.out.println(columns.getBooleanCellValue());
					break;	
				}
			}
			
			System.out.println();
		}
		
	}
}
