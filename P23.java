package StreamProgarm;

import java.util.Arrays;
import java.util.List;

//. Find duplicate elements in a list.
public class P23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   List<Integer>al=Arrays.asList(10,20,30,30,40,50);
   al.stream().distinct().forEach(System.out::println);
	}

}
