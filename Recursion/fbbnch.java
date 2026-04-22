public class fbbnch {
      public static int fibb(int n){
        if ( n==0){
            return 0;
        }
        if(n==1){
            return 1;
        }
        int fib1=fibb(n-1);
        int fib2=fibb(n-2);
        int fibN=fib1+fib2;
        return fibN;
      } 
    public static void main(String[] args) {
       int n=7;
       System.out.println(fibb(n));
    }
}
