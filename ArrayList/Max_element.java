import java.util.ArrayList;

public class Max_element {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(20);
        list.add(14);
        list.add(5);
        list.add(9);

        int max=Integer.MIN_VALUE;

        for(int i=0; i<list.size(); i++){
          //  if(max<list.get(i)){
            //    max=list.get(i);

                max=Math.max(max, list.get(i));
            //}
            
        }
        System.out.println(max);
    }
    
}
