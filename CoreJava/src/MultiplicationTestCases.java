import org.testng.annotations.Test;

public class MultiplicationTestCases {
	//Global variable
	int a;
	
//Super Constructor	
public MultiplicationTestCases(int b) {
		// TODO Auto-generated constructor stub
	this.a=b;
	
	}
@Test
public int multiplication4()
{
a=a*4;
return a;
}

@Test
public int multiplication5()
{
a=a*5;	
return a;
}
}
