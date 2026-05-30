package StreamProgarm;

import java.util.ArrayList;

public class P8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   ArrayList<Integer>al=new ArrayList<>();
   al.add(10);
   al.add(50);
   al.add(56);
   al.add(58);
   boolean res=al.stream().anyMatch(i->i%5==0);
   System.out.println(res);
	}

}
