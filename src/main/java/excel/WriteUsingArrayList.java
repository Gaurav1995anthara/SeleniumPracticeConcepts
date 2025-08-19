package excel;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteUsingArrayList {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		XSSFWorkbook book = new XSSFWorkbook();
		XSSFSheet sheet = book.createSheet("sheets");
		
		ArrayList<Object[]> ar = new ArrayList<Object[]>();
		ar.add(new Object[] {"empid","name","designation"});
		ar.add(new Object[] {101,"gaurav","engineer"});
		ar.add(new Object[] {102,"suhas","dev"});
		ar.add(new Object[] {103,"Rakesh","PO"});
		ar.add(new Object[] {104,"subbu","SA"});
		
		
		
		for(int r=0;r<ar.size();r++) {
			
			XSSFRow row = sheet.createRow(r);
			for(int c=0;c<ar.size();c++) {
				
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
		
		/*
		int rowcount=0;
		for(Object[] r: ar) {
			
			XSSFRow row = sheet.createRow(rowcount++);
			int columncount = 0;
			for(Object c: r) {
				
				XSSFCell cell = row.createCell(columncount++);
				
				if(c instanceof String) {
					cell.setCellValue((String)c);
				}
				if(c instanceof  Integer) {
					cell.setCellValue((Integer)c);
				}
				if(c instanceof  Boolean) {
					cell.setCellValue((Boolean)c);
				}
			}
		}
		*/
		String excel = ".\\ExcelData\\WriteToExcel.xlsx";
		FileOutputStream ip = new FileOutputStream(excel);
		book.write(ip);
		
		
		ip.close();

	}

}
