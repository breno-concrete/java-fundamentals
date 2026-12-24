package dev.breno.leetcode.slidingwindow;
//https://leetcode.com/problems/longest-repeating-character-replacement/

public class LongestRepeatingCharacterReplacement {

    public int characterReplacement(String s, int k) {
        int best = 0;


        for (int letter = 'A'; letter <= 'Z'; letter++){
            int left = 0;
            int appear = 0;
            for (int right = 0; right < s.length(); right++){

                if(s.charAt(right) != letter){
                    appear++;
                }
                while (appear > k){
                    if(s.charAt(left) != letter){
                        appear--;
                    }
                    left++;
                }

                best = Math.max(best, right - left + 1);
            }

        }
        return best;
    }
}
