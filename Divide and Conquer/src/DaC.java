public class DaC {
    public static void printArr(int []arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }


    //merge sort
    public static void mergeSort(int []arr, int si, int ei) {
        //base case
        if (si >= ei) {
            return;
        }
        int mid = si+(ei-si)/2;
        mergeSort(arr, si, mid); //left part
        mergeSort(arr, mid+1, ei); //right part

        merge(arr, si, ei, mid);
    }

    public static void merge(int []arr, int si, int ei, int mid) {
        int []temp = new int[ei-si+1];
        int i = si; //iterator for left part
        int j = mid+1; //iterator for right part
        int k = 0; //iterator for temp arr

        while (i <= mid && j <= ei) {
            if (arr[i] < arr[j]) {
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        //left part
        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        //right part
        while (j <= ei) {
            temp[k++] = arr[j++];
        }
        //copy temp to original arr
        for ( k = 0, i = si; k < temp.length; k++, i++) {
            arr[i] = temp[k];
        }
    }

    //quick sort
    public static void quickSort(int []arr, int si, int ei) {
//        base case
        if (si >= ei) {
            return;
        }

//        last element
        int pIdx = partion(arr, si, ei);
        quickSort(arr, si, pIdx-1); //left
        quickSort(arr, pIdx+1, ei); //right
    }

    public static int partion(int []arr, int si, int ei) {
        int pivot = arr[ei];
        int i = si-1; //to make place for elements smaller than pivot

        for (int j = si; j < ei; j++) {
            if (arr[j] <= pivot) {
                i++;
                //swap
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        i++;
        //swap
        int temp = pivot;
        arr[ei] = arr[i];
        arr[i] = temp;

        return i;
    }

    //Sorted rotated array
    public static int search(int [] arr, int si, int ei, int tar) {
        if (si > ei) {
            return -1;
        }

        //kaam
        int mid = si+(ei-si)/2;

        //case FOUND
        if (arr[mid] == tar) {
            return mid;
        }

        //mid on L1
        if (arr[si] <= arr[mid]) {
            //case a : left
            if (arr[si] <= tar && tar <=arr[mid]) {
                return search(arr, si, mid-1, tar);
            }
            //case b : right
            else {
                return search(arr, mid+1, ei, tar);
            }
        }
        //mid on L2
        else {
            //case c : right
            if (arr[mid] <= tar && tar <= arr[ei]) {
                return search(arr, mid+1, ei, tar);
            }
            //case d : left
            else {
                return search(arr, si, mid-1, tar);
            }
        }
    }

    public static void main(String [] args) {
        int [] arr = {6, 3, 9, 5, 2, 8};
        int [] arr1 = {6, 3, 9, 8, 2, 5};
        mergeSort(arr, 0, arr.length-1);
//        printArr(arr);
//        quickSort(arr1, 0, arr1.length-1);
//        printArr(arr1);

        int [] arr2 = {4, 5, 6, 7, 8, 0, 1, 2};
        int tarIdx = search(arr2, 0, arr2.length-1, 0);
        System.out.println(tarIdx);
    }
}