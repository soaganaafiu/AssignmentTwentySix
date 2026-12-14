
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BikeTest {

    @Test
    public void testingThatTheBikeIsOffByWhenItWasCreated_ByDefault() {

        // Given
        Bike bike = new Bike();

        // When

        // Then
        assertFalse(bike.turnedOn());
    }

    @Test
    public void testingIfBikeCanBeTurnedOnWhenItWasoffBefore() {

        // Given
        Bike bike = new Bike();

        // When
        bike.turnOn();

        // Then
        assertTrue(bike.turnedOn());
    }

    @Test
    public void testingIfBikeCanBeTurnedOffWhenOnInitially() {

        // Given
        Bike bike = new Bike();

        // When
        bike.turnOn();
        bike.turnOff();

        // Then
        assertFalse(bike.turnedOn());
    }

    @Test
    public void testingIfBikeCanAcceleratedAfterTurnedOn_OnGearOne() {

        // Given
        Bike bike = new Bike();

        // When
        bike.turnOn();
        bike.accelerate();

        // Then
        assertEquals(1, bike.getSpeed());
        assertEquals(1, bike.getGear());
    }

    @Test
    public void testingIfBikeCanAcceleratedAfterTurnedOn_OnGearTwo() {

        // Given
        Bike bike = new Bike();

        // When
        bike.turnOn();

        for (int index = 0; index < 21; index++) {
            bike.accelerate();
        }

        // Then
        assertEquals(21, bike.getSpeed());
        assertEquals(2, bike.getGear());
    }

    @Test
    public void testingIfBikeCanAcceleratedAfterTurnedOn_OnGearThree() {

        // Given
        Bike bike = new Bike();

        // When
        bike.turnOn();

        for (int index = 0; index < 26; index++) {
            bike.accelerate();
        }

        // Then
        assertEquals(31, bike.getSpeed());
        assertEquals(3, bike.getGear());
    }

    @Test
    public void testingIfBikeCanAcceleratedAfterTurnedOn_OnGearFour() {

        // Given
        Bike bike = new Bike();

        // When
        bike.turnOn();

        for (int index = 0; index < 30; index++) {
            bike.accelerate();
        }

        // Then
        assertEquals(43, bike.getSpeed());
        assertEquals(4, bike.getGear());
    }
}
