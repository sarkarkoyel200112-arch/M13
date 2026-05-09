package day3;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class MultipleRowDataFromExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		FileInputStream fis = new FileInputStream("./src\\test\\resources\\M13.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheetAt(0);
		int row = sh.getLastRowNum();
		System.out.println(row);
		for(int i = 1; i <= row; i++) {
			String name = sh.getRow(i).getCell(0).getStringCellValue();
			String experience = sh.getRow(i).getCell(1).getStringCellValue();
			System.out.println("Name:"+name+" | experience:"+experience);
		}
        wb.close();
	}

}
