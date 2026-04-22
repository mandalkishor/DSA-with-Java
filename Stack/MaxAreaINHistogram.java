import java.util.Stack;

public class MaxAreaINHistogram {
    public static int maxArea(int arr[]){
        int maxarea=0;
        int n=arr.length;
        int nsl[]=new int[n];
        int nsr[]=new int[n];
        //next smaller right O(n)
         Stack<Integer>s=new Stack<>();
         for(int i=arr.length-1; i>=0; i--){
            while(!s.isEmpty() && arr[s.peek()]>=arr[i]){
                s.pop();
            }
            if(s.isEmpty()){
                nsr[i]=arr.length;
            }
            else{
                nsr[i]=s.peek();
            }
            s.push(i);
         }
        //next smaaler left O(n)
       s=new Stack<>();
       for(int i=0; i<arr.length; i++){
        while(!s.isEmpty() && arr[s.peek()]>=arr[i]){
            s.pop();
        }
        if(s.isEmpty()){
            nsl[i]=-1;
        }
        else{
            nsl[i]=s.peek();
        }
        s.push(i);
     }
        //find max area
        for(int i=0; i<arr.length; i++){
            int height=arr[i];
            int width=nsr[i]-nsl[i]-1;
            int currArea=height*width;
            maxarea=Math.max(maxarea, currArea);
        }
        return maxarea;

    }

    public static void main(String[] args) {
       // int arr[] = { 2, 1, 5, 6, 2, 3 };
        int arr[]={6,2,5,4,5,1,6};
        System.out.println(maxArea(arr));

    }
}