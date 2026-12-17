package strings;

import java.util.Arrays;
import java.util.stream.Collectors;

public class SimplePigLatin {

    public static void main(String[] args) {
        String s = "Pig latin is cool !";
        System.out.println(pigIt(s));
        System.out.println(pigIt3(s));
    }

    static String pigIt(String s){
        // Keep separators as tokens: only words move, punctuation and spaces stay put.
        String[] words = s.splitWithDelimiters("[^a-zA-Z]+", -1);
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            if (word.matches("[a-zA-Z]+")) {
                char[] arr = word.toCharArray();
                swap(arr, arr.length - 1);
                sb.append(arr).append("ay");
            } else {
                sb.append(word);
            }
        }
        return sb.toString();
    }

    private static void swap(char[] arr, int len){
        char c = arr[0];
        for(int i = 0; i < len;i++){
            arr[i] = arr[i+1];
        }
        arr[len] = c;
    }

    public static String pigIt1(String str) {
        return str.replaceAll("([a-zA-Z])([a-zA-Z]*)", "$2$1ay");
    }

    public static String pigIt2(String str) {
        return Arrays.stream(str.splitWithDelimiters("[^a-zA-Z]+", -1))
                .map(v -> v.matches("[a-zA-Z]+") ? v.substring(1).concat(v.substring(0, 1)).concat("ay") : v)
                .collect(Collectors.joining());
    }

    public static String pigIt3(String str) {
        StringBuilder result = new StringBuilder();

        for (String s : str.splitWithDelimiters("[^a-zA-Z]+", -1)) {
            if (s.matches("[a-zA-Z]+")) {
                result.append(s, 1, s.length()).append(s.charAt(0)).append("ay");
            } else {
                result.append(s);
            }
        }
        return result.toString();
    }
}
