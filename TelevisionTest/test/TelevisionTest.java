
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TelevisionTest {

    @Test
    public void testingThatTelevisionIsOffWhenCreated() {

        // Given
        Television television = new Television();

        // When

        // Then
        assertFalse(television.isOn());
    }

    @Test
    public void testingIfTelevisionCanBeTurnedOn() {

        // Given
        Television television = new Television();

        // When
        television.turnOn();

        // Then
        assertTrue(television.isOn());
    }

    @Test
    public void testingIfTelevisionCanBeTurnedOff() {

        // Given
        Television television = new Television();

        // When
        television.turnOn();
        television.turnOff();

        // Then
        assertFalse(television.isOn());
    }

    @Test
    public void testingThatTelevisionHasDefaultVolume() {

        // Given
        Television television = new Television();

        // When

        // Then
        assertEquals(50, television.getVolume());
    }

    @Test
    public void testingIfVolumeCanBeIncreased() {

        // Given
        Television television = new Television();

        // When
        television.turnOn();
        television.increaseVolume();

        // Then
        assertEquals(51, television.getVolume());
    }

    @Test
    public void testingIfVolumeCanBeDecreased() {

        // Given
        Television television = new Television();

        // When
        television.turnOn();
        television.decreaseVolume();

        // Then
        assertEquals(49, television.getVolume());
    }

    @Test
    public void cannotIncreaseVolumeBeyondOneHundred() {

        // Given
        Television television = new Television();

        // When
        television.turnOn();

        for (int count = 0; count < 100; count++) {
            television.increaseVolume();
        }

        television.increaseVolume();

        // Then
        assertEquals(100, television.getVolume());
    }

    @Test
    public void testingThatYoucannotDecreaseVolumeBelowZero() {

        // Given
        Television television = new Television();

        // When
        television.turnOn();

        for (int count = 100; count >= 0; count--) {
            television.decreaseVolume();
        }

        television.decreaseVolume();

        // Then
        assertEquals(0, television.getVolume());
    }

    @Test
    public void testingThatTelevisionHasDefaultChannel() {

        // Given
        Television television = new Television();

        // When

        // Then
        assertEquals(1, television.getChannel());
    }
}
