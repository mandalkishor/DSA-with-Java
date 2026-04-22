public class LastOccurence {
    public static int Lastoccur(int arr[],int i,int key){
        
        if(i==arr.length){
            return -1;
        }

        int lastOCCurence=Lastoccur(arr, i+1,key);

        if(lastOCCurence==-1 && arr[i]==key){
            return i;
        }
       return lastOCCurence;
    }
    public static void main(String[] args) {
        int arr[]={8,6,2,3,4,5,8,4,5};
        System.out.println(Lastoccur(arr, 0,5));
    }
}
