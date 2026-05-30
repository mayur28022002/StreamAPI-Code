package StreamProgarm;

import java.util.Arrays;
import java.util.List;

//Find average of numbers in a list.
public class P17 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    List<Integer>al=Arrays.asList(10,20,30);
    double avg=al.stream().mapToInt(i->i).average().orElse(0);
    System.out.println(avg);
	}

}
