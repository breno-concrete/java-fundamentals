package dev.breno.leetcode.slidingwindow;

import java.util.HashSet;
import java.util.Set;
//https://leetcode.com/problems/longest-substring-without-repeating-characters/
public class LongestSubstringWithoutRepeatingCharacters {
    public int lengthOfLongestSubstring(String s) {
        int left = 0; int best = 0;

        Set<Character> set = new HashSet<>();

        for(int right = 0; right < s.length(); right++){


            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(s.charAt(right));
            best = Math.max(best, right - left + 1);
        }

        return best;
    }
}
