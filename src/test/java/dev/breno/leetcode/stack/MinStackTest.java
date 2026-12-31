package dev.breno.leetcode.stack;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MinStackTest {

    MinStack stack = new MinStack();

    @Test
    void test1(){
        stack.push(5);
        stack.push(3);
        stack.push(7);

        assertEquals(3, stack.getMin());
    }

    @Test
    void test2(){
        stack.push(5);
        stack.push(3);
        stack.push(7);
        stack.pop();

        assertEquals(3, stack.getMin());
    }

    @Test
    void test3(){
        stack.push(5);
        stack.push(3);
        stack.push(7);
        stack.push(3);
        stack.pop();

        assertEquals(3, stack.getMin());
    }

    @Test
    void popRemovesTheMinimum(){
        stack.push(5);
        stack.push(3);
        stack.pop();

        assertEquals(5, stack.getMin());
    }

    @Test
    void worksAgainAfterBecomingEmpty(){
        stack.push(1);
        stack.pop();
        stack.push(2);

        assertEquals(2, stack.getMin());
    }
}