import java.util.ArrayList;

public class Exercise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Create an ArrayList of Strings
        ArrayList<String> a = new ArrayList<>();

        // Add elements (including duplicate "apple")
        a.add("apple");
        a.add("banana");
        a.add("cherry");
        a.add("mango");
        a.add("apple");

        // Print the ArrayList
        System.out.println("ArrayList after additions: " + a);
	}

}
