public class PrintDecresingNum {
    public static void PrintNUm(int n){
        if(n==1){
            System.out.println(n);
            return;
        }
        System.out.print(n+" ");
        PrintNUm(n-1);
    }
    public static void main(String[] args) {
        int n=10;
       PrintNUm(n); 
    }
}
