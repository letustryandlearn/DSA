package DAY11;

import java.util.Stack;

public class PostOrder {

    public static void postOrderIterative(TreeNode myRoot) {

        Stack<TreeNode> nodeStack = new Stack<>();
        Stack<TreeNode> postStack = new Stack<>();

        TreeNode currNode = myRoot;

        nodeStack.push(myRoot);

        while (!nodeStack.isEmpty()) {

            currNode = nodeStack.pop();

            // System.out.println(currNode.val);
            postStack.push(currNode);

            if (currNode.left != null) {
                nodeStack.add(currNode.left);

            }

            if (currNode.right != null) {
                nodeStack.add(currNode.right);

            }
        }

        while (!postStack.isEmpty()) {

            System.out.println(postStack.pop().val);

        }

    }

    public static void postOrder(TreeNode myRoot) {

        if (myRoot != null) {

            postOrder(myRoot.left);
            postOrder(myRoot.right);
            System.out.println(myRoot.val);

        }

    }

    public static void main(String[] args) {

        TreeNode myRoot = new TreeNode(10);
        myRoot.left = new TreeNode(20);
        myRoot.right = new TreeNode(30);

        // Level 2 children for node 20
        myRoot.left.left = new TreeNode(40);
        myRoot.left.right = new TreeNode(50);

        // Level 2 children for node 30
        myRoot.right.left = new TreeNode(60);
        myRoot.right.right = new TreeNode(70);

        // Level 3 children for node 50
        myRoot.left.right.left = new TreeNode(80);
        myRoot.left.right.right = new TreeNode(90);

        postOrder(myRoot);

    }

}
