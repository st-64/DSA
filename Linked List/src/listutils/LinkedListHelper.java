package listutils;

public class LinkedListHelper {
    public Node head;
    public Node tail;
    public static int size;
//    public Node getTail(){
//        return this.tail;
//    }
//
//    public Node getHead(){
//        return this.head;
//    }
    //O(1)
    public void addFirst(int data) {
        //step1 = create new node
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            size++;
            return;
        }

        size++;
        //Step2 - newNode next = head
        newNode.next = head; // Link

        //Step3 - head = newNode
        head = newNode;
    }
    //O(1)
    public void addLast(int data) {
        Node newNode = new Node(data);
        size++;
        if(head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

//    public void addLast(int data) {
//        //step1 = create new node
//        Node newNode = new Node(data);
//
//        if (head == null) {
//            head = tail = newNode;
//        } else {
//            // Skip this if you can trust your tail to never be null when head != null
//            if (tail == null || tail.next != null) {
//                // Recovery: find real tail
//                Node temp = head;
//                // Protect against cycle
//                int maxSteps = size + 5; // failsafe limit
//                int steps = 0;
//                while (temp.next != null && steps < maxSteps) {
//                    temp = temp.next;
//                    steps++;
//                }
//                // In case of cycle
//                if (steps >= maxSteps) {
//                    System.out.println("Cycle detected! Aborting addLast.");
//                    return;
//                }
//                tail = temp;
//            }
//
//            tail.next = newNode;
//            tail = newNode;
//        }
//
//        size++;
//    }

    //O(n)
    public void print() {
        if (head == null) {
            System.out.println("LL is Empty!");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public void add(int idx, int data) {
        if (idx == 0) {
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        size++;
        Node temp = head;
        int i = 0;

        while (i < idx-1) {
            temp = temp.next;
            i++;
        }

        //i = idx-1; temp -> prev
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public int removeFirst() {
        if (size == 0) {
            System.out.println("LL is empty! ");
            return Integer.MIN_VALUE;
        } else if (size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;
    }

    public int removeLast() {
        if (size == 0) {
            System.out.println("LL is empty! ");
            return Integer.MIN_VALUE;
        } else if (size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        //prev : i = size-2
        Node prev = head;
        for (int i = 0; i < size-2; i++) {
            prev = prev.next;
        }
        int val = prev.next.data; //tail.data
        prev.next = null;
        size--;
        return val;
    }

    public int iterativeSearch(int key) { //O(n)
        Node temp = head;
        int i = 0;

        while (temp != null) {
            if (temp.data == key) { // Key found case
                return i;
            }
            temp = temp.next;
            i++;
        }
        //Key not found case
        return -1;
    }

    public int helper(Node head, int key) {
        if (head == null) {
            return -1;
        }

        if (head.data == key) {
            return 0;
        }

        int idx = helper(head.next, key);

        if (idx == -1) {
            return -1;
        }

        return idx+1;
    }

    public int recursiveSearch(int key) {
        return helper(head, key);
    }

    //3 variables and 4 steps to complete a reverse LL
    public void reverse() {
        Node prev = null;
        Node curr = tail = head;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    //Find and remove Nth node form End
    public void deleteNthFromEnd (int n) {
        //calculate size of ll
        int sz = 0;
        Node temp = head;
        while (temp != null) {
            temp = temp.next;
            sz++;
        }

        if (n == sz) {
            head = head.next; // removeFirst
            return;
        }

        //sz-n
        int i = 1;
        int iToFind = sz-n;
        Node prev = head;
        while (i < iToFind) {
            prev = prev.next;
            i++;
        }

        prev.next = prev.next.next;
//        return;
    }

    //Check if a LL is Palindrome or not
    public boolean checkPalindrome() {
        if (head == null || head.next == null) {
            return true;
        }

        //step1 - find
        Node midNode = findMid(head);

        //step2 - reverse 2nd half
        Node prev = null;
        Node curr = midNode;
        Node next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node right = prev; //right half head
        Node left = head; //left half head

        while (right != null) {
            if (left.data != right.data) {
                return false;
            }
            left = left.next;
            right = right.next;
        }

        return true;
    }
    //Slow-Fast Approach
    public Node findMid(Node head) { //helper
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next; //+1 (Turtle)
            fast = fast.next.next; //+2 (Hare)
        }
        return slow; //slow is my midNode
    }
    public int getSize(){
        return size;
    }

    //floyd's cycle find approach
    public boolean isCycle() {
        Node slow = head; //+1
        Node fast = head; // +2

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true; //cycle exists
            }
        }
        return false; //cycle doesn't exists
    }

    public void makeCycle(LinkedListHelper obj){
//        Node temp = obj.tail;
//        temp = head;
//        while(temp.next != null){
//            temp = temp.next;
//        }
        obj.tail.next = obj.head.next;

    }
    //Remove a loop/cycle in a LL
    public void removeCycle() {
        //detect cycle
        Node slow = head;
        Node fast = head;
        boolean cycle = false;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (fast == slow) {
                cycle = true;
                break;
            }
        }

        if (!cycle) {
            return;
        }

        //find meeting point
        slow = head;
        Node prev = head; //last node
        while (slow != fast) {
            prev = fast;
            slow = slow.next;
            fast = fast.next;
        }

        //remove cycle -> last.next = null
//        if (prev == null) return;
        prev.next = null;
    }
    /*
    Make a method getNode() which takes index value and return that node
    */
    public Node getNodeByIdx (int idx) {
        Node temp = head;
        int count = 0;
        while (count < idx){
            count++;
            temp = temp.next;
        }
        return temp;
    }

    // Public method to sort and auto-update head and tail
    public void sort() {
        head = mergeSort(head);
        updateTail();
    }

    //GET MID
    public Node getMid(Node head) {
        Node slow = head;
        Node fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        Node mid = slow;
        return mid;
    }

    //Merge Sort in LL
    public Node mergeSort(Node head) {
        if (head == null || head.next == null) {
            return head;
        }

        //find mid
        Node mid = getMid(head);

        //left & right MS
        Node rightHead = mid.next;
        mid.next = null;
        //left part of MS
        Node newLeft = mergeSort(head);
        //right part of MS
        Node newRight = mergeSort(rightHead);

       return merge(newLeft, newRight);
    }

    public Node merge(Node head1, Node head2) {
        Node tempNode = new Node(-1);
        Node temp = tempNode;

        while (head1 != null  && head2 != null) {
            if (head1.data <= head2.data) {
                //left part is less than right part than it will be got this
                temp.next = head1;
                head1 = head1.next;
                temp = temp.next;
            } else {
                //left part is greater than right part than it will be got this
                temp.next = head2;
                head2 = head2.next;
                temp = temp.next;
            }
        }

//        while (head1 != null) {
//            temp.next = head1;
//            head1 = head1.next;
//            temp = temp.next;
//        }
//
//        while (head2 != null) {
//            temp.next = head2;
//            head2 = head2.next;
//            temp = temp.next;
//        }
        if (head1 != null) temp.next = head1;
        if (head2 != null) temp.next = head2;

        return tempNode.next;
    }
    private void updateTail() {
        Node temp = head;
        if (temp == null) {
            tail = null;
            return;
        }
        while (temp.next != null) {
            temp = temp.next;
        }
        tail = temp;
    }

    public void zigZagLL() {
        //find mid
        Node mid = getMid(head);

        //reverse 2nd half
        Node curr = mid.next;
        mid.next = null;
        Node prev = null;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node left = head;
        Node right = prev;
        Node nextL, nextR;

        //alternative merging
        while(left != null && right != null) {
            nextL = left.next;
            left.next = right;
            nextR = right.next;
            right.next = nextL;

            left = nextL;
            right = nextR;
        }
    }
}
