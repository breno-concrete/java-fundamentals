package dev.breno.leetcode.twopointers;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidPalindromeTest {

    ValidPalindrome vPalindrome = new ValidPalindrome();

    @Test
    void test1(){
        assertTrue(vPalindrome.valid("A man, a plan, a canal: Panama"));
    }

    @Test
    void test2(){
        assertFalse(vPalindrome.valid("race a car"));
    }

    @Test
    void test3(){
        assertTrue(vPalindrome.valid(" "));
    }

    @Test
    void onlyPunctuation() {
        assertTrue(vPalindrome.valid(".,"));
    }

}