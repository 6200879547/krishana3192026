package utilityPackage;

import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DataDrivenTesting
{
	
public static	XSSFWorkbook wb;
public static	XSSFSheet ws;
public static	XSSFRow wr;
public static	XSSFCell cl;
public static	FileInputStream fn;

public static int getRowCount(String filename, String Sheetname) throws Exception
{
	 fn=new FileInputStream(filename);
	 wb=new XSSFWorkbook(fn);
	 ws=wb.getSheet(Sheetname);
	 int totalRow=ws.getLastRowNum()+1;
	 wb.close();
	 return totalRow;
}
	 
	 public static int getColCount(String filename, String Sheetname) throws Exception
	 {
	 	 fn=new FileInputStream(filename);
	 	 wb=new XSSFWorkbook(fn);
	 	 ws=wb.getSheet(Sheetname);
	 	 int totalCol=ws.getRow(0).getLastCellNum();
	 	 wb.close();
	 	 return totalCol;
	
	
	
}
	 public static String getCellValue(String filename, String Sheetname ,int row,int col) throws Exception
	 {
	 	 fn=new FileInputStream(filename);
	 	 wb=new XSSFWorkbook(fn);
	 	 ws=wb.getSheet(Sheetname);
	 	 cl=wb.getSheet(Sheetname).getRow(row).getCell(col);
	 	 wb.close();
	 	 return cl.getStringCellValue();
	
	
	
}

}
