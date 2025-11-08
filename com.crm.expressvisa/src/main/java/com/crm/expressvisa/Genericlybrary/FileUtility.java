package com.crm.expressvisa.Genericlybrary;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility {

	public String readDatafromProperty(String key) throws IOException {
		FileInputStream fis=new FileInputStream(ipathconstants.Propertypath);
		Properties p=new Properties();
		p.load(fis);
		String DATA = p.getProperty(key);
		return DATA;

	}
	public String ReadDataFromExcel(String sheetname,int rownum,int colnum) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream(ipathconstants.xlshit);
		Workbook wb = WorkbookFactory.create(fis);
		String exData = wb.getSheet(sheetname).getRow(rownum).getCell(colnum).getStringCellValue();
		return exData;
	}
}
