package LA3Q1;


public class Pair<Y, N> {
    private Y key;     // year
    private N value;   // name


    public Pair() {}


    public Pair(Y key, N value) {
        this.key = key;   //updates values
        this.value = value;  //updates values
    }
    //returns the key and value
    public Y getKey() { return key; }
    public N getValue() { return value; }

    //sets the key and value
    public void setKey(Y key) { this.key = key; }
    public void setValue(N value) { this.value = value; }


    //converts to a string
    @
    public String toString() {
        return "[YR: " + key + ", NM: " + value + "]";
    }
}
