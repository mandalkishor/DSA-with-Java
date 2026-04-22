public class Q2_Get_ith_bit {
    public static void GetIthBit(int n, int i){
        int bitMask=1;
        if ((n & bitMask<<i)!=0){
        System.out.println(i+"th bit is 1");
        }
        else{
            System.out.println(i+"th bit is 0.");
        }
    }
    public static void main(String[] args) {
        GetIthBit(15, 2);
        GetIthBit(15,6);
    }
}
