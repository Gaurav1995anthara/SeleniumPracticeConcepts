package excel;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteDataToExcel {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		XSSFWorkbook book = new XSSFWorkbook();
		XSSFSheet sheet = book.createSheet("WrireData");
		
		Object data[][] = { {"empid","empname","designation"},
							{101,"gaurav","engineer"},
							{102,"sandy","manager"},
							{103,"jerry","analyst"},
							{104,"jhon","scrum master"}
            };
		
		int rowsize = data.length;
		int columnsize = data[0].length;
	/*	
		for(int r=0;r<rowsize;r++) {
			
			XSSFRow row = sheet.createRow(r);
			for(int c=0;c<columnsize;c++) {
				
				XSSFCell cell = row.createCell(c);
				Object value = data[r][c];
				
				if(value instanceof  String) {
					cell.setCellValue((String)value);
				}
				if(value instanceof  Integer) {
					cell.setCellValue((Integer)value);
				}
				if(value instanceof  Boolean) {
					cell.setCellValue((Boolean)value);
				}
			}
		}
	*/	
		//using forEach
		int rowcount = 0;
		for(Object emp[] : data)
		{
			XSSFRow row = sheet.createRow(rowcount++);
			int columncount = 0;
			for(Object value : emp) {
				XSSFCell cell = row.createCell(columncount++);
				
				if(value instanceof  String) {
					cell.setCellValue((String)value);
				}
				if(value instanceof  Integer) {
					cell.setCellValue((Integer)value);
				}
				if(value instanceof  Boolean) {
					cell.setCellValue((Boolean)value);
				}
				
			}
		}
		
		String excel = ".\\ExcelData\\WriteToExcel.xlsx";
		FileOutputStream ip = new FileOutputStream(excel);
		book.write(ip);
		
		
		ip.close();
		
	}

}
