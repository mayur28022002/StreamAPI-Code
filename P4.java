package StreamProgarm;
import java.util.ArrayList;

//Convert all strings to lowercase
public class P4 {
public static void main(String[] args) {
	ArrayList<String>al=new ArrayList<>();
	al.add("Karan");
	al.add("Arjun");
	al.add("Allen");
	al.add("King");
	al.add("Mark");
	al.stream().map(i->i.toLowerCase()).forEach(System.out::println);
}
}
