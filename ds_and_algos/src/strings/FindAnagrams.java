package strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FindAnagrams {
    public static void main(String[] args) {
    //cbaebabacd
        String s = "abcdecdbacb",p="abc";
        findAnagrams(s,p).forEach(x ->System.out.print(" "+x));
    }

    static List<Integer> findAnagrams(String s, String p){

        List<Integer> result = new ArrayList<>();
        if (s == null || p == null || p.isEmpty() || s.length() < p.length()) {
            return result;
        }

        int[] sLen = new int[26];
        int[] pLen = new int[26];
        // Compare the first window of s with p, not p with itself.
        for (int i = 0; i < p.length(); i++) {
            sLen[s.charAt(i) - 'a']++;
            pLen[p.charAt(i) - 'a']++;
        }

        int m = p.length();
        int n = s.length();

        for(int i = m; i < n; i++){
            if(Arrays.equals(sLen,pLen))
                result.add(i-m);

            //cbaeb
            sLen[s.charAt(i)-'a']++;

            sLen[s.charAt(i-m)-'a']--;
        }
        //Sliding window and Frequency table
        //right is ending boundary


        /*while (right < s.length()) {
            //Example: charCount[s.charAt(0)-'a']
            if(charCounts[s.charAt(right++)-'a']-- >= 1 ){
                count --;

            }
    System.out.println(right-left+" right: "+right+" left: "+left+" count: "+count);

            if(count == 0)
                result.add(left);

            if(right - left == p.length() && charCounts[s.charAt(left++)-'a']++ >= 0)
                count++;

        }*/
        //Consider last window
        if(Arrays.equals(pLen,sLen))
            result.add(n-m);
        return result;
    }
}
