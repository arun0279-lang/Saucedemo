package Utility;

import java.io.FileInputStream; 
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFileUtility {
	public String ToReadDatafromExcel(String sheetname,int rowno,int cellno) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/Saucedemo.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		String data = wb.getSheet(sheetname).getRow(rowno).getCell(cellno).getStringCellValue();
		wb.close();
		return data;
	}
	public int ToReadNumDatafromExcel(String sheetname,int rowno,int cellno) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/Saucedemo.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		int value =  (int) wb.getSheet(sheetname).getRow(rowno).getCell(cellno).getNumericCellValue();
		wb.close();
		return value;

	}
	public int ToGEtLastRowNum(String sheetname) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/Saucedemo.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		int data = wb.getSheet(sheetname).getLastRowNum();
		wb.close();
		return data;
	}
	public void ToWriteDataBackToExcel(String sheetname,int rowno,int cellno, String data) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/Saucedemo.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		wb.getSheet(sheetname).getRow(rowno).getCell(cellno).setCellValue(data);
		FileOutputStream fos=new FileOutputStream("./src/test/resources/Saucedemo.xlsx");
		wb.write(fos);
		wb.close();
		
	}

}
