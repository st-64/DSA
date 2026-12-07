import java.util.*;

public class Main {
    //Circular Queue Using Array
//    static class Queue {
//        static int [] arr;
//        static int size;
//        static int rear;
//        static int front;
//        Queue(int n) {
//            arr = new int[n];
//            size = n;
//            rear = -1;
//            front = -1;
//        }
//
//        public static boolean isEmpty() {
//            return rear == -1 && front == -1;
//        }
//
//        public static boolean isFull() {
//            return (rear+1) % size == front;
//        }
//
//        //Queue Using Array
//        //Add O(1)
//        public static void add(int data) {
//            if (isFull()) {
//                System.out.println("Empty Queue");
//                return;
//            }
//            //add 1st element
//            if (front == -1) {
//                front = 0;
//            }
//            rear = (rear +1) % size;
//            arr[rear] = data;
//        }
//
//        //remove O(n)
//        public static int remove() {
//            if (isEmpty()) {
//                System.out.println("Empty Queue");
//                return -1;
//            }
//
//            int result = arr[front];
//            //last element
//            if (rear == front) {
//                rear = front = -1;
//            } else {
//                front = (front+1) % size;
//            }
//            return result;
//        }
//
//        //Peek O(1)
//        public static int peek() {
//            if (isEmpty()) {
//                System.out.println("Empty Queue");
//                return -1;
//            }
//
//            return arr[front];
//        }

    //Queue using LinkedList
    //node
//    static class Node {
//        int data;
//        Node next;
//
//        Node(int data) {
//            this.data = data;
//            this.next = null;
//        }
//
//    }
//
//    static class Queue {
//        static Node head = null;
//        static Node tail = null;
//
//        //isEmpty
//        public static boolean isEmpty() {
//            return head == null && tail == null;
//        }
//
//
//        //add (Enqueue)
//        public static void add(int data) {
//            Node newNode = new Node(data);
//            if (head == null) {
//                head = tail = newNode;
//                return;
//            }
//
//            tail.next = newNode;
//            tail = newNode;
//        }
//
//        //remove (Dequeue)
//        public static int remove() {
//            if (isEmpty()) {
//                System.out.println("Queue Empty");
//                return -1;
//            }
//
//            int front = head.data;
//            //Single Element
//            if (tail == head) {
//                tail = head = null;
//                return front;
//            }
//
//            head = head.next;
//
//            return front;
//        }
//
//        //Peek (Front)
//        public static int peek() {
//            if (isEmpty()) {
//                System.out.println("Queue Empty");
//                return -1;
//            }
//
//            return head.data;
//        }
//
//    }

    //Question 2
    //Queue using 2 Stacks
//    static class Queue {
//        static Stack<Integer> s1 = new Stack<>();
//        static Stack<Integer> s2 = new Stack<>();
//
//        public static boolean isEmpty() {
//            return s1.isEmpty();
//        }
//
//        //add O(n)
//        public static void add(int data) {
//            while (!s1.isEmpty()) {
//                s2.push(s1.pop());
//            }
//
//            s1.push(data);
//
//            while (!s2.isEmpty()) {
//                s1.push(s2.pop());
//            }
//        }
//
//        //remove
//        public static int remove() {
//            if (isEmpty()) {
//                System.out.println("Queue Empty");
//                return -1;
//            }
//
//            int front = s1.peek();
//            s1.pop();
//            return front;
//        }
//
//        //Peek
//        public static int peek() {
//            if (isEmpty()) {
//                System.out.println("Queue Empty");
//                return -1;
//            }
//
//            return s1.peek();
//        }
//    }

    //Question 3
    //Stack using 2 Queue
//    static class Stack {
//        public static Queue<Integer> q1 = new LinkedList<>();
//        public static Queue<Integer> q2 = new LinkedList<>();
//
//        public static boolean isEmpty() {
//            return q1.isEmpty() && q2.isEmpty();
//        }
//
//        //push (add)
//        public static void push(int data) {
//            if (!q2.isEmpty()) {
//                q2.add(data);
//            } else {
//                q1.add(data);
//            }
//        }
//
//        public static int pop() {
//            if (isEmpty()) {
//                System.out.println("empty stack");
//                return -1;
//            }
//
//            int top = -1;
//
//            //case 1
//            if (!q1.isEmpty()) {
//                while(!q1.isEmpty()) {
//                    top = q1.remove();
//                    if (q1.isEmpty()) {
//                        break;
//                    }
//                    q2.add(top);
//                }
//            } else { //case 2
//                while(!q2.isEmpty()) {
//                    top = q2.remove();
//                    if (q2.isEmpty()) {
//                        break;
//                    }
//                    q1.add(top);
//                }
//            }
//            return top;
//        }
//
//        public static int peek() {
//            if (isEmpty()) {
//                System.out.println("empty stack");
//                return -1;
//            }
//
//            int top = -1;
//
//            //case 1
//            if (!q1.isEmpty()) {
//                while(!q1.isEmpty()) {
//                    top = q1.remove();
//                    q2.add(top);
//                }
//            } else { //case 2
//                while(!q2.isEmpty()) {
//                    top = q2.remove();
//                    q1.add(top);
//                }
//            }
//            return top;
//        }
//    }

    //Question 4
    //First non-repeating Letter in a Stream of characters.
//    public static void printNonRepeating(String str) {
//        int [] freq = new int[26]; //'a'-'z'
//        Queue<Character> q = new LinkedList<>();
//
//        for (int i = 0; i < str.length(); i++) {
//            char ch = str.charAt(i);
//            q.add(ch);
//            freq[ch-'a']++;
//
//            while(!q.isEmpty() && freq[q.peek()-'a'] > 1) {
//                q.remove();
//            }
//
//            if (q.isEmpty()) {
//                System.out.print(-1 + " ");
//            } else {
//                System.out.print(q.peek() + " ");
//            }
//        }
//        System.out.println();
//    }

    //Question 5
    //Interleave 2 Halves of Queue(even length)
//    public static void interLeave(Queue<Integer> q) {
//        Queue<Integer> firstHalf = new LinkedList<>();
//        int size = q.size();
//
//        for (int i = 0; i < size/2; i++) {
//            firstHalf.add(q.remove());
//        }
//
//        while (!firstHalf.isEmpty()) {
//            q.add(firstHalf.remove());
//            q.add(q.remove());
//        }
//    }

    //Question 6
    //Queue Reversal
//    public static void reversal(Queue<Integer> q) {
//        Stack<Integer> s = new Stack<>();
//
//        while (!q.isEmpty()) {
//            s.push(q.remove());
//        }
//
//        while(!s.isEmpty()) {
//            q.add(s.pop());
//        }
//    }

    //Question 7
    //Stack and Queue using Deque
    static class Stack {
        Deque<Integer> deque = new LinkedList<>();

        public void push(int data) {
            deque.addLast(data);
        }

        public int pop () {
            return deque.removeLast();
        }

        public int peek () {
            return deque.getLast();
        }
    }

    static class Queue {
        Deque<Integer> deque = new LinkedList<>();

        public void add(int data) {
            deque.addLast(data);
        }

        public int remove () {
            return deque.removeFirst();
        }

        public int peek () {
            return deque.getFirst();
        }
    }

    public static void main(String[] args) {
        //Queue using JCF
//        Queue<Integer> q = new LinkedList<>();
//        Queue<Integer> q = new ArrayDeque<>();
//        q.add(1);
//        q.add(2);
//        q.add(3);
//        q.add(4);
//        q.add(5);
//
//        System.out.println(q.remove());
//        q.add(6);
//        System.out.println(q.remove());
//        q.add(7);
//
//         while(!q.isEmpty()) {
//            System.out.println(q.peek());
//            q.remove();
//        }

        //Queue using 2 Stacks
//        new Queue();
//        Queue.add(1);
//        Queue.add(2);
//        Queue.add(3);
//        Queue.add(4);
//        Queue.add(5);
//
//        while (!Queue.isEmpty()) {
//            System.out.println(Queue.peek());
//            Queue.remove();
//        }

        //Stack using 2 Queue
//        Stack s = new Stack();
//        s.push(1);
//        s.push(2);
//        s.push(3);
//
//        while (!s.isEmpty()) {
//            System.out.println(s.peek());
//            s.pop();
//        }

        //Question 4
        //First non-repeating Letter in a Stream of characters.
//        String str = "aabccxb";
//        printNonRepeating(str);

        //Question 5
        //Interleave 2 Halves of Queue(even length)
//        Queue<Integer> q = new LinkedList<>();
//        q.add(1);
//        q.add(2);
//        q.add(3);
//        q.add(4);
//        q.add(5);
//        q.add(6);
//        q.add(7);
//        q.add(8);
//        q.add(9);
//        q.add(10);
//
//        interLeave(q);
//        System.out.println(q);
        //print Q
//        while (!q.isEmpty()) {
//            System.out.print(q.remove()+" ");
//        }
//        System.out.println();

        //Question 6
        //Queue Reversal
//        Queue<Integer> q = new LinkedList<>();
//        q.add(1);
//        q.add(2);
//        q.add(3);
//        q.add(4);
//        q.add(5);
//        q.add(6);
//        q.add(7);
//        q.add(8);
//
//        reversal(q);
//
//        while (!q.isEmpty()) {
//            System.out.print(q.remove() + " ");
//        }
//        System.out.println();

        //Deque - Double Ended Queue
//        Deque<Integer> deque = new LinkedList<>();
//        deque.addFirst(1); //1
//        deque.addFirst(2); //2 1
//        deque.addLast(3); //2 1 3
//        deque.addLast(4); //2 1 3 4
//        System.out.println(deque);
////        deque.removeFirst(); //1
//        deque.removeLast();
//        System.out.println(deque);
//
//        System.out.println("first el = " + deque.getFirst());
//        System.out.println("last el = " + deque.getLast());

        //Question 7
        //Stack and Queue using Deque
//        Stack s = new Stack();
//        s.push(1);
//        s.push(2);
//        s.push(3);
//        System.out.println("peek = " + s.peek());
//        System.out.println(s.pop());
//        System.out.println(s.pop());
//        System.out.println(s.pop());


        Queue q = new Queue();
        q.add(1);
        q.add(2);
        q.add(3);
        System.out.println("peek = " + q.peek());
        System.out.println(q.remove());
        System.out.println(q.remove());
        System.out.println(q.remove());



    }
}