package dev.breno.labs.week05;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoundedStackTest {

    BoundedStack stack = new BoundedStack();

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



}