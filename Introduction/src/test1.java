import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Stream;

import org.testng.Assert;
import org.testng.annotations.Test;

public class test1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Regular();
		streamFilter();
		Stream.of("Aman","Anshul","Neeraj","Abhishek").filter(s->s.length()>4).forEach(s->System.out.println(s));
		Stream.of("Kamal","Rajwant","Suresh","Sarvesh").filter(s->s.contains("e")).forEach(s->System.out.println(s));
		Stream.of("Aman","Anshul","Neeraj","Abhishek").filter(s->s.startsWith("A")).sorted().map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		//Merging Two ArrayLists using Streams
		ArrayList<String> list1 = new ArrayList<>(Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve"));
        ArrayList<String> list2 = new ArrayList<>(Arrays.asList("Frank", "Grace", "Hannah", "Ivan", "Judy"));
		Stream<String> merged=Stream.concat(list1.stream(), list2.stream());
		//merged.sorted().filter(s->s.startsWith("B")).forEach(s->System.out.println(s));
		boolean Flag=merged.anyMatch(s->s.equalsIgnoreCase("Hannah"));
		System.out.println(Flag);
		Assert.assertTrue(Flag);
	}
	public static void Regular()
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
	public static void streamFilter()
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
