package learnExcel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Utility {

		FileInputStream ip;
		XSSFWorkbook book;
		XSSFSheet sheet;
		int rowcount;
		int columncount;
		String path = null;
		
		public Utility(String path) {
			
			this.path = path;
		}
		
		
		public int getRowCount(String sheetName) throws IOException {
			
			ip = new FileInputStream(path);
			book = new XSSFWorkbook(ip);
			sheet = book.getSheet(sheetName);
			rowcount = sheet.getLastRowNum();
			book.close();
			ip.close();
			return rowcount;
			
		}
		
		public int getColumnCount(String sheetName, int row) throws IOException {
			
			ip = new FileInputStream(path);
			book = new XSSFWorkbook(ip);
			sheet = book.getSheet(sheetName);
			columncount = sheet.getRow(row).getLastCellNum();
			book.close();
			ip.close();
			return columncount;
		}
		
		public void getCellData(String sheetName, int rowcount, int columncount) {
			
			
		}
	

}
