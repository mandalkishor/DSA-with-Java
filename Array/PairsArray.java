public class PairsArray {
    public static void pairs(int num[]) {
        int first = 0;
        int last = num.length - 1;
        int tp=0;
        for (int i = 0; i < num.length; i++) {
            for (int j = i + 1; j < num.length; j++) {
                System.out.print("(" + num[i] + "," + num[j] + ")");
                tp++;
            }
            System.out.println();
           
        }
        System.out.println("Total pairs= "+tp);
    }

    public static void main(String[] args) {
        int num[] = { 2, 4, 6, 8, 10 };
        pairs(num);
    }
}
