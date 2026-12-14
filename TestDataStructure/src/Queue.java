
public class Queue {

    private String[] elements;
    private int numberOfElements;

    public Queue(int amount) {
        elements = new String[amount];
        numberOfElements = 0;
    }

    public boolean isEmpty() {

        return numberOfElements == 0;
    }

    public void add(String element) {
        if (numberOfElements == elements.length) {
            throw new IllegalStateException("Queue Is Full My Boss");
        }

        elements[numberOfElements] = element;
        numberOfElements++;
    }

    public String remove() {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot Remove From An Empty Queue Boss");
        }

        String removedElement = elements[0];

        for (int index = 0; index < numberOfElements - 1; index++) {
            elements[index] = elements[index + 1];
        }

        numberOfElements--;

        return removedElement;
    }

    public String getFirstValue() {
        if (isEmpty()) {
            throw new IllegalStateException("You can't see what you did not add Sir");
        }

        return elements[0];
    }

    public int size() {
        return numberOfElements;
    }
}
