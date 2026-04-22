public class SubArray {
    public static void subArray(int num[]) {
        int tp = 0;
        int maxSum=0;

        // for start
        for (int i = 0; i < num.length; i++) {

            // for end
            for (int j = i; j < num.length; j++) {
                int sum = 0;
                // Print Subarray
                for (int k = i; k <= j; k++) {
                    System.out.print(num[k] + "  ");
                    sum += num[k];
                }

                System.out.print("sum= " + sum);
                if(maxSum<sum){
                    maxSum=sum;
                }
                tp++;
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("Total pair: " + tp);
        System.out.println("MAX Sum is= "+maxSum);
    }

    public static void main(String[] args) {
        int num[] = { 2, 4, 6, 8, 10 };
        subArray(num);
    }

}
