package DAY11;

public class MaxNode {
    public static int max(TreeNode myRoot) {

        if (myRoot == null) {
            return -1;
        } else {
            int leftSize = max(myRoot.left);
            int rightSize = max(myRoot.right);
            int max = Math.max(leftSize, rightSize);
            return Math.max(myRoot.val, max);
        }

    }

    public static void main(String[] args) {

        TreeNode myRoot = new TreeNode(10);
        myRoot.left = new TreeNode(20);
        myRoot.right = new TreeNode(30);

        // Level 2 children for node 20
        myRoot.left.left = new TreeNode(40);
        myRoot.left.right = new TreeNode(50);

        // // Level 2 children for node 30
        myRoot.right.left = new TreeNode(60);
        myRoot.right.right = new TreeNode(70);

        // // Level 3 children for node 50
        // myRoot.left.right.left = new TreeNode(80);
        // myRoot.left.right.right = new TreeNode(90);

        System.out.println(max(myRoot));

    }
    
}
