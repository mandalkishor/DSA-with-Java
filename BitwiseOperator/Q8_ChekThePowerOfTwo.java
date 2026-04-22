public class Q8_ChekThePowerOfTwo {
    public static boolean CheckThePoerOfTwo(int n){
        return (n & (n-1))==0;
    }
    public static void main(String[] args) {
        System.out.println(CheckThePoerOfTwo(8));
        System.out.println(7);
    }
}
