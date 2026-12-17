package interviews;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

/**
 * Given a list of reviews, a list of keywords and an integer k.
 * Find the most popular k keywords in order of most to least frequently mentioned.
 *
 * The comparison of strings is case-insensitive.
 * Multiple occurances of a keyword in a review should be considred as a single mention.
 * If keywords are mentioned an equal number of times in reviews, sort alphabetically.
 *
 * Example 1:
 *
 * Input:
 * k = 2
 * keywords = ["anacell", "cetracular", "betacellular"]
 * reviews = [
 *   "Anacell provides the best services in the city",
 *   "betacellular has awesome services",
 *   "Best services provided by anacell, everyone should use anacell",
 * ]
 *
 * Output:
 * ["anacell", "betacellular"]
 *
 * Explanation:
 * "anacell" is occuring in 2 different reviews and "betacellular" is only occuring in 1 review.
 *
 * Example 2:
 *
 * Input:
 * k = 2
 * keywords = ["anacell", "betacellular", "cetracular", "deltacellular", "eurocell"]
 * reviews = [
 *   "I love anacell Best services; Best services provided by anacell",
 *   "betacellular has great services",
 *   "deltacellular provides much better services than betacellular",
 *   "cetracular is worse than anacell",
 *   "Betacellular is better than deltacellular.",
 * ]
 *
 * Output:
 * ["betacellular", "anacell"]
 *
 * Explanation:
 * "betacellular" is occuring in 3 different reviews. "anacell" and "deltacellular" are occuring in 2 reviews, but "anacell" is lexicographically smaller.
 *
 * Related problems:
 *
 *     https://leetcode.com/problems/top-k-frequent-words/
 *     https://leetcode.com/problems/top-k-frequent-elements/
 */
public class AmazonTopKFreqWords {

    public static void main(String[] args) {

        String[] keywords2 = { "anacell", "betacellular", "cetracular", "deltacellular", "eurocell" };
        String[] reviews2 = { "I love anacell Best services; Best services provided by anacell",
                "betacellular has great services", "deltacellular provides much better services than betacellular",
                "cetracular is worse than anacell", "Betacellular is better than deltacellular.", };

        int k = 2;
         topKWords(reviews2, keywords2, k).forEach(x -> System.out.println(x));
    }

    static List<String> topKWords(String[]reviews,String[] keywords,int k){

        //Store words and their count
        Map<String,Integer>map = new HashMap<>();
        Set<String> set = new HashSet<>();
        for (String keyword : keywords) {
            set.add(keyword.toLowerCase(Locale.ROOT));
        }
        List<String> ans = new ArrayList<>();

        for (String s: reviews){

            String[]strings = s.split("\\W");
            Set<String> added = new HashSet<>();

            for (String str: strings){
                str = str.toLowerCase(Locale.ROOT);
                if (set.contains(str) && added.add(str)) {
                    map.merge(str, 1, Integer::sum);
                }
            }
        }

        // Compare counts by value, not by the identity of the boxed Integer objects.
        PriorityQueue<Map.Entry<String, Integer>> priorityQueue = new PriorityQueue<>(
                Map.Entry.<String, Integer>comparingByValue(Comparator.reverseOrder())
                        .thenComparing(Map.Entry.comparingByKey()));
        priorityQueue.addAll(map.entrySet());


        while (!priorityQueue.isEmpty() && k-- > 0){
           ans.add(priorityQueue.poll().getKey());
        }
        return ans;
    }
}
