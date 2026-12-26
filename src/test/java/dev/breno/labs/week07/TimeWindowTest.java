package dev.breno.labs.week07;

import org.junit.jupiter.api.Test;

import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class TimeWindowTest {

    @Test
    void invalidWindowCantBeCreated() {
        LocalTime start = LocalTime.of(9, 0);
        LocalTime end = LocalTime.of(8, 0);

        assertThrows(IllegalArgumentException.class, () -> new TimeWindow(start, end));
    }

    @Test
    void returnTrueWhenWindowIsInside() {
        LocalTime start1 = LocalTime.of(9, 0);
        LocalTime end1 = LocalTime.of(10, 0);
        TimeWindow first =  new TimeWindow(start1, end1);

        LocalTime start2 = LocalTime.of(9, 10);
        LocalTime end2 = LocalTime.of(9, 50);
        TimeWindow second =  new TimeWindow(start2, end2);


        assertTrue(first.overlaps(second));

    }

    @Test
    void returnTrueWhenWindowIsInsideByLeft() {
        LocalTime start1 = LocalTime.of(9, 0);
        LocalTime end1 = LocalTime.of(10, 0);
        TimeWindow first =  new TimeWindow(start1, end1);

        LocalTime start2 = LocalTime.of(9, 10);
        LocalTime end2 = LocalTime.of(10, 50);
        TimeWindow second =  new TimeWindow(start2, end2);


        assertTrue(first.overlaps(second));

    }

    @Test
    void returnTrueWhenWindowIsInsideByRight() {
        LocalTime start1 = LocalTime.of(9, 0);
        LocalTime end1 = LocalTime.of(10, 0);
        TimeWindow first =  new TimeWindow(start1, end1);

        LocalTime start2 = LocalTime.of(8, 10);
        LocalTime end2 = LocalTime.of(9, 50);
        TimeWindow second =  new TimeWindow(start2, end2);


        assertTrue(first.overlaps(second));

    }

    @Test
    void returnTrueWhenWindowIsEqual() {
        LocalTime start1 = LocalTime.of(9, 0);
        LocalTime end1 = LocalTime.of(10, 0);
        TimeWindow first =  new TimeWindow(start1, end1);

        LocalTime start2 = LocalTime.of(9, 0);
        LocalTime end2 = LocalTime.of(10, 0);
        TimeWindow second =  new TimeWindow(start2, end2);


        assertTrue(first.overlaps(second));

    }

    @Test
    void returnTrueWhenWindowsIsTouchingRight() {
        LocalTime start1 = LocalTime.of(9, 0);
        LocalTime end1 = LocalTime.of(10, 0);
        TimeWindow first =  new TimeWindow(start1, end1);

        LocalTime start2 = LocalTime.of(10, 0);
        LocalTime end2 = LocalTime.of(11, 0);
        TimeWindow second =  new TimeWindow(start2, end2);


        assertFalse(first.overlaps(second));

    }

    @Test
    void returnTrueWhenWindowsIsTouchingRLeft() {
        LocalTime start1 = LocalTime.of(9, 0);
        LocalTime end1 = LocalTime.of(10, 0);
        TimeWindow first =  new TimeWindow(start1, end1);

        LocalTime start2 = LocalTime.of(8, 0);
        LocalTime end2 = LocalTime.of(9, 0);
        TimeWindow second =  new TimeWindow(start2, end2);


        assertFalse(first.overlaps(second));

    }

}