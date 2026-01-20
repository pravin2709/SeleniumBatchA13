package Assignments;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.crm.FileUtility.ReadFromExcelInt;

public class Assignment2 {

	@Test()
	public void reciever() throws EncryptedDocumentException, IOException
	{
		//even odd
		int[][] arr = ReadFromExcelInt.readExcel("C:\\Users\\jangl\\OneDrive\\Desktop\\Assignment.xlsx");
		for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {

                if (evenOdd(arr[i][j])) {
                    System.out.println(arr[i][j]+" Number is even");
                }
                else if(!evenOdd(arr[i][j])) 
                {
                	System.out.println(arr[i][j]+" number is Odd");
                }
            }
        }
}
	public boolean evenOdd(int num)
	{
		for (int i = 0; i < num; i++) {
			if(num%2==0)
			{
				return true;
			}
			else
			{
				return false;
			}
		}
		return false;
	}
}
