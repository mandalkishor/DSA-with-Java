import java.util.ArrayList;

public class Basic {

    public static void main(String[] args) {
        // create ArrayList
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<String> str = new ArrayList<>();
        ArrayList<Float> flt = new ArrayList<>();
        // 1.)add element --O(1) time complexity for each element
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        list.add(1, 9); // time=O(n)

        System.out.println(list);

        // 2.) get element operatin --O(1) time comlexity
        int element = list.get(2);
        System.out.println(element);

        // 3.) Delete/Remove operation --O(n)
        list.remove(2);
        System.out.println(list);

        // 4.) set element --O(n)
        list.set(2, 10);
        System.out.println(list);

        // 5.) contains --O(n)
        System.out.println(list.contains(1));
        System.out.println(list.contains(12));

        // Size of ArrayList
        System.out.println(list.size());

        // print element
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }
        System.out.println();

    }
}