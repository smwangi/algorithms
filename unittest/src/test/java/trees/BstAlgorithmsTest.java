package trees;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BstAlgorithmsTest {
    @Test
    void insertPreservesIndependentSubtreesAndIgnoresDuplicates() {
        BST tree = new BST();
        tree.insert(5);
        tree.insert(2);
        tree.insert(8);
        tree.insert(7);
        assertEquals(8, tree.root.right.val);
        assertEquals(7, tree.root.right.left.val);
        assertNull(tree.root.left.right);
        tree.insertLoop(7);
        assertNull(tree.root.right.left.right);
    }

    @Test
    void successfulAndUnsuccessfulSearchLeaveRootInPlace() {
        ImplementBST tree = ImplementBST.implementBST(new int[] {5, 2, 8});
        assertTrue(tree.search(2));
        assertFalse(tree.search(42));
        assertTrue(tree.search(8));
        assertEquals(5, tree.nRoot.key);
    }

    @Test
    void constructorKeepsSuppliedSubtrees() {
        ImplementBST tree = new ImplementBST();
        ImplementBST.TreeNode left = tree.new TreeNode(null, null, 2);
        ImplementBST.TreeNode right = tree.new TreeNode(null, null, 8);
        ImplementBST.TreeNode root = tree.new TreeNode(left, right, 5);
        assertSame(left, root.getLeft());
        assertSame(right, root.getRight());
    }

    @Test
    void closestKeyUsesFullIntegerDistance() {
        BSTClosestVal.BST root = new BSTClosestVal.BST(Integer.MIN_VALUE);
        root.right = new BSTClosestVal.BST(10);
        assertEquals(10, BSTClosestVal.findClosestValueInBst(root, Integer.MAX_VALUE));
        assertEquals(10, BSTClosestVal.findClosestValueInBst(root, Integer.MAX_VALUE, root.value));
    }

    @Test
    void closestSearchDescendsOnEitherSideAndResetsBetweenCalls() {
        Node<Double> root = new Node<>(5.0);
        root.left = new Node<>(1.0);
        root.right = new Node<>(9.0);
        BinaryTree tree = new BinaryTree();
        assertEquals(1, BinaryTree.closestValue(root, 1.0));
        assertEquals(9, BinaryTree.closestValue(root, 8.5));
        assertEquals(9, tree.closestValueIteration(root, 8.5));
        assertEquals(1, tree.closestValueIteration(root, 1.5));
    }

    @Test
    void validationEnforcesAncestorBoundsWithoutRememberingEarlierTrees() {
        ValidateBST validator = new ValidateBST();
        TreeNode invalid = new TreeNode(5, null, new TreeNode(8, new TreeNode(4), null));
        TreeNode valid = new TreeNode(0, new TreeNode(Integer.MIN_VALUE), new TreeNode(Integer.MAX_VALUE));
        assertFalse(validator.isValidBST(invalid));
        assertTrue(validator.isValidBST(valid));
        assertTrue(validator.isValidBST2(valid));
        assertFalse(validator.isValidBST2(invalid));
    }

    @Test
    void modeRunsCannotContinueAcrossTrees() {
        TreeFindMode finder = new TreeFindMode();
        assertArrayEquals(new int[]{2}, finder.findMode(new TreeNode(2, new TreeNode(2), null)));
        assertArrayEquals(new int[]{2, 3}, finder.findMode(new TreeNode(2, null, new TreeNode(3))));
    }
}
