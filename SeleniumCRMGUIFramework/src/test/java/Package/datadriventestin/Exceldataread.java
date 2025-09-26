package Package.datadriventestin;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Exceldataread 
{
public static void main(String[] args) throws EncryptedDocumentException, IOException {
	
	FileInputStream fis =new FileInputStream("./TestData/org.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	Sheet sh = wb.getSheet("Sheet1");
	System.out.println(sh.getRow(1).getCell(3).toString());
	//System.out.println(sh.getRow(1).getCell(2).toString());
	
}
}
