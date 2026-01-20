package Assignments;

import java.io.IOException;
import java.util.Arrays;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.crm.FileUtility.ReadFromExcelInt;

public class Assignment3 {
//reverse
	@Test()
	public void reciever() throws EncryptedDocumentException, IOException
	{
		int[][] arr = ReadFromExcelInt.readExcel("C:\\Users\\jangl\\OneDrive\\Desktop\\Assignment.xlsx");
		String s=Arrays.deepToString(arr);
		
		//System.out.println(s);
		for (int i =s.length()-1;i>0; i--) 
		{
			char c=s.charAt(i);
			if(c!='['&&c!=']'&&c!=',')
		 System.out.print(c);
		  
		  
		}
}
}
