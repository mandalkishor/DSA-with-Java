import java.util.ArrayList;

public class Q5_Pair_Exist {
    public static boolean PairExist(ArrayList<Integer>height, int target){
        int lp=0;
        int rp=height.size()-1;
        while(lp<rp){
            if(height.get(lp)+height.get(rp)==target){
                return true;
            }
            else if(height.get(lp)+height.get(rp)>target){
                rp--;
            }
            else{
                lp++;
            }
        }
        return false;
    }
    public static void main(String[] args) {
         ArrayList<Integer>height=new ArrayList<>();
        height.add(1);
        height.add(2);
        height.add(3);
        height.add(4);
        height.add(5);
        height.add(6);

        System.out.println(PairExist(height, 5));
    }
}
