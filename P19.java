package StreamProgarm;

import java.util.ArrayList;
import java.util.List;

// Get a list of square of numbers.
public class P19 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    List<Integer>al=new ArrayList<Integer>();
    al.add(10);
    al.add(20);
    al.add(30);
    al.add(4);
    al.stream().map(i->i*i).forEach(System.out::println);
	}

}
