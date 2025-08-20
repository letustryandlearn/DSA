package day4;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

public class _104_depth_tree {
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
         
        1
        / \
        2   5
        / \
        3   4
         */
        
      

        int totalLevel = -1;

        Queue<TreeNode> elementQueue = new LinkedList<>();

        elementQueue.add(root);

        while (true) {

            int levelNodeCount = elementQueue.size();

            if (levelNodeCount == 0) {
                System.out.println(totalLevel);
                break;
            }

            while (levelNodeCount > 0) {

                TreeNode curr = elementQueue.poll();

                if (curr.left != null) {
                    elementQueue.add(curr.left);

                }
                if (curr.right != null) {
                    elementQueue.add(curr.right);

                }
                levelNodeCount--;

            }

            totalLevel++;

        }

    }

}
