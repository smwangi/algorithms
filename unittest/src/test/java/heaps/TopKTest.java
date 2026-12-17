package heaps;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TopKTest {
    @Test
    void comparesLargeAndSmallIntegersWithoutSubtractionOverflow() {
        int[] input = {Integer.MIN_VALUE, Integer.MAX_VALUE};
        assertEquals(Integer.MAX_VALUE, KLargestElem.findKthLargest(input, 1));
    }

    @Test
    void bothTopKVariantsPreserveDuplicatesAndDescendingOrder() {
        List<Integer> input = List.of(1, 3, 2, 3);
        assertEquals(List.of(3, 3, 2), TopKElementsInArray.findTopK(input, 3));
        assertEquals(List.of(3, 3, 2), TopKElementsInArray.findTopKQ(input, 3));
        assertEquals(List.of(3, 2, 1), TopKElementsInArray.findTopKQ(List.of(1, 3, 2), 3));
    }

    @Test
    void alphabeticallyBreaksWordFrequencyTiesAboveTheIntegerCache() {
        String[] words = new String[256];
        Arrays.fill(words, 0, 128, "p");
        Arrays.fill(words, 128, 256, "a");
        assertEquals(List.of("a", "p"), TopKFrequentWords.topKFrequent(words, 2));
    }
}
