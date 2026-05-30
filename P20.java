package StreamProgarm;

import java.util.Arrays;
import java.util.List;

//Get a list of cube of numbers and cube are only even number
public class P20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   List<Integer>li=Arrays.asList(1,2,3,4,5);
   li.stream().map(i->i*i*i).filter(i->i%2==0).forEach(System.out::println);
	}

}
