package com.parameters;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {
	private Sheet sheet;
	private Workbook workbook;
	
	public ExcelReader(String filePath,String sheetName) {
		try {
			FileInputStream fis = new FileInputStream(filePath);
			Workbook wb = new XSSFWorkbook(fis);
			sheet = wb.getSheet(sheetName);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public String getCellData(int rowNum, String columnName) {
		Row row = sheet.getRow(0);
		int colNum = -1;

		for (int i = 0; i < row.getLastCellNum(); i++) {
			if (row.getCell(i).getStringCellValue().trim().equals(columnName.trim())) {
				colNum = i;
			}
		}

		Row dataRow = sheet.getRow(rowNum);
		return dataRow.getCell(colNum).toString();
	}
	
	
	public static Map<String, String> getGlobalRow(String excelPath,String sheetName){
		List<Map<String,String>> globalData = getData(excelPath,sheetName);
		return globalData.get(1);
	}
	// Returns list of maps: each map = columnName -> value
	public static List<Map<String, String>> getData(String excelPath, String sheetName) {
		List<Map<String, String>> dataList = new ArrayList<>();
		try(FileInputStream fis = new FileInputStream(excelPath);
			Workbook workbook = new XSSFWorkbook(fis)){
			Sheet sheet = workbook.getSheet(sheetName);
			if (sheet == null)
				return dataList;
			Row headerRow = sheet.getRow(0);
			int lastRow = sheet.getLastRowNum();
			int lastCol = headerRow.getLastCellNum();
			
			for (int r = 1; r <= lastRow; r++) {
				Row row = sheet.getRow(r);
				if (row == null)
					continue;
				Map<String, String> map = new LinkedHashMap<>();
				for (int c = 0; c < lastCol; c++) {
					Cell headerCell = headerRow.getCell(c);
					if (headerCell == null)
						continue;
					String key = headerCell.getStringCellValue().trim();
					Cell cell = row.getCell(c);
					String value = "";
					if(cell != null) {
						switch (cell.getCellType()) {
						case STRING:
							value = cell.getStringCellValue();
							break;
						case NUMERIC:
							value = String.valueOf(cell.getNumericCellValue());
							break;
						case BOOLEAN:
							value = String.valueOf(cell.getBooleanCellValue());
							break;
						case FORMULA:
							value = cell.getCellFormula();
							break;
						default:
							value = cell.toString();
						}		
					}
					map.put(key,value);
				}
				dataList.add(map);
			}
		}catch(IOException e) {
			e.printStackTrace();
		}
		
		return dataList;
	}
	
	public static List<Map<String, String>> getRowByTag(String excelPath, String sheetName,String testCaseID) {
		List<Map<String, String>> allRows= getData(excelPath, sheetName);
		List<Map<String, String>> matchingRows= new ArrayList<>();
		
		if (allRows==null ||allRows.isEmpty()) {
			return matchingRows;
		}
	
		for (Map<String, String> row : allRows) {
			String testID = row.getOrDefault("TestCaseID","").trim();
			if (testID!=null && testID.equalsIgnoreCase(testCaseID)) {
				System.out.println(row.get("Username"));
				matchingRows.add(row);
			}
		}
		System.out.println(matchingRows);
		return matchingRows;
	}
	
//	public static Map<String, String> getRowByTag(String excelPath, String sheetName, String tagName){
//
//		List<Map<String, String>> all= getData(excelPath, sheetName);
//
//		for(Map<String, String> row: all) {
//
//			String tag = row.get("TestCaseID");
//
//			if(tag != null && tag.equalsIgnoreCase(tagName)) {
//
//				return row;
//
//			}
//
//		}
//
//		return null;
//
//	}
 
	
	
}
