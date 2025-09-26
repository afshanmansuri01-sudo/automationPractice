package Package.datadriventestin;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ConfigToExcel {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		// Step 1: Load Properties File
        FileInputStream fis = new FileInputStream("C:\\Users\\DELL\\Desktop\\amazonConfig.properties");
        Properties prop = new Properties();
        prop.load(fis);

        String browser = prop.getProperty("browser");
        String url = prop.getProperty("url");
        String username = prop.getProperty("username");
        String password = prop.getProperty("password");

        // Step 2: Create Excel Workbook
        String excelPath = "C:\\Users\\DELL\\Desktop\\ConfigData.xlsx";
        Workbook wb = new XSSFWorkbook();
        Sheet sheet = wb.createSheet("ConfigSheet");

        // Step 3: Create Header Row
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("Browser");
        header.createCell(1).setCellValue("URL");
        header.createCell(2).setCellValue("Username");
        header.createCell(3).setCellValue("Password");

        // Step 4: Write Data Row
        Row row1 = sheet.createRow(1);
        row1.createCell(0).setCellValue(browser);
        row1.createCell(1).setCellValue(url);
        row1.createCell(2).setCellValue(username);
        row1.createCell(3).setCellValue(password);

        // Step 5: Save Excel File
        FileOutputStream fos = new FileOutputStream(excelPath);
        wb.write(fos);
        fos.close();
        wb.close();

        System.out.println("✅ Config data written successfully to Excel: " + excelPath);
    }


	}


