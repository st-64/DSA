import java.util.*;

public class Main {
    //Question 4
    //Reversing the first K elements of a Queue.
    /*
    We have an integer K and a Queue of integers, we need to reverse
    the order of the first K elements of the queue. Leaving the other
    elements in the same relative order.
    */

//    public static void reverseKElements(Queue<Integer> q, int k) {
//        if (q == null || k <= 0 || k > q.size()) return;
//
//        Stack<Integer> stack = new Stack<>();
//
//        // Step 1: Push first k elements into the stack (reverses order)
//        for (int i = 0; i < k; i++) {
//            stack.push(q.remove());
//        }
//
//        // Step 2: Enqueue back the stack elements (reversed portion)
//        while (!stack.isEmpty()) {
//            q.add(stack.pop());
//        }
//
//        // Step 3: Move the remaining elements (n - k) to the back to maintain order
//        int remaining = q.size() - k;
//        for (int i = 0; i < remaining; i++) {
//            q.add(q.remove());
//        }
    public static void reverseKElements(Queue<Integer> q, int k) {
        if (q == null || k <= 0 || k > q.size()) return;

        Deque<Integer> deque = new LinkedList<>();

        // Step 1: Push first k elements into the stack (reverses order)
        for (int i = 0; i < k; i++) {
            deque.addFirst(q.remove());
        }

        // Step 2: Enqueue back the stack elements (reversed portion)
        while (!deque.isEmpty()) {
            q.add(deque.removeFirst());
        }

        // Step 3: Move the remaining elements (n - k) to the back to maintain order
        int remaining = q.size() - (q.size() - k);
        for (int i = 0; i < remaining; i++) {
            q.add(q.remove());
        }
    }

    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        /*
        remove()
        Returns: The head of the queue.
        Throws: NoSuchElementException if the queue is empty.
        Use when you're sure the queue is not empty.
        */
//        System.out.println(queue.remove());

        /*
        poll()
        Returns: The head of the queue, or null if the queue is empty.
        Does NOT throw an exception.
        Safe to use when the queue might be empty.
        */
//        System.out.println(queue.poll());

        //Question 4
        //Reversing the first K elements of a Queue.
        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);
        queue.add(50);
        queue.add(60);
        queue.add(70);
        queue.add(80);
        queue.add(90);
        queue.add(100);

        System.out.println(queue);
        reverseKElements(queue, 5);
        System.out.println(queue);


    }
}