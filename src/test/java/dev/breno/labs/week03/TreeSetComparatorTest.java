package dev.breno.labs.week03;

import dev.breno.labs.week02.Person;
import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.TreeSet;

import static org.junit.jupiter.api.Assertions.*;

public class TreeSetComparatorTest {

    @Test
    void ageOnlyComparatorFindsAPersonWhoNeverEntered() {
        TreeSet<Person> set = new TreeSet<>(Comparator.comparingInt(Person::getAge));

        set.add(new Person("Ana", 12));


        assertTrue(set.contains(new Person("Bia", 12)));
    }

    @Test
    void ageOnlyComparatorDeletesAPersonWhoNeverEntered() {
        TreeSet<Person> set = new TreeSet<>(Comparator.comparingInt(Person::getAge));
        set.add(new Person("Ana", 12));

        boolean result = set.remove(new Person("Bia", 12));

        assertTrue(result);
        assertEquals(0, set.size());
    }
}
