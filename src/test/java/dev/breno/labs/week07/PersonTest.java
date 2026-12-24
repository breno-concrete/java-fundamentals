package dev.breno.labs.week07;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PersonTest {

    @Test
    void changeOriginalListDoesNoteChangeRecord() {
        List<String> originalNicknameList = new ArrayList<>();
        originalNicknameList.add("Bru");
        Person newPerson = new Person("Breno", originalNicknameList);
        originalNicknameList.add("B");

        assertEquals(new ArrayList<>(List.of("Bru")), newPerson.nicknameList());

        assertThrows(UnsupportedOperationException.class, () -> newPerson.nicknameList().add("X"));
    }

}