package dev.breno.labs.week06;

import dev.breno.labs.week03.Version;
import org.junit.jupiter.api.Test;


import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class GenericUtilsTest {

    @Test
    void maxOfIntegersIsTheBiggest() {
        assertEquals(10, GenericUtils.max(List.of(1, 10, 8)));
    }

    @Test
    void maxOfStringsIsTheBiggest() {
        assertEquals("z", GenericUtils.max(List.of("o", "z", "j")));
    }


    @Test
    void maxOfVersionIsTheBiggest() {

        Version version1 = new Version(1, 9);
        Version version2 = new Version(1, 3);
        Version version3 = new Version(2, 9);

        assertEquals(version3, GenericUtils.max(List.of(version2, version3, version1)));
    }

    @Test
    void emptyListThrowsException() {
        List<Integer> empty = List.of();
        assertThrows(NoSuchElementException.class, () -> GenericUtils.max(empty));

    }


    @Test
    void copyWorksToDestination() {
        List<Integer> source = new ArrayList<>(List.of(1, 2, 3));
        List<Number> destination =  new ArrayList<>(List.of(0.5));

        GenericUtils.copy(source, destination);

        assertEquals(List.of(0.5, 1, 2, 3), destination);
        assertEquals(List.of(1, 2, 3), source);
    }
}
