package com.api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	
	@DataProvider(name="Data")
	public String[][] getAllData() throws IOException{
		
		String path = System.getProperty("user.dir")+"\\testData\\testData.xlsx";
		XL_Utilities xl = new XL_Utilities(path);
		
		int rownum = xl.getRowCount("DataSheet");
		int colcount = xl.getCellCount("DataSheet", 1);
		
		String apiData[][] = new String [rownum][colcount];
		
		for(int i = 1;i<=rownum;i++) {
			
			for(int j = 0; j<colcount; j++) {
				apiData[i-1][j] = xl.getCellData("DataSheet", i, j);
			}
		}
		
		return apiData;
	}
	
	@DataProvider(name="UserNames")
	public String[] getUserNames() throws IOException {
		
		String path = System.getProperty("user.dir")+"\\testData\\testData.xlsx";
		XL_Utilities xl = new XL_Utilities(path);
		
		int rowNum = xl.getRowCount("DataSheet");
		
		String apiData[] = new String[rowNum];
		
		for(int i = 1; i<=rowNum;i++) {
			apiData[i-1] = xl.getCellData("DataSheet", i, 1);
		}
		
		return apiData;
		
	}

}
