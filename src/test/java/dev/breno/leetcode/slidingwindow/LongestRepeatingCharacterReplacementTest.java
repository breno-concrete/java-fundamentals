package dev.breno.leetcode.slidingwindow;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LongestRepeatingCharacterReplacementTest {

    LongestRepeatingCharacterReplacement longest = new LongestRepeatingCharacterReplacement();

    @Test
    void test1() {
        assertEquals(4, longest.characterReplacement("ABAB", 2));
    }

    @Test
    void test2() {
        assertEquals(4, longest.characterReplacement("AABABBA", 1));
    }

    @Test
    void test3() {
        assertEquals(4, longest.characterReplacement("AAAA", 0));
    }

    @Test
    void test4() {
        assertEquals(4, longest.characterReplacement("BBBB", 0));
    }

}