package Package.datadriventestin;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Multiple_dataExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		//1. get the excel path location & java obj of physical exel file

				FileInputStream fis=new FileInputStream("‪.\\Testdata\\Products.xlsx");
				
				
				
				//2. open workbook in the read mode
				Workbook wb=  WorkbookFactory.create(fis);
				
				
				
				//3. get the control of the org sheet
				Sheet sh =wb.getSheet("sheet2");
				System.out.println(sh.getRow(1).getCell(3).toString());
				
				//case1 /*if i hv 50+ products n ihv to print all in console sonill itrate by FOR loop
				/*
				 * for(int i=1; 1<50; i++) { Row row = sh.getRow(i); String coloumn1DATA =
				 * row.getCell(0).toString(); String coloumn2DATA = row.getcell(1).toString();
				 * System.out.println(coloumnDATA1 +"\t"+ coloumnDATA2); }
				 */
				 wb.close();
				
		//case2 //in stead of 50 data if it get daily updation on data n products so we should not hardcode the data 
				//for that 
//				just after line 28 
//				int rowcount = sh.getLastRowNum();
//				for(inti=1; i<rowcount; i++) {
//				Row row = sh.getRow(i);
//				String coloumn1DATA = row.getCell(0).toString();
//				 String coloumn2DATA = row.getcell(1).toString();
//				 System.out.println(coloumnDATA1 +"\t"+ coloumnDATA2);
//				
//				}
				
				//write a program to data back to excel
				 
				
				
				
				
				
				
				
				
		
	}// these program are not running becouse of path
	

}
