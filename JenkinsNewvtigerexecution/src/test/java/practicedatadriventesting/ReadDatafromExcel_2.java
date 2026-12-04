package practicedatadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDatafromExcel_2 {

	public static void main(String[] args) throws Throwable, IOException    {
    // Step 1 : get the excel path location & java object of the physical excel file
		FileInputStream	fis=new FileInputStream("C:\\Users\\abhis\\Downloads\\data\\testScriptdata.xlsx");
		
	// Step 2 :	open workbook in read mode
		Workbook wb=WorkbookFactory.create(fis);
		
	// Step 3 : get the control of the "org" sheet
         Sheet sh=wb.getSheet("org");
//		
//	// Step 4 :	get the control of the "1st" Row
		Row row=sh.getRow(1);
//		
//    // Step 5 :	get the control of the "2st" cell & read the String data	
		String data=row.getCell(2).getStringCellValue();
//		
		System.out.println(data);
//    // Step 6 : close the WorkBook
		wb.close();
	}

}
