public class Q6_ClearLastBit {
   public static int ClearlastBit(int n, int i){
        int bitMask=~(0)<<i;
        int Bitmask=(n & bitMask);
    return Bitmask;
   }
    public static void main(String[] args) {
        System.out.println(ClearlastBit(15, 2));
    }
}
