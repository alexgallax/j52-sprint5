package edu.praktikum.sprint5;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class ShipTests {

    @Mock
    private Sail sail;

    @Test
    public void maxSpeedTest() {
        Ship ship = new Ship(sail);

        Mockito.when(sail.getMaxPower()).thenReturn(9);
        assertEquals(36, ship.getMaxSpeed());
    }
}
