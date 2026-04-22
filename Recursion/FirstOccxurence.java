public class FirstOccxurence {
    public static int Firstoccur(int arr[],int i,int key){
        if(i==arr.length-1){
            return -1;
        }
        if(i==key){
            return i;
        }
       return Firstoccur(arr, i+1,key);
    }
    public static void main(String[] args) {
        int arr[]={8,6,2,3,4,5,8,4,5};
        System.out.println(Firstoccur(arr, 0,5));
    }
}
