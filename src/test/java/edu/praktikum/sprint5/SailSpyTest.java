package edu.praktikum.sprint5;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class SailSpyTest {

    @Spy
    private Sail sail = new Sail(2);

    @Test
    public void operatingPowerTest() {
        Mockito.when(sail.getMaxPower()).thenReturn(8);
        assertEquals(4, sail.getOperatingPower());
    }
}
