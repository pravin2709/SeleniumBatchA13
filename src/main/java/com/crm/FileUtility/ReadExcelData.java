package com.crm.FileUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ReadExcelData {
	
		@Test
		public void single() throws IOException {
			FileInputStream file = new FileInputStream("C:\\Users\\jangl\\OneDrive\\Desktop\\Testdata1.xlsx");
			Workbook wb = WorkbookFactory.create(file);// WorkbookFactory is class present in the apachi poi inside create
														// metnod is precent,
			Sheet sh = wb.getSheet("Sheet1");
			String testCaseId = sh.getRow(0).getCell(0).toString();////use toString() for convert object to normal string data
			String modulename = sh.getRow(0).getCell(1).toString();
			System.out.println(testCaseId);
			System.out.println(modulename);

		}

		@Test
		public void multiple() throws IOException {
			FileInputStream file = new FileInputStream("C:\\Users\\jangl\\OneDrive\\Desktop\\Assigment.xlsx");
			Workbook wb = WorkbookFactory.create(file);// WorkbookFactory is class present in the apachi poi inside crate
														// metnod is precent
			Sheet sh = wb.getSheet("Sheet1");
			int row = sh.getPhysicalNumberOfRows();// return the total number of rows
			int colom = sh.getRow(0).getPhysicalNumberOfCells();// return the total number of colom

			String [][] str = new String [row][colom]; //return the data in string array format
			for (int i = 0; i < row; i++) {
				for (int j = 0; j < colom; j++) {
					str[i][j] = sh.getRow(i).getCell(j).toString();
				}
			}
			for (int i = 0; i < row; i++) {
				for (int j = 0; j < colom; j++) {
					System.out.print(str[i][j]+" ");
				}
				System.out.println(" ");
			}

		}
	}



