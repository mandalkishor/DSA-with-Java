public class BuyShellStck {
    public static int BuyShellstock(int prices[]){
        int byprices=Integer.MAX_VALUE;
        int  Maxprofits=0;
        for(int i=0; i<prices.length; i++){
            if(byprices<prices[i]){
                int profit=prices[i]-byprices;
                Maxprofits=Math.max(profit, Maxprofits);
            }
            else
            byprices=prices[i];
        }
        return Maxprofits;
    }
    public static void main(String[] args) {
        int prices[]={7,1,5,3,6,4};
        System.out.println(BuyShellstock(prices));
    }
}
