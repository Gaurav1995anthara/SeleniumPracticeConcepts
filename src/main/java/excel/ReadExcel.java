package excel;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcel {

	@SuppressWarnings("incomplete-switch")
	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		
		String excelFilePath = ".\\ExcelData\\LearnExcel.xlsx";    // Path of EXCEL sheet
		
		FileInputStream inputstream = new FileInputStream(excelFilePath);   // it is mainly used to open the excel file
		
		XSSFWorkbook workbook = new XSSFWorkbook(inputstream);   // it is the workbook
		XSSFSheet sheet = workbook.getSheetAt(0);
		
		int rownum = sheet.getLastRowNum();
		int columnnum = sheet.getRow(0).getLastCellNum();
		
		int physical_row = sheet.getPhysicalNumberOfRows();
		int physical_column = sheet.getRow(1).getPhysicalNumberOfCells();
		
		System.out.println(rownum);
		System.out.println(columnnum);
	//	System.out.println(physical_row);
	//	System.out.println(physical_column);
		
	/*	
		// using for Loop
		for(int r=0;r<=rownum;r++) {
			
			XSSFRow rows = sheet.getRow(r);
			for(int c=0;c<columnnum;c++) {
				
				XSSFCell cell = rows.getCell(c);
				
				switch(cell.getCellType()) {
				case STRING : 
					System.out.print(cell.getStringCellValue());
					break;
				case NUMERIC :
					System.out.print(cell.getNumericCellValue());
					break;
				}
				
				System.out.print(" | ");
			}
			
			System.out.println();
		}
		
	*/	
		//using Iterator
		
		Iterator iterator = sheet.rowIterator();
		
		while(iterator.hasNext()) {
			
			XSSFRow rows = (XSSFRow) iterator.next();
			
			Iterator cellitr = rows.cellIterator();
			
			while(cellitr.hasNext()) {
				
				XSSFCell cell = (XSSFCell) cellitr.next();
				
				switch(cell.getCellType()) {
				case STRING : 
					System.out.print(cell.getStringCellValue());
					break;
				case NUMERIC :
					System.out.print(cell.getNumericCellValue());
					break;
				}
				
				System.out.print(" | ");
			}
			
			System.out.println();
				
		}
		
		
	}

}
