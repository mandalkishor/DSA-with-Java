import java.util.*;
import java.util.Collections;

public class MinSum {
    public static int[] reverse(int arr[]) {
        Arrays.sort(arr);
        for (int i = 0; i < arr.length / 2; i++) {
            // swap
            int t = arr[i];
            arr[i] = arr[arr.length - i - 1];
            arr[arr.length - i - 1] = t;
        }
        return arr;
    }

    public static int minimumSum(int arr1[], int arr2[], int n) {
        int sum = 0;
        Arrays.sort(arr1);
        reverse(arr2);

        for (int i = 0; i < n; i++) {
            sum += arr1[i] * arr2[i];
        }
        return sum;
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4 };
        int arr2[] = { 1, 4, 3, 4 };
        int n = 4;
        System.out.println(minimumSum(arr, arr2, n));
    }
}
