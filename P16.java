package StreamProgarm;

import java.util.Arrays;
import java.util.List;

public class P16 {
//. Find sum of all numbers in a list.
	public static void main(String[] args) {
		// TODO Auto-generated method stub
    List<Integer>al=Arrays.asList(10,20,30,40);
    int sum=al.stream(). mapToInt(i->i).sum();
    System.out.println("Sum = "+sum);
    
	}

}
