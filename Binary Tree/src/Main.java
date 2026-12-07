import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

public class Main {
    //Binary Tree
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

    //Build Tree Preorder
//    static class BinaryTree {
//        static int idx = -1;
//        public static Node buildTree(int [] nodes) {
//            idx++;
//            if (nodes[idx] == -1) {
//                return null;
//            }
//
//            Node newNode = new Node(nodes[idx]);
//            newNode.left = buildTree(nodes);
//            newNode.right = buildTree(nodes);
//
//            return newNode;
//        }
//
//        //Tree Traversal
//        //Preorder Traversal
//        public static void preorder(Node root) {
//            if (root == null) {
//                return;
//            }
//
//            System.out.print(root.data + " ");
//            preorder(root.left);
//            preorder(root.right);
//
//        }
//
//        //Inorder Traversal
//        public static void inorder(Node root) {
//            if (root == null) {
//                return;
//            }
//
//            inorder(root.left);
//            System.out.print(root.data + " ");
//            inorder(root.right);
//
//        }
//
//        //Postorder Traversal
//        public static void postorder(Node root) {
//            if (root == null) {
//                return;
//            }
//
//            postorder(root.left);
//            postorder(root.right);
//            System.out.print(root.data + " ");
//
//        }
//
//        //Level Order Traversal
//        public static void levelOrder(Node root) {
//            if (root == null) {
//                return;
//            }
//
//            Queue<Node> q = new LinkedList<>();
//            q.add(root);
//            q.add(null);
//
//            while(!q.isEmpty()) {
//                Node currNode = q.remove();
//                if (currNode == null) {
//                    System.out.println();
//                    if (q.isEmpty()) {
//                        break;
//                    } else {
//                        q.add(null);
//                    }
//                } else {
//                    System.out.print(currNode.data + " ");
//                    if (currNode.left != null) {
//                        q.add(currNode.left);
//                    }
//
//                    if (currNode.right != null) {
//                        q.add(currNode.right);
//                    }
//                }
//            }
//        }
//    }

    //Height Of Tree
    public static int height(Node root) {
        if (root == null) {
            return 0;
        }

        int lh = height(root.left);
        int rh = height(root.right);
        return Math.max(lh, rh) + 1;
    }

    //Count Of Nodes
    public static int count(Node root) {
        if (root == null) {
            return 0;
        }

        int leftCount = count(root.left);
        int rightCount = count(root.right);
        return leftCount + rightCount + 1;
    }

    //Sum Of Nodes
    public static int sumOfNodes(Node root) {
        if (root == null) {
            return 0;
        }

        int leftCount = sumOfNodes(root.left);
        int rightCount = sumOfNodes(root.right);
        return leftCount + rightCount + root.data;
    }

    //Diameter Of a Tree
    //Approach 1
    //no. of nodes in the longest path between 2 leaves.
//    public static  int diameter(Node root){ //TC/SC: O(n)
//        if (root == null) {
//            return 0;
//        }
//        int leftDiam = diameter(root.left);
//        int leftHt = height(root.left);
//        int rightDiam = diameter(root.right);
//        int rightHt = height(root.right);
//
//        int selfDiam = leftHt + rightHt + 1;
//
//        return Math.max(Math.max(leftDiam, rightDiam), selfDiam);
//    }

    //Approach 2
//    static class Info {
//        int diam;
//        int ht;
//
//        public Info(int diam, int ht) {
//            this.diam = diam;
//            this.ht = ht;
//        }
//    }
//
//    public static Info diameter(Node root) { //O(n)
//        if (root == null) {
//            return new Info(0, 0);
//        }
//
//        Info leftInfo = diameter(root.left);
//        Info rightInfo = diameter(root.right);
//
//        int diam = Math.max(Math.max(leftInfo.diam, rightInfo.diam), leftInfo.ht + rightInfo.ht + 1);
//        int ht = Math.max(leftInfo.ht, rightInfo.ht) + 1;
//
//        return new Info(diam, ht);
//    }

    /*
        Subtree of another Tree:
        Given the roots of two binary trees root
        and subRoot, return true if there is a subtree
        of root with the same structure and node values
        of subRoot and false otherwise.
    */

    public static boolean isIdentical(Node node, Node subRoot){
        if (node == null && subRoot == null) {
            return true;
        } else if (node == null || subRoot == null || node.data != subRoot.data) {
            return false;
        }

        if (!isIdentical(node.left, subRoot.left)) {
            return false;
        }

        if (!isIdentical(node.right, subRoot.right)) {
            return false;
        }

        return true;
    }

    public static boolean isSubTree(Node root, Node subRoot) {
        if (root == null) {
            return false;
        }

        if (root.data == subRoot.data) {
            if (isIdentical(root, subRoot)) {
                return true;
            }
        }

//        boolean leftAns = isSubTree(root.left, subRoot);
//        boolean rightAns = isSubTree(root.right, subRoot);

        return isSubTree(root.left, subRoot) || isSubTree(root.right, subRoot);
    }

    static class Info {
        Node node;
        int hd;

        public Info(Node node, int hd) {
            this.node = node;
            this.hd = hd;
        }
    }

    //Top View of a Tree
    public static void topView(Node root) {
        //Level Order
        Queue<Info> queue = new LinkedList<>();
        HashMap<Integer, Node> map = new HashMap<>();

        int min = 0, max = 0;
        queue.add(new Info(root, 0));
        queue.add(null);

        while (!queue.isEmpty()) {
            Info curr = queue.remove();
            if (curr == null) {
                if (queue.isEmpty()) {
                    break;
                } else {
                    queue.add(null);
                }
            } else {
                if (!map.containsKey(curr.hd)) { //first time my hd is occurring
                    map.put(curr.hd, curr.node);
                }

                if (curr.node.left != null) {
                    queue.add(new Info(curr.node.left, curr.hd-1));
                    min = Math.min(min, curr.hd-1);
                }

                if (curr.node.right != null) {
                    queue.add(new Info(curr.node.right, curr.hd+1));
                    max = Math.max(max, curr.hd+1);
                }
            }
        }
        for (int i = min; i <= max; i++) {
            System.out.print(map.get(i).data+" ");
        }
        System.out.println();
    }

    //Kth Level Of Tree
    //k=3, ans= 4, 5, 6, 7
    /*

                    1
                   / \
                  2   3
                 / \  / \
                4  5 6   7
     */

    public static void kLevel(Node root, int level, int k, int ht) {
        if (root == null) {
            return;
        } else if (k > ht || k<=0) {
            System.out.println("K is greater than tree height or less than equal to zero");
            return;
        }

        if (level == k) {
            System.out.print(root.data+" ");
            return;
        }

        kLevel(root.left, level+1, k, ht);
        kLevel(root.right, level+1, k, ht);
    }

    //Lowest Common Ancestor (Approach 1)
    public static boolean getPath(Node root, int n, ArrayList<Node> path) {
        if (root == null) {
            return false;
        }

        path.add(root);
        if (root.data == n) {
            return true;
        }

        boolean foundLeft = getPath(root.left, n, path);
        boolean foundRight = getPath(root.right, n, path);

        if (foundLeft || foundRight) {
            return true;
        }

        path.removeLast();
        return false;
    }

    public static Node lca(Node root, int n1, int n2) { //TC/SC: O(n)
        ArrayList<Node> path1 = new ArrayList<>();
        ArrayList<Node> path2 = new ArrayList<>();

        getPath(root, n1, path1);
        getPath(root, n2, path2);

        //last common Ancestor
        int i = 0;
        for (; i < path1.size() && i < path2.size(); i++) {
            if (path1.get(i) != path2.get(i)) {
                break;
            }
        }

        //last equal node -> i-1th
//        Node lca = path1.get(i-1);
        return path1.get(i-1);

    }

    //(Approach 2)
    public static Node lca2(Node root, int n1, int n2) {
        if (root == null || root.data == n1 || root.data == n2) {
            return root;
        }

        Node leftLca = lca2(root.left, n1, n2);
        Node rightLca = lca2(root.right, n1, n2);

        //leftLCA = valid rightLCA = null
        if (rightLca == null) {
            return leftLca;
        }
        if (leftLca == null) {
            return rightLca;
        }

        return root;
    }

    //Min Distance Between nodes
    public static int lcaDist(Node root, int n) {
        if (root == null) {
            return -1;
        }

        if (root.data == n) {
            return 0;
        }

        int leftDist = lcaDist(root.left, n);
        int rightDist = lcaDist(root.right, n);

        if (leftDist == -1 && rightDist == -1) {
            return -1;
        } else if (leftDist == -1) {
            return rightDist+1;
        } else {
            return leftDist+1;
        }
    }

    public static int minDist(Node root, int n1, int n2) { //TC: O(N)
        Node lca = lca2(root, n1, n2);
        int dist1 = lcaDist(lca, n1);
        int dist2 = lcaDist(lca, n2);

        return dist1 + dist2;
    }

    //Kth Ancestor of node
    public static int kAncestor(Node root, int n, int k) {
        if (root == null) {
            return -1;
        }
        if (root.data == n) {
            return 0;
        }

        int leftDist = kAncestor(root.left, n, k);
        int rightDist = kAncestor(root.right, n, k);

        if (leftDist == -1 && rightDist == -1) {
            return -1;
        }

        int max = Math.max(leftDist, rightDist);
        if (max+1 == k) {
            System.out.println(root.data);
        }

        return max+1;
    }

    //Transform to Sum Tree
    //Each node = sum of left and right subtrees
    public static int transform(Node root) {
        if (root == null) {
            return 0;
        }

        int leftChild = transform(root.left);
        int rightChild = transform(root.right);

        int data = root.data;

        int newLeft = root.left == null ? 0 : root.left.data;
        int newRight = root.right == null ? 0 : root.right.data;

        root.data = newLeft + leftChild + newRight + rightChild;

        return data;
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

    public static void main(String[] args) {
//        int [] nodes = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
//        BinaryTree tree = new BinaryTree();
//        Node root = tree.buildTree(nodes);
//        System.out.println(root.data);

        //Tree Traversal
//        tree.preorder(root);
//        tree.inorder(root);
//        tree.postorder(root);
//        tree.levelOrder(root);

        //Height Of Tree
        /*

                    1
                   / \
                  2   3
                 / \  / \
                4  5 6   7
        */

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

//        System.out.println(height(root));

        //Count Of Nodes
//        System.out.println(count(root));

        //Sum Of Nodes
//        System.out.println(sumOfNodes(root));

        //Diameter of Tree
//        System.out.println(diameter(root)); //Approach 1
//        System.out.println(diameter(root).diam); //approach 2

        /*
        Subtree of another Tree:
        Given the roots of two binary trees root
        and subRoot, return true if there is a subtree
        of root with the same structure and node values
        of subRoot and false otherwise.

              SubTree:
                2
               / \
              4   5
        */
//        Node subRoot = new Node(2);
//        subRoot.left = new Node(4);
//        subRoot.right = new Node(5);
//
//        System.out.println(isSubTree(root, subRoot));

        //Top View of a Tree
//        topView(root);

        //Kth Level Of a Tree
//        int ht = height(root);
//        kLevel(root, 1, 0, ht);

        //Lowest common Ancestor (Approach 1)
//        System.out.println(lca(root, 2, 1).data);

        //Lowest common Ancestor (Approach 2)
//        System.out.println(lca2(root, 4, 7).data);


        //Min Distance Between nodes
//        System.out.println(minDist(root, 5, 6));

        //Kth Ancestor of node
//        kAncestor(root, 7, 1);

        //Transform to Sum  Tree
        /*
                1                       27
               / \                     /  \
              2   3        ----->     9    13
             / \ / \                 / \   / \
            4  5 6  7               0   0 0   0
        */

        transform(root);
        levelOrder(root);

    }
}