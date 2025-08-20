package day4;

import java.util.LinkedList;
import java.util.Queue;

public class _101_Symetric_Tree {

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

        Queue<TreeNode> lQueue = new LinkedList<>();
        Queue<TreeNode> rQueue = new LinkedList<>();

        lQueue.add(root.left);
        rQueue.add(root.right);

        while (!lQueue.isEmpty() && !rQueue.isEmpty()) {
            TreeNode lNode = lQueue.poll();
            TreeNode rNode = rQueue.poll();

            if (lNode == null && rNode == null) {
                continue;
            }

            if (lNode == null || rNode == null) {
                System.out.println("not semetric");
                break;
            }
            if (lNode.val != rNode.val) {
                System.out.println("not semetric");
                break;
            }

            lQueue.add(lNode.left);
            lQueue.add(lNode.right);

            rQueue.add(rNode.right);
            rQueue.add(rNode.left);
        }
        System.out.println(" semetric");

    }

}
