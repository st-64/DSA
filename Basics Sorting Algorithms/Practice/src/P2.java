//Selection Sort in Descending Order

public class P2 {
    public static void main (String [] args) {
        int [] arr = {5, 4, 1, 3, 2};
        selectionSort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
    public static void selectionSort(int [] arr) {
        for (int i = 0; i < arr.length; i++) {
            int maxPos = i;
            for (int j = i+1; j < arr.length; j++) {
                if (arr[maxPos] < arr[j]) {
                    maxPos = j;
                }
            }

            int temp = arr[maxPos];
            arr[maxPos] = arr[i];
            arr[i] = temp;
        }
    }
}
