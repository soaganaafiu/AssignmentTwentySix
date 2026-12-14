import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MusicPlayerTest {

    @Test
    public void testingThatMusicPlayerISCreated_andItsOff(){

        //Given
        MusicPlayer musicPlayer = new MusicPlayer();

        //When

        //Then
        assertFalse(musicPlayer.isOn());
    }


    @Test
    public void testingThatACreatedMusicPlayerCanBeTurnedOn(){

        //Given
        MusicPlayer musicPlayer = new MusicPlayer();

        //When
        musicPlayer.turnOn();


        //Then
        assertTrue(musicPlayer.isOn());
    }


    @Test
    public void testingThatAMusicPlayerCanBeTurnedOffWhenOn(){

        //Given
        MusicPlayer musicPlayer = new MusicPlayer();

        //When
        musicPlayer.turnOn();
        musicPlayer.turnOff();


        //Then
        assertFalse(musicPlayer.isOn());
    }



    @Test
    public void testingThatMusicPlayerHasDefaultVolume() {

        // Given
        MusicPlayer musicPlayer = new MusicPlayer();

        // When

        // Then
        assertEquals(50, musicPlayer.getVolume());
    }



    @Test
    public void testingIfVolumeCanBeIncreased() {

        // Given
        MusicPlayer musicPlayer = new MusicPlayer();

        // When
        musicPlayer.turnOn();
        musicPlayer.increaseVolume();

        // Then
        assertEquals(51, musicPlayer.getVolume());
    }

    @Test
    public void testingIfVolumeCanBeDecreased() {

        // Given
        MusicPlayer musicPlayer = new MusicPlayer();

        // When
        musicPlayer.turnOn();
        musicPlayer.decreaseVolume();

        // Then
        assertEquals(49, musicPlayer.getVolume());
    }



    @Test
    public void cannotIncreaseVolumeBeyondOneHundred() {

        // Given
        MusicPlayer musicPlayer = new MusicPlayer();

        // When
        musicPlayer.turnOn();

        for (int count = 0; count < 100; count++) {
            musicPlayer.increaseVolume();
        }

        musicPlayer.increaseVolume();

        // Then
        assertEquals(100, musicPlayer.getVolume());
    }

    @Test
    public void testingThatYoucannotDecreaseVolumeBelowZero() {

        // Given
        MusicPlayer musicPlayer = new MusicPlayer();

        // When
        musicPlayer.turnOn();

        for (int count = 100; count >= 0; count--) {
            musicPlayer.decreaseVolume();
        }

        musicPlayer.decreaseVolume();

        // Then
        assertEquals(0, musicPlayer.getVolume());
    }
}
