package generic_utility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Excel_Utility {
	
	public String getDataFromExcel(String sheetName,int rowIndex,int cellIndex) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream("./data/TestScriptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		String data = wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex).getStringCellValue();
		wb.close();
		return data;
		
	}
	
	public int getRowCout(String sheet) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./data/TestScriptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		
		wb.close();
		return wb.getSheet(sheet).getLastRowNum();
		
	}
	
	public void setDataIntoExcel(String sheet,int row,int cell,String data) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./data/TestScriptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		
		wb.getSheet(sheet).getRow(row).createCell(cell);
		
		FileOutputStream fos=new FileOutputStream("./data/TestScriptData.xlsx");
		wb.write(fos);
		
		wb.close();
	}

}
