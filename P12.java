package StreamProgarm;

import java.util.ArrayList;
import java.util.List;

//Sort the list in ascending order.
public class P12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    ArrayList<Integer>al=new ArrayList<>();
    al.add(30);
    al.add(20);
    al.add(30);
    al.add(40);
    List<Integer>sorted=al.stream().sorted().toList();
    System.out.println(sorted);
	}

}
