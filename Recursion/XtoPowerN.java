public class XtoPowerN {
    public static int Power(int x, int n){
        if(n==1){
            return x;
        }
        int xtopownm1=Power(x, n-1);
        int xtopwn=x * xtopownm1;
        return xtopwn;
    }
  // Log(n) times
    public static int OptimizePower(int a, int n){
        if(n==1){
            return a;
        }
        int sq_power=OptimizePower(a, n/2);
        int halfPower=sq_power  * sq_power;
        if(n%2!=0){
          halfPower= a * halfPower;
        }  
    return halfPower;
    }
    public static void main(String[] args) {
        System.out.println(Power(2, 10));
        System.out.println(OptimizePower(2, 10));
    }
}
