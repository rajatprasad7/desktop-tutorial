package Testcase;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import PageObjectModel.Account;
import PageObjectModel.Document;
import Utilis.Excel;

public class DocumentTest extends Baseclass {
	@Test(dataProvider = "DataPro")
	public void Test2(String File,String Document,String Revision,String Active) {
		Account ac=new Account(driver);
		ac.Create();
		Document uj=new Document(driver);
		 uj.Dead();
		 uj.File(File);
		 uj.Document(Document);
		 uj.Revision(Revision);
		 uj.Active(Active);
		 uj.Button();
	}

	@DataProvider(name = "DataPro")
	public String[][] getData() throws Exception {
	    String filePath = "C:\\Users\\rajat\\Desktop\\DATACRM.xlsx";
	    String[][] data = Excel.getExcelData(filePath, "Sheet8");
	    String[][] newData = new String[data.length][4];
	    String dummyFilePath = new java.io.File("test_file.txt").getAbsolutePath();
	    for (int i = 0; i < data.length; i++) {
	        newData[i][0] = dummyFilePath; // File
	        newData[i][1] = data[i][0];    // Document (Komalf)
	        newData[i][2] = data[i][2];    // Revision (234d)
	        newData[i][3] = data[i][1];    // Active (30-May-2026)
	    }
	    return newData;
	}

	}
