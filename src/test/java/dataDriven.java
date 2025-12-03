import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class dataDriven
{
	//Identify Testcases coloumn by scanning the entire 1st row
	//Once coloumnis identified then scan entire testcase coloumn  to identify purchase testcase row
	//After we grab purchase testcase row = pull all the data from that row and feed it in tests

	public static void main(String[] args) throws IOException 
	{

	}
	public ArrayList<String> getData(String testcaseName,String sheetName) throws IOException
	{
		ArrayList<String> a=new ArrayList<String>();
		//FileInput Stream 
		FileInputStream fis=new FileInputStream("C:\\Users\\supub\\Book1.xlsx");
		XSSFWorkbook workbook=new XSSFWorkbook(fis);

		int sheets=workbook.getNumberOfSheets();
		for(int i=0;i<sheets;i++)
		{

			if(workbook.getSheetName(i).equalsIgnoreCase(sheetName))
			{
				XSSFSheet sheet=workbook.getSheetAt(i);
				//Identify Testcases coloumn by scanning the entire first row
				Iterator<Row>rows=sheet.rowIterator(); //sheet is collection of rows

				Row firstrow=rows.next();

				Iterator<Cell> ce=firstrow.cellIterator();
				int k=0;
				int coloumn=0;
				while(ce.hasNext())
				{
					Cell value=ce.next();
					if(value.getStringCellValue().equalsIgnoreCase(testcaseName))
					{
						coloumn=k;
					}
					k++;
				}

				//Once coloumn is identified then scan the entire testcase coloumn to identify the purchase testcase row
				while(rows.hasNext())
				{
					Row r=rows.next();
					if(r.getCell(coloumn).getStringCellValue().equalsIgnoreCase(testcaseName))
					{
						Iterator<Cell> cv=r.cellIterator();
						while(cv.hasNext())
						{
							// check if cell value is present it will start with purchase as first entry
							//							System.out.println( cv.next().getStringCellValue()); 
							
							
							Cell c=cv.next();
							if(c.getCellType()==CellType.STRING)
							{
								a.add(c.getStringCellValue());
							}
							else
							{
								//Convert numeric data into string format
								a.add(NumberToTextConverter.toText(c.getNumericCellValue()));
							}
						}
					}
				}
			}
		}
		return a;
	}
}
