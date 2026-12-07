import java.util.*;

public class Main {
    public static class TreeNode {
        int val;
        TreeNode left, right;

        public TreeNode(int val) {
            this.val = val;
            this.left = null;
            this.right = null;
        }
    }

    int sum;
    public void rangeSumBST(TreeNode root, int low, int high) {
        if(root != null) {
            this.rangeSumBST(root.left, low, high);

            if(root.val >= low && root.val <= high) {
                this.sum = this.sum + root.val;
            }

            this.rangeSumBST(root.right, low, high);
        }
    }

    public int rangeSumBST2(TreeNode root, int low, int high) {
        int sum = 0;
        Stack<TreeNode> s = new Stack<>();
        TreeNode curr = root;
        while (!s.isEmpty() || curr != null) {
            while (curr != null) {
                s.push(curr);
                curr = curr.left;
            }
            curr = s.pop();
            int data = curr.val;

            if (data >= low && data <= high) {
                sum = sum + curr.val;
            }
            curr = curr.right;
        }

        return sum;
    }

    public static void inorder(TreeNode root) {
        if (root == null) return;

        inorder(root.left);
        System.out.print(root.val + " ");
        inorder(root.right);
    }
                                               //Queue + AL(ans)
    //Diagonal Traversal Of a Tree [TC: O(n), SC: O(n) + O(n)]
    public static ArrayList<Integer> diagonalTraversal(TreeNode root) {
        ArrayList<Integer> ans = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();

        queue.add(root);

        while(!queue.isEmpty()) {
            TreeNode curr = queue.remove();

            while (curr != null) {
                if (curr.left != null)
                    queue.add(curr.left);
                ans.add(curr.val);
                curr = curr.right;
            }
        }
        return ans;
    }

    /*
    Number of Same Subtree
    (Find Duplicate Subtree LC)
            1
           /  \
          2   2
         /   /
        4   4
    */

    public static String dfs(TreeNode root, HashMap<String, Integer> mp, List<TreeNode> ans) {
        if(root == null) return "#";

        String left = dfs(root.left, mp, ans);
        String right = dfs(root.right, mp, ans);

        String st = left + "," + right + "," + (root.val);

        if (mp.containsKey(st)) {
            if(mp.get(st) == 1)
                ans.add(root);
            mp.put(st, mp.get(st) + 1);
        } else {
            mp.put(st, 1);
        }

        return st;
    }

    public static List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        List<TreeNode> ans = new ArrayList<>();
        HashMap<String, Integer> map = new HashMap<>();
        dfs(root, map, ans);

        return ans;
    }

    //Largest Number
    public static String largestNumber (int [] nums) {
        ArrayList<String> arr = new ArrayList<>();

        for (int num : nums) {
            arr.add(String.valueOf(num));
        }

        arr.sort((s1, s2) ->
        {
            return (s2 + s1).compareTo(s1 + s2);
        });

        StringBuilder sb = new StringBuilder();
        for (String s : arr) {
            sb.append(s);
        }

        String ans = sb.toString();
        if (ans.charAt(0) == '0')
            return "0";
        else
            return ans;
    }

    //Maximum Sum BST in BT
    int result;
    public int[] helper(TreeNode root) {
        if (root == null) {
            return new int[] {Integer.MAX_VALUE, Integer.MIN_VALUE, 0};
        }

        int [] left = helper(root.left);
        int [] right = helper(root.right);
        /*
        0 index -> largest in my left subtree
        1 index -> smallest in my right subtree
        sum -> sum so far
        */

        //No BST case
        if (left[1] >= root.val || right[0] <= root.val) {
            return new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE, 0};
        }

        int sum = left[2] + root.val + right[2];

        result = Math.max(sum, result);

        return new int[] {Math.min(root.val, left[0]), Math.max(root.val, right[1]), sum};
    }
    public int maxSumBST(TreeNode root) {
        result = Integer.MIN_VALUE;

        if (root == null) {
            return 0;
        } else {
            helper(root);

            if (result > 0) {
                return result;
            } else {
                return 0;
            }
        }
    }

    //Kth Smallest Element in a BST
    ArrayList<Integer> arrayList;

    public void inOrderHelper(TreeNode root, int k) {
        if (root != null) {
            inOrderHelper(root.left, k);
            this.arrayList.add(root.val);
            inOrderHelper(root.right, k);
        }
    }

    public int kthSmallest(TreeNode root, int k) {
//        this.arrayList = new ArrayList<>();
//        this.inOrderHelper(root, k);
//        return this.arrayList.get(k-1);

        Stack<TreeNode> stack = new Stack<>();
        TreeNode curr = root;
        int t = 0;
        int ans = 0;

        while (curr!=null || !stack.empty()) {
            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }
            curr = stack.pop();
            t++;
            if (t == k) {
                ans = curr.val;
                break;
            }
            System.out.println(curr.val);
            curr = curr.right;
        }
        return ans;
    }

    //BST to Greater Sum Tree
    int Sum;
    public void h(TreeNode root) {
        if (root != null) {
            h(root.right);
            Sum = Sum + root.val;
            root.val = Sum;
            h(root.left);
        }
    }

    public TreeNode bstToGst(TreeNode root) {
        Sum = 0;

        h(root);
        return root;
    }

    public static void main(String[] args) {
        /*
               Root
                10
               /  \
              5    15
             / \     \
            3   7     18
        */

        //Range Sum BST
//        TreeNode root = new TreeNode(10);
//        root.left = new TreeNode(5);
//        root.left.left = new TreeNode(3);
//        root.left.right = new TreeNode(7);
//
//        root.right = new TreeNode(15);
//        root.right.right = new TreeNode(18);

//        Main m = new Main();
//        inorder(root);
//        System.out.println();

        //With Recursive
//        m.rangeSumBST(root, 7, 15);
//        System.out.println(m.sum);

        //Without Recursive
//        int sum2 = m.rangeSumBST2(root, 0, 15);
//        int sum3 = m.rangeSumBST2(root, 5, 15);
//        System.out.println(sum2);
//        System.out.println(sum3);

        //Diagonal Traversal of Tree
//        System.out.println(diagonalTraversal(root));

        /*
        Find Duplicate Subtree
             1
           /  \
          2   2
         /   /
        4   4
        */
//        TreeNode root = new TreeNode(1);
//        root.left = new TreeNode(2);
//        root.left.left = new TreeNode(4);
//
//        root.right = new TreeNode(2);
//        root.right.left = new TreeNode(4);
//
//        List<TreeNode> l = findDuplicateSubtrees(root);
//        for (TreeNode treeNode : l) {
//            inorder(treeNode);
//            System.out.println();
//        }

        //Largest Number
//        int [] arr = {1, 0, 3};
//        System.out.println(largestNumber(arr));

        //Maximum Sum BST in BT
        /*
               Root
                1
               /  \
              4    3
             / \  / \
            2   4 2  5
                    / \
                   4   6
        */

//        TreeNode root = new TreeNode(1);
//        root.left = new TreeNode(4);
//        root.left.left = new TreeNode(2);
//        root.left.right = new TreeNode(4);
//
//        root.right = new TreeNode(3);
//        root.right.left = new TreeNode(2);
//        root.right.right = new TreeNode(5);
//        root.right.right.left = new TreeNode(4);
//        root.right.right.right = new TreeNode(6);
//
//        inorder(root);
//        System.out.println();

        Main m = new Main();
//        System.out.println(m.result);
//        System.out.println(m.maxSumBST(root));


        //Kth Smallest Element in a BST
//        TreeNode root = new TreeNode(3);
//        root.left = new TreeNode(1);
//        root.right = new TreeNode(4);
//        root.left.right = new TreeNode(2);
//        System.out.println(m.kthSmallest(root, 1));

        //BST to Greater Sum Tree
        /*
               Root
                4
               /  \
              1    6
             / \  / \
            0   2 5  7
                 \    \
                  3     8
        */

        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(1);
        root.left.left = new TreeNode(0);
        root.left.right = new TreeNode(2);
        root.left.right.right = new TreeNode(3);

        root.right = new TreeNode(6);
        root.right.left = new TreeNode(5);
        root.right.right = new TreeNode(7);
        root.right.right.right = new TreeNode(8);
        inorder(root);
        System.out.println();
        root = m.bstToGst(root);
        inorder(root);
    }
}