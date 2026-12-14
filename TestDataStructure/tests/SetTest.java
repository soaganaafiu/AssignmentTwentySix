import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SetTest {

    Set mySet;

    @BeforeEach
    public void setup() {
        mySet = new Set(5);
    }

    @Test
    public void testThatSetIsEmpty() {
        assertTrue(mySet.isEmpty());
    }

    @Test
    public void testThatICanAddElementToSet() {
        mySet.add("Naafiu");

        assertEquals(1, mySet.size());
    }

    @Test
    public void testThatICanAddTwoElementsToSet() {
        mySet.add("Naafiu");
        mySet.add("Kreo");

        assertEquals(2, mySet.size());
    }

    @Test
    public void testThatSetDoesNotAllowDuplicateElements() {
        mySet.add("Naafiu");
        mySet.add("Naafiu");

        assertEquals(1, mySet.size());
    }

    @Test
    public void testThatICanCheckIfSetContainsElement() {
        mySet.add("Naafiu");

        assertTrue(mySet.contains("Naafiu"));
    }

    @Test
    public void testThatSetDoesNotContainUnknownElement() {
        assertFalse(mySet.contains("Naafiu"));
    }

    @Test
    public void testThatYouCannotAddElementToFullSet() {
        mySet.add("Naafiu");
        mySet.add("Kreo");
        mySet.add("Bells University");
        mySet.add("University of Lagos");
        mySet.add("University of Ibadan");

        try {
            mySet.add("Covenant University");
            fail("Expected IllegalStateException was not thrown");

        } catch (IllegalStateException exception) {
            assertEquals("Set Is Full My Boss", exception.getMessage());
        }
    }

    @Test
    public void testThatICanRemoveElementFromSet() {
        mySet.add("Naafiu");

        mySet.remove("Naafiu");

        assertEquals(0, mySet.size());
    }

    @Test
    public void testThatSetBecomesEmptyAfterRemovingAllElements() {
        mySet.add("Naafiu");
        mySet.add("Kreo");

        mySet.remove("Naafiu");
        mySet.remove("Kreo");

        assertTrue(mySet.isEmpty());
    }

    @Test
    public void testThatYouCannotRemoveUnknownElement() {
        try {
            mySet.remove("Naafiu");
            fail("Expected IllegalStateException was not thrown");

        } catch (IllegalStateException exception) {
            assertEquals("Element Does Not Exist Boss", exception.getMessage());
        }
    }
}