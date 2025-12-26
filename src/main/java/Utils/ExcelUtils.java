package Utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class ExcelUtils {
	
	private static Workbook workbook;
	private static org.apache.poi.ss.usermodel.Sheet sheet;
	
	public static void loadExcel(String filePath, String sheetName) {
		try {
			FileInputStream file=new FileInputStream(filePath);
			workbook=new XSSFWorkbook(file);
			 sheet = workbook.getSheet(sheetName);
			
			
		}
		catch(Exception e) {
			System.out.println("excel error"+e.getMessage());
		}
	}
	
	public static int getRowCount() {
		return sheet.getLastRowNum();
	}
	
	public static String getCellData(int rowNum,int colNum) {
		if(sheet == null) {
	        throw new RuntimeException("Sheet not loaded!");
	    }

	    Row row = sheet.getRow(rowNum);
	    if(row == null) {
	        System.out.println("Row " + rowNum + " is empty in Excel sheet.");
	        return "";
	    }

		
		Cell col=row.getCell(colNum);
		if(col == null) return "";
		
		return col.toString();
		
	}
	
	public static void writeCellData(int rowNum,int colNum,String value,String filePath) {
		
		try{
			Row row=sheet.getRow(rowNum);
		
		if(row==null) {
			row=sheet.createRow(rowNum);
		}
		Cell cell=row.getCell(colNum);
		if(cell==null) {
			cell=row.createCell(colNum);
			cell.setCellValue(value);
		}
		FileOutputStream fos=new FileOutputStream(filePath);
				workbook.write(fos);
		fos.close();
	}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	

}
