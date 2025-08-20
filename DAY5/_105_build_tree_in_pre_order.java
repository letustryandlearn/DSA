package DAY5;

import java.util.HashMap;
import java.util.Map;

public class _105_build_tree_in_pre_order {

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

    public static void main(String[] args) {

        int[] preorder = { 3, 9, 20, 15, 7 }, inorder = { 9, 3, 15, 20, 7 };

        Map<Integer, Integer> inOrderIndexMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {

            inOrderIndexMap.put(inorder[i], i);

        }

        splitTree(preorder, inOrderIndexMap, 0, 0, preorder.length - 1);

    }

    static TreeNode splitTree(int[] preorder, Map<Integer, Integer> inOrderIndexMap, int rootIndex, int left,
            int right) {

        TreeNode root = new TreeNode(preorder[rootIndex]);

        int mid = inOrderIndexMap.get(preorder[rootIndex]);

        if (mid > left) {
            root.left = splitTree(preorder, inOrderIndexMap, rootIndex + 1, left, mid - 1);

        }

        if (mid > left) {
            root.left = splitTree(preorder, inOrderIndexMap, rootIndex + (mid - left) + 1, mid + 1, right);

        }

        return root;

    }

}
