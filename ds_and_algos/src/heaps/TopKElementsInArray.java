package heaps;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.stream.Collectors;

public class TopKElementsInArray {

    public static void main(String[] args) {
        var list = Arrays.asList(1,4,5,9,10,8);
        int k = 3;
        findTopK(list,k).forEach(x -> System.out.print(x+" "));
        System.out.println();
        findTopKQ(list,k).forEach(x -> System.out.print(x+" "));
    }

    // Sort all entries, not just distinct values: the largest two in [5, 5, 1] are [5, 5].
    public static List<Integer> findTopK(List<Integer> input,int k){
        return input.stream().sorted(Comparator.reverseOrder()).limit(k).collect(Collectors.toList());
    }

    //Priority Queue
    static List<Integer> findTopKQ(List<Integer> input, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : input) {
            minHeap.add(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        // Only the head of a heap is guaranteed to be in order. Drain it before reversing.
        List<Integer> topKList = new ArrayList<>();
        while (!minHeap.isEmpty()) {
            topKList.add(minHeap.remove());
        }
        Collections.reverse(topKList);

        return topKList;
    }
}
