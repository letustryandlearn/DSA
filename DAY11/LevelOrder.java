package DAY11;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class LevelOrder {

    public static void levelOrderTraverse(TreeNode myRoot) {

        Queue<TreeNode> nodeStack = new LinkedList<>();

        TreeNode currNode = myRoot;

        nodeStack.add(myRoot);

        while (!nodeStack.isEmpty()) {

            currNode = nodeStack.poll();

            System.out.println(currNode.val);

            if (currNode.left != null) {
                nodeStack.add(currNode.left);

            }

            if (currNode.right != null) {
                nodeStack.add(currNode.right);

            }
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

        levelOrderTraverse(myRoot);

    }

}
