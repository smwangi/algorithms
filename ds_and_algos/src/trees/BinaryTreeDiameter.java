package trees;

/**
 * Given a binary tree compute the length of the tree's diameter. The diameter of a binary tree
 * is the length of the longest path between any two nodes. This path may or may not pass through the root.
 */

public class BinaryTreeDiameter {

    /*
        POST Order Traversal
     * Traverse the tree recursively in POST Order (Left -> right then root)
     * At every node, calculate height of left and right subtrees
     * Calculate diameter using above.
     * return height of current node to previous recursive call.
     */
    private int diameter;

    public  int diameterOfBinaryTree(TreeNode root) {
        diameter = 0;
        heightOfBinaryTree(root);
        return diameter;
    }

    private int heightOfBinaryTree(TreeNode node) {

        if (node == null) {
            return 0;
        }

        int lh = heightOfBinaryTree(node.left);
        int rh = heightOfBinaryTree(node.right);

        diameter = Math.max(diameter, lh+rh);

        return 1 + Math.max(lh, rh);
    }

    /** Legacy name: returns height in nodes, not diameter in edges. An empty tree has height zero. */
    public int inorder(TreeNode root) {
        return heightOfBinaryTree(root);
    }

    /** Returns the subtree height in nodes. The old path counters do not affect subtree height. */
    public int height(TreeNode node, int l, int r) {
        return heightOfBinaryTree(node);
    }

}
