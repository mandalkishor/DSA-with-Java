import java.util.*;
public class NextGreaterElement {
    public static void main(String[] args) {
        Stack<Integer>s=new Stack<>();
        int arr[]={6,8,0,1,3};
        int newArr[]=new int[arr.length];
for(int i=arr.length-1; i>=0; i--){
        //1)while loop
     while(!s.isEmpty() && arr[s.peek()]<=arr[i]){
        s.pop();
     }
        //2)if-else
    if(s.isEmpty()){
        newArr[i]=-1;
    }
    else{
         newArr[i]=arr[s.peek()];
        
    }
        //3)push in statck
       s.push(i);
}

       for(int i =0; i<=newArr.length-1;  i++){
        System.out.print(newArr[i]+" ");
       }
    }
}
