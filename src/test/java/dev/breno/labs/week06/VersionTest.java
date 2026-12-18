package dev.breno.labs.week06;

import dev.breno.labs.week03.Version;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class VersionTest {

    @Test
    void minorIsComparedAsNumberNotText() {

        assertTrue(new Version(1, 10).compareTo(new Version(1, 9)) > 0);
    }

    @Test
    void sameVersionReturns0() {

        assertEquals(0, new Version(1, 10).compareTo(new Version(1, 10)));
    }

    @Test
    void majorWeighsMoreThanMinor() {
        assertTrue(new Version(2, 0).compareTo(new Version(1, 9)) > 0);
    }
}
