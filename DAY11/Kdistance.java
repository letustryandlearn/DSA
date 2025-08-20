package DAY11;

public class Kdistance {
    public static void kDistance(TreeNode myRoot, int k) {

        if ((myRoot == null)) {
           System.out.println("wrong input" );
            return;
        }

        if (k == 0) {
            System.out.print(myRoot.val + "\t");
        } else {
            kDistance(myRoot.left, k - 1);
            kDistance(myRoot.right, k - 1);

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

        // System.out.println(kDistance(myRoot, 1));
        kDistance(myRoot, 2);

    }

}
