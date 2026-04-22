public class BinarySearch {
    public static int Binarysearch(int arr[],int key, int start, int end){
        //base case
        int mid=(start+end)/2;
        if(arr[mid]==key){
            return mid;
        }
        //kaam
        if(key>arr[mid]){
           return Binarysearch(arr, key, mid+1, end);
        }
       return Binarysearch(arr, key, start, mid-1);
        
    }
    public static void main(String[] args) {
        int arr[]={5,8,9,12,21,25,32,65,89};
        System.out.println(Binarysearch(arr, 32, 0, 9));
    }
}
