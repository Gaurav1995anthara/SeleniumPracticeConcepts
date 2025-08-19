package excel;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Formula {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		
		XSSFWorkbook book = new XSSFWorkbook();
		XSSFSheet sheet = book.createSheet("sheets");
		
		ArrayList<Object[]> ar = new ArrayList<Object[]>();
		ar.add(new Object[] {"empid","salary","bonus","Total"});
		ar.add(new Object[] {101,10000,1000,0});
		ar.add(new Object[] {102,20000,1500,0});
		ar.add(new Object[] {103,30000,2000,0});
		ar.add(new Object[] {104,50000,5000,0});
		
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
				
				if( rowcount > 1 && columncount == 4){

					cell.setCellFormula("B"+rowcount+"+"+"C"+rowcount);

					}
				
			}
		}
		
		String excel = ".\\ExcelData\\Formula123.xlsx";
		FileOutputStream ip = new FileOutputStream(excel);
		book.write(ip);
		
		
		ip.close();

		
	}

}
