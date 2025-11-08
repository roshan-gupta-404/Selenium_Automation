//package utils;
//
//import java.io.File;
//import java.io.FileInputStream;
//import java.io.FileOutputStream;
//import java.io.IOException;
//
//import org.apache.poi.ss.usermodel.CellStyle;
//import org.apache.poi.ss.usermodel.DataFormatter;
//import org.apache.poi.ss.usermodel.FillPatternType;
//import org.apache.poi.ss.usermodel.IndexedColors;
//import org.apache.poi.xssf.usermodel.XSSFCell;
//import org.apache.poi.xssf.usermodel.XSSFRow;
//import org.apache.poi.xssf.usermodel.XSSFSheet;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//
//public class ExcelUtil {
//	FileOutputStream fos;
//	FileInputStream fis;
//	XSSFWorkbook workbook;
//	XSSFSheet sheet;
//	File file;
//	String filePath;
//
//	public WritingDataIntoExcel(String path) throws IOException {
//		filePath = System.getProperty("user.dir") + path;
//		file = new File(filePath);
//		
//		if (file.exists()) {
//			fis = new FileInputStream(file);
//			workbook = new XSSFWorkbook(fis);
//			fis.close(); // ✅ Close read stream before writing
//		} else {
//			workbook = new XSSFWorkbook();
//		}
//
//	}
//
//	public XSSFSheet createSheet(String sheetName) {
//		sheet = workbook.getSheet(sheetName);
//		if(sheet == null) {
//			sheet = workbook.createSheet(sheetName);
//		}
//		System.out.println("sheet is created");
//		return sheet;
//	}
//	
//	public int getRowsCount() {
//		return mySheet.getLastRowNum();
//	}
//	
//	public int getColumnCountInRow(int row) {
//		if(getRowsCount()>=1 && getRowsCount()>=row && row!=0) {
//			return mySheet.getRow(row).getLastCellNum();			
//		}
//		else {
//			return 0;
//		}
//	}
//	
//	public boolean isSheetEmpty() {
//		if(getRowsCount()>=1) return false;
//		else return true;
//	}
//	
//	
//	
//	public String getCellValue(int row, int column) {
//		try {
//			DataFormatter formatter = new DataFormatter(); // we can also use toString.
//			XSSFCell cell =  mySheet.getRow(row).getCell(column);
//			return formatter.formatCellValue(cell);
//		} catch (Exception e) {
//			return "getCellValue method error : Couldnot get the values";
//		}
//		
//	}
//	
//	public void openSheet(String sheetName) {
//		sheet = workbook.getSheet(sheetName);
//	}
//
//	public XSSFRow createRow(int rowNum) {
//		XSSFRow row = sheet.createRow(rowNum);
//		System.out.println("row is created" + rowNum);
//		return row;
//	}
//
//	public void setValuesInCell(XSSFRow row, int columnNum, String value) {
//		row.createCell(columnNum).setCellValue(value);
//		System.out.println("cell is created");
//	}
//
//	public void setFillGreen(XSSFRow row, int column) {
//		CellStyle style = workbook.createCellStyle();
//		style.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
//		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
//		row.getCell(column).setCellStyle(style);
//	}
//
//	public void setFillRed(XSSFRow row, int column) {
//		CellStyle style = workbook.createCellStyle();
//		style.setFillForegroundColor(IndexedColors.RED.getIndex());
//		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
//		row.getCell(column).setCellStyle(style);
//	}
//
//	public void saveWorkbook() throws IOException {
//		fos = new FileOutputStream(filePath);
//		workbook.write(fos);
//		fos.close();
//		System.out.println("workbook is saved");
//	}
//
//	public void closeWorkbook() throws IOException {
//		try {
//            if (fos != null) fos.close();
//            if (workbook != null) workbook.close();
//            if (fis != null) fis.close();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//	}
//}
