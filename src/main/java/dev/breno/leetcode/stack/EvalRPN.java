package dev.breno.leetcode.stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

// https://leetcode.com/problems/evaluate-reverse-polish-notation/
public class EvalRPN {

    public int eval(String[] tokens){
        Deque<Integer> stack = new ArrayDeque<>();

        int a;
        int b;

        for(String character: tokens){
            switch (character) {
                case "+" -> {
                    a = stack.pop();
                    b = stack.pop();
                    stack.push(a + b);
                }
                case "-" -> {
                    a = stack.pop();
                    b = stack.pop();
                    stack.push(b - a);
                }
                case "*" -> {
                    a = stack.pop();
                    b = stack.pop();
                    stack.push(a * b);
                }
                case "/" -> {
                    a = stack.pop();
                    b = stack.pop();
                    stack.push(b / a);
                }
                case null, default -> {
                    assert character != null;
                    stack.push(Integer.parseInt(character));
                }
            }
        }

        return stack.pop();
    }
}
