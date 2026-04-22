public class Sorting {
    public static void Bubblesort(int num[]) {
        int turns = 0;
        int n = num.length;
        // total turns
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (num[j] > num[j + 1]) {
                    //Swap
                    int temp=num[j+1];
                    num[j+1]=num[j];
                    num[j]=temp;
                }
            }
        }
    }
    public static void SelectionSort(int num[]){
        for(int i=0; i<num.length-1; i++){
            int small=i; //current position
            for(int j=i+1; j<num.length; j++){
                if(small>num[j]){
                    small=j;
                }
            }
            //Swapping 
            int temp=num[small];
            num[small]=num[i];
            num[i]=temp;
        }
    }
    public static void InsertionSort(int num[]){
        for(int i=1; i<num.length; i++){
            int curr=i;
            int prev=i-1;
            //finding correct pos for insertion
            while(prev>=0 && num[prev]>num[curr]){
                num[prev+1]=num[prev];
                prev--;
            }
            //insertion
            num[prev+1]=num[curr];
        }
    }

    public static void countSort(int num[]){
        int largest=Integer.MIN_VALUE;
        //find largest element
        for(int i=0; i<num.length; i++){
            largest=Math.max(largest, num[i]);
        }
        int count[]= new int[largest+1];
        for(int i=0; i<num.length; i++){
            count[num[i]]++;
        }
        //sorting
        int j=0;
        for(int i=0; i<count.length; i++){
            while(count[i]>0){
            num[j]=i;
            j++;
            count[i]--;
            }
        }
    }

    public static void main(String[] args) {
        int num[] = { 5, 4, 1, 3, 2 };
        int odd[]={7,19,3,5,17,23};
        Bubblesort(num);
       for(int i=0; i<num.length; i++){
        System.out.print("  "+num[i]);
       }
       System.out.println();
       Bubblesort(odd);
       for(int i=0; i<odd.length; i++){
        System.out.print("  "+odd[i]);
       }
       System.out.println();

       //Selection sort
       SelectionSort(num);
       for(int i=0; i<num.length; i++){
        System.out.print(num[i]+"  ");
       }
       System.out.println();

       //Insertion sort
       InsertionSort(num);
       for(int i=0; i<num.length; i++){
        System.out.print(num[i]+"  ");
       }
       System.out.println();

       //counting sorting
       countSort(num);
       for(int i=0; i<num.length; i++){
        System.out.print(num[i]+" ");
       }
    }
}
