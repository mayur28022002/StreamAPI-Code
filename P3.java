package StreamProgarm;

import java.util.ArrayList;

// Convert all strings to uppercase.
public class P3 {
  public static void main(String[] args) {
	ArrayList<String>al=new ArrayList<>();
	al.add("Karan");
	al.add("Arjun");
	al.add("Allen");
	al.add("King");
	al.add("Mark");
	al.stream().map(i->i.toUpperCase()).forEach(System.out::println);
}
}
