public class Q5_Update_ith_bit {
    public static int ClearIthBit(int n, int i){
        int bitMask=~(1<<i);
        return n & bitMask;
    }
    public static int UpdateIthBit(int n , int i, int newBit){
        n=ClearIthBit(n, i);
        int Bitmask=newBit<<i;
        return n | Bitmask;
    }
public static void main(String[] args) {
    System.out.println(UpdateIthBit(10, 2, 1));
}

}
