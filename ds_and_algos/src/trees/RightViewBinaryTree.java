package trees;

import java.util.List;

/**
 * The right view contains the first node seen at each depth when visiting right children first.
 * A deeper left branch can still be visible below a shorter right branch.
 */
public class RightViewBinaryTree {
    static List<Integer> rightSideView(Node<Integer> root) {
        return BinaryTree.rightSideView(root);
    }
}
