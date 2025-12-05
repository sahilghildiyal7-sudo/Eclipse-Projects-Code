import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class dataDriven {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		FileInputStream file = new FileInputStream("C:\\Users\\my pc\\Downloads\\Book1.xlxs");
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		int Totalsheets=workbook.getNumberOfSheets();
		for(int i=0;i<Totalsheets;i++)
		{
			if(workbook.getSheetName(i).equalsIgnoreCase("testdata"))
			{
				XSSFSheet sheet=workbook.getSheetAt(i);
				Iterator<Row> rows=sheet.iterator();
				Row firstrow=rows.next();
				Iterator<Cell> cells=firstrow.cellIterator();
				int j=0;
				int column;
				while(cells.hasNext())
				{
					Cell value=cells.next();
					if(value.getStringCellValue().equalsIgnoreCase("testcases"));
					{
						column=j;
					}
					j++;
				}
				System.out.println(j);
				//once column is identified scan the column
				
			}
		}

	}

}
