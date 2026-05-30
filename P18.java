package StreamProgarm;

import java.util.Arrays;
import java.util.List;

//Find product of all numbers
public class P18 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     List<Integer>al=Arrays.asList(10,20,30);
     int product=al.stream().reduce(1,(a,b)->a*b);
     System.out.println("Product ="+product);
	}

}
//✔ Step-by-step multiplication:
//
//Start with identity = 1
//
//1 × 10 = 10
//
//10 × 20 = 200
//
//200 × 30 = 6000