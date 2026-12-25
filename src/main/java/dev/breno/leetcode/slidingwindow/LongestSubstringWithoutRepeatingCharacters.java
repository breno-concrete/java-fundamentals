package dev.breno.leetcode.slidingwindow;

import java.util.ArrayList;
import java.util.List;

//https://leetcode.com/problems/longest-substring-without-repeating-characters/
public class LongestSubstringWithoutRepeatingCharacters {
    public int lengthOfLongestSubstring(String s) {
        int best = 0, left = 0;
        List<Character> list = new ArrayList<>();

        for (int right = 0; right < s.length(); right++) {

            while(list.contains(s.charAt(right))) {
                list.remove(Character.valueOf(s.charAt(left)));
                left++;
            }
            list.add(s.charAt(right));

            best = Math.max(best, right - left + 1);

        }

        return best;
    }
}
