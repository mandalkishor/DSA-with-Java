public class LargestNum {
    public static int LargestNum(int number[]){
        int largest=Integer.MIN_VALUE;
        int smallest=Integer.MAX_VALUE;
        for(int i=0;i<number.length;i++){



            if(number[i]>largest){
            largest=number[i];
            }
            if(smallest>number[i]){
                smallest=number[i];
            }
        }
        System.out.println("Smallest value is: "+smallest);
        return largest;
    }
    public static void main(String[] args) {
        int number[]={1,2,3,6,5};
        System.out.println("Largest value is : "+LargestNum(number));
    }
}
