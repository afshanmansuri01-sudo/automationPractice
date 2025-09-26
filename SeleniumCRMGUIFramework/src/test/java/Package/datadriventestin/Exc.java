package Package.datadriventestin;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Exc
{
public static void main(String[] args) throws EncryptedDocumentException, IOException {
	FileInputStream fis=new FileInputStream("C:\\Users\\DELL\\Desktop\\Book1.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	String string = wb.getSheet("Sheet1").getRow(0).getCell(0).toString();
	System.out.println(string);
}
}
