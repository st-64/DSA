import java.util.*;

public class Main {
    /*
        Merge K Sorted Linked List
            -We have K linked lists each of size N
            and each list is sorted in non-decreasing
            order, merge them into a single sorted(non
            -decreasing order) linked list and print the
            sorted linked list as output.

            Sample Input 1 :
            K = 3, N = 3
            list1 = 1->3->7->NULL
            list2 = 2->4->8->NULL
            list3 = 9->10->11->NULL

            sample Output 1 : 1->2->3->4->5->6->7->8->9->10->->11NULL
        */
    static class Node {
        int data;
        Node next;

        Node (int data) {
            this.data = data;
            this.next = null;
        }
    }

    static class NodeComparator implements Comparator<Node> {
        /*
        1. if this method returns -ve value - that means k1 < k2
        2. if it returns +ve value - that means k1 > k2
        3. if it returns 0 - both the objects are equal
        */
        public int compare(Node k1, Node k2) {
            if (k1.data > k2.data)
                return 1;
            else if (k1.data < k2.data)
                return -1;
            else
                return 0;
        }
    }

    static Node mergeKSortedLists(Node[] arr, int k) { // TC: O(nk*logk) SC: O(k)
        PriorityQueue<Node> pq = new PriorityQueue<>(new NodeComparator());
        Node head = new Node(-1);
        Node tail = head;
        for (int i = 0; i < k; i++) {
            if (arr[i] != null) {
                pq.add(arr[i]);
            }
        }

        if (pq.isEmpty()) {
            return  null;
        }

        while (!pq.isEmpty()) {
            Node curr = pq.poll();
            tail.next = curr;
            tail = tail.next;
            if (curr.next != null)
                pq.add(curr.next);
        }

        return head.next;
    }

    static void printList(Node node) {
        while (node != null) {
            System.out.print(node.data+" ");
            node = node.next;
        }
    }
    public static void main(String[] args) {
        /*
        Merge K Sorted Linked List
            Sample Input 1 :
            K = 3, N = 3
            list1 = 1->3->7->NULL
            list2 = 2->4->8->NULL
            list3 = 9->10->11->NULL

            sample Output 1 : 1->2->3->4->5->6->7->8->9->10->->11NULL
        */
        int k = 3;
        Node [] a = new Node[k];

        Node head1 = new Node(1);
        head1.next = new Node(3);
        head1.next.next = new Node(7);
        a[0] = head1;

        Node head2 = new Node(2);
        head2.next = new Node(4);
        head2.next.next = new Node(8);
        a[1] = head2;

        Node head3 = new Node(9);
        head3.next = new Node(10);
        head3.next.next = new Node(11);
        a[2] = head3;

        Node res = mergeKSortedLists(a, k);

        if (res != null)
            printList(res);
        System.out.println();

    }
}