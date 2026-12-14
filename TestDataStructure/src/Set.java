public class Set {

    private String[] elements;
    private int numberOfElements;

    public Set(int setSize) {
        elements = new String[setSize];
    }

    public boolean isEmpty() {
        return numberOfElements == 0;
    }

    public void add(String element) {

        if (contains(element)) {
            return;
        }

        if (numberOfElements == elements.length) {
            throw new IllegalStateException("Set Is Full My Boss");
        }

        elements[numberOfElements] = element;
        numberOfElements++;
    }

    public boolean contains(String element) {

        for (int index = 0; index < numberOfElements; index++) {

            if (elements[index].equals(element)) {
                return true;
            }
        }

        return false;
    }

    public void remove(String element) {

        if (!contains(element)) {
            throw new IllegalStateException("Element Does Not Exist Boss");
        }

        for (int index = 0; index < numberOfElements; index++) {

            if (elements[index].equals(element)) {

                for (int count = index; count < numberOfElements - 1; count++) {
                    elements[count] = elements[count + 1];
                }

                numberOfElements--;
                return;
            }
        }
    }

    public int size() {
        return numberOfElements;
    }
}