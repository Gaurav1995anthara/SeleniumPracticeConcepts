package learnExcel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadFromExcel {

	
	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		String excelpath = ".\\ExcelData\\LearnExcel.xlsx";
		FileInputStream ip = new FileInputStream(excelpath);
		XSSFWorkbook book = new XSSFWorkbook(ip);
		XSSFSheet sheet = book.getSheet("Sheet1");	
		
		int rowsize = sheet.getLastRowNum();
		int columnsize = sheet.getRow(0).getLastCellNum();
		
		
		for(int r=0;r<=rowsize;r++) {
			
			XSSFRow row = sheet.getRow(r);
			for(int c=0;c<columnsize;c++) {
				XSSFCell cell = row.getCell(c);
				
				switch(cell.getCellType()) {
				
				case STRING:
					System.out.print(cell.getStringCellValue());break;
				case NUMERIC:
					System.out.print(cell.getNumericCellValue());break;
				case BOOLEAN:
					System.out.print(cell.getBooleanCellValue());break;
				case FORMULA:
					System.out.print(cell.getCellFormula());break;
				case _NONE:
					System.out.print("empty cell");break;
				}
			
				System.out.print(" | ");
			}
			
			System.out.println(" ");
		}
		
	}

}
