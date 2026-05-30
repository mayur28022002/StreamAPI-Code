package StreamProgarm;

import java.util.Arrays;
import java.util.List;

// Find second highest number in a list.
public class P22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   List<Integer>al=Arrays.asList(10,20,30,50);
   int highest=al.stream().distinct().sorted((a,b)->b-a).skip(1).findFirst().orElseThrow();
   System.out.println("Second Highest Digit is -"+highest);
	}

}
