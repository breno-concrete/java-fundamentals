package dev.breno.leetcode.stack;

import java.util.ArrayList;

//https://leetcode.com/problems/min-stack/
public class MinStack {

    private final ArrayList<Integer> stack;
    private ArrayList<Integer> minHistory;



    public MinStack() {
        stack = new ArrayList<>();
        minHistory = new ArrayList<>();
    }

    public void push(int value) {




        stack.add(stack.size(), value);

        if(minHistory.isEmpty()){
            minHistory.add(value);
        } else{
            minHistory.add(minHistory.size(), Math.min(minHistory.getLast(), value));
        }

    }

    public void pop() {
        stack.remove(stack.size() - 1);


        minHistory.remove(minHistory.size() - 1);

    }

    public int top() {
        return stack.get(stack.size() - 1);
    }

    public int getMin() {
        return minHistory.getLast();
    }
}
