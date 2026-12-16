package dev.breno.labs.week05;

import java.util.ArrayList;
import java.util.List;

public class BoundedStack {
    private final List<String> stack = new ArrayList<>();
    private final int capacity;

    public BoundedStack(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        this.capacity = capacity;
    }
    public String push(String s) {

        if(stack.size() == capacity){
            throw new IllegalStateException("stack is full.");
        }
        stack.add(s);
        return s;
    }

    public String pop() {
        if (stack.isEmpty()) {
            throw new IllegalStateException("stack is empty.");
        }
        return stack.remove(size() - 1);
    }

    public String peek() {
        if (stack.isEmpty()) {
            throw new IllegalStateException("stack is empty");
        }
        return stack.get(size() - 1);
    }

    public int size() {
        return stack.size();
    }
}
