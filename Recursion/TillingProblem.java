public class TillingProblem {
    public static int Tilling(int n){
        //base case
     if(n==0 || n==1){
        return 1; 
     }
    //kaam
    // for vertical
  //  int fnm1=Tilling(n-1);

    // for horizontal
   // int fnm2=Tilling(n-2);
 //int ways=fnm1+fnm2;
  //  return ways;

    return Tilling(n-1)+Tilling(n-2);   
 }
    public static void main(String[] args) {
        System.out.println(Tilling(4));
    }
}
