import java.util.ArrayList;

public class Swapping {
    public static void swapping(ArrayList<Integer> list, int indx1, int indx2) {
        // swap
        int temp = list.get(indx1);
        list.set(indx1, list.get(indx2));
        list.set(indx2, temp);
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(20);
        list.add(14);
        list.add(5);
        list.add(9);
        list.add(45);
        int indx1 = 1;
        int indx2 = 4;
        System.out.println(list);
        swapping(list, indx1, indx2);
        System.out.println(list);

    }

}
