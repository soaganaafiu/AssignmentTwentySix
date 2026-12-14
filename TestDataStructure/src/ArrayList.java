public class ArrayList {

    private String[] elements;
    private int numberOfElements;

    public ArrayList() {
        elements = new String[5];
    }

    public boolean isEmpty() {
        return numberOfElements == 0;
    }

    public void add(String element) {

        if (numberOfElements == elements.length) {

            String[] newElements = new String[elements.length * 2];

            for (int index = 0; index < numberOfElements; index++) {
                newElements[index] = elements[index];
            }

            elements = newElements;
        }

        elements[numberOfElements] = element;
        numberOfElements++;
    }

    public String get(int index) {

        if (index < 0 || index >= numberOfElements) {
            throw new IllegalStateException("Index Does Not Exist Boss");
        }

        return elements[index];
    }

    public void set(int index, String element) {

        if (index < 0 || index >= numberOfElements) {
            throw new IllegalStateException("Index Does Not Exist Boss");
        }

        elements[index] = element;
    }

    public void remove(int index) {

        if (index < 0 || index >= numberOfElements) {
            throw new IllegalStateException("Index Does Not Exist Boss");
        }

        for (int count = index; count < numberOfElements - 1; count++) {
            elements[count] = elements[count + 1];
        }

        numberOfElements--;
    }

    public int size() {
        return numberOfElements;
    }
}