public class KadanesAlgo {
    public static void kadanes(int num[]){
        int Cursum=0;
        int Maxsum=Integer.MIN_VALUE;
        for(int i=0; i<num.length; i++){
            Cursum+=num[i];
            if(Cursum<0){
                Cursum=0;
            }
             Maxsum=Math.max(Cursum,Maxsum);
        }
        System.out.println("max subarray sum= "+ Maxsum);
    }
public static void main(String[] args) {
    int num[]={-2,-3,4,-1,-2,1,5,-3};
    kadanes(num);
}
}
