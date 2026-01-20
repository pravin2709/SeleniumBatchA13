package Assignments;

	import java.io.IOException;

	import org.apache.poi.EncryptedDocumentException;
	import org.testng.annotations.Test;

	import com.crm.FileUtility.ReadFromExcelInt;



	public class Assignment1 
	{

		@Test()
		public void reciever() throws EncryptedDocumentException, IOException
		{
			int[][] arr = ReadFromExcelInt.readExcel("C:\\Users\\jangl\\OneDrive\\Desktop\\Assignment.xlsx");
			for (int i = 0; i < arr.length; i++) {
	            for (int j = 0; j < arr[i].length; j++) {

	                if (isPrime(arr[i][j])) {
	                    System.out.println(arr[i][j]);
	                }
	            }
	        }
		}
	    public static boolean isPrime(int num) {
	        if (num <= 1)
	            return false;

	        for (int i = 2; i <= Math.sqrt(num); i++) {
	            if (num % i == 0)
	                return false;
	        }
	        return true;
	    }

	}


