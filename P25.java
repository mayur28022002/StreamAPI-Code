package StreamProgarm;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class P25 {
 public static void main(String[] args) {
	List<String>li=new ArrayList<>();
	li.add("karan");
	li.add("Arjun");
	li.add("Allen");
	li.add("Mark");
	li.stream().sorted(Comparator.reverseOrder()).toList().forEach(System.out::println);

 }
}
