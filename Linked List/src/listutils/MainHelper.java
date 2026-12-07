package listutils;
import java.util.*; //JCF -> optimized
public class MainHelper {
    LinkedListHelper ll = new LinkedListHelper();
    public void MainLLHelper() {
//        ll.head = new Node(1);
//        ll.head.next = new Node(2);

//        System.out.println(ll.head.data + "->" + ll.head.next.data + "->" +  ll.head.next.next);
//        ll.print(); //1->2->null
//        ll.addFirst(2);
//        ll.print(); //2->1->2->null
//        ll.addFirst(1);
//        ll.print(); //1->2->1->2->null
//        ll.addLast(3);
//        ll.print(); //1->2->1->2->3->null
//        ll.addLast(4);
//        ll.print(); //1->2->1->2->3->4->null
//        ll.add(4, 5);
//        ll.print(); //1->2->1->2->5->3->4->null
//        ll.add(0, 0);
//        ll.print(); //0->1->2->1->2->5->3->4->null
//        System.out.println(ll.getSize());
//        System.out.println("Removed value = " + ll.removeFirst());
//        ll.print();
//        System.out.println(ll.getSize());
//        System.out.println("Removed value = " + ll.removeFirst());
//        ll.print();
//        System.out.println(ll.getSize());
//        System.out.println("Key is found at index = " + ll.iterativeSearch(1));
//        System.out.println("Key is found at index = " + ll.recursiveSearch(1));
//        ll.reverse();
//        ll.print();
//        ll.deleteNthFromEnd(3);
//        ll.print();

//
//        if (ll.checkPalindrome()) {
//            System.out.println("LL is a Palindrome");
//        } else {
//            System.out.println("LL is not a Palindrome");
//        }


        //detect a loop/cycle in a LL
//        ll.add(0, 1);
//        ll.add(1, 2);
//        ll.add(2, 3);
//        ll.tail.next = ll.head;
        //1->2->3->1

//        ll.addFirst(1);
//        ll.addFirst(2);
//        ll.addFirst(3);
//        ll.addFirst(4);
//        ll.addFirst(5);
//        ll.addFirst(6);
//        ll.addFirst(7);
//        ll.addFirst(8);
//        ll.addFirst(9);
//        ll.print();
//        ll.tail.next = ll.getNodeByIdx(1); //1->2->3->4->5->6->7->8->2
//        System.out.println(ll.getNodeByIdx(4));


//        ll.head = new Node(1);
//        ll.head.next = new Node(2);
//        ll.head.next.next = new Node(3);
//        ll.head.next.next.next = ll.head;
//        System.out.println(ll.isCycle());
//        if (ll.isCycle()) {
//            System.out.println("LL cycle exists!");
//        } else {
//            System.out.println("LL cycle doesn't exists!");
//        }
//
//        ll.removeCycle();
//
//        if (ll.isCycle()) {
//            System.out.println("LL cycle exists!");
//        } else {
//            System.out.println("LL cycle doesn't exists!");
//        }
//        ll.print();

        //LL in Java collections Framework
        //create objects - Integer, Float, Double, Character
//        LinkedList<Integer> list = new LinkedList<>();
//        //add
//        list.add(1);
//        list.add(2);
//        list.add(3);
//        list.add(4);
//        System.out.println(list);
//
//        //remove
//        list.remove(1);
//        System.out.println(list);

        //Merge Sort in LL
//        ll.sort();
//        ll.print();

        //Zig Zag in LL
//        ll.zigZagLL();
//        ll.print();

        //Doubly Linked List oin Java
        DoublyLinkedListHelper dll = new DoublyLinkedListHelper();

        dll.addFirst(3);
        dll.addFirst(2);
        dll.addFirst(1);
        dll.addFirst(0);
        dll.print();
        System.out.println(DoublyLinkedListHelper.size);
        dll.removeFirst();
        dll.print();
        System.out.println(DoublyLinkedListHelper.size);
        dll.reverse();
        dll.print();



    }
    public void MainDLLHelper(){
        System.out.println("DLL Operation coming soon....");
    }

}
