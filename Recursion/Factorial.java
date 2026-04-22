public class Factorial {
    public static int PrintFact(int n){
        if(n==0){
        return 1;
        }
        int fnm1=PrintFact(n-1);
        int fn=n*PrintFact(n-1);
        return fn;
    }
    public static void main(String[] args) {
        int n=5;
       System.out.println(PrintFact(n));

    }
}
