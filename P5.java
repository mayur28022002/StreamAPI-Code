package StreamProgarm;

import java.util.ArrayList;

// Find the first element that starts with "A".
public class P5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     ArrayList<String>al=new ArrayList<>();
     al.add("Karan");
     al.add("Arjun");
     al.add("Atharav");
     al.add("Aditya");
     al.stream().filter(i->i.startsWith("A")).forEach(System.out::println);
	}

}
