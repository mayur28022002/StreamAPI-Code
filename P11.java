package StreamProgarm;

import java.util.ArrayList;
import java.util.List;

// Remove empty strings from a list.
public class P11 {

    public static void main(String[] args) {
        ArrayList<String> al = new ArrayList<>();
        al.add("Karan");
        al.add("");
        al.add("Arjun");
        al.add("Allen");
        al.add("King");

        List<String> res = al.stream()
                             .filter(i -> !i.trim().isEmpty())
                             .toList();

        System.out.println(res);
    }
}
