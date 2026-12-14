import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LinkedListTest {

    LinkedList myLinkedList;

    @BeforeEach
    public void setup() {
        myLinkedList = new LinkedList();
    }

    @Test
    public void testThatLinkedListIsEmpty() {
        assertTrue(myLinkedList.isEmpty());
    }

    @Test
    public void testThatICanAddElementToLinkedList() {
        myLinkedList.add("Bells University");

        assertEquals(1, myLinkedList.size());
    }

    @Test
    public void testThatICanAddTwoElementsToLinkedList() {
        myLinkedList.add("Bells University");
        myLinkedList.add("University of Lagos");

        assertEquals(2, myLinkedList.size());
    }

    @Test
    public void testThatICanGetElementFromLinkedList() {
        myLinkedList.add("Bells University");

        assertEquals("Bells University", myLinkedList.get(0));
    }

    @Test
    public void testThatICanGetTwoElementsFromLinkedList() {
        myLinkedList.add("Bells University");
        myLinkedList.add("University of Lagos");

        assertEquals("Bells University", myLinkedList.get(0));
        assertEquals("University of Lagos", myLinkedList.get(1));
    }

    @Test
    public void testThatYouCannotGetElementFromUnknownIndex() {
        try {
            myLinkedList.get(0);
            fail("Expected IllegalStateException was not thrown");

        } catch (IllegalStateException exception) {
            assertEquals("Index Does Not Exist Boss", exception.getMessage());
        }
    }

    @Test
    public void testThatICanRemoveElementFromLinkedList() {
        myLinkedList.add("Bells University");

        myLinkedList.remove("Bells University");

        assertEquals(0, myLinkedList.size());
    }

    @Test
    public void testThatLinkedListBecomesEmptyAfterRemovingAllElements() {
        myLinkedList.add("Bells University");
        myLinkedList.add("University of Lagos");

        myLinkedList.remove("Bells University");
        myLinkedList.remove("University of Lagos");

        assertTrue(myLinkedList.isEmpty());
    }

    @Test
    public void testThatICanCheckIfLinkedListContainsElement() {
        myLinkedList.add("Bells University");

        assertTrue(myLinkedList.contains("Bells University"));
    }

    @Test
    public void testThatLinkedListDoesNotContainUnknownElement() {
        assertFalse(myLinkedList.contains("Bells University"));
    }

    @Test
    public void testThatYouCannotRemoveUnknownElement() {
        try {
            myLinkedList.remove("Bells University");
            fail("Expected IllegalStateException was not thrown");

        } catch (IllegalStateException exception) {
            assertEquals("LinkedList Is Empty My Boss", exception.getMessage());
        }
    }
}