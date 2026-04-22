import java.util.Arrays;

public class inbuildSorting {
    public static void printArray(int arr[]){
      for(int i=0; i<arr.length; i++){
        System.out.print(arr[i]+" ");
      }
    }
    public static void main(String[] args) {
        int arr[]={4,5,3,2,1};
        Arrays.sort(arr);
        printArray(arr);
        Arrays.sort(arr,0,3);
        System.out.println();
        printArray(arr);
    }
}
