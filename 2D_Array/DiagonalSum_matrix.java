public class DiagonalSum_matrix {
    public static void SecondDiaGonalSum(int matrix[][]){
        int startRow=0;
        int startCol=0;
        int endRow=matrix.length-1;
        int endCol=matrix[0].length-1;
        int sum=0;
       while(startRow<=endRow){
        sum=sum+matrix[startRow][endCol];
        startRow++;
        endCol--;

       }
       System.out.println("secondary Sum= "+sum);
    }
    public static void PrimaryDiagonalSum(int matrix[][]){
        int startRow=0;
        int startCol=0;
        int endRow=matrix.length-1;
        int endCol=matrix[0].length-1;
        int sum=0;
        for(int i=0; i<=endRow; i++){
            for(int j=0; j<=endCol; j++){
                if(i==j){
                     sum=sum+matrix[i][j];
                }
            }
        }
        System.out.println("primary sum= "+sum);
    }
    public static void main(String[] args) {
        int matrix[][]={{1,2,3,4},
                         {5,6,7,8},
                        {9,10,11,12},
                        {13,14,15,16}};
                        PrimaryDiagonalSum(matrix);
                        SecondDiaGonalSum(matrix);
    }
}
