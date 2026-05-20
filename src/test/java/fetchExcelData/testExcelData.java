package fetchExcelData;

import java.io.IOException;

public class testExcelData {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		String[][] datatesting =getData.testData("DataTest", "Data");
		
		for(int i=1;i<datatesting.length;i++) {
			
			String user=datatesting[i][0];//test@gmail.com
			String password=datatesting[i][1];//Test123
			
			System.out.print(user+"  ");
			System.out.println(password);
		}
			
			
			}


	}


