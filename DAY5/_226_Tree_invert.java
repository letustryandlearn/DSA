package DAY5;

import java.util.LinkedList;
import java.util.Queue;

public class _226_Tree_invert {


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

        TreeNode root = new TreeNode();
        root.val = 1;
        TreeNode root2 = new TreeNode();
        root2.val = 2;
        TreeNode left = createTreeNode(root2, 3, 4);
        root.left = root2;
        TreeNode rightn = new TreeNode();
        rightn.val = 5;
        root.right = rightn;

        // Input: root = [3,2,4,1,5]

        /*
         * 
         * 1
         * / \
         * 2 5
         * / \
         * 3 4
         */

        Queue<TreeNode> queue = new LinkedList<>();
     
        queue.add(root);

        while (!queue.isEmpty()) {

            TreeNode curr = queue.poll();

            TreeNode temp = curr.left;
            curr.left = curr.right;
            curr.right = temp;

            if (curr.left != null) {
                queue.add(curr.left);

            }
            if (curr.right != null) {
                queue.add(curr.right);

            }

        }
        
        
       

    }

   

    
    
}
