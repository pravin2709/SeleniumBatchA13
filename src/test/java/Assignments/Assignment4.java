package Assignments;

import java.io.IOException;
import java.util.Arrays;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.crm.FileUtility.ReadFromExcelInt;

public class Assignment4 {
	//remove consicutive number
	@Test
	public void reciever1() throws EncryptedDocumentException, IOException
	{
		int[][] arr = ReadFromExcelInt.readExcel("C:\\Users\\jangl\\OneDrive\\Desktop\\Assignment.xlsx");
		//System.out.println(arr);
		String s=Arrays.deepToString(arr);
		for (int i = 0; i < s.length()-1; i++) {
			if(s.charAt(i)!=s.charAt(i+1))
			{
				System.out.print(s.charAt(i));
			}
		}
		
		
	}
}
