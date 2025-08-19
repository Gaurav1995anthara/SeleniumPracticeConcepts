package learnExcel;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteDataToExcelUsingArrayList {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		XSSFWorkbook book = new XSSFWorkbook();
		XSSFSheet sheet = book.createSheet("sheet1");
		
		ArrayList<Object[]> obj = new ArrayList<Object[]>();
		obj.add(new Object[] {"empid","name","designation"});
		obj.add(new Object[] {101,"gaurav","engineer"});
		obj.add(new Object[] {102,"suhas","dev"});
		obj.add(new Object[] {103,"Rakesh","PO"});
		obj.add(new Object[] {104,"subbu","SA"});
		
		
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
		
		String excel = ".\\ExcelData\\WriteDatasArrayList.xlsx";
		FileOutputStream ip = new FileOutputStream(excel);
		book.write(ip);
		ip.close();
	}

}
