package day4;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class _94_Tree_Inorder_traversal {

    static class TreeNode {

        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    static TreeNode createTreeNode(TreeNode root, Integer leftVal, Integer rightVal) {

        if (leftVal != null) {
            TreeNode lNode = new TreeNode();
            lNode.val = leftVal;
            root.left = lNode;

        }

        if (rightVal != null) {
            TreeNode rNode = new TreeNode();
            rNode.val = rightVal;
            root.right = rNode;

        }

        return root;

    }

    public static void main(String[] args) {

        // Input: root = [3,2,4,1,5]

        /*
  
        1
       / \
      2   5
     / \
    3   4

         */

        TreeNode root = new TreeNode();
        root.val = 1;
        TreeNode root2 = new TreeNode();
        root2.val = 2;
        TreeNode left = createTreeNode(root2, 3, 4);
        root.left = root2;
        TreeNode rightn = new TreeNode();
        rightn.val = 5;
        root.right = rightn;

        List<Integer> res = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();

        TreeNode curr = root;

        while (curr != null || !stack.isEmpty()) {

            while (curr != null) {

                stack.push(curr);

                curr = curr.left;

            }

            curr = stack.pop();
            res.add(curr.val);
            curr = curr.right;

        }
        System.out.println(res.toString());

    }

}
