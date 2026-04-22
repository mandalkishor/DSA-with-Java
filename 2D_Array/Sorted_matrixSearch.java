public class Sorted_matrixSearch {
    public static boolean StairSearch(int matrix[][],int key){
        int row=0, col=matrix[0].length-1;
        while(row<matrix.length && col>=0){
            if(matrix[row][col]==key){
                System.out.println("found key= "+"("+row + ", "+ col+" )");
                return true;
            }
            else if(key<matrix[row][col]){
                col--;
            }
            else{
                row++;
            }
        }
        System.out.println("key not found");
        return false;
    }
    public static boolean StairSearch_2(int matrix[][], int key){
        int row=matrix.length-1, col=0;
        while(col<matrix.length && row>=0){
            if(matrix[row][col]==key){
                System.out.println("found key= "+"("+row + ", "+ col+" )");
                return true;
            }
            else if(key>matrix[row][col]){
                col++;
            }
            else{
                row--;
            }
        }
        System.out.println("key not found");
        return false;
    }
    public static void main(String[] args) {
        int matrix[][]={{10,20,30,40},
                         {15,25,35,45},
                        {27,29,37,48},
                        {32,33,39,50}};
                        StairSearch(matrix, 100);
                        StairSearch_2(matrix, 35);
    }
}
