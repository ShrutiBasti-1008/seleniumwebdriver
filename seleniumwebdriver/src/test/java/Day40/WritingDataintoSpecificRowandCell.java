package Day40;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDataintoSpecificRowandCell {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		FileOutputStream fileout = new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\myfile_Random_Entry.xlsx");
		
		XSSFWorkbook workbook = new XSSFWorkbook();  //create a workbook 
		XSSFSheet sheet =	workbook.createSheet("Data"); //create a new sheet
		XSSFRow row1 = sheet.createRow(3);  //create a new row 
		 
		XSSFCell cell =  row1.createCell(4);
		cell.setCellValue("Welcome");
		
		 workbook.write(fileout);
		 workbook.close();
		 fileout.close();
		 System.out.println("File is created");
	}

}
