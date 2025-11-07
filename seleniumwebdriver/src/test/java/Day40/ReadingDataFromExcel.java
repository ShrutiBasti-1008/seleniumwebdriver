package Day40;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

//ExcelFile---->Workbook-->sheets---->Rows---->Cells


public class ReadingDataFromExcel {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		FileInputStream file = new FileInputStream(System.getProperty("user.dir") +"\\testdata\\Excel Project1.xlsx");  //get the path dynamically
		
		//open the workbook from excel file
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		
		//extract particular sheet
		XSSFSheet  sheet  =workbook.getSheet("Project 1");
		//another way to extract sheet
		//workbook.getSheetAt(0); //index will start at 0
		 int totalRows =sheet.getLastRowNum();    //get last row number
		int totalCells = sheet.getRow(0).getLastCellNum();  //get the last cell number from row1
		 System.out.println("number of rows:"+totalRows);  //7  //rows gets counted from 0
		 System.out.println("number of Cells:"+totalCells); //10  cells get counted from 1
		 
		 for(int r=0; r<=totalRows; r++)
		 {
			 XSSFRow  currentRow = sheet.getRow(r);
			 
			 for(int c=0;c<totalCells; c++)   
			 
			 {
				 XSSFCell  cell =  currentRow.getCell(c);
				 System.out.print(cell.toString()+"\t");
			 }
			 System.out.println();
		 }
		
		 workbook.close();
		 file.close();
		

	}

}
