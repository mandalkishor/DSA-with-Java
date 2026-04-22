public class FriendsPair {
    public static int wayOfPair(int n){
        //base case
if(n==1 || n==2){
    return n;
}

        //for single pair
     int fnm1=wayOfPair(n-1);

     //pair
     int fnm2=wayOfPair(n-2);
     int pairWays=(n-1)*fnm2;

     //TotalWays
     int totalWays=fnm1+pairWays;
     return totalWays;
    }

    public static void main(String[] args) {
    System.out.println(wayOfPair(4));
    }
}
