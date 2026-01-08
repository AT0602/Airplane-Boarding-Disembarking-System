package LA3Q1;


public class AthithArray<Y, N> {

    // Backing array
    @SuppressWarnings("unchecked")
    private Pair<Y, N>[] testArray = (Pair<Y, N>[]) new Pair[0];

    // No-arg constructor initializes to size 0 (per spec).
    public AthithArray() {}



    // Returns current logical size (length) of the array.
    public int getSize() {
        return testArray.length;
    }


    //adds the pair to the last index of the array
    public void addAtLastIndex(Pair<Y, N> item) {
        Pair<Y, N>[] grown = (Pair<Y, N>[]) new Pair[testArray.length + 1];
        System.arraycopy(testArray, 0, grown, 0, testArray.length);
        grown[grown.length - 1] = item;
        testArray = grown;
    }


    //removes the pair from the last index of the array
    public Pair<Y, N> removeFromLastIndex() {
        if (testArray.length == 0) return null;
        Pair<Y, N> removed = testArray[testArray.length - 1];
        Pair<Y, N>[] shrunk = (Pair<Y, N>[]) new Pair[testArray.length - 1];
        if (shrunk.length > 0) {
            System.arraycopy(testArray, 0, shrunk, 0, shrunk.length);
        }
        testArray = shrunk;
        return removed;
    }


    //removes the pair from the first index of the array
    public Pair<Y, N> removeFromFirstIndex() {
        if (testArray.length == 0) return null;
        Pair<Y, N> removed = testArray[0];
        Pair<Y, N>[] shrunk = (Pair<Y, N>[]) new Pair[testArray.length - 1];
        if (shrunk.length > 0) {
            System.arraycopy(testArray, 1, shrunk, 0, shrunk.length);
        }
        testArray = shrunk;
        return removed;
    }


    //returns the array as a string
    public String toString() {
        if (testArray.length == 0) return "[]";
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (Pair<Y, N> p : testArray) {
            sb.append(p.toString());
        }
        sb.append("]");
        return sb.toString();
    }
}
