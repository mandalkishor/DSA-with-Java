import java.util.ArrayList;
import java.util.Collections;

public class Sorting {
    public static void main(String[] args) {
         ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(20);
        list.add(14);
        list.add(5);
        list.add(9);
        list.add(45);

        System.out.println(list);
        //sorting Accending order
        Collections.sort(list);
        System.out.println(list);

        //sorting Deccending Order
        Collections.sort(list, Collections.reverseOrder());
        System.out.println(list);
    }
}
