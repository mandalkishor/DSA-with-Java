public class FibonacciSeries {
    public static int Fibn(int n){
        if(n==0){
            return 0;
        }
        if(n==1){
            return 1;
        }
        int fibnm1=Fibn(n-1);
        int fibnm2=Fibn(n-2);
        int finN=fibnm1+fibnm2;
        return finN;
    }
    public static void main(String[] args) {
        int n=6;
        System.out.println(Fibn(n));
    }
}
