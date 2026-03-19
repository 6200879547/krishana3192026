package testCasePackage;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


import pageObject.Login;
import utilityPackage.DataDrivenTesting;

@Test(dataProvider="Datapro")
public class TestCase extends BaseClass
{
	@Test
	 void openbrowser(String username ,String userpass)
	{
		Login lc=new Login(driver);
		lc.user_name(username);
		log1.info("user entered the name");
		lc.user_password(userpass);
		log1.info("user entered the password");
		lc.user_submit();
		log1.info("user clicked on submit button");
	String target=	lc.user_loginSuccessfull();
		Assert.assertEquals(target,"Logged In Successfully");
		
	}
	@DataProvider(name="Datapro")
	public String [][]Searchdata() throws Exception
	{
		String filename="C:\\Users\\DELL\\Desktop\\Book1.xlsx";
		int row=DataDrivenTesting.getRowCount(filename, "sheet1");
		int cells=DataDrivenTesting.getColCount(filename, "sheet1");
		
		String Logindata[][]=new String[row-1][cells];
		for(int i=1;i<row;i++)
		{
			for(int j=0;j<cells;j++)
			{
				Logindata[i-1][j]=DataDrivenTesting.getCellValue(filename, "sheet1", i, j);
			}
		}
		return Logindata;
	}


}
