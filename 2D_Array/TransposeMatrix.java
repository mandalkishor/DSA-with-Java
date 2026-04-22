public class TransposeMatrix {

    public static void PrintMatrix(int matrix[][]) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print(matrix[i][j] + "  ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int matrix[][] = { { 4, 5, 6 }, { 7, 8, 9 } };
        
        int row = 2, col = 3;
        //transpose
        int[][] transpose = new int[col][row];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                // swapping
                transpose[j][i] = matrix[i][j];
            }
        }
        PrintMatrix(transpose);
        // print matrix
        
    }
}
