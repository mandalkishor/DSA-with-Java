public class SubSet {
    public static void FindSUbSet(String str, String ans, int i) {
        int sum=0;
        // Base Case
        if (i == str.length()) {
            System.out.print(ans + " ");
            return;
        }
        // Recursion
        // Choice -Yes
        FindSUbSet(str, ans + str.charAt(i), i + 1);
        // Choice -No
        FindSUbSet(str, ans, i + 1);
        System.out.println(sum);
    }

    public static void main(String[] args) {
        String str = "1234";
        FindSUbSet(str, " ", 0);
    }
}
