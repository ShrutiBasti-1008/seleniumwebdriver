package Day40;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDynamicDataintoExcel {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
FileOutputStream fileout = new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\myfile_dynamic.xlsx");
		
		XSSFWorkbook workbook = new XSSFWorkbook();  //create a workbook 
		XSSFSheet sheet =	workbook.createSheet("DynamicData"); //create a new sheet
		
		//Getting dynamic inputs from the user using Scanner
		Scanner sc = new Scanner(System.in);
		
		  System.out.println("Enter rows");
		  int noofRows = sc.nextInt();
		  
		  System.out.println("Enter columns");
		 int noofcolumns = sc.nextInt();
		 
		for(int r=0; r<=noofRows; r++) {
			
			 XSSFRow currentRow = sheet.createRow(r);
			
			for(int c=0; c<noofcolumns; c++) {
			XSSFCell cell =	currentRow.createCell(c);
			cell.setCellValue(sc.next());
				
			}
		}
		 
		 workbook.write(fileout);
		 workbook.close();
		 fileout.close();
		 System.out.println("File is created");
		

	}

}
