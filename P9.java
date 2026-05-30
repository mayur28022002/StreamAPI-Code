package StreamProgarm;

import java.util.ArrayList;

public class P9 {
//Check if all elements are positive.
	public static void main(String[] args) {
		// TODO Auto-generated method stub
ArrayList<Integer>al=new ArrayList<>();
al.add(10);
al.add(20);
al.add(-30);
al.add(-50);
al.add(20);
boolean res=al.stream().allMatch(i->i>0);
System.out.println(res);

	}

}
