import java.util.ArrayList;

import org.testng.annotations.Test;

public class test2 {
	@Test
	public void Regular()
	{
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
	@Test
	public void streamFilter()
	{
		ArrayList<String> names = new ArrayList<String>();
		names.add("Aman");
		names.add("Anuj");
		names.add("Kamal");
		names.add("Anjana");
		names.add("Abbu");
		Long co=names.stream().filter(s->s.startsWith("A")).count();
		System.out.println(co);
	}
}