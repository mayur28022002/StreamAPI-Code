package StreamProgarm;

import java.util.ArrayList;

//Find the maximum value from a list
public class P14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     ArrayList<Integer>al=new ArrayList<>();
     al.add(10);
     al.add(20);
     al.add(30);
     al.add(40);
     int max=al.stream().max(Integer::compare).get();
     System.out.println(max);
	}

}
