package test;

import org.testng.annotations.AfterTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class day1 {
    @Parameters({("Name")})
	@Test
	public void Demo(String secondparavalue)
	{
		System.out.println("hello");
		System.out.println(secondparavalue);
	}
	@Parameters({"URL"})
	@Test
	public void SecondTest(String urlvalue)
	{
		System.out.println("bye");
		System.out.println(urlvalue);
	}
	
	@AfterTest
	public void AfterTestExecute()
	{
		System.out.println("i will execute at last in this folder");
	}
	@DataProvider
	public Object[][] getData()
	{
		//Create multi di array for storing three d/t username and password
		
		Object[][] data = new Object[3][2];
		//First username and password
		data[0][0]="Sahil";
		data[0][1]="sahil@123";
		
		//Second Username and password
		data[1][0]="Gaurav";
		data[1][1]="Gaurav@123";
		
		//Third Username and password
		data[2][0]="Akshat";
		data[2][1]="Akshat@123";
		return data;
		
	}
    @Test(dataProvider="getData")
    public void UseOfGetDataAnnotation(String username,String password)
    {
    	System.out.println(username);
    	System.out.println(password);
    }
	
}
