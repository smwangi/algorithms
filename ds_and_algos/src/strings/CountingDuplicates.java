package strings;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class CountingDuplicates {
    public static void main(String[] args) {

        String text = "reallyLongStringContainingDuplicatesReturnsThree";
        System.out.println(countingDuplicates(text));
    }

    static int countingDuplicates(String text){
        Set<Character> dupChar = new HashSet<>();
        List<Character> arr = Arrays.asList(text.toLowerCase(Locale.ROOT).chars()
            .mapToObj(ch -> (char)ch).toArray(Character[]::new));

        // Look up the normalized letters too: "AA" contains two lowercase 'a's.
        for (char c : arr) {
            if(Collections.frequency(arr,c) > 1){
                if(!dupChar.contains(c)){
                    dupChar.add(c);
                }
            }
        }
        dupChar.stream().forEach(System.out::println);
        return dupChar.size();
    }
}
