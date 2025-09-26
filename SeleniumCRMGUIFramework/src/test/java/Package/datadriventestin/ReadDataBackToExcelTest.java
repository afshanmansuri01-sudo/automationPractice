package Package.datadriventestin;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataBackToExcelTest {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		//1. get the excel path location & java obj of physical exel file

		FileInputStream fis=new FileInputStream("‪.\\Testdata\\Products.xlsx");
		
		
		
		//2. open workbook in the read mode
		Workbook wb=  WorkbookFactory.create(fis);
		
		
		
		//3. get the control of the org sheet
		Sheet sh =wb.getSheet("sheet2");
         Row row = sh.getRow(1);
         Cell cel= row.createCell(4);
         cel.setCellType(CellType.STRING);
         cel.setCellValue("pass");
          wb.close();
          
         
         
		
		
		
	}

}
