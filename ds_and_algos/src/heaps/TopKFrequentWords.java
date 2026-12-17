package heaps;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class TopKFrequentWords {

    public static void main(String[] args) {

        String[] words = {"i", "love", "leetcode", "i", "love", "coding"};
        int k = 2;
        topKFrequent(words,k).forEach(System.out::println);

    }

    public static List<String> topKFrequent(String[] words, int k) {

        Map<String,Integer> freqMap = new HashMap<>();
        List<String> result = new ArrayList<>();

        for (String word: words)
            freqMap.put(word,freqMap.getOrDefault(word,0)+1);

        PriorityQueue<Map.Entry<String, Integer>> priorityQueue = new PriorityQueue<>((a, b) -> {
            // Counts are boxed Integers. Equal counts like 128 can be different objects.
            int byFrequency = Integer.compare(b.getValue(), a.getValue());
            return byFrequency == 0 ? a.getKey().compareTo(b.getKey()) : byFrequency;
        });

        for(Map.Entry<String,Integer> entry: freqMap.entrySet())
            priorityQueue.offer(entry);

        while(priorityQueue.size() > 0){
            Map.Entry<String,Integer> temp = priorityQueue.poll();
            if(k-- > 0){
                result.add(temp.getKey());
            }
            if(k==0)break;;
        }

        return result;
    }
}
