package excel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class AgainReadExcel {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		String excel = ".\\ExcelData\\LearnExcel.xlsx";
		
		FileInputStream ip = new FileInputStream(excel);
		
		XSSFWorkbook book = new XSSFWorkbook(ip);
		
		XSSFSheet sheet = book.getSheetAt(0);
		
		int rowsize = sheet.getLastRowNum();
		
		int columnsize = sheet.getRow(0).getLastCellNum();
		
		System.out.println("Number of Rows - " + rowsize);
		
		System.out.println("Number of Columns - " + columnsize);
		
		//Using For Loop
		
		for(int r=0;r<=rowsize;r++) {
			
			XSSFRow row = sheet.getRow(r);
			for(int c=0;c<columnsize;c++) {
				
				XSSFCell cell = row.getCell(c);
				
				switch(cell.getCellType()) {
				
				case STRING :  {
					
					System.out.println(cell.getStringCellValue());
					break;
					
				}
				
				case NUMERIC : {
					
					System.out.println(cell.getNumericCellValue());
					break;
				}
				
				case BOOLEAN :{
					
					System.out.println(cell.getBooleanCellValue());
					break;
				}
				
				case _NONE :{
				
					System.out.println("Empty cell");
					break;
				}
				
				}
				
				System.out.print(" ");
			}
			
			System.out.println(" ");
		}
		
		
		
	}

}
