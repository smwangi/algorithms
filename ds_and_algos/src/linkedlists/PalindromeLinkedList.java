package linkedlists;

/**
 * Given head of a linkedList return true if it is a palindrome
 * e.g. [1,2,2,1] => true
 * [1,2] => false
 */
public class PalindromeLinkedList {
    public static void main(String[] args) {
    }
    public boolean isPalindrome(LinkedLists.Node head) {
        // For even lengths the middle pointer starts the second half; don't skip it.
        return LinkedLists.isPalindrome(head);
    }
}
