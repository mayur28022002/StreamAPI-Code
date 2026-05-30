package StreamProgarm;

import java.util.ArrayList;

//Count elements greater than a given number
public class P7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     ArrayList<Integer>al=new ArrayList<>();
     al.add(10);
     al.add(22);
     al.add(25);
     al.add(26);
     al.add(24);
     long res= al.stream().filter(i->i>20).count();
     System.out.println(res);
     
	}

}
