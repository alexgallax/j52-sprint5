package edu.praktikum.sprint5;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SailTests {

    @Test
    public void maxPowerTest() {
        Sail sail = new Sail(2);
        assertEquals(6, sail.getMaxPower());
    }
}
