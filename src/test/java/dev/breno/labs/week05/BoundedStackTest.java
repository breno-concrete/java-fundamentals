package dev.breno.labs.week05;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoundedStackTest {


    String a = "a";
    String b = "b";
    String c = "c";

    @Test
    void pushWorks() {
        BoundedStack stack = new BoundedStack(3);


        stack.push(a);
        stack.push(b);
        stack.push(c);

        assertEquals("c", stack.pop());
        assertEquals("b", stack.pop());
        assertEquals("a", stack.pop());

    }

    @Test
    void pushOnFullStackThrows() {
        BoundedStack stack = new BoundedStack(3);
        stack.push(a);
        stack.push(b);
        stack.push(c);

        IllegalStateException e = assertThrows(IllegalStateException.class, () -> stack.push("d"));
        assertEquals("stack is full.", e.getMessage());

    }

    @Test
    void invalidCapacityThrows() {
        assertThrows(IllegalArgumentException.class, () -> new BoundedStack(0));
        assertThrows(IllegalArgumentException.class, () -> new BoundedStack(-4));
    }

    @Test
    void popAndPeekOnEmptyStack() {
        BoundedStack stack = new BoundedStack(3);
        assertThrows(IllegalStateException.class, stack::pop);
        assertThrows(IllegalStateException.class, stack::peek);
    }


}