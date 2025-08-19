package learnExcel;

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
		XSSFSheet sheet = book.createSheet("sheet1");
		
		Object[][] obj = {
				{"Fname","lname","age","result"},
				{"gaurav","varma",28,true},
				{"unni","hans",27,true},
				{"rajesh","shetty",22,false},
				{"akhila","PB",28,false},
				{"suman","raj",20,true},
		};
		
		int rowsize = obj.length;
		int colsize = obj[0].length;
		
		for(int r=0;r<rowsize;r++) {
			
			XSSFRow row = sheet.createRow(r);
			for(int c=0;c<colsize;c++) {
				
				XSSFCell cell = row.createCell(c);
				Object value = obj[r][c];
				
				if(value instanceof String) {
					cell.setCellValue((String)value);
				}else if(value instanceof Integer) {
					cell.setCellValue((Integer)value);
				}else if(value instanceof Boolean) {
					cell.setCellValue((Boolean)value);
				}
			}
		}
		
		String excel = ".\\ExcelData\\WriteDatas.xlsx";
		FileOutputStream ip = new FileOutputStream(excel);
		book.write(ip);
		ip.close();
	}

}
