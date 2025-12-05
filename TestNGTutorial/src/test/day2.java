package test;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class day2 {

	@Test
	public void Demo()
	{
		System.out.println("hello");
	}
	@Test(groups= {"Smoke"})
	public void SecondTest()
	{
		System.out.println("bye");
	}
	@Test
	public void CarLoan()
	{
		System.out.println("Car loan");
	}
	@AfterTest
	public void mobileLoan()
	{
		System.out.println("In first folder i am gonna print at last");
	}
	
	@Test(groups= {"Smoke"})
	public void BeforeTestExecute()
	{
		System.out.println("I will execute first in this test folder");
	}
}
