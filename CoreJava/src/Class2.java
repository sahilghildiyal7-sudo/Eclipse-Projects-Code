import org.testng.annotations.Test;

public class Class2 extends Class1 {
	@Test
	public void SecondMethod()
	{
		int b=3 ;
		NewClass construc = new NewClass(b);
		System.out.println(construc.increment());
		System.out.println(construc.decrement());
		//MultiplicationTestCases test = new MultiplicationTestCases(b,);
		System.out.println(construc.multiplication4());
		System.out.println(construc.multiplication5());
		
		
	}


}
