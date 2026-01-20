package com.crm.FileUtility;


import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory; 

	public class ReadFromExcelInt {
		public static int [][] readExcel(String path) throws EncryptedDocumentException, IOException

		{         //path fetch of 
		      FileInputStream fis=new FileInputStream(path);	
		      Workbook wb= WorkbookFactory.create(fis);
		      
		       Sheet sh = wb.getSheet("prime");
		     //Sheet sh = wb.getSheet("Sheet2");
//		      Sheet sh = wb.getSheet("consicutive");
//		     System.out.println("Number of sheets: " + wb.getNumberOfSheets());
//		     System.out.println("Sheet names:");
//		     for (int i = 0; i < wb.getNumberOfSheets(); i++) {
//		         System.out.println(wb.getSheetName(i));
//		     }

		        
		       int row=sh.getPhysicalNumberOfRows();
		      int column = sh.getRow(0).getPhysicalNumberOfCells();
		      
		       System.out.println("Number of rows"+row+"Number of column"+column); 
		       
		      int num[][]=new int [row][column];
		      
		      for (int i = 0; i < row; i++) 
		      {
			    for (int j = 0; j < column; j++) 
			    {
				  num[i][j]=(int) sh.getRow(i).getCell(j).getNumericCellValue();
				  //System.out.println(num[i][j]);
				  
			   }
		     }
		      return num;
		    
		}

	}


