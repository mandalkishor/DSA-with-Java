public class MergeSort{
    public static void printArr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void MergeSorting(int arr[], int si, int ei){
        //Base case
        if(si>=ei){
            return;
        }
        //Kaam
        int mid= si + (ei - si)/2;
        MergeSorting(arr, si, mid);//left part
        MergeSorting(arr, mid+1, ei);//Right part
        merge(arr,si,mid,ei);
    }
    public static void merge(int arr[], int si, int mid, int ei){
        //make temporary array  left(0-3)=4   right(4-6)=3
        int temp[]=new int[ei-si+1];
        int i=si;//itorater for left part
        int j=mid+1;//itorarter for right part
        int k=0; //itorarter for temp arr

        while(i<=mid && j<=ei){
            if(arr[i]<arr[j]){
                temp[k]=arr[i];
                i++;
            }
            else{
                temp[k]=arr[j];
                j++;
            }
            k++;

            //left part ka bacha hua element
            while(i<=mid){
                temp[k++]=arr[i++];
            }
            //right part ka bacha hua element
            while(j<=ei){
                temp[k++]=arr[j++];
            }

            //copy temp arr to original arry
            for(k=0,i=si;k<temp.length; k++,i++){
                arr[i]=temp[k];
            }
            
        }
    }
    public static void main(String[] args) {
        int arr[]={6,3,9,5,2,8};
        MergeSorting(arr, 0, arr.length-1);
        printArr(arr);
    }
}