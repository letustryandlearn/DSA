package DAY5;

import java.util.HashMap;
import java.util.Map;

public class _106_buidtree_inorder_posrtorder {
    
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

        int[] postOrder = { 9, 15, 7, 20, 3 }, inorder = { 9, 3, 15, 20, 7 };

        Map<Integer, Integer> inOrderIndexMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {

            inOrderIndexMap.put(inorder[i], i);

        }

        splitTree(postOrder, inOrderIndexMap, postOrder.length - 1, 0, postOrder.length - 1);

    }

    static TreeNode splitTree(int[] postOrder, Map<Integer, Integer> inOrderIndexMap, int rootIndex, int left,
            int right) {

        TreeNode root = new TreeNode(postOrder[rootIndex]);

        int mid = inOrderIndexMap.get(postOrder[rootIndex]);

       

        if (mid < right) {
            root.right = splitTree(postOrder, inOrderIndexMap, rootIndex - 1, mid + 1, right);

        }
        
        if (mid > left) {
            root.left = splitTree(postOrder, inOrderIndexMap, rootIndex -(right-mid)-1 , left, mid - 1);

        }

        return root;

    }
}
