package dev.breno.leetcode.slidingwindow;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LongestSubstringWithoutRepeatingCharactersTest {

    LongestSubstringWithoutRepeatingCharacters longer = new LongestSubstringWithoutRepeatingCharacters();

    @Test
    void test1() {
        String s = "abcabcbb";
        assertEquals(3,longer.lengthOfLongestSubstring(s));
    }

    @Test
    void test2() {
        String s = "bbbbb";
        assertEquals(1,longer.lengthOfLongestSubstring(s));
    }

    @Test
    void test3() {
        String s = "pwwkew";
        assertEquals(3,longer.lengthOfLongestSubstring(s));
    }

    @Test
    void test4() {
        String s = "";
        assertEquals(0,longer.lengthOfLongestSubstring(s));
    }



}