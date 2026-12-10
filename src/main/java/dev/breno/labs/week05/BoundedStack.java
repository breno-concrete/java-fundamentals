package dev.breno.labs.week05;

import java.util.ArrayList;
import java.util.List;

public class BoundedStack {
    private final List<String> stack = new ArrayList<>();

    public String push(String s) {
        stack.add(size(), s);
        return s;
    }

    public String pop() {
        return stack.remove(size() - 1);
    }

    public String peek() {
        return stack.get(size() - 1);
    }

    public int size() {
        return stack.size();
    }
}
