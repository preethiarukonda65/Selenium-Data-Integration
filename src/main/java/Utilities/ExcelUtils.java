package Utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.ZoneId;

import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;



public class ExcelUtils {
	 public static Object[][] getTestData(String fileName, String sheetName) throws IOException {

	        Object[][] data = null;
	try (
	FileInputStream fis= new FileInputStream("src/test/resources/"+fileName);
	XSSFWorkbook  wb= new XSSFWorkbook(fis);){
	XSSFSheet sheet= wb.getSheet(sheetName);
	  if (sheet == null) {
          throw new RuntimeException("Sheet not found: " + sheetName);
      }

	//XSSFRow row= sheet.getRow(1);
	int totalRows=sheet.getLastRowNum()-1;
	int totalCols= sheet.getRow(0).getLastCellNum();
	 data = new Object[totalRows][totalCols];

	for(int i=1;i<totalRows;i++) {
		if (sheet.getRow(i) == null) {
	        break;
	    }
		for (int j = 0; j < totalCols; j++) {
			XSSFCell cell = sheet.getRow(i).getCell(j);
			 if (cell == null) {
                 data[i - 1][j] = null;
                 continue;
             }
			 switch (cell.getCellType()) {

             case STRING:
                 data[i - 1][j] = cell.getStringCellValue().trim();
                 break;

             case BOOLEAN:
                 data[i - 1][j] = cell.getBooleanCellValue();
                 break;
                 
             case BLANK:
                 data[i - 1][j] = "";
                 break;
         	default:
         		throw new RuntimeException("Unsupported Cell Type");
				            
			 }
		}
	}
	}
	catch (IOException e) {
        e.printStackTrace();
    }
	/*String username= row.getCell(0).getStringCellValue();
	String pswd= row.getCell(1).getStringCellValue();
	boolean result= row.getCell(2).getBooleanCellValue();*/
	return data;
	}
	
	

}
