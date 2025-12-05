package com.example.tests;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;

import java.util.ArrayList;

import org.testng.annotations.AfterMethod;

public class NewTest {
  @Test
  public void f() {
	  ArrayList<String> names = new ArrayList<String>();
		names.add("Aman");
		names.add("Anuj");
		names.add("Kamal");
		names.add("Anjana");
		names.add("Abbu");
		int count=0;
		for(int i=0; i<names.size() ;i++)
		{
			String actual=names.get(i);
			if(actual.startsWith("A"))
			{
				count++;
			}
		}
		System.out.println(count);
  }
  @BeforeMethod
  public void beforeMethod() {
  }

  @AfterMethod
  public void afterMethod() {
  }

}
