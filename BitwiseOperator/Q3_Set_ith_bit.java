public class Q3_Set_ith_bit {
    public static int SetIthBit(int n, int i){
        int bitMask=1<<i;
        return n | bitMask;
    }
    public static void main(String[] args) {
        System.out.println(SetIthBit(10, 2));
    }
}
