package utils;
import java.io.IOException;

import org.testng.ITestContext;
import org.testng.annotations.DataProvider;

public class ExcelDataProvider {

    @DataProvider(name = "registerData")
    public Object[][] getRegisterData(ITestContext context) throws IOException {
        
    	System.out.println("data provider called");
    	 // Get parameters from testng.xml
        String excelFilePath = context.getCurrentXmlTest().getParameter("registerExcelFilePath");
        String sheetName = context.getCurrentXmlTest().getParameter("registerSheetName");
        
    	ExcelUtil xlUtil = new ExcelUtil(excelFilePath);
        xlUtil.openSheet(sheetName);
        
        // Get number of rows and columns
        int rowCount = xlUtil.getRowsCount();
        int colCount = xlUtil.getMaxColumnCount();
        
        // Create Object array & skipping heading row
        Object[][] data = new Object[rowCount-1][colCount];
        
        // Read data from Excel (skipping header row)
        for (int i = 1; i < rowCount; i++) {
            for (int j = 0; j < colCount-1; j++) { // 1 col less to exclude last Actual status cell
                data[i - 1][j] = xlUtil.getCellValue(i, j);
            }
        }

        
        // Close workbook and file stream
        xlUtil.closeWorkbook();
        
        System.out.println("data provider closed");
        return data;
    }
    @DataProvider(name = "loginData")
    public Object[][] getLoginData(ITestContext context) throws IOException {
    	
    	System.out.println("data provider called");
    	// Get parameters from testng.xml
    	String excelFilePath = context.getCurrentXmlTest().getParameter("loginExcelFilePath");
    	String sheetName = context.getCurrentXmlTest().getParameter("loginSheetName");
    	
    	ExcelUtil xlUtil = new ExcelUtil(excelFilePath);
    	xlUtil.openSheet(sheetName);
    	
    	// Get number of rows and columns
    	int rowCount = xlUtil.getRowsCount();
    	int colCount = xlUtil.getMaxColumnCount();
    	
    	// Create Object array & skipping heading row
    	Object[][] data = new Object[rowCount-1][colCount];
    	
    	// Read data from Excel (skipping header row)
    	for (int i = 1; i < rowCount; i++) {
    		for (int j = 0; j < colCount-1; j++) { // 1 col less to exclude last Actual status cell
    			data[i - 1][j] = xlUtil.getCellValue(i, j);
    		}
    	}
    	// Close workbook and file stream
    	xlUtil.closeWorkbook();
    	
    	System.out.println("data provider closed");
    	return data;
    }
}
