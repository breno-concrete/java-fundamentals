package dev.breno.leetcode.slidingwindow;


public class LongestRepeatingCharacterReplacement {

    public int characterReplacement(String s, int k) {
        int left = 0;
        int best = 0;
        int appear = 0;


        //achar a letra que mais se repete
        for(int right = 0; right < s.length(); right++){

            if(s.charAt(right) == 'A'){
                appear++;
            }
            while (appear > k){
                if(s.charAt(left) == 'A'){
                    appear--;
                }
                left++;
            }

            best = Math.max(best, right - left + 1);

        }

        return best;
    }
}
