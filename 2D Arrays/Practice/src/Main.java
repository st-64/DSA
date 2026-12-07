public class Main {
    public static void main(String[] args) {
//        int [][] arr = {
//                {4, 7, 8},
//                {8, 8, 7}
//        };
//
//        int counter=0;
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = 0; j < arr[0].length; j++) {
//                if (arr[i][j]  == 7) {
//                    counter++;
//                }
//            }
//        }
//        System.out.println(counter);

//        int [][] arr = {
//                {1, 4, 9},
//                {11, 4, 3},
//                {2, 3, 8}
//        };
//        int sum = 0;
//        for (int i = 0; i < arr.length; i++) {
//            sum+=arr[1][i];
//        }
//        System.out.println(sum);

        int [][]arr = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j <arr[0].length; j++) {
                System.out.print(arr[j][i] + " ");
            }
            System.out.println();
        }

    }
}