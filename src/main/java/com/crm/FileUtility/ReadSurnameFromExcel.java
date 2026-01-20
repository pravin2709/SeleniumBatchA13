package com.crm.FileUtility;

	import java.io.FileInputStream;
	import java.io.IOException;

	import org.apache.poi.EncryptedDocumentException;
	import org.apache.poi.ss.usermodel.Cell;
	import org.apache.poi.ss.usermodel.Row;
	import org.apache.poi.ss.usermodel.Sheet;
	import org.apache.poi.ss.usermodel.Workbook;
	import org.apache.poi.ss.usermodel.WorkbookFactory;

	public class ReadSurnameFromExcel {

	    public static void readexcel(String path)
	            throws EncryptedDocumentException, IOException {

	        FileInputStream fis = new FileInputStream(path);
	        Workbook wb = WorkbookFactory.create(fis);

	        // Fetch Sheet5
	        Sheet sh = wb.getSheet("Sheet5");

	        int rowCount = sh.getPhysicalNumberOfRows();

	        System.out.println("SURNAMES FROM EXCEL:");
	        System.out.println("---------------------");

	        for (int i = 1; i < rowCount; i++) { // skip header row
	            Row row = sh.getRow(i);

	            if (row != null) {
	                Cell cell = row.getCell(1); // Column B → Surname

	                if (cell != null) {
	                    String surname = cell.getStringCellValue();
	                    System.out.println(surname);
	                }
	            }
	        }

	        wb.close();
	        fis.close();
	    }
	}



