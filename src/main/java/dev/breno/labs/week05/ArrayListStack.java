package dev.breno.labs.week05;

import java.util.ArrayList;

public class ArrayListStack extends ArrayList<String> {


    public String push(String s) {
        super.add(size(), s);
        return s;
    }

    public String pop() {
        return super.remove(size() - 1);
    }

    public String peek() {
        return super.get(size() - 1);
    }
}
