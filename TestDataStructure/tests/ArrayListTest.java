import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArrayListTest {

    ArrayList myArrayList;

    @BeforeEach
    public void setup() {
        myArrayList = new ArrayList();
    }

    @Test
    public void testThatArrayListIsEmpty() {
        assertTrue(myArrayList.isEmpty());
    }

    @Test
    public void testThatICanAddElementToArrayList() {
        myArrayList.add("Bells University");

        assertEquals(1, myArrayList.size());
    }

    @Test
    public void testThatICanAddTwoElementsToArrayList() {
        myArrayList.add("Bells University");
        myArrayList.add("University of Lagos");

        assertEquals(2, myArrayList.size());
    }

    @Test
    public void testThatICanGetElementFromArrayList() {
        myArrayList.add("Bells University");

        assertEquals("Bells University", myArrayList.get(0));
    }

    @Test
    public void testThatICanUpdateElementInArrayList() {
        myArrayList.add("Bells University");

        myArrayList.set(0, "University of Lagos");

        assertEquals("University of Lagos", myArrayList.get(0));
    }

    @Test
    public void testThatICanRemoveElementFromArrayList() {
        myArrayList.add("Bells University");

        myArrayList.remove(0);

        assertEquals(0, myArrayList.size());
    }

    @Test
    public void testThatArrayListBecomesEmptyAfterRemovingAllElements() {
        myArrayList.add("Bells University");
        myArrayList.add("University of Lagos");

        myArrayList.remove(0);
        myArrayList.remove(0);

        assertTrue(myArrayList.isEmpty());
    }

    @Test
    public void testThatYouCannotGetElementFromUnknownIndex() {
        try {
            myArrayList.get(0);
            fail("Expected IllegalStateException was not thrown");

        } catch (IllegalStateException exception) {
            assertEquals("Index Does Not Exist Boss", exception.getMessage());
        }
    }

    @Test
    public void testThatYouCannotRemoveElementFromUnknownIndex() {
        try {
            myArrayList.remove(0);
            fail("Expected IllegalStateException was not thrown");

        } catch (IllegalStateException exception) {
            assertEquals("Index Does Not Exist Boss", exception.getMessage());
        }
    }

    @Test
    public void testThatArrayListCanIncreaseItsCapacity() {
        myArrayList.add("Bells University");
        myArrayList.add("University of Lagos");
        myArrayList.add("University of Ibadan");
        myArrayList.add("Obafemi Awolowo University");
        myArrayList.add("Ahmadu Bello University");
        myArrayList.add("Covenant University");

        assertEquals(6, myArrayList.size());
        assertEquals("Covenant University", myArrayList.get(5));
    }
}