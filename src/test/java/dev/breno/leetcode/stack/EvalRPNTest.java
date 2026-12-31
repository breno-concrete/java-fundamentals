package dev.breno.leetcode.stack;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EvalRPNTest {

    EvalRPN evalRPN = new EvalRPN();
    @Test
    void test1(){
        String[] tokens = {"2","1","+","3","*"};
        assertEquals(9, evalRPN.eval(tokens));
    }

    @Test
    void test2(){
        String[] tokens = {"4","13","5","/","+"};
        assertEquals(6, evalRPN.eval(tokens));
    }

    @Test
    void test3(){
        String[] tokens = {"10","6","9","3","+","-11","*","/","*","17","+","5","+"};
        assertEquals(22, evalRPN.eval(tokens));
    }

    @Test
    void test4(){
        String[] tokens = {"20", "5", "3", "-", "/"};
        assertEquals(10, evalRPN.eval(tokens));
    }
}