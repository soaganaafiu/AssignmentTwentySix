
public class Map {

    private String[] keys;
    private String[] values;
    private int numberOfElements;

    public Map(int mapSize) {
        keys = new String[mapSize];
        values = new String[mapSize];
    }

    public boolean isEmpty() {
        return numberOfElements == 0;
    }

    public void put(String key, String value) {
        if (containsKey(key)) {
            for (int index = 0; index < numberOfElements; index++) {
                if (keys[index].equals(key)) {
                    values[index] = value;
                    return;
                }
            }
        }

        if (numberOfElements == keys.length) {
            throw new IllegalStateException("Map Is Full My Boss");
        }

        keys[numberOfElements] = key;
        values[numberOfElements] = value;

        numberOfElements++;
    }

    public String get(String key) {
        for (int index = 0; index < numberOfElements; index++) {
            if (keys[index].equals(key)) {
                return values[index];
            }
        }

        throw new IllegalStateException("Key Does Not Exist Boss");
    }

    public boolean containsKey(String key) {
        for (int index = 0; index < numberOfElements; index++) {
            if (keys[index].equals(key)) {
                return true;
            }
        }

        return false;
    }

    public void remove(String key) {
        for (int index = 0; index < numberOfElements; index++) {
            if (keys[index].equals(key)) {

                for (int nextIndex = index; nextIndex < numberOfElements - 1; nextIndex++) {
                    keys[nextIndex] = keys[nextIndex + 1];
                    values[nextIndex] = values[nextIndex + 1];
                }

                numberOfElements--;

                keys[numberOfElements] = null;
                values[numberOfElements] = null;

                return;
            }
        }
    }

    public int size() {
        return numberOfElements;
    }
}
