package StreamProgarm;

import java.util.ArrayList;

//Find the minimum value from a list
public class P15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     ArrayList<Integer>al=new ArrayList<>();
     al.add(10);
     al.add(20);
     al.add(30);
     al.add(40);
     int min=al.stream().min(Integer::compare).get();
     System.out.println(min);
	}

}
