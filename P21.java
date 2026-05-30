package StreamProgarm;

import java.util.Arrays;
import java.util.List;

// Filter names with more than 4 characters.
public class P21 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    List<String>al=Arrays.asList("Apple","Bannana","Pineapple","Chiku","Guava");
    al.stream().filter(i->i.length()>4).forEach(System.out::println);
	}

}
