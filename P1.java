package StreamProgarm;
// Print all even numbers from a list
import java.util.ArrayList;

public class P1 {
public static void main(String[] args) {
 ArrayList<Integer>al=new ArrayList<>();
 al.add(10);
 al.add(20);
 al.add(30);
 al.add(40);
 al.add(55);
 al.stream().filter(i->i%2==0).forEach(System.out::println);
 
 
}
}
