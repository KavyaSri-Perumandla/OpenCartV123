package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	@DataProvider(name="LoginData")
	public String[][] getData() throws IOException
	{
		String path= ".\\testData\\opencart_logindata.xlsx";   //taking excel file from test data
		
		ExcelUtility xlutil = new ExcelUtility(path);   // creating an object for excel utility
		 
		int totalrows= xlutil.getRowCount("sheet1");
	 int totalcols = xlutil.getcellCount("sheet1", 1);
	 
	 String longindata[][] = new String[totalrows][totalcols]; // created for two dimension array which can store
	 
	 for(int i=1;i<=totalrows;i++)    // 1    read data from excel storing in two dimensional array
	 {
		 for(int j=0;j<totalcols;j++)  // 0    i is rows j is cols
		 {
			 longindata[i-1][j]= xlutil.getcellData("sheet1", i, j);  //1, 0
		 }
	 }
	return longindata; // returning two dimension array
	 
	 
		
	}

}
