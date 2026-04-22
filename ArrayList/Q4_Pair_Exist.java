import java.util.ArrayList;
public class Q4_Pair_Exist {
    public static boolean pairExist(ArrayList<Integer>height, int target){
    //Brute Force 
    for(int i=0; i<height.size(); i++){
        for(int j=i+1; j<height.size(); j++){
            if(height.get(i)+height.get(j)==target){
                return true;
            }
        }
       

    } return false;
    }
    public static void main(String[] args) {
        ArrayList<Integer>height=new ArrayList<>();
        height.add(1);
        height.add(2);
        height.add(3);
        height.add(4);
        height.add(5);
        height.add(6);
       System.out.println( pairExist(height, 50));

    }
}
