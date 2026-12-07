//Counting Sort in Descending Order

public class P4 {
    public static void main(String [] args) {
        int [] arr = {5, 4, 1, 3, 2};
        countingSort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] +" ");
        }
    }
    public static void countingSort(int [] arr) {
        int largest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            largest = Math.max(arr[i], largest);
        }

        int [] count = new int[largest+1];
        for (int i = 0; i < arr.length; i++) {
            count[arr[i]]++;
        }

        int k = 0;
        for (int i = largest; i >= 0; i--) {
            int freq = count[i];
            for (int j = 1; j <= freq; j++) {
                arr[k] = i;
                k++;
            }
        }
    }
}
