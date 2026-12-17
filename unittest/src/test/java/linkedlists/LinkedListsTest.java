package linkedlists;

import linkedlists.LinkedLists.Node;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LinkedListsTest {
    private static Node list(int... values) {
        Node head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            head = LinkedLists.BinarySearch.push(head, values[i]);
        }
        return head;
    }

    private static void assertValues(Node node, int... values) {
        for (int value : values) {
            assertEquals(value, node.data);
            node = node.next;
        }
        assertNull(node);
    }

    @Test
    void additionPropagatesCarryPastBothLists() {
        ListNode nines = new ListNode(new ListNode(null, 9), 9);
        ListNode sum = new AddTwoNumbers().addTwoNumber(new ListNode(null, 1), nines);
        assertEquals(0, sum.val);
        assertEquals(0, sum.next.val);
        assertEquals(1, sum.next.next.val);
        assertNull(sum.next.next.next);
    }

    @Test
    void lookupAndRemovalCompareValuesAndRespectBounds() {
        ImplementLinkedList.LinkedList list = new ImplementLinkedList().new LinkedList();
        list.add(null);
        list.add(new String("second"));
        assertEquals(1, list.indexOf("second"));
        assertEquals(0, list.indexOf(null));
        assertTrue(list.remove(null));
        assertEquals("second", list.get(0));
        assertNull(list.get(-1));
        assertNull(list.get(list.size()));
    }

    @Test
    void kthFromEndRejectsPositionsOutsideList() {
        LinkedListKthLastNode node = new LinkedListKthLastNode("only");
        assertNull(LinkedListKthLastNode.kthLastNode(2, node));
        assertNull(LinkedListKthLastNode.kthLastNode(0, node));
        assertNull(LinkedListKthLastNode.kthLastNode(1, null));
    }

    @Test
    void middleSearchUsesSuppliedStartAndPreservesHead() {
        LinkedListMiddleElement list = new LinkedListMiddleElement();
        list.push(3);
        list.push(2);
        list.push(1);
        LinkedListMiddleElement.Node first = list.head;
        assertSame(list.tail, list.printMiddle(first.next));
        list.printMiddle2();
        assertSame(first, list.head);
    }

    @ParameterizedTest
    @CsvSource({"12,false", "1231,false", "12321,true", "1221,true", "123,false"})
    void palindromeChecksCompareEveryPairAndRestoreLinks(String digits, boolean expected) {
        int[] values = digits.chars().map(c -> c - '0').toArray();
        Node head = list(values);
        assertEquals(expected, new PalindromeLinkedList().isPalindrome(head));
        assertValues(head, values);
        assertEquals(expected, LinkedLists.isPalindrome(head));
        assertValues(head, values);
        assertEquals(expected, LinkedLists.isPalindrome2(head));
        assertValues(head, values);
    }

    @Test
    void valueRemovalHandlesConsecutiveMatchesIncludingHeadAndTail() {
        int[] values = {2, 2, 1, 2, 2, 3, 2};
        assertValues(LinkedLists.removeElementsIterative(list(values), 2), 1, 3);
        assertValues(LinkedLists.removeElementsRecursion(list(values), 2), 1, 3);
        assertNull(LinkedLists.removeElementsIterative(list(2, 2), 2));
    }

    @Test
    void everyKthRemovalRestartsCountingAfterEachDeletion() {
        LinkedLists lists = new LinkedLists();
        LinkedLists.ListNode<Integer> head = null;
        for (int i = 6; i >= 1; i--) {
            LinkedLists.ListNode<Integer> next = lists.new ListNode<>(i);
            next.next = head;
            head = next;
        }
        LinkedLists.ListNode<Integer> result = LinkedLists.deleteKthNode(head, 3);
        for (int value : new int[]{1, 2, 4, 5}) {
            assertEquals(value, result.value.intValue());
            result = result.next;
        }
        assertNull(result);
    }

    @Test
    void binarySearchHandlesBothSortedOrdersAndAMissingKey() {
        Node ascending = list(1, 1, 4, 5);
        assertSame(ascending.next.next.next, LinkedLists.BinarySearch.binarySearch(ascending, 5));
        assertNull(LinkedLists.BinarySearch.binarySearch(ascending, 3));
        Node descending = list(5, 5, 4, 1);
        assertSame(descending.next.next.next, LinkedLists.BinarySearch.binarySearch(descending, 1));
    }

    @Test
    void primeRemovalCanChangeHeadMoreThanOnce() {
        Node head = LinkedLists.DeletePrimeNode.push(list(3, 4, 5, 6), 2);
        assertValues(head, 2, 3, 4, 5, 6);
        assertSame(head, LinkedLists.deleteNode(head, new Node(4)));
        assertValues(LinkedLists.deletePrimeNodes(head), 4, 6);
        assertNull(LinkedLists.deletePrimeNodes(list(2, 3)));
        assertTrue(LinkedLists.isPrime(Integer.MAX_VALUE));
        assertFalse(LinkedLists.isPrime(49));
    }
}
