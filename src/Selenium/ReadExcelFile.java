package Selenium;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		//fetch the file
		File file=new File	("C:\\Users\\ACER\\Downloads\\Book1.xlsx");
		
		//read the excel file
		FileInputStream io=new FileInputStream(file);
		
		//fetch 	the workbook
		XSSFWorkbook wb=new XSSFWorkbook(io);
		
		XSSFSheet sheet=wb.getSheet("Sheet1");
		
		//row 0 cell 0
		XSSFRow row0=sheet.getRow(0);
		XSSFCell cell00=row0.getCell(0);
		String id=cell00.getStringCellValue();
		//System.out.println(id);
		
		//row 0 cell 1
		
		XSSFCell cell01=row0.getCell(1);
		String name=cell01.getStringCellValue();
		//System.out.println(name);
		
		//row 0 cell 2
		
		XSSFCell cell02=row0.getCell(2);
		String city=cell02.getStringCellValue();
		//System.out.println(city);
		
		System.out.println(id+"||"+name+"||"+city);
		
		//row 2 cell 0
		
		XSSFRow row1=sheet.getRow(1);
		XSSFCell cell10=row1.getCell(0);
		double id1=cell10.getNumericCellValue();
		
		//row 1 cell 1
		
		XSSFCell cell11=row1.getCell(1);
		String name1=cell11.getStringCellValue();
		
		//row 1 cell 2
		
		XSSFCell cell12=row1.getCell(2);
		String city1=cell12.getStringCellValue();
		
		System.out.println(id1+"||"+name1+"||"+city1);
		
		

	}

}
