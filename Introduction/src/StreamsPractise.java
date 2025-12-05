import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


public class StreamsPractise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		namesToUpperCase();
		System.out.println("********");
		nameStartsWithA();
		System.out.println("********");
		Length();
		System.out.println("$$$$$$$");
		Longerthen4();
	}
	
	public static void namesToUpperCase()
	{
		List<String> names = Arrays.asList("alice", "bob", "charlie");
		List<String> list=names.stream().map(s->s.toUpperCase()).collect(Collectors.toList());
		list.forEach(s->System.out.println(s));
	}
    
	public static void nameStartsWithA()
	{
		
		List<String> names = Arrays.asList("Alice", "Andrew", "Bob", "Charlie", "Amanda");
		names.stream().filter(s->s.startsWith("A")).forEach(s->System.out.println(s));
	}
	public static void Length()
	{
		List<String> words = Arrays.asList("apple", "banana", "cherry");
		List<Integer> list=words.stream().map(s->s.length()).collect(Collectors.toList());
		System.out.println(list);

	}
	public static void Longerthen4()
	{
		List<String> names = Arrays.asList("John", "Mike", "Chris", "Anna", "Tommy");
		//Long total=names.stream().filter(s->s.length()>4).count();
		//System.out.println(total);
		names.stream().filter(s->s.length()>4).forEach(s->System.out.println(s));	


	}
}
