import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class AirConditionerTest {

    @Test
    public void testingThatWhenAcWasCreatedAndIsOff(){
        // Given
        AirConditioner airCondition = new AirConditioner();

        // When

        // Then
        assertFalse(airCondition.isOn());
    }

    @Test
    public void testIfTheAirConditionerHasBeenTurnedOn(){
        //Given
        AirConditioner airCondition = new AirConditioner();

        //When
        airCondition.isTurnedOn();

        assertTrue(airCondition.isOn());
    }

    @Test
    public void testIfTheAirConditionerThatWasOnIsNowTurnedOf(){
        AirConditioner airCondition = new AirConditioner();


        airCondition.isTurnedOn();
        airCondition.isTurnedOff();

        assertFalse(airCondition.isOn());
    }


    @Test
    public void testIfTheAcIsOnItCanBeIncreased(){
        //Given
        AirConditioner airCondition = new AirConditioner();

        //When
        airCondition.isTurnedOn();
        assertTrue(airCondition.isOn());

        airCondition.isIncreased();
        assertEquals(17, airCondition.getTemperature());

    }


    @Test
    public void testIfTheAcIsOnItCanBeReduced(){
        //Given
        AirConditioner airCondition = new AirConditioner();

        //When
        airCondition.isTurnedOn();
        assertTrue(airCondition.isOn());

        airCondition.isReduced();
        assertEquals(16, airCondition.getTemperature());

    }


    @Test
    public void cannotIncreaseTemperatureBeyondThirty() {
        //Given
        AirConditioner airCondition = new AirConditioner();

        //When
        airCondition.isTurnedOn();


        //Then
        for (int count = 16; count < 30; count++) {
            airCondition.increase();
        }


        airCondition.increase();
        assertEquals(30, airCondition.getTemperature());

    }

    @Test
    public void cannotDecreaseTemperatureBelowSixteen(){

        //Given
        AirConditioner airCondition = new AirConditioner();


        //When
        airCondition.isTurnedOn();

        //Then
        airCondition.decrease();
        assertEquals(16, airCondition.getTemperature());

    }


}
