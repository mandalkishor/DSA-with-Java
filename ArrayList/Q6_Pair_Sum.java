import java.util.ArrayList;

public class Q6_Pair_Sum {
    public static boolean PairSum(ArrayList<Integer> height, int target) {
        int bp = -1;
        int n = height.size();
        // breaking point
        for (int i = 0; i < height.size(); i++) {
            if (height.get(i) > height.get(i + 1)) {
                bp = i;
                break;
            }
        }
        // smallest
        int lp = bp+1;
        int rp = bp ;
        while (lp != bp) {
            if (height.get(lp) + height.get(rp) == target) {
                return true;
            }
            else if (height.get(lp) + height.get(rp) < target) {
                lp = (lp + 1) % n;
            } else {
                rp = (n + rp - 1) % n;
            }

        }
        return false;
    }

    public static void main(String[] args) {
        ArrayList<Integer> height = new ArrayList<>();

        height.add(11);
        height.add(15);
        height.add(6);
        height.add(8);
        height.add(9);
        height.add(10);
        System.out.println(PairSum(height, 16));
    }
}