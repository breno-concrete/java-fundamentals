package dev.breno.labs.week05;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArrayListStackTest {

    ArrayListStack stack = new ArrayListStack();

    @Test
    void pushWorks() {
        String a = "a";
        String b = "b";
        String c = "c";

        stack.push(a);
        stack.push(b);
        stack.push(c);

        assertEquals("c", stack.pop());
        assertEquals("b", stack.pop());
        assertEquals("a", stack.pop());

    }

    @Test
    void inheritedAddFirstBreaksLifo() {

        String a = "a";
        String b = "b";

        stack.push(a);
        stack.push(b);

        stack.addFirst("intruder");

        assertEquals("b", stack.pop());
        assertEquals("a", stack.pop());
        assertEquals("intruder", stack.pop());
    }

}