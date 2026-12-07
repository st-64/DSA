import java.util.*;

public class Main {
    //Stack using LL
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
//    static class Stack {
        //stack using ArrayList
//        static ArrayList<Integer> list = new ArrayList<>();
//        public static boolean isEmpty() {
//            return list.size() == 0;
//        }
//
//        //PUSH
//        public static void push(int data) {
//            list.add(data);
//        }
//
//        //POP
//        public static int pop() {
//            if (isEmpty()) {
//                return -1;
//            }
//            int top = list.get(list.size()-1);
//            list.remove(list.size()-1);
//            return top;
//        }
//
//        //PEEK
//        public static int peek(){
//            if (isEmpty()) {
//                return -1;
//            }
//            return list.get(list.size()-1);
//        }


        //Stack using LL
//        static Node head = null;
//        public static boolean isEmpty(){
//            return head == null;
//        }

        //PUSH
//        public static void push(int data) {
//            Node newNode = new Node(data);
//
//            if (isEmpty()) {
//                head = newNode;
//                return;
//            }
//            newNode.next = head;
//            head = newNode;
//        }

        //POP
//        public static int pop() {
//            if (isEmpty()) {
//                return -1;
//            }
//
//            int top = head.data;
//            head = head.next;
//            return top;
//        }

        //PEEK
//        public static int peek(){
//            if (isEmpty()) {
//                return -1;
//            }
//            return head.data;
//        }

//    }


    //Q1: Push at the Bottom of the stack
    public static void pushAtBottomOfTheStack(Stack<Integer> s, int p) {
        if (s.isEmpty()) {
            s.push(p);
            return;
        }

        int top = s.pop();
        pushAtBottomOfTheStack(s,p);
        s.push(top);
    }

    //Q2: Reverse a String using a Stack
    public static String reverseString(String str) {
        Stack<Character> s = new Stack<>();
        int idx = 0;
        while(idx < str.length()) {
            s.push(str.charAt(idx));
            idx++;
        }

        StringBuilder result = new StringBuilder();
        while (!s.isEmpty()) {
            char curr = s.pop();
            result.append(curr);
        }

        return result.toString();
    }

    //Q3: Reverse a Stack
    public static void reverseStack(Stack<Integer> s) { //O(n)
        if (s.isEmpty()) {
            return;
        }

        int Top = s.pop();
        reverseStack(s);
        pushAtBottomOfTheStack(s, Top);

    }

    //Q4: Stock Span Problem
    public static void stockSpan(int [] stocks, int [] span) {
        Stack<Integer> s = new Stack<>();
        span[0] = 1;
        s.push(0);

        for (int i = 1; i < stocks.length; i++) {
            int currPrice = stocks[i];
            while (!s.isEmpty() && currPrice > stocks[s.peek()]) {
                s.pop();
            }

            if (s.isEmpty()) {
                span[i] = i+1;
            } else {
                int prevHigh = s.peek();
                span[i] = i - prevHigh;
            }
            s.push(i);
        }
    }

    //Q6: Valid Parentheses
    public static boolean isValid(String str) {
        Stack<Character> s = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            //opening
            if (ch == '(' || ch == '{' || ch == '[') {
                s.push(ch);
            } else {
                //closing
                if (s.isEmpty()) {
                    return false;
                }

                if ((s.peek() == '(' && ch == ')')
                || (s.peek() == '{' && ch == '}')
                || (s.peek() == '[' && ch == ']')) {
                    s.pop();
                } else {
                    return false;
                }
            }
        }
        if (s.isEmpty()) {
            return true;
        } else {
            return false;
        }
    }

    //Q7: Duplicate Parentheses
    public static boolean isDuplicate(String str) { // O(n)
        Stack<Character> s = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            //closing
            if (ch == ')') {
                int count = 0;
                while(s.peek() != '(') {
                    s.pop();
                    count++;
                }
                if (count < 1) {
                    return true; //duplicates exists
                } else {
                    s.pop(); //opening pair
                }
            } else {
                //opening
                s.push(ch);
            }
        }
        return false;
    }

    //Q8: Max area in Histogram
    public static void maxArea(int [] arr) {
        int maxArea = 0;
        int [] nsr = new int[arr.length];
        int [] nsl = new int[arr.length];

        //Next Smaller Elements Right- O(n)
        Stack<Integer> s = new Stack<>();

        for (int i = arr.length-1; i >= 0; i--) {
            while(!s.isEmpty() && arr[s.peek()] >= arr[i]) {
                s.pop();
            }

            if (s.isEmpty()) {
                nsr[i] = arr.length;
            } else {
                nsr[i] = s.peek();
            }

            s.push(i);
        }

        //Next Smaller Elements Left - O(n)
        s = new Stack<>();

        for (int i = 0; i < arr.length; i++) {
            while(!s.isEmpty() && arr[s.peek()] >= arr[i]) {
                s.pop();
            }

            if (s.isEmpty()) {
                nsl[i] = -1;
            } else {
                nsl[i] = s.peek();
            }

            s.push(i);
        }

        //current area = width = j-i-1 = nsr[i] - nsl[i]-1 - O(n)
        for (int i = 0; i < arr.length; i++) {
            int height = arr[i];
            int width = nsr[i] - nsl[i]-1;
            int currArea = height * width;
            maxArea = Math.max(maxArea, currArea);
        }

        System.out.println("max area in histogram = " + maxArea);
    }




    public static void main(String[] args) {
//        Stack s = new Stack();
        //Stack using arraylist
//        s.push(1);
//        s.push(2);
//        s.push(3);
//
//        while (!s.isEmpty()) {
//            System.out.println(s.peek());
//            s.pop();
//        }

        //Stack using LL
//        s.push(1);
//        s.push(2);
//        s.push(3);
//
//        while (!s.isEmpty()) {
//            System.out.println(s.peek());
//            s.pop();
//        }

        //Stack using JCF
//        Stack<Integer> s = new Stack<>();
//        s.push(1);
//        s.push(2);
//        s.push(3);

//        while (!s.isEmpty()) {
//            System.out.println(s.peek());
//            s.pop();
//        }

        //push at the bottom of the stack
//        pushAtBottomOfTheStack(s, 4);
//        while (!s.isEmpty()) {
//            System.out.println(s.pop());
//        }
        //reverse a String using Stack
//        System.out.println(reverseString("abc"));

        //Reverse a Stack
//        Stack<Integer> s = new Stack<>();
//        s.push(1);
//        s.push(2);
//        s.push(3);
//
//        reverseStack(s);
//        while (!s.isEmpty()) {
//            System.out.println(s.peek());
//            s.pop();
//        }

        //Stocks Span Problem
//        int [] stocks = {100, 80, 60, 70, 60, 85, 100};
//        int [] span = new int[stocks.length];
//        stockSpan(stocks, span);
//
//        for (int i = 0; i < span.length; i++) {
//            System.out.print(span[i] + " ");
//        }

        //Q5 Next Greater Element O(n)
//        int [] arr = {6, 8, 0, 1, 3};
//        Stack<Integer> s = new Stack<>();
//        int [] nxtGreater = new int[arr.length];
//        for (int i = arr.length-1; i >= 0; i--) {
//            //1 while
//            while (!s.isEmpty() && arr[s.peek()] <= arr[i]) {
//                s.pop();
//            }
//
//            //2 if-else
//            if (s.isEmpty()) {
//                nxtGreater[i] = -1;
//            } else {
//                nxtGreater[i] = arr[s.peek()];
//            }
//
//            //3 push in s
//            s.push(i);
//        }
//
//        for (int i = 0; i < nxtGreater.length; i++) {
//            System.out.print(nxtGreater[i] + " ");
//        }

        /*
        Q1 NGR : 8, -1, 1, 3, -1
        Q2 NGL : 1, -1, 8, 8, 8
        Q3 NSR : 0, 0, -1, -1, -1
        Q4 NSL : -1, 6, -1, 0, 1
        */

        //Q6 Valid Parentheses
//        String str = "{}"; //true
//        System.out.println(isValid(str));

        //Q7: Duplicate Parentheses
//        String str = "((a=b)+(c))";
//        System.out.println(isDuplicate(str));
//        System.out.println(isDuplicate("(((a=b)+(c)))"));

        //Max area in Histogram
        int [] arr = {2, 1, 5, 6, 2, 3};
        maxArea(arr);



    }
}