package practicedatadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReaddataBasedonCondition_5 {

	public static void main(String[] args) throws Throwable {
	String data="";
	String expectedTestId="tc_02";
	{
		FileInputStream	fis=new FileInputStream("C:\\Users\\abhis\\Downloads\\data\\testScriptdata.xlsx");
		
			Workbook wb=WorkbookFactory.create(fis);
			
	         Sheet sh=wb.getSheet("org");
	         int rowcount=sh.getLastRowNum();
	 		for (int i = 0; i <=rowcount; i++) 
	 		{
	 			try {
	 	            data=sh.getRow(i).getCell(0).toString();
	 			}
	 			catch (Exception e) {}
	 			System.out.println(data);
	 		}
	 		wb.close();
	}
	}

	}
