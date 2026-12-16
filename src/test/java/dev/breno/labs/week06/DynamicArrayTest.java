package dev.breno.labs.week06;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DynamicArrayTest {


    @Test
    void newArrayHasSizeZero() {

        DynamicArray<Integer> array = new DynamicArray<>();
        assertEquals(0, array.size());

    }

    @Test
    void addOneStringReturnsSizeOne() {
        DynamicArray<String> array = new DynamicArray<>();
        array.add("Hello");

        assertEquals(1, array.size());
        assertEquals("Hello", array.get(0));

    }

    @Test
    void addOneIntegerReturnsSizeOne() {
        DynamicArray<Integer> array = new DynamicArray<>();
        array.add(10);

        assertEquals(1, array.size());
        assertEquals(10, array.get(0));

    }

    @Test
    void fullCapacityResizesTheArray() {
        DynamicArray<Integer> array = new DynamicArray<>();
        array.add(10);
        array.add(11);
        array.add(12);
        array.add(13);
        array.add(14);

        assertEquals(5, array.size());
        assertEquals(10, array.get(0));
        assertEquals(11, array.get(1));
        assertEquals(12, array.get(2));
        assertEquals(13, array.get(3));
        assertEquals(14, array.get(4));

    }

    @Test
    void getOutOfArrayRange() {
        DynamicArray<Integer> array = new DynamicArray<>();
        array.add(10);

        assertThrows(IndexOutOfBoundsException.class, () -> array.get(1));
        assertThrows(IndexOutOfBoundsException.class, () -> array.get(-1));
    }

//    @Test
//    void differentTypeCompilerError() {
//        DynamicArray<String> a = new DynamicArray<>();
//
//        a.add(46);
//        incompatible types: int cannot be converted to java.lang.String
//    }
}