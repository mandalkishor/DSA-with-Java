public class SumFirstNaturNum {
    public static int Sum(int n){
        if(n==1){
        return 1;
        }
        int sum1=Sum(n-1);
        int sum=n+Sum(n-1);
        return sum;
    }
    public static void main(String[] args) {
        int n=4;
        System.out.println(Sum(n));
    }
}
