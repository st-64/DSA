/*
What is BST?
:- *Binary Tree

a. left Subtree Nodes < Root
b. Right Subtree Nodes > Root
c. Left and Right Subtree are also
   BST with no duplicates

           BST
            4
           /  \
          2    6
         / \  / \
        1  3  5  7

Special Property:
- Inorder Traversal of BST gives a
  sorted sequences.

  o/p: 1, 2, 3, 4, 5, 6, 7
*/

import java.util.ArrayList;

public class Main {
    public static class Node {
        int data;
        Node left, right;

        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    //Build BST
    public static Node insert(Node root, int val) {
        if (root == null) {
            return new Node(val);
        }

        if (root.data > val) {
            //Left Subtree
            root.left = insert(root.left, val);
        } else {
            //Right Subtree
            root.right = insert(root.right, val);
        }

        return root;
    }

    //Inorder traversal
    public static void printBST(Node root) {
        if (root == null) {
            return;
        }

        printBST(root.left);
        System.out.print(root.data + " ");
        printBST(root.right);
    }

    /*
     Search a BST:
                8         Key = 1
               /  \
              5    10
             / \     \
            3   6    11
           / \         \
          1   4        14
    */

    public static boolean searchBST(Node root, int key) {
        if (root == null) return false;

        if (root.data == key) {
            return true;
        }

        if (root.data > key) {
            return searchBST(root.left, key);
        } else {
            return searchBST(root.right, key);
        }
    }

    /*
    Delete a Node :
    1. Nod child (Leaf Node)
    2. One child
    3. Two Children
    */
    public static Node findInorderSuccessor(Node root) {
        while (root.left != null) {
            root = root.left;
        }

        return root;
    }

    public static Node delete(Node root, int key) {
        if (root == null) {
            System.out.println("this key is not exist in this BST: ");
            return null;
        }

        if (root.data < key) {
            root.right = delete(root.right, key);
        } else if (root.data > key) {
            root.left = delete(root.left, key);
        } else { //Voila
            //case 1 - leaf node
            if (root.left == null && root.right == null) {
                return null;
            }
            
            //case 2 - single child
            if (root.right == null) {
                return root.left;
            }

            if (root.left == null) {
                return root.right;
            }

            //case 3 - both children
            Node IS = findInorderSuccessor(root.right);
            root.data = IS.data;
            root.right = delete(root.right, IS.data);
        }
        return root;
    }

    //Print in Range
    public static void printInRange(Node root, int k1, int k2) {
        if (root == null) return;

        if (root.data >= k1 && root.data <= k2) {
            printInRange(root.left, k1, k2);
            System.out.print(root.data+" ");
            printInRange(root.right, k1, k2);
        } else if (root.data < k1){
            printInRange(root.left, k1, k2);
        } else {
            printInRange(root.right, k1, k2);
        }
    }

    //Root to Leaf Paths
    public static void printPath(ArrayList<Integer> path) {
        for (int i : path) {
            System.out.print(i + "->");
        }
        System.out.println("N");
    }

    public static void printRoot2Leaf(Node root, ArrayList<Integer> path) {
        if (root == null) return;

        path.add(root.data);
        if (root.left == null && root.right == null) {
            printPath(path);
        }

        printRoot2Leaf(root.left, path);
        printRoot2Leaf(root.right, path);
//        path.remove(path.size()-1);
        path.removeLast();
    }

    /*
    Validate BST:
    Approach 1: Compare with left & right node
    Approach 2: check if max value in left
                subtree < node and min value
                in right subtree > node

                 8
               /  \
              5    10
             / \     \
            3   6    11
           / \         \
          1   4        14

    */

    public static boolean isValidBST(Node root, Node min, Node max) {
        if (root == null) return true;

        if (min != null && root.data <= min.data) {
            return false;
        } else if (max != null && root.data >= max.data) {
            return false;
        }

        return isValidBST(root.left, min, root) && isValidBST(root.right, root, max);
    }

    //Mirror a BST
    public static Node createMirror(Node root) {
        if (root == null) return null;

        root.left = createMirror(root.left);
        root.right = createMirror(root.right);

        //Swap Nodes
        Node temp = root.left;
        root.left = root.right;
        root.right = temp;

        return root;
    }

    public static void preorder(Node root) {
        if (root == null) return;

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    //Sorted Array to Balanced BST
    public static Node createBST(int [] arr, int st, int en) {
        if (st > en) return null;

//        int mid = (st+en)/2;
        int mid = st+(en-st)/2;
        Node root = new Node(arr[mid]);
        root.left = createBST(arr, st, mid-1);
        root.right = createBST(arr, mid+1, en);

        return root;
    }

    //Convert BST to Balanced BST
    public static void inorderBST(Node root, ArrayList<Integer> nodes) {
        if (root == null) {
            return;
        }

        inorderBST(root.left, nodes);
        nodes.add(root.data);
        inorderBST(root.right, nodes);

    }

    public static Node createBSTForBalanced(ArrayList<Integer> arr, int st, int en) {
        if (st > en) return null;

//        int mid = (st+en)/2;
        int mid = st+(en-st)/2;
        Node root = new Node(arr.get(mid));
        root.left = createBSTForBalanced(arr, st, mid-1);
        root.right = createBSTForBalanced(arr, mid+1, en);

        return root;
    }

    public static Node balanceBST(Node root) { //O(n)
        if (root == null) return null;
        //Inorder seq - O(n)
        ArrayList<Integer> inorder = new ArrayList<>();
        inorderBST(root, inorder);

        //sorted inorder -> balanced BST - O(n)
        root = createBSTForBalanced(inorder, 0, inorder.size()-1);

        return root;
    }

    //size of largest BST in BT
    public static class Info {
        boolean isBST;
        int size;
        int min;
        int max;
        public Info (boolean isBST, int size, int min, int max) {
            this.isBST = isBST;
            this.size = size;
            this.min = min;
            this.max = max;
        }
    }

    public static int maxBST = 0;
    public static Info largestBST(Node root) {
        if (root == null) {
            return new Info(true, 0, Integer.MAX_VALUE, Integer.MIN_VALUE);
        }

        Info leftInfo = largestBST(root.left);
        Info rightInfo = largestBST(root.right);
        int size = leftInfo.size + rightInfo.size + 1;
        int min = Math.min(root.data, Math.min(leftInfo.min, rightInfo.min));
        int max = Math.min(root.data, Math.max(leftInfo.max, rightInfo.max));

        if (root.data <= leftInfo.max || root.data >= rightInfo.min) {
            return  new Info(false, size, min, max);
        }

        if (leftInfo.isBST && rightInfo.isBST) {
            maxBST = Math.max(maxBST, size);
            return new Info(true, size, min, max);
        }

        return new Info(false, size, min, max);
    }

    //Merge 2 BSTs
    public static Node merge2BSTs(Node root1, Node root2) {
        //Step1
        ArrayList<Integer> arr1 = new ArrayList<>();
        inorderBST(root1, arr1);

        //Step2
        ArrayList<Integer> arr2 = new ArrayList<>();
        inorderBST(root2, arr2);

        //Merge
        int i=0, j = 0;
        ArrayList<Integer> finalArr = new ArrayList<>();
        while (i < arr1.size() && j < arr2.size()) {
            if (arr1.get(i) <= arr2.get(j)) {
                finalArr.add(arr1.get(i));
                i++;
            } else {
                finalArr.add(arr2.get(j));
                j++;
            }
        }

        while (i < arr1.size()) {
            finalArr.add(arr1.get(i));
            i++;
        }

        while (j < arr2.size()) {
            finalArr.add(arr2.get(j));
            j++;
        }

        //Sorted ArrayList -> Balanced BST
        return createBSTForBalanced(finalArr, 0, finalArr.size()-1);
    }


    public static void main(String[] args) {
//        int [] values = {8, 5, 3, 6, 10, 11};
//        Node root = null;
//        for (int i : values) {
//            root = insert(root, i);
//        }
//
//        printBST(root);
////
//        System.out.println();

        //Search BST
//        if (searchBST(root, 1)) {
//            System.out.println("Found");
//        } else {
//            System.out.println("Not Found");
//        }

        //Delete a Node
//        root = delete(root, 0);
//        printBST(root);

        //Print in Range
//        printInRange(root, 5, 12);

        //Root to leaf paths
//        printRoot2Leaf(root, new ArrayList<>());

        //Validate BST
//        if (isValidBST(root, null, null)) {
//            System.out.println("Valid");
//        } else {
//            System.out.println("Not Valid");
//        }
//
//        preorder(root);
//        System.out.println();
//        root = createMirror(root);
//        preorder(root);

        //Sorted Array to Balanced BST
//        int [] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        /*
                 5
               /  \
              2     8
             / \   / \
            1   3  6  9
                 \  \  \
                  4  7  10
        */
//        int [] arr = {3, 5, 6, 8, 10, 11, 12};
         /*
                 8
               /  \
              5    11
             / \   / \
            3   6 10  12
            expected BST
         */
//        Node root = createBST(arr, 0, arr.length-1);
//        preorder(root);

        //Convert BST to Balanced BST
        /*
                8
               / \
              6   10
             /     \
            5       11
           /         \
          3           12
        */
//        Node root = new Node(8);
//        root.left = new Node(6);
//        root.left.left = new Node(5);
//        root.left.left.left = new Node(3);
//
//        root.right = new Node(10);
//        root.right.right = new Node(11);
//        root.right.right.right = new Node(12);

        /*
                8
               /  \
              5    11
             / \   / \
            3   6 10  12
        */
//        printBST(root);
//        System.out.println();
//        root = balanceBST(root);


        //size of largest BST in BT
        /*
                50
              /    \
             30     60
            / \     / \
           5   20  45  70
                       / \
                      65  80
        */

//        Node root = new Node(50);
//        root.left = new Node(30);
//        root.left.left = new Node(5);
//        root.left.right = new Node(50);
//        root.right = new Node(60);
//        root.right.left = new Node(45);
//        root.right.right = new Node(70);
//        root.right.right.left = new Node(65);
//        root.right.right.right = new Node(80);

        /*
                60
               /  \
              45   70
                  /  \
                 65   80
             expected BST
        */

//        Info info = largestBST(root);
//        largestBST(root);
//        System.out.println("largest BST size = " + maxBST);

        /*
        Merge 2 BSTs:
            2        9
           / \      / \
          1   4    3   12
          BST1      BST2

                 3
               /   \
              1     9
               \   / \
                2  4 12
               Merged BST
        */
        Node root1 = new Node(2);
        root1.left = new Node(1);
        root1.right = new Node(4);

        Node root2 = new Node(9);
        root2.left = new Node(3);
        root2.right = new Node(12);

        System.out.println("BST1:");
        printBST(root1);
        System.out.println("\nBST2:");
        printBST(root2);

        System.out.println("\nMerged BST: ");
        Node r = merge2BSTs(root1, root2);
        printBST(r);


    }
}