package heaps;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HeapTest {
    @Test
    void insertingThenRemovingTheRootReturnsAllValuesInDescendingOrder() {
        Heap heap = new Heap();
        ArrayList<Integer> values = new ArrayList<>();
        for (int value : new int[]{3, 4, 9, 5, 2, 9}) {
            heap.insert(values, value);
        }
        List<Integer> removed = new ArrayList<>();
        while (!values.isEmpty()) {
            int root = values.get(0);
            removed.add(root);
            heap.deleteNode(values, root);
        }
        assertEquals(List.of(9, 9, 5, 4, 3, 2), removed);
    }

    @Test
    void heapifyPromotesTheLargerRightChildWithoutLosingTheParent() {
        ArrayList<Integer> values = new ArrayList<>(List.of(1, 3, 5));
        new Heap().heapify(values, 0);
        assertEquals(List.of(5, 3, 1), values);
    }

    @Test
    void deletingAMissingValueLeavesTheHeapAlone() {
        ArrayList<Integer> values = new ArrayList<>(List.of(4, 3));
        new Heap().deleteNode(values, 2);
        assertEquals(List.of(4, 3), values);
    }
}
