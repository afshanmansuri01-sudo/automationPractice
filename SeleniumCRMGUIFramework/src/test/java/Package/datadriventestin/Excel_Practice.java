package Package.datadriventestin;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Excel_Practice {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		
		//1. get the excel path location & java obj of physical exel file

		FileInputStream fis=new FileInputStream("‪‪‪‪C:\\Users\\DELL\\Desktop\\Book1.xlsx");
		
		
		
		//2. open workbook in the read mode
		Workbook wb=  WorkbookFactory.create(fis);
		
		
		
		//3. get the control of the org sheet
		Sheet sh =wb.getSheet("org");
		
		
		//4. get the control of the first row
		Row row = sh.getRow(1);
		
		
		//5. get the control of 2nd  cell and read the data
		Cell cell = row.getCell(2);
		 String data= cell.getStringCellValue();
		 System.out.println(data);
		//6 close the workbook
		 wb.close();
		
		

	}
//this program is not running
}
