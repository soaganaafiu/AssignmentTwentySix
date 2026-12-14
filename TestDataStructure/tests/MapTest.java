
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MapTest {

    Map myMap;

    @BeforeEach
    public void setup() {
        myMap = new Map(5);
    }

    @Test
    public void testThatMapIsEmpty() {
        assertTrue(myMap.isEmpty());
    }

    @Test
    public void testThatICanAddElementToMap() {
        myMap.put("name", "Naafiu");

        assertEquals(1, myMap.size());
    }

    @Test
    public void testThatICanAddTwoElementsToMap() {
        myMap.put("name", "Naafiu");
        myMap.put("school", "Bells University");

        assertEquals(2, myMap.size());
    }

    @Test
    public void testThatICanGetValueFromMap() {
        myMap.put("name", "Naafiu");

        assertEquals("Naafiu", myMap.get("name"));
    }

    @Test
    public void testThatICanCheckIfMapContainsKey() {
        myMap.put("name", "Naafiu");

        assertTrue(myMap.containsKey("name"));
    }

    @Test
    public void testThatMapDoesNotContainUnknownKey() {
        assertFalse(myMap.containsKey("name"));
    }

    @Test
    public void testThatYouCannotAddElementToFullMap() {
        myMap.put("name", "Naafiu");
        myMap.put("school", "Bells University");
        myMap.put("country", "Nigeria");
        myMap.put("city", "Lagos");
        myMap.put("age", "20");

        try {
            myMap.put("course", "Computer Science");
            fail("Expected IllegalStateException was not thrown");

        } catch (IllegalStateException exception) {
            assertEquals("Map Is Full My Boss", exception.getMessage());
        }
    }

    @Test
    public void testThatYouCannotGetValueFromUnknownKey() {
        try {
            myMap.get("name");
            fail("Expected IllegalStateException was not thrown");

        } catch (IllegalStateException exception) {
            assertEquals("Key Does Not Exist Boss", exception.getMessage());
        }
    }

    @Test
    public void testThatICanUpdateExistingKey() {
        myMap.put("name", "Naafiu");
        myMap.put("name", "Kreo");

        assertEquals("Kreo", myMap.get("name"));
        assertEquals(1, myMap.size());
    }

    @Test
    public void testThatICanRemoveElementFromMap() {
        myMap.put("name", "Naafiu");

        myMap.remove("name");

        assertEquals(0, myMap.size());
    }

    @Test
    public void testThatMapBecomesEmptyAfterRemovingAllElements() {
        myMap.put("name", "Naafiu");
        myMap.put("school", "Bells University");

        myMap.remove("name");
        myMap.remove("school");

        assertTrue(myMap.isEmpty());
    }
}
