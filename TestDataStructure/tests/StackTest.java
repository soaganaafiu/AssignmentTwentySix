
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StackTest {

    Stack myStack;

    @BeforeEach
    public void setup(){

        myStack = new Stack(5);
    }

    @Test
    public void testThatStackIsEmpty(){

        assertTrue(myStack.isEmpty());
    }

    @Test
    public void testThatIfIAddElementItWillIncrease(){

        myStack.push("Bells University");
    }

    @Test
    public void testThatICanPushTwoElements(){
        myStack.push("Bells University");
        myStack.push("University of Lagos");
    }

    @Test
    public void testThatYouCannotPushIntoAFullStack(){
        myStack.push("Bells University");
        myStack.push("University of Lagos");
        myStack.push("University of Ibadan");
        myStack.push("Obafemi Awolowo University");
        myStack.push("Ahmadu Bello University");

        try {
            myStack.push("Covenant University");

        } catch (IllegalStateException exception){
            assertEquals("Stack Is Full My Boss", exception.getMessage());
        }
    }

    @Test
    public void testThatYouCannotPopAnEmptyStack(){
        try {
            myStack.pop();
            fail("Expected IllegalStateException was not thrown");

        } catch (IllegalStateException exception) {
            assertEquals("Cannot Pop From An Empty Stack Boss", exception.getMessage());
        }

    }

    @Test
    public void testThatYouCanPopElementFromStack(){
        myStack.push("Bells University");
        myStack.pop();
    }

    @Test
    public void testThatYouCanPushTwoAndPopTwoItems(){
        myStack.push("Obafemi Awolowo University");
        myStack.push("University of Lagos");
        assertEquals("University of Lagos", myStack.pop());
        assertEquals("Obafemi Awolowo University", myStack.pop());

    }


    @Test
    public void testThatYouCannotPeekIntoAnEmptyStack(){
        try {
            myStack.peek();
            fail("Expected IllegalStateException was not thrown");

        } catch (IllegalStateException exception) {
            assertEquals("You can't see what you did not add Sir", exception.getMessage());
        }
    }

    @Test
    public void testThatThatPeekAtAnElement(){
        myStack.push("Bells University");
        myStack.push("Obafemi Awolowo University");
        assertEquals("Obafemi Awolowo University", myStack.peek());
    }

    @Test
    public void testThatYouCanCheckTheSizeOfTheElementsInTheStack(){
        myStack.push("Bells University");
        myStack.push("University of Lagos");
        myStack.push("University of Ibadan");
        myStack.push("Obafemi Awolowo University");
        assertEquals(4,myStack.size());
    }
}
