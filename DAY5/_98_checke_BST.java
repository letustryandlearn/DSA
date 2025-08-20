package DAY5;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class _98_checke_BST {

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

        TreeNode bst = new TreeNode();
        bst.val = 5;
        createTreeNode(bst, 4, 6);

        // Input: root = [3,2,4,1,5]

        /*
         * 
         * 1
         * / \
         * 2 5
         * / \
         * 3 4
         */

        List<Integer> valuesList = new ArrayList<>();
        prepareInorderList(valuesList, root);

        int prev = valuesList.get(0);

        for (int i = 1; i < valuesList.size(); i++) {

            if (prev > valuesList.get(i)) {
                System.out.println("no bst");
                break;
            }
            prev = valuesList.get(i);

        }
        System.out.println("bst");

    }

    static void prepareInorderList(List<Integer> list, TreeNode root) {

        if (root == null)
            return;

        prepareInorderList(list, root.left);
        list.add(root.val);
        prepareInorderList(list, root.right);

    }

}
