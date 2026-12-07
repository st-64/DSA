/*
AVL Trees:
Self Balancing BST.

Property: |HL-HR| < 2
     Balanced
        8
       / \
      5   10
     / \    \
    3   6    11


    Unbalanced
        5
         \
          6
           \
            8
             \
              10
                \
                 11


Rotation:
1. Balance Factor
2. Case
3. Rotation

   LL Case: "Right Rotation"
   AVL Tree      Insert 10         After Rotation
       30           30                  20
       /            /                  /  \
      20           20                 10   30
                     \
                      10

   LR Case: "1st Left then Right Rotation"
   AVL Tree      Insert 10         After Rotation
       30           30                  20
       /            /                  /  \
      10           10                 10   30
                     \
                      20

   RR Case: "Left Rotation"
   AVL Tree      Insert 10         After Rotation
       10           10                  20
         \            \                /  \
          20           20             10   30
                         \
                          30

   RL Case: "1st Right then Left Rotation"
   AVL Tree      Insert 10         After Rotation
       10           10                  20
         \            \                /  \
          30          30              10   30
                      /
                     20


LL Case in AVL example

               A                     After LL Rotation
              / \                           B
             B   A(r)                     /   \
            / \                         C       A
           C   B(r)                   /  \     /  \
          / \                       C(l) C(r) B(r) A(r)
       C(l) C(r)

LR Case in AVL example
            A                       After LR Rotation
           / \                             C
          B   A(r)                       /   \
         / \                           B       A
       B(l) C                        /  \     /  \
           / \                     B(l) C(l) C(r) A(r)
         C(l)  C(r)



Creating an AVL Tree                         1. insert as BST
40, 20, 10, 25, 30, 22, 50                   2. BF Unbalanced
                                                    |
                                                   Case
                                                    |
                                                  Rotate
*/
public class AVLTree {
    public static class Node {
        int data, height;
        Node left, right;

        public Node(int data) {
            this.data = data;
            height = 1;
        }
    }

    public static Node root;

    public static int height(Node root) {
        if (root == null) {
            return 0;
        }

        return root.height;
    }

    static int max (int a, int b) {
        return Math.max(a, b);
    }

    //Left rotate subtree rooted with x
    public static Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        //Perform rotation
        y.left = x;
        x.right = T2;

        //Update Heights
        x.height = max(height(x.left), height(x.right)) +1;
        y.height = max(height(y.left), height(y.right)) +1;

        //return new root
        return y;
    }

    //Right rotate subtree rooted with y
    public static Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        //Perform rotation
        x.right = y;
        y.left = T2;

        //Update Heights
        y.height = max(height(y.left), height(y.right)) +1;
        x.height = max(height(x.left), height(x.right)) +1;

        //return new root
        return x;
    }

    public static int getBalance(Node root) {
        if (root == null) return 0;

        return height(root.left) - height(root.right);
    }

    public static Node insert(Node root, int key) {
        if (root == null) return new Node(key);

        if (key < root.data)
            root.left = insert(root.left, key);
        else if (key > root.data)
            root.right = insert(root.right, key);
        else
            return root; // Duplicate keys not allowed

        //Update root height
        root.height = 1 + Math.max(height(root.left), height(root.right));

        //Get root's balance factor
        int bf = getBalance(root);

        //Left Left Case
        if (bf > 1 && key < root.left.data)
            return rightRotate(root);

        //Right Right Case
        if (bf < -1 && key > root.right.data)
            return leftRotate(root);

        //Left Right Case
        if (bf > 1 && key > root.left.data) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        //Right Left Case
        if (bf < -1 && key < root.right.data) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root; //returned if AVL balanced
    }

    public static void preorder(Node root) {
        if (root == null) return;

        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }
    public static void main(String[] args) {
        root = insert(root, 10);
        root = insert(root, 20);
        root = insert(root, 30);
        root = insert(root, 40);
        root = insert(root, 50);
        root = insert(root, 25);

        /*
                AVL Tree
                    30
                   /  \
                  20   40
                 / \     \
                10 25    50
        */

        preorder(root);

    }
}