  import java.util.*;
  
  public class TWO_Darray {
    public static int PrintArray(int matrices[][], int key){
        for(int i=0; i<matrices.length; i++){
            for(int j=0; j<matrices[0].length; j++){
                if(matrices[i][j]==key){
                    System.out.println(i+" , "+j);
                }
    }
}return -1;
}
    public static void main(String[] args) {
        int matrics[][]=new int[3][3];
        int n=matrics.length; int m=matrics[0].length;

        Scanner sc = new Scanner(System.in);
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                matrics[i][j]=sc.nextInt();
            }
        }

        //print array
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
             System.out.print(   matrics[i][j]+" ");
            }
            System.out.println();
        } 
        PrintArray(matrics, 5);
    }
}
