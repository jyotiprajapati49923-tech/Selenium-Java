package business.logic;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

	public List<Map<String,String>> readExcel(String path) {
		List<Map<String, String>> list=null;
		try {
			FileInputStream fis = new FileInputStream(path);
//			HSSFWorkbook w = new HSSFWorkbook(fis);
//			HSSFSheet s = w.getSheetAt(0);
			Workbook wb = WorkbookFactory.create(new File("E:\\Programming\\testdata.xlsx"));
		    Sheet s = wb.getSheetAt(0);
//			XSSFWorkbook w = new XSSFWorkbook(fis); 
//			XSSFSheet s = w.getSheetAt(0);
			int totalRows = s.getPhysicalNumberOfRows(); 
			System.out.println("total no of rows >>>>"+totalRows);
			list = new ArrayList<>(); 
			for(int i=0; i<s.getLastRowNum(); i++) {
				Map<String , String> map = new HashMap<>();
				String username = s.getRow(i).getCell(0).getStringCellValue();
				String password = s.getRow(i).getCell(1).getStringCellValue();
				map.put("usrname", username);
				map.put("Password", password);
			    list.add(map);
			    System.out.println(username+"  "+password);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return list;
		
	}
	
	public static void main(String[] args) throws IOException {
		ExcelReader e = new ExcelReader();
		List<Map<String, String>> list = e.readExcel("E:/Programming/testdata.xlsx");
		for(int i=0; i<list.size(); i++) {
			System.out.println("Username: "+list.get(i).get("username"));
			System.out.println("Password: "+list.get(i).get("password"));
		}
	}
	
	
}
