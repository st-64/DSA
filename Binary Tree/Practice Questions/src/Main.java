import java.util.*;
import java.util.LinkedList;
import java.util.Queue;

public class Main {
    public static class Node {
        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    //Min height/depth of a Tree
    public static int dfs(Node root) {
        if (root == null) return 0;

        int ld = dfs(root.left);
        int rd = dfs(root.right);

        if (root.left == null) return rd+1;
        if (root.right == null) return ld +1;

        return Math.min(ld, rd) +1;
    }

    //Level Order Traversal
    public static void levelOrder(Node root) {
        if (root == null) {
            return;
        }

        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);

        while(!q.isEmpty()) {
            Node currNode = q.remove();
            if (currNode == null) {
                System.out.println();
                if (q.isEmpty()) {
                    break;
                } else {
                    q.add(null);
                }
            } else {
                System.out.print(currNode.data + " ");
                if (currNode.left != null) {
                    q.add(currNode.left);
                }

                if (currNode.right != null) {
                    q.add(currNode.right);
                }
            }
        }
    }

    //It is my original code

//    static class Info {
//        int ht;
//        boolean isBalanced;
//
//        public Info(int ht, boolean isBalanced) {
//            this.ht = ht;
//            this.isBalanced = isBalanced;
//        }
//    }
//
//    public static Info checkBalanced(Node root) {
//        if(root == null) return new Info(0, true);
//
//        Info lH = checkBalanced(root.left);
//        Info rH = checkBalanced(root.right);
//
//        int h = Math.max(lH.ht, rH.ht) +1;
//        boolean flag = Math.abs(lH.ht - rH.ht) <= 1;
//
//        boolean isBal = flag && lH.isBalanced && rH.isBalanced;
//
//        return new Info(h, isBal);
//    }


    //chatGPT optimized my code
    // Java 16+ version using record
//    record Info(int ht, boolean isBalanced) {}
//
//    public static Info checkBalanced(Node root) {
//        if (root == null) return new Info(0, true);
//
//        Info left = checkBalanced(root.left);
//        if (!left.isBalanced) return new Info(0, false);
//
//        Info right = checkBalanced(root.right);
//        if (!right.isBalanced) return new Info(0, false);
//
//        if (Math.abs(left.ht - right.ht) > 1) return new Info(0, false);
//
//        int height = Math.max(left.ht, right.ht) + 1;
//        return new Info(height, true);
//    }

    //Archit sir code
    boolean isBalancedTree = true;
    public int isBalanced(Node root) {
        if (root == null) return 0;

        int lH = isBalanced(root.left);
        int rH = isBalanced(root.right);

        if (Math.abs(lH-rH) > 1) {
            isBalancedTree = false;
        }

        return Math.max(lH, rH) + 1;
    }
    public static void main(String[] args) {
        //Min height/depth of a Tree
        Node root = new Node(10);
        root.left = new Node(20);
        root.right = new Node(30);
        root.left.left = new Node(40);
        root.left.right = new Node(50);
        root.right.right = new Node(60);
        root.left.left.left = new Node(70);
        root.left.left.right = new Node(80);
        root.right.right.left = new Node(90);

//        System.out.println("Min Height/Depth of a Tree : " + dfs(root));
//        levelOrder(root);
//        System.out.println(balanceTree(root));

//        System.out.println(checkBalanced(root).isBalanced);
        Main m = new Main();
        m.isBalanced(root);
        System.out.println(m.isBalancedTree);
    }


}