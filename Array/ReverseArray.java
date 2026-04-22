public class ReverseArray {
    public static void ReverseArrays(int ar[]) {
        int first = 0;
        int last = ar.length - 1;
        while (first < last) {
            // swap
            int temp = ar[last];
            ar[last] = ar[first];
            ar[first] = temp;
            first++;
            last--;
        }
    }

    public static void main(String[] args) {
        int ar[] = { 2, 4, 6, 8, 10 };
        ReverseArrays(ar); // calling array
        System.out.println("Reverse Array: ");

        // print reverse array
        for (int i = 0; i < ar.length; i++) {

            System.out.print(ar[i] + "  ");
        }
    }
}
