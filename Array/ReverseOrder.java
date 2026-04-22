import java.util.Collections;
import java.util.Arrays;

public class ReverseOrder {
public static void ReverseArrayOrder(Integer arr[]){
    for(int i=0; i<arr.length; i++){
        System.out.print(arr[i]+" ");
    }
}

    public static void main(String[] args) {
       Integer arr[]={4,5,1,3,2};
      // Arrays.sort(arr, Collections.reverseOrder());
      // ReverseArrayOrder(arr);
       System.out.println();
       Arrays.sort(arr, 0, 3, Collections.reverseOrder());
       ReverseArrayOrder(arr);

    }
}
