package Day40;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

//ExcelFile---->Workbook-->sheets---->Rows---->Cells

public class WritingDataintoExcel {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		FileOutputStream fileout = new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\myfile.xlsx");
		
		XSSFWorkbook workbook = new XSSFWorkbook();  //create a workbook 
		XSSFSheet sheet =	workbook.createSheet("Data"); //create a new sheet
		 XSSFRow row1 = sheet.createRow(0);  //create a new row 
		 row1.createCell(0).setCellValue("Welcome");  //create a new cell and set a value to it
		 row1.createCell(1).setCellValue("Java");
		 row1.createCell(2).setCellValue("1234");
		 row1.createCell(3).setCellValue("200.65");
		 
		 XSSFRow row2 = sheet.createRow(1);  //create a new row 
		 row2.createCell(0).setCellValue("Phyton");  //create a new cell and set a value to it
		 row2.createCell(1).setCellValue("Automation");
		 row2.createCell(2).setCellValue("12354");
		 row2.createCell(3).setCellValue("150.65");
		 
		 XSSFRow row3 = sheet.createRow(2);  //create a new row 
		 row3.createCell(0).setCellValue("C#");  //create a new cell and set a value to it
		 row3.createCell(1).setCellValue(".Net");
		 row3.createCell(2).setCellValue("00014");
		 row3.createCell(3).setCellValue("300.25");
		 
		 workbook.write(fileout);
		 workbook.close();
		 fileout.close();
		 System.out.println("File is created");
		 
	}

}
