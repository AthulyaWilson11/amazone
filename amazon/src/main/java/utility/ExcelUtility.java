package utility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import constants.Constant;

public class ExcelUtility {
	static FileInputStream f; 	//open excel file so java can read it
 	static XSSFWorkbook w; 		// represent entire excel sheets(work book)
 	static XSSFSheet sh; 		//represent a single sheet, where we entered data
  
 	public static String readStringData(int row, int col, String sheet) throws IOException { // read String data 
 		
 		// to open the excel file from the given location, f = new FileInputStream
 		//f = new FileInputStream("C:\\Users\\ALAN WILSON\\Desktop\\OBSQERA\\java\\GroceryApplication\\src\\test\\resources\\TestData.xlsx"); 
 		
 		f = new FileInputStream(Constant.EXCEL_TEST_DATA);
 		
 		//to load the file into memory using apache poi 
 		w = new XSSFWorkbook(f); 
 		
 		//to select we entered values Sheet data from the workbook
 		sh = w.getSheet(sheet);
 		
 		// to get details form rows using row number
 		XSSFRow r = sh.getRow(row); 
 		
 		// to get the cell details in the row based on column number
 		XSSFCell c = r.getCell(col); 
 		
 		// to return values in text format
 		return c.getStringCellValue(); 
  
 	} 
  
 	public static String readIntegerData(int row, int col,String sheet) throws IOException { //read integer data
 		
 		//f = new FileInputStream("C:\\Users\\ALAN WILSON\\Desktop\\OBSQERA\\java\\GroceryApplication\\src\\test\\resources\\TestData.xlsx"); 
 		
 		f = new FileInputStream(Constant.EXCEL_TEST_DATA);
 		
 		w = new XSSFWorkbook(f); 	//open
 		
 		sh = w.getSheet(sheet); 	//load
 		
 		XSSFRow r = sh.getRow(row); 	//get row data
 		
 		XSSFCell c = r.getCell(col); 	//cell details of the row //double value will result
 		
 		int val =   (int) c.getNumericCellValue();  //convert double to int using typecasting 
 		
 		return String.valueOf(val);   //convert int to string using valueOf() method  // since we use string returntype
  
 	 
 	} 
}
