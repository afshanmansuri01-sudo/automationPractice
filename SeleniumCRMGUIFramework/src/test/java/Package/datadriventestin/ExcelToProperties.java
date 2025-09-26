package Package.datadriventestin;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;





public class ExcelToProperties {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		String excelPath = "C:\\Users\\DELL\\Desktop\\ConfigData.xlsx";
        String propPath = "C:\\Users\\DELL\\Desktop\\generatedConfig.properties";

        // Step 1: Open Excel (WorkbookFactory auto-detects file type)
        FileInputStream fis = new FileInputStream(excelPath);
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sheet = wb.getSheet("ConfigSheet");

        // Step 2: Read Data (Assuming first data row is 1)
        Row dataRow = sheet.getRow(1);

        String browser = dataRow.getCell(0).getStringCellValue();
        String url = dataRow.getCell(1).getStringCellValue();
        String username = dataRow.getCell(2).getStringCellValue();
        String password = dataRow.getCell(3).getStringCellValue();

        wb.close();
        fis.close();

        // Step 3: Write to Properties File
        Properties prop = new Properties();
        prop.setProperty("browser", browser);
        prop.setProperty("appUrl", url);
        prop.setProperty("username", username);
        prop.setProperty("password", password);

        FileOutputStream fos = new FileOutputStream(propPath);
        prop.store(fos, "Generated from Excel");
        fos.close();

        System.out.println("✅ Properties file created at: " + propPath);
        System.out.println("Browser: " + browser + ", URL: " + url + ", Username: " + username);
    }
}