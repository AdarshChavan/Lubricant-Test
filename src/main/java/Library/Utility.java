package Library;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Utility {

	private static Map<String, String> testData = new HashMap<>();

	public static void ReadExcel() throws IOException {

		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")
	            + "\\TestData\\TestData.xlsx");
		Workbook wb = new XSSFWorkbook(fis);

		Sheet sheet = wb.getSheetAt(0);

		for (int i = 0; i <= sheet.getLastRowNum(); i++) {
			Row row = sheet.getRow(i);
			String key = row.getCell(0).getStringCellValue();
			String value = row.getCell(1).getStringCellValue();
			testData.put(key, value);

		}
		wb.close();
		fis.close();

	}

	public static String getValue(String key) {
		return testData.get(key);

	}

	public static String read(String key) throws IOException {

		FileInputStream file = new FileInputStream("A:\\Eclipse\\Automation_WorkSpace\\Lubricant\\Properties.properties");
		Properties prop = new Properties();

		prop.load(file);

		String value = prop.getProperty(key);
		return value;

	}

}
