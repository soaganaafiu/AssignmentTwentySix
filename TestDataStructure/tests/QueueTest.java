
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QueueTest {

    Queue myQueue;

    @BeforeEach
    public void setup(){

        myQueue = new Queue(5);
    }

    @Test
    public void testThatQueueIsEmpty(){

        assertTrue(myQueue.isEmpty());
    }

    @Test
    public void testThatIfIAddElementItWillIncrease(){

        myQueue.add("Bells University");
    }

    @Test
    public void testThatICanAddTwoElements(){
        myQueue.add("Bells University");
        myQueue.add("Unilag");
    }

    @Test
    public void testThatYouCannotAddIntoAFullQueue(){
        myQueue.add("Bells University");
        myQueue.add("Unilag");
        myQueue.add("UI");
        myQueue.add("OAU");
        myQueue.add("ABU");

        try {
            myQueue.add("Covenant University");

        } catch (IllegalStateException exception){
            assertEquals("Queue Is Full My Boss", exception.getMessage());
        }
    }

    @Test
    public void testThatYouCannotRemoveAnEmptyQueue(){
        try {
            myQueue.remove();
            fail("Expected IllegalStateException was not thrown");

        } catch (IllegalStateException exception) {
            assertEquals("Cannot Remove From An Empty Queue Boss", exception.getMessage());
        }
    }

    @Test
    public void testThatYouCanRemoveElementFromQueue(){
        myQueue.add("Bells University");
        myQueue.remove();
    }

    @Test
    public void testThatYouCanAddTwoAndRemoveTwoItems(){
        myQueue.add("Bells University");
        myQueue.add("Unilag");

        assertEquals("Bells University", myQueue.remove());
        assertEquals("Unilag", myQueue.remove());
    }

    @Test
    public void testThatYouCannotGetFirstValueFromAnEmptyQueue(){
        try {
            myQueue.getFirstValue();
            fail("Expected IllegalStateException was not thrown");

        } catch (IllegalStateException exception) {
            assertEquals("You can't see what you did not add Sir", exception.getMessage());
        }
    }

    @Test
    public void testThatYouCanGetFirstElement(){
        myQueue.add("Bells University");
        myQueue.add("Unilag");

        assertEquals("Bells University", myQueue.getFirstValue());
    }

    @Test
    public void testThatYouCanCheckTheSizeOfTheElementsInTheQueue(){
        myQueue.add("Bells University");
        myQueue.add("Unilag");
        myQueue.add("UI");
        myQueue.add("OAU");

        assertEquals(4, myQueue.size());
    }
}
