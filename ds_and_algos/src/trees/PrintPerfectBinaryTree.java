package trees;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Given a perfect binary tree, print the values of alternating left and right nodes for each level in a
 * top-down and bottom-up manner
 */
public class PrintPerfectBinaryTree {
    public static void main(String[] args) {

    }

    /**
     * The Idea is to maintain two queues. We process two nodes each from one queue and enqueue the left and right child
     * of the first popped node into the first queue and the right and left child of the second popped node into the second queue.
     * @param root
     */
    static void PrintNodesTopDown(TreeNode root) {
        // base case
        if (root == null) {
            return;
        }

        //print the root node
        System.out.print(root.val+ " ");

        if (root.isLeaf()) {
            return;
        }
        // Mirror the enqueue order so each pair is equally far from its outer edge.
        Queue<TreeNode> left = new ArrayDeque<>();
        Queue<TreeNode> right = new ArrayDeque<>();
        left.add(root.left);
        right.add(root.right);
        while (!left.isEmpty()) {
            TreeNode a = left.remove();
            TreeNode b = right.remove();
            System.out.print(a.val + " " + b.val + " ");
            if (!a.isLeaf()) {
                left.add(a.left);
                left.add(a.right);
                right.add(b.right);
                right.add(b.left);
            }
        }
    }
}
