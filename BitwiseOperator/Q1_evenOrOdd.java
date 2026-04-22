public class Q1_evenOrOdd {
    public static void evenOrOdd(int n){
        int bitMask=1;
        if ((n & bitMask)==0){
          System.out.println("No. is Even.");
        }
        else{
            System.out.println("No. is Odd");
        }
    }
    public static void main(String[] args) {
        evenOrOdd(3);
        evenOrOdd(4);
    }
}
