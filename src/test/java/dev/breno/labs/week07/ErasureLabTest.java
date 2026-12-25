package dev.breno.labs.week07;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ErasureLabTest {


    @Test
    void returnTrueWhenList(){

        assertTrue(ErasureLab.isList(new ArrayList<Integer>()));
        assertTrue(ErasureLab.isList(new ArrayList<String>()));
        assertFalse(ErasureLab.isList("text"));
    }

    @Test
    void hasToReturnTheRightType(){
        List<String> stringList = new ArrayList<>();
        Set<String> setList = new HashSet<>();

        assertEquals("list", ErasureLab.kind(stringList));
        assertEquals("set", ErasureLab.kind(setList));
    }

    @Test
    void arrayRemembersType(){
        Object[] stringArray = new String[1];

        assertThrows(ArrayStoreException.class, () -> stringArray[0] = 43);
    }
}