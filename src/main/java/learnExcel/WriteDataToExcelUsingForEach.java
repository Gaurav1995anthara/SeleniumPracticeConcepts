package learnExcel;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteDataToExcelUsingForEach {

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
		
		
		
		int rowcount=0;
		for(Object[] r : obj) {
			
			XSSFRow row = sheet.createRow(rowcount++);
			int colcount = 0;
			for(Object c : r) {
			   
				XSSFCell cell = row.createCell(colcount++);
				
				if(c instanceof String) {
					cell.setCellValue((String)c);
				}else if(c instanceof Integer) {
					cell.setCellValue((Integer)c);
				}else if(c instanceof Boolean) {
					cell.setCellValue((Boolean)c);
				}
			}
		}
		
		String excel = ".\\ExcelData\\WriteDatas.xlsx";
		FileOutputStream ip = new FileOutputStream(excel);
		book.write(ip);
		ip.close();
	}

}
