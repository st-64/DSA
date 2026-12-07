import java.util.*;

public class PQs {
    //Bottom View of a Binary Tree
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        int hd;

        public TreeNode (int val) {
            this.val = val;
            this.left = null;
            this.right = null;
        }
    }
    HashMap<Integer, Integer> hashMap;

    //Function to return a list containing the bottom view of the given tree.
    public void helper(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList<>();
        root.hd = 0;
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode curr = queue.remove();
            this.hashMap.put(curr.hd, curr.val);
            int index = curr.hd;

            if (curr.left != null) {
                TreeNode left = curr.left;
                left.hd = index-1;
                queue.add(left);
            }
            if (curr.right != null) {
                TreeNode right = curr.right;
                right.hd = index+1;
                queue.add(right);
            }
        }
    }

    public ArrayList<Integer> bottomView(TreeNode root) {
        //code here
        this.hashMap = new HashMap<Integer, Integer>();

        ArrayList<Integer> arrayList1 = new ArrayList<Integer>();
        ArrayList<Integer> arrayList2 = new ArrayList<Integer>();

        this.helper(root);

        for (Map.Entry<Integer, Integer> entry: this.hashMap.entrySet())
            arrayList1.add((Integer) entry.getKey());

        Collections.sort(arrayList1);

        for (int i = 0; i < arrayList1.size(); i++)
            arrayList2.add((Integer) this.hashMap.get(arrayList1.get(i)));

        return arrayList2;
    }

    //Two Sum Problem
    public static int[] twoSum(int [] nums, int target) {
        int [] ans = new int[2];

        //Bruteforce O(n^2)
//        for (int i = 0; i < nums.length; i++) {
//            for (int j = 0; j < nums.length; j++) {
//                if (nums[i]+nums[j] == target) {
//                    ans[0] = i;
//                    ans[1] = j;
//                    break;
//                }
//            }
//        }

        //Optimized using HashMap
        HashMap<Integer, Integer> hashMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int toFind = target - nums[i];

            if (hashMap.get(toFind) != null) {
                ans[0] = i;
                ans[1] = (int) hashMap.get(toFind);
                break;
            }

            hashMap.put(nums[i], i);
        }

        return ans;
    }
    public static void main (String [] args) {
        /*
        Bottom View of a Binary Tree
            Sample Input:
                    20
                   /  \
                  8    22
                 / \     \
                5   3    25
                   / \
                  10  14

            Sample Output: 5 10 3 14 25
        */


//        TreeNode root = new TreeNode(20);
//        root.left = new TreeNode(8);
//        root.left.left = new TreeNode(5);
//        root.left.right = new TreeNode(3);
//        root.left.right.left = new TreeNode(10);
//        root.left.right.right = new TreeNode(14);
//
//        root.right = new TreeNode(22);
//        root.right.right = new TreeNode(25);
//
//        PQs p = new PQs();
//        System.out.println( p.bottomView(root));

        //Two Sum
        int [] arr = {2, 3, 5};
        int [] temp = twoSum(arr, 5);
        for (int i : temp) {
            System.out.print(i + " ");
        }
    }
}