package utilities;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadExcelData 
{
	public static String getCellData(String path, String sheetName, int row, int col) throws Exception {
	    FileInputStream fis = new FileInputStream(path);
	    Workbook wb = WorkbookFactory.create(fis);
	    Sheet sheet = wb.getSheet(sheetName);
	    String data = sheet.getRow(row).getCell(col).toString();
	    wb.close();
	    fis.close();
	    return data;
	}
	
}