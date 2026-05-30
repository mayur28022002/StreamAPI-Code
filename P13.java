package StreamProgarm;
import java.util.ArrayList;

import java.util.Comparator;
import java.util.List;

public class P13 {

    public static void main(String[] args) {

        ArrayList<Integer> al = new ArrayList<>();
        al.add(12);
        al.add(25);
        al.add(35);
        al.add(40);

        List<Integer> sorted = al.stream()
                                 .sorted(Comparator.reverseOrder())
                                 .toList();

        System.out.println(sorted);
    }
}
