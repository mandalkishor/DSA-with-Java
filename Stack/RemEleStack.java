import java.util.*;

public class RemEleStack {
    public static int removeEle(int arr[]) {
        Stack<Integer> st = new Stack<>();
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            // for remove element
            while (!st.empty() && st.peek() <=arr[i]) {
                    st.pop();
                    count++;
            }
            st.push(arr[i]);
        }
        return count;
    }

    public static void main(String[] args) {
        int arr[] = { 3, 1, 4, 2, 5, 1 };
        System.out.println(removeEle(arr));
    }
}
