package StreamProgarm;

import java.util.ArrayList;

//Find the first element that starts with "z".
public class P6{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  ArrayList<String>al=new ArrayList<>();
  al.add("abc");
  al.add("azzz");
  al.add("apllzz");
  al.add("xz");
  al.stream().filter(i->i.endsWith("z")).forEach(System.out::println);
	}

}