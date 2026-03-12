package utility;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	@DataProvider(name = "LoginData")
	public String [][] getData() throws IOException{
		
		String path = ".\\testData\\OpenCart_LoginData.xlsx"; // taking xl file m testData
		
		ExcelUtility xlutil = new ExcelUtility(path); //creating an object for XLUtility
		
		int totalrows = xlutil.getRowCount("Sheet1");
		int totalcols = xlutil.getCellCount("Sheet1",1);
		
		String logindata[][] = new String [totalrows][totalcols]; // Create 2D array to store the data of xl file
		
		for(int i = 1; i<=totalrows; i++) { //1 -> read the data from xl storing in 2D array
			for(int j = 0; j<totalcols; j++) {  //0 i is row j is col
				logindata[i-1][j] = xlutil.getCellData("Sheet1",i,j);
			}
		}
		return logindata;
		
	}
}
