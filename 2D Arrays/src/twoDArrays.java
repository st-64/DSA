import java.util.Scanner;

public class twoDArrays {
    public static boolean search(int [][] matrix, int key) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == key) {
                    System.out.print("key is found at cell (" + i + ", " + j + ")");
                    return true;
                }
            }
        }

        System.out.print("Key not found");
        return false;
    }

    public static void printSpiral(int[][] matrix) {
        int startRow = 0;
        int startCol = 0;
        int endRow = matrix.length-1;
        int endCol = matrix[0].length-1;

        while(startRow <= endRow && startCol <= endCol) {
            //top
            for (int j = startCol; j <= endCol; j++) {
                System.out.print(matrix[startRow][j] + " ");
            }
            
            //right 
            for (int i = startRow+1; i <= endRow; i++) {
                System.out.print(matrix[i][endCol] + " ");
            }

            //bottom
            for (int j = endCol-1; j >= startCol; j--) {
                if (startRow == endRow) {
                    break;
                }
                System.out.print(matrix[endRow][j] + " ");
            }

            //left
            for (int i = endRow-1; i >= startRow+1; i--) {
                if (startCol == endCol) {
                    break;
                }
                System.out.print(matrix[i][startCol] + " ");
            }

            startRow++;
            startCol++;
            endRow--;
            endCol--;
        }
    }


    public static void main(String[] args) {
//        int [] [] matrix = new int[2] [3];
        int [][] matrix = {{1, 2, 3, 4},{5, 6, 7, 8},{9, 10, 11, 12},{13, 14, 15, 16}};
//        int largest = Integer.MIN_VALUE;
//        int smallest = Integer.MAX_VALUE;
//        Scanner sc = new Scanner(System.in);
//        for (int i = 0; i < matrix.length; i++) {
//            for (int j = 0; j < matrix[0].length; j++) {
//                matrix[i][j] = sc.nextInt();
//
//                if (matrix[i][j] > largest) {
//                    largest = matrix[i][j];
//                }
//
//                if (matrix[i][j] < smallest) {
//                    smallest = matrix[i][j];
//                }
//            }
//        }
//
//        for (int i = 0; i < matrix.length; i++) {
//            for (int j = 0; j < matrix[0].length; j++) {
//                System.out.print(matrix[i][j] + " ");
//            }
//            System.out.println();
//        }
//
//        System.out.println(largest);
//        System.out.println(smallest);
//        search(matrix, 2);

        printSpiral(matrix);


    }
}