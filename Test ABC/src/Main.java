import java.util.*;
public class Main {
    public int avg (int a, int b, int c) {
        return (a+b+c)/3;
    }

    public int area (int side) {
        return side * side;
    }
    public static void main(String[] args) {
//        System.out.println("Hello World");
        /*
        Question 1 : In a program, input 3 numbers : A, B and C.
        You have to output the average of these 3 numbers.
        (Hint : Average of N numbers is sum of those numbers divided by N)
        */
        Main m = new Main();
        Scanner sc = new Scanner(System.in);
//        int [] arr = new int [3];
//        for (int i = 0; i < arr.length; i++) {
//            System.out.println("Enter number " + (i + 1) + ": ");
//            arr[i] = sc.nextInt();
//            System.out.println(arr[i]);
//        }
//
//        int ans = m.avg(arr[0], arr[1], arr[2]);
//        System.out.println("avg of a+b+c: "+ ans);

        /*
        Question 2: In a program, input the side of a square.
        You have to output the area of the square.
        (Hint : area of a square is (side x side))
        */
//        System.out.print("Enter the side of a square: ");
//        int side = sc.nextInt();
//        int ans = m.area(side);
//        System.out.println("area of a square is: "+ ans);

        /*
        Question 3: Enter cost of 3 items from the user
        (using float data type) - a pencil, a pen and an
        eraser. You have to output the total cost of the
        items back to the user as their bill.

        (Add on : You can also try adding 18% gst tax to
        the items in the bill as an advanced problem)
        */
//        System.out.println("Enter cost of pencil: ");
//        float pencil = sc.nextInt();
//        System.out.println("Enter cost of pen: ");
//        float pen = sc.nextInt();
//        System.out.println("Enter cost of eraser: ");
//        float eraser = sc.nextInt();
//
//        float total = pencil + pen + eraser;
//        float gst = total*0.18f;
//        System.out.println("Total cost is: " + total);
//        System.out.println("gst cost is: " + gst);
//        System.out.println("Total cost + GST is: " + (total+gst));

//        int i;
//        for ( i = 0; i < 5; i++) {
//            System.out.println("hello world!");
//            i+=2;
//            System.out.println(i);
//        }
//        System.out.println(i);

//        StringBuilder sb = new StringBuilder("*");
//        for (int i = 0; i < 4; i++) {
//            System.out.println(sb);
//            sb.append(" *");
//        }

//        StringBuilder sb = new StringBuilder("1");
//        int num = 1;
//        for (int i = 0; i < 4; i++) {
//            num += 1;
//            System.out.println(sb);
//
//            sb.append(" "+num);
//        }

//        StringBuilder sb = new StringBuilder("A");
//        char ch = 'A';
//        for (int i = 0; i < 4; i++) {
//            ch += 1;
//            System.out.println(sb);
//
//            sb.append(" "+ch);
//        }

//        String s = new String("Hello");
//        System.out.println("s = " + s);
//        String str = m.hw(s);
//        System.out.println("str = " + str);
//        System.out.println("s = " + s);

//        int [] demoArr = {1, 2, 3};
//        m.printArr(demoArr);
//        m.changeArr(demoArr);
//        m.printArr(demoArr);


//        Majority Element
//        int [] arr = {3,2,3};
//        int [] arr2 = {2,2,1,1,1,2,2};
//        int [] arr3 = {2,3,1,1,3,3,3,2,2,3};
//
//        int ans = m.majorityElement(arr);
//        int ans2 = m.majorityElement(arr2);
//        int ans3 = m.majorityElement(arr3);
//
//        System.out.println(ans);
//        System.out.println(ans2);
//        System.out.println(ans3);

        int [][] grid = {{9,1,7},{8,9,2},{3,4,6}};
        int [] ans = m.findMissingAndRepeatedValues(grid);
        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i] + " ");
        }

    }

//    2965. Find Missing and Repeated Values
    /*
    Input: grid = [[1,3],[2,2]]
    Output: [2,4]
    Explanation: Number 2 is repeated and number 4 is missing so the answer is [2,4].
    */
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int [] ans = new int [2];
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = grid.length;
        int totalElements = n*n;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int num = grid[i][j];
                map.put(num, map.getOrDefault(num, 0) + 1);

                // Agar koi number 2 baar dikha, toh woh 'a' hai
                if (map.get(grid[i][j]) == 2) {
                    ans[0] = num;
                }
            }
        }

        for (int i = 1; i <= totalElements; i++) {
            if (!map.containsKey(i)) {
                ans[1] = i; // Yeh missing number 'b' hai
                break;
            }
        }

        return ans;
    }


    public int majorityElement(int[] nums) {
        int candidate = 0;
        int count = 0;

        for (int num : nums) {
            if (count == 0) {
                candidate = num;
            }
            count += (num == candidate) ? 1 : -1;
        }

        return candidate;
    }

//    public int majorityElement(int[] nums) {
//        HashMap<Integer, Integer> map = new HashMap<>();
//
//        // Fill the map with frequencies
//        for (int num : nums) {
//            map.put(num, map.getOrDefault(num, 0) + 1);
//
//            // Optimization: Check as you go
//            if (map.get(num) > nums.length / 2) {
//                return num;
//            }
//        }
//
//        return -1; // Should not happen based on problem constraints
//    }

    public void printArr (int [] arr) {
        for(int a = 0; a < arr.length; a++) {
            System.out.print(arr[a]+" ");
        }
        System.out.println();
    }

    public void changeArr(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i] + 1;
        }
    }

    public String hw(String s) {
        s =  "Hello World";
        return s;
    }
}