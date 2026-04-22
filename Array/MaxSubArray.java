public class MaxSubArray {
    public static void subArray(int num[]) {
        int Cursum = 0;
        int maxSum = Integer.MIN_VALUE;
        int prefix[] = new int[num.length]; // create a prefix array
        prefix[0] = num[0];
        // calculate prefix array
        for (int i = 1; i < prefix.length; i++) {
            prefix[i] = prefix[i - 1] + num[i]; // sum of Subarray in prexix
        }
        // for start
        for (int i = 0; i < num.length; i++) {
            int start = i;

            // for end
            for (int j = i; j < num.length; j++) {
                int end = j;
                Cursum = start == 0 ? prefix[end] : prefix[end] - prefix[start - 1];
                if (maxSum < Cursum) {
                    maxSum = Cursum;
            }
        }
        }
        System.out.println("MAX Sum is= " + maxSum);
    }

    public static void main(String[] args) {
        int num[] = { 1, -2, 6, -1, 3 };
        subArray(num);
    }

}
