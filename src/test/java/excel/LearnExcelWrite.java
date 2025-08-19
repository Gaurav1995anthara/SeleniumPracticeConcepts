package excel;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class LearnExcelWrite {

	@Test
	public static void write() {
		
		XSSFWorkbook book = new XSSFWorkbook();
		XSSFSheet sheet = book.createSheet("Emp");
		
		Object[][] empinfo = {
				{"EmpID", "Name", "Job"},
				{"123", "gaurav", "eng"},
				{"234", "dsdsd", "scool"},
				{"456", "bgbyrdfd", "doc"},
				{"678", "rtytr", "pg"},
		}; 
		
		int row = empinfo.length;
		int column = empinfo[0].length;
		
		System.out.println(row);
		System.out.println(column);
		
		for(int i=0; i<row; i++) {
			
			XSSFRow rows = sheet.createRow(i);
			for(int j=0; j<column; j++) {
				
				XSSFCell columns = rows.createCell(j);
				Object res = empinfo[i][j];
				
				if(res instanceof String) {
					
					columns.setCellValue((String)res);
				}else if(res instanceof Integer) {
					
					columns.setCellValue((Integer)res);
				}else if(res instanceof Boolean) {
					
					columns.setCellValue((Boolean)res);
				}
				
			}
		}
	}
}
