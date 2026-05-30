package StreamProgarm;

import java.util.ArrayList;
import java.util.List;

public class P10{
//Remove null values from a list.
	public static void main(String[] args) {
		// TODO Auto-generated method stub
ArrayList<Integer>al=new ArrayList<>();
al.add(10);
al.add(20);
al.add(null);
al.add(null);
al.add(20);
List res=al.stream().filter(i->i!=null).toList();
System.out.println(res);

	}

}
