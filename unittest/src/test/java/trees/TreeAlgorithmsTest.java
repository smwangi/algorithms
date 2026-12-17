package trees;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TreeAlgorithmsTest {
    @Test
    void breadthFirstDepthStopsAtFirstLeafAndPostorderVisitsBothBranches() {
        Node<Integer> root = new Node<>(1);
        root.left = new Node<>(2);
        root.right = new Node<>(3);
        root.left.right = new Node<>(4);
        assertEquals(List.of(1, 3, 4), RightViewBinaryTree.rightSideView(root));
        assertEquals(2, new BinaryTree().findMinDepth2(root));
        assertEquals(List.of(4, 2, 3, 1), BinaryTree.postOrderIterativeTraversal(root));
    }

    @Test
    void postorderDoesNotDetachChildren() {
        TreeNode root = new TreeNode(1, new TreeNode(2, null, new TreeNode(4)), new TreeNode(3));
        assertEquals(List.of(4, 2, 3, 1), Tree.postOrderTraversal2(root));
        assertEquals(List.of(4, 2, 3, 1), Tree.postOrderTraversal(root));
    }

    @Test
    void traversalMismatchBelowRootIsReportedAndBuildCanBeRepeated() {
        int[] in = {2, 1, 3};
        int[] pre = {1, 2, 3};
        TreeTraversal.Node root = TreeTraversal.buildTree(in, pre, 0, 2);
        assertEquals(-1, TreeTraversal.checkPostorder(root, new int[]{3, 2, 1}, 0));
        assertEquals(-1, TreeTraversal.checkPostorder(root, new int[]{2, 3}, 0));
        root = TreeTraversal.buildTree(in, pre, 0, 2);
        assertEquals(3, TreeTraversal.checkPostorder(root, new int[]{2, 3, 1}, 0));
    }

    @Test
    void pathSumRejectsWrappedIntegerTotals() {
        Node<Integer> root = new Node<>(Integer.MAX_VALUE);
        root.left = new Node<>(1);
        assertFalse(Tree.hasPathSum(root, Integer.MIN_VALUE));
        assertFalse(Tree.hasPathSumRecursion(root, Integer.MIN_VALUE));
    }

    @Test
    void commonAncestorRequiresBothNodesAndCanBeTheNodeItself() {
        BinaryTree tree = new BinaryTree();
        TreeNode root = new TreeNode(1, new TreeNode(2), new TreeNode(3));
        TreeNode missing = new TreeNode(2);
        assertSame(root, tree.lowestCommonAncestor2(root, root.left, root.right));
        assertNull(tree.lowestCommonAncestor2(root, missing, root.right));
        assertNull(tree.lowestCommonAncestor(root, missing, root.right));
        assertSame(root.left, tree.lowestCommonAncestor2(root, root.left, root.left));
    }

    @Test
    void balanceIsIndependentForEachTree() {
        BalancedBinaryTree checker = new BalancedBinaryTree();
        TreeNode root = new TreeNode(1, new TreeNode(2, new TreeNode(3), null), null);
        assertFalse(checker.isBalanced2(root));
        assertTrue(checker.isBalanced2(null));
        assertTrue(checker.isBalanced2(root.left));
    }

    @Test
    void visibilityUsesOnlyTheCurrentAncestorPathAndCurrentTree() {
        BinaryTreeVisibleNodes.TreeNode root = new BinaryTreeVisibleNodes.TreeNode(-5);
        root.left = new BinaryTreeVisibleNodes.TreeNode(1);
        root.right = new BinaryTreeVisibleNodes.TreeNode(-4);
        BinaryTreeVisibleNodes.dfs(root, Integer.MIN_VALUE);
        assertEquals(List.of(-5, 1, -4), BinaryTreeVisibleNodes.visible);
        BinaryTreeVisibleNodes.dfs(root.right, Integer.MIN_VALUE);
        assertEquals(List.of(-4), BinaryTreeVisibleNodes.visible);
    }

    @Test
    void topViewHidesDeeperNodesInTheSameColumn() {
        Node<Integer> root = new Node<>(1);
        root.left = new Node<>(2);
        root.left.right = new Node<>(4);
        root.right = new Node<>(3);
        assertEquals("2 1 3", output(() -> BinaryTree.topView(root)));
    }

    @Test
    void perfectTreePrintsOuterPairsBeforeInnerPairs() {
        TreeNode root = new TreeNode(1,
                new TreeNode(2, new TreeNode(4), new TreeNode(5)),
                new TreeNode(3, new TreeNode(6), new TreeNode(7)));
        assertEquals("1 2 3 4 7 5 6", output(() -> PrintPerfectBinaryTree.PrintNodesTopDown(root)));
    }

    @Test
    void priceRangeIncludesAllProductsTiedAtUpperLimit() {
        BstPriceRange catalog = new BstPriceRange();
        BstPriceRange.BST tree = catalog.new BST();
        tree.insert(catalog.new Product("Apple", 10));
        tree.insert(catalog.new Product("Pear", 12));
        tree.insert(catalog.new Product("Plum", 10));
        assertEquals("Apple - 10\nPlum - 10", output(() -> tree.printPriceRange(10, 10)));
    }

    @Test
    void secondLargestCanBeQueriedTwice() {
        KthLargestElementInBST finder = new KthLargestElementInBST();
        KthLargestElementInBST.BinarySearchTree tree = finder.new BinarySearchTree();
        tree.insert(3);
        tree.insert(5);
        assertEquals("2nd Largest element is 3", output(() -> finder.secondLargestUtil(tree.root)));
        tree.insert(4);
        assertEquals("2nd Largest element is 4", output(() -> finder.secondLargestUtil(tree.root)));
    }

    private static String output(Runnable action) {
        PrintStream original = System.out;
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream capture = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            System.setOut(capture);
            action.run();
        } finally {
            System.setOut(original);
        }
        return bytes.toString(StandardCharsets.UTF_8).trim().replace("\r\n", "\n");
    }
}
