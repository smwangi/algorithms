package strings;


import java.util.Arrays;
import java.util.stream.Stream;

public class ShortestWord {

    public static void main(String[] args) {
        String s = "this is very different";
        System.out.println(shortestWord(s));
        System.out.println(findShort(s));
    }

    static int shortestWord(String s){
        // A run of whitespace separates words; it isn't a zero-length word.
        return Stream.of(s.strip().split("\\s+"))
                .mapToInt(String::length)
                .min()
                .getAsInt();
    }

    static int findShort(String s){
        return Arrays.stream(s.strip().split("\\s+")).mapToInt(String::length).min().getAsInt();
    }
}
